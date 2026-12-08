package com.aritxonly.teakui.compiler

import java.io.ByteArrayOutputStream
import java.io.File
import java.io.PrintStream
import org.jetbrains.kotlin.cli.common.ExitCode
import org.jetbrains.kotlin.cli.jvm.K2JVMCompiler
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

class SegmentCompilationTest {
    @get:Rule val temp = TemporaryFolder()

    private fun compile(source: String): Pair<ExitCode, String> {
        val file = temp.newFile("Usage.kt").apply { writeText(source) }
        val stdlib = File(Unit::class.java.protectionDomain.codeSource.location.toURI())
        val output = ByteArrayOutputStream()
        val code = PrintStream(output).use { stream ->
            K2JVMCompiler().exec(stream, "-no-stdlib", "-no-reflect", "-classpath", stdlib.path,
                "-Xplugin=" + System.getProperty("teak.segment.plugin"), "-d", temp.newFolder().path,
                System.getProperty("teak.segment.api"), file.path)
        }
        return code to output.toString()
    }

    @Test fun convertsOddConstantsAndRuntimeValues() {
        val (code, errors) = compile("""
            import com.aritxonly.teakui.toSegmentMaxDisplayNumber as limit
            val three = 3.limit()
            val maximum = Int.MAX_VALUE.limit()
            fun dynamic(value: Int) = value.limit()
            fun Int.toSegmentMaxDisplayNumber() = this
            val unrelated = 4.toSegmentMaxDisplayNumber()
        """.trimIndent())
        assertEquals(errors, ExitCode.OK, code)
    }

    @Test fun rejectsEvenConstantsZeroAndNegativeNumbersAtCallSites() {
        val (code, errors) = compile("""
            import com.aritxonly.teakui.toSegmentMaxDisplayNumber as limit
            private const val TWO = 2
            val a = 4.limit()
            val b = TWO.limit()
            val c = (3 + 3).limit()
            val d = 0.limit()
            val e = (-3).limit()
        """.trimIndent())
        assertEquals(errors, ExitCode.COMPILATION_ERROR, code)
        for (n in listOf(4, 2, 6, 0, -3)) {
            assertTrue(errors, errors.contains("maxDisplay must be a positive odd integer, got $n", ignoreCase = true))
        }
    }
}
