# Inventario de recursos de la APK

Se inspeccionaron las rutas del contenedor APK. Los siguientes elementos están presentes:

- `res/drawable/`: 359 entradas de recursos gráficos.
- `res/mipmap/`: 7 entradas, con iconos adaptativos para Dino, Luna, Atlas, Panter y Sara, además de iconos launcher genéricos.
- `res/font/`: 4 fuentes (Noto Sans Devanagari, Noto Sans Devanagari Semibold, Nunito Semibold y Plus Jakarta Sans Regular).
- `res/xml/`: 2 configuraciones compiladas (`accessibility_service.xml` y `file_paths.xml`).
- `lib/`: 12 bibliotecas nativas, distribuidas entre arm64-v8a, armeabi-v7a, x86 y x86_64.
- `assets/`: no se encontró contenido en esa carpeta.

## Pendiente
Los recursos XML y gráficos compilados deben decodificarse para recuperar archivos editables. El inventario cuenta entradas de la APK, no garantiza que todas sean recursos originales de Dino: también hay recursos de AndroidX y dependencias de terceros.
