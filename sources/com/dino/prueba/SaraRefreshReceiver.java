package com.dino.prueba;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SaraClock.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\t"}, d2 = {"Lcom/dino/prueba/SaraRefreshReceiver;", "Landroid/content/BroadcastReceiver;", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SaraRefreshReceiver extends BroadcastReceiver {
    public static final int $stable = 0;

    @Override // android.content.BroadcastReceiver
    public void onReceive(final Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        final BroadcastReceiver.PendingResult pending = goAsync();
        new Thread(new Runnable() { // from class: com.dino.prueba.SaraRefreshReceiver$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                SaraRefreshReceiver.onReceive$lambda$0(context, pending);
            }
        }, "sara-2am").start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onReceive$lambda$0(Context $context, BroadcastReceiver.PendingResult $pending) {
        Intrinsics.checkNotNullParameter($context, "$context");
        try {
            UserStore store = new UserStore($context);
            if (!Intrinsics.areEqual(store.mascot(), "sara")) {
                SaraClock.INSTANCE.cancel($context);
                return;
            }
            SaraStore.Load result = SaraStore.INSTANCE.loadDetailed();
            if (result.getOk()) {
                store.saveSaraTrainAt(System.currentTimeMillis());
            } else {
                store.saveMascot("dino");
                SaraStore.INSTANCE.clear();
                LauncherIcon.INSTANCE.apply($context, "dino");
            }
            SaraClock.INSTANCE.schedule($context);
            Function2<Boolean, String, Unit> listener = SaraClock.INSTANCE.getListener();
            if (listener != null) {
                listener.invoke(Boolean.valueOf(result.getOk()), result.getReason());
            }
        } finally {
            $pending.finish();
        }
    }
}
