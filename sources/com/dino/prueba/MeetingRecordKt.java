package com.dino.prueba;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.InfiniteRepeatableSpec;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.InfiniteTransitionKt;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.CloseKt;
import androidx.compose.material.icons.rounded.StopKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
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
import androidx.compose.ui.draw.ScaleKt;
import androidx.compose.ui.geometry.CornerRadiusKt;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.PathEffect;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.DrawTransform;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.window.AndroidDialog_androidKt;
import androidx.compose.ui.window.DialogProperties;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: MeetingRecord.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\u001a-\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0003¢\u0006\u0002\u0010\u000f\u001a+\u0010\u0010\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u0013H\u0007¢\u0006\u0002\u0010\u0014\u001a\u001d\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000eH\u0007¢\u0006\u0002\u0010\u0019\u001a>\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0013H\u0007ø\u0001\u0000¢\u0006\u0004\b!\u0010\"\u001a9\u0010#\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u000b2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00070\u00132\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00070\u0013H\u0007¢\u0006\u0002\u0010&\u001a\r\u0010'\u001a\u00020\u0007H\u0003¢\u0006\u0002\u0010(\u001a\r\u0010)\u001a\u00020*H\u0007¢\u0006\u0002\u0010+\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0005\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006,²\u0006\n\u0010-\u001a\u00020*X\u008a\u008e\u0002²\u0006\n\u0010.\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u0010/\u001a\u00020\u0017X\u008a\u0084\u0002²\u0006\n\u00100\u001a\u00020\u0017X\u008a\u0084\u0002²\u0006\n\u00101\u001a\u00020\u0017X\u008a\u0084\u0002²\u0006\n\u00102\u001a\u00020\u0017X\u008a\u0084\u0002²\u0006\n\u00103\u001a\u00020\u0017X\u008a\u0084\u0002"}, d2 = {"PenGold", "Landroidx/compose/ui/graphics/Color;", "J", "RecInk", "RecRed", "RecSoft", "MeetStat", "", "colors", "Lcom/dino/prueba/Palette;", "value", "", "label", "on", "", "(Lcom/dino/prueba/Palette;Ljava/lang/String;Ljava/lang/String;ZLandroidx/compose/runtime/Composer;I)V", "MeetingCompactBar", "lang", "onOpen", "Lkotlin/Function0;", "(Lcom/dino/prueba/Palette;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "MeetingLevel", "level", "", "summing", "(FZLandroidx/compose/runtime/Composer;I)V", "MeetingNotebook", "writing", "size", "Landroidx/compose/ui/unit/Dp;", "count", "", "onClick", "MeetingNotebook-DzVHIIc", "(ZFILkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "MeetingRecordScreen", "onClose", "onStop", "(Lcom/dino/prueba/Palette;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "RecDot", "(Landroidx/compose/runtime/Composer;I)V", "rememberMeetingShot", "Lcom/dino/prueba/MeetingNotes$Shot;", "(Landroidx/compose/runtime/Composer;I)Lcom/dino/prueba/MeetingNotes$Shot;", "app_debug", "shot", "banner", "glow", "draw", "pen", "scale", "wave"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class MeetingRecordKt {
    private static final long RecRed = ColorKt.Color(4294921566L);
    private static final long RecSoft = ColorKt.Color(4294941347L);
    private static final long RecInk = ColorKt.Color(4290919242L);
    private static final long PenGold = ColorKt.Color(4294956906L);

    public static final MeetingNotes.Shot rememberMeetingShot(Composer $composer, int $changed) {
        Object value$iv;
        Object value$iv2;
        $composer.startReplaceGroup(979148926);
        ComposerKt.sourceInformation($composer, "C(rememberMeetingShot)77@3438L48,78@3512L101,78@3491L122:MeetingRecord.kt#c0lho");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(979148926, $changed, -1, "com.dino.prueba.rememberMeetingShot (MeetingRecord.kt:76)");
        }
        $composer.startReplaceGroup(2123286358);
        ComposerKt.sourceInformation($composer, "CC(remember):MeetingRecord.kt#9igjgp");
        Object it$iv = $composer.rememberedValue();
        if (it$iv == Composer.Companion.getEmpty()) {
            value$iv = SnapshotStateKt.mutableStateOf$default(MeetingNotes.INSTANCE.shot(), (SnapshotMutationPolicy) null, 2, (Object) null);
            $composer.updateRememberedValue(value$iv);
        } else {
            value$iv = it$iv;
        }
        MutableState shot$delegate = (MutableState) value$iv;
        $composer.endReplaceGroup();
        Unit unit = Unit.INSTANCE;
        $composer.startReplaceGroup(2123288779);
        ComposerKt.sourceInformation($composer, "CC(remember):MeetingRecord.kt#9igjgp");
        Object it$iv2 = $composer.rememberedValue();
        if (it$iv2 == Composer.Companion.getEmpty()) {
            value$iv2 = new MeetingRecordKt$rememberMeetingShot$1$1(shot$delegate, null);
            $composer.updateRememberedValue(value$iv2);
        } else {
            value$iv2 = it$iv2;
        }
        $composer.endReplaceGroup();
        EffectsKt.LaunchedEffect(unit, (Function2) value$iv2, $composer, 70);
        MeetingNotes.Shot shotRememberMeetingShot$lambda$1 = rememberMeetingShot$lambda$1(shot$delegate);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return shotRememberMeetingShot$lambda$1;
    }

    private static final MeetingNotes.Shot rememberMeetingShot$lambda$1(MutableState<MeetingNotes.Shot> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (MeetingNotes.Shot) $this$getValue$iv.getValue();
    }

    public static final void MeetingRecordScreen(final Palette colors, final String lang, final Function0<Unit> function0, final Function0<Unit> function1, Composer $composer, final int $changed) {
        Object value$iv;
        Composer $composer2;
        Intrinsics.checkNotNullParameter(colors, "colors");
        Intrinsics.checkNotNullParameter(lang, "lang");
        Intrinsics.checkNotNullParameter(function0, "onClose");
        Intrinsics.checkNotNullParameter(function1, "onStop");
        Composer $composer3 = $composer.startRestartGroup(798583774);
        ComposerKt.sourceInformation($composer3, "C(MeetingRecordScreen)96@3850L21,97@3887L23,98@3929L31,99@3965L284,106@4254L126,111@4556L134,117@4847L8360,114@4695L8512:MeetingRecord.kt#c0lho");
        int $dirty = $changed;
        if (($changed & 14) == 0) {
            $dirty |= $composer3.changed(colors) ? 4 : 2;
        }
        if (($changed & 112) == 0) {
            $dirty |= $composer3.changed(lang) ? 32 : 16;
        }
        if (($changed & 896) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 256 : 128;
        }
        if (($changed & 7168) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 5851) != 1170 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(798583774, $dirty2, -1, "com.dino.prueba.MeetingRecordScreen (MeetingRecord.kt:93)");
            }
            final NotesTexts notes = NotesTexts.INSTANCE.of(lang);
            final MeetingTexts copy = MeetingTexts.INSTANCE.of(lang);
            final MeetingNotes.Shot shot = rememberMeetingShot($composer3, 0);
            final LazyListState list = LazyListStateKt.rememberLazyListState(0, 0, $composer3, 0, 3);
            $composer3.startReplaceGroup(1210266485);
            ComposerKt.sourceInformation($composer3, "CC(remember):MeetingRecord.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                value$iv = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            final MutableState banner$delegate = (MutableState) value$iv;
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(Long.valueOf(shot.getNotedStamp()), new C01361(shot, copy, banner$delegate, null), $composer3, 64);
            EffectsKt.LaunchedEffect(Integer.valueOf(shot.getPoints().size()), new C01372(shot, list, null), $composer3, 64);
            final boolean summing = Intrinsics.areEqual(shot.getPhase(), "resumiendo");
            final List liveLines = CollectionsKt.plus(shot.getLines(), kotlin.text.StringsKt.isBlank(shot.getPartial()) ^ true ? CollectionsKt.listOf(new MeetingNotes.Point("", shot.getPartial())) : CollectionsKt.emptyList());
            EffectsKt.LaunchedEffect(Integer.valueOf(liveLines.size()), shot.getPartial(), new C01383(liveLines, list, null), $composer3, 512);
            $composer2 = $composer3;
            AndroidDialog_androidKt.Dialog(function0, new DialogProperties(false, true, false, 1, (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(-1688013835, true, new Function2<Composer, Integer, Unit>() { // from class: com.dino.prueba.MeetingRecordKt.MeetingRecordScreen.4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Code duplicated, block: B:169:0x0d06  */
                /* JADX WARN: Code duplicated, block: B:170:0x0d09  */
                /* JADX WARN: Code duplicated, block: B:173:0x0e9d  */
                /* JADX WARN: Code duplicated, block: B:176:0x0ea9  */
                /* JADX WARN: Code duplicated, block: B:177:0x0eaf  */
                /* JADX WARN: Code duplicated, block: B:188:0x0f51  */
                /* JADX WARN: Code duplicated, block: B:190:0x0fe5  */
                /* JADX WARN: Code duplicated, block: B:193:0x0ff1  */
                /* JADX WARN: Code duplicated, block: B:194:0x0ff7  */
                /* JADX WARN: Code duplicated, block: B:204:0x1136  */
                /* JADX WARN: Code duplicated, block: B:207:0x1193  */
                /* JADX WARN: Code duplicated, block: B:208:0x1198  */
                /* JADX WARN: Code duplicated, block: B:211:0x123a  */
                /* JADX WARN: Code duplicated, block: B:214:? A[RETURN, SYNTHETIC] */
                public final void invoke(Composer $composer4, int $changed2) {
                    Function0 factory$iv$iv$iv;
                    Function0 factory$iv$iv$iv2;
                    Function0 factory$iv$iv$iv3;
                    Function0 factory$iv$iv$iv4;
                    Function0 factory$iv$iv$iv5;
                    Function0 factory$iv$iv$iv6;
                    Function0 factory$iv$iv$iv7;
                    CompositionLocalMap localMap$iv$iv;
                    boolean z;
                    int compositeKeyHash$iv$iv;
                    Function0 factory$iv$iv$iv8;
                    Function0 factory$iv$iv$iv9;
                    Composer $this$Layout_u24lambda_u240$iv$iv;
                    String listening;
                    int compositeKeyHash$iv$iv2;
                    Function0 factory$iv$iv$iv10;
                    Function0 factory$iv$iv$iv11;
                    Composer $this$Layout_u24lambda_u240$iv$iv2;
                    ComposerKt.sourceInformation($composer4, "C118@4857L8344:MeetingRecord.kt#c0lho");
                    if (($changed2 & 11) == 2 && $composer4.getSkipping()) {
                        $composer4.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1688013835, $changed2, -1, "com.dino.prueba.MeetingRecordScreen.<anonymous> (MeetingRecord.kt:118)");
                    }
                    Modifier modifier$iv = ClickableKt.clickable-XHw0xAI$default(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), ColorKt.Color(2566914048L), (Shape) null, 2, (Object) null), false, (String) null, (Role) null, function0, 7, (Object) null);
                    Alignment contentAlignment$iv = Alignment.Companion.getCenter();
                    final Palette palette = colors;
                    MeetingNotes.Shot shot2 = shot;
                    boolean z2 = summing;
                    MeetingTexts meetingTexts = copy;
                    Function0<Unit> function2 = function1;
                    Function0<Unit> function3 = function0;
                    NotesTexts notesTexts = notes;
                    final MutableState<String> mutableState = banner$delegate;
                    final List<MeetingNotes.Point> list2 = liveLines;
                    LazyListState lazyListState = list;
                    ComposerKt.sourceInformationMarkerStart($composer4, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                    int $changed$iv$iv = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer4, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer4, 0);
                    CompositionLocalMap localMap$iv$iv2 = $composer4.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer4, modifier$iv);
                    Function0 factory$iv$iv$iv12 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer4.startReusableNode();
                    if ($composer4.getInserting()) {
                        factory$iv$iv$iv = factory$iv$iv$iv12;
                        $composer4.createNode(factory$iv$iv$iv);
                    } else {
                        factory$iv$iv$iv = factory$iv$iv$iv12;
                        $composer4.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer4);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                    int i = ($changed$iv$iv$iv >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer4, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScope boxScope = BoxScopeInstance.INSTANCE;
                    int i2 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -761581119, "C125@5092L13,126@5118L8073:MeetingRecord.kt#c0lho");
                    boolean land = LayoutKt.isLandscape($composer4, 0);
                    Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-XHw0xAI$default(BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.widthIn-VpY3zN4$default(PaddingKt.padding-VpY3zN4(SizeKt.fillMaxHeight(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), land ? 0.94f : 0.92f), Dp.constructor-impl(14), land ? Dp.constructor-impl(10) : Dp.constructor-impl(28)), 0.0f, land ? Dp.constructor-impl(860) : Dp.constructor-impl(520), 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(28))), palette.m320getInk0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(1), ColorKt.Color(1442806406), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(28))), false, (String) null, (Role) null, new Function0<Unit>() { // from class: com.dino.prueba.MeetingRecordKt$MeetingRecordScreen$4$1$1
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m267invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m267invoke() {
                        }
                    }, 6, (Object) null), Dp.constructor-impl(16), Dp.constructor-impl(14));
                    ComposerKt.sourceInformationMarkerStart($composer4, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                    int $i$f$Column = ((0 >> 3) & 14) | ((0 >> 3) & 112);
                    MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer4, $i$f$Column);
                    int $changed$iv$iv2 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer4, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer4, 0);
                    CompositionLocalMap localMap$iv$iv3 = $composer4.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer4, modifier$iv2);
                    Function0 factory$iv$iv$iv13 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer4.startReusableNode();
                    if ($composer4.getInserting()) {
                        factory$iv$iv$iv2 = factory$iv$iv$iv13;
                        $composer4.createNode(factory$iv$iv$iv2);
                    } else {
                        factory$iv$iv$iv2 = factory$iv$iv$iv13;
                        $composer4.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer4);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv2);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                    int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer4, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    int $changed3 = ((0 >> 6) & 112) | 6;
                    ColumnScope $this$invoke_u24lambda_u2410_u24lambda_u249 = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer4, 1949437253, "C138@5742L2190,180@7949L108,181@8074L338,189@8651L726,185@8429L948,205@9460L7,205@9394L126,206@9537L3319,263@13036L7,260@12873L304:MeetingRecord.kt#c0lho");
                    Modifier modifier$iv3 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, 0.0f, 0.0f, Dp.constructor-impl(8), 7, (Object) null);
                    Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart($composer4, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer4, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                    int $changed$iv$iv3 = (390 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer4, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv5 = ComposablesKt.getCurrentCompositeKeyHash($composer4, 0);
                    CompositionLocalMap localMap$iv$iv4 = $composer4.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer4, modifier$iv3);
                    Function0 factory$iv$iv$iv14 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer4.startReusableNode();
                    if ($composer4.getInserting()) {
                        factory$iv$iv$iv3 = factory$iv$iv$iv14;
                        $composer4.createNode(factory$iv$iv$iv3);
                    } else {
                        factory$iv$iv$iv3 = factory$iv$iv$iv14;
                        $composer4.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer4);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv5.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                        $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                        $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), block$iv$iv$iv3);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                    int i4 = ($changed$iv$iv$iv3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer4, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    int i5 = ((390 >> 6) & 112) | 6;
                    RowScope $this$invoke_u24lambda_u2410_u24lambda_u249_u24lambda_u245 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer4, -847275574, "C142@5923L64,143@6008L1160,166@7189L338,172@7548L28,173@7597L317:MeetingRecord.kt#c0lho");
                    MeetingRecordKt.m266MeetingNotebookDzVHIIc(shot2.getWriting() || z2, Dp.constructor-impl(52), 0, null, $composer4, 48, 12);
                    Modifier modifier$iv4 = PaddingKt.padding-VpY3zN4$default(RowScope.weight$default($this$invoke_u24lambda_u2410_u24lambda_u249_u24lambda_u245, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(12), 0.0f, 2, (Object) null);
                    ComposerKt.sourceInformationMarkerStart($composer4, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                    int $i$f$Column2 = ((0 >> 3) & 14) | ((0 >> 3) & 112);
                    MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer4, $i$f$Column2);
                    int $changed$iv$iv4 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer4, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv6 = ComposablesKt.getCurrentCompositeKeyHash($composer4, 0);
                    CompositionLocalMap localMap$iv$iv5 = $composer4.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer4, modifier$iv4);
                    Function0 factory$iv$iv$iv15 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer4.startReusableNode();
                    if ($composer4.getInserting()) {
                        factory$iv$iv$iv4 = factory$iv$iv$iv15;
                        $composer4.createNode(factory$iv$iv$iv4);
                    } else {
                        factory$iv$iv$iv4 = factory$iv$iv$iv15;
                        $composer4.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.constructor-impl($composer4);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv6.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv6.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv6))) {
                        $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                        $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), block$iv$iv$iv4);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                    int i6 = ($changed$iv$iv$iv4 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer4, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                    int i7 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, 594643090, "C144@6090L635,160@6962L7,157@6750L396:MeetingRecord.kt#c0lho");
                    Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart($composer4, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    Modifier modifier$iv5 = Modifier.Companion;
                    Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv5 = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer4, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv7 = ComposablesKt.getCurrentCompositeKeyHash($composer4, 0);
                    CompositionLocalMap localMap$iv$iv6 = $composer4.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer4, modifier$iv5);
                    Function0 factory$iv$iv$iv16 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer4.startReusableNode();
                    if ($composer4.getInserting()) {
                        factory$iv$iv$iv5 = factory$iv$iv$iv16;
                        $composer4.createNode(factory$iv$iv$iv5);
                    } else {
                        factory$iv$iv$iv5 = factory$iv$iv$iv16;
                        $composer4.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv7 = Updater.constructor-impl($composer4);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv7.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv7.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv7))) {
                        $this$Layout_u24lambda_u240$iv$iv7.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv7));
                        $this$Layout_u24lambda_u240$iv$iv7.apply(Integer.valueOf(compositeKeyHash$iv$iv7), block$iv$iv$iv5);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
                    int i8 = ($changed$iv$iv$iv5 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer4, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScope rowScope = RowScopeInstance.INSTANCE;
                    int i9 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, 965154212, "C148@6369L7,145@6172L351:MeetingRecord.kt#c0lho");
                    String panelSumming = z2 ? meetingTexts.getPanelSumming() : meetingTexts.getRecording();
                    long j = MeetingRecordKt.RecSoft;
                    CompositionLocal this_$iv = DinoAppKt.getLocalDisplay();
                    ComposerKt.sourceInformationMarkerStart($composer4, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume = $composer4.consume(this_$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    TextKt.Text--4IGK_g(panelSumming, (Modifier) null, j, TextUnitKt.getSp(20), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer4, 200064, 0, 130962);
                    $composer4.startReplaceGroup(308240451);
                    ComposerKt.sourceInformation($composer4, "153@6600L28,154@6661L8");
                    if (!z2) {
                        SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer4, 6);
                        MeetingRecordKt.RecDot($composer4, 0);
                    }
                    $composer4.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    $composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    String strClock = MeetingNotes.INSTANCE.clock(shot2.getElapsed());
                    String title = shot2.getTitle();
                    if (kotlin.text.StringsKt.isBlank(title)) {
                        title = "Reunión";
                    }
                    String str = strClock + " · " + ((Object) title);
                    long jM321getMuted0d7_KjU = palette.m321getMuted0d7_KjU();
                    CompositionLocal this_$iv2 = DinoAppKt.getLocalBody();
                    ComposerKt.sourceInformationMarkerStart($composer4, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume2 = $composer4.consume(this_$iv2);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    TextKt.Text--4IGK_g(str, (Modifier) null, jM321getMuted0d7_KjU, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume2, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer4, 3072, 3120, 120754);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    $composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    Modifier modifier$iv6 = ClickableKt.clickable-XHw0xAI$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(42)), RoundedCornerShapeKt.getCircleShape()), palette.m319getHot0d7_KjU(), (Shape) null, 2, (Object) null), !z2, (String) null, (Role) null, function2, 6, (Object) null);
                    Alignment contentAlignment$iv2 = Alignment.Companion.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer4, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv6 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                    int $changed$iv$iv6 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer4, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv8 = ComposablesKt.getCurrentCompositeKeyHash($composer4, 0);
                    CompositionLocalMap localMap$iv$iv7 = $composer4.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer4, modifier$iv6);
                    Function0 factory$iv$iv$iv17 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer4.startReusableNode();
                    if ($composer4.getInserting()) {
                        factory$iv$iv$iv6 = factory$iv$iv$iv17;
                        $composer4.createNode(factory$iv$iv$iv6);
                    } else {
                        factory$iv$iv$iv6 = factory$iv$iv$iv17;
                        $composer4.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv8 = Updater.constructor-impl($composer4);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv6 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv8.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv8.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv8))) {
                        $this$Layout_u24lambda_u240$iv$iv8.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv8));
                        $this$Layout_u24lambda_u240$iv$iv8.apply(Integer.valueOf(compositeKeyHash$iv$iv8), block$iv$iv$iv6);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
                    int i10 = ($changed$iv$iv$iv6 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer4, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                    int i11 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, 595949647, "C170@7438L67:MeetingRecord.kt#c0lho");
                    IconKt.Icon-ww6aTOc(StopKt.getStop(Icons.Rounded.INSTANCE), notesTexts.getMeetingStop(), (Modifier) null, palette.m322getOnAccent0d7_KjU(), $composer4, 0, 4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    $composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer4, 6);
                    Modifier modifier$iv7 = ClickableKt.clickable-XHw0xAI$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(42)), RoundedCornerShapeKt.getCircleShape()), palette.m323getPanel0d7_KjU(), (Shape) null, 2, (Object) null), false, (String) null, (Role) null, function3, 7, (Object) null);
                    Alignment contentAlignment$iv3 = Alignment.Companion.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer4, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv7 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
                    int $changed$iv$iv7 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer4, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv9 = ComposablesKt.getCurrentCompositeKeyHash($composer4, 0);
                    CompositionLocalMap localMap$iv$iv8 = $composer4.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer4, modifier$iv7);
                    Function0 factory$iv$iv$iv18 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer4.startReusableNode();
                    if ($composer4.getInserting()) {
                        factory$iv$iv$iv7 = factory$iv$iv$iv18;
                        $composer4.createNode(factory$iv$iv$iv7);
                    } else {
                        factory$iv$iv$iv7 = factory$iv$iv$iv18;
                        $composer4.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv9 = Updater.constructor-impl($composer4);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, measurePolicy$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, localMap$iv$iv8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv7 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv9.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv9.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv9))) {
                        $this$Layout_u24lambda_u240$iv$iv9.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv9));
                        $this$Layout_u24lambda_u240$iv$iv9.apply(Integer.valueOf(compositeKeyHash$iv$iv9), block$iv$iv$iv7);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
                    int i12 = ($changed$iv$iv$iv7 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer4, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScope boxScope3 = BoxScopeInstance.INSTANCE;
                    int i13 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, 596337395, "C177@7829L63:MeetingRecord.kt#c0lho");
                    IconKt.Icon-ww6aTOc(CloseKt.getClose(Icons.Rounded.INSTANCE), meetingTexts.getPanelClose(), (Modifier) null, palette.m318getCream0d7_KjU(), $composer4, 0, 4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    $composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    $composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    DinoAppKt.m23VoiceSpectrumiHT50w(palette, shot2.getBars(), shot2.getLevel() > 0.18f ? "yo" : "", z2, land ? Dp.constructor-impl(88) : Dp.constructor-impl(140), false, false, $composer4, 64, 96);
                    Modifier modifier$iv8 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(4), 0.0f, Dp.constructor-impl(10), 5, (Object) null);
                    Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
                    ComposerKt.sourceInformationMarkerStart($composer4, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    Alignment.Vertical verticalAlignment$iv3 = Alignment.Companion.getTop();
                    MeasurePolicy measurePolicy$iv8 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer4, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                    int $changed$iv$iv8 = (54 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer4, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv10 = ComposablesKt.getCurrentCompositeKeyHash($composer4, 0);
                    CompositionLocalMap localMap$iv$iv9 = $composer4.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer4, modifier$iv8);
                    Function0 factory$iv$iv$iv19 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv8 = (($changed$iv$iv8 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer4.startReusableNode();
                    if ($composer4.getInserting()) {
                        $composer4.createNode(factory$iv$iv$iv19);
                    } else {
                        $composer4.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv10 = Updater.constructor-impl($composer4);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, measurePolicy$iv8, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, localMap$iv$iv9, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv8 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv10.getInserting()) {
                        localMap$iv$iv = localMap$iv$iv9;
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv10.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv10))) {
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, materialized$iv$iv8, ComposeUiNode.Companion.getSetModifier());
                        int i14 = ($changed$iv$iv$iv8 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer4, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        RowScope rowScope2 = RowScopeInstance.INSTANCE;
                        int i15 = ((54 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer4, -845059043, "C182@8214L71,183@8306L88:MeetingRecord.kt#c0lho");
                        String strValueOf = String.valueOf(shot2.getHeard());
                        String statHeard = meetingTexts.getStatHeard();
                        if (shot2.getHeard() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        MeetingRecordKt.MeetStat(palette, strValueOf, statHeard, z, $composer4, 0);
                        MeetingRecordKt.MeetStat(palette, String.valueOf(shot2.getPoints().size()), meetingTexts.getStatPoints(), !shot2.getPoints().isEmpty(), $composer4, 0);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        $composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        AnimatedVisibilityKt.AnimatedVisibility($this$invoke_u24lambda_u2410_u24lambda_u249, !kotlin.text.StringsKt.isBlank(MeetingRecordKt.MeetingRecordScreen$lambda$5(mutableState)), (Modifier) null, EnterExitTransitionKt.slideInVertically$default((FiniteAnimationSpec) null, new Function1<Integer, Integer>() { // from class: com.dino.prueba.MeetingRecordKt$MeetingRecordScreen$4$1$2$3
                            public final Integer invoke(int it) {
                                return Integer.valueOf(-it);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                return invoke(((Number) p1).intValue());
                            }
                        }, 1, (Object) null).plus(EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null)), EnterExitTransitionKt.slideOutVertically$default((FiniteAnimationSpec) null, new Function1<Integer, Integer>() { // from class: com.dino.prueba.MeetingRecordKt$MeetingRecordScreen$4$1$2$4
                            public final Integer invoke(int it) {
                                return Integer.valueOf(-it);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                return invoke(((Number) p1).intValue());
                            }
                        }, 1, (Object) null).plus(EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(2130130633, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.dino.prueba.MeetingRecordKt$MeetingRecordScreen$4$1$2$5
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                                invoke((AnimatedVisibilityScope) p1, (Composer) p2, ((Number) p3).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(AnimatedVisibilityScope $this$AnimatedVisibility, Composer $composer5, int $changed4) {
                                Intrinsics.checkNotNullParameter($this$AnimatedVisibility, "$this$AnimatedVisibility");
                                ComposerKt.sourceInformation($composer5, "C193@8804L7,190@8673L686:MeetingRecord.kt#c0lho");
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(2130130633, $changed4, -1, "com.dino.prueba.MeetingRecordScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MeetingRecord.kt:190)");
                                }
                                String strMeetingRecordScreen$lambda$5 = MeetingRecordKt.MeetingRecordScreen$lambda$5(mutableState);
                                long jM318getCream0d7_KjU = palette.m318getCream0d7_KjU();
                                CompositionLocal this_$iv3 = DinoAppKt.getLocalBody();
                                ComposerKt.sourceInformationMarkerStart($composer5, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                                Object objConsume3 = $composer5.consume(this_$iv3);
                                ComposerKt.sourceInformationMarkerEnd($composer5);
                                FontWeight semiBold = FontWeight.Companion.getSemiBold();
                                TextKt.Text--4IGK_g(strMeetingRecordScreen$lambda$5, PaddingKt.padding-VpY3zN4(BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, 0.0f, 0.0f, Dp.constructor-impl(10), 7, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16))), ColorKt.Color(872373612), (Shape) null, 2, (Object) null), Dp.constructor-impl(1), ColorKt.Color(2298444422L), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16))), Dp.constructor-impl(14), Dp.constructor-impl(12)), jM318getCream0d7_KjU, TextUnitKt.getSp(14), (FontStyle) null, semiBold, (FontFamily) objConsume3, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer5, 199680, 0, 130960);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, $composer4, 54), $composer4, ($changed3 & 14) | 1600512, 18);
                        String liveNotes = meetingTexts.getLiveNotes();
                        long jM318getCream0d7_KjU = palette.m318getCream0d7_KjU();
                        CompositionLocal this_$iv3 = DinoAppKt.getLocalBody();
                        ComposerKt.sourceInformationMarkerStart($composer4, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        Object objConsume3 = $composer4.consume(this_$iv3);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        TextKt.Text--4IGK_g(liveNotes, (Modifier) null, jM318getCream0d7_KjU, TextUnitKt.getSp(14), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume3, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer4, 199680, 0, 130962);
                        Modifier modifier$iv9 = PaddingKt.padding-qDBjuR0$default(SizeKt.heightIn-VpY3zN4$default(ColumnScope.weight$default($this$invoke_u24lambda_u2410_u24lambda_u249, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 1.0f, false, 2, (Object) null), Dp.constructor-impl(96), 0.0f, 2, (Object) null), 0.0f, Dp.constructor-impl(8), 0.0f, 0.0f, 13, (Object) null);
                        ComposerKt.sourceInformationMarkerStart($composer4, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                        Alignment contentAlignment$iv4 = Alignment.Companion.getTopStart();
                        MeasurePolicy measurePolicy$iv9 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv4, false);
                        int $changed$iv$iv9 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer4, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer4, 0);
                        CompositionLocalMap localMap$iv$iv10 = $composer4.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer4, modifier$iv9);
                        factory$iv$iv$iv8 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv9 = (($changed$iv$iv9 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!($composer4.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer4.startReusableNode();
                        if ($composer4.getInserting()) {
                            factory$iv$iv$iv9 = factory$iv$iv$iv8;
                            $composer4.createNode(factory$iv$iv$iv9);
                        } else {
                            factory$iv$iv$iv9 = factory$iv$iv$iv8;
                            $composer4.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer4);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv9, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv10, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv9 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv9);
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv9, ComposeUiNode.Companion.getSetModifier());
                        int i16 = ($changed$iv$iv$iv9 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer4, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                        BoxScope boxScope4 = BoxScopeInstance.INSTANCE;
                        int i17 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer4, -843549932, "C:MeetingRecord.kt#c0lho");
                        if (list2.isEmpty()) {
                            $composer4.startReplaceGroup(-843600432);
                            ComposerKt.sourceInformation($composer4, "208@9692L720");
                            Modifier modifier = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16), 0.0f, 2, (Object) null);
                            Alignment.Horizontal centerHorizontally = Alignment.Companion.getCenterHorizontally();
                            Arrangement.Vertical center = Arrangement.INSTANCE.getCenter();
                            ComposerKt.sourceInformationMarkerStart($composer4, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                            MeasurePolicy measurePolicy$iv10 = ColumnKt.columnMeasurePolicy(center, centerHorizontally, $composer4, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                            int $changed$iv$iv10 = (438 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer4, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer4, 0);
                            CompositionLocalMap localMap$iv$iv11 = $composer4.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer4, modifier);
                            factory$iv$iv$iv10 = ComposeUiNode.Companion.getConstructor();
                            int $i$f$Layout = $changed$iv$iv10 << 6;
                            int $changed$iv$iv$iv10 = ($i$f$Layout & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!($composer4.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer4.startReusableNode();
                            if ($composer4.getInserting()) {
                                factory$iv$iv$iv11 = factory$iv$iv$iv10;
                                $composer4.createNode(factory$iv$iv$iv11);
                            } else {
                                factory$iv$iv$iv11 = factory$iv$iv$iv10;
                                $composer4.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer4);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv10, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv11, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 block$iv$iv$iv10 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv10);
                            }
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv10, ComposeUiNode.Companion.getSetModifier());
                            int i18 = ($changed$iv$iv$iv10 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer4, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                            int i19 = ((438 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer4, 598487586, "C213@9986L45,217@10224L7,214@10060L326:MeetingRecord.kt#c0lho");
                            MeetingRecordKt.m266MeetingNotebookDzVHIIc(true, Dp.constructor-impl(64), 0, null, $composer4, 54, 12);
                            String panelEmpty = meetingTexts.getPanelEmpty();
                            long jM321getMuted0d7_KjU2 = palette.m321getMuted0d7_KjU();
                            CompositionLocal this_$iv4 = DinoAppKt.getLocalBody();
                            ComposerKt.sourceInformationMarkerStart($composer4, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                            Object objConsume4 = $composer4.consume(this_$iv4);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            TextKt.Text--4IGK_g(panelEmpty, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(12), 0.0f, 0.0f, 13, (Object) null), jM321getMuted0d7_KjU2, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume4, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer4, 3120, 0, 130992);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            $composer4.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            $composer4.endReplaceGroup();
                        } else {
                            $composer4.startReplaceGroup(-842782094);
                            ComposerKt.sourceInformation($composer4, "223@10466L2350");
                            LazyDslKt.LazyColumn(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), lazyListState, (PaddingValues) null, false, (Arrangement.Vertical) null, (Alignment.Horizontal) null, (FlingBehavior) null, false, new Function1<LazyListScope, Unit>() { // from class: com.dino.prueba.MeetingRecordKt$MeetingRecordScreen$4$1$2$6$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                    invoke((LazyListScope) p1);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(LazyListScope $this$LazyColumn) {
                                    Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
                                    final List<MeetingNotes.Point> list3 = list2;
                                    final Function2 key$iv = new Function2<Integer, MeetingNotes.Point, Object>() { // from class: com.dino.prueba.MeetingRecordKt$MeetingRecordScreen$4$1$2$6$2.1
                                        public final Object invoke(int index, MeetingNotes.Point item) {
                                            Intrinsics.checkNotNullParameter(item, "item");
                                            return index + "-" + item.getHora() + "-" + item.getTexto();
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                            return invoke(((Number) p1).intValue(), (MeetingNotes.Point) p2);
                                        }
                                    };
                                    final List<MeetingNotes.Point> list4 = list2;
                                    final Palette palette2 = palette;
                                    $this$LazyColumn.items(list3.size(), key$iv != null ? new Function1<Integer, Object>() { // from class: com.dino.prueba.MeetingRecordKt$MeetingRecordScreen$4$1$2$6$2$invoke$$inlined$itemsIndexed$default$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                            return invoke(((Number) p1).intValue());
                                        }

                                        public final Object invoke(int index) {
                                            return key$iv.invoke(Integer.valueOf(index), list3.get(index));
                                        }
                                    } : null, new Function1<Integer, Object>() { // from class: com.dino.prueba.MeetingRecordKt$MeetingRecordScreen$4$1$2$6$2$invoke$$inlined$itemsIndexed$default$2
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                            return invoke(((Number) p1).intValue());
                                        }

                                        public final Object invoke(int index) {
                                            list3.get(index);
                                            return null;
                                        }
                                    }, ComposableLambdaKt.composableLambdaInstance(-1091073711, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.dino.prueba.MeetingRecordKt$MeetingRecordScreen$4$1$2$6$2$invoke$$inlined$itemsIndexed$default$3
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(4);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                                            invoke((LazyItemScope) p1, ((Number) p2).intValue(), (Composer) p3, ((Number) p4).intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(LazyItemScope $this$items, int it, Composer $composer5, int $changed4) {
                                            Function0 factory$iv$iv$iv20;
                                            ComposerKt.sourceInformation($composer5, "C188@8866L26:LazyDsl.kt#428nma");
                                            int $dirty3 = $changed4;
                                            if (($changed4 & 6) == 0) {
                                                $dirty3 |= $composer5.changed($this$items) ? 4 : 2;
                                            }
                                            if (($changed4 & 48) == 0) {
                                                $dirty3 |= $composer5.changed(it) ? 32 : 16;
                                            }
                                            if (($dirty3 & 147) == 146 && $composer5.getSkipping()) {
                                                $composer5.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1091073711, $dirty3, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:188)");
                                            }
                                            int i20 = ($dirty3 & 14) | ($dirty3 & 112);
                                            MeetingNotes.Point item = (MeetingNotes.Point) list3.get(it);
                                            $composer5.startReplaceGroup(969684862);
                                            ComposerKt.sourceInformation($composer5, "C*227@10830L1930:MeetingRecord.kt#c0lho");
                                            boolean fresh = it == CollectionsKt.getLastIndex(list4);
                                            boolean pending = kotlin.text.StringsKt.isBlank(item.getHora());
                                            Modifier modifier$iv10 = PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(ClipKt.clip(PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(5), 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16))), fresh ? ColorKt.Color(620718196) : palette2.m323getPanel0d7_KjU(), (Shape) null, 2, (Object) null).then(fresh ? BorderKt.border-xT4_qwU(Modifier.Companion, Dp.constructor-impl(1), ColorKt.Color(2365553286L), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16))) : Modifier.Companion), Dp.constructor-impl(12), Dp.constructor-impl(10));
                                            Alignment.Vertical verticalAlignment$iv4 = Alignment.Companion.getTop();
                                            ComposerKt.sourceInformationMarkerStart($composer5, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                                            Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.getStart();
                                            MeasurePolicy measurePolicy$iv11 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv4, $composer5, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                                            int $changed$iv$iv11 = (384 << 3) & 112;
                                            ComposerKt.sourceInformationMarkerStart($composer5, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                            int compositeKeyHash$iv$iv11 = ComposablesKt.getCurrentCompositeKeyHash($composer5, 0);
                                            CompositionLocalMap localMap$iv$iv12 = $composer5.getCurrentCompositionLocalMap();
                                            Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer5, modifier$iv10);
                                            Function0 factory$iv$iv$iv21 = ComposeUiNode.Companion.getConstructor();
                                            int $changed$iv$iv$iv11 = (($changed$iv$iv11 << 6) & 896) | 6;
                                            ComposerKt.sourceInformationMarkerStart($composer5, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                            if (!($composer5.getApplier() instanceof Applier)) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            $composer5.startReusableNode();
                                            if ($composer5.getInserting()) {
                                                factory$iv$iv$iv20 = factory$iv$iv$iv21;
                                                $composer5.createNode(factory$iv$iv$iv20);
                                            } else {
                                                factory$iv$iv$iv20 = factory$iv$iv$iv21;
                                                $composer5.useNode();
                                            }
                                            Composer $this$Layout_u24lambda_u240$iv$iv11 = Updater.constructor-impl($composer5);
                                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, measurePolicy$iv11, ComposeUiNode.Companion.getSetMeasurePolicy());
                                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, localMap$iv$iv12, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                            Function2 block$iv$iv$iv11 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                                            if ($this$Layout_u24lambda_u240$iv$iv11.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv11.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv11))) {
                                                $this$Layout_u24lambda_u240$iv$iv11.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv11));
                                                $this$Layout_u24lambda_u240$iv$iv11.apply(Integer.valueOf(compositeKeyHash$iv$iv11), block$iv$iv$iv11);
                                            }
                                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, materialized$iv$iv11, ComposeUiNode.Companion.getSetModifier());
                                            int i21 = ($changed$iv$iv$iv11 >> 6) & 14;
                                            ComposerKt.sourceInformationMarkerStart($composer5, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                                            int i22 = ((384 >> 6) & 112) | 6;
                                            RowScope $this$invoke_u24lambda_u241_u24lambda_u240 = RowScopeInstance.INSTANCE;
                                            ComposerKt.sourceInformationMarkerStart($composer5, 1647592152, "C240@11773L7,237@11546L730,251@12527L7,248@12313L413:MeetingRecord.kt#c0lho");
                                            String hora = pending ? "…" : item.getHora();
                                            long j2 = fresh ? Color.Companion.getWhite-0d7_KjU() : MeetingRecordKt.RecSoft;
                                            CompositionLocal this_$iv5 = DinoAppKt.getLocalBody();
                                            ComposerKt.sourceInformationMarkerStart($composer5, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                                            Object objConsume5 = $composer5.consume(this_$iv5);
                                            ComposerKt.sourceInformationMarkerEnd($composer5);
                                            TextKt.Text--4IGK_g(hora, PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(99))), fresh ? MeetingRecordKt.RecRed : ColorKt.Color(872373612), (Shape) null, 2, (Object) null), Dp.constructor-impl(8), Dp.constructor-impl(4)), j2, TextUnitKt.getSp(12), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume5, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer5, 199680, 0, 130960);
                                            String texto = item.getTexto();
                                            Palette palette3 = palette2;
                                            long jM321getMuted0d7_KjU3 = pending ? palette3.m321getMuted0d7_KjU() : palette3.m318getCream0d7_KjU();
                                            CompositionLocal this_$iv6 = DinoAppKt.getLocalBody();
                                            ComposerKt.sourceInformationMarkerStart($composer5, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                                            Object objConsume6 = $composer5.consume(this_$iv6);
                                            ComposerKt.sourceInformationMarkerEnd($composer5);
                                            TextKt.Text--4IGK_g(texto, RowScope.weight$default($this$invoke_u24lambda_u241_u24lambda_u240, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(10), 0.0f, 0.0f, 0.0f, 14, (Object) null), 1.0f, false, 2, (Object) null), jM321getMuted0d7_KjU3, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume6, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer5, 3072, 0, 130992);
                                            ComposerKt.sourceInformationMarkerEnd($composer5);
                                            ComposerKt.sourceInformationMarkerEnd($composer5);
                                            $composer5.endNode();
                                            ComposerKt.sourceInformationMarkerEnd($composer5);
                                            ComposerKt.sourceInformationMarkerEnd($composer5);
                                            ComposerKt.sourceInformationMarkerEnd($composer5);
                                            $composer5.endReplaceGroup();
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }));
                                }
                            }, $composer4, 6, 252);
                            $composer4.endReplaceGroup();
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        $composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        if (z2) {
                            listening = meetingTexts.getPanelSumming();
                        } else {
                            listening = meetingTexts.getListening();
                        }
                        String str2 = listening;
                        long jM321getMuted0d7_KjU3 = palette.m321getMuted0d7_KjU();
                        CompositionLocal this_$iv5 = DinoAppKt.getLocalBody();
                        ComposerKt.sourceInformationMarkerStart($composer4, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        Object objConsume5 = $composer4.consume(this_$iv5);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        TextKt.Text--4IGK_g(str2, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(10), 0.0f, Dp.constructor-impl(4), 5, (Object) null), jM321getMuted0d7_KjU3, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume5, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer4, 3120, 0, 130992);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        $composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        $composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                    localMap$iv$iv = localMap$iv$iv9;
                    $this$Layout_u24lambda_u240$iv$iv10.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv10));
                    $this$Layout_u24lambda_u240$iv$iv10.apply(Integer.valueOf(compositeKeyHash$iv$iv10), block$iv$iv$iv8);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, materialized$iv$iv8, ComposeUiNode.Companion.getSetModifier());
                    int i110 = ($changed$iv$iv$iv8 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer4, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScope rowScope3 = RowScopeInstance.INSTANCE;
                    int i111 = ((54 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -845059043, "C182@8214L71,183@8306L88:MeetingRecord.kt#c0lho");
                    String strValueOf2 = String.valueOf(shot2.getHeard());
                    String statHeard2 = meetingTexts.getStatHeard();
                    if (shot2.getHeard() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    MeetingRecordKt.MeetStat(palette, strValueOf2, statHeard2, z, $composer4, 0);
                    MeetingRecordKt.MeetStat(palette, String.valueOf(shot2.getPoints().size()), meetingTexts.getStatPoints(), !shot2.getPoints().isEmpty(), $composer4, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    $composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    AnimatedVisibilityKt.AnimatedVisibility($this$invoke_u24lambda_u2410_u24lambda_u249, !kotlin.text.StringsKt.isBlank(MeetingRecordKt.MeetingRecordScreen$lambda$5(mutableState)), (Modifier) null, EnterExitTransitionKt.slideInVertically$default((FiniteAnimationSpec) null, new Function1<Integer, Integer>() { // from class: com.dino.prueba.MeetingRecordKt$MeetingRecordScreen$4$1$2$3
                        public final Integer invoke(int it) {
                            return Integer.valueOf(-it);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                            return invoke(((Number) p1).intValue());
                        }
                    }, 1, (Object) null).plus(EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null)), EnterExitTransitionKt.slideOutVertically$default((FiniteAnimationSpec) null, new Function1<Integer, Integer>() { // from class: com.dino.prueba.MeetingRecordKt$MeetingRecordScreen$4$1$2$4
                        public final Integer invoke(int it) {
                            return Integer.valueOf(-it);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                            return invoke(((Number) p1).intValue());
                        }
                    }, 1, (Object) null).plus(EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(2130130633, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.dino.prueba.MeetingRecordKt$MeetingRecordScreen$4$1$2$5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                            invoke((AnimatedVisibilityScope) p1, (Composer) p2, ((Number) p3).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(AnimatedVisibilityScope $this$AnimatedVisibility, Composer $composer5, int $changed4) {
                            Intrinsics.checkNotNullParameter($this$AnimatedVisibility, "$this$AnimatedVisibility");
                            ComposerKt.sourceInformation($composer5, "C193@8804L7,190@8673L686:MeetingRecord.kt#c0lho");
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(2130130633, $changed4, -1, "com.dino.prueba.MeetingRecordScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MeetingRecord.kt:190)");
                            }
                            String strMeetingRecordScreen$lambda$5 = MeetingRecordKt.MeetingRecordScreen$lambda$5(mutableState);
                            long jM318getCream0d7_KjU2 = palette.m318getCream0d7_KjU();
                            CompositionLocal this_$iv6 = DinoAppKt.getLocalBody();
                            ComposerKt.sourceInformationMarkerStart($composer5, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                            Object objConsume6 = $composer5.consume(this_$iv6);
                            ComposerKt.sourceInformationMarkerEnd($composer5);
                            FontWeight semiBold = FontWeight.Companion.getSemiBold();
                            TextKt.Text--4IGK_g(strMeetingRecordScreen$lambda$5, PaddingKt.padding-VpY3zN4(BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, 0.0f, 0.0f, Dp.constructor-impl(10), 7, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16))), ColorKt.Color(872373612), (Shape) null, 2, (Object) null), Dp.constructor-impl(1), ColorKt.Color(2298444422L), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16))), Dp.constructor-impl(14), Dp.constructor-impl(12)), jM318getCream0d7_KjU2, TextUnitKt.getSp(14), (FontStyle) null, semiBold, (FontFamily) objConsume6, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer5, 199680, 0, 130960);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, $composer4, 54), $composer4, ($changed3 & 14) | 1600512, 18);
                    String liveNotes2 = meetingTexts.getLiveNotes();
                    long jM318getCream0d7_KjU2 = palette.m318getCream0d7_KjU();
                    CompositionLocal this_$iv6 = DinoAppKt.getLocalBody();
                    ComposerKt.sourceInformationMarkerStart($composer4, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume6 = $composer4.consume(this_$iv6);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    TextKt.Text--4IGK_g(liveNotes2, (Modifier) null, jM318getCream0d7_KjU2, TextUnitKt.getSp(14), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume6, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer4, 199680, 0, 130962);
                    Modifier modifier$iv10 = PaddingKt.padding-qDBjuR0$default(SizeKt.heightIn-VpY3zN4$default(ColumnScope.weight$default($this$invoke_u24lambda_u2410_u24lambda_u249, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 1.0f, false, 2, (Object) null), Dp.constructor-impl(96), 0.0f, 2, (Object) null), 0.0f, Dp.constructor-impl(8), 0.0f, 0.0f, 13, (Object) null);
                    ComposerKt.sourceInformationMarkerStart($composer4, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    Alignment contentAlignment$iv5 = Alignment.Companion.getTopStart();
                    MeasurePolicy measurePolicy$iv11 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv5, false);
                    int $changed$iv$iv11 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer4, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer4, 0);
                    CompositionLocalMap localMap$iv$iv12 = $composer4.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer4, modifier$iv10);
                    factory$iv$iv$iv8 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv11 = (($changed$iv$iv11 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer4.startReusableNode();
                    if ($composer4.getInserting()) {
                        factory$iv$iv$iv9 = factory$iv$iv$iv8;
                        $composer4.createNode(factory$iv$iv$iv9);
                    } else {
                        factory$iv$iv$iv9 = factory$iv$iv$iv8;
                        $composer4.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer4);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv11, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv12, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv11 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv11);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv11, ComposeUiNode.Companion.getSetModifier());
                    int i112 = ($changed$iv$iv$iv11 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer4, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScope boxScope5 = BoxScopeInstance.INSTANCE;
                    int i113 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -843549932, "C:MeetingRecord.kt#c0lho");
                    if (list2.isEmpty()) {
                        $composer4.startReplaceGroup(-843600432);
                        ComposerKt.sourceInformation($composer4, "208@9692L720");
                        Modifier modifier2 = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16), 0.0f, 2, (Object) null);
                        Alignment.Horizontal centerHorizontally2 = Alignment.Companion.getCenterHorizontally();
                        Arrangement.Vertical center2 = Arrangement.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart($composer4, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv12 = ColumnKt.columnMeasurePolicy(center2, centerHorizontally2, $composer4, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                        int $changed$iv$iv12 = (438 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer4, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer4, 0);
                        CompositionLocalMap localMap$iv$iv13 = $composer4.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv12 = ComposedModifierKt.materializeModifier($composer4, modifier2);
                        factory$iv$iv$iv10 = ComposeUiNode.Companion.getConstructor();
                        int $i$f$Layout2 = $changed$iv$iv12 << 6;
                        int $changed$iv$iv$iv12 = ($i$f$Layout2 & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!($composer4.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer4.startReusableNode();
                        if ($composer4.getInserting()) {
                            factory$iv$iv$iv11 = factory$iv$iv$iv10;
                            $composer4.createNode(factory$iv$iv$iv11);
                        } else {
                            factory$iv$iv$iv11 = factory$iv$iv$iv10;
                            $composer4.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer4);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv12, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv13, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv12 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv12);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv12, ComposeUiNode.Companion.getSetModifier());
                        int i114 = ($changed$iv$iv$iv12 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer4, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
                        int i115 = ((438 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer4, 598487586, "C213@9986L45,217@10224L7,214@10060L326:MeetingRecord.kt#c0lho");
                        MeetingRecordKt.m266MeetingNotebookDzVHIIc(true, Dp.constructor-impl(64), 0, null, $composer4, 54, 12);
                        String panelEmpty2 = meetingTexts.getPanelEmpty();
                        long jM321getMuted0d7_KjU4 = palette.m321getMuted0d7_KjU();
                        CompositionLocal this_$iv7 = DinoAppKt.getLocalBody();
                        ComposerKt.sourceInformationMarkerStart($composer4, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        Object objConsume7 = $composer4.consume(this_$iv7);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        TextKt.Text--4IGK_g(panelEmpty2, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(12), 0.0f, 0.0f, 13, (Object) null), jM321getMuted0d7_KjU4, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume7, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer4, 3120, 0, 130992);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        $composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        $composer4.endReplaceGroup();
                    } else {
                        $composer4.startReplaceGroup(-842782094);
                        ComposerKt.sourceInformation($composer4, "223@10466L2350");
                        LazyDslKt.LazyColumn(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), lazyListState, (PaddingValues) null, false, (Arrangement.Vertical) null, (Alignment.Horizontal) null, (FlingBehavior) null, false, new Function1<LazyListScope, Unit>() { // from class: com.dino.prueba.MeetingRecordKt$MeetingRecordScreen$4$1$2$6$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                invoke((LazyListScope) p1);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(LazyListScope $this$LazyColumn) {
                                Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
                                final List list3 = list2;
                                final Function2 key$iv = new Function2<Integer, MeetingNotes.Point, Object>() { // from class: com.dino.prueba.MeetingRecordKt$MeetingRecordScreen$4$1$2$6$2.1
                                    public final Object invoke(int index, MeetingNotes.Point item) {
                                        Intrinsics.checkNotNullParameter(item, "item");
                                        return index + "-" + item.getHora() + "-" + item.getTexto();
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                        return invoke(((Number) p1).intValue(), (MeetingNotes.Point) p2);
                                    }
                                };
                                final List list4 = list2;
                                final Palette palette2 = palette;
                                $this$LazyColumn.items(list3.size(), key$iv != null ? new Function1<Integer, Object>() { // from class: com.dino.prueba.MeetingRecordKt$MeetingRecordScreen$4$1$2$6$2$invoke$$inlined$itemsIndexed$default$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                        return invoke(((Number) p1).intValue());
                                    }

                                    public final Object invoke(int index) {
                                        return key$iv.invoke(Integer.valueOf(index), list3.get(index));
                                    }
                                } : null, new Function1<Integer, Object>() { // from class: com.dino.prueba.MeetingRecordKt$MeetingRecordScreen$4$1$2$6$2$invoke$$inlined$itemsIndexed$default$2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                        return invoke(((Number) p1).intValue());
                                    }

                                    public final Object invoke(int index) {
                                        list3.get(index);
                                        return null;
                                    }
                                }, ComposableLambdaKt.composableLambdaInstance(-1091073711, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.dino.prueba.MeetingRecordKt$MeetingRecordScreen$4$1$2$6$2$invoke$$inlined$itemsIndexed$default$3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(4);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                                        invoke((LazyItemScope) p1, ((Number) p2).intValue(), (Composer) p3, ((Number) p4).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(LazyItemScope $this$items, int it, Composer $composer5, int $changed4) {
                                        Function0 factory$iv$iv$iv20;
                                        ComposerKt.sourceInformation($composer5, "C188@8866L26:LazyDsl.kt#428nma");
                                        int $dirty3 = $changed4;
                                        if (($changed4 & 6) == 0) {
                                            $dirty3 |= $composer5.changed($this$items) ? 4 : 2;
                                        }
                                        if (($changed4 & 48) == 0) {
                                            $dirty3 |= $composer5.changed(it) ? 32 : 16;
                                        }
                                        if (($dirty3 & 147) == 146 && $composer5.getSkipping()) {
                                            $composer5.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1091073711, $dirty3, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:188)");
                                        }
                                        int i20 = ($dirty3 & 14) | ($dirty3 & 112);
                                        MeetingNotes.Point item = (MeetingNotes.Point) list3.get(it);
                                        $composer5.startReplaceGroup(969684862);
                                        ComposerKt.sourceInformation($composer5, "C*227@10830L1930:MeetingRecord.kt#c0lho");
                                        boolean fresh = it == CollectionsKt.getLastIndex(list4);
                                        boolean pending = kotlin.text.StringsKt.isBlank(item.getHora());
                                        Modifier modifier$iv11 = PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(ClipKt.clip(PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(5), 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16))), fresh ? ColorKt.Color(620718196) : palette2.m323getPanel0d7_KjU(), (Shape) null, 2, (Object) null).then(fresh ? BorderKt.border-xT4_qwU(Modifier.Companion, Dp.constructor-impl(1), ColorKt.Color(2365553286L), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16))) : Modifier.Companion), Dp.constructor-impl(12), Dp.constructor-impl(10));
                                        Alignment.Vertical verticalAlignment$iv4 = Alignment.Companion.getTop();
                                        ComposerKt.sourceInformationMarkerStart($composer5, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                                        Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.getStart();
                                        MeasurePolicy measurePolicy$iv13 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv4, $composer5, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                                        int $changed$iv$iv13 = (384 << 3) & 112;
                                        ComposerKt.sourceInformationMarkerStart($composer5, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                        int compositeKeyHash$iv$iv11 = ComposablesKt.getCurrentCompositeKeyHash($composer5, 0);
                                        CompositionLocalMap localMap$iv$iv14 = $composer5.getCurrentCompositionLocalMap();
                                        Modifier materialized$iv$iv13 = ComposedModifierKt.materializeModifier($composer5, modifier$iv11);
                                        Function0 factory$iv$iv$iv21 = ComposeUiNode.Companion.getConstructor();
                                        int $changed$iv$iv$iv13 = (($changed$iv$iv13 << 6) & 896) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer5, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                        if (!($composer5.getApplier() instanceof Applier)) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        $composer5.startReusableNode();
                                        if ($composer5.getInserting()) {
                                            factory$iv$iv$iv20 = factory$iv$iv$iv21;
                                            $composer5.createNode(factory$iv$iv$iv20);
                                        } else {
                                            factory$iv$iv$iv20 = factory$iv$iv$iv21;
                                            $composer5.useNode();
                                        }
                                        Composer $this$Layout_u24lambda_u240$iv$iv11 = Updater.constructor-impl($composer5);
                                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, measurePolicy$iv13, ComposeUiNode.Companion.getSetMeasurePolicy());
                                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, localMap$iv$iv14, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                        Function2 block$iv$iv$iv13 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                                        if ($this$Layout_u24lambda_u240$iv$iv11.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv11.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv11))) {
                                            $this$Layout_u24lambda_u240$iv$iv11.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv11));
                                            $this$Layout_u24lambda_u240$iv$iv11.apply(Integer.valueOf(compositeKeyHash$iv$iv11), block$iv$iv$iv13);
                                        }
                                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, materialized$iv$iv13, ComposeUiNode.Companion.getSetModifier());
                                        int i21 = ($changed$iv$iv$iv13 >> 6) & 14;
                                        ComposerKt.sourceInformationMarkerStart($composer5, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                                        int i22 = ((384 >> 6) & 112) | 6;
                                        RowScope $this$invoke_u24lambda_u241_u24lambda_u240 = RowScopeInstance.INSTANCE;
                                        ComposerKt.sourceInformationMarkerStart($composer5, 1647592152, "C240@11773L7,237@11546L730,251@12527L7,248@12313L413:MeetingRecord.kt#c0lho");
                                        String hora = pending ? "…" : item.getHora();
                                        long j2 = fresh ? Color.Companion.getWhite-0d7_KjU() : MeetingRecordKt.RecSoft;
                                        CompositionLocal this_$iv8 = DinoAppKt.getLocalBody();
                                        ComposerKt.sourceInformationMarkerStart($composer5, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                                        Object objConsume8 = $composer5.consume(this_$iv8);
                                        ComposerKt.sourceInformationMarkerEnd($composer5);
                                        TextKt.Text--4IGK_g(hora, PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(99))), fresh ? MeetingRecordKt.RecRed : ColorKt.Color(872373612), (Shape) null, 2, (Object) null), Dp.constructor-impl(8), Dp.constructor-impl(4)), j2, TextUnitKt.getSp(12), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume8, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer5, 199680, 0, 130960);
                                        String texto = item.getTexto();
                                        Palette palette3 = palette2;
                                        long jM321getMuted0d7_KjU5 = pending ? palette3.m321getMuted0d7_KjU() : palette3.m318getCream0d7_KjU();
                                        CompositionLocal this_$iv9 = DinoAppKt.getLocalBody();
                                        ComposerKt.sourceInformationMarkerStart($composer5, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                                        Object objConsume9 = $composer5.consume(this_$iv9);
                                        ComposerKt.sourceInformationMarkerEnd($composer5);
                                        TextKt.Text--4IGK_g(texto, RowScope.weight$default($this$invoke_u24lambda_u241_u24lambda_u240, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(10), 0.0f, 0.0f, 0.0f, 14, (Object) null), 1.0f, false, 2, (Object) null), jM321getMuted0d7_KjU5, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume9, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer5, 3072, 0, 130992);
                                        ComposerKt.sourceInformationMarkerEnd($composer5);
                                        ComposerKt.sourceInformationMarkerEnd($composer5);
                                        $composer5.endNode();
                                        ComposerKt.sourceInformationMarkerEnd($composer5);
                                        ComposerKt.sourceInformationMarkerEnd($composer5);
                                        ComposerKt.sourceInformationMarkerEnd($composer5);
                                        $composer5.endReplaceGroup();
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }));
                            }
                        }, $composer4, 6, 252);
                        $composer4.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    $composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    if (z2) {
                        listening = meetingTexts.getPanelSumming();
                    } else {
                        listening = meetingTexts.getListening();
                    }
                    String str3 = listening;
                    long jM321getMuted0d7_KjU5 = palette.m321getMuted0d7_KjU();
                    CompositionLocal this_$iv8 = DinoAppKt.getLocalBody();
                    ComposerKt.sourceInformationMarkerStart($composer4, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume8 = $composer4.consume(this_$iv8);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    TextKt.Text--4IGK_g(str3, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(10), 0.0f, Dp.constructor-impl(4), 5, (Object) null), jM321getMuted0d7_KjU5, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume8, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer4, 3120, 0, 130992);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    $composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    $composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer2, 54), $composer2, (($dirty2 >> 6) & 14) | 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.dino.prueba.MeetingRecordKt.MeetingRecordScreen.5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer, int i) {
                    MeetingRecordKt.MeetingRecordScreen(colors, lang, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1));
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.dino.prueba.MeetingRecordKt$MeetingRecordScreen$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MeetingRecord.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.dino.prueba.MeetingRecordKt$MeetingRecordScreen$1", f = "MeetingRecord.kt", i = {}, l = {103}, m = "invokeSuspend", n = {}, s = {})
    static final class C01361 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MutableState<String> $banner$delegate;
        final /* synthetic */ MeetingTexts $copy;
        final /* synthetic */ MeetingNotes.Shot $shot;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01361(MeetingNotes.Shot shot, MeetingTexts meetingTexts, MutableState<String> mutableState, Continuation<? super C01361> continuation) {
            super(2, continuation);
            this.$shot = shot;
            this.$copy = meetingTexts;
            this.$banner$delegate = mutableState;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C01361(this.$shot, this.$copy, this.$banner$delegate, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0081  */
        public final Object invokeSuspend(Object $result) {
            C01361 c01361;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (this.$shot.getNotedStamp() > 0 && (!kotlin.text.StringsKt.isBlank(this.$shot.getLast()))) {
                        MeetingRecordKt.MeetingRecordScreen$lambda$6(this.$banner$delegate, this.$copy.fill(this.$copy.getNoted(), TuplesKt.to("text", this.$shot.getLast())));
                        this.label = 1;
                        if (DelayKt.delay(4200L, (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        c01361 = this;
                        if (kotlin.text.StringsKt.startsWith$default(MeetingRecordKt.MeetingRecordScreen$lambda$5(c01361.$banner$delegate), kotlin.text.StringsKt.substringBefore$default(c01361.$copy.getNoted(), "{text}", (String) null, 2, (Object) null), false, 2, (Object) null)) {
                            MeetingRecordKt.MeetingRecordScreen$lambda$6(c01361.$banner$delegate, "");
                        }
                    }
                    return Unit.INSTANCE;
                case 1:
                    c01361 = this;
                    ResultKt.throwOnFailure($result);
                    if (kotlin.text.StringsKt.startsWith$default(MeetingRecordKt.MeetingRecordScreen$lambda$5(c01361.$banner$delegate), kotlin.text.StringsKt.substringBefore$default(c01361.$copy.getNoted(), "{text}", (String) null, 2, (Object) null), false, 2, (Object) null)) {
                        MeetingRecordKt.MeetingRecordScreen$lambda$6(c01361.$banner$delegate, "");
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String MeetingRecordScreen$lambda$5(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MeetingRecordScreen$lambda$6(MutableState<String> mutableState, String value) {
        mutableState.setValue(value);
    }

    /* JADX INFO: renamed from: com.dino.prueba.MeetingRecordKt$MeetingRecordScreen$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MeetingRecord.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.dino.prueba.MeetingRecordKt$MeetingRecordScreen$2", f = "MeetingRecord.kt", i = {}, l = {108}, m = "invokeSuspend", n = {}, s = {})
    static final class C01372 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ LazyListState $list;
        final /* synthetic */ MeetingNotes.Shot $shot;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01372(MeetingNotes.Shot shot, LazyListState lazyListState, Continuation<? super C01372> continuation) {
            super(2, continuation);
            this.$shot = shot;
            this.$list = lazyListState;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C01372(this.$shot, this.$list, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            C01372 c01372;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (!this.$shot.getPoints().isEmpty()) {
                        this.label = 1;
                        if (LazyListState.animateScrollToItem$default(this.$list, CollectionsKt.getLastIndex(this.$shot.getPoints()), 0, (Continuation) this, 2, (Object) null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        c01372 = this;
                    }
                    return Unit.INSTANCE;
                case 1:
                    c01372 = this;
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: com.dino.prueba.MeetingRecordKt$MeetingRecordScreen$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MeetingRecord.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.dino.prueba.MeetingRecordKt$MeetingRecordScreen$3", f = "MeetingRecord.kt", i = {}, l = {113}, m = "invokeSuspend", n = {}, s = {})
    static final class C01383 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ LazyListState $list;
        final /* synthetic */ List<MeetingNotes.Point> $liveLines;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01383(List<MeetingNotes.Point> list, LazyListState lazyListState, Continuation<? super C01383> continuation) {
            super(2, continuation);
            this.$liveLines = list;
            this.$list = lazyListState;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C01383(this.$liveLines, this.$list, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            C01383 c01383;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (!this.$liveLines.isEmpty()) {
                        this.label = 1;
                        if (LazyListState.animateScrollToItem$default(this.$list, CollectionsKt.getLastIndex(this.$liveLines), 0, (Continuation) this, 2, (Object) null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        c01383 = this;
                    }
                    return Unit.INSTANCE;
                case 1:
                    c01383 = this;
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public static final void MeetingCompactBar(final Palette colors, final String lang, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Function0 factory$iv$iv$iv3;
        Intrinsics.checkNotNullParameter(colors, "colors");
        Intrinsics.checkNotNullParameter(lang, "lang");
        Intrinsics.checkNotNullParameter(function0, "onOpen");
        Composer $composer2 = $composer.startRestartGroup(-84183811);
        ComposerKt.sourceInformation($composer2, "C(MeetingCompactBar)280@13401L21,283@13627L1198:MeetingRecord.kt#c0lho");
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
        if (($dirty2 & 731) != 146 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-84183811, $dirty2, -1, "com.dino.prueba.MeetingCompactBar (MeetingRecord.kt:277)");
            }
            NotesTexts notes = NotesTexts.INSTANCE.of(lang);
            MeetingTexts copy = MeetingTexts.INSTANCE.of(lang);
            MeetingNotes.Shot shot = rememberMeetingShot($composer2, 0);
            if (!shot.getLive() && !Intrinsics.areEqual(shot.getPhase(), "resumiendo")) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.dino.prueba.MeetingRecordKt.MeetingCompactBar.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer, int i) {
                            MeetingRecordKt.MeetingCompactBar(colors, lang, function0, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1));
                        }
                    });
                    return;
                }
                return;
            }
            String points = shot.getPoints().size() == 1 ? notes.getMeetingOnePoint() : notes.fill(notes.getMeetingPoints(), TuplesKt.to("count", String.valueOf(shot.getPoints().size())));
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-XHw0xAI$default(BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(PaddingKt.padding-VpY3zN4(WindowInsetsPadding_androidKt.statusBarsPadding(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null)), Dp.constructor-impl(12), Dp.constructor-impl(8)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(22))), ColorKt.Color(4061401106L), (Shape) null, 2, (Object) null), Dp.constructor-impl(1), ColorKt.Color(1442806406), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(22))), false, (String) null, (Role) null, function0, 7, (Object) null), Dp.constructor-impl(10), Dp.constructor-impl(8));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv4;
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv4;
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
            ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            int i2 = ((384 >> 6) & 112) | 6;
            RowScope $this$MeetingCompactBar_u24lambda_u249 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, -2086572660, "C295@14100L79,296@14188L570,309@14767L52:MeetingRecord.kt#c0lho");
            m266MeetingNotebookDzVHIIc(shot.getWriting(), Dp.constructor-impl(42), shot.getPoints().size(), null, $composer2, 48, 8);
            Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4$default(RowScope.weight$default($this$MeetingCompactBar_u24lambda_u249, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(10), 0.0f, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            int $i$f$Column = ((0 >> 3) & 14) | ((0 >> 3) & 112);
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, $i$f$Column);
            int $changed$iv$iv2 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
            Function0 factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv2 = factory$iv$iv$iv5;
                $composer2.createNode(factory$iv$iv$iv2);
            } else {
                factory$iv$iv$iv2 = factory$iv$iv$iv5;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i4 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 227868658, "C297@14258L273,305@14692L7,302@14544L204:MeetingRecord.kt#c0lho");
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            Modifier modifier$iv3 = Modifier.Companion;
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv3 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
            Function0 factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv3 = factory$iv$iv$iv6;
                $composer2.createNode(factory$iv$iv$iv3);
            } else {
                factory$iv$iv$iv3 = factory$iv$iv$iv6;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv3);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
            int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScope rowScope = RowScopeInstance.INSTANCE;
            int i6 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 873098016, "C298@14387L7,298@14328L119,299@14464L28,300@14509L8:MeetingRecord.kt#c0lho");
            String compact = copy.getCompact();
            long j = RecSoft;
            CompositionLocal this_$iv = DinoAppKt.getLocalBody();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            TextKt.Text--4IGK_g(compact, (Modifier) null, j, TextUnitKt.getSp(14), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 200064, 0, 130962);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(7)), $composer2, 6);
            RecDot($composer2, 0);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            String str = MeetingNotes.INSTANCE.clock(shot.getElapsed()) + " · " + points;
            long jM321getMuted0d7_KjU = colors.m321getMuted0d7_KjU();
            CompositionLocal this_$iv2 = DinoAppKt.getLocalBody();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer2.consume(this_$iv2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            TextKt.Text--4IGK_g(str, (Modifier) null, jM321getMuted0d7_KjU, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume2, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3072, 0, 130994);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            MeetingLevel(shot.getLevel(), Intrinsics.areEqual(shot.getPhase(), "resumiendo"), $composer2, 0);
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
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.dino.prueba.MeetingRecordKt.MeetingCompactBar.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer, int i7) {
                    MeetingRecordKt.MeetingCompactBar(colors, lang, function0, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1));
                }
            });
        }
    }

    /* JADX INFO: renamed from: MeetingNotebook-DzVHIIc, reason: not valid java name */
    public static final void m266MeetingNotebookDzVHIIc(final boolean writing, final float size, int count, Function0<Unit> function0, Composer $composer, final int $changed, final int i) {
        int i2;
        Function0<Unit> function1;
        Function0 factory$iv$iv$iv;
        Object value$iv;
        int count2;
        Composer $composer2 = $composer.startRestartGroup(1851680247);
        ComposerKt.sourceInformation($composer2, "C(MeetingNotebook)P(3,2:c#ui.unit.Dp)320@14973L47,321@15043L179,327@15245L196,333@15463L173,339@15641L2144:MeetingRecord.kt#c0lho");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 14) == 0) {
            $dirty |= $composer2.changed(writing) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 112) == 0) {
            $dirty |= $composer2.changed(size) ? 32 : 16;
        }
        int i3 = i & 4;
        if (i3 != 0) {
            $dirty |= 384;
            i2 = count;
        } else if (($changed & 896) == 0) {
            i2 = count;
            $dirty |= $composer2.changed(i2) ? 256 : 128;
        } else {
            i2 = count;
        }
        int i4 = i & 8;
        if (i4 != 0) {
            $dirty |= 3072;
            function1 = function0;
        } else if (($changed & 7168) == 0) {
            function1 = function0;
            $dirty |= $composer2.changedInstance(function1) ? 2048 : 1024;
        } else {
            function1 = function0;
        }
        if (($dirty & 5851) == 1170 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            count2 = i2;
        } else {
            int count3 = i3 != 0 ? 0 : i2;
            Function0<Unit> function2 = i4 != 0 ? null : function1;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1851680247, $dirty, -1, "com.dino.prueba.MeetingNotebook (MeetingRecord.kt:319)");
            }
            InfiniteTransition pulse = InfiniteTransitionKt.rememberInfiniteTransition("meet-note", $composer2, 6, 0);
            State glow$delegate = InfiniteTransitionKt.animateFloat(pulse, 0.92f, 1.06f, AnimationSpecKt.infiniteRepeatable-9IiC70o$default(AnimationSpecKt.tween$default(1400, 0, (Easing) null, 6, (Object) null), RepeatMode.Reverse, 0L, 4, (Object) null), "glow", $composer2, InfiniteTransition.$stable | 25008 | (InfiniteRepeatableSpec.$stable << 9), 0);
            final State draw$delegate = InfiniteTransitionKt.animateFloat(pulse, 0.0f, 1.0f, AnimationSpecKt.infiniteRepeatable-9IiC70o$default(AnimationSpecKt.tween$default(1400, 0, EasingKt.getLinearEasing(), 2, (Object) null), RepeatMode.Restart, 0L, 4, (Object) null), "draw", $composer2, InfiniteTransition.$stable | 25008 | (InfiniteRepeatableSpec.$stable << 9), 0);
            final State pen$delegate = InfiniteTransitionKt.animateFloat(pulse, -8.0f, 10.0f, AnimationSpecKt.infiniteRepeatable-9IiC70o$default(AnimationSpecKt.tween$default(700, 0, (Easing) null, 6, (Object) null), RepeatMode.Reverse, 0L, 4, (Object) null), "pen", $composer2, InfiniteTransition.$stable | 25008 | (InfiniteRepeatableSpec.$stable << 9), 0);
            Modifier modifier$iv = BackgroundKt.background-bw27NRU$default(ClipKt.clip(ScaleKt.scale(SizeKt.size-3ABfNKs(Modifier.Companion, size), writing ? MeetingNotebook_DzVHIIc$lambda$10(glow$delegate) : 1.0f), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(14))), ColorKt.Color(writing ? 872373612 : 587160940), (Shape) null, 2, (Object) null).then(function2 != null ? ClickableKt.clickable-XHw0xAI$default(Modifier.Companion, false, (String) null, (Role) null, function2, 7, (Object) null) : Modifier.Companion);
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (48 << 3) & 112;
            Function0<Unit> function3 = function2;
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
            int i5 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            int i6 = ((48 >> 6) & 112) | 6;
            BoxScope $this$MeetingNotebook_DzVHIIc_u24lambda_u2414 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, -1521619928, "C348@16047L1178,348@16011L1214:MeetingRecord.kt#c0lho");
            Modifier modifier = Modifier.Companion;
            float other$iv = Dp.constructor-impl(size * 0.62f);
            Modifier modifier2 = SizeKt.size-3ABfNKs(modifier, other$iv);
            $composer2.startReplaceGroup(920747373);
            ComposerKt.sourceInformation($composer2, "CC(remember):MeetingRecord.kt#9igjgp");
            boolean invalid$iv = (($dirty & 14) == 4) | $composer2.changed(draw$delegate) | $composer2.changed(pen$delegate);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                value$iv = (Function1) new Function1<DrawScope, Unit>() { // from class: com.dino.prueba.MeetingRecordKt$MeetingNotebook$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1) throws Throwable {
                        invoke((DrawScope) p1);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(DrawScope $this$Canvas) throws Throwable {
                        long previousSize$iv$iv;
                        DrawContext $this$withTransform_u24lambda_u246$iv$iv;
                        Intrinsics.checkNotNullParameter($this$Canvas, "$this$Canvas");
                        float w = Size.getWidth-impl($this$Canvas.getSize-NH-jbRc());
                        float h = Size.getHeight-impl($this$Canvas.getSize-NH-jbRc());
                        DrawScope.drawRoundRect-u-Aw5IA$default($this$Canvas, ColorKt.Color(3959422975L), OffsetKt.Offset(0.12f * w, 0.08f * h), androidx.compose.ui.geometry.SizeKt.Size(w * 0.7f, 0.82f * h), CornerRadiusKt.CornerRadius(6.0f, 6.0f), (DrawStyle) null, 0.0f, (ColorFilter) null, 0, 240, (Object) null);
                        Iterable lines = CollectionsKt.listOf(new Float[]{Float.valueOf(0.32f), Float.valueOf(0.5f), Float.valueOf(0.68f)});
                        Iterable $this$forEachIndexed$iv = lines;
                        boolean z = writing;
                        State<Float> state = draw$delegate;
                        int index$iv = 0;
                        for (Object item$iv : $this$forEachIndexed$iv) {
                            int index$iv2 = index$iv + 1;
                            if (index$iv < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            float y = ((Number) item$iv).floatValue();
                            int index = index$iv;
                            float fCoerceIn = 1.0f;
                            if (z) {
                                fCoerceIn = RangesKt.coerceIn((MeetingRecordKt.MeetingNotebook_DzVHIIc$lambda$11(state) * 3.0f) - index, 0.0f, 1.0f);
                            }
                            float progress = fCoerceIn;
                            DrawScope.drawLine-NGM6Ib0$default($this$Canvas, MeetingRecordKt.RecInk, OffsetKt.Offset(w * 0.24f, h * y), OffsetKt.Offset(((0.46f * progress) + 0.24f) * w, h * y), 3.2f, StrokeCap.Companion.getRound-KaPHkGw(), (PathEffect) null, 0.0f, (ColorFilter) null, 0, 480, (Object) null);
                            index$iv = index$iv2;
                            state = state;
                            z = z;
                        }
                        float degrees$iv = writing ? MeetingRecordKt.MeetingNotebook_DzVHIIc$lambda$12(pen$delegate) : 18.0f;
                        long pivot$iv = OffsetKt.Offset(w * 0.78f, 0.78f * h);
                        DrawContext $this$withTransform_u24lambda_u246$iv$iv2 = $this$Canvas.getDrawContext();
                        long previousSize$iv$iv2 = $this$withTransform_u24lambda_u246$iv$iv2.getSize-NH-jbRc();
                        $this$withTransform_u24lambda_u246$iv$iv2.getCanvas().save();
                        try {
                            DrawTransform $this$rotate_Rg1IO4c_u24lambda_u240$iv = $this$withTransform_u24lambda_u246$iv$iv2.getTransform();
                            $this$rotate_Rg1IO4c_u24lambda_u240$iv.rotate-Uv8p0NA(degrees$iv, pivot$iv);
                            Path path = AndroidPath_androidKt.Path();
                            path.moveTo(0.7f * w, h * 0.86f);
                            path.lineTo(0.86f * w, 0.58f * h);
                            path.lineTo(w * 0.92f, 0.64f * h);
                            path.lineTo(0.76f * w, 0.92f * h);
                            path.close();
                            try {
                                DrawScope.drawPath-LG529CI$default($this$Canvas, path, MeetingRecordKt.PenGold, 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 60, (Object) null);
                                DrawScope.drawPath-LG529CI$default($this$Canvas, path, ColorKt.Color(4282000648L), 0.0f, new Stroke(1.4f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
                                $this$withTransform_u24lambda_u246$iv$iv2.getCanvas().restore();
                                $this$withTransform_u24lambda_u246$iv$iv2.setSize-uvyYCjk(previousSize$iv$iv2);
                            } catch (Throwable th) {
                                th = th;
                                $this$withTransform_u24lambda_u246$iv$iv = $this$withTransform_u24lambda_u246$iv$iv2;
                                previousSize$iv$iv = previousSize$iv$iv2;
                                $this$withTransform_u24lambda_u246$iv$iv.getCanvas().restore();
                                $this$withTransform_u24lambda_u246$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            previousSize$iv$iv = previousSize$iv$iv2;
                            $this$withTransform_u24lambda_u246$iv$iv = $this$withTransform_u24lambda_u246$iv$iv2;
                        }
                    }
                };
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            $composer2.endReplaceGroup();
            CanvasKt.Canvas(modifier2, (Function1) value$iv, $composer2, 0);
            $composer2.startReplaceGroup(920784724);
            ComposerKt.sourceInformation($composer2, "379@17406L7,376@17263L506");
            if (count3 > 0) {
                String strValueOf = count3 > 99 ? "99+" : String.valueOf(count3);
                long j = Color.Companion.getWhite-0d7_KjU();
                CompositionLocal this_$iv = DinoAppKt.getLocalBody();
                ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume = $composer2.consume(this_$iv);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                TextKt.Text--4IGK_g(strValueOf, PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(ClipKt.clip(PaddingKt.padding-3ABfNKs($this$MeetingNotebook_DzVHIIc_u24lambda_u2414.align(Modifier.Companion, Alignment.Companion.getTopEnd()), Dp.constructor-impl(3)), RoundedCornerShapeKt.getCircleShape()), RecRed, (Shape) null, 2, (Object) null), Dp.constructor-impl(5), Dp.constructor-impl(1)), j, TextUnitKt.getSp(10), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) objConsume, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 200064, 0, 130960);
            }
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function1 = function3;
            count2 = count3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final int i7 = count2;
            final Function0<Unit> function4 = function1;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.dino.prueba.MeetingRecordKt$MeetingNotebook$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer, int i8) {
                    MeetingRecordKt.m266MeetingNotebookDzVHIIc(writing, size, i7, function4, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1), i);
                }
            });
        }
    }

    private static final float MeetingNotebook_DzVHIIc$lambda$10(State<Float> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float MeetingNotebook_DzVHIIc$lambda$11(State<Float> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float MeetingNotebook_DzVHIIc$lambda$12(State<Float> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RecDot(Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(810891669);
        ComposerKt.sourceInformation($composer2, "C(RecDot)395@17840L41,396@17905L184,402@18094L141:MeetingRecord.kt#c0lho");
        if ($changed != 0 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(810891669, $changed, -1, "com.dino.prueba.RecDot (MeetingRecord.kt:394)");
            }
            InfiniteTransition pulse = InfiniteTransitionKt.rememberInfiniteTransition("rec", $composer2, 6, 0);
            State scale$delegate = InfiniteTransitionKt.animateFloat(pulse, 0.85f, 1.25f, AnimationSpecKt.infiniteRepeatable-9IiC70o$default(AnimationSpecKt.tween$default(1300, 0, (Easing) null, 6, (Object) null), RepeatMode.Reverse, 0L, 4, (Object) null), "rec-scale", $composer2, InfiniteTransition.$stable | 25008 | (InfiniteRepeatableSpec.$stable << 9), 0);
            BoxKt.Box(BackgroundKt.background-bw27NRU$default(ClipKt.clip(ScaleKt.scale(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(9)), RecDot$lambda$15(scale$delegate)), RoundedCornerShapeKt.getCircleShape()), RecRed, (Shape) null, 2, (Object) null), $composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.dino.prueba.MeetingRecordKt.RecDot.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer, int i) {
                    MeetingRecordKt.RecDot(composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1));
                }
            });
        }
    }

    private static final float RecDot$lambda$15(State<Float> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).floatValue();
    }

    public static final void MeetingLevel(final float level, final boolean summing, Composer $composer, final int $changed) {
        Function0 factory$iv$iv$iv;
        Composer $composer2 = $composer.startRestartGroup(-1566781905);
        ComposerKt.sourceInformation($composer2, "C(MeetingLevel)413@18318L41,414@18382L175,420@18562L563:MeetingRecord.kt#c0lho");
        int $dirty = $changed;
        if (($changed & 14) == 0) {
            $dirty |= $composer2.changed(level) ? 4 : 2;
        }
        if (($changed & 112) == 0) {
            $dirty |= $composer2.changed(summing) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 91) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1566781905, $dirty2, -1, "com.dino.prueba.MeetingLevel (MeetingRecord.kt:412)");
            }
            InfiniteTransition pulse = InfiniteTransitionKt.rememberInfiniteTransition("lvl", $composer2, 6, 0);
            State wave$delegate = InfiniteTransitionKt.animateFloat(pulse, 0.35f, 1.0f, AnimationSpecKt.infiniteRepeatable-9IiC70o$default(AnimationSpecKt.tween$default(700, 0, (Easing) null, 6, (Object) null), RepeatMode.Reverse, 0L, 4, (Object) null), "wave", $composer2, InfiniteTransition.$stable | 25008 | (InfiniteRepeatableSpec.$stable << 9), 0);
            Modifier modifier = SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(22));
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(3));
            int $changed$iv = 438;
            ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontal, centerVertically, $composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            int $changed$iv$iv = (438 << 3) & 112;
            int $i$f$Layout = 0;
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
            ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScope rowScope = RowScopeInstance.INSTANCE;
            int $changed2 = ((438 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 317720502, "C:MeetingRecord.kt#c0lho");
            $composer2.startReplaceGroup(702985709);
            ComposerKt.sourceInformation($composer2, "*423@18835L274");
            int i2 = 0;
            while (i2 < 5) {
                int index = i2;
                int $changed$iv2 = $changed$iv;
                float base = summing ? 0.25f : ((((index % 3) * 0.18f) + 0.35f) * level * MeetingLevel$lambda$16(wave$delegate)) + 0.22f;
                State wave$delegate2 = wave$delegate;
                Modifier modifier2 = SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(3));
                float $this$dp$iv = 6 + (16 * RangesKt.coerceIn(base, 0.18f, 1.0f));
                BoxKt.Box(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.height-3ABfNKs(modifier2, Dp.constructor-impl($this$dp$iv)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(99))), Color.copy-wmQWz5c$default(RecRed, (0.45f * level) + 0.55f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), $composer2, 0);
                i2++;
                $i$f$Layout = $i$f$Layout;
                $changed$iv = $changed$iv2;
                $changed2 = $changed2;
                wave$delegate = wave$delegate2;
                compositeKeyHash$iv$iv = compositeKeyHash$iv$iv;
            }
            $composer2.endReplaceGroup();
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.dino.prueba.MeetingRecordKt.MeetingLevel.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer, int i3) {
                    MeetingRecordKt.MeetingLevel(level, summing, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1));
                }
            });
        }
    }

    private static final float MeetingLevel$lambda$16(State<Float> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MeetStat(final Palette colors, final String value, final String label, final boolean on, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(1263036446);
        ComposerKt.sourceInformation($composer2, "C(MeetStat)P(!1,3)436@19228L713:MeetingRecord.kt#c0lho");
        int $dirty = $changed;
        if (($changed & 14) == 0) {
            $dirty |= $composer2.changed(colors) ? 4 : 2;
        }
        if (($changed & 112) == 0) {
            $dirty |= $composer2.changed(value) ? 32 : 16;
        }
        if (($changed & 896) == 0) {
            $dirty |= $composer2.changed(label) ? 256 : 128;
        }
        if (($changed & 7168) == 0) {
            $dirty |= $composer2.changed(on) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 5851) == 1170 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1263036446, $dirty2, -1, "com.dino.prueba.MeetStat (MeetingRecord.kt:435)");
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(14))), colors.m323getPanel0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(12), Dp.constructor-impl(8));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv);
            } else {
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
            ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScope rowScope = RowScopeInstance.INSTANCE;
            int i2 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -232759792, "C446@19557L7,443@19464L336,451@19866L7,451@19809L126:MeetingRecord.kt#c0lho");
            long j = Color.Companion.getWhite-0d7_KjU();
            CompositionLocal this_$iv = DinoAppKt.getLocalBody();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            TextKt.Text--4IGK_g(value, PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8))), on ? RecRed : colors.m321getMuted0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(7), Dp.constructor-impl(2)), j, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) objConsume, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, (($dirty2 >> 3) & 14) | 200064, 0, 130960);
            long jM321getMuted0d7_KjU = colors.m321getMuted0d7_KjU();
            CompositionLocal this_$iv2 = DinoAppKt.getLocalBody();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer2.consume(this_$iv2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            TextKt.Text--4IGK_g(label, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(8), 0.0f, 0.0f, 0.0f, 14, (Object) null), jM321getMuted0d7_KjU, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume2, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, (($dirty2 >> 6) & 14) | 3120, 0, 130992);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.dino.prueba.MeetingRecordKt.MeetStat.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer, int i3) {
                    MeetingRecordKt.MeetStat(colors, value, label, on, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1));
                }
            });
        }
    }
}
