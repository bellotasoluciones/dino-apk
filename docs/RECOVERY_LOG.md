# Registro de recuperación

## 2026-12-29 — Inventario y análisis inicial
- Se localizó el APK `Dino-1.0.38-android.apk`.
- Se verificó su integridad y se calculó SHA-256.
- Se confirmaron 581 entradas ZIP y cinco DEX.
- Se decodificó el manifiesto binario Android.
- Se recuperaron versión, paquete, SDK, permisos, actividades, servicios, receptores y proveedor de archivos.
- Se identificaron 1.516 clases del paquete `com.dino.prueba` y nombres de métodos en las tablas DEX.
- Se clasificaron módulos por los nombres de clases y métodos.
- Se inventariaron recursos gráficos, fuentes, XML y bibliotecas nativas.
- Se publicaron informes en `docs/` y el manifiesto decodificado en `recovered/manifest/`.

## Próxima etapa
1. Obtener una herramienta de descompilación DEX compatible y recuperar cuerpos de métodos.
2. Decodificar `resources.arsc`, recursos XML y gráficos.
3. Revisar endpoints y posibles secretos antes de publicar archivos recuperados.
4. Crear el proyecto Gradle y reconstruir módulos en orden de prioridad.

## Limitaciones actuales
Todavía no existe un proyecto Android Studio reconstruido ni código Kotlin/Java recuperado listo para compilar. Los informes actuales son inventarios de metadatos y símbolos, no una descompilación completa.
