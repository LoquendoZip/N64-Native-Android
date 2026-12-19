# Hoja de ruta

## Fase 0 — infraestructura
- [x] Proyecto Android/Kotlin.
- [x] Biblioteca C++ mediante JNI.
- [x] CMake.
- [x] Workflow de GitHub Actions.
- [ ] Primera compilación verificada.
- [ ] Instalación y prueba en Redmi A3.

## Fase 1 — investigación F-Zero X
- Identificar una base de código nativa verificable.
- Revisar licencia, dependencias y assets requeridos.
- Diseñar la capa Android para entrada, audio, vídeo y almacenamiento.
- No declarar un port hasta ejecutar una compilación funcional.

## Fase 2 — investigación Smash Remix
- Estudiar la estructura de la modificación y sus parches.
- Identificar dependencias MIPS y comportamiento del hardware N64.
- Evaluar una vía nativa legal y técnicamente viable.
- Investigar Remix Extra y Project Galeón como objetivos separados.

## Fase 3 — rendimiento
- Medir CPU, GPU, RAM, latencia y estabilidad.
- Probar armeabi-v7a y arm64-v8a por separado.
- Preparar builds reproducibles y documentación de licencias.
