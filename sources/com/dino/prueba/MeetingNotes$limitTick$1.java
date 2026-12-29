package com.dino.prueba;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MeetingNotes.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/dino/prueba/MeetingNotes$limitTick$1", "Ljava/lang/Runnable;", "run", "", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MeetingNotes$limitTick$1 implements Runnable {
    MeetingNotes$limitTick$1() {
    }

    @Override // java.lang.Runnable
    public void run() {
        final Context app = MeetingNotes.appCtx;
        if (app != null && MeetingNotes.listening) {
            if (MeetingNotes.startedAt <= 0 || System.currentTimeMillis() - MeetingNotes.startedAt < 7200000) {
                MeetingNotes.main.postDelayed(this, 5000L);
            } else {
                MeetingNotes.work.execute(new Runnable() { // from class: com.dino.prueba.MeetingNotes$limitTick$1$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        MeetingNotes$limitTick$1.run$lambda$0(app);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void run$lambda$0(Context $app) throws Throwable {
        Intrinsics.checkNotNullParameter($app, "$app");
        MeetingNotes.INSTANCE.stop($app);
    }
}
