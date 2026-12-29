package com.dino.prueba;

import android.content.Context;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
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
import androidx.compose.material.icons.rounded.FavoriteKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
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
import androidx.compose.ui.window.AndroidDialog_androidKt;
import androidx.compose.ui.window.DialogProperties;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONException;

/* JADX INFO: compiled from: DonacionesScreen.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u001aR\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\fH\u0003ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a+\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00052\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u0012H\u0007¢\u0006\u0002\u0010\u0013\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0014²\u0006\u0010\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X\u008a\u008e\u0002²\u0006\n\u0010\u0018\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010\u0019\u001a\u00020\u001aX\u008a\u008e\u0002²\u0006\n\u0010\u001b\u001a\u00020\u001aX\u008a\u008e\u0002²\u0006\n\u0010\u001c\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010\u001d\u001a\u00020\u001aX\u008a\u008e\u0002²\u0006\n\u0010\u001e\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010\u001f\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010 \u001a\u00020\u0005X\u008a\u008e\u0002"}, d2 = {"Campo", "", "colors", "Lcom/dino/prueba/Palette;", "value", "", "hint", "height", "Landroidx/compose/ui/unit/Dp;", "keyboard", "Landroidx/compose/ui/text/input/KeyboardType;", "onChange", "Lkotlin/Function1;", "Campo-wNKB57c", "(Lcom/dino/prueba/Palette;Ljava/lang/String;Ljava/lang/String;FILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "DonacionesScreen", "lang", "onBack", "Lkotlin/Function0;", "(Lcom/dino/prueba/Palette;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_debug", "voices", "", "Lcom/dino/prueba/DonateClient$Voice;", "estado", "comentado", "", "ask", "monto", "busy", "error", "nombre", "mensaje"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class DonacionesScreenKt {
    /* JADX WARN: Code duplicated, block: B:100:0x0524  */
    /* JADX WARN: Code duplicated, block: B:101:0x0528  */
    /* JADX WARN: Code duplicated, block: B:104:0x0557  */
    /* JADX WARN: Code duplicated, block: B:107:0x056a  */
    /* JADX WARN: Code duplicated, block: B:108:0x056d  */
    /* JADX WARN: Code duplicated, block: B:112:0x068e  */
    /* JADX WARN: Code duplicated, block: B:115:0x069a  */
    /* JADX WARN: Code duplicated, block: B:116:0x06a0  */
    /* JADX WARN: Code duplicated, block: B:119:0x06d3  */
    /* JADX WARN: Code duplicated, block: B:123:0x06e9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:127:0x0899  */
    /* JADX WARN: Code duplicated, block: B:130:0x08a5  */
    /* JADX WARN: Code duplicated, block: B:131:0x08a9  */
    /* JADX WARN: Code duplicated, block: B:134:0x08d8  */
    /* JADX WARN: Code duplicated, block: B:138:0x08ee A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:142:0x0a39  */
    /* JADX WARN: Code duplicated, block: B:145:0x0a45  */
    /* JADX WARN: Code duplicated, block: B:146:0x0a4b  */
    /* JADX WARN: Code duplicated, block: B:149:0x0a7c  */
    /* JADX WARN: Code duplicated, block: B:153:0x0a92 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:157:0x0bb9  */
    /* JADX WARN: Code duplicated, block: B:160:0x0bc5  */
    /* JADX WARN: Code duplicated, block: B:161:0x0bcb  */
    /* JADX WARN: Code duplicated, block: B:164:0x0bfe  */
    /* JADX WARN: Code duplicated, block: B:168:0x0c14 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:172:0x0e24  */
    /* JADX WARN: Code duplicated, block: B:173:0x0e3c  */
    /* JADX WARN: Code duplicated, block: B:176:0x0ee1  */
    /* JADX WARN: Code duplicated, block: B:179:0x0eed  */
    /* JADX WARN: Code duplicated, block: B:180:0x0ef3  */
    /* JADX WARN: Code duplicated, block: B:183:0x0f26  */
    /* JADX WARN: Code duplicated, block: B:187:0x0f3c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:191:0x1084  */
    /* JADX WARN: Code duplicated, block: B:194:0x1105  */
    /* JADX WARN: Code duplicated, block: B:197:0x1186  */
    /* JADX WARN: Code duplicated, block: B:202:0x120c  */
    /* JADX WARN: Code duplicated, block: B:205:0x1288  */
    /* JADX WARN: Code duplicated, block: B:207:0x1337  */
    /* JADX WARN: Code duplicated, block: B:210:0x1343  */
    /* JADX WARN: Code duplicated, block: B:211:0x1347  */
    /* JADX WARN: Code duplicated, block: B:214:0x1374  */
    /* JADX WARN: Code duplicated, block: B:218:0x1388 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:222:0x1511  */
    /* JADX WARN: Code duplicated, block: B:223:0x1527  */
    /* JADX WARN: Code duplicated, block: B:226:0x161b  */
    /* JADX WARN: Code duplicated, block: B:227:0x162d  */
    /* JADX WARN: Code duplicated, block: B:230:0x1651  */
    /* JADX WARN: Code duplicated, block: B:231:0x1656  */
    /* JADX WARN: Code duplicated, block: B:233:0x1783  */
    /* JADX WARN: Code duplicated, block: B:236:0x17bd  */
    /* JADX WARN: Code duplicated, block: B:241:0x1846  */
    /* JADX WARN: Code duplicated, block: B:243:0x1989  */
    /* JADX WARN: Code duplicated, block: B:246:0x1995  */
    /* JADX WARN: Code duplicated, block: B:247:0x199b  */
    /* JADX WARN: Code duplicated, block: B:250:0x19ce  */
    /* JADX WARN: Code duplicated, block: B:254:0x19e4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:259:0x1a52  */
    /* JADX WARN: Code duplicated, block: B:261:0x1b35  */
    /* JADX WARN: Code duplicated, block: B:264:0x1b41  */
    /* JADX WARN: Code duplicated, block: B:265:0x1b47  */
    /* JADX WARN: Code duplicated, block: B:268:0x1b7a  */
    /* JADX WARN: Code duplicated, block: B:272:0x1b90 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:276:0x1c4f  */
    /* JADX WARN: Code duplicated, block: B:279:0x1c5b  */
    /* JADX WARN: Code duplicated, block: B:280:0x1c61  */
    /* JADX WARN: Code duplicated, block: B:283:0x1c94  */
    /* JADX WARN: Code duplicated, block: B:287:0x1caa A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:291:0x1d86  */
    /* JADX WARN: Code duplicated, block: B:294:0x1d92  */
    /* JADX WARN: Code duplicated, block: B:295:0x1d98  */
    /* JADX WARN: Code duplicated, block: B:298:0x1dcb  */
    /* JADX WARN: Code duplicated, block: B:302:0x1de1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:306:0x1f2a  */
    /* JADX WARN: Code duplicated, block: B:309:0x1f36  */
    /* JADX WARN: Code duplicated, block: B:310:0x1f3c  */
    /* JADX WARN: Code duplicated, block: B:313:0x1f6f  */
    /* JADX WARN: Code duplicated, block: B:317:0x1f85 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:321:0x2196  */
    /* JADX WARN: Code duplicated, block: B:324:0x21e7  */
    /* JADX WARN: Code duplicated, block: B:326:0x2204  */
    /* JADX WARN: Code duplicated, block: B:327:0x2218  */
    /* JADX WARN: Code duplicated, block: B:329:0x225a  */
    /* JADX WARN: Code duplicated, block: B:332:0x226a  */
    /* JADX WARN: Code duplicated, block: B:97:0x0518  */
    public static final void DonacionesScreen(final Palette colors, final String lang, final Function0<Unit> function0, Composer $composer, final int $changed) throws JSONException {
        Object value$iv$iv;
        Object value$iv;
        Object value$iv2;
        Object value$iv3;
        Object value$iv4;
        Object value$iv5;
        Object value$iv6;
        Object value$iv7;
        Object value$iv8;
        Object obj;
        Object value$iv9;
        Function0 factory$iv$iv$iv;
        MutableState error$delegate;
        Arrangement.Horizontal horizontalArrangement$iv;
        MeasurePolicy measurePolicy$iv;
        int compositeKeyHash$iv$iv;
        Function0 factory$iv$iv$iv2;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        MeasurePolicy measurePolicy$iv2;
        Arrangement.Horizontal horizontalArrangement$iv2;
        MutableState error$delegate2;
        int compositeKeyHash$iv$iv2;
        Function0 factory$iv$iv$iv3;
        Function0 factory$iv$iv$iv4;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        String str;
        int compositeKeyHash$iv$iv3;
        Function0 factory$iv$iv$iv5;
        Composer $this$Layout_u24lambda_u240$iv$iv3;
        int compositeKeyHash$iv$iv4;
        Function0 factory$iv$iv$iv6;
        Function0 factory$iv$iv$iv7;
        Composer $this$Layout_u24lambda_u240$iv$iv4;
        int compositeKeyHash$iv$iv5;
        Function0 factory$iv$iv$iv8;
        Function0 factory$iv$iv$iv9;
        Composer $this$Layout_u24lambda_u240$iv$iv5;
        Object value$iv10;
        final MutableState ask$delegate;
        final MutableState error$delegate3;
        MutableState ask$delegate2;
        final MutableState error$delegate4;
        int compositeKeyHash$iv$iv6;
        Function0 factory$iv$iv$iv10;
        Function0 factory$iv$iv$iv11;
        Composer $this$Layout_u24lambda_u240$iv$iv6;
        Composer $composer2;
        String str2;
        String str3;
        String str4;
        String str5;
        int i;
        Composer $composer3;
        Composer $composer4;
        String str6;
        Composer $composer5;
        Object it$iv;
        final MutableState busy$delegate;
        final MutableState ask$delegate3;
        final MutableState error$delegate5;
        Object value$iv11;
        int $i$f$Layout;
        String str7;
        int compositeKeyHash$iv$iv7;
        CompositionLocalMap localMap$iv$iv;
        Function0 factory$iv$iv$iv12;
        Function0 factory$iv$iv$iv13;
        Composer $this$Layout_u24lambda_u240$iv$iv7;
        int $changed$iv;
        Composer $composer$iv;
        int i2;
        int $changed2;
        Composer $composer6;
        Iterable $this$forEach$iv;
        int $i$f$forEach;
        int compositeKeyHash$iv$iv8;
        Function0 factory$iv$iv$iv14;
        Function0 factory$iv$iv$iv15;
        Composer $this$Layout_u24lambda_u240$iv$iv8;
        Composer $composer$iv2;
        int compositeKeyHash$iv$iv9;
        Function0 factory$iv$iv$iv16;
        Function0 factory$iv$iv$iv17;
        Composer $this$Layout_u24lambda_u240$iv$iv9;
        int compositeKeyHash$iv$iv10;
        Function0 factory$iv$iv$iv18;
        Function0 factory$iv$iv$iv19;
        Composer $this$Layout_u24lambda_u240$iv$iv10;
        int compositeKeyHash$iv$iv11;
        Function0 factory$iv$iv$iv20;
        Function0 factory$iv$iv$iv21;
        Composer $this$Layout_u24lambda_u240$iv$iv11;
        int compositeKeyHash$iv$iv12;
        Function0 factory$iv$iv$iv22;
        Composer $this$Layout_u24lambda_u240$iv$iv12;
        Object value$iv12;
        final MutableState nombre$delegate;
        Object it$iv2;
        final MutableState mensaje$delegate;
        Object value$iv13;
        String save;
        Intrinsics.checkNotNullParameter(colors, "colors");
        Intrinsics.checkNotNullParameter(lang, "lang");
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Composer $composer7 = $composer.startRestartGroup(-2052588774);
        ComposerKt.sourceInformation($composer7, "C(DonacionesScreen)61@2747L7,62@2771L24,63@2814L57,64@2890L31,65@2943L34,66@2993L34,67@3045L36,68@3098L34,69@3150L31,70@3200L31,71@3251L31,79@3542L199,85@3747L304,97@4144L9662,252@13857L42,252@13901L2865,252@13831L2935:DonacionesScreen.kt#c0lho");
        int $dirty = $changed;
        if (($changed & 14) == 0) {
            $dirty |= $composer7.changed(colors) ? 4 : 2;
        }
        if (($changed & 112) == 0) {
            $dirty |= $composer7.changed(lang) ? 32 : 16;
        }
        if (($changed & 896) == 0) {
            $dirty |= $composer7.changedInstance(function0) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 731) == 146 && $composer7.getSkipping()) {
            $composer7.skipToGroupEnd();
            $composer5 = $composer7;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2052588774, $dirty2, -1, "com.dino.prueba.DonacionesScreen (DonacionesScreen.kt:59)");
            }
            final DonacionesTexts t = DonacionesTexts.INSTANCE.of(lang);
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer7.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer7);
            final Context context = (Context) objConsume;
            ComposerKt.sourceInformationMarkerStart($composer7, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer7, -954367824, "CC(remember):Effects.kt#9igjgp");
            Object it$iv$iv = $composer7.rememberedValue();
            if (it$iv$iv == Composer.Companion.getEmpty()) {
                value$iv$iv = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer7));
                $composer7.updateRememberedValue(value$iv$iv);
            } else {
                value$iv$iv = it$iv$iv;
            }
            CompositionScopedCoroutineScopeCanceller wrapper$iv = (CompositionScopedCoroutineScopeCanceller) value$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer7);
            final CoroutineScope scope = wrapper$iv.getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd($composer7);
            $composer7.startReplaceGroup(-230812104);
            ComposerKt.sourceInformation($composer7, "CC(remember):DonacionesScreen.kt#9igjgp");
            Object it$iv3 = $composer7.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                value$iv = SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer7.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv3;
            }
            final MutableState voices$delegate = (MutableState) value$iv;
            $composer7.endReplaceGroup();
            $composer7.startReplaceGroup(-230809698);
            ComposerKt.sourceInformation($composer7, "CC(remember):DonacionesScreen.kt#9igjgp");
            Object it$iv4 = $composer7.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                value$iv2 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer7.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv4;
            }
            final MutableState estado$delegate = (MutableState) value$iv2;
            $composer7.endReplaceGroup();
            $composer7.startReplaceGroup(-230807999);
            ComposerKt.sourceInformation($composer7, "CC(remember):DonacionesScreen.kt#9igjgp");
            Object it$iv5 = $composer7.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                value$iv3 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer7.updateRememberedValue(value$iv3);
            } else {
                value$iv3 = it$iv5;
            }
            final MutableState comentado$delegate = (MutableState) value$iv3;
            $composer7.endReplaceGroup();
            $composer7.startReplaceGroup(-230806399);
            ComposerKt.sourceInformation($composer7, "CC(remember):DonacionesScreen.kt#9igjgp");
            Object it$iv6 = $composer7.rememberedValue();
            if (it$iv6 == Composer.Companion.getEmpty()) {
                value$iv4 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer7.updateRememberedValue(value$iv4);
            } else {
                value$iv4 = it$iv6;
            }
            MutableState ask$delegate4 = (MutableState) value$iv4;
            $composer7.endReplaceGroup();
            $composer7.startReplaceGroup(-230804733);
            ComposerKt.sourceInformation($composer7, "CC(remember):DonacionesScreen.kt#9igjgp");
            Object it$iv7 = $composer7.rememberedValue();
            if (it$iv7 == Composer.Companion.getEmpty()) {
                value$iv5 = SnapshotStateKt.mutableStateOf$default("2.000", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer7.updateRememberedValue(value$iv5);
            } else {
                value$iv5 = it$iv7;
            }
            final MutableState monto$delegate = (MutableState) value$iv5;
            $composer7.endReplaceGroup();
            $composer7.startReplaceGroup(-230803039);
            ComposerKt.sourceInformation($composer7, "CC(remember):DonacionesScreen.kt#9igjgp");
            Object it$iv8 = $composer7.rememberedValue();
            if (it$iv8 == Composer.Companion.getEmpty()) {
                value$iv6 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer7.updateRememberedValue(value$iv6);
            } else {
                value$iv6 = it$iv8;
            }
            final MutableState busy$delegate2 = (MutableState) value$iv6;
            $composer7.endReplaceGroup();
            $composer7.startReplaceGroup(-230801378);
            ComposerKt.sourceInformation($composer7, "CC(remember):DonacionesScreen.kt#9igjgp");
            Object it$iv9 = $composer7.rememberedValue();
            if (it$iv9 == Composer.Companion.getEmpty()) {
                value$iv7 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer7.updateRememberedValue(value$iv7);
            } else {
                value$iv7 = it$iv9;
            }
            MutableState error$delegate6 = (MutableState) value$iv7;
            $composer7.endReplaceGroup();
            $composer7.startReplaceGroup(-230799778);
            ComposerKt.sourceInformation($composer7, "CC(remember):DonacionesScreen.kt#9igjgp");
            Object it$iv10 = $composer7.rememberedValue();
            if (it$iv10 == Composer.Companion.getEmpty()) {
                value$iv8 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer7.updateRememberedValue(value$iv8);
            } else {
                value$iv8 = it$iv10;
            }
            MutableState nombre$delegate2 = (MutableState) value$iv8;
            $composer7.endReplaceGroup();
            $composer7.startReplaceGroup(-230798146);
            ComposerKt.sourceInformation($composer7, "CC(remember):DonacionesScreen.kt#9igjgp");
            Object it$iv11 = $composer7.rememberedValue();
            if (it$iv11 == Composer.Companion.getEmpty()) {
                obj = null;
                value$iv9 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer7.updateRememberedValue(value$iv9);
            } else {
                obj = null;
                value$iv9 = it$iv11;
            }
            MutableState mensaje$delegate2 = (MutableState) value$iv9;
            $composer7.endReplaceGroup();
            Object obj2 = obj;
            EffectsKt.LaunchedEffect(Unit.INSTANCE, new AnonymousClass1(t, context, voices$delegate, estado$delegate, comentado$delegate, error$delegate6, null), $composer7, 70);
            EffectsKt.LaunchedEffect(DonacionesScreen$lambda$4(estado$delegate), new AnonymousClass2(estado$delegate, context, voices$delegate, comentado$delegate, null), $composer7, 64);
            boolean puedeComentar = (Intrinsics.areEqual(DonacionesScreen$lambda$4(estado$delegate), "aprobado") || Intrinsics.areEqual(DonacionesScreen$lambda$4(estado$delegate), "comentado")) && !DonacionesScreen$lambda$7(comentado$delegate);
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4$default(WindowInsetsPadding_androidKt.navigationBarsPadding(WindowInsetsPadding_androidKt.statusBarsPadding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, obj2))), Dp.constructor-impl(18), 0.0f, 2, obj2);
            ComposerKt.sourceInformationMarkerStart($composer7, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer7, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer7, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv13 = ComposablesKt.getCurrentCompositeKeyHash($composer7, 0);
            CompositionLocalMap localMap$iv$iv2 = $composer7.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer7, modifier$iv);
            Function0 factory$iv$iv$iv23 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer7, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer7.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer7.startReusableNode();
            if ($composer7.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv23;
                $composer7.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv23;
                $composer7.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv13 = Updater.constructor-impl($composer7);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv13, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv13, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv13.getInserting()) {
                error$delegate = error$delegate6;
            } else {
                error$delegate = error$delegate6;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv13.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv13))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv13, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i3 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer7, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                int i4 = ((0 >> 6) & 112) | 6;
                ColumnScope $this$DonacionesScreen_u24lambda_u2443 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer7, 699650509, "C100@4272L619,109@4900L22,110@4973L21,110@4931L8869:DonacionesScreen.kt#c0lho");
                Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(8), 1, (Object) null);
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer7, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer7, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                int $changed$iv$iv2 = (390 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer7, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer7, 0);
                CompositionLocalMap localMap$iv$iv3 = $composer7.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer7, modifier$iv2);
                factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer7, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer7.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer7.startReusableNode();
                if ($composer7.getInserting()) {
                    $composer7.createNode(factory$iv$iv$iv2);
                } else {
                    $composer7.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer7);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    measurePolicy$iv2 = measurePolicy$iv;
                    horizontalArrangement$iv2 = horizontalArrangement$iv;
                } else {
                    measurePolicy$iv2 = measurePolicy$iv;
                    horizontalArrangement$iv2 = horizontalArrangement$iv;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                    int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer7, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScope rowScope = RowScopeInstance.INSTANCE;
                    int i6 = ((390 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer7, -1624418279, "C101@4388L314,107@4777L7,107@4715L166:DonacionesScreen.kt#c0lho");
                    error$delegate2 = error$delegate;
                    Modifier modifier$iv3 = ClickableKt.clickable-XHw0xAI$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(42)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(14))), colors.m323getPanel0d7_KjU(), (Shape) null, 2, (Object) null), false, (String) null, (Role) null, function0, 7, (Object) null);
                    Alignment contentAlignment$iv = Alignment.Companion.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer7, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                    int $changed$iv$iv3 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer7, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer7, 0);
                    CompositionLocalMap localMap$iv$iv4 = $composer7.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer7, modifier$iv3);
                    factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer7, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer7.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer7.startReusableNode();
                    if ($composer7.getInserting()) {
                        factory$iv$iv$iv4 = factory$iv$iv$iv3;
                        $composer7.createNode(factory$iv$iv$iv4);
                    } else {
                        factory$iv$iv$iv4 = factory$iv$iv$iv3;
                        $composer7.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer7);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv3);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                    int i7 = ($changed$iv$iv$iv3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer7, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScope boxScope = BoxScopeInstance.INSTANCE;
                    int i8 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer7, 2048270768, "C105@4654L7,105@4601L87:DonacionesScreen.kt#c0lho");
                    ImageVector arrowBack = ArrowBackKt.getArrowBack(Icons.AutoMirrored.Rounded.INSTANCE);
                    CompositionLocal this_$iv2 = StringsKt.getLocalText();
                    ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume2 = $composer7.consume(this_$iv2);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    IconKt.Icon-ww6aTOc(arrowBack, ((UiText) objConsume2).getBack(), (Modifier) null, colors.m318getCream0d7_KjU(), $composer7, 0, 4);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    $composer7.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    String title = t.getTitle();
                    long jM318getCream0d7_KjU = colors.m318getCream0d7_KjU();
                    CompositionLocal this_$iv3 = DinoAppKt.getLocalDisplay();
                    ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume3 = $composer7.consume(this_$iv3);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    TextKt.Text--4IGK_g(title, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(10), 0.0f, 0.0f, 0.0f, 14, (Object) null), jM318getCream0d7_KjU, TextUnitKt.getSp(26), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume3, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer7, 199728, 0, 130960);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    $composer7.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    DeviceIdBannerKt.DeviceIdBanner(colors, $composer7, $dirty2 & 14);
                    Modifier modifier$iv4 = ScrollKt.verticalScroll$default(ColumnScope.weight$default($this$DonacionesScreen_u24lambda_u2443, Modifier.Companion, 1.0f, false, 2, (Object) null), ScrollKt.rememberScrollState(0, $composer7, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null);
                    str = "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo";
                    ComposerKt.sourceInformationMarkerStart($composer7, -483455358, str);
                    Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer7, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv4 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer7, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer7, 0);
                    CompositionLocalMap localMap$iv$iv5 = $composer7.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer7, modifier$iv4);
                    factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer7, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer7.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer7.startReusableNode();
                    if ($composer7.getInserting()) {
                        $composer7.createNode(factory$iv$iv$iv5);
                    } else {
                        $composer7.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer7);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv4);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                    int i9 = ($changed$iv$iv$iv4 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer7, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                    int i10 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer7, -1623543397, "C111@5011L2236,247@13760L30:DonacionesScreen.kt#c0lho");
                    Modifier modifier$iv5 = PaddingKt.padding-3ABfNKs(BorderKt.border-xT4_qwU(BackgroundKt.background$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(28))), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4279899672L)), Color.box-impl(ColorKt.Color(4279046672L))}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), Dp.constructor-impl((float) 1.5d), ColorKt.Color(1207930787), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(28))), Dp.constructor-impl(14));
                    Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart($composer7, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv6 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv2, $composer7, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv5 = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer7, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer7, 0);
                    CompositionLocalMap localMap$iv$iv6 = $composer7.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer7, modifier$iv5);
                    factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer7, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer7.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer7.startReusableNode();
                    if ($composer7.getInserting()) {
                        factory$iv$iv$iv7 = factory$iv$iv$iv6;
                        $composer7.createNode(factory$iv$iv$iv7);
                    } else {
                        factory$iv$iv$iv7 = factory$iv$iv$iv6;
                        $composer7.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer7);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv5);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
                    int i11 = ($changed$iv$iv$iv5 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer7, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    int i12 = ((384 >> 6) & 112) | 6;
                    RowScope $this$DonacionesScreen_u24lambda_u2443_u24lambda_u2442_u24lambda_u2432 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer7, 2049207836, "C123@5521L43,122@5494L265,128@5776L29,129@5822L1411:DonacionesScreen.kt#c0lho");
                    Painter painterPainterResource = PainterResources_androidKt.painterResource(R.drawable.dino_donaciones, $composer7, 0);
                    String imageAlt = t.getImageAlt();
                    Modifier materialized$iv$iv6 = RowScope.weight$default($this$DonacionesScreen_u24lambda_u2443_u24lambda_u2442_u24lambda_u2432, Modifier.Companion, 0.92f, false, 2, (Object) null);
                    ImageKt.Image(painterPainterResource, imageAlt, SizeKt.height-3ABfNKs(materialized$iv$iv6, Dp.constructor-impl(148)), (Alignment) null, ContentScale.Companion.getFit(), 0.0f, (ColorFilter) null, $composer7, 24584, 104);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer7, 6);
                    Modifier modifier$iv6 = RowScope.weight$default($this$DonacionesScreen_u24lambda_u2443_u24lambda_u2442_u24lambda_u2432, Modifier.Companion, 1.08f, false, 2, (Object) null);
                    ComposerKt.sourceInformationMarkerStart($composer7, -483455358, str);
                    Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv3 = Alignment.Companion.getStart();
                    int $i$f$Column = ((0 >> 3) & 14) | ((0 >> 3) & 112);
                    MeasurePolicy measurePolicy$iv7 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer7, $i$f$Column);
                    int $changed$iv$iv6 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer7, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv5 = ComposablesKt.getCurrentCompositeKeyHash($composer7, 0);
                    CompositionLocalMap localMap$iv$iv7 = $composer7.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer7, modifier$iv6);
                    factory$iv$iv$iv8 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer7, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer7.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer7.startReusableNode();
                    if ($composer7.getInserting()) {
                        factory$iv$iv$iv9 = factory$iv$iv$iv8;
                        $composer7.createNode(factory$iv$iv$iv9);
                    } else {
                        factory$iv$iv$iv9 = factory$iv$iv$iv8;
                        $composer7.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer7);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv6 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                        $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                        $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), block$iv$iv$iv6);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
                    int i13 = ($changed$iv$iv$iv6 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer7, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                    int i14 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer7, 1293662732, "C130@5941L7,130@5875L126,131@6087L7,131@6022L166,132@6267L7,132@6209L125,138@6674L26,133@6355L860:DonacionesScreen.kt#c0lho");
                    String eyebrow = t.getEyebrow();
                    long jColor = ColorKt.Color(4294942641L);
                    CompositionLocal this_$iv4 = DinoAppKt.getLocalBody();
                    ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume4 = $composer7.consume(this_$iv4);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    TextKt.Text--4IGK_g(eyebrow, (Modifier) null, jColor, TextUnitKt.getSp(11), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume4, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer7, 200064, 0, 130962);
                    String headline = t.getHeadline();
                    long jM318getCream0d7_KjU2 = colors.m318getCream0d7_KjU();
                    CompositionLocal this_$iv5 = DinoAppKt.getLocalDisplay();
                    ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume5 = $composer7.consume(this_$iv5);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    TextKt.Text--4IGK_g(headline, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(6), 0.0f, 0.0f, 13, (Object) null), jM318getCream0d7_KjU2, TextUnitKt.getSp(20), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume5, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer7, 199728, 0, 130960);
                    String lead = t.getLead();
                    long jM321getMuted0d7_KjU = colors.m321getMuted0d7_KjU();
                    CompositionLocal this_$iv6 = DinoAppKt.getLocalBody();
                    ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume6 = $composer7.consume(this_$iv6);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    TextKt.Text--4IGK_g(lead, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(8), 0.0f, 0.0f, 13, (Object) null), jM321getMuted0d7_KjU, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume6, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer7, 3120, 0, 130992);
                    Modifier modifierBackground$default = BackgroundKt.background$default(ClipKt.clip(PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(12), 0.0f, 0.0f, 13, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(99))), Brush.Companion.horizontalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4294942641L)), Color.box-impl(ColorKt.Color(4294929288L)), Color.box-impl(ColorKt.Color(4294352973L))}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null);
                    $composer7.startReplaceGroup(-789528683);
                    ComposerKt.sourceInformation($composer7, "CC(remember):DonacionesScreen.kt#9igjgp");
                    value$iv10 = $composer7.rememberedValue();
                    if (value$iv10 == Composer.Companion.getEmpty()) {
                        ask$delegate = ask$delegate4;
                        error$delegate3 = error$delegate2;
                        value$iv10 = (Function0) new Function0<Unit>() { // from class: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$3$2$1$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            public /* bridge */ /* synthetic */ Object invoke() {
                                m192invoke();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m192invoke() {
                                DonacionesScreenKt.DonacionesScreen$lambda$11(ask$delegate, true);
                                DonacionesScreenKt.DonacionesScreen$lambda$20(error$delegate3, "");
                            }
                        };
                        $composer7.updateRememberedValue(value$iv10);
                    } else {
                        ask$delegate = ask$delegate4;
                        error$delegate3 = error$delegate2;
                    }
                    $composer7.endReplaceGroup();
                    ask$delegate2 = ask$delegate;
                    Modifier modifier$iv7 = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-XHw0xAI$default(modifierBackground$default, false, (String) null, (Role) null, (Function0) value$iv10, 7, (Object) null), Dp.constructor-impl(14), Dp.constructor-impl(10));
                    Alignment.Vertical verticalAlignment$iv3 = Alignment.Companion.getCenterVertically();
                    error$delegate4 = error$delegate3;
                    ComposerKt.sourceInformationMarkerStart($composer7, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv8 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv3, $composer7, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv7 = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer7, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv6 = ComposablesKt.getCurrentCompositeKeyHash($composer7, 0);
                    CompositionLocalMap localMap$iv$iv8 = $composer7.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer7, modifier$iv7);
                    factory$iv$iv$iv10 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer7, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer7.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer7.startReusableNode();
                    if ($composer7.getInserting()) {
                        factory$iv$iv$iv11 = factory$iv$iv$iv10;
                        $composer7.createNode(factory$iv$iv$iv11);
                    } else {
                        factory$iv$iv$iv11 = factory$iv$iv$iv10;
                        $composer7.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv6 = Updater.constructor-impl($composer7);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv8, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv7 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv6.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv6.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv6))) {
                        $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                        $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), block$iv$iv$iv7);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv8, ComposeUiNode.Companion.getSetModifier());
                    int i15 = ($changed$iv$iv$iv7 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer7, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScope rowScope2 = RowScopeInstance.INSTANCE;
                    int i16 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer7, -1989500351, "C142@6897L93,143@7015L28,144@7133L7,144@7068L125:DonacionesScreen.kt#c0lho");
                    IconKt.Icon-ww6aTOc(FavoriteKt.getFavorite(Icons.Rounded.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), ColorKt.Color(4281009936L), $composer7, 3504, 0);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer7, 6);
                    String donate = t.getDonate();
                    long jColor2 = ColorKt.Color(4281009936L);
                    CompositionLocal this_$iv7 = DinoAppKt.getLocalBody();
                    ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume7 = $composer7.consume(this_$iv7);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    TextKt.Text--4IGK_g(donate, (Modifier) null, jColor2, TextUnitKt.getSp(14), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume7, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer7, 200064, 0, 130962);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    $composer7.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    $composer7.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    $composer7.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    $composer7.startReplaceGroup(-329403655);
                    ComposerKt.sourceInformation($composer7, "149@7349L7,149@7288L129");
                    if (Intrinsics.areEqual(DonacionesScreen$lambda$4(estado$delegate), "pendiente")) {
                        String payWait = t.getPayWait();
                        long jM321getMuted0d7_KjU2 = colors.m321getMuted0d7_KjU();
                        CompositionLocal this_$iv8 = DinoAppKt.getLocalBody();
                        ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        Object objConsume8 = $composer7.consume(this_$iv8);
                        ComposerKt.sourceInformationMarkerEnd($composer7);
                        TextKt.Text--4IGK_g(payWait, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(12), 0.0f, 0.0f, 13, (Object) null), jM321getMuted0d7_KjU2, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume8, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer7, 3120, 0, 130992);
                    }
                    $composer7.endReplaceGroup();
                    $composer7.startReplaceGroup(-329398249);
                    ComposerKt.sourceInformation($composer7, "150@7516L7,150@7457L127");
                    if (Intrinsics.areEqual(DonacionesScreen$lambda$4(estado$delegate), "rechazado")) {
                        String payFail = t.getPayFail();
                        long jM319getHot0d7_KjU = colors.m319getHot0d7_KjU();
                        CompositionLocal this_$iv9 = DinoAppKt.getLocalBody();
                        ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        Object objConsume9 = $composer7.consume(this_$iv9);
                        ComposerKt.sourceInformationMarkerEnd($composer7);
                        TextKt.Text--4IGK_g(payFail, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(12), 0.0f, 0.0f, 13, (Object) null), jM319getHot0d7_KjU, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume9, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer7, 3120, 0, 130992);
                    }
                    $composer7.endReplaceGroup();
                    $composer7.startReplaceGroup(-329392887);
                    ComposerKt.sourceInformation($composer7, "151@7701L7,151@7637L132");
                    if (Intrinsics.areEqual(DonacionesScreen$lambda$4(estado$delegate), "aprobado") && !DonacionesScreen$lambda$7(comentado$delegate)) {
                        String payOk = t.getPayOk();
                        long jColor3 = ColorKt.Color(4294955225L);
                        CompositionLocal this_$iv10 = DinoAppKt.getLocalBody();
                        ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        Object objConsume10 = $composer7.consume(this_$iv10);
                        ComposerKt.sourceInformationMarkerEnd($composer7);
                        TextKt.Text--4IGK_g(payOk, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(12), 0.0f, 0.0f, 13, (Object) null), jColor3, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume10, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer7, 3504, 0, 130992);
                    }
                    $composer7.endReplaceGroup();
                    $composer7.startReplaceGroup(-329386992);
                    ComposerKt.sourceInformation($composer7, "152@7861L7,152@7797L132");
                    if (DonacionesScreen$lambda$7(comentado$delegate)) {
                        String saved = t.getSaved();
                        long jColor4 = ColorKt.Color(4294955225L);
                        CompositionLocal this_$iv11 = DinoAppKt.getLocalBody();
                        ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        Object objConsume11 = $composer7.consume(this_$iv11);
                        ComposerKt.sourceInformationMarkerEnd($composer7);
                        TextKt.Text--4IGK_g(saved, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(12), 0.0f, 0.0f, 13, (Object) null), jColor4, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume11, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer7, 3504, 0, 130992);
                    }
                    $composer7.endReplaceGroup();
                    $composer7.startReplaceGroup(-329378596);
                    ComposerKt.sourceInformation($composer7, "155@7980L3340");
                    if (puedeComentar) {
                        Modifier modifier$iv8 = PaddingKt.padding-3ABfNKs(BackgroundKt.background-bw27NRU$default(ClipKt.clip(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(12), 0.0f, 0.0f, 13, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(22))), colors.m323getPanel0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(14));
                        ComposerKt.sourceInformationMarkerStart($composer7, -483455358, str);
                        Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv4 = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv9 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer7, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv8 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer7, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv12 = ComposablesKt.getCurrentCompositeKeyHash($composer7, 0);
                        CompositionLocalMap localMap$iv$iv9 = $composer7.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer7, modifier$iv8);
                        factory$iv$iv$iv22 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv8 = (($changed$iv$iv8 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer7, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!($composer7.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer7.startReusableNode();
                        if ($composer7.getInserting()) {
                            $composer7.createNode(factory$iv$iv$iv22);
                        } else {
                            $composer7.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv12 = Updater.constructor-impl($composer7);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, measurePolicy$iv9, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, localMap$iv$iv9, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv8 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv12.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv12.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv12))) {
                            $this$Layout_u24lambda_u240$iv$iv12.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv12));
                            $this$Layout_u24lambda_u240$iv$iv12.apply(Integer.valueOf(compositeKeyHash$iv$iv12), block$iv$iv$iv8);
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, materialized$iv$iv9, ComposeUiNode.Companion.getSetModifier());
                        int i17 = ($changed$iv$iv$iv8 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer7, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
                        int i18 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer7, 2052021892, "C163@8354L7,163@8291L123,164@8496L7,164@8435L144,165@8658L7,165@8600L84,166@8737L24,166@8705L56,167@8782L29,168@8889L7,168@8832L83,169@8975L26,169@8936L65,173@9182L7,170@9022L2280:DonacionesScreen.kt#c0lho");
                        String noteTitle = t.getNoteTitle();
                        long jM318getCream0d7_KjU3 = colors.m318getCream0d7_KjU();
                        CompositionLocal this_$iv12 = DinoAppKt.getLocalBody();
                        ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        Object objConsume12 = $composer7.consume(this_$iv12);
                        ComposerKt.sourceInformationMarkerEnd($composer7);
                        TextKt.Text--4IGK_g(noteTitle, (Modifier) null, jM318getCream0d7_KjU3, TextUnitKt.getSp(16), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume12, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer7, 199680, 0, 130962);
                        String noteSub = t.getNoteSub();
                        long jM321getMuted0d7_KjU3 = colors.m321getMuted0d7_KjU();
                        CompositionLocal this_$iv13 = DinoAppKt.getLocalBody();
                        ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        Object objConsume13 = $composer7.consume(this_$iv13);
                        ComposerKt.sourceInformationMarkerEnd($composer7);
                        TextKt.Text--4IGK_g(noteSub, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(4), 0.0f, Dp.constructor-impl(10), 5, (Object) null), jM321getMuted0d7_KjU3, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume13, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer7, 3120, 0, 130992);
                        String name = t.getName();
                        long jM318getCream0d7_KjU4 = colors.m318getCream0d7_KjU();
                        CompositionLocal this_$iv14 = DinoAppKt.getLocalBody();
                        ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        Object objConsume14 = $composer7.consume(this_$iv14);
                        ComposerKt.sourceInformationMarkerEnd($composer7);
                        TextKt.Text--4IGK_g(name, (Modifier) null, jM318getCream0d7_KjU4, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume14, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer7, 3072, 0, 130994);
                        String strDonacionesScreen$lambda$22 = DonacionesScreen$lambda$22(nombre$delegate2);
                        String namePh = t.getNamePh();
                        $composer7.startReplaceGroup(620394868);
                        ComposerKt.sourceInformation($composer7, "CC(remember):DonacionesScreen.kt#9igjgp");
                        value$iv12 = $composer7.rememberedValue();
                        if (value$iv12 == Composer.Companion.getEmpty()) {
                            nombre$delegate = nombre$delegate2;
                            value$iv12 = (Function1) new Function1<String, Unit>() { // from class: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$3$2$2$1$1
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
                                    nombre$delegate.setValue(kotlin.text.StringsKt.take(it, 40));
                                }
                            };
                            $composer7.updateRememberedValue(value$iv12);
                        } else {
                            nombre$delegate = nombre$delegate2;
                        }
                        $composer7.endReplaceGroup();
                        int $i$f$Column2 = ($dirty2 & 14) | 196608;
                        str5 = "C88@4444L9:Column.kt#2w3rfo";
                        str4 = "CC(remember):DonacionesScreen.kt#9igjgp";
                        final MutableState nombre$delegate3 = nombre$delegate;
                        $composer2 = $composer7;
                        str2 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
                        str3 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                        m190CampowNKB57c(colors, strDonacionesScreen$lambda$22, namePh, 0.0f, 0, (Function1) value$iv12, $composer7, $i$f$Column2, 24);
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer7, 6);
                        String msg = t.getMsg();
                        long jM318getCream0d7_KjU5 = colors.m318getCream0d7_KjU();
                        CompositionLocal this_$iv15 = DinoAppKt.getLocalBody();
                        ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        Object objConsume15 = $composer7.consume(this_$iv15);
                        ComposerKt.sourceInformationMarkerEnd($composer7);
                        TextKt.Text--4IGK_g(msg, (Modifier) null, jM318getCream0d7_KjU5, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume15, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer7, 3072, 0, 130994);
                        String strDonacionesScreen$lambda$25 = DonacionesScreen$lambda$25(mensaje$delegate2);
                        String msgPh = t.getMsgPh();
                        float f = Dp.constructor-impl(96);
                        $composer7.startReplaceGroup(620402486);
                        ComposerKt.sourceInformation($composer7, str4);
                        it$iv2 = $composer7.rememberedValue();
                        if (it$iv2 == Composer.Companion.getEmpty()) {
                            mensaje$delegate = mensaje$delegate2;
                            value$iv13 = (Function1) new Function1<String, Unit>() { // from class: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$3$2$2$2$1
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
                                    mensaje$delegate.setValue(kotlin.text.StringsKt.take(it, 280));
                                }
                            };
                            $composer7.updateRememberedValue(value$iv13);
                        } else {
                            mensaje$delegate = mensaje$delegate2;
                            value$iv13 = it$iv2;
                        }
                        $composer7.endReplaceGroup();
                        final MutableState mensaje$delegate3 = mensaje$delegate;
                        m190CampowNKB57c(colors, strDonacionesScreen$lambda$25, msgPh, f, 0, (Function1) value$iv13, $composer7, ($dirty2 & 14) | 199680, 16);
                        if (DonacionesScreen$lambda$16(busy$delegate2)) {
                            save = t.getSaving();
                        } else {
                            save = t.getSave();
                        }
                        String str8 = save;
                        long jColor5 = ColorKt.Color(4281009936L);
                        CompositionLocal this_$iv16 = DinoAppKt.getLocalBody();
                        ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        Object objConsume16 = $composer7.consume(this_$iv16);
                        ComposerKt.sourceInformationMarkerEnd($composer7);
                        i = 0;
                        TextKt.Text--4IGK_g(str8, PaddingKt.padding-VpY3zN4(ClickableKt.clickable-XHw0xAI$default(BackgroundKt.background$default(ClipKt.clip(PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(12), 0.0f, 0.0f, 13, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(99))), Brush.Companion.horizontalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4294942641L)), Color.box-impl(ColorKt.Color(4294929288L)), Color.box-impl(ColorKt.Color(4294352973L))}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), !DonacionesScreen$lambda$16(busy$delegate2), (String) null, (Role) null, new Function0<Unit>() { // from class: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$3$2$2$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            public /* bridge */ /* synthetic */ Object invoke() {
                                m193invoke();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m193invoke() {
                                if (kotlin.text.StringsKt.trim(DonacionesScreenKt.DonacionesScreen$lambda$22(nombre$delegate3)).toString().length() < 2) {
                                    DonacionesScreenKt.DonacionesScreen$lambda$20(error$delegate4, t.getErrName());
                                } else {
                                    if (kotlin.text.StringsKt.trim(DonacionesScreenKt.DonacionesScreen$lambda$25(mensaje$delegate3)).toString().length() < 3) {
                                        DonacionesScreenKt.DonacionesScreen$lambda$20(error$delegate4, t.getErrMsg());
                                        return;
                                    }
                                    DonacionesScreenKt.DonacionesScreen$lambda$17(busy$delegate2, true);
                                    DonacionesScreenKt.DonacionesScreen$lambda$20(error$delegate4, "");
                                    BuildersKt.launch$default(scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(t, context, nombre$delegate3, mensaje$delegate3, busy$delegate2, voices$delegate, estado$delegate, comentado$delegate, error$delegate4, null), 3, (Object) null);
                                }
                            }

                            /* JADX INFO: renamed from: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$3$2$2$3$1, reason: invalid class name */
                            /* JADX INFO: compiled from: DonacionesScreen.kt */
                            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                            @DebugMetadata(c = "com.dino.prueba.DonacionesScreenKt$DonacionesScreen$3$2$2$3$1", f = "DonacionesScreen.kt", i = {}, l = {192}, m = "invokeSuspend", n = {}, s = {})
                            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                final /* synthetic */ MutableState<Boolean> $busy$delegate;
                                final /* synthetic */ MutableState<Boolean> $comentado$delegate;
                                final /* synthetic */ Context $context;
                                final /* synthetic */ MutableState<String> $error$delegate;
                                final /* synthetic */ MutableState<String> $estado$delegate;
                                final /* synthetic */ MutableState<String> $mensaje$delegate;
                                final /* synthetic */ MutableState<String> $nombre$delegate;
                                final /* synthetic */ DonacionesTexts $t;
                                final /* synthetic */ MutableState<List<DonateClient.Voice>> $voices$delegate;
                                int label;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                AnonymousClass1(DonacionesTexts donacionesTexts, Context context, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, MutableState<List<DonateClient.Voice>> mutableState4, MutableState<String> mutableState5, MutableState<Boolean> mutableState6, MutableState<String> mutableState7, Continuation<? super AnonymousClass1> continuation) {
                                    super(2, continuation);
                                    this.$t = donacionesTexts;
                                    this.$context = context;
                                    this.$nombre$delegate = mutableState;
                                    this.$mensaje$delegate = mutableState2;
                                    this.$busy$delegate = mutableState3;
                                    this.$voices$delegate = mutableState4;
                                    this.$estado$delegate = mutableState5;
                                    this.$comentado$delegate = mutableState6;
                                    this.$error$delegate = mutableState7;
                                }

                                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                    return new AnonymousClass1(this.$t, this.$context, this.$nombre$delegate, this.$mensaje$delegate, this.$busy$delegate, this.$voices$delegate, this.$estado$delegate, this.$comentado$delegate, this.$error$delegate, continuation);
                                }

                                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                    return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                                }

                                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                                /* JADX WARN: Code duplicated, block: B:37:0x00c2  */
                                public final Object invokeSuspend(Object $result) {
                                    AnonymousClass1 anonymousClass1;
                                    String errGeneral;
                                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    switch (this.label) {
                                        case 0:
                                            ResultKt.throwOnFailure($result);
                                            anonymousClass1 = this;
                                            anonymousClass1.label = 1;
                                            Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new DonacionesScreenKt$DonacionesScreen$3$2$2$3$1$data$1(anonymousClass1.$context, anonymousClass1.$nombre$delegate, anonymousClass1.$mensaje$delegate, null), (Continuation) anonymousClass1);
                                            if (objWithContext == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            $result = objWithContext;
                                            break;
                                        case 1:
                                            ResultKt.throwOnFailure($result);
                                            anonymousClass1 = this;
                                            break;
                                        default:
                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    DonateClient.Estado data = (DonateClient.Estado) $result;
                                    DonacionesScreenKt.DonacionesScreen$lambda$17(anonymousClass1.$busy$delegate, false);
                                    if (data.getOk()) {
                                        DonacionesScreenKt.DonacionesScreen$apply(anonymousClass1.$voices$delegate, anonymousClass1.$estado$delegate, anonymousClass1.$comentado$delegate, data);
                                        DonacionesScreenKt.DonacionesScreen$lambda$8(anonymousClass1.$comentado$delegate, true);
                                        anonymousClass1.$estado$delegate.setValue("comentado");
                                    } else {
                                        MutableState<String> mutableState = anonymousClass1.$error$delegate;
                                        switch (data.getError()) {
                                            case "comentario":
                                                errGeneral = anonymousClass1.$t.getErrMsg();
                                                break;
                                            case "limite":
                                                errGeneral = anonymousClass1.$t.getErrLimit();
                                                break;
                                            case "nombre":
                                                errGeneral = anonymousClass1.$t.getErrName();
                                                break;
                                            case "repetido":
                                                errGeneral = anonymousClass1.$t.getErrRepeat();
                                                break;
                                            case "pago":
                                                errGeneral = anonymousClass1.$t.getErrPay();
                                                break;
                                            default:
                                                errGeneral = anonymousClass1.$t.getErrGeneral();
                                                break;
                                        }
                                        DonacionesScreenKt.DonacionesScreen$lambda$20(mutableState, errGeneral);
                                    }
                                    return Unit.INSTANCE;
                                }
                            }
                        }, 6, (Object) null), Dp.constructor-impl(16), Dp.constructor-impl(10)), jColor5, 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume16, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer7, 196992, 0, 130968);
                        ComposerKt.sourceInformationMarkerEnd($composer7);
                        ComposerKt.sourceInformationMarkerEnd($composer7);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                    } else {
                        $composer2 = $composer7;
                        str2 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
                        str3 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                        str4 = "CC(remember):DonacionesScreen.kt#9igjgp";
                        str5 = "C88@4444L9:Column.kt#2w3rfo";
                        i = 0;
                    }
                    $composer2.endReplaceGroup();
                    $composer3 = $composer2;
                    $composer3.startReplaceGroup(-329272840);
                    ComposerKt.sourceInformation($composer3, "215@11453L7,215@11398L123");
                    if ((!kotlin.text.StringsKt.isBlank(DonacionesScreen$lambda$19(error$delegate4))) && !DonacionesScreen$lambda$10(ask$delegate2)) {
                        String strDonacionesScreen$lambda$19 = DonacionesScreen$lambda$19(error$delegate4);
                        long jM319getHot0d7_KjU2 = colors.m319getHot0d7_KjU();
                        CompositionLocal this_$iv17 = DinoAppKt.getLocalBody();
                        ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        Object objConsume17 = $composer3.consume(this_$iv17);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        TextKt.Text--4IGK_g(strDonacionesScreen$lambda$19, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(10), 0.0f, 0.0f, 13, (Object) null), jM319getHot0d7_KjU2, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume17, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 3120, 0, 130992);
                    }
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(-329264397);
                    ComposerKt.sourceInformation($composer3, "219@11657L7,219@11592L167,220@11839L7,220@11776L146,221@11969L21,221@11939L1794");
                    if (!DonacionesScreen$lambda$1(voices$delegate).isEmpty()) {
                        String voices = t.getVoices();
                        long jColor6 = ColorKt.Color(4294942641L);
                        CompositionLocal this_$iv18 = DinoAppKt.getLocalBody();
                        ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        Object objConsume18 = $composer3.consume(this_$iv18);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        TextKt.Text--4IGK_g(voices, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(18), 0.0f, 0.0f, 13, (Object) null), jColor6, TextUnitKt.getSp(12), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume18, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 200112, 0, 130960);
                        String voicesSub = t.getVoicesSub();
                        long jM321getMuted0d7_KjU4 = colors.m321getMuted0d7_KjU();
                        CompositionLocal this_$iv19 = DinoAppKt.getLocalBody();
                        ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        Object objConsume19 = $composer3.consume(this_$iv19);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        TextKt.Text--4IGK_g(voicesSub, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(4), 0.0f, Dp.constructor-impl(10), 5, (Object) null), jM321getMuted0d7_KjU4, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume19, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 3120, 0, 130992);
                        Modifier modifier$iv9 = ScrollKt.horizontalScroll$default(Modifier.Companion, ScrollKt.rememberScrollState(i, $composer3, i, 1), false, (FlingBehavior) null, false, 14, (Object) null);
                        Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
                        ComposerKt.sourceInformationMarkerStart($composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        Alignment.Vertical verticalAlignment$iv4 = Alignment.Companion.getTop();
                        MeasurePolicy measurePolicy$iv10 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv4, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                        int $changed$iv$iv9 = (48 << 3) & 112;
                        $i$f$Layout = 0;
                        str7 = str2;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, str7);
                        compositeKeyHash$iv$iv7 = ComposablesKt.getCurrentCompositeKeyHash($composer3, i);
                        localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer3, modifier$iv9);
                        factory$iv$iv$iv12 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv9 = (($changed$iv$iv9 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -692256719, str3);
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            factory$iv$iv$iv13 = factory$iv$iv$iv12;
                            $composer3.createNode(factory$iv$iv$iv13);
                        } else {
                            factory$iv$iv$iv13 = factory$iv$iv$iv12;
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv7 = Updater.constructor-impl($composer3);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv10, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv9 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv7.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv7.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv7))) {
                            $this$Layout_u24lambda_u240$iv$iv7.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv7));
                            $this$Layout_u24lambda_u240$iv$iv7.apply(Integer.valueOf(compositeKeyHash$iv$iv7), block$iv$iv$iv9);
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv10, ComposeUiNode.Companion.getSetModifier());
                        $changed$iv = ($changed$iv$iv$iv9 >> 6) & 14;
                        $composer$iv = $composer3;
                        i2 = 0;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        RowScope rowScope3 = RowScopeInstance.INSTANCE;
                        $changed2 = ((48 >> 6) & 112) | 6;
                        $composer6 = $composer$iv;
                        ComposerKt.sourceInformationMarkerStart($composer6, 2055726392, "C:DonacionesScreen.kt#c0lho");
                        $composer6.startReplaceGroup(620503300);
                        ComposerKt.sourceInformation($composer6, "*223@12118L1575");
                        $this$forEach$iv = DonacionesScreen$lambda$1(voices$delegate);
                        $i$f$forEach = 0;
                        for (Object element$iv : $this$forEach$iv) {
                            DonateClient.Voice voice = (DonateClient.Voice) element$iv;
                            Iterable $this$forEach$iv2 = $this$forEach$iv;
                            int $i$f$forEach2 = $i$f$forEach;
                            int $changed$iv2 = $changed$iv;
                            int i19 = i2;
                            int $changed3 = $changed2;
                            CompositionLocalMap localMap$iv$iv10 = localMap$iv$iv;
                            Modifier modifier$iv10 = PaddingKt.padding-3ABfNKs(BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(240)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(22))), colors.m323getPanel0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(1), ColorKt.Color(704614307), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(22))), Dp.constructor-impl(14));
                            String str9 = str;
                            ComposerKt.sourceInformationMarkerStart($composer6, -483455358, str9);
                            Arrangement.Vertical verticalArrangement$iv5 = Arrangement.INSTANCE.getTop();
                            Alignment.Horizontal horizontalAlignment$iv5 = Alignment.Companion.getStart();
                            int $i$f$Column3 = ((0 >> 3) & 14) | ((0 >> 3) & 112);
                            MeasurePolicy measurePolicy$iv11 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv5, horizontalAlignment$iv5, $composer6, $i$f$Column3);
                            int $changed$iv$iv10 = (0 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer6, -1323940314, str7);
                            compositeKeyHash$iv$iv8 = ComposablesKt.getCurrentCompositeKeyHash($composer6, 0);
                            CompositionLocalMap localMap$iv$iv11 = $composer6.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer6, modifier$iv10);
                            factory$iv$iv$iv14 = ComposeUiNode.Companion.getConstructor();
                            int $changed$iv$iv$iv10 = (($changed$iv$iv10 << 6) & 896) | 6;
                            int $i$f$Layout2 = $i$f$Layout;
                            ComposerKt.sourceInformationMarkerStart($composer6, -692256719, str3);
                            if (!($composer6.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer6.startReusableNode();
                            if ($composer6.getInserting()) {
                                factory$iv$iv$iv15 = factory$iv$iv$iv14;
                                $composer6.createNode(factory$iv$iv$iv15);
                            } else {
                                factory$iv$iv$iv15 = factory$iv$iv$iv14;
                                $composer6.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv8 = Updater.constructor-impl($composer6);
                            int compositeKeyHash$iv$iv14 = compositeKeyHash$iv$iv7;
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv11, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv11, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 block$iv$iv$iv10 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv8.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv8.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv8))) {
                                $this$Layout_u24lambda_u240$iv$iv8.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv8));
                                $this$Layout_u24lambda_u240$iv$iv8.apply(Integer.valueOf(compositeKeyHash$iv$iv8), block$iv$iv$iv10);
                            }
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv11, ComposeUiNode.Companion.getSetModifier());
                            int i20 = ($changed$iv$iv$iv10 >> 6) & 14;
                            $composer$iv2 = $composer6;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, -384784025, str5);
                            ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
                            int i21 = ((0 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, -1983886344, "C231@12530L972,242@13599L7,242@13531L136:DonacionesScreen.kt#c0lho");
                            Alignment.Vertical verticalAlignment$iv5 = Alignment.Companion.getCenterVertically();
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                            Modifier modifier$iv11 = Modifier.Companion;
                            MeasurePolicy measurePolicy$iv12 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv5, $composer$iv2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                            int $changed$iv$iv11 = (384 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, -1323940314, str7);
                            compositeKeyHash$iv$iv9 = ComposablesKt.getCurrentCompositeKeyHash($composer$iv2, 0);
                            CompositionLocalMap localMap$iv$iv12 = $composer$iv2.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv12 = ComposedModifierKt.materializeModifier($composer$iv2, modifier$iv11);
                            factory$iv$iv$iv16 = ComposeUiNode.Companion.getConstructor();
                            int $changed$iv$iv$iv11 = (($changed$iv$iv11 << 6) & 896) | 6;
                            String str10 = str4;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, -692256719, str3);
                            if (!($composer$iv2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer$iv2.startReusableNode();
                            if ($composer$iv2.getInserting()) {
                                factory$iv$iv$iv17 = factory$iv$iv$iv16;
                                $composer$iv2.createNode(factory$iv$iv$iv17);
                            } else {
                                factory$iv$iv$iv17 = factory$iv$iv$iv16;
                                $composer$iv2.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv9 = Updater.constructor-impl($composer$iv2);
                            Composer $composer8 = $composer3;
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, measurePolicy$iv12, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, localMap$iv$iv12, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 block$iv$iv$iv11 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv9.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv9.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv9))) {
                                $this$Layout_u24lambda_u240$iv$iv9.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv9));
                                $this$Layout_u24lambda_u240$iv$iv9.apply(Integer.valueOf(compositeKeyHash$iv$iv9), block$iv$iv$iv11);
                            }
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, materialized$iv$iv12, ComposeUiNode.Companion.getSetModifier());
                            int i22 = ($changed$iv$iv$iv11 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                            int i23 = ((384 >> 6) & 112) | 6;
                            RowScope $this$DonacionesScreen_u24lambda_u2443_u24lambda_u2442_u24lambda_u2441_u24lambda_u2440_u24lambda_u2439_u24lambda_u2438 = RowScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, -1892557806, "C232@12616L285,235@12934L29,236@12996L350,240@13379L93:DonacionesScreen.kt#c0lho");
                            Modifier modifier$iv12 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(36)), RoundedCornerShapeKt.getCircleShape()), ColorKt.Color(4294942641L), (Shape) null, 2, (Object) null);
                            Alignment contentAlignment$iv2 = Alignment.Companion.getCenter();
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicy$iv13 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                            int $changed$iv$iv12 = (48 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, -1323940314, str7);
                            compositeKeyHash$iv$iv10 = ComposablesKt.getCurrentCompositeKeyHash($composer$iv2, 0);
                            CompositionLocalMap localMap$iv$iv13 = $composer$iv2.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv13 = ComposedModifierKt.materializeModifier($composer$iv2, modifier$iv12);
                            factory$iv$iv$iv18 = ComposeUiNode.Companion.getConstructor();
                            int $changed$iv$iv$iv12 = (($changed$iv$iv12 << 6) & 896) | 6;
                            Composer $composer$iv3 = $composer$iv;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, -692256719, str3);
                            if (!($composer$iv2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer$iv2.startReusableNode();
                            if ($composer$iv2.getInserting()) {
                                factory$iv$iv$iv19 = factory$iv$iv$iv18;
                                $composer$iv2.createNode(factory$iv$iv$iv19);
                            } else {
                                factory$iv$iv$iv19 = factory$iv$iv$iv18;
                                $composer$iv2.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv10 = Updater.constructor-impl($composer$iv2);
                            Composer $composer9 = $composer6;
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, measurePolicy$iv13, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, localMap$iv$iv13, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 block$iv$iv$iv12 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv10.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv10.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv10))) {
                                $this$Layout_u24lambda_u240$iv$iv10.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv10));
                                $this$Layout_u24lambda_u240$iv$iv10.apply(Integer.valueOf(compositeKeyHash$iv$iv10), block$iv$iv$iv12);
                            }
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, materialized$iv$iv13, ComposeUiNode.Companion.getSetModifier());
                            int i24 = ($changed$iv$iv$iv12 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                            int i25 = ((48 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, -1135157883, "C233@12765L102:DonacionesScreen.kt#c0lho");
                            String upperCase = kotlin.text.StringsKt.take(kotlin.text.StringsKt.trim(voice.getNombre()).toString(), 1).toUpperCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                            TextKt.Text--4IGK_g(upperCase, (Modifier) null, ColorKt.Color(4279962126L), 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer$iv2, 196992, 0, 131034);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            $composer$iv2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer$iv2, 6);
                            Modifier modifier$iv13 = RowScope.weight$default($this$DonacionesScreen_u24lambda_u2443_u24lambda_u2442_u24lambda_u2441_u24lambda_u2440_u24lambda_u2439_u24lambda_u2438, Modifier.Companion, 1.0f, false, 2, (Object) null);
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, -483455358, str9);
                            Arrangement.Vertical verticalArrangement$iv6 = Arrangement.INSTANCE.getTop();
                            Alignment.Horizontal horizontalAlignment$iv6 = Alignment.Companion.getStart();
                            MeasurePolicy measurePolicy$iv14 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv6, horizontalAlignment$iv6, $composer$iv2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                            int $changed$iv$iv13 = (0 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, -1323940314, str7);
                            compositeKeyHash$iv$iv11 = ComposablesKt.getCurrentCompositeKeyHash($composer$iv2, 0);
                            CompositionLocalMap localMap$iv$iv14 = $composer$iv2.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv14 = ComposedModifierKt.materializeModifier($composer$iv2, modifier$iv13);
                            factory$iv$iv$iv20 = ComposeUiNode.Companion.getConstructor();
                            int $changed$iv$iv$iv13 = (($changed$iv$iv13 << 6) & 896) | 6;
                            str = str9;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, -692256719, str3);
                            if (!($composer$iv2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer$iv2.startReusableNode();
                            if ($composer$iv2.getInserting()) {
                                factory$iv$iv$iv21 = factory$iv$iv$iv20;
                                $composer$iv2.createNode(factory$iv$iv$iv21);
                            } else {
                                factory$iv$iv$iv21 = factory$iv$iv$iv20;
                                $composer$iv2.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv11 = Updater.constructor-impl($composer$iv2);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, measurePolicy$iv14, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, localMap$iv$iv14, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 block$iv$iv$iv13 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv11.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv11.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv11))) {
                                $this$Layout_u24lambda_u240$iv$iv11.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv11));
                                $this$Layout_u24lambda_u240$iv$iv11.apply(Integer.valueOf(compositeKeyHash$iv$iv11), block$iv$iv$iv13);
                            }
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, materialized$iv$iv14, ComposeUiNode.Companion.getSetModifier());
                            int i26 = ($changed$iv$iv$iv13 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, -384784025, str5);
                            ColumnScope columnScope5 = ColumnScopeInstance.INSTANCE;
                            int i27 = ((0 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, -1134858671, "C237@13126L7,237@13062L124,238@13286L7,238@13223L89:DonacionesScreen.kt#c0lho");
                            String nombre = voice.getNombre();
                            long jM318getCream0d7_KjU6 = colors.m318getCream0d7_KjU();
                            CompositionLocal this_$iv20 = DinoAppKt.getLocalBody();
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                            Object objConsume20 = $composer$iv2.consume(this_$iv20);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            TextKt.Text--4IGK_g(nombre, (Modifier) null, jM318getCream0d7_KjU6, TextUnitKt.getSp(14), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume20, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer$iv2, 199680, 0, 130962);
                            String fecha = voice.getFecha();
                            long jM321getMuted0d7_KjU5 = colors.m321getMuted0d7_KjU();
                            CompositionLocal this_$iv21 = DinoAppKt.getLocalBody();
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                            Object objConsume21 = $composer$iv2.consume(this_$iv21);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            TextKt.Text--4IGK_g(fecha, (Modifier) null, jM321getMuted0d7_KjU5, TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume21, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer$iv2, 3072, 0, 130994);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            $composer$iv2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            IconKt.Icon-ww6aTOc(FavoriteKt.getFavorite(Icons.Rounded.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), ColorKt.Color(4294938531L), $composer$iv2, 3504, 0);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            $composer$iv2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            String comentario = voice.getComentario();
                            long jM318getCream0d7_KjU7 = colors.m318getCream0d7_KjU();
                            CompositionLocal this_$iv22 = DinoAppKt.getLocalBody();
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                            Object objConsume22 = $composer$iv2.consume(this_$iv22);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            TextKt.Text--4IGK_g(comentario, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(10), 0.0f, 0.0f, 13, (Object) null), jM318getCream0d7_KjU7, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume22, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer$iv2, 3120, 0, 130992);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            $composer9.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer9);
                            ComposerKt.sourceInformationMarkerEnd($composer9);
                            ComposerKt.sourceInformationMarkerEnd($composer9);
                            $i$f$forEach = $i$f$forEach2;
                            $this$forEach$iv = $this$forEach$iv2;
                            i2 = i19;
                            $changed$iv = $changed$iv2;
                            $changed2 = $changed3;
                            localMap$iv$iv = localMap$iv$iv10;
                            $i$f$Layout = $i$f$Layout2;
                            compositeKeyHash$iv$iv7 = compositeKeyHash$iv$iv14;
                            str4 = str10;
                            $composer3 = $composer8;
                            $composer$iv = $composer$iv3;
                            $composer6 = $composer9;
                        }
                        $composer4 = $composer3;
                        Composer $composer10 = $composer6;
                        str6 = str4;
                        $composer10.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer10);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        $composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                    } else {
                        $composer4 = $composer3;
                        str6 = str4;
                    }
                    $composer4.endReplaceGroup();
                    Composer $composer11 = $composer4;
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24)), $composer11, 6);
                    ComposerKt.sourceInformationMarkerEnd($composer11);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    $composer7.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    $composer7.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    if (DonacionesScreen$lambda$10(ask$delegate2)) {
                        $composer5 = $composer7;
                        $composer5.startReplaceGroup(-230458743);
                        ComposerKt.sourceInformation($composer5, str6);
                        it$iv = $composer5.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            busy$delegate = busy$delegate2;
                            ask$delegate3 = ask$delegate2;
                            error$delegate5 = error$delegate4;
                            value$iv11 = new Function0<Unit>() { // from class: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$4$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m194invoke();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m194invoke() {
                                    if (DonacionesScreenKt.DonacionesScreen$lambda$16(busy$delegate)) {
                                        return;
                                    }
                                    DonacionesScreenKt.DonacionesScreen$lambda$11(ask$delegate3, false);
                                    DonacionesScreenKt.DonacionesScreen$lambda$20(error$delegate5, "");
                                }
                            };
                            $composer5.updateRememberedValue(value$iv11);
                        } else {
                            busy$delegate = busy$delegate2;
                            ask$delegate3 = ask$delegate2;
                            error$delegate5 = error$delegate4;
                            value$iv11 = it$iv;
                        }
                        Function0 function1 = (Function0) value$iv11;
                        $composer5.endReplaceGroup();
                        final MutableState mutableState = error$delegate5;
                        final MutableState mutableState2 = busy$delegate;
                        final MutableState mutableState3 = ask$delegate3;
                        AndroidDialog_androidKt.Dialog(function1, (DialogProperties) null, ComposableLambdaKt.rememberComposableLambda(1470814668, true, new Function2<Composer, Integer, Unit>() { // from class: com.dino.prueba.DonacionesScreenKt.DonacionesScreen.5
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                invoke((Composer) p1, ((Number) p2).intValue());
                                return Unit.INSTANCE;
                            }

                            /* JADX WARN: Code duplicated, block: B:28:0x02cb  */
                            /* JADX WARN: Code duplicated, block: B:29:0x02dd  */
                            /* JADX WARN: Code duplicated, block: B:32:0x032d  */
                            /* JADX WARN: Code duplicated, block: B:35:0x0413  */
                            /* JADX WARN: Code duplicated, block: B:38:0x041f  */
                            /* JADX WARN: Code duplicated, block: B:39:0x0423  */
                            /* JADX WARN: Code duplicated, block: B:50:0x04e3  */
                            /* JADX WARN: Code duplicated, block: B:51:0x04f7  */
                            /* JADX WARN: Code duplicated, block: B:54:0x066a  */
                            /* JADX WARN: Code duplicated, block: B:57:? A[RETURN, SYNTHETIC] */
                            public final void invoke(Composer $composer12, int $changed4) {
                                Function0 factory$iv$iv$iv24;
                                Context context2;
                                Object value$iv14;
                                int compositeKeyHash$iv$iv15;
                                Function0 factory$iv$iv$iv25;
                                Composer $this$Layout_u24lambda_u240$iv$iv14;
                                Object value$iv15;
                                final MutableState<String> mutableState4;
                                ComposerKt.sourceInformation($composer12, "C253@13915L2841:DonacionesScreen.kt#c0lho");
                                if (($changed4 & 11) == 2 && $composer12.getSkipping()) {
                                    $composer12.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1470814668, $changed4, -1, "com.dino.prueba.DonacionesScreen.<anonymous> (DonacionesScreen.kt:253)");
                                }
                                Modifier modifier$iv14 = PaddingKt.padding-3ABfNKs(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(24))), colors.m323getPanel0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(18));
                                final DonacionesTexts donacionesTexts = t;
                                Palette palette = colors;
                                final MutableState<String> mutableState5 = monto$delegate;
                                MutableState<String> mutableState6 = mutableState;
                                final MutableState<Boolean> mutableState7 = mutableState2;
                                final MutableState<Boolean> mutableState8 = mutableState3;
                                final CoroutineScope coroutineScope = scope;
                                Context context3 = context;
                                final MutableState<String> mutableState9 = estado$delegate;
                                final MutableState<Boolean> mutableState10 = comentado$delegate;
                                ComposerKt.sourceInformationMarkerStart($composer12, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                                Arrangement.Vertical verticalArrangement$iv7 = Arrangement.INSTANCE.getTop();
                                Alignment.Horizontal horizontalAlignment$iv7 = Alignment.Companion.getStart();
                                MeasurePolicy measurePolicy$iv15 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv7, horizontalAlignment$iv7, $composer12, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                                int $changed$iv$iv14 = (0 << 3) & 112;
                                ComposerKt.sourceInformationMarkerStart($composer12, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                int compositeKeyHash$iv$iv16 = ComposablesKt.getCurrentCompositeKeyHash($composer12, 0);
                                CompositionLocalMap localMap$iv$iv15 = $composer12.getCurrentCompositionLocalMap();
                                Modifier materialized$iv$iv15 = ComposedModifierKt.materializeModifier($composer12, modifier$iv14);
                                Function0 factory$iv$iv$iv26 = ComposeUiNode.Companion.getConstructor();
                                int $changed$iv$iv$iv14 = (($changed$iv$iv14 << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer12, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                if (!($composer12.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer12.startReusableNode();
                                if ($composer12.getInserting()) {
                                    factory$iv$iv$iv24 = factory$iv$iv$iv26;
                                    $composer12.createNode(factory$iv$iv$iv24);
                                } else {
                                    factory$iv$iv$iv24 = factory$iv$iv$iv26;
                                    $composer12.useNode();
                                }
                                Composer $this$Layout_u24lambda_u240$iv$iv15 = Updater.constructor-impl($composer12);
                                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, measurePolicy$iv15, ComposeUiNode.Companion.getSetMeasurePolicy());
                                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, localMap$iv$iv15, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                Function2 block$iv$iv$iv14 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                                if (!$this$Layout_u24lambda_u240$iv$iv15.getInserting()) {
                                    context2 = context3;
                                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv15.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv16))) {
                                    }
                                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, materialized$iv$iv15, ComposeUiNode.Companion.getSetModifier());
                                    int i28 = ($changed$iv$iv$iv14 >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer12, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                                    ColumnScope columnScope6 = ColumnScopeInstance.INSTANCE;
                                    int i29 = ((0 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer12, -1614748108, "C256@14136L7,256@14068L128,257@14277L7,257@14213L147,258@14442L7,258@14377L91,259@14547L34,259@14485L96,261@14761L1981:DonacionesScreen.kt#c0lho");
                                    String amountTitle = donacionesTexts.getAmountTitle();
                                    long jM318getCream0d7_KjU8 = palette.m318getCream0d7_KjU();
                                    CompositionLocal this_$iv23 = DinoAppKt.getLocalDisplay();
                                    ComposerKt.sourceInformationMarkerStart($composer12, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                                    Object objConsume23 = $composer12.consume(this_$iv23);
                                    ComposerKt.sourceInformationMarkerEnd($composer12);
                                    TextKt.Text--4IGK_g(amountTitle, (Modifier) null, jM318getCream0d7_KjU8, TextUnitKt.getSp(20), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume23, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer12, 199680, 0, 130962);
                                    String amountHint = donacionesTexts.getAmountHint();
                                    long jM321getMuted0d7_KjU6 = palette.m321getMuted0d7_KjU();
                                    CompositionLocal this_$iv24 = DinoAppKt.getLocalBody();
                                    ComposerKt.sourceInformationMarkerStart($composer12, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                                    Object objConsume24 = $composer12.consume(this_$iv24);
                                    ComposerKt.sourceInformationMarkerEnd($composer12);
                                    TextKt.Text--4IGK_g(amountHint, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(6), 0.0f, Dp.constructor-impl(10), 5, (Object) null), jM321getMuted0d7_KjU6, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume24, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer12, 3120, 0, 130992);
                                    String amountLabel = donacionesTexts.getAmountLabel();
                                    long jM318getCream0d7_KjU9 = palette.m318getCream0d7_KjU();
                                    CompositionLocal this_$iv25 = DinoAppKt.getLocalBody();
                                    ComposerKt.sourceInformationMarkerStart($composer12, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                                    Object objConsume25 = $composer12.consume(this_$iv25);
                                    ComposerKt.sourceInformationMarkerEnd($composer12);
                                    TextKt.Text--4IGK_g(amountLabel, (Modifier) null, jM318getCream0d7_KjU9, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume25, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer12, 3072, 0, 130994);
                                    String strDonacionesScreen$lambda$13 = DonacionesScreenKt.DonacionesScreen$lambda$13(mutableState5);
                                    int i30 = KeyboardType.Companion.getNumber-PjHm6EE();
                                    $composer12.startReplaceGroup(-329170625);
                                    ComposerKt.sourceInformation($composer12, "CC(remember):DonacionesScreen.kt#9igjgp");
                                    value$iv14 = $composer12.rememberedValue();
                                    if (value$iv14 == Composer.Companion.getEmpty()) {
                                        value$iv14 = (Function1) new Function1<String, Unit>() { // from class: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$5$1$1$1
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
                                                mutableState5.setValue(DonateClient.INSTANCE.miles(it));
                                            }
                                        };
                                        $composer12.updateRememberedValue(value$iv14);
                                    }
                                    $composer12.endReplaceGroup();
                                    DonacionesScreenKt.m190CampowNKB57c(palette, strDonacionesScreen$lambda$13, "2.000", 0.0f, i30, (Function1) value$iv14, $composer12, 221568, 8);
                                    $composer12.startReplaceGroup(-329168881);
                                    ComposerKt.sourceInformation($composer12, "260@14677L7,260@14622L122");
                                    if (!kotlin.text.StringsKt.isBlank(DonacionesScreenKt.DonacionesScreen$lambda$19(mutableState6))) {
                                        String strDonacionesScreen$lambda$110 = DonacionesScreenKt.DonacionesScreen$lambda$19(mutableState6);
                                        long jM319getHot0d7_KjU3 = palette.m319getHot0d7_KjU();
                                        CompositionLocal this_$iv26 = DinoAppKt.getLocalBody();
                                        ComposerKt.sourceInformationMarkerStart($composer12, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                                        Object objConsume26 = $composer12.consume(this_$iv26);
                                        ComposerKt.sourceInformationMarkerEnd($composer12);
                                        TextKt.Text--4IGK_g(strDonacionesScreen$lambda$110, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(8), 0.0f, 0.0f, 13, (Object) null), jM319getHot0d7_KjU3, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume26, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer12, 3120, 0, 130992);
                                    }
                                    $composer12.endReplaceGroup();
                                    Modifier modifier$iv15 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(14), 0.0f, 0.0f, 13, (Object) null);
                                    Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.getEnd();
                                    ComposerKt.sourceInformationMarkerStart($composer12, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                                    Alignment.Vertical verticalAlignment$iv6 = Alignment.Companion.getTop();
                                    MeasurePolicy measurePolicy$iv16 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv6, $composer12, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                                    int $changed$iv$iv15 = (54 << 3) & 112;
                                    ComposerKt.sourceInformationMarkerStart($composer12, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                    compositeKeyHash$iv$iv15 = ComposablesKt.getCurrentCompositeKeyHash($composer12, 0);
                                    CompositionLocalMap localMap$iv$iv16 = $composer12.getCurrentCompositionLocalMap();
                                    Modifier materialized$iv$iv16 = ComposedModifierKt.materializeModifier($composer12, modifier$iv15);
                                    factory$iv$iv$iv25 = ComposeUiNode.Companion.getConstructor();
                                    int $changed$iv$iv$iv15 = (($changed$iv$iv15 << 6) & 896) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer12, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                    if (!($composer12.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    $composer12.startReusableNode();
                                    if ($composer12.getInserting()) {
                                        $composer12.createNode(factory$iv$iv$iv25);
                                    } else {
                                        $composer12.useNode();
                                    }
                                    $this$Layout_u24lambda_u240$iv$iv14 = Updater.constructor-impl($composer12);
                                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, measurePolicy$iv16, ComposeUiNode.Companion.getSetMeasurePolicy());
                                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, localMap$iv$iv16, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                    Function2 block$iv$iv$iv15 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                                    if (!$this$Layout_u24lambda_u240$iv$iv14.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv14.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv15))) {
                                        $this$Layout_u24lambda_u240$iv$iv14.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv15));
                                        $this$Layout_u24lambda_u240$iv$iv14.apply(Integer.valueOf(compositeKeyHash$iv$iv15), block$iv$iv$iv15);
                                    }
                                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, materialized$iv$iv16, ComposeUiNode.Companion.getSetModifier());
                                    int i31 = ($changed$iv$iv$iv15 >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer12, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                                    RowScope rowScope4 = RowScopeInstance.INSTANCE;
                                    int i32 = ((54 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer12, 2058516237, "C262@14964L27,262@14874L133,263@15028L1696:DonacionesScreen.kt#c0lho");
                                    String amountCancel = donacionesTexts.getAmountCancel();
                                    long jM318getCream0d7_KjU10 = palette.m318getCream0d7_KjU();
                                    Modifier modifier = Modifier.Companion;
                                    boolean z = !DonacionesScreenKt.DonacionesScreen$lambda$16(mutableState7);
                                    $composer12.startReplaceGroup(620594135);
                                    ComposerKt.sourceInformation($composer12, "CC(remember):DonacionesScreen.kt#9igjgp");
                                    value$iv15 = $composer12.rememberedValue();
                                    if (value$iv15 == Composer.Companion.getEmpty()) {
                                        mutableState4 = mutableState6;
                                        value$iv15 = (Function0) new Function0<Unit>() { // from class: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$5$1$2$1$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(0);
                                            }

                                            public /* bridge */ /* synthetic */ Object invoke() {
                                                m195invoke();
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                            public final void m195invoke() {
                                                DonacionesScreenKt.DonacionesScreen$lambda$11(mutableState8, false);
                                                DonacionesScreenKt.DonacionesScreen$lambda$20(mutableState4, "");
                                            }
                                        };
                                        $composer12.updateRememberedValue(value$iv15);
                                    } else {
                                        mutableState4 = mutableState6;
                                    }
                                    $composer12.endReplaceGroup();
                                    TextKt.Text--4IGK_g(amountCancel, PaddingKt.padding-3ABfNKs(ClickableKt.clickable-XHw0xAI$default(modifier, z, (String) null, (Role) null, (Function0) value$iv15, 6, (Object) null), Dp.constructor-impl(10)), jM318getCream0d7_KjU10, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer12, 0, 0, 131064);
                                    final MutableState<String> mutableState11 = mutableState4;
                                    final Context context4 = context2;
                                    TextKt.Text--4IGK_g(donacionesTexts.getAmountGo(), PaddingKt.padding-VpY3zN4(ClickableKt.clickable-XHw0xAI$default(BackgroundKt.background$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(99))), Brush.Companion.horizontalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4294942641L)), Color.box-impl(ColorKt.Color(4294929288L)), Color.box-impl(ColorKt.Color(4294352973L))}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), !DonacionesScreenKt.DonacionesScreen$lambda$16(mutableState7), (String) null, (Role) null, new Function0<Unit>() { // from class: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$5$1$2$2
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(0);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke() throws IOException {
                                            m196invoke();
                                            return Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                        public final void m196invoke() throws IOException {
                                            int valor = DonateClient.INSTANCE.pesos(DonacionesScreenKt.DonacionesScreen$lambda$13(mutableState5));
                                            if (valor < 2000) {
                                                DonacionesScreenKt.DonacionesScreen$lambda$20(mutableState11, donacionesTexts.getAmountMin());
                                                return;
                                            }
                                            DonacionesScreenKt.DonacionesScreen$lambda$17(mutableState7, true);
                                            DonacionesScreenKt.DonacionesScreen$lambda$20(mutableState11, "");
                                            BuildersKt.launch$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(donacionesTexts, context4, valor, mutableState7, mutableState11, mutableState8, mutableState9, mutableState10, null), 3, (Object) null);
                                        }

                                        /* JADX INFO: renamed from: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$5$1$2$2$1, reason: invalid class name */
                                        /* JADX INFO: compiled from: DonacionesScreen.kt */
                                        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                                        @DebugMetadata(c = "com.dino.prueba.DonacionesScreenKt$DonacionesScreen$5$1$2$2$1", f = "DonacionesScreen.kt", i = {}, l = {280}, m = "invokeSuspend", n = {}, s = {})
                                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                            final /* synthetic */ MutableState<Boolean> $ask$delegate;
                                            final /* synthetic */ MutableState<Boolean> $busy$delegate;
                                            final /* synthetic */ MutableState<Boolean> $comentado$delegate;
                                            final /* synthetic */ Context $context;
                                            final /* synthetic */ MutableState<String> $error$delegate;
                                            final /* synthetic */ MutableState<String> $estado$delegate;
                                            final /* synthetic */ DonacionesTexts $t;
                                            final /* synthetic */ int $valor;
                                            int label;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            AnonymousClass1(DonacionesTexts donacionesTexts, Context context, int i, MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, MutableState<String> mutableState4, MutableState<Boolean> mutableState5, Continuation<? super AnonymousClass1> continuation) {
                                                super(2, continuation);
                                                this.$t = donacionesTexts;
                                                this.$context = context;
                                                this.$valor = i;
                                                this.$busy$delegate = mutableState;
                                                this.$error$delegate = mutableState2;
                                                this.$ask$delegate = mutableState3;
                                                this.$estado$delegate = mutableState4;
                                                this.$comentado$delegate = mutableState5;
                                            }

                                            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                                return new AnonymousClass1(this.$t, this.$context, this.$valor, this.$busy$delegate, this.$error$delegate, this.$ask$delegate, this.$estado$delegate, this.$comentado$delegate, continuation);
                                            }

                                            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                                            }

                                            public final Object invokeSuspend(Object $result) {
                                                AnonymousClass1 anonymousClass1;
                                                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                switch (this.label) {
                                                    case 0:
                                                        ResultKt.throwOnFailure($result);
                                                        anonymousClass1 = this;
                                                        anonymousClass1.label = 1;
                                                        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new DonacionesScreenKt$DonacionesScreen$5$1$2$2$1$data$1(anonymousClass1.$context, anonymousClass1.$valor, null), (Continuation) anonymousClass1);
                                                        if (objWithContext == coroutine_suspended) {
                                                            return coroutine_suspended;
                                                        }
                                                        $result = objWithContext;
                                                        break;
                                                    case 1:
                                                        ResultKt.throwOnFailure($result);
                                                        anonymousClass1 = this;
                                                        break;
                                                    default:
                                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                }
                                                DonateClient.Estado data = (DonateClient.Estado) $result;
                                                DonacionesScreenKt.DonacionesScreen$lambda$17(anonymousClass1.$busy$delegate, false);
                                                if (!data.getOk() || kotlin.text.StringsKt.isBlank(data.getUrl())) {
                                                    DonacionesScreenKt.DonacionesScreen$lambda$20(anonymousClass1.$error$delegate, Intrinsics.areEqual(data.getError(), "minimo") ? anonymousClass1.$t.getAmountMin() : anonymousClass1.$t.getErrGeneral());
                                                } else {
                                                    DonacionesScreenKt.DonacionesScreen$lambda$11(anonymousClass1.$ask$delegate, false);
                                                    anonymousClass1.$estado$delegate.setValue("pendiente");
                                                    DonacionesScreenKt.DonacionesScreen$lambda$8(anonymousClass1.$comentado$delegate, false);
                                                    StoreClient.INSTANCE.abrir(anonymousClass1.$context, data.getUrl());
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        }
                                    }, 6, (Object) null), Dp.constructor-impl(14), Dp.constructor-impl(10)), ColorKt.Color(4281009936L), 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer12, 196992, 0, 131032);
                                    ComposerKt.sourceInformationMarkerEnd($composer12);
                                    ComposerKt.sourceInformationMarkerEnd($composer12);
                                    $composer12.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer12);
                                    ComposerKt.sourceInformationMarkerEnd($composer12);
                                    ComposerKt.sourceInformationMarkerEnd($composer12);
                                    ComposerKt.sourceInformationMarkerEnd($composer12);
                                    ComposerKt.sourceInformationMarkerEnd($composer12);
                                    $composer12.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer12);
                                    ComposerKt.sourceInformationMarkerEnd($composer12);
                                    ComposerKt.sourceInformationMarkerEnd($composer12);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                                context2 = context3;
                                $this$Layout_u24lambda_u240$iv$iv15.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv16));
                                $this$Layout_u24lambda_u240$iv$iv15.apply(Integer.valueOf(compositeKeyHash$iv$iv16), block$iv$iv$iv14);
                                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, materialized$iv$iv15, ComposeUiNode.Companion.getSetModifier());
                                int i210 = ($changed$iv$iv$iv14 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer12, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                                ColumnScope columnScope7 = ColumnScopeInstance.INSTANCE;
                                int i211 = ((0 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer12, -1614748108, "C256@14136L7,256@14068L128,257@14277L7,257@14213L147,258@14442L7,258@14377L91,259@14547L34,259@14485L96,261@14761L1981:DonacionesScreen.kt#c0lho");
                                String amountTitle2 = donacionesTexts.getAmountTitle();
                                long jM318getCream0d7_KjU11 = palette.m318getCream0d7_KjU();
                                CompositionLocal this_$iv27 = DinoAppKt.getLocalDisplay();
                                ComposerKt.sourceInformationMarkerStart($composer12, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                                Object objConsume27 = $composer12.consume(this_$iv27);
                                ComposerKt.sourceInformationMarkerEnd($composer12);
                                TextKt.Text--4IGK_g(amountTitle2, (Modifier) null, jM318getCream0d7_KjU11, TextUnitKt.getSp(20), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume27, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer12, 199680, 0, 130962);
                                String amountHint2 = donacionesTexts.getAmountHint();
                                long jM321getMuted0d7_KjU7 = palette.m321getMuted0d7_KjU();
                                CompositionLocal this_$iv28 = DinoAppKt.getLocalBody();
                                ComposerKt.sourceInformationMarkerStart($composer12, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                                Object objConsume28 = $composer12.consume(this_$iv28);
                                ComposerKt.sourceInformationMarkerEnd($composer12);
                                TextKt.Text--4IGK_g(amountHint2, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(6), 0.0f, Dp.constructor-impl(10), 5, (Object) null), jM321getMuted0d7_KjU7, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume28, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer12, 3120, 0, 130992);
                                String amountLabel2 = donacionesTexts.getAmountLabel();
                                long jM318getCream0d7_KjU12 = palette.m318getCream0d7_KjU();
                                CompositionLocal this_$iv29 = DinoAppKt.getLocalBody();
                                ComposerKt.sourceInformationMarkerStart($composer12, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                                Object objConsume29 = $composer12.consume(this_$iv29);
                                ComposerKt.sourceInformationMarkerEnd($composer12);
                                TextKt.Text--4IGK_g(amountLabel2, (Modifier) null, jM318getCream0d7_KjU12, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume29, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer12, 3072, 0, 130994);
                                String strDonacionesScreen$lambda$14 = DonacionesScreenKt.DonacionesScreen$lambda$13(mutableState5);
                                int i33 = KeyboardType.Companion.getNumber-PjHm6EE();
                                $composer12.startReplaceGroup(-329170625);
                                ComposerKt.sourceInformation($composer12, "CC(remember):DonacionesScreen.kt#9igjgp");
                                value$iv14 = $composer12.rememberedValue();
                                if (value$iv14 == Composer.Companion.getEmpty()) {
                                    value$iv14 = (Function1) new Function1<String, Unit>() { // from class: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$5$1$1$1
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
                                            mutableState5.setValue(DonateClient.INSTANCE.miles(it));
                                        }
                                    };
                                    $composer12.updateRememberedValue(value$iv14);
                                }
                                $composer12.endReplaceGroup();
                                DonacionesScreenKt.m190CampowNKB57c(palette, strDonacionesScreen$lambda$14, "2.000", 0.0f, i33, (Function1) value$iv14, $composer12, 221568, 8);
                                $composer12.startReplaceGroup(-329168881);
                                ComposerKt.sourceInformation($composer12, "260@14677L7,260@14622L122");
                                if (!kotlin.text.StringsKt.isBlank(DonacionesScreenKt.DonacionesScreen$lambda$19(mutableState6))) {
                                    String strDonacionesScreen$lambda$111 = DonacionesScreenKt.DonacionesScreen$lambda$19(mutableState6);
                                    long jM319getHot0d7_KjU4 = palette.m319getHot0d7_KjU();
                                    CompositionLocal this_$iv210 = DinoAppKt.getLocalBody();
                                    ComposerKt.sourceInformationMarkerStart($composer12, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                                    Object objConsume210 = $composer12.consume(this_$iv210);
                                    ComposerKt.sourceInformationMarkerEnd($composer12);
                                    TextKt.Text--4IGK_g(strDonacionesScreen$lambda$111, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(8), 0.0f, 0.0f, 13, (Object) null), jM319getHot0d7_KjU4, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume210, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer12, 3120, 0, 130992);
                                }
                                $composer12.endReplaceGroup();
                                Modifier modifier$iv16 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(14), 0.0f, 0.0f, 13, (Object) null);
                                Arrangement.Horizontal horizontalArrangement$iv5 = Arrangement.INSTANCE.getEnd();
                                ComposerKt.sourceInformationMarkerStart($composer12, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                                Alignment.Vertical verticalAlignment$iv7 = Alignment.Companion.getTop();
                                MeasurePolicy measurePolicy$iv17 = RowKt.rowMeasurePolicy(horizontalArrangement$iv5, verticalAlignment$iv7, $composer12, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                                int $changed$iv$iv16 = (54 << 3) & 112;
                                ComposerKt.sourceInformationMarkerStart($composer12, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                compositeKeyHash$iv$iv15 = ComposablesKt.getCurrentCompositeKeyHash($composer12, 0);
                                CompositionLocalMap localMap$iv$iv17 = $composer12.getCurrentCompositionLocalMap();
                                Modifier materialized$iv$iv17 = ComposedModifierKt.materializeModifier($composer12, modifier$iv16);
                                factory$iv$iv$iv25 = ComposeUiNode.Companion.getConstructor();
                                int $changed$iv$iv$iv16 = (($changed$iv$iv16 << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer12, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                if (!($composer12.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer12.startReusableNode();
                                if ($composer12.getInserting()) {
                                    $composer12.createNode(factory$iv$iv$iv25);
                                } else {
                                    $composer12.useNode();
                                }
                                $this$Layout_u24lambda_u240$iv$iv14 = Updater.constructor-impl($composer12);
                                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, measurePolicy$iv17, ComposeUiNode.Companion.getSetMeasurePolicy());
                                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, localMap$iv$iv17, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                Function2 block$iv$iv$iv16 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                                if (!$this$Layout_u24lambda_u240$iv$iv14.getInserting()) {
                                }
                                $this$Layout_u24lambda_u240$iv$iv14.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv15));
                                $this$Layout_u24lambda_u240$iv$iv14.apply(Integer.valueOf(compositeKeyHash$iv$iv15), block$iv$iv$iv16);
                                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, materialized$iv$iv17, ComposeUiNode.Companion.getSetModifier());
                                int i34 = ($changed$iv$iv$iv16 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer12, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                                RowScope rowScope5 = RowScopeInstance.INSTANCE;
                                int i35 = ((54 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer12, 2058516237, "C262@14964L27,262@14874L133,263@15028L1696:DonacionesScreen.kt#c0lho");
                                String amountCancel2 = donacionesTexts.getAmountCancel();
                                long jM318getCream0d7_KjU13 = palette.m318getCream0d7_KjU();
                                Modifier modifier2 = Modifier.Companion;
                                boolean z2 = !DonacionesScreenKt.DonacionesScreen$lambda$16(mutableState7);
                                $composer12.startReplaceGroup(620594135);
                                ComposerKt.sourceInformation($composer12, "CC(remember):DonacionesScreen.kt#9igjgp");
                                value$iv15 = $composer12.rememberedValue();
                                if (value$iv15 == Composer.Companion.getEmpty()) {
                                    mutableState4 = mutableState6;
                                    value$iv15 = (Function0) new Function0<Unit>() { // from class: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$5$1$2$1$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(0);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke() {
                                            m195invoke();
                                            return Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                        public final void m195invoke() {
                                            DonacionesScreenKt.DonacionesScreen$lambda$11(mutableState8, false);
                                            DonacionesScreenKt.DonacionesScreen$lambda$20(mutableState4, "");
                                        }
                                    };
                                    $composer12.updateRememberedValue(value$iv15);
                                } else {
                                    mutableState4 = mutableState6;
                                }
                                $composer12.endReplaceGroup();
                                TextKt.Text--4IGK_g(amountCancel2, PaddingKt.padding-3ABfNKs(ClickableKt.clickable-XHw0xAI$default(modifier2, z2, (String) null, (Role) null, (Function0) value$iv15, 6, (Object) null), Dp.constructor-impl(10)), jM318getCream0d7_KjU13, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer12, 0, 0, 131064);
                                final MutableState<String> mutableState12 = mutableState4;
                                final Context context5 = context2;
                                TextKt.Text--4IGK_g(donacionesTexts.getAmountGo(), PaddingKt.padding-VpY3zN4(ClickableKt.clickable-XHw0xAI$default(BackgroundKt.background$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(99))), Brush.Companion.horizontalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4294942641L)), Color.box-impl(ColorKt.Color(4294929288L)), Color.box-impl(ColorKt.Color(4294352973L))}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), !DonacionesScreenKt.DonacionesScreen$lambda$16(mutableState7), (String) null, (Role) null, new Function0<Unit>() { // from class: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$5$1$2$2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke() throws IOException {
                                        m196invoke();
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m196invoke() throws IOException {
                                        int valor = DonateClient.INSTANCE.pesos(DonacionesScreenKt.DonacionesScreen$lambda$13(mutableState5));
                                        if (valor < 2000) {
                                            DonacionesScreenKt.DonacionesScreen$lambda$20(mutableState12, donacionesTexts.getAmountMin());
                                            return;
                                        }
                                        DonacionesScreenKt.DonacionesScreen$lambda$17(mutableState7, true);
                                        DonacionesScreenKt.DonacionesScreen$lambda$20(mutableState12, "");
                                        BuildersKt.launch$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(donacionesTexts, context5, valor, mutableState7, mutableState12, mutableState8, mutableState9, mutableState10, null), 3, (Object) null);
                                    }

                                    /* JADX INFO: renamed from: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$5$1$2$2$1, reason: invalid class name */
                                    /* JADX INFO: compiled from: DonacionesScreen.kt */
                                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                                    @DebugMetadata(c = "com.dino.prueba.DonacionesScreenKt$DonacionesScreen$5$1$2$2$1", f = "DonacionesScreen.kt", i = {}, l = {280}, m = "invokeSuspend", n = {}, s = {})
                                    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                        final /* synthetic */ MutableState<Boolean> $ask$delegate;
                                        final /* synthetic */ MutableState<Boolean> $busy$delegate;
                                        final /* synthetic */ MutableState<Boolean> $comentado$delegate;
                                        final /* synthetic */ Context $context;
                                        final /* synthetic */ MutableState<String> $error$delegate;
                                        final /* synthetic */ MutableState<String> $estado$delegate;
                                        final /* synthetic */ DonacionesTexts $t;
                                        final /* synthetic */ int $valor;
                                        int label;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        AnonymousClass1(DonacionesTexts donacionesTexts, Context context, int i, MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, MutableState<String> mutableState4, MutableState<Boolean> mutableState5, Continuation<? super AnonymousClass1> continuation) {
                                            super(2, continuation);
                                            this.$t = donacionesTexts;
                                            this.$context = context;
                                            this.$valor = i;
                                            this.$busy$delegate = mutableState;
                                            this.$error$delegate = mutableState2;
                                            this.$ask$delegate = mutableState3;
                                            this.$estado$delegate = mutableState4;
                                            this.$comentado$delegate = mutableState5;
                                        }

                                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                            return new AnonymousClass1(this.$t, this.$context, this.$valor, this.$busy$delegate, this.$error$delegate, this.$ask$delegate, this.$estado$delegate, this.$comentado$delegate, continuation);
                                        }

                                        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                                        }

                                        public final Object invokeSuspend(Object $result) {
                                            AnonymousClass1 anonymousClass1;
                                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                            switch (this.label) {
                                                case 0:
                                                    ResultKt.throwOnFailure($result);
                                                    anonymousClass1 = this;
                                                    anonymousClass1.label = 1;
                                                    Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new DonacionesScreenKt$DonacionesScreen$5$1$2$2$1$data$1(anonymousClass1.$context, anonymousClass1.$valor, null), (Continuation) anonymousClass1);
                                                    if (objWithContext == coroutine_suspended) {
                                                        return coroutine_suspended;
                                                    }
                                                    $result = objWithContext;
                                                    break;
                                                case 1:
                                                    ResultKt.throwOnFailure($result);
                                                    anonymousClass1 = this;
                                                    break;
                                                default:
                                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            }
                                            DonateClient.Estado data = (DonateClient.Estado) $result;
                                            DonacionesScreenKt.DonacionesScreen$lambda$17(anonymousClass1.$busy$delegate, false);
                                            if (!data.getOk() || kotlin.text.StringsKt.isBlank(data.getUrl())) {
                                                DonacionesScreenKt.DonacionesScreen$lambda$20(anonymousClass1.$error$delegate, Intrinsics.areEqual(data.getError(), "minimo") ? anonymousClass1.$t.getAmountMin() : anonymousClass1.$t.getErrGeneral());
                                            } else {
                                                DonacionesScreenKt.DonacionesScreen$lambda$11(anonymousClass1.$ask$delegate, false);
                                                anonymousClass1.$estado$delegate.setValue("pendiente");
                                                DonacionesScreenKt.DonacionesScreen$lambda$8(anonymousClass1.$comentado$delegate, false);
                                                StoreClient.INSTANCE.abrir(anonymousClass1.$context, data.getUrl());
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    }
                                }, 6, (Object) null), Dp.constructor-impl(14), Dp.constructor-impl(10)), ColorKt.Color(4281009936L), 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer12, 196992, 0, 131032);
                                ComposerKt.sourceInformationMarkerEnd($composer12);
                                ComposerKt.sourceInformationMarkerEnd($composer12);
                                $composer12.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer12);
                                ComposerKt.sourceInformationMarkerEnd($composer12);
                                ComposerKt.sourceInformationMarkerEnd($composer12);
                                ComposerKt.sourceInformationMarkerEnd($composer12);
                                ComposerKt.sourceInformationMarkerEnd($composer12);
                                $composer12.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer12);
                                ComposerKt.sourceInformationMarkerEnd($composer12);
                                ComposerKt.sourceInformationMarkerEnd($composer12);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, $composer5, 54), $composer5, 390, 2);
                    } else {
                        $composer5 = $composer7;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i28 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer7, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScope rowScope4 = RowScopeInstance.INSTANCE;
                int i29 = ((390 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer7, -1624418279, "C101@4388L314,107@4777L7,107@4715L166:DonacionesScreen.kt#c0lho");
                error$delegate2 = error$delegate;
                Modifier modifier$iv14 = ClickableKt.clickable-XHw0xAI$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(42)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(14))), colors.m323getPanel0d7_KjU(), (Shape) null, 2, (Object) null), false, (String) null, (Role) null, function0, 7, (Object) null);
                Alignment contentAlignment$iv3 = Alignment.Companion.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer7, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv15 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
                int $changed$iv$iv14 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer7, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer7, 0);
                CompositionLocalMap localMap$iv$iv15 = $composer7.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv15 = ComposedModifierKt.materializeModifier($composer7, modifier$iv14);
                factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv14 = (($changed$iv$iv14 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer7, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer7.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer7.startReusableNode();
                if ($composer7.getInserting()) {
                    factory$iv$iv$iv4 = factory$iv$iv$iv3;
                    $composer7.createNode(factory$iv$iv$iv4);
                } else {
                    factory$iv$iv$iv4 = factory$iv$iv$iv3;
                    $composer7.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer7);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv15, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv15, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv14 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv14);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv15, ComposeUiNode.Companion.getSetModifier());
                int i30 = ($changed$iv$iv$iv14 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer7, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScope boxScope3 = BoxScopeInstance.INSTANCE;
                int i31 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer7, 2048270768, "C105@4654L7,105@4601L87:DonacionesScreen.kt#c0lho");
                ImageVector arrowBack2 = ArrowBackKt.getArrowBack(Icons.AutoMirrored.Rounded.INSTANCE);
                CompositionLocal this_$iv23 = StringsKt.getLocalText();
                ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume23 = $composer7.consume(this_$iv23);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                IconKt.Icon-ww6aTOc(arrowBack2, ((UiText) objConsume23).getBack(), (Modifier) null, colors.m318getCream0d7_KjU(), $composer7, 0, 4);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                $composer7.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                String title2 = t.getTitle();
                long jM318getCream0d7_KjU8 = colors.m318getCream0d7_KjU();
                CompositionLocal this_$iv24 = DinoAppKt.getLocalDisplay();
                ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume24 = $composer7.consume(this_$iv24);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                TextKt.Text--4IGK_g(title2, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(10), 0.0f, 0.0f, 0.0f, 14, (Object) null), jM318getCream0d7_KjU8, TextUnitKt.getSp(26), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume24, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer7, 199728, 0, 130960);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                $composer7.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                DeviceIdBannerKt.DeviceIdBanner(colors, $composer7, $dirty2 & 14);
                Modifier modifier$iv15 = ScrollKt.verticalScroll$default(ColumnScope.weight$default($this$DonacionesScreen_u24lambda_u2443, Modifier.Companion, 1.0f, false, 2, (Object) null), ScrollKt.rememberScrollState(0, $composer7, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null);
                str = "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo";
                ComposerKt.sourceInformationMarkerStart($composer7, -483455358, str);
                Arrangement.Vertical verticalArrangement$iv7 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv7 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv16 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv7, horizontalAlignment$iv7, $composer7, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv15 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer7, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer7, 0);
                CompositionLocalMap localMap$iv$iv16 = $composer7.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv16 = ComposedModifierKt.materializeModifier($composer7, modifier$iv15);
                factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv15 = (($changed$iv$iv15 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer7, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer7.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer7.startReusableNode();
                if ($composer7.getInserting()) {
                    $composer7.createNode(factory$iv$iv$iv5);
                } else {
                    $composer7.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer7);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv16, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv16, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv15 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv15);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv16, ComposeUiNode.Companion.getSetModifier());
                int i32 = ($changed$iv$iv$iv15 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer7, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScope columnScope6 = ColumnScopeInstance.INSTANCE;
                int i110 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer7, -1623543397, "C111@5011L2236,247@13760L30:DonacionesScreen.kt#c0lho");
                Modifier modifier$iv16 = PaddingKt.padding-3ABfNKs(BorderKt.border-xT4_qwU(BackgroundKt.background$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(28))), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4279899672L)), Color.box-impl(ColorKt.Color(4279046672L))}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), Dp.constructor-impl((float) 1.5d), ColorKt.Color(1207930787), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(28))), Dp.constructor-impl(14));
                Alignment.Vertical verticalAlignment$iv6 = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer7, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv17 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv6, $composer7, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv16 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer7, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer7, 0);
                CompositionLocalMap localMap$iv$iv17 = $composer7.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv17 = ComposedModifierKt.materializeModifier($composer7, modifier$iv16);
                factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv16 = (($changed$iv$iv16 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer7, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer7.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer7.startReusableNode();
                if ($composer7.getInserting()) {
                    factory$iv$iv$iv7 = factory$iv$iv$iv6;
                    $composer7.createNode(factory$iv$iv$iv7);
                } else {
                    factory$iv$iv$iv7 = factory$iv$iv$iv6;
                    $composer7.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer7);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv17, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv17, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv16 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv16);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv17, ComposeUiNode.Companion.getSetModifier());
                int i111 = ($changed$iv$iv$iv16 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer7, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                int i112 = ((384 >> 6) & 112) | 6;
                RowScope $this$DonacionesScreen_u24lambda_u2443_u24lambda_u2442_u24lambda_u2433 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer7, 2049207836, "C123@5521L43,122@5494L265,128@5776L29,129@5822L1411:DonacionesScreen.kt#c0lho");
                Painter painterPainterResource2 = PainterResources_androidKt.painterResource(R.drawable.dino_donaciones, $composer7, 0);
                String imageAlt2 = t.getImageAlt();
                Modifier materialized$iv$iv18 = RowScope.weight$default($this$DonacionesScreen_u24lambda_u2443_u24lambda_u2442_u24lambda_u2433, Modifier.Companion, 0.92f, false, 2, (Object) null);
                ImageKt.Image(painterPainterResource2, imageAlt2, SizeKt.height-3ABfNKs(materialized$iv$iv18, Dp.constructor-impl(148)), (Alignment) null, ContentScale.Companion.getFit(), 0.0f, (ColorFilter) null, $composer7, 24584, 104);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer7, 6);
                Modifier modifier$iv17 = RowScope.weight$default($this$DonacionesScreen_u24lambda_u2443_u24lambda_u2442_u24lambda_u2433, Modifier.Companion, 1.08f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer7, -483455358, str);
                Arrangement.Vertical verticalArrangement$iv8 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv8 = Alignment.Companion.getStart();
                int $i$f$Column4 = ((0 >> 3) & 14) | ((0 >> 3) & 112);
                MeasurePolicy measurePolicy$iv18 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv8, horizontalAlignment$iv8, $composer7, $i$f$Column4);
                int $changed$iv$iv17 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer7, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv5 = ComposablesKt.getCurrentCompositeKeyHash($composer7, 0);
                CompositionLocalMap localMap$iv$iv18 = $composer7.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv19 = ComposedModifierKt.materializeModifier($composer7, modifier$iv17);
                factory$iv$iv$iv8 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv17 = (($changed$iv$iv17 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer7, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer7.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer7.startReusableNode();
                if ($composer7.getInserting()) {
                    factory$iv$iv$iv9 = factory$iv$iv$iv8;
                    $composer7.createNode(factory$iv$iv$iv9);
                } else {
                    factory$iv$iv$iv9 = factory$iv$iv$iv8;
                    $composer7.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer7);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv18, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv18, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv17 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), block$iv$iv$iv17);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv19, ComposeUiNode.Companion.getSetModifier());
                int i113 = ($changed$iv$iv$iv17 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer7, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScope columnScope7 = ColumnScopeInstance.INSTANCE;
                int i114 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer7, 1293662732, "C130@5941L7,130@5875L126,131@6087L7,131@6022L166,132@6267L7,132@6209L125,138@6674L26,133@6355L860:DonacionesScreen.kt#c0lho");
                String eyebrow2 = t.getEyebrow();
                long jColor7 = ColorKt.Color(4294942641L);
                CompositionLocal this_$iv25 = DinoAppKt.getLocalBody();
                ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume25 = $composer7.consume(this_$iv25);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                TextKt.Text--4IGK_g(eyebrow2, (Modifier) null, jColor7, TextUnitKt.getSp(11), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume25, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer7, 200064, 0, 130962);
                String headline2 = t.getHeadline();
                long jM318getCream0d7_KjU9 = colors.m318getCream0d7_KjU();
                CompositionLocal this_$iv26 = DinoAppKt.getLocalDisplay();
                ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume26 = $composer7.consume(this_$iv26);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                TextKt.Text--4IGK_g(headline2, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(6), 0.0f, 0.0f, 13, (Object) null), jM318getCream0d7_KjU9, TextUnitKt.getSp(20), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume26, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer7, 199728, 0, 130960);
                String lead2 = t.getLead();
                long jM321getMuted0d7_KjU6 = colors.m321getMuted0d7_KjU();
                CompositionLocal this_$iv27 = DinoAppKt.getLocalBody();
                ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume27 = $composer7.consume(this_$iv27);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                TextKt.Text--4IGK_g(lead2, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(8), 0.0f, 0.0f, 13, (Object) null), jM321getMuted0d7_KjU6, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume27, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer7, 3120, 0, 130992);
                Modifier modifierBackground$default2 = BackgroundKt.background$default(ClipKt.clip(PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(12), 0.0f, 0.0f, 13, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(99))), Brush.Companion.horizontalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4294942641L)), Color.box-impl(ColorKt.Color(4294929288L)), Color.box-impl(ColorKt.Color(4294352973L))}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null);
                $composer7.startReplaceGroup(-789528683);
                ComposerKt.sourceInformation($composer7, "CC(remember):DonacionesScreen.kt#9igjgp");
                value$iv10 = $composer7.rememberedValue();
                if (value$iv10 == Composer.Companion.getEmpty()) {
                    ask$delegate = ask$delegate4;
                    error$delegate3 = error$delegate2;
                    value$iv10 = (Function0) new Function0<Unit>() { // from class: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$3$2$1$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m192invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m192invoke() {
                            DonacionesScreenKt.DonacionesScreen$lambda$11(ask$delegate, true);
                            DonacionesScreenKt.DonacionesScreen$lambda$20(error$delegate3, "");
                        }
                    };
                    $composer7.updateRememberedValue(value$iv10);
                } else {
                    ask$delegate = ask$delegate4;
                    error$delegate3 = error$delegate2;
                }
                $composer7.endReplaceGroup();
                ask$delegate2 = ask$delegate;
                Modifier modifier$iv18 = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-XHw0xAI$default(modifierBackground$default2, false, (String) null, (Role) null, (Function0) value$iv10, 7, (Object) null), Dp.constructor-impl(14), Dp.constructor-impl(10));
                Alignment.Vertical verticalAlignment$iv7 = Alignment.Companion.getCenterVertically();
                error$delegate4 = error$delegate3;
                ComposerKt.sourceInformationMarkerStart($composer7, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv19 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv7, $composer7, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv18 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer7, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv6 = ComposablesKt.getCurrentCompositeKeyHash($composer7, 0);
                CompositionLocalMap localMap$iv$iv19 = $composer7.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv20 = ComposedModifierKt.materializeModifier($composer7, modifier$iv18);
                factory$iv$iv$iv10 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv18 = (($changed$iv$iv18 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer7, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer7.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer7.startReusableNode();
                if ($composer7.getInserting()) {
                    factory$iv$iv$iv11 = factory$iv$iv$iv10;
                    $composer7.createNode(factory$iv$iv$iv11);
                } else {
                    factory$iv$iv$iv11 = factory$iv$iv$iv10;
                    $composer7.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv6 = Updater.constructor-impl($composer7);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv19, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv19, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv18 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv6.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), block$iv$iv$iv18);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv20, ComposeUiNode.Companion.getSetModifier());
                int i115 = ($changed$iv$iv$iv18 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer7, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScope rowScope5 = RowScopeInstance.INSTANCE;
                int i116 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer7, -1989500351, "C142@6897L93,143@7015L28,144@7133L7,144@7068L125:DonacionesScreen.kt#c0lho");
                IconKt.Icon-ww6aTOc(FavoriteKt.getFavorite(Icons.Rounded.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), ColorKt.Color(4281009936L), $composer7, 3504, 0);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer7, 6);
                String donate2 = t.getDonate();
                long jColor8 = ColorKt.Color(4281009936L);
                CompositionLocal this_$iv28 = DinoAppKt.getLocalBody();
                ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume28 = $composer7.consume(this_$iv28);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                TextKt.Text--4IGK_g(donate2, (Modifier) null, jColor8, TextUnitKt.getSp(14), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume28, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer7, 200064, 0, 130962);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                $composer7.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                $composer7.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                $composer7.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                $composer7.startReplaceGroup(-329403655);
                ComposerKt.sourceInformation($composer7, "149@7349L7,149@7288L129");
                if (Intrinsics.areEqual(DonacionesScreen$lambda$4(estado$delegate), "pendiente")) {
                    String payWait2 = t.getPayWait();
                    long jM321getMuted0d7_KjU7 = colors.m321getMuted0d7_KjU();
                    CompositionLocal this_$iv29 = DinoAppKt.getLocalBody();
                    ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume29 = $composer7.consume(this_$iv29);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    TextKt.Text--4IGK_g(payWait2, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(12), 0.0f, 0.0f, 13, (Object) null), jM321getMuted0d7_KjU7, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume29, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer7, 3120, 0, 130992);
                }
                $composer7.endReplaceGroup();
                $composer7.startReplaceGroup(-329398249);
                ComposerKt.sourceInformation($composer7, "150@7516L7,150@7457L127");
                if (Intrinsics.areEqual(DonacionesScreen$lambda$4(estado$delegate), "rechazado")) {
                    String payFail2 = t.getPayFail();
                    long jM319getHot0d7_KjU3 = colors.m319getHot0d7_KjU();
                    CompositionLocal this_$iv30 = DinoAppKt.getLocalBody();
                    ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume30 = $composer7.consume(this_$iv30);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    TextKt.Text--4IGK_g(payFail2, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(12), 0.0f, 0.0f, 13, (Object) null), jM319getHot0d7_KjU3, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume30, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer7, 3120, 0, 130992);
                }
                $composer7.endReplaceGroup();
                $composer7.startReplaceGroup(-329392887);
                ComposerKt.sourceInformation($composer7, "151@7701L7,151@7637L132");
                if (Intrinsics.areEqual(DonacionesScreen$lambda$4(estado$delegate), "aprobado")) {
                    String payOk2 = t.getPayOk();
                    long jColor9 = ColorKt.Color(4294955225L);
                    CompositionLocal this_$iv110 = DinoAppKt.getLocalBody();
                    ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume110 = $composer7.consume(this_$iv110);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    TextKt.Text--4IGK_g(payOk2, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(12), 0.0f, 0.0f, 13, (Object) null), jColor9, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume110, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer7, 3504, 0, 130992);
                }
                $composer7.endReplaceGroup();
                $composer7.startReplaceGroup(-329386992);
                ComposerKt.sourceInformation($composer7, "152@7861L7,152@7797L132");
                if (DonacionesScreen$lambda$7(comentado$delegate)) {
                    String saved2 = t.getSaved();
                    long jColor10 = ColorKt.Color(4294955225L);
                    CompositionLocal this_$iv111 = DinoAppKt.getLocalBody();
                    ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume111 = $composer7.consume(this_$iv111);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    TextKt.Text--4IGK_g(saved2, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(12), 0.0f, 0.0f, 13, (Object) null), jColor10, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume111, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer7, 3504, 0, 130992);
                }
                $composer7.endReplaceGroup();
                $composer7.startReplaceGroup(-329378596);
                ComposerKt.sourceInformation($composer7, "155@7980L3340");
                if (puedeComentar) {
                    Modifier modifier$iv19 = PaddingKt.padding-3ABfNKs(BackgroundKt.background-bw27NRU$default(ClipKt.clip(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(12), 0.0f, 0.0f, 13, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(22))), colors.m323getPanel0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(14));
                    ComposerKt.sourceInformationMarkerStart($composer7, -483455358, str);
                    Arrangement.Vertical verticalArrangement$iv9 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv9 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv20 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv9, horizontalAlignment$iv9, $composer7, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv19 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer7, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv12 = ComposablesKt.getCurrentCompositeKeyHash($composer7, 0);
                    CompositionLocalMap localMap$iv$iv20 = $composer7.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv21 = ComposedModifierKt.materializeModifier($composer7, modifier$iv19);
                    factory$iv$iv$iv22 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv19 = (($changed$iv$iv19 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer7, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer7.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer7.startReusableNode();
                    if ($composer7.getInserting()) {
                        $composer7.createNode(factory$iv$iv$iv22);
                    } else {
                        $composer7.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv12 = Updater.constructor-impl($composer7);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, measurePolicy$iv20, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, localMap$iv$iv20, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv19 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv12.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv12.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv12));
                    $this$Layout_u24lambda_u240$iv$iv12.apply(Integer.valueOf(compositeKeyHash$iv$iv12), block$iv$iv$iv19);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, materialized$iv$iv21, ComposeUiNode.Companion.getSetModifier());
                    int i117 = ($changed$iv$iv$iv19 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer7, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScope columnScope8 = ColumnScopeInstance.INSTANCE;
                    int i118 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer7, 2052021892, "C163@8354L7,163@8291L123,164@8496L7,164@8435L144,165@8658L7,165@8600L84,166@8737L24,166@8705L56,167@8782L29,168@8889L7,168@8832L83,169@8975L26,169@8936L65,173@9182L7,170@9022L2280:DonacionesScreen.kt#c0lho");
                    String noteTitle2 = t.getNoteTitle();
                    long jM318getCream0d7_KjU10 = colors.m318getCream0d7_KjU();
                    CompositionLocal this_$iv112 = DinoAppKt.getLocalBody();
                    ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume112 = $composer7.consume(this_$iv112);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    TextKt.Text--4IGK_g(noteTitle2, (Modifier) null, jM318getCream0d7_KjU10, TextUnitKt.getSp(16), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume112, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer7, 199680, 0, 130962);
                    String noteSub2 = t.getNoteSub();
                    long jM321getMuted0d7_KjU8 = colors.m321getMuted0d7_KjU();
                    CompositionLocal this_$iv113 = DinoAppKt.getLocalBody();
                    ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume113 = $composer7.consume(this_$iv113);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    TextKt.Text--4IGK_g(noteSub2, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(4), 0.0f, Dp.constructor-impl(10), 5, (Object) null), jM321getMuted0d7_KjU8, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume113, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer7, 3120, 0, 130992);
                    String name2 = t.getName();
                    long jM318getCream0d7_KjU11 = colors.m318getCream0d7_KjU();
                    CompositionLocal this_$iv114 = DinoAppKt.getLocalBody();
                    ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume114 = $composer7.consume(this_$iv114);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    TextKt.Text--4IGK_g(name2, (Modifier) null, jM318getCream0d7_KjU11, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume114, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer7, 3072, 0, 130994);
                    String strDonacionesScreen$lambda$23 = DonacionesScreen$lambda$22(nombre$delegate2);
                    String namePh2 = t.getNamePh();
                    $composer7.startReplaceGroup(620394868);
                    ComposerKt.sourceInformation($composer7, "CC(remember):DonacionesScreen.kt#9igjgp");
                    value$iv12 = $composer7.rememberedValue();
                    if (value$iv12 == Composer.Companion.getEmpty()) {
                        nombre$delegate = nombre$delegate2;
                        value$iv12 = (Function1) new Function1<String, Unit>() { // from class: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$3$2$2$1$1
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
                                nombre$delegate.setValue(kotlin.text.StringsKt.take(it, 40));
                            }
                        };
                        $composer7.updateRememberedValue(value$iv12);
                    } else {
                        nombre$delegate = nombre$delegate2;
                    }
                    $composer7.endReplaceGroup();
                    int $i$f$Column5 = ($dirty2 & 14) | 196608;
                    str5 = "C88@4444L9:Column.kt#2w3rfo";
                    str4 = "CC(remember):DonacionesScreen.kt#9igjgp";
                    final MutableState<String> nombre$delegate4 = nombre$delegate;
                    $composer2 = $composer7;
                    str2 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
                    str3 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                    m190CampowNKB57c(colors, strDonacionesScreen$lambda$23, namePh2, 0.0f, 0, (Function1) value$iv12, $composer7, $i$f$Column5, 24);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer7, 6);
                    String msg2 = t.getMsg();
                    long jM318getCream0d7_KjU12 = colors.m318getCream0d7_KjU();
                    CompositionLocal this_$iv115 = DinoAppKt.getLocalBody();
                    ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume115 = $composer7.consume(this_$iv115);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    TextKt.Text--4IGK_g(msg2, (Modifier) null, jM318getCream0d7_KjU12, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume115, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer7, 3072, 0, 130994);
                    String strDonacionesScreen$lambda$26 = DonacionesScreen$lambda$25(mensaje$delegate2);
                    String msgPh2 = t.getMsgPh();
                    float f2 = Dp.constructor-impl(96);
                    $composer7.startReplaceGroup(620402486);
                    ComposerKt.sourceInformation($composer7, str4);
                    it$iv2 = $composer7.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        mensaje$delegate = mensaje$delegate2;
                        value$iv13 = (Function1) new Function1<String, Unit>() { // from class: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$3$2$2$2$1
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
                                mensaje$delegate.setValue(kotlin.text.StringsKt.take(it, 280));
                            }
                        };
                        $composer7.updateRememberedValue(value$iv13);
                    } else {
                        mensaje$delegate = mensaje$delegate2;
                        value$iv13 = it$iv2;
                    }
                    $composer7.endReplaceGroup();
                    final MutableState<String> mensaje$delegate4 = mensaje$delegate;
                    m190CampowNKB57c(colors, strDonacionesScreen$lambda$26, msgPh2, f2, 0, (Function1) value$iv13, $composer7, ($dirty2 & 14) | 199680, 16);
                    if (DonacionesScreen$lambda$16(busy$delegate2)) {
                        save = t.getSaving();
                    } else {
                        save = t.getSave();
                    }
                    String str11 = save;
                    long jColor11 = ColorKt.Color(4281009936L);
                    CompositionLocal this_$iv116 = DinoAppKt.getLocalBody();
                    ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume116 = $composer7.consume(this_$iv116);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    i = 0;
                    TextKt.Text--4IGK_g(str11, PaddingKt.padding-VpY3zN4(ClickableKt.clickable-XHw0xAI$default(BackgroundKt.background$default(ClipKt.clip(PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(12), 0.0f, 0.0f, 13, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(99))), Brush.Companion.horizontalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4294942641L)), Color.box-impl(ColorKt.Color(4294929288L)), Color.box-impl(ColorKt.Color(4294352973L))}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), !DonacionesScreen$lambda$16(busy$delegate2), (String) null, (Role) null, new Function0<Unit>() { // from class: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$3$2$2$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m193invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m193invoke() {
                            if (kotlin.text.StringsKt.trim(DonacionesScreenKt.DonacionesScreen$lambda$22(nombre$delegate4)).toString().length() < 2) {
                                DonacionesScreenKt.DonacionesScreen$lambda$20(error$delegate4, t.getErrName());
                            } else {
                                if (kotlin.text.StringsKt.trim(DonacionesScreenKt.DonacionesScreen$lambda$25(mensaje$delegate4)).toString().length() < 3) {
                                    DonacionesScreenKt.DonacionesScreen$lambda$20(error$delegate4, t.getErrMsg());
                                    return;
                                }
                                DonacionesScreenKt.DonacionesScreen$lambda$17(busy$delegate2, true);
                                DonacionesScreenKt.DonacionesScreen$lambda$20(error$delegate4, "");
                                BuildersKt.launch$default(scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(t, context, nombre$delegate4, mensaje$delegate4, busy$delegate2, voices$delegate, estado$delegate, comentado$delegate, error$delegate4, null), 3, (Object) null);
                            }
                        }

                        /* JADX INFO: renamed from: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$3$2$2$3$1, reason: invalid class name */
                        /* JADX INFO: compiled from: DonacionesScreen.kt */
                        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                        @DebugMetadata(c = "com.dino.prueba.DonacionesScreenKt$DonacionesScreen$3$2$2$3$1", f = "DonacionesScreen.kt", i = {}, l = {192}, m = "invokeSuspend", n = {}, s = {})
                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                            final /* synthetic */ MutableState<Boolean> $busy$delegate;
                            final /* synthetic */ MutableState<Boolean> $comentado$delegate;
                            final /* synthetic */ Context $context;
                            final /* synthetic */ MutableState<String> $error$delegate;
                            final /* synthetic */ MutableState<String> $estado$delegate;
                            final /* synthetic */ MutableState<String> $mensaje$delegate;
                            final /* synthetic */ MutableState<String> $nombre$delegate;
                            final /* synthetic */ DonacionesTexts $t;
                            final /* synthetic */ MutableState<List<DonateClient.Voice>> $voices$delegate;
                            int label;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            AnonymousClass1(DonacionesTexts donacionesTexts, Context context, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, MutableState<List<DonateClient.Voice>> mutableState4, MutableState<String> mutableState5, MutableState<Boolean> mutableState6, MutableState<String> mutableState7, Continuation<? super AnonymousClass1> continuation) {
                                super(2, continuation);
                                this.$t = donacionesTexts;
                                this.$context = context;
                                this.$nombre$delegate = mutableState;
                                this.$mensaje$delegate = mutableState2;
                                this.$busy$delegate = mutableState3;
                                this.$voices$delegate = mutableState4;
                                this.$estado$delegate = mutableState5;
                                this.$comentado$delegate = mutableState6;
                                this.$error$delegate = mutableState7;
                            }

                            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                return new AnonymousClass1(this.$t, this.$context, this.$nombre$delegate, this.$mensaje$delegate, this.$busy$delegate, this.$voices$delegate, this.$estado$delegate, this.$comentado$delegate, this.$error$delegate, continuation);
                            }

                            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                            }

                            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                            /* JADX WARN: Code duplicated, block: B:37:0x00c2  */
                            public final Object invokeSuspend(Object $result) {
                                AnonymousClass1 anonymousClass1;
                                String errGeneral;
                                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0:
                                        ResultKt.throwOnFailure($result);
                                        anonymousClass1 = this;
                                        anonymousClass1.label = 1;
                                        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new DonacionesScreenKt$DonacionesScreen$3$2$2$3$1$data$1(anonymousClass1.$context, anonymousClass1.$nombre$delegate, anonymousClass1.$mensaje$delegate, null), (Continuation) anonymousClass1);
                                        if (objWithContext == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        $result = objWithContext;
                                        break;
                                    case 1:
                                        ResultKt.throwOnFailure($result);
                                        anonymousClass1 = this;
                                        break;
                                    default:
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                DonateClient.Estado data = (DonateClient.Estado) $result;
                                DonacionesScreenKt.DonacionesScreen$lambda$17(anonymousClass1.$busy$delegate, false);
                                if (data.getOk()) {
                                    DonacionesScreenKt.DonacionesScreen$apply(anonymousClass1.$voices$delegate, anonymousClass1.$estado$delegate, anonymousClass1.$comentado$delegate, data);
                                    DonacionesScreenKt.DonacionesScreen$lambda$8(anonymousClass1.$comentado$delegate, true);
                                    anonymousClass1.$estado$delegate.setValue("comentado");
                                } else {
                                    MutableState<String> mutableState = anonymousClass1.$error$delegate;
                                    switch (data.getError()) {
                                        case "comentario":
                                            errGeneral = anonymousClass1.$t.getErrMsg();
                                            break;
                                        case "limite":
                                            errGeneral = anonymousClass1.$t.getErrLimit();
                                            break;
                                        case "nombre":
                                            errGeneral = anonymousClass1.$t.getErrName();
                                            break;
                                        case "repetido":
                                            errGeneral = anonymousClass1.$t.getErrRepeat();
                                            break;
                                        case "pago":
                                            errGeneral = anonymousClass1.$t.getErrPay();
                                            break;
                                        default:
                                            errGeneral = anonymousClass1.$t.getErrGeneral();
                                            break;
                                    }
                                    DonacionesScreenKt.DonacionesScreen$lambda$20(mutableState, errGeneral);
                                }
                                return Unit.INSTANCE;
                            }
                        }
                    }, 6, (Object) null), Dp.constructor-impl(16), Dp.constructor-impl(10)), jColor11, 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume116, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer7, 196992, 0, 130968);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                } else {
                    $composer2 = $composer7;
                    str2 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
                    str3 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                    str4 = "CC(remember):DonacionesScreen.kt#9igjgp";
                    str5 = "C88@4444L9:Column.kt#2w3rfo";
                    i = 0;
                }
                $composer2.endReplaceGroup();
                $composer3 = $composer2;
                $composer3.startReplaceGroup(-329272840);
                ComposerKt.sourceInformation($composer3, "215@11453L7,215@11398L123");
                if (!kotlin.text.StringsKt.isBlank(DonacionesScreen$lambda$19(error$delegate4))) {
                    String strDonacionesScreen$lambda$110 = DonacionesScreen$lambda$19(error$delegate4);
                    long jM319getHot0d7_KjU4 = colors.m319getHot0d7_KjU();
                    CompositionLocal this_$iv117 = DinoAppKt.getLocalBody();
                    ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume117 = $composer3.consume(this_$iv117);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    TextKt.Text--4IGK_g(strDonacionesScreen$lambda$110, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(10), 0.0f, 0.0f, 13, (Object) null), jM319getHot0d7_KjU4, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume117, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 3120, 0, 130992);
                }
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-329264397);
                ComposerKt.sourceInformation($composer3, "219@11657L7,219@11592L167,220@11839L7,220@11776L146,221@11969L21,221@11939L1794");
                if (!DonacionesScreen$lambda$1(voices$delegate).isEmpty()) {
                    String voices2 = t.getVoices();
                    long jColor12 = ColorKt.Color(4294942641L);
                    CompositionLocal this_$iv118 = DinoAppKt.getLocalBody();
                    ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume118 = $composer3.consume(this_$iv118);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    TextKt.Text--4IGK_g(voices2, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(18), 0.0f, 0.0f, 13, (Object) null), jColor12, TextUnitKt.getSp(12), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume118, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 200112, 0, 130960);
                    String voicesSub2 = t.getVoicesSub();
                    long jM321getMuted0d7_KjU9 = colors.m321getMuted0d7_KjU();
                    CompositionLocal this_$iv119 = DinoAppKt.getLocalBody();
                    ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume119 = $composer3.consume(this_$iv119);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    TextKt.Text--4IGK_g(voicesSub2, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(4), 0.0f, Dp.constructor-impl(10), 5, (Object) null), jM321getMuted0d7_KjU9, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume119, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 3120, 0, 130992);
                    Modifier modifier$iv20 = ScrollKt.horizontalScroll$default(Modifier.Companion, ScrollKt.rememberScrollState(i, $composer3, i, 1), false, (FlingBehavior) null, false, 14, (Object) null);
                    Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
                    ComposerKt.sourceInformationMarkerStart($composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    Alignment.Vertical verticalAlignment$iv8 = Alignment.Companion.getTop();
                    MeasurePolicy measurePolicy$iv110 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv8, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                    int $changed$iv$iv20 = (48 << 3) & 112;
                    $i$f$Layout = 0;
                    str7 = str2;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, str7);
                    compositeKeyHash$iv$iv7 = ComposablesKt.getCurrentCompositeKeyHash($composer3, i);
                    localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv110 = ComposedModifierKt.materializeModifier($composer3, modifier$iv20);
                    factory$iv$iv$iv12 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv20 = (($changed$iv$iv20 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -692256719, str3);
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        factory$iv$iv$iv13 = factory$iv$iv$iv12;
                        $composer3.createNode(factory$iv$iv$iv13);
                    } else {
                        factory$iv$iv$iv13 = factory$iv$iv$iv12;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv7 = Updater.constructor-impl($composer3);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv110, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv20 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv7.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv7.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv7));
                    $this$Layout_u24lambda_u240$iv$iv7.apply(Integer.valueOf(compositeKeyHash$iv$iv7), block$iv$iv$iv20);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv110, ComposeUiNode.Companion.getSetModifier());
                    $changed$iv = ($changed$iv$iv$iv20 >> 6) & 14;
                    $composer$iv = $composer3;
                    i2 = 0;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScope rowScope6 = RowScopeInstance.INSTANCE;
                    $changed2 = ((48 >> 6) & 112) | 6;
                    $composer6 = $composer$iv;
                    ComposerKt.sourceInformationMarkerStart($composer6, 2055726392, "C:DonacionesScreen.kt#c0lho");
                    $composer6.startReplaceGroup(620503300);
                    ComposerKt.sourceInformation($composer6, "*223@12118L1575");
                    $this$forEach$iv = DonacionesScreen$lambda$1(voices$delegate);
                    $i$f$forEach = 0;
                    while (r23.hasNext()) {
                        DonateClient.Voice voice2 = (DonateClient.Voice) element$iv;
                        Iterable $this$forEach$iv3 = $this$forEach$iv;
                        int $i$f$forEach3 = $i$f$forEach;
                        int $changed$iv3 = $changed$iv;
                        int i119 = i2;
                        int $changed4 = $changed2;
                        CompositionLocalMap localMap$iv$iv110 = localMap$iv$iv;
                        Modifier modifier$iv110 = PaddingKt.padding-3ABfNKs(BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(240)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(22))), colors.m323getPanel0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(1), ColorKt.Color(704614307), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(22))), Dp.constructor-impl(14));
                        String str12 = str;
                        ComposerKt.sourceInformationMarkerStart($composer6, -483455358, str12);
                        Arrangement.Vertical verticalArrangement$iv10 = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv10 = Alignment.Companion.getStart();
                        int $i$f$Column6 = ((0 >> 3) & 14) | ((0 >> 3) & 112);
                        MeasurePolicy measurePolicy$iv111 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv10, horizontalAlignment$iv10, $composer6, $i$f$Column6);
                        int $changed$iv$iv110 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer6, -1323940314, str7);
                        compositeKeyHash$iv$iv8 = ComposablesKt.getCurrentCompositeKeyHash($composer6, 0);
                        CompositionLocalMap localMap$iv$iv111 = $composer6.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv111 = ComposedModifierKt.materializeModifier($composer6, modifier$iv110);
                        factory$iv$iv$iv14 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv110 = (($changed$iv$iv110 << 6) & 896) | 6;
                        int $i$f$Layout3 = $i$f$Layout;
                        ComposerKt.sourceInformationMarkerStart($composer6, -692256719, str3);
                        if (!($composer6.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer6.startReusableNode();
                        if ($composer6.getInserting()) {
                            factory$iv$iv$iv15 = factory$iv$iv$iv14;
                            $composer6.createNode(factory$iv$iv$iv15);
                        } else {
                            factory$iv$iv$iv15 = factory$iv$iv$iv14;
                            $composer6.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv8 = Updater.constructor-impl($composer6);
                        int compositeKeyHash$iv$iv15 = compositeKeyHash$iv$iv7;
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv111, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv111, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv110 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv8.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv8.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv8));
                        $this$Layout_u24lambda_u240$iv$iv8.apply(Integer.valueOf(compositeKeyHash$iv$iv8), block$iv$iv$iv110);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv111, ComposeUiNode.Companion.getSetModifier());
                        int i210 = ($changed$iv$iv$iv110 >> 6) & 14;
                        $composer$iv2 = $composer6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -384784025, str5);
                        ColumnScope columnScope9 = ColumnScopeInstance.INSTANCE;
                        int i211 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -1983886344, "C231@12530L972,242@13599L7,242@13531L136:DonacionesScreen.kt#c0lho");
                        Alignment.Vertical verticalAlignment$iv9 = Alignment.Companion.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        Modifier modifier$iv111 = Modifier.Companion;
                        MeasurePolicy measurePolicy$iv112 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv9, $composer$iv2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        int $changed$iv$iv111 = (384 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -1323940314, str7);
                        compositeKeyHash$iv$iv9 = ComposablesKt.getCurrentCompositeKeyHash($composer$iv2, 0);
                        CompositionLocalMap localMap$iv$iv112 = $composer$iv2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv112 = ComposedModifierKt.materializeModifier($composer$iv2, modifier$iv111);
                        factory$iv$iv$iv16 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv111 = (($changed$iv$iv111 << 6) & 896) | 6;
                        String str13 = str4;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -692256719, str3);
                        if (!($composer$iv2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer$iv2.startReusableNode();
                        if ($composer$iv2.getInserting()) {
                            factory$iv$iv$iv17 = factory$iv$iv$iv16;
                            $composer$iv2.createNode(factory$iv$iv$iv17);
                        } else {
                            factory$iv$iv$iv17 = factory$iv$iv$iv16;
                            $composer$iv2.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv9 = Updater.constructor-impl($composer$iv2);
                        Composer $composer12 = $composer3;
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, measurePolicy$iv112, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, localMap$iv$iv112, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv111 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv9.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv9.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv9));
                        $this$Layout_u24lambda_u240$iv$iv9.apply(Integer.valueOf(compositeKeyHash$iv$iv9), block$iv$iv$iv111);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, materialized$iv$iv112, ComposeUiNode.Companion.getSetModifier());
                        int i212 = ($changed$iv$iv$iv111 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        int i213 = ((384 >> 6) & 112) | 6;
                        RowScope $this$DonacionesScreen_u24lambda_u2443_u24lambda_u2442_u24lambda_u2441_u24lambda_u2440_u24lambda_u2439_u24lambda_u2439 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -1892557806, "C232@12616L285,235@12934L29,236@12996L350,240@13379L93:DonacionesScreen.kt#c0lho");
                        Modifier modifier$iv112 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(36)), RoundedCornerShapeKt.getCircleShape()), ColorKt.Color(4294942641L), (Shape) null, 2, (Object) null);
                        Alignment contentAlignment$iv4 = Alignment.Companion.getCenter();
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv113 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv4, false);
                        int $changed$iv$iv112 = (48 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -1323940314, str7);
                        compositeKeyHash$iv$iv10 = ComposablesKt.getCurrentCompositeKeyHash($composer$iv2, 0);
                        CompositionLocalMap localMap$iv$iv113 = $composer$iv2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv113 = ComposedModifierKt.materializeModifier($composer$iv2, modifier$iv112);
                        factory$iv$iv$iv18 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv112 = (($changed$iv$iv112 << 6) & 896) | 6;
                        Composer $composer$iv4 = $composer$iv;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -692256719, str3);
                        if (!($composer$iv2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer$iv2.startReusableNode();
                        if ($composer$iv2.getInserting()) {
                            factory$iv$iv$iv19 = factory$iv$iv$iv18;
                            $composer$iv2.createNode(factory$iv$iv$iv19);
                        } else {
                            factory$iv$iv$iv19 = factory$iv$iv$iv18;
                            $composer$iv2.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv10 = Updater.constructor-impl($composer$iv2);
                        Composer $composer13 = $composer6;
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, measurePolicy$iv113, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, localMap$iv$iv113, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv112 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv10.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv10.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv10));
                        $this$Layout_u24lambda_u240$iv$iv10.apply(Integer.valueOf(compositeKeyHash$iv$iv10), block$iv$iv$iv112);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, materialized$iv$iv113, ComposeUiNode.Companion.getSetModifier());
                        int i214 = ($changed$iv$iv$iv112 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                        BoxScope boxScope4 = BoxScopeInstance.INSTANCE;
                        int i215 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -1135157883, "C233@12765L102:DonacionesScreen.kt#c0lho");
                        String upperCase2 = kotlin.text.StringsKt.take(kotlin.text.StringsKt.trim(voice2.getNombre()).toString(), 1).toUpperCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                        TextKt.Text--4IGK_g(upperCase2, (Modifier) null, ColorKt.Color(4279962126L), 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer$iv2, 196992, 0, 131034);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        $composer$iv2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer$iv2, 6);
                        Modifier modifier$iv113 = RowScope.weight$default($this$DonacionesScreen_u24lambda_u2443_u24lambda_u2442_u24lambda_u2441_u24lambda_u2440_u24lambda_u2439_u24lambda_u2439, Modifier.Companion, 1.0f, false, 2, (Object) null);
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -483455358, str12);
                        Arrangement.Vertical verticalArrangement$iv11 = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv11 = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv114 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv11, horizontalAlignment$iv11, $composer$iv2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv113 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -1323940314, str7);
                        compositeKeyHash$iv$iv11 = ComposablesKt.getCurrentCompositeKeyHash($composer$iv2, 0);
                        CompositionLocalMap localMap$iv$iv114 = $composer$iv2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv114 = ComposedModifierKt.materializeModifier($composer$iv2, modifier$iv113);
                        factory$iv$iv$iv20 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv113 = (($changed$iv$iv113 << 6) & 896) | 6;
                        str = str12;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -692256719, str3);
                        if (!($composer$iv2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer$iv2.startReusableNode();
                        if ($composer$iv2.getInserting()) {
                            factory$iv$iv$iv21 = factory$iv$iv$iv20;
                            $composer$iv2.createNode(factory$iv$iv$iv21);
                        } else {
                            factory$iv$iv$iv21 = factory$iv$iv$iv20;
                            $composer$iv2.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv11 = Updater.constructor-impl($composer$iv2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, measurePolicy$iv114, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, localMap$iv$iv114, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv113 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv11.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv11.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv11));
                        $this$Layout_u24lambda_u240$iv$iv11.apply(Integer.valueOf(compositeKeyHash$iv$iv11), block$iv$iv$iv113);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, materialized$iv$iv114, ComposeUiNode.Companion.getSetModifier());
                        int i216 = ($changed$iv$iv$iv113 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -384784025, str5);
                        ColumnScope columnScope10 = ColumnScopeInstance.INSTANCE;
                        int i217 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -1134858671, "C237@13126L7,237@13062L124,238@13286L7,238@13223L89:DonacionesScreen.kt#c0lho");
                        String nombre2 = voice2.getNombre();
                        long jM318getCream0d7_KjU13 = colors.m318getCream0d7_KjU();
                        CompositionLocal this_$iv210 = DinoAppKt.getLocalBody();
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        Object objConsume210 = $composer$iv2.consume(this_$iv210);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        TextKt.Text--4IGK_g(nombre2, (Modifier) null, jM318getCream0d7_KjU13, TextUnitKt.getSp(14), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume210, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer$iv2, 199680, 0, 130962);
                        String fecha2 = voice2.getFecha();
                        long jM321getMuted0d7_KjU10 = colors.m321getMuted0d7_KjU();
                        CompositionLocal this_$iv211 = DinoAppKt.getLocalBody();
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        Object objConsume211 = $composer$iv2.consume(this_$iv211);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        TextKt.Text--4IGK_g(fecha2, (Modifier) null, jM321getMuted0d7_KjU10, TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume211, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer$iv2, 3072, 0, 130994);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        $composer$iv2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        IconKt.Icon-ww6aTOc(FavoriteKt.getFavorite(Icons.Rounded.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), ColorKt.Color(4294938531L), $composer$iv2, 3504, 0);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        $composer$iv2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        String comentario2 = voice2.getComentario();
                        long jM318getCream0d7_KjU14 = colors.m318getCream0d7_KjU();
                        CompositionLocal this_$iv212 = DinoAppKt.getLocalBody();
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        Object objConsume212 = $composer$iv2.consume(this_$iv212);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        TextKt.Text--4IGK_g(comentario2, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(10), 0.0f, 0.0f, 13, (Object) null), jM318getCream0d7_KjU14, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume212, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer$iv2, 3120, 0, 130992);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        $composer13.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer13);
                        ComposerKt.sourceInformationMarkerEnd($composer13);
                        ComposerKt.sourceInformationMarkerEnd($composer13);
                        $i$f$forEach = $i$f$forEach3;
                        $this$forEach$iv = $this$forEach$iv3;
                        i2 = i119;
                        $changed$iv = $changed$iv3;
                        $changed2 = $changed4;
                        localMap$iv$iv = localMap$iv$iv110;
                        $i$f$Layout = $i$f$Layout3;
                        compositeKeyHash$iv$iv7 = compositeKeyHash$iv$iv15;
                        str4 = str13;
                        $composer3 = $composer12;
                        $composer$iv = $composer$iv4;
                        $composer6 = $composer13;
                    }
                    $composer4 = $composer3;
                    Composer $composer14 = $composer6;
                    str6 = str4;
                    $composer14.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer14);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                } else {
                    $composer4 = $composer3;
                    str6 = str4;
                }
                $composer4.endReplaceGroup();
                Composer $composer15 = $composer4;
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24)), $composer15, 6);
                ComposerKt.sourceInformationMarkerEnd($composer15);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                $composer7.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                $composer7.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                if (DonacionesScreen$lambda$10(ask$delegate2)) {
                    $composer5 = $composer7;
                    $composer5.startReplaceGroup(-230458743);
                    ComposerKt.sourceInformation($composer5, str6);
                    it$iv = $composer5.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        busy$delegate = busy$delegate2;
                        ask$delegate3 = ask$delegate2;
                        error$delegate5 = error$delegate4;
                        value$iv11 = new Function0<Unit>() { // from class: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            public /* bridge */ /* synthetic */ Object invoke() {
                                m194invoke();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m194invoke() {
                                if (DonacionesScreenKt.DonacionesScreen$lambda$16(busy$delegate)) {
                                    return;
                                }
                                DonacionesScreenKt.DonacionesScreen$lambda$11(ask$delegate3, false);
                                DonacionesScreenKt.DonacionesScreen$lambda$20(error$delegate5, "");
                            }
                        };
                        $composer5.updateRememberedValue(value$iv11);
                    } else {
                        busy$delegate = busy$delegate2;
                        ask$delegate3 = ask$delegate2;
                        error$delegate5 = error$delegate4;
                        value$iv11 = it$iv;
                    }
                    Function0 function2 = (Function0) value$iv11;
                    $composer5.endReplaceGroup();
                    final MutableState<String> mutableState4 = error$delegate5;
                    final MutableState<Boolean> mutableState5 = busy$delegate;
                    final MutableState<Boolean> mutableState6 = ask$delegate3;
                    AndroidDialog_androidKt.Dialog(function2, (DialogProperties) null, ComposableLambdaKt.rememberComposableLambda(1470814668, true, new Function2<Composer, Integer, Unit>() { // from class: com.dino.prueba.DonacionesScreenKt.DonacionesScreen.5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                            invoke((Composer) p1, ((Number) p2).intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX WARN: Code duplicated, block: B:28:0x02cb  */
                        /* JADX WARN: Code duplicated, block: B:29:0x02dd  */
                        /* JADX WARN: Code duplicated, block: B:32:0x032d  */
                        /* JADX WARN: Code duplicated, block: B:35:0x0413  */
                        /* JADX WARN: Code duplicated, block: B:38:0x041f  */
                        /* JADX WARN: Code duplicated, block: B:39:0x0423  */
                        /* JADX WARN: Code duplicated, block: B:50:0x04e3  */
                        /* JADX WARN: Code duplicated, block: B:51:0x04f7  */
                        /* JADX WARN: Code duplicated, block: B:54:0x066a  */
                        /* JADX WARN: Code duplicated, block: B:57:? A[RETURN, SYNTHETIC] */
                        public final void invoke(Composer $composer16, int $changed5) {
                            Function0 factory$iv$iv$iv24;
                            Context context2;
                            Object value$iv14;
                            int compositeKeyHash$iv$iv16;
                            Function0 factory$iv$iv$iv25;
                            Composer $this$Layout_u24lambda_u240$iv$iv14;
                            Object value$iv15;
                            final MutableState<String> mutableState7;
                            ComposerKt.sourceInformation($composer16, "C253@13915L2841:DonacionesScreen.kt#c0lho");
                            if (($changed5 & 11) == 2 && $composer16.getSkipping()) {
                                $composer16.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1470814668, $changed5, -1, "com.dino.prueba.DonacionesScreen.<anonymous> (DonacionesScreen.kt:253)");
                            }
                            Modifier modifier$iv114 = PaddingKt.padding-3ABfNKs(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(24))), colors.m323getPanel0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(18));
                            final DonacionesTexts donacionesTexts = t;
                            Palette palette = colors;
                            final MutableState<String> mutableState8 = monto$delegate;
                            MutableState<String> mutableState9 = mutableState4;
                            final MutableState<Boolean> mutableState10 = mutableState5;
                            final MutableState<Boolean> mutableState11 = mutableState6;
                            final CoroutineScope coroutineScope = scope;
                            Context context3 = context;
                            final MutableState<String> mutableState12 = estado$delegate;
                            final MutableState<Boolean> mutableState13 = comentado$delegate;
                            ComposerKt.sourceInformationMarkerStart($composer16, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                            Arrangement.Vertical verticalArrangement$iv12 = Arrangement.INSTANCE.getTop();
                            Alignment.Horizontal horizontalAlignment$iv12 = Alignment.Companion.getStart();
                            MeasurePolicy measurePolicy$iv115 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv12, horizontalAlignment$iv12, $composer16, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                            int $changed$iv$iv114 = (0 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer16, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv17 = ComposablesKt.getCurrentCompositeKeyHash($composer16, 0);
                            CompositionLocalMap localMap$iv$iv115 = $composer16.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv115 = ComposedModifierKt.materializeModifier($composer16, modifier$iv114);
                            Function0 factory$iv$iv$iv26 = ComposeUiNode.Companion.getConstructor();
                            int $changed$iv$iv$iv114 = (($changed$iv$iv114 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer16, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!($composer16.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer16.startReusableNode();
                            if ($composer16.getInserting()) {
                                factory$iv$iv$iv24 = factory$iv$iv$iv26;
                                $composer16.createNode(factory$iv$iv$iv24);
                            } else {
                                factory$iv$iv$iv24 = factory$iv$iv$iv26;
                                $composer16.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv15 = Updater.constructor-impl($composer16);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, measurePolicy$iv115, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, localMap$iv$iv115, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 block$iv$iv$iv114 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv15.getInserting()) {
                                context2 = context3;
                                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv15.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv17))) {
                                }
                                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, materialized$iv$iv115, ComposeUiNode.Companion.getSetModifier());
                                int i218 = ($changed$iv$iv$iv114 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer16, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                                ColumnScope columnScope11 = ColumnScopeInstance.INSTANCE;
                                int i219 = ((0 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer16, -1614748108, "C256@14136L7,256@14068L128,257@14277L7,257@14213L147,258@14442L7,258@14377L91,259@14547L34,259@14485L96,261@14761L1981:DonacionesScreen.kt#c0lho");
                                String amountTitle2 = donacionesTexts.getAmountTitle();
                                long jM318getCream0d7_KjU15 = palette.m318getCream0d7_KjU();
                                CompositionLocal this_$iv213 = DinoAppKt.getLocalDisplay();
                                ComposerKt.sourceInformationMarkerStart($composer16, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                                Object objConsume213 = $composer16.consume(this_$iv213);
                                ComposerKt.sourceInformationMarkerEnd($composer16);
                                TextKt.Text--4IGK_g(amountTitle2, (Modifier) null, jM318getCream0d7_KjU15, TextUnitKt.getSp(20), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume213, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer16, 199680, 0, 130962);
                                String amountHint2 = donacionesTexts.getAmountHint();
                                long jM321getMuted0d7_KjU11 = palette.m321getMuted0d7_KjU();
                                CompositionLocal this_$iv214 = DinoAppKt.getLocalBody();
                                ComposerKt.sourceInformationMarkerStart($composer16, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                                Object objConsume214 = $composer16.consume(this_$iv214);
                                ComposerKt.sourceInformationMarkerEnd($composer16);
                                TextKt.Text--4IGK_g(amountHint2, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(6), 0.0f, Dp.constructor-impl(10), 5, (Object) null), jM321getMuted0d7_KjU11, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume214, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer16, 3120, 0, 130992);
                                String amountLabel2 = donacionesTexts.getAmountLabel();
                                long jM318getCream0d7_KjU16 = palette.m318getCream0d7_KjU();
                                CompositionLocal this_$iv215 = DinoAppKt.getLocalBody();
                                ComposerKt.sourceInformationMarkerStart($composer16, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                                Object objConsume215 = $composer16.consume(this_$iv215);
                                ComposerKt.sourceInformationMarkerEnd($composer16);
                                TextKt.Text--4IGK_g(amountLabel2, (Modifier) null, jM318getCream0d7_KjU16, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume215, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer16, 3072, 0, 130994);
                                String strDonacionesScreen$lambda$14 = DonacionesScreenKt.DonacionesScreen$lambda$13(mutableState8);
                                int i33 = KeyboardType.Companion.getNumber-PjHm6EE();
                                $composer16.startReplaceGroup(-329170625);
                                ComposerKt.sourceInformation($composer16, "CC(remember):DonacionesScreen.kt#9igjgp");
                                value$iv14 = $composer16.rememberedValue();
                                if (value$iv14 == Composer.Companion.getEmpty()) {
                                    value$iv14 = (Function1) new Function1<String, Unit>() { // from class: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$5$1$1$1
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
                                            mutableState8.setValue(DonateClient.INSTANCE.miles(it));
                                        }
                                    };
                                    $composer16.updateRememberedValue(value$iv14);
                                }
                                $composer16.endReplaceGroup();
                                DonacionesScreenKt.m190CampowNKB57c(palette, strDonacionesScreen$lambda$14, "2.000", 0.0f, i33, (Function1) value$iv14, $composer16, 221568, 8);
                                $composer16.startReplaceGroup(-329168881);
                                ComposerKt.sourceInformation($composer16, "260@14677L7,260@14622L122");
                                if (!kotlin.text.StringsKt.isBlank(DonacionesScreenKt.DonacionesScreen$lambda$19(mutableState9))) {
                                    String strDonacionesScreen$lambda$111 = DonacionesScreenKt.DonacionesScreen$lambda$19(mutableState9);
                                    long jM319getHot0d7_KjU5 = palette.m319getHot0d7_KjU();
                                    CompositionLocal this_$iv216 = DinoAppKt.getLocalBody();
                                    ComposerKt.sourceInformationMarkerStart($composer16, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                                    Object objConsume216 = $composer16.consume(this_$iv216);
                                    ComposerKt.sourceInformationMarkerEnd($composer16);
                                    TextKt.Text--4IGK_g(strDonacionesScreen$lambda$111, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(8), 0.0f, 0.0f, 13, (Object) null), jM319getHot0d7_KjU5, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume216, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer16, 3120, 0, 130992);
                                }
                                $composer16.endReplaceGroup();
                                Modifier modifier$iv115 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(14), 0.0f, 0.0f, 13, (Object) null);
                                Arrangement.Horizontal horizontalArrangement$iv5 = Arrangement.INSTANCE.getEnd();
                                ComposerKt.sourceInformationMarkerStart($composer16, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                                Alignment.Vertical verticalAlignment$iv10 = Alignment.Companion.getTop();
                                MeasurePolicy measurePolicy$iv116 = RowKt.rowMeasurePolicy(horizontalArrangement$iv5, verticalAlignment$iv10, $composer16, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                                int $changed$iv$iv115 = (54 << 3) & 112;
                                ComposerKt.sourceInformationMarkerStart($composer16, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                compositeKeyHash$iv$iv16 = ComposablesKt.getCurrentCompositeKeyHash($composer16, 0);
                                CompositionLocalMap localMap$iv$iv116 = $composer16.getCurrentCompositionLocalMap();
                                Modifier materialized$iv$iv116 = ComposedModifierKt.materializeModifier($composer16, modifier$iv115);
                                factory$iv$iv$iv25 = ComposeUiNode.Companion.getConstructor();
                                int $changed$iv$iv$iv115 = (($changed$iv$iv115 << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer16, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                if (!($composer16.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer16.startReusableNode();
                                if ($composer16.getInserting()) {
                                    $composer16.createNode(factory$iv$iv$iv25);
                                } else {
                                    $composer16.useNode();
                                }
                                $this$Layout_u24lambda_u240$iv$iv14 = Updater.constructor-impl($composer16);
                                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, measurePolicy$iv116, ComposeUiNode.Companion.getSetMeasurePolicy());
                                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, localMap$iv$iv116, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                Function2 block$iv$iv$iv115 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                                if (!$this$Layout_u24lambda_u240$iv$iv14.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv14.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv16))) {
                                    $this$Layout_u24lambda_u240$iv$iv14.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv16));
                                    $this$Layout_u24lambda_u240$iv$iv14.apply(Integer.valueOf(compositeKeyHash$iv$iv16), block$iv$iv$iv115);
                                }
                                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, materialized$iv$iv116, ComposeUiNode.Companion.getSetModifier());
                                int i34 = ($changed$iv$iv$iv115 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer16, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                                RowScope rowScope7 = RowScopeInstance.INSTANCE;
                                int i35 = ((54 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer16, 2058516237, "C262@14964L27,262@14874L133,263@15028L1696:DonacionesScreen.kt#c0lho");
                                String amountCancel2 = donacionesTexts.getAmountCancel();
                                long jM318getCream0d7_KjU17 = palette.m318getCream0d7_KjU();
                                Modifier modifier2 = Modifier.Companion;
                                boolean z2 = !DonacionesScreenKt.DonacionesScreen$lambda$16(mutableState10);
                                $composer16.startReplaceGroup(620594135);
                                ComposerKt.sourceInformation($composer16, "CC(remember):DonacionesScreen.kt#9igjgp");
                                value$iv15 = $composer16.rememberedValue();
                                if (value$iv15 == Composer.Companion.getEmpty()) {
                                    mutableState7 = mutableState9;
                                    value$iv15 = (Function0) new Function0<Unit>() { // from class: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$5$1$2$1$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(0);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke() {
                                            m195invoke();
                                            return Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                        public final void m195invoke() {
                                            DonacionesScreenKt.DonacionesScreen$lambda$11(mutableState11, false);
                                            DonacionesScreenKt.DonacionesScreen$lambda$20(mutableState7, "");
                                        }
                                    };
                                    $composer16.updateRememberedValue(value$iv15);
                                } else {
                                    mutableState7 = mutableState9;
                                }
                                $composer16.endReplaceGroup();
                                TextKt.Text--4IGK_g(amountCancel2, PaddingKt.padding-3ABfNKs(ClickableKt.clickable-XHw0xAI$default(modifier2, z2, (String) null, (Role) null, (Function0) value$iv15, 6, (Object) null), Dp.constructor-impl(10)), jM318getCream0d7_KjU17, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer16, 0, 0, 131064);
                                final MutableState<String> mutableState14 = mutableState7;
                                final Context context5 = context2;
                                TextKt.Text--4IGK_g(donacionesTexts.getAmountGo(), PaddingKt.padding-VpY3zN4(ClickableKt.clickable-XHw0xAI$default(BackgroundKt.background$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(99))), Brush.Companion.horizontalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4294942641L)), Color.box-impl(ColorKt.Color(4294929288L)), Color.box-impl(ColorKt.Color(4294352973L))}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), !DonacionesScreenKt.DonacionesScreen$lambda$16(mutableState10), (String) null, (Role) null, new Function0<Unit>() { // from class: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$5$1$2$2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke() throws IOException {
                                        m196invoke();
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m196invoke() throws IOException {
                                        int valor = DonateClient.INSTANCE.pesos(DonacionesScreenKt.DonacionesScreen$lambda$13(mutableState8));
                                        if (valor < 2000) {
                                            DonacionesScreenKt.DonacionesScreen$lambda$20(mutableState14, donacionesTexts.getAmountMin());
                                            return;
                                        }
                                        DonacionesScreenKt.DonacionesScreen$lambda$17(mutableState10, true);
                                        DonacionesScreenKt.DonacionesScreen$lambda$20(mutableState14, "");
                                        BuildersKt.launch$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(donacionesTexts, context5, valor, mutableState10, mutableState14, mutableState11, mutableState12, mutableState13, null), 3, (Object) null);
                                    }

                                    /* JADX INFO: renamed from: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$5$1$2$2$1, reason: invalid class name */
                                    /* JADX INFO: compiled from: DonacionesScreen.kt */
                                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                                    @DebugMetadata(c = "com.dino.prueba.DonacionesScreenKt$DonacionesScreen$5$1$2$2$1", f = "DonacionesScreen.kt", i = {}, l = {280}, m = "invokeSuspend", n = {}, s = {})
                                    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                        final /* synthetic */ MutableState<Boolean> $ask$delegate;
                                        final /* synthetic */ MutableState<Boolean> $busy$delegate;
                                        final /* synthetic */ MutableState<Boolean> $comentado$delegate;
                                        final /* synthetic */ Context $context;
                                        final /* synthetic */ MutableState<String> $error$delegate;
                                        final /* synthetic */ MutableState<String> $estado$delegate;
                                        final /* synthetic */ DonacionesTexts $t;
                                        final /* synthetic */ int $valor;
                                        int label;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        AnonymousClass1(DonacionesTexts donacionesTexts, Context context, int i, MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, MutableState<String> mutableState4, MutableState<Boolean> mutableState5, Continuation<? super AnonymousClass1> continuation) {
                                            super(2, continuation);
                                            this.$t = donacionesTexts;
                                            this.$context = context;
                                            this.$valor = i;
                                            this.$busy$delegate = mutableState;
                                            this.$error$delegate = mutableState2;
                                            this.$ask$delegate = mutableState3;
                                            this.$estado$delegate = mutableState4;
                                            this.$comentado$delegate = mutableState5;
                                        }

                                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                            return new AnonymousClass1(this.$t, this.$context, this.$valor, this.$busy$delegate, this.$error$delegate, this.$ask$delegate, this.$estado$delegate, this.$comentado$delegate, continuation);
                                        }

                                        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                                        }

                                        public final Object invokeSuspend(Object $result) {
                                            AnonymousClass1 anonymousClass1;
                                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                            switch (this.label) {
                                                case 0:
                                                    ResultKt.throwOnFailure($result);
                                                    anonymousClass1 = this;
                                                    anonymousClass1.label = 1;
                                                    Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new DonacionesScreenKt$DonacionesScreen$5$1$2$2$1$data$1(anonymousClass1.$context, anonymousClass1.$valor, null), (Continuation) anonymousClass1);
                                                    if (objWithContext == coroutine_suspended) {
                                                        return coroutine_suspended;
                                                    }
                                                    $result = objWithContext;
                                                    break;
                                                case 1:
                                                    ResultKt.throwOnFailure($result);
                                                    anonymousClass1 = this;
                                                    break;
                                                default:
                                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            }
                                            DonateClient.Estado data = (DonateClient.Estado) $result;
                                            DonacionesScreenKt.DonacionesScreen$lambda$17(anonymousClass1.$busy$delegate, false);
                                            if (!data.getOk() || kotlin.text.StringsKt.isBlank(data.getUrl())) {
                                                DonacionesScreenKt.DonacionesScreen$lambda$20(anonymousClass1.$error$delegate, Intrinsics.areEqual(data.getError(), "minimo") ? anonymousClass1.$t.getAmountMin() : anonymousClass1.$t.getErrGeneral());
                                            } else {
                                                DonacionesScreenKt.DonacionesScreen$lambda$11(anonymousClass1.$ask$delegate, false);
                                                anonymousClass1.$estado$delegate.setValue("pendiente");
                                                DonacionesScreenKt.DonacionesScreen$lambda$8(anonymousClass1.$comentado$delegate, false);
                                                StoreClient.INSTANCE.abrir(anonymousClass1.$context, data.getUrl());
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    }
                                }, 6, (Object) null), Dp.constructor-impl(14), Dp.constructor-impl(10)), ColorKt.Color(4281009936L), 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer16, 196992, 0, 131032);
                                ComposerKt.sourceInformationMarkerEnd($composer16);
                                ComposerKt.sourceInformationMarkerEnd($composer16);
                                $composer16.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer16);
                                ComposerKt.sourceInformationMarkerEnd($composer16);
                                ComposerKt.sourceInformationMarkerEnd($composer16);
                                ComposerKt.sourceInformationMarkerEnd($composer16);
                                ComposerKt.sourceInformationMarkerEnd($composer16);
                                $composer16.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer16);
                                ComposerKt.sourceInformationMarkerEnd($composer16);
                                ComposerKt.sourceInformationMarkerEnd($composer16);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                            context2 = context3;
                            $this$Layout_u24lambda_u240$iv$iv15.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv17));
                            $this$Layout_u24lambda_u240$iv$iv15.apply(Integer.valueOf(compositeKeyHash$iv$iv17), block$iv$iv$iv114);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, materialized$iv$iv115, ComposeUiNode.Companion.getSetModifier());
                            int i2110 = ($changed$iv$iv$iv114 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer16, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                            ColumnScope columnScope12 = ColumnScopeInstance.INSTANCE;
                            int i2111 = ((0 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer16, -1614748108, "C256@14136L7,256@14068L128,257@14277L7,257@14213L147,258@14442L7,258@14377L91,259@14547L34,259@14485L96,261@14761L1981:DonacionesScreen.kt#c0lho");
                            String amountTitle3 = donacionesTexts.getAmountTitle();
                            long jM318getCream0d7_KjU18 = palette.m318getCream0d7_KjU();
                            CompositionLocal this_$iv217 = DinoAppKt.getLocalDisplay();
                            ComposerKt.sourceInformationMarkerStart($composer16, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                            Object objConsume217 = $composer16.consume(this_$iv217);
                            ComposerKt.sourceInformationMarkerEnd($composer16);
                            TextKt.Text--4IGK_g(amountTitle3, (Modifier) null, jM318getCream0d7_KjU18, TextUnitKt.getSp(20), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume217, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer16, 199680, 0, 130962);
                            String amountHint3 = donacionesTexts.getAmountHint();
                            long jM321getMuted0d7_KjU12 = palette.m321getMuted0d7_KjU();
                            CompositionLocal this_$iv218 = DinoAppKt.getLocalBody();
                            ComposerKt.sourceInformationMarkerStart($composer16, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                            Object objConsume218 = $composer16.consume(this_$iv218);
                            ComposerKt.sourceInformationMarkerEnd($composer16);
                            TextKt.Text--4IGK_g(amountHint3, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(6), 0.0f, Dp.constructor-impl(10), 5, (Object) null), jM321getMuted0d7_KjU12, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume218, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer16, 3120, 0, 130992);
                            String amountLabel3 = donacionesTexts.getAmountLabel();
                            long jM318getCream0d7_KjU19 = palette.m318getCream0d7_KjU();
                            CompositionLocal this_$iv219 = DinoAppKt.getLocalBody();
                            ComposerKt.sourceInformationMarkerStart($composer16, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                            Object objConsume219 = $composer16.consume(this_$iv219);
                            ComposerKt.sourceInformationMarkerEnd($composer16);
                            TextKt.Text--4IGK_g(amountLabel3, (Modifier) null, jM318getCream0d7_KjU19, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume219, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer16, 3072, 0, 130994);
                            String strDonacionesScreen$lambda$15 = DonacionesScreenKt.DonacionesScreen$lambda$13(mutableState8);
                            int i36 = KeyboardType.Companion.getNumber-PjHm6EE();
                            $composer16.startReplaceGroup(-329170625);
                            ComposerKt.sourceInformation($composer16, "CC(remember):DonacionesScreen.kt#9igjgp");
                            value$iv14 = $composer16.rememberedValue();
                            if (value$iv14 == Composer.Companion.getEmpty()) {
                                value$iv14 = (Function1) new Function1<String, Unit>() { // from class: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$5$1$1$1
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
                                        mutableState8.setValue(DonateClient.INSTANCE.miles(it));
                                    }
                                };
                                $composer16.updateRememberedValue(value$iv14);
                            }
                            $composer16.endReplaceGroup();
                            DonacionesScreenKt.m190CampowNKB57c(palette, strDonacionesScreen$lambda$15, "2.000", 0.0f, i36, (Function1) value$iv14, $composer16, 221568, 8);
                            $composer16.startReplaceGroup(-329168881);
                            ComposerKt.sourceInformation($composer16, "260@14677L7,260@14622L122");
                            if (!kotlin.text.StringsKt.isBlank(DonacionesScreenKt.DonacionesScreen$lambda$19(mutableState9))) {
                                String strDonacionesScreen$lambda$112 = DonacionesScreenKt.DonacionesScreen$lambda$19(mutableState9);
                                long jM319getHot0d7_KjU6 = palette.m319getHot0d7_KjU();
                                CompositionLocal this_$iv2110 = DinoAppKt.getLocalBody();
                                ComposerKt.sourceInformationMarkerStart($composer16, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                                Object objConsume2110 = $composer16.consume(this_$iv2110);
                                ComposerKt.sourceInformationMarkerEnd($composer16);
                                TextKt.Text--4IGK_g(strDonacionesScreen$lambda$112, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(8), 0.0f, 0.0f, 13, (Object) null), jM319getHot0d7_KjU6, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume2110, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer16, 3120, 0, 130992);
                            }
                            $composer16.endReplaceGroup();
                            Modifier modifier$iv116 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(14), 0.0f, 0.0f, 13, (Object) null);
                            Arrangement.Horizontal horizontalArrangement$iv6 = Arrangement.INSTANCE.getEnd();
                            ComposerKt.sourceInformationMarkerStart($composer16, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                            Alignment.Vertical verticalAlignment$iv11 = Alignment.Companion.getTop();
                            MeasurePolicy measurePolicy$iv117 = RowKt.rowMeasurePolicy(horizontalArrangement$iv6, verticalAlignment$iv11, $composer16, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                            int $changed$iv$iv116 = (54 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer16, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            compositeKeyHash$iv$iv16 = ComposablesKt.getCurrentCompositeKeyHash($composer16, 0);
                            CompositionLocalMap localMap$iv$iv117 = $composer16.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv117 = ComposedModifierKt.materializeModifier($composer16, modifier$iv116);
                            factory$iv$iv$iv25 = ComposeUiNode.Companion.getConstructor();
                            int $changed$iv$iv$iv116 = (($changed$iv$iv116 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer16, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!($composer16.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer16.startReusableNode();
                            if ($composer16.getInserting()) {
                                $composer16.createNode(factory$iv$iv$iv25);
                            } else {
                                $composer16.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv14 = Updater.constructor-impl($composer16);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, measurePolicy$iv117, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, localMap$iv$iv117, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 block$iv$iv$iv116 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv14.getInserting()) {
                            }
                            $this$Layout_u24lambda_u240$iv$iv14.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv16));
                            $this$Layout_u24lambda_u240$iv$iv14.apply(Integer.valueOf(compositeKeyHash$iv$iv16), block$iv$iv$iv116);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, materialized$iv$iv117, ComposeUiNode.Companion.getSetModifier());
                            int i37 = ($changed$iv$iv$iv116 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer16, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                            RowScope rowScope8 = RowScopeInstance.INSTANCE;
                            int i38 = ((54 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer16, 2058516237, "C262@14964L27,262@14874L133,263@15028L1696:DonacionesScreen.kt#c0lho");
                            String amountCancel3 = donacionesTexts.getAmountCancel();
                            long jM318getCream0d7_KjU110 = palette.m318getCream0d7_KjU();
                            Modifier modifier3 = Modifier.Companion;
                            boolean z3 = !DonacionesScreenKt.DonacionesScreen$lambda$16(mutableState10);
                            $composer16.startReplaceGroup(620594135);
                            ComposerKt.sourceInformation($composer16, "CC(remember):DonacionesScreen.kt#9igjgp");
                            value$iv15 = $composer16.rememberedValue();
                            if (value$iv15 == Composer.Companion.getEmpty()) {
                                mutableState7 = mutableState9;
                                value$iv15 = (Function0) new Function0<Unit>() { // from class: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$5$1$2$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m195invoke();
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m195invoke() {
                                        DonacionesScreenKt.DonacionesScreen$lambda$11(mutableState11, false);
                                        DonacionesScreenKt.DonacionesScreen$lambda$20(mutableState7, "");
                                    }
                                };
                                $composer16.updateRememberedValue(value$iv15);
                            } else {
                                mutableState7 = mutableState9;
                            }
                            $composer16.endReplaceGroup();
                            TextKt.Text--4IGK_g(amountCancel3, PaddingKt.padding-3ABfNKs(ClickableKt.clickable-XHw0xAI$default(modifier3, z3, (String) null, (Role) null, (Function0) value$iv15, 6, (Object) null), Dp.constructor-impl(10)), jM318getCream0d7_KjU110, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer16, 0, 0, 131064);
                            final MutableState<String> mutableState15 = mutableState7;
                            final Context context6 = context2;
                            TextKt.Text--4IGK_g(donacionesTexts.getAmountGo(), PaddingKt.padding-VpY3zN4(ClickableKt.clickable-XHw0xAI$default(BackgroundKt.background$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(99))), Brush.Companion.horizontalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4294942641L)), Color.box-impl(ColorKt.Color(4294929288L)), Color.box-impl(ColorKt.Color(4294352973L))}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), !DonacionesScreenKt.DonacionesScreen$lambda$16(mutableState10), (String) null, (Role) null, new Function0<Unit>() { // from class: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$5$1$2$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                public /* bridge */ /* synthetic */ Object invoke() throws IOException {
                                    m196invoke();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m196invoke() throws IOException {
                                    int valor = DonateClient.INSTANCE.pesos(DonacionesScreenKt.DonacionesScreen$lambda$13(mutableState8));
                                    if (valor < 2000) {
                                        DonacionesScreenKt.DonacionesScreen$lambda$20(mutableState15, donacionesTexts.getAmountMin());
                                        return;
                                    }
                                    DonacionesScreenKt.DonacionesScreen$lambda$17(mutableState10, true);
                                    DonacionesScreenKt.DonacionesScreen$lambda$20(mutableState15, "");
                                    BuildersKt.launch$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(donacionesTexts, context6, valor, mutableState10, mutableState15, mutableState11, mutableState12, mutableState13, null), 3, (Object) null);
                                }

                                /* JADX INFO: renamed from: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$5$1$2$2$1, reason: invalid class name */
                                /* JADX INFO: compiled from: DonacionesScreen.kt */
                                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                                @DebugMetadata(c = "com.dino.prueba.DonacionesScreenKt$DonacionesScreen$5$1$2$2$1", f = "DonacionesScreen.kt", i = {}, l = {280}, m = "invokeSuspend", n = {}, s = {})
                                static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                    final /* synthetic */ MutableState<Boolean> $ask$delegate;
                                    final /* synthetic */ MutableState<Boolean> $busy$delegate;
                                    final /* synthetic */ MutableState<Boolean> $comentado$delegate;
                                    final /* synthetic */ Context $context;
                                    final /* synthetic */ MutableState<String> $error$delegate;
                                    final /* synthetic */ MutableState<String> $estado$delegate;
                                    final /* synthetic */ DonacionesTexts $t;
                                    final /* synthetic */ int $valor;
                                    int label;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    AnonymousClass1(DonacionesTexts donacionesTexts, Context context, int i, MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, MutableState<String> mutableState4, MutableState<Boolean> mutableState5, Continuation<? super AnonymousClass1> continuation) {
                                        super(2, continuation);
                                        this.$t = donacionesTexts;
                                        this.$context = context;
                                        this.$valor = i;
                                        this.$busy$delegate = mutableState;
                                        this.$error$delegate = mutableState2;
                                        this.$ask$delegate = mutableState3;
                                        this.$estado$delegate = mutableState4;
                                        this.$comentado$delegate = mutableState5;
                                    }

                                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                        return new AnonymousClass1(this.$t, this.$context, this.$valor, this.$busy$delegate, this.$error$delegate, this.$ask$delegate, this.$estado$delegate, this.$comentado$delegate, continuation);
                                    }

                                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                                    }

                                    public final Object invokeSuspend(Object $result) {
                                        AnonymousClass1 anonymousClass1;
                                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        switch (this.label) {
                                            case 0:
                                                ResultKt.throwOnFailure($result);
                                                anonymousClass1 = this;
                                                anonymousClass1.label = 1;
                                                Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new DonacionesScreenKt$DonacionesScreen$5$1$2$2$1$data$1(anonymousClass1.$context, anonymousClass1.$valor, null), (Continuation) anonymousClass1);
                                                if (objWithContext == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                                $result = objWithContext;
                                                break;
                                            case 1:
                                                ResultKt.throwOnFailure($result);
                                                anonymousClass1 = this;
                                                break;
                                            default:
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                        DonateClient.Estado data = (DonateClient.Estado) $result;
                                        DonacionesScreenKt.DonacionesScreen$lambda$17(anonymousClass1.$busy$delegate, false);
                                        if (!data.getOk() || kotlin.text.StringsKt.isBlank(data.getUrl())) {
                                            DonacionesScreenKt.DonacionesScreen$lambda$20(anonymousClass1.$error$delegate, Intrinsics.areEqual(data.getError(), "minimo") ? anonymousClass1.$t.getAmountMin() : anonymousClass1.$t.getErrGeneral());
                                        } else {
                                            DonacionesScreenKt.DonacionesScreen$lambda$11(anonymousClass1.$ask$delegate, false);
                                            anonymousClass1.$estado$delegate.setValue("pendiente");
                                            DonacionesScreenKt.DonacionesScreen$lambda$8(anonymousClass1.$comentado$delegate, false);
                                            StoreClient.INSTANCE.abrir(anonymousClass1.$context, data.getUrl());
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }
                            }, 6, (Object) null), Dp.constructor-impl(14), Dp.constructor-impl(10)), ColorKt.Color(4281009936L), 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer16, 196992, 0, 131032);
                            ComposerKt.sourceInformationMarkerEnd($composer16);
                            ComposerKt.sourceInformationMarkerEnd($composer16);
                            $composer16.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer16);
                            ComposerKt.sourceInformationMarkerEnd($composer16);
                            ComposerKt.sourceInformationMarkerEnd($composer16);
                            ComposerKt.sourceInformationMarkerEnd($composer16);
                            ComposerKt.sourceInformationMarkerEnd($composer16);
                            $composer16.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer16);
                            ComposerKt.sourceInformationMarkerEnd($composer16);
                            ComposerKt.sourceInformationMarkerEnd($composer16);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, $composer5, 54), $composer5, 390, 2);
                } else {
                    $composer5 = $composer7;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv13.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv13));
            $this$Layout_u24lambda_u240$iv$iv13.apply(Integer.valueOf(compositeKeyHash$iv$iv13), block$iv$iv$iv);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv13, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i33 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer7, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            int i34 = ((0 >> 6) & 112) | 6;
            ColumnScope $this$DonacionesScreen_u24lambda_u2444 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer7, 699650509, "C100@4272L619,109@4900L22,110@4973L21,110@4931L8869:DonacionesScreen.kt#c0lho");
            Modifier modifier$iv21 = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(8), 1, (Object) null);
            Alignment.Vertical verticalAlignment$iv10 = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer7, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv10, $composer7, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv21 = (390 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer7, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer7, 0);
            CompositionLocalMap localMap$iv$iv21 = $composer7.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv22 = ComposedModifierKt.materializeModifier($composer7, modifier$iv21);
            factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv21 = (($changed$iv$iv21 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer7, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer7.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer7.startReusableNode();
            if ($composer7.getInserting()) {
                $composer7.createNode(factory$iv$iv$iv2);
            } else {
                $composer7.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer7);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv21, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv21 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                measurePolicy$iv2 = measurePolicy$iv;
                horizontalArrangement$iv2 = horizontalArrangement$iv;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv22, ComposeUiNode.Companion.getSetModifier());
                int i218 = ($changed$iv$iv$iv21 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer7, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScope rowScope7 = RowScopeInstance.INSTANCE;
                int i219 = ((390 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer7, -1624418279, "C101@4388L314,107@4777L7,107@4715L166:DonacionesScreen.kt#c0lho");
                error$delegate2 = error$delegate;
                Modifier modifier$iv114 = ClickableKt.clickable-XHw0xAI$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(42)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(14))), colors.m323getPanel0d7_KjU(), (Shape) null, 2, (Object) null), false, (String) null, (Role) null, function0, 7, (Object) null);
                Alignment contentAlignment$iv5 = Alignment.Companion.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer7, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv115 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv5, false);
                int $changed$iv$iv114 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer7, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer7, 0);
                CompositionLocalMap localMap$iv$iv115 = $composer7.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv115 = ComposedModifierKt.materializeModifier($composer7, modifier$iv114);
                factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv114 = (($changed$iv$iv114 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer7, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer7.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer7.startReusableNode();
                if ($composer7.getInserting()) {
                    factory$iv$iv$iv4 = factory$iv$iv$iv3;
                    $composer7.createNode(factory$iv$iv$iv4);
                } else {
                    factory$iv$iv$iv4 = factory$iv$iv$iv3;
                    $composer7.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer7);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv115, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv115, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv114 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv114);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv115, ComposeUiNode.Companion.getSetModifier());
                int i35 = ($changed$iv$iv$iv114 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer7, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScope boxScope5 = BoxScopeInstance.INSTANCE;
                int i36 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer7, 2048270768, "C105@4654L7,105@4601L87:DonacionesScreen.kt#c0lho");
                ImageVector arrowBack3 = ArrowBackKt.getArrowBack(Icons.AutoMirrored.Rounded.INSTANCE);
                CompositionLocal this_$iv213 = StringsKt.getLocalText();
                ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume213 = $composer7.consume(this_$iv213);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                IconKt.Icon-ww6aTOc(arrowBack3, ((UiText) objConsume213).getBack(), (Modifier) null, colors.m318getCream0d7_KjU(), $composer7, 0, 4);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                $composer7.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                String title3 = t.getTitle();
                long jM318getCream0d7_KjU15 = colors.m318getCream0d7_KjU();
                CompositionLocal this_$iv214 = DinoAppKt.getLocalDisplay();
                ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume214 = $composer7.consume(this_$iv214);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                TextKt.Text--4IGK_g(title3, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(10), 0.0f, 0.0f, 0.0f, 14, (Object) null), jM318getCream0d7_KjU15, TextUnitKt.getSp(26), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume214, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer7, 199728, 0, 130960);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                $composer7.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                DeviceIdBannerKt.DeviceIdBanner(colors, $composer7, $dirty2 & 14);
                Modifier modifier$iv115 = ScrollKt.verticalScroll$default(ColumnScope.weight$default($this$DonacionesScreen_u24lambda_u2444, Modifier.Companion, 1.0f, false, 2, (Object) null), ScrollKt.rememberScrollState(0, $composer7, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null);
                str = "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo";
                ComposerKt.sourceInformationMarkerStart($composer7, -483455358, str);
                Arrangement.Vertical verticalArrangement$iv12 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv12 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv116 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv12, horizontalAlignment$iv12, $composer7, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv115 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer7, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer7, 0);
                CompositionLocalMap localMap$iv$iv116 = $composer7.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv116 = ComposedModifierKt.materializeModifier($composer7, modifier$iv115);
                factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv115 = (($changed$iv$iv115 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer7, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer7.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer7.startReusableNode();
                if ($composer7.getInserting()) {
                    $composer7.createNode(factory$iv$iv$iv5);
                } else {
                    $composer7.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer7);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv116, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv116, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv115 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv115);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv116, ComposeUiNode.Companion.getSetModifier());
                int i37 = ($changed$iv$iv$iv115 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer7, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScope columnScope11 = ColumnScopeInstance.INSTANCE;
                int i1110 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer7, -1623543397, "C111@5011L2236,247@13760L30:DonacionesScreen.kt#c0lho");
                Modifier modifier$iv116 = PaddingKt.padding-3ABfNKs(BorderKt.border-xT4_qwU(BackgroundKt.background$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(28))), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4279899672L)), Color.box-impl(ColorKt.Color(4279046672L))}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), Dp.constructor-impl((float) 1.5d), ColorKt.Color(1207930787), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(28))), Dp.constructor-impl(14));
                Alignment.Vertical verticalAlignment$iv11 = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer7, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv117 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv11, $composer7, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv116 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer7, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer7, 0);
                CompositionLocalMap localMap$iv$iv117 = $composer7.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv117 = ComposedModifierKt.materializeModifier($composer7, modifier$iv116);
                factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv116 = (($changed$iv$iv116 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer7, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer7.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer7.startReusableNode();
                if ($composer7.getInserting()) {
                    factory$iv$iv$iv7 = factory$iv$iv$iv6;
                    $composer7.createNode(factory$iv$iv$iv7);
                } else {
                    factory$iv$iv$iv7 = factory$iv$iv$iv6;
                    $composer7.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer7);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv117, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv117, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv116 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv116);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv117, ComposeUiNode.Companion.getSetModifier());
                int i1111 = ($changed$iv$iv$iv116 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer7, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                int i1112 = ((384 >> 6) & 112) | 6;
                RowScope $this$DonacionesScreen_u24lambda_u2443_u24lambda_u2442_u24lambda_u2434 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer7, 2049207836, "C123@5521L43,122@5494L265,128@5776L29,129@5822L1411:DonacionesScreen.kt#c0lho");
                Painter painterPainterResource3 = PainterResources_androidKt.painterResource(R.drawable.dino_donaciones, $composer7, 0);
                String imageAlt3 = t.getImageAlt();
                Modifier materialized$iv$iv118 = RowScope.weight$default($this$DonacionesScreen_u24lambda_u2443_u24lambda_u2442_u24lambda_u2434, Modifier.Companion, 0.92f, false, 2, (Object) null);
                ImageKt.Image(painterPainterResource3, imageAlt3, SizeKt.height-3ABfNKs(materialized$iv$iv118, Dp.constructor-impl(148)), (Alignment) null, ContentScale.Companion.getFit(), 0.0f, (ColorFilter) null, $composer7, 24584, 104);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer7, 6);
                Modifier modifier$iv117 = RowScope.weight$default($this$DonacionesScreen_u24lambda_u2443_u24lambda_u2442_u24lambda_u2434, Modifier.Companion, 1.08f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer7, -483455358, str);
                Arrangement.Vertical verticalArrangement$iv13 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv13 = Alignment.Companion.getStart();
                int $i$f$Column7 = ((0 >> 3) & 14) | ((0 >> 3) & 112);
                MeasurePolicy measurePolicy$iv118 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv13, horizontalAlignment$iv13, $composer7, $i$f$Column7);
                int $changed$iv$iv117 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer7, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv5 = ComposablesKt.getCurrentCompositeKeyHash($composer7, 0);
                CompositionLocalMap localMap$iv$iv118 = $composer7.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv119 = ComposedModifierKt.materializeModifier($composer7, modifier$iv117);
                factory$iv$iv$iv8 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv117 = (($changed$iv$iv117 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer7, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer7.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer7.startReusableNode();
                if ($composer7.getInserting()) {
                    factory$iv$iv$iv9 = factory$iv$iv$iv8;
                    $composer7.createNode(factory$iv$iv$iv9);
                } else {
                    factory$iv$iv$iv9 = factory$iv$iv$iv8;
                    $composer7.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer7);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv118, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv118, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv117 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), block$iv$iv$iv117);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv119, ComposeUiNode.Companion.getSetModifier());
                int i1113 = ($changed$iv$iv$iv117 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer7, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScope columnScope12 = ColumnScopeInstance.INSTANCE;
                int i1114 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer7, 1293662732, "C130@5941L7,130@5875L126,131@6087L7,131@6022L166,132@6267L7,132@6209L125,138@6674L26,133@6355L860:DonacionesScreen.kt#c0lho");
                String eyebrow3 = t.getEyebrow();
                long jColor13 = ColorKt.Color(4294942641L);
                CompositionLocal this_$iv215 = DinoAppKt.getLocalBody();
                ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume215 = $composer7.consume(this_$iv215);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                TextKt.Text--4IGK_g(eyebrow3, (Modifier) null, jColor13, TextUnitKt.getSp(11), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume215, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer7, 200064, 0, 130962);
                String headline3 = t.getHeadline();
                long jM318getCream0d7_KjU16 = colors.m318getCream0d7_KjU();
                CompositionLocal this_$iv216 = DinoAppKt.getLocalDisplay();
                ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume216 = $composer7.consume(this_$iv216);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                TextKt.Text--4IGK_g(headline3, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(6), 0.0f, 0.0f, 13, (Object) null), jM318getCream0d7_KjU16, TextUnitKt.getSp(20), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume216, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer7, 199728, 0, 130960);
                String lead3 = t.getLead();
                long jM321getMuted0d7_KjU11 = colors.m321getMuted0d7_KjU();
                CompositionLocal this_$iv217 = DinoAppKt.getLocalBody();
                ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume217 = $composer7.consume(this_$iv217);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                TextKt.Text--4IGK_g(lead3, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(8), 0.0f, 0.0f, 13, (Object) null), jM321getMuted0d7_KjU11, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume217, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer7, 3120, 0, 130992);
                Modifier modifierBackground$default3 = BackgroundKt.background$default(ClipKt.clip(PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(12), 0.0f, 0.0f, 13, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(99))), Brush.Companion.horizontalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4294942641L)), Color.box-impl(ColorKt.Color(4294929288L)), Color.box-impl(ColorKt.Color(4294352973L))}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null);
                $composer7.startReplaceGroup(-789528683);
                ComposerKt.sourceInformation($composer7, "CC(remember):DonacionesScreen.kt#9igjgp");
                value$iv10 = $composer7.rememberedValue();
                if (value$iv10 == Composer.Companion.getEmpty()) {
                    ask$delegate = ask$delegate4;
                    error$delegate3 = error$delegate2;
                    value$iv10 = (Function0) new Function0<Unit>() { // from class: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$3$2$1$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m192invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m192invoke() {
                            DonacionesScreenKt.DonacionesScreen$lambda$11(ask$delegate, true);
                            DonacionesScreenKt.DonacionesScreen$lambda$20(error$delegate3, "");
                        }
                    };
                    $composer7.updateRememberedValue(value$iv10);
                } else {
                    ask$delegate = ask$delegate4;
                    error$delegate3 = error$delegate2;
                }
                $composer7.endReplaceGroup();
                ask$delegate2 = ask$delegate;
                Modifier modifier$iv118 = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-XHw0xAI$default(modifierBackground$default3, false, (String) null, (Role) null, (Function0) value$iv10, 7, (Object) null), Dp.constructor-impl(14), Dp.constructor-impl(10));
                Alignment.Vertical verticalAlignment$iv12 = Alignment.Companion.getCenterVertically();
                error$delegate4 = error$delegate3;
                ComposerKt.sourceInformationMarkerStart($composer7, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv119 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv12, $composer7, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv118 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer7, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv6 = ComposablesKt.getCurrentCompositeKeyHash($composer7, 0);
                CompositionLocalMap localMap$iv$iv119 = $composer7.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv23 = ComposedModifierKt.materializeModifier($composer7, modifier$iv118);
                factory$iv$iv$iv10 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv118 = (($changed$iv$iv118 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer7, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer7.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer7.startReusableNode();
                if ($composer7.getInserting()) {
                    factory$iv$iv$iv11 = factory$iv$iv$iv10;
                    $composer7.createNode(factory$iv$iv$iv11);
                } else {
                    factory$iv$iv$iv11 = factory$iv$iv$iv10;
                    $composer7.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv6 = Updater.constructor-impl($composer7);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv119, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv119, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv118 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv6.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), block$iv$iv$iv118);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv23, ComposeUiNode.Companion.getSetModifier());
                int i1115 = ($changed$iv$iv$iv118 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer7, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScope rowScope8 = RowScopeInstance.INSTANCE;
                int i1116 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer7, -1989500351, "C142@6897L93,143@7015L28,144@7133L7,144@7068L125:DonacionesScreen.kt#c0lho");
                IconKt.Icon-ww6aTOc(FavoriteKt.getFavorite(Icons.Rounded.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), ColorKt.Color(4281009936L), $composer7, 3504, 0);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer7, 6);
                String donate3 = t.getDonate();
                long jColor14 = ColorKt.Color(4281009936L);
                CompositionLocal this_$iv218 = DinoAppKt.getLocalBody();
                ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume218 = $composer7.consume(this_$iv218);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                TextKt.Text--4IGK_g(donate3, (Modifier) null, jColor14, TextUnitKt.getSp(14), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume218, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer7, 200064, 0, 130962);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                $composer7.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                $composer7.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                $composer7.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                $composer7.startReplaceGroup(-329403655);
                ComposerKt.sourceInformation($composer7, "149@7349L7,149@7288L129");
                if (Intrinsics.areEqual(DonacionesScreen$lambda$4(estado$delegate), "pendiente")) {
                    String payWait3 = t.getPayWait();
                    long jM321getMuted0d7_KjU12 = colors.m321getMuted0d7_KjU();
                    CompositionLocal this_$iv219 = DinoAppKt.getLocalBody();
                    ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume219 = $composer7.consume(this_$iv219);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    TextKt.Text--4IGK_g(payWait3, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(12), 0.0f, 0.0f, 13, (Object) null), jM321getMuted0d7_KjU12, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume219, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer7, 3120, 0, 130992);
                }
                $composer7.endReplaceGroup();
                $composer7.startReplaceGroup(-329398249);
                ComposerKt.sourceInformation($composer7, "150@7516L7,150@7457L127");
                if (Intrinsics.areEqual(DonacionesScreen$lambda$4(estado$delegate), "rechazado")) {
                    String payFail3 = t.getPayFail();
                    long jM319getHot0d7_KjU5 = colors.m319getHot0d7_KjU();
                    CompositionLocal this_$iv31 = DinoAppKt.getLocalBody();
                    ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume31 = $composer7.consume(this_$iv31);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    TextKt.Text--4IGK_g(payFail3, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(12), 0.0f, 0.0f, 13, (Object) null), jM319getHot0d7_KjU5, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume31, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer7, 3120, 0, 130992);
                }
                $composer7.endReplaceGroup();
                $composer7.startReplaceGroup(-329392887);
                ComposerKt.sourceInformation($composer7, "151@7701L7,151@7637L132");
                if (Intrinsics.areEqual(DonacionesScreen$lambda$4(estado$delegate), "aprobado")) {
                    String payOk3 = t.getPayOk();
                    long jColor15 = ColorKt.Color(4294955225L);
                    CompositionLocal this_$iv1110 = DinoAppKt.getLocalBody();
                    ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume1110 = $composer7.consume(this_$iv1110);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    TextKt.Text--4IGK_g(payOk3, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(12), 0.0f, 0.0f, 13, (Object) null), jColor15, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume1110, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer7, 3504, 0, 130992);
                }
                $composer7.endReplaceGroup();
                $composer7.startReplaceGroup(-329386992);
                ComposerKt.sourceInformation($composer7, "152@7861L7,152@7797L132");
                if (DonacionesScreen$lambda$7(comentado$delegate)) {
                    String saved3 = t.getSaved();
                    long jColor16 = ColorKt.Color(4294955225L);
                    CompositionLocal this_$iv1111 = DinoAppKt.getLocalBody();
                    ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume1111 = $composer7.consume(this_$iv1111);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    TextKt.Text--4IGK_g(saved3, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(12), 0.0f, 0.0f, 13, (Object) null), jColor16, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume1111, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer7, 3504, 0, 130992);
                }
                $composer7.endReplaceGroup();
                $composer7.startReplaceGroup(-329378596);
                ComposerKt.sourceInformation($composer7, "155@7980L3340");
                if (puedeComentar) {
                    Modifier modifier$iv119 = PaddingKt.padding-3ABfNKs(BackgroundKt.background-bw27NRU$default(ClipKt.clip(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(12), 0.0f, 0.0f, 13, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(22))), colors.m323getPanel0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(14));
                    ComposerKt.sourceInformationMarkerStart($composer7, -483455358, str);
                    Arrangement.Vertical verticalArrangement$iv14 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv14 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv21 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv14, horizontalAlignment$iv14, $composer7, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv119 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer7, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv12 = ComposablesKt.getCurrentCompositeKeyHash($composer7, 0);
                    CompositionLocalMap localMap$iv$iv22 = $composer7.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv24 = ComposedModifierKt.materializeModifier($composer7, modifier$iv119);
                    factory$iv$iv$iv22 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv119 = (($changed$iv$iv119 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer7, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer7.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer7.startReusableNode();
                    if ($composer7.getInserting()) {
                        $composer7.createNode(factory$iv$iv$iv22);
                    } else {
                        $composer7.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv12 = Updater.constructor-impl($composer7);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, measurePolicy$iv21, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, localMap$iv$iv22, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv119 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv12.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv12.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv12));
                    $this$Layout_u24lambda_u240$iv$iv12.apply(Integer.valueOf(compositeKeyHash$iv$iv12), block$iv$iv$iv119);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, materialized$iv$iv24, ComposeUiNode.Companion.getSetModifier());
                    int i1117 = ($changed$iv$iv$iv119 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer7, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScope columnScope13 = ColumnScopeInstance.INSTANCE;
                    int i1118 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer7, 2052021892, "C163@8354L7,163@8291L123,164@8496L7,164@8435L144,165@8658L7,165@8600L84,166@8737L24,166@8705L56,167@8782L29,168@8889L7,168@8832L83,169@8975L26,169@8936L65,173@9182L7,170@9022L2280:DonacionesScreen.kt#c0lho");
                    String noteTitle3 = t.getNoteTitle();
                    long jM318getCream0d7_KjU17 = colors.m318getCream0d7_KjU();
                    CompositionLocal this_$iv1112 = DinoAppKt.getLocalBody();
                    ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume1112 = $composer7.consume(this_$iv1112);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    TextKt.Text--4IGK_g(noteTitle3, (Modifier) null, jM318getCream0d7_KjU17, TextUnitKt.getSp(16), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume1112, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer7, 199680, 0, 130962);
                    String noteSub3 = t.getNoteSub();
                    long jM321getMuted0d7_KjU13 = colors.m321getMuted0d7_KjU();
                    CompositionLocal this_$iv1113 = DinoAppKt.getLocalBody();
                    ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume1113 = $composer7.consume(this_$iv1113);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    TextKt.Text--4IGK_g(noteSub3, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(4), 0.0f, Dp.constructor-impl(10), 5, (Object) null), jM321getMuted0d7_KjU13, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume1113, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer7, 3120, 0, 130992);
                    String name3 = t.getName();
                    long jM318getCream0d7_KjU18 = colors.m318getCream0d7_KjU();
                    CompositionLocal this_$iv1114 = DinoAppKt.getLocalBody();
                    ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume1114 = $composer7.consume(this_$iv1114);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    TextKt.Text--4IGK_g(name3, (Modifier) null, jM318getCream0d7_KjU18, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume1114, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer7, 3072, 0, 130994);
                    String strDonacionesScreen$lambda$24 = DonacionesScreen$lambda$22(nombre$delegate2);
                    String namePh3 = t.getNamePh();
                    $composer7.startReplaceGroup(620394868);
                    ComposerKt.sourceInformation($composer7, "CC(remember):DonacionesScreen.kt#9igjgp");
                    value$iv12 = $composer7.rememberedValue();
                    if (value$iv12 == Composer.Companion.getEmpty()) {
                        nombre$delegate = nombre$delegate2;
                        value$iv12 = (Function1) new Function1<String, Unit>() { // from class: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$3$2$2$1$1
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
                                nombre$delegate.setValue(kotlin.text.StringsKt.take(it, 40));
                            }
                        };
                        $composer7.updateRememberedValue(value$iv12);
                    } else {
                        nombre$delegate = nombre$delegate2;
                    }
                    $composer7.endReplaceGroup();
                    int $i$f$Column8 = ($dirty2 & 14) | 196608;
                    str5 = "C88@4444L9:Column.kt#2w3rfo";
                    str4 = "CC(remember):DonacionesScreen.kt#9igjgp";
                    final MutableState<String> nombre$delegate5 = nombre$delegate;
                    $composer2 = $composer7;
                    str2 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
                    str3 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                    m190CampowNKB57c(colors, strDonacionesScreen$lambda$24, namePh3, 0.0f, 0, (Function1) value$iv12, $composer7, $i$f$Column8, 24);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer7, 6);
                    String msg3 = t.getMsg();
                    long jM318getCream0d7_KjU19 = colors.m318getCream0d7_KjU();
                    CompositionLocal this_$iv1115 = DinoAppKt.getLocalBody();
                    ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume1115 = $composer7.consume(this_$iv1115);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    TextKt.Text--4IGK_g(msg3, (Modifier) null, jM318getCream0d7_KjU19, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume1115, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer7, 3072, 0, 130994);
                    String strDonacionesScreen$lambda$27 = DonacionesScreen$lambda$25(mensaje$delegate2);
                    String msgPh3 = t.getMsgPh();
                    float f3 = Dp.constructor-impl(96);
                    $composer7.startReplaceGroup(620402486);
                    ComposerKt.sourceInformation($composer7, str4);
                    it$iv2 = $composer7.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        mensaje$delegate = mensaje$delegate2;
                        value$iv13 = (Function1) new Function1<String, Unit>() { // from class: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$3$2$2$2$1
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
                                mensaje$delegate.setValue(kotlin.text.StringsKt.take(it, 280));
                            }
                        };
                        $composer7.updateRememberedValue(value$iv13);
                    } else {
                        mensaje$delegate = mensaje$delegate2;
                        value$iv13 = it$iv2;
                    }
                    $composer7.endReplaceGroup();
                    final MutableState<String> mensaje$delegate5 = mensaje$delegate;
                    m190CampowNKB57c(colors, strDonacionesScreen$lambda$27, msgPh3, f3, 0, (Function1) value$iv13, $composer7, ($dirty2 & 14) | 199680, 16);
                    if (DonacionesScreen$lambda$16(busy$delegate2)) {
                        save = t.getSaving();
                    } else {
                        save = t.getSave();
                    }
                    String str14 = save;
                    long jColor17 = ColorKt.Color(4281009936L);
                    CompositionLocal this_$iv1116 = DinoAppKt.getLocalBody();
                    ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume1116 = $composer7.consume(this_$iv1116);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    i = 0;
                    TextKt.Text--4IGK_g(str14, PaddingKt.padding-VpY3zN4(ClickableKt.clickable-XHw0xAI$default(BackgroundKt.background$default(ClipKt.clip(PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(12), 0.0f, 0.0f, 13, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(99))), Brush.Companion.horizontalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4294942641L)), Color.box-impl(ColorKt.Color(4294929288L)), Color.box-impl(ColorKt.Color(4294352973L))}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), !DonacionesScreen$lambda$16(busy$delegate2), (String) null, (Role) null, new Function0<Unit>() { // from class: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$3$2$2$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m193invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m193invoke() {
                            if (kotlin.text.StringsKt.trim(DonacionesScreenKt.DonacionesScreen$lambda$22(nombre$delegate5)).toString().length() < 2) {
                                DonacionesScreenKt.DonacionesScreen$lambda$20(error$delegate4, t.getErrName());
                            } else {
                                if (kotlin.text.StringsKt.trim(DonacionesScreenKt.DonacionesScreen$lambda$25(mensaje$delegate5)).toString().length() < 3) {
                                    DonacionesScreenKt.DonacionesScreen$lambda$20(error$delegate4, t.getErrMsg());
                                    return;
                                }
                                DonacionesScreenKt.DonacionesScreen$lambda$17(busy$delegate2, true);
                                DonacionesScreenKt.DonacionesScreen$lambda$20(error$delegate4, "");
                                BuildersKt.launch$default(scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(t, context, nombre$delegate5, mensaje$delegate5, busy$delegate2, voices$delegate, estado$delegate, comentado$delegate, error$delegate4, null), 3, (Object) null);
                            }
                        }

                        /* JADX INFO: renamed from: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$3$2$2$3$1, reason: invalid class name */
                        /* JADX INFO: compiled from: DonacionesScreen.kt */
                        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                        @DebugMetadata(c = "com.dino.prueba.DonacionesScreenKt$DonacionesScreen$3$2$2$3$1", f = "DonacionesScreen.kt", i = {}, l = {192}, m = "invokeSuspend", n = {}, s = {})
                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                            final /* synthetic */ MutableState<Boolean> $busy$delegate;
                            final /* synthetic */ MutableState<Boolean> $comentado$delegate;
                            final /* synthetic */ Context $context;
                            final /* synthetic */ MutableState<String> $error$delegate;
                            final /* synthetic */ MutableState<String> $estado$delegate;
                            final /* synthetic */ MutableState<String> $mensaje$delegate;
                            final /* synthetic */ MutableState<String> $nombre$delegate;
                            final /* synthetic */ DonacionesTexts $t;
                            final /* synthetic */ MutableState<List<DonateClient.Voice>> $voices$delegate;
                            int label;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            AnonymousClass1(DonacionesTexts donacionesTexts, Context context, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, MutableState<List<DonateClient.Voice>> mutableState4, MutableState<String> mutableState5, MutableState<Boolean> mutableState6, MutableState<String> mutableState7, Continuation<? super AnonymousClass1> continuation) {
                                super(2, continuation);
                                this.$t = donacionesTexts;
                                this.$context = context;
                                this.$nombre$delegate = mutableState;
                                this.$mensaje$delegate = mutableState2;
                                this.$busy$delegate = mutableState3;
                                this.$voices$delegate = mutableState4;
                                this.$estado$delegate = mutableState5;
                                this.$comentado$delegate = mutableState6;
                                this.$error$delegate = mutableState7;
                            }

                            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                return new AnonymousClass1(this.$t, this.$context, this.$nombre$delegate, this.$mensaje$delegate, this.$busy$delegate, this.$voices$delegate, this.$estado$delegate, this.$comentado$delegate, this.$error$delegate, continuation);
                            }

                            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                            }

                            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                            /* JADX WARN: Code duplicated, block: B:37:0x00c2  */
                            public final Object invokeSuspend(Object $result) {
                                AnonymousClass1 anonymousClass1;
                                String errGeneral;
                                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0:
                                        ResultKt.throwOnFailure($result);
                                        anonymousClass1 = this;
                                        anonymousClass1.label = 1;
                                        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new DonacionesScreenKt$DonacionesScreen$3$2$2$3$1$data$1(anonymousClass1.$context, anonymousClass1.$nombre$delegate, anonymousClass1.$mensaje$delegate, null), (Continuation) anonymousClass1);
                                        if (objWithContext == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        $result = objWithContext;
                                        break;
                                    case 1:
                                        ResultKt.throwOnFailure($result);
                                        anonymousClass1 = this;
                                        break;
                                    default:
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                DonateClient.Estado data = (DonateClient.Estado) $result;
                                DonacionesScreenKt.DonacionesScreen$lambda$17(anonymousClass1.$busy$delegate, false);
                                if (data.getOk()) {
                                    DonacionesScreenKt.DonacionesScreen$apply(anonymousClass1.$voices$delegate, anonymousClass1.$estado$delegate, anonymousClass1.$comentado$delegate, data);
                                    DonacionesScreenKt.DonacionesScreen$lambda$8(anonymousClass1.$comentado$delegate, true);
                                    anonymousClass1.$estado$delegate.setValue("comentado");
                                } else {
                                    MutableState<String> mutableState = anonymousClass1.$error$delegate;
                                    switch (data.getError()) {
                                        case "comentario":
                                            errGeneral = anonymousClass1.$t.getErrMsg();
                                            break;
                                        case "limite":
                                            errGeneral = anonymousClass1.$t.getErrLimit();
                                            break;
                                        case "nombre":
                                            errGeneral = anonymousClass1.$t.getErrName();
                                            break;
                                        case "repetido":
                                            errGeneral = anonymousClass1.$t.getErrRepeat();
                                            break;
                                        case "pago":
                                            errGeneral = anonymousClass1.$t.getErrPay();
                                            break;
                                        default:
                                            errGeneral = anonymousClass1.$t.getErrGeneral();
                                            break;
                                    }
                                    DonacionesScreenKt.DonacionesScreen$lambda$20(mutableState, errGeneral);
                                }
                                return Unit.INSTANCE;
                            }
                        }
                    }, 6, (Object) null), Dp.constructor-impl(16), Dp.constructor-impl(10)), jColor17, 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume1116, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer7, 196992, 0, 130968);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    ComposerKt.sourceInformationMarkerEnd($composer7);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                } else {
                    $composer2 = $composer7;
                    str2 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
                    str3 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                    str4 = "CC(remember):DonacionesScreen.kt#9igjgp";
                    str5 = "C88@4444L9:Column.kt#2w3rfo";
                    i = 0;
                }
                $composer2.endReplaceGroup();
                $composer3 = $composer2;
                $composer3.startReplaceGroup(-329272840);
                ComposerKt.sourceInformation($composer3, "215@11453L7,215@11398L123");
                if (!kotlin.text.StringsKt.isBlank(DonacionesScreen$lambda$19(error$delegate4))) {
                    String strDonacionesScreen$lambda$111 = DonacionesScreen$lambda$19(error$delegate4);
                    long jM319getHot0d7_KjU6 = colors.m319getHot0d7_KjU();
                    CompositionLocal this_$iv1117 = DinoAppKt.getLocalBody();
                    ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume1117 = $composer3.consume(this_$iv1117);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    TextKt.Text--4IGK_g(strDonacionesScreen$lambda$111, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(10), 0.0f, 0.0f, 13, (Object) null), jM319getHot0d7_KjU6, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume1117, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 3120, 0, 130992);
                }
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-329264397);
                ComposerKt.sourceInformation($composer3, "219@11657L7,219@11592L167,220@11839L7,220@11776L146,221@11969L21,221@11939L1794");
                if (!DonacionesScreen$lambda$1(voices$delegate).isEmpty()) {
                    String voices3 = t.getVoices();
                    long jColor18 = ColorKt.Color(4294942641L);
                    CompositionLocal this_$iv1118 = DinoAppKt.getLocalBody();
                    ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume1118 = $composer3.consume(this_$iv1118);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    TextKt.Text--4IGK_g(voices3, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(18), 0.0f, 0.0f, 13, (Object) null), jColor18, TextUnitKt.getSp(12), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume1118, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 200112, 0, 130960);
                    String voicesSub3 = t.getVoicesSub();
                    long jM321getMuted0d7_KjU14 = colors.m321getMuted0d7_KjU();
                    CompositionLocal this_$iv1119 = DinoAppKt.getLocalBody();
                    ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume1119 = $composer3.consume(this_$iv1119);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    TextKt.Text--4IGK_g(voicesSub3, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(4), 0.0f, Dp.constructor-impl(10), 5, (Object) null), jM321getMuted0d7_KjU14, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume1119, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 3120, 0, 130992);
                    Modifier modifier$iv22 = ScrollKt.horizontalScroll$default(Modifier.Companion, ScrollKt.rememberScrollState(i, $composer3, i, 1), false, (FlingBehavior) null, false, 14, (Object) null);
                    Arrangement.Horizontal horizontalArrangement$iv5 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
                    ComposerKt.sourceInformationMarkerStart($composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    Alignment.Vertical verticalAlignment$iv13 = Alignment.Companion.getTop();
                    MeasurePolicy measurePolicy$iv1110 = RowKt.rowMeasurePolicy(horizontalArrangement$iv5, verticalAlignment$iv13, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                    int $changed$iv$iv22 = (48 << 3) & 112;
                    $i$f$Layout = 0;
                    str7 = str2;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, str7);
                    compositeKeyHash$iv$iv7 = ComposablesKt.getCurrentCompositeKeyHash($composer3, i);
                    localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv1110 = ComposedModifierKt.materializeModifier($composer3, modifier$iv22);
                    factory$iv$iv$iv12 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv22 = (($changed$iv$iv22 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -692256719, str3);
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        factory$iv$iv$iv13 = factory$iv$iv$iv12;
                        $composer3.createNode(factory$iv$iv$iv13);
                    } else {
                        factory$iv$iv$iv13 = factory$iv$iv$iv12;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv7 = Updater.constructor-impl($composer3);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv1110, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv22 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv7.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv7.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv7));
                    $this$Layout_u24lambda_u240$iv$iv7.apply(Integer.valueOf(compositeKeyHash$iv$iv7), block$iv$iv$iv22);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv1110, ComposeUiNode.Companion.getSetModifier());
                    $changed$iv = ($changed$iv$iv$iv22 >> 6) & 14;
                    $composer$iv = $composer3;
                    i2 = 0;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScope rowScope9 = RowScopeInstance.INSTANCE;
                    $changed2 = ((48 >> 6) & 112) | 6;
                    $composer6 = $composer$iv;
                    ComposerKt.sourceInformationMarkerStart($composer6, 2055726392, "C:DonacionesScreen.kt#c0lho");
                    $composer6.startReplaceGroup(620503300);
                    ComposerKt.sourceInformation($composer6, "*223@12118L1575");
                    $this$forEach$iv = DonacionesScreen$lambda$1(voices$delegate);
                    $i$f$forEach = 0;
                    while (r23.hasNext()) {
                        DonateClient.Voice voice3 = (DonateClient.Voice) element$iv;
                        Iterable $this$forEach$iv4 = $this$forEach$iv;
                        int $i$f$forEach4 = $i$f$forEach;
                        int $changed$iv4 = $changed$iv;
                        int i1119 = i2;
                        int $changed5 = $changed2;
                        CompositionLocalMap localMap$iv$iv1110 = localMap$iv$iv;
                        Modifier modifier$iv1110 = PaddingKt.padding-3ABfNKs(BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(240)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(22))), colors.m323getPanel0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(1), ColorKt.Color(704614307), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(22))), Dp.constructor-impl(14));
                        String str15 = str;
                        ComposerKt.sourceInformationMarkerStart($composer6, -483455358, str15);
                        Arrangement.Vertical verticalArrangement$iv15 = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv15 = Alignment.Companion.getStart();
                        int $i$f$Column9 = ((0 >> 3) & 14) | ((0 >> 3) & 112);
                        MeasurePolicy measurePolicy$iv1111 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv15, horizontalAlignment$iv15, $composer6, $i$f$Column9);
                        int $changed$iv$iv1110 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer6, -1323940314, str7);
                        compositeKeyHash$iv$iv8 = ComposablesKt.getCurrentCompositeKeyHash($composer6, 0);
                        CompositionLocalMap localMap$iv$iv1111 = $composer6.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv1111 = ComposedModifierKt.materializeModifier($composer6, modifier$iv1110);
                        factory$iv$iv$iv14 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv1110 = (($changed$iv$iv1110 << 6) & 896) | 6;
                        int $i$f$Layout4 = $i$f$Layout;
                        ComposerKt.sourceInformationMarkerStart($composer6, -692256719, str3);
                        if (!($composer6.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer6.startReusableNode();
                        if ($composer6.getInserting()) {
                            factory$iv$iv$iv15 = factory$iv$iv$iv14;
                            $composer6.createNode(factory$iv$iv$iv15);
                        } else {
                            factory$iv$iv$iv15 = factory$iv$iv$iv14;
                            $composer6.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv8 = Updater.constructor-impl($composer6);
                        int compositeKeyHash$iv$iv16 = compositeKeyHash$iv$iv7;
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv1111, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv1111, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv1110 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv8.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv8.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv8));
                        $this$Layout_u24lambda_u240$iv$iv8.apply(Integer.valueOf(compositeKeyHash$iv$iv8), block$iv$iv$iv1110);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv1111, ComposeUiNode.Companion.getSetModifier());
                        int i2110 = ($changed$iv$iv$iv1110 >> 6) & 14;
                        $composer$iv2 = $composer6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -384784025, str5);
                        ColumnScope columnScope14 = ColumnScopeInstance.INSTANCE;
                        int i2111 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -1983886344, "C231@12530L972,242@13599L7,242@13531L136:DonacionesScreen.kt#c0lho");
                        Alignment.Vertical verticalAlignment$iv14 = Alignment.Companion.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        Modifier modifier$iv1111 = Modifier.Companion;
                        MeasurePolicy measurePolicy$iv1112 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv14, $composer$iv2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        int $changed$iv$iv1111 = (384 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -1323940314, str7);
                        compositeKeyHash$iv$iv9 = ComposablesKt.getCurrentCompositeKeyHash($composer$iv2, 0);
                        CompositionLocalMap localMap$iv$iv1112 = $composer$iv2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv1112 = ComposedModifierKt.materializeModifier($composer$iv2, modifier$iv1111);
                        factory$iv$iv$iv16 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv1111 = (($changed$iv$iv1111 << 6) & 896) | 6;
                        String str16 = str4;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -692256719, str3);
                        if (!($composer$iv2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer$iv2.startReusableNode();
                        if ($composer$iv2.getInserting()) {
                            factory$iv$iv$iv17 = factory$iv$iv$iv16;
                            $composer$iv2.createNode(factory$iv$iv$iv17);
                        } else {
                            factory$iv$iv$iv17 = factory$iv$iv$iv16;
                            $composer$iv2.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv9 = Updater.constructor-impl($composer$iv2);
                        Composer $composer16 = $composer3;
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, measurePolicy$iv1112, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, localMap$iv$iv1112, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv1111 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv9.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv9.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv9));
                        $this$Layout_u24lambda_u240$iv$iv9.apply(Integer.valueOf(compositeKeyHash$iv$iv9), block$iv$iv$iv1111);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, materialized$iv$iv1112, ComposeUiNode.Companion.getSetModifier());
                        int i2112 = ($changed$iv$iv$iv1111 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        int i2113 = ((384 >> 6) & 112) | 6;
                        RowScope $this$DonacionesScreen_u24lambda_u2443_u24lambda_u2442_u24lambda_u2441_u24lambda_u2440_u24lambda_u2439_u24lambda_u24310 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -1892557806, "C232@12616L285,235@12934L29,236@12996L350,240@13379L93:DonacionesScreen.kt#c0lho");
                        Modifier modifier$iv1112 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(36)), RoundedCornerShapeKt.getCircleShape()), ColorKt.Color(4294942641L), (Shape) null, 2, (Object) null);
                        Alignment contentAlignment$iv6 = Alignment.Companion.getCenter();
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv1113 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv6, false);
                        int $changed$iv$iv1112 = (48 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -1323940314, str7);
                        compositeKeyHash$iv$iv10 = ComposablesKt.getCurrentCompositeKeyHash($composer$iv2, 0);
                        CompositionLocalMap localMap$iv$iv1113 = $composer$iv2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv1113 = ComposedModifierKt.materializeModifier($composer$iv2, modifier$iv1112);
                        factory$iv$iv$iv18 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv1112 = (($changed$iv$iv1112 << 6) & 896) | 6;
                        Composer $composer$iv5 = $composer$iv;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -692256719, str3);
                        if (!($composer$iv2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer$iv2.startReusableNode();
                        if ($composer$iv2.getInserting()) {
                            factory$iv$iv$iv19 = factory$iv$iv$iv18;
                            $composer$iv2.createNode(factory$iv$iv$iv19);
                        } else {
                            factory$iv$iv$iv19 = factory$iv$iv$iv18;
                            $composer$iv2.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv10 = Updater.constructor-impl($composer$iv2);
                        Composer $composer17 = $composer6;
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, measurePolicy$iv1113, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, localMap$iv$iv1113, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv1112 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv10.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv10.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv10));
                        $this$Layout_u24lambda_u240$iv$iv10.apply(Integer.valueOf(compositeKeyHash$iv$iv10), block$iv$iv$iv1112);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, materialized$iv$iv1113, ComposeUiNode.Companion.getSetModifier());
                        int i2114 = ($changed$iv$iv$iv1112 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                        BoxScope boxScope6 = BoxScopeInstance.INSTANCE;
                        int i2115 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -1135157883, "C233@12765L102:DonacionesScreen.kt#c0lho");
                        String upperCase3 = kotlin.text.StringsKt.take(kotlin.text.StringsKt.trim(voice3.getNombre()).toString(), 1).toUpperCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(upperCase3, "toUpperCase(...)");
                        TextKt.Text--4IGK_g(upperCase3, (Modifier) null, ColorKt.Color(4279962126L), 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer$iv2, 196992, 0, 131034);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        $composer$iv2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer$iv2, 6);
                        Modifier modifier$iv1113 = RowScope.weight$default($this$DonacionesScreen_u24lambda_u2443_u24lambda_u2442_u24lambda_u2441_u24lambda_u2440_u24lambda_u2439_u24lambda_u24310, Modifier.Companion, 1.0f, false, 2, (Object) null);
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -483455358, str15);
                        Arrangement.Vertical verticalArrangement$iv16 = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv16 = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv1114 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv16, horizontalAlignment$iv16, $composer$iv2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv1113 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -1323940314, str7);
                        compositeKeyHash$iv$iv11 = ComposablesKt.getCurrentCompositeKeyHash($composer$iv2, 0);
                        CompositionLocalMap localMap$iv$iv1114 = $composer$iv2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv1114 = ComposedModifierKt.materializeModifier($composer$iv2, modifier$iv1113);
                        factory$iv$iv$iv20 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv1113 = (($changed$iv$iv1113 << 6) & 896) | 6;
                        str = str15;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -692256719, str3);
                        if (!($composer$iv2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer$iv2.startReusableNode();
                        if ($composer$iv2.getInserting()) {
                            factory$iv$iv$iv21 = factory$iv$iv$iv20;
                            $composer$iv2.createNode(factory$iv$iv$iv21);
                        } else {
                            factory$iv$iv$iv21 = factory$iv$iv$iv20;
                            $composer$iv2.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv11 = Updater.constructor-impl($composer$iv2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, measurePolicy$iv1114, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, localMap$iv$iv1114, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv1113 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv11.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv11.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv11));
                        $this$Layout_u24lambda_u240$iv$iv11.apply(Integer.valueOf(compositeKeyHash$iv$iv11), block$iv$iv$iv1113);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, materialized$iv$iv1114, ComposeUiNode.Companion.getSetModifier());
                        int i2116 = ($changed$iv$iv$iv1113 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -384784025, str5);
                        ColumnScope columnScope15 = ColumnScopeInstance.INSTANCE;
                        int i2117 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -1134858671, "C237@13126L7,237@13062L124,238@13286L7,238@13223L89:DonacionesScreen.kt#c0lho");
                        String nombre3 = voice3.getNombre();
                        long jM318getCream0d7_KjU110 = colors.m318getCream0d7_KjU();
                        CompositionLocal this_$iv2110 = DinoAppKt.getLocalBody();
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        Object objConsume2110 = $composer$iv2.consume(this_$iv2110);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        TextKt.Text--4IGK_g(nombre3, (Modifier) null, jM318getCream0d7_KjU110, TextUnitKt.getSp(14), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume2110, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer$iv2, 199680, 0, 130962);
                        String fecha3 = voice3.getFecha();
                        long jM321getMuted0d7_KjU15 = colors.m321getMuted0d7_KjU();
                        CompositionLocal this_$iv2111 = DinoAppKt.getLocalBody();
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        Object objConsume2111 = $composer$iv2.consume(this_$iv2111);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        TextKt.Text--4IGK_g(fecha3, (Modifier) null, jM321getMuted0d7_KjU15, TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume2111, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer$iv2, 3072, 0, 130994);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        $composer$iv2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        IconKt.Icon-ww6aTOc(FavoriteKt.getFavorite(Icons.Rounded.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), ColorKt.Color(4294938531L), $composer$iv2, 3504, 0);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        $composer$iv2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        String comentario3 = voice3.getComentario();
                        long jM318getCream0d7_KjU111 = colors.m318getCream0d7_KjU();
                        CompositionLocal this_$iv2112 = DinoAppKt.getLocalBody();
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        Object objConsume2112 = $composer$iv2.consume(this_$iv2112);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        TextKt.Text--4IGK_g(comentario3, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(10), 0.0f, 0.0f, 13, (Object) null), jM318getCream0d7_KjU111, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume2112, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer$iv2, 3120, 0, 130992);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        $composer17.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer17);
                        ComposerKt.sourceInformationMarkerEnd($composer17);
                        ComposerKt.sourceInformationMarkerEnd($composer17);
                        $i$f$forEach = $i$f$forEach4;
                        $this$forEach$iv = $this$forEach$iv4;
                        i2 = i1119;
                        $changed$iv = $changed$iv4;
                        $changed2 = $changed5;
                        localMap$iv$iv = localMap$iv$iv1110;
                        $i$f$Layout = $i$f$Layout4;
                        compositeKeyHash$iv$iv7 = compositeKeyHash$iv$iv16;
                        str4 = str16;
                        $composer3 = $composer16;
                        $composer$iv = $composer$iv5;
                        $composer6 = $composer17;
                    }
                    $composer4 = $composer3;
                    Composer $composer18 = $composer6;
                    str6 = str4;
                    $composer18.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer18);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                } else {
                    $composer4 = $composer3;
                    str6 = str4;
                }
                $composer4.endReplaceGroup();
                Composer $composer19 = $composer4;
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24)), $composer19, 6);
                ComposerKt.sourceInformationMarkerEnd($composer19);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                $composer7.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                $composer7.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                if (DonacionesScreen$lambda$10(ask$delegate2)) {
                    $composer5 = $composer7;
                    $composer5.startReplaceGroup(-230458743);
                    ComposerKt.sourceInformation($composer5, str6);
                    it$iv = $composer5.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        busy$delegate = busy$delegate2;
                        ask$delegate3 = ask$delegate2;
                        error$delegate5 = error$delegate4;
                        value$iv11 = new Function0<Unit>() { // from class: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            public /* bridge */ /* synthetic */ Object invoke() {
                                m194invoke();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m194invoke() {
                                if (DonacionesScreenKt.DonacionesScreen$lambda$16(busy$delegate)) {
                                    return;
                                }
                                DonacionesScreenKt.DonacionesScreen$lambda$11(ask$delegate3, false);
                                DonacionesScreenKt.DonacionesScreen$lambda$20(error$delegate5, "");
                            }
                        };
                        $composer5.updateRememberedValue(value$iv11);
                    } else {
                        busy$delegate = busy$delegate2;
                        ask$delegate3 = ask$delegate2;
                        error$delegate5 = error$delegate4;
                        value$iv11 = it$iv;
                    }
                    Function0 function3 = (Function0) value$iv11;
                    $composer5.endReplaceGroup();
                    final MutableState<String> mutableState7 = error$delegate5;
                    final MutableState<Boolean> mutableState8 = busy$delegate;
                    final MutableState<Boolean> mutableState9 = ask$delegate3;
                    AndroidDialog_androidKt.Dialog(function3, (DialogProperties) null, ComposableLambdaKt.rememberComposableLambda(1470814668, true, new Function2<Composer, Integer, Unit>() { // from class: com.dino.prueba.DonacionesScreenKt.DonacionesScreen.5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                            invoke((Composer) p1, ((Number) p2).intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX WARN: Code duplicated, block: B:28:0x02cb  */
                        /* JADX WARN: Code duplicated, block: B:29:0x02dd  */
                        /* JADX WARN: Code duplicated, block: B:32:0x032d  */
                        /* JADX WARN: Code duplicated, block: B:35:0x0413  */
                        /* JADX WARN: Code duplicated, block: B:38:0x041f  */
                        /* JADX WARN: Code duplicated, block: B:39:0x0423  */
                        /* JADX WARN: Code duplicated, block: B:50:0x04e3  */
                        /* JADX WARN: Code duplicated, block: B:51:0x04f7  */
                        /* JADX WARN: Code duplicated, block: B:54:0x066a  */
                        /* JADX WARN: Code duplicated, block: B:57:? A[RETURN, SYNTHETIC] */
                        public final void invoke(Composer $composer110, int $changed6) {
                            Function0 factory$iv$iv$iv24;
                            Context context2;
                            Object value$iv14;
                            int compositeKeyHash$iv$iv17;
                            Function0 factory$iv$iv$iv25;
                            Composer $this$Layout_u24lambda_u240$iv$iv14;
                            Object value$iv15;
                            final MutableState<String> mutableState10;
                            ComposerKt.sourceInformation($composer110, "C253@13915L2841:DonacionesScreen.kt#c0lho");
                            if (($changed6 & 11) == 2 && $composer110.getSkipping()) {
                                $composer110.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1470814668, $changed6, -1, "com.dino.prueba.DonacionesScreen.<anonymous> (DonacionesScreen.kt:253)");
                            }
                            Modifier modifier$iv1114 = PaddingKt.padding-3ABfNKs(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(24))), colors.m323getPanel0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(18));
                            final DonacionesTexts donacionesTexts = t;
                            Palette palette = colors;
                            final MutableState<String> mutableState11 = monto$delegate;
                            MutableState<String> mutableState12 = mutableState7;
                            final MutableState<Boolean> mutableState13 = mutableState8;
                            final MutableState<Boolean> mutableState14 = mutableState9;
                            final CoroutineScope coroutineScope = scope;
                            Context context3 = context;
                            final MutableState<String> mutableState15 = estado$delegate;
                            final MutableState<Boolean> mutableState16 = comentado$delegate;
                            ComposerKt.sourceInformationMarkerStart($composer110, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                            Arrangement.Vertical verticalArrangement$iv17 = Arrangement.INSTANCE.getTop();
                            Alignment.Horizontal horizontalAlignment$iv17 = Alignment.Companion.getStart();
                            MeasurePolicy measurePolicy$iv1115 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv17, horizontalAlignment$iv17, $composer110, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                            int $changed$iv$iv1114 = (0 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer110, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv18 = ComposablesKt.getCurrentCompositeKeyHash($composer110, 0);
                            CompositionLocalMap localMap$iv$iv1115 = $composer110.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv1115 = ComposedModifierKt.materializeModifier($composer110, modifier$iv1114);
                            Function0 factory$iv$iv$iv26 = ComposeUiNode.Companion.getConstructor();
                            int $changed$iv$iv$iv1114 = (($changed$iv$iv1114 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer110, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!($composer110.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer110.startReusableNode();
                            if ($composer110.getInserting()) {
                                factory$iv$iv$iv24 = factory$iv$iv$iv26;
                                $composer110.createNode(factory$iv$iv$iv24);
                            } else {
                                factory$iv$iv$iv24 = factory$iv$iv$iv26;
                                $composer110.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv15 = Updater.constructor-impl($composer110);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, measurePolicy$iv1115, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, localMap$iv$iv1115, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 block$iv$iv$iv1114 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv15.getInserting()) {
                                context2 = context3;
                                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv15.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv18))) {
                                }
                                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, materialized$iv$iv1115, ComposeUiNode.Companion.getSetModifier());
                                int i2118 = ($changed$iv$iv$iv1114 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer110, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                                ColumnScope columnScope16 = ColumnScopeInstance.INSTANCE;
                                int i2119 = ((0 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer110, -1614748108, "C256@14136L7,256@14068L128,257@14277L7,257@14213L147,258@14442L7,258@14377L91,259@14547L34,259@14485L96,261@14761L1981:DonacionesScreen.kt#c0lho");
                                String amountTitle3 = donacionesTexts.getAmountTitle();
                                long jM318getCream0d7_KjU112 = palette.m318getCream0d7_KjU();
                                CompositionLocal this_$iv2113 = DinoAppKt.getLocalDisplay();
                                ComposerKt.sourceInformationMarkerStart($composer110, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                                Object objConsume2113 = $composer110.consume(this_$iv2113);
                                ComposerKt.sourceInformationMarkerEnd($composer110);
                                TextKt.Text--4IGK_g(amountTitle3, (Modifier) null, jM318getCream0d7_KjU112, TextUnitKt.getSp(20), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume2113, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer110, 199680, 0, 130962);
                                String amountHint3 = donacionesTexts.getAmountHint();
                                long jM321getMuted0d7_KjU16 = palette.m321getMuted0d7_KjU();
                                CompositionLocal this_$iv2114 = DinoAppKt.getLocalBody();
                                ComposerKt.sourceInformationMarkerStart($composer110, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                                Object objConsume2114 = $composer110.consume(this_$iv2114);
                                ComposerKt.sourceInformationMarkerEnd($composer110);
                                TextKt.Text--4IGK_g(amountHint3, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(6), 0.0f, Dp.constructor-impl(10), 5, (Object) null), jM321getMuted0d7_KjU16, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume2114, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer110, 3120, 0, 130992);
                                String amountLabel3 = donacionesTexts.getAmountLabel();
                                long jM318getCream0d7_KjU113 = palette.m318getCream0d7_KjU();
                                CompositionLocal this_$iv2115 = DinoAppKt.getLocalBody();
                                ComposerKt.sourceInformationMarkerStart($composer110, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                                Object objConsume2115 = $composer110.consume(this_$iv2115);
                                ComposerKt.sourceInformationMarkerEnd($composer110);
                                TextKt.Text--4IGK_g(amountLabel3, (Modifier) null, jM318getCream0d7_KjU113, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume2115, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer110, 3072, 0, 130994);
                                String strDonacionesScreen$lambda$15 = DonacionesScreenKt.DonacionesScreen$lambda$13(mutableState11);
                                int i38 = KeyboardType.Companion.getNumber-PjHm6EE();
                                $composer110.startReplaceGroup(-329170625);
                                ComposerKt.sourceInformation($composer110, "CC(remember):DonacionesScreen.kt#9igjgp");
                                value$iv14 = $composer110.rememberedValue();
                                if (value$iv14 == Composer.Companion.getEmpty()) {
                                    value$iv14 = (Function1) new Function1<String, Unit>() { // from class: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$5$1$1$1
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
                                            mutableState11.setValue(DonateClient.INSTANCE.miles(it));
                                        }
                                    };
                                    $composer110.updateRememberedValue(value$iv14);
                                }
                                $composer110.endReplaceGroup();
                                DonacionesScreenKt.m190CampowNKB57c(palette, strDonacionesScreen$lambda$15, "2.000", 0.0f, i38, (Function1) value$iv14, $composer110, 221568, 8);
                                $composer110.startReplaceGroup(-329168881);
                                ComposerKt.sourceInformation($composer110, "260@14677L7,260@14622L122");
                                if (!kotlin.text.StringsKt.isBlank(DonacionesScreenKt.DonacionesScreen$lambda$19(mutableState12))) {
                                    String strDonacionesScreen$lambda$112 = DonacionesScreenKt.DonacionesScreen$lambda$19(mutableState12);
                                    long jM319getHot0d7_KjU7 = palette.m319getHot0d7_KjU();
                                    CompositionLocal this_$iv2116 = DinoAppKt.getLocalBody();
                                    ComposerKt.sourceInformationMarkerStart($composer110, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                                    Object objConsume2116 = $composer110.consume(this_$iv2116);
                                    ComposerKt.sourceInformationMarkerEnd($composer110);
                                    TextKt.Text--4IGK_g(strDonacionesScreen$lambda$112, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(8), 0.0f, 0.0f, 13, (Object) null), jM319getHot0d7_KjU7, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume2116, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer110, 3120, 0, 130992);
                                }
                                $composer110.endReplaceGroup();
                                Modifier modifier$iv1115 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(14), 0.0f, 0.0f, 13, (Object) null);
                                Arrangement.Horizontal horizontalArrangement$iv6 = Arrangement.INSTANCE.getEnd();
                                ComposerKt.sourceInformationMarkerStart($composer110, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                                Alignment.Vertical verticalAlignment$iv15 = Alignment.Companion.getTop();
                                MeasurePolicy measurePolicy$iv1116 = RowKt.rowMeasurePolicy(horizontalArrangement$iv6, verticalAlignment$iv15, $composer110, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                                int $changed$iv$iv1115 = (54 << 3) & 112;
                                ComposerKt.sourceInformationMarkerStart($composer110, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                compositeKeyHash$iv$iv17 = ComposablesKt.getCurrentCompositeKeyHash($composer110, 0);
                                CompositionLocalMap localMap$iv$iv1116 = $composer110.getCurrentCompositionLocalMap();
                                Modifier materialized$iv$iv1116 = ComposedModifierKt.materializeModifier($composer110, modifier$iv1115);
                                factory$iv$iv$iv25 = ComposeUiNode.Companion.getConstructor();
                                int $changed$iv$iv$iv1115 = (($changed$iv$iv1115 << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer110, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                if (!($composer110.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer110.startReusableNode();
                                if ($composer110.getInserting()) {
                                    $composer110.createNode(factory$iv$iv$iv25);
                                } else {
                                    $composer110.useNode();
                                }
                                $this$Layout_u24lambda_u240$iv$iv14 = Updater.constructor-impl($composer110);
                                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, measurePolicy$iv1116, ComposeUiNode.Companion.getSetMeasurePolicy());
                                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, localMap$iv$iv1116, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                Function2 block$iv$iv$iv1115 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                                if (!$this$Layout_u24lambda_u240$iv$iv14.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv14.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv17))) {
                                    $this$Layout_u24lambda_u240$iv$iv14.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv17));
                                    $this$Layout_u24lambda_u240$iv$iv14.apply(Integer.valueOf(compositeKeyHash$iv$iv17), block$iv$iv$iv1115);
                                }
                                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, materialized$iv$iv1116, ComposeUiNode.Companion.getSetModifier());
                                int i39 = ($changed$iv$iv$iv1115 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer110, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                                RowScope rowScope10 = RowScopeInstance.INSTANCE;
                                int i310 = ((54 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer110, 2058516237, "C262@14964L27,262@14874L133,263@15028L1696:DonacionesScreen.kt#c0lho");
                                String amountCancel3 = donacionesTexts.getAmountCancel();
                                long jM318getCream0d7_KjU114 = palette.m318getCream0d7_KjU();
                                Modifier modifier3 = Modifier.Companion;
                                boolean z3 = !DonacionesScreenKt.DonacionesScreen$lambda$16(mutableState13);
                                $composer110.startReplaceGroup(620594135);
                                ComposerKt.sourceInformation($composer110, "CC(remember):DonacionesScreen.kt#9igjgp");
                                value$iv15 = $composer110.rememberedValue();
                                if (value$iv15 == Composer.Companion.getEmpty()) {
                                    mutableState10 = mutableState12;
                                    value$iv15 = (Function0) new Function0<Unit>() { // from class: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$5$1$2$1$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(0);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke() {
                                            m195invoke();
                                            return Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                        public final void m195invoke() {
                                            DonacionesScreenKt.DonacionesScreen$lambda$11(mutableState14, false);
                                            DonacionesScreenKt.DonacionesScreen$lambda$20(mutableState10, "");
                                        }
                                    };
                                    $composer110.updateRememberedValue(value$iv15);
                                } else {
                                    mutableState10 = mutableState12;
                                }
                                $composer110.endReplaceGroup();
                                TextKt.Text--4IGK_g(amountCancel3, PaddingKt.padding-3ABfNKs(ClickableKt.clickable-XHw0xAI$default(modifier3, z3, (String) null, (Role) null, (Function0) value$iv15, 6, (Object) null), Dp.constructor-impl(10)), jM318getCream0d7_KjU114, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer110, 0, 0, 131064);
                                final MutableState<String> mutableState17 = mutableState10;
                                final Context context6 = context2;
                                TextKt.Text--4IGK_g(donacionesTexts.getAmountGo(), PaddingKt.padding-VpY3zN4(ClickableKt.clickable-XHw0xAI$default(BackgroundKt.background$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(99))), Brush.Companion.horizontalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4294942641L)), Color.box-impl(ColorKt.Color(4294929288L)), Color.box-impl(ColorKt.Color(4294352973L))}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), !DonacionesScreenKt.DonacionesScreen$lambda$16(mutableState13), (String) null, (Role) null, new Function0<Unit>() { // from class: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$5$1$2$2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke() throws IOException {
                                        m196invoke();
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m196invoke() throws IOException {
                                        int valor = DonateClient.INSTANCE.pesos(DonacionesScreenKt.DonacionesScreen$lambda$13(mutableState11));
                                        if (valor < 2000) {
                                            DonacionesScreenKt.DonacionesScreen$lambda$20(mutableState17, donacionesTexts.getAmountMin());
                                            return;
                                        }
                                        DonacionesScreenKt.DonacionesScreen$lambda$17(mutableState13, true);
                                        DonacionesScreenKt.DonacionesScreen$lambda$20(mutableState17, "");
                                        BuildersKt.launch$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(donacionesTexts, context6, valor, mutableState13, mutableState17, mutableState14, mutableState15, mutableState16, null), 3, (Object) null);
                                    }

                                    /* JADX INFO: renamed from: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$5$1$2$2$1, reason: invalid class name */
                                    /* JADX INFO: compiled from: DonacionesScreen.kt */
                                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                                    @DebugMetadata(c = "com.dino.prueba.DonacionesScreenKt$DonacionesScreen$5$1$2$2$1", f = "DonacionesScreen.kt", i = {}, l = {280}, m = "invokeSuspend", n = {}, s = {})
                                    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                        final /* synthetic */ MutableState<Boolean> $ask$delegate;
                                        final /* synthetic */ MutableState<Boolean> $busy$delegate;
                                        final /* synthetic */ MutableState<Boolean> $comentado$delegate;
                                        final /* synthetic */ Context $context;
                                        final /* synthetic */ MutableState<String> $error$delegate;
                                        final /* synthetic */ MutableState<String> $estado$delegate;
                                        final /* synthetic */ DonacionesTexts $t;
                                        final /* synthetic */ int $valor;
                                        int label;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        AnonymousClass1(DonacionesTexts donacionesTexts, Context context, int i, MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, MutableState<String> mutableState4, MutableState<Boolean> mutableState5, Continuation<? super AnonymousClass1> continuation) {
                                            super(2, continuation);
                                            this.$t = donacionesTexts;
                                            this.$context = context;
                                            this.$valor = i;
                                            this.$busy$delegate = mutableState;
                                            this.$error$delegate = mutableState2;
                                            this.$ask$delegate = mutableState3;
                                            this.$estado$delegate = mutableState4;
                                            this.$comentado$delegate = mutableState5;
                                        }

                                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                            return new AnonymousClass1(this.$t, this.$context, this.$valor, this.$busy$delegate, this.$error$delegate, this.$ask$delegate, this.$estado$delegate, this.$comentado$delegate, continuation);
                                        }

                                        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                                        }

                                        public final Object invokeSuspend(Object $result) {
                                            AnonymousClass1 anonymousClass1;
                                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                            switch (this.label) {
                                                case 0:
                                                    ResultKt.throwOnFailure($result);
                                                    anonymousClass1 = this;
                                                    anonymousClass1.label = 1;
                                                    Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new DonacionesScreenKt$DonacionesScreen$5$1$2$2$1$data$1(anonymousClass1.$context, anonymousClass1.$valor, null), (Continuation) anonymousClass1);
                                                    if (objWithContext == coroutine_suspended) {
                                                        return coroutine_suspended;
                                                    }
                                                    $result = objWithContext;
                                                    break;
                                                case 1:
                                                    ResultKt.throwOnFailure($result);
                                                    anonymousClass1 = this;
                                                    break;
                                                default:
                                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            }
                                            DonateClient.Estado data = (DonateClient.Estado) $result;
                                            DonacionesScreenKt.DonacionesScreen$lambda$17(anonymousClass1.$busy$delegate, false);
                                            if (!data.getOk() || kotlin.text.StringsKt.isBlank(data.getUrl())) {
                                                DonacionesScreenKt.DonacionesScreen$lambda$20(anonymousClass1.$error$delegate, Intrinsics.areEqual(data.getError(), "minimo") ? anonymousClass1.$t.getAmountMin() : anonymousClass1.$t.getErrGeneral());
                                            } else {
                                                DonacionesScreenKt.DonacionesScreen$lambda$11(anonymousClass1.$ask$delegate, false);
                                                anonymousClass1.$estado$delegate.setValue("pendiente");
                                                DonacionesScreenKt.DonacionesScreen$lambda$8(anonymousClass1.$comentado$delegate, false);
                                                StoreClient.INSTANCE.abrir(anonymousClass1.$context, data.getUrl());
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    }
                                }, 6, (Object) null), Dp.constructor-impl(14), Dp.constructor-impl(10)), ColorKt.Color(4281009936L), 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer110, 196992, 0, 131032);
                                ComposerKt.sourceInformationMarkerEnd($composer110);
                                ComposerKt.sourceInformationMarkerEnd($composer110);
                                $composer110.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer110);
                                ComposerKt.sourceInformationMarkerEnd($composer110);
                                ComposerKt.sourceInformationMarkerEnd($composer110);
                                ComposerKt.sourceInformationMarkerEnd($composer110);
                                ComposerKt.sourceInformationMarkerEnd($composer110);
                                $composer110.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer110);
                                ComposerKt.sourceInformationMarkerEnd($composer110);
                                ComposerKt.sourceInformationMarkerEnd($composer110);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                            context2 = context3;
                            $this$Layout_u24lambda_u240$iv$iv15.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv18));
                            $this$Layout_u24lambda_u240$iv$iv15.apply(Integer.valueOf(compositeKeyHash$iv$iv18), block$iv$iv$iv1114);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, materialized$iv$iv1115, ComposeUiNode.Companion.getSetModifier());
                            int i21110 = ($changed$iv$iv$iv1114 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer110, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                            ColumnScope columnScope17 = ColumnScopeInstance.INSTANCE;
                            int i21111 = ((0 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer110, -1614748108, "C256@14136L7,256@14068L128,257@14277L7,257@14213L147,258@14442L7,258@14377L91,259@14547L34,259@14485L96,261@14761L1981:DonacionesScreen.kt#c0lho");
                            String amountTitle4 = donacionesTexts.getAmountTitle();
                            long jM318getCream0d7_KjU115 = palette.m318getCream0d7_KjU();
                            CompositionLocal this_$iv2117 = DinoAppKt.getLocalDisplay();
                            ComposerKt.sourceInformationMarkerStart($composer110, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                            Object objConsume2117 = $composer110.consume(this_$iv2117);
                            ComposerKt.sourceInformationMarkerEnd($composer110);
                            TextKt.Text--4IGK_g(amountTitle4, (Modifier) null, jM318getCream0d7_KjU115, TextUnitKt.getSp(20), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume2117, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer110, 199680, 0, 130962);
                            String amountHint4 = donacionesTexts.getAmountHint();
                            long jM321getMuted0d7_KjU17 = palette.m321getMuted0d7_KjU();
                            CompositionLocal this_$iv2118 = DinoAppKt.getLocalBody();
                            ComposerKt.sourceInformationMarkerStart($composer110, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                            Object objConsume2118 = $composer110.consume(this_$iv2118);
                            ComposerKt.sourceInformationMarkerEnd($composer110);
                            TextKt.Text--4IGK_g(amountHint4, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(6), 0.0f, Dp.constructor-impl(10), 5, (Object) null), jM321getMuted0d7_KjU17, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume2118, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer110, 3120, 0, 130992);
                            String amountLabel4 = donacionesTexts.getAmountLabel();
                            long jM318getCream0d7_KjU116 = palette.m318getCream0d7_KjU();
                            CompositionLocal this_$iv2119 = DinoAppKt.getLocalBody();
                            ComposerKt.sourceInformationMarkerStart($composer110, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                            Object objConsume2119 = $composer110.consume(this_$iv2119);
                            ComposerKt.sourceInformationMarkerEnd($composer110);
                            TextKt.Text--4IGK_g(amountLabel4, (Modifier) null, jM318getCream0d7_KjU116, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume2119, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer110, 3072, 0, 130994);
                            String strDonacionesScreen$lambda$16 = DonacionesScreenKt.DonacionesScreen$lambda$13(mutableState11);
                            int i311 = KeyboardType.Companion.getNumber-PjHm6EE();
                            $composer110.startReplaceGroup(-329170625);
                            ComposerKt.sourceInformation($composer110, "CC(remember):DonacionesScreen.kt#9igjgp");
                            value$iv14 = $composer110.rememberedValue();
                            if (value$iv14 == Composer.Companion.getEmpty()) {
                                value$iv14 = (Function1) new Function1<String, Unit>() { // from class: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$5$1$1$1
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
                                        mutableState11.setValue(DonateClient.INSTANCE.miles(it));
                                    }
                                };
                                $composer110.updateRememberedValue(value$iv14);
                            }
                            $composer110.endReplaceGroup();
                            DonacionesScreenKt.m190CampowNKB57c(palette, strDonacionesScreen$lambda$16, "2.000", 0.0f, i311, (Function1) value$iv14, $composer110, 221568, 8);
                            $composer110.startReplaceGroup(-329168881);
                            ComposerKt.sourceInformation($composer110, "260@14677L7,260@14622L122");
                            if (!kotlin.text.StringsKt.isBlank(DonacionesScreenKt.DonacionesScreen$lambda$19(mutableState12))) {
                                String strDonacionesScreen$lambda$113 = DonacionesScreenKt.DonacionesScreen$lambda$19(mutableState12);
                                long jM319getHot0d7_KjU8 = palette.m319getHot0d7_KjU();
                                CompositionLocal this_$iv21110 = DinoAppKt.getLocalBody();
                                ComposerKt.sourceInformationMarkerStart($composer110, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                                Object objConsume21110 = $composer110.consume(this_$iv21110);
                                ComposerKt.sourceInformationMarkerEnd($composer110);
                                TextKt.Text--4IGK_g(strDonacionesScreen$lambda$113, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(8), 0.0f, 0.0f, 13, (Object) null), jM319getHot0d7_KjU8, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume21110, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer110, 3120, 0, 130992);
                            }
                            $composer110.endReplaceGroup();
                            Modifier modifier$iv1116 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(14), 0.0f, 0.0f, 13, (Object) null);
                            Arrangement.Horizontal horizontalArrangement$iv7 = Arrangement.INSTANCE.getEnd();
                            ComposerKt.sourceInformationMarkerStart($composer110, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                            Alignment.Vertical verticalAlignment$iv16 = Alignment.Companion.getTop();
                            MeasurePolicy measurePolicy$iv1117 = RowKt.rowMeasurePolicy(horizontalArrangement$iv7, verticalAlignment$iv16, $composer110, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                            int $changed$iv$iv1116 = (54 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer110, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            compositeKeyHash$iv$iv17 = ComposablesKt.getCurrentCompositeKeyHash($composer110, 0);
                            CompositionLocalMap localMap$iv$iv1117 = $composer110.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv1117 = ComposedModifierKt.materializeModifier($composer110, modifier$iv1116);
                            factory$iv$iv$iv25 = ComposeUiNode.Companion.getConstructor();
                            int $changed$iv$iv$iv1116 = (($changed$iv$iv1116 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer110, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!($composer110.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer110.startReusableNode();
                            if ($composer110.getInserting()) {
                                $composer110.createNode(factory$iv$iv$iv25);
                            } else {
                                $composer110.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv14 = Updater.constructor-impl($composer110);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, measurePolicy$iv1117, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, localMap$iv$iv1117, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 block$iv$iv$iv1116 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv14.getInserting()) {
                            }
                            $this$Layout_u24lambda_u240$iv$iv14.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv17));
                            $this$Layout_u24lambda_u240$iv$iv14.apply(Integer.valueOf(compositeKeyHash$iv$iv17), block$iv$iv$iv1116);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, materialized$iv$iv1117, ComposeUiNode.Companion.getSetModifier());
                            int i312 = ($changed$iv$iv$iv1116 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer110, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                            RowScope rowScope11 = RowScopeInstance.INSTANCE;
                            int i313 = ((54 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer110, 2058516237, "C262@14964L27,262@14874L133,263@15028L1696:DonacionesScreen.kt#c0lho");
                            String amountCancel4 = donacionesTexts.getAmountCancel();
                            long jM318getCream0d7_KjU117 = palette.m318getCream0d7_KjU();
                            Modifier modifier4 = Modifier.Companion;
                            boolean z4 = !DonacionesScreenKt.DonacionesScreen$lambda$16(mutableState13);
                            $composer110.startReplaceGroup(620594135);
                            ComposerKt.sourceInformation($composer110, "CC(remember):DonacionesScreen.kt#9igjgp");
                            value$iv15 = $composer110.rememberedValue();
                            if (value$iv15 == Composer.Companion.getEmpty()) {
                                mutableState10 = mutableState12;
                                value$iv15 = (Function0) new Function0<Unit>() { // from class: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$5$1$2$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m195invoke();
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m195invoke() {
                                        DonacionesScreenKt.DonacionesScreen$lambda$11(mutableState14, false);
                                        DonacionesScreenKt.DonacionesScreen$lambda$20(mutableState10, "");
                                    }
                                };
                                $composer110.updateRememberedValue(value$iv15);
                            } else {
                                mutableState10 = mutableState12;
                            }
                            $composer110.endReplaceGroup();
                            TextKt.Text--4IGK_g(amountCancel4, PaddingKt.padding-3ABfNKs(ClickableKt.clickable-XHw0xAI$default(modifier4, z4, (String) null, (Role) null, (Function0) value$iv15, 6, (Object) null), Dp.constructor-impl(10)), jM318getCream0d7_KjU117, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer110, 0, 0, 131064);
                            final MutableState<String> mutableState18 = mutableState10;
                            final Context context7 = context2;
                            TextKt.Text--4IGK_g(donacionesTexts.getAmountGo(), PaddingKt.padding-VpY3zN4(ClickableKt.clickable-XHw0xAI$default(BackgroundKt.background$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(99))), Brush.Companion.horizontalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4294942641L)), Color.box-impl(ColorKt.Color(4294929288L)), Color.box-impl(ColorKt.Color(4294352973L))}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), !DonacionesScreenKt.DonacionesScreen$lambda$16(mutableState13), (String) null, (Role) null, new Function0<Unit>() { // from class: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$5$1$2$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                public /* bridge */ /* synthetic */ Object invoke() throws IOException {
                                    m196invoke();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m196invoke() throws IOException {
                                    int valor = DonateClient.INSTANCE.pesos(DonacionesScreenKt.DonacionesScreen$lambda$13(mutableState11));
                                    if (valor < 2000) {
                                        DonacionesScreenKt.DonacionesScreen$lambda$20(mutableState18, donacionesTexts.getAmountMin());
                                        return;
                                    }
                                    DonacionesScreenKt.DonacionesScreen$lambda$17(mutableState13, true);
                                    DonacionesScreenKt.DonacionesScreen$lambda$20(mutableState18, "");
                                    BuildersKt.launch$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(donacionesTexts, context7, valor, mutableState13, mutableState18, mutableState14, mutableState15, mutableState16, null), 3, (Object) null);
                                }

                                /* JADX INFO: renamed from: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$5$1$2$2$1, reason: invalid class name */
                                /* JADX INFO: compiled from: DonacionesScreen.kt */
                                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                                @DebugMetadata(c = "com.dino.prueba.DonacionesScreenKt$DonacionesScreen$5$1$2$2$1", f = "DonacionesScreen.kt", i = {}, l = {280}, m = "invokeSuspend", n = {}, s = {})
                                static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                    final /* synthetic */ MutableState<Boolean> $ask$delegate;
                                    final /* synthetic */ MutableState<Boolean> $busy$delegate;
                                    final /* synthetic */ MutableState<Boolean> $comentado$delegate;
                                    final /* synthetic */ Context $context;
                                    final /* synthetic */ MutableState<String> $error$delegate;
                                    final /* synthetic */ MutableState<String> $estado$delegate;
                                    final /* synthetic */ DonacionesTexts $t;
                                    final /* synthetic */ int $valor;
                                    int label;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    AnonymousClass1(DonacionesTexts donacionesTexts, Context context, int i, MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, MutableState<String> mutableState4, MutableState<Boolean> mutableState5, Continuation<? super AnonymousClass1> continuation) {
                                        super(2, continuation);
                                        this.$t = donacionesTexts;
                                        this.$context = context;
                                        this.$valor = i;
                                        this.$busy$delegate = mutableState;
                                        this.$error$delegate = mutableState2;
                                        this.$ask$delegate = mutableState3;
                                        this.$estado$delegate = mutableState4;
                                        this.$comentado$delegate = mutableState5;
                                    }

                                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                        return new AnonymousClass1(this.$t, this.$context, this.$valor, this.$busy$delegate, this.$error$delegate, this.$ask$delegate, this.$estado$delegate, this.$comentado$delegate, continuation);
                                    }

                                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                                    }

                                    public final Object invokeSuspend(Object $result) {
                                        AnonymousClass1 anonymousClass1;
                                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        switch (this.label) {
                                            case 0:
                                                ResultKt.throwOnFailure($result);
                                                anonymousClass1 = this;
                                                anonymousClass1.label = 1;
                                                Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new DonacionesScreenKt$DonacionesScreen$5$1$2$2$1$data$1(anonymousClass1.$context, anonymousClass1.$valor, null), (Continuation) anonymousClass1);
                                                if (objWithContext == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                                $result = objWithContext;
                                                break;
                                            case 1:
                                                ResultKt.throwOnFailure($result);
                                                anonymousClass1 = this;
                                                break;
                                            default:
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                        DonateClient.Estado data = (DonateClient.Estado) $result;
                                        DonacionesScreenKt.DonacionesScreen$lambda$17(anonymousClass1.$busy$delegate, false);
                                        if (!data.getOk() || kotlin.text.StringsKt.isBlank(data.getUrl())) {
                                            DonacionesScreenKt.DonacionesScreen$lambda$20(anonymousClass1.$error$delegate, Intrinsics.areEqual(data.getError(), "minimo") ? anonymousClass1.$t.getAmountMin() : anonymousClass1.$t.getErrGeneral());
                                        } else {
                                            DonacionesScreenKt.DonacionesScreen$lambda$11(anonymousClass1.$ask$delegate, false);
                                            anonymousClass1.$estado$delegate.setValue("pendiente");
                                            DonacionesScreenKt.DonacionesScreen$lambda$8(anonymousClass1.$comentado$delegate, false);
                                            StoreClient.INSTANCE.abrir(anonymousClass1.$context, data.getUrl());
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }
                            }, 6, (Object) null), Dp.constructor-impl(14), Dp.constructor-impl(10)), ColorKt.Color(4281009936L), 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer110, 196992, 0, 131032);
                            ComposerKt.sourceInformationMarkerEnd($composer110);
                            ComposerKt.sourceInformationMarkerEnd($composer110);
                            $composer110.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer110);
                            ComposerKt.sourceInformationMarkerEnd($composer110);
                            ComposerKt.sourceInformationMarkerEnd($composer110);
                            ComposerKt.sourceInformationMarkerEnd($composer110);
                            ComposerKt.sourceInformationMarkerEnd($composer110);
                            $composer110.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer110);
                            ComposerKt.sourceInformationMarkerEnd($composer110);
                            ComposerKt.sourceInformationMarkerEnd($composer110);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, $composer5, 54), $composer5, 390, 2);
                } else {
                    $composer5 = $composer7;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                measurePolicy$iv2 = measurePolicy$iv;
                horizontalArrangement$iv2 = horizontalArrangement$iv;
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv21);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv22, ComposeUiNode.Companion.getSetModifier());
            int i2118 = ($changed$iv$iv$iv21 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer7, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScope rowScope10 = RowScopeInstance.INSTANCE;
            int i2119 = ((390 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer7, -1624418279, "C101@4388L314,107@4777L7,107@4715L166:DonacionesScreen.kt#c0lho");
            error$delegate2 = error$delegate;
            Modifier modifier$iv1114 = ClickableKt.clickable-XHw0xAI$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(42)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(14))), colors.m323getPanel0d7_KjU(), (Shape) null, 2, (Object) null), false, (String) null, (Role) null, function0, 7, (Object) null);
            Alignment contentAlignment$iv7 = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer7, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv1115 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv7, false);
            int $changed$iv$iv1114 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer7, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer7, 0);
            CompositionLocalMap localMap$iv$iv1115 = $composer7.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv1115 = ComposedModifierKt.materializeModifier($composer7, modifier$iv1114);
            factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv1114 = (($changed$iv$iv1114 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer7, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer7.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer7.startReusableNode();
            if ($composer7.getInserting()) {
                factory$iv$iv$iv4 = factory$iv$iv$iv3;
                $composer7.createNode(factory$iv$iv$iv4);
            } else {
                factory$iv$iv$iv4 = factory$iv$iv$iv3;
                $composer7.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer7);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv1115, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv1115, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv1114 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv1114);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv1115, ComposeUiNode.Companion.getSetModifier());
            int i38 = ($changed$iv$iv$iv1114 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer7, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScope boxScope7 = BoxScopeInstance.INSTANCE;
            int i39 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer7, 2048270768, "C105@4654L7,105@4601L87:DonacionesScreen.kt#c0lho");
            ImageVector arrowBack4 = ArrowBackKt.getArrowBack(Icons.AutoMirrored.Rounded.INSTANCE);
            CompositionLocal this_$iv2113 = StringsKt.getLocalText();
            ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume2113 = $composer7.consume(this_$iv2113);
            ComposerKt.sourceInformationMarkerEnd($composer7);
            IconKt.Icon-ww6aTOc(arrowBack4, ((UiText) objConsume2113).getBack(), (Modifier) null, colors.m318getCream0d7_KjU(), $composer7, 0, 4);
            ComposerKt.sourceInformationMarkerEnd($composer7);
            ComposerKt.sourceInformationMarkerEnd($composer7);
            $composer7.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer7);
            ComposerKt.sourceInformationMarkerEnd($composer7);
            ComposerKt.sourceInformationMarkerEnd($composer7);
            String title4 = t.getTitle();
            long jM318getCream0d7_KjU112 = colors.m318getCream0d7_KjU();
            CompositionLocal this_$iv2114 = DinoAppKt.getLocalDisplay();
            ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume2114 = $composer7.consume(this_$iv2114);
            ComposerKt.sourceInformationMarkerEnd($composer7);
            TextKt.Text--4IGK_g(title4, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(10), 0.0f, 0.0f, 0.0f, 14, (Object) null), jM318getCream0d7_KjU112, TextUnitKt.getSp(26), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume2114, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer7, 199728, 0, 130960);
            ComposerKt.sourceInformationMarkerEnd($composer7);
            ComposerKt.sourceInformationMarkerEnd($composer7);
            $composer7.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer7);
            ComposerKt.sourceInformationMarkerEnd($composer7);
            ComposerKt.sourceInformationMarkerEnd($composer7);
            DeviceIdBannerKt.DeviceIdBanner(colors, $composer7, $dirty2 & 14);
            Modifier modifier$iv1115 = ScrollKt.verticalScroll$default(ColumnScope.weight$default($this$DonacionesScreen_u24lambda_u2444, Modifier.Companion, 1.0f, false, 2, (Object) null), ScrollKt.rememberScrollState(0, $composer7, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null);
            str = "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart($composer7, -483455358, str);
            Arrangement.Vertical verticalArrangement$iv17 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv17 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv1116 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv17, horizontalAlignment$iv17, $composer7, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv1115 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer7, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer7, 0);
            CompositionLocalMap localMap$iv$iv1116 = $composer7.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv1116 = ComposedModifierKt.materializeModifier($composer7, modifier$iv1115);
            factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv1115 = (($changed$iv$iv1115 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer7, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer7.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer7.startReusableNode();
            if ($composer7.getInserting()) {
                $composer7.createNode(factory$iv$iv$iv5);
            } else {
                $composer7.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer7);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv1116, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv1116, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv1115 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv1115);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv1116, ComposeUiNode.Companion.getSetModifier());
            int i310 = ($changed$iv$iv$iv1115 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer7, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScope columnScope16 = ColumnScopeInstance.INSTANCE;
            int i11110 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer7, -1623543397, "C111@5011L2236,247@13760L30:DonacionesScreen.kt#c0lho");
            Modifier modifier$iv1116 = PaddingKt.padding-3ABfNKs(BorderKt.border-xT4_qwU(BackgroundKt.background$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(28))), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4279899672L)), Color.box-impl(ColorKt.Color(4279046672L))}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), Dp.constructor-impl((float) 1.5d), ColorKt.Color(1207930787), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(28))), Dp.constructor-impl(14));
            Alignment.Vertical verticalAlignment$iv15 = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer7, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv1117 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv15, $composer7, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv1116 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer7, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer7, 0);
            CompositionLocalMap localMap$iv$iv1117 = $composer7.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv1117 = ComposedModifierKt.materializeModifier($composer7, modifier$iv1116);
            factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv1116 = (($changed$iv$iv1116 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer7, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer7.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer7.startReusableNode();
            if ($composer7.getInserting()) {
                factory$iv$iv$iv7 = factory$iv$iv$iv6;
                $composer7.createNode(factory$iv$iv$iv7);
            } else {
                factory$iv$iv$iv7 = factory$iv$iv$iv6;
                $composer7.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer7);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv1117, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv1117, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv1116 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv1116);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv1117, ComposeUiNode.Companion.getSetModifier());
            int i11111 = ($changed$iv$iv$iv1116 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer7, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            int i11112 = ((384 >> 6) & 112) | 6;
            RowScope $this$DonacionesScreen_u24lambda_u2443_u24lambda_u2442_u24lambda_u2435 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer7, 2049207836, "C123@5521L43,122@5494L265,128@5776L29,129@5822L1411:DonacionesScreen.kt#c0lho");
            Painter painterPainterResource4 = PainterResources_androidKt.painterResource(R.drawable.dino_donaciones, $composer7, 0);
            String imageAlt4 = t.getImageAlt();
            Modifier materialized$iv$iv1118 = RowScope.weight$default($this$DonacionesScreen_u24lambda_u2443_u24lambda_u2442_u24lambda_u2435, Modifier.Companion, 0.92f, false, 2, (Object) null);
            ImageKt.Image(painterPainterResource4, imageAlt4, SizeKt.height-3ABfNKs(materialized$iv$iv1118, Dp.constructor-impl(148)), (Alignment) null, ContentScale.Companion.getFit(), 0.0f, (ColorFilter) null, $composer7, 24584, 104);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer7, 6);
            Modifier modifier$iv1117 = RowScope.weight$default($this$DonacionesScreen_u24lambda_u2443_u24lambda_u2442_u24lambda_u2435, Modifier.Companion, 1.08f, false, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer7, -483455358, str);
            Arrangement.Vertical verticalArrangement$iv18 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv18 = Alignment.Companion.getStart();
            int $i$f$Column10 = ((0 >> 3) & 14) | ((0 >> 3) & 112);
            MeasurePolicy measurePolicy$iv1118 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv18, horizontalAlignment$iv18, $composer7, $i$f$Column10);
            int $changed$iv$iv1117 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer7, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv5 = ComposablesKt.getCurrentCompositeKeyHash($composer7, 0);
            CompositionLocalMap localMap$iv$iv1118 = $composer7.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv1119 = ComposedModifierKt.materializeModifier($composer7, modifier$iv1117);
            factory$iv$iv$iv8 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv1117 = (($changed$iv$iv1117 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer7, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer7.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer7.startReusableNode();
            if ($composer7.getInserting()) {
                factory$iv$iv$iv9 = factory$iv$iv$iv8;
                $composer7.createNode(factory$iv$iv$iv9);
            } else {
                factory$iv$iv$iv9 = factory$iv$iv$iv8;
                $composer7.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer7);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv1118, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv1118, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv1117 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
            $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), block$iv$iv$iv1117);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv1119, ComposeUiNode.Companion.getSetModifier());
            int i11113 = ($changed$iv$iv$iv1117 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer7, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScope columnScope17 = ColumnScopeInstance.INSTANCE;
            int i11114 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer7, 1293662732, "C130@5941L7,130@5875L126,131@6087L7,131@6022L166,132@6267L7,132@6209L125,138@6674L26,133@6355L860:DonacionesScreen.kt#c0lho");
            String eyebrow4 = t.getEyebrow();
            long jColor19 = ColorKt.Color(4294942641L);
            CompositionLocal this_$iv2115 = DinoAppKt.getLocalBody();
            ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume2115 = $composer7.consume(this_$iv2115);
            ComposerKt.sourceInformationMarkerEnd($composer7);
            TextKt.Text--4IGK_g(eyebrow4, (Modifier) null, jColor19, TextUnitKt.getSp(11), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume2115, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer7, 200064, 0, 130962);
            String headline4 = t.getHeadline();
            long jM318getCream0d7_KjU113 = colors.m318getCream0d7_KjU();
            CompositionLocal this_$iv2116 = DinoAppKt.getLocalDisplay();
            ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume2116 = $composer7.consume(this_$iv2116);
            ComposerKt.sourceInformationMarkerEnd($composer7);
            TextKt.Text--4IGK_g(headline4, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(6), 0.0f, 0.0f, 13, (Object) null), jM318getCream0d7_KjU113, TextUnitKt.getSp(20), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume2116, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer7, 199728, 0, 130960);
            String lead4 = t.getLead();
            long jM321getMuted0d7_KjU16 = colors.m321getMuted0d7_KjU();
            CompositionLocal this_$iv2117 = DinoAppKt.getLocalBody();
            ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume2117 = $composer7.consume(this_$iv2117);
            ComposerKt.sourceInformationMarkerEnd($composer7);
            TextKt.Text--4IGK_g(lead4, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(8), 0.0f, 0.0f, 13, (Object) null), jM321getMuted0d7_KjU16, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume2117, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer7, 3120, 0, 130992);
            Modifier modifierBackground$default4 = BackgroundKt.background$default(ClipKt.clip(PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(12), 0.0f, 0.0f, 13, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(99))), Brush.Companion.horizontalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4294942641L)), Color.box-impl(ColorKt.Color(4294929288L)), Color.box-impl(ColorKt.Color(4294352973L))}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null);
            $composer7.startReplaceGroup(-789528683);
            ComposerKt.sourceInformation($composer7, "CC(remember):DonacionesScreen.kt#9igjgp");
            value$iv10 = $composer7.rememberedValue();
            if (value$iv10 == Composer.Companion.getEmpty()) {
                ask$delegate = ask$delegate4;
                error$delegate3 = error$delegate2;
                value$iv10 = (Function0) new Function0<Unit>() { // from class: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$3$2$1$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m192invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m192invoke() {
                        DonacionesScreenKt.DonacionesScreen$lambda$11(ask$delegate, true);
                        DonacionesScreenKt.DonacionesScreen$lambda$20(error$delegate3, "");
                    }
                };
                $composer7.updateRememberedValue(value$iv10);
            } else {
                ask$delegate = ask$delegate4;
                error$delegate3 = error$delegate2;
            }
            $composer7.endReplaceGroup();
            ask$delegate2 = ask$delegate;
            Modifier modifier$iv1118 = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-XHw0xAI$default(modifierBackground$default4, false, (String) null, (Role) null, (Function0) value$iv10, 7, (Object) null), Dp.constructor-impl(14), Dp.constructor-impl(10));
            Alignment.Vertical verticalAlignment$iv16 = Alignment.Companion.getCenterVertically();
            error$delegate4 = error$delegate3;
            ComposerKt.sourceInformationMarkerStart($composer7, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv1119 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv16, $composer7, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv1118 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer7, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv6 = ComposablesKt.getCurrentCompositeKeyHash($composer7, 0);
            CompositionLocalMap localMap$iv$iv1119 = $composer7.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv25 = ComposedModifierKt.materializeModifier($composer7, modifier$iv1118);
            factory$iv$iv$iv10 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv1118 = (($changed$iv$iv1118 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer7, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer7.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer7.startReusableNode();
            if ($composer7.getInserting()) {
                factory$iv$iv$iv11 = factory$iv$iv$iv10;
                $composer7.createNode(factory$iv$iv$iv11);
            } else {
                factory$iv$iv$iv11 = factory$iv$iv$iv10;
                $composer7.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv6 = Updater.constructor-impl($composer7);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv1119, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv1119, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv1118 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv6.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
            $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), block$iv$iv$iv1118);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv25, ComposeUiNode.Companion.getSetModifier());
            int i11115 = ($changed$iv$iv$iv1118 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer7, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScope rowScope11 = RowScopeInstance.INSTANCE;
            int i11116 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer7, -1989500351, "C142@6897L93,143@7015L28,144@7133L7,144@7068L125:DonacionesScreen.kt#c0lho");
            IconKt.Icon-ww6aTOc(FavoriteKt.getFavorite(Icons.Rounded.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), ColorKt.Color(4281009936L), $composer7, 3504, 0);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer7, 6);
            String donate4 = t.getDonate();
            long jColor110 = ColorKt.Color(4281009936L);
            CompositionLocal this_$iv2118 = DinoAppKt.getLocalBody();
            ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume2118 = $composer7.consume(this_$iv2118);
            ComposerKt.sourceInformationMarkerEnd($composer7);
            TextKt.Text--4IGK_g(donate4, (Modifier) null, jColor110, TextUnitKt.getSp(14), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume2118, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer7, 200064, 0, 130962);
            ComposerKt.sourceInformationMarkerEnd($composer7);
            ComposerKt.sourceInformationMarkerEnd($composer7);
            $composer7.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer7);
            ComposerKt.sourceInformationMarkerEnd($composer7);
            ComposerKt.sourceInformationMarkerEnd($composer7);
            ComposerKt.sourceInformationMarkerEnd($composer7);
            ComposerKt.sourceInformationMarkerEnd($composer7);
            $composer7.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer7);
            ComposerKt.sourceInformationMarkerEnd($composer7);
            ComposerKt.sourceInformationMarkerEnd($composer7);
            ComposerKt.sourceInformationMarkerEnd($composer7);
            ComposerKt.sourceInformationMarkerEnd($composer7);
            $composer7.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer7);
            ComposerKt.sourceInformationMarkerEnd($composer7);
            ComposerKt.sourceInformationMarkerEnd($composer7);
            $composer7.startReplaceGroup(-329403655);
            ComposerKt.sourceInformation($composer7, "149@7349L7,149@7288L129");
            if (Intrinsics.areEqual(DonacionesScreen$lambda$4(estado$delegate), "pendiente")) {
                String payWait4 = t.getPayWait();
                long jM321getMuted0d7_KjU17 = colors.m321getMuted0d7_KjU();
                CompositionLocal this_$iv2119 = DinoAppKt.getLocalBody();
                ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume2119 = $composer7.consume(this_$iv2119);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                TextKt.Text--4IGK_g(payWait4, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(12), 0.0f, 0.0f, 13, (Object) null), jM321getMuted0d7_KjU17, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume2119, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer7, 3120, 0, 130992);
            }
            $composer7.endReplaceGroup();
            $composer7.startReplaceGroup(-329398249);
            ComposerKt.sourceInformation($composer7, "150@7516L7,150@7457L127");
            if (Intrinsics.areEqual(DonacionesScreen$lambda$4(estado$delegate), "rechazado")) {
                String payFail4 = t.getPayFail();
                long jM319getHot0d7_KjU7 = colors.m319getHot0d7_KjU();
                CompositionLocal this_$iv32 = DinoAppKt.getLocalBody();
                ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume32 = $composer7.consume(this_$iv32);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                TextKt.Text--4IGK_g(payFail4, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(12), 0.0f, 0.0f, 13, (Object) null), jM319getHot0d7_KjU7, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume32, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer7, 3120, 0, 130992);
            }
            $composer7.endReplaceGroup();
            $composer7.startReplaceGroup(-329392887);
            ComposerKt.sourceInformation($composer7, "151@7701L7,151@7637L132");
            if (Intrinsics.areEqual(DonacionesScreen$lambda$4(estado$delegate), "aprobado")) {
                String payOk4 = t.getPayOk();
                long jColor111 = ColorKt.Color(4294955225L);
                CompositionLocal this_$iv11110 = DinoAppKt.getLocalBody();
                ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume11110 = $composer7.consume(this_$iv11110);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                TextKt.Text--4IGK_g(payOk4, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(12), 0.0f, 0.0f, 13, (Object) null), jColor111, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume11110, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer7, 3504, 0, 130992);
            }
            $composer7.endReplaceGroup();
            $composer7.startReplaceGroup(-329386992);
            ComposerKt.sourceInformation($composer7, "152@7861L7,152@7797L132");
            if (DonacionesScreen$lambda$7(comentado$delegate)) {
                String saved4 = t.getSaved();
                long jColor112 = ColorKt.Color(4294955225L);
                CompositionLocal this_$iv11111 = DinoAppKt.getLocalBody();
                ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume11111 = $composer7.consume(this_$iv11111);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                TextKt.Text--4IGK_g(saved4, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(12), 0.0f, 0.0f, 13, (Object) null), jColor112, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume11111, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer7, 3504, 0, 130992);
            }
            $composer7.endReplaceGroup();
            $composer7.startReplaceGroup(-329378596);
            ComposerKt.sourceInformation($composer7, "155@7980L3340");
            if (puedeComentar) {
                Modifier modifier$iv1119 = PaddingKt.padding-3ABfNKs(BackgroundKt.background-bw27NRU$default(ClipKt.clip(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(12), 0.0f, 0.0f, 13, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(22))), colors.m323getPanel0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(14));
                ComposerKt.sourceInformationMarkerStart($composer7, -483455358, str);
                Arrangement.Vertical verticalArrangement$iv19 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv19 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv22 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv19, horizontalAlignment$iv19, $composer7, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv1119 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer7, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv12 = ComposablesKt.getCurrentCompositeKeyHash($composer7, 0);
                CompositionLocalMap localMap$iv$iv23 = $composer7.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv26 = ComposedModifierKt.materializeModifier($composer7, modifier$iv1119);
                factory$iv$iv$iv22 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv1119 = (($changed$iv$iv1119 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer7, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer7.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer7.startReusableNode();
                if ($composer7.getInserting()) {
                    $composer7.createNode(factory$iv$iv$iv22);
                } else {
                    $composer7.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv12 = Updater.constructor-impl($composer7);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, measurePolicy$iv22, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, localMap$iv$iv23, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv1119 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv12.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv12.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv12));
                $this$Layout_u24lambda_u240$iv$iv12.apply(Integer.valueOf(compositeKeyHash$iv$iv12), block$iv$iv$iv1119);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, materialized$iv$iv26, ComposeUiNode.Companion.getSetModifier());
                int i11117 = ($changed$iv$iv$iv1119 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer7, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScope columnScope18 = ColumnScopeInstance.INSTANCE;
                int i11118 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer7, 2052021892, "C163@8354L7,163@8291L123,164@8496L7,164@8435L144,165@8658L7,165@8600L84,166@8737L24,166@8705L56,167@8782L29,168@8889L7,168@8832L83,169@8975L26,169@8936L65,173@9182L7,170@9022L2280:DonacionesScreen.kt#c0lho");
                String noteTitle4 = t.getNoteTitle();
                long jM318getCream0d7_KjU114 = colors.m318getCream0d7_KjU();
                CompositionLocal this_$iv11112 = DinoAppKt.getLocalBody();
                ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume11112 = $composer7.consume(this_$iv11112);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                TextKt.Text--4IGK_g(noteTitle4, (Modifier) null, jM318getCream0d7_KjU114, TextUnitKt.getSp(16), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume11112, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer7, 199680, 0, 130962);
                String noteSub4 = t.getNoteSub();
                long jM321getMuted0d7_KjU18 = colors.m321getMuted0d7_KjU();
                CompositionLocal this_$iv11113 = DinoAppKt.getLocalBody();
                ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume11113 = $composer7.consume(this_$iv11113);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                TextKt.Text--4IGK_g(noteSub4, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(4), 0.0f, Dp.constructor-impl(10), 5, (Object) null), jM321getMuted0d7_KjU18, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume11113, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer7, 3120, 0, 130992);
                String name4 = t.getName();
                long jM318getCream0d7_KjU115 = colors.m318getCream0d7_KjU();
                CompositionLocal this_$iv11114 = DinoAppKt.getLocalBody();
                ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume11114 = $composer7.consume(this_$iv11114);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                TextKt.Text--4IGK_g(name4, (Modifier) null, jM318getCream0d7_KjU115, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume11114, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer7, 3072, 0, 130994);
                String strDonacionesScreen$lambda$28 = DonacionesScreen$lambda$22(nombre$delegate2);
                String namePh4 = t.getNamePh();
                $composer7.startReplaceGroup(620394868);
                ComposerKt.sourceInformation($composer7, "CC(remember):DonacionesScreen.kt#9igjgp");
                value$iv12 = $composer7.rememberedValue();
                if (value$iv12 == Composer.Companion.getEmpty()) {
                    nombre$delegate = nombre$delegate2;
                    value$iv12 = (Function1) new Function1<String, Unit>() { // from class: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$3$2$2$1$1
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
                            nombre$delegate.setValue(kotlin.text.StringsKt.take(it, 40));
                        }
                    };
                    $composer7.updateRememberedValue(value$iv12);
                } else {
                    nombre$delegate = nombre$delegate2;
                }
                $composer7.endReplaceGroup();
                int $i$f$Column11 = ($dirty2 & 14) | 196608;
                str5 = "C88@4444L9:Column.kt#2w3rfo";
                str4 = "CC(remember):DonacionesScreen.kt#9igjgp";
                final MutableState<String> nombre$delegate6 = nombre$delegate;
                $composer2 = $composer7;
                str2 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
                str3 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                m190CampowNKB57c(colors, strDonacionesScreen$lambda$28, namePh4, 0.0f, 0, (Function1) value$iv12, $composer7, $i$f$Column11, 24);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer7, 6);
                String msg4 = t.getMsg();
                long jM318getCream0d7_KjU116 = colors.m318getCream0d7_KjU();
                CompositionLocal this_$iv11115 = DinoAppKt.getLocalBody();
                ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume11115 = $composer7.consume(this_$iv11115);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                TextKt.Text--4IGK_g(msg4, (Modifier) null, jM318getCream0d7_KjU116, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume11115, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer7, 3072, 0, 130994);
                String strDonacionesScreen$lambda$29 = DonacionesScreen$lambda$25(mensaje$delegate2);
                String msgPh4 = t.getMsgPh();
                float f4 = Dp.constructor-impl(96);
                $composer7.startReplaceGroup(620402486);
                ComposerKt.sourceInformation($composer7, str4);
                it$iv2 = $composer7.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    mensaje$delegate = mensaje$delegate2;
                    value$iv13 = (Function1) new Function1<String, Unit>() { // from class: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$3$2$2$2$1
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
                            mensaje$delegate.setValue(kotlin.text.StringsKt.take(it, 280));
                        }
                    };
                    $composer7.updateRememberedValue(value$iv13);
                } else {
                    mensaje$delegate = mensaje$delegate2;
                    value$iv13 = it$iv2;
                }
                $composer7.endReplaceGroup();
                final MutableState<String> mensaje$delegate6 = mensaje$delegate;
                m190CampowNKB57c(colors, strDonacionesScreen$lambda$29, msgPh4, f4, 0, (Function1) value$iv13, $composer7, ($dirty2 & 14) | 199680, 16);
                if (DonacionesScreen$lambda$16(busy$delegate2)) {
                    save = t.getSaving();
                } else {
                    save = t.getSave();
                }
                String str17 = save;
                long jColor113 = ColorKt.Color(4281009936L);
                CompositionLocal this_$iv11116 = DinoAppKt.getLocalBody();
                ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume11116 = $composer7.consume(this_$iv11116);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                i = 0;
                TextKt.Text--4IGK_g(str17, PaddingKt.padding-VpY3zN4(ClickableKt.clickable-XHw0xAI$default(BackgroundKt.background$default(ClipKt.clip(PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(12), 0.0f, 0.0f, 13, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(99))), Brush.Companion.horizontalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4294942641L)), Color.box-impl(ColorKt.Color(4294929288L)), Color.box-impl(ColorKt.Color(4294352973L))}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), !DonacionesScreen$lambda$16(busy$delegate2), (String) null, (Role) null, new Function0<Unit>() { // from class: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$3$2$2$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m193invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m193invoke() {
                        if (kotlin.text.StringsKt.trim(DonacionesScreenKt.DonacionesScreen$lambda$22(nombre$delegate6)).toString().length() < 2) {
                            DonacionesScreenKt.DonacionesScreen$lambda$20(error$delegate4, t.getErrName());
                        } else {
                            if (kotlin.text.StringsKt.trim(DonacionesScreenKt.DonacionesScreen$lambda$25(mensaje$delegate6)).toString().length() < 3) {
                                DonacionesScreenKt.DonacionesScreen$lambda$20(error$delegate4, t.getErrMsg());
                                return;
                            }
                            DonacionesScreenKt.DonacionesScreen$lambda$17(busy$delegate2, true);
                            DonacionesScreenKt.DonacionesScreen$lambda$20(error$delegate4, "");
                            BuildersKt.launch$default(scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(t, context, nombre$delegate6, mensaje$delegate6, busy$delegate2, voices$delegate, estado$delegate, comentado$delegate, error$delegate4, null), 3, (Object) null);
                        }
                    }

                    /* JADX INFO: renamed from: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$3$2$2$3$1, reason: invalid class name */
                    /* JADX INFO: compiled from: DonacionesScreen.kt */
                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                    @DebugMetadata(c = "com.dino.prueba.DonacionesScreenKt$DonacionesScreen$3$2$2$3$1", f = "DonacionesScreen.kt", i = {}, l = {192}, m = "invokeSuspend", n = {}, s = {})
                    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                        final /* synthetic */ MutableState<Boolean> $busy$delegate;
                        final /* synthetic */ MutableState<Boolean> $comentado$delegate;
                        final /* synthetic */ Context $context;
                        final /* synthetic */ MutableState<String> $error$delegate;
                        final /* synthetic */ MutableState<String> $estado$delegate;
                        final /* synthetic */ MutableState<String> $mensaje$delegate;
                        final /* synthetic */ MutableState<String> $nombre$delegate;
                        final /* synthetic */ DonacionesTexts $t;
                        final /* synthetic */ MutableState<List<DonateClient.Voice>> $voices$delegate;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        AnonymousClass1(DonacionesTexts donacionesTexts, Context context, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, MutableState<List<DonateClient.Voice>> mutableState4, MutableState<String> mutableState5, MutableState<Boolean> mutableState6, MutableState<String> mutableState7, Continuation<? super AnonymousClass1> continuation) {
                            super(2, continuation);
                            this.$t = donacionesTexts;
                            this.$context = context;
                            this.$nombre$delegate = mutableState;
                            this.$mensaje$delegate = mutableState2;
                            this.$busy$delegate = mutableState3;
                            this.$voices$delegate = mutableState4;
                            this.$estado$delegate = mutableState5;
                            this.$comentado$delegate = mutableState6;
                            this.$error$delegate = mutableState7;
                        }

                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            return new AnonymousClass1(this.$t, this.$context, this.$nombre$delegate, this.$mensaje$delegate, this.$busy$delegate, this.$voices$delegate, this.$estado$delegate, this.$comentado$delegate, this.$error$delegate, continuation);
                        }

                        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                        }

                        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                        /* JADX WARN: Code duplicated, block: B:37:0x00c2  */
                        public final Object invokeSuspend(Object $result) {
                            AnonymousClass1 anonymousClass1;
                            String errGeneral;
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            switch (this.label) {
                                case 0:
                                    ResultKt.throwOnFailure($result);
                                    anonymousClass1 = this;
                                    anonymousClass1.label = 1;
                                    Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new DonacionesScreenKt$DonacionesScreen$3$2$2$3$1$data$1(anonymousClass1.$context, anonymousClass1.$nombre$delegate, anonymousClass1.$mensaje$delegate, null), (Continuation) anonymousClass1);
                                    if (objWithContext == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    $result = objWithContext;
                                    break;
                                case 1:
                                    ResultKt.throwOnFailure($result);
                                    anonymousClass1 = this;
                                    break;
                                default:
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            DonateClient.Estado data = (DonateClient.Estado) $result;
                            DonacionesScreenKt.DonacionesScreen$lambda$17(anonymousClass1.$busy$delegate, false);
                            if (data.getOk()) {
                                DonacionesScreenKt.DonacionesScreen$apply(anonymousClass1.$voices$delegate, anonymousClass1.$estado$delegate, anonymousClass1.$comentado$delegate, data);
                                DonacionesScreenKt.DonacionesScreen$lambda$8(anonymousClass1.$comentado$delegate, true);
                                anonymousClass1.$estado$delegate.setValue("comentado");
                            } else {
                                MutableState<String> mutableState = anonymousClass1.$error$delegate;
                                switch (data.getError()) {
                                    case "comentario":
                                        errGeneral = anonymousClass1.$t.getErrMsg();
                                        break;
                                    case "limite":
                                        errGeneral = anonymousClass1.$t.getErrLimit();
                                        break;
                                    case "nombre":
                                        errGeneral = anonymousClass1.$t.getErrName();
                                        break;
                                    case "repetido":
                                        errGeneral = anonymousClass1.$t.getErrRepeat();
                                        break;
                                    case "pago":
                                        errGeneral = anonymousClass1.$t.getErrPay();
                                        break;
                                    default:
                                        errGeneral = anonymousClass1.$t.getErrGeneral();
                                        break;
                                }
                                DonacionesScreenKt.DonacionesScreen$lambda$20(mutableState, errGeneral);
                            }
                            return Unit.INSTANCE;
                        }
                    }
                }, 6, (Object) null), Dp.constructor-impl(16), Dp.constructor-impl(10)), jColor113, 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume11116, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer7, 196992, 0, 130968);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
            } else {
                $composer2 = $composer7;
                str2 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
                str3 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                str4 = "CC(remember):DonacionesScreen.kt#9igjgp";
                str5 = "C88@4444L9:Column.kt#2w3rfo";
                i = 0;
            }
            $composer2.endReplaceGroup();
            $composer3 = $composer2;
            $composer3.startReplaceGroup(-329272840);
            ComposerKt.sourceInformation($composer3, "215@11453L7,215@11398L123");
            if (!kotlin.text.StringsKt.isBlank(DonacionesScreen$lambda$19(error$delegate4))) {
                String strDonacionesScreen$lambda$112 = DonacionesScreen$lambda$19(error$delegate4);
                long jM319getHot0d7_KjU8 = colors.m319getHot0d7_KjU();
                CompositionLocal this_$iv11117 = DinoAppKt.getLocalBody();
                ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume11117 = $composer3.consume(this_$iv11117);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                TextKt.Text--4IGK_g(strDonacionesScreen$lambda$112, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(10), 0.0f, 0.0f, 13, (Object) null), jM319getHot0d7_KjU8, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume11117, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 3120, 0, 130992);
            }
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-329264397);
            ComposerKt.sourceInformation($composer3, "219@11657L7,219@11592L167,220@11839L7,220@11776L146,221@11969L21,221@11939L1794");
            if (!DonacionesScreen$lambda$1(voices$delegate).isEmpty()) {
                String voices4 = t.getVoices();
                long jColor114 = ColorKt.Color(4294942641L);
                CompositionLocal this_$iv11118 = DinoAppKt.getLocalBody();
                ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume11118 = $composer3.consume(this_$iv11118);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                TextKt.Text--4IGK_g(voices4, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(18), 0.0f, 0.0f, 13, (Object) null), jColor114, TextUnitKt.getSp(12), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume11118, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 200112, 0, 130960);
                String voicesSub4 = t.getVoicesSub();
                long jM321getMuted0d7_KjU19 = colors.m321getMuted0d7_KjU();
                CompositionLocal this_$iv11119 = DinoAppKt.getLocalBody();
                ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume11119 = $composer3.consume(this_$iv11119);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                TextKt.Text--4IGK_g(voicesSub4, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(4), 0.0f, Dp.constructor-impl(10), 5, (Object) null), jM321getMuted0d7_KjU19, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume11119, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 3120, 0, 130992);
                Modifier modifier$iv23 = ScrollKt.horizontalScroll$default(Modifier.Companion, ScrollKt.rememberScrollState(i, $composer3, i, 1), false, (FlingBehavior) null, false, 14, (Object) null);
                Arrangement.Horizontal horizontalArrangement$iv6 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
                ComposerKt.sourceInformationMarkerStart($composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                Alignment.Vertical verticalAlignment$iv17 = Alignment.Companion.getTop();
                MeasurePolicy measurePolicy$iv11110 = RowKt.rowMeasurePolicy(horizontalArrangement$iv6, verticalAlignment$iv17, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                int $changed$iv$iv23 = (48 << 3) & 112;
                $i$f$Layout = 0;
                str7 = str2;
                ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, str7);
                compositeKeyHash$iv$iv7 = ComposablesKt.getCurrentCompositeKeyHash($composer3, i);
                localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11110 = ComposedModifierKt.materializeModifier($composer3, modifier$iv23);
                factory$iv$iv$iv12 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv23 = (($changed$iv$iv23 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -692256719, str3);
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv13 = factory$iv$iv$iv12;
                    $composer3.createNode(factory$iv$iv$iv13);
                } else {
                    factory$iv$iv$iv13 = factory$iv$iv$iv12;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv7 = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv11110, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv23 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv7.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv7.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv7));
                $this$Layout_u24lambda_u240$iv$iv7.apply(Integer.valueOf(compositeKeyHash$iv$iv7), block$iv$iv$iv23);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv11110, ComposeUiNode.Companion.getSetModifier());
                $changed$iv = ($changed$iv$iv$iv23 >> 6) & 14;
                $composer$iv = $composer3;
                i2 = 0;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScope rowScope12 = RowScopeInstance.INSTANCE;
                $changed2 = ((48 >> 6) & 112) | 6;
                $composer6 = $composer$iv;
                ComposerKt.sourceInformationMarkerStart($composer6, 2055726392, "C:DonacionesScreen.kt#c0lho");
                $composer6.startReplaceGroup(620503300);
                ComposerKt.sourceInformation($composer6, "*223@12118L1575");
                $this$forEach$iv = DonacionesScreen$lambda$1(voices$delegate);
                $i$f$forEach = 0;
                while (r23.hasNext()) {
                    DonateClient.Voice voice4 = (DonateClient.Voice) element$iv;
                    Iterable $this$forEach$iv5 = $this$forEach$iv;
                    int $i$f$forEach5 = $i$f$forEach;
                    int $changed$iv5 = $changed$iv;
                    int i11119 = i2;
                    int $changed6 = $changed2;
                    CompositionLocalMap localMap$iv$iv11110 = localMap$iv$iv;
                    Modifier modifier$iv11110 = PaddingKt.padding-3ABfNKs(BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(240)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(22))), colors.m323getPanel0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(1), ColorKt.Color(704614307), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(22))), Dp.constructor-impl(14));
                    String str18 = str;
                    ComposerKt.sourceInformationMarkerStart($composer6, -483455358, str18);
                    Arrangement.Vertical verticalArrangement$iv110 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv110 = Alignment.Companion.getStart();
                    int $i$f$Column12 = ((0 >> 3) & 14) | ((0 >> 3) & 112);
                    MeasurePolicy measurePolicy$iv11111 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv110, horizontalAlignment$iv110, $composer6, $i$f$Column12);
                    int $changed$iv$iv11110 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer6, -1323940314, str7);
                    compositeKeyHash$iv$iv8 = ComposablesKt.getCurrentCompositeKeyHash($composer6, 0);
                    CompositionLocalMap localMap$iv$iv11111 = $composer6.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv11111 = ComposedModifierKt.materializeModifier($composer6, modifier$iv11110);
                    factory$iv$iv$iv14 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv11110 = (($changed$iv$iv11110 << 6) & 896) | 6;
                    int $i$f$Layout5 = $i$f$Layout;
                    ComposerKt.sourceInformationMarkerStart($composer6, -692256719, str3);
                    if (!($composer6.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer6.startReusableNode();
                    if ($composer6.getInserting()) {
                        factory$iv$iv$iv15 = factory$iv$iv$iv14;
                        $composer6.createNode(factory$iv$iv$iv15);
                    } else {
                        factory$iv$iv$iv15 = factory$iv$iv$iv14;
                        $composer6.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv8 = Updater.constructor-impl($composer6);
                    int compositeKeyHash$iv$iv17 = compositeKeyHash$iv$iv7;
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv11111, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv11111, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv11110 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv8.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv8.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv8));
                    $this$Layout_u24lambda_u240$iv$iv8.apply(Integer.valueOf(compositeKeyHash$iv$iv8), block$iv$iv$iv11110);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv11111, ComposeUiNode.Companion.getSetModifier());
                    int i21110 = ($changed$iv$iv$iv11110 >> 6) & 14;
                    $composer$iv2 = $composer6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, -384784025, str5);
                    ColumnScope columnScope19 = ColumnScopeInstance.INSTANCE;
                    int i21111 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, -1983886344, "C231@12530L972,242@13599L7,242@13531L136:DonacionesScreen.kt#c0lho");
                    Alignment.Vertical verticalAlignment$iv18 = Alignment.Companion.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    Modifier modifier$iv11111 = Modifier.Companion;
                    MeasurePolicy measurePolicy$iv11112 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv18, $composer$iv2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv11111 = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, -1323940314, str7);
                    compositeKeyHash$iv$iv9 = ComposablesKt.getCurrentCompositeKeyHash($composer$iv2, 0);
                    CompositionLocalMap localMap$iv$iv11112 = $composer$iv2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv11112 = ComposedModifierKt.materializeModifier($composer$iv2, modifier$iv11111);
                    factory$iv$iv$iv16 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv11111 = (($changed$iv$iv11111 << 6) & 896) | 6;
                    String str19 = str4;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, -692256719, str3);
                    if (!($composer$iv2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer$iv2.startReusableNode();
                    if ($composer$iv2.getInserting()) {
                        factory$iv$iv$iv17 = factory$iv$iv$iv16;
                        $composer$iv2.createNode(factory$iv$iv$iv17);
                    } else {
                        factory$iv$iv$iv17 = factory$iv$iv$iv16;
                        $composer$iv2.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv9 = Updater.constructor-impl($composer$iv2);
                    Composer $composer110 = $composer3;
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, measurePolicy$iv11112, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, localMap$iv$iv11112, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv11111 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv9.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv9.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv9));
                    $this$Layout_u24lambda_u240$iv$iv9.apply(Integer.valueOf(compositeKeyHash$iv$iv9), block$iv$iv$iv11111);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, materialized$iv$iv11112, ComposeUiNode.Companion.getSetModifier());
                    int i21112 = ($changed$iv$iv$iv11111 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    int i21113 = ((384 >> 6) & 112) | 6;
                    RowScope $this$DonacionesScreen_u24lambda_u2443_u24lambda_u2442_u24lambda_u2441_u24lambda_u2440_u24lambda_u2439_u24lambda_u24311 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, -1892557806, "C232@12616L285,235@12934L29,236@12996L350,240@13379L93:DonacionesScreen.kt#c0lho");
                    Modifier modifier$iv11112 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(36)), RoundedCornerShapeKt.getCircleShape()), ColorKt.Color(4294942641L), (Shape) null, 2, (Object) null);
                    Alignment contentAlignment$iv8 = Alignment.Companion.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv11113 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv8, false);
                    int $changed$iv$iv11112 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, -1323940314, str7);
                    compositeKeyHash$iv$iv10 = ComposablesKt.getCurrentCompositeKeyHash($composer$iv2, 0);
                    CompositionLocalMap localMap$iv$iv11113 = $composer$iv2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv11113 = ComposedModifierKt.materializeModifier($composer$iv2, modifier$iv11112);
                    factory$iv$iv$iv18 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv11112 = (($changed$iv$iv11112 << 6) & 896) | 6;
                    Composer $composer$iv6 = $composer$iv;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, -692256719, str3);
                    if (!($composer$iv2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer$iv2.startReusableNode();
                    if ($composer$iv2.getInserting()) {
                        factory$iv$iv$iv19 = factory$iv$iv$iv18;
                        $composer$iv2.createNode(factory$iv$iv$iv19);
                    } else {
                        factory$iv$iv$iv19 = factory$iv$iv$iv18;
                        $composer$iv2.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv10 = Updater.constructor-impl($composer$iv2);
                    Composer $composer111 = $composer6;
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, measurePolicy$iv11113, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, localMap$iv$iv11113, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv11112 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv10.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv10.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv10));
                    $this$Layout_u24lambda_u240$iv$iv10.apply(Integer.valueOf(compositeKeyHash$iv$iv10), block$iv$iv$iv11112);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, materialized$iv$iv11113, ComposeUiNode.Companion.getSetModifier());
                    int i21114 = ($changed$iv$iv$iv11112 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScope boxScope8 = BoxScopeInstance.INSTANCE;
                    int i21115 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, -1135157883, "C233@12765L102:DonacionesScreen.kt#c0lho");
                    String upperCase4 = kotlin.text.StringsKt.take(kotlin.text.StringsKt.trim(voice4.getNombre()).toString(), 1).toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(upperCase4, "toUpperCase(...)");
                    TextKt.Text--4IGK_g(upperCase4, (Modifier) null, ColorKt.Color(4279962126L), 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer$iv2, 196992, 0, 131034);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    $composer$iv2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer$iv2, 6);
                    Modifier modifier$iv11113 = RowScope.weight$default($this$DonacionesScreen_u24lambda_u2443_u24lambda_u2442_u24lambda_u2441_u24lambda_u2440_u24lambda_u2439_u24lambda_u24311, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, -483455358, str18);
                    Arrangement.Vertical verticalArrangement$iv111 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv111 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv11114 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv111, horizontalAlignment$iv111, $composer$iv2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv11113 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, -1323940314, str7);
                    compositeKeyHash$iv$iv11 = ComposablesKt.getCurrentCompositeKeyHash($composer$iv2, 0);
                    CompositionLocalMap localMap$iv$iv11114 = $composer$iv2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv11114 = ComposedModifierKt.materializeModifier($composer$iv2, modifier$iv11113);
                    factory$iv$iv$iv20 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv11113 = (($changed$iv$iv11113 << 6) & 896) | 6;
                    str = str18;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, -692256719, str3);
                    if (!($composer$iv2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer$iv2.startReusableNode();
                    if ($composer$iv2.getInserting()) {
                        factory$iv$iv$iv21 = factory$iv$iv$iv20;
                        $composer$iv2.createNode(factory$iv$iv$iv21);
                    } else {
                        factory$iv$iv$iv21 = factory$iv$iv$iv20;
                        $composer$iv2.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv11 = Updater.constructor-impl($composer$iv2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, measurePolicy$iv11114, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, localMap$iv$iv11114, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv11113 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv11.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv11.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv11));
                    $this$Layout_u24lambda_u240$iv$iv11.apply(Integer.valueOf(compositeKeyHash$iv$iv11), block$iv$iv$iv11113);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, materialized$iv$iv11114, ComposeUiNode.Companion.getSetModifier());
                    int i21116 = ($changed$iv$iv$iv11113 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, -384784025, str5);
                    ColumnScope columnScope110 = ColumnScopeInstance.INSTANCE;
                    int i21117 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, -1134858671, "C237@13126L7,237@13062L124,238@13286L7,238@13223L89:DonacionesScreen.kt#c0lho");
                    String nombre4 = voice4.getNombre();
                    long jM318getCream0d7_KjU117 = colors.m318getCream0d7_KjU();
                    CompositionLocal this_$iv21110 = DinoAppKt.getLocalBody();
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume21110 = $composer$iv2.consume(this_$iv21110);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    TextKt.Text--4IGK_g(nombre4, (Modifier) null, jM318getCream0d7_KjU117, TextUnitKt.getSp(14), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume21110, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer$iv2, 199680, 0, 130962);
                    String fecha4 = voice4.getFecha();
                    long jM321getMuted0d7_KjU110 = colors.m321getMuted0d7_KjU();
                    CompositionLocal this_$iv21111 = DinoAppKt.getLocalBody();
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume21111 = $composer$iv2.consume(this_$iv21111);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    TextKt.Text--4IGK_g(fecha4, (Modifier) null, jM321getMuted0d7_KjU110, TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume21111, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer$iv2, 3072, 0, 130994);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    $composer$iv2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    IconKt.Icon-ww6aTOc(FavoriteKt.getFavorite(Icons.Rounded.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), ColorKt.Color(4294938531L), $composer$iv2, 3504, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    $composer$iv2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    String comentario4 = voice4.getComentario();
                    long jM318getCream0d7_KjU118 = colors.m318getCream0d7_KjU();
                    CompositionLocal this_$iv21112 = DinoAppKt.getLocalBody();
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume21112 = $composer$iv2.consume(this_$iv21112);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    TextKt.Text--4IGK_g(comentario4, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(10), 0.0f, 0.0f, 13, (Object) null), jM318getCream0d7_KjU118, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume21112, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer$iv2, 3120, 0, 130992);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    $composer111.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer111);
                    ComposerKt.sourceInformationMarkerEnd($composer111);
                    ComposerKt.sourceInformationMarkerEnd($composer111);
                    $i$f$forEach = $i$f$forEach5;
                    $this$forEach$iv = $this$forEach$iv5;
                    i2 = i11119;
                    $changed$iv = $changed$iv5;
                    $changed2 = $changed6;
                    localMap$iv$iv = localMap$iv$iv11110;
                    $i$f$Layout = $i$f$Layout5;
                    compositeKeyHash$iv$iv7 = compositeKeyHash$iv$iv17;
                    str4 = str19;
                    $composer3 = $composer110;
                    $composer$iv = $composer$iv6;
                    $composer6 = $composer111;
                }
                $composer4 = $composer3;
                Composer $composer112 = $composer6;
                str6 = str4;
                $composer112.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer112);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
            } else {
                $composer4 = $composer3;
                str6 = str4;
            }
            $composer4.endReplaceGroup();
            Composer $composer113 = $composer4;
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24)), $composer113, 6);
            ComposerKt.sourceInformationMarkerEnd($composer113);
            ComposerKt.sourceInformationMarkerEnd($composer7);
            $composer7.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer7);
            ComposerKt.sourceInformationMarkerEnd($composer7);
            ComposerKt.sourceInformationMarkerEnd($composer7);
            ComposerKt.sourceInformationMarkerEnd($composer7);
            ComposerKt.sourceInformationMarkerEnd($composer7);
            $composer7.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer7);
            ComposerKt.sourceInformationMarkerEnd($composer7);
            ComposerKt.sourceInformationMarkerEnd($composer7);
            if (DonacionesScreen$lambda$10(ask$delegate2)) {
                $composer5 = $composer7;
                $composer5.startReplaceGroup(-230458743);
                ComposerKt.sourceInformation($composer5, str6);
                it$iv = $composer5.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    busy$delegate = busy$delegate2;
                    ask$delegate3 = ask$delegate2;
                    error$delegate5 = error$delegate4;
                    value$iv11 = new Function0<Unit>() { // from class: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m194invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m194invoke() {
                            if (DonacionesScreenKt.DonacionesScreen$lambda$16(busy$delegate)) {
                                return;
                            }
                            DonacionesScreenKt.DonacionesScreen$lambda$11(ask$delegate3, false);
                            DonacionesScreenKt.DonacionesScreen$lambda$20(error$delegate5, "");
                        }
                    };
                    $composer5.updateRememberedValue(value$iv11);
                } else {
                    busy$delegate = busy$delegate2;
                    ask$delegate3 = ask$delegate2;
                    error$delegate5 = error$delegate4;
                    value$iv11 = it$iv;
                }
                Function0 function4 = (Function0) value$iv11;
                $composer5.endReplaceGroup();
                final MutableState<String> mutableState10 = error$delegate5;
                final MutableState<Boolean> mutableState11 = busy$delegate;
                final MutableState<Boolean> mutableState12 = ask$delegate3;
                AndroidDialog_androidKt.Dialog(function4, (DialogProperties) null, ComposableLambdaKt.rememberComposableLambda(1470814668, true, new Function2<Composer, Integer, Unit>() { // from class: com.dino.prueba.DonacionesScreenKt.DonacionesScreen.5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Code duplicated, block: B:28:0x02cb  */
                    /* JADX WARN: Code duplicated, block: B:29:0x02dd  */
                    /* JADX WARN: Code duplicated, block: B:32:0x032d  */
                    /* JADX WARN: Code duplicated, block: B:35:0x0413  */
                    /* JADX WARN: Code duplicated, block: B:38:0x041f  */
                    /* JADX WARN: Code duplicated, block: B:39:0x0423  */
                    /* JADX WARN: Code duplicated, block: B:50:0x04e3  */
                    /* JADX WARN: Code duplicated, block: B:51:0x04f7  */
                    /* JADX WARN: Code duplicated, block: B:54:0x066a  */
                    /* JADX WARN: Code duplicated, block: B:57:? A[RETURN, SYNTHETIC] */
                    public final void invoke(Composer $composer114, int $changed7) {
                        Function0 factory$iv$iv$iv24;
                        Context context2;
                        Object value$iv14;
                        int compositeKeyHash$iv$iv18;
                        Function0 factory$iv$iv$iv25;
                        Composer $this$Layout_u24lambda_u240$iv$iv14;
                        Object value$iv15;
                        final MutableState<String> mutableState13;
                        ComposerKt.sourceInformation($composer114, "C253@13915L2841:DonacionesScreen.kt#c0lho");
                        if (($changed7 & 11) == 2 && $composer114.getSkipping()) {
                            $composer114.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1470814668, $changed7, -1, "com.dino.prueba.DonacionesScreen.<anonymous> (DonacionesScreen.kt:253)");
                        }
                        Modifier modifier$iv11114 = PaddingKt.padding-3ABfNKs(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(24))), colors.m323getPanel0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(18));
                        final DonacionesTexts donacionesTexts = t;
                        Palette palette = colors;
                        final MutableState<String> mutableState14 = monto$delegate;
                        MutableState<String> mutableState15 = mutableState10;
                        final MutableState<Boolean> mutableState16 = mutableState11;
                        final MutableState<Boolean> mutableState17 = mutableState12;
                        final CoroutineScope coroutineScope = scope;
                        Context context3 = context;
                        final MutableState<String> mutableState18 = estado$delegate;
                        final MutableState<Boolean> mutableState19 = comentado$delegate;
                        ComposerKt.sourceInformationMarkerStart($composer114, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv112 = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv112 = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv11115 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv112, horizontalAlignment$iv112, $composer114, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv11114 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer114, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv19 = ComposablesKt.getCurrentCompositeKeyHash($composer114, 0);
                        CompositionLocalMap localMap$iv$iv11115 = $composer114.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv11115 = ComposedModifierKt.materializeModifier($composer114, modifier$iv11114);
                        Function0 factory$iv$iv$iv26 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv11114 = (($changed$iv$iv11114 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer114, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!($composer114.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer114.startReusableNode();
                        if ($composer114.getInserting()) {
                            factory$iv$iv$iv24 = factory$iv$iv$iv26;
                            $composer114.createNode(factory$iv$iv$iv24);
                        } else {
                            factory$iv$iv$iv24 = factory$iv$iv$iv26;
                            $composer114.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv15 = Updater.constructor-impl($composer114);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, measurePolicy$iv11115, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, localMap$iv$iv11115, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv11114 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv15.getInserting()) {
                            context2 = context3;
                            if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv15.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv19))) {
                            }
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, materialized$iv$iv11115, ComposeUiNode.Companion.getSetModifier());
                            int i21118 = ($changed$iv$iv$iv11114 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer114, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                            ColumnScope columnScope111 = ColumnScopeInstance.INSTANCE;
                            int i21119 = ((0 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer114, -1614748108, "C256@14136L7,256@14068L128,257@14277L7,257@14213L147,258@14442L7,258@14377L91,259@14547L34,259@14485L96,261@14761L1981:DonacionesScreen.kt#c0lho");
                            String amountTitle4 = donacionesTexts.getAmountTitle();
                            long jM318getCream0d7_KjU119 = palette.m318getCream0d7_KjU();
                            CompositionLocal this_$iv21113 = DinoAppKt.getLocalDisplay();
                            ComposerKt.sourceInformationMarkerStart($composer114, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                            Object objConsume21113 = $composer114.consume(this_$iv21113);
                            ComposerKt.sourceInformationMarkerEnd($composer114);
                            TextKt.Text--4IGK_g(amountTitle4, (Modifier) null, jM318getCream0d7_KjU119, TextUnitKt.getSp(20), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume21113, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer114, 199680, 0, 130962);
                            String amountHint4 = donacionesTexts.getAmountHint();
                            long jM321getMuted0d7_KjU111 = palette.m321getMuted0d7_KjU();
                            CompositionLocal this_$iv21114 = DinoAppKt.getLocalBody();
                            ComposerKt.sourceInformationMarkerStart($composer114, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                            Object objConsume21114 = $composer114.consume(this_$iv21114);
                            ComposerKt.sourceInformationMarkerEnd($composer114);
                            TextKt.Text--4IGK_g(amountHint4, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(6), 0.0f, Dp.constructor-impl(10), 5, (Object) null), jM321getMuted0d7_KjU111, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume21114, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer114, 3120, 0, 130992);
                            String amountLabel4 = donacionesTexts.getAmountLabel();
                            long jM318getCream0d7_KjU1110 = palette.m318getCream0d7_KjU();
                            CompositionLocal this_$iv21115 = DinoAppKt.getLocalBody();
                            ComposerKt.sourceInformationMarkerStart($composer114, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                            Object objConsume21115 = $composer114.consume(this_$iv21115);
                            ComposerKt.sourceInformationMarkerEnd($composer114);
                            TextKt.Text--4IGK_g(amountLabel4, (Modifier) null, jM318getCream0d7_KjU1110, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume21115, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer114, 3072, 0, 130994);
                            String strDonacionesScreen$lambda$16 = DonacionesScreenKt.DonacionesScreen$lambda$13(mutableState14);
                            int i311 = KeyboardType.Companion.getNumber-PjHm6EE();
                            $composer114.startReplaceGroup(-329170625);
                            ComposerKt.sourceInformation($composer114, "CC(remember):DonacionesScreen.kt#9igjgp");
                            value$iv14 = $composer114.rememberedValue();
                            if (value$iv14 == Composer.Companion.getEmpty()) {
                                value$iv14 = (Function1) new Function1<String, Unit>() { // from class: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$5$1$1$1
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
                                        mutableState14.setValue(DonateClient.INSTANCE.miles(it));
                                    }
                                };
                                $composer114.updateRememberedValue(value$iv14);
                            }
                            $composer114.endReplaceGroup();
                            DonacionesScreenKt.m190CampowNKB57c(palette, strDonacionesScreen$lambda$16, "2.000", 0.0f, i311, (Function1) value$iv14, $composer114, 221568, 8);
                            $composer114.startReplaceGroup(-329168881);
                            ComposerKt.sourceInformation($composer114, "260@14677L7,260@14622L122");
                            if (!kotlin.text.StringsKt.isBlank(DonacionesScreenKt.DonacionesScreen$lambda$19(mutableState15))) {
                                String strDonacionesScreen$lambda$113 = DonacionesScreenKt.DonacionesScreen$lambda$19(mutableState15);
                                long jM319getHot0d7_KjU9 = palette.m319getHot0d7_KjU();
                                CompositionLocal this_$iv21116 = DinoAppKt.getLocalBody();
                                ComposerKt.sourceInformationMarkerStart($composer114, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                                Object objConsume21116 = $composer114.consume(this_$iv21116);
                                ComposerKt.sourceInformationMarkerEnd($composer114);
                                TextKt.Text--4IGK_g(strDonacionesScreen$lambda$113, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(8), 0.0f, 0.0f, 13, (Object) null), jM319getHot0d7_KjU9, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume21116, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer114, 3120, 0, 130992);
                            }
                            $composer114.endReplaceGroup();
                            Modifier modifier$iv11115 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(14), 0.0f, 0.0f, 13, (Object) null);
                            Arrangement.Horizontal horizontalArrangement$iv7 = Arrangement.INSTANCE.getEnd();
                            ComposerKt.sourceInformationMarkerStart($composer114, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                            Alignment.Vertical verticalAlignment$iv19 = Alignment.Companion.getTop();
                            MeasurePolicy measurePolicy$iv11116 = RowKt.rowMeasurePolicy(horizontalArrangement$iv7, verticalAlignment$iv19, $composer114, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                            int $changed$iv$iv11115 = (54 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer114, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            compositeKeyHash$iv$iv18 = ComposablesKt.getCurrentCompositeKeyHash($composer114, 0);
                            CompositionLocalMap localMap$iv$iv11116 = $composer114.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv11116 = ComposedModifierKt.materializeModifier($composer114, modifier$iv11115);
                            factory$iv$iv$iv25 = ComposeUiNode.Companion.getConstructor();
                            int $changed$iv$iv$iv11115 = (($changed$iv$iv11115 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer114, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!($composer114.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer114.startReusableNode();
                            if ($composer114.getInserting()) {
                                $composer114.createNode(factory$iv$iv$iv25);
                            } else {
                                $composer114.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv14 = Updater.constructor-impl($composer114);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, measurePolicy$iv11116, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, localMap$iv$iv11116, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 block$iv$iv$iv11115 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv14.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv14.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv18))) {
                                $this$Layout_u24lambda_u240$iv$iv14.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv18));
                                $this$Layout_u24lambda_u240$iv$iv14.apply(Integer.valueOf(compositeKeyHash$iv$iv18), block$iv$iv$iv11115);
                            }
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, materialized$iv$iv11116, ComposeUiNode.Companion.getSetModifier());
                            int i312 = ($changed$iv$iv$iv11115 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer114, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                            RowScope rowScope13 = RowScopeInstance.INSTANCE;
                            int i313 = ((54 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer114, 2058516237, "C262@14964L27,262@14874L133,263@15028L1696:DonacionesScreen.kt#c0lho");
                            String amountCancel4 = donacionesTexts.getAmountCancel();
                            long jM318getCream0d7_KjU1111 = palette.m318getCream0d7_KjU();
                            Modifier modifier4 = Modifier.Companion;
                            boolean z4 = !DonacionesScreenKt.DonacionesScreen$lambda$16(mutableState16);
                            $composer114.startReplaceGroup(620594135);
                            ComposerKt.sourceInformation($composer114, "CC(remember):DonacionesScreen.kt#9igjgp");
                            value$iv15 = $composer114.rememberedValue();
                            if (value$iv15 == Composer.Companion.getEmpty()) {
                                mutableState13 = mutableState15;
                                value$iv15 = (Function0) new Function0<Unit>() { // from class: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$5$1$2$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m195invoke();
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m195invoke() {
                                        DonacionesScreenKt.DonacionesScreen$lambda$11(mutableState17, false);
                                        DonacionesScreenKt.DonacionesScreen$lambda$20(mutableState13, "");
                                    }
                                };
                                $composer114.updateRememberedValue(value$iv15);
                            } else {
                                mutableState13 = mutableState15;
                            }
                            $composer114.endReplaceGroup();
                            TextKt.Text--4IGK_g(amountCancel4, PaddingKt.padding-3ABfNKs(ClickableKt.clickable-XHw0xAI$default(modifier4, z4, (String) null, (Role) null, (Function0) value$iv15, 6, (Object) null), Dp.constructor-impl(10)), jM318getCream0d7_KjU1111, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer114, 0, 0, 131064);
                            final MutableState<String> mutableState110 = mutableState13;
                            final Context context7 = context2;
                            TextKt.Text--4IGK_g(donacionesTexts.getAmountGo(), PaddingKt.padding-VpY3zN4(ClickableKt.clickable-XHw0xAI$default(BackgroundKt.background$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(99))), Brush.Companion.horizontalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4294942641L)), Color.box-impl(ColorKt.Color(4294929288L)), Color.box-impl(ColorKt.Color(4294352973L))}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), !DonacionesScreenKt.DonacionesScreen$lambda$16(mutableState16), (String) null, (Role) null, new Function0<Unit>() { // from class: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$5$1$2$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                public /* bridge */ /* synthetic */ Object invoke() throws IOException {
                                    m196invoke();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m196invoke() throws IOException {
                                    int valor = DonateClient.INSTANCE.pesos(DonacionesScreenKt.DonacionesScreen$lambda$13(mutableState14));
                                    if (valor < 2000) {
                                        DonacionesScreenKt.DonacionesScreen$lambda$20(mutableState110, donacionesTexts.getAmountMin());
                                        return;
                                    }
                                    DonacionesScreenKt.DonacionesScreen$lambda$17(mutableState16, true);
                                    DonacionesScreenKt.DonacionesScreen$lambda$20(mutableState110, "");
                                    BuildersKt.launch$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(donacionesTexts, context7, valor, mutableState16, mutableState110, mutableState17, mutableState18, mutableState19, null), 3, (Object) null);
                                }

                                /* JADX INFO: renamed from: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$5$1$2$2$1, reason: invalid class name */
                                /* JADX INFO: compiled from: DonacionesScreen.kt */
                                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                                @DebugMetadata(c = "com.dino.prueba.DonacionesScreenKt$DonacionesScreen$5$1$2$2$1", f = "DonacionesScreen.kt", i = {}, l = {280}, m = "invokeSuspend", n = {}, s = {})
                                static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                    final /* synthetic */ MutableState<Boolean> $ask$delegate;
                                    final /* synthetic */ MutableState<Boolean> $busy$delegate;
                                    final /* synthetic */ MutableState<Boolean> $comentado$delegate;
                                    final /* synthetic */ Context $context;
                                    final /* synthetic */ MutableState<String> $error$delegate;
                                    final /* synthetic */ MutableState<String> $estado$delegate;
                                    final /* synthetic */ DonacionesTexts $t;
                                    final /* synthetic */ int $valor;
                                    int label;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    AnonymousClass1(DonacionesTexts donacionesTexts, Context context, int i, MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, MutableState<String> mutableState4, MutableState<Boolean> mutableState5, Continuation<? super AnonymousClass1> continuation) {
                                        super(2, continuation);
                                        this.$t = donacionesTexts;
                                        this.$context = context;
                                        this.$valor = i;
                                        this.$busy$delegate = mutableState;
                                        this.$error$delegate = mutableState2;
                                        this.$ask$delegate = mutableState3;
                                        this.$estado$delegate = mutableState4;
                                        this.$comentado$delegate = mutableState5;
                                    }

                                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                        return new AnonymousClass1(this.$t, this.$context, this.$valor, this.$busy$delegate, this.$error$delegate, this.$ask$delegate, this.$estado$delegate, this.$comentado$delegate, continuation);
                                    }

                                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                                    }

                                    public final Object invokeSuspend(Object $result) {
                                        AnonymousClass1 anonymousClass1;
                                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        switch (this.label) {
                                            case 0:
                                                ResultKt.throwOnFailure($result);
                                                anonymousClass1 = this;
                                                anonymousClass1.label = 1;
                                                Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new DonacionesScreenKt$DonacionesScreen$5$1$2$2$1$data$1(anonymousClass1.$context, anonymousClass1.$valor, null), (Continuation) anonymousClass1);
                                                if (objWithContext == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                                $result = objWithContext;
                                                break;
                                            case 1:
                                                ResultKt.throwOnFailure($result);
                                                anonymousClass1 = this;
                                                break;
                                            default:
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                        DonateClient.Estado data = (DonateClient.Estado) $result;
                                        DonacionesScreenKt.DonacionesScreen$lambda$17(anonymousClass1.$busy$delegate, false);
                                        if (!data.getOk() || kotlin.text.StringsKt.isBlank(data.getUrl())) {
                                            DonacionesScreenKt.DonacionesScreen$lambda$20(anonymousClass1.$error$delegate, Intrinsics.areEqual(data.getError(), "minimo") ? anonymousClass1.$t.getAmountMin() : anonymousClass1.$t.getErrGeneral());
                                        } else {
                                            DonacionesScreenKt.DonacionesScreen$lambda$11(anonymousClass1.$ask$delegate, false);
                                            anonymousClass1.$estado$delegate.setValue("pendiente");
                                            DonacionesScreenKt.DonacionesScreen$lambda$8(anonymousClass1.$comentado$delegate, false);
                                            StoreClient.INSTANCE.abrir(anonymousClass1.$context, data.getUrl());
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }
                            }, 6, (Object) null), Dp.constructor-impl(14), Dp.constructor-impl(10)), ColorKt.Color(4281009936L), 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer114, 196992, 0, 131032);
                            ComposerKt.sourceInformationMarkerEnd($composer114);
                            ComposerKt.sourceInformationMarkerEnd($composer114);
                            $composer114.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer114);
                            ComposerKt.sourceInformationMarkerEnd($composer114);
                            ComposerKt.sourceInformationMarkerEnd($composer114);
                            ComposerKt.sourceInformationMarkerEnd($composer114);
                            ComposerKt.sourceInformationMarkerEnd($composer114);
                            $composer114.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer114);
                            ComposerKt.sourceInformationMarkerEnd($composer114);
                            ComposerKt.sourceInformationMarkerEnd($composer114);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                        context2 = context3;
                        $this$Layout_u24lambda_u240$iv$iv15.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv19));
                        $this$Layout_u24lambda_u240$iv$iv15.apply(Integer.valueOf(compositeKeyHash$iv$iv19), block$iv$iv$iv11114);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, materialized$iv$iv11115, ComposeUiNode.Companion.getSetModifier());
                        int i211110 = ($changed$iv$iv$iv11114 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer114, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        ColumnScope columnScope112 = ColumnScopeInstance.INSTANCE;
                        int i211111 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer114, -1614748108, "C256@14136L7,256@14068L128,257@14277L7,257@14213L147,258@14442L7,258@14377L91,259@14547L34,259@14485L96,261@14761L1981:DonacionesScreen.kt#c0lho");
                        String amountTitle5 = donacionesTexts.getAmountTitle();
                        long jM318getCream0d7_KjU1112 = palette.m318getCream0d7_KjU();
                        CompositionLocal this_$iv21117 = DinoAppKt.getLocalDisplay();
                        ComposerKt.sourceInformationMarkerStart($composer114, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        Object objConsume21117 = $composer114.consume(this_$iv21117);
                        ComposerKt.sourceInformationMarkerEnd($composer114);
                        TextKt.Text--4IGK_g(amountTitle5, (Modifier) null, jM318getCream0d7_KjU1112, TextUnitKt.getSp(20), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume21117, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer114, 199680, 0, 130962);
                        String amountHint5 = donacionesTexts.getAmountHint();
                        long jM321getMuted0d7_KjU112 = palette.m321getMuted0d7_KjU();
                        CompositionLocal this_$iv21118 = DinoAppKt.getLocalBody();
                        ComposerKt.sourceInformationMarkerStart($composer114, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        Object objConsume21118 = $composer114.consume(this_$iv21118);
                        ComposerKt.sourceInformationMarkerEnd($composer114);
                        TextKt.Text--4IGK_g(amountHint5, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(6), 0.0f, Dp.constructor-impl(10), 5, (Object) null), jM321getMuted0d7_KjU112, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume21118, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer114, 3120, 0, 130992);
                        String amountLabel5 = donacionesTexts.getAmountLabel();
                        long jM318getCream0d7_KjU1113 = palette.m318getCream0d7_KjU();
                        CompositionLocal this_$iv21119 = DinoAppKt.getLocalBody();
                        ComposerKt.sourceInformationMarkerStart($composer114, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        Object objConsume21119 = $composer114.consume(this_$iv21119);
                        ComposerKt.sourceInformationMarkerEnd($composer114);
                        TextKt.Text--4IGK_g(amountLabel5, (Modifier) null, jM318getCream0d7_KjU1113, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume21119, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer114, 3072, 0, 130994);
                        String strDonacionesScreen$lambda$17 = DonacionesScreenKt.DonacionesScreen$lambda$13(mutableState14);
                        int i314 = KeyboardType.Companion.getNumber-PjHm6EE();
                        $composer114.startReplaceGroup(-329170625);
                        ComposerKt.sourceInformation($composer114, "CC(remember):DonacionesScreen.kt#9igjgp");
                        value$iv14 = $composer114.rememberedValue();
                        if (value$iv14 == Composer.Companion.getEmpty()) {
                            value$iv14 = (Function1) new Function1<String, Unit>() { // from class: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$5$1$1$1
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
                                    mutableState14.setValue(DonateClient.INSTANCE.miles(it));
                                }
                            };
                            $composer114.updateRememberedValue(value$iv14);
                        }
                        $composer114.endReplaceGroup();
                        DonacionesScreenKt.m190CampowNKB57c(palette, strDonacionesScreen$lambda$17, "2.000", 0.0f, i314, (Function1) value$iv14, $composer114, 221568, 8);
                        $composer114.startReplaceGroup(-329168881);
                        ComposerKt.sourceInformation($composer114, "260@14677L7,260@14622L122");
                        if (!kotlin.text.StringsKt.isBlank(DonacionesScreenKt.DonacionesScreen$lambda$19(mutableState15))) {
                            String strDonacionesScreen$lambda$114 = DonacionesScreenKt.DonacionesScreen$lambda$19(mutableState15);
                            long jM319getHot0d7_KjU10 = palette.m319getHot0d7_KjU();
                            CompositionLocal this_$iv211110 = DinoAppKt.getLocalBody();
                            ComposerKt.sourceInformationMarkerStart($composer114, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                            Object objConsume211110 = $composer114.consume(this_$iv211110);
                            ComposerKt.sourceInformationMarkerEnd($composer114);
                            TextKt.Text--4IGK_g(strDonacionesScreen$lambda$114, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(8), 0.0f, 0.0f, 13, (Object) null), jM319getHot0d7_KjU10, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume211110, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer114, 3120, 0, 130992);
                        }
                        $composer114.endReplaceGroup();
                        Modifier modifier$iv11116 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(14), 0.0f, 0.0f, 13, (Object) null);
                        Arrangement.Horizontal horizontalArrangement$iv8 = Arrangement.INSTANCE.getEnd();
                        ComposerKt.sourceInformationMarkerStart($composer114, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        Alignment.Vertical verticalAlignment$iv110 = Alignment.Companion.getTop();
                        MeasurePolicy measurePolicy$iv11117 = RowKt.rowMeasurePolicy(horizontalArrangement$iv8, verticalAlignment$iv110, $composer114, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                        int $changed$iv$iv11116 = (54 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer114, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv18 = ComposablesKt.getCurrentCompositeKeyHash($composer114, 0);
                        CompositionLocalMap localMap$iv$iv11117 = $composer114.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv11117 = ComposedModifierKt.materializeModifier($composer114, modifier$iv11116);
                        factory$iv$iv$iv25 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv11116 = (($changed$iv$iv11116 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer114, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!($composer114.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer114.startReusableNode();
                        if ($composer114.getInserting()) {
                            $composer114.createNode(factory$iv$iv$iv25);
                        } else {
                            $composer114.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv14 = Updater.constructor-impl($composer114);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, measurePolicy$iv11117, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, localMap$iv$iv11117, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv11116 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv14.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv14.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv18));
                        $this$Layout_u24lambda_u240$iv$iv14.apply(Integer.valueOf(compositeKeyHash$iv$iv18), block$iv$iv$iv11116);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, materialized$iv$iv11117, ComposeUiNode.Companion.getSetModifier());
                        int i315 = ($changed$iv$iv$iv11116 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer114, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        RowScope rowScope14 = RowScopeInstance.INSTANCE;
                        int i316 = ((54 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer114, 2058516237, "C262@14964L27,262@14874L133,263@15028L1696:DonacionesScreen.kt#c0lho");
                        String amountCancel5 = donacionesTexts.getAmountCancel();
                        long jM318getCream0d7_KjU1114 = palette.m318getCream0d7_KjU();
                        Modifier modifier5 = Modifier.Companion;
                        boolean z5 = !DonacionesScreenKt.DonacionesScreen$lambda$16(mutableState16);
                        $composer114.startReplaceGroup(620594135);
                        ComposerKt.sourceInformation($composer114, "CC(remember):DonacionesScreen.kt#9igjgp");
                        value$iv15 = $composer114.rememberedValue();
                        if (value$iv15 == Composer.Companion.getEmpty()) {
                            mutableState13 = mutableState15;
                            value$iv15 = (Function0) new Function0<Unit>() { // from class: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$5$1$2$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m195invoke();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m195invoke() {
                                    DonacionesScreenKt.DonacionesScreen$lambda$11(mutableState17, false);
                                    DonacionesScreenKt.DonacionesScreen$lambda$20(mutableState13, "");
                                }
                            };
                            $composer114.updateRememberedValue(value$iv15);
                        } else {
                            mutableState13 = mutableState15;
                        }
                        $composer114.endReplaceGroup();
                        TextKt.Text--4IGK_g(amountCancel5, PaddingKt.padding-3ABfNKs(ClickableKt.clickable-XHw0xAI$default(modifier5, z5, (String) null, (Role) null, (Function0) value$iv15, 6, (Object) null), Dp.constructor-impl(10)), jM318getCream0d7_KjU1114, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer114, 0, 0, 131064);
                        final MutableState<String> mutableState111 = mutableState13;
                        final Context context8 = context2;
                        TextKt.Text--4IGK_g(donacionesTexts.getAmountGo(), PaddingKt.padding-VpY3zN4(ClickableKt.clickable-XHw0xAI$default(BackgroundKt.background$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(99))), Brush.Companion.horizontalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4294942641L)), Color.box-impl(ColorKt.Color(4294929288L)), Color.box-impl(ColorKt.Color(4294352973L))}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), !DonacionesScreenKt.DonacionesScreen$lambda$16(mutableState16), (String) null, (Role) null, new Function0<Unit>() { // from class: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$5$1$2$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            public /* bridge */ /* synthetic */ Object invoke() throws IOException {
                                m196invoke();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m196invoke() throws IOException {
                                int valor = DonateClient.INSTANCE.pesos(DonacionesScreenKt.DonacionesScreen$lambda$13(mutableState14));
                                if (valor < 2000) {
                                    DonacionesScreenKt.DonacionesScreen$lambda$20(mutableState111, donacionesTexts.getAmountMin());
                                    return;
                                }
                                DonacionesScreenKt.DonacionesScreen$lambda$17(mutableState16, true);
                                DonacionesScreenKt.DonacionesScreen$lambda$20(mutableState111, "");
                                BuildersKt.launch$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(donacionesTexts, context8, valor, mutableState16, mutableState111, mutableState17, mutableState18, mutableState19, null), 3, (Object) null);
                            }

                            /* JADX INFO: renamed from: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$5$1$2$2$1, reason: invalid class name */
                            /* JADX INFO: compiled from: DonacionesScreen.kt */
                            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                            @DebugMetadata(c = "com.dino.prueba.DonacionesScreenKt$DonacionesScreen$5$1$2$2$1", f = "DonacionesScreen.kt", i = {}, l = {280}, m = "invokeSuspend", n = {}, s = {})
                            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                final /* synthetic */ MutableState<Boolean> $ask$delegate;
                                final /* synthetic */ MutableState<Boolean> $busy$delegate;
                                final /* synthetic */ MutableState<Boolean> $comentado$delegate;
                                final /* synthetic */ Context $context;
                                final /* synthetic */ MutableState<String> $error$delegate;
                                final /* synthetic */ MutableState<String> $estado$delegate;
                                final /* synthetic */ DonacionesTexts $t;
                                final /* synthetic */ int $valor;
                                int label;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                AnonymousClass1(DonacionesTexts donacionesTexts, Context context, int i, MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, MutableState<String> mutableState4, MutableState<Boolean> mutableState5, Continuation<? super AnonymousClass1> continuation) {
                                    super(2, continuation);
                                    this.$t = donacionesTexts;
                                    this.$context = context;
                                    this.$valor = i;
                                    this.$busy$delegate = mutableState;
                                    this.$error$delegate = mutableState2;
                                    this.$ask$delegate = mutableState3;
                                    this.$estado$delegate = mutableState4;
                                    this.$comentado$delegate = mutableState5;
                                }

                                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                    return new AnonymousClass1(this.$t, this.$context, this.$valor, this.$busy$delegate, this.$error$delegate, this.$ask$delegate, this.$estado$delegate, this.$comentado$delegate, continuation);
                                }

                                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                    return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                                }

                                public final Object invokeSuspend(Object $result) {
                                    AnonymousClass1 anonymousClass1;
                                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    switch (this.label) {
                                        case 0:
                                            ResultKt.throwOnFailure($result);
                                            anonymousClass1 = this;
                                            anonymousClass1.label = 1;
                                            Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new DonacionesScreenKt$DonacionesScreen$5$1$2$2$1$data$1(anonymousClass1.$context, anonymousClass1.$valor, null), (Continuation) anonymousClass1);
                                            if (objWithContext == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            $result = objWithContext;
                                            break;
                                        case 1:
                                            ResultKt.throwOnFailure($result);
                                            anonymousClass1 = this;
                                            break;
                                        default:
                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    DonateClient.Estado data = (DonateClient.Estado) $result;
                                    DonacionesScreenKt.DonacionesScreen$lambda$17(anonymousClass1.$busy$delegate, false);
                                    if (!data.getOk() || kotlin.text.StringsKt.isBlank(data.getUrl())) {
                                        DonacionesScreenKt.DonacionesScreen$lambda$20(anonymousClass1.$error$delegate, Intrinsics.areEqual(data.getError(), "minimo") ? anonymousClass1.$t.getAmountMin() : anonymousClass1.$t.getErrGeneral());
                                    } else {
                                        DonacionesScreenKt.DonacionesScreen$lambda$11(anonymousClass1.$ask$delegate, false);
                                        anonymousClass1.$estado$delegate.setValue("pendiente");
                                        DonacionesScreenKt.DonacionesScreen$lambda$8(anonymousClass1.$comentado$delegate, false);
                                        StoreClient.INSTANCE.abrir(anonymousClass1.$context, data.getUrl());
                                    }
                                    return Unit.INSTANCE;
                                }
                            }
                        }, 6, (Object) null), Dp.constructor-impl(14), Dp.constructor-impl(10)), ColorKt.Color(4281009936L), 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer114, 196992, 0, 131032);
                        ComposerKt.sourceInformationMarkerEnd($composer114);
                        ComposerKt.sourceInformationMarkerEnd($composer114);
                        $composer114.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer114);
                        ComposerKt.sourceInformationMarkerEnd($composer114);
                        ComposerKt.sourceInformationMarkerEnd($composer114);
                        ComposerKt.sourceInformationMarkerEnd($composer114);
                        ComposerKt.sourceInformationMarkerEnd($composer114);
                        $composer114.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer114);
                        ComposerKt.sourceInformationMarkerEnd($composer114);
                        ComposerKt.sourceInformationMarkerEnd($composer114);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer5, 54), $composer5, 390, 2);
            } else {
                $composer5 = $composer7;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer5.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.dino.prueba.DonacionesScreenKt.DonacionesScreen.6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj3, Object obj4) throws JSONException {
                    invoke((Composer) obj3, ((Number) obj4).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer, int i40) throws JSONException {
                    DonacionesScreenKt.DonacionesScreen(colors, lang, function0, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1));
                }
            });
        }
    }

    private static final List<DonateClient.Voice> DonacionesScreen$lambda$1(MutableState<List<DonateClient.Voice>> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (List) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String DonacionesScreen$lambda$4(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    private static final boolean DonacionesScreen$lambda$7(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DonacionesScreen$lambda$8(MutableState<Boolean> mutableState, boolean value) {
        Object value$iv = Boolean.valueOf(value);
        mutableState.setValue(value$iv);
    }

    private static final boolean DonacionesScreen$lambda$10(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DonacionesScreen$lambda$11(MutableState<Boolean> mutableState, boolean value) {
        Object value$iv = Boolean.valueOf(value);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String DonacionesScreen$lambda$13(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean DonacionesScreen$lambda$16(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DonacionesScreen$lambda$17(MutableState<Boolean> mutableState, boolean value) {
        Object value$iv = Boolean.valueOf(value);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String DonacionesScreen$lambda$19(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DonacionesScreen$lambda$20(MutableState<String> mutableState, String value) {
        mutableState.setValue(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String DonacionesScreen$lambda$22(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String DonacionesScreen$lambda$25(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DonacionesScreen$apply(MutableState<List<DonateClient.Voice>> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, DonateClient.Estado data) {
        boolean z = true;
        if ((!data.getComentarios().isEmpty()) || data.getOk()) {
            mutableState.setValue(data.getComentarios());
        }
        if (!kotlin.text.StringsKt.isBlank(data.getEstado())) {
            mutableState2.setValue(data.getEstado());
        }
        if (!data.getComentado() && !Intrinsics.areEqual(data.getEstado(), "comentado")) {
            z = false;
        }
        DonacionesScreen$lambda$8(mutableState3, z);
    }

    /* JADX INFO: renamed from: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$1, reason: invalid class name */
    /* JADX INFO: compiled from: DonacionesScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.dino.prueba.DonacionesScreenKt$DonacionesScreen$1", f = "DonacionesScreen.kt", i = {}, l = {81}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MutableState<Boolean> $comentado$delegate;
        final /* synthetic */ Context $context;
        final /* synthetic */ MutableState<String> $error$delegate;
        final /* synthetic */ MutableState<String> $estado$delegate;
        final /* synthetic */ DonacionesTexts $t;
        final /* synthetic */ MutableState<List<DonateClient.Voice>> $voices$delegate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(DonacionesTexts donacionesTexts, Context context, MutableState<List<DonateClient.Voice>> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, MutableState<String> mutableState4, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$t = donacionesTexts;
            this.$context = context;
            this.$voices$delegate = mutableState;
            this.$estado$delegate = mutableState2;
            this.$comentado$delegate = mutableState3;
            this.$error$delegate = mutableState4;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$t, this.$context, this.$voices$delegate, this.$estado$delegate, this.$comentado$delegate, this.$error$delegate, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            AnonymousClass1 anonymousClass1;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    anonymousClass1 = this;
                    anonymousClass1.label = 1;
                    Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new DonacionesScreenKt$DonacionesScreen$1$data$1(anonymousClass1.$context, null), (Continuation) anonymousClass1);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objWithContext;
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    anonymousClass1 = this;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            DonateClient.Estado data = (DonateClient.Estado) $result;
            DonacionesScreenKt.DonacionesScreen$apply(anonymousClass1.$voices$delegate, anonymousClass1.$estado$delegate, anonymousClass1.$comentado$delegate, data);
            if (!data.getOk() && data.getComentarios().isEmpty()) {
                DonacionesScreenKt.DonacionesScreen$lambda$20(anonymousClass1.$error$delegate, anonymousClass1.$t.getLoadFail());
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.dino.prueba.DonacionesScreenKt$DonacionesScreen$2, reason: invalid class name */
    /* JADX INFO: compiled from: DonacionesScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.dino.prueba.DonacionesScreenKt$DonacionesScreen$2", f = "DonacionesScreen.kt", i = {}, l = {89, 90}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MutableState<Boolean> $comentado$delegate;
        final /* synthetic */ Context $context;
        final /* synthetic */ MutableState<String> $estado$delegate;
        final /* synthetic */ MutableState<List<DonateClient.Voice>> $voices$delegate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(MutableState<String> mutableState, Context context, MutableState<List<DonateClient.Voice>> mutableState2, MutableState<Boolean> mutableState3, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$estado$delegate = mutableState;
            this.$context = context;
            this.$voices$delegate = mutableState2;
            this.$comentado$delegate = mutableState3;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$estado$delegate, this.$context, this.$voices$delegate, this.$comentado$delegate, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0042 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:17:0x005f A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:18:0x0060  */
        /* JADX WARN: Code duplicated, block: B:21:0x007a  */
        /* JADX WARN: Code duplicated, block: B:23:0x007d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0060 -> B:19:0x0065). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r8.label
                java.lang.String r2 = "pendiente"
                switch(r1) {
                    case 0: goto L20;
                    case 1: goto L1b;
                    case 2: goto L13;
                    default: goto Lb;
                }
            Lb:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L13:
                r1 = r8
                kotlin.ResultKt.throwOnFailure(r9)
                r3 = r1
                r1 = r0
                r0 = r9
                goto L65
            L1b:
                r1 = r8
                kotlin.ResultKt.throwOnFailure(r9)
                goto L43
            L20:
                kotlin.ResultKt.throwOnFailure(r9)
                r1 = r8
                androidx.compose.runtime.MutableState<java.lang.String> r3 = r1.$estado$delegate
                java.lang.String r3 = com.dino.prueba.DonacionesScreenKt.access$DonacionesScreen$lambda$4(r3)
                boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r2)
                if (r3 != 0) goto L33
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L33:
                r3 = r1
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                r4 = 1
                r1.label = r4
                r4 = 10000(0x2710, double:4.9407E-320)
                java.lang.Object r3 = kotlinx.coroutines.DelayKt.delay(r4, r3)
                if (r3 != r0) goto L43
                return r0
            L43:
                kotlinx.coroutines.CoroutineDispatcher r3 = kotlinx.coroutines.Dispatchers.getIO()
                kotlin.coroutines.CoroutineContext r3 = (kotlin.coroutines.CoroutineContext) r3
                com.dino.prueba.DonacionesScreenKt$DonacionesScreen$2$data$1 r4 = new com.dino.prueba.DonacionesScreenKt$DonacionesScreen$2$data$1
                android.content.Context r5 = r1.$context
                r6 = 0
                r4.<init>(r5, r6)
                kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
                r5 = r1
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                r6 = 2
                r1.label = r6
                java.lang.Object r3 = kotlinx.coroutines.BuildersKt.withContext(r3, r4, r5)
                if (r3 != r0) goto L60
                return r0
            L60:
                r7 = r0
                r0 = r9
                r9 = r3
                r3 = r1
                r1 = r7
            L65:
                com.dino.prueba.DonateClient$Estado r9 = (com.dino.prueba.DonateClient.Estado) r9
                androidx.compose.runtime.MutableState<java.util.List<com.dino.prueba.DonateClient$Voice>> r4 = r3.$voices$delegate
                androidx.compose.runtime.MutableState<java.lang.String> r5 = r3.$estado$delegate
                androidx.compose.runtime.MutableState<java.lang.Boolean> r6 = r3.$comentado$delegate
                com.dino.prueba.DonacionesScreenKt.access$DonacionesScreen$apply(r4, r5, r6, r9)
                java.lang.String r4 = r9.getEstado()
                boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r2)
                if (r4 != 0) goto L7d
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            L7d:
                r9 = r0
                r0 = r1
                r1 = r3
                goto L33
            */
            throw new UnsupportedOperationException("Method not decompiled: com.dino.prueba.DonacionesScreenKt.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:102:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:99:0x026e  */
    /* JADX INFO: renamed from: Campo-wNKB57c, reason: not valid java name */
    public static final void m190CampowNKB57c(final Palette colors, final String value, final String hint, float height, int keyboard, final Function1<? super String, Unit> function1, Composer $composer, final int $changed, final int i) {
        float f;
        int i2;
        int keyboard2;
        CompositionLocalMap localMap$iv$iv;
        float height2;
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(-1961924540);
        ComposerKt.sourceInformation($composer3, "C(Campo)P(!1,5,2,1:c#ui.unit.Dp,3:c#ui.text.input.KeyboardType)301@16975L756:DonacionesScreen.kt#c0lho");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 14) == 0) {
            $dirty |= $composer3.changed(colors) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 112) == 0) {
            $dirty |= $composer3.changed(value) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 896) == 0) {
            $dirty |= $composer3.changed(hint) ? 256 : 128;
        }
        int i3 = i & 8;
        if (i3 != 0) {
            $dirty |= 3072;
            f = height;
        } else if (($changed & 7168) == 0) {
            f = height;
            $dirty |= $composer3.changed(f) ? 2048 : 1024;
        } else {
            f = height;
        }
        int i4 = i & 16;
        if (i4 != 0) {
            $dirty |= 24576;
            i2 = keyboard;
        } else if ((57344 & $changed) == 0) {
            i2 = keyboard;
            $dirty |= $composer3.changed(i2) ? 16384 : 8192;
        } else {
            i2 = keyboard;
        }
        if ((i & 32) != 0) {
            $dirty |= 196608;
        } else if ((458752 & $changed) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 131072 : 65536;
        }
        int $dirty2 = $dirty;
        if ((374491 & $dirty2) == 74898 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            height2 = f;
            keyboard2 = i2;
            $composer2 = $composer3;
        } else {
            float height3 = i3 != 0 ? Dp.constructor-impl(46) : f;
            keyboard2 = i4 != 0 ? KeyboardType.Companion.getText-PjHm6EE() : i2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1961924540, $dirty2, -1, "com.dino.prueba.Campo (DonacionesScreen.kt:300)");
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(6), 0.0f, 0.0f, 13, (Object) null), height3), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(14))), colors.m320getInk0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(12), Dp.constructor-impl(10));
            ComposerKt.sourceInformationMarkerStart($composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
            CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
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
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                localMap$iv$iv = localMap$iv$iv2;
            } else {
                localMap$iv$iv = localMap$iv$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i5 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                int i6 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 2136986902, "C314@17515L7,311@17355L370:DonacionesScreen.kt#c0lho");
                $composer3.startReplaceGroup(-208159982);
                ComposerKt.sourceInformation($composer3, "310@17320L7,310@17264L82");
                if (kotlin.text.StringsKt.isBlank(value)) {
                    long jM321getMuted0d7_KjU = colors.m321getMuted0d7_KjU();
                    CompositionLocal this_$iv = DinoAppKt.getLocalBody();
                    ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume = $composer3.consume(this_$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    TextKt.Text--4IGK_g(hint, (Modifier) null, jM321getMuted0d7_KjU, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, (($dirty2 >> 6) & 14) | 3072, 0, 130994);
                }
                $composer3.endReplaceGroup();
                long jM318getCream0d7_KjU = colors.m318getCream0d7_KjU();
                CompositionLocal this_$iv2 = DinoAppKt.getLocalBody();
                ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume2 = $composer3.consume(this_$iv2);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                height2 = height3;
                $composer2 = $composer3;
                BasicTextFieldKt.BasicTextField(value, function1, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), false, false, new TextStyle(jM318getCream0d7_KjU, TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) objConsume2, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777180, (DefaultConstructorMarker) null), new KeyboardOptions(0, (Boolean) null, keyboard2, 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null), (KeyboardActions) null, false, 0, 0, (VisualTransformation) null, (Function1) null, (MutableInteractionSource) null, new SolidColor(colors.m317getAccent0d7_KjU(), (DefaultConstructorMarker) null), (Function3) null, $composer3, (($dirty2 >> 3) & 14) | 384 | (($dirty2 >> 12) & 112), 0, 49048);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i7 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
            int i8 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 2136986902, "C314@17515L7,311@17355L370:DonacionesScreen.kt#c0lho");
            $composer3.startReplaceGroup(-208159982);
            ComposerKt.sourceInformation($composer3, "310@17320L7,310@17264L82");
            if (kotlin.text.StringsKt.isBlank(value)) {
                long jM321getMuted0d7_KjU2 = colors.m321getMuted0d7_KjU();
                CompositionLocal this_$iv3 = DinoAppKt.getLocalBody();
                ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume3 = $composer3.consume(this_$iv3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                TextKt.Text--4IGK_g(hint, (Modifier) null, jM321getMuted0d7_KjU2, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume3, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, (($dirty2 >> 6) & 14) | 3072, 0, 130994);
            }
            $composer3.endReplaceGroup();
            long jM318getCream0d7_KjU2 = colors.m318getCream0d7_KjU();
            CompositionLocal this_$iv4 = DinoAppKt.getLocalBody();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume4 = $composer3.consume(this_$iv4);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            height2 = height3;
            $composer2 = $composer3;
            BasicTextFieldKt.BasicTextField(value, function1, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), false, false, new TextStyle(jM318getCream0d7_KjU2, TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) objConsume4, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777180, (DefaultConstructorMarker) null), new KeyboardOptions(0, (Boolean) null, keyboard2, 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null), (KeyboardActions) null, false, 0, 0, (VisualTransformation) null, (Function1) null, (MutableInteractionSource) null, new SolidColor(colors.m317getAccent0d7_KjU(), (DefaultConstructorMarker) null), (Function3) null, $composer3, (($dirty2 >> 3) & 14) | 384 | (($dirty2 >> 12) & 112), 0, 49048);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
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
            final float f2 = height2;
            final int i9 = keyboard2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.dino.prueba.DonacionesScreenKt$Campo$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer, int i10) {
                    DonacionesScreenKt.m190CampowNKB57c(colors, value, hint, f2, i9, function1, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1), i);
                }
            });
        }
    }
}
