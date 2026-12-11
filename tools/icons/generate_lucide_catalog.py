"""从已锁定的 Iconify 快照生成 Kotlin 扩展属性；日常构建无需网络或 Python。"""
import argparse
import base64
from collections import defaultdict
import hashlib
import json
from pathlib import Path
import tarfile
import xml.etree.ElementTree as ET

from generate_lucide import ROOT, shape_path

UPSTREAM = ROOT / 'tools/icons/upstream'
OUTPUT = ROOT / 'lucide/src/main/kotlin/com/aritxonly/teakui/icons/lucide/generated'


def inventories():
    for family, entry in json.loads((UPSTREAM / 'lock.json').read_text()).items():
        path = UPSTREAM / entry['file']
        digest = base64.b64encode(hashlib.sha512(path.read_bytes()).digest()).decode()
        if 'sha512-' + digest != entry['integrity']:
            raise ValueError(f'快照校验失败: {path}')
        with tarfile.open(path) as package:
            data = json.load(package.extractfile('package/icons.json'))
        if data['prefix'] != family:
            raise ValueError(f'快照来源不匹配: {family}')
        yield family, data


def paths(body):
    svg = ET.fromstring('<svg>' + body + '</svg>')
    definitions = {n.attrib['id']: n for n in svg.findall('defs/*')}

    def visit(node, inherited):
        attrs = inherited | node.attrib
        if 'transform' in attrs:
            raise ValueError(f'不支持的变换: {attrs["transform"]}')
        if node.tag == 'defs':
            return
        if node.tag == 'use':
            yield from visit(definitions[attrs['href'].removeprefix('#')], attrs)
            return
        if node.tag in ('svg', 'g'):
            for child in node:
                yield from visit(child, attrs)
            return
        fill, stroke = attrs.get('fill', 'currentColor'), attrs.get('stroke', 'none')
        opacity = float(attrs.get('opacity', 1))
        even_odd = attrs.get('fill-rule', 'nonzero') == 'evenodd'
        if fill not in ('none', 'currentColor') or stroke not in ('none', 'currentColor'):
            raise ValueError(f'不支持的颜色: {attrs}')
        if stroke != 'none':
            if (attrs.get('stroke-width'), attrs.get('stroke-linecap'), attrs.get('stroke-linejoin'),
                    opacity, even_odd) != ('2', 'round', 'round', 1, False):
                raise ValueError(f'不支持的描边: {attrs}')
            paint = 'Stroke' if fill == 'none' else 'FillStroke'
        elif fill != 'none' and opacity in (1, .15):
            paint = ('DuotoneEvenOdd' if even_odd else 'Duotone') if opacity == .15 else ('EvenOdd' if even_odd else 'Fill')
        else:
            raise ValueError(f'不支持的填充: {attrs}')
        yield paint + ' ' + shape_path(node)
    return list(visit(svg, {}))


def property_name(name):
    return ''.join(part.capitalize() for part in name.split('-'))


def properties():
    seen = {}
    for family, data in inventories():
        for name, icon in sorted(data['icons'].items()):
            width = icon.get('width', data['width'])
            if width != icon.get('height', data['height']):
                raise ValueError(f'不支持的视口: {name}')
            prop = property_name(name)
            if prop in seen:
                raise ValueError(f'属性冲突: {name}')
            seen[prop] = name
            args = [json.dumps(name), json.dumps('\n'.join(paths(icon['body'])))]
            if width != 24:
                args.append(f'viewport = {width}')
            if family == 'lucide-extended' and name.endswith('-filled'):
                args.append('filled = true')
            yield prop, 'vector(' + ', '.join(args) + ')'
        for name, alias in sorted(data.get('aliases', {}).items()):
            prop = property_name(name)
            if set(alias) != {'parent'} or alias['parent'] not in data['icons']:
                raise ValueError(f'不支持的别名: {name}')
            if prop in seen:
                if seen[prop] != alias['parent']:
                    raise ValueError(f'别名冲突: {name}')
                continue
            seen[prop] = alias['parent']
            yield prop, property_name(alias['parent'])


def sources():
    # 分成小文件，让 IDE 可按首字母定位符号，同时限制每个 JVM 文件类的常量池大小。
    groups = defaultdict(list)
    for prop, getter in sorted(properties()):
        groups[prop[0]].append(f'val LucideCatalog.{prop}: ImageVector get() = {getter}')
    for initial, items in sorted(groups.items()):
        for start in range(0, len(items), 64):
            name = f'Lucide{initial}{start // 64 + 1:02}.kt'
            yield name, ('// 由 tools/icons/generate_lucide_catalog.py 生成。\n'
                         'package com.aritxonly.teakui.icons.lucide\n\n'
                         'import androidx.compose.ui.graphics.vector.ImageVector\n\n'
                         + '\n'.join(items[start:start + 64]) + '\n')


def adaptive_sources():
    # 入口共享原有图形和字重缓存。新生成的扩展只有转发调用，可由 R8 独立裁剪。
    groups = defaultdict(list)
    for prop, _ in sorted(properties()):
        groups[prop[0]].append(f'val TeakIcons.{prop}: ImageVector @Composable get() = lucide.{prop}')
    for initial, items in sorted(groups.items()):
        for start in range(0, len(items), 64):
            yield f'TeakLucide{initial}{start // 64 + 1:02}.kt', (
                '// 由 tools/icons/generate_lucide_catalog.py 生成。\n'
                '@file:Suppress("EXTENSION_SHADOWED_BY_MEMBER")\n'
                'package com.aritxonly.teakui.icons.lucide\n\n'
                'import androidx.compose.runtime.Composable\n'
                'import androidx.compose.ui.graphics.vector.ImageVector\n'
                'import com.aritxonly.teakui.icons.TeakIcons\n\n'
                + '\n'.join(items[start:start + 64]) + '\n')


def generate(check):
    OUTPUT.mkdir(parents=True, exist_ok=True)
    expected = {OUTPUT / name: text for name, text in sources()}
    adaptive = ROOT / 'components/src/main/kotlin/com/aritxonly/teakui/icons/lucide/generated'
    adaptive.mkdir(parents=True, exist_ok=True)
    expected.update({adaptive / name: text for name, text in adaptive_sources()})
    stale = (set(OUTPUT.glob('Lucide*.kt')) | set(adaptive.glob('TeakLucide*.kt'))) - expected.keys()
    if check:
        wrong = [p for p, text in expected.items() if not p.is_file() or p.read_text() != text]
        if stale or wrong:
            raise SystemExit(f'图标目录未同步: {sorted(stale | set(wrong))}')
    else:
        for path in stale:
            path.unlink()
        for path, text in expected.items():
            path.write_text(text)
    print(f'已核对 {len(expected)} 个生成文件。')


if __name__ == '__main__':
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--check', action='store_true')
    generate(parser.parse_args().check)
