package com.dino.prueba;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import androidx.core.content.FileProvider;
import java.io.File;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.concurrent.ThreadsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: TaskStore.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001^B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0018\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J&\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\n2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0018\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0018\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u0005H\u0002J\u0018\u0010!\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u0012H\u0002J\u0016\u0010#\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020\u0012J\u001a\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020%H\u0002J\u0016\u0010(\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u0005J\u000e\u0010)\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0012J&\u0010*\u001a\b\u0012\u0004\u0012\u00020+0\u00042\u0006\u0010,\u001a\u00020\u00052\u0006\u0010-\u001a\u00020+2\u0006\u0010.\u001a\u00020+H\u0002J\u000e\u0010/\u001a\u0002002\u0006\u0010\u0019\u001a\u00020\u001aJ\u0018\u00101\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u00102\u001a\u00020\u0005J\u0018\u00103\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u000e\u00104\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ\u0010\u00105\u001a\u00020\u00122\u0006\u00106\u001a\u00020\u0012H\u0002J\u001c\u00107\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020+082\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J(\u00109\u001a\b\u0012\u0004\u0012\u00020+0\u00042\b\u0010:\u001a\u0004\u0018\u00010;2\u0006\u0010-\u001a\u00020+2\u0006\u0010.\u001a\u00020+H\u0002J\u0010\u0010<\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0012H\u0002J\u0014\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00120\n2\u0006\u0010\u0019\u001a\u00020\u001aJ\u0010\u0010>\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010?\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0018\u0010@\u001a\u0004\u0018\u00010%2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010'\u001a\u00020%J\b\u0010A\u001a\u00020%H\u0002J\u0018\u0010B\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010 \u001a\u0004\u0018\u00010\u0005J\u0018\u0010C\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010D\u001a\u00020\u0005H\u0002J\u0010\u0010E\u001a\u00020F2\u0006\u0010&\u001a\u00020\u0005H\u0002J\u0012\u0010G\u001a\u0004\u0018\u00010%2\u0006\u0010H\u001a\u00020\u0005H\u0002J\u0010\u0010I\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0016\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00120K2\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0016\u0010L\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0011\u001a\u00020\u0012J \u0010M\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u00052\u0006\u0010N\u001a\u00020\u0005H\u0002J\u000e\u0010O\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ\u0010\u0010P\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J \u0010Q\u001a\u00020;2\u0006\u0010:\u001a\u00020;2\u0006\u0010-\u001a\u00020+2\u0006\u0010.\u001a\u00020+H\u0002J\u0010\u0010R\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u000e\u0010S\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ\u0012\u0010T\u001a\u0004\u0018\u00010U2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u001e\u0010V\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\f\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00120\nH\u0002J\u0016\u0010X\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u0005J\u0016\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00120\n2\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0016\u0010Z\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u00106\u001a\u00020\u0012J\u001e\u0010[\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u0012J\u001e\u0010\\\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\f\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00120\nH\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \u000e*\u0004\u0018\u00010\r0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n \u000e*\u0004\u0018\u00010\r0\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006_"}, d2 = {"Lcom/dino/prueba/TaskStore;", "", "()V", "ACTIONS", "", "", "LATE_HOURS", "", "REPEATS", "WEEKDAYS_ES", "", "lock", "stampMin", "Ljava/time/format/DateTimeFormatter;", "kotlin.jvm.PlatformType", "stampSec", "aiOrder", "task", "Lorg/json/JSONObject;", "alertLine", "item", "copy", "Lcom/dino/prueba/NotifTexts;", "announce", "", "context", "Landroid/content/Context;", "avisos", "telegram", "", "announceDone", "cancel", "id", "clean", "data", "create", "cronNext", "Ljava/time/LocalDateTime;", "expr", "after", "delete", "describe", "field", "", "spec", "low", "high", "file", "Ljava/io/File;", "find", "text", "finish", "fireDue", "fromTool", "args", "hourOf", "Lkotlin/Pair;", "intSet", "array", "Lorg/json/JSONArray;", "kindOf", "list", "migrate", "migrateUnlocked", "nextRun", "nowMin", "onAlarm", "openTarget", "value", "parseCron", "Lcom/dino/prueba/TaskStore$Cron;", "parseTime", "raw", "problem", "read", "", "runAction", "saveResult", "result", "scheduleAll", "short", "sortedInts", "stamp", "start", "startDate", "Ljava/time/LocalDate;", "telegramNotify", "fired", "test", "tick", "tool", "update", "write", "items", "Cron", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class TaskStore {
    private static final long LATE_HOURS = 12;
    public static final TaskStore INSTANCE = new TaskStore();
    private static final Set<String> REPEATS = SetsKt.setOf(new String[]{"una", "diario", "semana", "mes", "cron"});
    private static final Set<String> ACTIONS = SetsKt.setOf(new String[]{"ninguna", "programa", "cmd", "ia"});
    private static final List<String> WEEKDAYS_ES = CollectionsKt.listOf(new String[]{"lunes", "martes", "miércoles", "jueves", "viernes", "sábado", "domingo"});
    private static final Object lock = new Object();
    private static final DateTimeFormatter stampMin = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm");
    private static final DateTimeFormatter stampSec = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");
    public static final int $stable = 8;

    private TaskStore() {
    }

    public final File file(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new File(new File(context.getFilesDir(), "user"), "tareas.json");
    }

    public final List<JSONObject> list(Context context) {
        List<JSONObject> listSortedWith;
        Intrinsics.checkNotNullParameter(context, "context");
        synchronized (lock) {
            Iterable $this$map$iv = INSTANCE.read(context);
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                JSONObject it = (JSONObject) item$iv$iv;
                destination$iv$iv.add(INSTANCE.stamp(it));
            }
            final Comparator comparator = new Comparator() { // from class: com.dino.prueba.TaskStore$list$lambda$5$$inlined$compareBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    JSONObject it2 = (JSONObject) t;
                    Boolean boolValueOf = Boolean.valueOf(it2.optBoolean("hecha"));
                    JSONObject it3 = (JSONObject) t2;
                    return ComparisonsKt.compareValues(boolValueOf, Boolean.valueOf(it3.optBoolean("hecha")));
                }
            };
            final Comparator comparator2 = new Comparator() { // from class: com.dino.prueba.TaskStore$list$lambda$5$$inlined$thenBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    int previousCompare = comparator.compare(t, t2);
                    if (previousCompare != 0) {
                        return previousCompare;
                    }
                    JSONObject it2 = (JSONObject) t;
                    String strOptString = it2.optString("proxima");
                    String str = "9999";
                    if (kotlin.text.StringsKt.isBlank(strOptString)) {
                        strOptString = "9999";
                    }
                    String str2 = strOptString;
                    JSONObject it3 = (JSONObject) t2;
                    String strOptString2 = it3.optString("proxima");
                    if (!kotlin.text.StringsKt.isBlank(strOptString2)) {
                        str = strOptString2;
                    }
                    return ComparisonsKt.compareValues(str2, str);
                }
            };
            listSortedWith = CollectionsKt.sortedWith((List) destination$iv$iv, new Comparator() { // from class: com.dino.prueba.TaskStore$list$lambda$5$$inlined$thenBy$2
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    int previousCompare = comparator2.compare(t, t2);
                    if (previousCompare != 0) {
                        return previousCompare;
                    }
                    JSONObject it2 = (JSONObject) t;
                    String strOptString = it2.optString("creada");
                    JSONObject it3 = (JSONObject) t2;
                    return ComparisonsKt.compareValues(strOptString, it3.optString("creada"));
                }
            });
        }
        return listSortedWith;
    }

    public final JSONObject create(Context context, JSONObject data) {
        JSONObject task;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        synchronized (lock) {
            TaskStore taskStore = INSTANCE;
            JSONObject jSONObject = new JSONObject();
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            JSONObject jSONObjectPut = jSONObject.put("id", kotlin.text.StringsKt.take(kotlin.text.StringsKt.replace$default(string, "-", "", false, 4, (Object) null), 12)).put("creada", LocalDateTime.now().format(stampSec)).put("desde", INSTANCE.nowMin().format(stampMin));
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            task = taskStore.clean(jSONObjectPut, data);
            String problem = INSTANCE.problem(task);
            if (!kotlin.text.StringsKt.isBlank(problem)) {
                throw new IllegalArgumentException(problem);
            }
            INSTANCE.stamp(task);
            List<JSONObject> list = INSTANCE.read(context);
            list.add(task);
            INSTANCE.write(context, list);
            INSTANCE.scheduleAll(context);
        }
        return task;
    }

    public final JSONObject update(Context context, String id, JSONObject data) {
        JSONObject task;
        boolean z;
        String it;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(data, "data");
        synchronized (lock) {
            List<JSONObject> list = INSTANCE.read(context);
            int index$iv = 0;
            Iterator<JSONObject> it2 = list.iterator();
            while (true) {
                if (it2.hasNext()) {
                    Object item$iv = it2.next();
                    JSONObject it3 = (JSONObject) item$iv;
                    if (Intrinsics.areEqual(it3.optString("id"), id)) {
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
                throw new NoSuchElementException("Esa tarea ya no existe.");
            }
            task = INSTANCE.clean(list.get(index), data);
            String problem = INSTANCE.problem(task);
            if (!kotlin.text.StringsKt.isBlank(problem)) {
                throw new IllegalArgumentException(problem);
            }
            Iterable keys = CollectionsKt.listOf(new String[]{"fecha", "hora", "repetir", "dias", "diasMes", "cron", "activa", "hecha"});
            Iterable $this$any$iv = keys;
            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                Iterator it4 = $this$any$iv.iterator();
                do {
                    if (it4.hasNext()) {
                        Object element$iv = it4.next();
                        it = (String) element$iv;
                        z = true;
                    } else {
                        z = false;
                        break;
                    }
                } while (!data.has(it));
            } else {
                z = false;
            }
            if (z) {
                task.put("desde", INSTANCE.nowMin().format(stampMin));
            }
            INSTANCE.stamp(task);
            list.set(index, task);
            INSTANCE.write(context, list);
            INSTANCE.scheduleAll(context);
        }
        return task;
    }

    public final boolean delete(Context context, String id) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(id, "id");
        synchronized (lock) {
            List<JSONObject> list = INSTANCE.read(context);
            List<JSONObject> $this$filter$iv = list;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                JSONObject it = (JSONObject) element$iv$iv;
                if (true ^ Intrinsics.areEqual(it.optString("id"), id)) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            List kept = (List) destination$iv$iv;
            if (kept.size() == list.size()) {
                return false;
            }
            INSTANCE.write(context, kept);
            INSTANCE.cancel(context, id);
            INSTANCE.scheduleAll(context);
            return true;
        }
    }

    public final JSONObject find(Context context, String text) throws JSONException {
        Object element$iv;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        String needle = kotlin.text.StringsKt.trim(kotlin.text.StringsKt.trim(kotlin.text.StringsKt.trim(text).toString(), new char[]{'[', ']'})).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(needle, "toLowerCase(...)");
        JSONObject jSONObject = null;
        if (kotlin.text.StringsKt.isBlank(needle)) {
            return null;
        }
        Iterable iterable = read(context);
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
            return it2;
        }
        Iterable $this$filter$iv = iterable;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String strOptString = ((JSONObject) element$iv$iv).optString("titulo");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            String lowerCase = kotlin.text.StringsKt.trim(strOptString).toString().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (Intrinsics.areEqual(lowerCase, needle)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List exact = (List) destination$iv$iv;
        if (exact.size() == 1) {
            return (JSONObject) exact.get(0);
        }
        Iterable $this$filter$iv2 = iterable;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv2) {
            String strOptString2 = ((JSONObject) element$iv$iv2).optString("titulo");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            String lowerCase2 = strOptString2.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            String needle2 = needle;
            List exact2 = exact;
            if (kotlin.text.StringsKt.contains$default(lowerCase2, needle, false, 2, (Object) null)) {
                destination$iv$iv2.add(element$iv$iv2);
            }
            jSONObject = null;
            exact = exact2;
            needle = needle2;
        }
        List matches = (List) destination$iv$iv2;
        return matches.size() == 1 ? (JSONObject) matches.get(0) : jSONObject;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final String tool(Context context, JSONObject args) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(args, "args");
        String strOptString = args.optString("accion");
        if (kotlin.text.StringsKt.isBlank(strOptString)) {
            strOptString = "listar";
        }
        Intrinsics.checkNotNullExpressionValue(strOptString, "ifBlank(...)");
        String action = kotlin.text.StringsKt.trim(strOptString).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(action, "toLowerCase(...)");
        LocalDateTime now = LocalDateTime.now();
        String header = "Ahora es " + ((Object) WEEKDAYS_ES.get(now.getDayOfWeek().getValue() - 1)) + " " + now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")) + ".";
        try {
            if (Intrinsics.areEqual(action, "listar")) {
                List shown = list(context);
                if (!args.optBoolean("todas")) {
                    List $this$filter$iv = shown;
                    Collection destination$iv$iv = new ArrayList();
                    for (Object element$iv$iv : $this$filter$iv) {
                        JSONObject it = (JSONObject) element$iv$iv;
                        List items = shown;
                        if (!it.optBoolean("hecha")) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                        shown = items;
                    }
                    shown = (List) destination$iv$iv;
                }
                String strJoinToString$default = CollectionsKt.joinToString$default(shown, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1<JSONObject, CharSequence>() { // from class: com.dino.prueba.TaskStore$tool$body$1
                    public final CharSequence invoke(JSONObject it2) {
                        Intrinsics.checkNotNullParameter(it2, "it");
                        return TaskStore.INSTANCE.m406short(it2);
                    }
                }, 30, (Object) null);
                if (kotlin.text.StringsKt.isBlank(strJoinToString$default)) {
                    strJoinToString$default = "No hay tareas pendientes.";
                }
                String body = strJoinToString$default;
                return header + "\n" + body;
            }
            if (Intrinsics.areEqual(action, "crear")) {
                JSONObject task = stamp(create(context, fromTool(args)));
                return header + "\nCreé " + m406short(task);
            }
            String strOptString2 = args.optString("id");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            JSONObject target = find(context, strOptString2);
            if (target == null) {
                String strOptString3 = args.optString("buscar");
                Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                target = find(context, strOptString3);
                if (target == null) {
                    return header + "\nNo encontré una sola tarea con eso. Llama listar y usa el id.";
                }
            }
            switch (action.hashCode()) {
                case -1402931747:
                    if (action.equals("completar")) {
                        String strOptString4 = target.optString("id");
                        Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                        JSONObject jSONObjectPut = new JSONObject().put("hecha", true);
                        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                        JSONObject task2 = update(context, strOptString4, jSONObjectPut);
                        return "Marqué como hecha: " + task2.optString("titulo") + ".";
                    }
                    break;
                    break;
                case -1383290818:
                    if (action.equals("borrar")) {
                        String strOptString5 = target.optString("id");
                        Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
                        delete(context, strOptString5);
                        return "Borré " + m406short(stamp(target));
                    }
                    break;
                    break;
                case -1307828293:
                    if (action.equals("editar")) {
                        String strOptString6 = target.optString("id");
                        Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
                        JSONObject task3 = stamp(update(context, strOptString6, fromTool(args)));
                        return header + "\nActualicé: " + m406short(task3);
                    }
                    break;
                    break;
                case 1080362759:
                    if (action.equals("reabrir")) {
                        String strOptString7 = target.optString("id");
                        Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
                        JSONObject jSONObjectPut2 = new JSONObject().put("hecha", false).put("activa", true);
                        Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "put(...)");
                        JSONObject task4 = stamp(update(context, strOptString7, jSONObjectPut2));
                        return "La volví a dejar pendiente: " + m406short(task4);
                    }
                    break;
                    break;
            }
            return "Acción desconocida. Usa listar, crear, editar, completar, reabrir o borrar.";
        } catch (IllegalArgumentException error) {
            String message = error.getMessage();
            if (message == null) {
                message = "No pude guardar la tarea.";
            }
            return message;
        } catch (NoSuchElementException e) {
            return "Esa tarea ya no existe.";
        }
    }

    public final String test(Context context, String id) throws JSONException {
        Object element$iv;
        JSONObject it;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(id, "id");
        Iterable $this$firstOrNull$iv = list(context);
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (JSONObject) element$iv;
        } while (!Intrinsics.areEqual(it.optString("id"), id));
        JSONObject task = (JSONObject) element$iv;
        if (task == null) {
            throw new NoSuchElementException("Esa tarea ya no existe.");
        }
        String result = runAction(context, task);
        if (!kotlin.text.StringsKt.isBlank(result)) {
            saveResult(context, id, result);
        }
        JSONObject jSONObjectPut = new JSONObject(task.toString()).put("resultado", result);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        announceDone(context, jSONObjectPut);
        return result;
    }

    public final void onAlarm(Context context, String id) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        if (PhoneId.INSTANCE.mismatch(context)) {
            return;
        }
        fireDue(context);
        String str = id;
        if (!(str == null || kotlin.text.StringsKt.isBlank(str))) {
            scheduleAll(context);
        }
    }

    public final void start(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (PhoneId.INSTANCE.mismatch(context)) {
            return;
        }
        migrate(context);
        scheduleAll(context);
        fireDue(context);
        TaskClock.INSTANCE.start(context);
    }

    public final void fireDue(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (PhoneId.INSTANCE.mismatch(context)) {
            return;
        }
        List<JSONObject> listTick = tick(context);
        if (listTick.isEmpty()) {
            scheduleAll(context);
            return;
        }
        announce(context, listTick, true);
        List<JSONObject> $this$forEach$iv = listTick;
        for (Object element$iv : $this$forEach$iv) {
            final JSONObject task = (JSONObject) element$iv;
            JSONObject jSONObjectOptJSONObject = task.optJSONObject("accion");
            String kind = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("tipo") : null;
            if (kind == null) {
                kind = "ninguna";
            } else {
                Intrinsics.checkNotNull(kind);
            }
            if (SetsKt.setOf(new String[]{"programa", "cmd", "ia"}).contains(kind)) {
                ThreadsKt.thread$default(false, true, (ClassLoader) null, "tarea-accion", 0, new Function0<Unit>() { // from class: com.dino.prueba.TaskStore$fireDue$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() throws JSONException {
                        m407invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m407invoke() throws JSONException {
                        TaskStore.INSTANCE.finish(context, task);
                    }
                }, 21, (Object) null);
            }
        }
        scheduleAll(context);
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [java.time.ZonedDateTime] */
    public final void scheduleAll(Context context) throws JSONException {
        int i;
        Context context2 = context;
        Intrinsics.checkNotNullParameter(context2, "context");
        AlarmManager manager = (AlarmManager) context2.getSystemService(AlarmManager.class);
        if (manager == null) {
            return;
        }
        LocalDateTime now = LocalDateTime.now();
        Iterable $this$forEach$iv = read(context);
        for (Object element$iv : $this$forEach$iv) {
            JSONObject task = (JSONObject) element$iv;
            String id = task.optString("id");
            TaskStore taskStore = INSTANCE;
            LocalDateTime localDateTimeMinusSeconds = now.minusSeconds(1L);
            Intrinsics.checkNotNullExpressionValue(localDateTimeMinusSeconds, "minusSeconds(...)");
            LocalDateTime next = taskStore.nextRun(task, localDateTimeMinusSeconds);
            if (next == null) {
                TaskStore taskStore2 = INSTANCE;
                Intrinsics.checkNotNull(id);
                taskStore2.cancel(context2, id);
            } else {
                long at = next.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
                Intent intent = new Intent(context2, (Class<?>) DinoAlarmReceiver.class).putExtra("task", id);
                Intrinsics.checkNotNullExpressionValue(intent, "putExtra(...)");
                PendingIntent pending = PendingIntent.getBroadcast(context2, id.hashCode(), intent, 201326592);
                try {
                    if (Build.VERSION.SDK_INT >= 31 && manager.canScheduleExactAlarms()) {
                        manager.setExactAndAllowWhileIdle(0, at, pending);
                    } else {
                        i = 0;
                        try {
                            manager.setAndAllowWhileIdle(0, at, pending);
                        } catch (Exception e) {
                            manager.set(i, at, pending);
                        }
                    }
                } catch (Exception e2) {
                    i = 0;
                }
            }
            context2 = context;
        }
    }

    public final LocalDateTime nextRun(JSONObject task, LocalDateTime after) {
        boolean ok;
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(after, "after");
        boolean z = true;
        if (task.optBoolean("activa", true) && !task.optBoolean("hecha")) {
            String strOptString = task.optString("repetir");
            if (kotlin.text.StringsKt.isBlank(strOptString)) {
                strOptString = "una";
            }
            String repeat = strOptString;
            if (Intrinsics.areEqual(repeat, "cron")) {
                try {
                    String strOptString2 = task.optString("cron");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    LocalDateTime found = cronNext(strOptString2, after);
                    LocalDate localDateStartDate = startDate(task);
                    LocalDateTime start = localDateStartDate != null ? localDateStartDate.atStartOfDay() : null;
                    while (found != null && start != null && found.isBefore(start)) {
                        String strOptString3 = task.optString("cron");
                        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                        found = cronNext(strOptString3, found);
                    }
                    return found;
                } catch (Exception e) {
                    return null;
                }
            }
            Pair<Integer, Integer> pairHourOf = hourOf(task);
            int hour = ((Number) pairHourOf.component1()).intValue();
            int minute = ((Number) pairHourOf.component2()).intValue();
            LocalDate start2 = startDate(task);
            if (start2 == null) {
                start2 = LocalDate.now();
            }
            if (Intrinsics.areEqual(repeat, "una")) {
                LocalDateTime moment = start2.atTime(hour, minute);
                if (moment.isAfter(after)) {
                    return moment;
                }
                return null;
            }
            Set<Integer> setIntSet = intSet(task.optJSONArray("dias"), 1, 7);
            Set<Integer> setIntSet2 = intSet(task.optJSONArray("diasMes"), 1, 31);
            LocalDate localDate = start2.isAfter(after.toLocalDate()) ? start2 : after.toLocalDate();
            int i = 0;
            while (i < 732) {
                if (Intrinsics.areEqual(repeat, "diario")) {
                    ok = z;
                } else {
                    ok = Intrinsics.areEqual(repeat, "semana") ? setIntSet.contains(Integer.valueOf(localDate.getDayOfWeek().getValue())) : setIntSet2.contains(Integer.valueOf(localDate.getDayOfMonth()));
                }
                if (ok) {
                    LocalDateTime moment2 = localDate.atTime(hour, minute);
                    if (moment2.isAfter(after)) {
                        return moment2;
                    }
                }
                localDate = localDate.plusDays(1L);
                i++;
                z = true;
            }
            return null;
        }
        return null;
    }

    public final String describe(JSONObject task) {
        Intrinsics.checkNotNullParameter(task, "task");
        String strOptString = task.optString("repetir");
        if (kotlin.text.StringsKt.isBlank(strOptString)) {
            strOptString = "una";
        }
        String repeat = strOptString;
        String strOptString2 = task.optString("hora");
        if (kotlin.text.StringsKt.isBlank(strOptString2)) {
            strOptString2 = "09:00";
        }
        String hour = strOptString2;
        if (repeat != null) {
            switch (repeat.hashCode()) {
                case -1332079844:
                    if (repeat.equals("diario")) {
                        return "todos los días a las " + hour;
                    }
                    break;
                case -905995367:
                    String str = "semana";
                    if (repeat.equals("semana")) {
                        Iterable $this$map$iv = CollectionsKt.sorted(intSet(task.optJSONArray("dias"), 1, 7));
                        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                        for (Object item$iv$iv : $this$map$iv) {
                            int it = ((Number) item$iv$iv).intValue();
                            destination$iv$iv.add(WEEKDAYS_ES.get(it - 1));
                            str = str;
                        }
                        String str2 = str;
                        List names = (List) destination$iv$iv;
                        String strJoinToString$default = CollectionsKt.joinToString$default(names, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
                        if (kotlin.text.StringsKt.isBlank(strJoinToString$default)) {
                            strJoinToString$default = str2;
                        }
                        return "cada " + ((Object) strJoinToString$default) + " a las " + hour;
                    }
                    break;
                case 107995:
                    if (repeat.equals("mes")) {
                        String days = CollectionsKt.joinToString$default(CollectionsKt.sorted(intSet(task.optJSONArray("diasMes"), 1, 31)), ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
                        String str3 = days;
                        if (kotlin.text.StringsKt.isBlank(str3)) {
                            str3 = "?";
                        }
                        String days2 = "los días " + ((Object) str3) + " de cada mes a las " + hour;
                        return days2;
                    }
                    break;
                case 115944:
                    if (repeat.equals("una")) {
                        return "el " + task.optString("fecha") + " a las " + hour;
                    }
                    break;
            }
        }
        return "cron «" + task.optString("cron") + "»";
    }

    public final String runAction(Context context, JSONObject task) {
        String output;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(task, "task");
        JSONObject jSONObjectOptJSONObject = task.optJSONObject("accion");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        JSONObject action = jSONObjectOptJSONObject;
        String kind = action.optString("tipo");
        String strOptString = action.optString("valor");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String value = kotlin.text.StringsKt.trim(strOptString).toString();
        if (!Intrinsics.areEqual(kind, "ia")) {
            if (!SetsKt.setOf(new String[]{"programa", "cmd"}).contains(kind) || kotlin.text.StringsKt.isBlank(value)) {
                return "";
            }
            try {
                if (Intrinsics.areEqual(kind, "programa")) {
                    output = openTarget(context, value);
                } else {
                    String output2 = new PhoneTools(context).runShell(value, 300L);
                    output = kotlin.text.StringsKt.take(kotlin.text.StringsKt.trim(output2).toString(), 600);
                }
                return output;
            } catch (Exception error) {
                return "No pude ejecutar la acción: " + error.getMessage();
            }
        }
        String order = aiOrder(task);
        if (kotlin.text.StringsKt.isBlank(order)) {
            return "No hay nada escrito para que la IA lo ejecute.";
        }
        try {
            UserStore store = new UserStore(context);
            GeminiClient client = new GeminiClient(store, new PhoneTools(context));
            String strMascot = store.mascot();
            if (strMascot.length() > 0) {
                StringBuilder sb = new StringBuilder();
                char it = strMascot.charAt(0);
                String strValueOf = String.valueOf(it);
                Intrinsics.checkNotNull(strValueOf, "null cannot be cast to non-null type java.lang.String");
                String upperCase = strValueOf.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                StringBuilder sbAppend = sb.append((Object) upperCase);
                String strSubstring = strMascot.substring(1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                strMascot = sbAppend.append(strSubstring).toString();
            }
            String who = strMascot;
            String strTake = kotlin.text.StringsKt.take(kotlin.text.StringsKt.trim((String) BuildersKt.runBlocking$default((CoroutineContext) null, new AnonymousClass1(client, order, who, null), 1, (Object) null)).toString(), 800);
            if (kotlin.text.StringsKt.isBlank(strTake)) {
                strTake = "La IA terminó sin decir qué hizo.";
            }
            return strTake;
        } catch (Exception error2) {
            return kotlin.text.StringsKt.take("La IA no pudo ejecutarla: " + error2.getMessage(), 800);
        }
    }

    /* JADX INFO: renamed from: com.dino.prueba.TaskStore$runAction$1, reason: invalid class name */
    /* JADX INFO: compiled from: TaskStore.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.dino.prueba.TaskStore$runAction$1", f = "TaskStore.kt", i = {}, l = {293}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ GeminiClient $client;
        final /* synthetic */ String $order;
        final /* synthetic */ String $who;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(GeminiClient geminiClient, String str, String str2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$client = geminiClient;
            this.$order = str;
            this.$who = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$client, this.$order, this.$who, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    GeminiClient geminiClient = this.$client;
                    List listListOf = CollectionsKt.listOf(TuplesKt.to("user", "Ejecuta esta tarea programada y di qué hiciste:\n" + this.$order));
                    String str = this.$who;
                    this.label = 1;
                    Object objAsk = geminiClient.ask(listListOf, (8 & 2) != 0 ? "Dino" : str, (8 & 4) != 0 ? CollectionsKt.emptyList() : null, (8 & 8) != 0 ? false : false, new Function1<String, Unit>() { // from class: com.dino.prueba.TaskStore.runAction.1.1
                        public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                            invoke((String) p1);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(String it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                        }
                    }, (Continuation) this);
                    return objAsk == coroutine_suspended ? coroutine_suspended : objAsk;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void finish(Context context, JSONObject task) throws JSONException {
        String result;
        try {
            result = runAction(context, task);
        } catch (Exception error) {
            result = "No pude ejecutar la acción: " + error.getMessage();
        }
        if (kotlin.text.StringsKt.isBlank(result)) {
            return;
        }
        String strOptString = task.optString("id");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        saveResult(context, strOptString, result);
        JSONObject jSONObjectOptJSONObject = task.optJSONObject("accion");
        String kind = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("tipo") : null;
        if (CollectionsKt.contains(SetsKt.setOf(new String[]{"ia", "cmd", "programa"}), kind)) {
            JSONObject jSONObjectPut = new JSONObject(task.toString()).put("resultado", result);
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            announceDone(context, jSONObjectPut);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0075  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c5  */
    private final void announce(Context context, List<? extends JSONObject> avisos, boolean telegram) throws JSONException {
        boolean z;
        boolean z2;
        if (telegram) {
            telegramNotify(context, avisos);
        }
        if (new UserStore(context).alertaTareas()) {
            String lang = new UserStore(context).language();
            NotifTexts copy = NotifTexts.INSTANCE.of(lang);
            List items = CollectionsKt.take(avisos, 5);
            if (items.isEmpty()) {
                return;
            }
            List $this$filter$iv = items;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                JSONObject it = (JSONObject) element$iv$iv;
                if (Intrinsics.areEqual(INSTANCE.kindOf(it), "ninguna")) {
                    String strOptString = it.optString("resultado");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    if (kotlin.text.StringsKt.isBlank(strOptString)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } else {
                    z2 = false;
                }
                if (z2) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            List reminders = (List) destination$iv$iv;
            List $this$filter$iv2 = items;
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv2 : $this$filter$iv2) {
                JSONObject it2 = (JSONObject) element$iv$iv2;
                String lang2 = lang;
                if (Intrinsics.areEqual(INSTANCE.kindOf(it2), "ninguna")) {
                    String strOptString2 = it2.optString("resultado");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    if (!kotlin.text.StringsKt.isBlank(strOptString2)) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = true;
                }
                if (z) {
                    destination$iv$iv2.add(element$iv$iv2);
                }
                lang = lang2;
            }
            Iterable tasks = (List) destination$iv$iv2;
            if (!reminders.isEmpty()) {
                ReminderCue.INSTANCE.present(context, reminders);
            }
            Iterable $this$forEach$iv = tasks;
            for (Object element$iv : $this$forEach$iv) {
                JSONObject item = (JSONObject) element$iv;
                String strOptString3 = item.optString("titulo");
                if (kotlin.text.StringsKt.isBlank(strOptString3)) {
                    strOptString3 = copy.getReminder();
                }
                String title = strOptString3;
                String line = INSTANCE.alertLine(item, copy);
                AlertHub alertHub = AlertHub.INSTANCE;
                Intrinsics.checkNotNull(title);
                String str = line;
                if (kotlin.text.StringsKt.isBlank(str)) {
                    str = title;
                }
                Intrinsics.checkNotNullExpressionValue(str, "ifBlank(...)");
                alertHub.notice(context, title, kotlin.text.StringsKt.take(str, 250), false);
            }
        }
    }

    private final void announceDone(Context context, JSONObject task) {
        if (new UserStore(context).alertaTareas()) {
            NotifTexts copy = NotifTexts.INSTANCE.of(new UserStore(context).language());
            String strOptString = task.optString("titulo");
            if (kotlin.text.StringsKt.isBlank(strOptString)) {
                strOptString = copy.getReminder();
            }
            String title = strOptString;
            String strOptString2 = task.optString("resultado");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            String string = kotlin.text.StringsKt.trim(strOptString2).toString();
            if (kotlin.text.StringsKt.isBlank(string)) {
                string = title;
            }
            String result = string;
            AlertHub alertHub = AlertHub.INSTANCE;
            Intrinsics.checkNotNull(title);
            Intrinsics.checkNotNull(result);
            alertHub.notice(context, title, kotlin.text.StringsKt.take(result, 250), false);
        }
    }

    private final String kindOf(JSONObject item) {
        String strOptString;
        JSONObject jSONObjectOptJSONObject = item.optJSONObject("accion");
        String str = "ninguna";
        if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString("tipo")) != null) {
            String str2 = strOptString;
            if (!kotlin.text.StringsKt.isBlank(str2)) {
                str = str2;
            }
            return str;
        }
        String strOptString2 = item.optString("accion");
        if (!kotlin.text.StringsKt.isBlank(strOptString2)) {
            str = strOptString2;
        }
        Intrinsics.checkNotNullExpressionValue(str, "ifBlank(...)");
        return str;
    }

    private final String alertLine(JSONObject item, NotifTexts copy) {
        String strOptString;
        String strOptString2 = item.optString("resultado");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        String result = kotlin.text.StringsKt.trim(strOptString2).toString();
        if (!kotlin.text.StringsKt.isBlank(result)) {
            return kotlin.text.StringsKt.take(result, 320);
        }
        String strOptString3 = item.optString("titulo");
        if (kotlin.text.StringsKt.isBlank(strOptString3)) {
            strOptString3 = copy.getReminder();
        }
        String title = strOptString3;
        JSONObject jSONObjectOptJSONObject = item.optJSONObject("accion");
        if (jSONObjectOptJSONObject == null || (strOptString = jSONObjectOptJSONObject.optString("tipo")) == null) {
            String strOptString4 = item.optString("accion");
            if (kotlin.text.StringsKt.isBlank(strOptString4)) {
                strOptString4 = "ninguna";
            }
            strOptString = strOptString4;
        }
        String action = strOptString;
        if (SetsKt.setOf(new String[]{"ia", "cmd"}).contains(action)) {
            return copy.fill(copy.getWorking(), TuplesKt.to("title", title));
        }
        if (Intrinsics.areEqual(action, "programa")) {
            return copy.fill(copy.getOpening(), TuplesKt.to("title", title));
        }
        String strOptString5 = item.optString("nota");
        Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
        String note = kotlin.text.StringsKt.trim(new Regex("\\s+").replace(strOptString5, " ")).toString();
        return (!(kotlin.text.StringsKt.isBlank(note) ^ true) || kotlin.text.StringsKt.equals(note, title, true)) ? copy.fill(copy.getReminderLine(), TuplesKt.to("title", title)) : copy.fill(copy.getReminderNote(), TuplesKt.to("title", title), TuplesKt.to("note", kotlin.text.StringsKt.take(note, 180)));
    }

    private final void telegramNotify(Context context, List<? extends JSONObject> fired) throws JSONException {
        TelegramBot.INSTANCE.bind(context);
        if (!TelegramBot.INSTANCE.abierto() || !TelegramBot.INSTANCE.tieneToken()) {
            return;
        }
        List<Pair<String, String>> $this$forEach$iv = TelegramBot.INSTANCE.personas();
        if ($this$forEach$iv.isEmpty()) {
            return;
        }
        List<? extends JSONObject> $this$forEach$iv2 = fired;
        int $i$f$forEach = 0;
        for (Object element$iv : $this$forEach$iv2) {
            JSONObject task = (JSONObject) element$iv;
            if (task.optBoolean("avisarTelegram")) {
                JSONObject jSONObjectOptJSONObject = task.optJSONObject("accion");
                String kind = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("tipo") : null;
                if (kind == null) {
                    kind = "ninguna";
                } else {
                    Intrinsics.checkNotNull(kind);
                }
                String clase = Intrinsics.areEqual(kind, "ninguna") ? "Recordatorio" : "Tarea";
                String strOptString = task.optString("titulo");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                String title = kotlin.text.StringsKt.trim(strOptString).toString();
                String strOptString2 = task.optString("nota");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                String note = kotlin.text.StringsKt.trim(strOptString2).toString();
                Object text = clase + ": " + title;
                if (!kotlin.text.StringsKt.isBlank(note)) {
                    text = text + "\n" + note;
                }
                for (Object element$iv2 : $this$forEach$iv) {
                    List<Pair<String, String>> list = $this$forEach$iv;
                    String nombre = (String) ((Pair) element$iv2).component2();
                    TelegramBot telegramBot = TelegramBot.INSTANCE;
                    Iterable $this$forEach$iv3 = $this$forEach$iv2;
                    JSONObject jSONObjectPut = new JSONObject().put("texto", text).put("persona", nombre);
                    Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                    telegramBot.enviar(jSONObjectPut);
                    $this$forEach$iv2 = $this$forEach$iv3;
                    $this$forEach$iv = list;
                    $i$f$forEach = $i$f$forEach;
                }
            }
            $this$forEach$iv2 = $this$forEach$iv2;
            $this$forEach$iv = $this$forEach$iv;
            $i$f$forEach = $i$f$forEach;
        }
    }

    private final List<JSONObject> tick(Context context) {
        List fired;
        int i;
        Iterable $this$forEach$iv;
        Collection destination$iv$iv;
        synchronized (lock) {
            int i2 = 0;
            LocalDateTime now = LocalDateTime.now();
            List<JSONObject> list = INSTANCE.read(context);
            fired = new ArrayList();
            boolean changed = false;
            List<JSONObject> $this$forEach$iv2 = list;
            for (Object element$iv : $this$forEach$iv2) {
                JSONObject item = (JSONObject) element$iv;
                if (!item.optBoolean("activa", true)) {
                    i = i2;
                    $this$forEach$iv = $this$forEach$iv2;
                } else if (item.optBoolean("hecha")) {
                    i = i2;
                    $this$forEach$iv = $this$forEach$iv2;
                } else {
                    Iterable $this$mapNotNull$iv = CollectionsKt.listOf(new String[]{"ultimaVez", "desde", "creada"});
                    Collection destination$iv$iv2 = new ArrayList();
                    Collection destination$iv$iv3 = destination$iv$iv2;
                    for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                        String key = (String) element$iv$iv$iv;
                        TaskStore taskStore = INSTANCE;
                        int i3 = i2;
                        Iterable $this$forEach$iv3 = $this$forEach$iv2;
                        String strOptString = item.optString(key);
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        LocalDateTime time = taskStore.parseTime(strOptString);
                        if (time != null) {
                            destination$iv$iv = destination$iv$iv3;
                            destination$iv$iv.add(time);
                        } else {
                            destination$iv$iv = destination$iv$iv3;
                        }
                        destination$iv$iv3 = destination$iv$iv;
                        $this$forEach$iv2 = $this$forEach$iv3;
                        i2 = i3;
                    }
                    i = i2;
                    $this$forEach$iv = $this$forEach$iv2;
                    List marks = (List) destination$iv$iv3;
                    LocalDateTime localDateTimeMinusMinutes = (LocalDateTime) CollectionsKt.maxOrNull(marks);
                    if (localDateTimeMinusMinutes == null) {
                        localDateTimeMinusMinutes = now.minusMinutes(1L);
                    }
                    LocalDateTime since = localDateTimeMinusMinutes.withSecond(0).withNano(0);
                    TaskStore taskStore2 = INSTANCE;
                    Intrinsics.checkNotNull(since);
                    LocalDateTime due = taskStore2.nextRun(item, since);
                    if (due != null && !due.isAfter(now)) {
                        item.put("ultimaVez", INSTANCE.nowMin().format(stampMin));
                        if (Duration.between(due, now).toHours() <= LATE_HOURS) {
                            fired.add(new JSONObject(item.toString()).put("atrasada", Duration.between(due, now).toMinutes() > 2));
                        }
                        changed = true;
                    }
                }
                $this$forEach$iv2 = $this$forEach$iv;
                i2 = i;
            }
            if (changed) {
                INSTANCE.write(context, list);
            }
        }
        return fired;
    }

    private final JSONObject fromTool(JSONObject args) throws JSONException {
        JSONObject data = new JSONObject();
        Iterable $this$forEach$iv = CollectionsKt.listOf(new String[]{"titulo", "nota", "fecha", "hora", "repetir", "cron"});
        for (Object element$iv : $this$forEach$iv) {
            String key = (String) element$iv;
            if (args.has(key)) {
                String strOptString = args.optString(key);
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                if (!kotlin.text.StringsKt.isBlank(strOptString)) {
                    data.put(key, args.optString(key));
                }
            }
        }
        if (args.optJSONArray("dias") != null) {
            data.put("dias", args.optJSONArray("dias"));
        }
        if (args.optJSONArray("diasMes") != null) {
            data.put("diasMes", args.optJSONArray("diasMes"));
        }
        String strOptString2 = args.optString("accionTipo");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        if (!kotlin.text.StringsKt.isBlank(strOptString2)) {
            data.put("accion", new JSONObject().put("tipo", args.optString("accionTipo")).put("valor", args.optString("accionValor")));
        }
        if (args.has("activa")) {
            data.put("activa", args.optBoolean("activa"));
        }
        if (args.has("avisarTelegram")) {
            data.put("avisarTelegram", args.optBoolean("avisarTelegram"));
        }
        if (args.has("hecha")) {
            data.put("hecha", args.optBoolean("hecha"));
        }
        return data;
    }

    private final JSONObject clean(JSONObject task, JSONObject data) throws JSONException {
        String str;
        boolean z;
        TaskStore taskStore;
        JSONObject out = new JSONObject(task.toString());
        for (Object element$iv : CollectionsKt.listOf(new String[]{"titulo", "nota", "fecha", "hora", "cron"})) {
            String key = (String) element$iv;
            if (data.has(key) && !data.isNull(key)) {
                String strOptString = data.optString(key);
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                out.put(key, kotlin.text.StringsKt.trim(strOptString).toString());
            }
        }
        if (REPEATS.contains(data.optString("repetir"))) {
            out.put("repetir", data.optString("repetir"));
        }
        JSONArray it = data.optJSONArray("dias");
        if (it != null) {
            out.put("dias", INSTANCE.sortedInts(it, 1, 7));
        }
        JSONArray it2 = data.optJSONArray("diasMes");
        if (it2 != null) {
            out.put("diasMes", INSTANCE.sortedInts(it2, 1, 31));
        }
        JSONObject action = data.optJSONObject("accion");
        if (action != null) {
            String strOptString2 = action.optString("tipo");
            if (kotlin.text.StringsKt.isBlank(strOptString2)) {
                strOptString2 = "ninguna";
            }
            String kind = strOptString2;
            str = "ninguna";
            JSONObject jSONObjectPut = new JSONObject().put("tipo", ACTIONS.contains(kind) ? kind : str);
            String strOptString3 = action.optString("valor");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
            out.put("accion", jSONObjectPut.put("valor", kotlin.text.StringsKt.trim(strOptString3).toString()));
        } else {
            str = "ninguna";
        }
        String str2 = "avisarTelegram";
        Iterable $this$forEach$iv = CollectionsKt.listOf(new String[]{"activa", "hecha", "avisarTelegram"});
        for (Object element$iv2 : $this$forEach$iv) {
            Iterable $this$forEach$iv2 = $this$forEach$iv;
            String key2 = (String) element$iv2;
            if (data.has(key2) && !data.isNull(key2)) {
                out.put(key2, data.optBoolean(key2));
            }
            $this$forEach$iv = $this$forEach$iv2;
            str2 = str2;
        }
        String str3 = str2;
        if (!out.has("accion") && (out.has("accionTipo") || out.has("accionValor"))) {
            String strOptString4 = out.optString("accionTipo");
            if (kotlin.text.StringsKt.isBlank(strOptString4)) {
                strOptString4 = str;
            }
            String kind2 = strOptString4;
            JSONObject jSONObjectPut2 = new JSONObject().put("tipo", ACTIONS.contains(kind2) ? kind2 : str);
            String strOptString5 = out.optString("accionValor");
            Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
            out.put("accion", jSONObjectPut2.put("valor", kotlin.text.StringsKt.trim(strOptString5).toString()));
        }
        String strOptString6 = out.optString("titulo");
        Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
        out.put("titulo", kotlin.text.StringsKt.take(kotlin.text.StringsKt.trim(strOptString6).toString(), 160));
        String strOptString7 = out.optString("nota");
        Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
        out.put("nota", kotlin.text.StringsKt.take(strOptString7, 4000));
        if (!REPEATS.contains(out.optString("repetir"))) {
            out.put("repetir", "una");
        }
        if (out.optJSONArray("dias") == null) {
            out.put("dias", new JSONArray());
        }
        if (out.optJSONArray("diasMes") == null) {
            out.put("diasMes", new JSONArray());
        }
        if (!out.has("cron")) {
            out.put("cron", "");
        }
        if (out.optJSONObject("accion") == null) {
            out.put("accion", new JSONObject().put("tipo", str).put("valor", ""));
        }
        if (!out.has("activa")) {
            out.put("activa", true);
        }
        if (out.has("hecha")) {
            z = false;
        } else {
            z = false;
            out.put("hecha", false);
        }
        if (!out.has(str3)) {
            out.put(str3, z);
        }
        String hourText = out.optString("hora");
        Regex regex = new Regex("\\d{1,2}:\\d{2}");
        Intrinsics.checkNotNull(hourText);
        if (regex.matches(hourText)) {
            taskStore = this;
            Pair<Integer, Integer> pairHourOf = taskStore.hourOf(out);
            int hour = ((Number) pairHourOf.component1()).intValue();
            int minute = ((Number) pairHourOf.component2()).intValue();
            String str4 = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(hour), Integer.valueOf(minute)}, 2));
            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
            out.put("hora", str4);
        } else {
            out.put("hora", "09:00");
            taskStore = this;
        }
        if (taskStore.startDate(out) == null) {
            out.put("fecha", LocalDate.now().toString());
        }
        out.remove("accionTipo");
        out.remove("accionValor");
        return out;
    }

    private final String problem(JSONObject task) {
        String strOptString = task.optString("titulo");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        if (kotlin.text.StringsKt.isBlank(strOptString)) {
            return "Falta el título de la tarea.";
        }
        String repeat = task.optString("repetir");
        if (Intrinsics.areEqual(repeat, "semana") && intSet(task.optJSONArray("dias"), 1, 7).isEmpty()) {
            return "Elige al menos un día de la semana.";
        }
        if (Intrinsics.areEqual(repeat, "mes") && intSet(task.optJSONArray("diasMes"), 1, 31).isEmpty()) {
            return "Elige al menos un día del mes.";
        }
        if (Intrinsics.areEqual(repeat, "cron")) {
            try {
                String strOptString2 = task.optString("cron");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                parseCron(strOptString2);
            } catch (Exception error) {
                return "La expresión cron no sirve: " + error.getMessage();
            }
        }
        JSONObject action = task.optJSONObject("accion");
        if (action == null) {
            action = new JSONObject();
        }
        String kind = action.optString("tipo");
        String value = action.optString("valor");
        if (SetsKt.setOf(new String[]{"programa", "cmd"}).contains(kind)) {
            Intrinsics.checkNotNull(value);
            if (kotlin.text.StringsKt.isBlank(value)) {
                return "La acción está vacía. Escribe el programa o el comando.";
            }
        }
        if (!Intrinsics.areEqual(kind, "ia")) {
            return "";
        }
        Intrinsics.checkNotNull(value);
        if (!kotlin.text.StringsKt.isBlank(value)) {
            return "";
        }
        String strOptString3 = task.optString("nota");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
        if (kotlin.text.StringsKt.isBlank(strOptString3)) {
            String strOptString4 = task.optString("titulo");
            Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
            if (kotlin.text.StringsKt.isBlank(strOptString4)) {
                return "Escribe qué debe leer y ejecutar la IA.";
            }
            return "";
        }
        return "";
    }

    private final JSONObject stamp(JSONObject task) throws JSONException {
        LocalDateTime next = nextRun(task, nowMin());
        String str = next != null ? next.format(stampMin) : null;
        if (str == null) {
            str = "";
        }
        task.put("proxima", str);
        task.put("cuando", describe(task));
        return task;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: short, reason: not valid java name */
    public final String m406short(JSONObject task) {
        String extra;
        String state = "hecha";
        if (!task.optBoolean("hecha")) {
            state = !task.optBoolean("activa", true) ? "pausada" : "pendiente";
        }
        JSONObject action = task.optJSONObject("accion");
        if (action == null) {
            action = new JSONObject();
        }
        String strOptString = action.optString("tipo");
        if (strOptString != null) {
            switch (strOptString) {
                case "programa":
                    extra = ", abre " + action.optString("valor");
                    break;
                case "ia":
                    extra = ", la ejecuta la IA";
                    break;
                case "cmd":
                    extra = ", corre el comando " + action.optString("valor");
                    break;
                default:
                    extra = "";
                    break;
            }
        } else {
            extra = "";
        }
        String strOptString2 = task.optString("nota");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        String note = kotlin.text.StringsKt.isBlank(strOptString2) ^ true ? " Nota: " + task.optString("nota") : "";
        String strOptString3 = task.optString("proxima");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
        String next = kotlin.text.StringsKt.isBlank(strOptString3) ^ true ? " Próximo aviso: " + task.optString("proxima") + "." : "";
        String kind = SetsKt.setOf(new String[]{"programa", "cmd", "ia"}).contains(action.optString("tipo")) ? "tarea" : "recordatorio";
        String telegram = task.optBoolean("avisarTelegram") ? ", avisa por Telegram" : "";
        return "[" + task.optString("id") + "] " + kind + ": " + task.optString("titulo") + " (" + state + ", " + task.optString("cuando") + extra + telegram + ")." + next + note;
    }

    private final String aiOrder(JSONObject task) {
        String strOptString;
        List lines = new ArrayList();
        String strOptString2 = task.optString("titulo");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        String title = kotlin.text.StringsKt.trim(strOptString2).toString();
        String strOptString3 = task.optString("nota");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
        String note = kotlin.text.StringsKt.trim(strOptString3).toString();
        JSONObject jSONObjectOptJSONObject = task.optJSONObject("accion");
        String order = (jSONObjectOptJSONObject == null || (strOptString = jSONObjectOptJSONObject.optString("valor")) == null) ? null : kotlin.text.StringsKt.trim(strOptString).toString();
        if (order == null) {
            order = "";
        }
        if (!kotlin.text.StringsKt.isBlank(title)) {
            lines.add("Título: " + title);
        }
        if (!kotlin.text.StringsKt.isBlank(note)) {
            lines.add("Nota: " + note);
        }
        if (!kotlin.text.StringsKt.isBlank(order)) {
            lines.add("Instrucción: " + order);
        }
        return CollectionsKt.joinToString$default(lines, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    private final String openTarget(Context context, String value) {
        String target = kotlin.text.StringsKt.trim(kotlin.text.StringsKt.trim(value).toString(), new char[]{'\"'});
        if (kotlin.text.StringsKt.startsWith$default(target, "http://", false, 2, (Object) null) || kotlin.text.StringsKt.startsWith$default(target, "https://", false, 2, (Object) null)) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(target)).addFlags(268435456);
            Intrinsics.checkNotNullExpressionValue(intent, "addFlags(...)");
            context.startActivity(intent);
            return "Abrí " + target;
        }
        File file = new File(target);
        if (file.exists()) {
            Uri uri = FileProvider.getUriForFile(context, context.getPackageName() + ".files", file);
            Intent intent2 = new Intent("android.intent.action.VIEW");
            String type = context.getContentResolver().getType(uri);
            if (type == null) {
                type = "*/*";
            }
            Intent intent3 = intent2.setDataAndType(uri, type).addFlags(268435457);
            Intrinsics.checkNotNullExpressionValue(intent3, "addFlags(...)");
            context.startActivity(intent3);
            return "Abrí " + target;
        }
        return new PhoneTools(context).openApp(target);
    }

    private final void saveResult(Context context, String id, String result) {
        synchronized (lock) {
            List<JSONObject> list = INSTANCE.read(context);
            List<JSONObject> $this$forEach$iv = list;
            for (Object element$iv : $this$forEach$iv) {
                JSONObject item = (JSONObject) element$iv;
                if (Intrinsics.areEqual(item.optString("id"), id)) {
                    item.put("ultimoResultado", kotlin.text.StringsKt.take(result, 800));
                }
            }
            INSTANCE.write(context, list);
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void migrate(Context context) {
        JSONArray array;
        synchronized (lock) {
            int i = 0;
            File file = INSTANCE.file(context);
            if (file.exists()) {
                try {
                    String raw = kotlin.text.StringsKt.trim(FilesKt.readText(file, Charsets.UTF_8)).toString();
                    if (kotlin.text.StringsKt.startsWith$default(raw, "[", false, 2, (Object) null)) {
                        try {
                            array = new JSONArray(raw);
                        } catch (Exception e) {
                            array = new JSONArray();
                        }
                        Iterable $this$mapNotNull$iv = RangesKt.until(0, array.length());
                        Collection destination$iv$iv = new ArrayList();
                        IntIterator it = $this$mapNotNull$iv.iterator();
                        while (it.hasNext()) {
                            int element$iv$iv$iv = it.nextInt();
                            int i2 = i;
                            JSONObject jSONObjectOptJSONObject = array.optJSONObject(element$iv$iv$iv);
                            if (jSONObjectOptJSONObject != null) {
                                destination$iv$iv.add(jSONObjectOptJSONObject);
                            }
                            i = i2;
                        }
                        Iterable $this$map$iv = (List) destination$iv$iv;
                        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                        for (Object item$iv$iv : $this$map$iv) {
                            JSONObject it2 = (JSONObject) item$iv$iv;
                            destination$iv$iv2.add(INSTANCE.clean(it2, new JSONObject()));
                        }
                        List items = (List) destination$iv$iv2;
                        INSTANCE.write(context, items);
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Exception e2) {
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x006e A[Catch: Exception -> 0x00e9, TryCatch #0 {Exception -> 0x00e9, blocks: (B:7:0x0016, B:16:0x004e, B:17:0x0068, B:19:0x006e, B:21:0x0080, B:13:0x003c), top: B:43:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0080 A[Catch: Exception -> 0x00e9, TRY_LEAVE, TryCatch #0 {Exception -> 0x00e9, blocks: (B:7:0x0016, B:16:0x004e, B:17:0x0068, B:19:0x006e, B:21:0x0080, B:13:0x003c), top: B:43:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:27:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:29:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:30:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c8 A[Catch: Exception -> 0x00e7, TryCatch #1 {Exception -> 0x00e7, blocks: (B:28:0x00ac, B:33:0x00c8, B:35:0x00d5), top: B:45:0x00ac }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00cd A[SYNTHETIC] */
    private final List<JSONObject> read(Context context) throws JSONException {
        JSONArray array;
        Collection destination$iv$iv;
        IntIterator it;
        JSONObject it2;
        String raw;
        JSONObject jSONObjectClean;
        String strOptString;
        migrateUnlocked(context);
        File file = file(context);
        if (!file.exists()) {
            return new ArrayList();
        }
        try {
            String raw2 = kotlin.text.StringsKt.trim(FilesKt.readText(file, Charsets.UTF_8)).toString();
            try {
                if (!kotlin.text.StringsKt.startsWith$default(raw2, "[", false, 2, (Object) null)) {
                    array = new JSONObject(raw2).optJSONArray("tareas");
                    if (array == null) {
                        array = new JSONArray();
                    }
                    Iterable $this$mapNotNull$iv = RangesKt.until(0, array.length());
                    destination$iv$iv = new ArrayList();
                    it = $this$mapNotNull$iv.iterator();
                    while (it.hasNext()) {
                        int element$iv$iv$iv = it.nextInt();
                        it2 = array.optJSONObject(element$iv$iv$iv);
                        if (it2 != null) {
                            Intrinsics.checkNotNull(it2);
                            raw = raw2;
                            strOptString = it2.optString("id");
                            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                            if (!(!kotlin.text.StringsKt.isBlank(strOptString))) {
                                it2 = null;
                            }
                            if (it2 != null) {
                                JSONObject it3 = it2;
                                file = file;
                                try {
                                    array = array;
                                    jSONObjectClean = INSTANCE.clean(it3, new JSONObject());
                                } catch (Exception e) {
                                    return new ArrayList();
                                }
                            }
                            if (jSONObjectClean != null) {
                                destination$iv$iv.add(jSONObjectClean);
                            }
                            file = file;
                            array = array;
                            raw2 = raw;
                        } else {
                            raw = raw2;
                        }
                        jSONObjectClean = null;
                        if (jSONObjectClean != null) {
                            destination$iv$iv.add(jSONObjectClean);
                        }
                        file = file;
                        array = array;
                        raw2 = raw;
                    }
                    return CollectionsKt.toMutableList((List) destination$iv$iv);
                }
                array = new JSONArray(raw2);
                Iterable $this$mapNotNull$iv2 = RangesKt.until(0, array.length());
                destination$iv$iv = new ArrayList();
                it = $this$mapNotNull$iv2.iterator();
                while (it.hasNext()) {
                    int element$iv$iv$iv2 = it.nextInt();
                    it2 = array.optJSONObject(element$iv$iv$iv2);
                    if (it2 != null) {
                        Intrinsics.checkNotNull(it2);
                        raw = raw2;
                        strOptString = it2.optString("id");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        if (!(!kotlin.text.StringsKt.isBlank(strOptString))) {
                            it2 = null;
                        }
                        if (it2 != null) {
                            JSONObject it4 = it2;
                            file = file;
                            array = array;
                            jSONObjectClean = INSTANCE.clean(it4, new JSONObject());
                        }
                        if (jSONObjectClean != null) {
                            destination$iv$iv.add(jSONObjectClean);
                        }
                        file = file;
                        array = array;
                        raw2 = raw;
                    } else {
                        raw = raw2;
                    }
                    jSONObjectClean = null;
                    if (jSONObjectClean != null) {
                        destination$iv$iv.add(jSONObjectClean);
                    }
                    file = file;
                    array = array;
                    raw2 = raw;
                }
                return CollectionsKt.toMutableList((List) destination$iv$iv);
            } catch (Exception e2) {
            }
        } catch (Exception e3) {
        }
    }

    private final void migrateUnlocked(Context context) throws JSONException {
        JSONArray array;
        File file = file(context);
        if (file.exists()) {
            try {
                String raw = kotlin.text.StringsKt.trim(FilesKt.readText(file, Charsets.UTF_8)).toString();
                if (kotlin.text.StringsKt.startsWith$default(raw, "[", false, 2, (Object) null)) {
                    try {
                        array = new JSONArray(raw);
                    } catch (Exception e) {
                        array = new JSONArray();
                    }
                    Iterable $this$mapNotNull$iv = RangesKt.until(0, array.length());
                    Collection destination$iv$iv = new ArrayList();
                    IntIterator it = $this$mapNotNull$iv.iterator();
                    while (it.hasNext()) {
                        int element$iv$iv$iv = it.nextInt();
                        JSONObject jSONObjectOptJSONObject = array.optJSONObject(element$iv$iv$iv);
                        if (jSONObjectOptJSONObject != null) {
                            destination$iv$iv.add(jSONObjectOptJSONObject);
                        }
                    }
                    Iterable $this$map$iv = (List) destination$iv$iv;
                    Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    for (Object item$iv$iv : $this$map$iv) {
                        JSONObject it2 = (JSONObject) item$iv$iv;
                        destination$iv$iv2.add(INSTANCE.clean(it2, new JSONObject()));
                    }
                    List items = (List) destination$iv$iv2;
                    write(context, items);
                }
            } catch (Exception e2) {
            }
        }
    }

    private final void write(Context context, List<? extends JSONObject> items) throws JSONException {
        File file = file(context);
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        JSONArray array = new JSONArray();
        List<? extends JSONObject> $this$forEach$iv = items;
        for (Object element$iv : $this$forEach$iv) {
            JSONObject it = (JSONObject) element$iv;
            array.put(it);
        }
        String text = new JSONObject().put("tareas", array).toString(2);
        File tmp = new File(file.getParentFile(), "tareas.json.tmp");
        Intrinsics.checkNotNull(text);
        FilesKt.writeText(tmp, text, Charsets.UTF_8);
        if (!tmp.renameTo(file)) {
            FilesKt.writeText(file, text, Charsets.UTF_8);
            tmp.delete();
        }
    }

    private final void cancel(Context context, String id) {
        AlarmManager manager = (AlarmManager) context.getSystemService(AlarmManager.class);
        if (manager == null) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) DinoAlarmReceiver.class);
        PendingIntent pending = PendingIntent.getBroadcast(context, id.hashCode(), intent, 603979776);
        if (pending == null) {
            return;
        }
        manager.cancel(pending);
    }

    private final LocalDateTime nowMin() {
        LocalDateTime localDateTimeWithNano = LocalDateTime.now().withSecond(0).withNano(0);
        Intrinsics.checkNotNullExpressionValue(localDateTimeWithNano, "withNano(...)");
        return localDateTimeWithNano;
    }

    private final LocalDateTime parseTime(String raw) {
        String text = kotlin.text.StringsKt.trim(raw).toString();
        LocalDateTime localDateTime = null;
        if (kotlin.text.StringsKt.isBlank(text)) {
            return null;
        }
        try {
            return LocalDateTime.parse(kotlin.text.StringsKt.take(text, 19));
        } catch (Exception e) {
            try {
                localDateTime = LocalDateTime.parse(kotlin.text.StringsKt.take(text, 16), stampMin);
            } catch (Exception e2) {
            }
            return localDateTime;
        }
    }

    private final LocalDate startDate(JSONObject task) {
        try {
            return LocalDate.parse(task.optString("fecha"));
        } catch (Exception e) {
            return null;
        }
    }

    private final Pair<Integer, Integer> hourOf(JSONObject task) {
        Regex regex = new Regex("(\\d{1,2}):(\\d{2})");
        String strOptString = task.optString("hora");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        MatchResult match = regex.matchEntire(kotlin.text.StringsKt.trim(strOptString).toString());
        return match == null ? TuplesKt.to(9, 0) : TuplesKt.to(Integer.valueOf(RangesKt.coerceIn(Integer.parseInt((String) match.getGroupValues().get(1)), 0, 23)), Integer.valueOf(RangesKt.coerceIn(Integer.parseInt((String) match.getGroupValues().get(2)), 0, 59)));
    }

    private final Set<Integer> intSet(JSONArray array, int low, int high) {
        JSONArray jSONArray = array;
        if (jSONArray == null) {
            return SetsKt.emptySet();
        }
        Iterable $this$mapNotNull$iv = RangesKt.until(0, array.length());
        Collection destination$iv$iv = new ArrayList();
        IntIterator it = $this$mapNotNull$iv.iterator();
        while (it.hasNext()) {
            int element$iv$iv$iv = it.nextInt();
            Integer numValueOf = Integer.valueOf(jSONArray.optInt(element$iv$iv$iv));
            int value = numValueOf.intValue();
            if (!(low <= value && value <= high)) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                destination$iv$iv.add(numValueOf);
            }
            jSONArray = array;
        }
        return CollectionsKt.toSet((List) destination$iv$iv);
    }

    private final JSONArray sortedInts(JSONArray array, int low, int high) {
        JSONArray out = new JSONArray();
        Iterable $this$forEach$iv = CollectionsKt.sorted(intSet(array, low, high));
        for (Object element$iv : $this$forEach$iv) {
            int it = ((Number) element$iv).intValue();
            out.put(it);
        }
        return out;
    }

    /* JADX INFO: compiled from: TaskStore.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B[\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0002\u0010\fJ\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\nHÆ\u0003J\t\u0010\u001c\u001a\u00020\nHÆ\u0003Jm\u0010\u001d\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\n2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0004HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011¨\u0006#"}, d2 = {"Lcom/dino/prueba/TaskStore$Cron;", "", "minutes", "", "", "hours", "doms", "months", "dows", "anyDom", "", "anyDow", "(Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;ZZ)V", "getAnyDom", "()Z", "getAnyDow", "getDoms", "()Ljava/util/Set;", "getDows", "getHours", "getMinutes", "getMonths", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    private static final /* data */ class Cron {
        private final boolean anyDom;
        private final boolean anyDow;
        private final Set<Integer> doms;
        private final Set<Integer> dows;
        private final Set<Integer> hours;
        private final Set<Integer> minutes;
        private final Set<Integer> months;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Cron copy$default(Cron cron, Set set, Set set2, Set set3, Set set4, Set set5, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                set = cron.minutes;
            }
            if ((i & 2) != 0) {
                set2 = cron.hours;
            }
            Set set6 = set2;
            if ((i & 4) != 0) {
                set3 = cron.doms;
            }
            Set set7 = set3;
            if ((i & 8) != 0) {
                set4 = cron.months;
            }
            Set set8 = set4;
            if ((i & 16) != 0) {
                set5 = cron.dows;
            }
            Set set9 = set5;
            if ((i & 32) != 0) {
                z = cron.anyDom;
            }
            boolean z3 = z;
            if ((i & 64) != 0) {
                z2 = cron.anyDow;
            }
            return cron.copy(set, set6, set7, set8, set9, z3, z2);
        }

        public final Set<Integer> component1() {
            return this.minutes;
        }

        public final Set<Integer> component2() {
            return this.hours;
        }

        public final Set<Integer> component3() {
            return this.doms;
        }

        public final Set<Integer> component4() {
            return this.months;
        }

        public final Set<Integer> component5() {
            return this.dows;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getAnyDom() {
            return this.anyDom;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getAnyDow() {
            return this.anyDow;
        }

        public final Cron copy(Set<Integer> minutes, Set<Integer> hours, Set<Integer> doms, Set<Integer> months, Set<Integer> dows, boolean anyDom, boolean anyDow) {
            Intrinsics.checkNotNullParameter(minutes, "minutes");
            Intrinsics.checkNotNullParameter(hours, "hours");
            Intrinsics.checkNotNullParameter(doms, "doms");
            Intrinsics.checkNotNullParameter(months, "months");
            Intrinsics.checkNotNullParameter(dows, "dows");
            return new Cron(minutes, hours, doms, months, dows, anyDom, anyDow);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Cron)) {
                return false;
            }
            Cron cron = (Cron) other;
            return Intrinsics.areEqual(this.minutes, cron.minutes) && Intrinsics.areEqual(this.hours, cron.hours) && Intrinsics.areEqual(this.doms, cron.doms) && Intrinsics.areEqual(this.months, cron.months) && Intrinsics.areEqual(this.dows, cron.dows) && this.anyDom == cron.anyDom && this.anyDow == cron.anyDow;
        }

        public int hashCode() {
            return (((((((((((this.minutes.hashCode() * 31) + this.hours.hashCode()) * 31) + this.doms.hashCode()) * 31) + this.months.hashCode()) * 31) + this.dows.hashCode()) * 31) + Boolean.hashCode(this.anyDom)) * 31) + Boolean.hashCode(this.anyDow);
        }

        public String toString() {
            return "Cron(minutes=" + this.minutes + ", hours=" + this.hours + ", doms=" + this.doms + ", months=" + this.months + ", dows=" + this.dows + ", anyDom=" + this.anyDom + ", anyDow=" + this.anyDow + ")";
        }

        public Cron(Set<Integer> set, Set<Integer> set2, Set<Integer> set3, Set<Integer> set4, Set<Integer> set5, boolean anyDom, boolean anyDow) {
            Intrinsics.checkNotNullParameter(set, "minutes");
            Intrinsics.checkNotNullParameter(set2, "hours");
            Intrinsics.checkNotNullParameter(set3, "doms");
            Intrinsics.checkNotNullParameter(set4, "months");
            Intrinsics.checkNotNullParameter(set5, "dows");
            this.minutes = set;
            this.hours = set2;
            this.doms = set3;
            this.months = set4;
            this.dows = set5;
            this.anyDom = anyDom;
            this.anyDow = anyDow;
        }

        public final Set<Integer> getMinutes() {
            return this.minutes;
        }

        public final Set<Integer> getHours() {
            return this.hours;
        }

        public final Set<Integer> getDoms() {
            return this.doms;
        }

        public final Set<Integer> getMonths() {
            return this.months;
        }

        public final Set<Integer> getDows() {
            return this.dows;
        }

        public final boolean getAnyDom() {
            return this.anyDom;
        }

        public final boolean getAnyDow() {
            return this.anyDow;
        }
    }

    private final Cron parseCron(String expr) {
        List fields = new Regex("\\s+").split(kotlin.text.StringsKt.trim(expr).toString(), 0);
        if (fields.size() == 5) {
            Set<Integer> setField = field((String) fields.get(0), 0, 59);
            Set<Integer> setField2 = field((String) fields.get(1), 0, 23);
            Set<Integer> setField3 = field((String) fields.get(2), 1, 31);
            Set<Integer> setField4 = field((String) fields.get(3), 1, 12);
            Iterable $this$map$iv = field((String) fields.get(4), 0, 7);
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                int it = ((Number) item$iv$iv).intValue();
                if (it == 7) {
                    it = 0;
                }
                destination$iv$iv.add(Integer.valueOf(it));
            }
            Set dows = CollectionsKt.toSet((List) destination$iv$iv);
            return new Cron(setField, setField2, setField3, setField4, dows, SetsKt.setOf(new String[]{"*", "?"}).contains(fields.get(2)), SetsKt.setOf(new String[]{"*", "?"}).contains(fields.get(4)));
        }
        throw new IllegalArgumentException("La expresión cron lleva 5 campos: minuto hora día-del-mes mes día-de-la-semana.");
    }

    private final Set<Integer> field(String spec, int low, int high) {
        int $i$f$forEach;
        Iterator it;
        int i;
        int start;
        int start2;
        Set values = new LinkedHashSet();
        Iterable $this$forEach$iv = kotlin.text.StringsKt.split$default(spec, new String[]{","}, false, 0, 6, (Object) null);
        int $i$f$forEach2 = 0;
        Iterator it2 = $this$forEach$iv.iterator();
        while (it2.hasNext()) {
            Object element$iv = it2.next();
            String raw = (String) element$iv;
            String part = kotlin.text.StringsKt.trim(raw).toString();
            if (kotlin.text.StringsKt.isBlank(part)) {
                throw new IllegalArgumentException("campo vacío");
            }
            int step = 1;
            Iterable $this$forEach$iv2 = $this$forEach$iv;
            if (kotlin.text.StringsKt.contains$default(part, "/", false, 2, (Object) null)) {
                List bits = kotlin.text.StringsKt.split$default(part, new String[]{"/"}, false, 2, 2, (Object) null);
                part = (String) bits.get(0);
                step = Integer.parseInt((String) bits.get(1));
                if (step < 1) {
                    throw new IllegalArgumentException("paso inválido");
                }
            }
            if (SetsKt.setOf(new String[]{"*", "?"}).contains(part)) {
                start = low;
                start2 = high;
                $i$f$forEach = $i$f$forEach2;
                it = it2;
                i = 1;
            } else {
                $i$f$forEach = $i$f$forEach2;
                it = it2;
                if (kotlin.text.StringsKt.contains$default(part, "-", false, 2, (Object) null)) {
                    List bits2 = kotlin.text.StringsKt.split$default(part, new String[]{"-"}, false, 2, 2, (Object) null);
                    start = Integer.parseInt((String) bits2.get(0));
                    i = 1;
                    start2 = Integer.parseInt((String) bits2.get(1));
                } else {
                    i = 1;
                    start = Integer.parseInt(part);
                    start2 = step > 1 ? high : start;
                }
            }
            if (start < low || start2 > high || start > start2) {
                throw new IllegalArgumentException(part + " está fuera de " + low + "-" + high);
            }
            CollectionsKt.addAll(values, RangesKt.step(new IntRange(start, start2), step));
            $this$forEach$iv = $this$forEach$iv2;
            $i$f$forEach2 = $i$f$forEach;
            it2 = it;
        }
        return values;
    }

    private final LocalDateTime cronNext(String expr, LocalDateTime after) {
        Cron cron = parseCron(expr);
        LocalDate localDate = after.toLocalDate();
        int i = 0;
        while (i < 1464) {
            int cronDow = localDate.getDayOfWeek().getValue() % 7;
            boolean zContains = true;
            if (!cron.getAnyDom() || !cron.getAnyDow()) {
                if (cron.getAnyDom()) {
                    zContains = cron.getDows().contains(Integer.valueOf(cronDow));
                } else if (cron.getAnyDow()) {
                    zContains = cron.getDoms().contains(Integer.valueOf(localDate.getDayOfMonth()));
                } else if (!cron.getDoms().contains(Integer.valueOf(localDate.getDayOfMonth())) && !cron.getDows().contains(Integer.valueOf(cronDow))) {
                    zContains = false;
                }
            }
            boolean dayOk = zContains;
            if (cron.getMonths().contains(Integer.valueOf(localDate.getMonthValue())) && dayOk) {
                Iterable $this$forEach$iv = CollectionsKt.sorted(cron.getHours());
                for (Object element$iv : $this$forEach$iv) {
                    int hour = ((Number) element$iv).intValue();
                    Iterable $this$forEach$iv2 = CollectionsKt.sorted(cron.getMinutes());
                    for (Object element$iv2 : $this$forEach$iv2) {
                        int minute = ((Number) element$iv2).intValue();
                        Cron cron2 = cron;
                        LocalDateTime moment = localDate.atTime(hour, minute);
                        if (moment.isAfter(after)) {
                            return moment;
                        }
                        cron = cron2;
                    }
                }
            }
            localDate = localDate.plusDays(1L);
            i++;
            cron = cron;
        }
        return null;
    }
}
