# Mapa preliminar de módulos recuperados

Este mapa se basa en nombres de clases y métodos encontrados en los DEX de la APK. Indica símbolos existentes; no confirma por sí solo que una función esté activa ni reconstruye sus algoritmos.

## Asistente, chat e IA
- `DinoAppKt`, `GeminiClient`, `ChatHtmlKt`, `WebSearch`, `ImageCreate`, `DocVision`, `VoiceWake`, `GeminiVoices`.

## Personajes y visualización
- `MascotsKt`, `MascotPlay`, `MascotPose`, `MascotKind`, `AtlasOrbKt`, `AtlasOrbView`, `OrbRenderer`, `Mesh`, `Orbit`.

## Cámara, micrófono y control de pantalla
- `CameraCaptureKt`, `DeviceSenseKt`, `PhoneCamera`, `ScreenControl`, `DinoAccessibilityService`, `LiveLook`.

## Conexión entre dispositivos y red
- `DeskNet`, `DeskScreenKt`, `DeskWifiScreenKt`, `DinoNet`, `DinoNetScreenKt`, `WifiSpot`, `NetWatch`.

## Notas, memoria y archivos
- `NotesScreenKt`, `NoteStore`, `NotePanel`, `MemoryStore`, `VaultStore`, `VaultScreenKt`, `OfficeFiles`.

## Reuniones, llamadas y presencia
- `MeetingRecordKt`, `MeetingPanel`, `MeetingNotes`, `ReminderCallService`, `ReminderCallScreenKt`, `PresenceService`, `LiveCall`.

## Tareas, temporizadores y recordatorios
- `TaskStore`, `TaskClock`, `TimerStore`, `TimerScreenKt`, `DinoAlarmReceiver`, `TimerActionReceiver`, `MeetingActionReceiver`, `ReminderCue`.

## Actualizaciones y tienda
- `AppUpdater`, `UpdateWatch`, `StoreClient`, `StoreScreensKt`, `Shop`, `DonateClient`.

## Telegram
- `TelegramBot`, `TelegramText`, `TelegramTexts`.

## Limitaciones
- Se detectaron 1.516 clases dentro del paquete `com.dino.prueba` en los DEX.
- Los nombres de clase y método se recuperaron de las tablas DEX.
- Todavía no se han extraído las instrucciones Dalvik de cada método ni generado archivos Kotlin/Java.
- Las clases auxiliares y sintéticas aumentan el conteo; el número no equivale a 1.516 pantallas o funciones independientes.
