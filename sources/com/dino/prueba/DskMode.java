package com.dino.prueba;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;
import android.util.Base64;
import androidx.core.content.ContextCompat;
import java.io.File;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DskMode.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0016\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0004J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0016\u0010\u0014\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0012J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0004H\u0002J\u0016\u0010\u0018\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0012J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\u001c2\u0006\u0010\u000b\u001a\u00020\fJ\u0018\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0004H\u0002J\b\u0010 \u001a\u00020!H\u0002J\u0016\u0010\"\u001a\u00020#2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010$\u001a\u00020\nJ\u0016\u0010%\u001a\u00020#2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010$\u001a\u00020\nJ\u000e\u0010&\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0018\u0010'\u001a\u00020#2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010(\u001a\u0004\u0018\u00010)J\"\u0010*\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00040+0\u001c2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u000e\u0010,\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\"\u0010-\u001a\u00020)2\u0006\u0010\u000b\u001a\u00020\f2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020#0/J\u0018\u00100\u001a\u00020#2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u00101\u001a\u00020\u001aH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/dino/prueba/DskMode;", "", "()V", "KEY_FILE", "", "LOCK_REPLY", "MODULE", "SECRET", "STORE_ICON", "active", "", "context", "Landroid/content/Context;", "allowed", "commandTouchesLocked", "command", "decrypt", "file", "Ljava/io/File;", "flagFile", "isKeyFile", "lockedRoot", "normalize", "value", "onLockedUsb", "readFlag", "Lorg/json/JSONObject;", "roots", "", "sameId", "left", "right", "secretKey", "Ljavax/crypto/spec/SecretKeySpec;", "setShowAssistant", "", "on", "setWanted", "showAssistant", "stop", "receiver", "Landroid/content/BroadcastReceiver;", "volumes", "Lkotlin/Pair;", "wanted", "watch", "onChange", "Lkotlin/Function1;", "writeFlag", "json", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DskMode {
    public static final int $stable = 0;
    public static final DskMode INSTANCE = new DskMode();
    public static final String KEY_FILE = "Dino.key.txt";
    public static final String LOCK_REPLY = "Tengo prohibido editar o modificar esta USB. Es una llave de Dino y no se toca.";
    public static final String MODULE = "dskmode";
    private static final String SECRET = "Dino DeskMode admin";
    public static final String STORE_ICON = "<svg xmlns=\"http://www.w3.org/2000/svg\" viewBox=\"0 0 64 64\"><rect width=\"64\" height=\"64\" rx=\"16\" fill=\"#12352a\"/><rect x=\"20\" y=\"10\" width=\"24\" height=\"44\" rx=\"6\" fill=\"#eef8f2\"/><rect x=\"23\" y=\"15\" width=\"18\" height=\"32\" rx=\"2\" fill=\"#1d5a42\"/><circle cx=\"32\" cy=\"50.5\" r=\"1.8\" fill=\"#1d5a42\"/><path d=\"M28 27v6M32 23v14M36 27v6\" stroke=\"#ffd56a\" stroke-width=\"2.4\" stroke-linecap=\"round\"/></svg>";

    private DskMode() {
    }

    public final boolean active(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!wanted(context)) {
            return false;
        }
        String estado = Shop.INSTANCE.revisar(context, MODULE).getEstado();
        return Intrinsics.areEqual(estado, "comprado") || Intrinsics.areEqual(estado, "prueba") || Intrinsics.areEqual(estado, "legado");
    }

    private final File flagFile(Context context) {
        return new File(new File(context.getFilesDir(), "user"), "dskmode.json");
    }

    public final boolean wanted(Context context) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Result.Companion companion = Result.Companion;
            DskMode $this$wanted_u24lambda_u240 = this;
            obj = Result.constructor-impl(Boolean.valueOf($this$wanted_u24lambda_u240.readFlag(context).optBoolean("activo", false)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = false;
        }
        return ((Boolean) obj).booleanValue();
    }

    public final boolean showAssistant(Context context) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Result.Companion companion = Result.Companion;
            DskMode $this$showAssistant_u24lambda_u241 = this;
            obj = Result.constructor-impl(Boolean.valueOf($this$showAssistant_u24lambda_u241.readFlag(context).optBoolean("asistente", false)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = false;
        }
        return ((Boolean) obj).booleanValue();
    }

    public final void setWanted(Context context, boolean on) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        JSONObject json = readFlag(context);
        json.put("activo", on);
        writeFlag(context, json);
    }

    public final void setShowAssistant(Context context, boolean on) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        JSONObject json = readFlag(context);
        json.put("asistente", on);
        if (!json.has("activo")) {
            json.put("activo", false);
        }
        writeFlag(context, json);
    }

    private final JSONObject readFlag(Context context) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            DskMode $this$readFlag_u24lambda_u242 = this;
            obj = Result.constructor-impl(new JSONObject(FilesKt.readText($this$readFlag_u24lambda_u242.flagFile(context), Charsets.UTF_8)));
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

    private final void writeFlag(Context context, JSONObject json) throws JSONException {
        File file = flagFile(context);
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        FilesKt.writeText(file, json.toString(2) + "\n", Charsets.UTF_8);
    }

    public final boolean allowed(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return Shop.INSTANCE.abierto(context, MODULE);
    }

    public final List<File> roots(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Iterable $this$map$iv = volumes(context);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Pair it = (Pair) item$iv$iv;
            destination$iv$iv.add((File) it.getFirst());
        }
        return (List) destination$iv$iv;
    }

    public final File lockedRoot(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        for (File dir : roots(context)) {
            if (new File(dir, KEY_FILE).isFile()) {
                return dir;
            }
        }
        return null;
    }

    public final boolean onLockedUsb(Context context, File file) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(file, "file");
        File root = lockedRoot(context);
        if (root == null) {
            return false;
        }
        try {
            Result.Companion companion = Result.Companion;
            DskMode dskMode = this;
            obj = Result.constructor-impl(file.getCanonicalPath());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        String absolutePath = file.getAbsolutePath();
        if (Result.isFailure-impl(obj)) {
            obj = absolutePath;
        }
        String path = (String) obj;
        try {
            Result.Companion companion3 = Result.Companion;
            DskMode dskMode2 = this;
            obj2 = Result.constructor-impl(root.getCanonicalPath());
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        String absolutePath2 = root.getAbsolutePath();
        if (Result.isFailure-impl(obj2)) {
            obj2 = absolutePath2;
        }
        String base = (String) obj2;
        if (!Intrinsics.areEqual(path, base)) {
            Intrinsics.checkNotNull(path);
            if (!kotlin.text.StringsKt.startsWith$default(path, base + File.separator, false, 2, (Object) null)) {
                return false;
            }
        }
        return true;
    }

    public final boolean isKeyFile(Context context, File file) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(file, "file");
        if (onLockedUsb(context, file)) {
            return kotlin.text.StringsKt.equals(file.getName(), KEY_FILE, true);
        }
        return false;
    }

    public final boolean commandTouchesLocked(Context context, String command) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(command, "command");
        File root = lockedRoot(context);
        if (root == null) {
            return false;
        }
        String text = kotlin.text.StringsKt.replace$default(command, '\\', '/', false, 4, (Object) null);
        String absolutePath = root.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        String base = kotlin.text.StringsKt.replace$default(absolutePath, '\\', '/', false, 4, (Object) null);
        String name = root.getName();
        boolean z = true;
        if (!kotlin.text.StringsKt.contains(text, base, true) && !kotlin.text.StringsKt.contains(text, "/storage/" + name, true) && !kotlin.text.StringsKt.contains(text, KEY_FILE, true)) {
            z = false;
        }
        boolean mentions = z;
        if (!mentions) {
            return false;
        }
        Regex write = new Regex("\\b(rm|mv|cp|dd|tee|chmod|chown|touch|mkdir|rmdir|truncate|install)\\b|[>]{1,2}");
        String lowerCase = text.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return write.containsMatchIn(lowerCase);
    }

    public final BroadcastReceiver watch(Context context, final Function1<? super Boolean, Unit> onChange) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        final Context app = context.getApplicationContext();
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.dino.prueba.DskMode$watch$receiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context ctx, Intent intent) {
                Function1<Boolean, Unit> function1 = onChange;
                DskMode dskMode = DskMode.INSTANCE;
                Context context2 = app;
                Intrinsics.checkNotNullExpressionValue(context2, "$app");
                function1.invoke(Boolean.valueOf(dskMode.active(context2)));
            }
        };
        IntentFilter media = new IntentFilter();
        media.addAction("android.intent.action.MEDIA_MOUNTED");
        media.addAction("android.intent.action.MEDIA_UNMOUNTED");
        media.addAction("android.intent.action.MEDIA_REMOVED");
        media.addAction("android.intent.action.MEDIA_EJECT");
        media.addAction("android.intent.action.MEDIA_BAD_REMOVAL");
        media.addAction("android.intent.action.MEDIA_CHECKING");
        media.addDataScheme("file");
        ContextCompat.registerReceiver(app, broadcastReceiver, media, 2);
        Intrinsics.checkNotNull(app);
        onChange.invoke(Boolean.valueOf(active(app)));
        return broadcastReceiver;
    }

    public final void stop(Context context, BroadcastReceiver receiver) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (receiver == null) {
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            DskMode dskMode = this;
            context.getApplicationContext().unregisterReceiver(receiver);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    private final List<Pair<File, String>> volumes(Context context) {
        Iterable storageVolumes;
        String uuid;
        Iterable found = (List) new ArrayList();
        StorageManager storage = (StorageManager) context.getSystemService(StorageManager.class);
        if (storage != null && (storageVolumes = storage.getStorageVolumes()) != null) {
            Iterable $this$forEach$iv = storageVolumes;
            for (Object element$iv : $this$forEach$iv) {
                StorageVolume volume = (StorageVolume) element$iv;
                if (!volume.isPrimary() && volume.isRemovable()) {
                    boolean mounted = Intrinsics.areEqual(volume.getState(), "mounted") || Intrinsics.areEqual(volume.getState(), "mounted_ro");
                    if (mounted) {
                        String uuid2 = volume.getUuid();
                        if (uuid2 != null) {
                            Intrinsics.checkNotNull(uuid2);
                            uuid = kotlin.text.StringsKt.trim(uuid2).toString();
                        } else {
                            uuid = null;
                        }
                        if (uuid == null) {
                            uuid = "";
                        }
                        File dir = Build.VERSION.SDK_INT >= 30 ? volume.getDirectory() : null;
                        if (dir != null && (!kotlin.text.StringsKt.isBlank(uuid))) {
                            ((Collection) found).add(TuplesKt.to(dir, uuid));
                        }
                    }
                }
            }
        }
        File[] fileArrListFiles = new File("/storage").listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (!kotlin.text.StringsKt.equals(file.getName(), "emulated", true) && !kotlin.text.StringsKt.equals(file.getName(), "self", true) && file.isDirectory()) {
                    ((Collection) found).add(TuplesKt.to(file, file.getName()));
                }
            }
        }
        Iterable $this$distinctBy$iv = found;
        HashSet set$iv = new HashSet();
        ArrayList list$iv = new ArrayList();
        for (Object e$iv : $this$distinctBy$iv) {
            Pair it = (Pair) e$iv;
            if (set$iv.add(((File) it.getFirst()).getAbsolutePath())) {
                list$iv.add(e$iv);
            }
        }
        return list$iv;
    }

    private final String decrypt(File file) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            DskMode $this$decrypt_u24lambda_u2411 = this;
            byte[] raw = Base64.decode(kotlin.text.StringsKt.trim(FilesKt.readText$default(file, (Charset) null, 1, (Object) null)).toString(), 0);
            if (raw.length < 13) {
                return null;
            }
            Intrinsics.checkNotNull(raw);
            byte[] iv = ArraysKt.copyOfRange(raw, 0, 12);
            byte[] body = ArraysKt.copyOfRange(raw, 12, raw.length);
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(2, $this$decrypt_u24lambda_u2411.secretKey(), new GCMParameterSpec(128, iv));
            byte[] bArrDoFinal = cipher.doFinal(body);
            Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
            obj = Result.constructor-impl(kotlin.text.StringsKt.trim(new String(bArrDoFinal, Charsets.UTF_8)).toString());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return (String) (Result.isFailure-impl(obj) ? null : obj);
    }

    private final SecretKeySpec secretKey() throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = SECRET.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] digest = messageDigest.digest(bytes);
        return new SecretKeySpec(digest, "AES");
    }

    private final boolean sameId(String left, String right) {
        return Intrinsics.areEqual(normalize(left), normalize(right)) && (kotlin.text.StringsKt.isBlank(normalize(left)) ^ true);
    }

    private final String normalize(String value) {
        String upperCase = kotlin.text.StringsKt.trim(value).toString().toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return kotlin.text.StringsKt.replace$default(upperCase, "-", "", false, 4, (Object) null);
    }
}
