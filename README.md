# Dino — reconstrucción desde APK

Proyecto de recuperación y reconstrucción de **Dino 1.0.38 para Android**, a partir del APK original.

## Objetivo
Recuperar todo lo técnicamente posible, documentarlo y reconstruir un proyecto Android editable. Se distingue el material extraído del código descompilado y del código que debamos reconstruir.

## Estado actual
- [x] APK original localizado y preservado en el entorno de trabajo.
- [x] Inventario ZIP inicial: 581 entradas y 5 DEX.
- [x] Manifiesto Android decodificado e inspeccionado.
- [x] Identificado el paquete, versión, SDK, permisos y componentes Android.
- [x] Inventariadas 1.516 clases propias de Dino a partir de los índices DEX.
- [x] Identificados módulos y pantallas por nombres de clases y métodos.
- [x] Inventariados recursos gráficos, fuentes, XML y bibliotecas nativas.
- [ ] Descompilar los cuerpos de los métodos DEX a Kotlin/Java legible.
- [ ] Extraer y convertir recursos binarios compilados a formatos editables.
- [ ] Identificar endpoints y revisar secretos antes de publicar resultados.
- [ ] Reconstruir proyecto Gradle/Android Studio.
- [ ] Compilar, instalar y comparar con la APK original.

## Artefacto de referencia
La APK no se incorpora todavía al repositorio. Su huella permite verificar el archivo de trabajo:
- Archivo: `Dino-1.0.38-android.apk`
- Tamaño: 25,299,896 bytes
- SHA-256: `e9ca040b34f98fda1d6cd379c947f410f9ea499e024db2133ca078fd62ebfa54`

## Estructura
- `docs/`: inventario, análisis y registro de recuperación.
- `recovered/manifest/`: manifiesto decodificado.
- `app/`: se creará al reconstruir el proyecto Android.

## Criterios
1. Conservar intacta la APK original.
2. No publicar claves, tokens, contraseñas ni credenciales.
3. Separar dependencias de terceros del código propio.
4. No presentar código reconstruido como código fuente original.
5. Validar cada función contra la APK antes de darla por recuperada.
