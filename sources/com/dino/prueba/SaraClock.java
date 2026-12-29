package com.dino.prueba;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import java.time.LocalDateTime;
import java.time.ZoneId;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SaraClock.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u0012J\u000e\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0016J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u000e\u0010\u0019\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R.\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/dino/prueba/SaraClock;", "", "()V", "REQUEST", "", "listener", "Lkotlin/Function2;", "", "", "", "getListener", "()Lkotlin/jvm/functions/Function2;", "setListener", "(Lkotlin/jvm/functions/Function2;)V", "cancel", "context", "Landroid/content/Context;", "lastTwoAm", "Ljava/time/LocalDateTime;", "now", "needsRefresh", "store", "Lcom/dino/prueba/UserStore;", "pending", "Landroid/app/PendingIntent;", "schedule", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SaraClock {
    private static final int REQUEST = 2202;
    private static volatile Function2<? super Boolean, ? super String, Unit> listener;
    public static final SaraClock INSTANCE = new SaraClock();
    public static final int $stable = 8;

    private SaraClock() {
    }

    public final Function2<Boolean, String, Unit> getListener() {
        return listener;
    }

    public final void setListener(Function2<? super Boolean, ? super String, Unit> function2) {
        listener = function2;
    }

    public static /* synthetic */ LocalDateTime lastTwoAm$default(SaraClock saraClock, LocalDateTime localDateTime, int i, Object obj) {
        if ((i & 1) != 0) {
            localDateTime = LocalDateTime.now();
            Intrinsics.checkNotNullExpressionValue(localDateTime, "now(...)");
        }
        return saraClock.lastTwoAm(localDateTime);
    }

    public final LocalDateTime lastTwoAm(LocalDateTime now) {
        Intrinsics.checkNotNullParameter(now, "now");
        LocalDateTime today = now.toLocalDate().atTime(2, 0);
        if (!now.isBefore(today)) {
            Intrinsics.checkNotNull(today);
            return today;
        }
        LocalDateTime localDateTimeMinusDays = today.minusDays(1L);
        Intrinsics.checkNotNullExpressionValue(localDateTimeMinusDays, "minusDays(...)");
        return localDateTimeMinusDays;
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [java.time.ZonedDateTime] */
    public final boolean needsRefresh(UserStore store) {
        Intrinsics.checkNotNullParameter(store, "store");
        if (!Intrinsics.areEqual(store.mascot(), "sara")) {
            return false;
        }
        if (kotlin.text.StringsKt.isBlank(SaraStore.INSTANCE.text())) {
            return true;
        }
        long last = store.saraTrainAt();
        long mark = lastTwoAm$default(this, null, 1, null).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
        return last < mark;
    }

    /* JADX WARN: Type inference failed for: r4v5, types: [java.time.ZonedDateTime] */
    public final void schedule(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        UserStore store = new UserStore(context);
        if (!Intrinsics.areEqual(store.mascot(), "sara")) {
            cancel(context);
            return;
        }
        AlarmManager manager = (AlarmManager) context.getSystemService(AlarmManager.class);
        if (manager == null) {
            return;
        }
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime next = now.toLocalDate().atTime(2, 0);
        if (!next.isAfter(now)) {
            next = next.plusDays(1L);
        }
        long at = next.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
        PendingIntent pending = pending(context);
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

    public final void cancel(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AlarmManager manager = (AlarmManager) context.getSystemService(AlarmManager.class);
        if (manager == null) {
            return;
        }
        manager.cancel(pending(context));
    }

    private final PendingIntent pending(Context context) {
        Intent intent = new Intent(context, (Class<?>) SaraRefreshReceiver.class);
        PendingIntent broadcast = PendingIntent.getBroadcast(context, REQUEST, intent, 201326592);
        Intrinsics.checkNotNullExpressionValue(broadcast, "getBroadcast(...)");
        return broadcast;
    }
}
