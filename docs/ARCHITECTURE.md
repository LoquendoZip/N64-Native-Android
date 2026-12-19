# Arquitectura inicial

La aplicación Android (Kotlin) gestiona el ciclo de vida. La biblioteca C++ se carga mediante JNI.

El motor todavía es un esqueleto; no contiene CPU MIPS, RSP, RDP, audio N64 ni renderizador.

La futura capa de plataforma deberá aislar:
- Input: pantalla táctil y mandos.
- Video: superficie Android y backend gráfico.
- Audio: salida de baja latencia.
- Storage: selector de archivos y guardados.
- Core: lógica específica de cada port.

No introducir dependencias de terceros sin revisar licencia, mantenimiento y soporte ARM.
