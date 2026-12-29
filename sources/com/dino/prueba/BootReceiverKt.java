package com.dino.prueba;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BootReceiver.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003¨\u0006\u0004"}, d2 = {"mascotKind", "Lcom/dino/prueba/MascotKind;", "id", "", "app_debug"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class BootReceiverKt {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final MascotKind mascotKind(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        switch (id.hashCode()) {
            case -995529116:
                if (id.equals("panter")) {
                    return MascotKind.Panter;
                }
                break;
            case 3333372:
                if (id.equals("luna")) {
                    return MascotKind.Luna;
                }
                break;
            case 3522813:
                if (id.equals("sara")) {
                    return MascotKind.Sara;
                }
                break;
            case 93144203:
                if (id.equals("atlas")) {
                    return MascotKind.Atlas;
                }
                break;
        }
        return MascotKind.Dino;
    }
}
