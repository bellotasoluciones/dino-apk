# Dino — reconstrucción desde APK

Proyecto de recuperación y reconstrucción de **Dino 1.0.38 para Android**, a partir del único artefacto disponible: el APK original.

## Objetivo

Recuperar todo lo técnicamente posible de la aplicación, documentarlo y reconstruir un proyecto Android editable, preservando primero el comportamiento original. Las modificaciones funcionales se harán después, sobre una base reproducible.

## Estado

- [x] APK original localizado y preservado en el entorno de trabajo.
- [x] Inventario ZIP inicial realizado.
- [x] Confirmados 5 archivos DEX.
- [ ] Extraer y decodificar AndroidManifest.xml.
- [ ] Descompilar DEX y reconstruir clases.
- [ ] Extraer recursos, imágenes, fuentes y configuración.
- [ ] Identificar SDKs, permisos, endpoints y servicios.
- [ ] Reconstruir proyecto Gradle/Android Studio.
- [ ] Compilar, instalar y comparar con la APK original.

## Artefacto de referencia

El APK original no se incorpora todavía al repositorio. Se registra su huella para verificar que el archivo de trabajo no cambie:

- Archivo: `Dino-1.0.38-android.apk`
- Tamaño: 25,299,896 bytes
- SHA-256: `e9ca040b34f98fda1d6cd379c947f410f9ea499e024db2133ca078fd62ebfa54`
- Contenido: 581 entradas ZIP, incluidos 5 archivos DEX.

## Estructura prevista

```
.
├── README.md
├── docs/
│   ├── APK_INVENTORY.md
│   ├── RECOVERY_LOG.md
│   └── ARCHITECTURE.md
├── recovered/
│   ├── manifest/
│   ├── decompiled/
│   └── resources/
└── app/                 # Proyecto Android reconstruido
```

Los archivos recuperados se identificarán como **extraídos**, **descompilados** o **reconstruidos**. No se presentará código reconstruido como si fuera el código fuente original.

## Criterios de trabajo

1. Conservar intacta la APK original como referencia.
2. Documentar cada hallazgo y su nivel de confianza.
3. No publicar claves, tokens, contraseñas ni credenciales que aparezcan dentro de la APK.
4. Separar las dependencias de terceros del código propio.
5. No reemplazar funciones hasta tener una línea base funcional comprobable.
