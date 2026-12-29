package com.dino.prueba;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppUpdater.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u000e\u001a\u00020\u00072\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/dino/prueba/UpdateWatch;", "", "()V", "DAY_MS", "", "listener", "Lkotlin/Function0;", "", "getListener", "()Lkotlin/jvm/functions/Function0;", "setListener", "(Lkotlin/jvm/functions/Function0;)V", "started", "", "attach", "onDue", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class UpdateWatch {
    private static final long DAY_MS = 86400000;
    private static volatile Function0<Unit> listener;
    private static volatile boolean started;
    public static final UpdateWatch INSTANCE = new UpdateWatch();
    public static final int $stable = 8;

    private UpdateWatch() {
    }

    public final Function0<Unit> getListener() {
        return listener;
    }

    public final void setListener(Function0<Unit> function0) {
        listener = function0;
    }

    public final void attach(Function0<Unit> onDue) {
        Intrinsics.checkNotNullParameter(onDue, "onDue");
        listener = onDue;
        if (started) {
            return;
        }
        started = true;
        new Thread(new Runnable() { // from class: com.dino.prueba.UpdateWatch$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                UpdateWatch.attach$lambda$0();
            }
        }, "dino-update-watch").start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void attach$lambda$0() {
        while (true) {
            Function0<Unit> function0 = listener;
            if (function0 != null) {
                function0.invoke();
            }
            try {
                Thread.sleep(DAY_MS);
            } catch (InterruptedException e) {
                return;
            }
        }
    }
}
