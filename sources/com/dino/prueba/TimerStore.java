package com.dino.prueba;

import android.app.AlarmManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.core.app.NotificationCompat;
import java.io.File;
import java.time.Instant;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: TimerStore.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001a\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0006H\u0002J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0010\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u0016\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0016\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u00142\u0006\u0010\r\u001a\u00020\u000eJ\u0012\u0010\u001d\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002J\u001a\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u00142\b\b\u0002\u0010 \u001a\u00020\u0019H\u0002J(\u0010!\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u0006H\u0002J\u000e\u0010'\u001a\u00020(2\u0006\u0010\r\u001a\u00020\u000eJ\u0018\u0010)\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u0014H\u0002J\u0010\u0010*\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0010\u0010+\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u000eH\u0002J\b\u0010 \u001a\u00020\u0019H\u0002J\u0016\u0010,\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0004J\u000e\u0010-\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010.\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010/\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u00100\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u0014H\u0002J\u000e\u00101\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u00102\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u000eJ\u0018\u00103\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u0014H\u0002J \u00104\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u000e2\u0006\u00105\u001a\u00020\u00042\u0006\u00106\u001a\u00020\u0004H\u0002J\u0018\u00107\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u0014H\u0002J.\u00108\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u000e2\u0006\u00109\u001a\u00020\u00042\u0006\u0010:\u001a\u00020\u00192\u0006\u0010;\u001a\u00020\u00042\u0006\u0010<\u001a\u00020\u0004J\u0010\u0010=\u001a\u0004\u0018\u00010\u00142\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010>\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010?\u001a\u00020\u0014J\u0010\u0010@\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u0014H\u0002J\u0018\u0010A\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u0014H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006B"}, d2 = {"Lcom/dino/prueba/TimerStore;", "", "()V", "DONE_CHANNEL", "", "DONE_ID", "", "LIVE_CHANNEL", "LIVE_ID", "MAX_SECONDS", "lock", "actionIntent", "Landroid/app/PendingIntent;", "context", "Landroid/content/Context;", "action", "code", "announceDone", "", "item", "Lorg/json/JSONObject;", "cancelAlarm", "clearLive", "clock", "seconds", "", "countdown", "", "current", "describe", "elapsed", "data", "now", "ensure", "manager", "Landroid/app/NotificationManager;", "id", "name", "importance", "file", "Ljava/io/File;", "finishLocked", "fmt", "migrate", "onAction", "onAlarm", "pause", "read", "remaining", "restore", "resume", "schedule", "showDone", "title", "body", "showLive", "start", "tipo", "segundos", "titulo", "nota", "stop", "tool", "args", "view", "write", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class TimerStore {
    private static final String DONE_CHANNEL = "dino-temporizador-arriba";
    private static final int DONE_ID = 43;
    private static final String LIVE_CHANNEL = "dino-temporizador";
    private static final int LIVE_ID = 42;
    private static final int MAX_SECONDS = 86400;
    public static final TimerStore INSTANCE = new TimerStore();
    private static final Object lock = new Object();
    public static final int $stable = 8;

    private TimerStore() {
    }

    public final File file(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new File(new File(context.getFilesDir(), "user"), "temporizador.json");
    }

    public final void restore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (PhoneId.INSTANCE.mismatch(context)) {
            return;
        }
        synchronized (lock) {
            INSTANCE.migrate(context);
            JSONObject data = INSTANCE.read(context);
            if (!data.optBoolean("activo")) {
                INSTANCE.clearLive(context);
                return;
            }
            if (Intrinsics.areEqual(data.optString("tipo"), "temporizador") && !data.optBoolean("pausado") && INSTANCE.remaining(data) <= 0.0d) {
                INSTANCE.finishLocked(context, data);
                return;
            }
            INSTANCE.schedule(context, data);
            INSTANCE.showLive(context, data);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final JSONObject current(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        synchronized (lock) {
            INSTANCE.migrate(context);
            JSONObject data = INSTANCE.read(context);
            if (!data.optBoolean("activo")) {
                return null;
            }
            if (Intrinsics.areEqual(data.optString("tipo"), "temporizador") && !data.optBoolean("pausado") && INSTANCE.remaining(data) <= 0.0d) {
                INSTANCE.finishLocked(context, data);
                return null;
            }
            return INSTANCE.view(data);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final String tool(Context context, JSONObject args) {
        String strDescribe;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(args, "args");
        String strOptString = args.optString("accion");
        if (kotlin.text.StringsKt.isBlank(strOptString)) {
            strOptString = "estado";
        }
        Intrinsics.checkNotNullExpressionValue(strOptString, "ifBlank(...)");
        String action = kotlin.text.StringsKt.trim(strOptString).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(action, "toLowerCase(...)");
        try {
            switch (action.hashCode()) {
                case -1293665946:
                    if (!action.equals("estado")) {
                        break;
                    } else {
                        strDescribe = describe(current(context));
                    }
                    return strDescribe;
                case -995321664:
                    if (!action.equals("pausar")) {
                        break;
                    } else {
                        strDescribe = "En pausa. " + describe(pause(context));
                    }
                    return strDescribe;
                case -857326432:
                    if (!action.equals("reanudar")) {
                        break;
                    } else {
                        strDescribe = "Sigue corriendo. " + describe(resume(context));
                    }
                    return strDescribe;
                case 1557845417:
                    if (!action.equals("detener")) {
                        break;
                    } else {
                        JSONObject last = stop(context);
                        if (last == null) {
                            return "No había nada activo.";
                        }
                        if (Intrinsics.areEqual(last.optString("tipo"), "cronometro")) {
                            strDescribe = "Detuve el cronómetro en " + fmt(last.optDouble("transcurrido")) + ".";
                        } else {
                            strDescribe = "Detuve el temporizador; faltaban " + fmt(last.optDouble("restante")) + ".";
                        }
                    }
                    return strDescribe;
                case 1947835643:
                    if (!action.equals("iniciar")) {
                        break;
                    } else {
                        double seconds = args.optDouble("segundos") + (args.optDouble("minutos") * ((double) 60)) + (args.optDouble("horas") * ((double) 3600));
                        String strOptString2 = args.optString("tipo");
                        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                        String strOptString3 = args.optString("titulo");
                        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                        String strOptString4 = args.optString("nota");
                        Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                        strDescribe = "Listo. " + describe(start(context, strOptString2, seconds, strOptString3, strOptString4));
                    }
                    return strDescribe;
            }
            strDescribe = "Acción desconocida. Usa estado, iniciar, pausar, reanudar o detener.";
            return strDescribe;
        } catch (IllegalArgumentException error) {
            String message = error.getMessage();
            if (message == null) {
                message = "No pude usar el temporizador.";
            }
            return message;
        }
    }

    public final JSONObject start(Context context, String tipo, double segundos, String titulo, String nota) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tipo, "tipo");
        Intrinsics.checkNotNullParameter(titulo, "titulo");
        Intrinsics.checkNotNullParameter(nota, "nota");
        String lowerCase = tipo.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String kind = kotlin.text.StringsKt.startsWith$default(lowerCase, "cron", false, 2, (Object) null) ? "cronometro" : "temporizador";
        synchronized (lock) {
            try {
                INSTANCE.migrate(context);
                JSONObject current = INSTANCE.read(context);
                if (current.optBoolean("activo")) {
                    String name = Intrinsics.areEqual(current.optString("tipo"), "temporizador") ? "un temporizador" : "un cronómetro";
                    throw new IllegalArgumentException("Ya hay " + name + " activo. Detenlo antes de crear otro.");
                }
                int seconds = (int) segundos;
                try {
                    if (Intrinsics.areEqual(kind, "temporizador")) {
                        if (!(1 <= seconds && seconds < 86401)) {
                            throw new IllegalArgumentException("El temporizador necesita una duración entre 1 segundo y 24 horas.");
                        }
                    }
                    JSONObject data = new JSONObject().put("activo", true).put("tipo", kind).put("titulo", kotlin.text.StringsKt.take(kotlin.text.StringsKt.trim(titulo).toString(), 120)).put("nota", kotlin.text.StringsKt.take(kotlin.text.StringsKt.trim(nota).toString(), DonateClient.MINIMO)).put("duracion", Intrinsics.areEqual(kind, "temporizador") ? seconds : 0).put("inicio", INSTANCE.now()).put("acumulado", 0).put("pausado", false).put("creado", Instant.now().toString());
                    TimerStore timerStore = INSTANCE;
                    Intrinsics.checkNotNull(data);
                    timerStore.write(context, data);
                    INSTANCE.schedule(context, data);
                    INSTANCE.showLive(context, data);
                    return INSTANCE.view(data);
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
            throw th;
        }
    }

    public final JSONObject pause(Context context) {
        JSONObject jSONObjectView;
        Intrinsics.checkNotNullParameter(context, "context");
        synchronized (lock) {
            JSONObject data = INSTANCE.read(context);
            if (!data.optBoolean("activo")) {
                throw new IllegalArgumentException("No hay nada activo.");
            }
            if (!data.optBoolean("pausado")) {
                data.put("acumulado", elapsed$default(INSTANCE, data, 0.0d, 2, null));
                data.put("pausado", true);
                data.put("inicio", 0);
                INSTANCE.write(context, data);
                INSTANCE.cancelAlarm(context);
            }
            INSTANCE.showLive(context, data);
            jSONObjectView = INSTANCE.view(data);
        }
        return jSONObjectView;
    }

    public final JSONObject resume(Context context) {
        JSONObject jSONObjectView;
        Intrinsics.checkNotNullParameter(context, "context");
        synchronized (lock) {
            JSONObject data = INSTANCE.read(context);
            if (!data.optBoolean("activo")) {
                throw new IllegalArgumentException("No hay nada activo.");
            }
            if (data.optBoolean("pausado")) {
                data.put("pausado", false);
                data.put("inicio", INSTANCE.now());
                INSTANCE.write(context, data);
                INSTANCE.schedule(context, data);
            }
            INSTANCE.showLive(context, data);
            jSONObjectView = INSTANCE.view(data);
        }
        return jSONObjectView;
    }

    public final JSONObject stop(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        synchronized (lock) {
            JSONObject data = INSTANCE.read(context);
            if (!data.optBoolean("activo")) {
                return null;
            }
            JSONObject last = INSTANCE.view(data);
            TimerStore timerStore = INSTANCE;
            JSONObject jSONObjectPut = new JSONObject().put("activo", false).put("ultimo", last.put("detenido", Instant.now().toString()));
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            timerStore.write(context, jSONObjectPut);
            INSTANCE.cancelAlarm(context);
            INSTANCE.clearLive(context);
            return last;
        }
    }

    public final void onAlarm(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        synchronized (lock) {
            JSONObject data = INSTANCE.read(context);
            if (data.optBoolean("activo") && Intrinsics.areEqual(data.optString("tipo"), "temporizador") && !data.optBoolean("pausado")) {
                if (INSTANCE.remaining(data) > 0.4d) {
                    INSTANCE.schedule(context, data);
                } else {
                    INSTANCE.finishLocked(context, data);
                    Unit unit = Unit.INSTANCE;
                }
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void onAction(Context context, String action) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(action, "action");
        switch (action.hashCode()) {
            case -995321664:
                if (action.equals("pausar")) {
                    try {
                        Result.Companion companion = Result.Companion;
                        TimerStore $this$onAction_u24lambda_u248 = this;
                        Result.constructor-impl($this$onAction_u24lambda_u248.pause(context));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        Result.constructor-impl(ResultKt.createFailure(th));
                    }
                }
                break;
            case -857326432:
                if (action.equals("reanudar")) {
                    try {
                        Result.Companion companion3 = Result.Companion;
                        TimerStore $this$onAction_u24lambda_u249 = this;
                        Result.constructor-impl($this$onAction_u24lambda_u249.resume(context));
                    } catch (Throwable th2) {
                        Result.Companion companion4 = Result.Companion;
                        Result.constructor-impl(ResultKt.createFailure(th2));
                        return;
                    }
                    break;
                }
                break;
            case 1557845417:
                if (action.equals("detener")) {
                    stop(context);
                    break;
                }
                break;
        }
    }

    public final String clock(double seconds, boolean countdown) {
        double raw = countdown ? Math.ceil(seconds - 0.05d) : Math.floor(seconds);
        int total = RangesKt.coerceAtLeast((int) raw, 0);
        int hours = total / 3600;
        int minutes = (total % 3600) / 60;
        int secs = total % 60;
        String str = hours > 0 ? String.format("%d:%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(hours), Integer.valueOf(minutes), Integer.valueOf(secs)}, 3)) : String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(minutes), Integer.valueOf(secs)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final void finishLocked(Context context, JSONObject data) throws JSONException {
        JSONObject done = view(data);
        JSONObject jSONObjectPut = new JSONObject().put("activo", false).put("ultimo", new JSONObject(done.toString()).put("terminado", Instant.now().toString()));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        write(context, jSONObjectPut);
        cancelAlarm(context);
        clearLive(context);
        announceDone(context, done);
    }

    private final void announceDone(Context context, JSONObject item) {
        String titleBit;
        TimerTexts copy = TimerTexts.INSTANCE.of(new UserStore(context).language());
        String strOptString = item.optString("titulo");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String title = kotlin.text.StringsKt.trim(strOptString).toString();
        String strOptString2 = item.optString("nota");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        String note = kotlin.text.StringsKt.trim(strOptString2).toString();
        String lang = new UserStore(context).language();
        if (kotlin.text.StringsKt.isBlank(title)) {
            titleBit = "";
        } else {
            titleBit = Intrinsics.areEqual(lang, "es") ? " de " + title : " " + title;
        }
        String noteBit = kotlin.text.StringsKt.isBlank(note) ? "" : " " + note;
        String body = kotlin.text.StringsKt.trim(kotlin.text.StringsKt.replace$default(copy.fill(copy.getDoneBody(), TuplesKt.to("title", titleBit), TuplesKt.to("note", noteBit)), "  ", " ", false, 4, (Object) null)).toString();
        TimerCue.INSTANCE.start(context);
        String doneTitle = title;
        if (kotlin.text.StringsKt.isBlank(doneTitle)) {
            doneTitle = copy.getDoneTitle();
        }
        showDone(context, doneTitle, body);
    }

    private final void showLive(Context context, JSONObject data) throws JSONException {
        String line;
        NotificationManager manager = (NotificationManager) context.getSystemService(NotificationManager.class);
        if (manager == null) {
            return;
        }
        TimerTexts copy = TimerTexts.INSTANCE.of(new UserStore(context).language());
        ensure(manager, LIVE_CHANNEL, copy.getChannelLive(), 3);
        JSONObject shot = view(data);
        boolean countdown = Intrinsics.areEqual(shot.optString("tipo"), "temporizador");
        boolean paused = shot.optBoolean("pausado");
        double seconds = shot.optDouble(countdown ? "restante" : "transcurrido");
        String time = clock(seconds, countdown);
        if (paused) {
            line = copy.fill(copy.getLivePaused(), TuplesKt.to("time", time));
        } else {
            line = countdown ? copy.getLeft() : copy.getElapsed();
        }
        String strOptString = shot.optString("titulo");
        if (kotlin.text.StringsKt.isBlank(strOptString)) {
            strOptString = countdown ? copy.getCountdown() : copy.getStopwatch();
        }
        String title = strOptString;
        PendingIntent open = PendingIntent.getActivity(context, LIVE_ID, new Intent(context, (Class<?>) MainActivity.class).addFlags(536870912).putExtra("timer", true), 201326592);
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, LIVE_CHANNEL).setSmallIcon(R.drawable.ic_stat_dino).setContentTitle(title).setContentText(line).setContentIntent(open).setOngoing(true).setOnlyAlertOnce(true).setSilent(true).setShowWhen(true).setCategory("progress").setPriority(0).setVisibility(1);
        Intrinsics.checkNotNullExpressionValue(builder, "setVisibility(...)");
        if (paused) {
            builder.setUsesChronometer(false).setShowWhen(false);
        } else {
            builder.setUsesChronometer(true);
            builder.setChronometerCountDown(countdown);
            long whenAt = countdown ? System.currentTimeMillis() + ((long) (((double) 1000) * seconds)) : System.currentTimeMillis() - ((long) (((double) 1000) * seconds));
            builder.setWhen(whenAt);
        }
        String pauseAction = paused ? "reanudar" : "pausar";
        String pauseLabel = paused ? copy.getResume() : copy.getPause();
        builder.addAction(0, pauseLabel, actionIntent(context, pauseAction, 1));
        builder.addAction(0, copy.getStop(), actionIntent(context, "detener", 2));
        manager.notify(LIVE_ID, builder.build());
    }

    private final void showDone(Context context, String title, String body) {
        NotificationManager manager = (NotificationManager) context.getSystemService(NotificationManager.class);
        if (manager == null) {
            return;
        }
        TimerTexts copy = TimerTexts.INSTANCE.of(new UserStore(context).language());
        ensure(manager, DONE_CHANNEL, copy.getChannelDone(), 4);
        PendingIntent open = PendingIntent.getActivity(context, DONE_ID, new Intent(context, (Class<?>) MainActivity.class).addFlags(536870912).putExtra("timer", true), 201326592);
        Notification note = new NotificationCompat.Builder(context, DONE_CHANNEL).setSmallIcon(R.drawable.ic_stat_dino).setContentTitle(title).setContentText(body).setStyle(new NotificationCompat.BigTextStyle().bigText(body)).setContentIntent(open).setAutoCancel(true).setPriority(1).setCategory("alarm").setDefaults(0).setSound((Uri) null).setVisibility(1).build();
        Intrinsics.checkNotNullExpressionValue(note, "build(...)");
        manager.notify(DONE_ID, note);
    }

    private final void clearLive(Context context) {
        final NotificationManager manager = (NotificationManager) context.getSystemService(NotificationManager.class);
        if (manager == null) {
            return;
        }
        TimerTexts copy = TimerTexts.INSTANCE.of(new UserStore(context).language());
        ensure(manager, LIVE_CHANNEL, copy.getChannelLive(), 3);
        Notification done = new NotificationCompat.Builder(context, LIVE_CHANNEL).setSmallIcon(R.drawable.ic_stat_dino).setContentTitle(copy.getTitle()).setOngoing(false).setAutoCancel(true).setTimeoutAfter(1L).setSilent(true).build();
        Intrinsics.checkNotNullExpressionValue(done, "build(...)");
        manager.notify(LIVE_ID, done);
        manager.cancel(LIVE_ID);
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.dino.prueba.TimerStore$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                TimerStore.clearLive$lambda$12(manager);
            }
        }, 250L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void clearLive$lambda$12(NotificationManager $manager) {
        Intrinsics.checkNotNullParameter($manager, "$manager");
        $manager.cancel(LIVE_ID);
    }

    private final PendingIntent actionIntent(Context context, String action, int code) {
        PendingIntent broadcast = PendingIntent.getBroadcast(context, code + 420, new Intent(context, (Class<?>) TimerActionReceiver.class).putExtra("accion", action), 201326592);
        Intrinsics.checkNotNullExpressionValue(broadcast, "getBroadcast(...)");
        return broadcast;
    }

    private final void schedule(Context context, JSONObject data) {
        cancelAlarm(context);
        if (!Intrinsics.areEqual(data.optString("tipo"), "temporizador") || data.optBoolean("pausado") || !data.optBoolean("activo")) {
            return;
        }
        long at = System.currentTimeMillis() + RangesKt.coerceAtLeast((long) (remaining(data) * ((double) 1000)), 200L);
        AlarmManager manager = (AlarmManager) context.getSystemService(AlarmManager.class);
        if (manager == null) {
            return;
        }
        PendingIntent pending = PendingIntent.getBroadcast(context, "timer".hashCode(), new Intent(context, (Class<?>) DinoAlarmReceiver.class).putExtra("timer", true), 201326592);
        try {
            if (Build.VERSION.SDK_INT >= 31 && manager.canScheduleExactAlarms()) {
                manager.setExactAndAllowWhileIdle(0, at, pending);
            } else {
                manager.setAndAllowWhileIdle(0, at, pending);
            }
        } catch (Exception e) {
            manager.set(0, at, pending);
        }
    }

    private final void cancelAlarm(Context context) {
        PendingIntent pending;
        AlarmManager manager = (AlarmManager) context.getSystemService(AlarmManager.class);
        if (manager == null || (pending = PendingIntent.getBroadcast(context, "timer".hashCode(), new Intent(context, (Class<?>) DinoAlarmReceiver.class), 603979776)) == null) {
            return;
        }
        manager.cancel(pending);
    }

    private final JSONObject view(JSONObject data) throws JSONException {
        double elapsed = elapsed$default(this, data, 0.0d, 2, null);
        JSONObject out = new JSONObject().put("tipo", data.optString("tipo")).put("titulo", data.optString("titulo")).put("nota", data.optString("nota")).put("pausado", data.optBoolean("pausado")).put("transcurrido", elapsed).put("creado", data.optString("creado"));
        if (Intrinsics.areEqual(data.optString("tipo"), "temporizador")) {
            double duration = data.optDouble("duracion");
            out.put("duracion", duration);
            out.put("restante", RangesKt.coerceAtLeast(duration - elapsed, 0.0d));
        }
        Intrinsics.checkNotNull(out);
        return out;
    }

    private final String describe(JSONObject item) {
        if (item == null) {
            return "No hay temporizador ni cronómetro activo.";
        }
        String it = item.optString("titulo");
        Intrinsics.checkNotNull(it);
        String it2 = kotlin.text.StringsKt.isBlank(it) ? "" : " «" + it + "»";
        String state = item.optBoolean("pausado") ? " (en pausa)" : "";
        if (!Intrinsics.areEqual(item.optString("tipo"), "temporizador")) {
            return "Cronómetro" + it2 + state + ": lleva " + fmt(item.optDouble("transcurrido")) + ".";
        }
        return "Temporizador" + it2 + state + ": faltan " + fmt(item.optDouble("restante")) + " de " + fmt(item.optDouble("duracion")) + ".";
    }

    private final String fmt(double seconds) {
        int total = RangesKt.coerceAtLeast((int) Math.rint(seconds), 0);
        int hours = total / 3600;
        int minutes = (total % 3600) / 60;
        int secs = total % 60;
        if (hours > 0) {
            String str = String.format("%02d", Arrays.copyOf(new Object[]{Integer.valueOf(minutes)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            String str2 = String.format("%02d", Arrays.copyOf(new Object[]{Integer.valueOf(secs)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            return hours + " h " + str + " min " + str2 + " s";
        }
        if (minutes > 0) {
            String str3 = String.format("%02d", Arrays.copyOf(new Object[]{Integer.valueOf(secs)}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            return minutes + " min " + str3 + " s";
        }
        return secs + " s";
    }

    static /* synthetic */ double elapsed$default(TimerStore timerStore, JSONObject jSONObject, double d, int i, Object obj) {
        if ((i & 2) != 0) {
            d = timerStore.now();
        }
        return timerStore.elapsed(jSONObject, d);
    }

    private final double elapsed(JSONObject data, double now) {
        double total = data.optDouble("acumulado");
        if (data.optBoolean("activo") && !data.optBoolean("pausado") && data.optDouble("inicio") > 0.0d) {
            return total + RangesKt.coerceAtLeast(now - data.optDouble("inicio"), 0.0d);
        }
        return total;
    }

    private final double remaining(JSONObject data) {
        return RangesKt.coerceAtLeast(data.optDouble("duracion") - elapsed$default(this, data, 0.0d, 2, null), 0.0d);
    }

    private final double now() {
        return System.currentTimeMillis() / 1000.0d;
    }

    private final JSONObject read(Context context) {
        File file = file(context);
        if (!file.exists()) {
            return new JSONObject();
        }
        try {
            return new JSONObject(FilesKt.readText(file, Charsets.UTF_8));
        } catch (Exception e) {
            return new JSONObject();
        }
    }

    private final void write(Context context, JSONObject data) throws JSONException {
        File file = file(context);
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        File tmp = new File(file.getParentFile(), "temporizador.json.tmp");
        String string = data.toString(2);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        FilesKt.writeText(tmp, string, Charsets.UTF_8);
        if (!tmp.renameTo(file)) {
            String string2 = data.toString(2);
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            FilesKt.writeText(file, string2, Charsets.UTF_8);
            tmp.delete();
        }
    }

    private final void migrate(Context context) throws JSONException {
        double elapsed;
        JSONObject data = read(context);
        if (data.optBoolean("activo") && !data.has("acumulado")) {
            String strOptString = data.optString("tipo");
            if (kotlin.text.StringsKt.isBlank(strOptString)) {
                strOptString = "temporizador";
            }
            String kind = strOptString;
            Long lValueOf = Long.valueOf(data.optLong("inicio"));
            long it = lValueOf.longValue();
            if (!(it > 0)) {
                lValueOf = null;
            }
            long started = lValueOf != null ? lValueOf.longValue() : System.currentTimeMillis();
            long duration = data.optLong("segundos");
            String str = "pausado";
            boolean paused = data.optBoolean("pausado");
            if (!Intrinsics.areEqual(kind, "temporizador")) {
                str = "pausado";
                elapsed = RangesKt.coerceAtLeast((System.currentTimeMillis() - started) / 1000.0d, 0.0d);
            } else {
                long left = paused ? data.optLong("restante") : RangesKt.coerceAtLeast(data.optLong("fin") - System.currentTimeMillis(), 0L);
                elapsed = RangesKt.coerceAtLeast(((((long) 1000) * duration) - left) / 1000.0d, 0.0d);
            }
            JSONObject jSONObjectPut = new JSONObject().put("activo", true).put("tipo", kind).put("titulo", data.optString("titulo")).put("nota", data.optString("nota")).put("duracion", Intrinsics.areEqual(kind, "temporizador") ? duration : 0L).put("inicio", paused ? 0 : Double.valueOf(now())).put("acumulado", elapsed).put(str, paused).put("creado", Instant.now().toString());
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            write(context, jSONObjectPut);
        }
    }

    private final void ensure(NotificationManager manager, String id, String name, int importance) {
        if (manager.getNotificationChannel(id) == null) {
            NotificationChannel channel = new NotificationChannel(id, name, importance);
            if (importance < 4) {
                channel.setSound(null, null);
                channel.enableVibration(false);
            }
            manager.createNotificationChannel(channel);
        }
    }
}
