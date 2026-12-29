package com.dino.prueba;

import android.content.Context;
import java.io.File;
import java.io.FileFilter;
import java.text.Normalizer;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: NoteStore.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0002J\u0018\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0007H\u0002J\u0018\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0007H\u0002J\u0016\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0011\u001a\u00020\u000fJ\u0010\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u0007H\u0002J\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u0007J\u0018\u0010 \u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u001eH\u0002J\u0018\u0010\"\u001a\n #*\u0004\u0018\u00010\u000f0\u000f2\u0006\u0010\u001c\u001a\u00020\u0007H\u0002J\u000e\u0010$\u001a\u00020%2\u0006\u0010\u0019\u001a\u00020\u001aJ\u0018\u0010&\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0007J\u0010\u0010'\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u0007H\u0002J \u0010(\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040*0)2\u0006\u0010\u0019\u001a\u00020\u001aJ\u0018\u0010+\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u0007J\u0010\u0010,\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u0007H\u0002J\u0010\u0010-\u001a\u00020\u00072\u0006\u0010.\u001a\u00020\u000fH\u0002J*\u0010/\u001a\b\u0012\u0004\u0012\u00020\u000f0)2\u0006\u0010\u0019\u001a\u00020\u001a2\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u00101\u001a\u00020\u0007J\u0010\u00102\u001a\u0002032\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\b\u00104\u001a\u00020\u0007H\u0002J\"\u00105\u001a\n #*\u0004\u0018\u00010\u000f0\u000f2\u0006\u0010\u001c\u001a\u00020\u00072\b\b\u0002\u00106\u001a\u00020\u0007H\u0002J\u001c\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007082\u0006\u00109\u001a\u00020\u0007H\u0002J\u000e\u0010:\u001a\u00020\u00072\u0006\u0010;\u001a\u00020\u0007J\u0016\u0010<\u001a\b\u0012\u0004\u0012\u00020\u000f0)2\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u000e\u0010=\u001a\u00020\u00072\u0006\u0010>\u001a\u00020\u0007J~\u0010?\u001a\u0002032\u0006\u0010@\u001a\u00020\u00072l\u0010A\u001ah\u0012\u0013\u0012\u00110\u0007¢\u0006\f\bC\u0012\b\bD\u0012\u0004\b\b(E\u0012\u0013\u0012\u00110\u0007¢\u0006\f\bC\u0012\b\bD\u0012\u0004\b\b(F\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000708¢\u0006\f\bC\u0012\b\bD\u0012\u0004\b\b(G\u0012\u0013\u0012\u00110\u0007¢\u0006\f\bC\u0012\b\bD\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u0002030BH\u0002J&\u0010H\u001a\b\u0012\u0004\u0012\u00020\u000f0)2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010I\u001a\u00020\u00072\b\b\u0002\u0010J\u001a\u00020\u0004J(\u0010K\u001a\u00020\u00072\u0006\u0010;\u001a\u00020\u00072\f\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00070)2\b\b\u0002\u0010M\u001a\u00020\u0004H\u0002J\u0016\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00010)2\u0006\u0010\u001c\u001a\u00020\u0007H\u0002J\u000e\u0010O\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u0007J\u0016\u0010P\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010Q\u001a\u00020\u000fJ\u001e\u0010R\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u000fJ\u001e\u0010S\u001a\u0002032\u0006\u0010\u0019\u001a\u00020\u001a2\f\u0010T\u001a\b\u0012\u0004\u0012\u00020\u000f0)H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006U"}, d2 = {"Lcom/dino/prueba/NoteStore;", "", "()V", "MAX_CONTENT", "", "allowed", "", "", "classes", "htmlHint", "Lkotlin/text/Regex;", "lock", "skipTags", "voidTags", "clean", "Lorg/json/JSONObject;", "base", "data", "cleanMoment", "value", "fallback", "compareName", "left", "right", "create", "context", "Landroid/content/Context;", "decode", "text", "delete", "", "noteId", "escape", "quote", "fail", "kotlin.jvm.PlatformType", "file", "Ljava/io/File;", "find", "fold", "folders", "", "Lkotlin/Pair;", "get", "inline", "line", "item", "list", "carpeta", "orden", "migrate", "", "now", "ok", "id", "parseAttrs", "", "raw", "plain", "content", "read", "sanitize", "markup", "scan", "source", "visit", "Lkotlin/Function4;", "Lkotlin/ParameterName;", "name", "kind", "tag", "attrs", "search", "query", "limit", "snippet", "words", "size", "splitName", "toHtml", "tool", "args", "update", "write", "items", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class NoteStore {
    private static final int MAX_CONTENT = 400000;
    public static final NoteStore INSTANCE = new NoteStore();
    private static final Object lock = new Object();
    private static final Regex htmlHint = new Regex("<(p|h[1-6]|ul|ol|li|div|br|strong|b|em|table|blockquote|details|span)\\b", RegexOption.IGNORE_CASE);
    private static final Set<String> allowed = SetsKt.setOf(new String[]{"p", "br", "h2", "h3", "h4", "ul", "ol", "li", "strong", "b", "em", "i", "u", "s", "code", "pre", "blockquote", "hr", "a", "span", "mark", "table", "thead", "tbody", "tr", "th", "td", "details", "summary", "div"});
    private static final Set<String> voidTags = SetsKt.setOf(new String[]{"br", "hr"});
    private static final Set<String> classes = SetsKt.setOf(new String[]{"hora", "meta", "tramo"});
    private static final Set<String> skipTags = SetsKt.setOf(new String[]{"script", "style", "iframe", "object"});
    public static final int $stable = 8;

    private NoteStore() {
    }

    public final File file(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new File(context.getFilesDir(), "user/notas.json");
    }

    public static /* synthetic */ List list$default(NoteStore noteStore, Context context, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = "nombre";
        }
        return noteStore.list(context, str, str2);
    }

    public final List<JSONObject> list(Context context, String carpeta, String orden) {
        List<JSONObject> listSortedWith;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(orden, "orden");
        synchronized (lock) {
            int i = 0;
            List items = INSTANCE.read(context);
            if (carpeta != null) {
                String wanted = INSTANCE.fold(carpeta);
                List $this$filter$iv = items;
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filter$iv) {
                    JSONObject it = (JSONObject) element$iv$iv;
                    int i2 = i;
                    NoteStore noteStore = INSTANCE;
                    String strOptString = it.optString("carpeta");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    if (Intrinsics.areEqual(noteStore.fold(strOptString), wanted)) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                    i = i2;
                }
                items = (List) destination$iv$iv;
            }
            if (Intrinsics.areEqual(orden, "fecha")) {
                List $this$sortedByDescending$iv = items;
                listSortedWith = CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: com.dino.prueba.NoteStore$list$lambda$3$$inlined$sortedByDescending$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        JSONObject it2 = (JSONObject) t2;
                        JSONObject it3 = (JSONObject) t;
                        return ComparisonsKt.compareValues(it2.optString("fecha"), it3.optString("fecha"));
                    }
                });
            } else {
                final NoteStore$list$1$3 noteStore$list$1$3 = new Function2<JSONObject, JSONObject, Integer>() { // from class: com.dino.prueba.NoteStore$list$1$3
                    public final Integer invoke(JSONObject a, JSONObject b) {
                        NoteStore noteStore2 = NoteStore.INSTANCE;
                        String strOptString2 = a.optString("titulo");
                        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                        String strOptString3 = b.optString("titulo");
                        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                        return Integer.valueOf(noteStore2.compareName(strOptString2, strOptString3));
                    }
                };
                listSortedWith = CollectionsKt.sortedWith(items, new Comparator() { // from class: com.dino.prueba.NoteStore$$ExternalSyntheticLambda0
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        return NoteStore.list$lambda$3$lambda$2(noteStore$list$1$3, obj, obj2);
                    }
                });
            }
        }
        return listSortedWith;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int list$lambda$3$lambda$2(Function2 $tmp0, Object p0, Object p1) {
        Intrinsics.checkNotNullParameter($tmp0, "$tmp0");
        return ((Number) $tmp0.invoke(p0, p1)).intValue();
    }

    public final JSONObject get(Context context, String noteId) {
        Object element$iv;
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(noteId, "noteId");
        synchronized (lock) {
            Iterable $this$firstOrNull$iv = INSTANCE.read(context);
            Iterator it = $this$firstOrNull$iv.iterator();
            do {
                if (!it.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it.next();
            } while (!Intrinsics.areEqual(((JSONObject) element$iv).optString("id"), noteId));
            JSONObject it2 = (JSONObject) element$iv;
            jSONObject = it2 != null ? new JSONObject(it2.toString()) : null;
        }
        return jSONObject;
    }

    public final JSONObject create(Context context, JSONObject data) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        synchronized (lock) {
            String now = INSTANCE.now();
            JSONObject jSONObject2 = new JSONObject();
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            JSONObject base = jSONObject2.put("id", kotlin.text.StringsKt.take(kotlin.text.StringsKt.replace$default(string, "-", "", false, 4, (Object) null), 12)).put("creada", now).put("actualizada", now).put("fecha", now).put("carpeta", "").put("contenido", "").put("fijada", false);
            NoteStore noteStore = INSTANCE;
            Intrinsics.checkNotNull(base);
            JSONObject note = noteStore.clean(base, data);
            List<? extends JSONObject> mutableList = CollectionsKt.toMutableList(INSTANCE.read(context));
            mutableList.add(note);
            INSTANCE.write(context, mutableList);
            jSONObject = new JSONObject(note.toString());
        }
        return jSONObject;
    }

    public final JSONObject update(Context context, String noteId, JSONObject data) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(noteId, "noteId");
        Intrinsics.checkNotNullParameter(data, "data");
        synchronized (lock) {
            List<? extends JSONObject> mutableList = CollectionsKt.toMutableList(INSTANCE.read(context));
            int index$iv = 0;
            Iterator<? extends JSONObject> it = mutableList.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object item$iv = it.next();
                    JSONObject it2 = (JSONObject) item$iv;
                    if (Intrinsics.areEqual(it2.optString("id"), noteId)) {
                        break;
                    }
                    index$iv++;
                } else {
                    index$iv = -1;
                    break;
                }
            }
            int index = index$iv;
            if (index < 0) {
                throw new NoSuchElementException(noteId);
            }
            JSONObject note = INSTANCE.clean((JSONObject) mutableList.get(index), data);
            if (data.has("agregar")) {
                String strOptString = data.optString("agregar");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                if (!kotlin.text.StringsKt.isBlank(strOptString)) {
                    String strOptString2 = note.optString("contenido");
                    NoteStore noteStore = INSTANCE;
                    String strOptString3 = data.optString("agregar");
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                    String joined = kotlin.text.StringsKt.take(strOptString2 + noteStore.toHtml(kotlin.text.StringsKt.trim(strOptString3).toString()), MAX_CONTENT);
                    note.put("contenido", joined);
                }
            }
            note.put("actualizada", INSTANCE.now());
            mutableList.set(index, note);
            INSTANCE.write(context, mutableList);
            jSONObject = new JSONObject(note.toString());
        }
        return jSONObject;
    }

    public final boolean delete(Context context, String noteId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(noteId, "noteId");
        synchronized (lock) {
            List<JSONObject> list = INSTANCE.read(context);
            List<JSONObject> $this$filter$iv = list;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                JSONObject it = (JSONObject) element$iv$iv;
                if (true ^ Intrinsics.areEqual(it.optString("id"), noteId)) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            List kept = (List) destination$iv$iv;
            if (kept.size() == list.size()) {
                return false;
            }
            INSTANCE.write(context, kept);
            return true;
        }
    }

    public final List<Pair<String, Integer>> folders(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LinkedHashMap counts = new LinkedHashMap();
        for (Object element$iv : list$default(this, context, null, null, 6, null)) {
            JSONObject item = (JSONObject) element$iv;
            String name = item.optString("carpeta");
            LinkedHashMap linkedHashMap = counts;
            Intrinsics.checkNotNull(name);
            Integer num = (Integer) counts.get(name);
            if (num == null) {
                num = 0;
            }
            linkedHashMap.put(name, Integer.valueOf(num.intValue() + 1));
        }
        Iterable $this$forEach$iv = counts.entrySet();
        Intrinsics.checkNotNullExpressionValue($this$forEach$iv, "<get-entries>(...)");
        Iterable $this$sortedBy$iv = $this$forEach$iv;
        Iterable $this$map$iv = CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.dino.prueba.NoteStore$folders$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Map.Entry it = (Map.Entry) t;
                NoteStore noteStore = NoteStore.INSTANCE;
                Object key = it.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                String strFold = noteStore.fold((String) key);
                Map.Entry it2 = (Map.Entry) t2;
                NoteStore noteStore2 = NoteStore.INSTANCE;
                Object key2 = it2.getKey();
                Intrinsics.checkNotNullExpressionValue(key2, "<get-key>(...)");
                return ComparisonsKt.compareValues(strFold, noteStore2.fold((String) key2));
            }
        });
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Map.Entry it = (Map.Entry) item$iv$iv;
            destination$iv$iv.add(TuplesKt.to(it.getKey(), it.getValue()));
        }
        return (List) destination$iv$iv;
    }

    public final JSONObject find(Context context, String text) {
        Object element$iv;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        String needle = kotlin.text.StringsKt.trim(kotlin.text.StringsKt.trim(kotlin.text.StringsKt.trim(text).toString(), new char[]{'[', ']'})).toString();
        if (kotlin.text.StringsKt.isBlank(needle)) {
            return null;
        }
        synchronized (lock) {
            int i = 0;
            Iterable iterable = INSTANCE.read(context);
            Iterable $this$firstOrNull$iv = iterable;
            Iterator it = $this$firstOrNull$iv.iterator();
            do {
                if (!it.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it.next();
            } while (!Intrinsics.areEqual(((JSONObject) element$iv).optString("id"), needle));
            JSONObject it2 = (JSONObject) element$iv;
            if (it2 != null) {
                return new JSONObject(it2.toString());
            }
            String folded = INSTANCE.fold(needle);
            Iterable $this$filter$iv = iterable;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                NoteStore noteStore = INSTANCE;
                int i2 = i;
                String strOptString = ((JSONObject) element$iv$iv).optString("titulo");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                if (Intrinsics.areEqual(kotlin.text.StringsKt.trim(noteStore.fold(strOptString)).toString(), folded)) {
                    destination$iv$iv.add(element$iv$iv);
                }
                i = i2;
            }
            List exact = (List) destination$iv$iv;
            if (exact.size() == 1) {
                return new JSONObject(((JSONObject) exact.get(0)).toString());
            }
            Iterable $this$filter$iv2 = iterable;
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv2 : $this$filter$iv2) {
                NoteStore noteStore2 = INSTANCE;
                List exact2 = exact;
                String strOptString2 = ((JSONObject) element$iv$iv2).optString("titulo");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                if (kotlin.text.StringsKt.contains$default(noteStore2.fold(strOptString2), folded, false, 2, (Object) null)) {
                    destination$iv$iv2.add(element$iv$iv2);
                }
                exact = exact2;
            }
            List matches = (List) destination$iv$iv2;
            return matches.size() == 1 ? new JSONObject(((JSONObject) matches.get(0)).toString()) : null;
        }
    }

    public static /* synthetic */ List search$default(NoteStore noteStore, Context context, String str, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 8;
        }
        return noteStore.search(context, str, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r22v3 */
    /* JADX WARN: Type inference failed for: r22v4 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    public final List<JSONObject> search(Context context, String query, int limit) {
        int i;
        ?? r12;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(query, "query");
        boolean z = false;
        List<String> list = SequencesKt.toList(SequencesKt.filter(SequencesKt.map(Regex.findAll$default(new Regex("[\\p{L}\\p{N}_]+"), fold(query), 0, 2, (Object) null), new Function1<MatchResult, String>() { // from class: com.dino.prueba.NoteStore$search$words$1
            public final String invoke(MatchResult it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.getValue();
            }
        }), new Function1<String, Boolean>() { // from class: com.dino.prueba.NoteStore$search$words$2
            public final Boolean invoke(String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return Boolean.valueOf(it.length() > 1);
            }
        }));
        if (list.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        String string = kotlin.text.StringsKt.trim(fold(query)).toString();
        ArrayList arrayList = new ArrayList();
        synchronized (lock) {
            int i2 = 0;
            for (JSONObject jSONObject : INSTANCE.read(context)) {
                NoteStore noteStore = INSTANCE;
                String strOptString = jSONObject.optString("titulo");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                String strFold = noteStore.fold(strOptString);
                NoteStore noteStore2 = INSTANCE;
                NoteStore noteStore3 = INSTANCE;
                String strOptString2 = jSONObject.optString("contenido");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                String strFold2 = noteStore2.fold(noteStore3.plain(strOptString2));
                NoteStore noteStore4 = INSTANCE;
                String strOptString3 = jSONObject.optString("carpeta");
                Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                String strFold3 = noteStore4.fold(strOptString3);
                double dMin = 0.0d;
                for (String str : list) {
                    String[] strArr = new String[1];
                    strArr[z ? 1 : 0] = str;
                    int size = (kotlin.text.StringsKt.split$default(strFold, strArr, false, 0, 6, (Object) null).size() - 1) * 6;
                    String[] strArr2 = new String[1];
                    strArr2[z ? 1 : 0] = str;
                    int size2 = size + ((kotlin.text.StringsKt.split$default(strFold3, strArr2, false, 0, 6, (Object) null).size() - 1) * 3);
                    String[] strArr3 = new String[1];
                    strArr3[z ? 1 : 0] = str;
                    dMin += (double) (size2 + Math.min(kotlin.text.StringsKt.split$default(strFold2, strArr3, false, 0, 6, (Object) null).size() - 1, 12));
                }
                if ((!kotlin.text.StringsKt.isBlank(string)) && list.size() > 1 && kotlin.text.StringsKt.contains$default(strFold2, string, z, 2, (Object) null)) {
                    dMin += (double) 10;
                }
                if ((!kotlin.text.StringsKt.isBlank(string)) && kotlin.text.StringsKt.contains$default(strFold, string, z, 2, (Object) null)) {
                    dMin += (double) 15;
                }
                List list2 = list;
                if ((list2 instanceof Collection) && list2.isEmpty()) {
                    i2 = i2;
                    i = z ? 1 : 0;
                    r12 = i;
                } else {
                    i = 0;
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        String str2 = (String) it.next();
                        i2 = i2;
                        it = it;
                        z = false;
                        if (kotlin.text.StringsKt.contains$default(strFold, str2, false, 2, (Object) null) || kotlin.text.StringsKt.contains$default(strFold2, str2, false, 2, (Object) null) || kotlin.text.StringsKt.contains$default(strFold3, str2, false, 2, (Object) null)) {
                            i++;
                            if (i < 0) {
                                CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                    i2 = i2;
                    r12 = z;
                }
                int i3 = i;
                if (i3 != 0) {
                    Double dValueOf = Double.valueOf(((i3 == true ? 1.0d : 0.0d) / ((double) list.size())) * dMin);
                    JSONObject jSONObject2 = new JSONObject(jSONObject.toString());
                    NoteStore noteStore5 = INSTANCE;
                    String strOptString4 = jSONObject.optString("contenido");
                    Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                    arrayList.add(TuplesKt.to(dValueOf, jSONObject2.put("extracto", snippet$default(noteStore5, strOptString4, list, 0, 4, null))));
                    z = r12 == true ? 1 : 0;
                } else {
                    z = r12 == true ? 1 : 0;
                }
            }
            Unit unit = Unit.INSTANCE;
        }
        List listTake = CollectionsKt.take(CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.dino.prueba.NoteStore$search$$inlined$sortedByDescending$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Pair it2 = (Pair) t2;
                Double d = (Double) it2.getFirst();
                Pair it3 = (Pair) t;
                return ComparisonsKt.compareValues(d, (Double) it3.getFirst());
            }
        }), limit);
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTake, 10));
        Iterator it2 = listTake.iterator();
        while (it2.hasNext()) {
            arrayList2.add((JSONObject) ((Pair) it2.next()).getSecond());
        }
        return arrayList2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:127:0x04a5 A[Catch: NoSuchElementException -> 0x0630, IllegalStateException -> 0x0632, IllegalArgumentException -> 0x0634, TryCatch #10 {IllegalArgumentException -> 0x0634, IllegalStateException -> 0x0632, NoSuchElementException -> 0x0630, blocks: (B:125:0x0498, B:127:0x04a5, B:130:0x04b3, B:162:0x062b, B:131:0x04bb, B:132:0x04bf, B:161:0x0625, B:134:0x04c4, B:137:0x04cd, B:139:0x04f7, B:141:0x052d, B:142:0x055c, B:145:0x0566, B:146:0x0588, B:148:0x058e, B:150:0x059c, B:153:0x05ac, B:155:0x05b4, B:156:0x05bc, B:157:0x05ef, B:160:0x05f9, B:118:0x03f6, B:120:0x0402, B:121:0x0408, B:123:0x0432, B:124:0x0451), top: B:189:0x006d }] */
    /* JADX WARN: Code duplicated, block: B:130:0x04b3 A[Catch: NoSuchElementException -> 0x0630, IllegalStateException -> 0x0632, IllegalArgumentException -> 0x0634, TryCatch #10 {IllegalArgumentException -> 0x0634, IllegalStateException -> 0x0632, NoSuchElementException -> 0x0630, blocks: (B:125:0x0498, B:127:0x04a5, B:130:0x04b3, B:162:0x062b, B:131:0x04bb, B:132:0x04bf, B:161:0x0625, B:134:0x04c4, B:137:0x04cd, B:139:0x04f7, B:141:0x052d, B:142:0x055c, B:145:0x0566, B:146:0x0588, B:148:0x058e, B:150:0x059c, B:153:0x05ac, B:155:0x05b4, B:156:0x05bc, B:157:0x05ef, B:160:0x05f9, B:118:0x03f6, B:120:0x0402, B:121:0x0408, B:123:0x0432, B:124:0x0451), top: B:189:0x006d }] */
    /* JADX WARN: Code duplicated, block: B:131:0x04bb A[Catch: NoSuchElementException -> 0x0630, IllegalStateException -> 0x0632, IllegalArgumentException -> 0x0634, TryCatch #10 {IllegalArgumentException -> 0x0634, IllegalStateException -> 0x0632, NoSuchElementException -> 0x0630, blocks: (B:125:0x0498, B:127:0x04a5, B:130:0x04b3, B:162:0x062b, B:131:0x04bb, B:132:0x04bf, B:161:0x0625, B:134:0x04c4, B:137:0x04cd, B:139:0x04f7, B:141:0x052d, B:142:0x055c, B:145:0x0566, B:146:0x0588, B:148:0x058e, B:150:0x059c, B:153:0x05ac, B:155:0x05b4, B:156:0x05bc, B:157:0x05ef, B:160:0x05f9, B:118:0x03f6, B:120:0x0402, B:121:0x0408, B:123:0x0432, B:124:0x0451), top: B:189:0x006d }] */
    /* JADX WARN: Code duplicated, block: B:133:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:134:0x04c4 A[Catch: NoSuchElementException -> 0x0630, IllegalStateException -> 0x0632, IllegalArgumentException -> 0x0634, TryCatch #10 {IllegalArgumentException -> 0x0634, IllegalStateException -> 0x0632, NoSuchElementException -> 0x0630, blocks: (B:125:0x0498, B:127:0x04a5, B:130:0x04b3, B:162:0x062b, B:131:0x04bb, B:132:0x04bf, B:161:0x0625, B:134:0x04c4, B:137:0x04cd, B:139:0x04f7, B:141:0x052d, B:142:0x055c, B:145:0x0566, B:146:0x0588, B:148:0x058e, B:150:0x059c, B:153:0x05ac, B:155:0x05b4, B:156:0x05bc, B:157:0x05ef, B:160:0x05f9, B:118:0x03f6, B:120:0x0402, B:121:0x0408, B:123:0x0432, B:124:0x0451), top: B:189:0x006d }] */
    /* JADX WARN: Code duplicated, block: B:136:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:137:0x04cd A[Catch: NoSuchElementException -> 0x0630, IllegalStateException -> 0x0632, IllegalArgumentException -> 0x0634, TryCatch #10 {IllegalArgumentException -> 0x0634, IllegalStateException -> 0x0632, NoSuchElementException -> 0x0630, blocks: (B:125:0x0498, B:127:0x04a5, B:130:0x04b3, B:162:0x062b, B:131:0x04bb, B:132:0x04bf, B:161:0x0625, B:134:0x04c4, B:137:0x04cd, B:139:0x04f7, B:141:0x052d, B:142:0x055c, B:145:0x0566, B:146:0x0588, B:148:0x058e, B:150:0x059c, B:153:0x05ac, B:155:0x05b4, B:156:0x05bc, B:157:0x05ef, B:160:0x05f9, B:118:0x03f6, B:120:0x0402, B:121:0x0408, B:123:0x0432, B:124:0x0451), top: B:189:0x006d }] */
    /* JADX WARN: Code duplicated, block: B:139:0x04f7 A[Catch: NoSuchElementException -> 0x0630, IllegalStateException -> 0x0632, IllegalArgumentException -> 0x0634, TryCatch #10 {IllegalArgumentException -> 0x0634, IllegalStateException -> 0x0632, NoSuchElementException -> 0x0630, blocks: (B:125:0x0498, B:127:0x04a5, B:130:0x04b3, B:162:0x062b, B:131:0x04bb, B:132:0x04bf, B:161:0x0625, B:134:0x04c4, B:137:0x04cd, B:139:0x04f7, B:141:0x052d, B:142:0x055c, B:145:0x0566, B:146:0x0588, B:148:0x058e, B:150:0x059c, B:153:0x05ac, B:155:0x05b4, B:156:0x05bc, B:157:0x05ef, B:160:0x05f9, B:118:0x03f6, B:120:0x0402, B:121:0x0408, B:123:0x0432, B:124:0x0451), top: B:189:0x006d }] */
    /* JADX WARN: Code duplicated, block: B:142:0x055c A[Catch: NoSuchElementException -> 0x0630, IllegalStateException -> 0x0632, IllegalArgumentException -> 0x0634, TryCatch #10 {IllegalArgumentException -> 0x0634, IllegalStateException -> 0x0632, NoSuchElementException -> 0x0630, blocks: (B:125:0x0498, B:127:0x04a5, B:130:0x04b3, B:162:0x062b, B:131:0x04bb, B:132:0x04bf, B:161:0x0625, B:134:0x04c4, B:137:0x04cd, B:139:0x04f7, B:141:0x052d, B:142:0x055c, B:145:0x0566, B:146:0x0588, B:148:0x058e, B:150:0x059c, B:153:0x05ac, B:155:0x05b4, B:156:0x05bc, B:157:0x05ef, B:160:0x05f9, B:118:0x03f6, B:120:0x0402, B:121:0x0408, B:123:0x0432, B:124:0x0451), top: B:189:0x006d }] */
    /* JADX WARN: Code duplicated, block: B:144:0x0564  */
    /* JADX WARN: Code duplicated, block: B:145:0x0566 A[Catch: NoSuchElementException -> 0x0630, IllegalStateException -> 0x0632, IllegalArgumentException -> 0x0634, TryCatch #10 {IllegalArgumentException -> 0x0634, IllegalStateException -> 0x0632, NoSuchElementException -> 0x0630, blocks: (B:125:0x0498, B:127:0x04a5, B:130:0x04b3, B:162:0x062b, B:131:0x04bb, B:132:0x04bf, B:161:0x0625, B:134:0x04c4, B:137:0x04cd, B:139:0x04f7, B:141:0x052d, B:142:0x055c, B:145:0x0566, B:146:0x0588, B:148:0x058e, B:150:0x059c, B:153:0x05ac, B:155:0x05b4, B:156:0x05bc, B:157:0x05ef, B:160:0x05f9, B:118:0x03f6, B:120:0x0402, B:121:0x0408, B:123:0x0432, B:124:0x0451), top: B:189:0x006d }] */
    /* JADX WARN: Code duplicated, block: B:148:0x058e A[Catch: NoSuchElementException -> 0x0630, IllegalStateException -> 0x0632, IllegalArgumentException -> 0x0634, TryCatch #10 {IllegalArgumentException -> 0x0634, IllegalStateException -> 0x0632, NoSuchElementException -> 0x0630, blocks: (B:125:0x0498, B:127:0x04a5, B:130:0x04b3, B:162:0x062b, B:131:0x04bb, B:132:0x04bf, B:161:0x0625, B:134:0x04c4, B:137:0x04cd, B:139:0x04f7, B:141:0x052d, B:142:0x055c, B:145:0x0566, B:146:0x0588, B:148:0x058e, B:150:0x059c, B:153:0x05ac, B:155:0x05b4, B:156:0x05bc, B:157:0x05ef, B:160:0x05f9, B:118:0x03f6, B:120:0x0402, B:121:0x0408, B:123:0x0432, B:124:0x0451), top: B:189:0x006d }] */
    /* JADX WARN: Code duplicated, block: B:150:0x059c A[Catch: NoSuchElementException -> 0x0630, IllegalStateException -> 0x0632, IllegalArgumentException -> 0x0634, TryCatch #10 {IllegalArgumentException -> 0x0634, IllegalStateException -> 0x0632, NoSuchElementException -> 0x0630, blocks: (B:125:0x0498, B:127:0x04a5, B:130:0x04b3, B:162:0x062b, B:131:0x04bb, B:132:0x04bf, B:161:0x0625, B:134:0x04c4, B:137:0x04cd, B:139:0x04f7, B:141:0x052d, B:142:0x055c, B:145:0x0566, B:146:0x0588, B:148:0x058e, B:150:0x059c, B:153:0x05ac, B:155:0x05b4, B:156:0x05bc, B:157:0x05ef, B:160:0x05f9, B:118:0x03f6, B:120:0x0402, B:121:0x0408, B:123:0x0432, B:124:0x0451), top: B:189:0x006d }] */
    /* JADX WARN: Code duplicated, block: B:151:0x05a6  */
    /* JADX WARN: Code duplicated, block: B:155:0x05b4 A[Catch: NoSuchElementException -> 0x0630, IllegalStateException -> 0x0632, IllegalArgumentException -> 0x0634, TryCatch #10 {IllegalArgumentException -> 0x0634, IllegalStateException -> 0x0632, NoSuchElementException -> 0x0630, blocks: (B:125:0x0498, B:127:0x04a5, B:130:0x04b3, B:162:0x062b, B:131:0x04bb, B:132:0x04bf, B:161:0x0625, B:134:0x04c4, B:137:0x04cd, B:139:0x04f7, B:141:0x052d, B:142:0x055c, B:145:0x0566, B:146:0x0588, B:148:0x058e, B:150:0x059c, B:153:0x05ac, B:155:0x05b4, B:156:0x05bc, B:157:0x05ef, B:160:0x05f9, B:118:0x03f6, B:120:0x0402, B:121:0x0408, B:123:0x0432, B:124:0x0451), top: B:189:0x006d }] */
    /* JADX WARN: Code duplicated, block: B:156:0x05bc A[Catch: NoSuchElementException -> 0x0630, IllegalStateException -> 0x0632, IllegalArgumentException -> 0x0634, TryCatch #10 {IllegalArgumentException -> 0x0634, IllegalStateException -> 0x0632, NoSuchElementException -> 0x0630, blocks: (B:125:0x0498, B:127:0x04a5, B:130:0x04b3, B:162:0x062b, B:131:0x04bb, B:132:0x04bf, B:161:0x0625, B:134:0x04c4, B:137:0x04cd, B:139:0x04f7, B:141:0x052d, B:142:0x055c, B:145:0x0566, B:146:0x0588, B:148:0x058e, B:150:0x059c, B:153:0x05ac, B:155:0x05b4, B:156:0x05bc, B:157:0x05ef, B:160:0x05f9, B:118:0x03f6, B:120:0x0402, B:121:0x0408, B:123:0x0432, B:124:0x0451), top: B:189:0x006d }] */
    /* JADX WARN: Code duplicated, block: B:157:0x05ef A[Catch: NoSuchElementException -> 0x0630, IllegalStateException -> 0x0632, IllegalArgumentException -> 0x0634, TryCatch #10 {IllegalArgumentException -> 0x0634, IllegalStateException -> 0x0632, NoSuchElementException -> 0x0630, blocks: (B:125:0x0498, B:127:0x04a5, B:130:0x04b3, B:162:0x062b, B:131:0x04bb, B:132:0x04bf, B:161:0x0625, B:134:0x04c4, B:137:0x04cd, B:139:0x04f7, B:141:0x052d, B:142:0x055c, B:145:0x0566, B:146:0x0588, B:148:0x058e, B:150:0x059c, B:153:0x05ac, B:155:0x05b4, B:156:0x05bc, B:157:0x05ef, B:160:0x05f9, B:118:0x03f6, B:120:0x0402, B:121:0x0408, B:123:0x0432, B:124:0x0451), top: B:189:0x006d }] */
    /* JADX WARN: Code duplicated, block: B:159:0x05f7  */
    /* JADX WARN: Code duplicated, block: B:160:0x05f9 A[Catch: NoSuchElementException -> 0x0630, IllegalStateException -> 0x0632, IllegalArgumentException -> 0x0634, TryCatch #10 {IllegalArgumentException -> 0x0634, IllegalStateException -> 0x0632, NoSuchElementException -> 0x0630, blocks: (B:125:0x0498, B:127:0x04a5, B:130:0x04b3, B:162:0x062b, B:131:0x04bb, B:132:0x04bf, B:161:0x0625, B:134:0x04c4, B:137:0x04cd, B:139:0x04f7, B:141:0x052d, B:142:0x055c, B:145:0x0566, B:146:0x0588, B:148:0x058e, B:150:0x059c, B:153:0x05ac, B:155:0x05b4, B:156:0x05bc, B:157:0x05ef, B:160:0x05f9, B:118:0x03f6, B:120:0x0402, B:121:0x0408, B:123:0x0432, B:124:0x0451), top: B:189:0x006d }] */
    /* JADX WARN: Code duplicated, block: B:179:0x064c  */
    /* JADX WARN: Code duplicated, block: B:186:0x065f  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final JSONObject tool(Context context, JSONObject args) throws JSONException {
        IllegalStateException caught;
        String message;
        IllegalArgumentException caught2;
        String message2;
        JSONObject data;
        JSONObject jSONObject;
        int i;
        int i2;
        JSONArray changes;
        int limit;
        JSONObject jSONObjectFind;
        JSONObject target;
        JSONObject data2;
        Iterable $this$forEach$iv;
        String key;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(args, "args");
        String strOptString = args.optString("accion");
        if (kotlin.text.StringsKt.isBlank(strOptString)) {
            strOptString = "listar";
        }
        Intrinsics.checkNotNullExpressionValue(strOptString, "ifBlank(...)");
        String action = kotlin.text.StringsKt.trim(strOptString).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(action, "toLowerCase(...)");
        try {
            String str = "id";
            String str2 = "buscar";
            try {
                try {
                    try {
                        switch (action.hashCode()) {
                            case -1377734316:
                                str2 = str2;
                                if (!action.equals(str2)) {
                                    jSONObject = args;
                                    str = "id";
                                    i = 0;
                                    String strOptString2 = jSONObject.optString(str);
                                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                                    jSONObjectFind = find(context, strOptString2);
                                    if (jSONObjectFind == null) {
                                        String strOptString3 = jSONObject.optString(str2);
                                        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                                        jSONObjectFind = find(context, strOptString3);
                                    }
                                    target = jSONObjectFind;
                                    if (target == null) {
                                        switch (action.hashCode()) {
                                            case -1383290818:
                                                if (action.equals("borrar")) {
                                                    String strOptString4 = target.optString(str);
                                                    Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                                                    delete(context, strOptString4);
                                                    data = ok$default(this, "Borré la nota " + target.optString("titulo") + ".", null, 2, null);
                                                } else {
                                                    data = fail("Acción desconocida. Usa mostrar, cerrar, listar, carpetas, buscar, leer, crear, editar, ordenar o borrar.");
                                                }
                                                break;
                                            case -1307828293:
                                                if (action.equals("editar")) {
                                                    data2 = new JSONObject();
                                                    String[] strArr = new String[5];
                                                    strArr[i] = "titulo";
                                                    strArr[1] = "contenido";
                                                    strArr[2] = "carpeta";
                                                    strArr[3] = "fecha";
                                                    strArr[4] = "agregar";
                                                    $this$forEach$iv = CollectionsKt.listOf(strArr);
                                                    for (Object element$iv : $this$forEach$iv) {
                                                        key = (String) element$iv;
                                                        if (jSONObject.has(key)) {
                                                            data2.put(key, jSONObject.opt(key));
                                                        }
                                                        $this$forEach$iv = $this$forEach$iv;
                                                    }
                                                    if (data2.length() == 0) {
                                                        data = fail("No dijiste qué cambiar.");
                                                    } else {
                                                        String strOptString5 = target.optString(str);
                                                        Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
                                                        JSONObject note = update(context, strOptString5, data2);
                                                        String str3 = "Actualicé " + line(note) + ".";
                                                        String strOptString6 = note.optString(str);
                                                        Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
                                                        data = ok(str3, strOptString6);
                                                    }
                                                } else {
                                                    data = fail("Acción desconocida. Usa mostrar, cerrar, listar, carpetas, buscar, leer, crear, editar, ordenar o borrar.");
                                                }
                                                break;
                                            case 3317734:
                                                if (action.equals("leer")) {
                                                    String strOptString7 = target.optString("contenido");
                                                    Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
                                                    String content = plain(strOptString7);
                                                    int start = RangesKt.coerceAtLeast(jSONObject.optInt("desde", i), i);
                                                    String piece = kotlin.text.StringsKt.take(kotlin.text.StringsKt.drop(content, start), 20000);
                                                    String more = piece.length() + start < content.length() ? "\n[Siguen " + ((content.length() - start) - piece.length()) + " caracteres; llama leer con desde=" + (piece.length() + start) + ".]" : "";
                                                    String str4 = line(target) + "\n\n" + piece + more;
                                                    String strOptString8 = target.optString(str);
                                                    Intrinsics.checkNotNullExpressionValue(strOptString8, "optString(...)");
                                                    data = ok(str4, strOptString8);
                                                } else {
                                                    data = fail("Acción desconocida. Usa mostrar, cerrar, listar, carpetas, buscar, leer, crear, editar, ordenar o borrar.");
                                                }
                                                break;
                                            default:
                                                data = fail("Acción desconocida. Usa mostrar, cerrar, listar, carpetas, buscar, leer, crear, editar, ordenar o borrar.");
                                                break;
                                        }
                                    } else {
                                        data = fail("No encontré una sola nota con eso. Llama buscar o listar y usa el id.");
                                        break;
                                    }
                                } else {
                                    String strOptString9 = args.optString("consulta");
                                    if (kotlin.text.StringsKt.isBlank(strOptString9)) {
                                        strOptString9 = args.optString(str2);
                                    }
                                    Intrinsics.checkNotNullExpressionValue(strOptString9, "ifBlank(...)");
                                    String query = kotlin.text.StringsKt.trim(strOptString9).toString();
                                    List hits = search$default(this, context, query, 0, 4, null);
                                    if (hits.isEmpty()) {
                                        data = ok$default(this, "No encontré notas sobre «" + query + "». Prueba con otras palabras o llama listar.", null, 2, null);
                                    } else {
                                        String str5 = CollectionsKt.joinToString$default(hits, "\n\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1<JSONObject, CharSequence>() { // from class: com.dino.prueba.NoteStore.tool.3
                                            public final CharSequence invoke(JSONObject it) {
                                                Intrinsics.checkNotNullParameter(it, "it");
                                                return NoteStore.INSTANCE.line(it) + "\n" + it.optString("extracto");
                                            }
                                        }, 30, (Object) null) + "\n\nSi necesitas el texto completo, llama leer con el id.";
                                        String strOptString10 = ((JSONObject) hits.get(0)).optString("id");
                                        Intrinsics.checkNotNullExpressionValue(strOptString10, "optString(...)");
                                        data = ok(str5, strOptString10);
                                    }
                                    break;
                                }
                                break;
                            case -1363896877:
                                if (!action.equals("cerrar")) {
                                    jSONObject = args;
                                    i = 0;
                                    String strOptString11 = jSONObject.optString(str);
                                    Intrinsics.checkNotNullExpressionValue(strOptString11, "optString(...)");
                                    jSONObjectFind = find(context, strOptString11);
                                    if (jSONObjectFind == null) {
                                        String strOptString12 = jSONObject.optString(str2);
                                        Intrinsics.checkNotNullExpressionValue(strOptString12, "optString(...)");
                                        jSONObjectFind = find(context, strOptString12);
                                    }
                                    target = jSONObjectFind;
                                    if (target == null) {
                                        switch (action.hashCode()) {
                                            case -1383290818:
                                                if (action.equals("borrar")) {
                                                    data = fail("Acción desconocida. Usa mostrar, cerrar, listar, carpetas, buscar, leer, crear, editar, ordenar o borrar.");
                                                } else {
                                                    String strOptString13 = target.optString(str);
                                                    Intrinsics.checkNotNullExpressionValue(strOptString13, "optString(...)");
                                                    delete(context, strOptString13);
                                                    data = ok$default(this, "Borré la nota " + target.optString("titulo") + ".", null, 2, null);
                                                }
                                                break;
                                            case -1307828293:
                                                if (action.equals("editar")) {
                                                    data = fail("Acción desconocida. Usa mostrar, cerrar, listar, carpetas, buscar, leer, crear, editar, ordenar o borrar.");
                                                } else {
                                                    data2 = new JSONObject();
                                                    String[] strArr2 = new String[5];
                                                    strArr2[i] = "titulo";
                                                    strArr2[1] = "contenido";
                                                    strArr2[2] = "carpeta";
                                                    strArr2[3] = "fecha";
                                                    strArr2[4] = "agregar";
                                                    $this$forEach$iv = CollectionsKt.listOf(strArr2);
                                                    while (r6.hasNext()) {
                                                        key = (String) element$iv;
                                                        if (jSONObject.has(key)) {
                                                            data2.put(key, jSONObject.opt(key));
                                                        }
                                                        $this$forEach$iv = $this$forEach$iv;
                                                    }
                                                    if (data2.length() == 0) {
                                                        data = fail("No dijiste qué cambiar.");
                                                    } else {
                                                        String strOptString14 = target.optString(str);
                                                        Intrinsics.checkNotNullExpressionValue(strOptString14, "optString(...)");
                                                        JSONObject note2 = update(context, strOptString14, data2);
                                                        String str6 = "Actualicé " + line(note2) + ".";
                                                        String strOptString15 = note2.optString(str);
                                                        Intrinsics.checkNotNullExpressionValue(strOptString15, "optString(...)");
                                                        data = ok(str6, strOptString15);
                                                    }
                                                }
                                                break;
                                            case 3317734:
                                                if (action.equals("leer")) {
                                                    data = fail("Acción desconocida. Usa mostrar, cerrar, listar, carpetas, buscar, leer, crear, editar, ordenar o borrar.");
                                                } else {
                                                    String strOptString16 = target.optString("contenido");
                                                    Intrinsics.checkNotNullExpressionValue(strOptString16, "optString(...)");
                                                    String content2 = plain(strOptString16);
                                                    int start2 = RangesKt.coerceAtLeast(jSONObject.optInt("desde", i), i);
                                                    String piece2 = kotlin.text.StringsKt.take(kotlin.text.StringsKt.drop(content2, start2), 20000);
                                                    String more2 = piece2.length() + start2 < content2.length() ? "\n[Siguen " + ((content2.length() - start2) - piece2.length()) + " caracteres; llama leer con desde=" + (piece2.length() + start2) + ".]" : "";
                                                    String str7 = line(target) + "\n\n" + piece2 + more2;
                                                    String strOptString17 = target.optString(str);
                                                    Intrinsics.checkNotNullExpressionValue(strOptString17, "optString(...)");
                                                    data = ok(str7, strOptString17);
                                                }
                                                break;
                                            default:
                                                data = fail("Acción desconocida. Usa mostrar, cerrar, listar, carpetas, buscar, leer, crear, editar, ordenar o borrar.");
                                                break;
                                        }
                                    } else {
                                        data = fail("No encontré una sola nota con eso. Llama buscar o listar y usa el id.");
                                        break;
                                    }
                                } else {
                                    data = ok$default(this, "Cerré el panel de notas.", null, 2, null);
                                    break;
                                }
                                break;
                            case -1207113477:
                                i2 = 0;
                                if (!action.equals("ordenar")) {
                                    jSONObject = args;
                                    i = i2;
                                    String strOptString18 = jSONObject.optString(str);
                                    Intrinsics.checkNotNullExpressionValue(strOptString18, "optString(...)");
                                    jSONObjectFind = find(context, strOptString18);
                                    if (jSONObjectFind == null) {
                                        String strOptString19 = jSONObject.optString(str2);
                                        Intrinsics.checkNotNullExpressionValue(strOptString19, "optString(...)");
                                        jSONObjectFind = find(context, strOptString19);
                                    }
                                    target = jSONObjectFind;
                                    if (target == null) {
                                        switch (action.hashCode()) {
                                            case -1383290818:
                                                if (action.equals("borrar")) {
                                                    data = fail("Acción desconocida. Usa mostrar, cerrar, listar, carpetas, buscar, leer, crear, editar, ordenar o borrar.");
                                                } else {
                                                    String strOptString110 = target.optString(str);
                                                    Intrinsics.checkNotNullExpressionValue(strOptString110, "optString(...)");
                                                    delete(context, strOptString110);
                                                    data = ok$default(this, "Borré la nota " + target.optString("titulo") + ".", null, 2, null);
                                                }
                                                break;
                                            case -1307828293:
                                                if (action.equals("editar")) {
                                                    data = fail("Acción desconocida. Usa mostrar, cerrar, listar, carpetas, buscar, leer, crear, editar, ordenar o borrar.");
                                                } else {
                                                    data2 = new JSONObject();
                                                    String[] strArr3 = new String[5];
                                                    strArr3[i] = "titulo";
                                                    strArr3[1] = "contenido";
                                                    strArr3[2] = "carpeta";
                                                    strArr3[3] = "fecha";
                                                    strArr3[4] = "agregar";
                                                    $this$forEach$iv = CollectionsKt.listOf(strArr3);
                                                    while (r6.hasNext()) {
                                                        key = (String) element$iv;
                                                        if (jSONObject.has(key)) {
                                                            data2.put(key, jSONObject.opt(key));
                                                        }
                                                        $this$forEach$iv = $this$forEach$iv;
                                                    }
                                                    if (data2.length() == 0) {
                                                        data = fail("No dijiste qué cambiar.");
                                                    } else {
                                                        String strOptString111 = target.optString(str);
                                                        Intrinsics.checkNotNullExpressionValue(strOptString111, "optString(...)");
                                                        JSONObject note3 = update(context, strOptString111, data2);
                                                        String str8 = "Actualicé " + line(note3) + ".";
                                                        String strOptString112 = note3.optString(str);
                                                        Intrinsics.checkNotNullExpressionValue(strOptString112, "optString(...)");
                                                        data = ok(str8, strOptString112);
                                                    }
                                                }
                                                break;
                                            case 3317734:
                                                if (action.equals("leer")) {
                                                    data = fail("Acción desconocida. Usa mostrar, cerrar, listar, carpetas, buscar, leer, crear, editar, ordenar o borrar.");
                                                } else {
                                                    String strOptString113 = target.optString("contenido");
                                                    Intrinsics.checkNotNullExpressionValue(strOptString113, "optString(...)");
                                                    String content3 = plain(strOptString113);
                                                    int start3 = RangesKt.coerceAtLeast(jSONObject.optInt("desde", i), i);
                                                    String piece3 = kotlin.text.StringsKt.take(kotlin.text.StringsKt.drop(content3, start3), 20000);
                                                    String more3 = piece3.length() + start3 < content3.length() ? "\n[Siguen " + ((content3.length() - start3) - piece3.length()) + " caracteres; llama leer con desde=" + (piece3.length() + start3) + ".]" : "";
                                                    String str9 = line(target) + "\n\n" + piece3 + more3;
                                                    String strOptString114 = target.optString(str);
                                                    Intrinsics.checkNotNullExpressionValue(strOptString114, "optString(...)");
                                                    data = ok(str9, strOptString114);
                                                }
                                                break;
                                            default:
                                                data = fail("Acción desconocida. Usa mostrar, cerrar, listar, carpetas, buscar, leer, crear, editar, ordenar o borrar.");
                                                break;
                                        }
                                    } else {
                                        data = fail("No encontré una sola nota con eso. Llama buscar o listar y usa el id.");
                                        break;
                                    }
                                } else {
                                    JSONArray changes2 = args.optJSONArray("cambios");
                                    if (changes2 == null) {
                                        changes2 = new JSONArray();
                                    }
                                    List done = new ArrayList();
                                    List missing = new ArrayList();
                                    int limit2 = Math.min(changes2.length(), 300);
                                    int index = 0;
                                    while (index < limit2) {
                                        JSONObject change = changes2.optJSONObject(index);
                                        if (change == null) {
                                            changes = changes2;
                                            limit = limit2;
                                        } else {
                                            changes = changes2;
                                            String strOptString20 = change.optString("id");
                                            Intrinsics.checkNotNullExpressionValue(strOptString20, "optString(...)");
                                            JSONObject target2 = find(context, strOptString20);
                                            if (target2 == null) {
                                                limit = limit2;
                                                String strOptString21 = change.optString("id");
                                                Intrinsics.checkNotNullExpressionValue(strOptString21, "optString(...)");
                                                missing.add(strOptString21);
                                            } else {
                                                limit = limit2;
                                                JSONObject patch = new JSONObject();
                                                if (change.has("carpeta")) {
                                                    patch.put("carpeta", change.optString("carpeta"));
                                                }
                                                if (change.has("titulo")) {
                                                    patch.put("titulo", change.optString("titulo"));
                                                }
                                                if (patch.length() > 0) {
                                                    String strOptString22 = target2.optString("id");
                                                    Intrinsics.checkNotNullExpressionValue(strOptString22, "optString(...)");
                                                    update(context, strOptString22, patch);
                                                    String strOptString23 = target2.optString("id");
                                                    Intrinsics.checkNotNullExpressionValue(strOptString23, "optString(...)");
                                                    done.add(strOptString23);
                                                }
                                            }
                                        }
                                        index++;
                                        changes2 = changes;
                                        limit2 = limit;
                                    }
                                    String text = "Organicé " + done.size() + " notas.";
                                    if (!missing.isEmpty()) {
                                        text = text + " No encontré: " + CollectionsKt.joinToString$default(CollectionsKt.take(missing, 10), ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + ".";
                                    }
                                    data = ok$default(this, text, null, 2, null);
                                    break;
                                }
                                break;
                            case -1102508721:
                                i2 = 0;
                                if (!action.equals("listar")) {
                                    jSONObject = args;
                                    i = i2;
                                    String strOptString115 = jSONObject.optString(str);
                                    Intrinsics.checkNotNullExpressionValue(strOptString115, "optString(...)");
                                    jSONObjectFind = find(context, strOptString115);
                                    if (jSONObjectFind == null) {
                                        String strOptString116 = jSONObject.optString(str2);
                                        Intrinsics.checkNotNullExpressionValue(strOptString116, "optString(...)");
                                        jSONObjectFind = find(context, strOptString116);
                                    }
                                    target = jSONObjectFind;
                                    if (target == null) {
                                        switch (action.hashCode()) {
                                            case -1383290818:
                                                if (action.equals("borrar")) {
                                                    data = fail("Acción desconocida. Usa mostrar, cerrar, listar, carpetas, buscar, leer, crear, editar, ordenar o borrar.");
                                                } else {
                                                    String strOptString117 = target.optString(str);
                                                    Intrinsics.checkNotNullExpressionValue(strOptString117, "optString(...)");
                                                    delete(context, strOptString117);
                                                    data = ok$default(this, "Borré la nota " + target.optString("titulo") + ".", null, 2, null);
                                                }
                                                break;
                                            case -1307828293:
                                                if (action.equals("editar")) {
                                                    data = fail("Acción desconocida. Usa mostrar, cerrar, listar, carpetas, buscar, leer, crear, editar, ordenar o borrar.");
                                                } else {
                                                    data2 = new JSONObject();
                                                    String[] strArr4 = new String[5];
                                                    strArr4[i] = "titulo";
                                                    strArr4[1] = "contenido";
                                                    strArr4[2] = "carpeta";
                                                    strArr4[3] = "fecha";
                                                    strArr4[4] = "agregar";
                                                    $this$forEach$iv = CollectionsKt.listOf(strArr4);
                                                    while (r6.hasNext()) {
                                                        key = (String) element$iv;
                                                        if (jSONObject.has(key)) {
                                                            data2.put(key, jSONObject.opt(key));
                                                        }
                                                        $this$forEach$iv = $this$forEach$iv;
                                                    }
                                                    if (data2.length() == 0) {
                                                        data = fail("No dijiste qué cambiar.");
                                                    } else {
                                                        String strOptString118 = target.optString(str);
                                                        Intrinsics.checkNotNullExpressionValue(strOptString118, "optString(...)");
                                                        JSONObject note4 = update(context, strOptString118, data2);
                                                        String str10 = "Actualicé " + line(note4) + ".";
                                                        String strOptString119 = note4.optString(str);
                                                        Intrinsics.checkNotNullExpressionValue(strOptString119, "optString(...)");
                                                        data = ok(str10, strOptString119);
                                                    }
                                                }
                                                break;
                                            case 3317734:
                                                if (action.equals("leer")) {
                                                    data = fail("Acción desconocida. Usa mostrar, cerrar, listar, carpetas, buscar, leer, crear, editar, ordenar o borrar.");
                                                } else {
                                                    String strOptString1110 = target.optString("contenido");
                                                    Intrinsics.checkNotNullExpressionValue(strOptString1110, "optString(...)");
                                                    String content4 = plain(strOptString1110);
                                                    int start4 = RangesKt.coerceAtLeast(jSONObject.optInt("desde", i), i);
                                                    String piece4 = kotlin.text.StringsKt.take(kotlin.text.StringsKt.drop(content4, start4), 20000);
                                                    String more4 = piece4.length() + start4 < content4.length() ? "\n[Siguen " + ((content4.length() - start4) - piece4.length()) + " caracteres; llama leer con desde=" + (piece4.length() + start4) + ".]" : "";
                                                    String str11 = line(target) + "\n\n" + piece4 + more4;
                                                    String strOptString1111 = target.optString(str);
                                                    Intrinsics.checkNotNullExpressionValue(strOptString1111, "optString(...)");
                                                    data = ok(str11, strOptString1111);
                                                }
                                                break;
                                            default:
                                                data = fail("Acción desconocida. Usa mostrar, cerrar, listar, carpetas, buscar, leer, crear, editar, ordenar o borrar.");
                                                break;
                                        }
                                    } else {
                                        data = fail("No encontré una sola nota con eso. Llama buscar o listar y usa el id.");
                                        break;
                                    }
                                } else {
                                    String folder = args.optString("carpeta");
                                    Intrinsics.checkNotNull(folder);
                                    List<JSONObject> list = list(context, kotlin.text.StringsKt.isBlank(folder) ^ true ? folder : null, Intrinsics.areEqual(args.optString("orden"), "fecha") ? "fecha" : "nombre");
                                    if (list.isEmpty()) {
                                        Intrinsics.checkNotNull(folder);
                                        data = ok$default(this, "No hay notas" + (kotlin.text.StringsKt.isBlank(folder) ^ true ? " en esa carpeta." : " todavía."), null, 2, null);
                                    } else {
                                        List shown = CollectionsKt.take(list, 120);
                                        String more5 = list.size() > shown.size() ? "\n… y " + (list.size() - shown.size()) + " más." : "";
                                        data = ok$default(this, list.size() + " notas:\n" + CollectionsKt.joinToString$default(shown, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1<JSONObject, CharSequence>() { // from class: com.dino.prueba.NoteStore.tool.1
                                            public final CharSequence invoke(JSONObject it) {
                                                Intrinsics.checkNotNullParameter(it, "it");
                                                return NoteStore.INSTANCE.line(it);
                                            }
                                        }, 30, (Object) null) + more5, null, 2, null);
                                    }
                                    break;
                                }
                                break;
                            case 3356221:
                                i2 = 0;
                                if (!action.equals("carpetas")) {
                                    jSONObject = args;
                                    i = i2;
                                    String strOptString1112 = jSONObject.optString(str);
                                    Intrinsics.checkNotNullExpressionValue(strOptString1112, "optString(...)");
                                    jSONObjectFind = find(context, strOptString1112);
                                    if (jSONObjectFind == null) {
                                        String strOptString1113 = jSONObject.optString(str2);
                                        Intrinsics.checkNotNullExpressionValue(strOptString1113, "optString(...)");
                                        jSONObjectFind = find(context, strOptString1113);
                                    }
                                    target = jSONObjectFind;
                                    if (target == null) {
                                        switch (action.hashCode()) {
                                            case -1383290818:
                                                if (action.equals("borrar")) {
                                                    data = fail("Acción desconocida. Usa mostrar, cerrar, listar, carpetas, buscar, leer, crear, editar, ordenar o borrar.");
                                                } else {
                                                    String strOptString1114 = target.optString(str);
                                                    Intrinsics.checkNotNullExpressionValue(strOptString1114, "optString(...)");
                                                    delete(context, strOptString1114);
                                                    data = ok$default(this, "Borré la nota " + target.optString("titulo") + ".", null, 2, null);
                                                }
                                                break;
                                            case -1307828293:
                                                if (action.equals("editar")) {
                                                    data = fail("Acción desconocida. Usa mostrar, cerrar, listar, carpetas, buscar, leer, crear, editar, ordenar o borrar.");
                                                } else {
                                                    data2 = new JSONObject();
                                                    String[] strArr5 = new String[5];
                                                    strArr5[i] = "titulo";
                                                    strArr5[1] = "contenido";
                                                    strArr5[2] = "carpeta";
                                                    strArr5[3] = "fecha";
                                                    strArr5[4] = "agregar";
                                                    $this$forEach$iv = CollectionsKt.listOf(strArr5);
                                                    while (r6.hasNext()) {
                                                        key = (String) element$iv;
                                                        if (jSONObject.has(key)) {
                                                            data2.put(key, jSONObject.opt(key));
                                                        }
                                                        $this$forEach$iv = $this$forEach$iv;
                                                    }
                                                    if (data2.length() == 0) {
                                                        data = fail("No dijiste qué cambiar.");
                                                    } else {
                                                        String strOptString1115 = target.optString(str);
                                                        Intrinsics.checkNotNullExpressionValue(strOptString1115, "optString(...)");
                                                        JSONObject note5 = update(context, strOptString1115, data2);
                                                        String str12 = "Actualicé " + line(note5) + ".";
                                                        String strOptString1116 = note5.optString(str);
                                                        Intrinsics.checkNotNullExpressionValue(strOptString1116, "optString(...)");
                                                        data = ok(str12, strOptString1116);
                                                    }
                                                }
                                                break;
                                            case 3317734:
                                                if (action.equals("leer")) {
                                                    data = fail("Acción desconocida. Usa mostrar, cerrar, listar, carpetas, buscar, leer, crear, editar, ordenar o borrar.");
                                                } else {
                                                    String strOptString1117 = target.optString("contenido");
                                                    Intrinsics.checkNotNullExpressionValue(strOptString1117, "optString(...)");
                                                    String content5 = plain(strOptString1117);
                                                    int start5 = RangesKt.coerceAtLeast(jSONObject.optInt("desde", i), i);
                                                    String piece5 = kotlin.text.StringsKt.take(kotlin.text.StringsKt.drop(content5, start5), 20000);
                                                    String more6 = piece5.length() + start5 < content5.length() ? "\n[Siguen " + ((content5.length() - start5) - piece5.length()) + " caracteres; llama leer con desde=" + (piece5.length() + start5) + ".]" : "";
                                                    String str13 = line(target) + "\n\n" + piece5 + more6;
                                                    String strOptString1118 = target.optString(str);
                                                    Intrinsics.checkNotNullExpressionValue(strOptString1118, "optString(...)");
                                                    data = ok(str13, strOptString1118);
                                                }
                                                break;
                                            default:
                                                data = fail("Acción desconocida. Usa mostrar, cerrar, listar, carpetas, buscar, leer, crear, editar, ordenar o borrar.");
                                                break;
                                        }
                                    } else {
                                        data = fail("No encontré una sola nota con eso. Llama buscar o listar y usa el id.");
                                        break;
                                    }
                                } else {
                                    List<Pair<String, Integer>> listFolders = folders(context);
                                    data = listFolders.isEmpty() ? ok$default(this, "No hay notas todavía.", null, 2, null) : ok$default(this, CollectionsKt.joinToString$default(listFolders, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1<Pair<? extends String, ? extends Integer>, CharSequence>() { // from class: com.dino.prueba.NoteStore.tool.2
                                        public final CharSequence invoke(Pair<String, Integer> pair) {
                                            Intrinsics.checkNotNullParameter(pair, "it");
                                            CharSequence charSequence = (CharSequence) pair.getFirst();
                                            if (kotlin.text.StringsKt.isBlank(charSequence)) {
                                                charSequence = "(sin carpeta)";
                                            }
                                            return ((Object) charSequence) + ": " + pair.getSecond();
                                        }
                                    }, 30, (Object) null), null, 2, null);
                                    break;
                                }
                                break;
                            case 94924935:
                                if (!action.equals("crear")) {
                                    jSONObject = args;
                                    i = 0;
                                    String strOptString1119 = jSONObject.optString(str);
                                    Intrinsics.checkNotNullExpressionValue(strOptString1119, "optString(...)");
                                    jSONObjectFind = find(context, strOptString1119);
                                    if (jSONObjectFind == null) {
                                        String strOptString11110 = jSONObject.optString(str2);
                                        Intrinsics.checkNotNullExpressionValue(strOptString11110, "optString(...)");
                                        jSONObjectFind = find(context, strOptString11110);
                                    }
                                    target = jSONObjectFind;
                                    if (target == null) {
                                        switch (action.hashCode()) {
                                            case -1383290818:
                                                if (action.equals("borrar")) {
                                                    data = fail("Acción desconocida. Usa mostrar, cerrar, listar, carpetas, buscar, leer, crear, editar, ordenar o borrar.");
                                                } else {
                                                    String strOptString11111 = target.optString(str);
                                                    Intrinsics.checkNotNullExpressionValue(strOptString11111, "optString(...)");
                                                    delete(context, strOptString11111);
                                                    data = ok$default(this, "Borré la nota " + target.optString("titulo") + ".", null, 2, null);
                                                }
                                                break;
                                            case -1307828293:
                                                if (action.equals("editar")) {
                                                    data = fail("Acción desconocida. Usa mostrar, cerrar, listar, carpetas, buscar, leer, crear, editar, ordenar o borrar.");
                                                } else {
                                                    data2 = new JSONObject();
                                                    String[] strArr6 = new String[5];
                                                    strArr6[i] = "titulo";
                                                    strArr6[1] = "contenido";
                                                    strArr6[2] = "carpeta";
                                                    strArr6[3] = "fecha";
                                                    strArr6[4] = "agregar";
                                                    $this$forEach$iv = CollectionsKt.listOf(strArr6);
                                                    while (r6.hasNext()) {
                                                        key = (String) element$iv;
                                                        if (jSONObject.has(key)) {
                                                            data2.put(key, jSONObject.opt(key));
                                                        }
                                                        $this$forEach$iv = $this$forEach$iv;
                                                    }
                                                    if (data2.length() == 0) {
                                                        data = fail("No dijiste qué cambiar.");
                                                    } else {
                                                        String strOptString11112 = target.optString(str);
                                                        Intrinsics.checkNotNullExpressionValue(strOptString11112, "optString(...)");
                                                        JSONObject note6 = update(context, strOptString11112, data2);
                                                        String str14 = "Actualicé " + line(note6) + ".";
                                                        String strOptString11113 = note6.optString(str);
                                                        Intrinsics.checkNotNullExpressionValue(strOptString11113, "optString(...)");
                                                        data = ok(str14, strOptString11113);
                                                    }
                                                }
                                                break;
                                            case 3317734:
                                                if (action.equals("leer")) {
                                                    data = fail("Acción desconocida. Usa mostrar, cerrar, listar, carpetas, buscar, leer, crear, editar, ordenar o borrar.");
                                                } else {
                                                    String strOptString11114 = target.optString("contenido");
                                                    Intrinsics.checkNotNullExpressionValue(strOptString11114, "optString(...)");
                                                    String content6 = plain(strOptString11114);
                                                    int start6 = RangesKt.coerceAtLeast(jSONObject.optInt("desde", i), i);
                                                    String piece6 = kotlin.text.StringsKt.take(kotlin.text.StringsKt.drop(content6, start6), 20000);
                                                    String more7 = piece6.length() + start6 < content6.length() ? "\n[Siguen " + ((content6.length() - start6) - piece6.length()) + " caracteres; llama leer con desde=" + (piece6.length() + start6) + ".]" : "";
                                                    String str15 = line(target) + "\n\n" + piece6 + more7;
                                                    String strOptString11115 = target.optString(str);
                                                    Intrinsics.checkNotNullExpressionValue(strOptString11115, "optString(...)");
                                                    data = ok(str15, strOptString11115);
                                                }
                                                break;
                                            default:
                                                data = fail("Acción desconocida. Usa mostrar, cerrar, listar, carpetas, buscar, leer, crear, editar, ordenar o borrar.");
                                                break;
                                        }
                                    } else {
                                        data = fail("No encontré una sola nota con eso. Llama buscar o listar y usa el id.");
                                        break;
                                    }
                                } else {
                                    JSONObject data3 = new JSONObject();
                                    for (Object element$iv2 : CollectionsKt.listOf(new String[]{"titulo", "contenido", "carpeta", "fecha"})) {
                                        String key2 = (String) element$iv2;
                                        if (args.has(key2)) {
                                            String strOptString24 = args.optString(key2);
                                            Intrinsics.checkNotNullExpressionValue(strOptString24, "optString(...)");
                                            if (!kotlin.text.StringsKt.isBlank(strOptString24)) {
                                                data3.put(key2, args.optString(key2));
                                            }
                                        }
                                    }
                                    JSONObject note7 = create(context, data3);
                                    String str16 = "Creé la nota " + line(note7) + ".";
                                    String strOptString25 = note7.optString("id");
                                    Intrinsics.checkNotNullExpressionValue(strOptString25, "optString(...)");
                                    data = ok(str16, strOptString25);
                                    break;
                                }
                                break;
                            case 1241262528:
                                if (!action.equals("mostrar")) {
                                    jSONObject = args;
                                    i = 0;
                                    String strOptString11116 = jSONObject.optString(str);
                                    Intrinsics.checkNotNullExpressionValue(strOptString11116, "optString(...)");
                                    jSONObjectFind = find(context, strOptString11116);
                                    if (jSONObjectFind == null) {
                                        String strOptString11117 = jSONObject.optString(str2);
                                        Intrinsics.checkNotNullExpressionValue(strOptString11117, "optString(...)");
                                        jSONObjectFind = find(context, strOptString11117);
                                    }
                                    target = jSONObjectFind;
                                    if (target == null) {
                                        switch (action.hashCode()) {
                                            case -1383290818:
                                                if (action.equals("borrar")) {
                                                    data = fail("Acción desconocida. Usa mostrar, cerrar, listar, carpetas, buscar, leer, crear, editar, ordenar o borrar.");
                                                } else {
                                                    String strOptString11118 = target.optString(str);
                                                    Intrinsics.checkNotNullExpressionValue(strOptString11118, "optString(...)");
                                                    delete(context, strOptString11118);
                                                    data = ok$default(this, "Borré la nota " + target.optString("titulo") + ".", null, 2, null);
                                                }
                                                break;
                                            case -1307828293:
                                                if (action.equals("editar")) {
                                                    data = fail("Acción desconocida. Usa mostrar, cerrar, listar, carpetas, buscar, leer, crear, editar, ordenar o borrar.");
                                                } else {
                                                    data2 = new JSONObject();
                                                    String[] strArr7 = new String[5];
                                                    strArr7[i] = "titulo";
                                                    strArr7[1] = "contenido";
                                                    strArr7[2] = "carpeta";
                                                    strArr7[3] = "fecha";
                                                    strArr7[4] = "agregar";
                                                    $this$forEach$iv = CollectionsKt.listOf(strArr7);
                                                    while (r6.hasNext()) {
                                                        key = (String) element$iv;
                                                        if (jSONObject.has(key)) {
                                                            data2.put(key, jSONObject.opt(key));
                                                        }
                                                        $this$forEach$iv = $this$forEach$iv;
                                                    }
                                                    if (data2.length() == 0) {
                                                        data = fail("No dijiste qué cambiar.");
                                                    } else {
                                                        String strOptString11119 = target.optString(str);
                                                        Intrinsics.checkNotNullExpressionValue(strOptString11119, "optString(...)");
                                                        JSONObject note8 = update(context, strOptString11119, data2);
                                                        String str17 = "Actualicé " + line(note8) + ".";
                                                        String strOptString111110 = note8.optString(str);
                                                        Intrinsics.checkNotNullExpressionValue(strOptString111110, "optString(...)");
                                                        data = ok(str17, strOptString111110);
                                                    }
                                                }
                                                break;
                                            case 3317734:
                                                if (action.equals("leer")) {
                                                    data = fail("Acción desconocida. Usa mostrar, cerrar, listar, carpetas, buscar, leer, crear, editar, ordenar o borrar.");
                                                } else {
                                                    String strOptString111111 = target.optString("contenido");
                                                    Intrinsics.checkNotNullExpressionValue(strOptString111111, "optString(...)");
                                                    String content7 = plain(strOptString111111);
                                                    int start7 = RangesKt.coerceAtLeast(jSONObject.optInt("desde", i), i);
                                                    String piece7 = kotlin.text.StringsKt.take(kotlin.text.StringsKt.drop(content7, start7), 20000);
                                                    String more8 = piece7.length() + start7 < content7.length() ? "\n[Siguen " + ((content7.length() - start7) - piece7.length()) + " caracteres; llama leer con desde=" + (piece7.length() + start7) + ".]" : "";
                                                    String str18 = line(target) + "\n\n" + piece7 + more8;
                                                    String strOptString111112 = target.optString(str);
                                                    Intrinsics.checkNotNullExpressionValue(strOptString111112, "optString(...)");
                                                    data = ok(str18, strOptString111112);
                                                }
                                                break;
                                            default:
                                                data = fail("Acción desconocida. Usa mostrar, cerrar, listar, carpetas, buscar, leer, crear, editar, ordenar o borrar.");
                                                break;
                                        }
                                    } else {
                                        data = fail("No encontré una sola nota con eso. Llama buscar o listar y usa el id.");
                                        break;
                                    }
                                } else {
                                    List<JSONObject> list2 = list(context, null, Intrinsics.areEqual(args.optString("orden"), "fecha") ? "fecha" : "nombre");
                                    data = list2.isEmpty() ? ok$default(this, "No hay notas todavía; el panel muestra la lista vacía.", null, 2, null) : ok$default(this, "Abrí en pantalla sus " + list2.size() + " notas, con scroll, para ordenarlas, leerlas o borrarlas ahí. Díselo en una frase.", null, 2, null);
                                    break;
                                }
                                break;
                            default:
                                str = "id";
                                jSONObject = args;
                                str2 = str2;
                                i = 0;
                                String strOptString111113 = jSONObject.optString(str);
                                Intrinsics.checkNotNullExpressionValue(strOptString111113, "optString(...)");
                                jSONObjectFind = find(context, strOptString111113);
                                if (jSONObjectFind == null) {
                                    String strOptString111114 = jSONObject.optString(str2);
                                    Intrinsics.checkNotNullExpressionValue(strOptString111114, "optString(...)");
                                    jSONObjectFind = find(context, strOptString111114);
                                }
                                target = jSONObjectFind;
                                if (target == null) {
                                    switch (action.hashCode()) {
                                        case -1383290818:
                                            if (action.equals("borrar")) {
                                                data = fail("Acción desconocida. Usa mostrar, cerrar, listar, carpetas, buscar, leer, crear, editar, ordenar o borrar.");
                                            } else {
                                                String strOptString111115 = target.optString(str);
                                                Intrinsics.checkNotNullExpressionValue(strOptString111115, "optString(...)");
                                                delete(context, strOptString111115);
                                                data = ok$default(this, "Borré la nota " + target.optString("titulo") + ".", null, 2, null);
                                            }
                                            break;
                                        case -1307828293:
                                            if (action.equals("editar")) {
                                                data = fail("Acción desconocida. Usa mostrar, cerrar, listar, carpetas, buscar, leer, crear, editar, ordenar o borrar.");
                                            } else {
                                                data2 = new JSONObject();
                                                String[] strArr8 = new String[5];
                                                strArr8[i] = "titulo";
                                                strArr8[1] = "contenido";
                                                strArr8[2] = "carpeta";
                                                strArr8[3] = "fecha";
                                                strArr8[4] = "agregar";
                                                $this$forEach$iv = CollectionsKt.listOf(strArr8);
                                                while (r6.hasNext()) {
                                                    key = (String) element$iv;
                                                    if (jSONObject.has(key)) {
                                                        data2.put(key, jSONObject.opt(key));
                                                    }
                                                    $this$forEach$iv = $this$forEach$iv;
                                                }
                                                if (data2.length() == 0) {
                                                    data = fail("No dijiste qué cambiar.");
                                                } else {
                                                    String strOptString111116 = target.optString(str);
                                                    Intrinsics.checkNotNullExpressionValue(strOptString111116, "optString(...)");
                                                    JSONObject note9 = update(context, strOptString111116, data2);
                                                    String str19 = "Actualicé " + line(note9) + ".";
                                                    String strOptString111117 = note9.optString(str);
                                                    Intrinsics.checkNotNullExpressionValue(strOptString111117, "optString(...)");
                                                    data = ok(str19, strOptString111117);
                                                }
                                            }
                                            break;
                                        case 3317734:
                                            if (action.equals("leer")) {
                                                data = fail("Acción desconocida. Usa mostrar, cerrar, listar, carpetas, buscar, leer, crear, editar, ordenar o borrar.");
                                            } else {
                                                String strOptString111118 = target.optString("contenido");
                                                Intrinsics.checkNotNullExpressionValue(strOptString111118, "optString(...)");
                                                String content8 = plain(strOptString111118);
                                                int start8 = RangesKt.coerceAtLeast(jSONObject.optInt("desde", i), i);
                                                String piece8 = kotlin.text.StringsKt.take(kotlin.text.StringsKt.drop(content8, start8), 20000);
                                                String more9 = piece8.length() + start8 < content8.length() ? "\n[Siguen " + ((content8.length() - start8) - piece8.length()) + " caracteres; llama leer con desde=" + (piece8.length() + start8) + ".]" : "";
                                                String str110 = line(target) + "\n\n" + piece8 + more9;
                                                String strOptString111119 = target.optString(str);
                                                Intrinsics.checkNotNullExpressionValue(strOptString111119, "optString(...)");
                                                data = ok(str110, strOptString111119);
                                            }
                                            break;
                                        default:
                                            data = fail("Acción desconocida. Usa mostrar, cerrar, listar, carpetas, buscar, leer, crear, editar, ordenar o borrar.");
                                            break;
                                    }
                                } else {
                                    data = fail("No encontré una sola nota con eso. Llama buscar o listar y usa el id.");
                                    break;
                                }
                                break;
                        }
                        Intrinsics.checkNotNull(data);
                        return data;
                    } catch (IllegalArgumentException e) {
                        e = e;
                        caught2 = e;
                        message2 = caught2.getMessage();
                        if (message2 == null) {
                            message2 = "La fecha debe ser AAAA-MM-DD HH:MM.";
                        }
                        JSONObject jSONObjectFail = fail(message2);
                        Intrinsics.checkNotNull(jSONObjectFail);
                        return jSONObjectFail;
                    } catch (IllegalStateException e2) {
                        e = e2;
                        caught = e;
                        message = caught.getMessage();
                        if (message == null) {
                            message = "El archivo de notas está dañado.";
                        }
                        JSONObject jSONObjectFail2 = fail(message);
                        Intrinsics.checkNotNull(jSONObjectFail2);
                        return jSONObjectFail2;
                    } catch (NoSuchElementException e3) {
                        e = e3;
                        JSONObject jSONObjectFail3 = fail("Esa nota ya no existe.");
                        Intrinsics.checkNotNull(jSONObjectFail3);
                        return jSONObjectFail3;
                    }
                } catch (IllegalArgumentException e4) {
                    e = e4;
                    caught2 = e;
                    message2 = caught2.getMessage();
                    if (message2 == null) {
                        message2 = "La fecha debe ser AAAA-MM-DD HH:MM.";
                    }
                    JSONObject jSONObjectFail4 = fail(message2);
                    Intrinsics.checkNotNull(jSONObjectFail4);
                    return jSONObjectFail4;
                } catch (IllegalStateException e5) {
                    e = e5;
                    caught = e;
                    message = caught.getMessage();
                    if (message == null) {
                        message = "El archivo de notas está dañado.";
                    }
                    JSONObject jSONObjectFail5 = fail(message);
                    Intrinsics.checkNotNull(jSONObjectFail5);
                    return jSONObjectFail5;
                } catch (NoSuchElementException e6) {
                    e = e6;
                    JSONObject jSONObjectFail6 = fail("Esa nota ya no existe.");
                    Intrinsics.checkNotNull(jSONObjectFail6);
                    return jSONObjectFail6;
                }
            } catch (IllegalArgumentException e7) {
                caught2 = e7;
                message2 = caught2.getMessage();
                if (message2 == null) {
                    message2 = "La fecha debe ser AAAA-MM-DD HH:MM.";
                }
                JSONObject jSONObjectFail7 = fail(message2);
                Intrinsics.checkNotNull(jSONObjectFail7);
                return jSONObjectFail7;
            } catch (IllegalStateException e8) {
                caught = e8;
                message = caught.getMessage();
                if (message == null) {
                    message = "El archivo de notas está dañado.";
                }
                JSONObject jSONObjectFail8 = fail(message);
                Intrinsics.checkNotNull(jSONObjectFail8);
                return jSONObjectFail8;
            } catch (NoSuchElementException e9) {
                JSONObject jSONObjectFail9 = fail("Esa nota ya no existe.");
                Intrinsics.checkNotNull(jSONObjectFail9);
                return jSONObjectFail9;
            }
        } catch (IllegalArgumentException e10) {
            e = e10;
        } catch (IllegalStateException e11) {
            e = e11;
        } catch (NoSuchElementException e12) {
            e = e12;
        }
    }

    public final String plain(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        if (!htmlHint.containsMatchIn(content)) {
            return content;
        }
        final StringBuilder out = new StringBuilder();
        final List lists = new ArrayList();
        scan(content, new Function4<String, String, Map<String, ? extends String>, String, Unit>() { // from class: com.dino.prueba.NoteStore.plain.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                invoke((String) p1, (String) p2, (Map<String, String>) p3, (String) p4);
                return Unit.INSTANCE;
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            public final void invoke(String kind, String tag, Map<String, String> map, String text) {
                Intrinsics.checkNotNullParameter(kind, "kind");
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(map, "<anonymous parameter 2>");
                Intrinsics.checkNotNullParameter(text, "text");
                switch (kind.hashCode()) {
                    case 100571:
                        if (kind.equals("end")) {
                            if (SetsKt.setOf(new String[]{"ul", "ol"}).contains(tag) && (!lists.isEmpty())) {
                                lists.remove(CollectionsKt.getLastIndex(lists));
                                out.append('\n');
                            } else if (SetsKt.setOf(new String[]{"strong", "b"}).contains(tag)) {
                                out.append("**");
                            } else if (SetsKt.setOf(new String[]{"p", "div", "h2", "h3", "h4", "blockquote", "summary", "pre"}).contains(tag)) {
                                out.append('\n');
                            }
                            break;
                        }
                        break;
                    case 3556653:
                        if (kind.equals("text")) {
                            out.append(text);
                            break;
                        }
                        break;
                    case 109757538:
                        if (kind.equals("start")) {
                            if (SetsKt.setOf(new String[]{"p", "div", "h2", "h3", "h4", "ul", "ol", "table", "blockquote", "details", "pre", "tr"}).contains(tag)) {
                                out.append('\n');
                            }
                            switch (tag.hashCode()) {
                                case -891980137:
                                    if (!tag.equals("strong")) {
                                    }
                                    out.append("**");
                                    break;
                                case 98:
                                    if (!tag.equals("b")) {
                                    }
                                    out.append("**");
                                    break;
                                case 3152:
                                    if (tag.equals("br")) {
                                        out.append('\n');
                                        break;
                                    }
                                    break;
                                case 3274:
                                    if (!tag.equals("h2")) {
                                    }
                                    out.append(kotlin.text.StringsKt.repeat("#", CharsKt.digitToInt(tag.charAt(1)) - 1)).append(' ');
                                    break;
                                case 3275:
                                    if (!tag.equals("h3")) {
                                    }
                                    out.append(kotlin.text.StringsKt.repeat("#", CharsKt.digitToInt(tag.charAt(1)) - 1)).append(' ');
                                    break;
                                case 3276:
                                    if (!tag.equals("h4")) {
                                    }
                                    out.append(kotlin.text.StringsKt.repeat("#", CharsKt.digitToInt(tag.charAt(1)) - 1)).append(' ');
                                    break;
                                case 3338:
                                    if (tag.equals("hr")) {
                                        out.append("\n---\n");
                                        break;
                                    }
                                    break;
                                case 3453:
                                    if (tag.equals("li")) {
                                        String depth = kotlin.text.StringsKt.repeat("  ", RangesKt.coerceAtLeast(lists.size() - 1, 0));
                                        Pair pair = (Pair) CollectionsKt.lastOrNull(lists);
                                        if (!Intrinsics.areEqual(pair != null ? (String) pair.getFirst() : null, "ol")) {
                                            out.append("\n" + depth + "- ");
                                        } else {
                                            int[] iArr = (int[]) ((Pair) CollectionsKt.last(lists)).getSecond();
                                            iArr[0] = iArr[0] + 1;
                                            out.append("\n" + depth + ((int[]) ((Pair) CollectionsKt.last(lists)).getSecond())[0] + ". ");
                                        }
                                        break;
                                    }
                                    break;
                                case 3549:
                                    if (!tag.equals("ol")) {
                                    }
                                    lists.add(TuplesKt.to(tag, new int[]{0}));
                                    break;
                                case 3696:
                                    if (!tag.equals("td")) {
                                    }
                                    out.append(" | ");
                                    break;
                                case 3700:
                                    if (!tag.equals("th")) {
                                    }
                                    out.append(" | ");
                                    break;
                                case 3735:
                                    if (!tag.equals("ul")) {
                                    }
                                    lists.add(TuplesKt.to(tag, new int[]{0}));
                                    break;
                            }
                        }
                        break;
                }
            }
        });
        String string = out.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return kotlin.text.StringsKt.trim(new Regex("\\n{3,}").replace(new Regex("[ \\t]+\\n").replace(kotlin.text.StringsKt.replace$default(decode(string), "****", "", false, 4, (Object) null), "\n"), "\n\n")).toString();
    }

    public final String toHtml(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        String source = kotlin.text.StringsKt.replace$default(text, "\r\n", "\n", false, 4, (Object) null);
        if (kotlin.text.StringsKt.isBlank(source)) {
            return "";
        }
        if (htmlHint.containsMatchIn(source)) {
            return sanitize(source);
        }
        StringBuilder out = new StringBuilder();
        List paragraph = new ArrayList();
        Ref.ObjectRef listing = new Ref.ObjectRef();
        listing.element = "";
        int level = 1;
        Iterator it = kotlin.text.StringsKt.split$default(source, new char[]{'\n'}, false, 0, 6, (Object) null).iterator();
        while (it.hasNext()) {
            String raw = (String) it.next();
            String line = kotlin.text.StringsKt.trim(raw).toString();
            MatchResult heading = new Regex("^(#{1,4})\\s+(.*)$").matchEntire(line);
            MatchResult bullet = new Regex("^[-*•]\\s+(.*)$").matchEntire(line);
            MatchResult number = new Regex("^\\d+[.)]\\s+(.*)$").matchEntire(line);
            if (kotlin.text.StringsKt.isBlank(line)) {
                toHtml$flush(paragraph, out, listing);
            } else if (heading != null) {
                toHtml$flush(paragraph, out, listing);
                int level2 = RangesKt.coerceIn(((String) heading.getGroupValues().get(level)).length() + level, 2, 4);
                out.append("<h" + level2 + ">").append(inline((String) heading.getGroupValues().get(2))).append("</h" + level2 + ">");
                source = source;
                it = it;
                level = 1;
            } else {
                String source2 = source;
                Iterator it2 = it;
                if (bullet != null || number != null) {
                    String kind = bullet != null ? "ul" : "ol";
                    if (!paragraph.isEmpty()) {
                        out.append("<p>").append(CollectionsKt.joinToString$default(paragraph, "<br>", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1<String, CharSequence>() { // from class: com.dino.prueba.NoteStore.toHtml.1
                            public final CharSequence invoke(String it3) {
                                Intrinsics.checkNotNullParameter(it3, "it");
                                return NoteStore.INSTANCE.inline(it3);
                            }
                        }, 30, (Object) null)).append("</p>");
                        paragraph.clear();
                    }
                    if (!Intrinsics.areEqual(listing.element, kind)) {
                        if (!kotlin.text.StringsKt.isBlank((CharSequence) listing.element)) {
                            out.append("</" + listing.element + ">");
                        }
                        out.append("<" + kind + ">");
                        listing.element = kind;
                    }
                    StringBuilder sbAppend = out.append("<li>");
                    MatchResult matchResult = bullet == null ? number : bullet;
                    Intrinsics.checkNotNull(matchResult);
                    sbAppend.append(inline((String) matchResult.getGroupValues().get(1))).append("</li>");
                    level = 1;
                    source = source2;
                    it = it2;
                } else if (Intrinsics.areEqual(line, "---") || Intrinsics.areEqual(line, "***")) {
                    toHtml$flush(paragraph, out, listing);
                    out.append("<hr>");
                    source = source2;
                    it = it2;
                    level = 1;
                } else {
                    if (!kotlin.text.StringsKt.isBlank((CharSequence) listing.element)) {
                        out.append("</" + listing.element + ">");
                        listing.element = "";
                    }
                    paragraph.add(line);
                    source = source2;
                    it = it2;
                    level = 1;
                }
            }
        }
        toHtml$flush(paragraph, out, listing);
        String string = out.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private static final void toHtml$flush(List<String> list, StringBuilder out, Ref.ObjectRef<String> objectRef) {
        if (!list.isEmpty()) {
            out.append("<p>").append(CollectionsKt.joinToString$default(list, "<br>", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1<String, CharSequence>() { // from class: com.dino.prueba.NoteStore$toHtml$flush$1
                public final CharSequence invoke(String it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return NoteStore.INSTANCE.inline(it);
                }
            }, 30, (Object) null)).append("</p>");
            list.clear();
        }
        if (!kotlin.text.StringsKt.isBlank((CharSequence) objectRef.element)) {
            out.append("</" + objectRef.element + ">");
            objectRef.element = "";
        }
    }

    public final String sanitize(String markup) {
        Intrinsics.checkNotNullParameter(markup, "markup");
        final StringBuilder out = new StringBuilder();
        final List open = new ArrayList();
        final Ref.IntRef skip = new Ref.IntRef();
        scan(markup, new Function4<String, String, Map<String, ? extends String>, String, Unit>() { // from class: com.dino.prueba.NoteStore.sanitize.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                invoke((String) p1, (String) p2, (Map<String, String>) p3, (String) p4);
                return Unit.INSTANCE;
            }

            /* JADX WARN: Code duplicated, block: B:11:0x002e  */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            public final void invoke(String kind, String rawTag, Map<String, String> map, String text) {
                String tag;
                Intrinsics.checkNotNullParameter(kind, "kind");
                Intrinsics.checkNotNullParameter(rawTag, "rawTag");
                Intrinsics.checkNotNullParameter(map, "attrs");
                Intrinsics.checkNotNullParameter(text, "text");
                switch (rawTag.hashCode()) {
                    case 3273:
                        tag = rawTag.equals("h1") ? "h2" : rawTag;
                        break;
                    case 3277:
                        if (rawTag.equals("h5")) {
                            tag = "h4";
                        } else {
                            tag = rawTag;
                        }
                        break;
                    case 3278:
                        if (rawTag.equals("h6")) {
                            tag = "h4";
                        } else {
                            tag = rawTag;
                        }
                        break;
                    default:
                        tag = rawTag;
                        break;
                }
                switch (kind.hashCode()) {
                    case 100571:
                        if (kind.equals("end")) {
                            if (NoteStore.skipTags.contains(tag)) {
                                skip.element = RangesKt.coerceAtLeast(skip.element - 1, 0);
                                break;
                            } else if (skip.element <= 0 && open.contains(tag)) {
                                while (!open.isEmpty()) {
                                    String last = open.remove(CollectionsKt.getLastIndex(open));
                                    out.append("</" + last + ">");
                                    if (Intrinsics.areEqual(last, tag)) {
                                        break;
                                    }
                                }
                                break;
                            }
                        }
                        break;
                    case 3556653:
                        if (kind.equals("text") && skip.element == 0) {
                            out.append(NoteStore.INSTANCE.escape(text, false));
                        }
                        break;
                    case 109757538:
                        if (kind.equals("start")) {
                            if (NoteStore.skipTags.contains(tag)) {
                                skip.element++;
                                break;
                            } else if (skip.element <= 0 && NoteStore.allowed.contains(tag)) {
                                StringBuilder extra = new StringBuilder();
                                String href = map.get("href");
                                if (href == null) {
                                    href = "";
                                }
                                if (Intrinsics.areEqual(tag, "a") && new Regex("^(https?:|mailto:)", RegexOption.IGNORE_CASE).containsMatchIn(href)) {
                                    extra.append(" href=\"").append(NoteStore.INSTANCE.escape(href, true)).append("\" target=\"_blank\" rel=\"noreferrer\"");
                                }
                                String str = map.get("class");
                                String klass = str != null ? str : "";
                                if (NoteStore.classes.contains(klass)) {
                                    extra.append(" class=\"").append(klass).append('\"');
                                }
                                out.append("<" + tag + ((Object) extra) + ">");
                                if (!NoteStore.voidTags.contains(tag)) {
                                    open.add(tag);
                                }
                                break;
                            }
                        }
                        break;
                }
            }
        });
        Iterable $this$forEach$iv = CollectionsKt.asReversedMutable(open);
        for (Object element$iv : $this$forEach$iv) {
            String it = (String) element$iv;
            out.append("</" + it + ">");
        }
        String string = out.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final List<JSONObject> read(Context context) throws JSONException {
        migrate(context);
        File path = file(context);
        if (!path.exists()) {
            return CollectionsKt.emptyList();
        }
        try {
            JSONObject data = new JSONObject(FilesKt.readText(path, Charsets.UTF_8));
            JSONArray array = data.optJSONArray("notas");
            if (array == null) {
                array = new JSONArray();
            }
            List items = new ArrayList();
            int length = array.length();
            for (int index = 0; index < length; index++) {
                JSONObject item = array.optJSONObject(index);
                if (item != null) {
                    String strOptString = item.optString("id");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    if (!kotlin.text.StringsKt.isBlank(strOptString)) {
                        String content = item.optString("contenido");
                        Intrinsics.checkNotNull(content);
                        if ((!kotlin.text.StringsKt.isBlank(content)) && !htmlHint.containsMatchIn(content)) {
                            item.put("contenido", toHtml(content));
                        }
                        items.add(item);
                    }
                }
            }
            return items;
        } catch (Exception e) {
            try {
                String stamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss"));
                FilesKt.copyTo$default(path, new File(path.getParentFile(), "notas.danado-" + stamp + ".json"), true, 0, 4, (Object) null);
            } catch (Exception e2) {
            }
            throw new IllegalStateException("El archivo de notas está dañado; guardé una copia y no lo toqué.");
        }
    }

    private final void write(Context context, List<? extends JSONObject> items) throws JSONException {
        File path = file(context);
        File parentFile = path.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        if (path.exists()) {
            try {
                FilesKt.copyTo$default(path, new File(path.getParentFile(), "notas.respaldo.json"), true, 0, 4, (Object) null);
            } catch (Exception e) {
            }
        }
        JSONArray array = new JSONArray();
        List<? extends JSONObject> $this$forEach$iv = items;
        for (Object element$iv : $this$forEach$iv) {
            JSONObject it = (JSONObject) element$iv;
            array.put(it);
        }
        File tmp = new File(path.getParentFile(), "notas.tmp");
        String string = new JSONObject().put("notas", array).toString(2);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        FilesKt.writeText(tmp, string, Charsets.UTF_8);
        if (!tmp.renameTo(path)) {
            FilesKt.writeText(path, FilesKt.readText(tmp, Charsets.UTF_8), Charsets.UTF_8);
            tmp.delete();
        }
    }

    private final void migrate(Context context) throws JSONException {
        File path = file(context);
        if (path.exists()) {
            return;
        }
        File dir = new File(context.getFilesDir(), "user/notas");
        if (dir.isDirectory()) {
            List items = new ArrayList();
            File[] fileArrListFiles = dir.listFiles(new FileFilter() { // from class: com.dino.prueba.NoteStore$$ExternalSyntheticLambda1
                @Override // java.io.FileFilter
                public final boolean accept(File file) {
                    return NoteStore.migrate$lambda$31(file);
                }
            });
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    try {
                        Intrinsics.checkNotNull(file);
                        JSONObject item = new JSONObject(FilesKt.readText(file, Charsets.UTF_8));
                        String strOptString = item.optString("id");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        if (kotlin.text.StringsKt.isBlank(strOptString)) {
                            item.put("id", FilesKt.getNameWithoutExtension(file));
                        }
                        String now = INSTANCE.now();
                        String strOptString2 = item.optString("creada");
                        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                        if (kotlin.text.StringsKt.isBlank(strOptString2)) {
                            item.put("creada", now);
                        }
                        String strOptString3 = item.optString("actualizada");
                        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                        if (kotlin.text.StringsKt.isBlank(strOptString3)) {
                            item.put("actualizada", now);
                        }
                        String strOptString4 = item.optString("fecha");
                        Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                        if (kotlin.text.StringsKt.isBlank(strOptString4)) {
                            item.put("fecha", now);
                        }
                        NoteStore noteStore = INSTANCE;
                        String strOptString5 = item.optString("contenido");
                        Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
                        item.put("contenido", noteStore.toHtml(strOptString5));
                        if (!item.has("fijada")) {
                            item.put("fijada", false);
                        }
                        items.add(item);
                    } catch (Exception e) {
                    }
                }
            }
            if (!items.isEmpty()) {
                write(context, items);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean migrate$lambda$31(File file) {
        Intrinsics.checkNotNull(file);
        return Intrinsics.areEqual(FilesKt.getExtension(file), "json");
    }

    private final JSONObject clean(JSONObject base, JSONObject data) throws JSONException {
        Object element$iv;
        String it;
        JSONObject note = new JSONObject(base.toString());
        if (data.has("titulo")) {
            String strOptString = data.optString("titulo");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            note.put("titulo", kotlin.text.StringsKt.take(kotlin.text.StringsKt.trim(strOptString).toString(), 160));
        }
        if (data.has("contenido")) {
            String strOptString2 = data.optString("contenido");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            note.put("contenido", toHtml(kotlin.text.StringsKt.take(strOptString2, MAX_CONTENT)));
        }
        if (data.has("carpeta")) {
            String strOptString3 = data.optString("carpeta");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
            note.put("carpeta", kotlin.text.StringsKt.take(kotlin.text.StringsKt.trim(new Regex("\\s+").replace(strOptString3, " ")).toString(), 60));
        }
        if (data.has("fecha")) {
            String strOptString4 = data.optString("fecha");
            Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
            String strOptString5 = note.optString("fecha");
            if (kotlin.text.StringsKt.isBlank(strOptString5)) {
                strOptString5 = INSTANCE.now();
            }
            Intrinsics.checkNotNullExpressionValue(strOptString5, "ifBlank(...)");
            note.put("fecha", cleanMoment(strOptString4, strOptString5));
        }
        if (data.has("fijada")) {
            note.put("fijada", data.optBoolean("fijada"));
        }
        String strOptString6 = note.optString("titulo");
        Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
        if (kotlin.text.StringsKt.isBlank(strOptString6)) {
            String strOptString7 = note.optString("contenido");
            Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
            Sequence $this$firstOrNull$iv = SequencesKt.map(kotlin.text.StringsKt.lineSequence(plain(strOptString7)), new Function1<String, String>() { // from class: com.dino.prueba.NoteStore$clean$first$1
                public final String invoke(String it2) {
                    Intrinsics.checkNotNullParameter(it2, "it");
                    return kotlin.text.StringsKt.trim(kotlin.text.StringsKt.trimStart(kotlin.text.StringsKt.trim(it2).toString(), new char[]{'#', '*', '-', ' '})).toString();
                }
            });
            Iterator it2 = $this$firstOrNull$iv.iterator();
            do {
                if (!it2.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it2.next();
                it = (String) element$iv;
            } while (!(!kotlin.text.StringsKt.isBlank(it)));
            String str = (String) element$iv;
            if (str == null) {
                str = "";
            }
            String first = str;
            String strTake = kotlin.text.StringsKt.take(first, 80);
            if (kotlin.text.StringsKt.isBlank(strTake)) {
                strTake = "Nota sin título";
            }
            note.put("titulo", strTake);
        }
        return note;
    }

    private final String cleanMoment(String value, String fallback) {
        String text = kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.trim(value).toString(), ' ', 'T', false, 4, (Object) null);
        if (kotlin.text.StringsKt.isBlank(text)) {
            return fallback;
        }
        try {
            String cut = text.length() >= 16 ? kotlin.text.StringsKt.take(text, 16) : text;
            String str = LocalDateTime.parse(cut).format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm"));
            Intrinsics.checkNotNull(str);
            return str;
        } catch (Exception e) {
            throw new IllegalArgumentException("La fecha debe ser AAAA-MM-DD HH:MM.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String line(JSONObject item) {
        String folder;
        String strOptString = item.optString("carpeta");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        if (!kotlin.text.StringsKt.isBlank(strOptString)) {
            folder = " · carpeta " + item.optString("carpeta");
        } else {
            folder = "";
        }
        String strOptString2 = item.optString("contenido");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        int size = plain(strOptString2).length();
        String strOptString3 = item.optString("id");
        String strOptString4 = item.optString("titulo");
        String strOptString5 = item.optString("fecha");
        Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
        return "[" + strOptString3 + "] " + strOptString4 + " (" + kotlin.text.StringsKt.replace$default(strOptString5, 'T', ' ', false, 4, (Object) null) + folder + ", " + size + " caracteres)";
    }

    static /* synthetic */ String snippet$default(NoteStore noteStore, String str, List list, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 240;
        }
        return noteStore.snippet(str, list, i);
    }

    private final String snippet(String content, List<String> words, int size) {
        String text = plain(content);
        String folded = fold(text);
        List<String> $this$map$iv = words;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it = (String) item$iv$iv;
            destination$iv$iv.add(Integer.valueOf(kotlin.text.StringsKt.indexOf$default(folded, it, 0, false, 6, (Object) null)));
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        Iterator it2 = $this$filter$iv.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object element$iv$iv = it2.next();
            int it3 = ((Number) element$iv$iv).intValue();
            if (it3 >= 0) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        Integer num = (Integer) CollectionsKt.minOrNull((List) destination$iv$iv2);
        int spot = num != null ? num.intValue() : 0;
        int start = RangesKt.coerceAtLeast(spot - (size / 3), 0);
        String piece = kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.take(kotlin.text.StringsKt.drop(text, start), size), '\n', ' ', false, 4, (Object) null);
        return (start > 0 ? "…" : "") + kotlin.text.StringsKt.trim(piece).toString() + (start + size >= text.length() ? "" : "…");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String inline(String text) {
        String out = escape(text, false);
        return new Regex("`([^`]+)`").replace(new Regex("(?<![\\w*])\\*(?!\\s)(.+?)(?<!\\s)\\*(?![\\w*])").replace(new Regex("\\*\\*(.+?)\\*\\*").replace(out, "<strong>$1</strong>"), "<em>$1</em>"), "<code>$1</code>");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String fold(String text) {
        String lowerCase = text.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String normalized = Normalizer.normalize(lowerCase, Normalizer.Form.NFD);
        Intrinsics.checkNotNull(normalized);
        return new Regex("\\p{M}+").replace(normalized, "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int compareName(String left, String right) {
        int cmp;
        List<Object> listSplitName = splitName(fold(left));
        List<Object> listSplitName2 = splitName(fold(right));
        int n = Math.min(listSplitName.size(), listSplitName2.size());
        for (int index = 0; index < n; index++) {
            if ((listSplitName.get(index) instanceof Integer) && (listSplitName2.get(index) instanceof Integer)) {
                Object obj = listSplitName.get(index);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                int iIntValue = ((Integer) obj).intValue();
                Object obj2 = listSplitName2.get(index);
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
                cmp = Intrinsics.compare(iIntValue, ((Integer) obj2).intValue());
            } else {
                cmp = listSplitName.get(index).toString().compareTo(listSplitName2.get(index).toString());
            }
            if (cmp != 0) {
                return cmp;
            }
        }
        int index2 = listSplitName.size();
        return Intrinsics.compare(index2, listSplitName2.size());
    }

    private final List<Object> splitName(String text) {
        return SequencesKt.toList(SequencesKt.map(Regex.findAll$default(new Regex("(\\d+)|(\\D+)"), text, 0, 2, (Object) null), new Function1<MatchResult, Object>() { // from class: com.dino.prueba.NoteStore.splitName.1
            public final Object invoke(MatchResult match) {
                Intrinsics.checkNotNullParameter(match, "match");
                Integer intOrNull = kotlin.text.StringsKt.toIntOrNull((String) match.getGroupValues().get(1));
                return intOrNull == null ? match.getGroupValues().get(2) : intOrNull;
            }
        }));
    }

    private final String now() {
        String str = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm"));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final JSONObject ok(String text, String id) {
        return new JSONObject().put("ok", true).put("texto", text).put("id", id);
    }

    static /* synthetic */ JSONObject ok$default(NoteStore noteStore, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "";
        }
        return noteStore.ok(str, str2);
    }

    private final JSONObject fail(String text) {
        return new JSONObject().put("ok", false).put("texto", text).put("id", "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String escape(String text, boolean quote) {
        String out = kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(text, "&", "&amp;", false, 4, (Object) null), "<", "&lt;", false, 4, (Object) null), ">", "&gt;", false, 4, (Object) null);
        return quote ? kotlin.text.StringsKt.replace$default(out, "\"", "&quot;", false, 4, (Object) null) : out;
    }

    private final void scan(String source, Function4<? super String, ? super String, ? super Map<String, String>, ? super String, Unit> visit) {
        Regex token;
        boolean z;
        Regex token2 = new Regex("(?is)<!--.*?-->|</?([a-zA-Z][\\w:-]*)([^>]*)>|([^<]+)");
        boolean z2 = false;
        Sequence $this$forEach$iv = Regex.findAll$default(token2, source, 0, 2, (Object) null);
        for (Object element$iv : $this$forEach$iv) {
            MatchResult match = (MatchResult) element$iv;
            String raw = match.getValue();
            if (kotlin.text.StringsKt.startsWith$default(raw, "<!--", z2, 2, (Object) null)) {
                token = token2;
                z = z2;
            } else if (kotlin.text.StringsKt.startsWith$default(raw, "</", z2, 2, (Object) null)) {
                String lowerCase = ((String) match.getGroupValues().get(1)).toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                visit.invoke("end", lowerCase, MapsKt.emptyMap(), "");
                token = token2;
                z = false;
            } else if (kotlin.text.StringsKt.startsWith$default(raw, "<", false, 2, (Object) null)) {
                String tag = ((String) match.getGroupValues().get(1)).toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(tag, "toLowerCase(...)");
                visit.invoke("start", tag, INSTANCE.parseAttrs((String) match.getGroupValues().get(2)), "");
                token = token2;
                z = false;
                if (kotlin.text.StringsKt.endsWith$default(raw, "/>", false, 2, (Object) null) && !voidTags.contains(tag)) {
                    visit.invoke("end", tag, MapsKt.emptyMap(), "");
                }
            } else {
                token = token2;
                z = false;
                visit.invoke("text", "", MapsKt.emptyMap(), INSTANCE.decode(raw));
            }
            z2 = z;
            token2 = token;
        }
    }

    private final Map<String, String> parseAttrs(String raw) {
        LinkedHashMap found = new LinkedHashMap();
        Sequence $this$forEach$iv = Regex.findAll$default(new Regex("([a-zA-Z_:][\\w:.-]*)\\s*=\\s*(\"([^\"]*)\"|'([^']*)'|([^\\s>]+))"), raw, 0, 2, (Object) null);
        for (Object element$iv : $this$forEach$iv) {
            MatchResult match = (MatchResult) element$iv;
            CharSequence charSequence = (CharSequence) match.getGroupValues().get(3);
            if (kotlin.text.StringsKt.isBlank(charSequence)) {
                CharSequence charSequence2 = (CharSequence) match.getGroupValues().get(4);
                if (kotlin.text.StringsKt.isBlank(charSequence2)) {
                    charSequence2 = (String) match.getGroupValues().get(5);
                }
                charSequence = (String) charSequence2;
            }
            String value = (String) charSequence;
            String lowerCase = ((String) match.getGroupValues().get(1)).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            found.put(lowerCase, INSTANCE.decode(value));
        }
        return found;
    }

    private final String decode(String text) {
        String out = kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace(kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace(kotlin.text.StringsKt.replace(text, "&amp;nbsp;", " ", true), "&nbsp;", " ", true), "&#160;", " ", false, 4, (Object) null), "&#xA0;", " ", true), (char) 160, ' ', false, 4, (Object) null), "&quot;", "\"", false, 4, (Object) null), "&#39;", "'", false, 4, (Object) null), "&lt;", "<", false, 4, (Object) null), "&gt;", ">", false, 4, (Object) null), "&amp;", "&", false, 4, (Object) null);
        return kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace(out, "&nbsp;", " ", true), (char) 160, ' ', false, 4, (Object) null);
    }
}
