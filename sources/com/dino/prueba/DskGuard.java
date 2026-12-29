package com.dino.prueba;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DskGuard.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000f\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010*\u001a\u00020+J\u000e\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\fJ\b\u0010.\u001a\u00020/H\u0002J\u0018\u00100\u001a\u00020+2\u0006\u0010-\u001a\u00020\f2\b\b\u0002\u00101\u001a\u00020\u0006J\u0006\u00102\u001a\u00020+J\u0006\u00103\u001a\u00020\u0006J\u0006\u00104\u001a\u00020\u0006J\u000e\u00105\u001a\u00020+2\u0006\u0010-\u001a\u00020\fJ\u0006\u00106\u001a\u00020\u0006J\u0006\u00107\u001a\u00020+J\u0006\u00108\u001a\u00020+J\u0006\u00109\u001a\u00020+J\u0006\u0010:\u001a\u00020+J\u0006\u0010;\u001a\u00020+J\u000e\u0010<\u001a\u00020+2\u0006\u0010-\u001a\u00020\fJ\u0006\u0010=\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\b\"\u0004\b\u000f\u0010\nR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\b\"\u0004\b\u0014\u0010\nR\u001a\u0010\u0015\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001c\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\b\"\u0004\b\u001e\u0010\nR\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010!\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\b\"\u0004\b#\u0010\nR\u001a\u0010$\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\b\"\u0004\b&\u0010\nR\u0014\u0010'\u001a\b\u0018\u00010(R\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006>"}, d2 = {"Lcom/dino/prueba/DskGuard;", "", "()V", "CHAT_IDLE_MS", "", "aiLeft", "", "getAiLeft", "()Z", "setAiLeft", "(Z)V", "app", "Landroid/content/Context;", "awaitingReturn", "getAwaitingReturn", "setAwaitingReturn", "back", "Ljava/lang/Runnable;", "inCall", "getInCall", "setInCall", "lastChatAt", "getLastChatAt", "()J", "setLastChatAt", "(J)V", "main", "Landroid/os/Handler;", "on", "getOn", "setOn", "reopen", "Landroid/app/PendingIntent;", "userLeave", "getUserLeave", "setUserLeave", "visible", "getVisible", "setVisible", "wakeLock", "Landroid/os/PowerManager$WakeLock;", "Landroid/os/PowerManager;", "allowUserLeave", "", "arm", "context", "backgroundStartMode", "", "bringBack", "force", "cancelReturn", "chatIdle", "consumeReturnNotice", "holdScreen", "idle", "markActive", "markAiLeft", "markChat", "noteLeft", "releaseScreen", "scheduleReturn", "shouldReturn", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DskGuard {
    public static final long CHAT_IDLE_MS = 30000;
    private static volatile boolean aiLeft;
    private static Context app;
    private static volatile boolean awaitingReturn;
    private static volatile boolean inCall;
    private static volatile long lastChatAt;
    private static volatile boolean on;
    private static PendingIntent reopen;
    private static volatile boolean userLeave;
    private static volatile boolean visible;
    private static PowerManager.WakeLock wakeLock;
    public static final DskGuard INSTANCE = new DskGuard();
    private static final Handler main = new Handler(Looper.getMainLooper());
    private static final Runnable back = new Runnable() { // from class: com.dino.prueba.DskGuard$$ExternalSyntheticLambda0
        @Override // java.lang.Runnable
        public final void run() {
            DskGuard.back$lambda$0();
        }
    };
    public static final int $stable = 8;

    private DskGuard() {
    }

    public final boolean getOn() {
        return on;
    }

    public final void setOn(boolean z) {
        on = z;
    }

    public final boolean getVisible() {
        return visible;
    }

    public final void setVisible(boolean z) {
        visible = z;
    }

    public final boolean getInCall() {
        return inCall;
    }

    public final void setInCall(boolean z) {
        inCall = z;
    }

    public final boolean getAiLeft() {
        return aiLeft;
    }

    public final void setAiLeft(boolean z) {
        aiLeft = z;
    }

    public final boolean getUserLeave() {
        return userLeave;
    }

    public final void setUserLeave(boolean z) {
        userLeave = z;
    }

    public final long getLastChatAt() {
        return lastChatAt;
    }

    public final void setLastChatAt(long j) {
        lastChatAt = j;
    }

    public final boolean getAwaitingReturn() {
        return awaitingReturn;
    }

    public final void setAwaitingReturn(boolean z) {
        awaitingReturn = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void back$lambda$0() {
        Context context = app;
        if (context == null) {
            return;
        }
        bringBack$default(INSTANCE, context, false, 2, null);
    }

    public final void scheduleReturn(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        app = context.getApplicationContext();
        main.removeCallbacks(back);
        main.postDelayed(back, 280L);
    }

    public final void cancelReturn() {
        main.removeCallbacks(back);
    }

    private final int backgroundStartMode() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            DskGuard dskGuard = this;
            obj = Result.constructor-impl(Integer.valueOf(ActivityOptions.class.getField("MODE_BACKGROUND_ACTIVITY_START_ALLOW_ALWAYS").getInt(null)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Integer always = (Integer) (Result.isFailure-impl(obj) ? null : obj);
        if (always != null) {
            return always.intValue();
        }
        return 1;
    }

    public final void arm(Context context) {
        PendingIntent activity;
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent(context, (Class<?>) MainActivity.class).addFlags(872546304);
        Intrinsics.checkNotNullExpressionValue(intent, "addFlags(...)");
        if (Build.VERSION.SDK_INT >= 34) {
            ActivityOptions options = ActivityOptions.makeBasic();
            options.setPendingIntentCreatorBackgroundActivityStartMode(backgroundStartMode());
            activity = PendingIntent.getActivity(context, 71, intent, 201326592, options.toBundle());
        } else {
            activity = PendingIntent.getActivity(context, 71, intent, 201326592);
        }
        reopen = activity;
    }

    public final void markChat() {
        lastChatAt = System.currentTimeMillis();
    }

    public final void markActive() {
        markChat();
    }

    public final void markAiLeft() {
        if (on) {
            aiLeft = true;
            userLeave = false;
        }
    }

    public final void allowUserLeave() {
        if (on && !aiLeft) {
            userLeave = true;
        }
    }

    public final boolean chatIdle() {
        return lastChatAt > 0 && System.currentTimeMillis() - lastChatAt >= CHAT_IDLE_MS;
    }

    public final boolean idle() {
        return chatIdle();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0012  */
    public final void holdScreen(Context context) {
        boolean z;
        PowerManager power;
        Intrinsics.checkNotNullParameter(context, "context");
        PowerManager.WakeLock wakeLock2 = wakeLock;
        if (wakeLock2 != null) {
            z = wakeLock2.isHeld();
        }
        if (z || (power = (PowerManager) context.getApplicationContext().getSystemService(PowerManager.class)) == null) {
            return;
        }
        PowerManager.WakeLock lock = power.newWakeLock(805306378, "dino:dsk");
        lock.setReferenceCounted(false);
        try {
            Result.Companion companion = Result.Companion;
            DskGuard dskGuard = this;
            lock.acquire();
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        wakeLock = lock;
    }

    public final void releaseScreen() {
        PowerManager.WakeLock wakeLock2;
        try {
            Result.Companion companion = Result.Companion;
            DskGuard dskGuard = this;
            PowerManager.WakeLock wakeLock3 = wakeLock;
            boolean z = false;
            if (wakeLock3 != null && wakeLock3.isHeld()) {
                z = true;
            }
            if (z && (wakeLock2 = wakeLock) != null) {
                wakeLock2.release();
            }
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        wakeLock = null;
    }

    public final boolean shouldReturn() {
        return (!on || visible || inCall || aiLeft || userLeave) ? false : true;
    }

    public final void noteLeft() {
        if (shouldReturn()) {
            awaitingReturn = true;
        }
    }

    public final boolean consumeReturnNotice() {
        if (!awaitingReturn) {
            return false;
        }
        awaitingReturn = false;
        return true;
    }

    public static /* synthetic */ void bringBack$default(DskGuard dskGuard, Context context, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        dskGuard.bringBack(context, z);
    }

    public final void bringBack(Context context, boolean force) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        if (visible || inCall) {
            return;
        }
        if (force || shouldReturn()) {
            if (!force || on) {
                PendingIntent pending = reopen;
                if (pending != null) {
                    try {
                        Result.Companion companion = Result.Companion;
                        DskGuard $this$bringBack_u24lambda_u244 = this;
                        if (Build.VERSION.SDK_INT >= 34) {
                            ActivityOptions options = ActivityOptions.makeBasic();
                            options.setPendingIntentBackgroundActivityStartMode($this$bringBack_u24lambda_u244.backgroundStartMode());
                            pending.send(options.toBundle());
                        } else {
                            pending.send();
                        }
                        obj = Result.constructor-impl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.constructor-impl(ResultKt.createFailure(th));
                    }
                    boolean sent = Result.isSuccess-impl(obj);
                    if (sent) {
                        return;
                    }
                }
                Intent intent = new Intent(context, (Class<?>) MainActivity.class).addFlags(872546304);
                Intrinsics.checkNotNullExpressionValue(intent, "addFlags(...)");
                DinoAccessibilityService service = DinoAccessibilityService.INSTANCE.getInstance();
                try {
                    if (service != null) {
                        service.startActivity(intent);
                    } else {
                        context.startActivity(intent);
                    }
                } catch (Exception e) {
                }
            }
        }
    }
}
