package com.dino.prueba;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DskTexts.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\be\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087\b\u0018\u0000 w2\u00020\u0001:\u0001wB\u009b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0003\u0012\u0006\u0010\u0017\u001a\u00020\u0003\u0012\u0006\u0010\u0018\u001a\u00020\u0003\u0012\u0006\u0010\u0019\u001a\u00020\u0003\u0012\u0006\u0010\u001a\u001a\u00020\u0003\u0012\u0006\u0010\u001b\u001a\u00020\u0003\u0012\u0006\u0010\u001c\u001a\u00020\u0003\u0012\u0006\u0010\u001d\u001a\u00020\u0003\u0012\u0006\u0010\u001e\u001a\u00020\u0003\u0012\u0006\u0010\u001f\u001a\u00020\u0003\u0012\u0006\u0010 \u001a\u00020\u0003\u0012\u0006\u0010!\u001a\u00020\u0003\u0012\u0006\u0010\"\u001a\u00020\u0003\u0012\u0006\u0010#\u001a\u00020\u0003\u0012\u0006\u0010$\u001a\u00020\u0003\u0012\u0006\u0010%\u001a\u00020\u0003\u0012\u0006\u0010&\u001a\u00020\u0003¢\u0006\u0002\u0010'J\t\u0010L\u001a\u00020\u0003HÆ\u0003J\t\u0010M\u001a\u00020\u0003HÆ\u0003J\t\u0010N\u001a\u00020\u0003HÆ\u0003J\t\u0010O\u001a\u00020\u0003HÆ\u0003J\t\u0010P\u001a\u00020\u0003HÆ\u0003J\t\u0010Q\u001a\u00020\u0003HÆ\u0003J\t\u0010R\u001a\u00020\u0003HÆ\u0003J\t\u0010S\u001a\u00020\u0003HÆ\u0003J\t\u0010T\u001a\u00020\u0003HÆ\u0003J\t\u0010U\u001a\u00020\u0003HÆ\u0003J\t\u0010V\u001a\u00020\u0003HÆ\u0003J\t\u0010W\u001a\u00020\u0003HÆ\u0003J\t\u0010X\u001a\u00020\u0003HÆ\u0003J\t\u0010Y\u001a\u00020\u0003HÆ\u0003J\t\u0010Z\u001a\u00020\u0003HÆ\u0003J\t\u0010[\u001a\u00020\u0003HÆ\u0003J\t\u0010\\\u001a\u00020\u0003HÆ\u0003J\t\u0010]\u001a\u00020\u0003HÆ\u0003J\t\u0010^\u001a\u00020\u0003HÆ\u0003J\t\u0010_\u001a\u00020\u0003HÆ\u0003J\t\u0010`\u001a\u00020\u0003HÆ\u0003J\t\u0010a\u001a\u00020\u0003HÆ\u0003J\t\u0010b\u001a\u00020\u0003HÆ\u0003J\t\u0010c\u001a\u00020\u0003HÆ\u0003J\t\u0010d\u001a\u00020\u0003HÆ\u0003J\t\u0010e\u001a\u00020\u0003HÆ\u0003J\t\u0010f\u001a\u00020\u0003HÆ\u0003J\t\u0010g\u001a\u00020\u0003HÆ\u0003J\t\u0010h\u001a\u00020\u0003HÆ\u0003J\t\u0010i\u001a\u00020\u0003HÆ\u0003J\u000f\u0010j\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\t\u0010k\u001a\u00020\u0003HÆ\u0003J\t\u0010l\u001a\u00020\u0003HÆ\u0003J\t\u0010m\u001a\u00020\u0003HÆ\u0003Jã\u0002\u0010n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u001b\u001a\u00020\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u00032\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u00032\b\b\u0002\u0010\u001f\u001a\u00020\u00032\b\b\u0002\u0010 \u001a\u00020\u00032\b\b\u0002\u0010!\u001a\u00020\u00032\b\b\u0002\u0010\"\u001a\u00020\u00032\b\b\u0002\u0010#\u001a\u00020\u00032\b\b\u0002\u0010$\u001a\u00020\u00032\b\b\u0002\u0010%\u001a\u00020\u00032\b\b\u0002\u0010&\u001a\u00020\u0003HÆ\u0001J\u0013\u0010o\u001a\u00020p2\b\u0010q\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010r\u001a\u00020sHÖ\u0001J\t\u0010t\u001a\u00020\u0003HÖ\u0001J\u000e\u0010u\u001a\u00020\u00032\u0006\u0010v\u001a\u00020sR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010)R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010)R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010)R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010)R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010)R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010)R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010)R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010)R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010)R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010)R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010)R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010)R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u0010)R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u0010)R\u0011\u0010 \u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u0010)R\u0011\u0010\u001c\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u0010)R\u0011\u0010\"\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b<\u0010)R\u0011\u0010$\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b=\u0010)R\u0011\u0010%\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b>\u0010)R\u0011\u0010!\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b?\u0010)R\u0011\u0010\u001d\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b@\u0010)R\u0011\u0010\u0016\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bA\u0010)R\u0011\u0010\u0017\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bB\u0010)R\u0011\u0010\u001e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bC\u0010)R\u0011\u0010\u001b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bD\u0010)R\u0011\u0010\u0019\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bE\u0010)R\u0011\u0010\u001a\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bF\u0010)R\u0011\u0010\u001f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bG\u0010)R\u0011\u0010\u0018\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bH\u0010)R\u0011\u0010&\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bI\u0010)R\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010)R\u0011\u0010#\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bK\u0010)¨\u0006x"}, d2 = {"Lcom/dino/prueba/DskTexts;", "", "badge", "", "hint", "infoTitle", "infoLead", "infoClose", "items", "", "Lcom/dino/prueba/DskItem;", "menuSub", "lead", "whatTurnsOn", "turnOn", "turnOff", "stateOn", "stateOff", "showAssistant", "showAssistantNote", "returnedHint", "wifiTitle", "wifiLead", "wifiList", "wifiRefresh", "wifiOff", "wifiOpen", "wifiNeedScan", "wifiEmpty", "wifiJoining", "wifiLocked", "wifiPassword", "wifiCancel", "wifiJoin", "wifiFail", "wifiWeak", "wifiFair", "wifiGood", "wifiStrong", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBadge", "()Ljava/lang/String;", "getHint", "getInfoClose", "getInfoLead", "getInfoTitle", "getItems", "()Ljava/util/List;", "getLead", "getMenuSub", "getReturnedHint", "getShowAssistant", "getShowAssistantNote", "getStateOff", "getStateOn", "getTurnOff", "getTurnOn", "getWhatTurnsOn", "getWifiCancel", "getWifiEmpty", "getWifiFail", "getWifiFair", "getWifiGood", "getWifiJoin", "getWifiJoining", "getWifiLead", "getWifiList", "getWifiLocked", "getWifiNeedScan", "getWifiOff", "getWifiOpen", "getWifiPassword", "getWifiRefresh", "getWifiStrong", "getWifiTitle", "getWifiWeak", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component3", "component30", "component31", "component32", "component33", "component34", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "wifiSignal", "level", "Companion", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class DskTexts {
    private final String badge;
    private final String hint;
    private final String infoClose;
    private final String infoLead;
    private final String infoTitle;
    private final List<DskItem> items;
    private final String lead;
    private final String menuSub;
    private final String returnedHint;
    private final String showAssistant;
    private final String showAssistantNote;
    private final String stateOff;
    private final String stateOn;
    private final String turnOff;
    private final String turnOn;
    private final String whatTurnsOn;
    private final String wifiCancel;
    private final String wifiEmpty;
    private final String wifiFail;
    private final String wifiFair;
    private final String wifiGood;
    private final String wifiJoin;
    private final String wifiJoining;
    private final String wifiLead;
    private final String wifiList;
    private final String wifiLocked;
    private final String wifiNeedScan;
    private final String wifiOff;
    private final String wifiOpen;
    private final String wifiPassword;
    private final String wifiRefresh;
    private final String wifiStrong;
    private final String wifiTitle;
    private final String wifiWeak;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final DskTexts es = new DskTexts("DskMode", "Asistente de escritorio", "DskMode", "Este modo convierte el teléfono en un asistente para escritorio. Lo prendes y lo apagas tú en Ajustes.", "Entendido", CollectionsKt.listOf(new DskItem[]{new DskItem("Escucha por voz", "El asistente oye su nombre y abre la llamada. El micrófono del inicio queda activo, salvo que lo apagues."), new DskItem("Ondas de voz", "En la pantalla principal el asistente queda oculto y se ven las ondas de voz, activas aunque no haya llamada. Si prendes Mostrar el asistente, vuelve a verse como siempre."), new DskItem("Aviso al conectar", "Al decir el nombre suena un pitido mientras se conecta la llamada."), new DskItem("Pantalla encendida", "La pantalla no se apaga por inactividad."), new DskItem("Hora y fecha", "En la pantalla principal se ven la hora y la fecha mientras este modo está activo."), new DskItem("App siempre abierta", "Si la app se cierra, se vuelve a abrir."), new DskItem("Vuelve sola", "Si sales de la app, vuelve al momento, salvo que estés en una llamada. Si la IA abrió otra aplicación, se queda ahí. Hace falta el permiso de aparecer encima. Al volver, la barra de arriba parpadea en rojo para avisarte que fue DskMode."), new DskItem("Vuelta al inicio", "Si no hay llamada y pasan más de 30 segundos sin tocar la pantalla, vuelve a la pantalla principal."), new DskItem("Sin internet", "Si no hay internet, ni por WiFi ni por datos, pide elegir una red WiFi. Si vuelve la conexión, esa pantalla se quita.")}), "Convierte el teléfono en un asistente de escritorio", "DskMode convierte este teléfono en un asistente para escritorio: queda a la vista, siempre listo y atento a tu voz. Al activarlo se enciende todo esto:", "Qué se activa", "Activar DskMode", "Desactivar DskMode", "DskMode está activo", "DskMode está apagado", "Mostrar el asistente", "Apagado, en la pantalla principal se ven las ondas de voz. Si lo prendes, el asistente aparece como siempre.", "DskMode te devolvió", "No hay internet", "Elige una red WiFi para conectar. Si vuelve internet, por WiFi o por datos, esta pantalla se cierra sola.", "Redes WiFi", "Buscar", "El WiFi está apagado. Enciéndelo para ver las redes.", "Abrir WiFi", "Hace falta permiso para ver las redes cercanas.", "No encontré redes. Toca Buscar para intentarlo otra vez.", "Conectando…", "Red con clave", "Escribe la clave de esta red.", "Cancelar", "Conectar", "No pude conectar a esa red. Revisa la clave e inténtalo otra vez.", "Señal débil", "Señal media", "Buena señal", "Señal fuerte");
    private static final DskTexts en = new DskTexts("DskMode", "Desktop assistant", "DskMode", "This mode turns the phone into a desktop assistant. You turn it on and off yourself in Settings.", "Got it", CollectionsKt.listOf(new DskItem[]{new DskItem("Voice wake", "The assistant hears its name and opens the call. The home microphone stays on, unless you mute it."), new DskItem("Voice waves", "On the main screen the assistant stays hidden and the voice waves stay there, active even when there is no call. If you turn on Show the assistant, it appears as usual."), new DskItem("Connecting tone", "When you say the name, a tone plays while the call connects."), new DskItem("Screen stays on", "The screen does not turn off from inactivity."), new DskItem("Time and date", "On the main screen, the time and date stay visible while this mode is on."), new DskItem("App stays open", "If the app closes, it opens again."), new DskItem("Comes back", "If you leave the app, it comes back right away, unless you are on a call. If the AI opened another app, it stays there. The appear-on-top permission is required. When it comes back, the top bar blinks red to show that DskMode brought you back."), new DskItem("Back to home", "If there is no call and 30 seconds pass without touching the screen, it returns to the main screen."), new DskItem("No internet", "If there is no internet, neither WiFi nor mobile data, it asks you to pick a WiFi network. If the connection returns, that screen closes.")}), "Turns the phone into a desktop assistant", "DskMode turns this phone into a desktop assistant: it stays in view, always ready and listening for your voice. Turning it on enables all of this:", "What turns on", "Turn on DskMode", "Turn off DskMode", "DskMode is on", "DskMode is off", "Show the assistant", "When this is off, the main screen shows the voice waves. If you turn it on, the assistant appears as usual.", "DskMode brought you back", "No internet", "Pick a WiFi network to connect. If internet comes back, over WiFi or mobile data, this screen closes by itself.", "WiFi networks", "Scan", "WiFi is off. Turn it on to see the networks.", "Open WiFi", "Permission is needed to see nearby networks.", "No networks found. Tap Scan to try again.", "Connecting…", "Password protected", "Enter the password for this network.", "Cancel", "Connect", "Could not join that network. Check the password and try again.", "Weak signal", "Fair signal", "Good signal", "Strong signal");
    private static final DskTexts hi = new DskTexts("DskMode", "डेस्कटॉप सहायक", "DskMode", "यह मोड फ़ोन को डेस्कटॉप सहायक बनाता है। आप इसे सेटिंग्स में खुद चालू और बंद करते हैं।", "समझ गया", CollectionsKt.listOf(new DskItem[]{new DskItem("आवाज़ से जागना", "सहायक अपना नाम सुनता है और कॉल खोलता है। होम का माइक्रोफ़ोन चालू रहता है, जब तक आप उसे बंद न करें।"), new DskItem("आवाज़ की लहरें", "मुख्य स्क्रीन पर सहायक छिपा रहता है और आवाज़ की लहरें दिखती हैं, कॉल न होने पर भी चालू। अगर सहायक दिखाएँ चालू करें, तो वह हमेशा की तरह दिखता है।"), new DskItem("जुड़ने का संकेत", "नाम कहने पर कॉल जुड़ने तक एक संकेत बजता है।"), new DskItem("स्क्रीन चालू", "निष्क्रियता से स्क्रीन बंद नहीं होती।"), new DskItem("समय और तारीख", "यह मोड चालू रहने पर मुख्य स्क्रीन पर समय और तारीख दिखते हैं।"), new DskItem("ऐप खुला रहता है", "ऐप बंद हो तो फिर खुल जाता है।"), new DskItem("वापस आता है", "ऐप से बाहर जाएँ तो वह तुरंत वापस आता है, जब तक कॉल न चल रही हो। अगर AI ने दूसरी ऐप खोली हो, तो वहीं रहता है। ऊपर दिखने की अनुमति चाहिए। लौटने पर ऊपर की पट्टी लाल चमकती है, ताकि पता चले कि DskMode ने वापस लाया।"), new DskItem("होम पर वापसी", "कॉल न हो और 30 सेकंड तक स्क्रीन न छुएँ, तो मुख्य स्क्रीन पर लौट आता है।"), new DskItem("इंटरनेट नहीं", "अगर WiFi या मोबाइल डेटा से इंटरनेट न हो, तो WiFi नेटवर्क चुनने को कहता है। कनेक्शन लौटते ही वह स्क्रीन हट जाती है।")}), "फ़ोन को डेस्कटॉप सहायक बनाता है", "DskMode इस फ़ोन को डेस्कटॉप सहायक बनाता है: यह सामने रहता है, हमेशा तैयार और आपकी आवाज़ सुनने के लिए। चालू करने पर यह सब चालू होता है:", "क्या चालू होता है", "DskMode चालू करें", "DskMode बंद करें", "DskMode चालू है", "DskMode बंद है", "सहायक दिखाएँ", "बंद रहने पर मुख्य स्क्रीन पर आवाज़ की लहरें दिखती हैं। चालू करने पर सहायक हमेशा की तरह दिखता है।", "DskMode आपको वापस लाया", "इंटरनेट नहीं है", "जुड़ने के लिए एक WiFi नेटवर्क चुनें। WiFi या मोबाइल डेटा से इंटरनेट लौटते ही यह स्क्रीन अपने आप बंद हो जाती है।", "WiFi नेटवर्क", "खोजें", "WiFi बंद है। नेटवर्क देखने के लिए इसे चालू करें।", "WiFi खोलें", "आसपास के नेटवर्क देखने के लिए अनुमति चाहिए।", "कोई नेटवर्क नहीं मिला। फिर कोशिश करने के लिए खोजें दबाएँ।", "जुड़ रहा है…", "पासवर्ड वाला नेटवर्क", "इस नेटवर्क का पासवर्ड लिखें।", "रद्द करें", "जुड़ें", "उस नेटवर्क से नहीं जुड़ सका। पासवर्ड जाँचें और फिर कोशिश करें।", "कमज़ोर सिग्नल", "मध्यम सिग्नल", "अच्छा सिग्नल", "तेज़ सिग्नल");

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBadge() {
        return this.badge;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getTurnOn() {
        return this.turnOn;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getTurnOff() {
        return this.turnOff;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getStateOn() {
        return this.stateOn;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getStateOff() {
        return this.stateOff;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getShowAssistant() {
        return this.showAssistant;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getShowAssistantNote() {
        return this.showAssistantNote;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getReturnedHint() {
        return this.returnedHint;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getWifiTitle() {
        return this.wifiTitle;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getWifiLead() {
        return this.wifiLead;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getWifiList() {
        return this.wifiList;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHint() {
        return this.hint;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getWifiRefresh() {
        return this.wifiRefresh;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getWifiOff() {
        return this.wifiOff;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getWifiOpen() {
        return this.wifiOpen;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getWifiNeedScan() {
        return this.wifiNeedScan;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getWifiEmpty() {
        return this.wifiEmpty;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getWifiJoining() {
        return this.wifiJoining;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getWifiLocked() {
        return this.wifiLocked;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final String getWifiPassword() {
        return this.wifiPassword;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final String getWifiCancel() {
        return this.wifiCancel;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final String getWifiJoin() {
        return this.wifiJoin;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getInfoTitle() {
        return this.infoTitle;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final String getWifiFail() {
        return this.wifiFail;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final String getWifiWeak() {
        return this.wifiWeak;
    }

    /* JADX INFO: renamed from: component32, reason: from getter */
    public final String getWifiFair() {
        return this.wifiFair;
    }

    /* JADX INFO: renamed from: component33, reason: from getter */
    public final String getWifiGood() {
        return this.wifiGood;
    }

    /* JADX INFO: renamed from: component34, reason: from getter */
    public final String getWifiStrong() {
        return this.wifiStrong;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getInfoLead() {
        return this.infoLead;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getInfoClose() {
        return this.infoClose;
    }

    public final List<DskItem> component6() {
        return this.items;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getMenuSub() {
        return this.menuSub;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getLead() {
        return this.lead;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getWhatTurnsOn() {
        return this.whatTurnsOn;
    }

    public final DskTexts copy(String badge, String hint, String infoTitle, String infoLead, String infoClose, List<DskItem> items, String menuSub, String lead, String whatTurnsOn, String turnOn, String turnOff, String stateOn, String stateOff, String showAssistant, String showAssistantNote, String returnedHint, String wifiTitle, String wifiLead, String wifiList, String wifiRefresh, String wifiOff, String wifiOpen, String wifiNeedScan, String wifiEmpty, String wifiJoining, String wifiLocked, String wifiPassword, String wifiCancel, String wifiJoin, String wifiFail, String wifiWeak, String wifiFair, String wifiGood, String wifiStrong) {
        Intrinsics.checkNotNullParameter(badge, "badge");
        Intrinsics.checkNotNullParameter(hint, "hint");
        Intrinsics.checkNotNullParameter(infoTitle, "infoTitle");
        Intrinsics.checkNotNullParameter(infoLead, "infoLead");
        Intrinsics.checkNotNullParameter(infoClose, "infoClose");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(menuSub, "menuSub");
        Intrinsics.checkNotNullParameter(lead, "lead");
        Intrinsics.checkNotNullParameter(whatTurnsOn, "whatTurnsOn");
        Intrinsics.checkNotNullParameter(turnOn, "turnOn");
        Intrinsics.checkNotNullParameter(turnOff, "turnOff");
        Intrinsics.checkNotNullParameter(stateOn, "stateOn");
        Intrinsics.checkNotNullParameter(stateOff, "stateOff");
        Intrinsics.checkNotNullParameter(showAssistant, "showAssistant");
        Intrinsics.checkNotNullParameter(showAssistantNote, "showAssistantNote");
        Intrinsics.checkNotNullParameter(returnedHint, "returnedHint");
        Intrinsics.checkNotNullParameter(wifiTitle, "wifiTitle");
        Intrinsics.checkNotNullParameter(wifiLead, "wifiLead");
        Intrinsics.checkNotNullParameter(wifiList, "wifiList");
        Intrinsics.checkNotNullParameter(wifiRefresh, "wifiRefresh");
        Intrinsics.checkNotNullParameter(wifiOff, "wifiOff");
        Intrinsics.checkNotNullParameter(wifiOpen, "wifiOpen");
        Intrinsics.checkNotNullParameter(wifiNeedScan, "wifiNeedScan");
        Intrinsics.checkNotNullParameter(wifiEmpty, "wifiEmpty");
        Intrinsics.checkNotNullParameter(wifiJoining, "wifiJoining");
        Intrinsics.checkNotNullParameter(wifiLocked, "wifiLocked");
        Intrinsics.checkNotNullParameter(wifiPassword, "wifiPassword");
        Intrinsics.checkNotNullParameter(wifiCancel, "wifiCancel");
        Intrinsics.checkNotNullParameter(wifiJoin, "wifiJoin");
        Intrinsics.checkNotNullParameter(wifiFail, "wifiFail");
        Intrinsics.checkNotNullParameter(wifiWeak, "wifiWeak");
        Intrinsics.checkNotNullParameter(wifiFair, "wifiFair");
        Intrinsics.checkNotNullParameter(wifiGood, "wifiGood");
        Intrinsics.checkNotNullParameter(wifiStrong, "wifiStrong");
        return new DskTexts(badge, hint, infoTitle, infoLead, infoClose, items, menuSub, lead, whatTurnsOn, turnOn, turnOff, stateOn, stateOff, showAssistant, showAssistantNote, returnedHint, wifiTitle, wifiLead, wifiList, wifiRefresh, wifiOff, wifiOpen, wifiNeedScan, wifiEmpty, wifiJoining, wifiLocked, wifiPassword, wifiCancel, wifiJoin, wifiFail, wifiWeak, wifiFair, wifiGood, wifiStrong);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DskTexts)) {
            return false;
        }
        DskTexts dskTexts = (DskTexts) other;
        return Intrinsics.areEqual(this.badge, dskTexts.badge) && Intrinsics.areEqual(this.hint, dskTexts.hint) && Intrinsics.areEqual(this.infoTitle, dskTexts.infoTitle) && Intrinsics.areEqual(this.infoLead, dskTexts.infoLead) && Intrinsics.areEqual(this.infoClose, dskTexts.infoClose) && Intrinsics.areEqual(this.items, dskTexts.items) && Intrinsics.areEqual(this.menuSub, dskTexts.menuSub) && Intrinsics.areEqual(this.lead, dskTexts.lead) && Intrinsics.areEqual(this.whatTurnsOn, dskTexts.whatTurnsOn) && Intrinsics.areEqual(this.turnOn, dskTexts.turnOn) && Intrinsics.areEqual(this.turnOff, dskTexts.turnOff) && Intrinsics.areEqual(this.stateOn, dskTexts.stateOn) && Intrinsics.areEqual(this.stateOff, dskTexts.stateOff) && Intrinsics.areEqual(this.showAssistant, dskTexts.showAssistant) && Intrinsics.areEqual(this.showAssistantNote, dskTexts.showAssistantNote) && Intrinsics.areEqual(this.returnedHint, dskTexts.returnedHint) && Intrinsics.areEqual(this.wifiTitle, dskTexts.wifiTitle) && Intrinsics.areEqual(this.wifiLead, dskTexts.wifiLead) && Intrinsics.areEqual(this.wifiList, dskTexts.wifiList) && Intrinsics.areEqual(this.wifiRefresh, dskTexts.wifiRefresh) && Intrinsics.areEqual(this.wifiOff, dskTexts.wifiOff) && Intrinsics.areEqual(this.wifiOpen, dskTexts.wifiOpen) && Intrinsics.areEqual(this.wifiNeedScan, dskTexts.wifiNeedScan) && Intrinsics.areEqual(this.wifiEmpty, dskTexts.wifiEmpty) && Intrinsics.areEqual(this.wifiJoining, dskTexts.wifiJoining) && Intrinsics.areEqual(this.wifiLocked, dskTexts.wifiLocked) && Intrinsics.areEqual(this.wifiPassword, dskTexts.wifiPassword) && Intrinsics.areEqual(this.wifiCancel, dskTexts.wifiCancel) && Intrinsics.areEqual(this.wifiJoin, dskTexts.wifiJoin) && Intrinsics.areEqual(this.wifiFail, dskTexts.wifiFail) && Intrinsics.areEqual(this.wifiWeak, dskTexts.wifiWeak) && Intrinsics.areEqual(this.wifiFair, dskTexts.wifiFair) && Intrinsics.areEqual(this.wifiGood, dskTexts.wifiGood) && Intrinsics.areEqual(this.wifiStrong, dskTexts.wifiStrong);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((this.badge.hashCode() * 31) + this.hint.hashCode()) * 31) + this.infoTitle.hashCode()) * 31) + this.infoLead.hashCode()) * 31) + this.infoClose.hashCode()) * 31) + this.items.hashCode()) * 31) + this.menuSub.hashCode()) * 31) + this.lead.hashCode()) * 31) + this.whatTurnsOn.hashCode()) * 31) + this.turnOn.hashCode()) * 31) + this.turnOff.hashCode()) * 31) + this.stateOn.hashCode()) * 31) + this.stateOff.hashCode()) * 31) + this.showAssistant.hashCode()) * 31) + this.showAssistantNote.hashCode()) * 31) + this.returnedHint.hashCode()) * 31) + this.wifiTitle.hashCode()) * 31) + this.wifiLead.hashCode()) * 31) + this.wifiList.hashCode()) * 31) + this.wifiRefresh.hashCode()) * 31) + this.wifiOff.hashCode()) * 31) + this.wifiOpen.hashCode()) * 31) + this.wifiNeedScan.hashCode()) * 31) + this.wifiEmpty.hashCode()) * 31) + this.wifiJoining.hashCode()) * 31) + this.wifiLocked.hashCode()) * 31) + this.wifiPassword.hashCode()) * 31) + this.wifiCancel.hashCode()) * 31) + this.wifiJoin.hashCode()) * 31) + this.wifiFail.hashCode()) * 31) + this.wifiWeak.hashCode()) * 31) + this.wifiFair.hashCode()) * 31) + this.wifiGood.hashCode()) * 31) + this.wifiStrong.hashCode();
    }

    public String toString() {
        return "DskTexts(badge=" + this.badge + ", hint=" + this.hint + ", infoTitle=" + this.infoTitle + ", infoLead=" + this.infoLead + ", infoClose=" + this.infoClose + ", items=" + this.items + ", menuSub=" + this.menuSub + ", lead=" + this.lead + ", whatTurnsOn=" + this.whatTurnsOn + ", turnOn=" + this.turnOn + ", turnOff=" + this.turnOff + ", stateOn=" + this.stateOn + ", stateOff=" + this.stateOff + ", showAssistant=" + this.showAssistant + ", showAssistantNote=" + this.showAssistantNote + ", returnedHint=" + this.returnedHint + ", wifiTitle=" + this.wifiTitle + ", wifiLead=" + this.wifiLead + ", wifiList=" + this.wifiList + ", wifiRefresh=" + this.wifiRefresh + ", wifiOff=" + this.wifiOff + ", wifiOpen=" + this.wifiOpen + ", wifiNeedScan=" + this.wifiNeedScan + ", wifiEmpty=" + this.wifiEmpty + ", wifiJoining=" + this.wifiJoining + ", wifiLocked=" + this.wifiLocked + ", wifiPassword=" + this.wifiPassword + ", wifiCancel=" + this.wifiCancel + ", wifiJoin=" + this.wifiJoin + ", wifiFail=" + this.wifiFail + ", wifiWeak=" + this.wifiWeak + ", wifiFair=" + this.wifiFair + ", wifiGood=" + this.wifiGood + ", wifiStrong=" + this.wifiStrong + ")";
    }

    public DskTexts(String badge, String hint, String infoTitle, String infoLead, String infoClose, List<DskItem> list, String menuSub, String lead, String whatTurnsOn, String turnOn, String turnOff, String stateOn, String stateOff, String showAssistant, String showAssistantNote, String returnedHint, String wifiTitle, String wifiLead, String wifiList, String wifiRefresh, String wifiOff, String wifiOpen, String wifiNeedScan, String wifiEmpty, String wifiJoining, String wifiLocked, String wifiPassword, String wifiCancel, String wifiJoin, String wifiFail, String wifiWeak, String wifiFair, String wifiGood, String wifiStrong) {
        Intrinsics.checkNotNullParameter(badge, "badge");
        Intrinsics.checkNotNullParameter(hint, "hint");
        Intrinsics.checkNotNullParameter(infoTitle, "infoTitle");
        Intrinsics.checkNotNullParameter(infoLead, "infoLead");
        Intrinsics.checkNotNullParameter(infoClose, "infoClose");
        Intrinsics.checkNotNullParameter(list, "items");
        Intrinsics.checkNotNullParameter(menuSub, "menuSub");
        Intrinsics.checkNotNullParameter(lead, "lead");
        Intrinsics.checkNotNullParameter(whatTurnsOn, "whatTurnsOn");
        Intrinsics.checkNotNullParameter(turnOn, "turnOn");
        Intrinsics.checkNotNullParameter(turnOff, "turnOff");
        Intrinsics.checkNotNullParameter(stateOn, "stateOn");
        Intrinsics.checkNotNullParameter(stateOff, "stateOff");
        Intrinsics.checkNotNullParameter(showAssistant, "showAssistant");
        Intrinsics.checkNotNullParameter(showAssistantNote, "showAssistantNote");
        Intrinsics.checkNotNullParameter(returnedHint, "returnedHint");
        Intrinsics.checkNotNullParameter(wifiTitle, "wifiTitle");
        Intrinsics.checkNotNullParameter(wifiLead, "wifiLead");
        Intrinsics.checkNotNullParameter(wifiList, "wifiList");
        Intrinsics.checkNotNullParameter(wifiRefresh, "wifiRefresh");
        Intrinsics.checkNotNullParameter(wifiOff, "wifiOff");
        Intrinsics.checkNotNullParameter(wifiOpen, "wifiOpen");
        Intrinsics.checkNotNullParameter(wifiNeedScan, "wifiNeedScan");
        Intrinsics.checkNotNullParameter(wifiEmpty, "wifiEmpty");
        Intrinsics.checkNotNullParameter(wifiJoining, "wifiJoining");
        Intrinsics.checkNotNullParameter(wifiLocked, "wifiLocked");
        Intrinsics.checkNotNullParameter(wifiPassword, "wifiPassword");
        Intrinsics.checkNotNullParameter(wifiCancel, "wifiCancel");
        Intrinsics.checkNotNullParameter(wifiJoin, "wifiJoin");
        Intrinsics.checkNotNullParameter(wifiFail, "wifiFail");
        Intrinsics.checkNotNullParameter(wifiWeak, "wifiWeak");
        Intrinsics.checkNotNullParameter(wifiFair, "wifiFair");
        Intrinsics.checkNotNullParameter(wifiGood, "wifiGood");
        Intrinsics.checkNotNullParameter(wifiStrong, "wifiStrong");
        this.badge = badge;
        this.hint = hint;
        this.infoTitle = infoTitle;
        this.infoLead = infoLead;
        this.infoClose = infoClose;
        this.items = list;
        this.menuSub = menuSub;
        this.lead = lead;
        this.whatTurnsOn = whatTurnsOn;
        this.turnOn = turnOn;
        this.turnOff = turnOff;
        this.stateOn = stateOn;
        this.stateOff = stateOff;
        this.showAssistant = showAssistant;
        this.showAssistantNote = showAssistantNote;
        this.returnedHint = returnedHint;
        this.wifiTitle = wifiTitle;
        this.wifiLead = wifiLead;
        this.wifiList = wifiList;
        this.wifiRefresh = wifiRefresh;
        this.wifiOff = wifiOff;
        this.wifiOpen = wifiOpen;
        this.wifiNeedScan = wifiNeedScan;
        this.wifiEmpty = wifiEmpty;
        this.wifiJoining = wifiJoining;
        this.wifiLocked = wifiLocked;
        this.wifiPassword = wifiPassword;
        this.wifiCancel = wifiCancel;
        this.wifiJoin = wifiJoin;
        this.wifiFail = wifiFail;
        this.wifiWeak = wifiWeak;
        this.wifiFair = wifiFair;
        this.wifiGood = wifiGood;
        this.wifiStrong = wifiStrong;
    }

    public final String getBadge() {
        return this.badge;
    }

    public final String getHint() {
        return this.hint;
    }

    public final String getInfoTitle() {
        return this.infoTitle;
    }

    public final String getInfoLead() {
        return this.infoLead;
    }

    public final String getInfoClose() {
        return this.infoClose;
    }

    public final List<DskItem> getItems() {
        return this.items;
    }

    public final String getMenuSub() {
        return this.menuSub;
    }

    public final String getLead() {
        return this.lead;
    }

    public final String getWhatTurnsOn() {
        return this.whatTurnsOn;
    }

    public final String getTurnOn() {
        return this.turnOn;
    }

    public final String getTurnOff() {
        return this.turnOff;
    }

    public final String getStateOn() {
        return this.stateOn;
    }

    public final String getStateOff() {
        return this.stateOff;
    }

    public final String getShowAssistant() {
        return this.showAssistant;
    }

    public final String getShowAssistantNote() {
        return this.showAssistantNote;
    }

    public final String getReturnedHint() {
        return this.returnedHint;
    }

    public final String getWifiTitle() {
        return this.wifiTitle;
    }

    public final String getWifiLead() {
        return this.wifiLead;
    }

    public final String getWifiList() {
        return this.wifiList;
    }

    public final String getWifiRefresh() {
        return this.wifiRefresh;
    }

    public final String getWifiOff() {
        return this.wifiOff;
    }

    public final String getWifiOpen() {
        return this.wifiOpen;
    }

    public final String getWifiNeedScan() {
        return this.wifiNeedScan;
    }

    public final String getWifiEmpty() {
        return this.wifiEmpty;
    }

    public final String getWifiJoining() {
        return this.wifiJoining;
    }

    public final String getWifiLocked() {
        return this.wifiLocked;
    }

    public final String getWifiPassword() {
        return this.wifiPassword;
    }

    public final String getWifiCancel() {
        return this.wifiCancel;
    }

    public final String getWifiJoin() {
        return this.wifiJoin;
    }

    public final String getWifiFail() {
        return this.wifiFail;
    }

    public final String getWifiWeak() {
        return this.wifiWeak;
    }

    public final String getWifiFair() {
        return this.wifiFair;
    }

    public final String getWifiGood() {
        return this.wifiGood;
    }

    public final String getWifiStrong() {
        return this.wifiStrong;
    }

    public final String wifiSignal(int level) {
        switch (level) {
            case 1:
                return this.wifiFair;
            case 2:
                return this.wifiGood;
            case 3:
                return this.wifiStrong;
            default:
                return this.wifiWeak;
        }
    }

    /* JADX INFO: compiled from: DskTexts.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/dino/prueba/DskTexts$Companion;", "", "()V", "en", "Lcom/dino/prueba/DskTexts;", "es", "hi", "of", "lang", "", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final DskTexts of(String lang) {
            Intrinsics.checkNotNullParameter(lang, "lang");
            if (Intrinsics.areEqual(lang, "en")) {
                return DskTexts.en;
            }
            return Intrinsics.areEqual(lang, "hi") ? DskTexts.hi : DskTexts.es;
        }
    }
}
