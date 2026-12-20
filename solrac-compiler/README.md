# Solrac Compiler

Primera implementación experimental del compilador Solrac.

## Instrucciones disponibles

- `aplicacion "Nombre"`: declara el nombre del programa.
- `variable nombre = valor`: declara una variable Kotlin.
- `funcion iniciar`: marca el bloque de inicio.
- `mostrar expresion`: genera una llamada a `println`.
- `fin`: cierra el bloque `iniciar`.

Los valores y expresiones se escriben con sintaxis Kotlin en esta primera versión. Las instrucciones no listadas todavía no están implementadas y deben producir un diagnóstico.

## Ejemplo

```text
aplicacion "Hola"
variable nombre = "Solrac"
funcion iniciar
    mostrar "Hola " + nombre
fin
```

Este módulo genera un fragmento Kotlin para pruebas; aún no construye APK ni transforma automáticamente interfaces Android.
