# Dino — reconstrucción desde APK

Proyecto de recuperación y reconstrucción de **Dino 1.0.38 para Android**, a partir del APK original.

## Objetivo
Recuperar todo lo técnicamente posible, documentarlo y reconstruir un proyecto Android editable. Se distingue el material extraído del código descompilado y del código que debamos reconstruir.

## Estado actual
- [x] APK original localizada y preservada en el entorno de trabajo.
- [x] Inventario ZIP: 581 entradas y 5 DEX.
- [x] Manifiesto Android decodificado e inspeccionado.
- [x] Identificados paquete, versión, SDK, permisos y componentes.
- [x] Inventariadas clases, módulos y recursos.
- [x] JADX 1.5.7 preparado y ejecutado mediante CLI.
- [x] Primera descompilación parcial de `classes3.dex`: 204 archivos Java generados.
- [ ] Completar la descompilación de todos los DEX.
- [ ] Decodificar recursos Android y revisar assets.
- [ ] Revisar endpoints y secretos antes de publicar resultados.
- [ ] Reconstruir proyecto Gradle/Android Studio.
- [ ] Compilar, instalar y comparar con la APK original.

## Artefacto de referencia
La APK no se incorpora todavía al repositorio. Su huella permite verificar el archivo de trabajo:
- Archivo: `Dino-1.0.38-android.apk`
- Tamaño: 25,299,896 bytes
- SHA-256: `e9ca040b34f98fda1d6cd379c947f410f9ea499e024db2133ca078fd62ebfa54`

## Documentación
- `docs/APK_INVENTORY.md`: inventario de la APK.
- `docs/RECOVERED_COMPONENTS.md`: mapa de clases y módulos.
- `docs/DEX_ANALYSIS.md`: análisis inicial de DEX.
- `docs/RESOURCE_INVENTORY.md`: recursos y bibliotecas.
- `docs/JADX_DECOMPILATION.md`: estado y límites de la primera descompilación.
- `recovered/manifest/AndroidManifest.decoded.md`: manifiesto decodificado.

## Código descompilado
El primer paquete parcial generado por JADX está guardado en la biblioteca de archivos de ChatGPT en `/Dino Recovery/dino-classes3-decompiled.zip`. Aún no está incorporado como ZIP al repositorio GitHub; se documenta expresamente para no confundirlo con archivos ya versionados.

## Criterios
1. Conservar intacta la APK original.
2. No publicar claves, tokens, contraseñas ni credenciales.
3. Separar dependencias de terceros del código propio.
4. No presentar código reconstruido como código fuente original.
5. Validar cada función contra la APK antes de darla por recuperada.
