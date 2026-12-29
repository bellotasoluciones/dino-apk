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
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TimerCue.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bH\u0002J\u000e\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/dino/prueba/TimerCue;", "", "()V", "main", "Landroid/os/Handler;", "ringing", "", "ringtone", "Landroid/media/Ringtone;", "vibrator", "Landroid/os/Vibrator;", "loopOldTone", "", "tone", "start", "context", "Landroid/content/Context;", "stop", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class TimerCue {
    private static volatile boolean ringing;
    private static Ringtone ringtone;
    private static Vibrator vibrator;
    public static final TimerCue INSTANCE = new TimerCue();
    private static final Handler main = new Handler(Looper.getMainLooper());
    public static final int $stable = 8;

    private TimerCue() {
    }

    public final void start(Context context) {
        Vibrator vib;
        Intrinsics.checkNotNullParameter(context, "context");
        if (ReminderCue.INSTANCE.getRinging()) {
            return;
        }
        stop();
        ringing = true;
        Context app = context.getApplicationContext();
        try {
            Uri uri = RingtoneManager.getActualDefaultRingtoneUri(app, 1);
            if (uri == null) {
                uri = RingtoneManager.getDefaultUri(1);
            }
            Ringtone tone = RingtoneManager.getRingtone(app, uri);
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
            VibratorManager vibratorManager = (VibratorManager) app.getSystemService(VibratorManager.class);
            vib = vibratorManager != null ? vibratorManager.getDefaultVibrator() : null;
        } else {
            vib = (Vibrator) app.getSystemService(Vibrator.class);
        }
        vibrator = vib;
        if (vib != null && vib.hasVibrator()) {
            long[] pattern = {0, 420, 180, 420, 180, 420, 900};
            vib.vibrate(VibrationEffect.createWaveform(pattern, 0));
        }
        main.postDelayed(new Runnable() { // from class: com.dino.prueba.TimerCue$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                TimerCue.start$lambda$0();
            }
        }, 16000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$0() {
        INSTANCE.stop();
    }

    public final void stop() {
        Unit unit;
        Unit unit2;
        ringing = false;
        try {
            Result.Companion companion = Result.Companion;
            TimerCue timerCue = this;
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
            TimerCue timerCue2 = this;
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

    private final void loopOldTone(final Ringtone tone) {
        main.postDelayed(new Runnable() { // from class: com.dino.prueba.TimerCue$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                TimerCue.loopOldTone$lambda$4(tone);
            }
        }, 1800L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loopOldTone$lambda$4(Ringtone $tone) {
        Intrinsics.checkNotNullParameter($tone, "$tone");
        if (ringing && ringtone == $tone) {
            TimerCue timerCue = INSTANCE;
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
}
