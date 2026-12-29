package com.dino.prueba;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import androidx.core.content.FileProvider;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: AppUpdater.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0004J2\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u0004H\u0002J \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\r\u001a\u00020\u0004H\u0002J\u0016\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u0006J\u000e\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bJ\u001a\u0010\u001f\u001a\u00020\u00042\b\u0010 \u001a\u0004\u0018\u00010\u00012\u0006\u0010\r\u001a\u00020\u0004H\u0002J \u0010!\u001a\b\u0012\u0004\u0012\u00020\u00040\u00182\b\u0010 \u001a\u0004\u0018\u00010\u00012\u0006\u0010\r\u001a\u00020\u0004H\u0002J\u0010\u0010\"\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u0006H\u0002J \u0010#\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u00162\u0006\u0010$\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0002J\u000e\u0010%\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010&\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0004J\u0018\u0010'\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010(\u001a\u00020)H\u0002J\u0016\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00040+2\u0006\u0010,\u001a\u00020)H\u0002J\u001e\u0010-\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0004J\u0014\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00130\u00182\u0006\u0010 \u001a\u00020\u0004J!\u0010/\u001a\u00020\u0013*\b\u0012\u0004\u0012\u00020\u00130\u00182\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00130\u0018H\u0082\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/dino/prueba/AppUpdater;", "", "()V", "API", "", "apkFile", "Ljava/io/File;", "context", "Landroid/content/Context;", "canInstall", "", "check", "Lcom/dino/prueba/UpdateView;", "lang", "download", "url", "expectedVersion", "onProgress", "Lkotlin/Function1;", "", "", "getJson", "Lorg/json/JSONObject;", "historial", "", "Lcom/dino/prueba/UpdateNote;", "raw", "Lorg/json/JSONArray;", "install", "file", "localVersion", "localize", "value", "localizeList", "looksApk", "normalize", "local", "openInstallSettings", "packageMatches", "sameSignature", "archive", "Landroid/content/pm/PackageInfo;", "signaturesOf", "", "info", "verify", "versionKey", "compareTo", "other", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AppUpdater {
    public static final int $stable = 0;
    public static final String API = "https://ia.softwcloud.com/dino/api/actualizacion.php";
    public static final AppUpdater INSTANCE = new AppUpdater();

    private AppUpdater() {
    }

    public final String localVersion(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            return str == null ? "0" : str;
        } catch (Exception e) {
            return "0";
        }
    }

    public final boolean canInstall(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getPackageManager().canRequestPackageInstalls();
    }

    public final void openInstallSettings(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES");
        intent.setData(Uri.parse("package:" + context.getPackageName()));
        intent.addFlags(268435456);
        try {
            DskGuard.INSTANCE.allowUserLeave();
            context.startActivity(intent);
        } catch (Exception e) {
            DskGuard.INSTANCE.allowUserLeave();
            context.startActivity(new Intent("android.settings.SECURITY_SETTINGS").addFlags(268435456));
        }
    }

    public final File apkFile(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File dir = new File(context.getFilesDir(), "updates");
        if (!dir.exists()) {
            dir.mkdirs();
        }
        return new File(dir, "Dino-update.apk");
    }

    public final UpdateView check(Context context, String lang) throws IOException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lang, "lang");
        String local = localVersion(context);
        String pcId = Settings.Secure.getString(context.getContentResolver(), "android_id");
        if (pcId == null) {
            pcId = "";
        }
        StringBuilder $this$check_u24lambda_u241 = new StringBuilder();
        $this$check_u24lambda_u241.append("os=android");
        if (!kotlin.text.StringsKt.isBlank(pcId)) {
            $this$check_u24lambda_u241.append("&pcId=");
            $this$check_u24lambda_u241.append(URLEncoder.encode(pcId, "UTF-8"));
        }
        String query = $this$check_u24lambda_u241.toString();
        Intrinsics.checkNotNullExpressionValue(query, "toString(...)");
        JSONObject raw = getJson("https://ia.softwcloud.com/dino/api/actualizacion.php?" + query);
        return normalize(raw, local, lang);
    }

    public final File download(Context context, String url, String expectedVersion, Function1<? super Integer, Unit> onProgress) throws UpdateProblem, IOException {
        Throwable th;
        FileOutputStream fileOutputStream;
        Throwable th2;
        int pct;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(expectedVersion, "expectedVersion");
        Intrinsics.checkNotNullParameter(onProgress, "onProgress");
        int i = 0;
        if (!kotlin.text.StringsKt.startsWith$default(url, "https://", false, 2, (Object) null) || !packageMatches(url)) {
            String str = null;
            throw new UpdateProblem("apk", str, 2, str);
        }
        File dest = apkFile(context);
        File tmp = new File(dest.getParentFile(), "Dino-update.part");
        if (tmp.exists()) {
            tmp.delete();
        }
        URLConnection uRLConnectionOpenConnection = new URL(url).openConnection();
        Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection $this$download_u24lambda_u242 = (HttpURLConnection) uRLConnectionOpenConnection;
        $this$download_u24lambda_u242.setConnectTimeout(20000);
        $this$download_u24lambda_u242.setReadTimeout(30000);
        $this$download_u24lambda_u242.setInstanceFollowRedirects(true);
        $this$download_u24lambda_u242.setRequestProperty("User-Agent", "Dino-Android");
        try {
            try {
                int code = $this$download_u24lambda_u242.getResponseCode();
                if (200 <= code && code < 300) {
                    long total = $this$download_u24lambda_u242.getContentLengthLong();
                    try {
                        InputStream inputStream = $this$download_u24lambda_u242.getInputStream();
                        try {
                            InputStream input = inputStream;
                            FileOutputStream fileOutputStream2 = new FileOutputStream(tmp);
                            try {
                                FileOutputStream output = fileOutputStream2;
                                byte[] buf = new byte[16384];
                                int last = -1;
                                long readTotal = 0;
                                while (true) {
                                    try {
                                        int n = input.read(buf);
                                        input = input;
                                        if (n < 0) {
                                            break;
                                        }
                                        try {
                                            output.write(buf, i, n);
                                            fileOutputStream2 = fileOutputStream2;
                                            readTotal += (long) n;
                                            if (total > 0) {
                                                try {
                                                    i = 0;
                                                    pct = RangesKt.coerceIn((int) ((((long) 100) * readTotal) / total), 0, 100);
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    th2 = th;
                                                    fileOutputStream = fileOutputStream2;
                                                    throw th2;
                                                }
                                            } else {
                                                i = 0;
                                                pct = 0;
                                            }
                                            if (pct != last) {
                                                last = pct;
                                                onProgress.invoke(Integer.valueOf(pct));
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            fileOutputStream2 = fileOutputStream2;
                                        }
                                    } catch (Throwable th5) {
                                        fileOutputStream = fileOutputStream2;
                                        th2 = th5;
                                    }
                                    try {
                                        throw th2;
                                    } catch (Throwable th6) {
                                        try {
                                            CloseableKt.closeFinally(fileOutputStream, th2);
                                            throw th6;
                                        } catch (Throwable th7) {
                                            th = th7;
                                            try {
                                                throw th;
                                            } catch (Throwable th8) {
                                                try {
                                                    CloseableKt.closeFinally(inputStream, th);
                                                    throw th8;
                                                } catch (UpdateProblem e) {
                                                    problem = e;
                                                } catch (Exception e2) {
                                                    tmp.delete();
                                                    String str2 = null;
                                                    throw new UpdateProblem("red", str2, 2, str2);
                                                } catch (Throwable th9) {
                                                    problem = th9;
                                                    $this$download_u24lambda_u242.disconnect();
                                                    throw problem;
                                                }
                                            }
                                        }
                                    }
                                }
                                FileOutputStream fileOutputStream3 = fileOutputStream2;
                                try {
                                    Unit unit = Unit.INSTANCE;
                                    try {
                                        CloseableKt.closeFinally(fileOutputStream3, (Throwable) null);
                                        Unit unit2 = Unit.INSTANCE;
                                        try {
                                            CloseableKt.closeFinally(inputStream, (Throwable) null);
                                            $this$download_u24lambda_u242.disconnect();
                                            if (readTotal <= 0 || tmp.length() <= 0) {
                                                tmp.delete();
                                                String str3 = null;
                                                throw new UpdateProblem("vacio", str3, 2, str3);
                                            }
                                            if (total > 0 && (readTotal != total || tmp.length() != total)) {
                                                tmp.delete();
                                                String str4 = null;
                                                throw new UpdateProblem("incompleto", str4, 2, str4);
                                            }
                                            try {
                                                verify(context, tmp, expectedVersion);
                                                if (dest.exists()) {
                                                    dest.delete();
                                                }
                                                if (!tmp.renameTo(dest)) {
                                                    FilesKt.copyTo$default(tmp, dest, true, 0, 4, (Object) null);
                                                    tmp.delete();
                                                }
                                                onProgress.invoke(100);
                                                return dest;
                                            } catch (UpdateProblem problem) {
                                                tmp.delete();
                                                throw problem;
                                            }
                                        } catch (UpdateProblem e3) {
                                            problem = e3;
                                            tmp = tmp;
                                        } catch (Exception e4) {
                                            tmp = tmp;
                                            tmp.delete();
                                            String str5 = null;
                                            throw new UpdateProblem("red", str5, 2, str5);
                                        } catch (Throwable th10) {
                                            problem = th10;
                                            $this$download_u24lambda_u242.disconnect();
                                            throw problem;
                                        }
                                    } catch (Throwable th11) {
                                        tmp = tmp;
                                        th = th11;
                                        throw th;
                                    }
                                } catch (Throwable th12) {
                                    fileOutputStream = fileOutputStream3;
                                    th2 = th12;
                                    throw th2;
                                }
                            } catch (Throwable th13) {
                                fileOutputStream = fileOutputStream2;
                                th2 = th13;
                            }
                        } catch (Throwable th14) {
                            tmp = tmp;
                            th = th14;
                        }
                    } catch (UpdateProblem e5) {
                        problem = e5;
                        tmp = tmp;
                    } catch (Exception e6) {
                        tmp = tmp;
                    } catch (Throwable th15) {
                        problem = th15;
                    }
                } else {
                    tmp = tmp;
                    try {
                        throw new UpdateProblem("http", String.valueOf(code));
                    } catch (UpdateProblem e7) {
                        problem = e7;
                    } catch (Exception e8) {
                        tmp.delete();
                        String str6 = null;
                        throw new UpdateProblem("red", str6, 2, str6);
                    }
                }
            } catch (Throwable th16) {
                problem = th16;
            }
        } catch (UpdateProblem e9) {
            problem = e9;
            tmp = tmp;
        } catch (Exception e10) {
            tmp = tmp;
        } catch (Throwable th17) {
            problem = th17;
        }
        tmp.delete();
        throw problem;
    }

    public final void verify(Context context, File file, String expectedVersion) throws UpdateProblem {
        int flags;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(expectedVersion, "expectedVersion");
        int i = 2;
        String str = null;
        if (!file.isFile() || file.length() < 4) {
            throw new UpdateProblem("vacio", str, i, str);
        }
        if (!looksApk(file)) {
            throw new UpdateProblem("noapk", str, i, str);
        }
        if (Build.VERSION.SDK_INT >= 28) {
            flags = 134217728;
        } else {
            flags = 64;
        }
        PackageInfo parsed = context.getPackageManager().getPackageArchiveInfo(file.getAbsolutePath(), flags);
        if (parsed == null) {
            throw new UpdateProblem("ilegible", str, i, str);
        }
        ApplicationInfo applicationInfo = parsed.applicationInfo;
        if (applicationInfo != null) {
            applicationInfo.sourceDir = file.getAbsolutePath();
        }
        ApplicationInfo applicationInfo2 = parsed.applicationInfo;
        if (applicationInfo2 != null) {
            applicationInfo2.publicSourceDir = file.getAbsolutePath();
        }
        PackageInfo info = context.getPackageManager().getPackageArchiveInfo(file.getAbsolutePath(), flags);
        if (info == null) {
            info = parsed;
        }
        ApplicationInfo applicationInfo3 = info.applicationInfo;
        if (applicationInfo3 != null) {
            applicationInfo3.sourceDir = file.getAbsolutePath();
        }
        ApplicationInfo applicationInfo4 = info.applicationInfo;
        if (applicationInfo4 != null) {
            applicationInfo4.publicSourceDir = file.getAbsolutePath();
        }
        if (!Intrinsics.areEqual(info.packageName, context.getPackageName())) {
            throw new UpdateProblem("paquete", str, i, str);
        }
        String remote = info.versionName;
        if (remote == null) {
            remote = "";
        }
        String local = localVersion(context);
        String str2 = "version";
        if (kotlin.text.StringsKt.isBlank(remote) || compareTo(versionKey(remote), versionKey(local)) <= 0) {
            throw new UpdateProblem(str2, str, i, str);
        }
        if ((!kotlin.text.StringsKt.isBlank(expectedVersion)) && !Intrinsics.areEqual(versionKey(remote), versionKey(expectedVersion))) {
            throw new UpdateProblem(str2, str, i, str);
        }
        if (!sameSignature(context, info)) {
            throw new UpdateProblem("firma", str, i, str);
        }
    }

    public final void install(Context context, File file) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(file, "file");
        Uri uri = FileProvider.getUriForFile(context, context.getPackageName() + ".files", file);
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setDataAndType(uri, "application/vnd.android.package-archive");
        intent.addFlags(268435457);
        DskGuard.INSTANCE.allowUserLeave();
        context.startActivity(intent);
    }

    private final JSONObject getJson(String url) throws IOException {
        URLConnection uRLConnectionOpenConnection = new URL(url).openConnection();
        Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection conn = (HttpURLConnection) uRLConnectionOpenConnection;
        conn.setConnectTimeout(15000);
        conn.setReadTimeout(15000);
        conn.setRequestProperty("User-Agent", "Dino-Android");
        conn.setRequestProperty("Accept", "application/json");
        try {
            int code = conn.getResponseCode();
            boolean z = true;
            InputStream stream = 200 <= code && code < 300 ? conn.getInputStream() : conn.getErrorStream();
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
            if (200 > code || code >= 300) {
                z = false;
            }
            if (!z) {
                throw new IllegalStateException("http " + code);
            }
            JSONObject jSONObject = new JSONObject(text);
            conn.disconnect();
            return jSONObject;
        } catch (Throwable th3) {
            conn.disconnect();
            throw th3;
        }
    }

    private final UpdateView normalize(JSONObject raw, String local, String lang) {
        boolean z;
        String strOptString;
        String strOptString2 = raw.optString("sistema");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        String sistema = kotlin.text.StringsKt.trim(strOptString2).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(sistema, "toLowerCase(...)");
        String strOptString3 = raw.optString("estado");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
        String it = kotlin.text.StringsKt.trim(strOptString3).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(it, "toLowerCase(...)");
        if (!Intrinsics.areEqual(it, "descarga") && !Intrinsics.areEqual(it, "tester")) {
            it = "tester";
        }
        String estado = it;
        String strOptString4 = raw.optString("rol");
        Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
        String lowerCase = kotlin.text.StringsKt.trim(strOptString4).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String rol = Intrinsics.areEqual(lowerCase, "admin") ? "admin" : "user";
        String strOptString5 = raw.optString("version");
        Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
        String remota = kotlin.text.StringsKt.trim(strOptString5).toString();
        String strOptString6 = raw.optString("zipUrl");
        if (kotlin.text.StringsKt.isBlank(strOptString6)) {
            strOptString6 = raw.optString("zip");
        }
        Intrinsics.checkNotNullExpressionValue(strOptString6, "ifBlank(...)");
        String apkUrl = kotlin.text.StringsKt.trim(strOptString6).toString();
        boolean sameOs = Intrinsics.areEqual(sistema, StoreClient.OS);
        boolean newer = (kotlin.text.StringsKt.isBlank(remota) ^ true) && compareTo(versionKey(remota), versionKey(local)) > 0;
        boolean canFetch = Intrinsics.areEqual(estado, "descarga") || (Intrinsics.areEqual(estado, "tester") && Intrinsics.areEqual(rol, "admin"));
        boolean disponible = sameOs && canFetch && newer && kotlin.text.StringsKt.startsWith$default(apkUrl, "https://", false, 2, (Object) null) && packageMatches(apkUrl);
        if (!raw.optBoolean("ok", true)) {
            strOptString = raw.optString("error");
            z = true;
        } else if (!(!kotlin.text.StringsKt.isBlank(sistema)) || sameOs) {
            z = true;
            strOptString = ((kotlin.text.StringsKt.isBlank(apkUrl) ^ true) && sameOs && !packageMatches(apkUrl)) ? "apk" : "";
        } else {
            strOptString = "os";
            z = true;
        }
        String error = strOptString;
        boolean z2 = (kotlin.text.StringsKt.isBlank(remota) || compareTo(versionKey(remota), versionKey(local)) <= 0) ? z : false;
        String remota2 = disponible ? apkUrl : "";
        String strOptString7 = raw.optString("fecha");
        Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
        String sistema2 = localize(raw.opt("titulo"), lang);
        List<String> listLocalizeList = localizeList(raw.opt("cambios"), lang);
        String strLocalize = localize(raw.opt("nota"), lang);
        List<UpdateNote> listHistorial = historial(raw.optJSONArray("historial"), lang);
        Intrinsics.checkNotNull(error);
        return new UpdateView(local, remota, estado, sistema, disponible, z2, remota2, strOptString7, sistema2, listLocalizeList, strLocalize, listHistorial, error);
    }

    private final List<UpdateNote> historial(JSONArray raw, String lang) {
        if (raw == null) {
            return CollectionsKt.emptyList();
        }
        List items = new ArrayList();
        Set seen = new LinkedHashSet();
        int length = raw.length();
        for (int i = 0; i < length; i++) {
            JSONObject entry = raw.optJSONObject(i);
            if (entry != null) {
                String strOptString = entry.optString("version");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                String version = kotlin.text.StringsKt.trim(strOptString).toString();
                if (!kotlin.text.StringsKt.isBlank(version) && !seen.contains(version)) {
                    String strOptString2 = entry.optString("sistema");
                    if (kotlin.text.StringsKt.isBlank(strOptString2)) {
                        strOptString2 = entry.optString("os");
                    }
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "ifBlank(...)");
                    String sistema = kotlin.text.StringsKt.trim(strOptString2).toString().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(sistema, "toLowerCase(...)");
                    if (!(!kotlin.text.StringsKt.isBlank(sistema)) || Intrinsics.areEqual(sistema, StoreClient.OS) || Intrinsics.areEqual(sistema, "ambos") || Intrinsics.areEqual(sistema, "all")) {
                        seen.add(version);
                        String strOptString3 = entry.optString("fecha");
                        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                        items.add(new UpdateNote(version, strOptString3, localize(entry.opt("titulo"), lang), localizeList(entry.opt("cambios"), lang)));
                        if (items.size() >= 5) {
                            break;
                        }
                    }
                }
            }
        }
        return items;
    }

    private final String localize(Object value, String lang) {
        String it;
        if (value instanceof JSONObject) {
            String strOptString = ((JSONObject) value).optString(lang);
            if (kotlin.text.StringsKt.isBlank(strOptString)) {
                strOptString = ((JSONObject) value).optString("es");
            }
            String strOptString2 = strOptString;
            if (kotlin.text.StringsKt.isBlank(strOptString2)) {
                strOptString2 = ((JSONObject) value).optString("en");
            }
            String picked = strOptString2;
            Intrinsics.checkNotNull(picked);
            return picked;
        }
        String picked2 = null;
        if (value != null && (it = value.toString()) != null && (!Intrinsics.areEqual(it, "null"))) {
            picked2 = it;
        }
        return picked2 == null ? "" : picked2;
    }

    private final List<String> localizeList(Object value, String lang) {
        JSONArray array;
        if (value instanceof JSONObject) {
            array = ((JSONObject) value).optJSONArray(lang);
            if (array == null && (array = ((JSONObject) value).optJSONArray("es")) == null) {
                array = ((JSONObject) value).optJSONArray("en");
            }
        } else {
            array = value instanceof JSONArray ? (JSONArray) value : null;
        }
        if (array == null) {
            return CollectionsKt.emptyList();
        }
        List out = new ArrayList();
        int length = array.length();
        for (int i = 0; i < length; i++) {
            String strOptString = array.optString(i);
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            String line = kotlin.text.StringsKt.trim(strOptString).toString();
            if (!kotlin.text.StringsKt.isBlank(line)) {
                out.add(line);
            }
            if (out.size() >= 40) {
                break;
            }
        }
        return out;
    }

    public final List<Integer> versionKey(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        List<Integer> list = SequencesKt.toList(SequencesKt.map(Regex.findAll$default(new Regex("\\d+"), value, 0, 2, (Object) null), new Function1<MatchResult, Integer>() { // from class: com.dino.prueba.AppUpdater$versionKey$parts$1
            public final Integer invoke(MatchResult it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return Integer.valueOf(Integer.parseInt(it.getValue()));
            }
        }));
        if (list.isEmpty()) {
            list = CollectionsKt.listOf(0);
        }
        return list;
    }

    private final int compareTo(List<Integer> list, List<Integer> list2) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        int n = Math.max(list.size(), list2.size());
        int i = 0;
        while (i < n) {
            int d = ((i < 0 || i > CollectionsKt.getLastIndex(list)) ? 0 : list.get(i)).intValue() - ((i < 0 || i > CollectionsKt.getLastIndex(list2)) ? 0 : list2.get(i)).intValue();
            if (d != 0) {
                return d;
            }
            i++;
        }
        return 0;
    }

    public final boolean packageMatches(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        String name = kotlin.text.StringsKt.substringBefore$default(kotlin.text.StringsKt.substringAfterLast$default(url, '/', (String) null, 2, (Object) null), '?', (String) null, 2, (Object) null).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(name, "toLowerCase(...)");
        if (kotlin.text.StringsKt.isBlank(name) || kotlin.text.StringsKt.contains$default(name, "-windows", false, 2, (Object) null) || kotlin.text.StringsKt.contains$default(name, "-mac", false, 2, (Object) null) || kotlin.text.StringsKt.endsWith$default(name, ".zip", false, 2, (Object) null) || kotlin.text.StringsKt.endsWith$default(name, ".exe", false, 2, (Object) null) || kotlin.text.StringsKt.endsWith$default(name, ".dmg", false, 2, (Object) null)) {
            return false;
        }
        return kotlin.text.StringsKt.endsWith$default(name, ".apk", false, 2, (Object) null);
    }

    private final boolean sameSignature(Context context, PackageInfo archive) {
        PackageInfo installed;
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                installed = context.getPackageManager().getPackageInfo(context.getPackageName(), 134217728);
            } else {
                installed = context.getPackageManager().getPackageInfo(context.getPackageName(), 64);
            }
            Intrinsics.checkNotNull(installed);
            Set<String> setSignaturesOf = signaturesOf(installed);
            Set<String> setSignaturesOf2 = signaturesOf(archive);
            if (!setSignaturesOf.isEmpty() && !setSignaturesOf2.isEmpty()) {
                return Intrinsics.areEqual(setSignaturesOf, setSignaturesOf2);
            }
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private final Set<String> signaturesOf(PackageInfo info) {
        Signature[] apkContentsSigners;
        int i = 0;
        Collection destination$iv$iv = null;
        if (Build.VERSION.SDK_INT >= 28) {
            SigningInfo signingInfo = info.signingInfo;
            if (signingInfo != null && (apkContentsSigners = signingInfo.getApkContentsSigners()) != null) {
                Collection destination$iv$iv2 = new ArrayList(apkContentsSigners.length);
                int length = apkContentsSigners.length;
                while (i < length) {
                    destination$iv$iv2.add(apkContentsSigners[i].toByteArray());
                    i++;
                }
                destination$iv$iv = (List) destination$iv$iv2;
            }
            if (destination$iv$iv == null) {
                destination$iv$iv = CollectionsKt.emptyList();
            }
        } else {
            Signature[] signatureArr = info.signatures;
            if (signatureArr != null) {
                Collection destination$iv$iv3 = new ArrayList(signatureArr.length);
                int length2 = signatureArr.length;
                while (i < length2) {
                    destination$iv$iv3.add(signatureArr[i].toByteArray());
                    i++;
                }
                destination$iv$iv = (List) destination$iv$iv3;
            }
            if (destination$iv$iv == null) {
                destination$iv$iv = CollectionsKt.emptyList();
            }
        }
        Collection raw = destination$iv$iv;
        Collection $this$map$iv = raw;
        Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            byte[] bytes = (byte[]) item$iv$iv;
            Intrinsics.checkNotNull(bytes);
            destination$iv$iv4.add(ArraysKt.joinToString$default(bytes, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1<Byte, CharSequence>() { // from class: com.dino.prueba.AppUpdater$signaturesOf$1$1
                public final CharSequence invoke(byte it) {
                    String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(it)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    return str;
                }

                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    return invoke(((Number) p1).byteValue());
                }
            }, 30, (Object) null));
        }
        return CollectionsKt.toSet((List) destination$iv$iv4);
    }

    private final boolean looksApk(File file) {
        boolean z = false;
        if (!file.isFile() || file.length() < 4) {
            return false;
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileInputStream input = fileInputStream;
            byte[] b = new byte[2];
            if (input.read(b) < 2) {
                CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                return false;
            }
            if (b[0] == 80 && b[1] == 75) {
                z = true;
            }
            CloseableKt.closeFinally(fileInputStream, (Throwable) null);
            return z;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(fileInputStream, th);
                throw th2;
            }
        }
    }
}
