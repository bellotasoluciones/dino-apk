package com.dino.prueba;

import android.content.Context;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DonateClient.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002'(B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004J\u0006\u0010\u0011\u001a\u00020\fJ\u000e\u0010\u0012\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u000eH\u0002J\n\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0002J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0016J\u0016\u0010\u001a\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u0006J\u000e\u0010\u001c\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0004J\u000e\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u0004J\u0012\u0010 \u001a\u0004\u0018\u00010\u00162\u0006\u0010!\u001a\u00020\u0016H\u0002J\u0018\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#2\b\u0010%\u001a\u0004\u0018\u00010&H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/dino/prueba/DonateClient;", "", "()V", "API", "", "MINIMO", "", "http", "Lokhttp3/OkHttpClient;", "jsonType", "Lokhttp3/MediaType;", "comentar", "Lcom/dino/prueba/DonateClient$Estado;", "context", "Landroid/content/Context;", "nombre", "comentario", "comentarios", "estado", "file", "Ljava/io/File;", "get", "Lorg/json/JSONObject;", "guardar", "", "data", "iniciar", "monto", "leer", "miles", "raw", "pesos", "post", "body", "voces", "", "Lcom/dino/prueba/DonateClient$Voice;", "rows", "Lorg/json/JSONArray;", "Estado", "Voice", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DonateClient {
    public static final String API = "https://dino.softwcloud.com/api/donaciones.php";
    public static final int MINIMO = 2000;
    public static final DonateClient INSTANCE = new DonateClient();
    private static final MediaType jsonType = MediaType.Companion.get("application/json; charset=utf-8");
    private static final OkHttpClient http = new OkHttpClient.Builder().connectTimeout(20, TimeUnit.SECONDS).readTimeout(25, TimeUnit.SECONDS).build();
    public static final int $stable = 8;

    private DonateClient() {
    }

    /* JADX INFO: compiled from: DonateClient.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/dino/prueba/DonateClient$Voice;", "", "nombre", "", "comentario", "fecha", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getComentario", "()Ljava/lang/String;", "getFecha", "getNombre", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Voice {
        public static final int $stable = 0;
        private final String comentario;
        private final String fecha;
        private final String nombre;

        public static /* synthetic */ Voice copy$default(Voice voice, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = voice.nombre;
            }
            if ((i & 2) != 0) {
                str2 = voice.comentario;
            }
            if ((i & 4) != 0) {
                str3 = voice.fecha;
            }
            return voice.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getNombre() {
            return this.nombre;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getComentario() {
            return this.comentario;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getFecha() {
            return this.fecha;
        }

        public final Voice copy(String nombre, String comentario, String fecha) {
            Intrinsics.checkNotNullParameter(nombre, "nombre");
            Intrinsics.checkNotNullParameter(comentario, "comentario");
            Intrinsics.checkNotNullParameter(fecha, "fecha");
            return new Voice(nombre, comentario, fecha);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Voice)) {
                return false;
            }
            Voice voice = (Voice) other;
            return Intrinsics.areEqual(this.nombre, voice.nombre) && Intrinsics.areEqual(this.comentario, voice.comentario) && Intrinsics.areEqual(this.fecha, voice.fecha);
        }

        public int hashCode() {
            return (((this.nombre.hashCode() * 31) + this.comentario.hashCode()) * 31) + this.fecha.hashCode();
        }

        public String toString() {
            return "Voice(nombre=" + this.nombre + ", comentario=" + this.comentario + ", fecha=" + this.fecha + ")";
        }

        public Voice(String nombre, String comentario, String fecha) {
            Intrinsics.checkNotNullParameter(nombre, "nombre");
            Intrinsics.checkNotNullParameter(comentario, "comentario");
            Intrinsics.checkNotNullParameter(fecha, "fecha");
            this.nombre = nombre;
            this.comentario = comentario;
            this.fecha = fecha;
        }

        public final String getComentario() {
            return this.comentario;
        }

        public final String getFecha() {
            return this.fecha;
        }

        public final String getNombre() {
            return this.nombre;
        }
    }

    /* JADX INFO: compiled from: DonateClient.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0006\u0012\b\b\u0002\u0010\r\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000b¢\u0006\u0002\u0010\u000fJ\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÆ\u0003J\t\u0010 \u001a\u00020\u000bHÆ\u0003J\t\u0010!\u001a\u00020\u0006HÆ\u0003J\t\u0010\"\u001a\u00020\u0006HÆ\u0003J\t\u0010#\u001a\u00020\u000bHÆ\u0003J_\u0010$\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u000bHÆ\u0001J\u0013\u0010%\u001a\u00020\u000b2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\bHÖ\u0001J\t\u0010(\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\r\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u000e\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0011\u0010\f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015¨\u0006)"}, d2 = {"Lcom/dino/prueba/DonateClient$Estado;", "", "comentarios", "", "Lcom/dino/prueba/DonateClient$Voice;", "referencia", "", "monto", "", "estado", "comentado", "", "url", "error", "ok", "(Ljava/util/List;Ljava/lang/String;ILjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Z)V", "getComentado", "()Z", "getComentarios", "()Ljava/util/List;", "getError", "()Ljava/lang/String;", "getEstado", "getMonto", "()I", "getOk", "getReferencia", "getUrl", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Estado {
        public static final int $stable = 8;
        private final boolean comentado;
        private final List<Voice> comentarios;
        private final String error;
        private final String estado;
        private final int monto;
        private final boolean ok;
        private final String referencia;
        private final String url;

        public Estado() {
            this(null, null, 0, null, false, null, null, false, 255, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Estado copy$default(Estado estado, List list, String str, int i, String str2, boolean z, String str3, String str4, boolean z2, int i2, Object obj) {
            return estado.copy((i2 & 1) != 0 ? estado.comentarios : list, (i2 & 2) != 0 ? estado.referencia : str, (i2 & 4) != 0 ? estado.monto : i, (i2 & 8) != 0 ? estado.estado : str2, (i2 & 16) != 0 ? estado.comentado : z, (i2 & 32) != 0 ? estado.url : str3, (i2 & 64) != 0 ? estado.error : str4, (i2 & 128) != 0 ? estado.ok : z2);
        }

        public final List<Voice> component1() {
            return this.comentarios;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getReferencia() {
            return this.referencia;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getMonto() {
            return this.monto;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getEstado() {
            return this.estado;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getComentado() {
            return this.comentado;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getError() {
            return this.error;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final boolean getOk() {
            return this.ok;
        }

        public final Estado copy(List<Voice> comentarios, String referencia, int monto, String estado, boolean comentado, String url, String error, boolean ok) {
            Intrinsics.checkNotNullParameter(comentarios, "comentarios");
            Intrinsics.checkNotNullParameter(referencia, "referencia");
            Intrinsics.checkNotNullParameter(estado, "estado");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(error, "error");
            return new Estado(comentarios, referencia, monto, estado, comentado, url, error, ok);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Estado)) {
                return false;
            }
            Estado estado = (Estado) other;
            return Intrinsics.areEqual(this.comentarios, estado.comentarios) && Intrinsics.areEqual(this.referencia, estado.referencia) && this.monto == estado.monto && Intrinsics.areEqual(this.estado, estado.estado) && this.comentado == estado.comentado && Intrinsics.areEqual(this.url, estado.url) && Intrinsics.areEqual(this.error, estado.error) && this.ok == estado.ok;
        }

        public int hashCode() {
            return (((((((((((((this.comentarios.hashCode() * 31) + this.referencia.hashCode()) * 31) + Integer.hashCode(this.monto)) * 31) + this.estado.hashCode()) * 31) + Boolean.hashCode(this.comentado)) * 31) + this.url.hashCode()) * 31) + this.error.hashCode()) * 31) + Boolean.hashCode(this.ok);
        }

        public String toString() {
            return "Estado(comentarios=" + this.comentarios + ", referencia=" + this.referencia + ", monto=" + this.monto + ", estado=" + this.estado + ", comentado=" + this.comentado + ", url=" + this.url + ", error=" + this.error + ", ok=" + this.ok + ")";
        }

        public Estado(List<Voice> list, String referencia, int monto, String estado, boolean comentado, String url, String error, boolean ok) {
            Intrinsics.checkNotNullParameter(list, "comentarios");
            Intrinsics.checkNotNullParameter(referencia, "referencia");
            Intrinsics.checkNotNullParameter(estado, "estado");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(error, "error");
            this.comentarios = list;
            this.referencia = referencia;
            this.monto = monto;
            this.estado = estado;
            this.comentado = comentado;
            this.url = url;
            this.error = error;
            this.ok = ok;
        }

        public /* synthetic */ Estado(List list, String str, int i, String str2, boolean z, String str3, String str4, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? CollectionsKt.emptyList() : list, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0 ? "" : str2, (i2 & 16) != 0 ? false : z, (i2 & 32) != 0 ? "" : str3, (i2 & 64) == 0 ? str4 : "", (i2 & 128) == 0 ? z2 : false);
        }

        public final List<Voice> getComentarios() {
            return this.comentarios;
        }

        public final String getReferencia() {
            return this.referencia;
        }

        public final int getMonto() {
            return this.monto;
        }

        public final String getEstado() {
            return this.estado;
        }

        public final boolean getComentado() {
            return this.comentado;
        }

        public final String getUrl() {
            return this.url;
        }

        public final String getError() {
            return this.error;
        }

        public final boolean getOk() {
            return this.ok;
        }
    }

    public final String miles(String raw) throws IOException {
        Intrinsics.checkNotNullParameter(raw, "raw");
        String $this$filterTo$iv$iv = raw;
        Appendable destination$iv$iv = new StringBuilder();
        int length = $this$filterTo$iv$iv.length();
        for (int index$iv$iv = 0; index$iv$iv < length; index$iv$iv++) {
            char element$iv$iv = $this$filterTo$iv$iv.charAt(index$iv$iv);
            if (Character.isDigit(element$iv$iv)) {
                destination$iv$iv.append(element$iv$iv);
            }
        }
        String string = ((StringBuilder) destination$iv$iv).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String digits = kotlin.text.StringsKt.trimStart(string, new char[]{'0'});
        return digits.length() == 0 ? "" : kotlin.text.StringsKt.reversed(CollectionsKt.joinToString$default(kotlin.text.StringsKt.chunked(kotlin.text.StringsKt.reversed(digits).toString(), 3), ".", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)).toString();
    }

    public final int pesos(String raw) throws IOException {
        Intrinsics.checkNotNullParameter(raw, "raw");
        String $this$filterTo$iv$iv = raw;
        Appendable destination$iv$iv = new StringBuilder();
        int length = $this$filterTo$iv$iv.length();
        for (int index$iv$iv = 0; index$iv$iv < length; index$iv$iv++) {
            char element$iv$iv = $this$filterTo$iv$iv.charAt(index$iv$iv);
            if (Character.isDigit(element$iv$iv)) {
                destination$iv$iv.append(element$iv$iv);
            }
        }
        String string = ((StringBuilder) destination$iv$iv).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Integer intOrNull = kotlin.text.StringsKt.toIntOrNull(string);
        if (intOrNull != null) {
            return intOrNull.intValue();
        }
        return 0;
    }

    private final File file(Context context) {
        return new File(new File(context.getFilesDir(), "user"), "donaciones.json");
    }

    public final JSONObject leer(Context context) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Result.Companion companion = Result.Companion;
            DonateClient $this$leer_u24lambda_u242 = this;
            obj = Result.constructor-impl(new JSONObject(FilesKt.readText($this$leer_u24lambda_u242.file(context), Charsets.UTF_8)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        JSONObject jSONObject = new JSONObject();
        if (Result.isFailure-impl(obj)) {
            obj = jSONObject;
        }
        return (JSONObject) obj;
    }

    public final void guardar(Context context, JSONObject data) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        File dest = file(context);
        File parentFile = dest.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        FilesKt.writeText(dest, data.toString(2) + "\n", Charsets.UTF_8);
    }

    public final Estado comentarios() {
        JSONObject data = get();
        if (data == null) {
            return new Estado(null, null, 0, null, false, null, "red", false, 191, null);
        }
        boolean zOptBoolean = data.optBoolean("ok");
        List<Voice> listVoces = voces(data.optJSONArray("comentarios"));
        String strOptString = data.optString("error");
        Intrinsics.checkNotNull(strOptString);
        return new Estado(listVoces, null, 0, null, false, null, strOptString, zOptBoolean, 62, null);
    }

    public final Estado estado(Context context) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        JSONObject local = leer(context);
        String referencia = local.optString("referencia");
        Estado lista = comentarios();
        List<Voice> comentarios = lista.getComentarios();
        int iOptInt = local.optInt("monto");
        String strOptString = local.optString("estado");
        boolean zOptBoolean = local.optBoolean("comentado");
        Intrinsics.checkNotNull(referencia);
        Intrinsics.checkNotNull(strOptString);
        Estado base = new Estado(comentarios, referencia, iOptInt, strOptString, zOptBoolean, null, null, true, 96, null);
        if (kotlin.text.StringsKt.isBlank(referencia) || local.optBoolean("comentado")) {
            return base;
        }
        JSONObject jSONObjectPut = new JSONObject().put("accion", "estado").put("referencia", referencia);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        JSONObject remoto = post(jSONObjectPut);
        if (remoto == null || !remoto.optBoolean("ok")) {
            return base;
        }
        String strOptString2 = remoto.optString("estado");
        if (kotlin.text.StringsKt.isBlank(strOptString2)) {
            strOptString2 = local.optString("estado");
        }
        local.put("estado", strOptString2);
        if (remoto.optInt("monto") > 0) {
            local.put("monto", remoto.optInt("monto"));
        }
        guardar(context, local);
        List<Voice> listVoces = voces(remoto.optJSONArray("comentarios"));
        if (listVoces.isEmpty()) {
            listVoces = lista.getComentarios();
        }
        String strOptString3 = local.optString("estado");
        int iOptInt2 = local.optInt("monto");
        Intrinsics.checkNotNull(strOptString3);
        return Estado.copy$default(base, listVoces, null, iOptInt2, strOptString3, false, null, null, false, 242, null);
    }

    public final Estado iniciar(Context context, int monto) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        if (monto < 2000) {
            return new Estado(null, null, 0, null, false, null, "minimo", false, 191, null);
        }
        JSONObject jSONObjectPut = new JSONObject().put("accion", "iniciar").put("monto", monto);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        JSONObject data = post(jSONObjectPut);
        if (data == null) {
            return new Estado(null, null, 0, null, false, null, "pago", false, 191, null);
        }
        if (data.optBoolean("ok")) {
            String strOptString = data.optString("url");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            if (!kotlin.text.StringsKt.isBlank(strOptString)) {
                String strOptString2 = data.optString("referencia");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                if (!kotlin.text.StringsKt.isBlank(strOptString2)) {
                    JSONObject jSONObjectPut2 = new JSONObject().put("referencia", data.optString("referencia")).put("monto", data.optInt("monto", monto)).put("estado", "pendiente").put("comentado", false);
                    Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "put(...)");
                    guardar(context, jSONObjectPut2);
                    String strOptString3 = data.optString("url");
                    String strOptString4 = data.optString("referencia");
                    int iOptInt = data.optInt("monto", monto);
                    Intrinsics.checkNotNull(strOptString4);
                    Intrinsics.checkNotNull(strOptString3);
                    return new Estado(null, strOptString4, iOptInt, "pendiente", false, strOptString3, null, true, 81, null);
                }
            }
        }
        String strOptString5 = data.optString("error");
        if (kotlin.text.StringsKt.isBlank(strOptString5)) {
            strOptString5 = "pago";
        }
        Intrinsics.checkNotNullExpressionValue(strOptString5, "ifBlank(...)");
        return new Estado(null, null, 0, null, false, null, strOptString5, false, 191, null);
    }

    public final Estado comentar(Context context, String nombre, String comentario) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(nombre, "nombre");
        Intrinsics.checkNotNullParameter(comentario, "comentario");
        JSONObject local = leer(context);
        String referencia = local.optString("referencia");
        Intrinsics.checkNotNull(referencia);
        if (kotlin.text.StringsKt.isBlank(referencia)) {
            return new Estado(null, null, 0, null, false, null, "pago", false, 191, null);
        }
        JSONObject jSONObjectPut = new JSONObject().put("accion", "comentario").put("referencia", referencia).put("nombre", nombre).put("comentario", comentario);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        JSONObject data = post(jSONObjectPut);
        if (data == null) {
            return new Estado(null, null, 0, null, false, null, "guardar", false, 191, null);
        }
        if (data.optBoolean("ok")) {
            local.put("estado", "comentado");
            local.put("comentado", true);
            guardar(context, local);
            return new Estado(voces(data.optJSONArray("comentarios")), null, 0, "comentado", true, null, null, true, 102, null);
        }
        String strOptString = data.optString("error");
        if (kotlin.text.StringsKt.isBlank(strOptString)) {
            strOptString = "guardar";
        }
        Intrinsics.checkNotNullExpressionValue(strOptString, "ifBlank(...)");
        return new Estado(null, null, 0, null, false, null, strOptString, false, 191, null);
    }

    private final List<Voice> voces(JSONArray rows) {
        if (rows == null) {
            return CollectionsKt.emptyList();
        }
        List out = new ArrayList();
        int length = rows.length();
        for (int index = 0; index < length; index++) {
            JSONObject row = rows.optJSONObject(index);
            if (row != null) {
                String strOptString = row.optString("nombre");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                String nombre = kotlin.text.StringsKt.trim(strOptString).toString();
                String strOptString2 = row.optString("comentario");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                String comentario = kotlin.text.StringsKt.trim(strOptString2).toString();
                if (!kotlin.text.StringsKt.isBlank(nombre) && !kotlin.text.StringsKt.isBlank(comentario)) {
                    String strOptString3 = row.optString("fecha");
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                    out.add(new Voice(nombre, comentario, strOptString3));
                }
            }
        }
        return out;
    }

    private final JSONObject get() {
        try {
            Request request = new Request.Builder().url(API).header("Accept", "application/json").header("User-Agent", "Dino").header("Cache-Control", "no-store").build();
            Response response = (Closeable) http.newCall(request).execute();
            try {
                Response response2 = response;
                ResponseBody responseBodyBody = response2.body();
                String raw = responseBodyBody != null ? responseBodyBody.string() : null;
                if (raw == null) {
                    raw = "";
                }
                JSONObject jSONObject = kotlin.text.StringsKt.isBlank(raw) ? null : new JSONObject(raw);
                CloseableKt.closeFinally(response, (Throwable) null);
                return jSONObject;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(response, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            return null;
        }
    }

    private final JSONObject post(JSONObject body) {
        try {
            Request.Builder builderHeader = new Request.Builder().url(API).header("Accept", "application/json").header("User-Agent", "Dino");
            RequestBody.Companion companion = RequestBody.Companion;
            String string = body.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            Request request = builderHeader.post(companion.create(string, jsonType)).build();
            Response response = (Closeable) http.newCall(request).execute();
            try {
                Response response2 = response;
                ResponseBody responseBodyBody = response2.body();
                String raw = responseBodyBody != null ? responseBodyBody.string() : null;
                if (raw == null) {
                    raw = "";
                }
                JSONObject jSONObject = kotlin.text.StringsKt.isBlank(raw) ? null : new JSONObject(raw);
                CloseableKt.closeFinally(response, (Throwable) null);
                return jSONObject;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(response, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            return null;
        }
    }
}
