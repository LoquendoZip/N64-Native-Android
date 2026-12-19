# Hoja de ruta

## Fase 0 — infraestructura
- [x] Proyecto Android/Kotlin.
- [x] Biblioteca C++ mediante JNI.
- [x] CMake.
- [x] Workflow de GitHub Actions.
- [x] Compilación CI de APK debug verificada.
- [ ] Instalación y prueba visual en Redmi A3.

## Fase 1 — base de aplicación
- [x] Panel inicial con proyectos y estado del motor.
- [ ] Selector de archivos y permisos de almacenamiento.
- [ ] Capa de entrada táctil y mandos.
- [ ] Superficie de vídeo Android.

## Fase 2 — investigación F-Zero X
- Identificar una base de código nativa verificable.
- Revisar licencia, dependencias y assets requeridos.
- Diseñar la capa Android para entrada, audio, vídeo y almacenamiento.
- No declarar un port hasta ejecutar una compilación funcional.

## Fase 3 — investigación Smash Remix
- Estudiar la estructura de la modificación y sus parches.
- Identificar dependencias MIPS y comportamiento del hardware N64.
- Evaluar una vía nativa legal y técnicamente viable.
- Investigar Remix Extra y Project Galeón como objetivos separados.

## Fase 4 — rendimiento
- Medir CPU, GPU, RAM, latencia y estabilidad.
- Probar armeabi-v7a y arm64-v8a por separado.
- Preparar builds reproducibles y documentación de licencias.
