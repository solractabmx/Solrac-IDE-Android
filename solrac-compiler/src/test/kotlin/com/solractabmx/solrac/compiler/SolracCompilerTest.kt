package com.solractabmx.solrac.compiler

import kotlin.test.Test
import kotlin.test.assertContains
import kotlin.test.assertEquals

class SolracCompilerTest {
    private val compiler = SolracCompiler()

    @Test
    fun translatesBasicProgram() {
        val result = compiler.compile("""
            aplicacion "Prueba"
            variable nombre = "Solrac"
            funcion iniciar
                mostrar "Hola " + nombre
            fin
        """.trimIndent())

        assertEquals(true, result.success)
        assertContains(result.kotlinCode, "val nombre = \"Solrac\"")
        assertContains(result.kotlinCode, "println(\"Hola \" + nombre)")
    }

    @Test
    fun reportsUnknownInstruction() {
        val result = compiler.compile("hacer magia")
        assertEquals(false, result.success)
        assertContains(result.diagnostics.first().message, "Instrucción desconocida")
    }
}
