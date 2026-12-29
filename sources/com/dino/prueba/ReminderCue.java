package com.dino.prueba;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.os.VibratorManager;
import java.io.File;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ReminderCue.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u001b\u001a\u00020\u000eJ\u0006\u0010\u001c\u001a\u00020\u0013J\u0006\u0010\u001d\u001a\u00020\u000eJ\u0010\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u0004H\u0002J\u0006\u0010 \u001a\u00020\u000eJ\u0010\u0010!\u001a\u00020\"2\u0006\u0010\u001f\u001a\u00020\u0004H\u0002J\u001e\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0013\u0018\u00010$2\u0006\u0010\u001f\u001a\u00020\u0004H\u0002J\u0010\u0010%\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020\u0018H\u0002J\u001c\u0010'\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u00042\f\u0010(\u001a\b\u0012\u0004\u0012\u00020*0)J\u000e\u0010+\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u0004J \u0010,\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010-\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0013H\u0002J\u0010\u0010.\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u0004H\u0002J\b\u0010/\u001a\u00020\u000eH\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u0013@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/dino/prueba/ReminderCue;", "", "()V", "app", "Landroid/content/Context;", "<set-?>", "Lcom/dino/prueba/ReminderCard;", "current", "getCurrent", "()Lcom/dino/prueba/ReminderCard;", "main", "Landroid/os/Handler;", "onChange", "Lkotlin/Function0;", "", "getOnChange", "()Lkotlin/jvm/functions/Function0;", "setOnChange", "(Lkotlin/jvm/functions/Function0;)V", "", "ringing", "getRinging", "()Z", "ringtone", "Landroid/media/Ringtone;", "vibrator", "Landroid/os/Vibrator;", "answer", "answered", "clear", "clearLive", "context", "decline", "liveFile", "Ljava/io/File;", "loadLive", "Lkotlin/Pair;", "loopOldTone", "tone", "present", "items", "", "Lorg/json/JSONObject;", "restore", "saveLive", "card", "startRing", "stopRing", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ReminderCue {
    private static Context app;
    private static volatile ReminderCard current;
    private static Function0<Unit> onChange;
    private static volatile boolean ringing;
    private static Ringtone ringtone;
    private static Vibrator vibrator;
    public static final ReminderCue INSTANCE = new ReminderCue();
    private static final Handler main = new Handler(Looper.getMainLooper());
    public static final int $stable = 8;

    private ReminderCue() {
    }

    public final ReminderCard getCurrent() {
        return current;
    }

    public final boolean getRinging() {
        return ringing;
    }

    public final Function0<Unit> getOnChange() {
        return onChange;
    }

    public final void setOnChange(Function0<Unit> function0) {
        onChange = function0;
    }

    public final void present(Context context, List<? extends JSONObject> items) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(items, "items");
        if (items.isEmpty()) {
            return;
        }
        String lang = new UserStore(context).language();
        NotifTexts copy = NotifTexts.INSTANCE.of(lang);
        JSONObject first = (JSONObject) CollectionsKt.first(items);
        String strOptString = first.optString("titulo");
        if (kotlin.text.StringsKt.isBlank(strOptString)) {
            strOptString = copy.getReminder();
        }
        String title = strOptString;
        String strOptString2 = first.optString("nota");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        String note = kotlin.text.StringsKt.trim(strOptString2).toString();
        String strOptString3 = first.optString("cuando");
        if (kotlin.text.StringsKt.isBlank(strOptString3)) {
            Iterable $this$filter$iv = CollectionsKt.listOf(new String[]{first.optString("fecha"), first.optString("hora")});
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                String it = (String) element$iv$iv;
                Intrinsics.checkNotNull(it);
                if (!kotlin.text.StringsKt.isBlank(it)) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            strOptString3 = CollectionsKt.joinToString$default((List) destination$iv$iv, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        }
        String whenText = strOptString3;
        String extra = items.size() > 1 ? " (+" + (items.size() - 1) + ")" : "";
        StringBuilder $this$present_u24lambda_u243 = new StringBuilder();
        String lang2 = copy.getReminderLine();
        $this$present_u24lambda_u243.append(copy.fill(lang2, TuplesKt.to("title", title)));
        if ((!kotlin.text.StringsKt.isBlank(note)) && !kotlin.text.StringsKt.equals(note, title, true)) {
            $this$present_u24lambda_u243.append(" ").append(kotlin.text.StringsKt.take(note, 240));
        }
        String phrase = $this$present_u24lambda_u243.toString();
        Intrinsics.checkNotNullExpressionValue(phrase, "toString(...)");
        String strOptString4 = first.optString("id");
        Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
        Intrinsics.checkNotNull(whenText);
        current = new ReminderCard(strOptString4, title + extra, note, whenText, phrase);
        app = context.getApplicationContext();
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        ReminderCard reminderCard = current;
        Intrinsics.checkNotNull(reminderCard);
        saveLive(applicationContext, reminderCard, false);
        Context applicationContext2 = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
        startRing(applicationContext2);
        DinoAlerts dinoAlerts = DinoAlerts.INSTANCE;
        ReminderCard reminderCard2 = current;
        Intrinsics.checkNotNull(reminderCard2);
        dinoAlerts.showReminder(context, reminderCard2);
        ReminderLaunch.INSTANCE.open(context);
        main.post(new Runnable() { // from class: com.dino.prueba.ReminderCue$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                ReminderCue.present$lambda$4();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void present$lambda$4() {
        Function0<Unit> function0 = onChange;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void restore(Context context) {
        Pair<ReminderCard, Boolean> pairLoadLive;
        Intrinsics.checkNotNullParameter(context, "context");
        if (current == null && (pairLoadLive = loadLive(context)) != null) {
            current = (ReminderCard) pairLoadLive.getFirst();
            app = context.getApplicationContext();
            if (!((Boolean) pairLoadLive.getSecond()).booleanValue()) {
                Context applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                startRing(applicationContext);
            }
            DinoAlerts.INSTANCE.showReminder(context, (ReminderCard) pairLoadLive.getFirst());
            main.post(new Runnable() { // from class: com.dino.prueba.ReminderCue$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    ReminderCue.restore$lambda$5();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void restore$lambda$5() {
        Function0<Unit> function0 = onChange;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final boolean answered() {
        Pair<ReminderCard, Boolean> pairLoadLive;
        Context ctx = app;
        return (ctx == null || (pairLoadLive = loadLive(ctx)) == null || !((Boolean) pairLoadLive.getSecond()).booleanValue()) ? false : true;
    }

    public final void answer() {
        stopRing();
        ReminderCard card = current;
        Context ctx = app;
        if (card != null && ctx != null) {
            saveLive(ctx, card, true);
        }
        main.post(new Runnable() { // from class: com.dino.prueba.ReminderCue$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                ReminderCue.answer$lambda$6();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void answer$lambda$6() {
        Function0<Unit> function0 = onChange;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void decline() {
        stopRing();
        current = null;
        Context ctx = app;
        if (ctx != null) {
            clearLive(ctx);
            DinoAlerts.INSTANCE.clearReminder(ctx);
        }
        main.post(new Runnable() { // from class: com.dino.prueba.ReminderCue$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                ReminderCue.decline$lambda$7();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void decline$lambda$7() {
        Function0<Unit> function0 = onChange;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void clear() {
        stopRing();
        current = null;
        Context ctx = app;
        if (ctx != null) {
            clearLive(ctx);
            DinoAlerts.INSTANCE.clearReminder(ctx);
        }
        main.post(new Runnable() { // from class: com.dino.prueba.ReminderCue$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                ReminderCue.clear$lambda$8();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void clear$lambda$8() {
        Function0<Unit> function0 = onChange;
        if (function0 != null) {
            function0.invoke();
        }
    }

    private final File liveFile(Context context) {
        return new File(context.getFilesDir(), "reminder-live.json");
    }

    private final void saveLive(Context context, ReminderCard card, boolean answered) throws JSONException {
        JSONObject json = new JSONObject().put("id", card.getId()).put("title", card.getTitle()).put("note", card.getNote()).put("whenText", card.getWhenText()).put("phrase", card.getPhrase()).put("answered", answered);
        File fileLiveFile = liveFile(context);
        String string = json.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        FilesKt.writeText$default(fileLiveFile, string, (Charset) null, 2, (Object) null);
    }

    private final Pair<ReminderCard, Boolean> loadLive(Context context) {
        File file = liveFile(context);
        if (!file.exists()) {
            return null;
        }
        try {
            JSONObject json = new JSONObject(FilesKt.readText$default(file, (Charset) null, 1, (Object) null));
            String strOptString = json.optString("id");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            String strOptString2 = json.optString("title");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            String strOptString3 = json.optString("note");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
            String strOptString4 = json.optString("whenText");
            Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
            String strOptString5 = json.optString("phrase");
            Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
            return TuplesKt.to(new ReminderCard(strOptString, strOptString2, strOptString3, strOptString4, strOptString5), Boolean.valueOf(json.optBoolean("answered")));
        } catch (Exception e) {
            return null;
        }
    }

    private final void clearLive(Context context) {
        try {
            Result.Companion companion = Result.Companion;
            ReminderCue $this$clearLive_u24lambda_u249 = this;
            Result.constructor-impl(Boolean.valueOf($this$clearLive_u24lambda_u249.liveFile(context).delete()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    private final void startRing(Context context) {
        Vibrator vib;
        stopRing();
        ringing = true;
        try {
            Uri uri = RingtoneManager.getActualDefaultRingtoneUri(context, 1);
            if (uri == null) {
                uri = RingtoneManager.getDefaultUri(1);
            }
            Ringtone tone = RingtoneManager.getRingtone(context, uri);
            if (tone != null) {
                if (Build.VERSION.SDK_INT >= 28) {
                    tone.setLooping(true);
                    tone.setAudioAttributes(new AudioAttributes.Builder().setUsage(6).setContentType(4).build());
                }
                tone.play();
                ringtone = tone;
                if (Build.VERSION.SDK_INT < 28) {
                    loopOldTone(tone);
                }
            }
        } catch (Exception e) {
        }
        if (Build.VERSION.SDK_INT >= 31) {
            VibratorManager vibratorManager = (VibratorManager) context.getSystemService(VibratorManager.class);
            vib = vibratorManager != null ? vibratorManager.getDefaultVibrator() : null;
        } else {
            vib = (Vibrator) context.getSystemService(Vibrator.class);
        }
        vibrator = vib;
        if (vib != null && vib.hasVibrator()) {
            long[] pattern = {0, 420, 180, 420, 180, 420, 900};
            vib.vibrate(VibrationEffect.createWaveform(pattern, 0));
        }
    }

    private final void loopOldTone(final Ringtone tone) {
        main.postDelayed(new Runnable() { // from class: com.dino.prueba.ReminderCue$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                ReminderCue.loopOldTone$lambda$11(tone);
            }
        }, 1800L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loopOldTone$lambda$11(Ringtone $tone) {
        Intrinsics.checkNotNullParameter($tone, "$tone");
        if (ringing && ringtone == $tone) {
            ReminderCue reminderCue = INSTANCE;
            try {
                Result.Companion companion = Result.Companion;
                if (!$tone.isPlaying()) {
                    $tone.play();
                }
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            INSTANCE.loopOldTone($tone);
        }
    }

    private final void stopRing() {
        Unit unit;
        Unit unit2;
        ringing = false;
        try {
            Result.Companion companion = Result.Companion;
            ReminderCue reminderCue = this;
            Ringtone ringtone2 = ringtone;
            if (ringtone2 != null) {
                ringtone2.stop();
                unit2 = Unit.INSTANCE;
            } else {
                unit2 = null;
            }
            Result.constructor-impl(unit2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        ringtone = null;
        try {
            Result.Companion companion3 = Result.Companion;
            ReminderCue reminderCue2 = this;
            Vibrator vibrator2 = vibrator;
            if (vibrator2 != null) {
                vibrator2.cancel();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th2));
        }
        vibrator = null;
    }
}
