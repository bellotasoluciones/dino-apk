package com.dino.prueba;

import android.content.Context;
import android.os.Environment;
import android.util.Base64;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ImageCreate.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001+B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J$\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00050\u00132\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005H\u0002J\u0010\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0011H\u0002J\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0005H\u0002J$\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00050\u00132\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005H\u0002J\u0010\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J,\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\"2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050$H\u0002J\u0010\u0010%\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0005H\u0002J\u001e\u0010&\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\"J\u0006\u0010*\u001a\u00020\u0005R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006,"}, d2 = {"Lcom/dino/prueba/ImageCreate;", "", "()V", "gpt", "", "", "nano", "<set-?>", "pending", "getPending", "()Ljava/lang/String;", "destination", "Ljava/io/File;", "context", "Landroid/content/Context;", "raw", "bytes", "", "gemini", "Lkotlin/Pair;", "key", "prompt", "kind", "missing", "", "code", "", "detail", "openai", "openaiError", "post", "Lcom/dino/prueba/ImageCreate$Reply;", "url", "payload", "Lorg/json/JSONObject;", "headers", "", "resolve", "run", "store", "Lcom/dino/prueba/UserStore;", "args", "takePending", "Reply", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ImageCreate {
    public static final ImageCreate INSTANCE = new ImageCreate();
    private static final List<String> nano = CollectionsKt.listOf(new String[]{"gemini-2.5-flash-image", "gemini-3.1-flash-image", "gemini-nano-banana-2.1"});
    private static final List<String> gpt = CollectionsKt.listOf(new String[]{"gpt-image-1.5", "gpt-image-2", "chatgpt-image-latest", "gpt-image-2.5-flare"});
    private static volatile String pending = "";
    public static final int $stable = 8;

    private ImageCreate() {
    }

    public final String getPending() {
        return pending;
    }

    public final String takePending() {
        String path = pending;
        pending = "";
        return path;
    }

    public final String run(Context context, UserStore store, JSONObject args) throws JSONException {
        String saved;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(args, "args");
        String strOptString = args.optString("descripcion");
        if (kotlin.text.StringsKt.isBlank(strOptString)) {
            strOptString = args.optString("prompt");
        }
        Intrinsics.checkNotNullExpressionValue(strOptString, "ifBlank(...)");
        String prompt = new Regex("\\s+").replace(kotlin.text.StringsKt.trim(strOptString).toString(), " ");
        if (kotlin.text.StringsKt.isBlank(prompt)) {
            return "Falta la descripción de la imagen.";
        }
        UserStore.Keys keys = store.readKeys();
        if (Intrinsics.areEqual(keys.getActiva(), "openai")) {
            if (kotlin.text.StringsKt.isBlank(keys.getOpenai())) {
                return "Falta la clave de Gemini o de ChatGPT. Ábrela en Ajustes > Inteligencia.";
            }
        } else if (kotlin.text.StringsKt.isBlank(keys.getGemini())) {
            return "Falta la clave de Gemini o de ChatGPT. Ábrela en Ajustes > Inteligencia.";
        }
        try {
            Pair<byte[], String> pairOpenai = Intrinsics.areEqual(keys.getActiva(), "openai") ? openai(keys.getOpenai(), prompt) : gemini(keys.getGemini(), prompt);
            String strOptString2 = args.optString("ruta");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            File dest = destination(context, strOptString2, (byte[]) pairOpenai.getFirst());
            if (!DskMode.INSTANCE.onLockedUsb(context, dest) && !DskMode.INSTANCE.isKeyFile(context, dest)) {
                File it = new File(context.getFilesDir(), "user/imagenes");
                it.mkdirs();
                long jCurrentTimeMillis = System.currentTimeMillis();
                String name = dest.getName();
                if (kotlin.text.StringsKt.isBlank(name)) {
                    name = "dino.png";
                }
                File shown = new File(it, jCurrentTimeMillis + "-" + ((Object) name));
                FilesKt.writeBytes(shown, (byte[]) pairOpenai.getFirst());
                String absolutePath = shown.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                pending = absolutePath;
                try {
                    File parentFile = dest.getParentFile();
                    if (parentFile != null) {
                        parentFile.mkdirs();
                    }
                    FilesKt.writeBytes(dest, (byte[]) pairOpenai.getFirst());
                    saved = dest.getAbsolutePath();
                } catch (Exception e) {
                    saved = shown.getAbsolutePath();
                }
                return "Imagen creada con " + pairOpenai.getSecond() + " y guardada en " + saved;
            }
            return DskMode.LOCK_REPLY;
        } catch (Exception error) {
            pending = "";
            String message = error.getMessage();
            if (message == null) {
                message = "el modelo no devolvió una imagen";
            }
            return "No pude crear la imagen: " + message;
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x012d A[PHI: r10
      0x012d: PHI (r10v5 'inline' org.json.JSONObject) = (r10v3 'inline' org.json.JSONObject), (r10v6 'inline' org.json.JSONObject) binds: [B:37:0x012a, B:32:0x011a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:51:0x0141 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x014c A[SYNTHETIC] */
    private final Pair<byte[], String> gemini(String key, String prompt) throws JSONException {
        JSONObject inline;
        String encoded;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        Object last = "Nano Banana no devolvió una imagen.";
        for (String model : nano) {
            JSONObject payload = new JSONObject().put("contents", new JSONArray().put(new JSONObject().put("role", "user").put("parts", new JSONArray().put(new JSONObject().put("text", prompt))))).put("generationConfig", new JSONObject().put("responseModalities", new JSONArray().put("TEXT").put("IMAGE")));
            Intrinsics.checkNotNull(payload);
            Reply reply = post("https://generativelanguage.googleapis.com/v1beta/models/" + model + ":generateContent", payload, MapsKt.mapOf(TuplesKt.to("x-goog-api-key", key)));
            if (reply.getJson() == null) {
                if (missing(reply.getCode(), reply.getBody())) {
                    String body = reply.getBody();
                    if (kotlin.text.StringsKt.isBlank(body)) {
                        body = (String) last;
                    }
                    last = body;
                } else {
                    String body2 = reply.getBody();
                    if (kotlin.text.StringsKt.isBlank(body2)) {
                        body2 = "Nano Banana no respondió.";
                    }
                    throw new IllegalStateException(kotlin.text.StringsKt.take(body2, 240));
                }
            } else {
                JSONArray jSONArrayOptJSONArray = reply.getJson().optJSONArray("candidates");
                JSONArray parts = (jSONArrayOptJSONArray == null || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("content")) == null) ? null : jSONObjectOptJSONObject2.optJSONArray("parts");
                if (parts != null) {
                    int length = parts.length();
                    for (int index = 0; index < length; index++) {
                        JSONObject jSONObjectOptJSONObject3 = parts.optJSONObject(index);
                        if (jSONObjectOptJSONObject3 == null || (inline = jSONObjectOptJSONObject3.optJSONObject("inlineData")) == null) {
                            JSONObject jSONObjectOptJSONObject4 = parts.optJSONObject(index);
                            inline = jSONObjectOptJSONObject4 != null ? jSONObjectOptJSONObject4.optJSONObject("inline_data") : null;
                            if (inline == null) {
                                continue;
                            } else {
                                encoded = inline.optString("data");
                                Intrinsics.checkNotNull(encoded);
                                if (!kotlin.text.StringsKt.isBlank(encoded)) {
                                    return TuplesKt.to(Base64.decode(encoded, 0), "Nano Banana");
                                }
                            }
                        } else {
                            encoded = inline.optString("data");
                            Intrinsics.checkNotNull(encoded);
                            if (!kotlin.text.StringsKt.isBlank(encoded)) {
                                return TuplesKt.to(Base64.decode(encoded, 0), "Nano Banana");
                            }
                        }
                    }
                }
                last = "Nano Banana no devolvió una imagen.";
            }
        }
        throw new IllegalStateException(kotlin.text.StringsKt.take((String) last, 240));
    }

    private final Pair<byte[], String> openai(String key, String prompt) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        Object last = "El modelo de imágenes de ChatGPT no devolvió una imagen.";
        for (String model : gpt) {
            JSONObject payload = new JSONObject().put("model", model).put("prompt", kotlin.text.StringsKt.take(prompt, 4000)).put("n", 1).put("size", "1024x1024").put("output_format", "png");
            Intrinsics.checkNotNull(payload);
            Reply reply = post("https://api.openai.com/v1/images/generations", payload, MapsKt.mapOf(TuplesKt.to("Authorization", "Bearer " + key)));
            if (reply.getJson() == null) {
                if (missing(reply.getCode(), reply.getBody())) {
                    String body = reply.getBody();
                    if (kotlin.text.StringsKt.isBlank(body)) {
                        body = (String) last;
                    }
                    last = body;
                } else {
                    throw new IllegalStateException(openaiError(reply.getCode()));
                }
            } else {
                JSONArray jSONArrayOptJSONArray = reply.getJson().optJSONArray("data");
                String encoded = (jSONArrayOptJSONArray == null || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) == null) ? null : jSONObjectOptJSONObject.optString("b64_json");
                if (encoded == null) {
                    encoded = "";
                }
                if (true ^ kotlin.text.StringsKt.isBlank(encoded)) {
                    return TuplesKt.to(Base64.decode(encoded, 0), "ChatGPT");
                }
                last = "El modelo de imágenes de ChatGPT no devolvió una imagen.";
            }
        }
        throw new IllegalStateException(kotlin.text.StringsKt.take((String) last, 240));
    }

    private final File destination(Context context, String raw, byte[] bytes) throws IOException {
        File file;
        File ready;
        String suffix = kind(bytes);
        String stamp = new SimpleDateFormat("HHmmss", Locale.US).format(new Date());
        String text = kotlin.text.StringsKt.trim(kotlin.text.StringsKt.trim(raw).toString(), new char[]{'\"'});
        if (kotlin.text.StringsKt.isBlank(text)) {
            file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS), "dino-" + stamp + suffix);
        } else {
            file = resolve(text);
        }
        if (file.isDirectory()) {
            ready = new File(file, "dino-" + stamp + suffix);
        } else {
            Set of = SetsKt.setOf(new String[]{"png", "jpg", "jpeg", "webp"});
            String extension = FilesKt.getExtension(file);
            Locale locale = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
            String lowerCase = extension.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            ready = !of.contains(lowerCase) ? new File(file.getParentFile(), FilesKt.getNameWithoutExtension(file) + suffix) : file;
        }
        String current = kind(bytes);
        String extension2 = FilesKt.getExtension(ready);
        Locale locale2 = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(locale2, "ROOT");
        String lowerCase2 = extension2.toLowerCase(locale2);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        return Intrinsics.areEqual(lowerCase2, kotlin.text.StringsKt.removePrefix(current, ".")) ? ready : new File(ready.getParentFile(), FilesKt.getNameWithoutExtension(ready) + current);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x01c7 A[LOOP:0: B:35:0x018a->B:47:0x01c7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:55:0x01c5 A[SYNTHETIC] */
    private final File resolve(String raw) throws IOException {
        Object element$iv;
        File file;
        String name;
        char c;
        boolean z;
        boolean z2;
        Locale locale = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
        String lowerCase = raw.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        boolean z3 = true;
        boolean z4 = false;
        String key = kotlin.text.StringsKt.trim(kotlin.text.StringsKt.replace$default(lowerCase, '\\', '/', false, 4, (Object) null), new char[]{'/'});
        File root = Environment.getExternalStorageDirectory();
        char c2 = 2;
        Iterable aliases = CollectionsKt.listOf(new Pair[]{TuplesKt.to("descargas", Environment.DIRECTORY_DOWNLOADS), TuplesKt.to("descarga", Environment.DIRECTORY_DOWNLOADS), TuplesKt.to("download", Environment.DIRECTORY_DOWNLOADS), TuplesKt.to("downloads", Environment.DIRECTORY_DOWNLOADS), TuplesKt.to("documentos", Environment.DIRECTORY_DOCUMENTS), TuplesKt.to("documents", Environment.DIRECTORY_DOCUMENTS), TuplesKt.to("escritorio", Environment.DIRECTORY_DOCUMENTS), TuplesKt.to("desktop", Environment.DIRECTORY_DOCUMENTS), TuplesKt.to("fotos", Environment.DIRECTORY_DCIM), TuplesKt.to("imagenes", Environment.DIRECTORY_DCIM), TuplesKt.to("imágenes", Environment.DIRECTORY_DCIM), TuplesKt.to("pictures", Environment.DIRECTORY_PICTURES)});
        if (kotlin.text.StringsKt.startsWith$default(raw, "/", false, 2, (Object) null)) {
            file = new File(raw);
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
                file = new File(root, raw);
            } else {
                File base = Environment.getExternalStoragePublicDirectory((String) alias.getSecond());
                String rest = kotlin.text.StringsKt.trim(kotlin.text.StringsKt.removePrefix(key, (CharSequence) alias.getFirst()), new char[]{'/'});
                file = rest.length() == 0 ? base : new File(base, rest);
            }
        }
        File canonical = file.getCanonicalFile();
        Iterable allowed = CollectionsKt.listOf(new String[]{root.getCanonicalPath(), "/storage/emulated/0", "/sdcard"});
        String path = canonical.getPath();
        Iterable $this$none$iv = allowed;
        if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
            Iterator it2 = $this$none$iv.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z3 = true;
                    break;
                }
                Object element$iv2 = it2.next();
                String base2 = (String) element$iv2;
                if (Intrinsics.areEqual(path, base2)) {
                    c = c2;
                    z = z4;
                } else {
                    Intrinsics.checkNotNull(path);
                    c = 2;
                    z = false;
                    if (!kotlin.text.StringsKt.startsWith$default(path, base2 + File.separator, false, 2, (Object) null)) {
                        z2 = false;
                    }
                    if (z2) {
                        z3 = z;
                        break;
                    }
                    z4 = z;
                    c2 = c;
                }
                z2 = true;
                if (z2) {
                    z3 = z;
                    break;
                }
                z4 = z;
                c2 = c;
            }
        }
        if (z3) {
            throw new IllegalArgumentException("La imagen se guarda dentro del almacenamiento del teléfono, por ejemplo en Documentos.");
        }
        Intrinsics.checkNotNull(canonical);
        return canonical;
    }

    private final String kind(byte[] raw) {
        if (raw.length >= 4 && raw[0] == -119 && raw[1] == 80) {
            return ".png";
        }
        if (raw.length >= 2 && raw[0] == -1 && raw[1] == -40) {
            return ".jpg";
        }
        if (raw.length >= 12) {
            byte[] bArrCopyOfRange = ArraysKt.copyOfRange(raw, 0, 4);
            byte[] bytes = "RIFF".getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            if (Arrays.equals(bArrCopyOfRange, bytes) && Intrinsics.areEqual(new String(raw, 8, 4, Charsets.UTF_8), "WEBP")) {
                return ".webp";
            }
        }
        return ".png";
    }

    private final boolean missing(int code, String detail) {
        boolean z;
        if (code == 404) {
            return true;
        }
        String sample = detail.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(sample, "toLowerCase(...)");
        if (code == 400 && kotlin.text.StringsKt.contains$default(sample, "model", false, 2, (Object) null)) {
            Iterable $this$any$iv = CollectionsKt.listOf(new String[]{"not found", "does not exist", "invalid", "not available"});
            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                Iterator it = $this$any$iv.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object element$iv = it.next();
                        String it2 = (String) element$iv;
                        if (kotlin.text.StringsKt.contains$default(sample, it2, false, 2, (Object) null)) {
                            z = true;
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
            } else {
                z = false;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    private final String openaiError(int code) {
        switch (code) {
            case 401:
            case 403:
                return "Esa clave fue rechazada. Revísala en Ajustes.";
            case 404:
                return "No encontré un modelo compatible con esa clave.";
            case 429:
                return "El servicio está sin cupo en este momento. Espera un poco e inténtalo otra vez.";
            default:
                return "No pude hablar con el servicio. Revisa la conexión.";
        }
    }

    /* JADX INFO: compiled from: ImageCreate.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/dino/prueba/ImageCreate$Reply;", "", "code", "", "body", "", "json", "Lorg/json/JSONObject;", "(ILjava/lang/String;Lorg/json/JSONObject;)V", "getBody", "()Ljava/lang/String;", "getCode", "()I", "getJson", "()Lorg/json/JSONObject;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    private static final /* data */ class Reply {
        private final String body;
        private final int code;
        private final JSONObject json;

        public static /* synthetic */ Reply copy$default(Reply reply, int i, String str, JSONObject jSONObject, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = reply.code;
            }
            if ((i2 & 2) != 0) {
                str = reply.body;
            }
            if ((i2 & 4) != 0) {
                jSONObject = reply.json;
            }
            return reply.copy(i, str, jSONObject);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getCode() {
            return this.code;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getBody() {
            return this.body;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final JSONObject getJson() {
            return this.json;
        }

        public final Reply copy(int code, String body, JSONObject json) {
            Intrinsics.checkNotNullParameter(body, "body");
            return new Reply(code, body, json);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Reply)) {
                return false;
            }
            Reply reply = (Reply) other;
            return this.code == reply.code && Intrinsics.areEqual(this.body, reply.body) && Intrinsics.areEqual(this.json, reply.json);
        }

        public int hashCode() {
            return (((Integer.hashCode(this.code) * 31) + this.body.hashCode()) * 31) + (this.json == null ? 0 : this.json.hashCode());
        }

        public String toString() {
            return "Reply(code=" + this.code + ", body=" + this.body + ", json=" + this.json + ")";
        }

        public Reply(int code, String body, JSONObject json) {
            Intrinsics.checkNotNullParameter(body, "body");
            this.code = code;
            this.body = body;
            this.json = json;
        }

        public final String getBody() {
            return this.body;
        }

        public final int getCode() {
            return this.code;
        }

        public final JSONObject getJson() {
            return this.json;
        }
    }

    private final Reply post(String url, JSONObject payload, Map<String, String> headers) {
        boolean z;
        String text;
        boolean z2;
        JSONObject json;
        Object obj;
        try {
            try {
                URLConnection uRLConnectionOpenConnection = new URL(url).openConnection();
                Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                HttpURLConnection $this$post_u24lambda_u2410 = (HttpURLConnection) uRLConnectionOpenConnection;
                $this$post_u24lambda_u2410.setRequestMethod("POST");
                $this$post_u24lambda_u2410.setRequestProperty("Content-Type", "application/json; charset=utf-8");
                for (Map.Entry<String, String> entry : headers.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    $this$post_u24lambda_u2410.setRequestProperty(key, value);
                }
                $this$post_u24lambda_u2410.setDoOutput(true);
                $this$post_u24lambda_u2410.setConnectTimeout(15000);
                $this$post_u24lambda_u2410.setReadTimeout(180000);
                OutputStream outputStream = $this$post_u24lambda_u2410.getOutputStream();
                try {
                    OutputStream it = outputStream;
                    String string = payload.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    byte[] bytes = string.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    it.write(bytes);
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(outputStream, (Throwable) null);
                    int code = $this$post_u24lambda_u2410.getResponseCode();
                    if (200 > code || code >= 300) {
                        z = false;
                    } else {
                        z = true;
                    }
                    InputStream stream = z ? $this$post_u24lambda_u2410.getInputStream() : $this$post_u24lambda_u2410.getErrorStream();
                    if (stream != null) {
                        Reader inputStreamReader = new InputStreamReader(stream, Charsets.UTF_8);
                        BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                        try {
                            BufferedReader it2 = bufferedReader;
                            text = TextStreamsKt.readText(it2);
                            CloseableKt.closeFinally(bufferedReader, (Throwable) null);
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                CloseableKt.closeFinally(bufferedReader, th);
                                throw th2;
                            }
                        }
                    } else {
                        text = null;
                    }
                    if (text == null) {
                        text = "";
                    }
                    String body = text;
                    if (200 > code || code >= 300) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z2 && (!kotlin.text.StringsKt.isBlank(body))) {
                        try {
                            Result.Companion companion = Result.Companion;
                            ImageCreate imageCreate = this;
                            obj = Result.constructor-impl(new JSONObject(body));
                        } catch (Throwable th3) {
                            Result.Companion companion2 = Result.Companion;
                            obj = Result.constructor-impl(ResultKt.createFailure(th3));
                        }
                        if (Result.isFailure-impl(obj)) {
                            obj = null;
                        }
                        json = (JSONObject) obj;
                    } else {
                        json = null;
                    }
                    return new Reply(code, kotlin.text.StringsKt.take(body, 300), json);
                } catch (Throwable th4) {
                    try {
                        throw th4;
                    } catch (Throwable th5) {
                        CloseableKt.closeFinally(outputStream, th4);
                        throw th5;
                    }
                }
            } catch (Exception e) {
                return new Reply(0, "", null);
            }
        } catch (Exception e2) {
        }
    }
}
