package com.dino.prueba;

import android.util.Base64;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DocVision.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ \u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\bH\u0002J\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J$\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\b2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002J\u000e\u0010\u0017\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fJ \u0010\u0018\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\bH\u0002J\u0010\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J4\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u00132\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u001c\u001a\u00020\u0004H\u0002J\u001e\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010 \u001a\u00020\bJ \u0010!\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\bH\u0002J \u0010#\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\bH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/dino/prueba/DocVision;", "", "()V", "INLINE", "", "MAX", "mime", "", "", "canSend", "", "file", "Ljava/io/File;", "gemini", "keys", "Lcom/dino/prueba/UserStore$Keys;", "ask", "geminiText", "root", "Lorg/json/JSONObject;", "getJson", "url", "headers", "mimeOf", "openai", "openaiText", "postJson", "payload", "readMs", "read", "store", "Lcom/dino/prueba/UserStore;", "question", "uploadGemini", "key", "uploadOpenai", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DocVision {
    private static final int INLINE = 18874368;
    private static final int MAX = 47185920;
    public static final DocVision INSTANCE = new DocVision();
    private static final Map<String, String> mime = MapsKt.mapOf(new Pair[]{TuplesKt.to("pdf", "application/pdf"), TuplesKt.to("docx", "application/vnd.openxmlformats-officedocument.wordprocessingml.document"), TuplesKt.to("doc", "application/msword"), TuplesKt.to("docm", "application/vnd.ms-word.document.macroEnabled.12"), TuplesKt.to("xlsx", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"), TuplesKt.to("xls", "application/vnd.ms-excel"), TuplesKt.to("xlsm", "application/vnd.ms-excel.sheet.macroEnabled.12"), TuplesKt.to("pptx", "application/vnd.openxmlformats-officedocument.presentationml.presentation"), TuplesKt.to("ppt", "application/vnd.ms-powerpoint"), TuplesKt.to("pptm", "application/vnd.ms-powerpoint.presentation.macroEnabled.12"), TuplesKt.to("odt", "application/vnd.oasis.opendocument.text"), TuplesKt.to("ods", "application/vnd.oasis.opendocument.spreadsheet"), TuplesKt.to("odp", "application/vnd.oasis.opendocument.presentation"), TuplesKt.to("rtf", "application/rtf"), TuplesKt.to("csv", "text/csv"), TuplesKt.to("tsv", "text/tab-separated-values"), TuplesKt.to("png", "image/png"), TuplesKt.to("jpg", "image/jpeg"), TuplesKt.to("jpeg", "image/jpeg"), TuplesKt.to("webp", "image/webp"), TuplesKt.to("gif", "image/gif"), TuplesKt.to("bmp", "image/bmp"), TuplesKt.to("mp3", "audio/mpeg"), TuplesKt.to("wav", "audio/wav"), TuplesKt.to("m4a", "audio/mp4"), TuplesKt.to("aac", "audio/aac"), TuplesKt.to("ogg", "audio/ogg"), TuplesKt.to("flac", "audio/flac"), TuplesKt.to("mp4", "video/mp4"), TuplesKt.to("mov", "video/quicktime"), TuplesKt.to("mkv", "video/x-matroska"), TuplesKt.to("webm", "video/webm"), TuplesKt.to("3gp", "video/3gpp")});
    public static final int $stable = 8;

    private DocVision() {
    }

    public final String mimeOf(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        Map<String, String> map = mime;
        String extension = FilesKt.getExtension(file);
        Locale locale = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
        String lowerCase = extension.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String str = map.get(lowerCase);
        return str == null ? "" : str;
    }

    public final boolean canSend(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        if (!file.isFile() || file.length() <= 0 || file.length() > 47185920) {
            return false;
        }
        return !kotlin.text.StringsKt.isBlank(mimeOf(file));
    }

    public final String read(UserStore store, File file, String question) {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(question, "question");
        if (!canSend(file)) {
            return "";
        }
        UserStore.Keys keys = store.readKeys();
        StringBuilder $this$read_u24lambda_u240 = new StringBuilder();
        $this$read_u24lambda_u240.append("Lee este archivo completo. Di qué es y copia lo importante: texto, tablas, fórmulas, gráficos y lo que se ve en las páginas. ");
        $this$read_u24lambda_u240.append("No inventes nada que no esté en el archivo.");
        if (!kotlin.text.StringsKt.isBlank(question)) {
            $this$read_u24lambda_u240.append("\nLa persona quiere saber: ").append(kotlin.text.StringsKt.trim(question).toString());
        }
        String ask = $this$read_u24lambda_u240.toString();
        Intrinsics.checkNotNullExpressionValue(ask, "toString(...)");
        try {
            return Intrinsics.areEqual(keys.getActiva(), "openai") ? openai(keys, file, ask) : gemini(keys, file, ask);
        } catch (Exception error) {
            String message = error.getMessage();
            if (message == null) {
                message = "sin detalle";
            }
            return "No pude leer el archivo con el modelo: " + message;
        }
    }

    private final String gemini(UserStore.Keys keys, File file, String ask) throws JSONException, InterruptedException, IOException {
        JSONObject media;
        if (kotlin.text.StringsKt.isBlank(keys.getGemini())) {
            return "";
        }
        String type = mimeOf(file);
        if (file.length() <= 18874368) {
            media = new JSONObject().put("inline_data", new JSONObject().put("mime_type", type).put("data", Base64.encodeToString(FilesKt.readBytes(file), 2)));
        } else {
            String uploaded = uploadGemini(keys.getGemini(), file, type);
            media = new JSONObject().put("file_data", new JSONObject().put("mime_type", type).put("file_uri", uploaded));
        }
        JSONObject payload = new JSONObject().put("contents", new JSONArray().put(new JSONObject().put("role", "user").put("parts", new JSONArray().put(media).put(new JSONObject().put("text", ask))))).put("generationConfig", new JSONObject().put("temperature", 0.2d));
        String str = "https://generativelanguage.googleapis.com/v1beta/models/" + keys.getModeloGemini() + ":generateContent";
        Intrinsics.checkNotNull(payload);
        JSONObject root = postJson(str, payload, MapsKt.mapOf(TuplesKt.to("x-goog-api-key", keys.getGemini())), 180000);
        return geminiText(root);
    }

    private final String openai(UserStore.Keys keys, File file, String ask) throws JSONException, IOException {
        if (kotlin.text.StringsKt.isBlank(keys.getOpenai())) {
            return "";
        }
        String type = mimeOf(file);
        JSONObject filePart = new JSONObject().put("type", "input_file").put("filename", file.getName());
        if (file.length() <= 18874368) {
            filePart.put("file_data", "data:" + type + ";base64," + Base64.encodeToString(FilesKt.readBytes(file), 2));
        } else {
            filePart.put("file_id", uploadOpenai(keys.getOpenai(), file, type));
        }
        if (Intrinsics.areEqual(type, "application/pdf")) {
            filePart.put("detail", "high");
        }
        JSONObject payload = new JSONObject().put("model", keys.getModeloOpenai()).put("input", new JSONArray().put(new JSONObject().put("role", "user").put("content", new JSONArray().put(filePart).put(new JSONObject().put("type", "input_text").put("text", ask)))));
        Intrinsics.checkNotNull(payload);
        JSONObject root = postJson("https://api.openai.com/v1/responses", payload, MapsKt.mapOf(TuplesKt.to("Authorization", "Bearer " + keys.getOpenai())), 180000);
        return openaiText(root);
    }

    private final String uploadGemini(String key, File file, String mime2) throws InterruptedException, IOException {
        Throwable th;
        Throwable th2;
        String str = key;
        URLConnection uRLConnectionOpenConnection = new URL("https://generativelanguage.googleapis.com/upload/v1beta/files").openConnection();
        Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection start = (HttpURLConnection) uRLConnectionOpenConnection;
        start.setRequestMethod("POST");
        start.setRequestProperty("x-goog-api-key", str);
        start.setRequestProperty("X-Goog-Upload-Protocol", "resumable");
        start.setRequestProperty("X-Goog-Upload-Command", "start");
        start.setRequestProperty("X-Goog-Upload-Header-Content-Length", String.valueOf(file.length()));
        start.setRequestProperty("X-Goog-Upload-Header-Content-Type", mime2);
        start.setRequestProperty("Content-Type", "application/json; charset=utf-8");
        start.setDoOutput(true);
        start.setConnectTimeout(20000);
        start.setReadTimeout(60000);
        OutputStream outputStream = start.getOutputStream();
        try {
            OutputStream it = outputStream;
            String string = new JSONObject().put("file", new JSONObject().put("display_name", file.getName())).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            byte[] bytes = string.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            it.write(bytes);
            Unit unit = Unit.INSTANCE;
            String str2 = null;
            CloseableKt.closeFinally(outputStream, (Throwable) null);
            String uploadUrl = start.getHeaderField("X-Goog-Upload-URL");
            if (uploadUrl == null) {
                throw new IllegalStateException("Gemini no abrió la subida del archivo.");
            }
            start.disconnect();
            URLConnection uRLConnectionOpenConnection2 = new URL(uploadUrl).openConnection();
            Intrinsics.checkNotNull(uRLConnectionOpenConnection2, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection $this$uploadGemini_u24lambda_u243 = (HttpURLConnection) uRLConnectionOpenConnection2;
            $this$uploadGemini_u24lambda_u243.setRequestMethod("POST");
            $this$uploadGemini_u24lambda_u243.setRequestProperty("X-Goog-Upload-Offset", "0");
            $this$uploadGemini_u24lambda_u243.setRequestProperty("X-Goog-Upload-Command", "upload, finalize");
            $this$uploadGemini_u24lambda_u243.setDoOutput(true);
            $this$uploadGemini_u24lambda_u243.setConnectTimeout(20000);
            $this$uploadGemini_u24lambda_u243.setReadTimeout(180000);
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                FileInputStream input = fileInputStream;
                OutputStream outputStream2 = $this$uploadGemini_u24lambda_u243.getOutputStream();
                try {
                    OutputStream output = outputStream2;
                    FileInputStream fileInputStream2 = input;
                    Intrinsics.checkNotNull(output);
                    boolean z = false;
                    try {
                        ByteStreamsKt.copyTo$default(fileInputStream2, output, 0, 2, (Object) null);
                        try {
                            CloseableKt.closeFinally(outputStream2, (Throwable) null);
                            CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                            int responseCode = $this$uploadGemini_u24lambda_u243.getResponseCode();
                            InputStream inputStream = 200 <= responseCode && responseCode < 300 ? $this$uploadGemini_u24lambda_u243.getInputStream() : $this$uploadGemini_u24lambda_u243.getErrorStream();
                            if (inputStream != null) {
                                Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
                                BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                                try {
                                    BufferedReader it2 = bufferedReader;
                                    String text = TextStreamsKt.readText(it2);
                                    CloseableKt.closeFinally(bufferedReader, (Throwable) null);
                                    str2 = text;
                                } catch (Throwable th3) {
                                    try {
                                        throw th3;
                                    } catch (Throwable th4) {
                                        CloseableKt.closeFinally(bufferedReader, th3);
                                        throw th4;
                                    }
                                }
                            }
                            if (str2 == null) {
                                str2 = "";
                            }
                            String body = str2;
                            int responseCode2 = $this$uploadGemini_u24lambda_u243.getResponseCode();
                            if (200 <= responseCode2 && responseCode2 < 300) {
                                z = true;
                            }
                            if (!z) {
                                String strTake = kotlin.text.StringsKt.take(body, 200);
                                if (kotlin.text.StringsKt.isBlank(strTake)) {
                                    strTake = "Gemini no recibió el archivo.";
                                }
                                throw new IllegalStateException(strTake);
                            }
                            JSONObject info = new JSONObject(body).optJSONObject("file");
                            if (info == null) {
                                info = new JSONObject(body);
                            }
                            String name = info.optString("name");
                            String state = info.optString("state");
                            Object uri = info.optString("uri");
                            long deadline = System.currentTimeMillis() + ((long) 120000);
                            while (Intrinsics.areEqual(state, "PROCESSING") && System.currentTimeMillis() < deadline) {
                                Thread.sleep(1500L);
                                JSONObject check = getJson("https://generativelanguage.googleapis.com/v1beta/" + name, MapsKt.mapOf(TuplesKt.to("x-goog-api-key", str)));
                                state = check.optString("state");
                                String strOptString = check.optString("uri");
                                if (kotlin.text.StringsKt.isBlank(strOptString)) {
                                    strOptString = (String) uri;
                                }
                                uri = strOptString;
                                str = key;
                            }
                            Intrinsics.checkNotNullExpressionValue(uri, "element");
                            if (kotlin.text.StringsKt.isBlank((CharSequence) uri) || Intrinsics.areEqual(state, "FAILED")) {
                                throw new IllegalStateException("Gemini no pudo preparar el archivo.");
                            }
                            Intrinsics.checkNotNullExpressionValue(uri, "element");
                            return (String) uri;
                        } catch (Throwable th5) {
                            th = th5;
                            th = th;
                            try {
                                throw th;
                            } catch (Throwable th6) {
                                CloseableKt.closeFinally(fileInputStream, th);
                                throw th6;
                            }
                        }
                    } catch (Throwable th7) {
                        th2 = th7;
                        try {
                            throw th2;
                        } catch (Throwable th8) {
                            try {
                                CloseableKt.closeFinally(outputStream2, th2);
                                throw th8;
                            } catch (Throwable th9) {
                                th = th9;
                                th = th;
                                throw th;
                            }
                        }
                    }
                } catch (Throwable th10) {
                    th2 = th10;
                }
            } catch (Throwable th11) {
                th = th11;
            }
        } catch (Throwable th12) {
            try {
                throw th12;
            } catch (Throwable th13) {
                CloseableKt.closeFinally(outputStream, th12);
                throw th13;
            }
        }
    }

    private final String uploadOpenai(String key, File file, String mime2) throws IOException {
        String boundary = "dino" + System.currentTimeMillis();
        URLConnection uRLConnectionOpenConnection = new URL("https://api.openai.com/v1/files").openConnection();
        Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection connection = (HttpURLConnection) uRLConnectionOpenConnection;
        connection.setRequestMethod("POST");
        connection.setRequestProperty("Authorization", "Bearer " + key);
        connection.setRequestProperty("Content-Type", "multipart/form-data; boundary=" + boundary);
        connection.setDoOutput(true);
        connection.setConnectTimeout(20000);
        connection.setReadTimeout(180000);
        OutputStream outputStream = connection.getOutputStream();
        try {
            OutputStream output = outputStream;
            uploadOpenai$lambda$11$field(output, boundary, "purpose", "user_data");
            String name = file.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            try {
                byte[] bytes = ("--" + boundary + "\r\nContent-Disposition: form-data; name=\"file\"; filename=\"" + kotlin.text.StringsKt.replace$default(name, "\"", "", false, 4, (Object) null) + "\"\r\nContent-Type: " + mime2 + "\r\n\r\n").getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                output.write(bytes);
                try {
                    FileInputStream fileInputStream = new FileInputStream(file);
                    try {
                        FileInputStream it = fileInputStream;
                        Intrinsics.checkNotNull(output);
                        String str = null;
                        ByteStreamsKt.copyTo$default(it, output, 0, 2, (Object) null);
                        CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                        byte[] bytes2 = ("\r\n--" + boundary + "--\r\n").getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                        output.write(bytes2);
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(outputStream, (Throwable) null);
                        int responseCode = connection.getResponseCode();
                        InputStream inputStream = 200 <= responseCode && responseCode < 300 ? connection.getInputStream() : connection.getErrorStream();
                        if (inputStream != null) {
                            Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
                            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                            try {
                                BufferedReader it2 = bufferedReader;
                                String text = TextStreamsKt.readText(it2);
                                CloseableKt.closeFinally(bufferedReader, (Throwable) null);
                                str = text;
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    CloseableKt.closeFinally(bufferedReader, th);
                                    throw th2;
                                }
                            }
                        }
                        if (str == null) {
                            str = "";
                        }
                        String body = str;
                        int responseCode2 = connection.getResponseCode();
                        if (!(200 <= responseCode2 && responseCode2 < 300)) {
                            String strTake = kotlin.text.StringsKt.take(body, 200);
                            if (kotlin.text.StringsKt.isBlank(strTake)) {
                                strTake = "ChatGPT no recibió el archivo.";
                            }
                            throw new IllegalStateException(strTake);
                        }
                        String strOptString = new JSONObject(body).optString("id");
                        if (kotlin.text.StringsKt.isBlank(strOptString)) {
                            throw new IllegalStateException("ChatGPT no devolvió el archivo.");
                        }
                        Intrinsics.checkNotNullExpressionValue(strOptString, "ifBlank(...)");
                        return strOptString;
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            CloseableKt.closeFinally(fileInputStream, th3);
                            throw th4;
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                    Throwable th6 = th;
                    try {
                        throw th6;
                    } catch (Throwable th7) {
                        CloseableKt.closeFinally(outputStream, th6);
                        throw th7;
                    }
                }
            } catch (Throwable th8) {
                th = th8;
            }
        } catch (Throwable th9) {
            th = th9;
        }
    }

    private static final void uploadOpenai$lambda$11$field(OutputStream $output, String boundary, String name, String value) throws IOException {
        byte[] bytes = ("--" + boundary + "\r\nContent-Disposition: form-data; name=\"" + name + "\"\r\n\r\n" + value + "\r\n").getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        $output.write(bytes);
    }

    private final String geminiText(JSONObject root) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONArray jSONArrayOptJSONArray = root.optJSONArray("candidates");
        JSONArray parts = (jSONArrayOptJSONArray == null || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("content")) == null) ? null : jSONObjectOptJSONObject2.optJSONArray("parts");
        if (parts == null) {
            return "";
        }
        ArrayList texts = new ArrayList();
        int length = parts.length();
        for (int index = 0; index < length; index++) {
            JSONObject part = parts.optJSONObject(index);
            if (part != null && !part.optBoolean("thought")) {
                String text = part.optString("text");
                Intrinsics.checkNotNull(text);
                if (!kotlin.text.StringsKt.isBlank(text)) {
                    texts.add(kotlin.text.StringsKt.trim(text).toString());
                }
            }
        }
        return CollectionsKt.joinToString$default(texts, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    private final String openaiText(JSONObject root) {
        JSONArray content;
        String strOptString = root.optString("output_text");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String direct = kotlin.text.StringsKt.trim(strOptString).toString();
        if (!kotlin.text.StringsKt.isBlank(direct)) {
            return direct;
        }
        ArrayList texts = new ArrayList();
        JSONArray output = root.optJSONArray("output");
        if (output == null) {
            output = new JSONArray();
        }
        int length = output.length();
        for (int index = 0; index < length; index++) {
            JSONObject item = output.optJSONObject(index);
            if (item != null && Intrinsics.areEqual(item.optString("type"), "message") && (content = item.optJSONArray("content")) != null) {
                int length2 = content.length();
                for (int blockIndex = 0; blockIndex < length2; blockIndex++) {
                    JSONObject block = content.optJSONObject(blockIndex);
                    if (block != null) {
                        String text = block.optString("text");
                        Intrinsics.checkNotNull(text);
                        if (!kotlin.text.StringsKt.isBlank(text)) {
                            texts.add(kotlin.text.StringsKt.trim(text).toString());
                        }
                    }
                }
            }
        }
        return CollectionsKt.joinToString$default(texts, "\n\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    private final JSONObject postJson(String url, JSONObject payload, Map<String, String> headers, int readMs) throws IOException {
        String text;
        Object obj;
        URLConnection uRLConnectionOpenConnection = new URL(url).openConnection();
        Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection connection = (HttpURLConnection) uRLConnectionOpenConnection;
        connection.setRequestMethod("POST");
        connection.setRequestProperty("Content-Type", "application/json; charset=utf-8");
        for (Map.Entry<String, String> entry : headers.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            connection.setRequestProperty(key, value);
        }
        connection.setDoOutput(true);
        connection.setConnectTimeout(20000);
        connection.setReadTimeout(readMs);
        OutputStream outputStream = connection.getOutputStream();
        try {
            OutputStream it = outputStream;
            String string = payload.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            byte[] bytes = string.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            it.write(bytes);
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(outputStream, (Throwable) null);
            int responseCode = connection.getResponseCode();
            InputStream inputStream = 200 <= responseCode && responseCode < 300 ? connection.getInputStream() : connection.getErrorStream();
            if (inputStream != null) {
                Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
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
            int responseCode2 = connection.getResponseCode();
            if (200 <= responseCode2 && responseCode2 < 300) {
                return new JSONObject(body);
            }
            try {
                Result.Companion companion = Result.Companion;
                DocVision docVision = this;
                JSONObject jSONObjectOptJSONObject = new JSONObject(body).optJSONObject("error");
                String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("message") : null;
                if (strOptString == null) {
                    strOptString = "";
                }
                obj = Result.constructor-impl(strOptString);
            } catch (Throwable th3) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th3));
            }
            String message = (String) (Result.isFailure-impl(obj) ? "" : obj);
            String str = message;
            if (kotlin.text.StringsKt.isBlank(str)) {
                String strTake = kotlin.text.StringsKt.take(body, 200);
                if (kotlin.text.StringsKt.isBlank(strTake)) {
                    strTake = "El modelo no respondió.";
                }
                str = strTake;
            }
            throw new IllegalStateException(str);
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                CloseableKt.closeFinally(outputStream, th4);
                throw th5;
            }
        }
    }

    private final JSONObject getJson(String url, Map<String, String> headers) throws IOException {
        URLConnection uRLConnectionOpenConnection = new URL(url).openConnection();
        Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection connection = (HttpURLConnection) uRLConnectionOpenConnection;
        connection.setRequestMethod("GET");
        for (Map.Entry<String, String> entry : headers.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            connection.setRequestProperty(key, value);
        }
        connection.setConnectTimeout(15000);
        connection.setReadTimeout(30000);
        int responseCode = connection.getResponseCode();
        InputStream inputStream = 200 <= responseCode && responseCode < 300 ? connection.getInputStream() : connection.getErrorStream();
        String str = null;
        if (inputStream != null) {
            Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                BufferedReader it = bufferedReader;
                String text = TextStreamsKt.readText(it);
                CloseableKt.closeFinally(bufferedReader, (Throwable) null);
                str = text;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(bufferedReader, th);
                    throw th2;
                }
            }
        }
        if (str == null) {
            str = "";
        }
        String body = str;
        int responseCode2 = connection.getResponseCode();
        if (!(200 <= responseCode2 && responseCode2 < 300)) {
            throw new IllegalStateException("No pude revisar el archivo subido.");
        }
        return new JSONObject(body);
    }
}
