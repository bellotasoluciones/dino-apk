package com.dino.prueba;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LauncherIcon.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006J\u0010\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0002J(\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0013H\u0002R \u0010\u0003\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/dino/prueba/LauncherIcon;", "", "()V", "aliases", "", "Lkotlin/Pair;", "", "apply", "", "context", "Landroid/content/Context;", "mascot", "labelOf", "set", "manager", "Landroid/content/pm/PackageManager;", "packageName", "className", "enabled", "", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class LauncherIcon {
    public static final LauncherIcon INSTANCE = new LauncherIcon();
    private static final List<Pair<String, String>> aliases = CollectionsKt.listOf(new Pair[]{TuplesKt.to("dino", "com.dino.prueba.LauncherDino"), TuplesKt.to("luna", "com.dino.prueba.LauncherLuna"), TuplesKt.to("panter", "com.dino.prueba.LauncherPanter"), TuplesKt.to("atlas", "com.dino.prueba.LauncherAtlas"), TuplesKt.to("sara", "com.dino.prueba.LauncherSara")});
    public static final int $stable = 8;

    private LauncherIcon() {
    }

    public final void apply(Context context, String mascot) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mascot, "mascot");
        Iterable $this$map$iv = aliases;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Pair it = (Pair) item$iv$iv;
            destination$iv$iv.add((String) it.getFirst());
        }
        String want = ((List) destination$iv$iv).contains(mascot) ? mascot : "dino";
        PackageManager manager = context.getPackageManager();
        Iterable $this$first$iv = aliases;
        for (Object element$iv : $this$first$iv) {
            Pair it2 = (Pair) element$iv;
            if (Intrinsics.areEqual(it2.getFirst(), want)) {
                Pair next = (Pair) element$iv;
                Intrinsics.checkNotNull(manager);
                String packageName = context.getPackageName();
                Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                set(manager, packageName, (String) next.getSecond(), true);
                for (Pair<String, String> pair : aliases) {
                    String id = (String) pair.component1();
                    String name = (String) pair.component2();
                    if (!Intrinsics.areEqual(id, want)) {
                        String packageName2 = context.getPackageName();
                        Intrinsics.checkNotNullExpressionValue(packageName2, "getPackageName(...)");
                        set(manager, packageName2, name, false);
                    }
                }
                Activity activity = context instanceof Activity ? (Activity) context : null;
                if (activity == null) {
                    return;
                }
                String label = labelOf(want);
                if (Build.VERSION.SDK_INT >= 28) {
                    activity.setTaskDescription(new ActivityManager.TaskDescription.Builder().setLabel(label).build());
                    return;
                } else {
                    activity.setTaskDescription(new ActivityManager.TaskDescription(label));
                    return;
                }
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x0037 A[ORIG_RETURN, RETURN] */
    private final String labelOf(String mascot) {
        switch (mascot) {
            case "panter":
                return "Panter";
            case "luna":
                return "Luna";
            case "sara":
                return "Sara IA";
            case "atlas":
                return "Atlas";
            default:
                return "Dino";
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001f  */
    private final void set(PackageManager manager, String packageName, String className, boolean enabled) {
        int desired;
        boolean z;
        ComponentName component = new ComponentName(packageName, className);
        if (enabled) {
            desired = 1;
        } else {
            desired = 2;
        }
        int current = manager.getComponentEnabledSetting(component);
        if (current != 1) {
            z = false;
            if (current == 0 && kotlin.text.StringsKt.endsWith$default(className, "LauncherDino", false, 2, (Object) null)) {
                z = true;
            }
        } else {
            z = true;
        }
        boolean on = z;
        if (on == enabled) {
            return;
        }
        manager.setComponentEnabledSetting(component, desired, 1);
    }
}
