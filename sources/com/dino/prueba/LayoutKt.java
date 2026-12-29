package com.dino.prueba;

import android.content.res.Configuration;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;

/* JADX INFO: compiled from: Layout.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\r\u0010\u0000\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0002\u001a\r\u0010\u0003\u001a\u00020\u0004H\u0007¢\u0006\u0002\u0010\u0005\u001a\r\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0002\u0010\u0005¨\u0006\u0007"}, d2 = {"isLandscape", "", "(Landroidx/compose/runtime/Composer;I)Z", "screenHeightDp", "Landroidx/compose/ui/unit/Dp;", "(Landroidx/compose/runtime/Composer;I)F", "screenWidthDp", "app_debug"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class LayoutKt {
    public static final boolean isLandscape(Composer $composer, int $changed) {
        $composer.startReplaceGroup(1142673227);
        ComposerKt.sourceInformation($composer, "C(isLandscape)9@269L7:Layout.kt#c0lho");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1142673227, $changed, -1, "com.dino.prueba.isLandscape (Layout.kt:8)");
        }
        CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalConfiguration();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(this_$iv);
        ComposerKt.sourceInformationMarkerEnd($composer);
        Configuration size = (Configuration) objConsume;
        boolean z = size.screenWidthDp > size.screenHeightDp;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return z;
    }

    public static final float screenHeightDp(Composer $composer, int $changed) {
        $composer.startReplaceGroup(1817327573);
        ComposerKt.sourceInformation($composer, "C(screenHeightDp)*14@390L7:Layout.kt#c0lho");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1817327573, $changed, -1, "com.dino.prueba.screenHeightDp (Layout.kt:14)");
        }
        CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalConfiguration();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(this_$iv);
        ComposerKt.sourceInformationMarkerEnd($composer);
        int $this$dp$iv = ((Configuration) objConsume).screenHeightDp;
        float f = Dp.constructor-impl($this$dp$iv);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return f;
    }

    public static final float screenWidthDp(Composer $composer, int $changed) {
        $composer.startReplaceGroup(342541578);
        ComposerKt.sourceInformation($composer, "C(screenWidthDp)*17@474L7:Layout.kt#c0lho");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(342541578, $changed, -1, "com.dino.prueba.screenWidthDp (Layout.kt:17)");
        }
        CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalConfiguration();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(this_$iv);
        ComposerKt.sourceInformationMarkerEnd($composer);
        int $this$dp$iv = ((Configuration) objConsume).screenWidthDp;
        float f = Dp.constructor-impl($this$dp$iv);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return f;
    }
}
