package com.dino.prueba;

import android.content.Context;
import java.time.LocalDateTime;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: TaskStore.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/dino/prueba/TaskClock;", "", "()V", "started", "", "start", "", "context", "Landroid/content/Context;", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class TaskClock {
    private static volatile boolean started;
    public static final TaskClock INSTANCE = new TaskClock();
    public static final int $stable = 8;

    private TaskClock() {
    }

    public final void start(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (started) {
            return;
        }
        started = true;
        final Context app = context.getApplicationContext();
        ThreadsKt.thread$default(false, true, (ClassLoader) null, "tareas", 0, new Function0<Unit>() { // from class: com.dino.prueba.TaskClock.start.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m405invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m405invoke() {
                while (true) {
                    try {
                        TaskStore taskStore = TaskStore.INSTANCE;
                        Context context2 = app;
                        Intrinsics.checkNotNullExpressionValue(context2, "$app");
                        taskStore.fireDue(context2);
                    } catch (Exception e) {
                    }
                    LocalDateTime now = LocalDateTime.now();
                    long wait = RangesKt.coerceIn((60050 - (((long) now.getSecond()) * 1000)) - (((long) now.getNano()) / 1000000), 1000L, 10000L);
                    try {
                        Thread.sleep(wait);
                    } catch (InterruptedException e2) {
                        return;
                    }
                }
            }
        }, 21, (Object) null);
    }
}
