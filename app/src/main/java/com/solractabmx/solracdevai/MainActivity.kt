package com.solractabmx.solracdevai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.solractabmx.solrac.compiler.SolracCompiler

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                SolracHome()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SolracHome() {
    var source by remember {
        mutableStateOf(
            "aplicacion \"MiPrimeraApp\"\n\n" +
            "variable nombre = \"Solrac\"\n\n" +
            "funcion iniciar\n" +
            "    mostrar \"Hola \" + nombre\n" +
            "fin"
        )
    }
    var output by remember { mutableStateOf("Pulsa Compilar para revisar tu código.") }
    val compiler = remember { SolracCompiler() }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("SolracDev AI") })
        }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("Editor Solrac", style = MaterialTheme.typography.titleMedium)
            OutlinedTextField(
                value = source,
                onValueChange = { source = it },
                modifier = Modifier.fillMaxWidth().weight(1f),
                label = { Text("Programa .slc") },
                minLines = 10
            )
            Button(
                onClick = {
                    val result = compiler.compile(source)
                    output = buildString {
                        appendLine(if (result.success) "Compilación correcta" else "Se encontraron errores")
                        result.diagnostics.forEach { appendLine("Línea ${it.line}: ${it.message}") }
                        if (result.success) {
                            appendLine()
                            appendLine("Kotlin generado:")
                            append(result.kotlinCode)
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Compilar a Kotlin")
            }
            Text("Consola", style = MaterialTheme.typography.titleMedium)
            Surface(
                modifier = Modifier.fillMaxWidth().heightIn(min = 100.dp, max = 190.dp),
                color = MaterialTheme.colorScheme.surfaceVariant,
                shape = MaterialTheme.shapes.medium
            ) {
                Text(
                    output,
                    modifier = Modifier.padding(12.dp).verticalScroll(rememberScrollState()),
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}
