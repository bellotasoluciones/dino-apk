package com.dino.prueba;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.os.VibratorManager;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: WakeCue.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\b\u0010\u000b\u001a\u00020\bH\u0002J\b\u0010\f\u001a\u00020\bH\u0002J\u0006\u0010\r\u001a\u00020\bJ\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/dino/prueba/WakeCue;", "", "()V", "pulseThread", "Ljava/lang/Thread;", "pulsing", "", "play", "", "context", "Landroid/content/Context;", "pulseOnce", "startPulse", "stop", "vibrate", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class WakeCue {
    private static Thread pulseThread;
    private static volatile boolean pulsing;
    public static final WakeCue INSTANCE = new WakeCue();
    public static final int $stable = 8;

    private WakeCue() {
    }

    public final void play(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        vibrate(context);
        startPulse();
    }

    public final void stop() {
        pulsing = false;
    }

    private final void startPulse() {
        if (pulsing) {
            return;
        }
        pulsing = true;
        Thread it = new Thread(new Runnable() { // from class: com.dino.prueba.WakeCue$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                WakeCue.startPulse$lambda$0();
            }
        }, "dino-wake-cue");
        it.start();
        pulseThread = it;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startPulse$lambda$0() {
        while (pulsing) {
            INSTANCE.pulseOnce();
            for (int waited = 0; pulsing && waited < 380; waited += 40) {
                try {
                    Thread.sleep(40L);
                } catch (InterruptedException e) {
                    return;
                }
            }
        }
    }

    private final void vibrate(Context context) {
        Vibrator vibrator;
        if (Build.VERSION.SDK_INT >= 31) {
            VibratorManager vibratorManager = (VibratorManager) context.getSystemService(VibratorManager.class);
            vibrator = vibratorManager != null ? vibratorManager.getDefaultVibrator() : null;
        } else {
            vibrator = (Vibrator) context.getSystemService(Vibrator.class);
        }
        if (vibrator != null && vibrator.hasVibrator()) {
            long[] timings = {0, 28, 42, 28, 42, 46};
            vibrator.vibrate(VibrationEffect.createWaveform(timings, -1));
        }
    }

    private final void pulseOnce() {
        List<Pair> notes = CollectionsKt.listOf(new Pair[]{TuplesKt.to(Double.valueOf(784.0d), 70), TuplesKt.to(Double.valueOf(1174.7d), 120)});
        int iIntValue = 0;
        for (Pair it : notes) {
            iIntValue += (((Number) it.getSecond()).intValue() * 22050) / 1000;
        }
        int samples = iIntValue;
        short[] pcm = new short[samples];
        int at = 0;
        List $this$forEach$iv = notes;
        int $i$f$forEach = 0;
        Iterator it2 = $this$forEach$iv.iterator();
        while (it2.hasNext()) {
            Object element$iv = it2.next();
            Pair pair = (Pair) element$iv;
            int i = 0;
            double hz = ((Number) pair.component1()).doubleValue();
            int ms = ((Number) pair.component2()).intValue();
            int count = (22050 * ms) / 1000;
            int i2 = 0;
            while (i2 < count) {
                List notes2 = notes;
                Iterable $this$forEach$iv2 = $this$forEach$iv;
                double t = ((double) i2) / ((double) 22050);
                Iterator it3 = it2;
                double fadeIn = RangesKt.coerceAtMost(((double) i2) / (((double) 22050) * 0.012d), 1.0d);
                int ms2 = ms;
                double fadeOut = RangesKt.coerceAtMost(((double) (count - i2)) / (((double) 22050) * 0.04d), 1.0d);
                double wave = Math.sin(6.283185307179586d * hz * t) * 0.26d * fadeIn * fadeOut;
                double t2 = 32767;
                pcm[at] = (short) (t2 * wave);
                i2++;
                notes = notes2;
                samples = samples;
                $this$forEach$iv = $this$forEach$iv2;
                $i$f$forEach = $i$f$forEach;
                it2 = it3;
                element$iv = element$iv;
                at++;
                i = i;
                ms = ms2;
            }
        }
        AudioTrack track = new AudioTrack.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(13).setContentType(4).build()).setAudioFormat(new AudioFormat.Builder().setSampleRate(22050).setEncoding(2).setChannelMask(4).build()).setBufferSizeInBytes(pcm.length * 2).setTransferMode(0).build();
        Intrinsics.checkNotNullExpressionValue(track, "build(...)");
        try {
            track.write(pcm, 0, pcm.length);
            track.play();
            Thread.sleep(220L);
            try {
                Result.Companion companion = Result.Companion;
                WakeCue wakeCue = this;
                track.stop();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                th = th;
                Result.Companion companion2 = Result.Companion;
                Object objCreateFailure = ResultKt.createFailure(th);
            }
        } catch (Exception e) {
            try {
                Result.Companion companion3 = Result.Companion;
                track.stop();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th2) {
                th = th2;
                Result.Companion companion4 = Result.Companion;
                Object objCreateFailure2 = ResultKt.createFailure(th);
            }
        } finally {
            try {
                Result.Companion companion5 = Result.Companion;
                track.stop();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th3) {
                Result.Companion companion6 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th3));
            }
            track.release();
        }
    }
}
