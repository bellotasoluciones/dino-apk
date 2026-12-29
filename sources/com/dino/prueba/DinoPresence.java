package com.dino.prueba;

import android.content.Context;
import android.content.Intent;
import androidx.core.content.ContextCompat;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DinoPresence.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J4\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/dino/prueba/DinoPresence;", "", "()V", "ACTION_HANG_UP", "", "iconOf", "", "kind", "Lcom/dino/prueba/MascotKind;", "start", "", "context", "Landroid/content/Context;", "mascot", "detail", "hangUp", "listen", "", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DinoPresence {
    public static final int $stable = 0;
    public static final String ACTION_HANG_UP = "com.dino.prueba.COLGAR";
    public static final DinoPresence INSTANCE = new DinoPresence();

    /* JADX INFO: compiled from: DinoPresence.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MascotKind.values().length];
            try {
                iArr[MascotKind.Dino.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[MascotKind.Luna.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[MascotKind.Panter.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[MascotKind.Atlas.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[MascotKind.Sara.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private DinoPresence() {
    }

    public static /* synthetic */ void start$default(DinoPresence dinoPresence, Context context, MascotKind mascotKind, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            str2 = null;
        }
        String str3 = str2;
        if ((i & 16) != 0) {
            z = false;
        }
        dinoPresence.start(context, mascotKind, str, str3, z);
    }

    public final void start(Context context, MascotKind mascot, String detail, String hangUp, boolean listen) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mascot, "mascot");
        Intrinsics.checkNotNullParameter(detail, "detail");
        Intent intent = new Intent(context, (Class<?>) PresenceService.class).putExtra("name", mascot.getLabel()).putExtra("detail", detail).putExtra("icon", iconOf(mascot)).putExtra("hangUp", hangUp).putExtra("listen", listen);
        Intrinsics.checkNotNullExpressionValue(intent, "putExtra(...)");
        ContextCompat.startForegroundService(context, intent);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final int iconOf(MascotKind kind) throws NoWhenBranchMatchedException {
        switch (WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]) {
            case 1:
                return R.drawable.ic_dino;
            case 2:
                return R.drawable.ic_luna;
            case 3:
                return R.drawable.ic_panter;
            case 4:
                return R.drawable.ic_atlas;
            case 5:
                return R.drawable.ic_sara;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
