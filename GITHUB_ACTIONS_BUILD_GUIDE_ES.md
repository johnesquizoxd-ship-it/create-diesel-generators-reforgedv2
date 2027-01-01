# Compilar Create Diesel Generators Reforged desde GitHub Actions

Este proyecto incluye un workflow en `.github/workflows/build.yml` que intenta compilar
el proyecto en GitHub Actions usando Java 21 y Gradle Wrapper.

## Desde Android

1. Descomprime este ZIP en tu teléfono.
2. En GitHub, crea un repositorio nuevo (por ejemplo `create-diesel-generators-reforged`).
3. Sube el contenido de esta carpeta al repositorio, conservando la carpeta `.github/workflows`.
   - Si la web móvil no permite subir carpetas completas, usa GitHub Desktop desde un PC
     o una app Git compatible con GitHub; también puedes subir el ZIP como archivo, pero
     GitHub Actions no ejecutará el workflow dentro de un ZIP sin extraerlo.
4. Abre la pestaña **Actions** del repositorio.
5. Selecciona **Build Create Diesel Generators Reforged**.
6. Pulsa **Run workflow** (o espera a que se ejecute tras un push).
7. Abre la ejecución. Si termina en verde, entra en **Artifacts** y descarga
   `create-diesel-generators-reforged-build`.
8. Dentro del artefacto, busca el JAR en `build/libs/`.

## Importante

- El workflow no garantiza que el proyecto compile: ejecuta la compilación real y muestra
  los errores para poder corregirlos.
- Si falla, abre el paso **Build project** y comparte aquí el texto del primer error
  relevante (idealmente desde `> Task :... FAILED` hasta el final del error).
- No instales el JAR en tu mundo principal hasta que compile y se haya probado en una
  instancia separada.
- El proyecto sigue siendo una alpha de port. Los registros provisionales y las mecánicas
  aún incompletas no deben considerarse funciones terminadas.
- El archivo Create de desarrollo está en `libs/`; mantenlo en el repositorio para que
  Gradle pueda resolver las clases de Create durante la compilación.
