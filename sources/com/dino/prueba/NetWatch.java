package com.dino.prueba;

import android.content.Context;
import android.net.TrafficStats;
import android.os.SystemClock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: NetWatch.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0006H\u0002J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u000e\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/dino/prueba/NetWatch;", "", "()V", "HOLD_MS", "", "LIMIT_KB", "", "started", "", "stop", "announce", "context", "Landroid/content/Context;", "rate", "loop", "", "start", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class NetWatch {
    private static final long HOLD_MS = 4000;
    private static final double LIMIT_KB = 2048.0d;
    private static volatile boolean started;
    private static volatile boolean stop;
    public static final NetWatch INSTANCE = new NetWatch();
    public static final int $stable = 8;

    private NetWatch() {
    }

    public final void start(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (started) {
            return;
        }
        started = true;
        stop = false;
        final Context app = context.getApplicationContext();
        ThreadsKt.thread$default(false, true, (ClassLoader) null, "dino-red", 0, new Function0<Unit>() { // from class: com.dino.prueba.NetWatch.start.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m268invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m268invoke() {
                NetWatch netWatch = NetWatch.INSTANCE;
                Context context2 = app;
                Intrinsics.checkNotNullExpressionValue(context2, "$app");
                netWatch.loop(context2);
            }
        }, 21, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loop(Context context) {
        long highSince = 0;
        long delta = 0;
        long previous = -1;
        boolean alerting = false;
        while (!stop) {
            try {
                Thread.sleep(1000L);
                UserStore store = new UserStore(context);
                if (!store.alertaRed()) {
                    previous = -1;
                    highSince = 0;
                    alerting = false;
                } else {
                    long nowBytes = TrafficStats.getTotalTxBytes();
                    long now = SystemClock.elapsedRealtime();
                    if (nowBytes >= 0) {
                        if (previous < 0 || delta == 0) {
                            previous = nowBytes;
                            delta = now;
                        } else {
                            double seconds = (now - delta) / 1000.0d;
                            delta = now;
                            if (seconds < 0.2d) {
                                previous = nowBytes;
                            } else {
                                long last = nowBytes - previous;
                                long delta2 = RangesKt.coerceAtLeast(last, 0L);
                                double rate = (delta2 / 1024.0d) / seconds;
                                if (rate >= LIMIT_KB) {
                                    if (highSince == 0) {
                                        highSince = now;
                                    } else if (!alerting && now - highSince >= HOLD_MS) {
                                        if (announce(context, rate)) {
                                            alerting = true;
                                        }
                                    }
                                    delta = delta;
                                    previous = nowBytes;
                                } else {
                                    highSince = 0;
                                    alerting = false;
                                    delta = delta;
                                    previous = nowBytes;
                                }
                            }
                        }
                    }
                }
            } catch (InterruptedException e) {
                return;
            }
        }
    }

    private final boolean announce(Context context, double rate) {
        if (AlertHub.INSTANCE.busy()) {
            return false;
        }
        String lang = new UserStore(context).language();
        NotifTexts copy = NotifTexts.INSTANCE.of(lang);
        String phrase = copy.netPhrase(rate);
        String title = copy.getNetStatus();
        AlertHub.INSTANCE.notice(context, title, phrase, true);
        return true;
    }
}
