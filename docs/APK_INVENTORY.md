# Inventario inicial de Dino 1.0.38

## Archivo de referencia

- Nombre: `Dino-1.0.38-android.apk`
- Tamaño: 25,299,896 bytes (aprox. 24.1 MiB)
- SHA-256: `e9ca040b34f98fda1d6cd379c947f410f9ea499e024db2133ca078fd62ebfa54`
- Contenedor: ZIP/APK
- Entradas: 581
- Archivos DEX: 5 (`classes.dex` a `classes5.dex`)

## Contenido observado

- `AndroidManifest.xml`
- `classes.dex`, `classes2.dex`, `classes3.dex`, `classes4.dex`, `classes5.dex`
- `resources.arsc`
- Directorio `res/`
- Directorio `lib/` con bibliotecas nativas para arm64-v8a, armeabi-v7a, x86 y x86_64
- Directorios y recursos de dependencias, entre ellos `kotlin/`, `okhttp3/` y `org/`

## Pendiente de inspección

El manifiesto está en formato binario Android y todavía debe decodificarse. Los DEX deben analizarse con una herramienta de descompilación para determinar paquetes, clases, métodos y dependencias. No se infiere el lenguaje o framework principal únicamente por la presencia de bibliotecas.

## Integridad

La huella SHA-256 anterior permite comprobar que el APK usado en el análisis coincide con el artefacto de referencia.
