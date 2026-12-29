package com.dino.prueba;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import java.io.File;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: LifeTools.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J \u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J4\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\r2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\r0\u001aH\u0002J \u0010\u001b\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\rH\u0002J\u001e\u0010\u001c\u001a\u00020\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\r0\u001f2\u0006\u0010 \u001a\u00020!H\u0002J\u001a\u0010\"\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010#\u001a\u00020\r2\u0006\u0010$\u001a\u00020\u000fH\u0002J\u0018\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u001f2\b\u0010'\u001a\u0004\u0018\u00010\u0015H\u0002J\u000e\u0010(\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0017J\u001a\u0010)\u001a\u0004\u0018\u00010!2\u0006\u0010*\u001a\u00020\r2\u0006\u0010+\u001a\u00020!H\u0002J\u001a\u0010,\u001a\u0004\u0018\u00010!2\u0006\u0010-\u001a\u00020\u00172\u0006\u0010+\u001a\u00020!H\u0002J\u000e\u0010.\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0017J\b\u0010/\u001a\u00020\rH\u0002J\u000e\u00100\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0011J\b\u00101\u001a\u00020\rH\u0002J\u0010\u00102\u001a\u00020\u00172\u0006\u00103\u001a\u00020\u0006H\u0002J\b\u00104\u001a\u00020\u0015H\u0002J\u0010\u00105\u001a\u00020\r2\u0006\u00106\u001a\u000207H\u0002J\u0010\u00108\u001a\u00020\r2\u0006\u0010-\u001a\u00020\u0017H\u0002J\u0018\u00109\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u00106\u001a\u000207H\u0002J\u000e\u0010:\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010;\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0017J\b\u0010<\u001a\u00020\rH\u0002J\u0018\u0010=\u001a\u00020\u000b2\u0006\u00103\u001a\u00020\u00062\u0006\u0010>\u001a\u00020\u0017H\u0002J\u0010\u0010?\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006@"}, d2 = {"Lcom/dino/prueba/LifeTools;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "memoryDir", "Ljava/io/File;", "root", "tasksFile", "timerFile", "alarm", "", "id", "", "at", "", "intent", "Landroid/content/Intent;", "cancelAlarm", "changeTask", "items", "Lorg/json/JSONArray;", "args", "Lorg/json/JSONObject;", "now", "edit", "Lkotlin/Function1;", "createTask", "cronMatches", "", "parts", "", "time", "Ljava/time/LocalDateTime;", "findTask", "formatSpan", "total", "intList", "", "array", "memory", "nextCron", "expr", "after", "nextTime", "item", "notes", "nowText", "onAlarm", "pauseTimer", "read", "file", "readTasks", "resumeTimer", "copy", "Lcom/dino/prueba/UiText;", "scheduleTask", "startTimer", "tasks", "timer", "timerState", "write", "data", "writeTasks", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class LifeTools {
    public static final int $stable = 8;
    private final Context context;
    private final File memoryDir;
    private final File root;
    private final File tasksFile;
    private final File timerFile;

    public LifeTools(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.root = new File(this.context.getFilesDir(), "user");
        this.memoryDir = new File(this.root, "memoria");
        this.tasksFile = new File(this.root, "tareas.json");
        this.timerFile = new File(this.root, "temporizador.json");
    }

    public final String notes(JSONObject args) {
        Intrinsics.checkNotNullParameter(args, "args");
        String strOptString = NoteStore.INSTANCE.tool(this.context, args).optString("texto");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        return strOptString;
    }

    public final String memory(JSONObject args) {
        Intrinsics.checkNotNullParameter(args, "args");
        return MemoryStore.INSTANCE.save(this.context, args);
    }

    public final String tasks(JSONObject args) {
        Intrinsics.checkNotNullParameter(args, "args");
        return TaskStore.INSTANCE.tool(this.context, args);
    }

    public final String timer(JSONObject args) {
        Intrinsics.checkNotNullParameter(args, "args");
        return TimerStore.INSTANCE.tool(this.context, args);
    }

    public final void onAlarm(Intent intent) throws JSONException {
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (intent.getBooleanExtra("timer", false)) {
            TimerStore.INSTANCE.onAlarm(this.context);
        } else {
            TaskStore.INSTANCE.onAlarm(this.context, intent.getStringExtra("task"));
        }
    }

    private final String createTask(JSONArray items, JSONObject args, String now) throws JSONException {
        String strOptString = args.optString("titulo");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String string = kotlin.text.StringsKt.trim(strOptString).toString();
        if (kotlin.text.StringsKt.isBlank(string)) {
            return "Falta el título.";
        }
        String title = string;
        String date = args.optString("fecha");
        String time = args.optString("hora");
        Intrinsics.checkNotNull(date);
        if (kotlin.text.StringsKt.isBlank(date)) {
            return "Falta la fecha AAAA-MM-DD o la hora HH:MM.";
        }
        Intrinsics.checkNotNull(time);
        if (!kotlin.text.StringsKt.isBlank(time)) {
            JSONObject jSONObjectPut = new JSONObject().put("id", String.valueOf(System.currentTimeMillis())).put("titulo", title).put("nota", args.optString("nota")).put("fecha", date).put("hora", kotlin.text.StringsKt.take(time, 5));
            String strOptString2 = args.optString("repetir");
            if (kotlin.text.StringsKt.isBlank(strOptString2)) {
                strOptString2 = "una";
            }
            JSONObject jSONObjectPut2 = jSONObjectPut.put("repetir", strOptString2);
            JSONArray jSONArrayOptJSONArray = args.optJSONArray("dias");
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray();
            }
            JSONObject jSONObjectPut3 = jSONObjectPut2.put("dias", jSONArrayOptJSONArray);
            JSONArray jSONArrayOptJSONArray2 = args.optJSONArray("diasMes");
            if (jSONArrayOptJSONArray2 == null) {
                jSONArrayOptJSONArray2 = new JSONArray();
            }
            JSONObject jSONObjectPut4 = jSONObjectPut3.put("diasMes", jSONArrayOptJSONArray2).put("cron", args.optString("cron"));
            String strOptString3 = args.optString("accionTipo");
            if (kotlin.text.StringsKt.isBlank(strOptString3)) {
                strOptString3 = "ninguna";
            }
            JSONObject item = jSONObjectPut4.put("accionTipo", strOptString3).put("accionValor", args.optString("accionValor")).put("activa", args.optBoolean("activa", true)).put("hecha", false);
            items.put(item);
            writeTasks(items);
            Intrinsics.checkNotNull(item);
            String whenText = scheduleTask(item);
            String kind = Intrinsics.areEqual(item.optString("accionTipo"), "ninguna") ? "recordatorio" : "tarea";
            return "Ahora es " + now + ". Creé el " + kind + " " + item.optString("id") + ": " + title + ". " + whenText;
        }
        return "Falta la fecha AAAA-MM-DD o la hora HH:MM.";
    }

    private final String changeTask(JSONArray items, JSONObject args, String now, Function1<? super JSONObject, String> edit) throws JSONException {
        JSONObject item = findTask(items, args);
        if (item == null) {
            return "No encontré esa tarea. Llama listar.";
        }
        String message = (String) edit.invoke(item);
        writeTasks(items);
        if (!item.optBoolean("hecha") && item.optBoolean("activa", true)) {
            scheduleTask(item);
        }
        return "Ahora es " + now + ". " + message;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [java.time.ZonedDateTime] */
    private final String scheduleTask(JSONObject item) {
        LocalDateTime localDateTimeMinusSeconds = LocalDateTime.now().minusSeconds(1L);
        Intrinsics.checkNotNullExpressionValue(localDateTimeMinusSeconds, "minusSeconds(...)");
        LocalDateTime whenAt = nextTime(item, localDateTimeMinusSeconds);
        if (whenAt == null) {
            return "La guardé, pero no pude calcular el aviso.";
        }
        long at = whenAt.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
        Intent intent = new Intent(this.context, (Class<?>) DinoAlarmReceiver.class).putExtra("task", item.optString("id")).putExtra("title", item.optString("titulo")).putExtra("body", item.optString("nota"));
        Intrinsics.checkNotNullExpressionValue(intent, "putExtra(...)");
        String strOptString = item.optString("id");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        alarm(strOptString, at, intent);
        return "Avisa el " + whenAt.toLocalDate() + " a las " + whenAt.toLocalTime().format(DateTimeFormatter.ofPattern("HH:mm")) + ".";
    }

    private final LocalDateTime nextTime(JSONObject item, LocalDateTime after) {
        Object obj;
        Object obj2;
        List<Integer> listIntList;
        try {
            Result.Companion companion = Result.Companion;
            LifeTools lifeTools = this;
            String strOptString = item.optString("hora");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            obj = Result.constructor-impl(LocalTime.parse(kotlin.text.StringsKt.take(strOptString, 5)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        LocalTime time = (LocalTime) obj;
        if (time == null) {
            return null;
        }
        try {
            Result.Companion companion3 = Result.Companion;
            LifeTools lifeTools2 = this;
            obj2 = Result.constructor-impl(LocalDate.parse(item.optString("fecha")));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        if (Result.isFailure-impl(obj2)) {
            obj2 = null;
        }
        LocalDate date = (LocalDate) obj2;
        if (date == null) {
            date = LocalDate.now();
        }
        String strOptString2 = item.optString("repetir");
        if (kotlin.text.StringsKt.isBlank(strOptString2)) {
            strOptString2 = "una";
        }
        String repeat = strOptString2;
        if (Intrinsics.areEqual(repeat, "cron")) {
            String strOptString3 = item.optString("cron");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
            return nextCron(strOptString3, after);
        }
        LocalDateTime localDateTimeOf = LocalDateTime.of(date, time);
        if (Intrinsics.areEqual(repeat, "una")) {
            if (localDateTimeOf.isAfter(after)) {
                return localDateTimeOf;
            }
            return null;
        }
        for (int i = 0; i < 400; i++) {
            if (Intrinsics.areEqual(repeat, "semana")) {
                listIntList = intList(item.optJSONArray("dias"));
            } else {
                listIntList = Intrinsics.areEqual(repeat, "mes") ? intList(item.optJSONArray("diasMes")) : CollectionsKt.emptyList();
            }
            boolean z = true;
            if (Intrinsics.areEqual(repeat, "semana")) {
                if (!listIntList.isEmpty() && !listIntList.contains(Integer.valueOf(localDateTimeOf.getDayOfWeek().getValue()))) {
                    z = false;
                }
            } else if (Intrinsics.areEqual(repeat, "mes") && !listIntList.isEmpty() && !listIntList.contains(Integer.valueOf(localDateTimeOf.getDayOfMonth()))) {
                z = false;
            }
            boolean match = z;
            if (match && localDateTimeOf.isAfter(after)) {
                return localDateTimeOf;
            }
            localDateTimeOf = localDateTimeOf.plusDays(1L);
        }
        return null;
    }

    private final LocalDateTime nextCron(String expr, LocalDateTime after) {
        List<String> listSplit = new Regex("\\s+").split(kotlin.text.StringsKt.trim(expr).toString(), 0);
        if (listSplit.size() < 5) {
            return null;
        }
        LocalDateTime localDateTimePlusMinutes = after.truncatedTo(ChronoUnit.MINUTES).plusMinutes(1L);
        for (int i = 0; i < 11520; i++) {
            Intrinsics.checkNotNullExpressionValue(localDateTimePlusMinutes, "element");
            if (cronMatches(listSplit, localDateTimePlusMinutes)) {
                return localDateTimePlusMinutes;
            }
            localDateTimePlusMinutes = localDateTimePlusMinutes.plusMinutes(1L);
        }
        return null;
    }

    private static final boolean cronMatches$field(int value, String spec) {
        boolean z;
        if (Intrinsics.areEqual(spec, "*")) {
            return true;
        }
        Iterable $this$any$iv = kotlin.text.StringsKt.split$default(spec, new String[]{","}, false, 0, 6, (Object) null);
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            z = false;
        } else {
            for (Object element$iv : $this$any$iv) {
                String it = (String) element$iv;
                Integer intOrNull = kotlin.text.StringsKt.toIntOrNull(it);
                if (intOrNull != null && intOrNull.intValue() == value) {
                    z = true;
                }
            }
            z = false;
        }
        return z;
    }

    private final boolean cronMatches(List<String> parts, LocalDateTime time) {
        return cronMatches$field(time.getMinute(), parts.get(0)) && cronMatches$field(time.getHour(), parts.get(1)) && cronMatches$field(time.getDayOfMonth(), parts.get(2)) && cronMatches$field(time.getMonthValue(), parts.get(3)) && cronMatches$field(time.getDayOfWeek().getValue() % 7, kotlin.text.StringsKt.replace$default(parts.get(4), "7", "0", false, 4, (Object) null));
    }

    private final String startTimer(JSONObject args, UiText copy) throws JSONException {
        if (this.timerFile.exists() && read(this.timerFile).optBoolean("activo")) {
            return "Ya hay uno activo: " + timerState() + " Pregunta si lo detienes antes de crear otro.";
        }
        String strOptString = args.optString("tipo");
        if (kotlin.text.StringsKt.isBlank(strOptString)) {
            strOptString = "temporizador";
        }
        String kind = strOptString;
        long seconds = (long) ((args.optDouble("horas") * ((double) 3600)) + (args.optDouble("minutos") * ((double) 60)) + args.optDouble("segundos"));
        if (Intrinsics.areEqual(kind, "temporizador") && seconds <= 0) {
            return "Falta la duración.";
        }
        JSONObject data = new JSONObject().put("tipo", kind).put("titulo", args.optString("titulo")).put("nota", args.optString("nota")).put("activo", true).put("pausado", false).put("segundos", seconds).put("fin", Intrinsics.areEqual(kind, "temporizador") ? System.currentTimeMillis() + (((long) 1000) * seconds) : 0L).put("inicio", System.currentTimeMillis());
        File file = this.timerFile;
        Intrinsics.checkNotNull(data);
        write(file, data);
        if (Intrinsics.areEqual(kind, "temporizador")) {
            Intent intentPutExtra = new Intent(this.context, (Class<?>) DinoAlarmReceiver.class).putExtra("timer", true);
            String strOptString2 = args.optString("nota");
            if (kotlin.text.StringsKt.isBlank(strOptString2)) {
                strOptString2 = copy.getTimerDone();
            }
            Intent intent = intentPutExtra.putExtra("body", strOptString2);
            Intrinsics.checkNotNullExpressionValue(intent, "putExtra(...)");
            alarm("timer", data.optLong("fin"), intent);
        }
        if (Intrinsics.areEqual(kind, "cronometro")) {
            return "Empecé el cronómetro.";
        }
        return "Empecé el temporizador de " + formatSpan(seconds) + ".";
    }

    private final String pauseTimer() throws JSONException {
        if (!this.timerFile.exists()) {
            return "No hay un temporizador activo.";
        }
        JSONObject data = read(this.timerFile);
        if (!data.optBoolean("activo") || data.optBoolean("pausado")) {
            return "No está corriendo.";
        }
        long left = Intrinsics.areEqual(data.optString("tipo"), "temporizador") ? RangesKt.coerceAtLeast(data.optLong("fin") - System.currentTimeMillis(), 0L) : 0L;
        data.put("pausado", true).put("restante", left);
        write(this.timerFile, data);
        cancelAlarm("timer");
        return "Lo pausé. " + timerState();
    }

    private final String resumeTimer(UiText copy) throws JSONException {
        if (!this.timerFile.exists()) {
            return "No hay un temporizador activo.";
        }
        JSONObject data = read(this.timerFile);
        if (!data.optBoolean("pausado")) {
            return "No está en pausa.";
        }
        data.put("pausado", false);
        if (Intrinsics.areEqual(data.optString("tipo"), "temporizador")) {
            long left = data.optLong("restante");
            data.put("fin", System.currentTimeMillis() + left);
            Intent intentPutExtra = new Intent(this.context, (Class<?>) DinoAlarmReceiver.class).putExtra("timer", true);
            String strOptString = data.optString("nota");
            if (kotlin.text.StringsKt.isBlank(strOptString)) {
                strOptString = copy.getTimerDone();
            }
            Intent intent = intentPutExtra.putExtra("body", strOptString);
            Intrinsics.checkNotNullExpressionValue(intent, "putExtra(...)");
            alarm("timer", data.optLong("fin"), intent);
        } else {
            data.put("inicio", System.currentTimeMillis() - data.optLong("restante"));
        }
        write(this.timerFile, data);
        return "Lo reanudé.";
    }

    private final String timerState() {
        if (!this.timerFile.exists()) {
            return "No hay un temporizador ni un cronómetro.";
        }
        JSONObject data = read(this.timerFile);
        if (!data.optBoolean("activo")) {
            return "No hay uno activo.";
        }
        String title = data.optString("titulo");
        Intrinsics.checkNotNull(title);
        String prefix = kotlin.text.StringsKt.isBlank(title) ? "" : title + ". ";
        if (data.optBoolean("pausado")) {
            return prefix + "Está en pausa.";
        }
        if (Intrinsics.areEqual(data.optString("tipo"), "cronometro")) {
            long elapsed = (System.currentTimeMillis() - data.optLong("inicio")) / ((long) 1000);
            return prefix + "El cronómetro lleva " + formatSpan(elapsed) + ".";
        }
        long left = RangesKt.coerceAtLeast((data.optLong("fin") - System.currentTimeMillis()) / ((long) 1000), 0L);
        return prefix + "Faltan " + formatSpan(left) + ".";
    }

    private final void alarm(String id, long at, Intent intent) {
        AlarmManager manager = (AlarmManager) this.context.getSystemService(AlarmManager.class);
        if (manager == null) {
            return;
        }
        PendingIntent pending = PendingIntent.getBroadcast(this.context, id.hashCode(), intent, 201326592);
        manager.setAndAllowWhileIdle(0, at, pending);
    }

    private final void cancelAlarm(String id) {
        AlarmManager manager = (AlarmManager) this.context.getSystemService(AlarmManager.class);
        if (manager == null) {
            return;
        }
        Intent intent = new Intent(this.context, (Class<?>) DinoAlarmReceiver.class);
        PendingIntent pending = PendingIntent.getBroadcast(this.context, id.hashCode(), intent, 603979776);
        if (pending == null) {
            return;
        }
        manager.cancel(pending);
    }

    private final JSONObject findTask(JSONArray items, JSONObject args) throws JSONException {
        String id = args.optString("id");
        String strOptString = args.optString("buscar");
        if (kotlin.text.StringsKt.isBlank(strOptString)) {
            strOptString = args.optString("titulo");
        }
        String title = strOptString;
        int length = items.length();
        for (int index = 0; index < length; index++) {
            JSONObject item = items.getJSONObject(index);
            Intrinsics.checkNotNull(id);
            if ((!kotlin.text.StringsKt.isBlank(id)) && Intrinsics.areEqual(item.optString("id"), id)) {
                return item;
            }
            if (kotlin.text.StringsKt.isBlank(id)) {
                Intrinsics.checkNotNull(title);
                if (!kotlin.text.StringsKt.isBlank(title)) {
                    String strOptString2 = item.optString("titulo");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    if (kotlin.text.StringsKt.contains(strOptString2, title, true)) {
                        return item;
                    }
                } else {
                    continue;
                }
            }
        }
        return null;
    }

    private final JSONArray readTasks() {
        if (!this.tasksFile.exists()) {
            return new JSONArray();
        }
        try {
            return new JSONArray(FilesKt.readText(this.tasksFile, Charsets.UTF_8));
        } catch (Exception e) {
            return new JSONArray();
        }
    }

    private final void writeTasks(JSONArray items) throws JSONException {
        this.root.mkdirs();
        File file = this.tasksFile;
        String string = items.toString(2);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        FilesKt.writeText(file, string, Charsets.UTF_8);
    }

    private final JSONObject read(File file) {
        try {
            return new JSONObject(FilesKt.readText(file, Charsets.UTF_8));
        } catch (Exception e) {
            return new JSONObject();
        }
    }

    private final void write(File file, JSONObject data) throws JSONException {
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        String string = data.toString(2);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        FilesKt.writeText(file, string, Charsets.UTF_8);
    }

    private final List<Integer> intList(JSONArray array) {
        if (array == null) {
            return CollectionsKt.emptyList();
        }
        Iterable $this$mapNotNull$iv = RangesKt.until(0, array.length());
        Collection destination$iv$iv = new ArrayList();
        IntIterator it = $this$mapNotNull$iv.iterator();
        while (it.hasNext()) {
            int element$iv$iv$iv = it.nextInt();
            Integer numValueOf = Integer.valueOf(array.optInt(element$iv$iv$iv));
            int value = numValueOf.intValue();
            if (!(value > 0)) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                destination$iv$iv.add(numValueOf);
            }
        }
        return (List) destination$iv$iv;
    }

    private final String nowText() {
        String str = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final String formatSpan(long total) {
        long j = 3600;
        long hours = total / j;
        long j2 = 60;
        long minutes = (total % j) / j2;
        long seconds = total % j2;
        String str = String.format("%d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(hours), Long.valueOf(minutes), Long.valueOf(seconds)}, 3));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
