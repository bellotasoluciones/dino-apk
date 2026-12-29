package com.dino.prueba;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: PhoneId.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH\u0002J\u000e\u0010\u000b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nJ\b\u0010\f\u001a\u00020\u0006H\u0002J\u000e\u0010\r\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\nJ\u0010\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006H\u0002J\u0010\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u000e\u0010\u0015\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\nJ\u0018\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0006H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/dino/prueba/PhoneId;", "", "()V", "allowed", "Lkotlin/text/Regex;", "clean", "", "raw", "detect", "context", "Landroid/content/Context;", "hardware", "hardwareSerial", "id", "mismatch", "", "prop", "name", "read", "file", "Ljava/io/File;", "saved", "wipeUser", "", "write", "value", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PhoneId {
    public static final PhoneId INSTANCE = new PhoneId();
    private static final Regex allowed = new Regex("^[A-Za-z0-9\\-_.\\/:# ]{4,128}$");
    public static final int $stable = 8;

    private PhoneId() {
    }

    public final String id(Context context) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        File file = new File(context.getFilesDir(), "user/telefono.json");
        String saved = read(file);
        if (allowed.matches(saved)) {
            return saved;
        }
        String detected = detect(context);
        if (kotlin.text.StringsKt.isBlank(detected)) {
            return "";
        }
        write(file, detected);
        return detected;
    }

    public final String saved(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return read(new File(context.getFilesDir(), "user/telefono.json"));
    }

    public final String hardware(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return detect(context);
    }

    public final boolean mismatch(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String saved = saved(context);
        if (!allowed.matches(saved)) {
            return false;
        }
        String current = hardware(context);
        if (kotlin.text.StringsKt.isBlank(current)) {
            return false;
        }
        return true ^ kotlin.text.StringsKt.equals(saved, current, true);
    }

    public final void wipeUser(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        FilesKt.deleteRecursively(new File(context.getFilesDir(), "user"));
    }

    private final String detect(Context context) {
        String serial = hardwareSerial();
        if (!kotlin.text.StringsKt.isBlank(serial)) {
            return serial;
        }
        String androidId = Settings.Secure.getString(context.getContentResolver(), "android_id");
        if (androidId == null) {
            androidId = "";
        }
        return clean(androidId);
    }

    private final String hardwareSerial() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            PhoneId phoneId = this;
            obj = Result.constructor-impl(Build.getSerial());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        String fromBuild = (String) obj;
        if (fromBuild == null) {
            fromBuild = "";
        }
        String serial = clean(fromBuild);
        if (!kotlin.text.StringsKt.isBlank(serial)) {
            return serial;
        }
        String strProp = prop("ro.serialno");
        if (kotlin.text.StringsKt.isBlank(strProp)) {
            strProp = INSTANCE.prop("ro.boot.serialno");
        }
        return clean(strProp);
    }

    private final String prop(String name) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            PhoneId phoneId = this;
            Process process = new ProcessBuilder("getprop", name).start();
            InputStream inputStream = process.getInputStream();
            Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
            Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                BufferedReader it = bufferedReader;
                String text = TextStreamsKt.readText(it);
                CloseableKt.closeFinally(bufferedReader, (Throwable) null);
                process.waitFor(1L, TimeUnit.SECONDS);
                obj = Result.constructor-impl(text);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th3));
        }
        if (Result.isFailure-impl(obj)) {
            obj = "";
        }
        return (String) obj;
    }

    private final String clean(String raw) {
        String text = kotlin.text.StringsKt.take(new Regex("[^A-Za-z0-9\\-_.\\/:# ]").replace(kotlin.text.StringsKt.trim(raw).toString(), ""), 128);
        if (text.length() < 4) {
            return "";
        }
        CharSequence lower = text.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lower, "toLowerCase(...)");
        if (!Intrinsics.areEqual(lower, "unknown") && !Intrinsics.areEqual(lower, "null")) {
            CharSequence $this$all$iv = lower;
            boolean z = false;
            int i = 0;
            while (true) {
                if (i >= $this$all$iv.length()) {
                    z = true;
                    break;
                }
                char element$iv = $this$all$iv.charAt(i);
                if (!(element$iv == '0')) {
                    break;
                }
                i++;
            }
            return (!z && allowed.matches(text)) ? text : "";
        }
        return "";
    }

    private final String read(File file) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            PhoneId phoneId = this;
            obj = Result.constructor-impl(!file.exists() ? "" : new JSONObject(FilesKt.readText$default(file, (Charset) null, 1, (Object) null)).optString("telefonoId"));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return (String) (Result.isFailure-impl(obj) ? "" : obj);
    }

    private final void write(File file, String value) throws JSONException {
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        JSONObject payload = new JSONObject().put("telefonoId", value).put("nota", "Es el identificador único de este teléfono.");
        File temporary = new File(file.getParentFile(), file.getName() + ".tmp");
        FilesKt.writeText(temporary, payload.toString(2) + "\n", Charsets.UTF_8);
        if (!temporary.renameTo(file)) {
            FilesKt.writeText(file, payload.toString(2) + "\n", Charsets.UTF_8);
        }
    }
}
