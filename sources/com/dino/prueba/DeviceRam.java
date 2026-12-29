package com.dino.prueba;

import android.app.ActivityManager;
import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceRam.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/dino/prueba/DeviceRam;", "", "()V", "MIN_BYTES", "", "low", "", "context", "Landroid/content/Context;", "totalBytes", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DeviceRam {
    public static final int $stable = 0;
    public static final DeviceRam INSTANCE = new DeviceRam();
    private static final long MIN_BYTES = 4294967296L;

    private DeviceRam() {
    }

    public final long totalBytes(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("activity");
        ActivityManager manager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (manager == null) {
            return MIN_BYTES;
        }
        ActivityManager.MemoryInfo info = new ActivityManager.MemoryInfo();
        manager.getMemoryInfo(info);
        return info.totalMem;
    }

    public final boolean low(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return totalBytes(context) < MIN_BYTES;
    }
}
