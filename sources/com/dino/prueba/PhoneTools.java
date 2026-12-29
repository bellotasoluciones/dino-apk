package com.dino.prueba;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.graphics.BitmapFactory;
import android.location.Location;
import android.location.LocationManager;
import android.net.Uri;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.StatFs;
import android.provider.ContactsContract;
import android.provider.MediaStore;
import android.webkit.MimeTypeMap;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import org.json.JSONObject;

/* JADX INFO: compiled from: PhoneTools.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 `2\u00020\u0001:\u0001`B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0006\u0010\f\u001a\u00020\u0003J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0002J\u0006\u0010\u000f\u001a\u00020\u0010J\b\u0010\u0011\u001a\u00020\bH\u0002J\u0018\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\bH\u0002J\u0018\u0010\u0015\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0018\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\b\u0010\u001d\u001a\u00020\bH\u0002J \u0010\u001e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010 \u001a\u00020\bH\u0002J\u0016\u0010!\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\b2\u0006\u0010#\u001a\u00020$J\u0010\u0010%\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\t\u001a\u00020\bJ\u0012\u0010&\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\"\u001a\u00020\bH\u0002J\u0010\u0010'\u001a\u00020\b2\u0006\u0010(\u001a\u00020)H\u0002J\u0016\u0010*\u001a\u00020\b2\u0006\u0010+\u001a\u00020\b2\u0006\u0010,\u001a\u00020\bJ\u0010\u0010-\u001a\u00020\u00172\u0006\u0010.\u001a\u00020\bH\u0002J\u0010\u0010/\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u00100\u001a\u00020\b2\u0006\u00101\u001a\u00020\bH\u0002J\u0012\u00102\u001a\u0004\u0018\u00010\b2\u0006\u00103\u001a\u00020\bH\u0002J\u000e\u00104\u001a\b\u0012\u0004\u0012\u00020605H\u0002J\u0010\u00107\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0002J\b\u00108\u001a\u00020\bH\u0003J\u0010\u00109\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0002J:\u0010:\u001a\u00020\b2\u0006\u0010;\u001a\u00020<2\u0006\u0010.\u001a\u00020\b2\u0006\u0010=\u001a\u00020\b2\b\u0010>\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010?\u001a\u00020\bH\u0002J\u0010\u0010@\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0018\u0010A\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\bH\u0002J\u0010\u0010B\u001a\u00020\b2\u0006\u0010C\u001a\u00020\bH\u0002J\u000e\u0010D\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\bJ\n\u0010E\u001a\u0004\u0018\u00010\bH\u0002J\u000e\u0010F\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bJ\u0010\u0010G\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0002J \u0010H\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010I\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0002J#\u0010J\u001a\b\u0012\u0004\u0012\u00020\u001a0K2\u0006\u0010\t\u001a\u00020\bH\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\bL\u0010MJ\u001a\u0010N\u001a\u00020\b2\u0006\u00103\u001a\u00020\b2\b\b\u0002\u0010O\u001a\u00020)H\u0002J\u0018\u0010P\u001a\u00020\b2\u0006\u00103\u001a\u00020\b2\b\b\u0002\u0010O\u001a\u00020)J\u0010\u0010Q\u001a\u00020\b2\u0006\u0010#\u001a\u00020$H\u0002J\u0012\u0010R\u001a\u0004\u0018\u00010\b2\u0006\u0010S\u001a\u00020\bH\u0002J\u0010\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u00020WH\u0002J\u0012\u0010X\u001a\u0004\u0018\u00010\b2\u0006\u0010Y\u001a\u00020\bH\u0002J\u0018\u0010Z\u001a\u00020\b2\u0006\u0010[\u001a\u00020\b2\u0006\u0010\\\u001a\u00020\u001aH\u0002J\u0010\u0010]\u001a\u00020\u00172\u0006\u00103\u001a\u00020\bH\u0002J\u0018\u0010^\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010_\u001a\u00020\bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006a"}, d2 = {"Lcom/dino/prueba/PhoneTools;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "life", "Lcom/dino/prueba/LifeTools;", "analyze", "", "raw", "part", "", "appContext", "audios", "limit", "captureJpeg", "", "contacts", "copyPath", "fromRaw", "toRaw", "deletePath", "recursive", "", "deleteRecursively", "file", "Ljava/io/File;", "budget", "", "deviceInfo", "editText", "find", "replace", "execute", "name", "args", "Lorg/json/JSONObject;", "fileFor", "findNamed", "formatSize", "bytes", "", "goToShade", "mascot", "detail", "granted", "permission", "isProtectedRoot", "launchByLabel", "query", "launchFromCommand", "command", "launcherApps", "", "Landroid/content/pm/ResolveInfo;", "listDir", "location", "makeDir", "media", "uri", "Landroid/net/Uri;", "permissionLabel", "extra", "title", "mimeOf", "movePath", "normalize", "value", "openApp", "openCamera", "openFile", "photos", "readText", "start", "resolve", "Lkotlin/Result;", "resolve-IoAF18A", "(Ljava/lang/String;)Ljava/lang/Object;", "runCommand", "timeoutSec", "runShell", "search", "startComponent", "component", "startOnMain", "", "intent", "Landroid/content/Intent;", "startPackage", "packageName", "storageLine", "label", "dir", "wipesEverything", "writeText", "content", "Companion", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PhoneTools {
    private final Context context;
    private final LifeTools life;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final Set<String> CAMERA_NAMES = SetsKt.setOf(new String[]{"camara", "camera", "foto", "fotos"});

    public PhoneTools(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.life = new LifeTools(this.context);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final String execute(String name, JSONObject args) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(args, "args");
        try {
            switch (name.hashCode()) {
                case -1856030798:
                    if (name.equals("buscar_archivos")) {
                        return search(args);
                    }
                    break;
                case -1771693292:
                    if (name.equals("abrir_aplicacion")) {
                        String strOptString = args.optString("nombre");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        return openApp(strOptString);
                    }
                    break;
                case -1422540884:
                    if (name.equals("escribir_archivo")) {
                        String strOptString2 = args.optString("ruta");
                        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                        String strOptString3 = args.optString("contenido");
                        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                        return writeText(strOptString2, strOptString3);
                    }
                    break;
                case -1410823874:
                    if (name.equals("crear_carpeta")) {
                        String strOptString4 = args.optString("ruta");
                        Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                        return makeDir(strOptString4);
                    }
                    break;
                case -1383290818:
                    if (name.equals("borrar")) {
                        String strOptString5 = args.optString("ruta");
                        Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
                        return deletePath(strOptString5, args.optBoolean("recursivo", false));
                    }
                    break;
                case -1354729898:
                    if (name.equals("copiar")) {
                        String strOptString6 = args.optString("origen");
                        Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
                        String strOptString7 = args.optString("destino");
                        Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
                        return copyPath(strOptString6, strOptString7);
                    }
                    break;
                case -1288853529:
                    if (name.equals("guardar_memoria")) {
                        return this.life.memory(args);
                    }
                    break;
                case -996679309:
                    if (name.equals("leer_archivo")) {
                        String strOptString8 = args.optString("ruta");
                        Intrinsics.checkNotNullExpressionValue(strOptString8, "optString(...)");
                        return readText(strOptString8, args.optInt("inicio", 1), args.optInt("limite", 200));
                    }
                    break;
                case -813331201:
                    if (name.equals("listar_fotos")) {
                        return photos(args.optInt("limite", 20));
                    }
                    break;
                case -579683256:
                    if (name.equals("editar_archivo")) {
                        String strOptString9 = args.optString("ruta");
                        Intrinsics.checkNotNullExpressionValue(strOptString9, "optString(...)");
                        String strOptString10 = args.optString("buscar");
                        Intrinsics.checkNotNullExpressionValue(strOptString10, "optString(...)");
                        String strOptString11 = args.optString("reemplazar");
                        Intrinsics.checkNotNullExpressionValue(strOptString11, "optString(...)");
                        return editText(strOptString9, strOptString10, strOptString11);
                    }
                    break;
                case -471746611:
                    if (name.equals("ejecutar_comando")) {
                        String strOptString12 = args.optString("comando");
                        Intrinsics.checkNotNullExpressionValue(strOptString12, "optString(...)");
                        return runCommand$default(this, strOptString12, 0L, 2, null);
                    }
                    break;
                case -396526433:
                    if (name.equals("ubicacion")) {
                        return location();
                    }
                    break;
                case 104087233:
                    if (name.equals("mover")) {
                        String strOptString13 = args.optString("origen");
                        Intrinsics.checkNotNullExpressionValue(strOptString13, "optString(...)");
                        String strOptString14 = args.optString("destino");
                        Intrinsics.checkNotNullExpressionValue(strOptString14, "optString(...)");
                        return movePath(strOptString13, strOptString14);
                    }
                    break;
                case 358062949:
                    if (name.equals("info_telefono")) {
                        return deviceInfo();
                    }
                    break;
                case 418449485:
                    if (name.equals("listar_audios")) {
                        return audios(args.optInt("limite", 30));
                    }
                    break;
                case 728189856:
                    if (name.equals("gestionar_notas")) {
                        return this.life.notes(args);
                    }
                    break;
                case 940554983:
                    if (name.equals("abrir_archivo")) {
                        String strOptString15 = args.optString("ruta");
                        if (kotlin.text.StringsKt.isBlank(strOptString15)) {
                            strOptString15 = args.optString("nombre");
                        }
                        Intrinsics.checkNotNullExpressionValue(strOptString15, "ifBlank(...)");
                        return openFile(strOptString15);
                    }
                    break;
                case 1257838487:
                    if (name.equals("gestionar_tareas")) {
                        return this.life.tasks(args);
                    }
                    break;
                case 1302584838:
                    if (name.equals("listar_carpeta")) {
                        String strOptString16 = args.optString("ruta");
                        Intrinsics.checkNotNullExpressionValue(strOptString16, "optString(...)");
                        return listDir(strOptString16);
                    }
                    break;
                case 1433377556:
                    if (name.equals("listar_contactos")) {
                        return contacts();
                    }
                    break;
                case 1543287751:
                    if (name.equals("analizar_archivo")) {
                        String strOptString17 = args.optString("ruta");
                        Intrinsics.checkNotNullExpressionValue(strOptString17, "optString(...)");
                        return analyze(strOptString17, args.optInt("parte", 1));
                    }
                    break;
                case 1877542835:
                    if (name.equals("gestionar_temporizador")) {
                        return this.life.timer(args);
                    }
                    break;
            }
            return "Herramienta desconocida: " + name;
        } catch (SecurityException error) {
            String message = error.getMessage();
            if (message == null) {
                message = "falta un permiso";
            }
            return "Permiso denegado: " + message;
        } catch (Exception error2) {
            String message2 = error2.getMessage();
            if (message2 == null) {
                message2 = error2.getClass().getSimpleName();
            }
            return "No se pudo completar: " + message2;
        }
    }

    private final String listDir(String raw) {
        Object objM333resolveIoAF18A = m333resolveIoAF18A(raw);
        Throwable th = Result.exceptionOrNull-impl(objM333resolveIoAF18A);
        if (th != null) {
            String message = th.getMessage();
            return message == null ? "Ruta inválida" : message;
        }
        File dir = (File) objM333resolveIoAF18A;
        if (!dir.exists()) {
            return "No existe: " + dir.getAbsolutePath();
        }
        if (!dir.isDirectory()) {
            return "No es una carpeta: " + dir.getAbsolutePath();
        }
        File[] children = dir.listFiles();
        if (children == null) {
            return "No pude listar " + dir.getAbsolutePath() + ". Falta el permiso de todos los archivos.";
        }
        List sorted = ArraysKt.sortedWith(children, ComparisonsKt.compareBy(new Function1[]{new Function1<File, Comparable<?>>() { // from class: com.dino.prueba.PhoneTools$listDir$sorted$1
            public final Comparable<?> invoke(File it) {
                return Boolean.valueOf(!it.isDirectory());
            }
        }, new Function1<File, Comparable<?>>() { // from class: com.dino.prueba.PhoneTools$listDir$sorted$2
            public final Comparable<?> invoke(File it) {
                String name = it.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                Locale locale = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
                String lowerCase = name.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                return lowerCase;
            }
        }}));
        List shown = CollectionsKt.take(sorted, 200);
        String lines = CollectionsKt.joinToString$default(shown, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1<File, CharSequence>() { // from class: com.dino.prueba.PhoneTools$listDir$lines$1
            {
                super(1);
            }

            public final CharSequence invoke(File child) {
                if (child.isDirectory()) {
                    return "[carpeta] " + child.getName();
                }
                return "[archivo] " + child.getName() + "  " + this.this$0.formatSize(child.length());
            }
        }, 30, (Object) null);
        String extra = sorted.size() > shown.size() ? "\n…y " + (sorted.size() - shown.size()) + " más" : "";
        return "Carpeta: " + dir.getAbsolutePath() + "\n" + sorted.size() + " elementos\n" + lines + extra;
    }

    public final byte[] captureJpeg() {
        return PhoneCamera.INSTANCE.snap(this.context);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x0055  */
    public final String goToShade(String mascot, String detail) {
        MascotKind kind;
        Intrinsics.checkNotNullParameter(mascot, "mascot");
        Intrinsics.checkNotNullParameter(detail, "detail");
        Locale locale = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
        String lowerCase = mascot.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        switch (lowerCase) {
            case "panter":
                kind = MascotKind.Panter;
                break;
            case "luna":
                kind = MascotKind.Luna;
                break;
            case "sara":
                kind = MascotKind.Sara;
                break;
            case "atlas":
                kind = MascotKind.Atlas;
                break;
            default:
                kind = MascotKind.Dino;
                break;
        }
        DinoPresence.start$default(DinoPresence.INSTANCE, this.context, kind, detail, null, DskMode.INSTANCE.active(this.context), 8, null);
        DskGuard.INSTANCE.markAiLeft();
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.dino.prueba.PhoneTools$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                PhoneTools.goToShade$lambda$2(this.f$0);
            }
        });
        return "Ya estoy en la barra de notificaciones.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void goToShade$lambda$2(PhoneTools this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Context context = this$0.context;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            activity.moveTaskToBack(true);
        }
    }

    public final File fileFor(String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        Object objM333resolveIoAF18A = m333resolveIoAF18A(raw);
        if (Result.isFailure-impl(objM333resolveIoAF18A)) {
            objM333resolveIoAF18A = null;
        }
        return (File) objM333resolveIoAF18A;
    }

    /* JADX INFO: renamed from: appContext, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    private final String readText(String raw, int start, int limit) {
        Object objM333resolveIoAF18A = m333resolveIoAF18A(raw);
        Throwable it = Result.exceptionOrNull-impl(objM333resolveIoAF18A);
        if (it == null) {
            File file = (File) objM333resolveIoAF18A;
            return DskMode.INSTANCE.isKeyFile(this.context, file) ? DskMode.LOCK_REPLY : OfficeFiles.INSTANCE.read(file, start, limit);
        }
        String message = it.getMessage();
        return message == null ? "Ruta inválida" : message;
    }

    private final String search(JSONObject args) {
        String strOptString = args.optString("ruta");
        if (kotlin.text.StringsKt.isBlank(strOptString)) {
            strOptString = args.optString("carpeta");
        }
        String folder = strOptString;
        String strOptString2 = args.optString("consulta");
        if (kotlin.text.StringsKt.isBlank(strOptString2)) {
            strOptString2 = args.optString("texto");
        }
        String query = strOptString2;
        String strOptString3 = args.optString("modo");
        if (kotlin.text.StringsKt.isBlank(strOptString3)) {
            strOptString3 = "nombre";
        }
        String mode = strOptString3;
        String str = folder;
        if (kotlin.text.StringsKt.isBlank(str)) {
            str = "raiz";
        }
        Intrinsics.checkNotNullExpressionValue(str, "ifBlank(...)");
        Object objM333resolveIoAF18A = m333resolveIoAF18A(str);
        Throwable it = Result.exceptionOrNull-impl(objM333resolveIoAF18A);
        if (it != null) {
            String message = it.getMessage();
            return message == null ? "Ruta inválida" : message;
        }
        File root = (File) objM333resolveIoAF18A;
        OfficeFiles officeFiles = OfficeFiles.INSTANCE;
        Intrinsics.checkNotNull(query);
        Intrinsics.checkNotNull(mode);
        return officeFiles.search(root, query, mode);
    }

    private final String writeText(String raw, String content) {
        Object objM333resolveIoAF18A = m333resolveIoAF18A(raw);
        Throwable it = Result.exceptionOrNull-impl(objM333resolveIoAF18A);
        if (it == null) {
            File file = (File) objM333resolveIoAF18A;
            return DskMode.INSTANCE.onLockedUsb(this.context, file) ? DskMode.LOCK_REPLY : OfficeFiles.INSTANCE.write(file, content);
        }
        String message = it.getMessage();
        return message == null ? "Ruta inválida" : message;
    }

    private final String editText(String raw, String find, String replace) {
        Object objM333resolveIoAF18A = m333resolveIoAF18A(raw);
        Throwable it = Result.exceptionOrNull-impl(objM333resolveIoAF18A);
        if (it == null) {
            File file = (File) objM333resolveIoAF18A;
            return DskMode.INSTANCE.onLockedUsb(this.context, file) ? DskMode.LOCK_REPLY : OfficeFiles.INSTANCE.edit(file, find, replace);
        }
        String message = it.getMessage();
        return message == null ? "Ruta inválida" : message;
    }

    private final String analyze(String raw, int part) {
        Object objM333resolveIoAF18A = m333resolveIoAF18A(raw);
        Throwable th = Result.exceptionOrNull-impl(objM333resolveIoAF18A);
        if (th != null) {
            String message = th.getMessage();
            return message == null ? "Ruta inválida" : message;
        }
        File file = (File) objM333resolveIoAF18A;
        if (DskMode.INSTANCE.isKeyFile(this.context, file)) {
            return DskMode.LOCK_REPLY;
        }
        String report = OfficeFiles.INSTANCE.analyze(file, part);
        if (!file.isFile()) {
            return report;
        }
        String extension = FilesKt.getExtension(file);
        Locale locale = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
        String ext = extension.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(ext, "toLowerCase(...)");
        if (SetsKt.setOf(new String[]{"png", "jpg", "jpeg", "webp", "gif", "bmp"}).contains(ext)) {
            BitmapFactory.Options $this$analyze_u24lambda_u2412 = new BitmapFactory.Options();
            $this$analyze_u24lambda_u2412.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(file.getAbsolutePath(), $this$analyze_u24lambda_u2412);
            if ($this$analyze_u24lambda_u2412.outWidth > 0) {
                return kotlin.text.StringsKt.replace$default(report, "Imagen", "Imagen de " + $this$analyze_u24lambda_u2412.outWidth + " x " + $this$analyze_u24lambda_u2412.outHeight, false, 4, (Object) null);
            }
        }
        return report;
    }

    private final String deletePath(String raw, boolean recursive) {
        Object objM333resolveIoAF18A = m333resolveIoAF18A(raw);
        Throwable th = Result.exceptionOrNull-impl(objM333resolveIoAF18A);
        if (th != null) {
            String message = th.getMessage();
            return message == null ? "Ruta inválida" : message;
        }
        File file = (File) objM333resolveIoAF18A;
        if (DskMode.INSTANCE.onLockedUsb(this.context, file)) {
            return DskMode.LOCK_REPLY;
        }
        if (isProtectedRoot(file)) {
            return "No borro la raíz del almacenamiento. Indica un archivo o una carpeta concreta.";
        }
        if (!file.exists()) {
            return "No existe: " + file.getAbsolutePath();
        }
        if (file.isDirectory()) {
            String[] list = file.list();
            int inside = list != null ? list.length : 0;
            if (inside > 0 && !recursive) {
                return "Es una carpeta con " + inside + " elementos. Para borrarla completa, llama otra vez a borrar con recursivo true.";
            }
        }
        int[] budget = {4000};
        int removed = deleteRecursively(file, budget);
        if (file.exists() && removed == 0) {
            return "No pude borrar " + file.getAbsolutePath() + ".";
        }
        String pending = file.exists() ? " Quedaron elementos sin borrar." : "";
        return "Borré " + removed + " en " + file.getAbsolutePath() + "." + pending;
    }

    private final String movePath(String fromRaw, String toRaw) {
        Object objM333resolveIoAF18A = m333resolveIoAF18A(fromRaw);
        Throwable it = Result.exceptionOrNull-impl(objM333resolveIoAF18A);
        if (it != null) {
            String message = it.getMessage();
            return message == null ? "Ruta inválida" : message;
        }
        File from = (File) objM333resolveIoAF18A;
        Object objM333resolveIoAF18A2 = m333resolveIoAF18A(toRaw);
        Throwable it2 = Result.exceptionOrNull-impl(objM333resolveIoAF18A2);
        if (it2 != null) {
            String message2 = it2.getMessage();
            return message2 == null ? "Ruta inválida" : message2;
        }
        File to = (File) objM333resolveIoAF18A2;
        if (DskMode.INSTANCE.onLockedUsb(this.context, from) || DskMode.INSTANCE.onLockedUsb(this.context, to)) {
            return DskMode.LOCK_REPLY;
        }
        if (isProtectedRoot(from)) {
            return "No muevo la raíz del almacenamiento.";
        }
        if (!from.exists()) {
            return "No existe: " + from.getAbsolutePath();
        }
        File dest = (to.exists() && to.isDirectory()) ? new File(to, from.getName()) : to;
        if (dest.exists()) {
            return "Ya existe: " + dest.getAbsolutePath();
        }
        File parentFile = dest.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        if (from.renameTo(dest)) {
            return "Moví " + from.getAbsolutePath() + " a " + dest.getAbsolutePath() + ".";
        }
        if (from.isDirectory()) {
            return "No pude mover la carpeta. Usa ejecutar_comando con mv.";
        }
        FilesKt.copyTo$default(from, dest, false, 0, 4, (Object) null);
        if (!from.delete()) {
            return "Copié el archivo, pero el original sigue en " + from.getAbsolutePath() + ".";
        }
        return "Moví " + from.getAbsolutePath() + " a " + dest.getAbsolutePath() + ".";
    }

    private final String copyPath(String fromRaw, String toRaw) {
        Object objM333resolveIoAF18A = m333resolveIoAF18A(fromRaw);
        Throwable it = Result.exceptionOrNull-impl(objM333resolveIoAF18A);
        if (it != null) {
            String message = it.getMessage();
            return message == null ? "Ruta inválida" : message;
        }
        File from = (File) objM333resolveIoAF18A;
        Object objM333resolveIoAF18A2 = m333resolveIoAF18A(toRaw);
        Throwable it2 = Result.exceptionOrNull-impl(objM333resolveIoAF18A2);
        if (it2 != null) {
            String message2 = it2.getMessage();
            return message2 == null ? "Ruta inválida" : message2;
        }
        File to = (File) objM333resolveIoAF18A2;
        if (DskMode.INSTANCE.onLockedUsb(this.context, to) || DskMode.INSTANCE.isKeyFile(this.context, from)) {
            return DskMode.LOCK_REPLY;
        }
        if (!from.exists()) {
            return "No existe: " + from.getAbsolutePath();
        }
        if (from.isDirectory()) {
            return "Para copiar una carpeta usa ejecutar_comando con cp -r.";
        }
        File dest = (to.exists() && to.isDirectory()) ? new File(to, from.getName()) : to;
        if (dest.exists()) {
            return "Ya existe: " + dest.getAbsolutePath();
        }
        File parentFile = dest.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        FilesKt.copyTo$default(from, dest, false, 0, 4, (Object) null);
        return "Copié " + from.getAbsolutePath() + " a " + dest.getAbsolutePath() + ".";
    }

    private final String makeDir(String raw) {
        Object objM333resolveIoAF18A = m333resolveIoAF18A(raw);
        Throwable it = Result.exceptionOrNull-impl(objM333resolveIoAF18A);
        if (it != null) {
            String message = it.getMessage();
            return message == null ? "Ruta inválida" : message;
        }
        File dir = (File) objM333resolveIoAF18A;
        if (DskMode.INSTANCE.onLockedUsb(this.context, dir)) {
            return DskMode.LOCK_REPLY;
        }
        if (dir.exists() && dir.isDirectory()) {
            return "La carpeta ya existe: " + dir.getAbsolutePath();
        }
        if (dir.exists()) {
            return "Ya hay un archivo con ese nombre: " + dir.getAbsolutePath();
        }
        if (dir.mkdirs()) {
            return "Creé la carpeta " + dir.getAbsolutePath() + ".";
        }
        return "No pude crear " + dir.getAbsolutePath() + ".";
    }

    public static /* synthetic */ String runShell$default(PhoneTools phoneTools, String str, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 25;
        }
        return phoneTools.runShell(str, j);
    }

    public final String runShell(String command, long timeoutSec) {
        Intrinsics.checkNotNullParameter(command, "command");
        return runCommand(command, timeoutSec);
    }

    static /* synthetic */ String runCommand$default(PhoneTools phoneTools, String str, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 25;
        }
        return phoneTools.runCommand(str, j);
    }

    private final String runCommand(String command, long timeoutSec) throws Exception {
        String cmd = kotlin.text.StringsKt.trim(command).toString();
        if (cmd.length() == 0) {
            return "Comando vacío.";
        }
        if (cmd.length() > 4000) {
            return "Comando demasiado largo.";
        }
        if (wipesEverything(cmd)) {
            return "Ese comando borra todo el almacenamiento. Pide un archivo o una carpeta concreta.";
        }
        if (DskMode.INSTANCE.commandTouchesLocked(this.context, cmd)) {
            return DskMode.LOCK_REPLY;
        }
        String launched = launchFromCommand(cmd);
        if (launched != null) {
            return launched;
        }
        final Process process = new ProcessBuilder("/system/bin/sh", "-c", cmd).directory(Environment.getExternalStorageDirectory()).redirectErrorStream(true).start();
        final StringBuilder output = new StringBuilder();
        Thread reader = new Thread(new Runnable() { // from class: com.dino.prueba.PhoneTools$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                PhoneTools.runCommand$lambda$20(process, output);
            }
        });
        reader.start();
        boolean finished = process.waitFor(timeoutSec, TimeUnit.SECONDS);
        if (!finished) {
            process.destroyForcibly();
            reader.join(1000L);
            String string = output.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return "El comando tardó más de " + timeoutSec + " segundos y lo corté.\n" + kotlin.text.StringsKt.trim(string).toString();
        }
        reader.join(2000L);
        String string2 = output.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        String text = kotlin.text.StringsKt.trim(string2).toString();
        String shown = text.length() > 12000 ? kotlin.text.StringsKt.take(text, 12000) + "\n…recortado" : text;
        int iExitValue = process.exitValue();
        String str = shown;
        if (kotlin.text.StringsKt.isBlank(str)) {
            str = "(sin salida)";
        }
        return "Código " + iExitValue + "\n" + ((Object) str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runCommand$lambda$20(Process $process, StringBuilder $output) {
        Intrinsics.checkNotNullParameter($output, "$output");
        try {
            InputStream inputStream = $process.getInputStream();
            Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
            Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                BufferedReader stream = bufferedReader;
                char[] buffer = new char[2048];
                while (true) {
                    int count = stream.read(buffer);
                    if (count < 0) {
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(bufferedReader, (Throwable) null);
                        return;
                    } else {
                        int room = 16000 - $output.length();
                        if (room > 0) {
                            $output.append(buffer, 0, RangesKt.coerceAtMost(count, room));
                        }
                    }
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
        }
    }

    public final String openFile(String raw) throws Exception {
        File fileFindNamed;
        Intrinsics.checkNotNullParameter(raw, "raw");
        String asked = kotlin.text.StringsKt.trim(raw).toString();
        if (asked.length() == 0) {
            return "Falta la ruta del archivo.";
        }
        Object objM333resolveIoAF18A = m333resolveIoAF18A(asked);
        Throwable th = Result.exceptionOrNull-impl(objM333resolveIoAF18A);
        if (th != null) {
            String message = th.getMessage();
            return message == null ? "Ruta inválida" : message;
        }
        File resolved = (File) objM333resolveIoAF18A;
        if (DskMode.INSTANCE.isKeyFile(this.context, resolved)) {
            return DskMode.LOCK_REPLY;
        }
        if (resolved.isDirectory()) {
            return "Eso es una carpeta, no un archivo: " + resolved.getAbsolutePath();
        }
        if (resolved.isFile()) {
            fileFindNamed = resolved;
        } else {
            String name = new File(asked).getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            fileFindNamed = findNamed(name);
            if (fileFindNamed == null) {
                return "No existe: " + resolved.getAbsolutePath();
            }
        }
        File file = fileFindNamed;
        try {
            Uri uri = FileProvider.getUriForFile(this.context, this.context.getPackageName() + ".files", file);
            String mime = mimeOf(file);
            Intent intent = new Intent("android.intent.action.VIEW").setDataAndType(uri, mime).addFlags(268435457);
            Intrinsics.checkNotNullExpressionValue(intent, "addFlags(...)");
            Iterable iterableQueryIntentActivities = this.context.getPackageManager().queryIntentActivities(intent, 0);
            Intrinsics.checkNotNullExpressionValue(iterableQueryIntentActivities, "queryIntentActivities(...)");
            Iterable $this$forEach$iv = iterableQueryIntentActivities;
            for (Object element$iv : $this$forEach$iv) {
                ResolveInfo info = (ResolveInfo) element$iv;
                this.context.grantUriPermission(info.activityInfo.packageName, uri, 1);
                $this$forEach$iv = $this$forEach$iv;
            }
            try {
                DskGuard.INSTANCE.markAiLeft();
                startOnMain(intent);
                return "Abrí " + file.getName() + " en pantalla.";
            } catch (ActivityNotFoundException e) {
                return "No hay una aplicación en este teléfono que abra " + file.getName() + ".";
            }
        } catch (Exception error) {
            return "No pude preparar " + file.getName() + " para abrirlo: " + error.getMessage();
        }
    }

    private final File findNamed(String name) {
        int i;
        int seen;
        boolean z;
        String needle = kotlin.text.StringsKt.trim(name).toString();
        int i2 = 2;
        if (needle.length() >= 2) {
            int i3 = 0;
            if (!kotlin.text.StringsKt.contains$default(needle, '/', false, 2, (Object) null)) {
                if (kotlin.text.StringsKt.contains$default(needle, '\\', false, 2, (Object) null)) {
                    return null;
                }
                boolean z2 = true;
                List<File> roots = CollectionsKt.listOf(new File[]{Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS), Environment.getExternalStorageDirectory()});
                long deadline = System.currentTimeMillis() + ((long) 6000);
                int seen2 = 0;
                for (File root : roots) {
                    if (root.exists()) {
                        Collection arrayDeque = new ArrayDeque();
                        Intrinsics.checkNotNull(root);
                        arrayDeque.add(root);
                        while ((arrayDeque.isEmpty() ^ z2) && seen2 < 4000 && System.currentTimeMillis() < deadline) {
                            File dir = (File) arrayDeque.removeFirst();
                            File[] children = dir.listFiles();
                            if (children != null) {
                                int length = children.length;
                                int i4 = i3;
                                while (i4 < length) {
                                    File child = children[i4];
                                    int seen3 = seen2 + 1;
                                    if (!child.isDirectory()) {
                                        i = i3;
                                        seen = i2;
                                        z = true;
                                        if (kotlin.text.StringsKt.equals(child.getName(), needle, true)) {
                                            return child;
                                        }
                                    } else if (kotlin.text.StringsKt.equals(child.getName(), "Android", z2) && Intrinsics.areEqual(dir, Environment.getExternalStorageDirectory())) {
                                        z = z2;
                                        seen = 2;
                                        i = 0;
                                    } else {
                                        String name2 = child.getName();
                                        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                                        seen = 2;
                                        i = 0;
                                        if (!kotlin.text.StringsKt.startsWith$default(name2, ".", false, 2, (Object) null)) {
                                            Intrinsics.checkNotNull(child);
                                            arrayDeque.add(child);
                                        }
                                        z = true;
                                    }
                                    i4++;
                                    i3 = i;
                                    roots = roots;
                                    z2 = z;
                                    i2 = seen;
                                    seen2 = seen3;
                                }
                                int seen4 = seen2;
                                int seen5 = i2;
                                z2 = z2;
                                i2 = seen5;
                                seen2 = seen4;
                            }
                        }
                        int seen6 = seen2;
                        int seen7 = i2;
                        i3 = i3;
                        roots = roots;
                        z2 = z2;
                        i2 = seen7;
                        seen2 = seen6;
                    } else {
                        int seen8 = seen2;
                        int seen9 = i2;
                        z2 = z2;
                        i2 = seen9;
                        seen2 = seen8;
                    }
                }
                return null;
            }
        }
        return null;
    }

    private final String mimeOf(File file) {
        String extension = FilesKt.getExtension(file);
        Locale locale = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
        String ext = extension.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(ext, "toLowerCase(...)");
        Map known = MapsKt.mapOf(new Pair[]{TuplesKt.to("pdf", "application/pdf"), TuplesKt.to("doc", "application/msword"), TuplesKt.to("docx", "application/vnd.openxmlformats-officedocument.wordprocessingml.document"), TuplesKt.to("xls", "application/vnd.ms-excel"), TuplesKt.to("xlsx", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"), TuplesKt.to("ppt", "application/vnd.ms-powerpoint"), TuplesKt.to("pptx", "application/vnd.openxmlformats-officedocument.presentationml.presentation"), TuplesKt.to("txt", "text/plain"), TuplesKt.to("csv", "text/csv"), TuplesKt.to("json", "application/json"), TuplesKt.to("html", "text/html"), TuplesKt.to("htm", "text/html"), TuplesKt.to("png", "image/png"), TuplesKt.to("jpg", "image/jpeg"), TuplesKt.to("jpeg", "image/jpeg"), TuplesKt.to("webp", "image/webp"), TuplesKt.to("gif", "image/gif"), TuplesKt.to("mp3", "audio/mpeg"), TuplesKt.to("wav", "audio/wav"), TuplesKt.to("mp4", "video/mp4"), TuplesKt.to("zip", "application/zip")});
        String str = (String) known.get(ext);
        if (str != null) {
            return str;
        }
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(ext);
        return mimeTypeFromExtension == null ? "*/*" : mimeTypeFromExtension;
    }

    public final String openApp(String name) {
        String byPackage;
        String camera;
        Intrinsics.checkNotNullParameter(name, "name");
        String query = kotlin.text.StringsKt.trim(name).toString();
        if (query.length() == 0) {
            return "Falta el nombre de la aplicación.";
        }
        String key = normalize(query);
        if (!CAMERA_NAMES.contains(key) || (camera = openCamera()) == null) {
            return (!kotlin.text.StringsKt.contains$default(query, '.', false, 2, (Object) null) || (byPackage = startPackage(query)) == null) ? launchByLabel(query) : byPackage;
        }
        return camera;
    }

    private final String launchFromCommand(String command) throws Exception {
        String it;
        String it2;
        List groupValues;
        String it3;
        List groupValues2;
        String str;
        List groupValues3;
        String compact = kotlin.text.StringsKt.trim(command).toString();
        boolean wantsApp = new Regex("\\b(am\\s+start|monkey)\\b").containsMatchIn(compact);
        String packageName = null;
        if (!wantsApp && !kotlin.text.StringsKt.contains(compact, "STILL_IMAGE_CAMERA", true)) {
            return null;
        }
        if ((kotlin.text.StringsKt.contains(compact, "STILL_IMAGE_CAMERA", true) || kotlin.text.StringsKt.contains(compact, "IMAGE_CAPTURE", true)) && (it = openCamera()) != null) {
            return it;
        }
        MatchResult matchResultFind$default = Regex.find$default(new Regex("-n\\s+(\\S+)"), compact, 0, 2, (Object) null);
        String component = (matchResultFind$default == null || (groupValues3 = matchResultFind$default.getGroupValues()) == null) ? null : (String) CollectionsKt.getOrNull(groupValues3, 1);
        if (component != null) {
            String pkg = kotlin.text.StringsKt.trim(kotlin.text.StringsKt.substringBefore$default(component, '/', (String) null, 2, (Object) null), new char[]{'\"'});
            String it4 = startPackage(pkg);
            if (it4 != null) {
                return it4;
            }
            String it5 = startComponent(kotlin.text.StringsKt.trim(component, new char[]{'\"'}));
            if (it5 != null) {
                return it5;
            }
        }
        MatchResult matchResultFind$default2 = Regex.find$default(new Regex("-p\\s+(\\S+)"), compact, 0, 2, (Object) null);
        String flagged = (matchResultFind$default2 == null || (groupValues2 = matchResultFind$default2.getGroupValues()) == null || (str = (String) CollectionsKt.getOrNull(groupValues2, 1)) == null) ? null : kotlin.text.StringsKt.trim(str, new char[]{'\"'});
        if (flagged != null && (it3 = startPackage(flagged)) != null) {
            return it3;
        }
        MatchResult matchResultFind$default3 = Regex.find$default(new Regex("\\b([a-zA-Z]\\w*(?:\\.[a-zA-Z]\\w*){2,})\\b"), compact, 0, 2, (Object) null);
        if (matchResultFind$default3 != null && (groupValues = matchResultFind$default3.getGroupValues()) != null) {
            packageName = (String) CollectionsKt.getOrNull(groupValues, 1);
        }
        return (packageName == null || (it2 = startPackage(packageName)) == null) ? "Ese comando intenta abrir una app desde la terminal y Android lo bloquea. Usa abrir_aplicacion con el nombre visible, por ejemplo cámara." : it2;
    }

    private final String openCamera() throws Exception {
        List<Intent> intents = CollectionsKt.listOf(new Intent("android.media.action.STILL_IMAGE_CAMERA"));
        for (Intent intent : intents) {
            intent.addFlags(268435456);
            if (intent.resolveActivity(this.context.getPackageManager()) != null) {
                startOnMain(intent);
                return "Abrí la cámara.";
            }
        }
        List<String> known = CollectionsKt.listOf(new String[]{"com.sec.android.app.camera", "com.android.camera", "com.android.camera2", "com.google.android.GoogleCamera", "com.huawei.camera", "com.oplus.camera", "com.motorola.camera2", "com.oneplus.camera", "org.codeaurora.snapcam"});
        for (String pkg : known) {
            String it = startPackage(pkg);
            if (it != null) {
                return it;
            }
        }
        String it2 = launchByLabel("cámara");
        if (!kotlin.text.StringsKt.startsWith$default(it2, "No encontré", false, 2, (Object) null)) {
            return it2;
        }
        return null;
    }

    private final String startPackage(String packageName) throws Exception {
        Intent launch = this.context.getPackageManager().getLaunchIntentForPackage(packageName);
        if (launch == null) {
            return null;
        }
        launch.addFlags(268435456);
        startOnMain(launch);
        CharSequence label = this.context.getPackageManager().getApplicationLabel(this.context.getPackageManager().getApplicationInfo(packageName, 0));
        Intrinsics.checkNotNullExpressionValue(label, "getApplicationLabel(...)");
        return "Abrí " + ((Object) label) + ".";
    }

    private final String startComponent(String component) throws Exception {
        String pkg = kotlin.text.StringsKt.substringBefore$default(component, '/', (String) null, 2, (Object) null);
        String cls = kotlin.text.StringsKt.substringAfter$default(component, '/', (String) null, 2, (Object) null);
        if (kotlin.text.StringsKt.startsWith$default(cls, ".", false, 2, (Object) null)) {
            cls = pkg + cls;
        }
        Intent intent = new Intent("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER").setClassName(pkg, cls).addFlags(268435456);
        Intrinsics.checkNotNullExpressionValue(intent, "addFlags(...)");
        if (intent.resolveActivity(this.context.getPackageManager()) == null) {
            return null;
        }
        startOnMain(intent);
        return "Abrí " + cls + ".";
    }

    private final String launchByLabel(String query) throws Exception {
        ResolveInfo match;
        List apps;
        Iterable $this$map$iv;
        int $i$f$map;
        Iterable $this$mapTo$iv$iv;
        int i;
        List apps2 = launcherApps();
        String key = normalize(query);
        if (key.length() == 0) {
            return "Falta el nombre de la aplicación.";
        }
        List $this$map$iv2 = apps2;
        int $i$f$map2 = 0;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        Iterable $this$mapTo$iv$iv2 = $this$map$iv2;
        for (Object item$iv$iv : $this$mapTo$iv$iv2) {
            ResolveInfo info = (ResolveInfo) item$iv$iv;
            String label = info.loadLabel(this.context.getPackageManager()).toString();
            String pkg = info.activityInfo.packageName;
            if (Intrinsics.areEqual(normalize(label), key)) {
                apps = apps2;
                $this$map$iv = $this$map$iv2;
                $i$f$map = $i$f$map2;
                $this$mapTo$iv$iv = $this$mapTo$iv$iv2;
                i = 0;
            } else if (kotlin.text.StringsKt.equals(pkg, query, true)) {
                apps = apps2;
                $this$map$iv = $this$map$iv2;
                i = 1;
                $i$f$map = $i$f$map2;
                $this$mapTo$iv$iv = $this$mapTo$iv$iv2;
            } else {
                apps = apps2;
                $this$map$iv = $this$map$iv2;
                $i$f$map = $i$f$map2;
                $this$mapTo$iv$iv = $this$mapTo$iv$iv2;
                if (kotlin.text.StringsKt.contains$default(normalize(label), key, false, 2, (Object) null)) {
                    i = 2;
                } else {
                    Intrinsics.checkNotNull(pkg);
                    i = kotlin.text.StringsKt.contains$default(normalize(pkg), key, false, 2, (Object) null) ? 3 : 9;
                }
            }
            int score = i;
            destination$iv$iv.add(TuplesKt.to(info, Integer.valueOf(score)));
            apps2 = apps;
            $this$map$iv2 = $this$map$iv;
            $i$f$map2 = $i$f$map;
            $this$mapTo$iv$iv2 = $this$mapTo$iv$iv;
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            Pair it = (Pair) element$iv$iv;
            if (((Number) it.getSecond()).intValue() < 9) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        Iterable $this$sortedBy$iv = (List) destination$iv$iv2;
        List ranked = CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.dino.prueba.PhoneTools$launchByLabel$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Pair it2 = (Pair) t;
                Integer num = (Integer) it2.getSecond();
                Pair it3 = (Pair) t2;
                return ComparisonsKt.compareValues(num, (Integer) it3.getSecond());
            }
        });
        Pair pair = (Pair) CollectionsKt.firstOrNull(ranked);
        if (pair == null || (match = (ResolveInfo) pair.getFirst()) == null) {
            return "No encontré una aplicación llamada \"" + query + "\".";
        }
        ActivityInfo activity = match.activityInfo;
        Intent intent = new Intent("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER").setClassName(activity.packageName, activity.name).addFlags(268435456);
        Intrinsics.checkNotNullExpressionValue(intent, "addFlags(...)");
        startOnMain(intent);
        return "Abrí " + ((Object) match.loadLabel(this.context.getPackageManager())) + ".";
    }

    private final List<ResolveInfo> launcherApps() {
        Intent intent = new Intent("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER");
        Intrinsics.checkNotNullExpressionValue(intent, "addCategory(...)");
        List<ResolveInfo> listQueryIntentActivities = this.context.getPackageManager().queryIntentActivities(intent, 0);
        Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "queryIntentActivities(...)");
        return listQueryIntentActivities;
    }

    private final void startOnMain(final Intent intent) throws Exception {
        DskGuard.INSTANCE.markAiLeft();
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            this.context.startActivity(intent);
            return;
        }
        final CountDownLatch done = new CountDownLatch(1);
        final Ref.ObjectRef error = new Ref.ObjectRef();
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.dino.prueba.PhoneTools$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                PhoneTools.startOnMain$lambda$34(this.f$0, intent, error, done);
            }
        });
        if (!done.await(5L, TimeUnit.SECONDS)) {
            throw new IllegalStateException("El teléfono no alcanzó a abrir la aplicación.");
        }
        Exception it = (Exception) error.element;
        if (it != null) {
            throw it;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startOnMain$lambda$34(PhoneTools this$0, Intent $intent, Ref.ObjectRef $error, CountDownLatch $done) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($intent, "$intent");
        Intrinsics.checkNotNullParameter($error, "$error");
        Intrinsics.checkNotNullParameter($done, "$done");
        try {
            try {
                this$0.context.startActivity($intent);
            } catch (Exception caught) {
                $error.element = caught;
            }
        } finally {
            $done.countDown();
        }
    }

    private final String normalize(String value) {
        Locale locale = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
        String lowerCase = value.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return kotlin.text.StringsKt.trim(kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(lowerCase, (char) 225, 'a', false, 4, (Object) null), (char) 233, 'e', false, 4, (Object) null), (char) 237, 'i', false, 4, (Object) null), (char) 243, 'o', false, 4, (Object) null), (char) 250, 'u', false, 4, (Object) null), (char) 252, 'u', false, 4, (Object) null)).toString();
    }

    private final int deleteRecursively(File file, int[] budget) {
        File[] fileArrListFiles;
        if (budget[0] <= 0) {
            return 0;
        }
        int count = 0;
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                Intrinsics.checkNotNull(file2);
                count += deleteRecursively(file2, budget);
            }
        }
        if (budget[0] > 0 && file.delete()) {
            budget[0] = budget[0] - 1;
            return count + 1;
        }
        return count;
    }

    private final boolean isProtectedRoot(File file) throws IOException {
        String canonicalPath = file.getCanonicalPath();
        Intrinsics.checkNotNullExpressionValue(canonicalPath, "getCanonicalPath(...)");
        String path = kotlin.text.StringsKt.trimEnd(canonicalPath, new char[]{'/'});
        String canonicalPath2 = Environment.getExternalStorageDirectory().getCanonicalPath();
        Intrinsics.checkNotNullExpressionValue(canonicalPath2, "getCanonicalPath(...)");
        String root = kotlin.text.StringsKt.trimEnd(canonicalPath2, new char[]{'/'});
        return SetsKt.setOf(new String[]{root, "/storage/emulated/0", "/sdcard", "/storage", "/storage/emulated", "/data", ""}).contains(path);
    }

    private final boolean wipesEverything(String command) {
        Locale locale = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
        String compact = command.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(compact, "toLowerCase(...)");
        if (!new Regex("\\brm\\b").containsMatchIn(compact)) {
            return false;
        }
        Iterable banned = CollectionsKt.listOf(new Regex[]{new Regex("\\brm\\b[^;&|\\n]*\\s+/\\s*($|[;&|])"), new Regex("\\brm\\b[^;&|\\n]*\\s+/\\*\\s*($|[;&|])"), new Regex("\\brm\\b[^;&|\\n]*\\s+/sdcard\\s*($|[;&|])"), new Regex("\\brm\\b[^;&|\\n]*\\s+/storage\\s*($|[;&|])"), new Regex("\\brm\\b[^;&|\\n]*\\s+/storage/emulated\\s*($|[;&|])"), new Regex("\\brm\\b[^;&|\\n]*\\s+/storage/emulated/0\\s*($|[;&|])"), new Regex("\\brm\\b[^;&|\\n]*\\s+/data\\s*($|[;&|])")});
        Iterable $this$any$iv = banned;
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            Regex it = (Regex) element$iv;
            if (it.containsMatchIn(compact)) {
                return true;
            }
        }
        return false;
    }

    private final String deviceInfo() {
        String files;
        BatteryManager batteryManager = (BatteryManager) this.context.getSystemService(BatteryManager.class);
        Integer battery = batteryManager != null ? Integer.valueOf(batteryManager.getIntProperty(4)) : null;
        File dataDirectory = Environment.getDataDirectory();
        Intrinsics.checkNotNullExpressionValue(dataDirectory, "getDataDirectory(...)");
        String data = storageLine("Interno", dataDirectory);
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        Intrinsics.checkNotNullExpressionValue(externalStorageDirectory, "getExternalStorageDirectory(...)");
        String external = storageLine("Almacenamiento", externalStorageDirectory);
        if (Build.VERSION.SDK_INT >= 30) {
            files = Environment.isExternalStorageManager() ? "todos los archivos: sí" : "todos los archivos: no";
        } else {
            files = "almacenamiento legado";
        }
        String screen = PermissionDoor.INSTANCE.screenOn(this.context) ? "control de pantalla: sí" : "control de pantalla: no";
        LocalDateTime now = LocalDateTime.now();
        String stamp = now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
        String[] strArr = new String[9];
        strArr[0] = "Marca: " + Build.MANUFACTURER;
        strArr[1] = "Modelo: " + Build.MODEL;
        strArr[2] = "Android: " + Build.VERSION.RELEASE + " (SDK " + Build.VERSION.SDK_INT + ")";
        strArr[3] = "Batería: " + (battery == null ? "desconocida" : battery) + "%";
        strArr[4] = "Ahora: " + stamp;
        strArr[5] = data;
        strArr[6] = external;
        strArr[7] = files;
        strArr[8] = screen;
        return CollectionsKt.joinToString$default(CollectionsKt.listOf(strArr), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    private final String location() {
        Object maxElem$iv;
        Object obj;
        if (!granted("android.permission.ACCESS_FINE_LOCATION") && !granted("android.permission.ACCESS_COARSE_LOCATION")) {
            return "Falta el permiso de ubicación.";
        }
        Object systemService = this.context.getSystemService("location");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.location.LocationManager");
        LocationManager manager = (LocationManager) systemService;
        Iterable providers = manager.getProviders(true);
        Intrinsics.checkNotNullExpressionValue(providers, "getProviders(...)");
        Iterable $this$mapNotNull$iv = providers;
        Collection destination$iv$iv = new ArrayList();
        Iterator it = $this$mapNotNull$iv.iterator();
        while (true) {
            maxElem$iv = null;
            if (!it.hasNext()) {
                break;
            }
            Object element$iv$iv$iv = it.next();
            String provider = (String) element$iv$iv$iv;
            try {
                Result.Companion companion = Result.Companion;
                PhoneTools phoneTools = this;
                obj = Result.constructor-impl(manager.getLastKnownLocation(provider));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            maxElem$iv = Result.isFailure-impl(obj) ? null : obj;
            Location location = (Location) maxElem$iv;
            if (location != null) {
                destination$iv$iv.add(location);
            }
        }
        Iterable $this$maxByOrNull$iv = (List) destination$iv$iv;
        Iterator iterator$iv = $this$maxByOrNull$iv.iterator();
        if (iterator$iv.hasNext()) {
            maxElem$iv = iterator$iv.next();
            if (iterator$iv.hasNext()) {
                Location it2 = (Location) maxElem$iv;
                long maxValue$iv = it2.getTime();
                do {
                    Object e$iv = iterator$iv.next();
                    Location it3 = (Location) e$iv;
                    long v$iv = it3.getTime();
                    if (maxValue$iv < v$iv) {
                        maxValue$iv = v$iv;
                        maxElem$iv = e$iv;
                    }
                } while (iterator$iv.hasNext());
            }
        }
        Location best = (Location) maxElem$iv;
        if (best == null) {
            return "No hay una ubicación reciente. Abre Mapas un momento y vuelve a preguntar.";
        }
        return "Latitud " + best.getLatitude() + ", longitud " + best.getLongitude() + ", precisión " + ((int) best.getAccuracy()) + " m.";
    }

    private final String contacts() {
        String number;
        if (!granted("android.permission.READ_CONTACTS")) {
            return "Falta el permiso de contactos.";
        }
        Cursor cursor = this.context.getContentResolver().query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, new String[]{"display_name", "data1"}, null, null, "display_name ASC");
        if (cursor == null) {
            return "No pude leer los contactos.";
        }
        Cursor cursor2 = cursor;
        try {
            Cursor it = cursor2;
            ArrayList lines = new ArrayList();
            int nameIdx = it.getColumnIndex("display_name");
            int numberIdx = it.getColumnIndex("data1");
            while (true) {
                number = "";
                if (!it.moveToNext() || lines.size() >= 40) {
                    break;
                }
                String name = nameIdx >= 0 ? it.getString(nameIdx) : "";
                if (numberIdx >= 0) {
                    number = it.getString(numberIdx);
                }
                lines.add(name + "  " + number);
            }
            number = it.moveToNext() ? "\n…hay más" : "";
            String more = number;
            if (lines.isEmpty()) {
                CloseableKt.closeFinally(cursor2, (Throwable) null);
                return "No hay contactos con teléfono.";
            }
            String str = "Contactos (" + lines.size() + "):\n" + CollectionsKt.joinToString$default(lines, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + more;
            CloseableKt.closeFinally(cursor2, (Throwable) null);
            return str;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(cursor2, th);
                throw th2;
            }
        }
    }

    private final String audios(int limit) {
        Uri uri = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
        Intrinsics.checkNotNullExpressionValue(uri, "EXTERNAL_CONTENT_URI");
        return media(uri, Build.VERSION.SDK_INT >= 33 ? "android.permission.READ_MEDIA_AUDIO" : "android.permission.READ_EXTERNAL_STORAGE", "audio", "artist", RangesKt.coerceIn(limit, 1, 50), "Audios");
    }

    private final String photos(int limit) {
        Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        Intrinsics.checkNotNullExpressionValue(uri, "EXTERNAL_CONTENT_URI");
        return media(uri, Build.VERSION.SDK_INT >= 33 ? "android.permission.READ_MEDIA_IMAGES" : "android.permission.READ_EXTERNAL_STORAGE", "fotos", null, RangesKt.coerceIn(limit, 1, 40), "Fotos");
    }

    private final String media(Uri uri, String permission, String permissionLabel, String extra, int limit, String title) {
        String str;
        Throwable th;
        String name;
        String path;
        boolean allFiles = Build.VERSION.SDK_INT < 30 || Environment.isExternalStorageManager();
        if (!granted(permission) && !allFiles) {
            return "Falta el permiso de " + permissionLabel + ".";
        }
        if (Build.VERSION.SDK_INT >= 29) {
            str = "relative_path";
        } else {
            str = "_data";
        }
        String pathColumn = str;
        Collection projection = CollectionsKt.arrayListOf(new String[]{"_display_name", pathColumn});
        if (extra != null) {
            projection.add(extra);
        }
        Bundle $this$media_u24lambda_u2442 = new Bundle();
        $this$media_u24lambda_u2442.putInt("android:query-arg-limit", limit);
        $this$media_u24lambda_u2442.putStringArray("android:query-arg-sort-columns", new String[]{"date_added"});
        $this$media_u24lambda_u2442.putInt("android:query-arg-sort-direction", 1);
        Collection $this$toTypedArray$iv = projection;
        Cursor cursorQuery = this.context.getContentResolver().query(uri, (String[]) $this$toTypedArray$iv.toArray(new String[0]), $this$media_u24lambda_u2442, null);
        if (cursorQuery != null) {
            Cursor cursor = cursorQuery;
            Cursor cursor2 = cursor;
            try {
                Cursor it = cursor2;
                ArrayList lines = new ArrayList();
                int nameIdx = it.getColumnIndex("_display_name");
                int pathIdx = it.getColumnIndex(pathColumn);
                int extraIdx = extra == null ? -1 : it.getColumnIndex(extra);
                while (it.moveToNext()) {
                    String detail = "";
                    if (nameIdx < 0) {
                        name = "";
                    } else {
                        try {
                            name = it.getString(nameIdx);
                            if (name == null) {
                                name = "";
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                throw th;
                            } catch (Throwable th3) {
                                CloseableKt.closeFinally(cursor2, th);
                                throw th3;
                            }
                        }
                    }
                    int pathIdx2 = pathIdx;
                    if (pathIdx2 < 0 || (path = it.getString(pathIdx2)) == null) {
                        path = "";
                    }
                    Cursor cursor3 = cursor;
                    int extraIdx2 = extraIdx;
                    if (extraIdx2 >= 0) {
                        try {
                            String string = it.getString(extraIdx2);
                            if (string != null) {
                                detail = string;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            throw th;
                        }
                    }
                    Cursor it2 = it;
                    ArrayList arrayList = lines;
                    Iterable $this$filter$iv = CollectionsKt.listOf(new String[]{name, detail, path});
                    Collection destination$iv$iv = new ArrayList();
                    Collection destination$iv$iv2 = destination$iv$iv;
                    for (Object element$iv$iv : $this$filter$iv) {
                        Iterable $this$filter$iv2 = $this$filter$iv;
                        String part = (String) element$iv$iv;
                        if (!kotlin.text.StringsKt.isBlank(part)) {
                            Collection destination$iv$iv3 = destination$iv$iv2;
                            destination$iv$iv3.add(element$iv$iv);
                            destination$iv$iv2 = destination$iv$iv3;
                        }
                        $this$filter$iv = $this$filter$iv2;
                    }
                    arrayList.add(CollectionsKt.joinToString$default((List) destination$iv$iv2, "  ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
                    pathIdx = pathIdx2;
                    it = it2;
                    cursor = cursor3;
                    extraIdx = extraIdx2;
                }
                if (lines.isEmpty()) {
                    String str2 = "No hay " + title + ".";
                    CloseableKt.closeFinally(cursor2, (Throwable) null);
                    return str2;
                }
                String str3 = title + " recientes:\n" + CollectionsKt.joinToString$default(lines, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
                CloseableKt.closeFinally(cursor2, (Throwable) null);
                return str3;
            } catch (Throwable th5) {
                th = th5;
            }
        } else {
            return "No pude consultar " + title + ".";
        }
    }

    /* JADX WARN: Code duplicated, block: B:74:0x0304 A[LOOP:2: B:62:0x02c1->B:74:0x0304, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:94:0x0302 A[SYNTHETIC] */
    /* JADX INFO: renamed from: resolve-IoAF18A, reason: not valid java name */
    private final Object m333resolveIoAF18A(String raw) {
        File file;
        boolean z;
        Iterable $this$any$iv;
        char c;
        Iterable $this$any$iv2;
        boolean z2;
        Object element$iv;
        String name;
        String text = kotlin.text.StringsKt.trim(kotlin.text.StringsKt.trim(raw).toString(), new char[]{'\"'});
        char c2 = 2;
        Iterable iterable = null;
        if (kotlin.text.StringsKt.startsWith$default(text, "content://", false, 2, (Object) null)) {
            Result.Companion companion = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(new IllegalArgumentException("Usa una ruta de carpeta, por ejemplo descargas.")));
        }
        Locale locale = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
        String lowerCase = text.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String key = kotlin.text.StringsKt.trim(kotlin.text.StringsKt.replace$default(lowerCase, '\\', '/', false, 4, (Object) null), new char[]{'/'});
        File root = Environment.getExternalStorageDirectory();
        Iterable aliases = CollectionsKt.listOf(new Pair[]{TuplesKt.to("descargas", Environment.DIRECTORY_DOWNLOADS), TuplesKt.to("descarga", Environment.DIRECTORY_DOWNLOADS), TuplesKt.to("download", Environment.DIRECTORY_DOWNLOADS), TuplesKt.to("downloads", Environment.DIRECTORY_DOWNLOADS), TuplesKt.to("documentos", Environment.DIRECTORY_DOCUMENTS), TuplesKt.to("documents", Environment.DIRECTORY_DOCUMENTS), TuplesKt.to("escritorio", Environment.DIRECTORY_DOCUMENTS), TuplesKt.to("desktop", Environment.DIRECTORY_DOCUMENTS), TuplesKt.to("fotos", Environment.DIRECTORY_DCIM), TuplesKt.to("foto", Environment.DIRECTORY_DCIM), TuplesKt.to("imagenes", Environment.DIRECTORY_DCIM), TuplesKt.to("imágenes", Environment.DIRECTORY_DCIM), TuplesKt.to("dcim", Environment.DIRECTORY_DCIM), TuplesKt.to("pictures", Environment.DIRECTORY_PICTURES), TuplesKt.to("musica", Environment.DIRECTORY_MUSIC), TuplesKt.to("música", Environment.DIRECTORY_MUSIC), TuplesKt.to("music", Environment.DIRECTORY_MUSIC), TuplesKt.to("peliculas", Environment.DIRECTORY_MOVIES), TuplesKt.to("películas", Environment.DIRECTORY_MOVIES), TuplesKt.to("movies", Environment.DIRECTORY_MOVIES)});
        if ((key.length() == 0) || SetsKt.setOf(new String[]{"raiz", "raíz", "almacenamiento", "sdcard", "telefono", "teléfono"}).contains(key)) {
            file = root;
        } else if (kotlin.text.StringsKt.startsWith$default(text, "/", false, 2, (Object) null) || kotlin.text.StringsKt.startsWith$default(text, "\\", false, 2, (Object) null)) {
            file = new File(text);
        } else {
            Iterable $this$firstOrNull$iv = aliases;
            Iterator it = $this$firstOrNull$iv.iterator();
            do {
                if (!it.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it.next();
                name = (String) ((Pair) element$iv).component1();
            } while (!(Intrinsics.areEqual(key, name) || kotlin.text.StringsKt.startsWith$default(key, new StringBuilder().append(name).append("/").toString(), false, 2, (Object) null)));
            Pair alias = (Pair) element$iv;
            if (alias == null) {
                file = new File(root, text);
            } else {
                File base = Environment.getExternalStoragePublicDirectory((String) alias.getSecond());
                String rest = kotlin.text.StringsKt.trim(kotlin.text.StringsKt.removePrefix(key, (CharSequence) alias.getFirst()), new char[]{'/'});
                file = rest.length() == 0 ? base : new File(base, rest);
            }
        }
        try {
            File canonical = file.getCanonicalFile();
            Iterable allowedRoots = CollectionsKt.mutableListOf(new String[]{root.getCanonicalPath(), "/storage/emulated/0", "/sdcard", this.context.getFilesDir().getCanonicalPath()});
            Iterable $this$forEach$iv = DskMode.INSTANCE.roots(this.context);
            for (Object element$iv2 : $this$forEach$iv) {
                File usb = (File) element$iv2;
                try {
                    Result.Companion companion2 = Result.Companion;
                    PhoneTools phoneTools = this;
                    ((Collection) allowedRoots).add(usb.getCanonicalPath());
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion3 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                }
            }
            String path = canonical.getPath();
            Iterable $this$any$iv3 = allowedRoots;
            if (($this$any$iv3 instanceof Collection) && ((Collection) $this$any$iv3).isEmpty()) {
                z = false;
            } else {
                Iterator it2 = $this$any$iv3.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z = false;
                        break;
                    }
                    Object element$iv3 = it2.next();
                    String base2 = (String) element$iv3;
                    if (Intrinsics.areEqual(path, base2)) {
                        $this$any$iv = $this$any$iv3;
                        c = c2;
                        $this$any$iv2 = iterable;
                    } else {
                        Intrinsics.checkNotNull(path);
                        $this$any$iv = $this$any$iv3;
                        c = 2;
                        $this$any$iv2 = null;
                        if (!kotlin.text.StringsKt.startsWith$default(path, base2 + File.separator, false, 2, (Object) null)) {
                            z2 = false;
                        }
                        if (z2) {
                            z = true;
                            break;
                        }
                        c2 = c;
                        iterable = $this$any$iv2;
                        $this$any$iv3 = $this$any$iv;
                    }
                    z2 = true;
                    if (z2) {
                        z = true;
                        break;
                    }
                    c2 = c;
                    iterable = $this$any$iv2;
                    $this$any$iv3 = $this$any$iv;
                }
            }
            boolean allowed = z;
            if (allowed) {
                Result.Companion companion4 = Result.Companion;
                return Result.constructor-impl(canonical);
            }
            Result.Companion companion5 = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(new IllegalArgumentException("Esa ruta está fuera del almacenamiento del teléfono.")));
        } catch (Exception error) {
            Result.Companion companion6 = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(error));
        }
    }

    private final String storageLine(String label, File dir) {
        try {
            StatFs stats = new StatFs(dir.getAbsolutePath());
            long free = stats.getAvailableBlocksLong() * stats.getBlockSizeLong();
            long total = stats.getBlockCountLong() * stats.getBlockSizeLong();
            return label + ": " + formatSize(free) + " libres de " + formatSize(total);
        } catch (Exception e) {
            return label + ": no disponible";
        }
    }

    /* JADX INFO: compiled from: PhoneTools.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/dino/prueba/PhoneTools$Companion;", "", "()V", "CAMERA_NAMES", "", "", "getCAMERA_NAMES", "()Ljava/util/Set;", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Set<String> getCAMERA_NAMES() {
            return PhoneTools.CAMERA_NAMES;
        }
    }

    private final boolean granted(String permission) {
        return ContextCompat.checkSelfPermission(this.context, permission) == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String formatSize(long bytes) {
        if (bytes < 1024) {
            return bytes + " B";
        }
        double kb = bytes / 1024.0d;
        if (kb < 1024.0d) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(Locale.US, "%.1f KB", Arrays.copyOf(new Object[]{Double.valueOf(kb)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        double mb = kb / 1024.0d;
        if (mb < 1024.0d) {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String str2 = String.format(Locale.US, "%.1f MB", Arrays.copyOf(new Object[]{Double.valueOf(mb)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            return str2;
        }
        StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
        String str3 = String.format(Locale.US, "%.1f GB", Arrays.copyOf(new Object[]{Double.valueOf(mb / 1024.0d)}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        return str3;
    }
}
