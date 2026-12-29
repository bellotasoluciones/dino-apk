package com.dino.prueba;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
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

/* JADX INFO: compiled from: AlertBeep.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0002J\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\u0006"}, d2 = {"Lcom/dino/prueba/AlertBeep;", "", "()V", "chime", "", "play", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AlertBeep {
    public static final int $stable = 0;
    public static final AlertBeep INSTANCE = new AlertBeep();

    private AlertBeep() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void play$lambda$0() {
        INSTANCE.chime();
    }

    public final void play() {
        new Thread(new Runnable() { // from class: com.dino.prueba.AlertBeep$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                AlertBeep.play$lambda$0();
            }
        }, "dino-aviso-pitido").start();
    }

    private final void chime() {
        List<Pair> notes = CollectionsKt.listOf(new Pair[]{TuplesKt.to(Double.valueOf(784.0d), 70), TuplesKt.to(Double.valueOf(1046.5d), 90), TuplesKt.to(Double.valueOf(1318.5d), 140)});
        int samples = 0;
        for (Pair it : notes) {
            samples += (((Number) it.getSecond()).intValue() * 22050) / 1000;
        }
        short[] pcm = new short[samples];
        List $this$forEach$iv = notes;
        int $i$f$forEach = 0;
        int at = 0;
        for (Object element$iv : $this$forEach$iv) {
            Pair pair = (Pair) element$iv;
            int i = 0;
            double hz = ((Number) pair.component1()).doubleValue();
            int ms = ((Number) pair.component2()).intValue();
            int count = (22050 * ms) / 1000;
            int i2 = 0;
            while (i2 < count) {
                Iterable $this$forEach$iv2 = $this$forEach$iv;
                double t = ((double) i2) / ((double) 22050);
                int ms2 = ms;
                double fadeIn = RangesKt.coerceAtMost(((double) i2) / (((double) 22050) * 0.01d), 1.0d);
                List notes2 = notes;
                double fadeOut = RangesKt.coerceAtMost(((double) (count - i2)) / (((double) 22050) * 0.045d), 1.0d);
                double wave = Math.sin(6.283185307179586d * hz * t) * 0.26d * fadeIn * fadeOut;
                double fadeOut2 = 32767;
                pcm[at] = (short) (fadeOut2 * wave);
                i2++;
                samples = samples;
                $this$forEach$iv = $this$forEach$iv2;
                $i$f$forEach = $i$f$forEach;
                i = i;
                ms = ms2;
                at++;
                element$iv = element$iv;
                notes = notes2;
            }
        }
        AudioTrack track = new AudioTrack.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(5).setContentType(4).build()).setAudioFormat(new AudioFormat.Builder().setSampleRate(22050).setEncoding(2).setChannelMask(4).build()).setBufferSizeInBytes(pcm.length * 2).setTransferMode(0).build();
        Intrinsics.checkNotNullExpressionValue(track, "build(...)");
        try {
            track.write(pcm, 0, pcm.length);
            track.play();
            Thread.sleep(340L);
            try {
                Result.Companion companion = Result.Companion;
                AlertBeep alertBeep = this;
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
