package com.dino.prueba;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.PowerManager;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BootReceiver.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\f"}, d2 = {"Lcom/dino/prueba/BatteryGate;", "", "()V", "askIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "detailIntent", "free", "", "open", "", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class BatteryGate {
    public static final int $stable = 0;
    public static final BatteryGate INSTANCE = new BatteryGate();

    private BatteryGate() {
    }

    public final boolean free(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        PowerManager power = (PowerManager) context.getSystemService(PowerManager.class);
        if (power == null) {
            return false;
        }
        return power.isIgnoringBatteryOptimizations(context.getPackageName());
    }

    public final Intent askIntent(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent $this$askIntent_u24lambda_u240 = new Intent("android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS");
        $this$askIntent_u24lambda_u240.setData(Uri.parse("package:" + context.getPackageName()));
        return $this$askIntent_u24lambda_u240;
    }

    public final Intent detailIntent(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String pkg = context.getPackageName();
        Intent $this$detailIntent_u24lambda_u241 = new Intent("android.settings.VIEW_ADVANCED_POWER_USAGE_DETAIL");
        $this$detailIntent_u24lambda_u241.putExtra("android.provider.extra.APP_PACKAGE", pkg);
        $this$detailIntent_u24lambda_u241.setData(Uri.fromParts("package", pkg, null));
        return $this$detailIntent_u24lambda_u241;
    }

    public final void open(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent info = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        info.setData(Uri.parse("package:" + context.getPackageName()));
        for (Intent intent : CollectionsKt.listOf(new Intent[]{askIntent(context), detailIntent(context), info})) {
            try {
                DskGuard.INSTANCE.allowUserLeave();
                context.startActivity(intent);
                return;
            } catch (Exception e) {
            }
        }
    }
}
