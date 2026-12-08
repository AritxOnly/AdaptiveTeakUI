package com.aritxonly.teakui.catalog

import com.aritxonly.teakui.TeakOption

internal data class MockPage(val id: String, val title: String, val groups: List<Group>)
internal data class Group(val title: String, val rows: List<Entry>)
internal sealed interface Entry {
    data class Link(val target: String, val badge: CategoryBadge? = null) : Entry
    data class Value(val title: String, val text: String) : Entry
    data class Edit(val title: String, val initial: String) : Entry
    data class Toggle(val title: String, val description: String?, val initial: Boolean) : Entry
    data class Pick(val title: String, val options: List<TeakOption<String>>, val initial: String, val preferenceKey: String? = null) : Entry
}

internal fun group(title: String, vararg rows: Entry) = Group(title, rows.toList())
internal fun links(title: String, vararg targets: String) = Group(title, targets.map(Entry::Link))
internal fun page(id: String, title: String, vararg groups: Group) = MockPage(id, title, groups.toList())
internal fun value(title: String, text: String) = Entry.Value(title, text)
internal fun edit(title: String, initial: String = "") = Entry.Edit(title, initial)
internal fun toggle(title: String, description: String? = null, initial: Boolean = false) = Entry.Toggle(title, description, initial)
internal fun pick(title: String, vararg values: String) = Entry.Pick(title, values.map { TeakOption(it, it) }, values.first())

