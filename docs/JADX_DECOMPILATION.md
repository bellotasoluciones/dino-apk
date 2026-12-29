# Primera descompilación con JADX

## Herramienta
- JADX 1.5.7, paquete ZIP multiplataforma aportado por el usuario.
- Java disponible: OpenJDK 21.
- Se ejecutó el CLI de JADX (no la interfaz gráfica, que requiere pantalla/X11).

## Resultado
- La APK completa contiene 5 DEX. Un intento de descompilar todo el APK comenzó a procesar 18.988 unidades, pero el proceso excedió el tiempo disponible y se interrumpió; no se considera una descompilación completa.
- Se aisló `classes3.dex` (aprox. 4 MiB), que contiene 186 unidades de proceso DEX según JADX.
- Se generaron 204 archivos Java parciales, aproximadamente 7 MiB sin comprimir.
- El ZIP `dino-classes3-decompiled.zip` contiene el árbol `sources/com/dino/prueba/` generado por JADX.
- La ejecución de `classes3.dex` alcanzó aproximadamente el 70% antes de ser interrumpida por el límite de ejecución. Por lo tanto, el paquete debe considerarse parcial: puede faltar código y algunos métodos pueden estar incompletos o contener reconstrucciones imperfectas de JADX.

## Archivos guardados
- Archivo ZIP: disponible en la biblioteca de ChatGPT en `/Dino Recovery/dino-classes3-decompiled.zip`.
- Registro de ejecución: `/Dino Recovery/jadx-full-run.log`.

## Observaciones
- JADX genera Java aproximado a partir del bytecode DEX; no recupera el proyecto Kotlin original, sus comentarios ni necesariamente su estructura Gradle.
- Las clases de UI Compose aparecen como Java sintético/decompilado y pueden requerir revisión manual.
- No compilar ni publicar este resultado como si fuera el proyecto final.
- Próximo paso: extraer clases prioritarias (entrada principal, navegación, almacenamiento, servicios y pantallas) en ejecuciones individuales; luego procesar los DEX restantes y decodificar recursos.
