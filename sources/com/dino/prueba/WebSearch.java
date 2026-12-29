package com.dino.prueba;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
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
import kotlin.collections.SetsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: WebSearch.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010$\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001:\u0003012B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0002J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0018\u0010\u0014\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0004H\u0002J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0016\u001a\u00020\u0004H\u0002J\u0018\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u000eH\u0002J\u0018\u0010\u001a\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0004H\u0002J\u0018\u0010\u001b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u0011H\u0002J\u001e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00180\u00062\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0004H\u0002J4\u0010 \u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00132\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040#2\u0006\u0010$\u001a\u00020%H\u0002J\u0010\u0010&\u001a\u00020\u00112\u0006\u0010'\u001a\u00020\u0013H\u0002J\u0010\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\tH\u0002J\u0016\u0010+\u001a\u00020\u00042\u0006\u0010,\u001a\u00020-2\u0006\u0010\f\u001a\u00020\u0004J\u0012\u0010.\u001a\u00020\u00042\b\u0010/\u001a\u0004\u0018\u00010\u000eH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R \u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/dino/prueba/WebSearch;", "", "()V", "ASK", "", "backends", "", "Lkotlin/Pair;", "askGemini", "Lcom/dino/prueba/WebSearch$Reply;", "keys", "Lcom/dino/prueba/UserStore$Keys;", "query", "tools", "Lorg/json/JSONArray;", "classic", "fromResponses", "Lcom/dino/prueba/WebSearch$Hit;", "data", "Lorg/json/JSONObject;", "gemini", "get", "url", "notes", "Lcom/dino/prueba/WebSearch$Row;", "array", "openai", "pack", "hit", "parseLinks", "html", "host", "post", "payload", "headers", "", "readMs", "", "readGemini", "root", "rejected", "", "reply", "run", "store", "Lcom/dino/prueba/UserStore;", "textParts", "parts", "Hit", "Reply", "Row", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class WebSearch {
    private static final String ASK = "Busca esto en internet y responde con las fuentes. Tú decides la profundidad. Si con la búsqueda basta, no abras páginas. Si la respuesta está dentro de una página, ábrela y busca dentro de ella.\n\n";
    public static final WebSearch INSTANCE = new WebSearch();
    private static final List<Pair<String, String>> backends = CollectionsKt.listOf(new Pair[]{TuplesKt.to("https://search.yahoo.com/search?p=", "yahoo.com"), TuplesKt.to("https://html.duckduckgo.com/html/?q=", "duckduckgo.com"), TuplesKt.to("https://search.brave.com/search?q=", "brave.com"), TuplesKt.to("https://www.mojeek.com/search?q=", "mojeek.com"), TuplesKt.to("https://www.startpage.com/do/search?q=", "startpage.com")});
    public static final int $stable = 8;

    private WebSearch() {
    }

    public final String run(UserStore store, String query) throws JSONException {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(query, "query");
        String clean = kotlin.text.StringsKt.take(new Regex("\\s+").replace(kotlin.text.StringsKt.trim(query).toString(), " "), 240);
        if (clean.length() < 2) {
            return "La búsqueda llegó vacía.";
        }
        UserStore.Keys keys = store.readKeys();
        if (Intrinsics.areEqual(keys.getActiva(), "openai")) {
            return kotlin.text.StringsKt.isBlank(keys.getOpenai()) ? "Falta la clave de ChatGPT." : openai(keys, clean);
        }
        return kotlin.text.StringsKt.isBlank(keys.getGemini()) ? "Falta la clave de Gemini." : gemini(keys, clean);
    }

    /* JADX INFO: compiled from: WebSearch.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/dino/prueba/WebSearch$Hit;", "", "answer", "", "rows", "", "Lcom/dino/prueba/WebSearch$Row;", "(Ljava/lang/String;Ljava/util/List;)V", "getAnswer", "()Ljava/lang/String;", "getRows", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    private static final /* data */ class Hit {
        private final String answer;
        private final List<Row> rows;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Hit copy$default(Hit hit, String str, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = hit.answer;
            }
            if ((i & 2) != 0) {
                list = hit.rows;
            }
            return hit.copy(str, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAnswer() {
            return this.answer;
        }

        public final List<Row> component2() {
            return this.rows;
        }

        public final Hit copy(String answer, List<Row> rows) {
            Intrinsics.checkNotNullParameter(answer, "answer");
            Intrinsics.checkNotNullParameter(rows, "rows");
            return new Hit(answer, rows);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Hit)) {
                return false;
            }
            Hit hit = (Hit) other;
            return Intrinsics.areEqual(this.answer, hit.answer) && Intrinsics.areEqual(this.rows, hit.rows);
        }

        public int hashCode() {
            return (this.answer.hashCode() * 31) + this.rows.hashCode();
        }

        public String toString() {
            return "Hit(answer=" + this.answer + ", rows=" + this.rows + ")";
        }

        public Hit(String answer, List<Row> list) {
            Intrinsics.checkNotNullParameter(answer, "answer");
            Intrinsics.checkNotNullParameter(list, "rows");
            this.answer = answer;
            this.rows = list;
        }

        public final String getAnswer() {
            return this.answer;
        }

        public final List<Row> getRows() {
            return this.rows;
        }
    }

    /* JADX INFO: compiled from: WebSearch.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/dino/prueba/WebSearch$Row;", "", "title", "", "href", "(Ljava/lang/String;Ljava/lang/String;)V", "getHref", "()Ljava/lang/String;", "getTitle", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    private static final /* data */ class Row {
        private final String href;
        private final String title;

        public static /* synthetic */ Row copy$default(Row row, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = row.title;
            }
            if ((i & 2) != 0) {
                str2 = row.href;
            }
            return row.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getHref() {
            return this.href;
        }

        public final Row copy(String title, String href) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(href, "href");
            return new Row(title, href);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Row)) {
                return false;
            }
            Row row = (Row) other;
            return Intrinsics.areEqual(this.title, row.title) && Intrinsics.areEqual(this.href, row.href);
        }

        public int hashCode() {
            return (this.title.hashCode() * 31) + this.href.hashCode();
        }

        public String toString() {
            return "Row(title=" + this.title + ", href=" + this.href + ")";
        }

        public Row(String title, String href) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(href, "href");
            this.title = title;
            this.href = href;
        }

        public final String getHref() {
            return this.href;
        }

        public final String getTitle() {
            return this.title;
        }
    }

    /* JADX INFO: compiled from: WebSearch.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/dino/prueba/WebSearch$Reply;", "", "code", "", "body", "", "json", "Lorg/json/JSONObject;", "(ILjava/lang/String;Lorg/json/JSONObject;)V", "getBody", "()Ljava/lang/String;", "getCode", "()I", "getJson", "()Lorg/json/JSONObject;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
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

    private final String gemini(UserStore.Keys keys, String query) throws JSONException {
        JSONArray both = new JSONArray().put(new JSONObject().put("google_search", new JSONObject())).put(new JSONObject().put("url_context", new JSONObject()));
        Intrinsics.checkNotNull(both);
        Reply first = askGemini(keys, query, both);
        JSONObject firstJson = first.getJson();
        if (firstJson != null) {
            return pack(query, readGemini(firstJson));
        }
        JSONArray jSONArrayPut = new JSONArray().put(new JSONObject().put("google_search", new JSONObject()));
        Intrinsics.checkNotNullExpressionValue(jSONArrayPut, "put(...)");
        Reply second = askGemini(keys, query, jSONArrayPut);
        JSONObject secondJson = second.getJson();
        if (secondJson != null) {
            return pack(query, readGemini(secondJson));
        }
        if (rejected(first) || rejected(second)) {
            return classic(query);
        }
        return "Google Search no respondió. Llama buscar_internet otra vez con menos palabras.";
    }

    private final Reply askGemini(UserStore.Keys keys, String query, JSONArray tools) throws JSONException {
        JSONObject payload = new JSONObject().put("contents", new JSONArray().put(new JSONObject().put("role", "user").put("parts", new JSONArray().put(new JSONObject().put("text", ASK + query))))).put("tools", tools).put("generationConfig", new JSONObject().put("temperature", 0.2d));
        String str = "https://generativelanguage.googleapis.com/v1beta/models/" + keys.getModeloGemini() + ":generateContent";
        Intrinsics.checkNotNull(payload);
        return post(str, payload, MapsKt.mapOf(TuplesKt.to("x-goog-api-key", keys.getGemini())), 90000);
    }

    private final Hit readGemini(JSONObject root) {
        JSONArray chunks;
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2 = root.optJSONArray("candidates");
        JSONArray listed = null;
        JSONObject candidate = jSONArrayOptJSONArray2 != null ? jSONArrayOptJSONArray2.optJSONObject(0) : null;
        if (candidate == null) {
            return new Hit("", CollectionsKt.emptyList());
        }
        JSONObject jSONObjectOptJSONObject = candidate.optJSONObject("content");
        String answer = textParts(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONArray("parts") : null);
        ArrayList rows = new ArrayList();
        JSONObject meta = candidate.optJSONObject("groundingMetadata");
        if (meta == null) {
            meta = candidate.optJSONObject("grounding_metadata");
        }
        if (meta == null || (chunks = meta.optJSONArray("groundingChunks")) == null) {
            chunks = meta != null ? meta.optJSONArray("grounding_chunks") : null;
        }
        if (chunks != null) {
            int length = chunks.length();
            for (int index = 0; index < length; index++) {
                JSONObject jSONObjectOptJSONObject2 = chunks.optJSONObject(index);
                JSONObject web = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optJSONObject("web") : null;
                if (web != null) {
                    String strOptString = web.optString("uri");
                    if (kotlin.text.StringsKt.isBlank(strOptString)) {
                        strOptString = web.optString("url");
                    }
                    String href = strOptString;
                    Intrinsics.checkNotNull(href);
                    if (!kotlin.text.StringsKt.isBlank(href)) {
                        ArrayList arrayList = rows;
                        String strOptString2 = web.optString("title");
                        if (kotlin.text.StringsKt.isBlank(strOptString2)) {
                            strOptString2 = href;
                        }
                        Intrinsics.checkNotNullExpressionValue(strOptString2, "ifBlank(...)");
                        arrayList.add(new Row(strOptString2, href));
                    }
                }
            }
        }
        JSONObject pages = candidate.optJSONObject("urlContextMetadata");
        if (pages == null) {
            pages = candidate.optJSONObject("url_context_metadata");
        }
        if (pages != null && (jSONArrayOptJSONArray = pages.optJSONArray("urlMetadata")) != null) {
            listed = jSONArrayOptJSONArray;
        } else if (pages != null) {
            listed = pages.optJSONArray("url_metadata");
        }
        if (listed != null) {
            int length2 = listed.length();
            for (int index2 = 0; index2 < length2; index2++) {
                JSONObject item = listed.optJSONObject(index2);
                if (item != null) {
                    String strOptString3 = item.optString("retrievedUrl");
                    if (kotlin.text.StringsKt.isBlank(strOptString3)) {
                        strOptString3 = item.optString("retrieved_url");
                    }
                    String href2 = strOptString3;
                    Intrinsics.checkNotNull(href2);
                    if (!kotlin.text.StringsKt.isBlank(href2)) {
                        rows.add(new Row(href2, href2));
                    }
                }
            }
        }
        return new Hit(answer, rows);
    }

    private final String openai(UserStore.Keys keys, String query) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        JSONObject payload = new JSONObject().put("model", keys.getModeloOpenai()).put("input", ASK + query).put("tools", new JSONArray().put(new JSONObject().put("type", "web_search"))).put("tool_choice", "required").put("include", new JSONArray().put("web_search_call.action.sources")).put("max_tool_calls", 8);
        String model = keys.getModeloOpenai();
        if (kotlin.text.StringsKt.startsWith$default(model, "gpt-5", false, 2, (Object) null) || kotlin.text.StringsKt.startsWith$default(model, "gpt-6", false, 2, (Object) null)) {
            payload.put("reasoning", new JSONObject().put("effort", "medium"));
        }
        Intrinsics.checkNotNull(payload);
        Reply reply = post("https://api.openai.com/v1/responses", payload, MapsKt.mapOf(TuplesKt.to("Authorization", "Bearer " + keys.getOpenai())), 120000);
        if (reply.getJson() == null && SetsKt.setOf(new Integer[]{400, 404}).contains(Integer.valueOf(reply.getCode()))) {
            JSONObject jSONObjectOptJSONObject2 = payload.optJSONObject("reasoning");
            if (Intrinsics.areEqual(jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("effort") : null, "medium")) {
                payload.put("reasoning", new JSONObject().put("effort", "low"));
                reply = post("https://api.openai.com/v1/responses", payload, MapsKt.mapOf(TuplesKt.to("Authorization", "Bearer " + keys.getOpenai())), 120000);
            }
        }
        JSONObject found = reply.getJson();
        if (found != null) {
            return pack(query, fromResponses(found));
        }
        if (SetsKt.setOf(new Integer[]{400, 404}).contains(Integer.valueOf(reply.getCode()))) {
            JSONObject fallback = new JSONObject().put("model", "gpt-5-search-api").put("web_search_options", new JSONObject().put("search_context_size", "medium")).put("messages", new JSONArray().put(new JSONObject().put("role", "user").put("content", ASK + query)));
            Intrinsics.checkNotNull(fallback);
            Reply chat = post("https://api.openai.com/v1/chat/completions", fallback, MapsKt.mapOf(TuplesKt.to("Authorization", "Bearer " + keys.getOpenai())), 120000);
            JSONObject chatJson = chat.getJson();
            if (chatJson == null) {
                return classic(query);
            }
            JSONArray jSONArrayOptJSONArray = chatJson.optJSONArray("choices");
            JSONObject message = (jSONArrayOptJSONArray == null || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) == null) ? null : jSONObjectOptJSONObject.optJSONObject("message");
            if (message == null) {
                return pack(query, new Hit("", CollectionsKt.emptyList()));
            }
            String strOptString = message.optString("content");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            return pack(query, new Hit(strOptString, notes(message.optJSONArray("annotations"))));
        }
        return "La búsqueda de ChatGPT no respondió. Llama buscar_internet otra vez con menos palabras.";
    }

    private final Hit fromResponses(JSONObject data) {
        JSONArray output;
        JSONArray content;
        ArrayList texts = new ArrayList();
        ArrayList rows = new ArrayList();
        JSONArray output2 = data.optJSONArray("output");
        if (output2 == null) {
            output2 = new JSONArray();
        }
        int index = 0;
        int length = output2.length();
        while (index < length) {
            JSONObject item = output2.optJSONObject(index);
            if (item == null) {
                output = output2;
            } else {
                if (!Intrinsics.areEqual(item.optString("type"), "web_search_call")) {
                    output = output2;
                } else {
                    JSONObject jSONObjectOptJSONObject = item.optJSONObject("action");
                    JSONArray sources = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONArray("sources") : null;
                    if (sources == null) {
                        sources = new JSONArray();
                    }
                    int sourceIndex = 0;
                    int length2 = sources.length();
                    while (sourceIndex < length2) {
                        JSONObject source = sources.optJSONObject(sourceIndex);
                        if (source == null) {
                            output2 = output2;
                        } else {
                            String href = source.optString("url");
                            Intrinsics.checkNotNull(href);
                            if (!kotlin.text.StringsKt.isBlank(href)) {
                                ArrayList arrayList = rows;
                                String strOptString = source.optString("title");
                                if (kotlin.text.StringsKt.isBlank(strOptString)) {
                                    String strOptString2 = source.optString("name");
                                    if (kotlin.text.StringsKt.isBlank(strOptString2)) {
                                        strOptString2 = href;
                                    }
                                    strOptString = strOptString2;
                                }
                                Intrinsics.checkNotNullExpressionValue(strOptString, "ifBlank(...)");
                                arrayList.add(new Row(strOptString, href));
                            } else {
                                output2 = output2;
                            }
                        }
                        sourceIndex++;
                        output2 = output2;
                    }
                    output = output2;
                }
                if (Intrinsics.areEqual(item.optString("type"), "message") && (content = item.optJSONArray("content")) != null) {
                    int length3 = content.length();
                    for (int blockIndex = 0; blockIndex < length3; blockIndex++) {
                        JSONObject block = content.optJSONObject(blockIndex);
                        if (block != null && Intrinsics.areEqual(block.optString("type"), "output_text")) {
                            String text = block.optString("text");
                            Intrinsics.checkNotNull(text);
                            if (!kotlin.text.StringsKt.isBlank(text)) {
                                texts.add(kotlin.text.StringsKt.trim(text).toString());
                            }
                            CollectionsKt.addAll(rows, notes(block.optJSONArray("annotations")));
                        }
                    }
                }
            }
            index++;
            output2 = output;
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(texts, "\n\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        if (kotlin.text.StringsKt.isBlank(strJoinToString$default)) {
            strJoinToString$default = data.optString("output_text");
        }
        String answer = strJoinToString$default;
        Intrinsics.checkNotNull(answer);
        return new Hit(answer, rows);
    }

    private final List<Row> notes(JSONArray array) {
        if (array == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList rows = new ArrayList();
        int length = array.length();
        for (int index = 0; index < length; index++) {
            JSONObject note = array.optJSONObject(index);
            if (note != null) {
                String kind = note.optString("type");
                Intrinsics.checkNotNull(kind);
                if (!(!kotlin.text.StringsKt.isBlank(kind)) || Intrinsics.areEqual(kind, "url_citation")) {
                    JSONObject nested = note.optJSONObject("url_citation");
                    String strOptString = note.optString("url");
                    if (kotlin.text.StringsKt.isBlank(strOptString)) {
                        String strOptString2 = nested != null ? nested.optString("url") : null;
                        if (strOptString2 == null) {
                            strOptString2 = "";
                        }
                        strOptString = strOptString2;
                    }
                    String href = strOptString;
                    String strOptString3 = note.optString("title");
                    if (kotlin.text.StringsKt.isBlank(strOptString3)) {
                        String strOptString4 = nested != null ? nested.optString("title") : null;
                        strOptString3 = strOptString4 != null ? strOptString4 : "";
                    }
                    String title = strOptString3;
                    Intrinsics.checkNotNull(href);
                    if (!kotlin.text.StringsKt.isBlank(href)) {
                        ArrayList arrayList = rows;
                        String str = title;
                        if (kotlin.text.StringsKt.isBlank(str)) {
                            str = href;
                        }
                        Intrinsics.checkNotNullExpressionValue(str, "ifBlank(...)");
                        arrayList.add(new Row(str, href));
                    }
                }
            }
        }
        return rows;
    }

    private final String classic(String query) throws UnsupportedEncodingException {
        ArrayList<String> consultas = new ArrayList();
        consultas.add(query);
        List words = kotlin.text.StringsKt.split$default(query, new String[]{" "}, false, 0, 6, (Object) null);
        if (words.size() > 8) {
            String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.take(words, 8), " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
            if (!kotlin.text.StringsKt.equals(strJoinToString$default, query, true)) {
                consultas.add(strJoinToString$default);
            }
        }
        for (String consulta : consultas) {
            String encoded = URLEncoder.encode(consulta, "UTF-8");
            for (Pair<String, String> pair : backends) {
                String prefix = (String) pair.component1();
                String host = (String) pair.component2();
                String html = get(prefix + encoded);
                if (html != null) {
                    List<Row> links = parseLinks(html, host);
                    if (!links.isEmpty()) {
                        Intrinsics.checkNotNull(consulta);
                        return pack(consulta, new Hit("", links));
                    }
                }
            }
        }
        return "Ningún buscador devolvió páginas. Llama buscar_internet otra vez con menos palabras.";
    }

    private final List<Row> parseLinks(String html, String host) throws UnsupportedEncodingException {
        List groupValues;
        ArrayList rows = new ArrayList();
        HashSet seen = new HashSet();
        Regex pattern = new Regex("<a\\b[^>]*href=[\"']([^\"']+)[\"'][^>]*>(.*?)</a>", RegexOption.IGNORE_CASE);
        for (MatchResult match : Regex.findAll$default(pattern, html, 0, 2, (Object) null)) {
            String href = (String) match.getGroupValues().get(1);
            String title = kotlin.text.StringsKt.trim(kotlin.text.StringsKt.replace$default(new Regex("<[^>]+>").replace((CharSequence) match.getGroupValues().get(2), ""), "&amp;", "&", false, 4, (Object) null)).toString();
            MatchResult matchResultFind$default = Regex.find$default(new Regex("[?&]uddg=([^&\"']+)"), href, 0, 2, (Object) null);
            String redirect = (matchResultFind$default == null || (groupValues = matchResultFind$default.getGroupValues()) == null) ? null : (String) groupValues.get(1);
            if (redirect != null) {
                String strDecode = URLDecoder.decode(redirect, "UTF-8");
                Intrinsics.checkNotNullExpressionValue(strDecode, "decode(...)");
                href = strDecode;
            }
            if (kotlin.text.StringsKt.startsWith$default(href, "http", false, 2, (Object) null)) {
                String lower = href.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lower, "toLowerCase(...)");
                if (!(true ^ kotlin.text.StringsKt.isBlank(host)) || !kotlin.text.StringsKt.contains$default(lower, host, false, 2, (Object) null)) {
                    if (!kotlin.text.StringsKt.contains$default(lower, "duckduckgo.com", false, 2, (Object) null) && !kotlin.text.StringsKt.contains$default(lower, "brave.com", false, 2, (Object) null) && !kotlin.text.StringsKt.contains$default(lower, "yahoo.com", false, 2, (Object) null) && !kotlin.text.StringsKt.contains$default(lower, "mojeek.com", false, 2, (Object) null) && !kotlin.text.StringsKt.contains$default(lower, "startpage.com", false, 2, (Object) null) && title.length() >= 2 && !seen.contains(href)) {
                        seen.add(href);
                        rows.add(new Row(kotlin.text.StringsKt.take(title, 180), kotlin.text.StringsKt.take(href, 1800)));
                        if (rows.size() >= 5) {
                            break;
                        }
                    }
                }
            }
        }
        return rows;
    }

    private final String pack(String query, Hit hit) {
        ArrayList lines = new ArrayList();
        if (!kotlin.text.StringsKt.isBlank(hit.getAnswer())) {
            lines.add(kotlin.text.StringsKt.trim(hit.getAnswer()).toString());
        }
        HashSet seen = new HashSet();
        Iterable $this$filter$iv = hit.getRows();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            Row it = (Row) element$iv$iv;
            if ((kotlin.text.StringsKt.isBlank(it.getHref()) ^ true) && seen.add(it.getHref())) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable sources = CollectionsKt.take((List) destination$iv$iv, 8);
        Iterable $this$forEach$iv = sources;
        for (Object element$iv : $this$forEach$iv) {
            Row row = (Row) element$iv;
            String title = row.getTitle();
            if (kotlin.text.StringsKt.isBlank(title)) {
                title = row.getHref();
            }
            String label = kotlin.text.StringsKt.trim(kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(title, "[", "", false, 4, (Object) null), "]", "", false, 4, (Object) null), "\n", " ", false, 4, (Object) null)).toString();
            lines.add("- " + label + " | " + row.getHref());
        }
        if (lines.isEmpty()) {
            return "La búsqueda no devolvió resultados. Llama buscar_internet otra vez con menos palabras.";
        }
        StringBuilder $this$pack_u24lambda_u2412 = new StringBuilder();
        $this$pack_u24lambda_u2412.append("Consulta: ").append(query).append('\n');
        $this$pack_u24lambda_u2412.append(CollectionsKt.joinToString$default(lines, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        $this$pack_u24lambda_u2412.append("\nEstos resultados sí existen y ya se muestran en el chat. Díselos, con los enlaces en <a href>. No digas que no se encontraron.");
        String string = $this$pack_u24lambda_u2412.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return kotlin.text.StringsKt.take(string, 4000);
    }

    private final boolean rejected(Reply reply) {
        String blob = (reply.getCode() + " " + reply.getBody()).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(blob, "toLowerCase(...)");
        if (reply.getCode() == 404 || kotlin.text.StringsKt.contains$default(blob, "not_found", false, 2, (Object) null) || kotlin.text.StringsKt.contains$default(blob, "no longer available", false, 2, (Object) null) || kotlin.text.StringsKt.contains$default(blob, "not found", false, 2, (Object) null)) {
            return true;
        }
        Iterable $this$any$iv = CollectionsKt.listOf(new String[]{"does not support", "not supported", "unsupported", "unknown model", "model_not_found"});
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            String it = (String) element$iv;
            if (kotlin.text.StringsKt.contains$default(blob, it, false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    private final String textParts(JSONArray parts) {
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

    private final Reply post(String url, JSONObject payload, Map<String, String> headers, int readMs) {
        boolean z;
        String text;
        boolean z2;
        JSONObject json;
        Object obj;
        try {
            try {
                URLConnection uRLConnectionOpenConnection = new URL(url).openConnection();
                Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                HttpURLConnection $this$post_u24lambda_u2415 = (HttpURLConnection) uRLConnectionOpenConnection;
                $this$post_u24lambda_u2415.setRequestMethod("POST");
                $this$post_u24lambda_u2415.setRequestProperty("Content-Type", "application/json; charset=utf-8");
                for (Map.Entry<String, String> entry : headers.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    $this$post_u24lambda_u2415.setRequestProperty(key, value);
                }
                $this$post_u24lambda_u2415.setDoOutput(true);
                $this$post_u24lambda_u2415.setConnectTimeout(15000);
                try {
                    $this$post_u24lambda_u2415.setReadTimeout(readMs);
                    OutputStream outputStream = $this$post_u24lambda_u2415.getOutputStream();
                    try {
                        OutputStream it = outputStream;
                        String string = payload.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        byte[] bytes = string.getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                        it.write(bytes);
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(outputStream, (Throwable) null);
                        int code = $this$post_u24lambda_u2415.getResponseCode();
                        if (200 > code || code >= 300) {
                            z = false;
                        } else {
                            z = true;
                        }
                        InputStream stream = z ? $this$post_u24lambda_u2415.getInputStream() : $this$post_u24lambda_u2415.getErrorStream();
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
                                WebSearch webSearch = this;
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
                        return new Reply(code, kotlin.text.StringsKt.take(body, 400), json);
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
                return new Reply(0, "", null);
            }
        } catch (Exception e3) {
        }
    }

    private final String get(String url) {
        try {
            URLConnection uRLConnectionOpenConnection = new URL(url).openConnection();
            Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection connection = (HttpURLConnection) uRLConnectionOpenConnection;
            connection.setRequestMethod("GET");
            connection.setRequestProperty("User-Agent", "Mozilla/5.0");
            connection.setRequestProperty("Accept-Language", "es");
            boolean z = true;
            connection.setInstanceFollowRedirects(true);
            connection.setConnectTimeout(8000);
            connection.setReadTimeout(8000);
            int responseCode = connection.getResponseCode();
            if (200 > responseCode || responseCode >= 300) {
                z = false;
            }
            if (!z) {
                return null;
            }
            InputStream inputStream = connection.getInputStream();
            Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
            Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                BufferedReader it = bufferedReader;
                String text = TextStreamsKt.readText(it);
                CloseableKt.closeFinally(bufferedReader, (Throwable) null);
                return text;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            return null;
        }
    }
}
