package com.dino.prueba;

import android.content.Context;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: SetupNet.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001$B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J2\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00040\t2\u0006\u0010\u000b\u001a\u00020\u00042\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\rH\u0002J$\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00040\t2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0002J\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0012\u001a\u00020\u0004H\u0002J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0012\u001a\u00020\u0004H\u0002J\u001c\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00040\t2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u000e\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u001aJ.\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u0004J\u000e\u0010!\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020#R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/dino/prueba/SetupNet;", "", "()V", "REGISTRO", "", "retryBusy", "", "retryLock", "get", "Lkotlin/Pair;", "", "url", "headers", "", "post", "body", "probe", "provider", "key", "probeGemini", "probeOpenai", "read", "conn", "Ljava/net/HttpURLConnection;", "rechazoDeDatos", "result", "Lcom/dino/prueba/SetupNet$Result;", "register", "name", "phone", "email", "phoneId", "version", "reintentarSiPendiente", "context", "Landroid/content/Context;", "Result", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SetupNet {
    private static final String REGISTRO = "https://ia.softwcloud.com/dino/api/registro.php";
    private static volatile boolean retryBusy;
    public static final SetupNet INSTANCE = new SetupNet();
    private static final Object retryLock = new Object();
    public static final int $stable = 8;

    private SetupNet() {
    }

    public final String probe(String provider, String key) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(key, "key");
        String secret = kotlin.text.StringsKt.trim(key).toString();
        if (secret.length() == 0) {
            return "empty";
        }
        return Intrinsics.areEqual(provider, "openai") ? probeOpenai(secret) : probeGemini(secret);
    }

    public final Result register(String name, String phone, String email, String phoneId, String version) throws JSONException {
        Object obj;
        Object obj2;
        String strOptString;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(phoneId, "phoneId");
        Intrinsics.checkNotNullParameter(version, "version");
        JSONObject jSONObjectPut = new JSONObject().put("nombre", kotlin.text.StringsKt.trim(name).toString()).put("telefono", new Regex("\\s+").replace(phone, ""));
        String lowerCase = kotlin.text.StringsKt.trim(email).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String body = jSONObjectPut.put("correo", lowerCase).put("pcId", phoneId).put("version", version).toString();
        Intrinsics.checkNotNullExpressionValue(body, "toString(...)");
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            SetupNet $this$register_u24lambda_u240 = this;
            obj = kotlin.Result.constructor-impl($this$register_u24lambda_u240.post(REGISTRO, body));
        } catch (Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (kotlin.Result.exceptionOrNull-impl(obj) != null) {
            return new Result(false, "", "fail", 0);
        }
        Pair posted = (Pair) obj;
        int code = ((Number) posted.component1()).intValue();
        String text = (String) posted.component2();
        try {
            kotlin.Result.Companion companion3 = kotlin.Result.Companion;
            SetupNet setupNet = this;
            obj2 = kotlin.Result.constructor-impl(new JSONObject(text));
        } catch (Throwable th2) {
            kotlin.Result.Companion companion4 = kotlin.Result.Companion;
            obj2 = kotlin.Result.constructor-impl(ResultKt.createFailure(th2));
        }
        if (kotlin.Result.isFailure-impl(obj2)) {
            obj2 = null;
        }
        JSONObject json = (JSONObject) obj2;
        if (200 <= code && code < 300) {
            if (!((json == null || json.optBoolean("ok")) ? false : true)) {
                strOptString = json != null ? json.optString("id") : null;
                if (strOptString == null) {
                    strOptString = "";
                }
                return new Result(true, strOptString, "", code);
            }
        }
        strOptString = json != null ? json.optString("error") : null;
        if (strOptString == null) {
            strOptString = "";
        }
        String server = kotlin.text.StringsKt.trim(strOptString).toString();
        String str = server;
        if (kotlin.text.StringsKt.isBlank(str)) {
            str = "http:" + code;
        }
        return new Result(false, "", str, code);
    }

    public final boolean rechazoDeDatos(Result result) {
        Intrinsics.checkNotNullParameter(result, "result");
        int code = result.getCode();
        return (400 <= code && code < 500) && result.getCode() != 408;
    }

    public final boolean reintentarSiPendiente(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        UserStore store = new UserStore(context);
        if (!store.registroPendiente()) {
            return true;
        }
        synchronized (retryLock) {
            if (retryBusy) {
                return false;
            }
            retryBusy = true;
            Unit unit = Unit.INSTANCE;
            try {
                if (!store.registroPendiente()) {
                    return true;
                }
                UserStore.RegistroDatos datos = store.registroDatos();
                String phoneId = datos.getPhoneId();
                if (kotlin.text.StringsKt.isBlank(phoneId)) {
                    phoneId = PhoneId.INSTANCE.id(context);
                }
                String phoneId2 = phoneId;
                if (!kotlin.text.StringsKt.isBlank(datos.getNombre()) && !kotlin.text.StringsKt.isBlank(datos.getTelefono()) && !kotlin.text.StringsKt.isBlank(datos.getCorreo()) && !kotlin.text.StringsKt.isBlank(phoneId2)) {
                    Result result = register(datos.getNombre(), datos.getTelefono(), datos.getCorreo(), phoneId2, AppUpdater.INSTANCE.localVersion(context));
                    if (!result.getOk()) {
                        return false;
                    }
                    store.marcarRegistroListo(result.getId());
                    return true;
                }
                return false;
            } finally {
                retryBusy = false;
            }
        }
    }

    private final String probeGemini(String key) throws UnsupportedEncodingException {
        String encoded = URLEncoder.encode(key, "UTF-8");
        Pair pair = get$default(this, "https://generativelanguage.googleapis.com/v1beta/models?pageSize=5&key=" + encoded, null, 2, null);
        int code = ((Number) pair.component1()).intValue();
        String text = (String) pair.component2();
        if (code == 200 && kotlin.text.StringsKt.contains$default(text, "\"models\"", false, 2, (Object) null)) {
            return null;
        }
        switch (code) {
            case 401:
            case 403:
                return "invalid";
            case 429:
                return "quota";
            default:
                return "fail";
        }
    }

    private final String probeOpenai(String key) throws IOException {
        Pair<Integer, String> pair = get("https://api.openai.com/v1/models", MapsKt.mapOf(TuplesKt.to("Authorization", "Bearer " + key)));
        int code = ((Number) pair.component1()).intValue();
        String text = (String) pair.component2();
        if (code == 200 && kotlin.text.StringsKt.contains$default(text, "\"data\"", false, 2, (Object) null)) {
            return null;
        }
        switch (code) {
            case 401:
            case 403:
                return "invalid";
            case 429:
                return "quota";
            default:
                return "fail";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Pair get$default(SetupNet setupNet, String str, Map map, int i, Object obj) {
        if ((i & 2) != 0) {
            map = MapsKt.emptyMap();
        }
        return setupNet.get(str, map);
    }

    private final Pair<Integer, String> get(String url, Map<String, String> headers) throws IOException {
        URLConnection uRLConnectionOpenConnection = new URL(url).openConnection();
        Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection conn = (HttpURLConnection) uRLConnectionOpenConnection;
        conn.setRequestMethod("GET");
        conn.setConnectTimeout(20000);
        conn.setReadTimeout(20000);
        conn.setRequestProperty("Accept", "application/json");
        for (Map.Entry<String, String> entry : headers.entrySet()) {
            String name = entry.getKey();
            String value = entry.getValue();
            conn.setRequestProperty(name, value);
        }
        return read(conn);
    }

    private final Pair<Integer, String> post(String url, String body) throws IOException {
        URLConnection uRLConnectionOpenConnection = new URL(url).openConnection();
        Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection conn = (HttpURLConnection) uRLConnectionOpenConnection;
        conn.setRequestMethod("POST");
        conn.setConnectTimeout(20000);
        conn.setReadTimeout(20000);
        conn.setDoOutput(true);
        conn.setRequestProperty("Content-Type", "application/json; charset=utf-8");
        conn.setRequestProperty("Accept", "application/json");
        OutputStream outputStream = conn.getOutputStream();
        try {
            OutputStream it = outputStream;
            byte[] bytes = body.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            it.write(bytes);
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(outputStream, (Throwable) null);
            return read(conn);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(outputStream, th);
                throw th2;
            }
        }
    }

    private final Pair<Integer, String> read(HttpURLConnection conn) {
        try {
            int code = conn.getResponseCode();
            boolean z = false;
            if (200 <= code && code < 300) {
                z = true;
            }
            InputStream stream = z ? conn.getInputStream() : conn.getErrorStream();
            String text = null;
            if (stream != null) {
                Reader inputStreamReader = new InputStreamReader(stream, Charsets.UTF_8);
                BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                try {
                    BufferedReader it = bufferedReader;
                    String text2 = TextStreamsKt.readText(it);
                    CloseableKt.closeFinally(bufferedReader, (Throwable) null);
                    text = text2;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(bufferedReader, th);
                        throw th2;
                    }
                }
            }
            if (text == null) {
                text = "";
            }
            Pair<Integer, String> pair = TuplesKt.to(Integer.valueOf(code), text);
            conn.disconnect();
            return pair;
        } catch (Throwable th3) {
            conn.disconnect();
            throw th3;
        }
    }

    /* JADX INFO: compiled from: SetupNet.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\bHÆ\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\bHÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/dino/prueba/SetupNet$Result;", "", "ok", "", "id", "", "error", "code", "", "(ZLjava/lang/String;Ljava/lang/String;I)V", "getCode", "()I", "getError", "()Ljava/lang/String;", "getId", "getOk", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Result {
        public static final int $stable = 0;
        private final int code;
        private final String error;
        private final String id;
        private final boolean ok;

        public static /* synthetic */ Result copy$default(Result result, boolean z, String str, String str2, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z = result.ok;
            }
            if ((i2 & 2) != 0) {
                str = result.id;
            }
            if ((i2 & 4) != 0) {
                str2 = result.error;
            }
            if ((i2 & 8) != 0) {
                i = result.code;
            }
            return result.copy(z, str, str2, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getOk() {
            return this.ok;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getError() {
            return this.error;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getCode() {
            return this.code;
        }

        public final Result copy(boolean ok, String id, String error, int code) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(error, "error");
            return new Result(ok, id, error, code);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result) other;
            return this.ok == result.ok && Intrinsics.areEqual(this.id, result.id) && Intrinsics.areEqual(this.error, result.error) && this.code == result.code;
        }

        public int hashCode() {
            return (((((Boolean.hashCode(this.ok) * 31) + this.id.hashCode()) * 31) + this.error.hashCode()) * 31) + Integer.hashCode(this.code);
        }

        public String toString() {
            return "Result(ok=" + this.ok + ", id=" + this.id + ", error=" + this.error + ", code=" + this.code + ")";
        }

        public Result(boolean ok, String id, String error, int code) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(error, "error");
            this.ok = ok;
            this.id = id;
            this.error = error;
            this.code = code;
        }

        public /* synthetic */ Result(boolean z, String str, String str2, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(z, str, str2, (i2 & 8) != 0 ? 0 : i);
        }

        public final int getCode() {
            return this.code;
        }

        public final String getError() {
            return this.error;
        }

        public final String getId() {
            return this.id;
        }

        public final boolean getOk() {
            return this.ok;
        }
    }
}
