package com.dino.prueba;

import android.content.Context;
import android.os.SystemClock;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: AtlasGate.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\n\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/dino/prueba/AtlasGate;", "", "()V", "cachedAt", "", "cachedOk", "", "abierto", "context", "Landroid/content/Context;", "bajarSiCerrado", "store", "Lcom/dino/prueba/UserStore;", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AtlasGate {
    private static long cachedAt;
    private static boolean cachedOk;
    public static final AtlasGate INSTANCE = new AtlasGate();
    public static final int $stable = 8;

    private AtlasGate() {
    }

    public final boolean abierto(Context context) throws JSONException {
        JSONObject reloj;
        Intrinsics.checkNotNullParameter(context, "context");
        long ahora = SystemClock.elapsedRealtime();
        if (ahora - cachedAt < 15000) {
            return cachedOk;
        }
        Shop.Acceso acceso = Shop.INSTANCE.revisar(context, "atlas");
        String estado = acceso.getEstado();
        boolean z = true;
        if (!Intrinsics.areEqual(estado, "comprado") && (!Intrinsics.areEqual(estado, "prueba") || (reloj = StoreClient.INSTANCE.reloj(context, "atlas")) == null || !reloj.optBoolean("ok") || reloj.optBoolean("vencido"))) {
            z = false;
        }
        boolean ok = z;
        cachedOk = ok;
        cachedAt = ahora;
        return ok;
    }

    public final boolean bajarSiCerrado(Context context, UserStore store) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(store, "store");
        if (!Intrinsics.areEqual(store.mascot(), "atlas") || abierto(context)) {
            return false;
        }
        store.saveMascot("dino");
        return true;
    }
}
