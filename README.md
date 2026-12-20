# SolracDev AI — Solrac IDE para Android

**Un entorno de desarrollo Android de código abierto para crear aplicaciones nativas utilizando un lenguaje de programación en español.**

SolracDev AI busca acercar la programación y el desarrollo de aplicaciones Android a más personas. El proyecto tendrá su propio lenguaje, llamado **Solrac** (archivos `.slc`), un diccionario integrado y herramientas para traducir programas Solrac a proyectos Android nativos.

> **Estado:** etapa inicial de diseño e implementación. Las funciones descritas en la hoja de ruta son objetivos del proyecto y no deben considerarse terminadas hasta que estén implementadas y probadas.

## Objetivos

- Crear y mantener un lenguaje de programación con instrucciones y documentación en español.
- Desarrollar un compilador que analice programas Solrac y genere código Kotlin.
- Crear un IDE Android para escribir, organizar y probar proyectos.
- Facilitar el acceso responsable a las API nativas del dispositivo: cámara, archivos, sensores, conectividad y multimedia, respetando permisos y restricciones de Android.
- Incluir un diccionario sin conexión con sintaxis, explicaciones, ejemplos y errores frecuentes.
- Permitir exportar proyectos Gradle y, progresivamente, compilar APK y AAB en un entorno Android compatible.

## Arquitectura prevista

| Componente | Responsabilidad |
| --- | --- |
| `solrac-lexer` | Reconocimiento de palabras y símbolos |
| `solrac-parser` | Análisis de la estructura del programa |
| `solrac-ast` | Representación interna del código |
| `solrac-semantic` | Validación semántica y tipos |
| `solrac-compiler` | Generación de Kotlin |
| `solrac-android` | Integración con API de Android |
| `solrac-dictionary` | Diccionario y referencia del lenguaje |
| `solrac-docs` | Guías y tutoriales |
| `solrac-autocomplete` | Sugerencias y ayuda contextual |
| `solrac-builder` | Generación y construcción de proyectos Android |

La arquitectura podrá ajustarse durante el desarrollo para mantener los módulos pequeños, comprobables y reutilizables.

## Ejemplo del lenguaje Solrac

```text
aplicacion "MiPrimeraApp"

variable nombre = "Solrac"

funcion iniciar
    mostrar "Hola " + nombre
fin
```

La sintaxis anterior es una propuesta inicial y podrá evolucionar junto con la especificación del lenguaje.

## Tecnologías previstas

- Kotlin
- Jetpack Compose
- Android SDK
- Gradle
- Room
- Kotlin Coroutines

## Desarrollo y contribuciones

¡La comunidad es bienvenida! Cuando se incorporen las guías de contribución y el proceso de revisión, se podrán proponer mejoras mediante *issues* y *pull requests*.

Antes de contribuir, revisa la licencia y evita enviar credenciales, claves privadas, datos personales o archivos generados innecesarios.

## Licencia

Este proyecto se distribuye bajo la **Apache License 2.0**. Consulta el archivo [LICENSE](LICENSE) para conocer los permisos y condiciones completos.

## Visión

Construir una herramienta libre, documentada y accesible para que cualquier persona pueda aprender a programar en español y crear aplicaciones Android nativas.
