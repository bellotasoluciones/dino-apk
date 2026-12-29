# Manifiesto Android decodificado — Dino 1.0.38

Fuente: `AndroidManifest.xml` extraído de la APK. Es una lectura de la configuración compilada, no un manifiesto reconstruido para compilar.

## Identidad y plataforma
- Paquete: `com.dino.prueba`
- Versión: `1.0.38` (versionCode 38)
- Compilado con SDK 34 / Android 14.
- minSdk 26 (Android 8.0).
- targetSdk 34 (Android 14).
- `debuggable=true`
- `allowBackup=false`
- `usesCleartextTraffic=false`

## Permisos declarados
- Internet y estado de red: `INTERNET`, `ACCESS_NETWORK_STATE`, `ACCESS_WIFI_STATE`.
- Red Wi-Fi: `CHANGE_WIFI_MULTICAST_STATE`, `CHANGE_WIFI_STATE`, `CHANGE_NETWORK_STATE`, `NEARBY_WIFI_DEVICES`.
- Cámara y audio: `CAMERA`, `RECORD_AUDIO`, `MODIFY_AUDIO_SETTINGS`.
- Archivos y medios: `READ_MEDIA_IMAGES`, `READ_MEDIA_VIDEO`, `READ_MEDIA_AUDIO`, `READ_EXTERNAL_STORAGE` (hasta API 32), `WRITE_EXTERNAL_STORAGE` (hasta API 29), `MANAGE_EXTERNAL_STORAGE`.
- Notificaciones y servicios: `POST_NOTIFICATIONS`, `USE_FULL_SCREEN_INTENT`, `FOREGROUND_SERVICE`, `FOREGROUND_SERVICE_SPECIAL_USE`, `FOREGROUND_SERVICE_MICROPHONE`.
- Ubicación y dispositivo: `ACCESS_FINE_LOCATION`, `ACCESS_COARSE_LOCATION`, `READ_CONTACTS`, `READ_PHONE_STATE`.
- Sistema: `REQUEST_INSTALL_PACKAGES`, `RECEIVE_BOOT_COMPLETED`, `SCHEDULE_EXACT_ALARM`, `USE_EXACT_ALARM`, `REQUEST_IGNORE_BATTERY_OPTIMIZATIONS`, `WAKE_LOCK`, `SYSTEM_ALERT_WINDOW`, `VIBRATE`.

## Componentes propios declarados
### Actividad principal y accesos
- `MainActivity` es la actividad principal.
- Los accesos alternativos `LauncherDino`, `LauncherLuna`, `LauncherAtlas`, `LauncherPanter` y `LauncherSara` apuntan a `MainActivity`.
- En la APK analizada, el alias Dino está habilitado y los otros cuatro están deshabilitados.

### Servicios
- `ReminderCallService`: servicio foreground asociado a recordatorios a pantalla completa.
- `PresenceService`: servicio foreground que mantiene al asistente disponible en notificaciones.
- `DinoAccessibilityService`: servicio de accesibilidad con permiso `BIND_ACCESSIBILITY_SERVICE`.

### Receptores
- `DinoAlarmReceiver`
- `TimerActionReceiver`
- `MeetingActionReceiver`
- `SaraRefreshReceiver`
- `DinoNetReceiver`
- `BootReceiver` (recibe `BOOT_COMPLETED` y `QUICKBOOT_POWERON`).

### Proveedor
- `androidx.core.content.FileProvider`, autoridad `com.dino.prueba.files`, no exportado y con concesión de URI.

## Notas de revisión
- El manifiesto declara `debuggable=true`; debe revisarse antes de cualquier publicación de una versión reconstruida.
- La aplicación solicita permisos amplios (por ejemplo, acceso a todos los archivos, superposición y accesibilidad). No significa que estén concedidos: el usuario debe autorizarlos en Android y cada función debe comprobar su disponibilidad.
- Las características USB, cámara, micrófono y ubicación figuran como opcionales (`required=false`).
- `usesCleartextTraffic=false` declara que no se permite tráfico HTTP en claro por configuración de aplicación.
