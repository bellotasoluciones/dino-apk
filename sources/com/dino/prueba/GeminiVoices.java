package com.dino.prueba;

import android.content.Context;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: GeminiVoices.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001'B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u00042\u0006\u0010\u0014\u001a\u00020\tH\u0002J&\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\tJ\u001a\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\tH\u0002J\u000e\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\tJ\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0016\u001a\u00020\tJ\u0016\u0010 \u001a\u00020\u001f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\tJ\u0016\u0010!\u001a\b\u0012\u0004\u0012\u00020\f0\u00042\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u000e\u0010\"\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0005J\u001c\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\tJ\u001e\u0010$\u001a\u00020%2\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\f0\u0004H\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R*\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0007¨\u0006("}, d2 = {"Lcom/dino/prueba/GeminiVoices;", "", "()V", "CLASSIC", "", "Lcom/dino/prueba/UserStore$Voice;", "getCLASSIC", "()Ljava/util/List;", "LIVE1", "", "THINK38", "<set-?>", "Lcom/dino/prueba/GeminiVoices$CatalogVoice;", "catalog", "getCatalog", "cacheFile", "Ljava/io/File;", "context", "Landroid/content/Context;", "fetch", "key", "fit", "model", "voice", "gender", "lang", "get", "Lorg/json/JSONObject;", "url", "languageCode", "live1", "", "load", "readCache", "titleOf", "voicesFor", "writeCache", "", "voices", "CatalogVoice", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class GeminiVoices {
    public static final String LIVE1 = "gemini-live-1";
    public static final String THINK38 = "gemini-3.8-live-extended-thinking";
    public static final GeminiVoices INSTANCE = new GeminiVoices();
    private static final List<UserStore.Voice> CLASSIC = CollectionsKt.listOf(new UserStore.Voice[]{new UserStore.Voice("Zephyr", "mujer", "Brillante"), new UserStore.Voice("Kore", "mujer", "Firme"), new UserStore.Voice("Leda", "mujer", "Juvenil"), new UserStore.Voice("Aoede", "mujer", "Ligera"), new UserStore.Voice("Callirrhoe", "mujer", "Relajada"), new UserStore.Voice("Autonoe", "mujer", "Brillante"), new UserStore.Voice("Despina", "mujer", "Suave"), new UserStore.Voice("Erinome", "mujer", "Clara"), new UserStore.Voice("Laomedeia", "mujer", "Alegre"), new UserStore.Voice("Achernar", "mujer", "Suave"), new UserStore.Voice("Gacrux", "mujer", "Madura"), new UserStore.Voice("Pulcherrima", "mujer", "Directa"), new UserStore.Voice("Vindemiatrix", "mujer", "Gentil"), new UserStore.Voice("Sulafat", "mujer", "Cálida"), new UserStore.Voice("Puck", "hombre", "Alegre"), new UserStore.Voice("Charon", "hombre", "Informativa"), new UserStore.Voice("Fenrir", "hombre", "Animada"), new UserStore.Voice("Orus", "hombre", "Firme"), new UserStore.Voice("Enceladus", "hombre", "Susurrada"), new UserStore.Voice("Iapetus", "hombre", "Clara"), new UserStore.Voice("Umbriel", "hombre", "Relajada"), new UserStore.Voice("Algieba", "hombre", "Suave"), new UserStore.Voice("Algenib", "hombre", "Grave"), new UserStore.Voice("Rasalgethi", "hombre", "Informativa"), new UserStore.Voice("Alnilam", "hombre", "Firme"), new UserStore.Voice("Schedar", "hombre", "Pareja"), new UserStore.Voice("Achird", "hombre", "Amigable"), new UserStore.Voice("Zubenelgenubi", "hombre", "Casual"), new UserStore.Voice("Sadachbia", "hombre", "Viva"), new UserStore.Voice("Sadaltager", "hombre", "Sabia")});
    private static volatile List<CatalogVoice> catalog = CollectionsKt.emptyList();
    public static final int $stable = 8;

    private GeminiVoices() {
    }

    public final List<UserStore.Voice> getCLASSIC() {
        return CLASSIC;
    }

    public final List<CatalogVoice> getCatalog() {
        return catalog;
    }

    public final String languageCode(String lang) {
        Intrinsics.checkNotNullParameter(lang, "lang");
        if (Intrinsics.areEqual(lang, "en")) {
            return "en-US";
        }
        return Intrinsics.areEqual(lang, "hi") ? "hi-IN" : "es-419";
    }

    public final boolean live1(String model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return Intrinsics.areEqual(model, "gemini-live-1");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x008b  */
    public final List<UserStore.Voice> voicesFor(String model, String lang) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(lang, "lang");
        if (!live1(model)) {
            return CLASSIC;
        }
        String locale = languageCode(lang);
        Iterable $this$filter$iv = catalog;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            CatalogVoice it = (CatalogVoice) element$iv$iv;
            if (Intrinsics.areEqual(it.getLanguage(), locale)) {
                Iterable $this$none$iv = CLASSIC;
                if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
                    Iterator it2 = $this$none$iv.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            z2 = true;
                            break;
                        }
                        Object element$iv = it2.next();
                        UserStore.Voice classic = (UserStore.Voice) element$iv;
                        if (kotlin.text.StringsKt.equals(classic.getId(), it.getId(), true)) {
                            z2 = false;
                            break;
                        }
                    }
                } else {
                    z2 = true;
                }
                if (z2) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (z) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            CatalogVoice it3 = (CatalogVoice) item$iv$iv;
            destination$iv$iv2.add(new UserStore.Voice(it3.getId(), it3.getGender(), it3.getTone()));
        }
        List extra = (List) destination$iv$iv2;
        return CollectionsKt.plus(CLASSIC, extra);
    }

    public final String fit(String model, String voice, String gender, String lang) {
        Object element$iv;
        boolean z;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(voice, "voice");
        Intrinsics.checkNotNullParameter(gender, "gender");
        Intrinsics.checkNotNullParameter(lang, "lang");
        Iterable $this$firstOrNull$iv = voicesFor(model, lang);
        Iterator it = $this$firstOrNull$iv.iterator();
        do {
            if (it.hasNext()) {
                element$iv = it.next();
                UserStore.Voice it2 = (UserStore.Voice) element$iv;
                z = true;
                if (!kotlin.text.StringsKt.equals(it2.getId(), voice, true) || (!Intrinsics.areEqual(it2.getGender(), gender) && !Intrinsics.areEqual(it2.getGender(), "ambos"))) {
                    z = false;
                }
            } else {
                element$iv = null;
                break;
            }
        } while (!z);
        UserStore.Voice match = (UserStore.Voice) element$iv;
        if (match != null) {
            return match.getId();
        }
        return Intrinsics.areEqual(gender, "hombre") ? "Orus" : "Kore";
    }

    public final String titleOf(UserStore.Voice voice) {
        boolean z;
        Object element$iv;
        String title;
        CatalogVoice it;
        Intrinsics.checkNotNullParameter(voice, "voice");
        Iterable $this$any$iv = CLASSIC;
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            Iterator it2 = $this$any$iv.iterator();
            while (true) {
                if (it2.hasNext()) {
                    Object element$iv2 = it2.next();
                    UserStore.Voice it3 = (UserStore.Voice) element$iv2;
                    if (kotlin.text.StringsKt.equals(it3.getId(), voice.getId(), true)) {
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
            String id = voice.getId();
            if (!(id.length() > 0)) {
                return id;
            }
            StringBuilder sb = new StringBuilder();
            char it4 = id.charAt(0);
            StringBuilder sbAppend = sb.append((Object) (Character.isLowerCase(it4) ? CharsKt.titlecase(it4) : String.valueOf(it4)));
            String strSubstring = id.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return sbAppend.append(strSubstring).toString();
        }
        Iterable $this$firstOrNull$iv = catalog;
        Iterator it5 = $this$firstOrNull$iv.iterator();
        do {
            if (!it5.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it5.next();
            it = (CatalogVoice) element$iv;
        } while (!kotlin.text.StringsKt.equals(it.getId(), voice.getId(), true));
        CatalogVoice catalogVoice = (CatalogVoice) element$iv;
        return (catalogVoice == null || (title = catalogVoice.getTitle()) == null) ? voice.getId() : title;
    }

    public final boolean load(Context context, String key) throws IOException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        if (!catalog.isEmpty()) {
            return true;
        }
        List<CatalogVoice> cache = readCache(context);
        if (!cache.isEmpty()) {
            catalog = cache;
            return true;
        }
        if (kotlin.text.StringsKt.isBlank(key)) {
            return false;
        }
        List<CatalogVoice> listFetch = fetch(key);
        if (listFetch.isEmpty()) {
            return false;
        }
        catalog = listFetch;
        writeCache(context, listFetch);
        return true;
    }

    private final List<CatalogVoice> fetch(String key) throws IOException {
        ArrayList out = new ArrayList();
        Ref.ObjectRef token = new Ref.ObjectRef();
        token.element = "";
        for (int i = 0; i < 30; i++) {
            int it = i;
            StringBuilder $this$fetch_u24lambda_u2413_u24lambda_u247 = new StringBuilder();
            $this$fetch_u24lambda_u2413_u24lambda_u247.append("https://generativelanguage.googleapis.com/v1beta/voices?type=prebuilt&pageSize=100");
            if (!kotlin.text.StringsKt.isBlank((CharSequence) token.element)) {
                $this$fetch_u24lambda_u2413_u24lambda_u247.append("&pageToken=").append(URLEncoder.encode((String) token.element, "UTF-8"));
            }
            String url = $this$fetch_u24lambda_u2413_u24lambda_u247.toString();
            Intrinsics.checkNotNullExpressionValue(url, "toString(...)");
            JSONObject root = INSTANCE.get(url, key);
            if (root == null) {
                return out;
            }
            JSONArray list = root.optJSONArray("voices");
            if (list == null) {
                list = new JSONArray();
            } else {
                Intrinsics.checkNotNull(list);
            }
            int index = 0;
            int length = list.length();
            while (index < length) {
                JSONObject item = list.optJSONObject(index);
                if (item != null) {
                    Intrinsics.checkNotNull(item);
                    String strOptString = item.optString("id");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    String id = kotlin.text.StringsKt.trim(strOptString).toString();
                    if (!kotlin.text.StringsKt.isBlank(id)) {
                        String strOptString2 = item.optString("gender");
                        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                        String lowerCase = strOptString2.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        String gender = Intrinsics.areEqual(lowerCase, "female") ? "mujer" : Intrinsics.areEqual(lowerCase, "male") ? "hombre" : "ambos";
                        String strOptString3 = item.optString("display_name");
                        if (kotlin.text.StringsKt.isBlank(strOptString3)) {
                            strOptString3 = item.optString("displayName");
                        }
                        String str = strOptString3;
                        if (kotlin.text.StringsKt.isBlank(str)) {
                            str = id;
                        }
                        String title = str;
                        String strOptString4 = item.optString("persona");
                        if (kotlin.text.StringsKt.isBlank(strOptString4)) {
                            strOptString4 = "Natural";
                        }
                        String tone = strOptString4;
                        ArrayList arrayList = out;
                        Intrinsics.checkNotNull(title);
                        Intrinsics.checkNotNull(tone);
                        String strOptString5 = item.optString("language_code");
                        if (kotlin.text.StringsKt.isBlank(strOptString5)) {
                            strOptString5 = item.optString("languageCode");
                        }
                        Intrinsics.checkNotNullExpressionValue(strOptString5, "ifBlank(...)");
                        arrayList.add(new CatalogVoice(id, title, gender, tone, strOptString5));
                    }
                }
                index++;
                it = it;
            }
            String strOptString6 = root.optString("next_page_token");
            if (kotlin.text.StringsKt.isBlank(strOptString6)) {
                strOptString6 = root.optString("nextPageToken");
            }
            Intrinsics.checkNotNullExpressionValue(strOptString6, "ifBlank(...)");
            token.element = strOptString6;
            if (kotlin.text.StringsKt.isBlank((CharSequence) token.element)) {
                return out;
            }
        }
        return out;
    }

    private final JSONObject get(String url, String key) throws IOException {
        String text;
        URLConnection uRLConnectionOpenConnection = new URL(url).openConnection();
        Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection connection = (HttpURLConnection) uRLConnectionOpenConnection;
        JSONObject jSONObject = null;
        try {
            connection.setConnectTimeout(15000);
            connection.setReadTimeout(20000);
            connection.setRequestProperty("x-goog-api-key", key);
            int responseCode = connection.getResponseCode();
            boolean z = true;
            InputStream stream = 200 <= responseCode && responseCode < 300 ? connection.getInputStream() : connection.getErrorStream();
            if (stream != null) {
                Reader inputStreamReader = new InputStreamReader(stream, Charsets.UTF_8);
                text = TextStreamsKt.readText(inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192));
            } else {
                text = null;
            }
            if (text == null) {
                text = "";
            }
            int responseCode2 = connection.getResponseCode();
            if (200 > responseCode2 || responseCode2 >= 300) {
                z = false;
            }
            if (z) {
                jSONObject = new JSONObject(text);
            }
        } catch (Exception e) {
        } finally {
            connection.disconnect();
        }
        return jSONObject;
    }

    private final File cacheFile(Context context) {
        return new File(context.getFilesDir(), "gemini-live-voices.json");
    }

    private final List<CatalogVoice> readCache(Context context) {
        String str = "ifBlank(...)";
        File file = cacheFile(context);
        if (!file.exists()) {
            return CollectionsKt.emptyList();
        }
        try {
            JSONArray list = new JSONArray(FilesKt.readText$default(file, (Charset) null, 1, (Object) null));
            List $this$readCache_u24lambda_u2417 = CollectionsKt.createListBuilder();
            int index = 0;
            int length = list.length();
            while (index < length) {
                JSONObject item = list.optJSONObject(index);
                if (item != null) {
                    Intrinsics.checkNotNull(item);
                    String id = item.optString("id");
                    Intrinsics.checkNotNull(id);
                    if (!kotlin.text.StringsKt.isBlank(id)) {
                        String strOptString = item.optString("title");
                        if (kotlin.text.StringsKt.isBlank(strOptString)) {
                            strOptString = id;
                        }
                        Intrinsics.checkNotNullExpressionValue(strOptString, str);
                        String str2 = strOptString;
                        String strOptString2 = item.optString("gender");
                        if (kotlin.text.StringsKt.isBlank(strOptString2)) {
                            strOptString2 = "ambos";
                        }
                        Intrinsics.checkNotNullExpressionValue(strOptString2, str);
                        String str3 = strOptString2;
                        String strOptString3 = item.optString("tone");
                        if (kotlin.text.StringsKt.isBlank(strOptString3)) {
                            strOptString3 = "Natural";
                        }
                        Intrinsics.checkNotNullExpressionValue(strOptString3, str);
                        String strOptString4 = item.optString("language");
                        Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                        $this$readCache_u24lambda_u2417.add(new CatalogVoice(id, str2, str3, strOptString3, strOptString4));
                    }
                }
                index++;
                str = str;
            }
            return CollectionsKt.build($this$readCache_u24lambda_u2417);
        } catch (Exception e) {
            return CollectionsKt.emptyList();
        }
    }

    private final void writeCache(Context context, List<CatalogVoice> voices) {
        JSONArray list = new JSONArray();
        List<CatalogVoice> $this$forEach$iv = voices;
        for (Object element$iv : $this$forEach$iv) {
            CatalogVoice voice = (CatalogVoice) element$iv;
            list.put(new JSONObject().put("id", voice.getId()).put("title", voice.getTitle()).put("gender", voice.getGender()).put("tone", voice.getTone()).put("language", voice.getLanguage()));
        }
        try {
            Result.Companion companion = Result.Companion;
            GeminiVoices $this$writeCache_u24lambda_u2419 = this;
            File fileCacheFile = $this$writeCache_u24lambda_u2419.cacheFile(context);
            String string = list.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            FilesKt.writeText$default(fileCacheFile, string, (Charset) null, 2, (Object) null);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: compiled from: GeminiVoices.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J;\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/dino/prueba/GeminiVoices$CatalogVoice;", "", "id", "", "title", "gender", "tone", "language", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getGender", "()Ljava/lang/String;", "getId", "getLanguage", "getTitle", "getTone", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class CatalogVoice {
        public static final int $stable = 0;
        private final String gender;
        private final String id;
        private final String language;
        private final String title;
        private final String tone;

        public static /* synthetic */ CatalogVoice copy$default(CatalogVoice catalogVoice, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = catalogVoice.id;
            }
            if ((i & 2) != 0) {
                str2 = catalogVoice.title;
            }
            String str6 = str2;
            if ((i & 4) != 0) {
                str3 = catalogVoice.gender;
            }
            String str7 = str3;
            if ((i & 8) != 0) {
                str4 = catalogVoice.tone;
            }
            String str8 = str4;
            if ((i & 16) != 0) {
                str5 = catalogVoice.language;
            }
            return catalogVoice.copy(str, str6, str7, str8, str5);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getGender() {
            return this.gender;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getTone() {
            return this.tone;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        public final CatalogVoice copy(String id, String title, String gender, String tone, String language) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(gender, "gender");
            Intrinsics.checkNotNullParameter(tone, "tone");
            Intrinsics.checkNotNullParameter(language, "language");
            return new CatalogVoice(id, title, gender, tone, language);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CatalogVoice)) {
                return false;
            }
            CatalogVoice catalogVoice = (CatalogVoice) other;
            return Intrinsics.areEqual(this.id, catalogVoice.id) && Intrinsics.areEqual(this.title, catalogVoice.title) && Intrinsics.areEqual(this.gender, catalogVoice.gender) && Intrinsics.areEqual(this.tone, catalogVoice.tone) && Intrinsics.areEqual(this.language, catalogVoice.language);
        }

        public int hashCode() {
            return (((((((this.id.hashCode() * 31) + this.title.hashCode()) * 31) + this.gender.hashCode()) * 31) + this.tone.hashCode()) * 31) + this.language.hashCode();
        }

        public String toString() {
            return "CatalogVoice(id=" + this.id + ", title=" + this.title + ", gender=" + this.gender + ", tone=" + this.tone + ", language=" + this.language + ")";
        }

        public CatalogVoice(String id, String title, String gender, String tone, String language) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(gender, "gender");
            Intrinsics.checkNotNullParameter(tone, "tone");
            Intrinsics.checkNotNullParameter(language, "language");
            this.id = id;
            this.title = title;
            this.gender = gender;
            this.tone = tone;
            this.language = language;
        }

        public final String getId() {
            return this.id;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getGender() {
            return this.gender;
        }

        public final String getTone() {
            return this.tone;
        }

        public final String getLanguage() {
            return this.language;
        }
    }
}
