package com.solractabmx.solrac.compiler

data class SolracDiagnostic(val line: Int, val message: String)
data class SolracResult(
    val kotlinCode: String,
    val diagnostics: List<SolracDiagnostic>,
    val success: Boolean
)

class SolracCompiler {
    fun compile(source: String): SolracResult {
        val output = StringBuilder()
        val diagnostics = mutableListOf<SolracDiagnostic>()
        var appName = "AplicacionSolrac"
        var insideFunction = false
        var functionStarted = false

        output.appendLine("// Código Kotlin generado por SolracDev AI")
        output.appendLine("fun main() {")

        source.lines().forEachIndexed { index, raw ->
            val lineNumber = index + 1
            val line = raw.trim()
            if (line.isEmpty() || line.startsWith("#") || line.startsWith("//")) return@forEachIndexed

            when {
                line.startsWith("aplicacion ") -> {
                    val name = line.removePrefix("aplicacion").trim().removeSurrounding("\"")
                    if (name.isBlank()) diagnostics += SolracDiagnostic(lineNumber, "Falta el nombre de la aplicación.")
                    else appName = name
                }
                line.startsWith("variable ") -> {
                    val declaration = line.removePrefix("variable ").trim()
                    val separator = declaration.indexOf('=')
                    if (separator <= 0) {
                        diagnostics += SolracDiagnostic(lineNumber, "Usa: variable nombre = valor")
                    } else {
                        val name = declaration.substring(0, separator).trim()
                        val value = declaration.substring(separator + 1).trim()
                        if (!name.matches(Regex("[A-Za-z_][A-Za-z0-9_]*"))) {
                            diagnostics += SolracDiagnostic(lineNumber, "Nombre de variable no válido: $name")
                        } else if (value.isBlank()) {
                            diagnostics += SolracDiagnostic(lineNumber, "La variable necesita un valor.")
                        } else {
                            output.appendLine("    val $name = $value")
                        }
                    }
                }
                line.startsWith("mostrar ") -> {
                    val expression = line.removePrefix("mostrar ").trim()
                    if (expression.isBlank()) diagnostics += SolracDiagnostic(lineNumber, "Falta el contenido de mostrar.")
                    else output.appendLine("    println($expression)")
                }
                line == "funcion iniciar" -> {
                    if (insideFunction) diagnostics += SolracDiagnostic(lineNumber, "Ya hay una función abierta.")
                    else {
                        insideFunction = true
                        functionStarted = true
                        output.appendLine("    // Inicio de la función iniciar")
                    }
                }
                line == "fin" -> {
                    if (insideFunction) insideFunction = false
                    else diagnostics += SolracDiagnostic(lineNumber, "No hay un bloque abierto que cerrar.")
                }
                line.startsWith("funcion ") -> diagnostics += SolracDiagnostic(lineNumber, "Por ahora solo está disponible: funcion iniciar")
                else -> diagnostics += SolracDiagnostic(lineNumber, "Instrucción desconocida: $line")
            }
        }

        if (insideFunction) diagnostics += SolracDiagnostic(source.lines().size, "Falta cerrar el bloque con fin.")
        output.appendLine("}")
        val header = "// Aplicación: $appName\n"
        return SolracResult(header + output.toString(), diagnostics, diagnostics.isEmpty())
    }
}
