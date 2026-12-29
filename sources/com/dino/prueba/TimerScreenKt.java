package com.dino.prueba;

import android.content.Context;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.rounded.ArrowBackKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.DoubleState;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.IntState;
import androidx.compose.runtime.MutableDoubleState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotDoubleStateKt;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.PathEffect;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.PlatformImeOptions;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: TimerScreen.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0006\u001aI\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u000eH\u0003¢\u0006\u0002\u0010\u000f\u001aE\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0016H\u0003¢\u0006\u0002\u0010\u0017\u001aC\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\b2\b\b\u0002\u0010\u001a\u001a\u00020\u00022\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00040\u000eH\u0003¢\u0006\u0002\u0010\u001b\u001a+\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\b2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0016H\u0007¢\u0006\u0002\u0010\u001f\u001a;\u0010 \u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010!\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0016H\u0003¢\u0006\u0002\u0010\"\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#²\u0006\f\u0010$\u001a\u0004\u0018\u00010%X\u008a\u008e\u0002²\u0006\n\u0010&\u001a\u00020\bX\u008a\u008e\u0002²\u0006\n\u0010'\u001a\u00020\u0002X\u008a\u008e\u0002²\u0006\n\u0010(\u001a\u00020\u0002X\u008a\u008e\u0002²\u0006\n\u0010)\u001a\u00020\u0002X\u008a\u008e\u0002²\u0006\n\u0010*\u001a\u00020\bX\u008a\u008e\u0002²\u0006\n\u0010+\u001a\u00020\bX\u008a\u008e\u0002²\u0006\n\u0010,\u001a\u00020\bX\u008a\u008e\u0002²\u0006\n\u0010-\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010.\u001a\u00020/X\u008a\u008e\u0002"}, d2 = {"PRESETS", "", "", "TimeField", "", "colors", "Lcom/dino/prueba/Palette;", "label", "", "value", "max", "modifier", "Landroidx/compose/ui/Modifier;", "onChange", "Lkotlin/Function1;", "(Lcom/dino/prueba/Palette;Ljava/lang/String;IILandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "TimerBtn", "primary", "", "enabled", "danger", "onClick", "Lkotlin/Function0;", "(Lcom/dino/prueba/Palette;Ljava/lang/String;ZZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "TimerField", "hint", "minLines", "(Lcom/dino/prueba/Palette;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "TimerScreen", "lang", "onBack", "(Lcom/dino/prueba/Palette;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "TimerSeg", "on", "(Lcom/dino/prueba/Palette;Ljava/lang/String;ZLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_debug", "item", "Lorg/json/JSONObject;", "kind", "hours", "minutes", "seconds", "title", "note", "error", "busy", "tick", ""}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class TimerScreenKt {
    private static final List<Integer> PRESETS = CollectionsKt.listOf(new Integer[]{1, 5, 10, 15, 25, 30, 45, 60});

    /* JADX WARN: Code duplicated, block: B:120:0x0700  */
    /* JADX WARN: Code duplicated, block: B:123:0x070c  */
    /* JADX WARN: Code duplicated, block: B:124:0x0712  */
    /* JADX WARN: Code duplicated, block: B:135:0x087c  */
    /* JADX WARN: Code duplicated, block: B:137:0x08a2  */
    /* JADX WARN: Code duplicated, block: B:138:0x08af  */
    /* JADX WARN: Code duplicated, block: B:141:0x08b4  */
    /* JADX WARN: Code duplicated, block: B:142:0x08bf  */
    /* JADX WARN: Code duplicated, block: B:149:0x08d6  */
    /* JADX WARN: Code duplicated, block: B:151:0x08d9  */
    /* JADX WARN: Code duplicated, block: B:152:0x08de  */
    /* JADX WARN: Code duplicated, block: B:155:0x09d5  */
    /* JADX WARN: Code duplicated, block: B:158:0x09e1  */
    /* JADX WARN: Code duplicated, block: B:159:0x09e7  */
    /* JADX WARN: Code duplicated, block: B:170:0x0a88  */
    /* JADX WARN: Code duplicated, block: B:171:0x0a94  */
    /* JADX WARN: Code duplicated, block: B:174:0x0ab3  */
    /* JADX WARN: Code duplicated, block: B:175:0x0ab5  */
    /* JADX WARN: Code duplicated, block: B:186:0x0b65  */
    /* JADX WARN: Code duplicated, block: B:189:0x0b71  */
    /* JADX WARN: Code duplicated, block: B:190:0x0b77  */
    /* JADX WARN: Code duplicated, block: B:201:0x0c12  */
    /* JADX WARN: Code duplicated, block: B:203:0x0c19 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:204:0x0c1b  */
    /* JADX WARN: Code duplicated, block: B:205:0x0c20  */
    /* JADX WARN: Code duplicated, block: B:208:0x0ce2  */
    /* JADX WARN: Code duplicated, block: B:209:0x0d39  */
    /* JADX WARN: Code duplicated, block: B:212:0x0d8c  */
    /* JADX WARN: Code duplicated, block: B:213:0x0df9  */
    /* JADX WARN: Code duplicated, block: B:216:0x0e15  */
    /* JADX WARN: Code duplicated, block: B:217:0x0e1a  */
    /* JADX WARN: Code duplicated, block: B:220:0x0f1c  */
    /* JADX WARN: Code duplicated, block: B:222:0x0f7a  */
    /* JADX WARN: Code duplicated, block: B:224:0x1065  */
    /* JADX WARN: Code duplicated, block: B:227:0x1071  */
    /* JADX WARN: Code duplicated, block: B:228:0x1077  */
    /* JADX WARN: Code duplicated, block: B:231:0x10aa  */
    /* JADX WARN: Code duplicated, block: B:234:0x10bd  */
    /* JADX WARN: Code duplicated, block: B:235:0x10c0  */
    /* JADX WARN: Code duplicated, block: B:239:0x1149  */
    /* JADX WARN: Code duplicated, block: B:240:0x115f  */
    /* JADX WARN: Code duplicated, block: B:243:0x11db  */
    /* JADX WARN: Code duplicated, block: B:244:0x11eb  */
    /* JADX WARN: Code duplicated, block: B:247:0x122d  */
    /* JADX WARN: Code duplicated, block: B:249:0x12bb  */
    /* JADX WARN: Code duplicated, block: B:252:0x12c7  */
    /* JADX WARN: Code duplicated, block: B:253:0x12cb  */
    /* JADX WARN: Code duplicated, block: B:256:0x12fa  */
    /* JADX WARN: Code duplicated, block: B:259:0x130d  */
    /* JADX WARN: Code duplicated, block: B:260:0x1310  */
    /* JADX WARN: Code duplicated, block: B:264:0x1394  */
    /* JADX WARN: Code duplicated, block: B:265:0x13aa  */
    /* JADX WARN: Code duplicated, block: B:268:0x1423  */
    /* JADX WARN: Code duplicated, block: B:269:0x1437  */
    /* JADX WARN: Code duplicated, block: B:272:0x148f  */
    /* JADX WARN: Code duplicated, block: B:273:0x14a3  */
    /* JADX WARN: Code duplicated, block: B:276:0x156a  */
    /* JADX WARN: Code duplicated, block: B:279:0x1576  */
    /* JADX WARN: Code duplicated, block: B:280:0x157c  */
    /* JADX WARN: Code duplicated, block: B:283:0x15ad  */
    /* JADX WARN: Code duplicated, block: B:287:0x15c3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:292:0x162f  */
    /* JADX WARN: Code duplicated, block: B:294:0x164b  */
    /* JADX WARN: Code duplicated, block: B:299:0x165b  */
    /* JADX WARN: Code duplicated, block: B:302:0x1673  */
    /* JADX WARN: Code duplicated, block: B:303:0x1678  */
    /* JADX WARN: Code duplicated, block: B:306:0x16bb  */
    /* JADX WARN: Code duplicated, block: B:307:0x16c0  */
    /* JADX WARN: Code duplicated, block: B:310:0x16ec  */
    /* JADX WARN: Code duplicated, block: B:314:0x16fe A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:318:0x17ae  */
    /* JADX WARN: Code duplicated, block: B:321:0x184f  */
    /* JADX WARN: Code duplicated, block: B:322:0x1861  */
    /* JADX WARN: Code duplicated, block: B:325:0x1897  */
    /* JADX WARN: Code duplicated, block: B:327:0x192a  */
    /* JADX WARN: Code duplicated, block: B:328:0x193a  */
    /* JADX WARN: Code duplicated, block: B:330:0x1952  */
    /* JADX WARN: Code duplicated, block: B:333:0x19c2  */
    /* JADX WARN: Code duplicated, block: B:337:0x1a56  */
    public static final void TimerScreen(final Palette colors, final String lang, final Function0<Unit> function0, Composer $composer, final int $changed) throws JSONException {
        Object value$iv$iv;
        Object value$iv;
        Object value$iv2;
        Object value$iv3;
        Object value$iv4;
        Object value$iv5;
        Object value$iv6;
        Object value$iv7;
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Function0 factory$iv$iv$iv3;
        MeasurePolicy measurePolicy$iv;
        int compositeKeyHash$iv$iv;
        Function0 factory$iv$iv$iv4;
        Function0 factory$iv$iv$iv5;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        int compositeKeyHash$iv$iv2;
        Function0 factory$iv$iv$iv6;
        Function0 factory$iv$iv$iv7;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        String str;
        Object value$iv8;
        final MutableState kind$delegate;
        String str2;
        Object it$iv;
        Object value$iv9;
        String str3;
        final MutableIntState seconds$delegate;
        MutableIntState minutes$delegate;
        final MutableIntState hours$delegate;
        Object it$iv2;
        final MutableState title$delegate;
        Object value$iv10;
        String str4;
        final MutableState note$delegate;
        Object it$iv3;
        Object value$iv11;
        int compositeKeyHash$iv$iv3;
        Function0 factory$iv$iv$iv8;
        Composer $this$Layout_u24lambda_u240$iv$iv3;
        String str5;
        Object value$iv12;
        String str6;
        Object it$iv4;
        final MutableIntState minutes$delegate2;
        Object value$iv13;
        MutableIntState minutes$delegate3;
        Object it$iv5;
        Object value$iv14;
        MeasurePolicy measurePolicy$iv2;
        int $i$f$Layout;
        int compositeKeyHash$iv$iv4;
        Modifier materialized$iv$iv;
        Function0 factory$iv$iv$iv9;
        Function0 factory$iv$iv$iv10;
        Composer $this$Layout_u24lambda_u240$iv$iv4;
        int i;
        Iterable $this$forEach$iv;
        int $i$f$forEach;
        final int value;
        int $i$f$forEach2;
        boolean on;
        long jM318getCream0d7_KjU;
        long jM323getPanel0d7_KjU;
        boolean invalid$iv;
        Object value$iv15;
        final MutableIntState minutes$delegate4;
        boolean countdown;
        final boolean paused;
        double duration;
        double shownElapsed;
        double dCoerceAtLeast;
        double secondsShown;
        float fCoerceIn;
        final boolean ending;
        String stopwatch;
        boolean land;
        int compositeKeyHash$iv$iv5;
        Function0 factory$iv$iv$iv11;
        Function0 factory$iv$iv$iv12;
        Composer $this$Layout_u24lambda_u240$iv$iv5;
        float f;
        boolean z;
        boolean invalid$iv2;
        Object value$iv16;
        int compositeKeyHash$iv$iv6;
        Function0 factory$iv$iv$iv13;
        Function0 factory$iv$iv$iv14;
        Composer $this$Layout_u24lambda_u240$iv$iv6;
        String elapsed;
        String strOptString;
        String strOptString2;
        int i2;
        String pause;
        int i3;
        Intrinsics.checkNotNullParameter(colors, "colors");
        Intrinsics.checkNotNullParameter(lang, "lang");
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Composer $composer2 = $composer.startRestartGroup(320351294);
        ComposerKt.sourceInformation($composer2, "C(TimerScreen)63@2794L7,64@2818L24,65@2859L46,66@2922L43,67@2983L33,68@3036L33,69@3089L33,70@3140L31,71@3188L31,72@3237L31,73@3285L34,74@3336L38,82@3518L163,88@3755L118,88@3686L187,117@4463L21,112@4313L8183:TimerScreen.kt#c0lho");
        int $dirty = $changed;
        if (($changed & 14) == 0) {
            $dirty |= $composer2.changed(colors) ? 4 : 2;
        }
        if (($changed & 112) == 0) {
            $dirty |= $composer2.changed(lang) ? 32 : 16;
        }
        if (($changed & 896) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 731) == 146 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            $composer2 = $composer2;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(320351294, $dirty2, -1, "com.dino.prueba.TimerScreen (TimerScreen.kt:61)");
            }
            final TimerTexts t = TimerTexts.INSTANCE.of(lang);
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            String str7 = "CC:CompositionLocal.kt#9igjgp";
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final Context context = (Context) objConsume;
            ComposerKt.sourceInformationMarkerStart($composer2, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer2, -954367824, "CC(remember):Effects.kt#9igjgp");
            Object it$iv$iv = $composer2.rememberedValue();
            if (it$iv$iv == Composer.Companion.getEmpty()) {
                value$iv$iv = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer2));
                $composer2.updateRememberedValue(value$iv$iv);
            } else {
                value$iv$iv = it$iv$iv;
            }
            CompositionScopedCoroutineScopeCanceller wrapper$iv = (CompositionScopedCoroutineScopeCanceller) value$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final CoroutineScope scope = wrapper$iv.getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.startReplaceGroup(1318461341);
            String str8 = "CC(remember):TimerScreen.kt#9igjgp";
            ComposerKt.sourceInformation($composer2, "CC(remember):TimerScreen.kt#9igjgp");
            Object it$iv6 = $composer2.rememberedValue();
            if (it$iv6 == Composer.Companion.getEmpty()) {
                value$iv = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv6;
            }
            final MutableState item$delegate = (MutableState) value$iv;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1318463354);
            ComposerKt.sourceInformation($composer2, "CC(remember):TimerScreen.kt#9igjgp");
            Object it$iv7 = $composer2.rememberedValue();
            if (it$iv7 == Composer.Companion.getEmpty()) {
                value$iv2 = SnapshotStateKt.mutableStateOf$default("temporizador", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv7;
            }
            MutableState kind$delegate2 = (MutableState) value$iv2;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1318465296);
            ComposerKt.sourceInformation($composer2, "CC(remember):TimerScreen.kt#9igjgp");
            Object it$iv8 = $composer2.rememberedValue();
            if (it$iv8 == Composer.Companion.getEmpty()) {
                value$iv3 = SnapshotIntStateKt.mutableIntStateOf(0);
                $composer2.updateRememberedValue(value$iv3);
            } else {
                value$iv3 = it$iv8;
            }
            MutableIntState hours$delegate2 = (MutableIntState) value$iv3;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1318466992);
            ComposerKt.sourceInformation($composer2, "CC(remember):TimerScreen.kt#9igjgp");
            Object it$iv9 = $composer2.rememberedValue();
            if (it$iv9 == Composer.Companion.getEmpty()) {
                value$iv4 = SnapshotIntStateKt.mutableIntStateOf(5);
                $composer2.updateRememberedValue(value$iv4);
            } else {
                value$iv4 = it$iv9;
            }
            MutableIntState minutes$delegate5 = (MutableIntState) value$iv4;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1318468688);
            ComposerKt.sourceInformation($composer2, "CC(remember):TimerScreen.kt#9igjgp");
            Object it$iv10 = $composer2.rememberedValue();
            if (it$iv10 == Composer.Companion.getEmpty()) {
                value$iv5 = SnapshotIntStateKt.mutableIntStateOf(0);
                $composer2.updateRememberedValue(value$iv5);
            } else {
                value$iv5 = it$iv10;
            }
            MutableIntState seconds$delegate2 = (MutableIntState) value$iv5;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1318470318);
            ComposerKt.sourceInformation($composer2, "CC(remember):TimerScreen.kt#9igjgp");
            Object value$iv17 = $composer2.rememberedValue();
            if (value$iv17 == Composer.Companion.getEmpty()) {
                value$iv17 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv17);
            }
            MutableState title$delegate2 = (MutableState) value$iv17;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1318471854);
            ComposerKt.sourceInformation($composer2, "CC(remember):TimerScreen.kt#9igjgp");
            Object value$iv18 = $composer2.rememberedValue();
            if (value$iv18 == Composer.Companion.getEmpty()) {
                value$iv18 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv18);
            }
            MutableState note$delegate2 = (MutableState) value$iv18;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1318473422);
            ComposerKt.sourceInformation($composer2, "CC(remember):TimerScreen.kt#9igjgp");
            Object value$iv19 = $composer2.rememberedValue();
            if (value$iv19 == Composer.Companion.getEmpty()) {
                value$iv19 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv19);
            }
            final MutableState error$delegate = (MutableState) value$iv19;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1318474961);
            ComposerKt.sourceInformation($composer2, "CC(remember):TimerScreen.kt#9igjgp");
            Object it$iv11 = $composer2.rememberedValue();
            if (it$iv11 == Composer.Companion.getEmpty()) {
                value$iv6 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv6);
            } else {
                value$iv6 = it$iv11;
            }
            final MutableState busy$delegate = (MutableState) value$iv6;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1318476597);
            ComposerKt.sourceInformation($composer2, "CC(remember):TimerScreen.kt#9igjgp");
            Object it$iv12 = $composer2.rememberedValue();
            if (it$iv12 == Composer.Companion.getEmpty()) {
                value$iv7 = SnapshotDoubleStateKt.mutableDoubleStateOf(0.0d);
                $composer2.updateRememberedValue(value$iv7);
            } else {
                value$iv7 = it$iv12;
            }
            MutableDoubleState tick$delegate = (MutableDoubleState) value$iv7;
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(Unit.INSTANCE, new C02051(context, item$delegate, null), $composer2, 70);
            JSONObject jSONObjectTimerScreen$lambda$1 = TimerScreen$lambda$1(item$delegate);
            Boolean boolValueOf = jSONObjectTimerScreen$lambda$1 != null ? Boolean.valueOf(jSONObjectTimerScreen$lambda$1.optBoolean("pausado")) : null;
            JSONObject jSONObjectTimerScreen$lambda$2 = TimerScreen$lambda$1(item$delegate);
            String strOptString3 = jSONObjectTimerScreen$lambda$2 != null ? jSONObjectTimerScreen$lambda$2.optString("tipo") : null;
            $composer2.startReplaceGroup(1318490085);
            ComposerKt.sourceInformation($composer2, "CC(remember):TimerScreen.kt#9igjgp");
            TimerScreenKt$TimerScreen$2$1 value$iv20 = $composer2.rememberedValue();
            if (value$iv20 == Composer.Companion.getEmpty()) {
                value$iv20 = new TimerScreenKt$TimerScreen$2$1(tick$delegate, null);
                $composer2.updateRememberedValue(value$iv20);
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(boolValueOf, strOptString3, (Function2) value$iv20, $composer2, 512);
            JSONObject live = TimerScreen$lambda$1(item$delegate);
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4$default(ScrollKt.verticalScroll$default(WindowInsetsPadding_androidKt.navigationBarsPadding(WindowInsetsPadding_androidKt.statusBarsPadding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null))), ScrollKt.rememberScrollState(0, $composer2, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null), Dp.constructor-impl(18), 0.0f, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv7 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv15 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv15;
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv15;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv7 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv7.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv7.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv7))) {
                $this$Layout_u24lambda_u240$iv$iv7.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv7));
                $this$Layout_u24lambda_u240$iv$iv7.apply(Integer.valueOf(compositeKeyHash$iv$iv7), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            int i4 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i5 = ((0 >> 6) & 112) | 6;
            $composer2.startReplaceGroup(-1175462293);
            ComposerKt.sourceInformation($composer2, "C120@4544L733,139@5286L22,213@9329L7,213@9271L129,214@9409L314,247@11281L30,248@11384L7,248@11320L90,249@11419L29,250@11494L24,250@11457L61,257@11837L30,258@11876L395,271@12460L30:TimerScreen.kt#c0lho");
            Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(8), 1, (Object) null);
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv2 = (390 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv8 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
            Function0 factory$iv$iv$iv16 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv2 = factory$iv$iv$iv16;
                $composer2.createNode(factory$iv$iv$iv2);
            } else {
                factory$iv$iv$iv2 = factory$iv$iv$iv16;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv8 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv8.getInserting()) {
                factory$iv$iv$iv3 = factory$iv$iv$iv2;
                measurePolicy$iv = measurePolicy$iv4;
            } else {
                factory$iv$iv$iv3 = factory$iv$iv$iv2;
                measurePolicy$iv = measurePolicy$iv4;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv8.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv8))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                int i6 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScope rowScope = RowScopeInstance.INSTANCE;
                int i7 = ((390 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 1650912634, "C124@4695L282,133@5101L7,130@4990L277:TimerScreen.kt#c0lho");
                Modifier modifier$iv3 = ClickableKt.clickable-XHw0xAI$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(42)), RoundedCornerShapeKt.getCircleShape()), colors.m323getPanel0d7_KjU(), (Shape) null, 2, (Object) null), false, (String) null, (Role) null, function0, 7, (Object) null);
                Alignment contentAlignment$iv = Alignment.Companion.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv3 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
                factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    factory$iv$iv$iv5 = factory$iv$iv$iv4;
                    $composer2.createNode(factory$iv$iv$iv5);
                } else {
                    factory$iv$iv$iv5 = factory$iv$iv$iv4;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv3);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                int i8 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                int i9 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 2142743826, "C128@4894L69:TimerScreen.kt#c0lho");
                IconKt.Icon-ww6aTOc(ArrowBackKt.getArrowBack(Icons.AutoMirrored.Rounded.INSTANCE), (String) null, (Modifier) null, colors.m318getCream0d7_KjU(), $composer2, 48, 4);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                String title = t.getTitle();
                long jM318getCream0d7_KjU2 = colors.m318getCream0d7_KjU();
                CompositionLocal this_$iv2 = DinoAppKt.getLocalDisplay();
                ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume2 = $composer2.consume(this_$iv2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                TextKt.Text--4IGK_g(title, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(10), 0.0f, 0.0f, 0.0f, 14, (Object) null), jM318getCream0d7_KjU2, TextUnitKt.getSp(24), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume2, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 199728, 0, 130960);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                DeviceIdBannerKt.DeviceIdBanner(colors, $composer2, $dirty2 & 14);
                $composer2.startReplaceGroup(-1561918027);
                ComposerKt.sourceInformation($composer2, "152@6069L7,149@5925L273,156@6222L13,157@6248L2098,202@8586L30,203@8629L174,206@8816L30,207@8859L90,208@9023L7,208@8962L145,209@9199L7,209@9144L81");
                if (live != null) {
                    countdown = Intrinsics.areEqual(live.optString("tipo"), "temporizador");
                    paused = live.optBoolean("pausado");
                    duration = RangesKt.coerceAtLeast(live.optDouble("duracion"), 1.0d);
                    shownElapsed = live.optDouble("transcurrido");
                    if (countdown) {
                        dCoerceAtLeast = RangesKt.coerceAtLeast(live.optDouble("restante"), 0.0d);
                    } else {
                        dCoerceAtLeast = shownElapsed;
                    }
                    secondsShown = dCoerceAtLeast;
                    if (countdown) {
                        fCoerceIn = RangesKt.coerceIn((float) (secondsShown / duration), 0.0f, 1.0f);
                    } else {
                        fCoerceIn = (float) ((shownElapsed % 60.0d) / 60.0d);
                    }
                    final float progress = fCoerceIn;
                    if (countdown || paused || secondsShown > 10.0d) {
                        ending = false;
                    } else {
                        ending = true;
                    }
                    if (countdown) {
                        stopwatch = t.getCountdown();
                    } else {
                        stopwatch = t.getStopwatch();
                    }
                    long jM321getMuted0d7_KjU = colors.m321getMuted0d7_KjU();
                    CompositionLocal this_$iv3 = DinoAppKt.getLocalBody();
                    ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume3 = $composer2.consume(this_$iv3);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    TextKt.Text--4IGK_g(stopwatch, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(8), 0.0f, Dp.constructor-impl(12), 5, (Object) null), jM321getMuted0d7_KjU, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume3, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3120, 0, 130992);
                    land = LayoutKt.isLandscape($composer2, 0);
                    Modifier modifier$iv4 = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(8), 1, (Object) null);
                    Alignment contentAlignment$iv2 = Alignment.Companion.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv6 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                    int $changed$iv$iv4 = (54 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv5 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                    CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
                    factory$iv$iv$iv11 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        factory$iv$iv$iv12 = factory$iv$iv$iv11;
                        $composer2.createNode(factory$iv$iv$iv12);
                    } else {
                        factory$iv$iv$iv12 = factory$iv$iv$iv11;
                        $composer2.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                        $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                        $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), block$iv$iv$iv4);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
                    int i10 = ($changed$iv$iv$iv4 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                    int i11 = ((54 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1652604831, "C158@6409L1014,158@6357L1066,180@7440L892:TimerScreen.kt#c0lho");
                    Modifier modifier = Modifier.Companion;
                    if (land) {
                        f = Dp.constructor-impl(150);
                    } else {
                        f = Dp.constructor-impl(220);
                    }
                    Modifier modifier2 = SizeKt.size-3ABfNKs(modifier, f);
                    $composer2.startReplaceGroup(-1193615453);
                    ComposerKt.sourceInformation($composer2, "CC(remember):TimerScreen.kt#9igjgp");
                    if (($dirty2 & 14) == 4) {
                        z = true;
                    } else {
                        z = false;
                    }
                    invalid$iv2 = z | $composer2.changed(ending) | $composer2.changed(progress);
                    Object it$iv13 = $composer2.rememberedValue();
                    if (!invalid$iv2 || it$iv13 == Composer.Companion.getEmpty()) {
                        value$iv16 = (Function1) new Function1<DrawScope, Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$2$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                invoke((DrawScope) p1);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(DrawScope $this$Canvas) {
                                Intrinsics.checkNotNullParameter($this$Canvas, "$this$Canvas");
                                float stroke = $this$Canvas.toPx-0680j_4(Dp.constructor-impl(14));
                                float inset = stroke / 2;
                                DrawScope.drawArc-yD3GUKo$default($this$Canvas, colors.m323getPanel0d7_KjU(), -90.0f, 360.0f, false, OffsetKt.Offset(inset, inset), androidx.compose.ui.geometry.SizeKt.Size(Size.getWidth-impl($this$Canvas.getSize-NH-jbRc()) - stroke, Size.getHeight-impl($this$Canvas.getSize-NH-jbRc()) - stroke), 0.0f, new Stroke(stroke, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), 0, (PathEffect) null, 26, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 832, (Object) null);
                                DrawScope.drawArc-yD3GUKo$default($this$Canvas, ending ? colors.m319getHot0d7_KjU() : colors.m317getAccent0d7_KjU(), -90.0f, progress * 360.0f, false, OffsetKt.Offset(inset, inset), androidx.compose.ui.geometry.SizeKt.Size(Size.getWidth-impl($this$Canvas.getSize-NH-jbRc()) - stroke, Size.getHeight-impl($this$Canvas.getSize-NH-jbRc()) - stroke), 0.0f, new Stroke(stroke, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), 0, (PathEffect) null, 26, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 832, (Object) null);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv16);
                    } else {
                        value$iv16 = it$iv13;
                    }
                    $composer2.endReplaceGroup();
                    CanvasKt.Canvas(modifier2, (Function1) value$iv16, $composer2, 0);
                    Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getCenterHorizontally();
                    ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    Modifier modifier$iv5 = Modifier.Companion;
                    Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                    MeasurePolicy measurePolicy$iv7 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv5 = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv6 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                    CompositionLocalMap localMap$iv$iv5 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer2, modifier$iv5);
                    factory$iv$iv$iv13 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        factory$iv$iv$iv14 = factory$iv$iv$iv13;
                        $composer2.createNode(factory$iv$iv$iv14);
                    } else {
                        factory$iv$iv$iv14 = factory$iv$iv$iv13;
                        $composer2.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv6 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv6.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv6.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv6))) {
                        $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                        $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), block$iv$iv$iv5);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
                    int i12 = ($changed$iv$iv$iv5 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                    int i13 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, 2145372254, "C184@7708L7,181@7521L259,190@7970L7,187@7801L299:TimerScreen.kt#c0lho");
                    if (paused) {
                        elapsed = t.getPaused();
                    } else if (countdown) {
                        elapsed = t.getLeft();
                    } else {
                        elapsed = t.getElapsed();
                    }
                    String str9 = elapsed;
                    long jM321getMuted0d7_KjU2 = colors.m321getMuted0d7_KjU();
                    CompositionLocal this_$iv4 = DinoAppKt.getLocalBody();
                    ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume4 = $composer2.consume(this_$iv4);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    TextKt.Text--4IGK_g(str9, (Modifier) null, jM321getMuted0d7_KjU2, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume4, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3072, 0, 130994);
                    String strClock = TimerStore.INSTANCE.clock(secondsShown, countdown);
                    long jM318getCream0d7_KjU3 = colors.m318getCream0d7_KjU();
                    CompositionLocal this_$iv5 = DinoAppKt.getLocalDisplay();
                    ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume5 = $composer2.consume(this_$iv5);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    TextKt.Text--4IGK_g(strClock, (Modifier) null, jM318getCream0d7_KjU3, TextUnitKt.getSp(40), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume5, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 199680, 0, 130962);
                    $composer2.startReplaceGroup(623413485);
                    ComposerKt.sourceInformation($composer2, "195@8266L7,195@8190L102");
                    strOptString = live.optString("titulo");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    if (!kotlin.text.StringsKt.isBlank(strOptString)) {
                        String strOptString4 = live.optString("titulo");
                        long jM321getMuted0d7_KjU3 = colors.m321getMuted0d7_KjU();
                        CompositionLocal this_$iv6 = DinoAppKt.getLocalBody();
                        ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        Object objConsume6 = $composer2.consume(this_$iv6);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        long sp = TextUnitKt.getSp(14);
                        Intrinsics.checkNotNull(strOptString4);
                        TextKt.Text--4IGK_g(strOptString4, (Modifier) null, jM321getMuted0d7_KjU3, sp, (FontStyle) null, (FontWeight) null, (FontFamily) objConsume6, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3072, 0, 130994);
                    }
                    $composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.startReplaceGroup(-1561824444);
                    ComposerKt.sourceInformation($composer2, "200@8492L7,200@8418L141");
                    strOptString2 = live.optString("nota");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    if (!kotlin.text.StringsKt.isBlank(strOptString2)) {
                        String strOptString5 = live.optString("nota");
                        long jM321getMuted0d7_KjU4 = colors.m321getMuted0d7_KjU();
                        CompositionLocal this_$iv7 = DinoAppKt.getLocalBody();
                        i2 = 2023513938;
                        ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        Object objConsume7 = $composer2.consume(this_$iv7);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        long sp2 = TextUnitKt.getSp(14);
                        Modifier modifier3 = PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(8), 0.0f, 0.0f, 13, (Object) null);
                        Intrinsics.checkNotNull(strOptString5);
                        TextKt.Text--4IGK_g(strOptString5, modifier3, jM321getMuted0d7_KjU4, sp2, (FontStyle) null, (FontWeight) null, (FontFamily) objConsume7, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3120, 0, 130992);
                    } else {
                        i2 = 2023513938;
                    }
                    $composer2.endReplaceGroup();
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), $composer2, 6);
                    if (paused) {
                        pause = t.getResume();
                    } else {
                        pause = t.getPause();
                    }
                    i3 = i2;
                    TimerBtn(colors, pause, true, !TimerScreen$lambda$25(busy$delegate), false, new Function0<Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m411invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m411invoke() {
                            CoroutineScope coroutineScope = scope;
                            MutableState<Boolean> mutableState = busy$delegate;
                            MutableState<String> mutableState2 = error$delegate;
                            TimerTexts timerTexts = t;
                            Context context2 = context;
                            MutableState<JSONObject> mutableState3 = item$delegate;
                            final boolean z2 = paused;
                            final Context context3 = context;
                            TimerScreenKt.TimerScreen$act(coroutineScope, mutableState, mutableState2, timerTexts, context2, mutableState3, new Function0<Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$3.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m412invoke();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m412invoke() {
                                    if (z2) {
                                        TimerStore.INSTANCE.resume(context3);
                                    } else {
                                        TimerStore.INSTANCE.pause(context3);
                                    }
                                }
                            });
                        }
                    }, $composer2, ($dirty2 & 14) | 384, 16);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer2, 6);
                    TimerBtn(colors, t.getStop(), false, !TimerScreen$lambda$25(busy$delegate), true, new Function0<Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m413invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m413invoke() {
                            CoroutineScope coroutineScope = scope;
                            MutableState<Boolean> mutableState = busy$delegate;
                            MutableState<String> mutableState2 = error$delegate;
                            TimerTexts timerTexts = t;
                            Context context2 = context;
                            MutableState<JSONObject> mutableState3 = item$delegate;
                            final Context context3 = context;
                            TimerScreenKt.TimerScreen$act(coroutineScope, mutableState, mutableState2, timerTexts, context2, mutableState3, new Function0<Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$4.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m414invoke();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m414invoke() {
                                    TimerStore.INSTANCE.stop(context3);
                                }
                            });
                        }
                    }, $composer2, ($dirty2 & 14) | 24960, 0);
                    String onlyOne = t.getOnlyOne();
                    long jM321getMuted0d7_KjU5 = colors.m321getMuted0d7_KjU();
                    CompositionLocal this_$iv8 = DinoAppKt.getLocalBody();
                    ComposerKt.sourceInformationMarkerStart($composer2, i3, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume8 = $composer2.consume(this_$iv8);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    TextKt.Text--4IGK_g(onlyOne, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(12), 0.0f, Dp.constructor-impl(18), 5, (Object) null), jM321getMuted0d7_KjU5, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume8, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3120, 0, 130992);
                    if (!kotlin.text.StringsKt.isBlank(TimerScreen$lambda$22(error$delegate))) {
                        String strTimerScreen$lambda$22 = TimerScreen$lambda$22(error$delegate);
                        long jM319getHot0d7_KjU = colors.m319getHot0d7_KjU();
                        CompositionLocal this_$iv9 = DinoAppKt.getLocalBody();
                        ComposerKt.sourceInformationMarkerStart($composer2, i3, "CC:CompositionLocal.kt#9igjgp");
                        Object objConsume9 = $composer2.consume(this_$iv9);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        TextKt.Text--4IGK_g(strTimerScreen$lambda$22, (Modifier) null, jM319getHot0d7_KjU, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume9, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3072, 0, 130994);
                    }
                    $composer2.endReplaceGroup();
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.endReplaceGroup();
                    String note = t.getNote();
                    long jM321getMuted0d7_KjU6 = colors.m321getMuted0d7_KjU();
                    CompositionLocal this_$iv10 = DinoAppKt.getLocalBody();
                    ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume10 = $composer2.consume(this_$iv10);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    TextKt.Text--4IGK_g(note, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, 0.0f, Dp.constructor-impl(14), 7, (Object) null), jM321getMuted0d7_KjU6, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume10, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3120, 0, 130992);
                    Modifier modifier$iv6 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
                    ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getTop();
                    MeasurePolicy measurePolicy$iv8 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                    int $changed$iv$iv6 = (54 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                    CompositionLocalMap localMap$iv$iv6 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer2, modifier$iv6);
                    factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        factory$iv$iv$iv7 = factory$iv$iv$iv6;
                        $composer2.createNode(factory$iv$iv$iv7);
                    } else {
                        factory$iv$iv$iv7 = factory$iv$iv$iv6;
                        $composer2.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv8, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv6 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                        str = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                    } else {
                        str = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
                        int i14 = ($changed$iv$iv$iv6 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        int i15 = ((54 >> 6) & 112) | 6;
                        RowScope $this$TimerScreen_u24lambda_u2448_u24lambda_u2438 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer2, 1655671909, "C215@9579L25,215@9504L100,216@9690L23,216@9617L96:TimerScreen.kt#c0lho");
                        String countdown2 = t.getCountdown();
                        boolean zAreEqual = Intrinsics.areEqual(TimerScreen$lambda$4(kind$delegate2), "temporizador");
                        Modifier modifierWeight$default = RowScope.weight$default($this$TimerScreen_u24lambda_u2448_u24lambda_u2438, Modifier.Companion, 1.0f, false, 2, (Object) null);
                        $composer2.startReplaceGroup(-1193515002);
                        ComposerKt.sourceInformation($composer2, "CC(remember):TimerScreen.kt#9igjgp");
                        value$iv8 = $composer2.rememberedValue();
                        if (value$iv8 == Composer.Companion.getEmpty()) {
                            kind$delegate = kind$delegate2;
                            value$iv8 = (Function0) new Function0<Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$5$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m415invoke();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m415invoke() {
                                    kind$delegate.setValue("temporizador");
                                }
                            };
                            $composer2.updateRememberedValue(value$iv8);
                        } else {
                            kind$delegate = kind$delegate2;
                        }
                        $composer2.endReplaceGroup();
                        str2 = str;
                        TimerSeg(colors, countdown2, zAreEqual, modifierWeight$default, (Function0) value$iv8, $composer2, ($dirty2 & 14) | 24576);
                        String stopwatch2 = t.getStopwatch();
                        boolean zAreEqual2 = Intrinsics.areEqual(TimerScreen$lambda$4(kind$delegate), "cronometro");
                        Modifier modifierWeight$default2 = RowScope.weight$default($this$TimerScreen_u24lambda_u2448_u24lambda_u2438, Modifier.Companion, 1.0f, false, 2, (Object) null);
                        $composer2.startReplaceGroup(-1193511452);
                        ComposerKt.sourceInformation($composer2, "CC(remember):TimerScreen.kt#9igjgp");
                        it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            value$iv9 = (Function0) new Function0<Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$5$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m416invoke();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m416invoke() {
                                    kind$delegate.setValue("cronometro");
                                }
                            };
                            $composer2.updateRememberedValue(value$iv9);
                        } else {
                            value$iv9 = it$iv;
                        }
                        $composer2.endReplaceGroup();
                        TimerSeg(colors, stopwatch2, zAreEqual2, modifierWeight$default2, (Function0) value$iv9, $composer2, ($dirty2 & 14) | 24576);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.startReplaceGroup(-1561779182);
                        ComposerKt.sourceInformation($composer2, "219@9774L30,220@9817L378,225@10208L30,226@10281L21,226@10251L1011");
                        if (Intrinsics.areEqual(TimerScreen$lambda$4(kind$delegate), "temporizador")) {
                            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), $composer2, 6);
                            Modifier modifier$iv7 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                            Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
                            ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                            Alignment.Vertical verticalAlignment$iv3 = Alignment.Companion.getTop();
                            MeasurePolicy measurePolicy$iv9 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                            int $changed$iv$iv7 = (54 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                            CompositionLocalMap localMap$iv$iv7 = $composer2.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer2, modifier$iv7);
                            factory$iv$iv$iv8 = ComposeUiNode.Companion.getConstructor();
                            int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, str2);
                            if (!($composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer2.startReusableNode();
                            if ($composer2.getInserting()) {
                                $composer2.createNode(factory$iv$iv$iv8);
                            } else {
                                $composer2.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv9, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 block$iv$iv$iv7 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                                str5 = str2;
                            } else {
                                str5 = str2;
                                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                                }
                                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv8, ComposeUiNode.Companion.getSetModifier());
                                int i16 = ($changed$iv$iv$iv7 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                                int i17 = ((54 >> 6) & 112) | 6;
                                RowScope $this$TimerScreen_u24lambda_u2448_u24lambda_u2442 = RowScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart($composer2, 1656082349, "C221@9975L14,221@9916L73,222@10069L16,222@10006L79,223@10165L16,223@10102L79:TimerScreen.kt#c0lho");
                                String hours = t.getHours();
                                int iTimerScreen$lambda$7 = TimerScreen$lambda$7(hours$delegate2);
                                Modifier modifierWeight$default3 = RowScope.weight$default($this$TimerScreen_u24lambda_u2448_u24lambda_u2442, Modifier.Companion, 1.0f, false, 2, (Object) null);
                                $composer2.startReplaceGroup(-1193502341);
                                ComposerKt.sourceInformation($composer2, "CC(remember):TimerScreen.kt#9igjgp");
                                value$iv12 = $composer2.rememberedValue();
                                if (value$iv12 == Composer.Companion.getEmpty()) {
                                    hours$delegate = hours$delegate2;
                                    value$iv12 = (Function1) new Function1<Integer, Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$6$1$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                            invoke(((Number) p1).intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(int it) {
                                            hours$delegate.setIntValue(it);
                                        }
                                    };
                                    $composer2.updateRememberedValue(value$iv12);
                                } else {
                                    hours$delegate = hours$delegate2;
                                }
                                $composer2.endReplaceGroup();
                                String str10 = str5;
                                str6 = "CC:CompositionLocal.kt#9igjgp";
                                TimeField(colors, hours, iTimerScreen$lambda$7, 23, modifierWeight$default3, (Function1) value$iv12, $composer2, ($dirty2 & 14) | 199680);
                                String minutes = t.getMinutes();
                                int iTimerScreen$lambda$10 = TimerScreen$lambda$10(minutes$delegate5);
                                Modifier modifierWeight$default4 = RowScope.weight$default($this$TimerScreen_u24lambda_u2448_u24lambda_u2442, Modifier.Companion, 1.0f, false, 2, (Object) null);
                                $composer2.startReplaceGroup(-1193499331);
                                ComposerKt.sourceInformation($composer2, "CC(remember):TimerScreen.kt#9igjgp");
                                it$iv4 = $composer2.rememberedValue();
                                if (it$iv4 == Composer.Companion.getEmpty()) {
                                    minutes$delegate2 = minutes$delegate5;
                                    value$iv13 = (Function1) new Function1<Integer, Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$6$2$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                            invoke(((Number) p1).intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(int it) {
                                            minutes$delegate2.setIntValue(it);
                                        }
                                    };
                                    $composer2.updateRememberedValue(value$iv13);
                                } else {
                                    minutes$delegate2 = minutes$delegate5;
                                    value$iv13 = it$iv4;
                                }
                                $composer2.endReplaceGroup();
                                minutes$delegate3 = minutes$delegate2;
                                TimeField(colors, minutes, iTimerScreen$lambda$10, 59, modifierWeight$default4, (Function1) value$iv13, $composer2, ($dirty2 & 14) | 199680);
                                String seconds = t.getSeconds();
                                int iTimerScreen$lambda$13 = TimerScreen$lambda$13(seconds$delegate2);
                                Modifier modifierWeight$default5 = RowScope.weight$default($this$TimerScreen_u24lambda_u2448_u24lambda_u2442, Modifier.Companion, 1.0f, false, 2, (Object) null);
                                $composer2.startReplaceGroup(-1193496259);
                                ComposerKt.sourceInformation($composer2, "CC(remember):TimerScreen.kt#9igjgp");
                                it$iv5 = $composer2.rememberedValue();
                                if (it$iv5 == Composer.Companion.getEmpty()) {
                                    seconds$delegate = seconds$delegate2;
                                    value$iv14 = (Function1) new Function1<Integer, Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$6$3$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                            invoke(((Number) p1).intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(int it) {
                                            seconds$delegate.setIntValue(it);
                                        }
                                    };
                                    $composer2.updateRememberedValue(value$iv14);
                                } else {
                                    seconds$delegate = seconds$delegate2;
                                    value$iv14 = it$iv5;
                                }
                                $composer2.endReplaceGroup();
                                TimeField(colors, seconds, iTimerScreen$lambda$13, 59, modifierWeight$default5, (Function1) value$iv14, $composer2, ($dirty2 & 14) | 199680);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                $composer2.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer2, 6);
                                Modifier modifier$iv8 = ScrollKt.horizontalScroll$default(Modifier.Companion, ScrollKt.rememberScrollState(0, $composer2, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null);
                                Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
                                ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                                Alignment.Vertical verticalAlignment$iv4 = Alignment.Companion.getTop();
                                measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv4, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                                int $changed$iv$iv8 = (48 << 3) & 112;
                                $i$f$Layout = 0;
                                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                                CompositionLocalMap localMap$iv$iv8 = $composer2.getCurrentCompositionLocalMap();
                                materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv8);
                                factory$iv$iv$iv9 = ComposeUiNode.Companion.getConstructor();
                                int $changed$iv$iv$iv8 = (($changed$iv$iv8 << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, str10);
                                if (!($composer2.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer2.startReusableNode();
                                if ($composer2.getInserting()) {
                                    factory$iv$iv$iv10 = factory$iv$iv$iv9;
                                    $composer2.createNode(factory$iv$iv$iv10);
                                } else {
                                    factory$iv$iv$iv10 = factory$iv$iv$iv9;
                                    $composer2.useNode();
                                }
                                $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
                                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                Function2 block$iv$iv$iv8 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                                if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv8);
                                }
                                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                                int i18 = ($changed$iv$iv$iv8 >> 6) & 14;
                                i = 0;
                                ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                                RowScope rowScope2 = RowScopeInstance.INSTANCE;
                                int i19 = ((48 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer2, 1656556525, "C:TimerScreen.kt#c0lho");
                                $composer2.startReplaceGroup(-1193488434);
                                ComposerKt.sourceInformation($composer2, "*232@10678L7,237@10954L179,229@10512L718");
                                $this$forEach$iv = PRESETS;
                                $i$f$forEach = 0;
                                for (Object element$iv : $this$forEach$iv) {
                                    Iterable $this$forEach$iv2 = $this$forEach$iv;
                                    value = ((Number) element$iv).intValue();
                                    int $i$f$forEach3 = $i$f$forEach;
                                    $i$f$forEach2 = TimerScreen$lambda$7(hours$delegate);
                                    int i20 = i;
                                    if ($i$f$forEach2 != value / 60 && TimerScreen$lambda$10(minutes$delegate3) == value % 60 && TimerScreen$lambda$13(seconds$delegate) == 0) {
                                        on = true;
                                    } else {
                                        on = false;
                                    }
                                    MeasurePolicy measurePolicy$iv10 = measurePolicy$iv2;
                                    String str11 = value + " min";
                                    if (on) {
                                        jM318getCream0d7_KjU = colors.m322getOnAccent0d7_KjU();
                                    } else {
                                        jM318getCream0d7_KjU = colors.m318getCream0d7_KjU();
                                    }
                                    long j = jM318getCream0d7_KjU;
                                    CompositionLocal this_$iv11 = DinoAppKt.getLocalBody();
                                    int $i$f$Layout2 = $i$f$Layout;
                                    Modifier materialized$iv$iv9 = materialized$iv$iv;
                                    String str12 = str6;
                                    ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, str12);
                                    Object objConsume11 = $composer2.consume(this_$iv11);
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    FontFamily fontFamily = (FontFamily) objConsume11;
                                    long sp3 = TextUnitKt.getSp(13);
                                    Modifier modifierClip = ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(99)));
                                    if (on) {
                                        jM323getPanel0d7_KjU = colors.m317getAccent0d7_KjU();
                                    } else {
                                        jM323getPanel0d7_KjU = colors.m323getPanel0d7_KjU();
                                    }
                                    Modifier modifier4 = BackgroundKt.background-bw27NRU$default(modifierClip, jM323getPanel0d7_KjU, (Shape) null, 2, (Object) null);
                                    $composer2.startReplaceGroup(623504127);
                                    String str13 = str8;
                                    ComposerKt.sourceInformation($composer2, str13);
                                    invalid$iv = $composer2.changed(value);
                                    value$iv15 = $composer2.rememberedValue();
                                    if (!invalid$iv || value$iv15 == Composer.Companion.getEmpty()) {
                                        minutes$delegate4 = minutes$delegate3;
                                        value$iv15 = (Function0) new Function0<Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$7$1$1$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(0);
                                            }

                                            public /* bridge */ /* synthetic */ Object invoke() {
                                                m417invoke();
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                            public final void m417invoke() {
                                                hours$delegate.setIntValue(value / 60);
                                                minutes$delegate4.setIntValue(value % 60);
                                                seconds$delegate.setIntValue(0);
                                            }
                                        };
                                        $composer2.updateRememberedValue(value$iv15);
                                    } else {
                                        minutes$delegate4 = minutes$delegate3;
                                    }
                                    $composer2.endReplaceGroup();
                                    TextKt.Text--4IGK_g(str11, PaddingKt.padding-VpY3zN4(ClickableKt.clickable-XHw0xAI$default(modifier4, false, (String) null, (Role) null, (Function0) value$iv15, 7, (Object) null), Dp.constructor-impl(12), Dp.constructor-impl(8)), j, sp3, (FontStyle) null, (FontWeight) null, fontFamily, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3072, 0, 130992);
                                    str6 = str12;
                                    str8 = str13;
                                    minutes$delegate3 = minutes$delegate4;
                                    $this$forEach$iv = $this$forEach$iv2;
                                    $i$f$forEach = $i$f$forEach3;
                                    i = i20;
                                    measurePolicy$iv2 = measurePolicy$iv10;
                                    $i$f$Layout = $i$f$Layout2;
                                    materialized$iv$iv = materialized$iv$iv9;
                                    compositeKeyHash$iv$iv4 = compositeKeyHash$iv$iv4;
                                }
                                str3 = str8;
                                minutes$delegate = minutes$delegate3;
                                str7 = str6;
                                $composer2.endReplaceGroup();
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                $composer2.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                            }
                            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv7);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv8, ComposeUiNode.Companion.getSetModifier());
                            int i110 = ($changed$iv$iv$iv7 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                            int i111 = ((54 >> 6) & 112) | 6;
                            RowScope $this$TimerScreen_u24lambda_u2448_u24lambda_u2443 = RowScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart($composer2, 1656082349, "C221@9975L14,221@9916L73,222@10069L16,222@10006L79,223@10165L16,223@10102L79:TimerScreen.kt#c0lho");
                            String hours2 = t.getHours();
                            int iTimerScreen$lambda$8 = TimerScreen$lambda$7(hours$delegate2);
                            Modifier modifierWeight$default6 = RowScope.weight$default($this$TimerScreen_u24lambda_u2448_u24lambda_u2443, Modifier.Companion, 1.0f, false, 2, (Object) null);
                            $composer2.startReplaceGroup(-1193502341);
                            ComposerKt.sourceInformation($composer2, "CC(remember):TimerScreen.kt#9igjgp");
                            value$iv12 = $composer2.rememberedValue();
                            if (value$iv12 == Composer.Companion.getEmpty()) {
                                hours$delegate = hours$delegate2;
                                value$iv12 = (Function1) new Function1<Integer, Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$6$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                        invoke(((Number) p1).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(int it) {
                                        hours$delegate.setIntValue(it);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv12);
                            } else {
                                hours$delegate = hours$delegate2;
                            }
                            $composer2.endReplaceGroup();
                            String str14 = str5;
                            str6 = "CC:CompositionLocal.kt#9igjgp";
                            TimeField(colors, hours2, iTimerScreen$lambda$8, 23, modifierWeight$default6, (Function1) value$iv12, $composer2, ($dirty2 & 14) | 199680);
                            String minutes2 = t.getMinutes();
                            int iTimerScreen$lambda$11 = TimerScreen$lambda$10(minutes$delegate5);
                            Modifier modifierWeight$default7 = RowScope.weight$default($this$TimerScreen_u24lambda_u2448_u24lambda_u2443, Modifier.Companion, 1.0f, false, 2, (Object) null);
                            $composer2.startReplaceGroup(-1193499331);
                            ComposerKt.sourceInformation($composer2, "CC(remember):TimerScreen.kt#9igjgp");
                            it$iv4 = $composer2.rememberedValue();
                            if (it$iv4 == Composer.Companion.getEmpty()) {
                                minutes$delegate2 = minutes$delegate5;
                                value$iv13 = (Function1) new Function1<Integer, Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$6$2$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                        invoke(((Number) p1).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(int it) {
                                        minutes$delegate2.setIntValue(it);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv13);
                            } else {
                                minutes$delegate2 = minutes$delegate5;
                                value$iv13 = it$iv4;
                            }
                            $composer2.endReplaceGroup();
                            minutes$delegate3 = minutes$delegate2;
                            TimeField(colors, minutes2, iTimerScreen$lambda$11, 59, modifierWeight$default7, (Function1) value$iv13, $composer2, ($dirty2 & 14) | 199680);
                            String seconds2 = t.getSeconds();
                            int iTimerScreen$lambda$14 = TimerScreen$lambda$13(seconds$delegate2);
                            Modifier modifierWeight$default8 = RowScope.weight$default($this$TimerScreen_u24lambda_u2448_u24lambda_u2443, Modifier.Companion, 1.0f, false, 2, (Object) null);
                            $composer2.startReplaceGroup(-1193496259);
                            ComposerKt.sourceInformation($composer2, "CC(remember):TimerScreen.kt#9igjgp");
                            it$iv5 = $composer2.rememberedValue();
                            if (it$iv5 == Composer.Companion.getEmpty()) {
                                seconds$delegate = seconds$delegate2;
                                value$iv14 = (Function1) new Function1<Integer, Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$6$3$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                        invoke(((Number) p1).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(int it) {
                                        seconds$delegate.setIntValue(it);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv14);
                            } else {
                                seconds$delegate = seconds$delegate2;
                                value$iv14 = it$iv5;
                            }
                            $composer2.endReplaceGroup();
                            TimeField(colors, seconds2, iTimerScreen$lambda$14, 59, modifierWeight$default8, (Function1) value$iv14, $composer2, ($dirty2 & 14) | 199680);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            $composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer2, 6);
                            Modifier modifier$iv9 = ScrollKt.horizontalScroll$default(Modifier.Companion, ScrollKt.rememberScrollState(0, $composer2, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null);
                            Arrangement.Horizontal horizontalArrangement$iv5 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
                            ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                            Alignment.Vertical verticalAlignment$iv5 = Alignment.Companion.getTop();
                            measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv5, verticalAlignment$iv5, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                            int $changed$iv$iv9 = (48 << 3) & 112;
                            $i$f$Layout = 0;
                            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                            CompositionLocalMap localMap$iv$iv9 = $composer2.getCurrentCompositionLocalMap();
                            materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv9);
                            factory$iv$iv$iv9 = ComposeUiNode.Companion.getConstructor();
                            int $changed$iv$iv$iv9 = (($changed$iv$iv9 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, str14);
                            if (!($composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer2.startReusableNode();
                            if ($composer2.getInserting()) {
                                factory$iv$iv$iv10 = factory$iv$iv$iv9;
                                $composer2.createNode(factory$iv$iv$iv10);
                            } else {
                                factory$iv$iv$iv10 = factory$iv$iv$iv9;
                                $composer2.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv9, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 block$iv$iv$iv9 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                            }
                            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv9);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                            int i112 = ($changed$iv$iv$iv9 >> 6) & 14;
                            i = 0;
                            ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                            RowScope rowScope3 = RowScopeInstance.INSTANCE;
                            int i113 = ((48 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer2, 1656556525, "C:TimerScreen.kt#c0lho");
                            $composer2.startReplaceGroup(-1193488434);
                            ComposerKt.sourceInformation($composer2, "*232@10678L7,237@10954L179,229@10512L718");
                            $this$forEach$iv = PRESETS;
                            $i$f$forEach = 0;
                            while (r20.hasNext()) {
                                Iterable $this$forEach$iv3 = $this$forEach$iv;
                                value = ((Number) element$iv).intValue();
                                int $i$f$forEach4 = $i$f$forEach;
                                $i$f$forEach2 = TimerScreen$lambda$7(hours$delegate);
                                int i21 = i;
                                if ($i$f$forEach2 != value / 60) {
                                    on = false;
                                } else {
                                    on = false;
                                }
                                MeasurePolicy measurePolicy$iv11 = measurePolicy$iv2;
                                String str15 = value + " min";
                                if (on) {
                                    jM318getCream0d7_KjU = colors.m322getOnAccent0d7_KjU();
                                } else {
                                    jM318getCream0d7_KjU = colors.m318getCream0d7_KjU();
                                }
                                long j2 = jM318getCream0d7_KjU;
                                CompositionLocal this_$iv12 = DinoAppKt.getLocalBody();
                                int $i$f$Layout3 = $i$f$Layout;
                                Modifier materialized$iv$iv10 = materialized$iv$iv;
                                String str16 = str6;
                                ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, str16);
                                Object objConsume12 = $composer2.consume(this_$iv12);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                FontFamily fontFamily2 = (FontFamily) objConsume12;
                                long sp4 = TextUnitKt.getSp(13);
                                Modifier modifierClip2 = ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(99)));
                                if (on) {
                                    jM323getPanel0d7_KjU = colors.m317getAccent0d7_KjU();
                                } else {
                                    jM323getPanel0d7_KjU = colors.m323getPanel0d7_KjU();
                                }
                                Modifier modifier5 = BackgroundKt.background-bw27NRU$default(modifierClip2, jM323getPanel0d7_KjU, (Shape) null, 2, (Object) null);
                                $composer2.startReplaceGroup(623504127);
                                String str17 = str8;
                                ComposerKt.sourceInformation($composer2, str17);
                                invalid$iv = $composer2.changed(value);
                                value$iv15 = $composer2.rememberedValue();
                                if (invalid$iv) {
                                }
                                minutes$delegate4 = minutes$delegate3;
                                value$iv15 = (Function0) new Function0<Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$7$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m417invoke();
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m417invoke() {
                                        hours$delegate.setIntValue(value / 60);
                                        minutes$delegate4.setIntValue(value % 60);
                                        seconds$delegate.setIntValue(0);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv15);
                                $composer2.endReplaceGroup();
                                TextKt.Text--4IGK_g(str15, PaddingKt.padding-VpY3zN4(ClickableKt.clickable-XHw0xAI$default(modifier5, false, (String) null, (Role) null, (Function0) value$iv15, 7, (Object) null), Dp.constructor-impl(12), Dp.constructor-impl(8)), j2, sp4, (FontStyle) null, (FontWeight) null, fontFamily2, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3072, 0, 130992);
                                str6 = str16;
                                str8 = str17;
                                minutes$delegate3 = minutes$delegate4;
                                $this$forEach$iv = $this$forEach$iv3;
                                $i$f$forEach = $i$f$forEach4;
                                i = i21;
                                measurePolicy$iv2 = measurePolicy$iv11;
                                $i$f$Layout = $i$f$Layout3;
                                materialized$iv$iv = materialized$iv$iv10;
                                compositeKeyHash$iv$iv4 = compositeKeyHash$iv$iv4;
                            }
                            str3 = str8;
                            minutes$delegate = minutes$delegate3;
                            str7 = str6;
                            $composer2.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            $composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                        } else {
                            str3 = "CC(remember):TimerScreen.kt#9igjgp";
                            seconds$delegate = seconds$delegate2;
                            minutes$delegate = minutes$delegate5;
                            hours$delegate = hours$delegate2;
                        }
                        $composer2.endReplaceGroup();
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer2, 6);
                        String titleLabel = t.getTitleLabel();
                        long jM321getMuted0d7_KjU7 = colors.m321getMuted0d7_KjU();
                        CompositionLocal this_$iv13 = DinoAppKt.getLocalBody();
                        ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, str7);
                        Object objConsume13 = $composer2.consume(this_$iv13);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        TextKt.Text--4IGK_g(titleLabel, (Modifier) null, jM321getMuted0d7_KjU7, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume13, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3072, 0, 130994);
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer2, 6);
                        String strTimerScreen$lambda$16 = TimerScreen$lambda$16(title$delegate2);
                        String titlePh = t.getTitlePh();
                        $composer2.startReplaceGroup(-1561724314);
                        ComposerKt.sourceInformation($composer2, str3);
                        it$iv2 = $composer2.rememberedValue();
                        if (it$iv2 == Composer.Companion.getEmpty()) {
                            title$delegate = title$delegate2;
                            value$iv10 = new Function1<String, Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$8$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                    invoke((String) p1);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(String it) {
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    title$delegate.setValue(kotlin.text.StringsKt.take(it, 120));
                                }
                            };
                            $composer2.updateRememberedValue(value$iv10);
                        } else {
                            title$delegate = title$delegate2;
                            value$iv10 = it$iv2;
                        }
                        $composer2.endReplaceGroup();
                        final MutableState title$delegate3 = title$delegate;
                        str4 = str7;
                        TimerField(colors, strTimerScreen$lambda$16, titlePh, 0, (Function1) value$iv10, $composer2, ($dirty2 & 14) | 24576, 8);
                        $composer2.startReplaceGroup(-1561722981);
                        ComposerKt.sourceInformation($composer2, "252@11569L30,253@11675L7,253@11612L89,254@11714L29,255@11794L24,255@11756L62");
                        if (Intrinsics.areEqual(TimerScreen$lambda$4(kind$delegate), "temporizador")) {
                            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer2, 6);
                            String noteLabel = t.getNoteLabel();
                            long jM321getMuted0d7_KjU8 = colors.m321getMuted0d7_KjU();
                            CompositionLocal this_$iv14 = DinoAppKt.getLocalBody();
                            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, str4);
                            Object objConsume14 = $composer2.consume(this_$iv14);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            TextKt.Text--4IGK_g(noteLabel, (Modifier) null, jM321getMuted0d7_KjU8, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume14, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3072, 0, 130994);
                            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer2, 6);
                            String strTimerScreen$lambda$19 = TimerScreen$lambda$19(note$delegate2);
                            String notePh = t.getNotePh();
                            $composer2.startReplaceGroup(-1561714714);
                            ComposerKt.sourceInformation($composer2, str3);
                            it$iv3 = $composer2.rememberedValue();
                            if (it$iv3 == Composer.Companion.getEmpty()) {
                                note$delegate = note$delegate2;
                                value$iv11 = new Function1<String, Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$9$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                        invoke((String) p1);
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(String it) {
                                        Intrinsics.checkNotNullParameter(it, "it");
                                        note$delegate.setValue(kotlin.text.StringsKt.take(it, DonateClient.MINIMO));
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv11);
                            } else {
                                note$delegate = note$delegate2;
                                value$iv11 = it$iv3;
                            }
                            $composer2.endReplaceGroup();
                            TimerField(colors, strTimerScreen$lambda$19, notePh, 2, (Function1) value$iv11, $composer2, ($dirty2 & 14) | 27648, 0);
                        } else {
                            note$delegate = note$delegate2;
                        }
                        $composer2.endReplaceGroup();
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), $composer2, 6);
                        final MutableIntState mutableIntState = hours$delegate;
                        final MutableIntState mutableIntState2 = minutes$delegate;
                        final MutableIntState mutableIntState3 = seconds$delegate;
                        final MutableState mutableState = kind$delegate;
                        final MutableState mutableState2 = note$delegate;
                        TimerBtn(colors, t.getStart(), true, !TimerScreen$lambda$25(busy$delegate), false, new Function0<Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$10
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            public /* bridge */ /* synthetic */ Object invoke() {
                                m409invoke();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m409invoke() {
                                final int total = (TimerScreenKt.TimerScreen$lambda$7(mutableIntState) * 3600) + (TimerScreenKt.TimerScreen$lambda$10(mutableIntState2) * 60) + TimerScreenKt.TimerScreen$lambda$13(mutableIntState3);
                                if (!Intrinsics.areEqual(TimerScreenKt.TimerScreen$lambda$4(mutableState), "temporizador") || total >= 1) {
                                    CoroutineScope coroutineScope = scope;
                                    MutableState<Boolean> mutableState3 = busy$delegate;
                                    MutableState<String> mutableState4 = error$delegate;
                                    TimerTexts timerTexts = t;
                                    Context context2 = context;
                                    MutableState<JSONObject> mutableState5 = item$delegate;
                                    final Context context3 = context;
                                    final MutableState<String> mutableState6 = mutableState;
                                    final MutableState<String> mutableState7 = title$delegate3;
                                    final MutableState<String> mutableState8 = mutableState2;
                                    TimerScreenKt.TimerScreen$act(coroutineScope, mutableState3, mutableState4, timerTexts, context2, mutableState5, new Function0<Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$10.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(0);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke() throws Throwable {
                                            m410invoke();
                                            return Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                        public final void m410invoke() throws Throwable {
                                            TimerStore.INSTANCE.start(context3, TimerScreenKt.TimerScreen$lambda$4(mutableState6), total, TimerScreenKt.TimerScreen$lambda$16(mutableState7), Intrinsics.areEqual(TimerScreenKt.TimerScreen$lambda$4(mutableState6), "temporizador") ? TimerScreenKt.TimerScreen$lambda$19(mutableState8) : "");
                                        }
                                    });
                                    return;
                                }
                                error$delegate.setValue(t.getNeedTime());
                            }
                        }, $composer2, ($dirty2 & 14) | 384, 16);
                        $composer2.startReplaceGroup(-1561699015);
                        ComposerKt.sourceInformation($composer2, "269@12373L7,269@12318L123");
                        if (!kotlin.text.StringsKt.isBlank(TimerScreen$lambda$22(error$delegate))) {
                            String strTimerScreen$lambda$23 = TimerScreen$lambda$22(error$delegate);
                            long jM319getHot0d7_KjU2 = colors.m319getHot0d7_KjU();
                            CompositionLocal this_$iv15 = DinoAppKt.getLocalBody();
                            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, str4);
                            Object objConsume15 = $composer2.consume(this_$iv15);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            TextKt.Text--4IGK_g(strTimerScreen$lambda$23, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(10), 0.0f, 0.0f, 13, (Object) null), jM319getHot0d7_KjU2, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume15, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3120, 0, 130992);
                        }
                        $composer2.endReplaceGroup();
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), $composer2, 6);
                        $composer2.endReplaceGroup();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv6);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
                    int i114 = ($changed$iv$iv$iv6 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    int i115 = ((54 >> 6) & 112) | 6;
                    RowScope $this$TimerScreen_u24lambda_u2448_u24lambda_u2439 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1655671909, "C215@9579L25,215@9504L100,216@9690L23,216@9617L96:TimerScreen.kt#c0lho");
                    String countdown3 = t.getCountdown();
                    boolean zAreEqual3 = Intrinsics.areEqual(TimerScreen$lambda$4(kind$delegate2), "temporizador");
                    Modifier modifierWeight$default9 = RowScope.weight$default($this$TimerScreen_u24lambda_u2448_u24lambda_u2439, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    $composer2.startReplaceGroup(-1193515002);
                    ComposerKt.sourceInformation($composer2, "CC(remember):TimerScreen.kt#9igjgp");
                    value$iv8 = $composer2.rememberedValue();
                    if (value$iv8 == Composer.Companion.getEmpty()) {
                        kind$delegate = kind$delegate2;
                        value$iv8 = (Function0) new Function0<Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$5$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            public /* bridge */ /* synthetic */ Object invoke() {
                                m415invoke();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m415invoke() {
                                kind$delegate.setValue("temporizador");
                            }
                        };
                        $composer2.updateRememberedValue(value$iv8);
                    } else {
                        kind$delegate = kind$delegate2;
                    }
                    $composer2.endReplaceGroup();
                    str2 = str;
                    TimerSeg(colors, countdown3, zAreEqual3, modifierWeight$default9, (Function0) value$iv8, $composer2, ($dirty2 & 14) | 24576);
                    String stopwatch3 = t.getStopwatch();
                    boolean zAreEqual4 = Intrinsics.areEqual(TimerScreen$lambda$4(kind$delegate), "cronometro");
                    Modifier modifierWeight$default10 = RowScope.weight$default($this$TimerScreen_u24lambda_u2448_u24lambda_u2439, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    $composer2.startReplaceGroup(-1193511452);
                    ComposerKt.sourceInformation($composer2, "CC(remember):TimerScreen.kt#9igjgp");
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        value$iv9 = (Function0) new Function0<Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$5$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            public /* bridge */ /* synthetic */ Object invoke() {
                                m416invoke();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m416invoke() {
                                kind$delegate.setValue("cronometro");
                            }
                        };
                        $composer2.updateRememberedValue(value$iv9);
                    } else {
                        value$iv9 = it$iv;
                    }
                    $composer2.endReplaceGroup();
                    TimerSeg(colors, stopwatch3, zAreEqual4, modifierWeight$default10, (Function0) value$iv9, $composer2, ($dirty2 & 14) | 24576);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.startReplaceGroup(-1561779182);
                    ComposerKt.sourceInformation($composer2, "219@9774L30,220@9817L378,225@10208L30,226@10281L21,226@10251L1011");
                    if (Intrinsics.areEqual(TimerScreen$lambda$4(kind$delegate), "temporizador")) {
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), $composer2, 6);
                        Modifier modifier$iv10 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        Arrangement.Horizontal horizontalArrangement$iv6 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
                        ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        Alignment.Vertical verticalAlignment$iv6 = Alignment.Companion.getTop();
                        MeasurePolicy measurePolicy$iv12 = RowKt.rowMeasurePolicy(horizontalArrangement$iv6, verticalAlignment$iv6, $composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                        int $changed$iv$iv10 = (54 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                        CompositionLocalMap localMap$iv$iv10 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer2, modifier$iv10);
                        factory$iv$iv$iv8 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv10 = (($changed$iv$iv10 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -692256719, str2);
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            $composer2.createNode(factory$iv$iv$iv8);
                        } else {
                            $composer2.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv12, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv10, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv10 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                            str5 = str2;
                            if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                            }
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv11, ComposeUiNode.Companion.getSetModifier());
                            int i116 = ($changed$iv$iv$iv10 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                            int i117 = ((54 >> 6) & 112) | 6;
                            RowScope $this$TimerScreen_u24lambda_u2448_u24lambda_u2444 = RowScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart($composer2, 1656082349, "C221@9975L14,221@9916L73,222@10069L16,222@10006L79,223@10165L16,223@10102L79:TimerScreen.kt#c0lho");
                            String hours3 = t.getHours();
                            int iTimerScreen$lambda$9 = TimerScreen$lambda$7(hours$delegate2);
                            Modifier modifierWeight$default11 = RowScope.weight$default($this$TimerScreen_u24lambda_u2448_u24lambda_u2444, Modifier.Companion, 1.0f, false, 2, (Object) null);
                            $composer2.startReplaceGroup(-1193502341);
                            ComposerKt.sourceInformation($composer2, "CC(remember):TimerScreen.kt#9igjgp");
                            value$iv12 = $composer2.rememberedValue();
                            if (value$iv12 == Composer.Companion.getEmpty()) {
                                hours$delegate = hours$delegate2;
                                value$iv12 = (Function1) new Function1<Integer, Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$6$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                        invoke(((Number) p1).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(int it) {
                                        hours$delegate.setIntValue(it);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv12);
                            } else {
                                hours$delegate = hours$delegate2;
                            }
                            $composer2.endReplaceGroup();
                            String str18 = str5;
                            str6 = "CC:CompositionLocal.kt#9igjgp";
                            TimeField(colors, hours3, iTimerScreen$lambda$9, 23, modifierWeight$default11, (Function1) value$iv12, $composer2, ($dirty2 & 14) | 199680);
                            String minutes3 = t.getMinutes();
                            int iTimerScreen$lambda$12 = TimerScreen$lambda$10(minutes$delegate5);
                            Modifier modifierWeight$default12 = RowScope.weight$default($this$TimerScreen_u24lambda_u2448_u24lambda_u2444, Modifier.Companion, 1.0f, false, 2, (Object) null);
                            $composer2.startReplaceGroup(-1193499331);
                            ComposerKt.sourceInformation($composer2, "CC(remember):TimerScreen.kt#9igjgp");
                            it$iv4 = $composer2.rememberedValue();
                            if (it$iv4 == Composer.Companion.getEmpty()) {
                                minutes$delegate2 = minutes$delegate5;
                                value$iv13 = (Function1) new Function1<Integer, Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$6$2$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                        invoke(((Number) p1).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(int it) {
                                        minutes$delegate2.setIntValue(it);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv13);
                            } else {
                                minutes$delegate2 = minutes$delegate5;
                                value$iv13 = it$iv4;
                            }
                            $composer2.endReplaceGroup();
                            minutes$delegate3 = minutes$delegate2;
                            TimeField(colors, minutes3, iTimerScreen$lambda$12, 59, modifierWeight$default12, (Function1) value$iv13, $composer2, ($dirty2 & 14) | 199680);
                            String seconds3 = t.getSeconds();
                            int iTimerScreen$lambda$15 = TimerScreen$lambda$13(seconds$delegate2);
                            Modifier modifierWeight$default13 = RowScope.weight$default($this$TimerScreen_u24lambda_u2448_u24lambda_u2444, Modifier.Companion, 1.0f, false, 2, (Object) null);
                            $composer2.startReplaceGroup(-1193496259);
                            ComposerKt.sourceInformation($composer2, "CC(remember):TimerScreen.kt#9igjgp");
                            it$iv5 = $composer2.rememberedValue();
                            if (it$iv5 == Composer.Companion.getEmpty()) {
                                seconds$delegate = seconds$delegate2;
                                value$iv14 = (Function1) new Function1<Integer, Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$6$3$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                        invoke(((Number) p1).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(int it) {
                                        seconds$delegate.setIntValue(it);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv14);
                            } else {
                                seconds$delegate = seconds$delegate2;
                                value$iv14 = it$iv5;
                            }
                            $composer2.endReplaceGroup();
                            TimeField(colors, seconds3, iTimerScreen$lambda$15, 59, modifierWeight$default13, (Function1) value$iv14, $composer2, ($dirty2 & 14) | 199680);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            $composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer2, 6);
                            Modifier modifier$iv11 = ScrollKt.horizontalScroll$default(Modifier.Companion, ScrollKt.rememberScrollState(0, $composer2, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null);
                            Arrangement.Horizontal horizontalArrangement$iv7 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
                            ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                            Alignment.Vertical verticalAlignment$iv7 = Alignment.Companion.getTop();
                            measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv7, verticalAlignment$iv7, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                            int $changed$iv$iv11 = (48 << 3) & 112;
                            $i$f$Layout = 0;
                            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                            CompositionLocalMap localMap$iv$iv11 = $composer2.getCurrentCompositionLocalMap();
                            materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv11);
                            factory$iv$iv$iv9 = ComposeUiNode.Companion.getConstructor();
                            int $changed$iv$iv$iv11 = (($changed$iv$iv11 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, str18);
                            if (!($composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer2.startReusableNode();
                            if ($composer2.getInserting()) {
                                factory$iv$iv$iv10 = factory$iv$iv$iv9;
                                $composer2.createNode(factory$iv$iv$iv10);
                            } else {
                                factory$iv$iv$iv10 = factory$iv$iv$iv9;
                                $composer2.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv11, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 block$iv$iv$iv11 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                            }
                            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv11);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                            int i118 = ($changed$iv$iv$iv11 >> 6) & 14;
                            i = 0;
                            ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                            RowScope rowScope4 = RowScopeInstance.INSTANCE;
                            int i119 = ((48 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer2, 1656556525, "C:TimerScreen.kt#c0lho");
                            $composer2.startReplaceGroup(-1193488434);
                            ComposerKt.sourceInformation($composer2, "*232@10678L7,237@10954L179,229@10512L718");
                            $this$forEach$iv = PRESETS;
                            $i$f$forEach = 0;
                            while (r20.hasNext()) {
                                Iterable $this$forEach$iv4 = $this$forEach$iv;
                                value = ((Number) element$iv).intValue();
                                int $i$f$forEach5 = $i$f$forEach;
                                $i$f$forEach2 = TimerScreen$lambda$7(hours$delegate);
                                int i22 = i;
                                if ($i$f$forEach2 != value / 60) {
                                    on = false;
                                } else {
                                    on = false;
                                }
                                MeasurePolicy measurePolicy$iv13 = measurePolicy$iv2;
                                String str19 = value + " min";
                                if (on) {
                                    jM318getCream0d7_KjU = colors.m322getOnAccent0d7_KjU();
                                } else {
                                    jM318getCream0d7_KjU = colors.m318getCream0d7_KjU();
                                }
                                long j3 = jM318getCream0d7_KjU;
                                CompositionLocal this_$iv16 = DinoAppKt.getLocalBody();
                                int $i$f$Layout4 = $i$f$Layout;
                                Modifier materialized$iv$iv12 = materialized$iv$iv;
                                String str110 = str6;
                                ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, str110);
                                Object objConsume16 = $composer2.consume(this_$iv16);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                FontFamily fontFamily3 = (FontFamily) objConsume16;
                                long sp5 = TextUnitKt.getSp(13);
                                Modifier modifierClip3 = ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(99)));
                                if (on) {
                                    jM323getPanel0d7_KjU = colors.m317getAccent0d7_KjU();
                                } else {
                                    jM323getPanel0d7_KjU = colors.m323getPanel0d7_KjU();
                                }
                                Modifier modifier6 = BackgroundKt.background-bw27NRU$default(modifierClip3, jM323getPanel0d7_KjU, (Shape) null, 2, (Object) null);
                                $composer2.startReplaceGroup(623504127);
                                String str111 = str8;
                                ComposerKt.sourceInformation($composer2, str111);
                                invalid$iv = $composer2.changed(value);
                                value$iv15 = $composer2.rememberedValue();
                                if (invalid$iv) {
                                }
                                minutes$delegate4 = minutes$delegate3;
                                value$iv15 = (Function0) new Function0<Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$7$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m417invoke();
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m417invoke() {
                                        hours$delegate.setIntValue(value / 60);
                                        minutes$delegate4.setIntValue(value % 60);
                                        seconds$delegate.setIntValue(0);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv15);
                                $composer2.endReplaceGroup();
                                TextKt.Text--4IGK_g(str19, PaddingKt.padding-VpY3zN4(ClickableKt.clickable-XHw0xAI$default(modifier6, false, (String) null, (Role) null, (Function0) value$iv15, 7, (Object) null), Dp.constructor-impl(12), Dp.constructor-impl(8)), j3, sp5, (FontStyle) null, (FontWeight) null, fontFamily3, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3072, 0, 130992);
                                str6 = str110;
                                str8 = str111;
                                minutes$delegate3 = minutes$delegate4;
                                $this$forEach$iv = $this$forEach$iv4;
                                $i$f$forEach = $i$f$forEach5;
                                i = i22;
                                measurePolicy$iv2 = measurePolicy$iv13;
                                $i$f$Layout = $i$f$Layout4;
                                materialized$iv$iv = materialized$iv$iv12;
                                compositeKeyHash$iv$iv4 = compositeKeyHash$iv$iv4;
                            }
                            str3 = str8;
                            minutes$delegate = minutes$delegate3;
                            str7 = str6;
                            $composer2.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            $composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                        } else {
                            str5 = str2;
                        }
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv10);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv11, ComposeUiNode.Companion.getSetModifier());
                        int i1110 = ($changed$iv$iv$iv10 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        int i1111 = ((54 >> 6) & 112) | 6;
                        RowScope $this$TimerScreen_u24lambda_u2448_u24lambda_u2445 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer2, 1656082349, "C221@9975L14,221@9916L73,222@10069L16,222@10006L79,223@10165L16,223@10102L79:TimerScreen.kt#c0lho");
                        String hours4 = t.getHours();
                        int iTimerScreen$lambda$16 = TimerScreen$lambda$7(hours$delegate2);
                        Modifier modifierWeight$default14 = RowScope.weight$default($this$TimerScreen_u24lambda_u2448_u24lambda_u2445, Modifier.Companion, 1.0f, false, 2, (Object) null);
                        $composer2.startReplaceGroup(-1193502341);
                        ComposerKt.sourceInformation($composer2, "CC(remember):TimerScreen.kt#9igjgp");
                        value$iv12 = $composer2.rememberedValue();
                        if (value$iv12 == Composer.Companion.getEmpty()) {
                            hours$delegate = hours$delegate2;
                            value$iv12 = (Function1) new Function1<Integer, Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$6$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                    invoke(((Number) p1).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(int it) {
                                    hours$delegate.setIntValue(it);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv12);
                        } else {
                            hours$delegate = hours$delegate2;
                        }
                        $composer2.endReplaceGroup();
                        String str112 = str5;
                        str6 = "CC:CompositionLocal.kt#9igjgp";
                        TimeField(colors, hours4, iTimerScreen$lambda$16, 23, modifierWeight$default14, (Function1) value$iv12, $composer2, ($dirty2 & 14) | 199680);
                        String minutes4 = t.getMinutes();
                        int iTimerScreen$lambda$17 = TimerScreen$lambda$10(minutes$delegate5);
                        Modifier modifierWeight$default15 = RowScope.weight$default($this$TimerScreen_u24lambda_u2448_u24lambda_u2445, Modifier.Companion, 1.0f, false, 2, (Object) null);
                        $composer2.startReplaceGroup(-1193499331);
                        ComposerKt.sourceInformation($composer2, "CC(remember):TimerScreen.kt#9igjgp");
                        it$iv4 = $composer2.rememberedValue();
                        if (it$iv4 == Composer.Companion.getEmpty()) {
                            minutes$delegate2 = minutes$delegate5;
                            value$iv13 = (Function1) new Function1<Integer, Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$6$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                    invoke(((Number) p1).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(int it) {
                                    minutes$delegate2.setIntValue(it);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv13);
                        } else {
                            minutes$delegate2 = minutes$delegate5;
                            value$iv13 = it$iv4;
                        }
                        $composer2.endReplaceGroup();
                        minutes$delegate3 = minutes$delegate2;
                        TimeField(colors, minutes4, iTimerScreen$lambda$17, 59, modifierWeight$default15, (Function1) value$iv13, $composer2, ($dirty2 & 14) | 199680);
                        String seconds4 = t.getSeconds();
                        int iTimerScreen$lambda$18 = TimerScreen$lambda$13(seconds$delegate2);
                        Modifier modifierWeight$default16 = RowScope.weight$default($this$TimerScreen_u24lambda_u2448_u24lambda_u2445, Modifier.Companion, 1.0f, false, 2, (Object) null);
                        $composer2.startReplaceGroup(-1193496259);
                        ComposerKt.sourceInformation($composer2, "CC(remember):TimerScreen.kt#9igjgp");
                        it$iv5 = $composer2.rememberedValue();
                        if (it$iv5 == Composer.Companion.getEmpty()) {
                            seconds$delegate = seconds$delegate2;
                            value$iv14 = (Function1) new Function1<Integer, Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$6$3$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                    invoke(((Number) p1).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(int it) {
                                    seconds$delegate.setIntValue(it);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv14);
                        } else {
                            seconds$delegate = seconds$delegate2;
                            value$iv14 = it$iv5;
                        }
                        $composer2.endReplaceGroup();
                        TimeField(colors, seconds4, iTimerScreen$lambda$18, 59, modifierWeight$default16, (Function1) value$iv14, $composer2, ($dirty2 & 14) | 199680);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer2, 6);
                        Modifier modifier$iv12 = ScrollKt.horizontalScroll$default(Modifier.Companion, ScrollKt.rememberScrollState(0, $composer2, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null);
                        Arrangement.Horizontal horizontalArrangement$iv8 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
                        ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        Alignment.Vertical verticalAlignment$iv8 = Alignment.Companion.getTop();
                        measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv8, verticalAlignment$iv8, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                        int $changed$iv$iv12 = (48 << 3) & 112;
                        $i$f$Layout = 0;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                        CompositionLocalMap localMap$iv$iv12 = $composer2.getCurrentCompositionLocalMap();
                        materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv12);
                        factory$iv$iv$iv9 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv12 = (($changed$iv$iv12 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -692256719, str112);
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            factory$iv$iv$iv10 = factory$iv$iv$iv9;
                            $composer2.createNode(factory$iv$iv$iv10);
                        } else {
                            factory$iv$iv$iv10 = factory$iv$iv$iv9;
                            $composer2.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv12, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv12 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv12);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                        int i1112 = ($changed$iv$iv$iv12 >> 6) & 14;
                        i = 0;
                        ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        RowScope rowScope5 = RowScopeInstance.INSTANCE;
                        int i1113 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, 1656556525, "C:TimerScreen.kt#c0lho");
                        $composer2.startReplaceGroup(-1193488434);
                        ComposerKt.sourceInformation($composer2, "*232@10678L7,237@10954L179,229@10512L718");
                        $this$forEach$iv = PRESETS;
                        $i$f$forEach = 0;
                        while (r20.hasNext()) {
                            Iterable $this$forEach$iv5 = $this$forEach$iv;
                            value = ((Number) element$iv).intValue();
                            int $i$f$forEach6 = $i$f$forEach;
                            $i$f$forEach2 = TimerScreen$lambda$7(hours$delegate);
                            int i23 = i;
                            if ($i$f$forEach2 != value / 60) {
                                on = false;
                            } else {
                                on = false;
                            }
                            MeasurePolicy measurePolicy$iv14 = measurePolicy$iv2;
                            String str113 = value + " min";
                            if (on) {
                                jM318getCream0d7_KjU = colors.m322getOnAccent0d7_KjU();
                            } else {
                                jM318getCream0d7_KjU = colors.m318getCream0d7_KjU();
                            }
                            long j4 = jM318getCream0d7_KjU;
                            CompositionLocal this_$iv17 = DinoAppKt.getLocalBody();
                            int $i$f$Layout5 = $i$f$Layout;
                            Modifier materialized$iv$iv13 = materialized$iv$iv;
                            String str114 = str6;
                            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, str114);
                            Object objConsume17 = $composer2.consume(this_$iv17);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            FontFamily fontFamily4 = (FontFamily) objConsume17;
                            long sp6 = TextUnitKt.getSp(13);
                            Modifier modifierClip4 = ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(99)));
                            if (on) {
                                jM323getPanel0d7_KjU = colors.m317getAccent0d7_KjU();
                            } else {
                                jM323getPanel0d7_KjU = colors.m323getPanel0d7_KjU();
                            }
                            Modifier modifier7 = BackgroundKt.background-bw27NRU$default(modifierClip4, jM323getPanel0d7_KjU, (Shape) null, 2, (Object) null);
                            $composer2.startReplaceGroup(623504127);
                            String str115 = str8;
                            ComposerKt.sourceInformation($composer2, str115);
                            invalid$iv = $composer2.changed(value);
                            value$iv15 = $composer2.rememberedValue();
                            if (invalid$iv) {
                            }
                            minutes$delegate4 = minutes$delegate3;
                            value$iv15 = (Function0) new Function0<Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$7$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m417invoke();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m417invoke() {
                                    hours$delegate.setIntValue(value / 60);
                                    minutes$delegate4.setIntValue(value % 60);
                                    seconds$delegate.setIntValue(0);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv15);
                            $composer2.endReplaceGroup();
                            TextKt.Text--4IGK_g(str113, PaddingKt.padding-VpY3zN4(ClickableKt.clickable-XHw0xAI$default(modifier7, false, (String) null, (Role) null, (Function0) value$iv15, 7, (Object) null), Dp.constructor-impl(12), Dp.constructor-impl(8)), j4, sp6, (FontStyle) null, (FontWeight) null, fontFamily4, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3072, 0, 130992);
                            str6 = str114;
                            str8 = str115;
                            minutes$delegate3 = minutes$delegate4;
                            $this$forEach$iv = $this$forEach$iv5;
                            $i$f$forEach = $i$f$forEach6;
                            i = i23;
                            measurePolicy$iv2 = measurePolicy$iv14;
                            $i$f$Layout = $i$f$Layout5;
                            materialized$iv$iv = materialized$iv$iv13;
                            compositeKeyHash$iv$iv4 = compositeKeyHash$iv$iv4;
                        }
                        str3 = str8;
                        minutes$delegate = minutes$delegate3;
                        str7 = str6;
                        $composer2.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                    } else {
                        str3 = "CC(remember):TimerScreen.kt#9igjgp";
                        seconds$delegate = seconds$delegate2;
                        minutes$delegate = minutes$delegate5;
                        hours$delegate = hours$delegate2;
                    }
                    $composer2.endReplaceGroup();
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer2, 6);
                    String titleLabel2 = t.getTitleLabel();
                    long jM321getMuted0d7_KjU9 = colors.m321getMuted0d7_KjU();
                    CompositionLocal this_$iv18 = DinoAppKt.getLocalBody();
                    ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, str7);
                    Object objConsume18 = $composer2.consume(this_$iv18);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    TextKt.Text--4IGK_g(titleLabel2, (Modifier) null, jM321getMuted0d7_KjU9, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume18, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3072, 0, 130994);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer2, 6);
                    String strTimerScreen$lambda$17 = TimerScreen$lambda$16(title$delegate2);
                    String titlePh2 = t.getTitlePh();
                    $composer2.startReplaceGroup(-1561724314);
                    ComposerKt.sourceInformation($composer2, str3);
                    it$iv2 = $composer2.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        title$delegate = title$delegate2;
                        value$iv10 = new Function1<String, Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$8$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                invoke((String) p1);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(String it) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                title$delegate.setValue(kotlin.text.StringsKt.take(it, 120));
                            }
                        };
                        $composer2.updateRememberedValue(value$iv10);
                    } else {
                        title$delegate = title$delegate2;
                        value$iv10 = it$iv2;
                    }
                    $composer2.endReplaceGroup();
                    final MutableState<String> title$delegate4 = title$delegate;
                    str4 = str7;
                    TimerField(colors, strTimerScreen$lambda$17, titlePh2, 0, (Function1) value$iv10, $composer2, ($dirty2 & 14) | 24576, 8);
                    $composer2.startReplaceGroup(-1561722981);
                    ComposerKt.sourceInformation($composer2, "252@11569L30,253@11675L7,253@11612L89,254@11714L29,255@11794L24,255@11756L62");
                    if (Intrinsics.areEqual(TimerScreen$lambda$4(kind$delegate), "temporizador")) {
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer2, 6);
                        String noteLabel2 = t.getNoteLabel();
                        long jM321getMuted0d7_KjU10 = colors.m321getMuted0d7_KjU();
                        CompositionLocal this_$iv19 = DinoAppKt.getLocalBody();
                        ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, str4);
                        Object objConsume19 = $composer2.consume(this_$iv19);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        TextKt.Text--4IGK_g(noteLabel2, (Modifier) null, jM321getMuted0d7_KjU10, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume19, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3072, 0, 130994);
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer2, 6);
                        String strTimerScreen$lambda$110 = TimerScreen$lambda$19(note$delegate2);
                        String notePh2 = t.getNotePh();
                        $composer2.startReplaceGroup(-1561714714);
                        ComposerKt.sourceInformation($composer2, str3);
                        it$iv3 = $composer2.rememberedValue();
                        if (it$iv3 == Composer.Companion.getEmpty()) {
                            note$delegate = note$delegate2;
                            value$iv11 = new Function1<String, Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$9$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                    invoke((String) p1);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(String it) {
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    note$delegate.setValue(kotlin.text.StringsKt.take(it, DonateClient.MINIMO));
                                }
                            };
                            $composer2.updateRememberedValue(value$iv11);
                        } else {
                            note$delegate = note$delegate2;
                            value$iv11 = it$iv3;
                        }
                        $composer2.endReplaceGroup();
                        TimerField(colors, strTimerScreen$lambda$110, notePh2, 2, (Function1) value$iv11, $composer2, ($dirty2 & 14) | 27648, 0);
                    } else {
                        note$delegate = note$delegate2;
                    }
                    $composer2.endReplaceGroup();
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), $composer2, 6);
                    final MutableIntState mutableIntState4 = hours$delegate;
                    final MutableIntState mutableIntState5 = minutes$delegate;
                    final MutableIntState mutableIntState6 = seconds$delegate;
                    final MutableState<String> mutableState3 = kind$delegate;
                    final MutableState<String> mutableState4 = note$delegate;
                    TimerBtn(colors, t.getStart(), true, !TimerScreen$lambda$25(busy$delegate), false, new Function0<Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$10
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m409invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m409invoke() {
                            final int total = (TimerScreenKt.TimerScreen$lambda$7(mutableIntState4) * 3600) + (TimerScreenKt.TimerScreen$lambda$10(mutableIntState5) * 60) + TimerScreenKt.TimerScreen$lambda$13(mutableIntState6);
                            if (!Intrinsics.areEqual(TimerScreenKt.TimerScreen$lambda$4(mutableState3), "temporizador") || total >= 1) {
                                CoroutineScope coroutineScope = scope;
                                MutableState<Boolean> mutableState5 = busy$delegate;
                                MutableState<String> mutableState6 = error$delegate;
                                TimerTexts timerTexts = t;
                                Context context2 = context;
                                MutableState<JSONObject> mutableState7 = item$delegate;
                                final Context context3 = context;
                                final MutableState<String> mutableState8 = mutableState3;
                                final MutableState<String> mutableState9 = title$delegate4;
                                final MutableState<String> mutableState10 = mutableState4;
                                TimerScreenKt.TimerScreen$act(coroutineScope, mutableState5, mutableState6, timerTexts, context2, mutableState7, new Function0<Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$10.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke() throws Throwable {
                                        m410invoke();
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m410invoke() throws Throwable {
                                        TimerStore.INSTANCE.start(context3, TimerScreenKt.TimerScreen$lambda$4(mutableState8), total, TimerScreenKt.TimerScreen$lambda$16(mutableState9), Intrinsics.areEqual(TimerScreenKt.TimerScreen$lambda$4(mutableState8), "temporizador") ? TimerScreenKt.TimerScreen$lambda$19(mutableState10) : "");
                                    }
                                });
                                return;
                            }
                            error$delegate.setValue(t.getNeedTime());
                        }
                    }, $composer2, ($dirty2 & 14) | 384, 16);
                    $composer2.startReplaceGroup(-1561699015);
                    ComposerKt.sourceInformation($composer2, "269@12373L7,269@12318L123");
                    if (!kotlin.text.StringsKt.isBlank(TimerScreen$lambda$22(error$delegate))) {
                        String strTimerScreen$lambda$24 = TimerScreen$lambda$22(error$delegate);
                        long jM319getHot0d7_KjU3 = colors.m319getHot0d7_KjU();
                        CompositionLocal this_$iv110 = DinoAppKt.getLocalBody();
                        ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, str4);
                        Object objConsume110 = $composer2.consume(this_$iv110);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        TextKt.Text--4IGK_g(strTimerScreen$lambda$24, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(10), 0.0f, 0.0f, 13, (Object) null), jM319getHot0d7_KjU3, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume110, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3120, 0, 130992);
                    }
                    $composer2.endReplaceGroup();
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), $composer2, 6);
                    $composer2.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv8.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv8));
            $this$Layout_u24lambda_u240$iv$iv8.apply(Integer.valueOf(compositeKeyHash$iv$iv8), block$iv$iv$iv2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
            int i24 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScope rowScope6 = RowScopeInstance.INSTANCE;
            int i25 = ((390 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1650912634, "C124@4695L282,133@5101L7,130@4990L277:TimerScreen.kt#c0lho");
            Modifier modifier$iv13 = ClickableKt.clickable-XHw0xAI$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(42)), RoundedCornerShapeKt.getCircleShape()), colors.m323getPanel0d7_KjU(), (Shape) null, 2, (Object) null), false, (String) null, (Role) null, function0, 7, (Object) null);
            Alignment contentAlignment$iv3 = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv15 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
            int $changed$iv$iv13 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv13 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv14 = ComposedModifierKt.materializeModifier($composer2, modifier$iv13);
            factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv13 = (($changed$iv$iv13 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv5 = factory$iv$iv$iv4;
                $composer2.createNode(factory$iv$iv$iv5);
            } else {
                factory$iv$iv$iv5 = factory$iv$iv$iv4;
                $composer2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv15, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv13, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv13 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv13);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv14, ComposeUiNode.Companion.getSetModifier());
            int i26 = ($changed$iv$iv$iv13 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScope boxScope3 = BoxScopeInstance.INSTANCE;
            int i27 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 2142743826, "C128@4894L69:TimerScreen.kt#c0lho");
            IconKt.Icon-ww6aTOc(ArrowBackKt.getArrowBack(Icons.AutoMirrored.Rounded.INSTANCE), (String) null, (Modifier) null, colors.m318getCream0d7_KjU(), $composer2, 48, 4);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            String title2 = t.getTitle();
            long jM318getCream0d7_KjU4 = colors.m318getCream0d7_KjU();
            CompositionLocal this_$iv20 = DinoAppKt.getLocalDisplay();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume20 = $composer2.consume(this_$iv20);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            TextKt.Text--4IGK_g(title2, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(10), 0.0f, 0.0f, 0.0f, 14, (Object) null), jM318getCream0d7_KjU4, TextUnitKt.getSp(24), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume20, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 199728, 0, 130960);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            DeviceIdBannerKt.DeviceIdBanner(colors, $composer2, $dirty2 & 14);
            $composer2.startReplaceGroup(-1561918027);
            ComposerKt.sourceInformation($composer2, "152@6069L7,149@5925L273,156@6222L13,157@6248L2098,202@8586L30,203@8629L174,206@8816L30,207@8859L90,208@9023L7,208@8962L145,209@9199L7,209@9144L81");
            if (live != null) {
                countdown = Intrinsics.areEqual(live.optString("tipo"), "temporizador");
                paused = live.optBoolean("pausado");
                duration = RangesKt.coerceAtLeast(live.optDouble("duracion"), 1.0d);
                shownElapsed = live.optDouble("transcurrido");
                if (countdown) {
                    dCoerceAtLeast = RangesKt.coerceAtLeast(live.optDouble("restante"), 0.0d);
                } else {
                    dCoerceAtLeast = shownElapsed;
                }
                secondsShown = dCoerceAtLeast;
                if (countdown) {
                    fCoerceIn = RangesKt.coerceIn((float) (secondsShown / duration), 0.0f, 1.0f);
                } else {
                    fCoerceIn = (float) ((shownElapsed % 60.0d) / 60.0d);
                }
                final float progress2 = fCoerceIn;
                if (countdown) {
                    ending = false;
                } else {
                    ending = false;
                }
                if (countdown) {
                    stopwatch = t.getCountdown();
                } else {
                    stopwatch = t.getStopwatch();
                }
                long jM321getMuted0d7_KjU11 = colors.m321getMuted0d7_KjU();
                CompositionLocal this_$iv21 = DinoAppKt.getLocalBody();
                ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume21 = $composer2.consume(this_$iv21);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                TextKt.Text--4IGK_g(stopwatch, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(8), 0.0f, Dp.constructor-impl(12), 5, (Object) null), jM321getMuted0d7_KjU11, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume21, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3120, 0, 130992);
                land = LayoutKt.isLandscape($composer2, 0);
                Modifier modifier$iv14 = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(8), 1, (Object) null);
                Alignment contentAlignment$iv4 = Alignment.Companion.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv16 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv4, false);
                int $changed$iv$iv14 = (54 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv5 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap localMap$iv$iv14 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv15 = ComposedModifierKt.materializeModifier($composer2, modifier$iv14);
                factory$iv$iv$iv11 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv14 = (($changed$iv$iv14 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    factory$iv$iv$iv12 = factory$iv$iv$iv11;
                    $composer2.createNode(factory$iv$iv$iv12);
                } else {
                    factory$iv$iv$iv12 = factory$iv$iv$iv11;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv16, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv14, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv14 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), block$iv$iv$iv14);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv15, ComposeUiNode.Companion.getSetModifier());
                int i120 = ($changed$iv$iv$iv14 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScope boxScope4 = BoxScopeInstance.INSTANCE;
                int i121 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 1652604831, "C158@6409L1014,158@6357L1066,180@7440L892:TimerScreen.kt#c0lho");
                Modifier modifier8 = Modifier.Companion;
                if (land) {
                    f = Dp.constructor-impl(150);
                } else {
                    f = Dp.constructor-impl(220);
                }
                Modifier modifier9 = SizeKt.size-3ABfNKs(modifier8, f);
                $composer2.startReplaceGroup(-1193615453);
                ComposerKt.sourceInformation($composer2, "CC(remember):TimerScreen.kt#9igjgp");
                if (($dirty2 & 14) == 4) {
                    z = true;
                } else {
                    z = false;
                }
                invalid$iv2 = z | $composer2.changed(ending) | $composer2.changed(progress2);
                Object it$iv14 = $composer2.rememberedValue();
                if (invalid$iv2) {
                }
                value$iv16 = (Function1) new Function1<DrawScope, Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$2$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                        invoke((DrawScope) p1);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(DrawScope $this$Canvas) {
                        Intrinsics.checkNotNullParameter($this$Canvas, "$this$Canvas");
                        float stroke = $this$Canvas.toPx-0680j_4(Dp.constructor-impl(14));
                        float inset = stroke / 2;
                        DrawScope.drawArc-yD3GUKo$default($this$Canvas, colors.m323getPanel0d7_KjU(), -90.0f, 360.0f, false, OffsetKt.Offset(inset, inset), androidx.compose.ui.geometry.SizeKt.Size(Size.getWidth-impl($this$Canvas.getSize-NH-jbRc()) - stroke, Size.getHeight-impl($this$Canvas.getSize-NH-jbRc()) - stroke), 0.0f, new Stroke(stroke, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), 0, (PathEffect) null, 26, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 832, (Object) null);
                        DrawScope.drawArc-yD3GUKo$default($this$Canvas, ending ? colors.m319getHot0d7_KjU() : colors.m317getAccent0d7_KjU(), -90.0f, progress2 * 360.0f, false, OffsetKt.Offset(inset, inset), androidx.compose.ui.geometry.SizeKt.Size(Size.getWidth-impl($this$Canvas.getSize-NH-jbRc()) - stroke, Size.getHeight-impl($this$Canvas.getSize-NH-jbRc()) - stroke), 0.0f, new Stroke(stroke, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), 0, (PathEffect) null, 26, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 832, (Object) null);
                    }
                };
                $composer2.updateRememberedValue(value$iv16);
                $composer2.endReplaceGroup();
                CanvasKt.Canvas(modifier9, (Function1) value$iv16, $composer2, 0);
                Alignment.Horizontal horizontalAlignment$iv3 = Alignment.Companion.getCenterHorizontally();
                ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                Modifier modifier$iv15 = Modifier.Companion;
                Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                MeasurePolicy measurePolicy$iv17 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv15 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv6 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap localMap$iv$iv15 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv16 = ComposedModifierKt.materializeModifier($composer2, modifier$iv15);
                factory$iv$iv$iv13 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv15 = (($changed$iv$iv15 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    factory$iv$iv$iv14 = factory$iv$iv$iv13;
                    $composer2.createNode(factory$iv$iv$iv14);
                } else {
                    factory$iv$iv$iv14 = factory$iv$iv$iv13;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv6 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv17, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv15, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv15 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv6.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), block$iv$iv$iv15);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv16, ComposeUiNode.Companion.getSetModifier());
                int i122 = ($changed$iv$iv$iv15 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
                int i123 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 2145372254, "C184@7708L7,181@7521L259,190@7970L7,187@7801L299:TimerScreen.kt#c0lho");
                if (paused) {
                    elapsed = t.getPaused();
                } else if (countdown) {
                    elapsed = t.getLeft();
                } else {
                    elapsed = t.getElapsed();
                }
                String str20 = elapsed;
                long jM321getMuted0d7_KjU12 = colors.m321getMuted0d7_KjU();
                CompositionLocal this_$iv22 = DinoAppKt.getLocalBody();
                ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume22 = $composer2.consume(this_$iv22);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                TextKt.Text--4IGK_g(str20, (Modifier) null, jM321getMuted0d7_KjU12, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume22, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3072, 0, 130994);
                String strClock2 = TimerStore.INSTANCE.clock(secondsShown, countdown);
                long jM318getCream0d7_KjU5 = colors.m318getCream0d7_KjU();
                CompositionLocal this_$iv23 = DinoAppKt.getLocalDisplay();
                ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume23 = $composer2.consume(this_$iv23);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                TextKt.Text--4IGK_g(strClock2, (Modifier) null, jM318getCream0d7_KjU5, TextUnitKt.getSp(40), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume23, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 199680, 0, 130962);
                $composer2.startReplaceGroup(623413485);
                ComposerKt.sourceInformation($composer2, "195@8266L7,195@8190L102");
                strOptString = live.optString("titulo");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                if (!kotlin.text.StringsKt.isBlank(strOptString)) {
                    String strOptString6 = live.optString("titulo");
                    long jM321getMuted0d7_KjU13 = colors.m321getMuted0d7_KjU();
                    CompositionLocal this_$iv24 = DinoAppKt.getLocalBody();
                    ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume24 = $composer2.consume(this_$iv24);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    long sp7 = TextUnitKt.getSp(14);
                    Intrinsics.checkNotNull(strOptString6);
                    TextKt.Text--4IGK_g(strOptString6, (Modifier) null, jM321getMuted0d7_KjU13, sp7, (FontStyle) null, (FontWeight) null, (FontFamily) objConsume24, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3072, 0, 130994);
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.startReplaceGroup(-1561824444);
                ComposerKt.sourceInformation($composer2, "200@8492L7,200@8418L141");
                strOptString2 = live.optString("nota");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                if (!kotlin.text.StringsKt.isBlank(strOptString2)) {
                    String strOptString7 = live.optString("nota");
                    long jM321getMuted0d7_KjU14 = colors.m321getMuted0d7_KjU();
                    CompositionLocal this_$iv25 = DinoAppKt.getLocalBody();
                    i2 = 2023513938;
                    ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume25 = $composer2.consume(this_$iv25);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    long sp8 = TextUnitKt.getSp(14);
                    Modifier modifier10 = PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(8), 0.0f, 0.0f, 13, (Object) null);
                    Intrinsics.checkNotNull(strOptString7);
                    TextKt.Text--4IGK_g(strOptString7, modifier10, jM321getMuted0d7_KjU14, sp8, (FontStyle) null, (FontWeight) null, (FontFamily) objConsume25, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3120, 0, 130992);
                } else {
                    i2 = 2023513938;
                }
                $composer2.endReplaceGroup();
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), $composer2, 6);
                if (paused) {
                    pause = t.getResume();
                } else {
                    pause = t.getPause();
                }
                i3 = i2;
                TimerBtn(colors, pause, true, !TimerScreen$lambda$25(busy$delegate), false, new Function0<Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m411invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m411invoke() {
                        CoroutineScope coroutineScope = scope;
                        MutableState<Boolean> mutableState5 = busy$delegate;
                        MutableState<String> mutableState6 = error$delegate;
                        TimerTexts timerTexts = t;
                        Context context2 = context;
                        MutableState<JSONObject> mutableState7 = item$delegate;
                        final boolean z2 = paused;
                        final Context context3 = context;
                        TimerScreenKt.TimerScreen$act(coroutineScope, mutableState5, mutableState6, timerTexts, context2, mutableState7, new Function0<Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$3.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            public /* bridge */ /* synthetic */ Object invoke() {
                                m412invoke();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m412invoke() {
                                if (z2) {
                                    TimerStore.INSTANCE.resume(context3);
                                } else {
                                    TimerStore.INSTANCE.pause(context3);
                                }
                            }
                        });
                    }
                }, $composer2, ($dirty2 & 14) | 384, 16);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer2, 6);
                TimerBtn(colors, t.getStop(), false, !TimerScreen$lambda$25(busy$delegate), true, new Function0<Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m413invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m413invoke() {
                        CoroutineScope coroutineScope = scope;
                        MutableState<Boolean> mutableState5 = busy$delegate;
                        MutableState<String> mutableState6 = error$delegate;
                        TimerTexts timerTexts = t;
                        Context context2 = context;
                        MutableState<JSONObject> mutableState7 = item$delegate;
                        final Context context3 = context;
                        TimerScreenKt.TimerScreen$act(coroutineScope, mutableState5, mutableState6, timerTexts, context2, mutableState7, new Function0<Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$4.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            public /* bridge */ /* synthetic */ Object invoke() {
                                m414invoke();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m414invoke() {
                                TimerStore.INSTANCE.stop(context3);
                            }
                        });
                    }
                }, $composer2, ($dirty2 & 14) | 24960, 0);
                String onlyOne2 = t.getOnlyOne();
                long jM321getMuted0d7_KjU15 = colors.m321getMuted0d7_KjU();
                CompositionLocal this_$iv26 = DinoAppKt.getLocalBody();
                ComposerKt.sourceInformationMarkerStart($composer2, i3, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume26 = $composer2.consume(this_$iv26);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                TextKt.Text--4IGK_g(onlyOne2, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(12), 0.0f, Dp.constructor-impl(18), 5, (Object) null), jM321getMuted0d7_KjU15, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume26, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3120, 0, 130992);
                if (!kotlin.text.StringsKt.isBlank(TimerScreen$lambda$22(error$delegate))) {
                    String strTimerScreen$lambda$25 = TimerScreen$lambda$22(error$delegate);
                    long jM319getHot0d7_KjU4 = colors.m319getHot0d7_KjU();
                    CompositionLocal this_$iv27 = DinoAppKt.getLocalBody();
                    ComposerKt.sourceInformationMarkerStart($composer2, i3, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume27 = $composer2.consume(this_$iv27);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    TextKt.Text--4IGK_g(strTimerScreen$lambda$25, (Modifier) null, jM319getHot0d7_KjU4, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume27, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3072, 0, 130994);
                }
                $composer2.endReplaceGroup();
                $composer2.endReplaceGroup();
            } else {
                $composer2.endReplaceGroup();
                String note2 = t.getNote();
                long jM321getMuted0d7_KjU16 = colors.m321getMuted0d7_KjU();
                CompositionLocal this_$iv111 = DinoAppKt.getLocalBody();
                ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume111 = $composer2.consume(this_$iv111);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                TextKt.Text--4IGK_g(note2, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, 0.0f, Dp.constructor-impl(14), 7, (Object) null), jM321getMuted0d7_KjU16, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume111, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3120, 0, 130992);
                Modifier modifier$iv16 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                Arrangement.Horizontal horizontalArrangement$iv9 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
                ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                Alignment.Vertical verticalAlignment$iv9 = Alignment.Companion.getTop();
                MeasurePolicy measurePolicy$iv18 = RowKt.rowMeasurePolicy(horizontalArrangement$iv9, verticalAlignment$iv9, $composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                int $changed$iv$iv16 = (54 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap localMap$iv$iv16 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv17 = ComposedModifierKt.materializeModifier($composer2, modifier$iv16);
                factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv16 = (($changed$iv$iv16 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    factory$iv$iv$iv7 = factory$iv$iv$iv6;
                    $composer2.createNode(factory$iv$iv$iv7);
                } else {
                    factory$iv$iv$iv7 = factory$iv$iv$iv6;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv18, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv16, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv16 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    str = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv17, ComposeUiNode.Companion.getSetModifier());
                    int i1114 = ($changed$iv$iv$iv16 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    int i1115 = ((54 >> 6) & 112) | 6;
                    RowScope $this$TimerScreen_u24lambda_u2448_u24lambda_u24310 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1655671909, "C215@9579L25,215@9504L100,216@9690L23,216@9617L96:TimerScreen.kt#c0lho");
                    String countdown4 = t.getCountdown();
                    boolean zAreEqual5 = Intrinsics.areEqual(TimerScreen$lambda$4(kind$delegate2), "temporizador");
                    Modifier modifierWeight$default17 = RowScope.weight$default($this$TimerScreen_u24lambda_u2448_u24lambda_u24310, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    $composer2.startReplaceGroup(-1193515002);
                    ComposerKt.sourceInformation($composer2, "CC(remember):TimerScreen.kt#9igjgp");
                    value$iv8 = $composer2.rememberedValue();
                    if (value$iv8 == Composer.Companion.getEmpty()) {
                        kind$delegate = kind$delegate2;
                        value$iv8 = (Function0) new Function0<Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$5$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            public /* bridge */ /* synthetic */ Object invoke() {
                                m415invoke();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m415invoke() {
                                kind$delegate.setValue("temporizador");
                            }
                        };
                        $composer2.updateRememberedValue(value$iv8);
                    } else {
                        kind$delegate = kind$delegate2;
                    }
                    $composer2.endReplaceGroup();
                    str2 = str;
                    TimerSeg(colors, countdown4, zAreEqual5, modifierWeight$default17, (Function0) value$iv8, $composer2, ($dirty2 & 14) | 24576);
                    String stopwatch4 = t.getStopwatch();
                    boolean zAreEqual6 = Intrinsics.areEqual(TimerScreen$lambda$4(kind$delegate), "cronometro");
                    Modifier modifierWeight$default18 = RowScope.weight$default($this$TimerScreen_u24lambda_u2448_u24lambda_u24310, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    $composer2.startReplaceGroup(-1193511452);
                    ComposerKt.sourceInformation($composer2, "CC(remember):TimerScreen.kt#9igjgp");
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        value$iv9 = (Function0) new Function0<Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$5$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            public /* bridge */ /* synthetic */ Object invoke() {
                                m416invoke();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m416invoke() {
                                kind$delegate.setValue("cronometro");
                            }
                        };
                        $composer2.updateRememberedValue(value$iv9);
                    } else {
                        value$iv9 = it$iv;
                    }
                    $composer2.endReplaceGroup();
                    TimerSeg(colors, stopwatch4, zAreEqual6, modifierWeight$default18, (Function0) value$iv9, $composer2, ($dirty2 & 14) | 24576);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.startReplaceGroup(-1561779182);
                    ComposerKt.sourceInformation($composer2, "219@9774L30,220@9817L378,225@10208L30,226@10281L21,226@10251L1011");
                    if (Intrinsics.areEqual(TimerScreen$lambda$4(kind$delegate), "temporizador")) {
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), $composer2, 6);
                        Modifier modifier$iv17 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        Arrangement.Horizontal horizontalArrangement$iv10 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
                        ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        Alignment.Vertical verticalAlignment$iv10 = Alignment.Companion.getTop();
                        MeasurePolicy measurePolicy$iv19 = RowKt.rowMeasurePolicy(horizontalArrangement$iv10, verticalAlignment$iv10, $composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                        int $changed$iv$iv17 = (54 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                        CompositionLocalMap localMap$iv$iv17 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv18 = ComposedModifierKt.materializeModifier($composer2, modifier$iv17);
                        factory$iv$iv$iv8 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv17 = (($changed$iv$iv17 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -692256719, str2);
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            $composer2.createNode(factory$iv$iv$iv8);
                        } else {
                            $composer2.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv19, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv17, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv17 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                            str5 = str2;
                            if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                            }
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv18, ComposeUiNode.Companion.getSetModifier());
                            int i1116 = ($changed$iv$iv$iv17 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                            int i1117 = ((54 >> 6) & 112) | 6;
                            RowScope $this$TimerScreen_u24lambda_u2448_u24lambda_u2446 = RowScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart($composer2, 1656082349, "C221@9975L14,221@9916L73,222@10069L16,222@10006L79,223@10165L16,223@10102L79:TimerScreen.kt#c0lho");
                            String hours5 = t.getHours();
                            int iTimerScreen$lambda$19 = TimerScreen$lambda$7(hours$delegate2);
                            Modifier modifierWeight$default19 = RowScope.weight$default($this$TimerScreen_u24lambda_u2448_u24lambda_u2446, Modifier.Companion, 1.0f, false, 2, (Object) null);
                            $composer2.startReplaceGroup(-1193502341);
                            ComposerKt.sourceInformation($composer2, "CC(remember):TimerScreen.kt#9igjgp");
                            value$iv12 = $composer2.rememberedValue();
                            if (value$iv12 == Composer.Companion.getEmpty()) {
                                hours$delegate = hours$delegate2;
                                value$iv12 = (Function1) new Function1<Integer, Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$6$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                        invoke(((Number) p1).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(int it) {
                                        hours$delegate.setIntValue(it);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv12);
                            } else {
                                hours$delegate = hours$delegate2;
                            }
                            $composer2.endReplaceGroup();
                            String str116 = str5;
                            str6 = "CC:CompositionLocal.kt#9igjgp";
                            TimeField(colors, hours5, iTimerScreen$lambda$19, 23, modifierWeight$default19, (Function1) value$iv12, $composer2, ($dirty2 & 14) | 199680);
                            String minutes5 = t.getMinutes();
                            int iTimerScreen$lambda$110 = TimerScreen$lambda$10(minutes$delegate5);
                            Modifier modifierWeight$default110 = RowScope.weight$default($this$TimerScreen_u24lambda_u2448_u24lambda_u2446, Modifier.Companion, 1.0f, false, 2, (Object) null);
                            $composer2.startReplaceGroup(-1193499331);
                            ComposerKt.sourceInformation($composer2, "CC(remember):TimerScreen.kt#9igjgp");
                            it$iv4 = $composer2.rememberedValue();
                            if (it$iv4 == Composer.Companion.getEmpty()) {
                                minutes$delegate2 = minutes$delegate5;
                                value$iv13 = (Function1) new Function1<Integer, Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$6$2$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                        invoke(((Number) p1).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(int it) {
                                        minutes$delegate2.setIntValue(it);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv13);
                            } else {
                                minutes$delegate2 = minutes$delegate5;
                                value$iv13 = it$iv4;
                            }
                            $composer2.endReplaceGroup();
                            minutes$delegate3 = minutes$delegate2;
                            TimeField(colors, minutes5, iTimerScreen$lambda$110, 59, modifierWeight$default110, (Function1) value$iv13, $composer2, ($dirty2 & 14) | 199680);
                            String seconds5 = t.getSeconds();
                            int iTimerScreen$lambda$111 = TimerScreen$lambda$13(seconds$delegate2);
                            Modifier modifierWeight$default111 = RowScope.weight$default($this$TimerScreen_u24lambda_u2448_u24lambda_u2446, Modifier.Companion, 1.0f, false, 2, (Object) null);
                            $composer2.startReplaceGroup(-1193496259);
                            ComposerKt.sourceInformation($composer2, "CC(remember):TimerScreen.kt#9igjgp");
                            it$iv5 = $composer2.rememberedValue();
                            if (it$iv5 == Composer.Companion.getEmpty()) {
                                seconds$delegate = seconds$delegate2;
                                value$iv14 = (Function1) new Function1<Integer, Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$6$3$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                        invoke(((Number) p1).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(int it) {
                                        seconds$delegate.setIntValue(it);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv14);
                            } else {
                                seconds$delegate = seconds$delegate2;
                                value$iv14 = it$iv5;
                            }
                            $composer2.endReplaceGroup();
                            TimeField(colors, seconds5, iTimerScreen$lambda$111, 59, modifierWeight$default111, (Function1) value$iv14, $composer2, ($dirty2 & 14) | 199680);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            $composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer2, 6);
                            Modifier modifier$iv18 = ScrollKt.horizontalScroll$default(Modifier.Companion, ScrollKt.rememberScrollState(0, $composer2, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null);
                            Arrangement.Horizontal horizontalArrangement$iv11 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
                            ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                            Alignment.Vertical verticalAlignment$iv11 = Alignment.Companion.getTop();
                            measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv11, verticalAlignment$iv11, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                            int $changed$iv$iv18 = (48 << 3) & 112;
                            $i$f$Layout = 0;
                            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                            CompositionLocalMap localMap$iv$iv18 = $composer2.getCurrentCompositionLocalMap();
                            materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv18);
                            factory$iv$iv$iv9 = ComposeUiNode.Companion.getConstructor();
                            int $changed$iv$iv$iv18 = (($changed$iv$iv18 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, str116);
                            if (!($composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer2.startReusableNode();
                            if ($composer2.getInserting()) {
                                factory$iv$iv$iv10 = factory$iv$iv$iv9;
                                $composer2.createNode(factory$iv$iv$iv10);
                            } else {
                                factory$iv$iv$iv10 = factory$iv$iv$iv9;
                                $composer2.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv18, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 block$iv$iv$iv18 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                            }
                            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv18);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                            int i1118 = ($changed$iv$iv$iv18 >> 6) & 14;
                            i = 0;
                            ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                            RowScope rowScope7 = RowScopeInstance.INSTANCE;
                            int i1119 = ((48 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer2, 1656556525, "C:TimerScreen.kt#c0lho");
                            $composer2.startReplaceGroup(-1193488434);
                            ComposerKt.sourceInformation($composer2, "*232@10678L7,237@10954L179,229@10512L718");
                            $this$forEach$iv = PRESETS;
                            $i$f$forEach = 0;
                            while (r20.hasNext()) {
                                Iterable $this$forEach$iv6 = $this$forEach$iv;
                                value = ((Number) element$iv).intValue();
                                int $i$f$forEach7 = $i$f$forEach;
                                $i$f$forEach2 = TimerScreen$lambda$7(hours$delegate);
                                int i28 = i;
                                if ($i$f$forEach2 != value / 60) {
                                    on = false;
                                } else {
                                    on = false;
                                }
                                MeasurePolicy measurePolicy$iv110 = measurePolicy$iv2;
                                String str117 = value + " min";
                                if (on) {
                                    jM318getCream0d7_KjU = colors.m322getOnAccent0d7_KjU();
                                } else {
                                    jM318getCream0d7_KjU = colors.m318getCream0d7_KjU();
                                }
                                long j5 = jM318getCream0d7_KjU;
                                CompositionLocal this_$iv112 = DinoAppKt.getLocalBody();
                                int $i$f$Layout6 = $i$f$Layout;
                                Modifier materialized$iv$iv19 = materialized$iv$iv;
                                String str118 = str6;
                                ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, str118);
                                Object objConsume112 = $composer2.consume(this_$iv112);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                FontFamily fontFamily5 = (FontFamily) objConsume112;
                                long sp9 = TextUnitKt.getSp(13);
                                Modifier modifierClip5 = ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(99)));
                                if (on) {
                                    jM323getPanel0d7_KjU = colors.m317getAccent0d7_KjU();
                                } else {
                                    jM323getPanel0d7_KjU = colors.m323getPanel0d7_KjU();
                                }
                                Modifier modifier11 = BackgroundKt.background-bw27NRU$default(modifierClip5, jM323getPanel0d7_KjU, (Shape) null, 2, (Object) null);
                                $composer2.startReplaceGroup(623504127);
                                String str119 = str8;
                                ComposerKt.sourceInformation($composer2, str119);
                                invalid$iv = $composer2.changed(value);
                                value$iv15 = $composer2.rememberedValue();
                                if (invalid$iv) {
                                }
                                minutes$delegate4 = minutes$delegate3;
                                value$iv15 = (Function0) new Function0<Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$7$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m417invoke();
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m417invoke() {
                                        hours$delegate.setIntValue(value / 60);
                                        minutes$delegate4.setIntValue(value % 60);
                                        seconds$delegate.setIntValue(0);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv15);
                                $composer2.endReplaceGroup();
                                TextKt.Text--4IGK_g(str117, PaddingKt.padding-VpY3zN4(ClickableKt.clickable-XHw0xAI$default(modifier11, false, (String) null, (Role) null, (Function0) value$iv15, 7, (Object) null), Dp.constructor-impl(12), Dp.constructor-impl(8)), j5, sp9, (FontStyle) null, (FontWeight) null, fontFamily5, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3072, 0, 130992);
                                str6 = str118;
                                str8 = str119;
                                minutes$delegate3 = minutes$delegate4;
                                $this$forEach$iv = $this$forEach$iv6;
                                $i$f$forEach = $i$f$forEach7;
                                i = i28;
                                measurePolicy$iv2 = measurePolicy$iv110;
                                $i$f$Layout = $i$f$Layout6;
                                materialized$iv$iv = materialized$iv$iv19;
                                compositeKeyHash$iv$iv4 = compositeKeyHash$iv$iv4;
                            }
                            str3 = str8;
                            minutes$delegate = minutes$delegate3;
                            str7 = str6;
                            $composer2.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            $composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                        } else {
                            str5 = str2;
                        }
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv17);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv18, ComposeUiNode.Companion.getSetModifier());
                        int i11110 = ($changed$iv$iv$iv17 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        int i11111 = ((54 >> 6) & 112) | 6;
                        RowScope $this$TimerScreen_u24lambda_u2448_u24lambda_u2447 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer2, 1656082349, "C221@9975L14,221@9916L73,222@10069L16,222@10006L79,223@10165L16,223@10102L79:TimerScreen.kt#c0lho");
                        String hours6 = t.getHours();
                        int iTimerScreen$lambda$112 = TimerScreen$lambda$7(hours$delegate2);
                        Modifier modifierWeight$default112 = RowScope.weight$default($this$TimerScreen_u24lambda_u2448_u24lambda_u2447, Modifier.Companion, 1.0f, false, 2, (Object) null);
                        $composer2.startReplaceGroup(-1193502341);
                        ComposerKt.sourceInformation($composer2, "CC(remember):TimerScreen.kt#9igjgp");
                        value$iv12 = $composer2.rememberedValue();
                        if (value$iv12 == Composer.Companion.getEmpty()) {
                            hours$delegate = hours$delegate2;
                            value$iv12 = (Function1) new Function1<Integer, Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$6$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                    invoke(((Number) p1).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(int it) {
                                    hours$delegate.setIntValue(it);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv12);
                        } else {
                            hours$delegate = hours$delegate2;
                        }
                        $composer2.endReplaceGroup();
                        String str1110 = str5;
                        str6 = "CC:CompositionLocal.kt#9igjgp";
                        TimeField(colors, hours6, iTimerScreen$lambda$112, 23, modifierWeight$default112, (Function1) value$iv12, $composer2, ($dirty2 & 14) | 199680);
                        String minutes6 = t.getMinutes();
                        int iTimerScreen$lambda$113 = TimerScreen$lambda$10(minutes$delegate5);
                        Modifier modifierWeight$default113 = RowScope.weight$default($this$TimerScreen_u24lambda_u2448_u24lambda_u2447, Modifier.Companion, 1.0f, false, 2, (Object) null);
                        $composer2.startReplaceGroup(-1193499331);
                        ComposerKt.sourceInformation($composer2, "CC(remember):TimerScreen.kt#9igjgp");
                        it$iv4 = $composer2.rememberedValue();
                        if (it$iv4 == Composer.Companion.getEmpty()) {
                            minutes$delegate2 = minutes$delegate5;
                            value$iv13 = (Function1) new Function1<Integer, Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$6$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                    invoke(((Number) p1).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(int it) {
                                    minutes$delegate2.setIntValue(it);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv13);
                        } else {
                            minutes$delegate2 = minutes$delegate5;
                            value$iv13 = it$iv4;
                        }
                        $composer2.endReplaceGroup();
                        minutes$delegate3 = minutes$delegate2;
                        TimeField(colors, minutes6, iTimerScreen$lambda$113, 59, modifierWeight$default113, (Function1) value$iv13, $composer2, ($dirty2 & 14) | 199680);
                        String seconds6 = t.getSeconds();
                        int iTimerScreen$lambda$114 = TimerScreen$lambda$13(seconds$delegate2);
                        Modifier modifierWeight$default114 = RowScope.weight$default($this$TimerScreen_u24lambda_u2448_u24lambda_u2447, Modifier.Companion, 1.0f, false, 2, (Object) null);
                        $composer2.startReplaceGroup(-1193496259);
                        ComposerKt.sourceInformation($composer2, "CC(remember):TimerScreen.kt#9igjgp");
                        it$iv5 = $composer2.rememberedValue();
                        if (it$iv5 == Composer.Companion.getEmpty()) {
                            seconds$delegate = seconds$delegate2;
                            value$iv14 = (Function1) new Function1<Integer, Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$6$3$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                    invoke(((Number) p1).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(int it) {
                                    seconds$delegate.setIntValue(it);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv14);
                        } else {
                            seconds$delegate = seconds$delegate2;
                            value$iv14 = it$iv5;
                        }
                        $composer2.endReplaceGroup();
                        TimeField(colors, seconds6, iTimerScreen$lambda$114, 59, modifierWeight$default114, (Function1) value$iv14, $composer2, ($dirty2 & 14) | 199680);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer2, 6);
                        Modifier modifier$iv19 = ScrollKt.horizontalScroll$default(Modifier.Companion, ScrollKt.rememberScrollState(0, $composer2, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null);
                        Arrangement.Horizontal horizontalArrangement$iv12 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
                        ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        Alignment.Vertical verticalAlignment$iv12 = Alignment.Companion.getTop();
                        measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv12, verticalAlignment$iv12, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                        int $changed$iv$iv19 = (48 << 3) & 112;
                        $i$f$Layout = 0;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                        CompositionLocalMap localMap$iv$iv19 = $composer2.getCurrentCompositionLocalMap();
                        materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv19);
                        factory$iv$iv$iv9 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv19 = (($changed$iv$iv19 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -692256719, str1110);
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            factory$iv$iv$iv10 = factory$iv$iv$iv9;
                            $composer2.createNode(factory$iv$iv$iv10);
                        } else {
                            factory$iv$iv$iv10 = factory$iv$iv$iv9;
                            $composer2.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv19, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv19 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv19);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                        int i11112 = ($changed$iv$iv$iv19 >> 6) & 14;
                        i = 0;
                        ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        RowScope rowScope8 = RowScopeInstance.INSTANCE;
                        int i11113 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, 1656556525, "C:TimerScreen.kt#c0lho");
                        $composer2.startReplaceGroup(-1193488434);
                        ComposerKt.sourceInformation($composer2, "*232@10678L7,237@10954L179,229@10512L718");
                        $this$forEach$iv = PRESETS;
                        $i$f$forEach = 0;
                        while (r20.hasNext()) {
                            Iterable $this$forEach$iv7 = $this$forEach$iv;
                            value = ((Number) element$iv).intValue();
                            int $i$f$forEach8 = $i$f$forEach;
                            $i$f$forEach2 = TimerScreen$lambda$7(hours$delegate);
                            int i29 = i;
                            if ($i$f$forEach2 != value / 60) {
                                on = false;
                            } else {
                                on = false;
                            }
                            MeasurePolicy measurePolicy$iv111 = measurePolicy$iv2;
                            String str1111 = value + " min";
                            if (on) {
                                jM318getCream0d7_KjU = colors.m322getOnAccent0d7_KjU();
                            } else {
                                jM318getCream0d7_KjU = colors.m318getCream0d7_KjU();
                            }
                            long j6 = jM318getCream0d7_KjU;
                            CompositionLocal this_$iv113 = DinoAppKt.getLocalBody();
                            int $i$f$Layout7 = $i$f$Layout;
                            Modifier materialized$iv$iv110 = materialized$iv$iv;
                            String str1112 = str6;
                            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, str1112);
                            Object objConsume113 = $composer2.consume(this_$iv113);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            FontFamily fontFamily6 = (FontFamily) objConsume113;
                            long sp10 = TextUnitKt.getSp(13);
                            Modifier modifierClip6 = ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(99)));
                            if (on) {
                                jM323getPanel0d7_KjU = colors.m317getAccent0d7_KjU();
                            } else {
                                jM323getPanel0d7_KjU = colors.m323getPanel0d7_KjU();
                            }
                            Modifier modifier12 = BackgroundKt.background-bw27NRU$default(modifierClip6, jM323getPanel0d7_KjU, (Shape) null, 2, (Object) null);
                            $composer2.startReplaceGroup(623504127);
                            String str1113 = str8;
                            ComposerKt.sourceInformation($composer2, str1113);
                            invalid$iv = $composer2.changed(value);
                            value$iv15 = $composer2.rememberedValue();
                            if (invalid$iv) {
                            }
                            minutes$delegate4 = minutes$delegate3;
                            value$iv15 = (Function0) new Function0<Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$7$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m417invoke();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m417invoke() {
                                    hours$delegate.setIntValue(value / 60);
                                    minutes$delegate4.setIntValue(value % 60);
                                    seconds$delegate.setIntValue(0);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv15);
                            $composer2.endReplaceGroup();
                            TextKt.Text--4IGK_g(str1111, PaddingKt.padding-VpY3zN4(ClickableKt.clickable-XHw0xAI$default(modifier12, false, (String) null, (Role) null, (Function0) value$iv15, 7, (Object) null), Dp.constructor-impl(12), Dp.constructor-impl(8)), j6, sp10, (FontStyle) null, (FontWeight) null, fontFamily6, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3072, 0, 130992);
                            str6 = str1112;
                            str8 = str1113;
                            minutes$delegate3 = minutes$delegate4;
                            $this$forEach$iv = $this$forEach$iv7;
                            $i$f$forEach = $i$f$forEach8;
                            i = i29;
                            measurePolicy$iv2 = measurePolicy$iv111;
                            $i$f$Layout = $i$f$Layout7;
                            materialized$iv$iv = materialized$iv$iv110;
                            compositeKeyHash$iv$iv4 = compositeKeyHash$iv$iv4;
                        }
                        str3 = str8;
                        minutes$delegate = minutes$delegate3;
                        str7 = str6;
                        $composer2.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                    } else {
                        str3 = "CC(remember):TimerScreen.kt#9igjgp";
                        seconds$delegate = seconds$delegate2;
                        minutes$delegate = minutes$delegate5;
                        hours$delegate = hours$delegate2;
                    }
                    $composer2.endReplaceGroup();
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer2, 6);
                    String titleLabel3 = t.getTitleLabel();
                    long jM321getMuted0d7_KjU17 = colors.m321getMuted0d7_KjU();
                    CompositionLocal this_$iv114 = DinoAppKt.getLocalBody();
                    ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, str7);
                    Object objConsume114 = $composer2.consume(this_$iv114);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    TextKt.Text--4IGK_g(titleLabel3, (Modifier) null, jM321getMuted0d7_KjU17, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume114, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3072, 0, 130994);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer2, 6);
                    String strTimerScreen$lambda$18 = TimerScreen$lambda$16(title$delegate2);
                    String titlePh3 = t.getTitlePh();
                    $composer2.startReplaceGroup(-1561724314);
                    ComposerKt.sourceInformation($composer2, str3);
                    it$iv2 = $composer2.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        title$delegate = title$delegate2;
                        value$iv10 = new Function1<String, Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$8$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                invoke((String) p1);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(String it) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                title$delegate.setValue(kotlin.text.StringsKt.take(it, 120));
                            }
                        };
                        $composer2.updateRememberedValue(value$iv10);
                    } else {
                        title$delegate = title$delegate2;
                        value$iv10 = it$iv2;
                    }
                    $composer2.endReplaceGroup();
                    final MutableState<String> title$delegate5 = title$delegate;
                    str4 = str7;
                    TimerField(colors, strTimerScreen$lambda$18, titlePh3, 0, (Function1) value$iv10, $composer2, ($dirty2 & 14) | 24576, 8);
                    $composer2.startReplaceGroup(-1561722981);
                    ComposerKt.sourceInformation($composer2, "252@11569L30,253@11675L7,253@11612L89,254@11714L29,255@11794L24,255@11756L62");
                    if (Intrinsics.areEqual(TimerScreen$lambda$4(kind$delegate), "temporizador")) {
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer2, 6);
                        String noteLabel3 = t.getNoteLabel();
                        long jM321getMuted0d7_KjU18 = colors.m321getMuted0d7_KjU();
                        CompositionLocal this_$iv115 = DinoAppKt.getLocalBody();
                        ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, str4);
                        Object objConsume115 = $composer2.consume(this_$iv115);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        TextKt.Text--4IGK_g(noteLabel3, (Modifier) null, jM321getMuted0d7_KjU18, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume115, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3072, 0, 130994);
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer2, 6);
                        String strTimerScreen$lambda$111 = TimerScreen$lambda$19(note$delegate2);
                        String notePh3 = t.getNotePh();
                        $composer2.startReplaceGroup(-1561714714);
                        ComposerKt.sourceInformation($composer2, str3);
                        it$iv3 = $composer2.rememberedValue();
                        if (it$iv3 == Composer.Companion.getEmpty()) {
                            note$delegate = note$delegate2;
                            value$iv11 = new Function1<String, Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$9$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                    invoke((String) p1);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(String it) {
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    note$delegate.setValue(kotlin.text.StringsKt.take(it, DonateClient.MINIMO));
                                }
                            };
                            $composer2.updateRememberedValue(value$iv11);
                        } else {
                            note$delegate = note$delegate2;
                            value$iv11 = it$iv3;
                        }
                        $composer2.endReplaceGroup();
                        TimerField(colors, strTimerScreen$lambda$111, notePh3, 2, (Function1) value$iv11, $composer2, ($dirty2 & 14) | 27648, 0);
                    } else {
                        note$delegate = note$delegate2;
                    }
                    $composer2.endReplaceGroup();
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), $composer2, 6);
                    final MutableIntState mutableIntState7 = hours$delegate;
                    final MutableIntState mutableIntState8 = minutes$delegate;
                    final MutableIntState mutableIntState9 = seconds$delegate;
                    final MutableState<String> mutableState5 = kind$delegate;
                    final MutableState<String> mutableState6 = note$delegate;
                    TimerBtn(colors, t.getStart(), true, !TimerScreen$lambda$25(busy$delegate), false, new Function0<Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$10
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m409invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m409invoke() {
                            final int total = (TimerScreenKt.TimerScreen$lambda$7(mutableIntState7) * 3600) + (TimerScreenKt.TimerScreen$lambda$10(mutableIntState8) * 60) + TimerScreenKt.TimerScreen$lambda$13(mutableIntState9);
                            if (!Intrinsics.areEqual(TimerScreenKt.TimerScreen$lambda$4(mutableState5), "temporizador") || total >= 1) {
                                CoroutineScope coroutineScope = scope;
                                MutableState<Boolean> mutableState7 = busy$delegate;
                                MutableState<String> mutableState8 = error$delegate;
                                TimerTexts timerTexts = t;
                                Context context2 = context;
                                MutableState<JSONObject> mutableState9 = item$delegate;
                                final Context context3 = context;
                                final MutableState<String> mutableState10 = mutableState5;
                                final MutableState<String> mutableState11 = title$delegate5;
                                final MutableState<String> mutableState12 = mutableState6;
                                TimerScreenKt.TimerScreen$act(coroutineScope, mutableState7, mutableState8, timerTexts, context2, mutableState9, new Function0<Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$10.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke() throws Throwable {
                                        m410invoke();
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m410invoke() throws Throwable {
                                        TimerStore.INSTANCE.start(context3, TimerScreenKt.TimerScreen$lambda$4(mutableState10), total, TimerScreenKt.TimerScreen$lambda$16(mutableState11), Intrinsics.areEqual(TimerScreenKt.TimerScreen$lambda$4(mutableState10), "temporizador") ? TimerScreenKt.TimerScreen$lambda$19(mutableState12) : "");
                                    }
                                });
                                return;
                            }
                            error$delegate.setValue(t.getNeedTime());
                        }
                    }, $composer2, ($dirty2 & 14) | 384, 16);
                    $composer2.startReplaceGroup(-1561699015);
                    ComposerKt.sourceInformation($composer2, "269@12373L7,269@12318L123");
                    if (!kotlin.text.StringsKt.isBlank(TimerScreen$lambda$22(error$delegate))) {
                        String strTimerScreen$lambda$26 = TimerScreen$lambda$22(error$delegate);
                        long jM319getHot0d7_KjU5 = colors.m319getHot0d7_KjU();
                        CompositionLocal this_$iv116 = DinoAppKt.getLocalBody();
                        ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, str4);
                        Object objConsume116 = $composer2.consume(this_$iv116);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        TextKt.Text--4IGK_g(strTimerScreen$lambda$26, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(10), 0.0f, 0.0f, 13, (Object) null), jM319getHot0d7_KjU5, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume116, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3120, 0, 130992);
                    }
                    $composer2.endReplaceGroup();
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), $composer2, 6);
                    $composer2.endReplaceGroup();
                } else {
                    str = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv16);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv17, ComposeUiNode.Companion.getSetModifier());
                int i11114 = ($changed$iv$iv$iv16 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                int i11115 = ((54 >> 6) & 112) | 6;
                RowScope $this$TimerScreen_u24lambda_u2448_u24lambda_u24311 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, 1655671909, "C215@9579L25,215@9504L100,216@9690L23,216@9617L96:TimerScreen.kt#c0lho");
                String countdown5 = t.getCountdown();
                boolean zAreEqual7 = Intrinsics.areEqual(TimerScreen$lambda$4(kind$delegate2), "temporizador");
                Modifier modifierWeight$default115 = RowScope.weight$default($this$TimerScreen_u24lambda_u2448_u24lambda_u24311, Modifier.Companion, 1.0f, false, 2, (Object) null);
                $composer2.startReplaceGroup(-1193515002);
                ComposerKt.sourceInformation($composer2, "CC(remember):TimerScreen.kt#9igjgp");
                value$iv8 = $composer2.rememberedValue();
                if (value$iv8 == Composer.Companion.getEmpty()) {
                    kind$delegate = kind$delegate2;
                    value$iv8 = (Function0) new Function0<Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$5$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m415invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m415invoke() {
                            kind$delegate.setValue("temporizador");
                        }
                    };
                    $composer2.updateRememberedValue(value$iv8);
                } else {
                    kind$delegate = kind$delegate2;
                }
                $composer2.endReplaceGroup();
                str2 = str;
                TimerSeg(colors, countdown5, zAreEqual7, modifierWeight$default115, (Function0) value$iv8, $composer2, ($dirty2 & 14) | 24576);
                String stopwatch5 = t.getStopwatch();
                boolean zAreEqual8 = Intrinsics.areEqual(TimerScreen$lambda$4(kind$delegate), "cronometro");
                Modifier modifierWeight$default116 = RowScope.weight$default($this$TimerScreen_u24lambda_u2448_u24lambda_u24311, Modifier.Companion, 1.0f, false, 2, (Object) null);
                $composer2.startReplaceGroup(-1193511452);
                ComposerKt.sourceInformation($composer2, "CC(remember):TimerScreen.kt#9igjgp");
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    value$iv9 = (Function0) new Function0<Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$5$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m416invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m416invoke() {
                            kind$delegate.setValue("cronometro");
                        }
                    };
                    $composer2.updateRememberedValue(value$iv9);
                } else {
                    value$iv9 = it$iv;
                }
                $composer2.endReplaceGroup();
                TimerSeg(colors, stopwatch5, zAreEqual8, modifierWeight$default116, (Function0) value$iv9, $composer2, ($dirty2 & 14) | 24576);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.startReplaceGroup(-1561779182);
                ComposerKt.sourceInformation($composer2, "219@9774L30,220@9817L378,225@10208L30,226@10281L21,226@10251L1011");
                if (Intrinsics.areEqual(TimerScreen$lambda$4(kind$delegate), "temporizador")) {
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), $composer2, 6);
                    Modifier modifier$iv110 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    Arrangement.Horizontal horizontalArrangement$iv13 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
                    ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    Alignment.Vertical verticalAlignment$iv13 = Alignment.Companion.getTop();
                    MeasurePolicy measurePolicy$iv112 = RowKt.rowMeasurePolicy(horizontalArrangement$iv13, verticalAlignment$iv13, $composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                    int $changed$iv$iv110 = (54 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                    CompositionLocalMap localMap$iv$iv110 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv111 = ComposedModifierKt.materializeModifier($composer2, modifier$iv110);
                    factory$iv$iv$iv8 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv110 = (($changed$iv$iv110 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -692256719, str2);
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv8);
                    } else {
                        $composer2.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv112, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv110, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv110 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                        str5 = str2;
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv111, ComposeUiNode.Companion.getSetModifier());
                        int i11116 = ($changed$iv$iv$iv110 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        int i11117 = ((54 >> 6) & 112) | 6;
                        RowScope $this$TimerScreen_u24lambda_u2448_u24lambda_u2448 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer2, 1656082349, "C221@9975L14,221@9916L73,222@10069L16,222@10006L79,223@10165L16,223@10102L79:TimerScreen.kt#c0lho");
                        String hours7 = t.getHours();
                        int iTimerScreen$lambda$115 = TimerScreen$lambda$7(hours$delegate2);
                        Modifier modifierWeight$default117 = RowScope.weight$default($this$TimerScreen_u24lambda_u2448_u24lambda_u2448, Modifier.Companion, 1.0f, false, 2, (Object) null);
                        $composer2.startReplaceGroup(-1193502341);
                        ComposerKt.sourceInformation($composer2, "CC(remember):TimerScreen.kt#9igjgp");
                        value$iv12 = $composer2.rememberedValue();
                        if (value$iv12 == Composer.Companion.getEmpty()) {
                            hours$delegate = hours$delegate2;
                            value$iv12 = (Function1) new Function1<Integer, Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$6$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                    invoke(((Number) p1).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(int it) {
                                    hours$delegate.setIntValue(it);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv12);
                        } else {
                            hours$delegate = hours$delegate2;
                        }
                        $composer2.endReplaceGroup();
                        String str1114 = str5;
                        str6 = "CC:CompositionLocal.kt#9igjgp";
                        TimeField(colors, hours7, iTimerScreen$lambda$115, 23, modifierWeight$default117, (Function1) value$iv12, $composer2, ($dirty2 & 14) | 199680);
                        String minutes7 = t.getMinutes();
                        int iTimerScreen$lambda$116 = TimerScreen$lambda$10(minutes$delegate5);
                        Modifier modifierWeight$default118 = RowScope.weight$default($this$TimerScreen_u24lambda_u2448_u24lambda_u2448, Modifier.Companion, 1.0f, false, 2, (Object) null);
                        $composer2.startReplaceGroup(-1193499331);
                        ComposerKt.sourceInformation($composer2, "CC(remember):TimerScreen.kt#9igjgp");
                        it$iv4 = $composer2.rememberedValue();
                        if (it$iv4 == Composer.Companion.getEmpty()) {
                            minutes$delegate2 = minutes$delegate5;
                            value$iv13 = (Function1) new Function1<Integer, Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$6$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                    invoke(((Number) p1).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(int it) {
                                    minutes$delegate2.setIntValue(it);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv13);
                        } else {
                            minutes$delegate2 = minutes$delegate5;
                            value$iv13 = it$iv4;
                        }
                        $composer2.endReplaceGroup();
                        minutes$delegate3 = minutes$delegate2;
                        TimeField(colors, minutes7, iTimerScreen$lambda$116, 59, modifierWeight$default118, (Function1) value$iv13, $composer2, ($dirty2 & 14) | 199680);
                        String seconds7 = t.getSeconds();
                        int iTimerScreen$lambda$117 = TimerScreen$lambda$13(seconds$delegate2);
                        Modifier modifierWeight$default119 = RowScope.weight$default($this$TimerScreen_u24lambda_u2448_u24lambda_u2448, Modifier.Companion, 1.0f, false, 2, (Object) null);
                        $composer2.startReplaceGroup(-1193496259);
                        ComposerKt.sourceInformation($composer2, "CC(remember):TimerScreen.kt#9igjgp");
                        it$iv5 = $composer2.rememberedValue();
                        if (it$iv5 == Composer.Companion.getEmpty()) {
                            seconds$delegate = seconds$delegate2;
                            value$iv14 = (Function1) new Function1<Integer, Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$6$3$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                    invoke(((Number) p1).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(int it) {
                                    seconds$delegate.setIntValue(it);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv14);
                        } else {
                            seconds$delegate = seconds$delegate2;
                            value$iv14 = it$iv5;
                        }
                        $composer2.endReplaceGroup();
                        TimeField(colors, seconds7, iTimerScreen$lambda$117, 59, modifierWeight$default119, (Function1) value$iv14, $composer2, ($dirty2 & 14) | 199680);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer2, 6);
                        Modifier modifier$iv111 = ScrollKt.horizontalScroll$default(Modifier.Companion, ScrollKt.rememberScrollState(0, $composer2, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null);
                        Arrangement.Horizontal horizontalArrangement$iv14 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
                        ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        Alignment.Vertical verticalAlignment$iv14 = Alignment.Companion.getTop();
                        measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv14, verticalAlignment$iv14, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                        int $changed$iv$iv111 = (48 << 3) & 112;
                        $i$f$Layout = 0;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                        CompositionLocalMap localMap$iv$iv111 = $composer2.getCurrentCompositionLocalMap();
                        materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv111);
                        factory$iv$iv$iv9 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv111 = (($changed$iv$iv111 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -692256719, str1114);
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            factory$iv$iv$iv10 = factory$iv$iv$iv9;
                            $composer2.createNode(factory$iv$iv$iv10);
                        } else {
                            factory$iv$iv$iv10 = factory$iv$iv$iv9;
                            $composer2.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv111, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv111 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv111);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                        int i11118 = ($changed$iv$iv$iv111 >> 6) & 14;
                        i = 0;
                        ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        RowScope rowScope9 = RowScopeInstance.INSTANCE;
                        int i11119 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, 1656556525, "C:TimerScreen.kt#c0lho");
                        $composer2.startReplaceGroup(-1193488434);
                        ComposerKt.sourceInformation($composer2, "*232@10678L7,237@10954L179,229@10512L718");
                        $this$forEach$iv = PRESETS;
                        $i$f$forEach = 0;
                        while (r20.hasNext()) {
                            Iterable $this$forEach$iv8 = $this$forEach$iv;
                            value = ((Number) element$iv).intValue();
                            int $i$f$forEach9 = $i$f$forEach;
                            $i$f$forEach2 = TimerScreen$lambda$7(hours$delegate);
                            int i210 = i;
                            if ($i$f$forEach2 != value / 60) {
                                on = false;
                            } else {
                                on = false;
                            }
                            MeasurePolicy measurePolicy$iv113 = measurePolicy$iv2;
                            String str1115 = value + " min";
                            if (on) {
                                jM318getCream0d7_KjU = colors.m322getOnAccent0d7_KjU();
                            } else {
                                jM318getCream0d7_KjU = colors.m318getCream0d7_KjU();
                            }
                            long j7 = jM318getCream0d7_KjU;
                            CompositionLocal this_$iv117 = DinoAppKt.getLocalBody();
                            int $i$f$Layout8 = $i$f$Layout;
                            Modifier materialized$iv$iv112 = materialized$iv$iv;
                            String str1116 = str6;
                            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, str1116);
                            Object objConsume117 = $composer2.consume(this_$iv117);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            FontFamily fontFamily7 = (FontFamily) objConsume117;
                            long sp11 = TextUnitKt.getSp(13);
                            Modifier modifierClip7 = ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(99)));
                            if (on) {
                                jM323getPanel0d7_KjU = colors.m317getAccent0d7_KjU();
                            } else {
                                jM323getPanel0d7_KjU = colors.m323getPanel0d7_KjU();
                            }
                            Modifier modifier13 = BackgroundKt.background-bw27NRU$default(modifierClip7, jM323getPanel0d7_KjU, (Shape) null, 2, (Object) null);
                            $composer2.startReplaceGroup(623504127);
                            String str1117 = str8;
                            ComposerKt.sourceInformation($composer2, str1117);
                            invalid$iv = $composer2.changed(value);
                            value$iv15 = $composer2.rememberedValue();
                            if (invalid$iv) {
                            }
                            minutes$delegate4 = minutes$delegate3;
                            value$iv15 = (Function0) new Function0<Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$7$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m417invoke();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m417invoke() {
                                    hours$delegate.setIntValue(value / 60);
                                    minutes$delegate4.setIntValue(value % 60);
                                    seconds$delegate.setIntValue(0);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv15);
                            $composer2.endReplaceGroup();
                            TextKt.Text--4IGK_g(str1115, PaddingKt.padding-VpY3zN4(ClickableKt.clickable-XHw0xAI$default(modifier13, false, (String) null, (Role) null, (Function0) value$iv15, 7, (Object) null), Dp.constructor-impl(12), Dp.constructor-impl(8)), j7, sp11, (FontStyle) null, (FontWeight) null, fontFamily7, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3072, 0, 130992);
                            str6 = str1116;
                            str8 = str1117;
                            minutes$delegate3 = minutes$delegate4;
                            $this$forEach$iv = $this$forEach$iv8;
                            $i$f$forEach = $i$f$forEach9;
                            i = i210;
                            measurePolicy$iv2 = measurePolicy$iv113;
                            $i$f$Layout = $i$f$Layout8;
                            materialized$iv$iv = materialized$iv$iv112;
                            compositeKeyHash$iv$iv4 = compositeKeyHash$iv$iv4;
                        }
                        str3 = str8;
                        minutes$delegate = minutes$delegate3;
                        str7 = str6;
                        $composer2.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                    } else {
                        str5 = str2;
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv110);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv111, ComposeUiNode.Companion.getSetModifier());
                    int i111110 = ($changed$iv$iv$iv110 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    int i111111 = ((54 >> 6) & 112) | 6;
                    RowScope $this$TimerScreen_u24lambda_u2448_u24lambda_u2449 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1656082349, "C221@9975L14,221@9916L73,222@10069L16,222@10006L79,223@10165L16,223@10102L79:TimerScreen.kt#c0lho");
                    String hours8 = t.getHours();
                    int iTimerScreen$lambda$118 = TimerScreen$lambda$7(hours$delegate2);
                    Modifier modifierWeight$default1110 = RowScope.weight$default($this$TimerScreen_u24lambda_u2448_u24lambda_u2449, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    $composer2.startReplaceGroup(-1193502341);
                    ComposerKt.sourceInformation($composer2, "CC(remember):TimerScreen.kt#9igjgp");
                    value$iv12 = $composer2.rememberedValue();
                    if (value$iv12 == Composer.Companion.getEmpty()) {
                        hours$delegate = hours$delegate2;
                        value$iv12 = (Function1) new Function1<Integer, Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$6$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                invoke(((Number) p1).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(int it) {
                                hours$delegate.setIntValue(it);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv12);
                    } else {
                        hours$delegate = hours$delegate2;
                    }
                    $composer2.endReplaceGroup();
                    String str1118 = str5;
                    str6 = "CC:CompositionLocal.kt#9igjgp";
                    TimeField(colors, hours8, iTimerScreen$lambda$118, 23, modifierWeight$default1110, (Function1) value$iv12, $composer2, ($dirty2 & 14) | 199680);
                    String minutes8 = t.getMinutes();
                    int iTimerScreen$lambda$119 = TimerScreen$lambda$10(minutes$delegate5);
                    Modifier modifierWeight$default1111 = RowScope.weight$default($this$TimerScreen_u24lambda_u2448_u24lambda_u2449, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    $composer2.startReplaceGroup(-1193499331);
                    ComposerKt.sourceInformation($composer2, "CC(remember):TimerScreen.kt#9igjgp");
                    it$iv4 = $composer2.rememberedValue();
                    if (it$iv4 == Composer.Companion.getEmpty()) {
                        minutes$delegate2 = minutes$delegate5;
                        value$iv13 = (Function1) new Function1<Integer, Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$6$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                invoke(((Number) p1).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(int it) {
                                minutes$delegate2.setIntValue(it);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv13);
                    } else {
                        minutes$delegate2 = minutes$delegate5;
                        value$iv13 = it$iv4;
                    }
                    $composer2.endReplaceGroup();
                    minutes$delegate3 = minutes$delegate2;
                    TimeField(colors, minutes8, iTimerScreen$lambda$119, 59, modifierWeight$default1111, (Function1) value$iv13, $composer2, ($dirty2 & 14) | 199680);
                    String seconds8 = t.getSeconds();
                    int iTimerScreen$lambda$1110 = TimerScreen$lambda$13(seconds$delegate2);
                    Modifier modifierWeight$default1112 = RowScope.weight$default($this$TimerScreen_u24lambda_u2448_u24lambda_u2449, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    $composer2.startReplaceGroup(-1193496259);
                    ComposerKt.sourceInformation($composer2, "CC(remember):TimerScreen.kt#9igjgp");
                    it$iv5 = $composer2.rememberedValue();
                    if (it$iv5 == Composer.Companion.getEmpty()) {
                        seconds$delegate = seconds$delegate2;
                        value$iv14 = (Function1) new Function1<Integer, Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$6$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                invoke(((Number) p1).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(int it) {
                                seconds$delegate.setIntValue(it);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv14);
                    } else {
                        seconds$delegate = seconds$delegate2;
                        value$iv14 = it$iv5;
                    }
                    $composer2.endReplaceGroup();
                    TimeField(colors, seconds8, iTimerScreen$lambda$1110, 59, modifierWeight$default1112, (Function1) value$iv14, $composer2, ($dirty2 & 14) | 199680);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer2, 6);
                    Modifier modifier$iv112 = ScrollKt.horizontalScroll$default(Modifier.Companion, ScrollKt.rememberScrollState(0, $composer2, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null);
                    Arrangement.Horizontal horizontalArrangement$iv15 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
                    ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    Alignment.Vertical verticalAlignment$iv15 = Alignment.Companion.getTop();
                    measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv15, verticalAlignment$iv15, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                    int $changed$iv$iv112 = (48 << 3) & 112;
                    $i$f$Layout = 0;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                    CompositionLocalMap localMap$iv$iv112 = $composer2.getCurrentCompositionLocalMap();
                    materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv112);
                    factory$iv$iv$iv9 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv112 = (($changed$iv$iv112 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -692256719, str1118);
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        factory$iv$iv$iv10 = factory$iv$iv$iv9;
                        $composer2.createNode(factory$iv$iv$iv10);
                    } else {
                        factory$iv$iv$iv10 = factory$iv$iv$iv9;
                        $composer2.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv112, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv112 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv112);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                    int i111112 = ($changed$iv$iv$iv112 >> 6) & 14;
                    i = 0;
                    ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScope rowScope10 = RowScopeInstance.INSTANCE;
                    int i111113 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1656556525, "C:TimerScreen.kt#c0lho");
                    $composer2.startReplaceGroup(-1193488434);
                    ComposerKt.sourceInformation($composer2, "*232@10678L7,237@10954L179,229@10512L718");
                    $this$forEach$iv = PRESETS;
                    $i$f$forEach = 0;
                    while (r20.hasNext()) {
                        Iterable $this$forEach$iv9 = $this$forEach$iv;
                        value = ((Number) element$iv).intValue();
                        int $i$f$forEach10 = $i$f$forEach;
                        $i$f$forEach2 = TimerScreen$lambda$7(hours$delegate);
                        int i211 = i;
                        if ($i$f$forEach2 != value / 60) {
                            on = false;
                        } else {
                            on = false;
                        }
                        MeasurePolicy measurePolicy$iv114 = measurePolicy$iv2;
                        String str1119 = value + " min";
                        if (on) {
                            jM318getCream0d7_KjU = colors.m322getOnAccent0d7_KjU();
                        } else {
                            jM318getCream0d7_KjU = colors.m318getCream0d7_KjU();
                        }
                        long j8 = jM318getCream0d7_KjU;
                        CompositionLocal this_$iv118 = DinoAppKt.getLocalBody();
                        int $i$f$Layout9 = $i$f$Layout;
                        Modifier materialized$iv$iv113 = materialized$iv$iv;
                        String str11110 = str6;
                        ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, str11110);
                        Object objConsume118 = $composer2.consume(this_$iv118);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        FontFamily fontFamily8 = (FontFamily) objConsume118;
                        long sp12 = TextUnitKt.getSp(13);
                        Modifier modifierClip8 = ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(99)));
                        if (on) {
                            jM323getPanel0d7_KjU = colors.m317getAccent0d7_KjU();
                        } else {
                            jM323getPanel0d7_KjU = colors.m323getPanel0d7_KjU();
                        }
                        Modifier modifier14 = BackgroundKt.background-bw27NRU$default(modifierClip8, jM323getPanel0d7_KjU, (Shape) null, 2, (Object) null);
                        $composer2.startReplaceGroup(623504127);
                        String str11111 = str8;
                        ComposerKt.sourceInformation($composer2, str11111);
                        invalid$iv = $composer2.changed(value);
                        value$iv15 = $composer2.rememberedValue();
                        if (invalid$iv) {
                        }
                        minutes$delegate4 = minutes$delegate3;
                        value$iv15 = (Function0) new Function0<Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$7$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            public /* bridge */ /* synthetic */ Object invoke() {
                                m417invoke();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m417invoke() {
                                hours$delegate.setIntValue(value / 60);
                                minutes$delegate4.setIntValue(value % 60);
                                seconds$delegate.setIntValue(0);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv15);
                        $composer2.endReplaceGroup();
                        TextKt.Text--4IGK_g(str1119, PaddingKt.padding-VpY3zN4(ClickableKt.clickable-XHw0xAI$default(modifier14, false, (String) null, (Role) null, (Function0) value$iv15, 7, (Object) null), Dp.constructor-impl(12), Dp.constructor-impl(8)), j8, sp12, (FontStyle) null, (FontWeight) null, fontFamily8, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3072, 0, 130992);
                        str6 = str11110;
                        str8 = str11111;
                        minutes$delegate3 = minutes$delegate4;
                        $this$forEach$iv = $this$forEach$iv9;
                        $i$f$forEach = $i$f$forEach10;
                        i = i211;
                        measurePolicy$iv2 = measurePolicy$iv114;
                        $i$f$Layout = $i$f$Layout9;
                        materialized$iv$iv = materialized$iv$iv113;
                        compositeKeyHash$iv$iv4 = compositeKeyHash$iv$iv4;
                    }
                    str3 = str8;
                    minutes$delegate = minutes$delegate3;
                    str7 = str6;
                    $composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                } else {
                    str3 = "CC(remember):TimerScreen.kt#9igjgp";
                    seconds$delegate = seconds$delegate2;
                    minutes$delegate = minutes$delegate5;
                    hours$delegate = hours$delegate2;
                }
                $composer2.endReplaceGroup();
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer2, 6);
                String titleLabel4 = t.getTitleLabel();
                long jM321getMuted0d7_KjU19 = colors.m321getMuted0d7_KjU();
                CompositionLocal this_$iv119 = DinoAppKt.getLocalBody();
                ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, str7);
                Object objConsume119 = $composer2.consume(this_$iv119);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                TextKt.Text--4IGK_g(titleLabel4, (Modifier) null, jM321getMuted0d7_KjU19, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume119, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3072, 0, 130994);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer2, 6);
                String strTimerScreen$lambda$112 = TimerScreen$lambda$16(title$delegate2);
                String titlePh4 = t.getTitlePh();
                $composer2.startReplaceGroup(-1561724314);
                ComposerKt.sourceInformation($composer2, str3);
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    title$delegate = title$delegate2;
                    value$iv10 = new Function1<String, Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$8$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                            invoke((String) p1);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(String it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            title$delegate.setValue(kotlin.text.StringsKt.take(it, 120));
                        }
                    };
                    $composer2.updateRememberedValue(value$iv10);
                } else {
                    title$delegate = title$delegate2;
                    value$iv10 = it$iv2;
                }
                $composer2.endReplaceGroup();
                final MutableState<String> title$delegate6 = title$delegate;
                str4 = str7;
                TimerField(colors, strTimerScreen$lambda$112, titlePh4, 0, (Function1) value$iv10, $composer2, ($dirty2 & 14) | 24576, 8);
                $composer2.startReplaceGroup(-1561722981);
                ComposerKt.sourceInformation($composer2, "252@11569L30,253@11675L7,253@11612L89,254@11714L29,255@11794L24,255@11756L62");
                if (Intrinsics.areEqual(TimerScreen$lambda$4(kind$delegate), "temporizador")) {
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer2, 6);
                    String noteLabel4 = t.getNoteLabel();
                    long jM321getMuted0d7_KjU110 = colors.m321getMuted0d7_KjU();
                    CompositionLocal this_$iv1110 = DinoAppKt.getLocalBody();
                    ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, str4);
                    Object objConsume1110 = $composer2.consume(this_$iv1110);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    TextKt.Text--4IGK_g(noteLabel4, (Modifier) null, jM321getMuted0d7_KjU110, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume1110, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3072, 0, 130994);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer2, 6);
                    String strTimerScreen$lambda$113 = TimerScreen$lambda$19(note$delegate2);
                    String notePh4 = t.getNotePh();
                    $composer2.startReplaceGroup(-1561714714);
                    ComposerKt.sourceInformation($composer2, str3);
                    it$iv3 = $composer2.rememberedValue();
                    if (it$iv3 == Composer.Companion.getEmpty()) {
                        note$delegate = note$delegate2;
                        value$iv11 = new Function1<String, Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$9$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                invoke((String) p1);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(String it) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                note$delegate.setValue(kotlin.text.StringsKt.take(it, DonateClient.MINIMO));
                            }
                        };
                        $composer2.updateRememberedValue(value$iv11);
                    } else {
                        note$delegate = note$delegate2;
                        value$iv11 = it$iv3;
                    }
                    $composer2.endReplaceGroup();
                    TimerField(colors, strTimerScreen$lambda$113, notePh4, 2, (Function1) value$iv11, $composer2, ($dirty2 & 14) | 27648, 0);
                } else {
                    note$delegate = note$delegate2;
                }
                $composer2.endReplaceGroup();
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), $composer2, 6);
                final MutableIntState mutableIntState10 = hours$delegate;
                final MutableIntState mutableIntState11 = minutes$delegate;
                final MutableIntState mutableIntState12 = seconds$delegate;
                final MutableState<String> mutableState7 = kind$delegate;
                final MutableState<String> mutableState8 = note$delegate;
                TimerBtn(colors, t.getStart(), true, !TimerScreen$lambda$25(busy$delegate), false, new Function0<Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$10
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m409invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m409invoke() {
                        final int total = (TimerScreenKt.TimerScreen$lambda$7(mutableIntState10) * 3600) + (TimerScreenKt.TimerScreen$lambda$10(mutableIntState11) * 60) + TimerScreenKt.TimerScreen$lambda$13(mutableIntState12);
                        if (!Intrinsics.areEqual(TimerScreenKt.TimerScreen$lambda$4(mutableState7), "temporizador") || total >= 1) {
                            CoroutineScope coroutineScope = scope;
                            MutableState<Boolean> mutableState9 = busy$delegate;
                            MutableState<String> mutableState10 = error$delegate;
                            TimerTexts timerTexts = t;
                            Context context2 = context;
                            MutableState<JSONObject> mutableState11 = item$delegate;
                            final Context context3 = context;
                            final MutableState<String> mutableState12 = mutableState7;
                            final MutableState<String> mutableState13 = title$delegate6;
                            final MutableState<String> mutableState14 = mutableState8;
                            TimerScreenKt.TimerScreen$act(coroutineScope, mutableState9, mutableState10, timerTexts, context2, mutableState11, new Function0<Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimerScreen$3$10.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                public /* bridge */ /* synthetic */ Object invoke() throws Throwable {
                                    m410invoke();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m410invoke() throws Throwable {
                                    TimerStore.INSTANCE.start(context3, TimerScreenKt.TimerScreen$lambda$4(mutableState12), total, TimerScreenKt.TimerScreen$lambda$16(mutableState13), Intrinsics.areEqual(TimerScreenKt.TimerScreen$lambda$4(mutableState12), "temporizador") ? TimerScreenKt.TimerScreen$lambda$19(mutableState14) : "");
                                }
                            });
                            return;
                        }
                        error$delegate.setValue(t.getNeedTime());
                    }
                }, $composer2, ($dirty2 & 14) | 384, 16);
                $composer2.startReplaceGroup(-1561699015);
                ComposerKt.sourceInformation($composer2, "269@12373L7,269@12318L123");
                if (!kotlin.text.StringsKt.isBlank(TimerScreen$lambda$22(error$delegate))) {
                    String strTimerScreen$lambda$27 = TimerScreen$lambda$22(error$delegate);
                    long jM319getHot0d7_KjU6 = colors.m319getHot0d7_KjU();
                    CompositionLocal this_$iv1111 = DinoAppKt.getLocalBody();
                    ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, str4);
                    Object objConsume1111 = $composer2.consume(this_$iv1111);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    TextKt.Text--4IGK_g(strTimerScreen$lambda$27, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(10), 0.0f, 0.0f, 13, (Object) null), jM319getHot0d7_KjU6, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume1111, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3120, 0, 130992);
                }
                $composer2.endReplaceGroup();
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), $composer2, 6);
                $composer2.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.dino.prueba.TimerScreenKt.TimerScreen.4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws JSONException {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer, int i30) throws JSONException {
                    TimerScreenKt.TimerScreen(colors, lang, function0, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1));
                }
            });
        }
    }

    private static final JSONObject TimerScreen$lambda$1(MutableState<JSONObject> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (JSONObject) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TimerScreen$lambda$2(MutableState<JSONObject> mutableState, JSONObject value) {
        mutableState.setValue(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String TimerScreen$lambda$4(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int TimerScreen$lambda$7(MutableIntState $hours$delegate) {
        IntState $this$getValue$iv = (IntState) $hours$delegate;
        return $this$getValue$iv.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int TimerScreen$lambda$10(MutableIntState $minutes$delegate) {
        IntState $this$getValue$iv = (IntState) $minutes$delegate;
        return $this$getValue$iv.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int TimerScreen$lambda$13(MutableIntState $seconds$delegate) {
        IntState $this$getValue$iv = (IntState) $seconds$delegate;
        return $this$getValue$iv.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String TimerScreen$lambda$16(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String TimerScreen$lambda$19(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    private static final String TimerScreen$lambda$22(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    private static final boolean TimerScreen$lambda$25(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TimerScreen$lambda$26(MutableState<Boolean> mutableState, boolean value) {
        Object value$iv = Boolean.valueOf(value);
        mutableState.setValue(value$iv);
    }

    private static final double TimerScreen$lambda$28(MutableDoubleState $tick$delegate) {
        DoubleState $this$getValue$iv = (DoubleState) $tick$delegate;
        return $this$getValue$iv.getDoubleValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TimerScreen$reload(CoroutineScope scope, Context context, MutableState<JSONObject> mutableState) {
        BuildersKt.launch$default(scope, (CoroutineContext) null, (CoroutineStart) null, new TimerScreenKt$TimerScreen$reload$1(context, mutableState, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.dino.prueba.TimerScreenKt$TimerScreen$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TimerScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.dino.prueba.TimerScreenKt$TimerScreen$1", f = "TimerScreen.kt", i = {}, l = {85, 86}, m = "invokeSuspend", n = {}, s = {})
    static final class C02051 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ MutableState<JSONObject> $item$delegate;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02051(Context context, MutableState<JSONObject> mutableState, Continuation<? super C02051> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$item$delegate = mutableState;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C02051(this.$context, this.$item$delegate, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0048 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:12:0x0049  */
        /* JADX WARN: Code duplicated, block: B:15:0x0064 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:16:0x0065  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0065 -> B:9:0x0028). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r9.label
                r2 = 0
                switch(r1) {
                    case 0: goto L24;
                    case 1: goto L17;
                    case 2: goto L12;
                    default: goto La;
                }
            La:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L12:
                r1 = r9
                kotlin.ResultKt.throwOnFailure(r10)
                goto L68
            L17:
                r1 = r9
                java.lang.Object r3 = r1.L$0
                androidx.compose.runtime.MutableState r3 = (androidx.compose.runtime.MutableState) r3
                kotlin.ResultKt.throwOnFailure(r10)
                r4 = r3
                r3 = r1
                r1 = r0
                r0 = r10
                goto L4f
            L24:
                kotlin.ResultKt.throwOnFailure(r10)
                r1 = r9
            L28:
                androidx.compose.runtime.MutableState<org.json.JSONObject> r3 = r1.$item$delegate
                kotlinx.coroutines.CoroutineDispatcher r4 = kotlinx.coroutines.Dispatchers.getIO()
                kotlin.coroutines.CoroutineContext r4 = (kotlin.coroutines.CoroutineContext) r4
                com.dino.prueba.TimerScreenKt$TimerScreen$1$1 r5 = new com.dino.prueba.TimerScreenKt$TimerScreen$1$1
                android.content.Context r6 = r1.$context
                r5.<init>(r6, r2)
                kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
                r6 = r1
                kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
                r1.L$0 = r3
                r7 = 1
                r1.label = r7
                java.lang.Object r4 = kotlinx.coroutines.BuildersKt.withContext(r4, r5, r6)
                if (r4 != r0) goto L49
                return r0
            L49:
                r8 = r0
                r0 = r10
                r10 = r4
                r4 = r3
                r3 = r1
                r1 = r8
            L4f:
                org.json.JSONObject r10 = (org.json.JSONObject) r10
                com.dino.prueba.TimerScreenKt.access$TimerScreen$lambda$2(r4, r10)
                r10 = r3
                kotlin.coroutines.Continuation r10 = (kotlin.coroutines.Continuation) r10
                r3.L$0 = r2
                r4 = 2
                r3.label = r4
                r4 = 400(0x190, double:1.976E-321)
                java.lang.Object r10 = kotlinx.coroutines.DelayKt.delay(r4, r10)
                if (r10 != r1) goto L65
                return r1
            L65:
                r10 = r0
                r0 = r1
                r1 = r3
            L68:
                goto L28
            */
            throw new UnsupportedOperationException("Method not decompiled: com.dino.prueba.TimerScreenKt.C02051.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: com.dino.prueba.TimerScreenKt$TimerScreen$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: TimerScreen.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lorg/json/JSONObject;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.dino.prueba.TimerScreenKt$TimerScreen$1$1", f = "TimerScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C00181 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super JSONObject>, Object> {
            final /* synthetic */ Context $context;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00181(Context context, Continuation<? super C00181> continuation) {
                super(2, continuation);
                this.$context = context;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00181(this.$context, continuation);
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super JSONObject> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        return TimerStore.INSTANCE.current(this.$context);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TimerScreen$act(CoroutineScope scope, MutableState<Boolean> mutableState, MutableState<String> mutableState2, TimerTexts t, Context context, MutableState<JSONObject> mutableState3, Function0<Unit> function0) {
        TimerScreen$lambda$26(mutableState, true);
        mutableState2.setValue("");
        BuildersKt.launch$default(scope, (CoroutineContext) null, (CoroutineStart) null, new TimerScreenKt$TimerScreen$act$1(t, function0, scope, context, mutableState3, mutableState2, mutableState, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TimerSeg(final Palette colors, final String label, final boolean on, final Modifier modifier, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Function0 factory$iv$iv$iv;
        Composer $composer2 = $composer.startRestartGroup(431871818);
        ComposerKt.sourceInformation($composer2, "C(TimerSeg)P(!2,3)277@12625L357:TimerScreen.kt#c0lho");
        int $dirty = $changed;
        if (($changed & 14) == 0) {
            $dirty |= $composer2.changed(colors) ? 4 : 2;
        }
        if (($changed & 112) == 0) {
            $dirty |= $composer2.changed(label) ? 32 : 16;
        }
        if (($changed & 896) == 0) {
            $dirty |= $composer2.changed(on) ? 256 : 128;
        }
        if (($changed & 7168) == 0) {
            $dirty |= $composer2.changed(modifier) ? 2048 : 1024;
        }
        if ((57344 & $changed) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 16384 : 8192;
        }
        int $dirty2 = $dirty;
        if ((46811 & $dirty2) != 9362 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(431871818, $dirty2, -1, "com.dino.prueba.TimerSeg (TimerScreen.kt:276)");
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4$default(ClickableKt.clickable-XHw0xAI$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(modifier, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(14))), on ? colors.m317getAccent0d7_KjU() : colors.m323getPanel0d7_KjU(), (Shape) null, 2, (Object) null), false, (String) null, (Role) null, function0, 7, (Object) null), 0.0f, Dp.constructor-impl(10), 1, (Object) null);
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv2;
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv2;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            int i2 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1150102354, "C281@12934L7,281@12848L128:TimerScreen.kt#c0lho");
            long jM322getOnAccent0d7_KjU = on ? colors.m322getOnAccent0d7_KjU() : colors.m318getCream0d7_KjU();
            CompositionLocal this_$iv = DinoAppKt.getLocalBody();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            TextKt.Text--4IGK_g(label, (Modifier) null, jM322getOnAccent0d7_KjU, 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, (($dirty2 >> 3) & 14) | 196608, 0, 130970);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.dino.prueba.TimerScreenKt.TimerSeg.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer, int i3) {
                    TimerScreenKt.TimerSeg(colors, label, on, modifier, function0, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1));
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TimerBtn(final Palette colors, final String label, final boolean primary, final boolean enabled, boolean danger, final Function0<Unit> function0, Composer $composer, final int $changed, final int i) {
        boolean z;
        long bg;
        Function0 factory$iv$iv$iv;
        boolean danger2;
        Composer $composer2 = $composer.startRestartGroup(1878298892);
        ComposerKt.sourceInformation($composer2, "C(TimerBtn)P(!1,3,5,2)292@13256L387:TimerScreen.kt#c0lho");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 14) == 0) {
            $dirty |= $composer2.changed(colors) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 112) == 0) {
            $dirty |= $composer2.changed(label) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 896) == 0) {
            $dirty |= $composer2.changed(primary) ? 256 : 128;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 7168) == 0) {
            $dirty |= $composer2.changed(enabled) ? 2048 : 1024;
        }
        int i2 = i & 16;
        if (i2 != 0) {
            $dirty |= 24576;
            z = danger;
        } else if ((57344 & $changed) == 0) {
            z = danger;
            $dirty |= $composer2.changed(z) ? 16384 : 8192;
        } else {
            z = danger;
        }
        if ((i & 32) != 0) {
            $dirty |= 196608;
        } else if ((458752 & $changed) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 131072 : 65536;
        }
        int $dirty2 = $dirty;
        if ((374491 & $dirty2) != 74898 || !$composer2.getSkipping()) {
            boolean danger3 = i2 != 0 ? false : z;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1878298892, $dirty2, -1, "com.dino.prueba.TimerBtn (TimerScreen.kt:286)");
            }
            if (danger3) {
                bg = colors.m319getHot0d7_KjU();
            } else {
                bg = primary ? colors.m317getAccent0d7_KjU() : colors.m323getPanel0d7_KjU();
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4$default(ClickableKt.clickable-XHw0xAI$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16))), bg, (Shape) null, 2, (Object) null), enabled, (String) null, (Role) null, function0, 6, (Object) null), 0.0f, Dp.constructor-impl(14), 1, (Object) null);
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv2;
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv2;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            int i4 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 467124202, "C296@13577L7,296@13476L161:TimerScreen.kt#c0lho");
            long jM322getOnAccent0d7_KjU = (primary || danger3) ? colors.m322getOnAccent0d7_KjU() : colors.m318getCream0d7_KjU();
            CompositionLocal this_$iv = DinoAppKt.getLocalBody();
            danger2 = danger3;
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            TextKt.Text--4IGK_g(label, (Modifier) null, jM322getOnAccent0d7_KjU, TextUnitKt.getSp(15), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, (($dirty2 >> 3) & 14) | 199680, 0, 130962);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
            danger2 = z;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final boolean z2 = danger2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.dino.prueba.TimerScreenKt.TimerBtn.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer, int i5) {
                    TimerScreenKt.TimerBtn(colors, label, primary, enabled, z2, function0, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1), i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TimeField(final Palette colors, final String label, final int value, final int max, final Modifier modifier, final Function1<? super Integer, Unit> function1, Composer $composer, final int $changed) {
        Function0 factory$iv$iv$iv;
        Object value$iv;
        Composer $composer2 = $composer.startRestartGroup(1000632434);
        ComposerKt.sourceInformation($composer2, "C(TimeField)P(!2,5)302@13786L915:TimerScreen.kt#c0lho");
        int $dirty = $changed;
        if (($changed & 14) == 0) {
            $dirty |= $composer2.changed(colors) ? 4 : 2;
        }
        if (($changed & 112) == 0) {
            $dirty |= $composer2.changed(label) ? 32 : 16;
        }
        if (($changed & 896) == 0) {
            $dirty |= $composer2.changed(value) ? 256 : 128;
        }
        if (($changed & 7168) == 0) {
            $dirty |= $composer2.changed(max) ? 2048 : 1024;
        }
        if ((57344 & $changed) == 0) {
            $dirty |= $composer2.changed(modifier) ? 16384 : 8192;
        }
        if (($changed & 458752) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 131072 : 65536;
        }
        int $dirty2 = $dirty;
        if ((374491 & $dirty2) == 74898 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1000632434, $dirty2, -1, "com.dino.prueba.TimeField (TimerScreen.kt:301)");
            }
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
            int $changed$iv = (($dirty2 >> 12) & 14) | 384;
            ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, (($changed$iv >> 3) & 14) | (($changed$iv >> 3) & 112));
            int $changed$iv$iv = ($changed$iv << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv2;
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv2;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i2 = (($changed$iv >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1978029445, "C303@13922L7,303@13865L83,304@13957L29,311@14330L7,307@14094L152,305@13995L700:TimerScreen.kt#c0lho");
            long jM321getMuted0d7_KjU = colors.m321getMuted0d7_KjU();
            CompositionLocal this_$iv = DinoAppKt.getLocalBody();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            TextKt.Text--4IGK_g(label, (Modifier) null, jM321getMuted0d7_KjU, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, (($dirty2 >> 3) & 14) | 3072, 0, 130994);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer2, 6);
            String strPadStart = kotlin.text.StringsKt.padStart(String.valueOf(value), 2, '0');
            long jM318getCream0d7_KjU = colors.m318getCream0d7_KjU();
            CompositionLocal this_$iv2 = DinoAppKt.getLocalDisplay();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer2.consume(this_$iv2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            TextStyle textStyle = new TextStyle(jM318getCream0d7_KjU, TextUnitKt.getSp(22), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) objConsume2, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, TextAlign.Companion.getCenter-e0LSkKk(), 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16744412, (DefaultConstructorMarker) null);
            Brush solidColor = new SolidColor(colors.m317getAccent0d7_KjU(), (DefaultConstructorMarker) null);
            KeyboardOptions keyboardOptions = new KeyboardOptions(0, (Boolean) null, KeyboardType.Companion.getNumber-PjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
            Modifier modifier2 = PaddingKt.padding-VpY3zN4$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(14))), colors.m323getPanel0d7_KjU(), (Shape) null, 2, (Object) null), 0.0f, Dp.constructor-impl(12), 1, (Object) null);
            $composer2.startReplaceGroup(1598767234);
            ComposerKt.sourceInformation($composer2, "CC(remember):TimerScreen.kt#9igjgp");
            boolean invalid$iv = ((458752 & $dirty2) == 131072) | (($dirty2 & 7168) == 2048);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                value$iv = (Function1) new Function1<String, Unit>() { // from class: com.dino.prueba.TimerScreenKt$TimeField$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1) throws IOException {
                        invoke((String) p1);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(String raw) throws IOException {
                        Intrinsics.checkNotNullParameter(raw, "raw");
                        String $this$filterTo$iv$iv = raw;
                        Appendable destination$iv$iv = new StringBuilder();
                        int length = $this$filterTo$iv$iv.length();
                        for (int index$iv$iv = 0; index$iv$iv < length; index$iv$iv++) {
                            char element$iv$iv = $this$filterTo$iv$iv.charAt(index$iv$iv);
                            if (Character.isDigit(element$iv$iv)) {
                                destination$iv$iv.append(element$iv$iv);
                            }
                        }
                        String string = ((StringBuilder) destination$iv$iv).toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        Integer intOrNull = kotlin.text.StringsKt.toIntOrNull(kotlin.text.StringsKt.take(string, 2));
                        int next = intOrNull != null ? intOrNull.intValue() : 0;
                        function1.invoke(Integer.valueOf(RangesKt.coerceIn(next, 0, max)));
                    }
                };
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            $composer2.endReplaceGroup();
            BasicTextFieldKt.BasicTextField(strPadStart, (Function1) value$iv, modifier2, false, false, textStyle, keyboardOptions, (KeyboardActions) null, true, 0, 0, (VisualTransformation) null, (Function1) null, (MutableInteractionSource) null, solidColor, (Function3) null, $composer2, 102236160, 0, 48792);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.dino.prueba.TimerScreenKt.TimeField.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer, int i3) {
                    TimerScreenKt.TimeField(colors, label, value, max, modifier, function1, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1));
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TimerField(final Palette colors, final String value, final String hint, int minLines, final Function1<? super String, Unit> function1, Composer $composer, final int $changed, final int i) {
        int i2;
        int minLines2;
        Composer $composer2 = $composer.startRestartGroup(1662600523);
        ComposerKt.sourceInformation($composer2, "C(TimerField)P(!1,4)325@14987L7,329@15264L196,322@14839L628:TimerScreen.kt#c0lho");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 14) == 0) {
            $dirty |= $composer2.changed(colors) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 112) == 0) {
            $dirty |= $composer2.changed(value) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 896) == 0) {
            $dirty |= $composer2.changed(hint) ? 256 : 128;
        }
        int i3 = i & 8;
        if (i3 != 0) {
            $dirty |= 3072;
            i2 = minLines;
        } else if (($changed & 7168) == 0) {
            i2 = minLines;
            $dirty |= $composer2.changed(i2) ? 2048 : 1024;
        } else {
            i2 = minLines;
        }
        if ((i & 16) != 0) {
            $dirty |= 24576;
        } else if ((57344 & $changed) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 16384 : 8192;
        }
        if ((46811 & $dirty) == 9362 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            minLines2 = i2;
        } else {
            int minLines3 = i3 != 0 ? 1 : i2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1662600523, $dirty, -1, "com.dino.prueba.TimerField (TimerScreen.kt:321)");
            }
            long jM318getCream0d7_KjU = colors.m318getCream0d7_KjU();
            CompositionLocal this_$iv = DinoAppKt.getLocalBody();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            BasicTextFieldKt.BasicTextField(value, function1, PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(14))), colors.m323getPanel0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(14), Dp.constructor-impl(12)), false, false, new TextStyle(jM318getCream0d7_KjU, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) objConsume, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777180, (DefaultConstructorMarker) null), (KeyboardOptions) null, (KeyboardActions) null, false, 0, minLines3, (VisualTransformation) null, (Function1) null, (MutableInteractionSource) null, new SolidColor(colors.m317getAccent0d7_KjU(), (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(1591613909, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: com.dino.prueba.TimerScreenKt.TimerField.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                    invoke((Function2<? super Composer, ? super Integer, Unit>) p1, (Composer) p2, ((Number) p3).intValue());
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Code duplicated, block: B:35:0x014b  */
                /* JADX WARN: Code duplicated, block: B:36:0x01ae  */
                /* JADX WARN: Code duplicated, block: B:39:0x01e8  */
                /* JADX WARN: Code duplicated, block: B:42:? A[RETURN, SYNTHETIC] */
                public final void invoke(Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer3, int $changed2) {
                    MeasurePolicy measurePolicy$iv;
                    Composer $composer4;
                    Intrinsics.checkNotNullParameter(function2, "inner");
                    ComposerKt.sourceInformation($composer3, "C330@15287L163:TimerScreen.kt#c0lho");
                    int $dirty2 = $changed2;
                    if (($changed2 & 14) == 0) {
                        $dirty2 |= $composer3.changedInstance(function2) ? 4 : 2;
                    }
                    if (($dirty2 & 91) != 18 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1591613909, $dirty2, -1, "com.dino.prueba.TimerField.<anonymous> (TimerScreen.kt:330)");
                        }
                        String str = value;
                        Palette palette = colors;
                        String str2 = hint;
                        ComposerKt.sourceInformationMarkerStart($composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                        Modifier modifier$iv = Modifier.Companion;
                        Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
                        MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                        int $changed$iv$iv = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                        CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
                        Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            $composer3.createNode(factory$iv$iv$iv);
                        } else {
                            $composer3.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                            measurePolicy$iv = measurePolicy$iv2;
                            if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                            }
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                            int i4 = ($changed$iv$iv$iv >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                            BoxScope boxScope = BoxScopeInstance.INSTANCE;
                            int i5 = ((0 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, -1541670289, "C332@15429L7:TimerScreen.kt#c0lho");
                            $composer3.startReplaceGroup(-326825988);
                            ComposerKt.sourceInformation($composer3, "331@15386L7,331@15330L82");
                            if (kotlin.text.StringsKt.isBlank(str)) {
                                long jM321getMuted0d7_KjU = palette.m321getMuted0d7_KjU();
                                CompositionLocal this_$iv2 = DinoAppKt.getLocalBody();
                                ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                                Object objConsume2 = $composer3.consume(this_$iv2);
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                $composer4 = $composer3;
                                TextKt.Text--4IGK_g(str2, (Modifier) null, jM321getMuted0d7_KjU, TextUnitKt.getSp(15), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume2, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer4, 3072, 0, 130994);
                            } else {
                                $composer4 = $composer3;
                            }
                            $composer4.endReplaceGroup();
                            Composer $composer5 = $composer4;
                            function2.invoke($composer5, Integer.valueOf($dirty2 & 14));
                            ComposerKt.sourceInformationMarkerEnd($composer5);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            $composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        measurePolicy$iv = measurePolicy$iv2;
                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                        int i6 = ($changed$iv$iv$iv >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                        BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                        int i7 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1541670289, "C332@15429L7:TimerScreen.kt#c0lho");
                        $composer3.startReplaceGroup(-326825988);
                        ComposerKt.sourceInformation($composer3, "331@15386L7,331@15330L82");
                        if (kotlin.text.StringsKt.isBlank(str)) {
                            long jM321getMuted0d7_KjU2 = palette.m321getMuted0d7_KjU();
                            CompositionLocal this_$iv3 = DinoAppKt.getLocalBody();
                            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                            Object objConsume3 = $composer3.consume(this_$iv3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            $composer4 = $composer3;
                            TextKt.Text--4IGK_g(str2, (Modifier) null, jM321getMuted0d7_KjU2, TextUnitKt.getSp(15), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume3, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer4, 3072, 0, 130994);
                        } else {
                            $composer4 = $composer3;
                        }
                        $composer4.endReplaceGroup();
                        Composer $composer6 = $composer4;
                        function2.invoke($composer6, Integer.valueOf($dirty2 & 14));
                        ComposerKt.sourceInformationMarkerEnd($composer6);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }
            }, $composer2, 54), $composer2, (($dirty >> 3) & 14) | (($dirty >> 9) & 112), (($dirty >> 9) & 14) | 196608, 15320);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            minLines2 = minLines3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final int i4 = minLines2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.dino.prueba.TimerScreenKt.TimerField.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer, int i5) {
                    TimerScreenKt.TimerField(colors, value, hint, i4, function1, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1), i);
                }
            });
        }
    }
}
