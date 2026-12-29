package com.dino.prueba;

import android.content.Context;
import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: UserStore.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b!\b\u0007\u0018\u0000 W2\u00020\u0001:\u0007VWXYZ[\\B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u000eJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J\u0006\u0010\u0013\u001a\u00020\u0014J\u0010\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0011H\u0002J\u0010\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J:\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0018\u0010\u0019\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u001b0\u001a2\u0006\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u0011H\u0002J2\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0018\u0010\u0019\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u001b0\u001a2\u0006\u0010\u001f\u001a\u00020\u0011H\u0002J\u0006\u0010 \u001a\u00020\u0011J\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u001aJ\u000e\u0010#\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u0011J\u0006\u0010%\u001a\u00020\u0014J\u0006\u0010&\u001a\u00020\u0011J\u0006\u0010'\u001a\u00020\u000eJ\u0006\u0010(\u001a\u00020\u0011J\u0006\u0010)\u001a\u00020\u0011J2\u0010*\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0018\u0010\u0019\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u001b0\u001a2\u0006\u0010+\u001a\u00020\u0011H\u0002J \u0010,\u001a\u0014\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0\u001a0\u001b2\u0006\u0010$\u001a\u00020\u0011J\u0006\u0010.\u001a\u00020/J\u0006\u00100\u001a\u000201J\u0010\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\tH\u0002J\u0006\u00105\u001a\u000206J\u0006\u00107\u001a\u00020\u000eJ\u0006\u00108\u001a\u00020\u000eJ\u0006\u00109\u001a\u00020\u0014J\u0006\u0010:\u001a\u00020\u000eJ\u0006\u0010;\u001a\u00020<J\u000e\u0010=\u001a\u00020\u00142\u0006\u0010>\u001a\u00020\u000eJ\u000e\u0010?\u001a\u00020\u00142\u0006\u0010>\u001a\u00020\u000eJ\u0018\u0010@\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010>\u001a\u00020\u000eH\u0002J\u000e\u0010A\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u0011J\u000e\u0010B\u001a\u00020\u00142\u0006\u0010C\u001a\u000201J\u000e\u0010D\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u0011J\u000e\u0010E\u001a\u00020\u00142\u0006\u0010F\u001a\u00020\u0011J8\u0010G\u001a\u00020\u00142\u0006\u0010H\u001a\u00020\u00112\u0006\u0010I\u001a\u00020\u00112\u0006\u0010J\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\u00112\u0006\u0010K\u001a\u00020\u00112\b\b\u0002\u0010L\u001a\u00020\u0011J\u000e\u0010M\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020<J\u0006\u0010N\u001a\u00020\u0014J\u0018\u0010O\u001a\u00020\u00142\u0006\u00104\u001a\u00020\t2\u0006\u0010P\u001a\u00020\u0011H\u0002J$\u0010Q\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u00112\u0006\u0010R\u001a\u00020\u00112\f\u0010S\u001a\b\u0012\u0004\u0012\u00020-0\u001aJ\u000e\u0010T\u001a\u00020\u00142\u0006\u0010U\u001a\u00020/R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006]"}, d2 = {"Lcom/dino/prueba/UserStore;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "appContext", "getAppContext", "()Landroid/content/Context;", "chatsDir", "Ljava/io/File;", "keysFile", "prefsFile", "root", "alertaRed", "", "alertaTareas", "callModel", "", "value", "finishSetup", "", "flagOn", "key", "isYes", "keepOrLowest", "options", "", "Lkotlin/Pair;", "blankFallback", "lowest", "keepOrStrongest", "strongest", "language", "listChats", "Lcom/dino/prueba/UserStore$ChatSummary;", "marcarRegistroListo", "id", "markSetupOpen", "mascot", "needsSetup", "newChatId", "permissionStamp", "pick", "fallback", "readChat", "Lcom/dino/prueba/UserStore$StoredLine;", "readKeys", "Lcom/dino/prueba/UserStore$Keys;", "readLook", "Lcom/dino/prueba/UserStore$Look;", "readObject", "Lorg/json/JSONObject;", "file", "registroDatos", "Lcom/dino/prueba/UserStore$RegistroDatos;", "registroEnFalse", "registroPendiente", "revokeSara", "saraActiva", "saraTrainAt", "", "saveAlertaRed", "on", "saveAlertaTareas", "saveFlag", "saveLanguage", "saveLook", "look", "saveMascot", "savePermissionStamp", "stamp", "saveRegistration", "name", "phone", "email", "phoneId", "registro", "saveSaraTrainAt", "stampSaraReplies", "writeAtomic", "text", "writeChat", "titulo", "lines", "writeKeys", "keys", "ChatSummary", "Companion", "Keys", "Look", "RegistroDatos", "StoredLine", "Voice", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class UserStore {
    public static final String DEFAULT_CALL = "gemini-live-1";
    public static final String DEFAULT_OPENAI = "gpt-5.6-luna";
    public static final String LOWEST_OPENAI = "gpt-5.6-luna";
    public static final String THINK38 = "gemini-3.8-live-extended-thinking";
    private final Context appContext;
    private final File chatsDir;
    private final File keysFile;
    private final File prefsFile;
    private final File root;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    public static final String DEFAULT_GEMINI = "gemini-3.5-flash";
    public static final String LOWEST_GEMINI = "gemini-3.5-flash-lite";
    private static final List<Pair<String, String>> GEMINI_MODELS = CollectionsKt.listOf(new Pair[]{TuplesKt.to("gemini-4-argon", "Gemini 4 Argon"), TuplesKt.to("gemini-3.8-flash", "Gemini 3.8 Flash"), TuplesKt.to("gemini-3.6-flash", "Gemini 3.6 Flash"), TuplesKt.to(DEFAULT_GEMINI, "Gemini 3.5 Flash"), TuplesKt.to(LOWEST_GEMINI, "Gemini 3.5 Flash-Lite"), TuplesKt.to("gemini-3.1-pro-preview", "Gemini 3.1 Pro")});
    private static final List<Pair<String, String>> OPENAI_MODELS = CollectionsKt.listOf(new Pair[]{TuplesKt.to("gpt-5.6-luna", "GPT-5.6 Luna"), TuplesKt.to("gpt-6-luna", "GPT-6 Luna"), TuplesKt.to("gpt-5.6-sol", "GPT-5.6 Sol"), TuplesKt.to("gpt-6.1-terra", "GPT-6.1 Terra"), TuplesKt.to("gpt-6.1-sol", "GPT-6.1 Sol"), TuplesKt.to("gpt-6-astra", "GPT-6 Astra")});
    private static final List<Pair<String, String>> CALL_MODELS = CollectionsKt.listOf(new Pair[]{TuplesKt.to("gemini-3.8-live-extended-thinking", "Gemini 3.8 Live · piensa más"), TuplesKt.to("gemini-live-1", "Gemini Live 1")});
    public static final String DEFAULT_OPENAI_CALL = "gpt-live-1.2";
    private static final List<Pair<String, String>> OPENAI_CALL_MODELS = CollectionsKt.listOf(TuplesKt.to(DEFAULT_OPENAI_CALL, "GPT-Live-1.2"));
    private static final List<Voice> GEMINI_VOICES = GeminiVoices.INSTANCE.getCLASSIC();
    private static final List<Voice> OPENAI_VOICES = CollectionsKt.listOf(new Voice[]{new Voice("marin", "mujer", "Natural"), new Voice("coral", "mujer", "Cálida"), new Voice("luciernaga", "mujer", "Natural"), new Voice("senda", "mujer", "Clara"), new Voice("calandria", "mujer", "Cálida"), new Voice("nira", "mujer", "Natural"), new Voice("cedar", "hombre", "Natural"), new Voice("echo", "hombre", "Clara"), new Voice("destello", "hombre", "Natural"), new Voice("lino", "hombre", "Clara"), new Voice("alloy", "ambos", "Neutra")});
    private static final Set<String> MASCOTS = SetsKt.setOf(new String[]{"dino", "luna", "panter", "atlas", "sara"});

    public UserStore(Context context) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.appContext = applicationContext;
        this.root = new File(context.getFilesDir(), "user");
        this.keysFile = new File(this.root, "claves.json");
        this.prefsFile = new File(this.root, "preferencias.json");
        this.chatsDir = new File(this.root, "chats");
        this.root.mkdirs();
        this.chatsDir.mkdirs();
        if (!this.keysFile.exists()) {
            writeKeys(new Keys("", "", "gemini", DEFAULT_GEMINI, "gpt-5.6-luna", "gemini-live-1", DEFAULT_OPENAI_CALL));
        }
        if (this.prefsFile.exists()) {
            return;
        }
        File file = this.prefsFile;
        String string = new JSONObject().put("mascota", "dino").put("idioma", "es").put("genero", "mujer").put("vozGemini", "Kore").put("vozOpenai", "marin").put("sensibilidad", "media").put("camara", "trasera").toString(2);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        FilesKt.writeText(file, string, Charsets.UTF_8);
    }

    public final Context getAppContext() {
        return this.appContext;
    }

    /* JADX INFO: compiled from: UserStore.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\nHÆ\u0003J\t\u0010\u001e\u001a\u00020\nHÆ\u0003JY\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001J\u0013\u0010 \u001a\u00020\n2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011¨\u0006%"}, d2 = {"Lcom/dino/prueba/UserStore$Look;", "", "genero", "", "vozGemini", "vozOpenai", "sensibilidad", "camara", "microfono", "activarVoz", "", "alPrender", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "getActivarVoz", "()Z", "getAlPrender", "getCamara", "()Ljava/lang/String;", "getGenero", "getMicrofono", "getSensibilidad", "getVozGemini", "getVozOpenai", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Look {
        public static final int $stable = 0;
        private final boolean activarVoz;
        private final boolean alPrender;
        private final String camara;
        private final String genero;
        private final String microfono;
        private final String sensibilidad;
        private final String vozGemini;
        private final String vozOpenai;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getGenero() {
            return this.genero;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getVozGemini() {
            return this.vozGemini;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getVozOpenai() {
            return this.vozOpenai;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getSensibilidad() {
            return this.sensibilidad;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getCamara() {
            return this.camara;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getMicrofono() {
            return this.microfono;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getActivarVoz() {
            return this.activarVoz;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final boolean getAlPrender() {
            return this.alPrender;
        }

        public final Look copy(String genero, String vozGemini, String vozOpenai, String sensibilidad, String camara, String microfono, boolean activarVoz, boolean alPrender) {
            Intrinsics.checkNotNullParameter(genero, "genero");
            Intrinsics.checkNotNullParameter(vozGemini, "vozGemini");
            Intrinsics.checkNotNullParameter(vozOpenai, "vozOpenai");
            Intrinsics.checkNotNullParameter(sensibilidad, "sensibilidad");
            Intrinsics.checkNotNullParameter(camara, "camara");
            Intrinsics.checkNotNullParameter(microfono, "microfono");
            return new Look(genero, vozGemini, vozOpenai, sensibilidad, camara, microfono, activarVoz, alPrender);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Look)) {
                return false;
            }
            Look look = (Look) other;
            return Intrinsics.areEqual(this.genero, look.genero) && Intrinsics.areEqual(this.vozGemini, look.vozGemini) && Intrinsics.areEqual(this.vozOpenai, look.vozOpenai) && Intrinsics.areEqual(this.sensibilidad, look.sensibilidad) && Intrinsics.areEqual(this.camara, look.camara) && Intrinsics.areEqual(this.microfono, look.microfono) && this.activarVoz == look.activarVoz && this.alPrender == look.alPrender;
        }

        public int hashCode() {
            return (((((((((((((this.genero.hashCode() * 31) + this.vozGemini.hashCode()) * 31) + this.vozOpenai.hashCode()) * 31) + this.sensibilidad.hashCode()) * 31) + this.camara.hashCode()) * 31) + this.microfono.hashCode()) * 31) + Boolean.hashCode(this.activarVoz)) * 31) + Boolean.hashCode(this.alPrender);
        }

        public String toString() {
            return "Look(genero=" + this.genero + ", vozGemini=" + this.vozGemini + ", vozOpenai=" + this.vozOpenai + ", sensibilidad=" + this.sensibilidad + ", camara=" + this.camara + ", microfono=" + this.microfono + ", activarVoz=" + this.activarVoz + ", alPrender=" + this.alPrender + ")";
        }

        public Look(String genero, String vozGemini, String vozOpenai, String sensibilidad, String camara, String microfono, boolean activarVoz, boolean alPrender) {
            Intrinsics.checkNotNullParameter(genero, "genero");
            Intrinsics.checkNotNullParameter(vozGemini, "vozGemini");
            Intrinsics.checkNotNullParameter(vozOpenai, "vozOpenai");
            Intrinsics.checkNotNullParameter(sensibilidad, "sensibilidad");
            Intrinsics.checkNotNullParameter(camara, "camara");
            Intrinsics.checkNotNullParameter(microfono, "microfono");
            this.genero = genero;
            this.vozGemini = vozGemini;
            this.vozOpenai = vozOpenai;
            this.sensibilidad = sensibilidad;
            this.camara = camara;
            this.microfono = microfono;
            this.activarVoz = activarVoz;
            this.alPrender = alPrender;
        }

        public /* synthetic */ Look(String str, String str2, String str3, String str4, String str5, String str6, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, str4, str5, (i & 32) != 0 ? "" : str6, (i & 64) != 0 ? false : z, (i & 128) != 0 ? false : z2);
        }

        public final String getGenero() {
            return this.genero;
        }

        public final String getVozGemini() {
            return this.vozGemini;
        }

        public final String getVozOpenai() {
            return this.vozOpenai;
        }

        public final String getSensibilidad() {
            return this.sensibilidad;
        }

        public final String getCamara() {
            return this.camara;
        }

        public final String getMicrofono() {
            return this.microfono;
        }

        public final boolean getActivarVoz() {
            return this.activarVoz;
        }

        public final boolean getAlPrender() {
            return this.alPrender;
        }
    }

    public final Look readLook() {
        String str;
        JSONObject stored = readObject(this.prefsFile);
        String gender = Intrinsics.areEqual(stored.optString("genero"), "hombre") ? "hombre" : "mujer";
        String openai = stored.optString("vozOpenai");
        String strOptString = stored.optString("vozGemini");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String gemini = kotlin.text.StringsKt.trim(strOptString).toString();
        String sensitivity = stored.optString("sensibilidad");
        String camera = stored.optString("camara");
        String strFallbackVoice = gemini;
        boolean z = false;
        if (kotlin.text.StringsKt.isBlank(strFallbackVoice)) {
            strFallbackVoice = INSTANCE.fallbackVoice(false, gender);
        }
        String str2 = strFallbackVoice;
        Iterable $this$any$iv = OPENAI_VOICES;
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            Iterator it = $this$any$iv.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object element$iv = it.next();
                    Voice it2 = (Voice) element$iv;
                    if (Intrinsics.areEqual(it2.getId(), openai)) {
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
        }
        String strFallbackVoice2 = z ? openai : INSTANCE.fallbackVoice(true, gender);
        Intrinsics.checkNotNull(strFallbackVoice2);
        if (Intrinsics.areEqual(sensitivity, "baja") || Intrinsics.areEqual(sensitivity, "alta")) {
            Intrinsics.checkNotNull(sensitivity);
            str = sensitivity;
        } else {
            str = "media";
        }
        String str3 = camera;
        if (kotlin.text.StringsKt.isBlank(str3)) {
            str3 = "trasera";
        }
        Intrinsics.checkNotNullExpressionValue(str3, "ifBlank(...)");
        String str4 = str3;
        String strOptString2 = stored.optString("microfono");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        return new Look(gender, str2, strFallbackVoice2, str, str4, kotlin.text.StringsKt.trim(strOptString2).toString(), stored.optBoolean("activarVoz", false), stored.optBoolean("alPrender", false));
    }

    public final void saveLook(Look look) throws JSONException {
        Intrinsics.checkNotNullParameter(look, "look");
        JSONObject current = readObject(this.prefsFile);
        String gender = Intrinsics.areEqual(look.getGenero(), "hombre") ? "hombre" : "mujer";
        current.put("genero", gender);
        String string = kotlin.text.StringsKt.trim(look.getVozGemini()).toString();
        boolean z = false;
        if (kotlin.text.StringsKt.isBlank(string)) {
            string = INSTANCE.fallbackVoice(false, gender);
        }
        current.put("vozGemini", string);
        Iterable $this$any$iv = OPENAI_VOICES;
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            for (Object element$iv : $this$any$iv) {
                Voice it = (Voice) element$iv;
                if (Intrinsics.areEqual(it.getId(), look.getVozOpenai())) {
                    z = true;
                    break;
                }
            }
        }
        current.put("vozOpenai", z ? look.getVozOpenai() : INSTANCE.fallbackVoice(true, gender));
        current.put("sensibilidad", (Intrinsics.areEqual(look.getSensibilidad(), "baja") || Intrinsics.areEqual(look.getSensibilidad(), "alta")) ? look.getSensibilidad() : "media");
        String camara = look.getCamara();
        if (kotlin.text.StringsKt.isBlank(camara)) {
            camara = "trasera";
        }
        current.put("camara", camara);
        current.put("microfono", kotlin.text.StringsKt.trim(look.getMicrofono()).toString());
        current.put("activarVoz", look.getActivarVoz());
        current.put("alPrender", look.getAlPrender());
        File file = this.prefsFile;
        String string2 = current.toString(2);
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        writeAtomic(file, string2);
    }

    /* JADX INFO: compiled from: UserStore.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JO\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006!"}, d2 = {"Lcom/dino/prueba/UserStore$Keys;", "", "gemini", "", "openai", "activa", "modeloGemini", "modeloOpenai", "modeloLlamada", "modeloLlamadaOpenai", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getActiva", "()Ljava/lang/String;", "getGemini", "getModeloGemini", "getModeloLlamada", "getModeloLlamadaOpenai", "getModeloOpenai", "getOpenai", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Keys {
        public static final int $stable = 0;
        private final String activa;
        private final String gemini;
        private final String modeloGemini;
        private final String modeloLlamada;
        private final String modeloLlamadaOpenai;
        private final String modeloOpenai;
        private final String openai;

        public static /* synthetic */ Keys copy$default(Keys keys, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
            if ((i & 1) != 0) {
                str = keys.gemini;
            }
            if ((i & 2) != 0) {
                str2 = keys.openai;
            }
            String str8 = str2;
            if ((i & 4) != 0) {
                str3 = keys.activa;
            }
            String str9 = str3;
            if ((i & 8) != 0) {
                str4 = keys.modeloGemini;
            }
            String str10 = str4;
            if ((i & 16) != 0) {
                str5 = keys.modeloOpenai;
            }
            String str11 = str5;
            if ((i & 32) != 0) {
                str6 = keys.modeloLlamada;
            }
            String str12 = str6;
            if ((i & 64) != 0) {
                str7 = keys.modeloLlamadaOpenai;
            }
            return keys.copy(str, str8, str9, str10, str11, str12, str7);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getGemini() {
            return this.gemini;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getOpenai() {
            return this.openai;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getActiva() {
            return this.activa;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getModeloGemini() {
            return this.modeloGemini;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getModeloOpenai() {
            return this.modeloOpenai;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getModeloLlamada() {
            return this.modeloLlamada;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getModeloLlamadaOpenai() {
            return this.modeloLlamadaOpenai;
        }

        public final Keys copy(String gemini, String openai, String activa, String modeloGemini, String modeloOpenai, String modeloLlamada, String modeloLlamadaOpenai) {
            Intrinsics.checkNotNullParameter(gemini, "gemini");
            Intrinsics.checkNotNullParameter(openai, "openai");
            Intrinsics.checkNotNullParameter(activa, "activa");
            Intrinsics.checkNotNullParameter(modeloGemini, "modeloGemini");
            Intrinsics.checkNotNullParameter(modeloOpenai, "modeloOpenai");
            Intrinsics.checkNotNullParameter(modeloLlamada, "modeloLlamada");
            Intrinsics.checkNotNullParameter(modeloLlamadaOpenai, "modeloLlamadaOpenai");
            return new Keys(gemini, openai, activa, modeloGemini, modeloOpenai, modeloLlamada, modeloLlamadaOpenai);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Keys)) {
                return false;
            }
            Keys keys = (Keys) other;
            return Intrinsics.areEqual(this.gemini, keys.gemini) && Intrinsics.areEqual(this.openai, keys.openai) && Intrinsics.areEqual(this.activa, keys.activa) && Intrinsics.areEqual(this.modeloGemini, keys.modeloGemini) && Intrinsics.areEqual(this.modeloOpenai, keys.modeloOpenai) && Intrinsics.areEqual(this.modeloLlamada, keys.modeloLlamada) && Intrinsics.areEqual(this.modeloLlamadaOpenai, keys.modeloLlamadaOpenai);
        }

        public int hashCode() {
            return (((((((((((this.gemini.hashCode() * 31) + this.openai.hashCode()) * 31) + this.activa.hashCode()) * 31) + this.modeloGemini.hashCode()) * 31) + this.modeloOpenai.hashCode()) * 31) + this.modeloLlamada.hashCode()) * 31) + this.modeloLlamadaOpenai.hashCode();
        }

        public String toString() {
            return "Keys(gemini=" + this.gemini + ", openai=" + this.openai + ", activa=" + this.activa + ", modeloGemini=" + this.modeloGemini + ", modeloOpenai=" + this.modeloOpenai + ", modeloLlamada=" + this.modeloLlamada + ", modeloLlamadaOpenai=" + this.modeloLlamadaOpenai + ")";
        }

        public Keys(String gemini, String openai, String activa, String modeloGemini, String modeloOpenai, String modeloLlamada, String modeloLlamadaOpenai) {
            Intrinsics.checkNotNullParameter(gemini, "gemini");
            Intrinsics.checkNotNullParameter(openai, "openai");
            Intrinsics.checkNotNullParameter(activa, "activa");
            Intrinsics.checkNotNullParameter(modeloGemini, "modeloGemini");
            Intrinsics.checkNotNullParameter(modeloOpenai, "modeloOpenai");
            Intrinsics.checkNotNullParameter(modeloLlamada, "modeloLlamada");
            Intrinsics.checkNotNullParameter(modeloLlamadaOpenai, "modeloLlamadaOpenai");
            this.gemini = gemini;
            this.openai = openai;
            this.activa = activa;
            this.modeloGemini = modeloGemini;
            this.modeloOpenai = modeloOpenai;
            this.modeloLlamada = modeloLlamada;
            this.modeloLlamadaOpenai = modeloLlamadaOpenai;
        }

        public final String getGemini() {
            return this.gemini;
        }

        public final String getOpenai() {
            return this.openai;
        }

        public final String getActiva() {
            return this.activa;
        }

        public final String getModeloGemini() {
            return this.modeloGemini;
        }

        public final String getModeloOpenai() {
            return this.modeloOpenai;
        }

        public final String getModeloLlamada() {
            return this.modeloLlamada;
        }

        public final String getModeloLlamadaOpenai() {
            return this.modeloLlamadaOpenai;
        }
    }

    /* JADX INFO: compiled from: UserStore.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/dino/prueba/UserStore$ChatSummary;", "", "id", "", "titulo", "actualizado", "", "(Ljava/lang/String;Ljava/lang/String;J)V", "getActualizado", "()J", "getId", "()Ljava/lang/String;", "getTitulo", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class ChatSummary {
        public static final int $stable = 0;
        private final long actualizado;
        private final String id;
        private final String titulo;

        public static /* synthetic */ ChatSummary copy$default(ChatSummary chatSummary, String str, String str2, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                str = chatSummary.id;
            }
            if ((i & 2) != 0) {
                str2 = chatSummary.titulo;
            }
            if ((i & 4) != 0) {
                j = chatSummary.actualizado;
            }
            return chatSummary.copy(str, str2, j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitulo() {
            return this.titulo;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getActualizado() {
            return this.actualizado;
        }

        public final ChatSummary copy(String id, String titulo, long actualizado) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(titulo, "titulo");
            return new ChatSummary(id, titulo, actualizado);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ChatSummary)) {
                return false;
            }
            ChatSummary chatSummary = (ChatSummary) other;
            return Intrinsics.areEqual(this.id, chatSummary.id) && Intrinsics.areEqual(this.titulo, chatSummary.titulo) && this.actualizado == chatSummary.actualizado;
        }

        public int hashCode() {
            return (((this.id.hashCode() * 31) + this.titulo.hashCode()) * 31) + Long.hashCode(this.actualizado);
        }

        public String toString() {
            return "ChatSummary(id=" + this.id + ", titulo=" + this.titulo + ", actualizado=" + this.actualizado + ")";
        }

        public ChatSummary(String id, String titulo, long actualizado) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(titulo, "titulo");
            this.id = id;
            this.titulo = titulo;
            this.actualizado = actualizado;
        }

        public final long getActualizado() {
            return this.actualizado;
        }

        public final String getId() {
            return this.id;
        }

        public final String getTitulo() {
            return this.titulo;
        }
    }

    /* JADX INFO: compiled from: UserStore.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/dino/prueba/UserStore$StoredLine;", "", "rol", "", "texto", "mascota", "imagen", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getImagen", "()Ljava/lang/String;", "getMascota", "getRol", "getTexto", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class StoredLine {
        public static final int $stable = 0;
        private final String imagen;
        private final String mascota;
        private final String rol;
        private final String texto;

        public static /* synthetic */ StoredLine copy$default(StoredLine storedLine, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = storedLine.rol;
            }
            if ((i & 2) != 0) {
                str2 = storedLine.texto;
            }
            if ((i & 4) != 0) {
                str3 = storedLine.mascota;
            }
            if ((i & 8) != 0) {
                str4 = storedLine.imagen;
            }
            return storedLine.copy(str, str2, str3, str4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getRol() {
            return this.rol;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTexto() {
            return this.texto;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getMascota() {
            return this.mascota;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getImagen() {
            return this.imagen;
        }

        public final StoredLine copy(String rol, String texto, String mascota, String imagen) {
            Intrinsics.checkNotNullParameter(rol, "rol");
            Intrinsics.checkNotNullParameter(texto, "texto");
            Intrinsics.checkNotNullParameter(mascota, "mascota");
            Intrinsics.checkNotNullParameter(imagen, "imagen");
            return new StoredLine(rol, texto, mascota, imagen);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StoredLine)) {
                return false;
            }
            StoredLine storedLine = (StoredLine) other;
            return Intrinsics.areEqual(this.rol, storedLine.rol) && Intrinsics.areEqual(this.texto, storedLine.texto) && Intrinsics.areEqual(this.mascota, storedLine.mascota) && Intrinsics.areEqual(this.imagen, storedLine.imagen);
        }

        public int hashCode() {
            return (((((this.rol.hashCode() * 31) + this.texto.hashCode()) * 31) + this.mascota.hashCode()) * 31) + this.imagen.hashCode();
        }

        public String toString() {
            return "StoredLine(rol=" + this.rol + ", texto=" + this.texto + ", mascota=" + this.mascota + ", imagen=" + this.imagen + ")";
        }

        public StoredLine(String rol, String texto, String mascota, String imagen) {
            Intrinsics.checkNotNullParameter(rol, "rol");
            Intrinsics.checkNotNullParameter(texto, "texto");
            Intrinsics.checkNotNullParameter(mascota, "mascota");
            Intrinsics.checkNotNullParameter(imagen, "imagen");
            this.rol = rol;
            this.texto = texto;
            this.mascota = mascota;
            this.imagen = imagen;
        }

        public /* synthetic */ StoredLine(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4);
        }

        public final String getImagen() {
            return this.imagen;
        }

        public final String getMascota() {
            return this.mascota;
        }

        public final String getRol() {
            return this.rol;
        }

        public final String getTexto() {
            return this.texto;
        }
    }

    public final Keys readKeys() throws JSONException {
        JSONObject stored = readObject(this.keysFile);
        String activa = "gemini";
        String strOptString = stored.optString("gemini");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String gemini = kotlin.text.StringsKt.trim(strOptString).toString();
        String strOptString2 = stored.optString("openai");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        String openai = kotlin.text.StringsKt.trim(strOptString2).toString();
        String strOptString3 = stored.optString("activa");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
        String activa2 = kotlin.text.StringsKt.trim(strOptString3).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(activa2, "toLowerCase(...)");
        if (!Intrinsics.areEqual(activa2, "gemini") && !Intrinsics.areEqual(activa2, "openai")) {
            if ((!kotlin.text.StringsKt.isBlank(openai)) && kotlin.text.StringsKt.isBlank(gemini)) {
                activa = "openai";
            }
        } else {
            activa = activa2;
        }
        String strOptString4 = stored.optString("modeloGemini");
        Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
        String strKeepOrLowest = keepOrLowest(strOptString4, GEMINI_MODELS, DEFAULT_GEMINI, LOWEST_GEMINI);
        String strOptString5 = stored.optString("modeloOpenai");
        Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
        String strKeepOrLowest2 = keepOrLowest(strOptString5, OPENAI_MODELS, "gpt-5.6-luna", "gpt-5.6-luna");
        String strOptString6 = stored.optString("modeloLlamada");
        Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
        String strCallModel = callModel(strOptString6);
        String strOptString7 = stored.optString("modeloLlamadaOpenai");
        Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
        Keys keys = new Keys(gemini, openai, activa, strKeepOrLowest, strKeepOrLowest2, strCallModel, keepOrStrongest(strOptString7, OPENAI_CALL_MODELS, DEFAULT_OPENAI_CALL));
        String strOptString8 = stored.optString("modeloGemini");
        Intrinsics.checkNotNullExpressionValue(strOptString8, "optString(...)");
        boolean geminiGone = (kotlin.text.StringsKt.isBlank(strOptString8) ^ true) && !Intrinsics.areEqual(stored.optString("modeloGemini"), keys.getModeloGemini());
        String strOptString9 = stored.optString("modeloOpenai");
        Intrinsics.checkNotNullExpressionValue(strOptString9, "optString(...)");
        boolean openaiGone = (kotlin.text.StringsKt.isBlank(strOptString9) ^ true) && !Intrinsics.areEqual(stored.optString("modeloOpenai"), keys.getModeloOpenai());
        String strOptString10 = stored.optString("modeloLlamada");
        Intrinsics.checkNotNullExpressionValue(strOptString10, "optString(...)");
        boolean callGone = (kotlin.text.StringsKt.isBlank(strOptString10) ^ true) && !Intrinsics.areEqual(stored.optString("modeloLlamada"), keys.getModeloLlamada());
        String strOptString11 = stored.optString("modeloLlamadaOpenai");
        Intrinsics.checkNotNullExpressionValue(strOptString11, "optString(...)");
        boolean openaiCallGone = (kotlin.text.StringsKt.isBlank(strOptString11) ^ true) && !Intrinsics.areEqual(stored.optString("modeloLlamadaOpenai"), keys.getModeloLlamadaOpenai());
        if (geminiGone || openaiGone || callGone || openaiCallGone) {
            writeKeys(keys);
        }
        return keys;
    }

    public final void writeKeys(Keys keys) throws JSONException {
        Intrinsics.checkNotNullParameter(keys, "keys");
        JSONObject data = new JSONObject().put("gemini", kotlin.text.StringsKt.trim(keys.getGemini()).toString()).put("openai", kotlin.text.StringsKt.trim(keys.getOpenai()).toString()).put("activa", Intrinsics.areEqual(keys.getActiva(), "openai") ? "openai" : "gemini").put("modeloGemini", keepOrLowest(keys.getModeloGemini(), GEMINI_MODELS, DEFAULT_GEMINI, LOWEST_GEMINI)).put("modeloOpenai", keepOrLowest(keys.getModeloOpenai(), OPENAI_MODELS, "gpt-5.6-luna", "gpt-5.6-luna")).put("modeloLlamada", callModel(keys.getModeloLlamada())).put("modeloLlamadaOpenai", keepOrStrongest(keys.getModeloLlamadaOpenai(), OPENAI_CALL_MODELS, DEFAULT_OPENAI_CALL));
        File file = this.keysFile;
        String string = data.toString(2);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        writeAtomic(file, string);
    }

    public final String mascot() {
        String id = readObject(this.prefsFile).optString("mascota");
        if (!MASCOTS.contains(id)) {
            return "dino";
        }
        Intrinsics.checkNotNull(id);
        return id;
    }

    public final boolean saraActiva() {
        JSONObject stored = readObject(this.prefsFile);
        if (Intrinsics.areEqual(mascot(), "sara")) {
            return true;
        }
        Set of = SetsKt.setOf(new String[]{"si", "true", "1"});
        String strOptString = stored.optString("saraActiva");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String lowerCase = kotlin.text.StringsKt.trim(strOptString).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return of.contains(lowerCase);
    }

    public final void saveMascot(String id) throws JSONException {
        Intrinsics.checkNotNullParameter(id, "id");
        JSONObject current = readObject(this.prefsFile);
        String strOptString = current.optString("mascota");
        if (kotlin.text.StringsKt.isBlank(strOptString)) {
            strOptString = "dino";
        }
        String before = strOptString;
        String chosen = MASCOTS.contains(id) ? id : "dino";
        if (Intrinsics.areEqual(chosen, "sara") && Intrinsics.areEqual(readKeys().getActiva(), "local")) {
            return;
        }
        current.put("mascota", chosen);
        if (Intrinsics.areEqual(chosen, "sara")) {
            current.put("saraActiva", "si");
        }
        File file = this.prefsFile;
        String string = current.toString(2);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        writeAtomic(file, string);
        if (Intrinsics.areEqual(before, "sara") && !Intrinsics.areEqual(chosen, "sara")) {
            SaraStore.INSTANCE.clear();
            stampSaraReplies();
        }
    }

    public final void revokeSara() throws JSONException {
        JSONObject current = readObject(this.prefsFile);
        String strOptString = current.optString("mascota");
        if (kotlin.text.StringsKt.isBlank(strOptString)) {
            strOptString = "dino";
        }
        String before = strOptString;
        current.put("saraActiva", "no");
        if (Intrinsics.areEqual(before, "sara")) {
            current.put("mascota", "dino");
        }
        File file = this.prefsFile;
        String string = current.toString(2);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        writeAtomic(file, string);
        if (Intrinsics.areEqual(before, "sara")) {
            SaraStore.INSTANCE.clear();
            stampSaraReplies();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean stampSaraReplies$lambda$9(File file) {
        Intrinsics.checkNotNull(file);
        return Intrinsics.areEqual(FilesKt.getExtension(file), "json");
    }

    public final void stampSaraReplies() throws JSONException {
        File[] files = this.chatsDir.listFiles(new FileFilter() { // from class: com.dino.prueba.UserStore$$ExternalSyntheticLambda0
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                return UserStore.stampSaraReplies$lambda$9(file);
            }
        });
        if (files == null) {
            return;
        }
        for (File file : files) {
            Intrinsics.checkNotNull(file);
            JSONObject data = readObject(file);
            JSONArray messages = data.optJSONArray("mensajes");
            if (messages != null) {
                boolean changed = false;
                int length = messages.length();
                for (int index = 0; index < length; index++) {
                    JSONObject item = messages.optJSONObject(index);
                    if (item != null && Intrinsics.areEqual(item.optString("rol"), "assistant")) {
                        String strOptString = item.optString("mascota");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        if (!(kotlin.text.StringsKt.trim(strOptString).toString().length() > 0)) {
                            item.put("mascota", "sara");
                            changed = true;
                        }
                    }
                }
                if (changed) {
                    String string = data.toString(2);
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    writeAtomic(file, string);
                }
            }
        }
    }

    public final long saraTrainAt() {
        return readObject(this.prefsFile).optLong("saraTrainAt");
    }

    public final void saveSaraTrainAt(long value) throws JSONException {
        JSONObject current = readObject(this.prefsFile);
        current.put("saraTrainAt", value);
        File file = this.prefsFile;
        String string = current.toString(2);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        writeAtomic(file, string);
    }

    public final String language() {
        Texts texts = Texts.INSTANCE;
        String strOptString = readObject(this.prefsFile).optString("idioma");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        return texts.asLang(strOptString);
    }

    public final void saveLanguage(String id) throws JSONException {
        Intrinsics.checkNotNullParameter(id, "id");
        JSONObject current = readObject(this.prefsFile);
        current.put("idioma", Texts.INSTANCE.asLang(id));
        File file = this.prefsFile;
        String string = current.toString(2);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        writeAtomic(file, string);
    }

    public final boolean alertaRed() {
        return flagOn("alertaRed");
    }

    public final boolean alertaTareas() {
        return flagOn("alertaTareas");
    }

    public final void saveAlertaRed(boolean on) throws JSONException {
        saveFlag("alertaRed", on);
    }

    public final void saveAlertaTareas(boolean on) throws JSONException {
        saveFlag("alertaTareas", on);
    }

    private final boolean flagOn(String key) {
        String strOptString = readObject(this.prefsFile).optString(key);
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String value = kotlin.text.StringsKt.trim(strOptString).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(value, "toLowerCase(...)");
        return !SetsKt.setOf(new String[]{"no", "false", "0"}).contains(value);
    }

    private final void saveFlag(String key, boolean on) throws JSONException {
        JSONObject current = readObject(this.prefsFile);
        current.put(key, on ? "si" : "no");
        File file = this.prefsFile;
        String string = current.toString(2);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        writeAtomic(file, string);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0047, code lost:
    
        if (r1.equals("1") == false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004a, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0035, code lost:
    
        if (r1.equals("true") != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x003e, code lost:
    
        if (r1.equals("si") == false) goto L15;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean needsSetup() throws org.json.JSONException {
        /*
            r6 = this;
            java.io.File r0 = r6.prefsFile
            org.json.JSONObject r0 = r6.readObject(r0)
            java.lang.String r1 = "configurado"
            java.lang.String r1 = r0.optString(r1)
            java.lang.String r2 = "optString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            java.lang.CharSequence r1 = kotlin.text.StringsKt.trim(r1)
            java.lang.String r1 = r1.toString()
            java.util.Locale r2 = java.util.Locale.ROOT
            java.lang.String r1 = r1.toLowerCase(r2)
            java.lang.String r2 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            int r2 = r1.hashCode()
            r3 = 0
            switch(r2) {
                case 49: goto L41;
                case 3670: goto L38;
                case 3569038: goto L2f;
                default: goto L2e;
            }
        L2e:
            goto L4b
        L2f:
            java.lang.String r2 = "true"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L2e
            goto L4a
        L38:
            java.lang.String r2 = "si"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L4a
            goto L2e
        L41:
            java.lang.String r2 = "1"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L4a
            goto L2e
        L4a:
            return r3
        L4b:
            java.lang.String r2 = "no"
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            r4 = 1
            if (r2 == 0) goto L55
            return r4
        L55:
            com.dino.prueba.UserStore$Keys r2 = r6.readKeys()
            java.lang.String r5 = r2.getGemini()
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            boolean r5 = kotlin.text.StringsKt.isBlank(r5)
            r5 = r5 ^ r4
            if (r5 != 0) goto L75
            java.lang.String r5 = r2.getOpenai()
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            boolean r5 = kotlin.text.StringsKt.isBlank(r5)
            r5 = r5 ^ r4
            if (r5 == 0) goto L74
            goto L75
        L74:
            return r4
        L75:
            r6.finishSetup()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.dino.prueba.UserStore.needsSetup():boolean");
    }

    public final void markSetupOpen() throws JSONException {
        JSONObject stored = readObject(this.prefsFile);
        String strOptString = stored.optString("configurado");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        if (!kotlin.text.StringsKt.isBlank(strOptString)) {
            return;
        }
        stored.put("configurado", "no");
        File file = this.prefsFile;
        String string = stored.toString(2);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        writeAtomic(file, string);
    }

    public final void finishSetup() throws JSONException {
        JSONObject current = readObject(this.prefsFile);
        current.put("configurado", "si");
        current.put("terminos", "si");
        File file = this.prefsFile;
        String string = current.toString(2);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        writeAtomic(file, string);
    }

    public final String permissionStamp() {
        String strOptString = readObject(this.prefsFile).optString("permisosActualizacion");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        return kotlin.text.StringsKt.trim(strOptString).toString();
    }

    public final void savePermissionStamp(String stamp) throws JSONException {
        Intrinsics.checkNotNullParameter(stamp, "stamp");
        JSONObject current = readObject(this.prefsFile);
        current.put("permisosActualizacion", kotlin.text.StringsKt.trim(stamp).toString());
        File file = this.prefsFile;
        String string = current.toString(2);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        writeAtomic(file, string);
    }

    public static /* synthetic */ void saveRegistration$default(UserStore userStore, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) throws JSONException {
        if ((i & 32) != 0) {
            str6 = "true";
        }
        userStore.saveRegistration(str, str2, str3, str4, str5, str6);
    }

    public final void saveRegistration(String name, String phone, String email, String id, String phoneId, String registro) throws JSONException {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(phoneId, "phoneId");
        Intrinsics.checkNotNullParameter(registro, "registro");
        JSONObject current = readObject(this.prefsFile);
        current.put("registroNombre", kotlin.text.StringsKt.take(kotlin.text.StringsKt.trim(name).toString(), 120));
        current.put("registroTelefono", kotlin.text.StringsKt.take(new Regex("\\s+").replace(phone, ""), 20));
        String lowerCase = kotlin.text.StringsKt.trim(email).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        current.put("registroCorreo", kotlin.text.StringsKt.take(lowerCase, 180));
        current.put("registroId", kotlin.text.StringsKt.take(kotlin.text.StringsKt.trim(id).toString(), 64));
        current.put("telefonoId", kotlin.text.StringsKt.take(kotlin.text.StringsKt.trim(phoneId).toString(), 128));
        Set of = SetsKt.setOf(new String[]{"true", "si", "1"});
        String lowerCase2 = kotlin.text.StringsKt.trim(registro).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        current.put("registro", of.contains(lowerCase2) ? "true" : "false");
        File file = this.prefsFile;
        String string = current.toString(2);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        writeAtomic(file, string);
    }

    public final boolean registroEnFalse() {
        String strOptString = readObject(this.prefsFile).optString("registro");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String lowerCase = kotlin.text.StringsKt.trim(strOptString).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return Intrinsics.areEqual(lowerCase, "false");
    }

    public final boolean registroPendiente() {
        JSONObject stored = readObject(this.prefsFile);
        String strOptString = stored.optString("registro");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String lowerCase = kotlin.text.StringsKt.trim(strOptString).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (!Intrinsics.areEqual(lowerCase, "false")) {
            return false;
        }
        String strOptString2 = stored.optString("registroNombre");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        String nombre = kotlin.text.StringsKt.trim(strOptString2).toString();
        String strOptString3 = stored.optString("registroTelefono");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
        String telefono = kotlin.text.StringsKt.trim(strOptString3).toString();
        String strOptString4 = stored.optString("registroCorreo");
        Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
        String correo = kotlin.text.StringsKt.trim(strOptString4).toString();
        return (kotlin.text.StringsKt.isBlank(nombre) ^ true) && (kotlin.text.StringsKt.isBlank(telefono) ^ true) && (kotlin.text.StringsKt.isBlank(correo) ^ true);
    }

    public final RegistroDatos registroDatos() {
        JSONObject stored = readObject(this.prefsFile);
        String strOptString = stored.optString("registroNombre");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String string = kotlin.text.StringsKt.trim(strOptString).toString();
        String strOptString2 = stored.optString("registroTelefono");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        String string2 = kotlin.text.StringsKt.trim(strOptString2).toString();
        String strOptString3 = stored.optString("registroCorreo");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
        String string3 = kotlin.text.StringsKt.trim(strOptString3).toString();
        String strOptString4 = stored.optString("telefonoId");
        Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
        return new RegistroDatos(string, string2, string3, kotlin.text.StringsKt.trim(strOptString4).toString());
    }

    public final void marcarRegistroListo(String id) throws JSONException {
        Intrinsics.checkNotNullParameter(id, "id");
        JSONObject current = readObject(this.prefsFile);
        current.put("registro", "true");
        if (!kotlin.text.StringsKt.isBlank(kotlin.text.StringsKt.trim(id).toString())) {
            current.put("registroId", kotlin.text.StringsKt.take(kotlin.text.StringsKt.trim(id).toString(), 64));
        }
        File file = this.prefsFile;
        String string = current.toString(2);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        writeAtomic(file, string);
    }

    /* JADX INFO: compiled from: UserStore.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/dino/prueba/UserStore$RegistroDatos;", "", "nombre", "", "telefono", "correo", "phoneId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCorreo", "()Ljava/lang/String;", "getNombre", "getPhoneId", "getTelefono", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class RegistroDatos {
        public static final int $stable = 0;
        private final String correo;
        private final String nombre;
        private final String phoneId;
        private final String telefono;

        public static /* synthetic */ RegistroDatos copy$default(RegistroDatos registroDatos, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = registroDatos.nombre;
            }
            if ((i & 2) != 0) {
                str2 = registroDatos.telefono;
            }
            if ((i & 4) != 0) {
                str3 = registroDatos.correo;
            }
            if ((i & 8) != 0) {
                str4 = registroDatos.phoneId;
            }
            return registroDatos.copy(str, str2, str3, str4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getNombre() {
            return this.nombre;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTelefono() {
            return this.telefono;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getCorreo() {
            return this.correo;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getPhoneId() {
            return this.phoneId;
        }

        public final RegistroDatos copy(String nombre, String telefono, String correo, String phoneId) {
            Intrinsics.checkNotNullParameter(nombre, "nombre");
            Intrinsics.checkNotNullParameter(telefono, "telefono");
            Intrinsics.checkNotNullParameter(correo, "correo");
            Intrinsics.checkNotNullParameter(phoneId, "phoneId");
            return new RegistroDatos(nombre, telefono, correo, phoneId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RegistroDatos)) {
                return false;
            }
            RegistroDatos registroDatos = (RegistroDatos) other;
            return Intrinsics.areEqual(this.nombre, registroDatos.nombre) && Intrinsics.areEqual(this.telefono, registroDatos.telefono) && Intrinsics.areEqual(this.correo, registroDatos.correo) && Intrinsics.areEqual(this.phoneId, registroDatos.phoneId);
        }

        public int hashCode() {
            return (((((this.nombre.hashCode() * 31) + this.telefono.hashCode()) * 31) + this.correo.hashCode()) * 31) + this.phoneId.hashCode();
        }

        public String toString() {
            return "RegistroDatos(nombre=" + this.nombre + ", telefono=" + this.telefono + ", correo=" + this.correo + ", phoneId=" + this.phoneId + ")";
        }

        public RegistroDatos(String nombre, String telefono, String correo, String phoneId) {
            Intrinsics.checkNotNullParameter(nombre, "nombre");
            Intrinsics.checkNotNullParameter(telefono, "telefono");
            Intrinsics.checkNotNullParameter(correo, "correo");
            Intrinsics.checkNotNullParameter(phoneId, "phoneId");
            this.nombre = nombre;
            this.telefono = telefono;
            this.correo = correo;
            this.phoneId = phoneId;
        }

        public final String getNombre() {
            return this.nombre;
        }

        public final String getTelefono() {
            return this.telefono;
        }

        public final String getCorreo() {
            return this.correo;
        }

        public final String getPhoneId() {
            return this.phoneId;
        }
    }

    private final boolean isYes(String value) {
        String clean = kotlin.text.StringsKt.trim(value).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(clean, "toLowerCase(...)");
        return Intrinsics.areEqual(clean, "si") || Intrinsics.areEqual(clean, "true") || Intrinsics.areEqual(clean, "1");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean listChats$lambda$10(File file) {
        Intrinsics.checkNotNull(file);
        return Intrinsics.areEqual(FilesKt.getExtension(file), "json");
    }

    public final List<ChatSummary> listChats() {
        ChatSummary chatSummary;
        UserStore userStore = this;
        File[] files = userStore.chatsDir.listFiles(new FileFilter() { // from class: com.dino.prueba.UserStore$$ExternalSyntheticLambda1
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                return UserStore.listChats$lambda$10(file);
            }
        });
        if (files == null) {
            return CollectionsKt.emptyList();
        }
        File[] fileArr = files;
        int $i$f$mapNotNull = 0;
        Collection destination$iv$iv = new ArrayList();
        File[] fileArr2 = fileArr;
        int $i$f$mapNotNullTo = 0;
        int length = fileArr2.length;
        int i = 0;
        while (i < length) {
            File file = fileArr2[i];
            Intrinsics.checkNotNull(file);
            File[] files2 = files;
            JSONObject data = userStore.readObject(file);
            String strOptString = data.optString("id");
            if (kotlin.text.StringsKt.isBlank(strOptString)) {
                strOptString = FilesKt.getNameWithoutExtension(file);
            }
            String id = strOptString;
            Intrinsics.checkNotNull(id);
            if (kotlin.text.StringsKt.isBlank(id)) {
                chatSummary = null;
            } else {
                String strOptString2 = data.optString("titulo");
                if (kotlin.text.StringsKt.isBlank(strOptString2)) {
                    strOptString2 = "Nueva conversación";
                }
                Intrinsics.checkNotNullExpressionValue(strOptString2, "ifBlank(...)");
                chatSummary = new ChatSummary(id, strOptString2, data.optLong("actualizado"));
            }
            if (chatSummary != null) {
                destination$iv$iv.add(chatSummary);
            }
            i++;
            userStore = this;
            files = files2;
            fileArr = fileArr;
            $i$f$mapNotNull = $i$f$mapNotNull;
            fileArr2 = fileArr2;
            $i$f$mapNotNullTo = $i$f$mapNotNullTo;
        }
        Iterable $this$sortedByDescending$iv = (List) destination$iv$iv;
        return CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: com.dino.prueba.UserStore$listChats$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                UserStore.ChatSummary it = (UserStore.ChatSummary) t2;
                UserStore.ChatSummary it2 = (UserStore.ChatSummary) t;
                return ComparisonsKt.compareValues(Long.valueOf(it.getActualizado()), Long.valueOf(it2.getActualizado()));
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:22:0x009c  */
    /* JADX WARN: Code duplicated, block: B:25:0x00ab  */
    /* JADX WARN: Instruction removed from duplicated block: B:22:0x009c, please report this as an issue */
    public final Pair<String, List<StoredLine>> readChat(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        JSONObject data = readObject(new File(this.chatsDir, id + ".json"));
        String strOptString = data.optString("titulo");
        if (kotlin.text.StringsKt.isBlank(strOptString)) {
            strOptString = "Nueva conversación";
        }
        String title = strOptString;
        JSONArray messages = data.optJSONArray("mensajes");
        if (messages == null) {
            messages = new JSONArray();
        }
        ArrayList lines = new ArrayList();
        int length = messages.length();
        for (int index = 0; index < length; index++) {
            JSONObject item = messages.optJSONObject(index);
            if (item != null) {
                String strOptString2 = item.optString("texto");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                String text = kotlin.text.StringsKt.trim(strOptString2).toString();
                String strOptString3 = item.optString("imagen");
                Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                String image = kotlin.text.StringsKt.trim(strOptString3).toString();
                if (!(text.length() == 0)) {
                    String role = Intrinsics.areEqual(item.optString("rol"), "assistant") ? "assistant" : "user";
                    String strOptString4 = item.optString("mascota");
                    Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                    String lowerCase = kotlin.text.StringsKt.trim(strOptString4).toString().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    lines.add(new StoredLine(role, text, lowerCase, image));
                } else if (!(image.length() == 0)) {
                    String role2 = Intrinsics.areEqual(item.optString("rol"), "assistant") ? "assistant" : "user";
                    String strOptString5 = item.optString("mascota");
                    Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
                    String lowerCase2 = kotlin.text.StringsKt.trim(strOptString5).toString().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    lines.add(new StoredLine(role2, text, lowerCase2, image));
                }
            }
        }
        return TuplesKt.to(title, lines);
    }

    public final void writeChat(String id, String titulo, List<StoredLine> lines) throws JSONException {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(titulo, "titulo");
        Intrinsics.checkNotNullParameter(lines, "lines");
        JSONArray messages = new JSONArray();
        Iterable $this$forEach$iv = CollectionsKt.takeLast(lines, 80);
        for (Object element$iv : $this$forEach$iv) {
            StoredLine line = (StoredLine) element$iv;
            if (!kotlin.text.StringsKt.isBlank(line.getTexto()) || !kotlin.text.StringsKt.isBlank(line.getImagen())) {
                JSONObject jSONObjectPut = new JSONObject().put("rol", Intrinsics.areEqual(line.getRol(), "assistant") ? "assistant" : "user");
                String strTake = kotlin.text.StringsKt.take(line.getTexto(), 8000);
                if (kotlin.text.StringsKt.isBlank(strTake)) {
                    strTake = " ";
                }
                JSONObject row = jSONObjectPut.put("texto", strTake);
                if (Intrinsics.areEqual(line.getRol(), "assistant") && (!kotlin.text.StringsKt.isBlank(line.getMascota()))) {
                    row.put("mascota", kotlin.text.StringsKt.take(line.getMascota(), 20));
                }
                if (!kotlin.text.StringsKt.isBlank(line.getImagen())) {
                    row.put("imagen", kotlin.text.StringsKt.take(line.getImagen(), 500));
                }
                messages.put(row);
            }
        }
        JSONObject jSONObjectPut2 = new JSONObject().put("id", id);
        String str = titulo;
        if (kotlin.text.StringsKt.isBlank(str)) {
            str = "Nueva conversación";
        }
        JSONObject data = jSONObjectPut2.put("titulo", kotlin.text.StringsKt.take(str, 80)).put("actualizado", System.currentTimeMillis()).put("mensajes", messages);
        File file = new File(this.chatsDir, id + ".json");
        String string = data.toString(2);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        writeAtomic(file, string);
    }

    public final String newChatId() {
        return String.valueOf(System.currentTimeMillis());
    }

    private final JSONObject readObject(File file) {
        try {
            return !file.exists() ? new JSONObject() : new JSONObject(FilesKt.readText(file, Charsets.UTF_8));
        } catch (Exception e) {
            return new JSONObject();
        }
    }

    private final void writeAtomic(File file, String text) {
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        File temporary = new File(file.getParentFile(), file.getName() + ".tmp");
        FilesKt.writeText(temporary, text + "\n", Charsets.UTF_8);
        if (!temporary.renameTo(file)) {
            FilesKt.writeText(file, text + "\n", Charsets.UTF_8);
            temporary.delete();
        }
    }

    private final String pick(String value, List<Pair<String, String>> options, String fallback) {
        List<Pair<String, String>> $this$any$iv = options;
        boolean z = false;
        if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
            for (Object element$iv : $this$any$iv) {
                Pair it = (Pair) element$iv;
                if (Intrinsics.areEqual(it.getFirst(), value)) {
                    z = true;
                    break;
                }
            }
        }
        return z ? value : fallback;
    }

    private final String keepOrLowest(String value, List<Pair<String, String>> options, String blankFallback, String lowest) {
        String chosen = kotlin.text.StringsKt.trim(value).toString();
        if (kotlin.text.StringsKt.isBlank(chosen)) {
            return pick(chosen, options, blankFallback);
        }
        List<Pair<String, String>> $this$any$iv = options;
        boolean z = false;
        if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
            for (Object element$iv : $this$any$iv) {
                Pair it = (Pair) element$iv;
                if (Intrinsics.areEqual(it.getFirst(), chosen)) {
                    z = true;
                    break;
                }
            }
        }
        return z ? chosen : lowest;
    }

    private final String keepOrStrongest(String value, List<Pair<String, String>> options, String strongest) {
        String chosen = kotlin.text.StringsKt.trim(value).toString();
        if (!kotlin.text.StringsKt.isBlank(chosen)) {
            List<Pair<String, String>> $this$none$iv = options;
            boolean z = true;
            if (!($this$none$iv instanceof Collection) || !$this$none$iv.isEmpty()) {
                for (Object element$iv : $this$none$iv) {
                    Pair it = (Pair) element$iv;
                    if (Intrinsics.areEqual(it.getFirst(), chosen)) {
                        z = false;
                        break;
                    }
                }
            }
            if (!z) {
                return chosen;
            }
        }
        return strongest;
    }

    private final String callModel(String value) throws JSONException {
        JSONObject prefs = readObject(this.prefsFile);
        String chosen = kotlin.text.StringsKt.trim(value).toString();
        if (!prefs.optBoolean("llamadaLive1")) {
            chosen = "gemini-live-1";
            prefs.put("llamadaLive1", true);
            File file = this.prefsFile;
            String string = prefs.toString(2);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            writeAtomic(file, string);
            JSONObject stored = readObject(this.keysFile);
            if (this.keysFile.exists()) {
                stored.put("modeloLlamada", "gemini-live-1");
                File file2 = this.keysFile;
                String string2 = stored.toString(2);
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                writeAtomic(file2, string2);
            }
        }
        if (Intrinsics.areEqual(chosen, "gemini-3.8-live")) {
            chosen = "gemini-3.8-live-extended-thinking";
        }
        return keepOrStrongest(chosen, CALL_MODELS, "gemini-live-1");
    }

    /* JADX INFO: compiled from: UserStore.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0006J\u000e\u0010!\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u0006JP\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00062\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060%2\b\b\u0002\u0010&\u001a\u00020\u00062\b\b\u0002\u0010'\u001a\u00020\u0006R#\u0010\u0003\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R#\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\bR\u000e\u0010\u0012\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\bR#\u0010\u0018\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\bR\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00100\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\bR\u000e\u0010\u001c\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/dino/prueba/UserStore$Companion;", "", "()V", "CALL_MODELS", "", "Lkotlin/Pair;", "", "getCALL_MODELS", "()Ljava/util/List;", "DEFAULT_CALL", "DEFAULT_GEMINI", "DEFAULT_OPENAI", "DEFAULT_OPENAI_CALL", "GEMINI_MODELS", "getGEMINI_MODELS", "GEMINI_VOICES", "Lcom/dino/prueba/UserStore$Voice;", "getGEMINI_VOICES", "LOWEST_GEMINI", "LOWEST_OPENAI", "MASCOTS", "", "OPENAI_CALL_MODELS", "getOPENAI_CALL_MODELS", "OPENAI_MODELS", "getOPENAI_MODELS", "OPENAI_VOICES", "getOPENAI_VOICES", "THINK38", "fallbackVoice", "openai", "", "gender", "liveBackend", "model", "voiceChoices", "tone", "Lkotlin/Function1;", "callModel", "lang", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<Pair<String, String>> getGEMINI_MODELS() {
            return UserStore.GEMINI_MODELS;
        }

        public final List<Pair<String, String>> getOPENAI_MODELS() {
            return UserStore.OPENAI_MODELS;
        }

        public final List<Pair<String, String>> getCALL_MODELS() {
            return UserStore.CALL_MODELS;
        }

        public final List<Pair<String, String>> getOPENAI_CALL_MODELS() {
            return UserStore.OPENAI_CALL_MODELS;
        }

        public final List<Voice> getGEMINI_VOICES() {
            return UserStore.GEMINI_VOICES;
        }

        public final List<Voice> getOPENAI_VOICES() {
            return UserStore.OPENAI_VOICES;
        }

        public final String liveBackend(String model) {
            Intrinsics.checkNotNullParameter(model, "model");
            String chosen = kotlin.text.StringsKt.trim(model).toString();
            if (!SetsKt.setOf(new String[]{"gpt-6.1-sol", "gpt-6-astra"}).contains(chosen)) {
                if (!kotlin.text.StringsKt.startsWith$default(chosen, "gpt-5", false, 2, (Object) null) && !kotlin.text.StringsKt.startsWith$default(chosen, "gpt-6", false, 2, (Object) null)) {
                    return "gpt-5.6-luna";
                }
                return chosen;
            }
            return "gpt-5.6-luna";
        }

        public final String fallbackVoice(boolean openai, String gender) {
            Intrinsics.checkNotNullParameter(gender, "gender");
            boolean zAreEqual = Intrinsics.areEqual(gender, "hombre");
            if (openai) {
                return zAreEqual ? "cedar" : "marin";
            }
            return zAreEqual ? "Orus" : "Kore";
        }

        public static /* synthetic */ List voiceChoices$default(Companion companion, boolean z, String str, Function1 function1, String str2, String str3, int i, Object obj) {
            String str4;
            String str5;
            if ((i & 8) == 0) {
                str4 = str2;
            } else {
                str4 = "gemini-live-1";
            }
            if ((i & 16) == 0) {
                str5 = str3;
            } else {
                str5 = "es";
            }
            return companion.voiceChoices(z, str, function1, str4, str5);
        }

        public final List<Pair<String, String>> voiceChoices(boolean openai, String gender, Function1<? super String, String> tone, String callModel, String lang) {
            String strTitleOf;
            Function1<? super String, String> function1 = tone;
            Intrinsics.checkNotNullParameter(gender, "gender");
            Intrinsics.checkNotNullParameter(function1, "tone");
            Intrinsics.checkNotNullParameter(callModel, "callModel");
            Intrinsics.checkNotNullParameter(lang, "lang");
            List source = openai ? getOPENAI_VOICES() : GeminiVoices.INSTANCE.voicesFor(callModel, lang);
            List $this$filter$iv = source;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                Voice it = (Voice) element$iv$iv;
                if (Intrinsics.areEqual(it.getGender(), gender) || Intrinsics.areEqual(it.getGender(), "ambos")) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            Iterable $this$map$iv = (List) destination$iv$iv;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                Voice voice = (Voice) item$iv$iv;
                if (openai) {
                    strTitleOf = voice.getId();
                    if (strTitleOf.length() > 0) {
                        StringBuilder sb = new StringBuilder();
                        char it2 = strTitleOf.charAt(0);
                        StringBuilder sbAppend = sb.append((Object) (Character.isLowerCase(it2) ? CharsKt.titlecase(it2) : String.valueOf(it2)));
                        String strSubstring = strTitleOf.substring(1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        strTitleOf = sbAppend.append(strSubstring).toString();
                    }
                } else {
                    strTitleOf = GeminiVoices.INSTANCE.titleOf(voice);
                }
                String title = strTitleOf;
                destination$iv$iv2.add(TuplesKt.to(voice.getId(), title + " · " + function1.invoke(voice.getTone())));
                function1 = tone;
            }
            return (List) destination$iv$iv2;
        }
    }

    /* JADX INFO: compiled from: UserStore.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/dino/prueba/UserStore$Voice;", "", "id", "", "gender", "tone", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getGender", "()Ljava/lang/String;", "getId", "getTone", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Voice {
        public static final int $stable = 0;
        private final String gender;
        private final String id;
        private final String tone;

        public static /* synthetic */ Voice copy$default(Voice voice, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = voice.id;
            }
            if ((i & 2) != 0) {
                str2 = voice.gender;
            }
            if ((i & 4) != 0) {
                str3 = voice.tone;
            }
            return voice.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getGender() {
            return this.gender;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTone() {
            return this.tone;
        }

        public final Voice copy(String id, String gender, String tone) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(gender, "gender");
            Intrinsics.checkNotNullParameter(tone, "tone");
            return new Voice(id, gender, tone);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Voice)) {
                return false;
            }
            Voice voice = (Voice) other;
            return Intrinsics.areEqual(this.id, voice.id) && Intrinsics.areEqual(this.gender, voice.gender) && Intrinsics.areEqual(this.tone, voice.tone);
        }

        public int hashCode() {
            return (((this.id.hashCode() * 31) + this.gender.hashCode()) * 31) + this.tone.hashCode();
        }

        public String toString() {
            return "Voice(id=" + this.id + ", gender=" + this.gender + ", tone=" + this.tone + ")";
        }

        public Voice(String id, String gender, String tone) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(gender, "gender");
            Intrinsics.checkNotNullParameter(tone, "tone");
            this.id = id;
            this.gender = gender;
            this.tone = tone;
        }

        public final String getGender() {
            return this.gender;
        }

        public final String getId() {
            return this.id;
        }

        public final String getTone() {
            return this.tone;
        }
    }
}
