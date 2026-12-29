package com.dino.prueba;

import android.app.AlarmManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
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
import androidx.compose.foundation.layout.FlowLayoutKt;
import androidx.compose.foundation.layout.FlowRowOverflow;
import androidx.compose.foundation.layout.FlowRowScope;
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
import androidx.compose.material.icons.rounded.CheckKt;
import androidx.compose.material.icons.rounded.CloseKt;
import androidx.compose.material.icons.rounded.DeleteKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.SwitchDefaults;
import androidx.compose.material3.SwitchKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.IntState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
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
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.vector.ImageVector;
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
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: NotifyScreens.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\u001aA\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\nH\u0003¢\u0006\u0002\u0010\u000b\u001a3\u0010\f\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u000fH\u0003¢\u0006\u0002\u0010\u0010\u001aC\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u00152\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\nH\u0003¢\u0006\u0002\u0010\u0016\u001a\u001d\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0005H\u0003¢\u0006\u0002\u0010\u0019\u001a_\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\b2\b\b\u0002\u0010 \u001a\u00020\b2\b\b\u0002\u0010!\u001a\u00020\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u000fH\u0003¢\u0006\u0002\u0010\"\u001a+\u0010#\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u00052\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00010\u000fH\u0007¢\u0006\u0002\u0010&\u001aG\u0010'\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\b2\b\b\u0002\u0010\u001f\u001a\u00020\b2\b\b\u0002\u0010 \u001a\u00020\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u000fH\u0003¢\u0006\u0002\u0010)\u001a+\u0010*\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00010\u000fH\u0003¢\u0006\u0002\u0010&\u001a;\u0010+\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001c2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u000fH\u0003¢\u0006\u0002\u0010,\u001a¡\u0001\u0010-\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\b2\u0006\u00103\u001a\u00020\b2\u0006\u00104\u001a\u00020\b2\u0006\u00105\u001a\u00020\b2\u0006\u00106\u001a\u00020\u00052\u0006\u00107\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u00010\n2\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00010\u000f2\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00010\u000f2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00010\u000f2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00010\u000fH\u0003¢\u0006\u0002\u0010<\u001aI\u0010=\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010.\u001a\u00020/2\u0006\u0010$\u001a\u00020\u00052\u0006\u0010>\u001a\u0002012\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00010\u000f2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00010\u000fH\u0003¢\u0006\u0002\u0010A\u001a+\u0010B\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u00052\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00010\u000fH\u0007¢\u0006\u0002\u0010&\u001a\u0010\u0010C\u001a\u00020\u00052\u0006\u0010>\u001a\u000201H\u0002\u001a\u0018\u0010D\u001a\u00020\u00052\u0006\u0010E\u001a\u00020\u00052\u0006\u0010.\u001a\u00020/H\u0002\u001a\u0010\u0010F\u001a\u00020\u00052\u0006\u0010>\u001a\u000201H\u0002\u001a \u0010G\u001a\u00020\u00052\u0006\u0010>\u001a\u0002012\u0006\u0010.\u001a\u00020/2\u0006\u0010$\u001a\u00020\u0005H\u0002\u001a\b\u0010H\u001a\u000201H\u0002\u001a\u0018\u0010I\u001a\u00020\u00052\u0006\u0010J\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u0005H\u0002\u001a \u0010K\u001a\u00020\u00052\u0006\u0010J\u001a\u00020\u00052\u0006\u0010.\u001a\u00020/2\u0006\u0010$\u001a\u00020\u0005H\u0002\u001a\u0018\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00150M2\b\u0010N\u001a\u0004\u0018\u00010OH\u0002¨\u0006P²\u0006\n\u0010Q\u001a\u00020\bX\u008a\u008e\u0002²\u0006\n\u0010R\u001a\u00020\bX\u008a\u008e\u0002²\u0006\u0010\u0010S\u001a\b\u0012\u0004\u0012\u0002010TX\u008a\u008e\u0002²\u0006\n\u0010U\u001a\u00020\bX\u008a\u008e\u0002²\u0006\f\u00100\u001a\u0004\u0018\u000101X\u008a\u008e\u0002²\u0006\n\u00106\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u00107\u001a\u00020\bX\u008a\u008e\u0002²\u0006\n\u00105\u001a\u00020\bX\u008a\u008e\u0002²\u0006\n\u00103\u001a\u00020\bX\u008a\u008e\u0002²\u0006\n\u00104\u001a\u00020\bX\u008a\u008e\u0002²\u0006\n\u00102\u001a\u00020\bX\u008a\u008e\u0002²\u0006\n\u0010V\u001a\u00020\u0015X\u008a\u008e\u0002"}, d2 = {"AlertSwitch", "", "colors", "Lcom/dino/prueba/Palette;", "title", "", "note", "on", "", "onChange", "Lkotlin/Function1;", "(Lcom/dino/prueba/Palette;Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "Chip", "label", "onClick", "Lkotlin/Function0;", "(Lcom/dino/prueba/Palette;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Field", "value", "hint", "minLines", "", "(Lcom/dino/prueba/Palette;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "FieldLabel", "text", "(Lcom/dino/prueba/Palette;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "GhostBtn", "modifier", "Landroidx/compose/ui/Modifier;", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "enabled", "danger", "filled", "(Lcom/dino/prueba/Palette;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/vector/ImageVector;ZZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "NotificationsScreen", "lang", "onBack", "(Lcom/dino/prueba/Palette;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Pill", "primary", "(Lcom/dino/prueba/Palette;Ljava/lang/String;ZZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "ScreenHead", "Seg", "(Lcom/dino/prueba/Palette;Ljava/lang/String;ZLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "TaskEditor", "t", "Lcom/dino/prueba/TaskTexts;", "draft", "Lorg/json/JSONObject;", "telegramBought", "saving", "testing", "sureDelete", "message", "error", "onSave", "onCancel", "onDelete", "onTest", "(Lcom/dino/prueba/Palette;Lcom/dino/prueba/TaskTexts;Lorg/json/JSONObject;ZZZZLjava/lang/String;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "TaskRow", "task", "onToggle", "onOpen", "(Lcom/dino/prueba/Palette;Lcom/dino/prueba/TaskTexts;Ljava/lang/String;Lorg/json/JSONObject;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "TasksScreen", "actionKind", "actionLabel", "kind", "actionValue", "describeUi", "emptyDraft", "formatDate", "iso", "formatNext", "ints", "", "array", "Lorg/json/JSONArray;", "app_debug", "netOn", "tasksOn", "tasks", "", "viewDone", "tick"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class NotifyScreensKt {
    public static final void NotificationsScreen(final Palette colors, final String lang, final Function0<Unit> function0, Composer $composer, final int $changed) throws JSONException {
        Object value$iv;
        Object value$iv2;
        Object value$iv3;
        Intrinsics.checkNotNullParameter(colors, "colors");
        Intrinsics.checkNotNullParameter(lang, "lang");
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Composer $composer2 = $composer.startRestartGroup(2114359188);
        ComposerKt.sourceInformation($composer2, "C(NotificationsScreen)71@3030L7,72@3054L31,73@3103L46,74@3169L49,80@3373L21,75@3223L792:NotifyScreens.kt#c0lho");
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
                ComposerKt.traceEventStart(2114359188, $dirty2, -1, "com.dino.prueba.NotificationsScreen (NotifyScreens.kt:69)");
            }
            NotifTexts t = NotifTexts.INSTANCE.of(lang);
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context context = (Context) objConsume;
            $composer2.startReplaceGroup(2100515985);
            ComposerKt.sourceInformation($composer2, "CC(remember):NotifyScreens.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                value$iv = new UserStore(context);
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            final UserStore store = (UserStore) value$iv;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(2100517568);
            ComposerKt.sourceInformation($composer2, "CC(remember):NotifyScreens.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                value$iv2 = SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(store.alertaRed()), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv2;
            }
            final MutableState netOn$delegate = (MutableState) value$iv2;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(2100519683);
            ComposerKt.sourceInformation($composer2, "CC(remember):NotifyScreens.kt#9igjgp");
            Object it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                value$iv3 = SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(store.alertaTareas()), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv3);
            } else {
                value$iv3 = it$iv3;
            }
            final MutableState tasksOn$delegate = (MutableState) value$iv3;
            $composer2.endReplaceGroup();
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4$default(ScrollKt.verticalScroll$default(WindowInsetsPadding_androidKt.navigationBarsPadding(WindowInsetsPadding_androidKt.statusBarsPadding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null))), ScrollKt.rememberScrollState(0, $composer2, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null), Dp.constructor-impl(18), 0.0f, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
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
            ComposerKt.sourceInformationMarkerStart($composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i2 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 77833191, "C83@3454L35,84@3498L22,85@3587L7,85@3529L129,86@3667L122,90@3798L30,91@3837L133,95@3979L30:NotifyScreens.kt#c0lho");
            ScreenHead(colors, t.getTitle(), function0, $composer2, ($dirty2 & 896) | ($dirty2 & 14));
            DeviceIdBannerKt.DeviceIdBanner(colors, $composer2, $dirty2 & 14);
            String note = t.getNote();
            long jM321getMuted0d7_KjU = colors.m321getMuted0d7_KjU();
            CompositionLocal this_$iv2 = DinoAppKt.getLocalBody();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer2.consume(this_$iv2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            TextKt.Text--4IGK_g(note, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, 0.0f, Dp.constructor-impl(14), 7, (Object) null), jM321getMuted0d7_KjU, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume2, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3120, 0, 130992);
            AlertSwitch(colors, t.getNetSection(), t.getNetNote(), NotificationsScreen$lambda$2(netOn$delegate), new Function1<Boolean, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$NotificationsScreen$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object p1) throws JSONException {
                    invoke(((Boolean) p1).booleanValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(boolean it) throws JSONException {
                    NotifyScreensKt.NotificationsScreen$lambda$3(netOn$delegate, it);
                    store.saveAlertaRed(it);
                }
            }, $composer2, $dirty2 & 14);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer2, 6);
            AlertSwitch(colors, t.getTasksSection(), t.getTasksNote(), NotificationsScreen$lambda$5(tasksOn$delegate), new Function1<Boolean, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$NotificationsScreen$1$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object p1) throws JSONException {
                    invoke(((Boolean) p1).booleanValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(boolean it) throws JSONException {
                    NotifyScreensKt.NotificationsScreen$lambda$6(tasksOn$delegate, it);
                    store.saveAlertaTareas(it);
                }
            }, $composer2, $dirty2 & 14);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), $composer2, 6);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.dino.prueba.NotifyScreensKt.NotificationsScreen.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws JSONException {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer, int i3) throws JSONException {
                    NotifyScreensKt.NotificationsScreen(colors, lang, function0, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1));
                }
            });
        }
    }

    private static final boolean NotificationsScreen$lambda$2(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void NotificationsScreen$lambda$3(MutableState<Boolean> mutableState, boolean value) {
        Object value$iv = Boolean.valueOf(value);
        mutableState.setValue(value$iv);
    }

    private static final boolean NotificationsScreen$lambda$5(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void NotificationsScreen$lambda$6(MutableState<Boolean> mutableState, boolean value) {
        Object value$iv = Boolean.valueOf(value);
        mutableState.setValue(value$iv);
    }

    /* JADX WARN: Code duplicated, block: B:142:0x0745  */
    /* JADX WARN: Code duplicated, block: B:144:0x07e6  */
    /* JADX WARN: Code duplicated, block: B:147:0x07f2  */
    /* JADX WARN: Code duplicated, block: B:148:0x07f6  */
    /* JADX WARN: Code duplicated, block: B:151:0x0825  */
    /* JADX WARN: Code duplicated, block: B:154:0x0838  */
    /* JADX WARN: Code duplicated, block: B:155:0x083b  */
    /* JADX WARN: Code duplicated, block: B:158:0x097d  */
    /* JADX WARN: Code duplicated, block: B:161:0x0a10  */
    /* JADX WARN: Code duplicated, block: B:164:0x0a1c  */
    /* JADX WARN: Code duplicated, block: B:165:0x0a20  */
    /* JADX WARN: Code duplicated, block: B:176:0x0aed  */
    /* JADX WARN: Code duplicated, block: B:177:0x0b03  */
    /* JADX WARN: Code duplicated, block: B:180:0x0b6e  */
    /* JADX WARN: Code duplicated, block: B:181:0x0b7e  */
    /* JADX WARN: Code duplicated, block: B:184:0x0bf3  */
    /* JADX WARN: Code duplicated, block: B:185:0x0c05  */
    /* JADX WARN: Code duplicated, block: B:188:0x0c50  */
    /* JADX WARN: Code duplicated, block: B:192:0x0cb9 A[LOOP:1: B:190:0x0cb3->B:192:0x0cb9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:195:0x0d45  */
    /* JADX WARN: Code duplicated, block: B:197:0x0d4f  */
    /* JADX WARN: Code duplicated, block: B:198:0x0d54  */
    /* JADX WARN: Code duplicated, block: B:202:0x0dd3  */
    public static final void TasksScreen(final Palette colors, final String lang, final Function0<Unit> function0, Composer $composer, final int $changed) throws JSONException {
        Object value$iv$iv;
        Object value$iv;
        Object value$iv2;
        Object value$iv3;
        Object value$iv4;
        Object value$iv5;
        Object value$iv6;
        Object value$iv7;
        Object value$iv8;
        Object value$iv9;
        Object value$iv10;
        boolean z;
        Object value$iv11;
        Function0 factory$iv$iv$iv;
        MeasurePolicy measurePolicy$iv;
        Composer $composer2;
        String str;
        Context context;
        int i;
        Composer $composer$iv;
        String str2;
        Composer $composer3;
        int compositeKeyHash$iv$iv;
        Function0 factory$iv$iv$iv2;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        Composer $composer$iv2;
        Object value$iv12;
        final MutableState viewDone$delegate;
        Object value$iv13;
        Composer $this$cache$iv;
        Object it$iv;
        final MutableState draft$delegate;
        final MutableState message$delegate;
        Object value$iv14;
        Composer $composer4;
        List $this$forEach$iv;
        final Function0<Unit> function1;
        MutableState message$delegate2;
        final int i2;
        long jM321getMuted0d7_KjU;
        int compositeKeyHash$iv$iv2;
        CompositionLocalMap localMap$iv$iv;
        Function0 factory$iv$iv$iv3;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        CompositionLocalMap localMap$iv$iv2;
        Object value$iv15;
        Object value$iv16;
        Intrinsics.checkNotNullParameter(colors, "colors");
        Intrinsics.checkNotNullParameter(lang, "lang");
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Composer $composer5 = $composer.startRestartGroup(1918852538);
        ComposerKt.sourceInformation($composer5, "C(TasksScreen)102@4162L7,103@4186L24,104@4228L49,105@4298L34,106@4350L46,107@4416L31,108@4465L34,109@4522L34,110@4575L34,111@4629L34,112@4690L34,113@4741L33,114@4793L166,128@5244L106,208@8090L21,203@7940L2798:NotifyScreens.kt#c0lho");
        int $dirty = $changed;
        if (($changed & 14) == 0) {
            $dirty |= $composer5.changed(colors) ? 4 : 2;
        }
        if (($changed & 112) == 0) {
            $dirty |= $composer5.changed(lang) ? 32 : 16;
        }
        if (($changed & 896) == 0) {
            $dirty |= $composer5.changedInstance(function0) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 731) == 146 && $composer5.getSkipping()) {
            $composer5.skipToGroupEnd();
            $composer2 = $composer5;
            i2 = $changed;
            function1 = function0;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1918852538, $dirty2, -1, "com.dino.prueba.TasksScreen (NotifyScreens.kt:100)");
            }
            final TaskTexts t = TaskTexts.INSTANCE.of(lang);
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer5, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer5.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer5);
            final Context context2 = (Context) objConsume;
            ComposerKt.sourceInformationMarkerStart($composer5, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer5, -954367824, "CC(remember):Effects.kt#9igjgp");
            Object it$iv$iv = $composer5.rememberedValue();
            if (it$iv$iv == Composer.Companion.getEmpty()) {
                value$iv$iv = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer5));
                $composer5.updateRememberedValue(value$iv$iv);
            } else {
                value$iv$iv = it$iv$iv;
            }
            CompositionScopedCoroutineScopeCanceller wrapper$iv = (CompositionScopedCoroutineScopeCanceller) value$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer5);
            final CoroutineScope scope = wrapper$iv.getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd($composer5);
            $composer5.startReplaceGroup(-597498359);
            ComposerKt.sourceInformation($composer5, "CC(remember):NotifyScreens.kt#9igjgp");
            Object it$iv2 = $composer5.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                value$iv = SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer5.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv2;
            }
            final MutableState tasks$delegate = (MutableState) value$iv;
            $composer5.endReplaceGroup();
            $composer5.startReplaceGroup(-597496134);
            ComposerKt.sourceInformation($composer5, "CC(remember):NotifyScreens.kt#9igjgp");
            Object it$iv3 = $composer5.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                value$iv2 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer5.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv3;
            }
            MutableState viewDone$delegate2 = (MutableState) value$iv2;
            $composer5.endReplaceGroup();
            $composer5.startReplaceGroup(-597494458);
            ComposerKt.sourceInformation($composer5, "CC(remember):NotifyScreens.kt#9igjgp");
            Object it$iv4 = $composer5.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                value$iv3 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer5.updateRememberedValue(value$iv3);
            } else {
                value$iv3 = it$iv4;
            }
            final MutableState draft$delegate2 = (MutableState) value$iv3;
            $composer5.endReplaceGroup();
            $composer5.startReplaceGroup(-597492361);
            ComposerKt.sourceInformation($composer5, "CC(remember):NotifyScreens.kt#9igjgp");
            Object it$iv5 = $composer5.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                value$iv4 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer5.updateRememberedValue(value$iv4);
            } else {
                value$iv4 = it$iv5;
            }
            final MutableState message$delegate3 = (MutableState) value$iv4;
            $composer5.endReplaceGroup();
            $composer5.startReplaceGroup(-597490790);
            ComposerKt.sourceInformation($composer5, "CC(remember):NotifyScreens.kt#9igjgp");
            Object it$iv6 = $composer5.rememberedValue();
            if (it$iv6 == Composer.Companion.getEmpty()) {
                value$iv5 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer5.updateRememberedValue(value$iv5);
            } else {
                value$iv5 = it$iv6;
            }
            final MutableState error$delegate = (MutableState) value$iv5;
            $composer5.endReplaceGroup();
            $composer5.startReplaceGroup(-597488966);
            ComposerKt.sourceInformation($composer5, "CC(remember):NotifyScreens.kt#9igjgp");
            Object it$iv7 = $composer5.rememberedValue();
            if (it$iv7 == Composer.Companion.getEmpty()) {
                value$iv6 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer5.updateRememberedValue(value$iv6);
            } else {
                value$iv6 = it$iv7;
            }
            final MutableState sureDelete$delegate = (MutableState) value$iv6;
            $composer5.endReplaceGroup();
            $composer5.startReplaceGroup(-597487270);
            ComposerKt.sourceInformation($composer5, "CC(remember):NotifyScreens.kt#9igjgp");
            Object it$iv8 = $composer5.rememberedValue();
            if (it$iv8 == Composer.Companion.getEmpty()) {
                value$iv7 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer5.updateRememberedValue(value$iv7);
            } else {
                value$iv7 = it$iv8;
            }
            final MutableState saving$delegate = (MutableState) value$iv7;
            $composer5.endReplaceGroup();
            $composer5.startReplaceGroup(-597485542);
            ComposerKt.sourceInformation($composer5, "CC(remember):NotifyScreens.kt#9igjgp");
            Object it$iv9 = $composer5.rememberedValue();
            if (it$iv9 == Composer.Companion.getEmpty()) {
                value$iv8 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer5.updateRememberedValue(value$iv8);
            } else {
                value$iv8 = it$iv9;
            }
            final MutableState testing$delegate = (MutableState) value$iv8;
            $composer5.endReplaceGroup();
            $composer5.startReplaceGroup(-597483590);
            ComposerKt.sourceInformation($composer5, "CC(remember):NotifyScreens.kt#9igjgp");
            Object it$iv10 = $composer5.rememberedValue();
            if (it$iv10 == Composer.Companion.getEmpty()) {
                value$iv9 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer5.updateRememberedValue(value$iv9);
            } else {
                value$iv9 = it$iv10;
            }
            final MutableState telegramBought$delegate = (MutableState) value$iv9;
            $composer5.endReplaceGroup();
            $composer5.startReplaceGroup(-597481959);
            ComposerKt.sourceInformation($composer5, "CC(remember):NotifyScreens.kt#9igjgp");
            Object it$iv11 = $composer5.rememberedValue();
            if (it$iv11 == Composer.Companion.getEmpty()) {
                value$iv10 = SnapshotIntStateKt.mutableIntStateOf(0);
                $composer5.updateRememberedValue(value$iv10);
            } else {
                value$iv10 = it$iv11;
            }
            final MutableIntState tick$delegate = (MutableIntState) value$iv10;
            $composer5.endReplaceGroup();
            int iTasksScreen$lambda$36 = TasksScreen$lambda$36(tick$delegate);
            $composer5.startReplaceGroup(-597480162);
            ComposerKt.sourceInformation($composer5, "CC(remember):NotifyScreens.kt#9igjgp");
            boolean invalid$iv = $composer5.changed(iTasksScreen$lambda$36);
            Object it$iv12 = $composer5.rememberedValue();
            if (invalid$iv || it$iv12 == Composer.Companion.getEmpty()) {
                if (Build.VERSION.SDK_INT < 31) {
                    z = true;
                } else {
                    AlarmManager alarmManager = (AlarmManager) context2.getSystemService(AlarmManager.class);
                    z = !(alarmManager != null && !alarmManager.canScheduleExactAlarms());
                }
                value$iv11 = Boolean.valueOf(z);
                $composer5.updateRememberedValue(value$iv11);
            } else {
                value$iv11 = it$iv12;
            }
            boolean exactOk = ((Boolean) value$iv11).booleanValue();
            $composer5.endReplaceGroup();
            EffectsKt.LaunchedEffect(Unit.INSTANCE, new C01661(scope, context2, tasks$delegate, telegramBought$delegate, null), $composer5, 70);
            final JSONObject current = TasksScreen$lambda$15(draft$delegate2);
            $composer5.startReplaceGroup(-597459089);
            ComposerKt.sourceInformation($composer5, "139@5539L14,163@6492L108,137@5411L2403");
            if (current != null) {
                boolean zTasksScreen$lambda$33 = TasksScreen$lambda$33(telegramBought$delegate);
                boolean zTasksScreen$lambda$27 = TasksScreen$lambda$27(saving$delegate);
                boolean zTasksScreen$lambda$30 = TasksScreen$lambda$30(testing$delegate);
                boolean zTasksScreen$lambda$24 = TasksScreen$lambda$24(sureDelete$delegate);
                String strTasksScreen$lambda$18 = TasksScreen$lambda$18(message$delegate3);
                boolean zTasksScreen$lambda$21 = TasksScreen$lambda$21(error$delegate);
                $composer5.startReplaceGroup(-597456442);
                ComposerKt.sourceInformation($composer5, "CC(remember):NotifyScreens.kt#9igjgp");
                Object it$iv13 = $composer5.rememberedValue();
                if (it$iv13 == Composer.Companion.getEmpty()) {
                    value$iv15 = (Function1) new Function1<JSONObject, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TasksScreen$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                            invoke((JSONObject) p1);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(JSONObject it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            NotifyScreensKt.TasksScreen$lambda$16(draft$delegate2, it);
                        }
                    };
                    $composer5.updateRememberedValue(value$iv15);
                } else {
                    value$iv15 = it$iv13;
                }
                Function1 function2 = (Function1) value$iv15;
                $composer5.endReplaceGroup();
                Function0<Unit> function3 = new Function0<Unit>() { // from class: com.dino.prueba.NotifyScreensKt.TasksScreen.3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m297invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m297invoke() {
                        NotifyScreensKt.TasksScreen$lambda$28(saving$delegate, true);
                        NotifyScreensKt.TasksScreen$lambda$19(message$delegate3, "");
                        BuildersKt.launch$default(scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(current, t, context2, draft$delegate2, sureDelete$delegate, message$delegate3, error$delegate, scope, tasks$delegate, telegramBought$delegate, saving$delegate, null), 3, (Object) null);
                    }

                    /* JADX INFO: renamed from: com.dino.prueba.NotifyScreensKt$TasksScreen$3$1, reason: invalid class name */
                    /* JADX INFO: compiled from: NotifyScreens.kt */
                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                    @DebugMetadata(c = "com.dino.prueba.NotifyScreensKt$TasksScreen$3$1", f = "NotifyScreens.kt", i = {}, l = {147}, m = "invokeSuspend", n = {}, s = {})
                    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                        final /* synthetic */ Context $context;
                        final /* synthetic */ JSONObject $current;
                        final /* synthetic */ MutableState<JSONObject> $draft$delegate;
                        final /* synthetic */ MutableState<Boolean> $error$delegate;
                        final /* synthetic */ MutableState<String> $message$delegate;
                        final /* synthetic */ MutableState<Boolean> $saving$delegate;
                        final /* synthetic */ CoroutineScope $scope;
                        final /* synthetic */ MutableState<Boolean> $sureDelete$delegate;
                        final /* synthetic */ TaskTexts $t;
                        final /* synthetic */ MutableState<List<JSONObject>> $tasks$delegate;
                        final /* synthetic */ MutableState<Boolean> $telegramBought$delegate;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        AnonymousClass1(JSONObject jSONObject, TaskTexts taskTexts, Context context, MutableState<JSONObject> mutableState, MutableState<Boolean> mutableState2, MutableState<String> mutableState3, MutableState<Boolean> mutableState4, CoroutineScope coroutineScope, MutableState<List<JSONObject>> mutableState5, MutableState<Boolean> mutableState6, MutableState<Boolean> mutableState7, Continuation<? super AnonymousClass1> continuation) {
                            super(2, continuation);
                            this.$current = jSONObject;
                            this.$t = taskTexts;
                            this.$context = context;
                            this.$draft$delegate = mutableState;
                            this.$sureDelete$delegate = mutableState2;
                            this.$message$delegate = mutableState3;
                            this.$error$delegate = mutableState4;
                            this.$scope = coroutineScope;
                            this.$tasks$delegate = mutableState5;
                            this.$telegramBought$delegate = mutableState6;
                            this.$saving$delegate = mutableState7;
                        }

                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            return new AnonymousClass1(this.$current, this.$t, this.$context, this.$draft$delegate, this.$sureDelete$delegate, this.$message$delegate, this.$error$delegate, this.$scope, this.$tasks$delegate, this.$telegramBought$delegate, this.$saving$delegate, continuation);
                        }

                        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                        }

                        /* JADX WARN: Code duplicated, block: B:26:0x0080 A[Catch: all -> 0x0019, TryCatch #1 {all -> 0x0019, blocks: (B:7:0x0015, B:18:0x0049, B:24:0x0078, B:26:0x0080, B:28:0x008a, B:29:0x0090, B:32:0x009a, B:31:0x0094), top: B:37:0x0015 }] */
                        /* JADX WARN: Code duplicated, block: B:28:0x008a A[Catch: all -> 0x0019, TryCatch #1 {all -> 0x0019, blocks: (B:7:0x0015, B:18:0x0049, B:24:0x0078, B:26:0x0080, B:28:0x008a, B:29:0x0090, B:32:0x009a, B:31:0x0094), top: B:37:0x0015 }] */
                        /* JADX WARN: Code duplicated, block: B:31:0x0094 A[Catch: all -> 0x0019, TryCatch #1 {all -> 0x0019, blocks: (B:7:0x0015, B:18:0x0049, B:24:0x0078, B:26:0x0080, B:28:0x008a, B:29:0x0090, B:32:0x009a, B:31:0x0094), top: B:37:0x0015 }] */
                        public final Object invokeSuspend(Object $result) throws Throwable {
                            Throwable th;
                            AnonymousClass1 anonymousClass1;
                            Exception caught;
                            String message;
                            String fail;
                            String fail2;
                            TaskTexts taskTexts;
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            switch (this.label) {
                                case 0:
                                    ResultKt.throwOnFailure($result);
                                    try {
                                        String id = this.$current.optString("id");
                                        this.label = 1;
                                        if (BuildersKt.withContext(Dispatchers.getIO(), new C00081(id, this.$context, this.$current, null), (Continuation) this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        anonymousClass1 = this;
                                        NotifyScreensKt.TasksScreen$lambda$16(anonymousClass1.$draft$delegate, null);
                                        NotifyScreensKt.TasksScreen$lambda$25(anonymousClass1.$sureDelete$delegate, false);
                                        NotifyScreensKt.TasksScreen$lambda$19(anonymousClass1.$message$delegate, anonymousClass1.$t.getSaved());
                                        NotifyScreensKt.TasksScreen$lambda$22(anonymousClass1.$error$delegate, false);
                                        NotifyScreensKt.TasksScreen$reload(anonymousClass1.$scope, anonymousClass1.$context, anonymousClass1.$tasks$delegate, anonymousClass1.$telegramBought$delegate);
                                        NotifyScreensKt.TasksScreen$lambda$28(anonymousClass1.$saving$delegate, false);
                                        return Unit.INSTANCE;
                                    } catch (Exception e) {
                                        caught = e;
                                        anonymousClass1 = this;
                                        MutableState<String> mutableState = anonymousClass1.$message$delegate;
                                        message = caught.getMessage();
                                        if (message != null) {
                                            fail2 = message;
                                            taskTexts = anonymousClass1.$t;
                                            if (kotlin.text.StringsKt.isBlank(fail2)) {
                                                fail2 = taskTexts.getFail();
                                            }
                                            fail = fail2;
                                            if (fail == null) {
                                                fail = anonymousClass1.$t.getFail();
                                            }
                                        } else {
                                            fail = anonymousClass1.$t.getFail();
                                        }
                                        NotifyScreensKt.TasksScreen$lambda$19(mutableState, fail);
                                        NotifyScreensKt.TasksScreen$lambda$22(anonymousClass1.$error$delegate, true);
                                    } catch (Throwable th2) {
                                        th = th2;
                                        anonymousClass1 = this;
                                        NotifyScreensKt.TasksScreen$lambda$28(anonymousClass1.$saving$delegate, false);
                                        throw th;
                                    }
                                    break;
                                case 1:
                                    anonymousClass1 = this;
                                    try {
                                        try {
                                            ResultKt.throwOnFailure($result);
                                            NotifyScreensKt.TasksScreen$lambda$16(anonymousClass1.$draft$delegate, null);
                                            NotifyScreensKt.TasksScreen$lambda$25(anonymousClass1.$sureDelete$delegate, false);
                                            NotifyScreensKt.TasksScreen$lambda$19(anonymousClass1.$message$delegate, anonymousClass1.$t.getSaved());
                                            NotifyScreensKt.TasksScreen$lambda$22(anonymousClass1.$error$delegate, false);
                                            NotifyScreensKt.TasksScreen$reload(anonymousClass1.$scope, anonymousClass1.$context, anonymousClass1.$tasks$delegate, anonymousClass1.$telegramBought$delegate);
                                            break;
                                        } catch (Exception e2) {
                                            caught = e2;
                                            MutableState<String> mutableState2 = anonymousClass1.$message$delegate;
                                            message = caught.getMessage();
                                            if (message != null) {
                                                fail2 = message;
                                                taskTexts = anonymousClass1.$t;
                                                if (kotlin.text.StringsKt.isBlank(fail2)) {
                                                    fail2 = taskTexts.getFail();
                                                }
                                                fail = fail2;
                                                if (fail == null) {
                                                    fail = anonymousClass1.$t.getFail();
                                                }
                                            } else {
                                                fail = anonymousClass1.$t.getFail();
                                            }
                                            NotifyScreensKt.TasksScreen$lambda$19(mutableState2, fail);
                                            NotifyScreensKt.TasksScreen$lambda$22(anonymousClass1.$error$delegate, true);
                                            break;
                                        }
                                        NotifyScreensKt.TasksScreen$lambda$28(anonymousClass1.$saving$delegate, false);
                                        return Unit.INSTANCE;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        NotifyScreensKt.TasksScreen$lambda$28(anonymousClass1.$saving$delegate, false);
                                        throw th;
                                    }
                                default:
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        }

                        /* JADX INFO: renamed from: com.dino.prueba.NotifyScreensKt$TasksScreen$3$1$1, reason: invalid class name and collision with other inner class name */
                        /* JADX INFO: compiled from: NotifyScreens.kt */
                        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lorg/json/JSONObject;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                        @DebugMetadata(c = "com.dino.prueba.NotifyScreensKt$TasksScreen$3$1$1", f = "NotifyScreens.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                        static final class C00081 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super JSONObject>, Object> {
                            final /* synthetic */ Context $context;
                            final /* synthetic */ JSONObject $current;
                            final /* synthetic */ String $id;
                            int label;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            C00081(String str, Context context, JSONObject jSONObject, Continuation<? super C00081> continuation) {
                                super(2, continuation);
                                this.$id = str;
                                this.$context = context;
                                this.$current = jSONObject;
                            }

                            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                return new C00081(this.$id, this.$context, this.$current, continuation);
                            }

                            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super JSONObject> continuation) {
                                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                            }

                            public final Object invokeSuspend(Object obj) {
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0:
                                        ResultKt.throwOnFailure(obj);
                                        String str = this.$id;
                                        Intrinsics.checkNotNullExpressionValue(str, "$id");
                                        if (kotlin.text.StringsKt.isBlank(str)) {
                                            return TaskStore.INSTANCE.create(this.$context, this.$current);
                                        }
                                        TaskStore taskStore = TaskStore.INSTANCE;
                                        Context context = this.$context;
                                        String str2 = this.$id;
                                        Intrinsics.checkNotNullExpressionValue(str2, "$id");
                                        return taskStore.update(context, str2, this.$current);
                                    default:
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                            }
                        }
                    }
                };
                $composer5.startReplaceGroup(-597425852);
                ComposerKt.sourceInformation($composer5, "CC(remember):NotifyScreens.kt#9igjgp");
                Object it$iv14 = $composer5.rememberedValue();
                if (it$iv14 == Composer.Companion.getEmpty()) {
                    value$iv16 = new Function0<Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TasksScreen$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m298invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m298invoke() {
                            NotifyScreensKt.TasksScreen$lambda$16(draft$delegate2, null);
                            NotifyScreensKt.TasksScreen$lambda$25(sureDelete$delegate, false);
                            NotifyScreensKt.TasksScreen$lambda$19(message$delegate3, "");
                        }
                    };
                    $composer5.updateRememberedValue(value$iv16);
                } else {
                    value$iv16 = it$iv14;
                }
                $composer5.endReplaceGroup();
                TaskEditor(colors, t, current, zTasksScreen$lambda$33, zTasksScreen$lambda$27, zTasksScreen$lambda$30, zTasksScreen$lambda$24, strTasksScreen$lambda$18, zTasksScreen$lambda$21, function2, function3, (Function0) value$iv16, new Function0<Unit>() { // from class: com.dino.prueba.NotifyScreensKt.TasksScreen.5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m299invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m299invoke() {
                        if (!NotifyScreensKt.TasksScreen$lambda$24(sureDelete$delegate)) {
                            NotifyScreensKt.TasksScreen$lambda$25(sureDelete$delegate, true);
                        } else {
                            BuildersKt.launch$default(scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(context2, current, draft$delegate2, sureDelete$delegate, scope, tasks$delegate, telegramBought$delegate, null), 3, (Object) null);
                        }
                    }

                    /* JADX INFO: renamed from: com.dino.prueba.NotifyScreensKt$TasksScreen$5$1, reason: invalid class name */
                    /* JADX INFO: compiled from: NotifyScreens.kt */
                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                    @DebugMetadata(c = "com.dino.prueba.NotifyScreensKt$TasksScreen$5$1", f = "NotifyScreens.kt", i = {}, l = {175}, m = "invokeSuspend", n = {}, s = {})
                    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                        final /* synthetic */ Context $context;
                        final /* synthetic */ JSONObject $current;
                        final /* synthetic */ MutableState<JSONObject> $draft$delegate;
                        final /* synthetic */ CoroutineScope $scope;
                        final /* synthetic */ MutableState<Boolean> $sureDelete$delegate;
                        final /* synthetic */ MutableState<List<JSONObject>> $tasks$delegate;
                        final /* synthetic */ MutableState<Boolean> $telegramBought$delegate;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        AnonymousClass1(Context context, JSONObject jSONObject, MutableState<JSONObject> mutableState, MutableState<Boolean> mutableState2, CoroutineScope coroutineScope, MutableState<List<JSONObject>> mutableState3, MutableState<Boolean> mutableState4, Continuation<? super AnonymousClass1> continuation) {
                            super(2, continuation);
                            this.$context = context;
                            this.$current = jSONObject;
                            this.$draft$delegate = mutableState;
                            this.$sureDelete$delegate = mutableState2;
                            this.$scope = coroutineScope;
                            this.$tasks$delegate = mutableState3;
                            this.$telegramBought$delegate = mutableState4;
                        }

                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            return new AnonymousClass1(this.$context, this.$current, this.$draft$delegate, this.$sureDelete$delegate, this.$scope, this.$tasks$delegate, this.$telegramBought$delegate, continuation);
                        }

                        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                        }

                        /* JADX INFO: renamed from: com.dino.prueba.NotifyScreensKt$TasksScreen$5$1$1, reason: invalid class name and collision with other inner class name */
                        /* JADX INFO: compiled from: NotifyScreens.kt */
                        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                        @DebugMetadata(c = "com.dino.prueba.NotifyScreensKt$TasksScreen$5$1$1", f = "NotifyScreens.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                        static final class C00091 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
                            final /* synthetic */ Context $context;
                            final /* synthetic */ JSONObject $current;
                            int label;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            C00091(Context context, JSONObject jSONObject, Continuation<? super C00091> continuation) {
                                super(2, continuation);
                                this.$context = context;
                                this.$current = jSONObject;
                            }

                            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                return new C00091(this.$context, this.$current, continuation);
                            }

                            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
                                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                            }

                            public final Object invokeSuspend(Object obj) {
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0:
                                        ResultKt.throwOnFailure(obj);
                                        TaskStore taskStore = TaskStore.INSTANCE;
                                        Context context = this.$context;
                                        String strOptString = this.$current.optString("id");
                                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                                        return Boxing.boxBoolean(taskStore.delete(context, strOptString));
                                    default:
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                            }
                        }

                        public final Object invokeSuspend(Object $result) {
                            AnonymousClass1 anonymousClass1;
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            switch (this.label) {
                                case 0:
                                    ResultKt.throwOnFailure($result);
                                    this.label = 1;
                                    if (BuildersKt.withContext(Dispatchers.getIO(), new C00091(this.$context, this.$current, null), (Continuation) this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    anonymousClass1 = this;
                                    break;
                                    break;
                                case 1:
                                    anonymousClass1 = this;
                                    ResultKt.throwOnFailure($result);
                                    break;
                                default:
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            NotifyScreensKt.TasksScreen$lambda$16(anonymousClass1.$draft$delegate, null);
                            NotifyScreensKt.TasksScreen$lambda$25(anonymousClass1.$sureDelete$delegate, false);
                            NotifyScreensKt.TasksScreen$reload(anonymousClass1.$scope, anonymousClass1.$context, anonymousClass1.$tasks$delegate, anonymousClass1.$telegramBought$delegate);
                            return Unit.INSTANCE;
                        }
                    }
                }, new Function0<Unit>() { // from class: com.dino.prueba.NotifyScreensKt.TasksScreen.6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m300invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m300invoke() {
                        NotifyScreensKt.TasksScreen$lambda$31(testing$delegate, true);
                        NotifyScreensKt.TasksScreen$lambda$19(message$delegate3, Intrinsics.areEqual(NotifyScreensKt.actionKind(current), "ia") ? t.getAiRunning() : t.getTested());
                        NotifyScreensKt.TasksScreen$lambda$22(error$delegate, false);
                        BuildersKt.launch$default(scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(t, context2, current, message$delegate3, error$delegate, scope, tasks$delegate, telegramBought$delegate, testing$delegate, null), 3, (Object) null);
                    }

                    /* JADX INFO: renamed from: com.dino.prueba.NotifyScreensKt$TasksScreen$6$1, reason: invalid class name */
                    /* JADX INFO: compiled from: NotifyScreens.kt */
                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                    @DebugMetadata(c = "com.dino.prueba.NotifyScreensKt$TasksScreen$6$1", f = "NotifyScreens.kt", i = {}, l = {187}, m = "invokeSuspend", n = {}, s = {})
                    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                        final /* synthetic */ Context $context;
                        final /* synthetic */ JSONObject $current;
                        final /* synthetic */ MutableState<Boolean> $error$delegate;
                        final /* synthetic */ MutableState<String> $message$delegate;
                        final /* synthetic */ CoroutineScope $scope;
                        final /* synthetic */ TaskTexts $t;
                        final /* synthetic */ MutableState<List<JSONObject>> $tasks$delegate;
                        final /* synthetic */ MutableState<Boolean> $telegramBought$delegate;
                        final /* synthetic */ MutableState<Boolean> $testing$delegate;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        AnonymousClass1(TaskTexts taskTexts, Context context, JSONObject jSONObject, MutableState<String> mutableState, MutableState<Boolean> mutableState2, CoroutineScope coroutineScope, MutableState<List<JSONObject>> mutableState3, MutableState<Boolean> mutableState4, MutableState<Boolean> mutableState5, Continuation<? super AnonymousClass1> continuation) {
                            super(2, continuation);
                            this.$t = taskTexts;
                            this.$context = context;
                            this.$current = jSONObject;
                            this.$message$delegate = mutableState;
                            this.$error$delegate = mutableState2;
                            this.$scope = coroutineScope;
                            this.$tasks$delegate = mutableState3;
                            this.$telegramBought$delegate = mutableState4;
                            this.$testing$delegate = mutableState5;
                        }

                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            return new AnonymousClass1(this.$t, this.$context, this.$current, this.$message$delegate, this.$error$delegate, this.$scope, this.$tasks$delegate, this.$telegramBought$delegate, this.$testing$delegate, continuation);
                        }

                        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                        }

                        /* JADX WARN: Code duplicated, block: B:20:0x0052 A[Catch: all -> 0x008f, Exception -> 0x0095, TryCatch #5 {Exception -> 0x0095, all -> 0x008f, blocks: (B:18:0x0045, B:20:0x0052, B:22:0x0076, B:21:0x0059), top: B:46:0x0045 }] */
                        /* JADX WARN: Code duplicated, block: B:21:0x0059 A[Catch: all -> 0x008f, Exception -> 0x0095, TryCatch #5 {Exception -> 0x0095, all -> 0x008f, blocks: (B:18:0x0045, B:20:0x0052, B:22:0x0076, B:21:0x0059), top: B:46:0x0045 }] */
                        /* JADX WARN: Code duplicated, block: B:34:0x00ac A[Catch: all -> 0x001a, TryCatch #2 {all -> 0x001a, blocks: (B:7:0x0014, B:32:0x00a4, B:34:0x00ac, B:35:0x00b2), top: B:41:0x0014 }] */
                        public final Object invokeSuspend(Object $result) throws Throwable {
                            AnonymousClass1 anonymousClass1;
                            Throwable th;
                            AnonymousClass1 anonymousClass2;
                            Exception caught;
                            String message;
                            String result;
                            String tested;
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            switch (this.label) {
                                case 0:
                                    ResultKt.throwOnFailure($result);
                                    anonymousClass1 = this;
                                    try {
                                        anonymousClass1.label = 1;
                                        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new NotifyScreensKt$TasksScreen$6$1$result$1(anonymousClass1.$context, anonymousClass1.$current, null), (Continuation) anonymousClass1);
                                        if (objWithContext == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        $result = objWithContext;
                                        try {
                                            result = (String) $result;
                                            MutableState<String> mutableState = anonymousClass1.$message$delegate;
                                            if (kotlin.text.StringsKt.isBlank(result)) {
                                                tested = anonymousClass1.$t.getTested();
                                            } else {
                                                tested = anonymousClass1.$t.getTested() + ": " + result;
                                            }
                                            NotifyScreensKt.TasksScreen$lambda$19(mutableState, tested);
                                            NotifyScreensKt.TasksScreen$lambda$22(anonymousClass1.$error$delegate, false);
                                            NotifyScreensKt.TasksScreen$reload(anonymousClass1.$scope, anonymousClass1.$context, anonymousClass1.$tasks$delegate, anonymousClass1.$telegramBought$delegate);
                                            NotifyScreensKt.TasksScreen$lambda$31(anonymousClass1.$testing$delegate, false);
                                        } catch (Exception e) {
                                            AnonymousClass1 anonymousClass3 = anonymousClass1;
                                            caught = e;
                                            $result = $result;
                                            anonymousClass2 = anonymousClass3;
                                            MutableState<String> mutableState2 = anonymousClass2.$message$delegate;
                                            message = caught.getMessage();
                                            if (message == null) {
                                                message = anonymousClass2.$t.getFail();
                                            }
                                            NotifyScreensKt.TasksScreen$lambda$19(mutableState2, message);
                                            NotifyScreensKt.TasksScreen$lambda$22(anonymousClass2.$error$delegate, true);
                                            NotifyScreensKt.TasksScreen$lambda$31(anonymousClass2.$testing$delegate, false);
                                        } catch (Throwable th2) {
                                            AnonymousClass1 anonymousClass4 = anonymousClass1;
                                            th = th2;
                                            anonymousClass2 = anonymousClass4;
                                            NotifyScreensKt.TasksScreen$lambda$31(anonymousClass2.$testing$delegate, false);
                                            throw th;
                                        }
                                        return Unit.INSTANCE;
                                    } catch (Exception e2) {
                                        caught = e2;
                                        anonymousClass2 = anonymousClass1;
                                        MutableState<String> mutableState3 = anonymousClass2.$message$delegate;
                                        message = caught.getMessage();
                                        if (message == null) {
                                            message = anonymousClass2.$t.getFail();
                                        }
                                        NotifyScreensKt.TasksScreen$lambda$19(mutableState3, message);
                                        NotifyScreensKt.TasksScreen$lambda$22(anonymousClass2.$error$delegate, true);
                                        NotifyScreensKt.TasksScreen$lambda$31(anonymousClass2.$testing$delegate, false);
                                        return Unit.INSTANCE;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        anonymousClass2 = anonymousClass1;
                                        NotifyScreensKt.TasksScreen$lambda$31(anonymousClass2.$testing$delegate, false);
                                        throw th;
                                    }
                                case 1:
                                    anonymousClass2 = this;
                                    try {
                                        try {
                                            ResultKt.throwOnFailure($result);
                                            anonymousClass1 = anonymousClass2;
                                            result = (String) $result;
                                            MutableState<String> mutableState4 = anonymousClass1.$message$delegate;
                                            if (kotlin.text.StringsKt.isBlank(result)) {
                                                tested = anonymousClass1.$t.getTested();
                                            } else {
                                                tested = anonymousClass1.$t.getTested() + ": " + result;
                                            }
                                            NotifyScreensKt.TasksScreen$lambda$19(mutableState4, tested);
                                            NotifyScreensKt.TasksScreen$lambda$22(anonymousClass1.$error$delegate, false);
                                            NotifyScreensKt.TasksScreen$reload(anonymousClass1.$scope, anonymousClass1.$context, anonymousClass1.$tasks$delegate, anonymousClass1.$telegramBought$delegate);
                                            NotifyScreensKt.TasksScreen$lambda$31(anonymousClass1.$testing$delegate, false);
                                        } catch (Exception e3) {
                                            caught = e3;
                                            MutableState<String> mutableState5 = anonymousClass2.$message$delegate;
                                            message = caught.getMessage();
                                            if (message == null) {
                                                message = anonymousClass2.$t.getFail();
                                            }
                                            NotifyScreensKt.TasksScreen$lambda$19(mutableState5, message);
                                            NotifyScreensKt.TasksScreen$lambda$22(anonymousClass2.$error$delegate, true);
                                            NotifyScreensKt.TasksScreen$lambda$31(anonymousClass2.$testing$delegate, false);
                                            return Unit.INSTANCE;
                                        }
                                        return Unit.INSTANCE;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        NotifyScreensKt.TasksScreen$lambda$31(anonymousClass2.$testing$delegate, false);
                                        throw th;
                                    }
                                default:
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        }
                    }
                }, $composer5, ($dirty2 & 14) | 805306880, 48);
                $composer5.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer5.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.dino.prueba.NotifyScreensKt.TasksScreen.7
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws JSONException {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer, int i3) throws JSONException {
                            NotifyScreensKt.TasksScreen(colors, lang, function0, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1));
                        }
                    });
                    return;
                }
                return;
            }
            Function0<Unit> function4 = function0;
            int i3 = $changed;
            $composer5.endReplaceGroup();
            Iterable $this$filter$iv = TasksScreen$lambda$9(tasks$delegate);
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                JSONObject it = (JSONObject) element$iv$iv;
                boolean zTasksScreen$lambda$12 = TasksScreen$lambda$12(viewDone$delegate2);
                Iterable $this$filter$iv2 = $this$filter$iv;
                boolean zOptBoolean = it.optBoolean("hecha");
                if (!zTasksScreen$lambda$12) {
                    zOptBoolean = !zOptBoolean;
                }
                if (zOptBoolean) {
                    destination$iv$iv.add(element$iv$iv);
                }
                $this$filter$iv = $this$filter$iv2;
            }
            List shown = (List) destination$iv$iv;
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4$default(ScrollKt.verticalScroll$default(WindowInsetsPadding_androidKt.navigationBarsPadding(WindowInsetsPadding_androidKt.statusBarsPadding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null))), ScrollKt.rememberScrollState(0, $composer5, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null), Dp.constructor-impl(18), 0.0f, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer5, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer5, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer5, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer5, 0);
            CompositionLocalMap localMap$iv$iv3 = $composer5.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer5, modifier$iv);
            Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer5, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer5.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer5.startReusableNode();
            if ($composer5.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv4;
                $composer5.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv4;
                $composer5.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer5);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                measurePolicy$iv = measurePolicy$iv2;
            } else {
                measurePolicy$iv = measurePolicy$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i4 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer5, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i5 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer5, -1000702901, "C211@8171L35,212@8215L22,213@8304L7,213@8246L129,237@9306L311,241@9626L30,242@9702L69,242@9665L106,246@9780L30,268@10702L30:NotifyScreens.kt#c0lho");
                $composer2 = $composer5;
                ScreenHead(colors, t.getTitle(), function4, $composer5, ($dirty2 & 14) | ($dirty2 & 896));
                DeviceIdBannerKt.DeviceIdBanner(colors, $composer5, $dirty2 & 14);
                String note = t.getNote();
                long jM321getMuted0d7_KjU2 = colors.m321getMuted0d7_KjU();
                CompositionLocal this_$iv2 = DinoAppKt.getLocalBody();
                ComposerKt.sourceInformationMarkerStart($composer5, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume2 = $composer5.consume(this_$iv2);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                TextKt.Text--4IGK_g(note, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, 0.0f, Dp.constructor-impl(12), 7, (Object) null), jM321getMuted0d7_KjU2, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume2, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer5, 3120, 0, 130992);
                $composer5.startReplaceGroup(-1279201560);
                ComposerKt.sourceInformation($composer5, "215@8412L832,235@9257L30");
                if (exactOk) {
                    str = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
                    context = context2;
                    i = 6;
                    $composer$iv = $composer5;
                    str2 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                    $composer3 = $composer5;
                } else {
                    Modifier modifier$iv2 = PaddingKt.padding-3ABfNKs(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16))), colors.m323getPanel0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(14));
                    ComposerKt.sourceInformationMarkerStart($composer5, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer5, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv2 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer5, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer5, 0);
                    localMap$iv$iv = $composer5.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer5, modifier$iv2);
                    factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer5, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer5.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer5.startReusableNode();
                    if ($composer5.getInserting()) {
                        $composer5.createNode(factory$iv$iv$iv3);
                    } else {
                        $composer5.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer5);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                        localMap$iv$iv2 = localMap$iv$iv;
                    } else {
                        localMap$iv$iv2 = localMap$iv$iv;
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                        int i6 = ($changed$iv$iv$iv2 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer5, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                        int i7 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer5, 622051624, "C222@8712L7,222@8649L89,223@8755L30,224@8802L428:NotifyScreens.kt#c0lho");
                        String exactNeed = t.getExactNeed();
                        long jM318getCream0d7_KjU = colors.m318getCream0d7_KjU();
                        CompositionLocal this_$iv3 = DinoAppKt.getLocalBody();
                        ComposerKt.sourceInformationMarkerStart($composer5, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        Object objConsume3 = $composer5.consume(this_$iv3);
                        ComposerKt.sourceInformationMarkerEnd($composer5);
                        TextKt.Text--4IGK_g(exactNeed, (Modifier) null, jM318getCream0d7_KjU, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume3, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer5, 3072, 0, 130994);
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer5, 6);
                        str = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
                        $composer$iv = $composer5;
                        str2 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                        i = 6;
                        context = context2;
                        Pill(colors, t.getExactAsk(), true, false, false, new Function0<Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TasksScreen$8$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            public /* bridge */ /* synthetic */ Object invoke() {
                                m301invoke();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m301invoke() {
                                try {
                                    DskGuard.INSTANCE.allowUserLeave();
                                    context2.startActivity(new Intent("android.settings.REQUEST_SCHEDULE_EXACT_ALARM").setData(Uri.parse("package:" + context2.getPackageName())));
                                } catch (Exception e) {
                                }
                                tick$delegate.setIntValue(NotifyScreensKt.TasksScreen$lambda$36(tick$delegate) + 1);
                            }
                        }, $composer5, ($dirty2 & 14) | 384, 24);
                        ComposerKt.sourceInformationMarkerEnd($composer5);
                        ComposerKt.sourceInformationMarkerEnd($composer5);
                        $composer5.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer5);
                        ComposerKt.sourceInformationMarkerEnd($composer5);
                        ComposerKt.sourceInformationMarkerEnd($composer5);
                        $composer3 = $composer5;
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer3, 6);
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                    int i8 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer5, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
                    int i9 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer5, 622051624, "C222@8712L7,222@8649L89,223@8755L30,224@8802L428:NotifyScreens.kt#c0lho");
                    String exactNeed2 = t.getExactNeed();
                    long jM318getCream0d7_KjU2 = colors.m318getCream0d7_KjU();
                    CompositionLocal this_$iv4 = DinoAppKt.getLocalBody();
                    ComposerKt.sourceInformationMarkerStart($composer5, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume4 = $composer5.consume(this_$iv4);
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    TextKt.Text--4IGK_g(exactNeed2, (Modifier) null, jM318getCream0d7_KjU2, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume4, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer5, 3072, 0, 130994);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer5, 6);
                    str = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
                    $composer$iv = $composer5;
                    str2 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                    i = 6;
                    context = context2;
                    Pill(colors, t.getExactAsk(), true, false, false, new Function0<Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TasksScreen$8$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m301invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m301invoke() {
                            try {
                                DskGuard.INSTANCE.allowUserLeave();
                                context2.startActivity(new Intent("android.settings.REQUEST_SCHEDULE_EXACT_ALARM").setData(Uri.parse("package:" + context2.getPackageName())));
                            } catch (Exception e) {
                            }
                            tick$delegate.setIntValue(NotifyScreensKt.TasksScreen$lambda$36(tick$delegate) + 1);
                        }
                    }, $composer5, ($dirty2 & 14) | 384, 24);
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    $composer5.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    $composer3 = $composer5;
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer3, 6);
                }
                $composer3.endReplaceGroup();
                Modifier modifier$iv3 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                int $changed$iv$iv3 = (438 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, str);
                compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
                factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | i;
                ComposerKt.sourceInformationMarkerStart($composer3, -692256719, str2);
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    $composer3.createNode(factory$iv$iv$iv2);
                } else {
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv3);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                int i10 = ($changed$iv$iv$iv3 >> 6) & 14;
                $composer$iv2 = $composer3;
                ComposerKt.sourceInformationMarkerStart($composer$iv2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                int i11 = ((438 >> 6) & 112) | 6;
                RowScope $this$TasksScreen_u24lambda_u2448_u24lambda_u2445 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer$iv2, 622832111, "C238@9504L20,238@9449L75,239@9588L19,239@9537L70:NotifyScreens.kt#c0lho");
                String pending = t.getPending();
                boolean z2 = !TasksScreen$lambda$12(viewDone$delegate2);
                Modifier modifierWeight$default = RowScope.weight$default($this$TasksScreen_u24lambda_u2448_u24lambda_u2445, Modifier.Companion, 1.0f, false, 2, (Object) null);
                $composer$iv2.startReplaceGroup(1821208298);
                ComposerKt.sourceInformation($composer$iv2, "CC(remember):NotifyScreens.kt#9igjgp");
                value$iv12 = $composer$iv2.rememberedValue();
                if (value$iv12 == Composer.Companion.getEmpty()) {
                    viewDone$delegate = viewDone$delegate2;
                    value$iv12 = (Function0) new Function0<Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TasksScreen$8$2$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m302invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m302invoke() {
                            NotifyScreensKt.TasksScreen$lambda$13(viewDone$delegate, false);
                        }
                    };
                    $composer$iv2.updateRememberedValue(value$iv12);
                } else {
                    viewDone$delegate = viewDone$delegate2;
                }
                $composer$iv2.endReplaceGroup();
                Seg(colors, pending, z2, modifierWeight$default, (Function0) value$iv12, $composer$iv2, (r5 & 14) | 24576);
                String done = t.getDone();
                boolean zTasksScreen$lambda$13 = TasksScreen$lambda$12(viewDone$delegate);
                Modifier modifierWeight$default2 = RowScope.weight$default($this$TasksScreen_u24lambda_u2448_u24lambda_u2445, Modifier.Companion, 1.0f, false, 2, (Object) null);
                $composer$iv2.startReplaceGroup(1821210985);
                ComposerKt.sourceInformation($composer$iv2, "CC(remember):NotifyScreens.kt#9igjgp");
                value$iv13 = $composer$iv2.rememberedValue();
                if (value$iv13 == Composer.Companion.getEmpty()) {
                    value$iv13 = (Function0) new Function0<Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TasksScreen$8$2$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m303invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m303invoke() {
                            NotifyScreensKt.TasksScreen$lambda$13(viewDone$delegate, true);
                        }
                    };
                    $composer$iv2.updateRememberedValue(value$iv13);
                }
                $composer$iv2.endReplaceGroup();
                Seg(colors, done, zTasksScreen$lambda$13, modifierWeight$default2, (Function0) value$iv13, $composer$iv2, (r5 & 14) | 24576);
                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer3, 6);
                String str3 = "+ " + t.getNewItem();
                $composer3.startReplaceGroup(-1279160228);
                ComposerKt.sourceInformation($composer3, "CC(remember):NotifyScreens.kt#9igjgp");
                $this$cache$iv = $composer3;
                it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    draft$delegate = draft$delegate2;
                    message$delegate = message$delegate3;
                    value$iv14 = new Function0<Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TasksScreen$8$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m304invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m304invoke() {
                            NotifyScreensKt.TasksScreen$lambda$19(message$delegate, "");
                            NotifyScreensKt.TasksScreen$lambda$16(draft$delegate, NotifyScreensKt.emptyDraft());
                        }
                    };
                    $this$cache$iv.updateRememberedValue(value$iv14);
                } else {
                    draft$delegate = draft$delegate2;
                    message$delegate = message$delegate3;
                    value$iv14 = it$iv;
                }
                $composer3.endReplaceGroup();
                $composer4 = $composer3;
                Pill(colors, str3, true, false, false, (Function0) value$iv14, $composer3, (r5 & 14) | 196992, 24);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer4, 6);
                $composer4.startReplaceGroup(-1279156423);
                ComposerKt.sourceInformation($composer4, "248@9913L7,248@9854L85");
                if (shown.isEmpty()) {
                    String empty = t.getEmpty();
                    long jM321getMuted0d7_KjU3 = colors.m321getMuted0d7_KjU();
                    CompositionLocal this_$iv5 = DinoAppKt.getLocalBody();
                    ComposerKt.sourceInformationMarkerStart($composer4, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume5 = $composer4.consume(this_$iv5);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    TextKt.Text--4IGK_g(empty, (Modifier) null, jM321getMuted0d7_KjU3, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume5, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer4, 3072, 0, 130994);
                }
                $composer4.endReplaceGroup();
                $composer4.startReplaceGroup(-1279151355);
                ComposerKt.sourceInformation($composer4, "*251@9994L476,263@10483L29");
                $this$forEach$iv = shown;
                for (Object element$iv : $this$forEach$iv) {
                    final JSONObject task = (JSONObject) element$iv;
                    final MutableState message$delegate4 = message$delegate;
                    Function0<Unit> function5 = function4;
                    final Context context3 = context;
                    TaskRow(colors, t, lang, task, new Function0<Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TasksScreen$8$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX INFO: renamed from: com.dino.prueba.NotifyScreensKt$TasksScreen$8$4$1$1, reason: invalid class name */
                        /* JADX INFO: compiled from: NotifyScreens.kt */
                        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                        @DebugMetadata(c = "com.dino.prueba.NotifyScreensKt$TasksScreen$8$4$1$1", f = "NotifyScreens.kt", i = {}, l = {254}, m = "invokeSuspend", n = {}, s = {})
                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                            final /* synthetic */ Context $context;
                            final /* synthetic */ CoroutineScope $scope;
                            final /* synthetic */ JSONObject $task;
                            final /* synthetic */ MutableState<List<JSONObject>> $tasks$delegate;
                            final /* synthetic */ MutableState<Boolean> $telegramBought$delegate;
                            int label;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            AnonymousClass1(Context context, JSONObject jSONObject, CoroutineScope coroutineScope, MutableState<List<JSONObject>> mutableState, MutableState<Boolean> mutableState2, Continuation<? super AnonymousClass1> continuation) {
                                super(2, continuation);
                                this.$context = context;
                                this.$task = jSONObject;
                                this.$scope = coroutineScope;
                                this.$tasks$delegate = mutableState;
                                this.$telegramBought$delegate = mutableState2;
                            }

                            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                return new AnonymousClass1(this.$context, this.$task, this.$scope, this.$tasks$delegate, this.$telegramBought$delegate, continuation);
                            }

                            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                            }

                            /* JADX INFO: renamed from: com.dino.prueba.NotifyScreensKt$TasksScreen$8$4$1$1$1, reason: invalid class name and collision with other inner class name */
                            /* JADX INFO: compiled from: NotifyScreens.kt */
                            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lorg/json/JSONObject;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                            @DebugMetadata(c = "com.dino.prueba.NotifyScreensKt$TasksScreen$8$4$1$1$1", f = "NotifyScreens.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                            static final class C00101 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super JSONObject>, Object> {
                                final /* synthetic */ Context $context;
                                final /* synthetic */ JSONObject $task;
                                int label;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                C00101(Context context, JSONObject jSONObject, Continuation<? super C00101> continuation) {
                                    super(2, continuation);
                                    this.$context = context;
                                    this.$task = jSONObject;
                                }

                                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                    return new C00101(this.$context, this.$task, continuation);
                                }

                                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super JSONObject> continuation) {
                                    return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                                }

                                public final Object invokeSuspend(Object obj) throws JSONException {
                                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    switch (this.label) {
                                        case 0:
                                            ResultKt.throwOnFailure(obj);
                                            TaskStore taskStore = TaskStore.INSTANCE;
                                            Context context = this.$context;
                                            String strOptString = this.$task.optString("id");
                                            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                                            JSONObject jSONObjectPut = new JSONObject().put("hecha", !this.$task.optBoolean("hecha"));
                                            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                                            return taskStore.update(context, strOptString, jSONObjectPut);
                                        default:
                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                }
                            }

                            public final Object invokeSuspend(Object $result) {
                                AnonymousClass1 anonymousClass1;
                                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0:
                                        ResultKt.throwOnFailure($result);
                                        this.label = 1;
                                        if (BuildersKt.withContext(Dispatchers.getIO(), new C00101(this.$context, this.$task, null), (Continuation) this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        anonymousClass1 = this;
                                        break;
                                        break;
                                    case 1:
                                        anonymousClass1 = this;
                                        ResultKt.throwOnFailure($result);
                                        break;
                                    default:
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                NotifyScreensKt.TasksScreen$reload(anonymousClass1.$scope, anonymousClass1.$context, anonymousClass1.$tasks$delegate, anonymousClass1.$telegramBought$delegate);
                                return Unit.INSTANCE;
                            }
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m305invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m305invoke() {
                            BuildersKt.launch$default(scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(context3, task, scope, tasks$delegate, telegramBought$delegate, null), 3, (Object) null);
                        }
                    }, new Function0<Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TasksScreen$8$4$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m306invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m306invoke() {
                            NotifyScreensKt.TasksScreen$lambda$19(message$delegate4, "");
                            NotifyScreensKt.TasksScreen$lambda$25(sureDelete$delegate, false);
                            NotifyScreensKt.TasksScreen$lambda$16(draft$delegate, new JSONObject(task.toString()));
                        }
                    }, $composer4, (r5 & 14) | 4096 | (($dirty2 << 3) & 896));
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer4, 6);
                    i3 = i3;
                    message$delegate = message$delegate4;
                    function4 = function5;
                    $this$forEach$iv = $this$forEach$iv;
                }
                function1 = function4;
                message$delegate2 = message$delegate;
                i2 = i3;
                $composer4.endReplaceGroup();
                $composer4.startReplaceGroup(-1279133607);
                ComposerKt.sourceInformation($composer4, "266@10657L7,266@10571L112");
                if (!kotlin.text.StringsKt.isBlank(TasksScreen$lambda$18(message$delegate2))) {
                    String strTasksScreen$lambda$19 = TasksScreen$lambda$18(message$delegate2);
                    if (TasksScreen$lambda$21(error$delegate)) {
                        jM321getMuted0d7_KjU = colors.m319getHot0d7_KjU();
                    } else {
                        jM321getMuted0d7_KjU = colors.m321getMuted0d7_KjU();
                    }
                    long j = jM321getMuted0d7_KjU;
                    CompositionLocal this_$iv6 = DinoAppKt.getLocalBody();
                    ComposerKt.sourceInformationMarkerStart($composer4, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume6 = $composer4.consume(this_$iv6);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    TextKt.Text--4IGK_g(strTasksScreen$lambda$19, (Modifier) null, j, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume6, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer4, 3072, 0, 130994);
                }
                $composer4.endReplaceGroup();
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), $composer4, 6);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i12 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer5, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
            int i13 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer5, -1000702901, "C211@8171L35,212@8215L22,213@8304L7,213@8246L129,237@9306L311,241@9626L30,242@9702L69,242@9665L106,246@9780L30,268@10702L30:NotifyScreens.kt#c0lho");
            $composer2 = $composer5;
            ScreenHead(colors, t.getTitle(), function4, $composer5, ($dirty2 & 14) | ($dirty2 & 896));
            DeviceIdBannerKt.DeviceIdBanner(colors, $composer5, $dirty2 & 14);
            String note2 = t.getNote();
            long jM321getMuted0d7_KjU4 = colors.m321getMuted0d7_KjU();
            CompositionLocal this_$iv7 = DinoAppKt.getLocalBody();
            ComposerKt.sourceInformationMarkerStart($composer5, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume7 = $composer5.consume(this_$iv7);
            ComposerKt.sourceInformationMarkerEnd($composer5);
            TextKt.Text--4IGK_g(note2, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, 0.0f, Dp.constructor-impl(12), 7, (Object) null), jM321getMuted0d7_KjU4, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume7, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer5, 3120, 0, 130992);
            $composer5.startReplaceGroup(-1279201560);
            ComposerKt.sourceInformation($composer5, "215@8412L832,235@9257L30");
            if (exactOk) {
                Modifier modifier$iv4 = PaddingKt.padding-3ABfNKs(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16))), colors.m323getPanel0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(14));
                ComposerKt.sourceInformationMarkerStart($composer5, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv3 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer5, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv4 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer5, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer5, 0);
                localMap$iv$iv = $composer5.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer5, modifier$iv4);
                factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer5, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer5.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer5.startReusableNode();
                if ($composer5.getInserting()) {
                    $composer5.createNode(factory$iv$iv$iv3);
                } else {
                    $composer5.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer5);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    localMap$iv$iv2 = localMap$iv$iv;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                    int i14 = ($changed$iv$iv$iv4 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer5, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScope columnScope5 = ColumnScopeInstance.INSTANCE;
                    int i15 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer5, 622051624, "C222@8712L7,222@8649L89,223@8755L30,224@8802L428:NotifyScreens.kt#c0lho");
                    String exactNeed3 = t.getExactNeed();
                    long jM318getCream0d7_KjU3 = colors.m318getCream0d7_KjU();
                    CompositionLocal this_$iv8 = DinoAppKt.getLocalBody();
                    ComposerKt.sourceInformationMarkerStart($composer5, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume8 = $composer5.consume(this_$iv8);
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    TextKt.Text--4IGK_g(exactNeed3, (Modifier) null, jM318getCream0d7_KjU3, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume8, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer5, 3072, 0, 130994);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer5, 6);
                    str = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
                    $composer$iv = $composer5;
                    str2 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                    i = 6;
                    context = context2;
                    Pill(colors, t.getExactAsk(), true, false, false, new Function0<Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TasksScreen$8$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m301invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m301invoke() {
                            try {
                                DskGuard.INSTANCE.allowUserLeave();
                                context2.startActivity(new Intent("android.settings.REQUEST_SCHEDULE_EXACT_ALARM").setData(Uri.parse("package:" + context2.getPackageName())));
                            } catch (Exception e) {
                            }
                            tick$delegate.setIntValue(NotifyScreensKt.TasksScreen$lambda$36(tick$delegate) + 1);
                        }
                    }, $composer5, ($dirty2 & 14) | 384, 24);
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    $composer5.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    $composer3 = $composer5;
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer3, 6);
                } else {
                    localMap$iv$iv2 = localMap$iv$iv;
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv4);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                int i16 = ($changed$iv$iv$iv4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer5, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScope columnScope6 = ColumnScopeInstance.INSTANCE;
                int i17 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer5, 622051624, "C222@8712L7,222@8649L89,223@8755L30,224@8802L428:NotifyScreens.kt#c0lho");
                String exactNeed4 = t.getExactNeed();
                long jM318getCream0d7_KjU4 = colors.m318getCream0d7_KjU();
                CompositionLocal this_$iv9 = DinoAppKt.getLocalBody();
                ComposerKt.sourceInformationMarkerStart($composer5, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume9 = $composer5.consume(this_$iv9);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                TextKt.Text--4IGK_g(exactNeed4, (Modifier) null, jM318getCream0d7_KjU4, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume9, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer5, 3072, 0, 130994);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer5, 6);
                str = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
                $composer$iv = $composer5;
                str2 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                i = 6;
                context = context2;
                Pill(colors, t.getExactAsk(), true, false, false, new Function0<Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TasksScreen$8$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m301invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m301invoke() {
                        try {
                            DskGuard.INSTANCE.allowUserLeave();
                            context2.startActivity(new Intent("android.settings.REQUEST_SCHEDULE_EXACT_ALARM").setData(Uri.parse("package:" + context2.getPackageName())));
                        } catch (Exception e) {
                        }
                        tick$delegate.setIntValue(NotifyScreensKt.TasksScreen$lambda$36(tick$delegate) + 1);
                    }
                }, $composer5, ($dirty2 & 14) | 384, 24);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                $composer5.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                $composer3 = $composer5;
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer3, 6);
            } else {
                str = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
                context = context2;
                i = 6;
                $composer$iv = $composer5;
                str2 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                $composer3 = $composer5;
            }
            $composer3.endReplaceGroup();
            Modifier modifier$iv5 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv6 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer3, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            int $changed$iv$iv5 = (438 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, str);
            compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
            CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer3, modifier$iv5);
            factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | i;
            ComposerKt.sourceInformationMarkerStart($composer3, -692256719, str2);
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(factory$iv$iv$iv2);
            } else {
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv5);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
            int i18 = ($changed$iv$iv$iv5 >> 6) & 14;
            $composer$iv2 = $composer3;
            ComposerKt.sourceInformationMarkerStart($composer$iv2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            int i19 = ((438 >> 6) & 112) | 6;
            RowScope $this$TasksScreen_u24lambda_u2448_u24lambda_u2446 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer$iv2, 622832111, "C238@9504L20,238@9449L75,239@9588L19,239@9537L70:NotifyScreens.kt#c0lho");
            String pending2 = t.getPending();
            boolean z3 = !TasksScreen$lambda$12(viewDone$delegate2);
            Modifier modifierWeight$default3 = RowScope.weight$default($this$TasksScreen_u24lambda_u2448_u24lambda_u2446, Modifier.Companion, 1.0f, false, 2, (Object) null);
            $composer$iv2.startReplaceGroup(1821208298);
            ComposerKt.sourceInformation($composer$iv2, "CC(remember):NotifyScreens.kt#9igjgp");
            value$iv12 = $composer$iv2.rememberedValue();
            if (value$iv12 == Composer.Companion.getEmpty()) {
                viewDone$delegate = viewDone$delegate2;
                value$iv12 = (Function0) new Function0<Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TasksScreen$8$2$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m302invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m302invoke() {
                        NotifyScreensKt.TasksScreen$lambda$13(viewDone$delegate, false);
                    }
                };
                $composer$iv2.updateRememberedValue(value$iv12);
            } else {
                viewDone$delegate = viewDone$delegate2;
            }
            $composer$iv2.endReplaceGroup();
            Seg(colors, pending2, z3, modifierWeight$default3, (Function0) value$iv12, $composer$iv2, (r5 & 14) | 24576);
            String done2 = t.getDone();
            boolean zTasksScreen$lambda$14 = TasksScreen$lambda$12(viewDone$delegate);
            Modifier modifierWeight$default4 = RowScope.weight$default($this$TasksScreen_u24lambda_u2448_u24lambda_u2446, Modifier.Companion, 1.0f, false, 2, (Object) null);
            $composer$iv2.startReplaceGroup(1821210985);
            ComposerKt.sourceInformation($composer$iv2, "CC(remember):NotifyScreens.kt#9igjgp");
            value$iv13 = $composer$iv2.rememberedValue();
            if (value$iv13 == Composer.Companion.getEmpty()) {
                value$iv13 = (Function0) new Function0<Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TasksScreen$8$2$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m303invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m303invoke() {
                        NotifyScreensKt.TasksScreen$lambda$13(viewDone$delegate, true);
                    }
                };
                $composer$iv2.updateRememberedValue(value$iv13);
            }
            $composer$iv2.endReplaceGroup();
            Seg(colors, done2, zTasksScreen$lambda$14, modifierWeight$default4, (Function0) value$iv13, $composer$iv2, (r5 & 14) | 24576);
            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer3, 6);
            String str4 = "+ " + t.getNewItem();
            $composer3.startReplaceGroup(-1279160228);
            ComposerKt.sourceInformation($composer3, "CC(remember):NotifyScreens.kt#9igjgp");
            $this$cache$iv = $composer3;
            it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                draft$delegate = draft$delegate2;
                message$delegate = message$delegate3;
                value$iv14 = new Function0<Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TasksScreen$8$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m304invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m304invoke() {
                        NotifyScreensKt.TasksScreen$lambda$19(message$delegate, "");
                        NotifyScreensKt.TasksScreen$lambda$16(draft$delegate, NotifyScreensKt.emptyDraft());
                    }
                };
                $this$cache$iv.updateRememberedValue(value$iv14);
            } else {
                draft$delegate = draft$delegate2;
                message$delegate = message$delegate3;
                value$iv14 = it$iv;
            }
            $composer3.endReplaceGroup();
            $composer4 = $composer3;
            Pill(colors, str4, true, false, false, (Function0) value$iv14, $composer3, (r5 & 14) | 196992, 24);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer4, 6);
            $composer4.startReplaceGroup(-1279156423);
            ComposerKt.sourceInformation($composer4, "248@9913L7,248@9854L85");
            if (shown.isEmpty()) {
                String empty2 = t.getEmpty();
                long jM321getMuted0d7_KjU5 = colors.m321getMuted0d7_KjU();
                CompositionLocal this_$iv10 = DinoAppKt.getLocalBody();
                ComposerKt.sourceInformationMarkerStart($composer4, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume10 = $composer4.consume(this_$iv10);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                TextKt.Text--4IGK_g(empty2, (Modifier) null, jM321getMuted0d7_KjU5, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume10, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer4, 3072, 0, 130994);
            }
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(-1279151355);
            ComposerKt.sourceInformation($composer4, "*251@9994L476,263@10483L29");
            $this$forEach$iv = shown;
            while (r34.hasNext()) {
                final JSONObject task2 = (JSONObject) element$iv;
                final MutableState<String> message$delegate5 = message$delegate;
                Function0<Unit> function6 = function4;
                final Context context4 = context;
                TaskRow(colors, t, lang, task2, new Function0<Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TasksScreen$8$4$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: com.dino.prueba.NotifyScreensKt$TasksScreen$8$4$1$1, reason: invalid class name */
                    /* JADX INFO: compiled from: NotifyScreens.kt */
                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                    @DebugMetadata(c = "com.dino.prueba.NotifyScreensKt$TasksScreen$8$4$1$1", f = "NotifyScreens.kt", i = {}, l = {254}, m = "invokeSuspend", n = {}, s = {})
                    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                        final /* synthetic */ Context $context;
                        final /* synthetic */ CoroutineScope $scope;
                        final /* synthetic */ JSONObject $task;
                        final /* synthetic */ MutableState<List<JSONObject>> $tasks$delegate;
                        final /* synthetic */ MutableState<Boolean> $telegramBought$delegate;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        AnonymousClass1(Context context, JSONObject jSONObject, CoroutineScope coroutineScope, MutableState<List<JSONObject>> mutableState, MutableState<Boolean> mutableState2, Continuation<? super AnonymousClass1> continuation) {
                            super(2, continuation);
                            this.$context = context;
                            this.$task = jSONObject;
                            this.$scope = coroutineScope;
                            this.$tasks$delegate = mutableState;
                            this.$telegramBought$delegate = mutableState2;
                        }

                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            return new AnonymousClass1(this.$context, this.$task, this.$scope, this.$tasks$delegate, this.$telegramBought$delegate, continuation);
                        }

                        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                        }

                        /* JADX INFO: renamed from: com.dino.prueba.NotifyScreensKt$TasksScreen$8$4$1$1$1, reason: invalid class name and collision with other inner class name */
                        /* JADX INFO: compiled from: NotifyScreens.kt */
                        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lorg/json/JSONObject;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                        @DebugMetadata(c = "com.dino.prueba.NotifyScreensKt$TasksScreen$8$4$1$1$1", f = "NotifyScreens.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                        static final class C00101 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super JSONObject>, Object> {
                            final /* synthetic */ Context $context;
                            final /* synthetic */ JSONObject $task;
                            int label;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            C00101(Context context, JSONObject jSONObject, Continuation<? super C00101> continuation) {
                                super(2, continuation);
                                this.$context = context;
                                this.$task = jSONObject;
                            }

                            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                return new C00101(this.$context, this.$task, continuation);
                            }

                            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super JSONObject> continuation) {
                                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                            }

                            public final Object invokeSuspend(Object obj) throws JSONException {
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0:
                                        ResultKt.throwOnFailure(obj);
                                        TaskStore taskStore = TaskStore.INSTANCE;
                                        Context context = this.$context;
                                        String strOptString = this.$task.optString("id");
                                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                                        JSONObject jSONObjectPut = new JSONObject().put("hecha", !this.$task.optBoolean("hecha"));
                                        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                                        return taskStore.update(context, strOptString, jSONObjectPut);
                                    default:
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                            }
                        }

                        public final Object invokeSuspend(Object $result) {
                            AnonymousClass1 anonymousClass1;
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            switch (this.label) {
                                case 0:
                                    ResultKt.throwOnFailure($result);
                                    this.label = 1;
                                    if (BuildersKt.withContext(Dispatchers.getIO(), new C00101(this.$context, this.$task, null), (Continuation) this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    anonymousClass1 = this;
                                    break;
                                    break;
                                case 1:
                                    anonymousClass1 = this;
                                    ResultKt.throwOnFailure($result);
                                    break;
                                default:
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            NotifyScreensKt.TasksScreen$reload(anonymousClass1.$scope, anonymousClass1.$context, anonymousClass1.$tasks$delegate, anonymousClass1.$telegramBought$delegate);
                            return Unit.INSTANCE;
                        }
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m305invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m305invoke() {
                        BuildersKt.launch$default(scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(context4, task2, scope, tasks$delegate, telegramBought$delegate, null), 3, (Object) null);
                    }
                }, new Function0<Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TasksScreen$8$4$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m306invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m306invoke() {
                        NotifyScreensKt.TasksScreen$lambda$19(message$delegate5, "");
                        NotifyScreensKt.TasksScreen$lambda$25(sureDelete$delegate, false);
                        NotifyScreensKt.TasksScreen$lambda$16(draft$delegate, new JSONObject(task2.toString()));
                    }
                }, $composer4, (r5 & 14) | 4096 | (($dirty2 << 3) & 896));
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer4, 6);
                i3 = i3;
                message$delegate = message$delegate5;
                function4 = function6;
                $this$forEach$iv = $this$forEach$iv;
            }
            function1 = function4;
            message$delegate2 = message$delegate;
            i2 = i3;
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(-1279133607);
            ComposerKt.sourceInformation($composer4, "266@10657L7,266@10571L112");
            if (!kotlin.text.StringsKt.isBlank(TasksScreen$lambda$18(message$delegate2))) {
                String strTasksScreen$lambda$110 = TasksScreen$lambda$18(message$delegate2);
                if (TasksScreen$lambda$21(error$delegate)) {
                    jM321getMuted0d7_KjU = colors.m319getHot0d7_KjU();
                } else {
                    jM321getMuted0d7_KjU = colors.m321getMuted0d7_KjU();
                }
                long j2 = jM321getMuted0d7_KjU;
                CompositionLocal this_$iv11 = DinoAppKt.getLocalBody();
                ComposerKt.sourceInformationMarkerStart($composer4, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume11 = $composer4.consume(this_$iv11);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                TextKt.Text--4IGK_g(strTasksScreen$lambda$110, (Modifier) null, j2, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume11, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer4, 3072, 0, 130994);
            }
            $composer4.endReplaceGroup();
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), $composer4, 6);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.dino.prueba.NotifyScreensKt.TasksScreen.9
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws JSONException {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer, int i20) throws JSONException {
                    NotifyScreensKt.TasksScreen(colors, lang, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                }
            });
        }
    }

    private static final List<JSONObject> TasksScreen$lambda$9(MutableState<List<JSONObject>> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (List) $this$getValue$iv.getValue();
    }

    private static final boolean TasksScreen$lambda$12(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TasksScreen$lambda$13(MutableState<Boolean> mutableState, boolean value) {
        Object value$iv = Boolean.valueOf(value);
        mutableState.setValue(value$iv);
    }

    private static final JSONObject TasksScreen$lambda$15(MutableState<JSONObject> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (JSONObject) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TasksScreen$lambda$16(MutableState<JSONObject> mutableState, JSONObject value) {
        mutableState.setValue(value);
    }

    private static final String TasksScreen$lambda$18(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TasksScreen$lambda$19(MutableState<String> mutableState, String value) {
        mutableState.setValue(value);
    }

    private static final boolean TasksScreen$lambda$21(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TasksScreen$lambda$22(MutableState<Boolean> mutableState, boolean value) {
        Object value$iv = Boolean.valueOf(value);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean TasksScreen$lambda$24(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TasksScreen$lambda$25(MutableState<Boolean> mutableState, boolean value) {
        Object value$iv = Boolean.valueOf(value);
        mutableState.setValue(value$iv);
    }

    private static final boolean TasksScreen$lambda$27(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TasksScreen$lambda$28(MutableState<Boolean> mutableState, boolean value) {
        Object value$iv = Boolean.valueOf(value);
        mutableState.setValue(value$iv);
    }

    private static final boolean TasksScreen$lambda$30(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TasksScreen$lambda$31(MutableState<Boolean> mutableState, boolean value) {
        Object value$iv = Boolean.valueOf(value);
        mutableState.setValue(value$iv);
    }

    private static final boolean TasksScreen$lambda$33(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TasksScreen$lambda$34(MutableState<Boolean> mutableState, boolean value) {
        Object value$iv = Boolean.valueOf(value);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int TasksScreen$lambda$36(MutableIntState $tick$delegate) {
        IntState $this$getValue$iv = (IntState) $tick$delegate;
        return $this$getValue$iv.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TasksScreen$reload(CoroutineScope scope, Context context, MutableState<List<JSONObject>> mutableState, MutableState<Boolean> mutableState2) {
        BuildersKt.launch$default(scope, (CoroutineContext) null, (CoroutineStart) null, new NotifyScreensKt$TasksScreen$reload$1(context, mutableState, mutableState2, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.dino.prueba.NotifyScreensKt$TasksScreen$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NotifyScreens.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.dino.prueba.NotifyScreensKt$TasksScreen$1", f = "NotifyScreens.kt", i = {}, l = {132}, m = "invokeSuspend", n = {}, s = {})
    static final class C01661 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ MutableState<List<JSONObject>> $tasks$delegate;
        final /* synthetic */ MutableState<Boolean> $telegramBought$delegate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01661(CoroutineScope coroutineScope, Context context, MutableState<List<JSONObject>> mutableState, MutableState<Boolean> mutableState2, Continuation<? super C01661> continuation) {
            super(2, continuation);
            this.$scope = coroutineScope;
            this.$context = context;
            this.$tasks$delegate = mutableState;
            this.$telegramBought$delegate = mutableState2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C01661(this.$scope, this.$context, this.$tasks$delegate, this.$telegramBought$delegate, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            do {
                NotifyScreensKt.TasksScreen$reload(this.$scope, this.$context, this.$tasks$delegate, this.$telegramBought$delegate);
                this.label = 1;
            } while (DelayKt.delay(4000L, (Continuation) this) != coroutine_suspended);
            return coroutine_suspended;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:104:0x08a9  */
    /* JADX WARN: Code duplicated, block: B:106:0x08b1  */
    /* JADX WARN: Code duplicated, block: B:109:0x0926  */
    /* JADX WARN: Code duplicated, block: B:112:0x0942  */
    /* JADX WARN: Code duplicated, block: B:115:0x09b6  */
    /* JADX WARN: Code duplicated, block: B:116:0x0ab7  */
    /* JADX WARN: Code duplicated, block: B:119:0x0b31  */
    /* JADX WARN: Code duplicated, block: B:120:0x0b66  */
    /* JADX WARN: Code duplicated, block: B:123:0x0b7d  */
    /* JADX WARN: Code duplicated, block: B:126:0x0c23  */
    /* JADX WARN: Code duplicated, block: B:129:0x0cf9  */
    /* JADX WARN: Code duplicated, block: B:132:0x0d4e  */
    /* JADX WARN: Code duplicated, block: B:133:0x0de2  */
    /* JADX WARN: Code duplicated, block: B:136:0x0e02  */
    /* JADX WARN: Code duplicated, block: B:138:0x0e17  */
    /* JADX WARN: Code duplicated, block: B:139:0x0e19  */
    /* JADX WARN: Code duplicated, block: B:143:0x0e68  */
    /* JADX WARN: Code duplicated, block: B:150:0x0eb9  */
    /* JADX WARN: Code duplicated, block: B:153:0x0f56  */
    /* JADX WARN: Code duplicated, block: B:156:0x0f62  */
    /* JADX WARN: Code duplicated, block: B:157:0x0f66  */
    /* JADX WARN: Code duplicated, block: B:160:0x0f92  */
    /* JADX WARN: Code duplicated, block: B:164:0x0fa4  */
    /* JADX WARN: Code duplicated, block: B:167:0x1067 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:168:0x1069  */
    /* JADX WARN: Code duplicated, block: B:169:0x106e  */
    /* JADX WARN: Code duplicated, block: B:171:0x10b2  */
    /* JADX WARN: Code duplicated, block: B:174:0x10e5  */
    /* JADX WARN: Code duplicated, block: B:176:0x10fb  */
    /* JADX WARN: Code duplicated, block: B:177:0x1100  */
    /* JADX WARN: Code duplicated, block: B:181:0x1189  */
    /* JADX WARN: Code duplicated, block: B:184:0x1192  */
    /* JADX WARN: Code duplicated, block: B:185:0x11c9  */
    /* JADX WARN: Code duplicated, block: B:189:0x08b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x0191  */
    /* JADX WARN: Code duplicated, block: B:26:0x0196  */
    /* JADX WARN: Code duplicated, block: B:29:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:30:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:33:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:35:0x0356  */
    /* JADX WARN: Code duplicated, block: B:38:0x0362  */
    /* JADX WARN: Code duplicated, block: B:39:0x0368  */
    /* JADX WARN: Code duplicated, block: B:50:0x047d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0489  */
    /* JADX WARN: Code duplicated, block: B:54:0x048d  */
    /* JADX WARN: Code duplicated, block: B:57:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:60:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:61:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:65:0x0525  */
    /* JADX WARN: Code duplicated, block: B:66:0x052a  */
    /* JADX WARN: Code duplicated, block: B:69:0x060d  */
    /* JADX WARN: Code duplicated, block: B:72:0x0619  */
    /* JADX WARN: Code duplicated, block: B:73:0x061d  */
    /* JADX WARN: Code duplicated, block: B:76:0x064c  */
    /* JADX WARN: Code duplicated, block: B:80:0x0662 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:83:0x0723  */
    /* JADX WARN: Code duplicated, block: B:86:0x0748  */
    /* JADX WARN: Code duplicated, block: B:88:0x07e8  */
    /* JADX WARN: Code duplicated, block: B:91:0x07f4  */
    /* JADX WARN: Code duplicated, block: B:92:0x07fa  */
    public static final void TaskEditor(final Palette colors, final TaskTexts t, final JSONObject draft, final boolean telegramBought, final boolean saving, final boolean testing, final boolean sureDelete, final String message, final boolean error, final Function1<? super JSONObject, Unit> function1, final Function0<Unit> function0, final Function0<Unit> function2, final Function0<Unit> function3, final Function0<Unit> function4, Composer $composer, final int $changed, final int $changed1) throws JSONException {
        String str;
        MeasurePolicy measurePolicy$iv;
        String strOptString;
        String editTitle;
        String kindTask;
        String kind;
        String kind2;
        String str2;
        String str3;
        boolean z;
        String str4;
        String str5;
        String last;
        char c;
        String str6;
        String str7;
        String strOptString2;
        int compositeKeyHash$iv$iv;
        Function0 factory$iv$iv$iv;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        Function2 block$iv$iv$iv;
        RowScope $this$TaskEditor_u24lambda_u2456_u24lambda_u2455;
        String strOptString3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        long jM321getMuted0d7_KjU;
        String delete;
        final Set<Integer> setInts;
        Arrangement.Horizontal horizontalArrangement$iv;
        int compositeKeyHash$iv$iv2;
        Function0 factory$iv$iv$iv2;
        Function0 factory$iv$iv$iv3;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        Composer $composer$iv;
        Composer $composer2;
        int index$iv;
        int compositeKeyHash$iv$iv3;
        Function0 factory$iv$iv$iv4;
        Function0 factory$iv$iv$iv5;
        Composer $this$Layout_u24lambda_u240$iv$iv3;
        MeasurePolicy measurePolicy$iv2;
        int compositeKeyHash$iv$iv4;
        Function0 factory$iv$iv$iv6;
        Composer $this$Layout_u24lambda_u240$iv$iv4;
        MeasurePolicy measurePolicy$iv3;
        String start;
        int compositeKeyHash$iv$iv5;
        Function0 factory$iv$iv$iv7;
        Composer $this$Layout_u24lambda_u240$iv$iv5;
        Composer $composer3 = $composer.startRestartGroup(63864457);
        ComposerKt.sourceInformation($composer3, "C(TaskEditor)P(!1,11!1,12,9,13,10,3!1,5,7)302@11548L21,297@11398L7636:NotifyScreens.kt#c0lho");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(63864457, $changed, $changed1, "com.dino.prueba.TaskEditor (NotifyScreens.kt:289)");
        }
        final String kind3 = actionKind(draft);
        String strOptString4 = draft.optString("repetir");
        if (kotlin.text.StringsKt.isBlank(strOptString4)) {
            strOptString4 = "una";
        }
        final String repeat = strOptString4;
        Modifier modifier$iv = PaddingKt.padding-VpY3zN4$default(ScrollKt.verticalScroll$default(WindowInsetsPadding_androidKt.navigationBarsPadding(WindowInsetsPadding_androidKt.statusBarsPadding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null))), ScrollKt.rememberScrollState(0, $composer3, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null), Dp.constructor-impl(18), 0.0f, 2, (Object) null);
        ComposerKt.sourceInformationMarkerStart($composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
        Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
        MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
        int $changed$iv$iv = (0 << 3) & 112;
        ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
        int compositeKeyHash$iv$iv6 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
        CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
        Function0 factory$iv$iv$iv8 = ComposeUiNode.Companion.getConstructor();
        int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
        ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
        if (!($composer3.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        $composer3.startReusableNode();
        if ($composer3.getInserting()) {
            $composer3.createNode(factory$iv$iv$iv8);
        } else {
            $composer3.useNode();
        }
        Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.constructor-impl($composer3);
        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (!$this$Layout_u24lambda_u240$iv$iv6.getInserting()) {
            str = "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo";
            measurePolicy$iv = measurePolicy$iv4;
            if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv6.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv6))) {
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i2 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 502172649, "C305@11629L157,306@11795L22,307@11826L32,308@11867L105,309@11981L31,310@12021L104,311@12134L28,312@12281L246,312@12171L356,367@15318L28,368@15465L400,368@15355L510,397@16942L30,398@16981L135,413@17744L30,414@17783L105,419@18126L30,420@18165L611,438@18998L30:NotifyScreens.kt#c0lho");
            strOptString = draft.optString("id");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            if (kotlin.text.StringsKt.isBlank(strOptString)) {
                editTitle = t.getNewItem();
            } else {
                editTitle = t.getEditTitle();
            }
            if (Intrinsics.areEqual(kind3, "ninguna")) {
                kindTask = t.getKindReminder();
            } else {
                kindTask = t.getKindTask();
            }
            ScreenHead(colors, editTitle + " · " + kindTask, function2, $composer3, ($changed & 14) | (($changed1 << 3) & 896));
            DeviceIdBannerKt.DeviceIdBanner(colors, $composer3, $changed & 14);
            FieldLabel(colors, t.getTitleLabel(), $composer3, $changed & 14);
            String strOptString5 = draft.optString("titulo");
            Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
            kind = str;
            Field(colors, strOptString5, t.getTitlePh(), 0, new Function1<String, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    invoke((String) p1);
                    return Unit.INSTANCE;
                }

                public final void invoke(final String value) {
                    Intrinsics.checkNotNullParameter(value, "value");
                    NotifyScreensKt.TaskEditor$patch(draft, function1, new Function1<JSONObject, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object p1) throws JSONException {
                            invoke((JSONObject) p1);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(JSONObject $this$patch) throws JSONException {
                            Intrinsics.checkNotNullParameter($this$patch, "$this$patch");
                            $this$patch.put("titulo", kotlin.text.StringsKt.take(value, 160));
                        }
                    });
                }
            }, $composer3, $changed & 14, 8);
            FieldLabel(colors, t.getNoteLabel(), $composer3, $changed & 14);
            String strOptString6 = draft.optString("nota");
            Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
            Field(colors, strOptString6, t.getNotePh(), 3, new Function1<String, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    invoke((String) p1);
                    return Unit.INSTANCE;
                }

                public final void invoke(final String value) {
                    Intrinsics.checkNotNullParameter(value, "value");
                    NotifyScreensKt.TaskEditor$patch(draft, function1, new Function1<JSONObject, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$2.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object p1) throws JSONException {
                            invoke((JSONObject) p1);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(JSONObject $this$patch) throws JSONException {
                            Intrinsics.checkNotNullParameter($this$patch, "$this$patch");
                            $this$patch.put("nota", value);
                        }
                    });
                }
            }, $composer3, ($changed & 14) | 3072, 0);
            FieldLabel(colors, t.getRepeat(), $composer3, $changed & 14);
            FlowLayoutKt.FlowRow((Modifier) null, Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6)), Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6)), 0, 0, (FlowRowOverflow) null, ComposableLambdaKt.rememberComposableLambda(-492911964, true, new Function3<FlowRowScope, Composer, Integer, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(3);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                    invoke((FlowRowScope) p1, (Composer) p2, ((Number) p3).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(FlowRowScope $this$FlowRow, Composer $composer4, int $changed2) {
                    Intrinsics.checkNotNullParameter($this$FlowRow, "$this$FlowRow");
                    ComposerKt.sourceInformation($composer4, "C*314@12437L66:NotifyScreens.kt#c0lho");
                    if (($changed2 & 81) != 16 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-492911964, $changed2, -1, "com.dino.prueba.TaskEditor.<anonymous>.<anonymous> (NotifyScreens.kt:313)");
                        }
                        Iterable $this$forEach$iv = CollectionsKt.listOf(new Pair[]{TuplesKt.to("una", t.getOnce()), TuplesKt.to("diario", t.getDaily()), TuplesKt.to("semana", t.getWeek()), TuplesKt.to("mes", t.getMonth()), TuplesKt.to("cron", t.getCron())});
                        Palette palette = colors;
                        String str8 = repeat;
                        final JSONObject jSONObject = draft;
                        final Function1<JSONObject, Unit> function5 = function1;
                        for (Object element$iv : $this$forEach$iv) {
                            Pair pair = (Pair) element$iv;
                            final String id = (String) pair.component1();
                            String label = (String) pair.component2();
                            NotifyScreensKt.Chip(palette, label, Intrinsics.areEqual(str8, id), new Function0<Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$3$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(0);
                                }

                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m290invoke();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m290invoke() {
                                    JSONObject jSONObject2 = jSONObject;
                                    Function1<JSONObject, Unit> function6 = function5;
                                    final String str9 = id;
                                    NotifyScreensKt.TaskEditor$patch(jSONObject2, function6, new Function1<JSONObject, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$3$1$1.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object p1) throws JSONException {
                                            invoke((JSONObject) p1);
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(JSONObject $this$patch) throws JSONException {
                                            Intrinsics.checkNotNullParameter($this$patch, "$this$patch");
                                            $this$patch.put("repetir", str9);
                                        }
                                    });
                                }
                            }, $composer4, 0);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }
            }, $composer3, 54), $composer3, 1573296, 57);
            $composer3.startReplaceGroup(431863382);
            ComposerKt.sourceInformation($composer3, "318@12572L30,319@12615L554");
            if (Intrinsics.areEqual(repeat, "cron")) {
                kind2 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
                str2 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
            } else {
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer3, 6);
                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
                ComposerKt.sourceInformationMarkerStart($composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                Modifier modifier$iv2 = Modifier.Companion;
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
                MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                int $changed$iv$iv2 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
                factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv5 = factory$iv$iv$iv4;
                    $composer3.createNode(factory$iv$iv$iv5);
                } else {
                    factory$iv$iv$iv5 = factory$iv$iv$iv4;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv3);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                int i4 = ((48 >> 6) & 112) | 6;
                RowScope $this$TaskEditor_u24lambda_u2456_u24lambda_u2452 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 1644519999, "C320@12689L245,324@12951L204:NotifyScreens.kt#c0lho");
                Modifier modifier$iv3 = RowScope.weight$default($this$TaskEditor_u24lambda_u2456_u24lambda_u2452, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer3, -483455358, kind);
                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv3 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
                factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    $composer3.createNode(factory$iv$iv$iv6);
                } else {
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                    measurePolicy$iv3 = measurePolicy$iv2;
                } else {
                    measurePolicy$iv3 = measurePolicy$iv2;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                    int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                    int i6 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2099939809, "C321@12739L60,322@12820L96:NotifyScreens.kt#c0lho");
                    if (Intrinsics.areEqual(repeat, "una")) {
                        start = t.getDate();
                    } else {
                        start = t.getStart();
                    }
                    FieldLabel(colors, start, $composer3, $changed & 14);
                    String strOptString7 = draft.optString("fecha");
                    Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
                    str2 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                    kind2 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
                    Field(colors, strOptString7, "AAAA-MM-DD", 0, new Function1<String, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$4$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                            invoke((String) p1);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(final String value) {
                            Intrinsics.checkNotNullParameter(value, "value");
                            NotifyScreensKt.TaskEditor$patch(draft, function1, new Function1<JSONObject, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$4$1$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object p1) throws JSONException {
                                    invoke((JSONObject) p1);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(JSONObject $this$patch) throws JSONException {
                                    Intrinsics.checkNotNullParameter($this$patch, "$this$patch");
                                    $this$patch.put("fecha", value);
                                }
                            });
                        }
                    }, $composer3, ($changed & 14) | 384, 8);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    Modifier modifier$iv4 = RowScope.weight$default($this$TaskEditor_u24lambda_u2456_u24lambda_u2452, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    ComposerKt.sourceInformationMarkerStart($composer3, -483455358, kind);
                    Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv3 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv6 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv4 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, kind2);
                    compositeKeyHash$iv$iv5 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                    CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer3, modifier$iv4);
                    factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -692256719, str2);
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        $composer3.createNode(factory$iv$iv$iv7);
                    } else {
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer3);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                        $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                        $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), block$iv$iv$iv5);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                    int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
                    int i8 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2100198442, "C325@13001L26,326@13048L89:NotifyScreens.kt#c0lho");
                    FieldLabel(colors, t.getTime(), $composer3, $changed & 14);
                    String strOptString8 = draft.optString("hora");
                    Intrinsics.checkNotNullExpressionValue(strOptString8, "optString(...)");
                    Field(colors, strOptString8, "HH:MM", 0, new Function1<String, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$4$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                            invoke((String) p1);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(final String value) {
                            Intrinsics.checkNotNullParameter(value, "value");
                            NotifyScreensKt.TaskEditor$patch(draft, function1, new Function1<JSONObject, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$4$2$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object p1) throws JSONException {
                                    invoke((JSONObject) p1);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(JSONObject $this$patch) throws JSONException {
                                    Intrinsics.checkNotNullParameter($this$patch, "$this$patch");
                                    $this$patch.put("hora", value);
                                }
                            });
                        }
                    }, $composer3, ($changed & 14) | 384, 8);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                }
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv4);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                int i9 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
                int i10 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 2099939809, "C321@12739L60,322@12820L96:NotifyScreens.kt#c0lho");
                if (Intrinsics.areEqual(repeat, "una")) {
                    start = t.getDate();
                } else {
                    start = t.getStart();
                }
                FieldLabel(colors, start, $composer3, $changed & 14);
                String strOptString9 = draft.optString("fecha");
                Intrinsics.checkNotNullExpressionValue(strOptString9, "optString(...)");
                str2 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                kind2 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
                Field(colors, strOptString9, "AAAA-MM-DD", 0, new Function1<String, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$4$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                        invoke((String) p1);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(final String value) {
                        Intrinsics.checkNotNullParameter(value, "value");
                        NotifyScreensKt.TaskEditor$patch(draft, function1, new Function1<JSONObject, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$4$1$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object p1) throws JSONException {
                                invoke((JSONObject) p1);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(JSONObject $this$patch) throws JSONException {
                                Intrinsics.checkNotNullParameter($this$patch, "$this$patch");
                                $this$patch.put("fecha", value);
                            }
                        });
                    }
                }, $composer3, ($changed & 14) | 384, 8);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                Modifier modifier$iv5 = RowScope.weight$default($this$TaskEditor_u24lambda_u2456_u24lambda_u2452, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer3, -483455358, kind);
                Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv4 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv7 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv5 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, kind2);
                compositeKeyHash$iv$iv5 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer3, modifier$iv5);
                factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -692256719, str2);
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    $composer3.createNode(factory$iv$iv$iv7);
                } else {
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv6 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), block$iv$iv$iv6);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
                int i11 = ($changed$iv$iv$iv5 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScope columnScope5 = ColumnScopeInstance.INSTANCE;
                int i12 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 2100198442, "C325@13001L26,326@13048L89:NotifyScreens.kt#c0lho");
                FieldLabel(colors, t.getTime(), $composer3, $changed & 14);
                String strOptString10 = draft.optString("hora");
                Intrinsics.checkNotNullExpressionValue(strOptString10, "optString(...)");
                Field(colors, strOptString10, "HH:MM", 0, new Function1<String, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$4$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                        invoke((String) p1);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(final String value) {
                        Intrinsics.checkNotNullParameter(value, "value");
                        NotifyScreensKt.TaskEditor$patch(draft, function1, new Function1<JSONObject, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$4$2$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object p1) throws JSONException {
                                invoke((JSONObject) p1);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(JSONObject $this$patch) throws JSONException {
                                Intrinsics.checkNotNullParameter($this$patch, "$this$patch");
                                $this$patch.put("hora", value);
                            }
                        });
                    }
                }, $composer3, ($changed & 14) | 384, 8);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
            }
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(431884229);
            ComposerKt.sourceInformation($composer3, "331@13226L30,334@13376L428");
            if (Intrinsics.areEqual(repeat, "semana")) {
                FieldLabel(colors, t.getPickDays(), $composer3, $changed & 14);
                Iterable names = kotlin.text.StringsKt.split$default(t.getWeekShort(), new String[]{","}, false, 0, 6, (Object) null);
                setInts = ints(draft.optJSONArray("dias"));
                horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6));
                ComposerKt.sourceInformationMarkerStart($composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                Modifier modifier$iv6 = Modifier.Companion;
                Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getTop();
                MeasurePolicy measurePolicy$iv8 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv2, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                int $changed$iv$iv6 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, kind2);
                compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                CompositionLocalMap localMap$iv$iv6 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer3, modifier$iv6);
                factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -692256719, str2);
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv3 = factory$iv$iv$iv2;
                    $composer3.createNode(factory$iv$iv$iv3);
                } else {
                    factory$iv$iv$iv3 = factory$iv$iv$iv2;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv8, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv7 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv7);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
                int i13 = ($changed$iv$iv$iv6 >> 6) & 14;
                $composer$iv = $composer3;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScope rowScope = RowScopeInstance.INSTANCE;
                int i14 = ((48 >> 6) & 112) | 6;
                $composer2 = $composer$iv;
                ComposerKt.sourceInformationMarkerStart($composer2, 1645271005, "C:NotifyScreens.kt#c0lho");
                $composer2.startReplaceGroup(-85473888);
                ComposerKt.sourceInformation($composer2, "*337@13549L223");
                Iterable $this$forEachIndexed$iv = names;
                index$iv = 0;
                for (Object item$iv : $this$forEachIndexed$iv) {
                    int index$iv2 = index$iv + 1;
                    if (index$iv < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    String label = (String) item$iv;
                    int index = index$iv;
                    final int day = index + 1;
                    Composer $composer4 = $composer2;
                    Chip(colors, label, setInts.contains(Integer.valueOf(day)), new Function0<Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$5$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m291invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m291invoke() {
                            final Set next = setInts.contains(Integer.valueOf(day)) ? SetsKt.minus(setInts, Integer.valueOf(day)) : SetsKt.plus(setInts, Integer.valueOf(day));
                            NotifyScreensKt.TaskEditor$patch(draft, function1, new Function1<JSONObject, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$5$1$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object p1) throws JSONException {
                                    invoke((JSONObject) p1);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(JSONObject $this$patch) throws JSONException {
                                    Intrinsics.checkNotNullParameter($this$patch, "$this$patch");
                                    $this$patch.put("dias", new JSONArray((Collection) CollectionsKt.sorted(next)));
                                }
                            });
                        }
                    }, $composer4, $changed & 14);
                    index$iv = index$iv2;
                    $composer$iv = $composer$iv;
                    horizontalArrangement$iv = horizontalArrangement$iv;
                    $composer2 = $composer4;
                    setInts = setInts;
                    str2 = str2;
                }
                Composer $composer5 = $composer2;
                str3 = str2;
                z = true;
                $composer5.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
            } else {
                str3 = str2;
                z = true;
            }
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(431904514);
            ComposerKt.sourceInformation($composer3, "345@13858L30,347@14074L330,347@13964L440");
            if (Intrinsics.areEqual(repeat, "mes")) {
                FieldLabel(colors, t.getPickDays(), $composer3, $changed & 14);
                final Set<Integer> setInts2 = ints(draft.optJSONArray("diasMes"));
                FlowLayoutKt.FlowRow((Modifier) null, Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6)), Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6)), 0, 0, (FlowRowOverflow) null, ComposableLambdaKt.rememberComposableLambda(1218033783, z, new Function3<FlowRowScope, Composer, Integer, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(3);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((FlowRowScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(FlowRowScope $this$FlowRow, Composer $composer6, int $changed2) {
                        Intrinsics.checkNotNullParameter($this$FlowRow, "$this$FlowRow");
                        ComposerKt.sourceInformation($composer6, "C*349@14137L235:NotifyScreens.kt#c0lho");
                        if (($changed2 & 81) != 16 || !$composer6.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1218033783, $changed2, -1, "com.dino.prueba.TaskEditor.<anonymous>.<anonymous> (NotifyScreens.kt:348)");
                            }
                            Iterable $this$forEach$iv = new IntRange(1, 31);
                            Palette palette = colors;
                            final Set<Integer> set = setInts2;
                            final JSONObject jSONObject = draft;
                            final Function1<JSONObject, Unit> function5 = function1;
                            IntIterator it = $this$forEach$iv.iterator();
                            while (it.hasNext()) {
                                final int element$iv = it.nextInt();
                                NotifyScreensKt.Chip(palette, String.valueOf(element$iv), set.contains(Integer.valueOf(element$iv)), new Function0<Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$6$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(0);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m292invoke();
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m292invoke() {
                                        final Set next = set.contains(Integer.valueOf(element$iv)) ? SetsKt.minus(set, Integer.valueOf(element$iv)) : SetsKt.plus(set, Integer.valueOf(element$iv));
                                        NotifyScreensKt.TaskEditor$patch(jSONObject, function5, new Function1<JSONObject, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$6$1$1.1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            public /* bridge */ /* synthetic */ Object invoke(Object p1) throws JSONException {
                                                invoke((JSONObject) p1);
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(JSONObject $this$patch) throws JSONException {
                                                Intrinsics.checkNotNullParameter($this$patch, "$this$patch");
                                                $this$patch.put("diasMes", new JSONArray((Collection) CollectionsKt.sorted(next)));
                                            }
                                        });
                                    }
                                }, $composer6, 0);
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer6.skipToGroupEnd();
                    }
                }, $composer3, 54), $composer3, 1573296, 57);
            }
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(431924009);
            ComposerKt.sourceInformation($composer3, "357@14459L31,358@14503L101,359@14617L29,360@14769L388,360@14659L498,365@15232L7,365@15170L129");
            str4 = "CC:CompositionLocal.kt#9igjgp";
            if (Intrinsics.areEqual(repeat, "cron")) {
                FieldLabel(colors, t.getCronLabel(), $composer3, $changed & 14);
                String strOptString11 = draft.optString("cron");
                Intrinsics.checkNotNullExpressionValue(strOptString11, "optString(...)");
                str5 = "optString(...)";
                Field(colors, strOptString11, "*/15 9-17 * * 1-5", 0, new Function1<String, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$7
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                        invoke((String) p1);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(final String value) {
                        Intrinsics.checkNotNullParameter(value, "value");
                        NotifyScreensKt.TaskEditor$patch(draft, function1, new Function1<JSONObject, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$7.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object p1) throws JSONException {
                                invoke((JSONObject) p1);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(JSONObject $this$patch) throws JSONException {
                                Intrinsics.checkNotNullParameter($this$patch, "$this$patch");
                                $this$patch.put("cron", value);
                            }
                        });
                    }
                }, $composer3, ($changed & 14) | 384, 8);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
                FlowLayoutKt.FlowRow((Modifier) null, Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6)), Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6)), 0, 0, (FlowRowOverflow) null, ComposableLambdaKt.rememberComposableLambda(-1129203080, z, new Function3<FlowRowScope, Composer, Integer, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$8
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(3);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((FlowRowScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(FlowRowScope $this$FlowRow, Composer $composer6, int $changed2) {
                        Intrinsics.checkNotNullParameter($this$FlowRow, "$this$FlowRow");
                        ComposerKt.sourceInformation($composer6, "C361@14787L105,362@14909L111,363@15037L106:NotifyScreens.kt#c0lho");
                        if (($changed2 & 81) != 16 || !$composer6.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1129203080, $changed2, -1, "com.dino.prueba.TaskEditor.<anonymous>.<anonymous> (NotifyScreens.kt:361)");
                            }
                            Palette palette = colors;
                            String cronHourly = t.getCronHourly();
                            boolean zAreEqual = Intrinsics.areEqual(draft.optString("cron"), "0 * * * *");
                            final JSONObject jSONObject = draft;
                            final Function1<JSONObject, Unit> function5 = function1;
                            NotifyScreensKt.Chip(palette, cronHourly, zAreEqual, new Function0<Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$8.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(0);
                                }

                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m293invoke();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m293invoke() {
                                    NotifyScreensKt.TaskEditor$patch(jSONObject, function5, new Function1<JSONObject, Unit>() { // from class: com.dino.prueba.NotifyScreensKt.TaskEditor.1.8.1.1
                                        public /* bridge */ /* synthetic */ Object invoke(Object p1) throws JSONException {
                                            invoke((JSONObject) p1);
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(JSONObject $this$patch) throws JSONException {
                                            Intrinsics.checkNotNullParameter($this$patch, "$this$patch");
                                            $this$patch.put("cron", "0 * * * *");
                                        }
                                    });
                                }
                            }, $composer6, 0);
                            Palette palette2 = colors;
                            String cronWeekdays = t.getCronWeekdays();
                            boolean zAreEqual2 = Intrinsics.areEqual(draft.optString("cron"), "0 8 * * 1-5");
                            final JSONObject jSONObject2 = draft;
                            final Function1<JSONObject, Unit> function6 = function1;
                            NotifyScreensKt.Chip(palette2, cronWeekdays, zAreEqual2, new Function0<Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$8.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(0);
                                }

                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m294invoke();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m294invoke() {
                                    NotifyScreensKt.TaskEditor$patch(jSONObject2, function6, new Function1<JSONObject, Unit>() { // from class: com.dino.prueba.NotifyScreensKt.TaskEditor.1.8.2.1
                                        public /* bridge */ /* synthetic */ Object invoke(Object p1) throws JSONException {
                                            invoke((JSONObject) p1);
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(JSONObject $this$patch) throws JSONException {
                                            Intrinsics.checkNotNullParameter($this$patch, "$this$patch");
                                            $this$patch.put("cron", "0 8 * * 1-5");
                                        }
                                    });
                                }
                            }, $composer6, 0);
                            Palette palette3 = colors;
                            String cronMonthly = t.getCronMonthly();
                            boolean zAreEqual3 = Intrinsics.areEqual(draft.optString("cron"), "0 9 1 * *");
                            final JSONObject jSONObject3 = draft;
                            final Function1<JSONObject, Unit> function7 = function1;
                            NotifyScreensKt.Chip(palette3, cronMonthly, zAreEqual3, new Function0<Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$8.3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(0);
                                }

                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m295invoke();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m295invoke() {
                                    NotifyScreensKt.TaskEditor$patch(jSONObject3, function7, new Function1<JSONObject, Unit>() { // from class: com.dino.prueba.NotifyScreensKt.TaskEditor.1.8.3.1
                                        public /* bridge */ /* synthetic */ Object invoke(Object p1) throws JSONException {
                                            invoke((JSONObject) p1);
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(JSONObject $this$patch) throws JSONException {
                                            Intrinsics.checkNotNullParameter($this$patch, "$this$patch");
                                            $this$patch.put("cron", "0 9 1 * *");
                                        }
                                    });
                                }
                            }, $composer6, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer6.skipToGroupEnd();
                    }
                }, $composer3, 54), $composer3, 1573296, 57);
                String cronHelp = t.getCronHelp();
                long jM321getMuted0d7_KjU2 = colors.m321getMuted0d7_KjU();
                CompositionLocal this_$iv = DinoAppKt.getLocalBody();
                str4 = "CC:CompositionLocal.kt#9igjgp";
                ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, str4);
                Object objConsume = $composer3.consume(this_$iv);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                TextKt.Text--4IGK_g(cronHelp, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(8), 0.0f, 0.0f, 13, (Object) null), jM321getMuted0d7_KjU2, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 3120, 0, 130992);
            } else {
                str5 = r8;
            }
            $composer3.endReplaceGroup();
            FieldLabel(colors, t.getAction(), $composer3, $changed & 14);
            FlowLayoutKt.FlowRow((Modifier) null, Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6)), Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6)), 0, 0, (FlowRowOverflow) null, ComposableLambdaKt.rememberComposableLambda(260831963, z, new Function3<FlowRowScope, Composer, Integer, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$9
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(3);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                    invoke((FlowRowScope) p1, (Composer) p2, ((Number) p3).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(FlowRowScope $this$FlowRow, Composer $composer6, int $changed2) {
                    Intrinsics.checkNotNullParameter($this$FlowRow, "$this$FlowRow");
                    ComposerKt.sourceInformation($composer6, "C*370@15615L226:NotifyScreens.kt#c0lho");
                    if (($changed2 & 81) != 16 || !$composer6.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(260831963, $changed2, -1, "com.dino.prueba.TaskEditor.<anonymous>.<anonymous> (NotifyScreens.kt:369)");
                        }
                        Iterable $this$forEach$iv = CollectionsKt.listOf(new Pair[]{TuplesKt.to("ninguna", t.getActNone()), TuplesKt.to("programa", t.getActProgram()), TuplesKt.to("cmd", t.getActCmd()), TuplesKt.to("ia", t.getActAi())});
                        Palette palette = colors;
                        final String str8 = kind3;
                        final JSONObject jSONObject = draft;
                        final Function1<JSONObject, Unit> function5 = function1;
                        for (Object element$iv : $this$forEach$iv) {
                            Pair pair = (Pair) element$iv;
                            final String id = (String) pair.component1();
                            String label2 = (String) pair.component2();
                            NotifyScreensKt.Chip(palette, label2, Intrinsics.areEqual(str8, id), new Function0<Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$9$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(0);
                                }

                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m296invoke();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m296invoke() {
                                    JSONObject jSONObject2 = jSONObject;
                                    Function1<JSONObject, Unit> function6 = function5;
                                    final String str9 = id;
                                    final String str10 = str8;
                                    final JSONObject jSONObject3 = jSONObject;
                                    NotifyScreensKt.TaskEditor$patch(jSONObject2, function6, new Function1<JSONObject, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$9$1$1.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object p1) throws JSONException {
                                            invoke((JSONObject) p1);
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(JSONObject $this$patch) throws JSONException {
                                            Intrinsics.checkNotNullParameter($this$patch, "$this$patch");
                                            $this$patch.put("accion", new JSONObject().put("tipo", str9).put("valor", Intrinsics.areEqual(str9, str10) ? NotifyScreensKt.actionValue(jSONObject3) : ""));
                                        }
                                    });
                                }
                            }, $composer6, 0);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer6.skipToGroupEnd();
                }
            }, $composer3, 54), $composer3, 1573296, 57);
            $composer3.startReplaceGroup(431969814);
            ComposerKt.sourceInformation($composer3, "378@15912L29,379@15954L169");
            if (Intrinsics.areEqual(kind3, "programa")) {
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
                Field(colors, actionValue(draft), t.getProgramPh(), 0, new Function1<String, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$10
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                        invoke((String) p1);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(final String value) {
                        Intrinsics.checkNotNullParameter(value, "value");
                        NotifyScreensKt.TaskEditor$patch(draft, function1, new Function1<JSONObject, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$10.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object p1) throws JSONException {
                                invoke((JSONObject) p1);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(JSONObject $this$patch) throws JSONException {
                                Intrinsics.checkNotNullParameter($this$patch, "$this$patch");
                                $this$patch.put("accion", new JSONObject().put("tipo", "programa").put("valor", value));
                            }
                        });
                    }
                }, $composer3, $changed & 14, 8);
            }
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(431978517);
            ComposerKt.sourceInformation($composer3, "384@16175L29,385@16217L160,388@16451L7,388@16390L128");
            if (Intrinsics.areEqual(kind3, "cmd")) {
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
                Field(colors, actionValue(draft), t.getCmdPh(), 0, new Function1<String, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$11
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                        invoke((String) p1);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(final String value) {
                        Intrinsics.checkNotNullParameter(value, "value");
                        NotifyScreensKt.TaskEditor$patch(draft, function1, new Function1<JSONObject, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$11.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object p1) throws JSONException {
                                invoke((JSONObject) p1);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(JSONObject $this$patch) throws JSONException {
                                Intrinsics.checkNotNullParameter($this$patch, "$this$patch");
                                $this$patch.put("accion", new JSONObject().put("tipo", "cmd").put("valor", value));
                            }
                        });
                    }
                }, $composer3, $changed & 14, 8);
                String cmdNote = t.getCmdNote();
                long jM321getMuted0d7_KjU3 = colors.m321getMuted0d7_KjU();
                CompositionLocal this_$iv2 = DinoAppKt.getLocalBody();
                ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, str4);
                Object objConsume2 = $composer3.consume(this_$iv2);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                TextKt.Text--4IGK_g(cmdNote, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(6), 0.0f, 0.0f, 13, (Object) null), jM321getMuted0d7_KjU3, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume2, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 3120, 0, 130992);
            }
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(431991167);
            ComposerKt.sourceInformation($composer3, "391@16569L29,392@16611L172,395@16856L7,395@16796L127");
            if (Intrinsics.areEqual(kind3, "ia")) {
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
                Field(colors, actionValue(draft), t.getAiPh(), 4, new Function1<String, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$12
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                        invoke((String) p1);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(final String value) {
                        Intrinsics.checkNotNullParameter(value, "value");
                        NotifyScreensKt.TaskEditor$patch(draft, function1, new Function1<JSONObject, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$12.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object p1) throws JSONException {
                                invoke((JSONObject) p1);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(JSONObject $this$patch) throws JSONException {
                                Intrinsics.checkNotNullParameter($this$patch, "$this$patch");
                                $this$patch.put("accion", new JSONObject().put("tipo", "ia").put("valor", value));
                            }
                        });
                    }
                }, $composer3, ($changed & 14) | 3072, 0);
                String aiNote = t.getAiNote();
                long jM321getMuted0d7_KjU4 = colors.m321getMuted0d7_KjU();
                CompositionLocal this_$iv3 = DinoAppKt.getLocalBody();
                ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, str4);
                Object objConsume3 = $composer3.consume(this_$iv3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                TextKt.Text--4IGK_g(aiNote, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(6), 0.0f, 0.0f, 13, (Object) null), jM321getMuted0d7_KjU4, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume3, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 3120, 0, 130992);
            }
            $composer3.endReplaceGroup();
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer3, 6);
            AlertSwitch(colors, t.getActive(), t.getActiveNote(), draft.optBoolean("activa", true), new Function1<Boolean, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$13
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    invoke(((Boolean) p1).booleanValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(final boolean on) {
                    NotifyScreensKt.TaskEditor$patch(draft, function1, new Function1<JSONObject, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$13.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object p1) throws JSONException {
                            invoke((JSONObject) p1);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(JSONObject $this$patch) throws JSONException {
                            Intrinsics.checkNotNullParameter($this$patch, "$this$patch");
                            $this$patch.put("activa", on);
                        }
                    });
                }
            }, $composer3, $changed & 14);
            $composer3.startReplaceGroup(432009831);
            ComposerKt.sourceInformation($composer3, "402@17159L30,403@17202L157");
            if (telegramBought) {
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer3, 6);
                AlertSwitch(colors, t.getTelegram(), t.getTelegramNote(), draft.optBoolean("avisarTelegram"), new Function1<Boolean, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$14
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                        invoke(((Boolean) p1).booleanValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(final boolean on) {
                        NotifyScreensKt.TaskEditor$patch(draft, function1, new Function1<JSONObject, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$14.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object p1) throws JSONException {
                                invoke((JSONObject) p1);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(JSONObject $this$patch) throws JSONException {
                                Intrinsics.checkNotNullParameter($this$patch, "$this$patch");
                                $this$patch.put("avisarTelegram", on);
                            }
                        });
                    }
                }, $composer3, $changed & 14);
            }
            $composer3.endReplaceGroup();
            last = draft.optString("ultimoResultado");
            $composer3.startReplaceGroup(432019714);
            ComposerKt.sourceInformation($composer3, "409@17469L30,410@17570L7,410@17512L118,411@17699L7,411@17643L82");
            Intrinsics.checkNotNull(last);
            if (!kotlin.text.StringsKt.isBlank(last)) {
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer3, 6);
                String last2 = t.getLast();
                long jM318getCream0d7_KjU = colors.m318getCream0d7_KjU();
                CompositionLocal this_$iv4 = DinoAppKt.getLocalBody();
                ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, str4);
                Object objConsume4 = $composer3.consume(this_$iv4);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                TextKt.Text--4IGK_g(last2, (Modifier) null, jM318getCream0d7_KjU, TextUnitKt.getSp(14), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume4, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 199680, 0, 130962);
                long jM321getMuted0d7_KjU5 = colors.m321getMuted0d7_KjU();
                CompositionLocal this_$iv5 = DinoAppKt.getLocalBody();
                c = 24402;
                ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, str4);
                Object objConsume5 = $composer3.consume(this_$iv5);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                TextKt.Text--4IGK_g(last, (Modifier) null, jM321getMuted0d7_KjU5, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume5, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 3072, 0, 130994);
            } else {
                c = 24402;
            }
            $composer3.endReplaceGroup();
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), $composer3, 6);
            String save = t.getSave();
            if (!saving) {
                String strOptString12 = draft.optString("titulo");
                str6 = str5;
                Intrinsics.checkNotNullExpressionValue(strOptString12, str6);
                boolean z2 = kotlin.text.StringsKt.isBlank(strOptString12) ^ true;
                String str8 = str6;
                String str9 = kind2;
                str7 = str4;
                Pill(colors, save, true, z2, false, function0, $composer3, ($changed & 14) | 384 | ((r10 << 15) & 458752), 16);
                $composer3.startReplaceGroup(432034511);
                ComposerKt.sourceInformation($composer3, "416@17972L30,417@18015L92");
                strOptString2 = draft.optString("id");
                Intrinsics.checkNotNullExpressionValue(strOptString2, str8);
                if (!(!kotlin.text.StringsKt.isBlank(strOptString2)) && !Intrinsics.areEqual(kind3, "ninguna")) {
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer3, 6);
                    GhostBtn(colors, testing ? t.getAiRunning() : t.getTest(), null, null, !testing, false, false, function4, $composer3, ($changed & 14) | ((r10 << 12) & 29360128), 108);
                }
                $composer3.endReplaceGroup();
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer3, 6);
                Modifier modifier$iv7 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
                ComposerKt.sourceInformationMarkerStart($composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                Alignment.Vertical verticalAlignment$iv3 = Alignment.Companion.getTop();
                MeasurePolicy measurePolicy$iv9 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer3, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                int $changed$iv$iv7 = (54 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, str9);
                compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                CompositionLocalMap localMap$iv$iv7 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer3, modifier$iv7);
                factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -692256719, str3);
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    $composer3.createNode(factory$iv$iv$iv);
                } else {
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv9, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
                int i15 = ($changed$iv$iv$iv7 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                int i16 = ((54 >> 6) & 112) | 6;
                $this$TaskEditor_u24lambda_u2456_u24lambda_u2455 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 1650048632, "C421@18261L95:NotifyScreens.kt#c0lho");
                GhostBtn(colors, t.getCancel(), RowScope.weight$default($this$TaskEditor_u24lambda_u2456_u24lambda_u2455, Modifier.Companion, 1.0f, false, 2, (Object) null), CloseKt.getClose(Icons.Rounded.INSTANCE), false, false, false, function2, $composer3, ($changed & 14) | ((r10 << 18) & 29360128), 112);
                $composer3.startReplaceGroup(-85316609);
                ComposerKt.sourceInformation($composer3, "423@18427L325");
                strOptString3 = draft.optString("id");
                Intrinsics.checkNotNullExpressionValue(strOptString3, str8);
                if (!(!kotlin.text.StringsKt.isBlank(strOptString3))) {
                    if (sureDelete) {
                        delete = t.getDeleteSure();
                    } else {
                        delete = t.getDelete();
                    }
                    GhostBtn(colors, delete, RowScope.weight$default($this$TaskEditor_u24lambda_u2456_u24lambda_u2455, Modifier.Companion, 1.0f, false, 2, (Object) null), DeleteKt.getDelete(Icons.Rounded.INSTANCE), false, true, sureDelete, function3, $composer3, ($changed & 14) | 196608 | (3670016 & $changed) | (($changed1 << 15) & 29360128), 16);
                }
                r10.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(432062911);
                ComposerKt.sourceInformation($composer3, "435@18825L29,436@18953L7,436@18867L112");
                if (!kotlin.text.StringsKt.isBlank(message)) {
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
                    if (error) {
                        jM321getMuted0d7_KjU = colors.m319getHot0d7_KjU();
                    } else {
                        jM321getMuted0d7_KjU = colors.m321getMuted0d7_KjU();
                    }
                    long j = jM321getMuted0d7_KjU;
                    CompositionLocal this_$iv6 = DinoAppKt.getLocalBody();
                    ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, str7);
                    Object objConsume6 = $composer3.consume(this_$iv6);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    TextKt.Text--4IGK_g(message, (Modifier) null, j, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume6, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, (($changed >> 21) & 14) | 3072, 0, 130994);
                }
                $composer3.endReplaceGroup();
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), $composer3, 6);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.dino.prueba.NotifyScreensKt.TaskEditor.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws JSONException {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer, int i17) throws JSONException {
                            NotifyScreensKt.TaskEditor(colors, t, draft, telegramBought, saving, testing, sureDelete, message, error, function1, function0, function2, function3, function4, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1), RecomposeScopeImplKt.updateChangedFlags($changed1));
                        }
                    });
                }
            }
            str6 = str5;
            String str10 = str6;
            String str11 = kind2;
            str7 = str4;
            Pill(colors, save, true, z2, false, function0, $composer3, ($changed & 14) | 384 | ((r10 << 15) & 458752), 16);
            $composer3.startReplaceGroup(432034511);
            ComposerKt.sourceInformation($composer3, "416@17972L30,417@18015L92");
            strOptString2 = draft.optString("id");
            Intrinsics.checkNotNullExpressionValue(strOptString2, str10);
            if (!(!kotlin.text.StringsKt.isBlank(strOptString2))) {
            }
            $composer3.endReplaceGroup();
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer3, 6);
            Modifier modifier$iv8 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
            ComposerKt.sourceInformationMarkerStart($composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            Alignment.Vertical verticalAlignment$iv4 = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv10 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv4, $composer3, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            int $changed$iv$iv8 = (54 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, str11);
            compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
            CompositionLocalMap localMap$iv$iv8 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer3, modifier$iv8);
            factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv8 = (($changed$iv$iv8 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -692256719, str3);
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(factory$iv$iv$iv);
            } else {
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv10, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            } else {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv8, ComposeUiNode.Companion.getSetModifier());
            int i17 = ($changed$iv$iv$iv8 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            int i18 = ((54 >> 6) & 112) | 6;
            $this$TaskEditor_u24lambda_u2456_u24lambda_u2455 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 1650048632, "C421@18261L95:NotifyScreens.kt#c0lho");
            GhostBtn(colors, t.getCancel(), RowScope.weight$default($this$TaskEditor_u24lambda_u2456_u24lambda_u2455, Modifier.Companion, 1.0f, false, 2, (Object) null), CloseKt.getClose(Icons.Rounded.INSTANCE), false, false, false, function2, $composer3, ($changed & 14) | ((r10 << 18) & 29360128), 112);
            $composer3.startReplaceGroup(-85316609);
            ComposerKt.sourceInformation($composer3, "423@18427L325");
            strOptString3 = draft.optString("id");
            Intrinsics.checkNotNullExpressionValue(strOptString3, str10);
            if (!(!kotlin.text.StringsKt.isBlank(strOptString3))) {
                if (sureDelete) {
                    delete = t.getDeleteSure();
                } else {
                    delete = t.getDelete();
                }
                GhostBtn(colors, delete, RowScope.weight$default($this$TaskEditor_u24lambda_u2456_u24lambda_u2455, Modifier.Companion, 1.0f, false, 2, (Object) null), DeleteKt.getDelete(Icons.Rounded.INSTANCE), false, true, sureDelete, function3, $composer3, ($changed & 14) | 196608 | (3670016 & $changed) | (($changed1 << 15) & 29360128), 16);
            }
            r10.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.startReplaceGroup(432062911);
            ComposerKt.sourceInformation($composer3, "435@18825L29,436@18953L7,436@18867L112");
            if (!kotlin.text.StringsKt.isBlank(message)) {
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
                if (error) {
                    jM321getMuted0d7_KjU = colors.m319getHot0d7_KjU();
                } else {
                    jM321getMuted0d7_KjU = colors.m321getMuted0d7_KjU();
                }
                long j2 = jM321getMuted0d7_KjU;
                CompositionLocal this_$iv7 = DinoAppKt.getLocalBody();
                ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, str7);
                Object objConsume7 = $composer3.consume(this_$iv7);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                TextKt.Text--4IGK_g(message, (Modifier) null, j2, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume7, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, (($changed >> 21) & 14) | 3072, 0, 130994);
            }
            $composer3.endReplaceGroup();
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), $composer3, 6);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.dino.prueba.NotifyScreensKt.TaskEditor.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws JSONException {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer, int i19) throws JSONException {
                        NotifyScreensKt.TaskEditor(colors, t, draft, telegramBought, saving, testing, sureDelete, message, error, function1, function0, function2, function3, function4, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1), RecomposeScopeImplKt.updateChangedFlags($changed1));
                    }
                });
            }
        }
        str = "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo";
        measurePolicy$iv = measurePolicy$iv4;
        $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
        $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), block$iv$iv$iv2);
        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
        int i19 = ($changed$iv$iv$iv >> 6) & 14;
        ComposerKt.sourceInformationMarkerStart($composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
        ColumnScope columnScope6 = ColumnScopeInstance.INSTANCE;
        int i20 = ((0 >> 6) & 112) | 6;
        ComposerKt.sourceInformationMarkerStart($composer3, 502172649, "C305@11629L157,306@11795L22,307@11826L32,308@11867L105,309@11981L31,310@12021L104,311@12134L28,312@12281L246,312@12171L356,367@15318L28,368@15465L400,368@15355L510,397@16942L30,398@16981L135,413@17744L30,414@17783L105,419@18126L30,420@18165L611,438@18998L30:NotifyScreens.kt#c0lho");
        strOptString = draft.optString("id");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        if (kotlin.text.StringsKt.isBlank(strOptString)) {
            editTitle = t.getNewItem();
        } else {
            editTitle = t.getEditTitle();
        }
        if (Intrinsics.areEqual(kind3, "ninguna")) {
            kindTask = t.getKindReminder();
        } else {
            kindTask = t.getKindTask();
        }
        ScreenHead(colors, editTitle + " · " + kindTask, function2, $composer3, ($changed & 14) | (($changed1 << 3) & 896));
        DeviceIdBannerKt.DeviceIdBanner(colors, $composer3, $changed & 14);
        FieldLabel(colors, t.getTitleLabel(), $composer3, $changed & 14);
        String strOptString13 = draft.optString("titulo");
        Intrinsics.checkNotNullExpressionValue(strOptString13, "optString(...)");
        kind = str;
        Field(colors, strOptString13, t.getTitlePh(), 0, new Function1<String, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                invoke((String) p1);
                return Unit.INSTANCE;
            }

            public final void invoke(final String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                NotifyScreensKt.TaskEditor$patch(draft, function1, new Function1<JSONObject, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1) throws JSONException {
                        invoke((JSONObject) p1);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(JSONObject $this$patch) throws JSONException {
                        Intrinsics.checkNotNullParameter($this$patch, "$this$patch");
                        $this$patch.put("titulo", kotlin.text.StringsKt.take(value, 160));
                    }
                });
            }
        }, $composer3, $changed & 14, 8);
        FieldLabel(colors, t.getNoteLabel(), $composer3, $changed & 14);
        String strOptString14 = draft.optString("nota");
        Intrinsics.checkNotNullExpressionValue(strOptString14, "optString(...)");
        Field(colors, strOptString14, t.getNotePh(), 3, new Function1<String, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                invoke((String) p1);
                return Unit.INSTANCE;
            }

            public final void invoke(final String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                NotifyScreensKt.TaskEditor$patch(draft, function1, new Function1<JSONObject, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$2.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1) throws JSONException {
                        invoke((JSONObject) p1);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(JSONObject $this$patch) throws JSONException {
                        Intrinsics.checkNotNullParameter($this$patch, "$this$patch");
                        $this$patch.put("nota", value);
                    }
                });
            }
        }, $composer3, ($changed & 14) | 3072, 0);
        FieldLabel(colors, t.getRepeat(), $composer3, $changed & 14);
        FlowLayoutKt.FlowRow((Modifier) null, Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6)), Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6)), 0, 0, (FlowRowOverflow) null, ComposableLambdaKt.rememberComposableLambda(-492911964, true, new Function3<FlowRowScope, Composer, Integer, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(3);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                invoke((FlowRowScope) p1, (Composer) p2, ((Number) p3).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(FlowRowScope $this$FlowRow, Composer $composer6, int $changed2) {
                Intrinsics.checkNotNullParameter($this$FlowRow, "$this$FlowRow");
                ComposerKt.sourceInformation($composer6, "C*314@12437L66:NotifyScreens.kt#c0lho");
                if (($changed2 & 81) != 16 || !$composer6.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-492911964, $changed2, -1, "com.dino.prueba.TaskEditor.<anonymous>.<anonymous> (NotifyScreens.kt:313)");
                    }
                    Iterable $this$forEach$iv = CollectionsKt.listOf(new Pair[]{TuplesKt.to("una", t.getOnce()), TuplesKt.to("diario", t.getDaily()), TuplesKt.to("semana", t.getWeek()), TuplesKt.to("mes", t.getMonth()), TuplesKt.to("cron", t.getCron())});
                    Palette palette = colors;
                    String str12 = repeat;
                    final JSONObject jSONObject = draft;
                    final Function1<? super JSONObject, Unit> function5 = function1;
                    for (Object element$iv : $this$forEach$iv) {
                        Pair pair = (Pair) element$iv;
                        final String id = (String) pair.component1();
                        String label2 = (String) pair.component2();
                        NotifyScreensKt.Chip(palette, label2, Intrinsics.areEqual(str12, id), new Function0<Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$3$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(0);
                            }

                            public /* bridge */ /* synthetic */ Object invoke() {
                                m290invoke();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m290invoke() {
                                JSONObject jSONObject2 = jSONObject;
                                Function1<JSONObject, Unit> function6 = function5;
                                final String str13 = id;
                                NotifyScreensKt.TaskEditor$patch(jSONObject2, function6, new Function1<JSONObject, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$3$1$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object p1) throws JSONException {
                                        invoke((JSONObject) p1);
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(JSONObject $this$patch) throws JSONException {
                                        Intrinsics.checkNotNullParameter($this$patch, "$this$patch");
                                        $this$patch.put("repetir", str13);
                                    }
                                });
                            }
                        }, $composer6, 0);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                $composer6.skipToGroupEnd();
            }
        }, $composer3, 54), $composer3, 1573296, 57);
        $composer3.startReplaceGroup(431863382);
        ComposerKt.sourceInformation($composer3, "318@12572L30,319@12615L554");
        if (Intrinsics.areEqual(repeat, "cron")) {
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer3, 6);
            Arrangement.Horizontal horizontalArrangement$iv5 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
            ComposerKt.sourceInformationMarkerStart($composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            Modifier modifier$iv9 = Modifier.Companion;
            Alignment.Vertical verticalAlignment$iv5 = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv11 = RowKt.rowMeasurePolicy(horizontalArrangement$iv5, verticalAlignment$iv5, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv9 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
            CompositionLocalMap localMap$iv$iv9 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer3, modifier$iv9);
            factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv9 = (($changed$iv$iv9 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv5 = factory$iv$iv$iv4;
                $composer3.createNode(factory$iv$iv$iv5);
            } else {
                factory$iv$iv$iv5 = factory$iv$iv$iv4;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv11, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv9, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv8 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv8);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv9, ComposeUiNode.Companion.getSetModifier());
            int i21 = ($changed$iv$iv$iv9 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            int i22 = ((48 >> 6) & 112) | 6;
            RowScope $this$TaskEditor_u24lambda_u2456_u24lambda_u2453 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 1644519999, "C320@12689L245,324@12951L204:NotifyScreens.kt#c0lho");
            Modifier modifier$iv10 = RowScope.weight$default($this$TaskEditor_u24lambda_u2456_u24lambda_u2453, Modifier.Companion, 1.0f, false, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer3, -483455358, kind);
            Arrangement.Vertical verticalArrangement$iv5 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv5 = Alignment.Companion.getStart();
            measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv5, horizontalAlignment$iv5, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv10 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
            CompositionLocalMap localMap$iv$iv10 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer3, modifier$iv10);
            factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv10 = (($changed$iv$iv10 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(factory$iv$iv$iv6);
            } else {
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv10, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv9 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                measurePolicy$iv3 = measurePolicy$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv10, ComposeUiNode.Companion.getSetModifier());
                int i23 = ($changed$iv$iv$iv10 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScope columnScope7 = ColumnScopeInstance.INSTANCE;
                int i110 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 2099939809, "C321@12739L60,322@12820L96:NotifyScreens.kt#c0lho");
                if (Intrinsics.areEqual(repeat, "una")) {
                    start = t.getDate();
                } else {
                    start = t.getStart();
                }
                FieldLabel(colors, start, $composer3, $changed & 14);
                String strOptString15 = draft.optString("fecha");
                Intrinsics.checkNotNullExpressionValue(strOptString15, "optString(...)");
                str2 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                kind2 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
                Field(colors, strOptString15, "AAAA-MM-DD", 0, new Function1<String, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$4$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                        invoke((String) p1);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(final String value) {
                        Intrinsics.checkNotNullParameter(value, "value");
                        NotifyScreensKt.TaskEditor$patch(draft, function1, new Function1<JSONObject, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$4$1$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object p1) throws JSONException {
                                invoke((JSONObject) p1);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(JSONObject $this$patch) throws JSONException {
                                Intrinsics.checkNotNullParameter($this$patch, "$this$patch");
                                $this$patch.put("fecha", value);
                            }
                        });
                    }
                }, $composer3, ($changed & 14) | 384, 8);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                Modifier modifier$iv11 = RowScope.weight$default($this$TaskEditor_u24lambda_u2456_u24lambda_u2453, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer3, -483455358, kind);
                Arrangement.Vertical verticalArrangement$iv6 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv6 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv12 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv6, horizontalAlignment$iv6, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv11 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, kind2);
                compositeKeyHash$iv$iv5 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                CompositionLocalMap localMap$iv$iv11 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer3, modifier$iv11);
                factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv11 = (($changed$iv$iv11 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -692256719, str2);
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    $composer3.createNode(factory$iv$iv$iv7);
                } else {
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv12, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv11, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv10 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), block$iv$iv$iv10);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv11, ComposeUiNode.Companion.getSetModifier());
                int i111 = ($changed$iv$iv$iv11 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScope columnScope8 = ColumnScopeInstance.INSTANCE;
                int i112 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 2100198442, "C325@13001L26,326@13048L89:NotifyScreens.kt#c0lho");
                FieldLabel(colors, t.getTime(), $composer3, $changed & 14);
                String strOptString16 = draft.optString("hora");
                Intrinsics.checkNotNullExpressionValue(strOptString16, "optString(...)");
                Field(colors, strOptString16, "HH:MM", 0, new Function1<String, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$4$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                        invoke((String) p1);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(final String value) {
                        Intrinsics.checkNotNullParameter(value, "value");
                        NotifyScreensKt.TaskEditor$patch(draft, function1, new Function1<JSONObject, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$4$2$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object p1) throws JSONException {
                                invoke((JSONObject) p1);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(JSONObject $this$patch) throws JSONException {
                                Intrinsics.checkNotNullParameter($this$patch, "$this$patch");
                                $this$patch.put("hora", value);
                            }
                        });
                    }
                }, $composer3, ($changed & 14) | 384, 8);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
            } else {
                measurePolicy$iv3 = measurePolicy$iv2;
            }
            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv9);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv10, ComposeUiNode.Companion.getSetModifier());
            int i24 = ($changed$iv$iv$iv10 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScope columnScope9 = ColumnScopeInstance.INSTANCE;
            int i113 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 2099939809, "C321@12739L60,322@12820L96:NotifyScreens.kt#c0lho");
            if (Intrinsics.areEqual(repeat, "una")) {
                start = t.getDate();
            } else {
                start = t.getStart();
            }
            FieldLabel(colors, start, $composer3, $changed & 14);
            String strOptString17 = draft.optString("fecha");
            Intrinsics.checkNotNullExpressionValue(strOptString17, "optString(...)");
            str2 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
            kind2 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
            Field(colors, strOptString17, "AAAA-MM-DD", 0, new Function1<String, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$4$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    invoke((String) p1);
                    return Unit.INSTANCE;
                }

                public final void invoke(final String value) {
                    Intrinsics.checkNotNullParameter(value, "value");
                    NotifyScreensKt.TaskEditor$patch(draft, function1, new Function1<JSONObject, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$4$1$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object p1) throws JSONException {
                            invoke((JSONObject) p1);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(JSONObject $this$patch) throws JSONException {
                            Intrinsics.checkNotNullParameter($this$patch, "$this$patch");
                            $this$patch.put("fecha", value);
                        }
                    });
                }
            }, $composer3, ($changed & 14) | 384, 8);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Modifier modifier$iv12 = RowScope.weight$default($this$TaskEditor_u24lambda_u2456_u24lambda_u2453, Modifier.Companion, 1.0f, false, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer3, -483455358, kind);
            Arrangement.Vertical verticalArrangement$iv7 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv7 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv13 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv7, horizontalAlignment$iv7, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv12 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, kind2);
            compositeKeyHash$iv$iv5 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
            CompositionLocalMap localMap$iv$iv12 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv12 = ComposedModifierKt.materializeModifier($composer3, modifier$iv12);
            factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv12 = (($changed$iv$iv12 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -692256719, str2);
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(factory$iv$iv$iv7);
            } else {
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv13, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv12, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv11 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
            $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), block$iv$iv$iv11);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv12, ComposeUiNode.Companion.getSetModifier());
            int i114 = ($changed$iv$iv$iv12 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScope columnScope10 = ColumnScopeInstance.INSTANCE;
            int i115 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 2100198442, "C325@13001L26,326@13048L89:NotifyScreens.kt#c0lho");
            FieldLabel(colors, t.getTime(), $composer3, $changed & 14);
            String strOptString18 = draft.optString("hora");
            Intrinsics.checkNotNullExpressionValue(strOptString18, "optString(...)");
            Field(colors, strOptString18, "HH:MM", 0, new Function1<String, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$4$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    invoke((String) p1);
                    return Unit.INSTANCE;
                }

                public final void invoke(final String value) {
                    Intrinsics.checkNotNullParameter(value, "value");
                    NotifyScreensKt.TaskEditor$patch(draft, function1, new Function1<JSONObject, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$4$2$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object p1) throws JSONException {
                            invoke((JSONObject) p1);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(JSONObject $this$patch) throws JSONException {
                            Intrinsics.checkNotNullParameter($this$patch, "$this$patch");
                            $this$patch.put("hora", value);
                        }
                    });
                }
            }, $composer3, ($changed & 14) | 384, 8);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
        } else {
            kind2 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
            str2 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
        }
        $composer3.endReplaceGroup();
        $composer3.startReplaceGroup(431884229);
        ComposerKt.sourceInformation($composer3, "331@13226L30,334@13376L428");
        if (Intrinsics.areEqual(repeat, "semana")) {
            FieldLabel(colors, t.getPickDays(), $composer3, $changed & 14);
            Iterable names2 = kotlin.text.StringsKt.split$default(t.getWeekShort(), new String[]{","}, false, 0, 6, (Object) null);
            setInts = ints(draft.optJSONArray("dias"));
            horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6));
            ComposerKt.sourceInformationMarkerStart($composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            Modifier modifier$iv13 = Modifier.Companion;
            Alignment.Vertical verticalAlignment$iv6 = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv14 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv6, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv13 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, kind2);
            compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
            CompositionLocalMap localMap$iv$iv13 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv13 = ComposedModifierKt.materializeModifier($composer3, modifier$iv13);
            factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv13 = (($changed$iv$iv13 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -692256719, str2);
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv3 = factory$iv$iv$iv2;
                $composer3.createNode(factory$iv$iv$iv3);
            } else {
                factory$iv$iv$iv3 = factory$iv$iv$iv2;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv14, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv13, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv12 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv12);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv13, ComposeUiNode.Companion.getSetModifier());
            int i116 = ($changed$iv$iv$iv13 >> 6) & 14;
            $composer$iv = $composer3;
            ComposerKt.sourceInformationMarkerStart($composer$iv, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            int i117 = ((48 >> 6) & 112) | 6;
            $composer2 = $composer$iv;
            ComposerKt.sourceInformationMarkerStart($composer2, 1645271005, "C:NotifyScreens.kt#c0lho");
            $composer2.startReplaceGroup(-85473888);
            ComposerKt.sourceInformation($composer2, "*337@13549L223");
            Iterable $this$forEachIndexed$iv2 = names2;
            index$iv = 0;
            while (r57.hasNext()) {
                int index$iv3 = index$iv + 1;
                if (index$iv < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                String label2 = (String) item$iv;
                int index2 = index$iv;
                final int day2 = index2 + 1;
                Composer $composer6 = $composer2;
                Chip(colors, label2, setInts.contains(Integer.valueOf(day2)), new Function0<Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$5$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m291invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m291invoke() {
                        final Set<Integer> next = setInts.contains(Integer.valueOf(day2)) ? SetsKt.minus(setInts, Integer.valueOf(day2)) : SetsKt.plus(setInts, Integer.valueOf(day2));
                        NotifyScreensKt.TaskEditor$patch(draft, function1, new Function1<JSONObject, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$5$1$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object p1) throws JSONException {
                                invoke((JSONObject) p1);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(JSONObject $this$patch) throws JSONException {
                                Intrinsics.checkNotNullParameter($this$patch, "$this$patch");
                                $this$patch.put("dias", new JSONArray((Collection) CollectionsKt.sorted(next)));
                            }
                        });
                    }
                }, $composer6, $changed & 14);
                index$iv = index$iv3;
                $composer$iv = $composer$iv;
                horizontalArrangement$iv = horizontalArrangement$iv;
                $composer2 = $composer6;
                setInts = setInts;
                str2 = str2;
            }
            Composer $composer7 = $composer2;
            str3 = str2;
            z = true;
            $composer7.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer7);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
        } else {
            str3 = str2;
            z = true;
        }
        $composer3.endReplaceGroup();
        $composer3.startReplaceGroup(431904514);
        ComposerKt.sourceInformation($composer3, "345@13858L30,347@14074L330,347@13964L440");
        if (Intrinsics.areEqual(repeat, "mes")) {
            FieldLabel(colors, t.getPickDays(), $composer3, $changed & 14);
            final Set<Integer> setInts3 = ints(draft.optJSONArray("diasMes"));
            FlowLayoutKt.FlowRow((Modifier) null, Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6)), Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6)), 0, 0, (FlowRowOverflow) null, ComposableLambdaKt.rememberComposableLambda(1218033783, z, new Function3<FlowRowScope, Composer, Integer, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(3);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                    invoke((FlowRowScope) p1, (Composer) p2, ((Number) p3).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(FlowRowScope $this$FlowRow, Composer $composer8, int $changed2) {
                    Intrinsics.checkNotNullParameter($this$FlowRow, "$this$FlowRow");
                    ComposerKt.sourceInformation($composer8, "C*349@14137L235:NotifyScreens.kt#c0lho");
                    if (($changed2 & 81) != 16 || !$composer8.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1218033783, $changed2, -1, "com.dino.prueba.TaskEditor.<anonymous>.<anonymous> (NotifyScreens.kt:348)");
                        }
                        Iterable $this$forEach$iv = new IntRange(1, 31);
                        Palette palette = colors;
                        final Set<Integer> set = setInts3;
                        final JSONObject jSONObject = draft;
                        final Function1<? super JSONObject, Unit> function5 = function1;
                        IntIterator it = $this$forEach$iv.iterator();
                        while (it.hasNext()) {
                            final int element$iv = it.nextInt();
                            NotifyScreensKt.Chip(palette, String.valueOf(element$iv), set.contains(Integer.valueOf(element$iv)), new Function0<Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$6$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(0);
                                }

                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m292invoke();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m292invoke() {
                                    final Set<Integer> next = set.contains(Integer.valueOf(element$iv)) ? SetsKt.minus(set, Integer.valueOf(element$iv)) : SetsKt.plus(set, Integer.valueOf(element$iv));
                                    NotifyScreensKt.TaskEditor$patch(jSONObject, function5, new Function1<JSONObject, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$6$1$1.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object p1) throws JSONException {
                                            invoke((JSONObject) p1);
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(JSONObject $this$patch) throws JSONException {
                                            Intrinsics.checkNotNullParameter($this$patch, "$this$patch");
                                            $this$patch.put("diasMes", new JSONArray((Collection) CollectionsKt.sorted(next)));
                                        }
                                    });
                                }
                            }, $composer8, 0);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer8.skipToGroupEnd();
                }
            }, $composer3, 54), $composer3, 1573296, 57);
        }
        $composer3.endReplaceGroup();
        $composer3.startReplaceGroup(431924009);
        ComposerKt.sourceInformation($composer3, "357@14459L31,358@14503L101,359@14617L29,360@14769L388,360@14659L498,365@15232L7,365@15170L129");
        str4 = "CC:CompositionLocal.kt#9igjgp";
        if (Intrinsics.areEqual(repeat, "cron")) {
            FieldLabel(colors, t.getCronLabel(), $composer3, $changed & 14);
            String strOptString19 = draft.optString("cron");
            Intrinsics.checkNotNullExpressionValue(strOptString19, "optString(...)");
            str5 = "optString(...)";
            Field(colors, strOptString19, "*/15 9-17 * * 1-5", 0, new Function1<String, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$7
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    invoke((String) p1);
                    return Unit.INSTANCE;
                }

                public final void invoke(final String value) {
                    Intrinsics.checkNotNullParameter(value, "value");
                    NotifyScreensKt.TaskEditor$patch(draft, function1, new Function1<JSONObject, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$7.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object p1) throws JSONException {
                            invoke((JSONObject) p1);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(JSONObject $this$patch) throws JSONException {
                            Intrinsics.checkNotNullParameter($this$patch, "$this$patch");
                            $this$patch.put("cron", value);
                        }
                    });
                }
            }, $composer3, ($changed & 14) | 384, 8);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
            FlowLayoutKt.FlowRow((Modifier) null, Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6)), Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6)), 0, 0, (FlowRowOverflow) null, ComposableLambdaKt.rememberComposableLambda(-1129203080, z, new Function3<FlowRowScope, Composer, Integer, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$8
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(3);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                    invoke((FlowRowScope) p1, (Composer) p2, ((Number) p3).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(FlowRowScope $this$FlowRow, Composer $composer8, int $changed2) {
                    Intrinsics.checkNotNullParameter($this$FlowRow, "$this$FlowRow");
                    ComposerKt.sourceInformation($composer8, "C361@14787L105,362@14909L111,363@15037L106:NotifyScreens.kt#c0lho");
                    if (($changed2 & 81) != 16 || !$composer8.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1129203080, $changed2, -1, "com.dino.prueba.TaskEditor.<anonymous>.<anonymous> (NotifyScreens.kt:361)");
                        }
                        Palette palette = colors;
                        String cronHourly = t.getCronHourly();
                        boolean zAreEqual = Intrinsics.areEqual(draft.optString("cron"), "0 * * * *");
                        final JSONObject jSONObject = draft;
                        final Function1<? super JSONObject, Unit> function5 = function1;
                        NotifyScreensKt.Chip(palette, cronHourly, zAreEqual, new Function0<Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$8.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(0);
                            }

                            public /* bridge */ /* synthetic */ Object invoke() {
                                m293invoke();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m293invoke() {
                                NotifyScreensKt.TaskEditor$patch(jSONObject, function5, new Function1<JSONObject, Unit>() { // from class: com.dino.prueba.NotifyScreensKt.TaskEditor.1.8.1.1
                                    public /* bridge */ /* synthetic */ Object invoke(Object p1) throws JSONException {
                                        invoke((JSONObject) p1);
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(JSONObject $this$patch) throws JSONException {
                                        Intrinsics.checkNotNullParameter($this$patch, "$this$patch");
                                        $this$patch.put("cron", "0 * * * *");
                                    }
                                });
                            }
                        }, $composer8, 0);
                        Palette palette2 = colors;
                        String cronWeekdays = t.getCronWeekdays();
                        boolean zAreEqual2 = Intrinsics.areEqual(draft.optString("cron"), "0 8 * * 1-5");
                        final JSONObject jSONObject2 = draft;
                        final Function1<? super JSONObject, Unit> function6 = function1;
                        NotifyScreensKt.Chip(palette2, cronWeekdays, zAreEqual2, new Function0<Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$8.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(0);
                            }

                            public /* bridge */ /* synthetic */ Object invoke() {
                                m294invoke();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m294invoke() {
                                NotifyScreensKt.TaskEditor$patch(jSONObject2, function6, new Function1<JSONObject, Unit>() { // from class: com.dino.prueba.NotifyScreensKt.TaskEditor.1.8.2.1
                                    public /* bridge */ /* synthetic */ Object invoke(Object p1) throws JSONException {
                                        invoke((JSONObject) p1);
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(JSONObject $this$patch) throws JSONException {
                                        Intrinsics.checkNotNullParameter($this$patch, "$this$patch");
                                        $this$patch.put("cron", "0 8 * * 1-5");
                                    }
                                });
                            }
                        }, $composer8, 0);
                        Palette palette3 = colors;
                        String cronMonthly = t.getCronMonthly();
                        boolean zAreEqual3 = Intrinsics.areEqual(draft.optString("cron"), "0 9 1 * *");
                        final JSONObject jSONObject3 = draft;
                        final Function1<? super JSONObject, Unit> function7 = function1;
                        NotifyScreensKt.Chip(palette3, cronMonthly, zAreEqual3, new Function0<Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$8.3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(0);
                            }

                            public /* bridge */ /* synthetic */ Object invoke() {
                                m295invoke();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m295invoke() {
                                NotifyScreensKt.TaskEditor$patch(jSONObject3, function7, new Function1<JSONObject, Unit>() { // from class: com.dino.prueba.NotifyScreensKt.TaskEditor.1.8.3.1
                                    public /* bridge */ /* synthetic */ Object invoke(Object p1) throws JSONException {
                                        invoke((JSONObject) p1);
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(JSONObject $this$patch) throws JSONException {
                                        Intrinsics.checkNotNullParameter($this$patch, "$this$patch");
                                        $this$patch.put("cron", "0 9 1 * *");
                                    }
                                });
                            }
                        }, $composer8, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer8.skipToGroupEnd();
                }
            }, $composer3, 54), $composer3, 1573296, 57);
            String cronHelp2 = t.getCronHelp();
            long jM321getMuted0d7_KjU6 = colors.m321getMuted0d7_KjU();
            CompositionLocal this_$iv8 = DinoAppKt.getLocalBody();
            str4 = "CC:CompositionLocal.kt#9igjgp";
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, str4);
            Object objConsume8 = $composer3.consume(this_$iv8);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            TextKt.Text--4IGK_g(cronHelp2, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(8), 0.0f, 0.0f, 13, (Object) null), jM321getMuted0d7_KjU6, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume8, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 3120, 0, 130992);
        } else {
            str5 = r8;
        }
        $composer3.endReplaceGroup();
        FieldLabel(colors, t.getAction(), $composer3, $changed & 14);
        FlowLayoutKt.FlowRow((Modifier) null, Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6)), Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6)), 0, 0, (FlowRowOverflow) null, ComposableLambdaKt.rememberComposableLambda(260831963, z, new Function3<FlowRowScope, Composer, Integer, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$9
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(3);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                invoke((FlowRowScope) p1, (Composer) p2, ((Number) p3).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(FlowRowScope $this$FlowRow, Composer $composer8, int $changed2) {
                Intrinsics.checkNotNullParameter($this$FlowRow, "$this$FlowRow");
                ComposerKt.sourceInformation($composer8, "C*370@15615L226:NotifyScreens.kt#c0lho");
                if (($changed2 & 81) != 16 || !$composer8.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(260831963, $changed2, -1, "com.dino.prueba.TaskEditor.<anonymous>.<anonymous> (NotifyScreens.kt:369)");
                    }
                    Iterable $this$forEach$iv = CollectionsKt.listOf(new Pair[]{TuplesKt.to("ninguna", t.getActNone()), TuplesKt.to("programa", t.getActProgram()), TuplesKt.to("cmd", t.getActCmd()), TuplesKt.to("ia", t.getActAi())});
                    Palette palette = colors;
                    final String str12 = kind3;
                    final JSONObject jSONObject = draft;
                    final Function1<? super JSONObject, Unit> function5 = function1;
                    for (Object element$iv : $this$forEach$iv) {
                        Pair pair = (Pair) element$iv;
                        final String id = (String) pair.component1();
                        String label3 = (String) pair.component2();
                        NotifyScreensKt.Chip(palette, label3, Intrinsics.areEqual(str12, id), new Function0<Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$9$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(0);
                            }

                            public /* bridge */ /* synthetic */ Object invoke() {
                                m296invoke();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m296invoke() {
                                JSONObject jSONObject2 = jSONObject;
                                Function1<JSONObject, Unit> function6 = function5;
                                final String str13 = id;
                                final String str14 = str12;
                                final JSONObject jSONObject3 = jSONObject;
                                NotifyScreensKt.TaskEditor$patch(jSONObject2, function6, new Function1<JSONObject, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$9$1$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object p1) throws JSONException {
                                        invoke((JSONObject) p1);
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(JSONObject $this$patch) throws JSONException {
                                        Intrinsics.checkNotNullParameter($this$patch, "$this$patch");
                                        $this$patch.put("accion", new JSONObject().put("tipo", str13).put("valor", Intrinsics.areEqual(str13, str14) ? NotifyScreensKt.actionValue(jSONObject3) : ""));
                                    }
                                });
                            }
                        }, $composer8, 0);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                $composer8.skipToGroupEnd();
            }
        }, $composer3, 54), $composer3, 1573296, 57);
        $composer3.startReplaceGroup(431969814);
        ComposerKt.sourceInformation($composer3, "378@15912L29,379@15954L169");
        if (Intrinsics.areEqual(kind3, "programa")) {
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
            Field(colors, actionValue(draft), t.getProgramPh(), 0, new Function1<String, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$10
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    invoke((String) p1);
                    return Unit.INSTANCE;
                }

                public final void invoke(final String value) {
                    Intrinsics.checkNotNullParameter(value, "value");
                    NotifyScreensKt.TaskEditor$patch(draft, function1, new Function1<JSONObject, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$10.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object p1) throws JSONException {
                            invoke((JSONObject) p1);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(JSONObject $this$patch) throws JSONException {
                            Intrinsics.checkNotNullParameter($this$patch, "$this$patch");
                            $this$patch.put("accion", new JSONObject().put("tipo", "programa").put("valor", value));
                        }
                    });
                }
            }, $composer3, $changed & 14, 8);
        }
        $composer3.endReplaceGroup();
        $composer3.startReplaceGroup(431978517);
        ComposerKt.sourceInformation($composer3, "384@16175L29,385@16217L160,388@16451L7,388@16390L128");
        if (Intrinsics.areEqual(kind3, "cmd")) {
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
            Field(colors, actionValue(draft), t.getCmdPh(), 0, new Function1<String, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$11
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    invoke((String) p1);
                    return Unit.INSTANCE;
                }

                public final void invoke(final String value) {
                    Intrinsics.checkNotNullParameter(value, "value");
                    NotifyScreensKt.TaskEditor$patch(draft, function1, new Function1<JSONObject, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$11.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object p1) throws JSONException {
                            invoke((JSONObject) p1);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(JSONObject $this$patch) throws JSONException {
                            Intrinsics.checkNotNullParameter($this$patch, "$this$patch");
                            $this$patch.put("accion", new JSONObject().put("tipo", "cmd").put("valor", value));
                        }
                    });
                }
            }, $composer3, $changed & 14, 8);
            String cmdNote2 = t.getCmdNote();
            long jM321getMuted0d7_KjU7 = colors.m321getMuted0d7_KjU();
            CompositionLocal this_$iv9 = DinoAppKt.getLocalBody();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, str4);
            Object objConsume9 = $composer3.consume(this_$iv9);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            TextKt.Text--4IGK_g(cmdNote2, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(6), 0.0f, 0.0f, 13, (Object) null), jM321getMuted0d7_KjU7, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume9, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 3120, 0, 130992);
        }
        $composer3.endReplaceGroup();
        $composer3.startReplaceGroup(431991167);
        ComposerKt.sourceInformation($composer3, "391@16569L29,392@16611L172,395@16856L7,395@16796L127");
        if (Intrinsics.areEqual(kind3, "ia")) {
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
            Field(colors, actionValue(draft), t.getAiPh(), 4, new Function1<String, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$12
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    invoke((String) p1);
                    return Unit.INSTANCE;
                }

                public final void invoke(final String value) {
                    Intrinsics.checkNotNullParameter(value, "value");
                    NotifyScreensKt.TaskEditor$patch(draft, function1, new Function1<JSONObject, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$12.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object p1) throws JSONException {
                            invoke((JSONObject) p1);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(JSONObject $this$patch) throws JSONException {
                            Intrinsics.checkNotNullParameter($this$patch, "$this$patch");
                            $this$patch.put("accion", new JSONObject().put("tipo", "ia").put("valor", value));
                        }
                    });
                }
            }, $composer3, ($changed & 14) | 3072, 0);
            String aiNote2 = t.getAiNote();
            long jM321getMuted0d7_KjU8 = colors.m321getMuted0d7_KjU();
            CompositionLocal this_$iv10 = DinoAppKt.getLocalBody();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, str4);
            Object objConsume10 = $composer3.consume(this_$iv10);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            TextKt.Text--4IGK_g(aiNote2, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(6), 0.0f, 0.0f, 13, (Object) null), jM321getMuted0d7_KjU8, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume10, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 3120, 0, 130992);
        }
        $composer3.endReplaceGroup();
        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer3, 6);
        AlertSwitch(colors, t.getActive(), t.getActiveNote(), draft.optBoolean("activa", true), new Function1<Boolean, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$13
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                invoke(((Boolean) p1).booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(final boolean on) {
                NotifyScreensKt.TaskEditor$patch(draft, function1, new Function1<JSONObject, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$13.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1) throws JSONException {
                        invoke((JSONObject) p1);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(JSONObject $this$patch) throws JSONException {
                        Intrinsics.checkNotNullParameter($this$patch, "$this$patch");
                        $this$patch.put("activa", on);
                    }
                });
            }
        }, $composer3, $changed & 14);
        $composer3.startReplaceGroup(432009831);
        ComposerKt.sourceInformation($composer3, "402@17159L30,403@17202L157");
        if (telegramBought) {
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer3, 6);
            AlertSwitch(colors, t.getTelegram(), t.getTelegramNote(), draft.optBoolean("avisarTelegram"), new Function1<Boolean, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$14
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    invoke(((Boolean) p1).booleanValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(final boolean on) {
                    NotifyScreensKt.TaskEditor$patch(draft, function1, new Function1<JSONObject, Unit>() { // from class: com.dino.prueba.NotifyScreensKt$TaskEditor$1$14.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object p1) throws JSONException {
                            invoke((JSONObject) p1);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(JSONObject $this$patch) throws JSONException {
                            Intrinsics.checkNotNullParameter($this$patch, "$this$patch");
                            $this$patch.put("avisarTelegram", on);
                        }
                    });
                }
            }, $composer3, $changed & 14);
        }
        $composer3.endReplaceGroup();
        last = draft.optString("ultimoResultado");
        $composer3.startReplaceGroup(432019714);
        ComposerKt.sourceInformation($composer3, "409@17469L30,410@17570L7,410@17512L118,411@17699L7,411@17643L82");
        Intrinsics.checkNotNull(last);
        if (!kotlin.text.StringsKt.isBlank(last)) {
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer3, 6);
            String last3 = t.getLast();
            long jM318getCream0d7_KjU2 = colors.m318getCream0d7_KjU();
            CompositionLocal this_$iv11 = DinoAppKt.getLocalBody();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, str4);
            Object objConsume11 = $composer3.consume(this_$iv11);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            TextKt.Text--4IGK_g(last3, (Modifier) null, jM318getCream0d7_KjU2, TextUnitKt.getSp(14), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume11, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 199680, 0, 130962);
            long jM321getMuted0d7_KjU9 = colors.m321getMuted0d7_KjU();
            CompositionLocal this_$iv12 = DinoAppKt.getLocalBody();
            c = 24402;
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, str4);
            Object objConsume12 = $composer3.consume(this_$iv12);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            TextKt.Text--4IGK_g(last, (Modifier) null, jM321getMuted0d7_KjU9, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume12, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 3072, 0, 130994);
        } else {
            c = 24402;
        }
        $composer3.endReplaceGroup();
        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), $composer3, 6);
        String save2 = t.getSave();
        if (!saving) {
            String strOptString110 = draft.optString("titulo");
            str6 = str5;
            Intrinsics.checkNotNullExpressionValue(strOptString110, str6);
            if (kotlin.text.StringsKt.isBlank(strOptString110) ^ true) {
            }
            String str12 = str6;
            String str13 = kind2;
            str7 = str4;
            Pill(colors, save2, true, z2, false, function0, $composer3, ($changed & 14) | 384 | ((r10 << 15) & 458752), 16);
            $composer3.startReplaceGroup(432034511);
            ComposerKt.sourceInformation($composer3, "416@17972L30,417@18015L92");
            strOptString2 = draft.optString("id");
            Intrinsics.checkNotNullExpressionValue(strOptString2, str12);
            if (!(!kotlin.text.StringsKt.isBlank(strOptString2))) {
            }
            $composer3.endReplaceGroup();
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer3, 6);
            Modifier modifier$iv14 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Arrangement.Horizontal horizontalArrangement$iv6 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
            ComposerKt.sourceInformationMarkerStart($composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            Alignment.Vertical verticalAlignment$iv7 = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv15 = RowKt.rowMeasurePolicy(horizontalArrangement$iv6, verticalAlignment$iv7, $composer3, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            int $changed$iv$iv14 = (54 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, str13);
            compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
            CompositionLocalMap localMap$iv$iv14 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv14 = ComposedModifierKt.materializeModifier($composer3, modifier$iv14);
            factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv14 = (($changed$iv$iv14 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -692256719, str3);
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(factory$iv$iv$iv);
            } else {
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv15, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv14, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            } else {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv14, ComposeUiNode.Companion.getSetModifier());
            int i118 = ($changed$iv$iv$iv14 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            int i119 = ((54 >> 6) & 112) | 6;
            $this$TaskEditor_u24lambda_u2456_u24lambda_u2455 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 1650048632, "C421@18261L95:NotifyScreens.kt#c0lho");
            GhostBtn(colors, t.getCancel(), RowScope.weight$default($this$TaskEditor_u24lambda_u2456_u24lambda_u2455, Modifier.Companion, 1.0f, false, 2, (Object) null), CloseKt.getClose(Icons.Rounded.INSTANCE), false, false, false, function2, $composer3, ($changed & 14) | ((r10 << 18) & 29360128), 112);
            $composer3.startReplaceGroup(-85316609);
            ComposerKt.sourceInformation($composer3, "423@18427L325");
            strOptString3 = draft.optString("id");
            Intrinsics.checkNotNullExpressionValue(strOptString3, str12);
            if (!(!kotlin.text.StringsKt.isBlank(strOptString3))) {
                if (sureDelete) {
                    delete = t.getDeleteSure();
                } else {
                    delete = t.getDelete();
                }
                GhostBtn(colors, delete, RowScope.weight$default($this$TaskEditor_u24lambda_u2456_u24lambda_u2455, Modifier.Companion, 1.0f, false, 2, (Object) null), DeleteKt.getDelete(Icons.Rounded.INSTANCE), false, true, sureDelete, function3, $composer3, ($changed & 14) | 196608 | (3670016 & $changed) | (($changed1 << 15) & 29360128), 16);
            }
            r10.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.startReplaceGroup(432062911);
            ComposerKt.sourceInformation($composer3, "435@18825L29,436@18953L7,436@18867L112");
            if (!kotlin.text.StringsKt.isBlank(message)) {
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
                if (error) {
                    jM321getMuted0d7_KjU = colors.m319getHot0d7_KjU();
                } else {
                    jM321getMuted0d7_KjU = colors.m321getMuted0d7_KjU();
                }
                long j3 = jM321getMuted0d7_KjU;
                CompositionLocal this_$iv13 = DinoAppKt.getLocalBody();
                ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, str7);
                Object objConsume13 = $composer3.consume(this_$iv13);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                TextKt.Text--4IGK_g(message, (Modifier) null, j3, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume13, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, (($changed >> 21) & 14) | 3072, 0, 130994);
            }
            $composer3.endReplaceGroup();
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), $composer3, 6);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.dino.prueba.NotifyScreensKt.TaskEditor.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws JSONException {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer, int i120) throws JSONException {
                        NotifyScreensKt.TaskEditor(colors, t, draft, telegramBought, saving, testing, sureDelete, message, error, function1, function0, function2, function3, function4, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1), RecomposeScopeImplKt.updateChangedFlags($changed1));
                    }
                });
            }
        }
        str6 = str5;
        String str14 = str6;
        String str15 = kind2;
        str7 = str4;
        Pill(colors, save2, true, z2, false, function0, $composer3, ($changed & 14) | 384 | ((r10 << 15) & 458752), 16);
        $composer3.startReplaceGroup(432034511);
        ComposerKt.sourceInformation($composer3, "416@17972L30,417@18015L92");
        strOptString2 = draft.optString("id");
        Intrinsics.checkNotNullExpressionValue(strOptString2, str14);
        if (!(!kotlin.text.StringsKt.isBlank(strOptString2))) {
        }
        $composer3.endReplaceGroup();
        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer3, 6);
        Modifier modifier$iv15 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
        Arrangement.Horizontal horizontalArrangement$iv7 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
        ComposerKt.sourceInformationMarkerStart($composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
        Alignment.Vertical verticalAlignment$iv8 = Alignment.Companion.getTop();
        MeasurePolicy measurePolicy$iv16 = RowKt.rowMeasurePolicy(horizontalArrangement$iv7, verticalAlignment$iv8, $composer3, ((54 >> 3) & 14) | ((54 >> 3) & 112));
        int $changed$iv$iv15 = (54 << 3) & 112;
        ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, str15);
        compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
        CompositionLocalMap localMap$iv$iv15 = $composer3.getCurrentCompositionLocalMap();
        Modifier materialized$iv$iv15 = ComposedModifierKt.materializeModifier($composer3, modifier$iv15);
        factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
        int $changed$iv$iv$iv15 = (($changed$iv$iv15 << 6) & 896) | 6;
        ComposerKt.sourceInformationMarkerStart($composer3, -692256719, str3);
        if (!($composer3.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        $composer3.startReusableNode();
        if ($composer3.getInserting()) {
            $composer3.createNode(factory$iv$iv$iv);
        } else {
            $composer3.useNode();
        }
        $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv16, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv15, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
        } else {
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
        }
        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv15, ComposeUiNode.Companion.getSetModifier());
        int i1110 = ($changed$iv$iv$iv15 >> 6) & 14;
        ComposerKt.sourceInformationMarkerStart($composer3, -407840262, "C101@5126L9:Row.kt#2w3rfo");
        int i1111 = ((54 >> 6) & 112) | 6;
        $this$TaskEditor_u24lambda_u2456_u24lambda_u2455 = RowScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart($composer3, 1650048632, "C421@18261L95:NotifyScreens.kt#c0lho");
        GhostBtn(colors, t.getCancel(), RowScope.weight$default($this$TaskEditor_u24lambda_u2456_u24lambda_u2455, Modifier.Companion, 1.0f, false, 2, (Object) null), CloseKt.getClose(Icons.Rounded.INSTANCE), false, false, false, function2, $composer3, ($changed & 14) | ((r10 << 18) & 29360128), 112);
        $composer3.startReplaceGroup(-85316609);
        ComposerKt.sourceInformation($composer3, "423@18427L325");
        strOptString3 = draft.optString("id");
        Intrinsics.checkNotNullExpressionValue(strOptString3, str14);
        if (!(!kotlin.text.StringsKt.isBlank(strOptString3))) {
            if (sureDelete) {
                delete = t.getDeleteSure();
            } else {
                delete = t.getDelete();
            }
            GhostBtn(colors, delete, RowScope.weight$default($this$TaskEditor_u24lambda_u2456_u24lambda_u2455, Modifier.Companion, 1.0f, false, 2, (Object) null), DeleteKt.getDelete(Icons.Rounded.INSTANCE), false, true, sureDelete, function3, $composer3, ($changed & 14) | 196608 | (3670016 & $changed) | (($changed1 << 15) & 29360128), 16);
        }
        r10.endReplaceGroup();
        ComposerKt.sourceInformationMarkerEnd($composer3);
        ComposerKt.sourceInformationMarkerEnd($composer3);
        $composer3.endNode();
        ComposerKt.sourceInformationMarkerEnd($composer3);
        ComposerKt.sourceInformationMarkerEnd($composer3);
        ComposerKt.sourceInformationMarkerEnd($composer3);
        $composer3.startReplaceGroup(432062911);
        ComposerKt.sourceInformation($composer3, "435@18825L29,436@18953L7,436@18867L112");
        if (!kotlin.text.StringsKt.isBlank(message)) {
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
            if (error) {
                jM321getMuted0d7_KjU = colors.m319getHot0d7_KjU();
            } else {
                jM321getMuted0d7_KjU = colors.m321getMuted0d7_KjU();
            }
            long j4 = jM321getMuted0d7_KjU;
            CompositionLocal this_$iv14 = DinoAppKt.getLocalBody();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, str7);
            Object objConsume14 = $composer3.consume(this_$iv14);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            TextKt.Text--4IGK_g(message, (Modifier) null, j4, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume14, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, (($changed >> 21) & 14) | 3072, 0, 130994);
        }
        $composer3.endReplaceGroup();
        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), $composer3, 6);
        ComposerKt.sourceInformationMarkerEnd($composer3);
        ComposerKt.sourceInformationMarkerEnd($composer3);
        $composer3.endNode();
        ComposerKt.sourceInformationMarkerEnd($composer3);
        ComposerKt.sourceInformationMarkerEnd($composer3);
        ComposerKt.sourceInformationMarkerEnd($composer3);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.dino.prueba.NotifyScreensKt.TaskEditor.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws JSONException {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer, int i120) throws JSONException {
                    NotifyScreensKt.TaskEditor(colors, t, draft, telegramBought, saving, testing, sureDelete, message, error, function1, function0, function2, function3, function4, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1), RecomposeScopeImplKt.updateChangedFlags($changed1));
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TaskEditor$patch(JSONObject $draft, Function1<? super JSONObject, Unit> function1, Function1<? super JSONObject, Unit> function2) {
        JSONObject next = new JSONObject($draft.toString());
        function2.invoke(next);
        function1.invoke(next);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TaskRow(final Palette colors, final TaskTexts t, final String lang, final JSONObject task, final Function0<Unit> function0, final Function0<Unit> function1, Composer $composer, final int $changed) {
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Function0 factory$iv$iv$iv3;
        String next;
        String badge;
        Composer $composer2 = $composer.startRestartGroup(1385907911);
        ComposerKt.sourceInformation($composer2, "C(TaskRow)P(!1,4!1,5,3)453@19290L1926:NotifyScreens.kt#c0lho");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1385907911, $changed, -1, "com.dino.prueba.TaskRow (NotifyScreens.kt:450)");
        }
        String kind = actionKind(task);
        boolean paused = !task.optBoolean("activa", true);
        Modifier modifier$iv = PaddingKt.padding-3ABfNKs(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(18))), colors.m323getPanel0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(12));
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
        RowScope $this$TaskRow_u24lambda_u2459 = RowScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart($composer2, 257161819, "C461@19524L542,472@20075L1135:NotifyScreens.kt#c0lho");
        Modifier modifier$iv2 = ClickableKt.clickable-XHw0xAI$default(BackgroundKt.background-bw27NRU$default(BorderKt.border-xT4_qwU(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(28)), RoundedCornerShapeKt.getCircleShape()), Dp.constructor-impl((float) 1.5d), task.optBoolean("hecha") ? colors.m317getAccent0d7_KjU() : colors.m321getMuted0d7_KjU(), RoundedCornerShapeKt.getCircleShape()), task.optBoolean("hecha") ? colors.m317getAccent0d7_KjU() : colors.m320getInk0d7_KjU(), (Shape) null, 2, (Object) null), false, (String) null, (Role) null, function0, 7, (Object) null);
        Alignment contentAlignment$iv = Alignment.Companion.getCenter();
        ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
        MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
        int $changed$iv$iv2 = (48 << 3) & 112;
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
        ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
        BoxScope boxScope = BoxScopeInstance.INSTANCE;
        int i4 = ((48 >> 6) & 112) | 6;
        ComposerKt.sourceInformationMarkerStart($composer2, -1856122090, "C:NotifyScreens.kt#c0lho");
        $composer2.startReplaceGroup(-891158899);
        ComposerKt.sourceInformation($composer2, "470@19962L94");
        if (task.optBoolean("hecha")) {
            IconKt.Icon-ww6aTOc(CheckKt.getCheck(Icons.Rounded.INSTANCE), t.getMarkUndo(), SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), colors.m322getOnAccent0d7_KjU(), $composer2, 384, 0);
        }
        $composer2.endReplaceGroup();
        ComposerKt.sourceInformationMarkerEnd($composer2);
        ComposerKt.sourceInformationMarkerEnd($composer2);
        $composer2.endNode();
        ComposerKt.sourceInformationMarkerEnd($composer2);
        ComposerKt.sourceInformationMarkerEnd($composer2);
        ComposerKt.sourceInformationMarkerEnd($composer2);
        Modifier modifier$iv3 = ClickableKt.clickable-XHw0xAI$default(PaddingKt.padding-qDBjuR0$default(RowScope.weight$default($this$TaskRow_u24lambda_u2459, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(12), 0.0f, 0.0f, 0.0f, 14, (Object) null), false, (String) null, (Role) null, function1, 7, (Object) null);
        ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
        Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
        MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
        int $changed$iv$iv3 = (0 << 3) & 112;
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
        ComposerKt.sourceInformationMarkerStart($composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
        ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
        int i6 = ((0 >> 6) & 112) | 6;
        ComposerKt.sourceInformationMarkerStart($composer2, -1855788716, "C478@20318L7,478@20242L136,479@20468L7,479@20391L103,490@21174L7,490@21106L94:NotifyScreens.kt#c0lho");
        String strOptString = task.optString("titulo");
        long jM318getCream0d7_KjU = colors.m318getCream0d7_KjU();
        CompositionLocal this_$iv = DinoAppKt.getLocalBody();
        ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        Object objConsume = $composer2.consume(this_$iv);
        ComposerKt.sourceInformationMarkerEnd($composer2);
        FontFamily fontFamily = (FontFamily) objConsume;
        FontWeight semiBold = FontWeight.Companion.getSemiBold();
        long sp = TextUnitKt.getSp(16);
        Intrinsics.checkNotNull(strOptString);
        TextKt.Text--4IGK_g(strOptString, (Modifier) null, jM318getCream0d7_KjU, sp, (FontStyle) null, semiBold, fontFamily, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 199680, 0, 130962);
        String strDescribeUi = describeUi(task, t, lang);
        long jM321getMuted0d7_KjU = colors.m321getMuted0d7_KjU();
        CompositionLocal this_$iv2 = DinoAppKt.getLocalBody();
        ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        Object objConsume2 = $composer2.consume(this_$iv2);
        ComposerKt.sourceInformationMarkerEnd($composer2);
        TextKt.Text--4IGK_g(strDescribeUi, (Modifier) null, jM321getMuted0d7_KjU, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume2, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3072, 0, 130994);
        $composer2.startReplaceGroup(-891140436);
        ComposerKt.sourceInformation($composer2, "481@20640L7,481@20566L114");
        String strOptString2 = task.optString("nota");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        if (!kotlin.text.StringsKt.isBlank(strOptString2)) {
            String strOptString3 = task.optString("nota");
            long jM321getMuted0d7_KjU2 = colors.m321getMuted0d7_KjU();
            CompositionLocal this_$iv3 = DinoAppKt.getLocalBody();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume3 = $composer2.consume(this_$iv3);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            long sp2 = TextUnitKt.getSp(12);
            Intrinsics.checkNotNull(strOptString3);
            TextKt.Text--4IGK_g(strOptString3, (Modifier) null, jM321getMuted0d7_KjU2, sp2, (FontStyle) null, (FontWeight) null, (FontFamily) objConsume3, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 2, 0, (Function1) null, (TextStyle) null, $composer2, 3072, 3072, 122802);
        }
        $composer2.endReplaceGroup();
        if (paused) {
            next = t.getPaused();
        } else {
            String strOptString4 = task.optString("proxima");
            Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
            if (!kotlin.text.StringsKt.isBlank(strOptString4)) {
                String next2 = t.getNext();
                String strOptString5 = task.optString("proxima");
                Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
                next = t.fill(next2, TuplesKt.to("when", formatNext(strOptString5, t, lang)));
            } else {
                next = task.optBoolean("hecha") ? "" : t.getNoNext();
            }
        }
        if (Intrinsics.areEqual(kind, "ninguna")) {
            badge = t.getKindReminder();
        } else {
            badge = t.getKindTask() + " · " + actionLabel(kind, t);
        }
        String str = next + "  " + badge;
        long jM317getAccent0d7_KjU = colors.m317getAccent0d7_KjU();
        CompositionLocal this_$iv4 = DinoAppKt.getLocalBody();
        ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        Object objConsume4 = $composer2.consume(this_$iv4);
        ComposerKt.sourceInformationMarkerEnd($composer2);
        TextKt.Text--4IGK_g(str, (Modifier) null, jM317getAccent0d7_KjU, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume4, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3072, 0, 130994);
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
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.dino.prueba.NotifyScreensKt.TaskRow.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer, int i7) {
                    NotifyScreensKt.TaskRow(colors, t, lang, task, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1));
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AlertSwitch(final Palette colors, final String title, final String note, final boolean on, final Function1<? super Boolean, Unit> function1, Composer $composer, final int $changed) {
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Composer $composer2 = $composer.startRestartGroup(-2124751706);
        ComposerKt.sourceInformation($composer2, "C(AlertSwitch)P(!1,4)497@21350L985:NotifyScreens.kt#c0lho");
        int $dirty = $changed;
        if (($changed & 14) == 0) {
            $dirty |= $composer2.changed(colors) ? 4 : 2;
        }
        if (($changed & 112) == 0) {
            $dirty |= $composer2.changed(title) ? 32 : 16;
        }
        if (($changed & 896) == 0) {
            $dirty |= $composer2.changed(note) ? 256 : 128;
        }
        if (($changed & 7168) == 0) {
            $dirty |= $composer2.changed(on) ? 2048 : 1024;
        }
        if ((57344 & $changed) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 16384 : 8192;
        }
        if ((46811 & $dirty) != 9362 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2124751706, $dirty, -1, "com.dino.prueba.AlertSwitch (NotifyScreens.kt:496)");
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(18))), colors.m323getPanel0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(16), Dp.constructor-impl(14));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv3;
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv3;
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
            RowScope $this$AlertSwitch_u24lambda_u2461 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, -1923679412, "C505@21615L285,512@22019L299,509@21909L420:NotifyScreens.kt#c0lho");
            Modifier modifier$iv2 = PaddingKt.padding-qDBjuR0$default(RowScope.weight$default($this$AlertSwitch_u24lambda_u2461, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, 0.0f, Dp.constructor-impl(12), 0.0f, 11, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv2 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
            Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv2 = factory$iv$iv$iv4;
                $composer2.createNode(factory$iv$iv$iv2);
            } else {
                factory$iv$iv$iv2 = factory$iv$iv$iv4;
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
            ComposerKt.sourceInformationMarkerStart($composer2, 1890794499, "C506@21735L7,506@21678L117,507@21864L7,507@21808L82:NotifyScreens.kt#c0lho");
            long jM318getCream0d7_KjU = colors.m318getCream0d7_KjU();
            CompositionLocal this_$iv = DinoAppKt.getLocalBody();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            TextKt.Text--4IGK_g(title, (Modifier) null, jM318getCream0d7_KjU, TextUnitKt.getSp(16), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, (($dirty >> 3) & 14) | 199680, 0, 130962);
            long jM321getMuted0d7_KjU = colors.m321getMuted0d7_KjU();
            CompositionLocal this_$iv2 = DinoAppKt.getLocalBody();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer2.consume(this_$iv2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            TextKt.Text--4IGK_g(note, (Modifier) null, jM321getMuted0d7_KjU, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume2, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, (($dirty >> 6) & 14) | 3072, 0, 130994);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            SwitchKt.Switch(on, function1, (Modifier) null, (Function2) null, false, SwitchDefaults.INSTANCE.colors-V1nXRL4(colors.m322getOnAccent0d7_KjU(), colors.m317getAccent0d7_KjU(), 0L, 0L, colors.m318getCream0d7_KjU(), colors.m320getInk0d7_KjU(), Color.copy-wmQWz5c$default(colors.m321getMuted0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 0, SwitchDefaults.$stable << 18, 65420), (MutableInteractionSource) null, $composer2, (($dirty >> 9) & 14) | (($dirty >> 9) & 112), 92);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.dino.prueba.NotifyScreensKt.AlertSwitch.2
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
                    NotifyScreensKt.AlertSwitch(colors, title, note, on, function1, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1));
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ScreenHead(final Palette colors, final String title, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Function0 factory$iv$iv$iv3;
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(-90412248);
        ComposerKt.sourceInformation($composer3, "C(ScreenHead)P(!1,2)525@22432L825:NotifyScreens.kt#c0lho");
        int $dirty = $changed;
        if (($changed & 14) == 0) {
            $dirty |= $composer3.changed(colors) ? 4 : 2;
        }
        if (($changed & 112) == 0) {
            $dirty |= $composer3.changed(title) ? 32 : 16;
        }
        if (($changed & 896) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 731) != 146 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-90412248, $dirty2, -1, "com.dino.prueba.ScreenHead (NotifyScreens.kt:524)");
            }
            Modifier modifier$iv = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            int $changed$iv$iv = (6 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv4;
                $composer3.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv4;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i2 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -105358835, "C526@22474L777:NotifyScreens.kt#c0lho");
            Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(8), 1, (Object) null);
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv2 = (390 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
            CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
            Function0 factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv2 = factory$iv$iv$iv5;
                $composer3.createNode(factory$iv$iv$iv2);
            } else {
                factory$iv$iv$iv2 = factory$iv$iv$iv5;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScope rowScope = RowScopeInstance.INSTANCE;
            int i4 = ((390 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 1154009517, "C532@22655L330,545@23091L7,542@22994L247:NotifyScreens.kt#c0lho");
            Modifier modifier$iv3 = ClickableKt.clickable-XHw0xAI$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(42)), RoundedCornerShapeKt.getCircleShape()), colors.m323getPanel0d7_KjU(), (Shape) null, 2, (Object) null), false, (String) null, (Role) null, function0, 7, (Object) null);
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv3 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
            CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
            Function0 factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv3 = factory$iv$iv$iv6;
                $composer3.createNode(factory$iv$iv$iv3);
            } else {
                factory$iv$iv$iv3 = factory$iv$iv$iv6;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv3);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
            int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            int i6 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1541793901, "C540@22906L69:NotifyScreens.kt#c0lho");
            IconKt.Icon-ww6aTOc(ArrowBackKt.getArrowBack(Icons.AutoMirrored.Rounded.INSTANCE), (String) null, (Modifier) null, colors.m318getCream0d7_KjU(), $composer3, 48, 4);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            long jM318getCream0d7_KjU = colors.m318getCream0d7_KjU();
            CompositionLocal this_$iv = DinoAppKt.getLocalDisplay();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer2 = $composer3;
            TextKt.Text--4IGK_g(title, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(10), 0.0f, 0.0f, 0.0f, 14, (Object) null), jM318getCream0d7_KjU, TextUnitKt.getSp(24), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, (($dirty2 >> 3) & 14) | 199728, 0, 130960);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.dino.prueba.NotifyScreensKt.ScreenHead.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer, int i7) {
                    NotifyScreensKt.ScreenHead(colors, title, function0, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1));
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FieldLabel(final Palette colors, final String text, Composer $composer, final int $changed) {
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(-1554316702);
        ComposerKt.sourceInformation($composer3, "C(FieldLabel)556@23389L7,556@23333L139:NotifyScreens.kt#c0lho");
        int $dirty = $changed;
        if (($changed & 14) == 0) {
            $dirty |= $composer3.changed(colors) ? 4 : 2;
        }
        if (($changed & 112) == 0) {
            $dirty |= $composer3.changed(text) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 91) == 18 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1554316702, $dirty2, -1, "com.dino.prueba.FieldLabel (NotifyScreens.kt:555)");
            }
            long jM321getMuted0d7_KjU = colors.m321getMuted0d7_KjU();
            CompositionLocal this_$iv = DinoAppKt.getLocalBody();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer2 = $composer3;
            TextKt.Text--4IGK_g(text, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(12), 0.0f, Dp.constructor-impl(6), 5, (Object) null), jM321getMuted0d7_KjU, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, (($dirty2 >> 3) & 14) | 3120, 0, 130992);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.dino.prueba.NotifyScreensKt.FieldLabel.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer, int i) {
                    NotifyScreensKt.FieldLabel(colors, text, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1));
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Field(final Palette colors, final String value, final String hint, int minLines, final Function1<? super String, Unit> function1, Composer $composer, final int $changed, final int i) {
        int i2;
        int minLines2;
        Composer $composer2 = $composer.startRestartGroup(1293059893);
        ComposerKt.sourceInformation($composer2, "C(Field)P(!1,4)564@23753L7,572@24082L196,561@23605L680:NotifyScreens.kt#c0lho");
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
                ComposerKt.traceEventStart(1293059893, $dirty, -1, "com.dino.prueba.Field (NotifyScreens.kt:560)");
            }
            long jM318getCream0d7_KjU = colors.m318getCream0d7_KjU();
            CompositionLocal this_$iv = DinoAppKt.getLocalBody();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            BasicTextFieldKt.BasicTextField(value, function1, PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(14))), colors.m323getPanel0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(14), Dp.constructor-impl(12)), false, false, new TextStyle(jM318getCream0d7_KjU, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) objConsume, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777180, (DefaultConstructorMarker) null), (KeyboardOptions) null, (KeyboardActions) null, false, 0, minLines3, (VisualTransformation) null, (Function1) null, (MutableInteractionSource) null, new SolidColor(colors.m317getAccent0d7_KjU(), (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(1736380139, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: com.dino.prueba.NotifyScreensKt.Field.1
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
                    ComposerKt.sourceInformation($composer3, "C573@24105L163:NotifyScreens.kt#c0lho");
                    int $dirty2 = $changed2;
                    if (($changed2 & 14) == 0) {
                        $dirty2 |= $composer3.changedInstance(function2) ? 4 : 2;
                    }
                    if (($dirty2 & 91) != 18 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1736380139, $dirty2, -1, "com.dino.prueba.Field.<anonymous> (NotifyScreens.kt:573)");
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
                            ComposerKt.sourceInformationMarkerStart($composer3, -1092213362, "C575@24247L7:NotifyScreens.kt#c0lho");
                            $composer3.startReplaceGroup(-1974895363);
                            ComposerKt.sourceInformation($composer3, "574@24204L7,574@24148L82");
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
                        ComposerKt.sourceInformationMarkerStart($composer3, -1092213362, "C575@24247L7:NotifyScreens.kt#c0lho");
                        $composer3.startReplaceGroup(-1974895363);
                        ComposerKt.sourceInformation($composer3, "574@24204L7,574@24148L82");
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.dino.prueba.NotifyScreensKt.Field.2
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
                    NotifyScreensKt.Field(colors, value, hint, i4, function1, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1), i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Chip(final Palette colors, final String label, final boolean on, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(2026443436);
        ComposerKt.sourceInformation($composer2, "C(Chip)586@24501L7,583@24390L390:NotifyScreens.kt#c0lho");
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
            $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        if (($dirty & 5851) == 1170 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2026443436, $dirty, -1, "com.dino.prueba.Chip (NotifyScreens.kt:582)");
            }
            long jM322getOnAccent0d7_KjU = on ? colors.m322getOnAccent0d7_KjU() : colors.m318getCream0d7_KjU();
            CompositionLocal this_$iv = DinoAppKt.getLocalBody();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            TextKt.Text--4IGK_g(label, PaddingKt.padding-VpY3zN4(ClickableKt.clickable-XHw0xAI$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(99))), on ? colors.m317getAccent0d7_KjU() : colors.m323getPanel0d7_KjU(), (Shape) null, 2, (Object) null), false, (String) null, (Role) null, function0, 7, (Object) null), Dp.constructor-impl(12), Dp.constructor-impl(8)), jM322getOnAccent0d7_KjU, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) objConsume, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, (($dirty >> 3) & 14) | 3072, 0, 130992);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.dino.prueba.NotifyScreensKt.Chip.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer, int i) {
                    NotifyScreensKt.Chip(colors, label, on, function0, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1));
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Seg(final Palette colors, final String label, final boolean on, final Modifier modifier, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Function0 factory$iv$iv$iv;
        Composer $composer2 = $composer.startRestartGroup(-1290427916);
        ComposerKt.sourceInformation($composer2, "C(Seg)P(!2,3)598@24904L409:NotifyScreens.kt#c0lho");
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
                ComposerKt.traceEventStart(-1290427916, $dirty2, -1, "com.dino.prueba.Seg (NotifyScreens.kt:597)");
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
            ComposerKt.sourceInformationMarkerStart($composer2, 233489809, "C606@25265L7,606@25179L128:NotifyScreens.kt#c0lho");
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.dino.prueba.NotifyScreensKt.Seg.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer, int i3) {
                    NotifyScreensKt.Seg(colors, label, on, modifier, function0, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1));
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Pill(final Palette colors, final String label, final boolean primary, boolean enabled, boolean danger, final Function0<Unit> function0, Composer $composer, final int $changed, final int i) {
        boolean z;
        boolean z2;
        long bg;
        Function0 factory$iv$iv$iv;
        boolean enabled2;
        boolean danger2;
        Composer $composer2 = $composer.startRestartGroup(1798750689);
        ComposerKt.sourceInformation($composer2, "C(Pill)P(!1,3,5,2)618@25660L398:NotifyScreens.kt#c0lho");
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
        int i2 = i & 8;
        if (i2 != 0) {
            $dirty |= 3072;
            z = enabled;
        } else if (($changed & 7168) == 0) {
            z = enabled;
            $dirty |= $composer2.changed(z) ? 2048 : 1024;
        } else {
            z = enabled;
        }
        int i3 = i & 16;
        if (i3 != 0) {
            $dirty |= 24576;
            z2 = danger;
        } else if ((57344 & $changed) == 0) {
            z2 = danger;
            $dirty |= $composer2.changed(z2) ? 16384 : 8192;
        } else {
            z2 = danger;
        }
        if ((i & 32) != 0) {
            $dirty |= 196608;
        } else if ((458752 & $changed) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 131072 : 65536;
        }
        int $dirty2 = $dirty;
        if ((374491 & $dirty2) != 74898 || !$composer2.getSkipping()) {
            boolean enabled3 = i2 != 0 ? true : z;
            boolean danger3 = i3 != 0 ? false : z2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1798750689, $dirty2, -1, "com.dino.prueba.Pill (NotifyScreens.kt:611)");
            }
            if (danger3) {
                bg = colors.m319getHot0d7_KjU();
            } else {
                bg = primary ? colors.m317getAccent0d7_KjU() : colors.m323getPanel0d7_KjU();
            }
            long fg = (primary || danger3) ? colors.m322getOnAccent0d7_KjU() : colors.m318getCream0d7_KjU();
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4$default(ClickableKt.clickable-XHw0xAI$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16))), bg, (Shape) null, 2, (Object) null), enabled3, (String) null, (Role) null, function0, 6, (Object) null), 0.0f, Dp.constructor-impl(14), 1, (Object) null);
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (48 << 3) & 112;
            boolean enabled4 = enabled3;
            boolean danger4 = danger3;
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
            int i4 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            int i5 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1349553890, "C627@25992L7,627@25945L107:NotifyScreens.kt#c0lho");
            CompositionLocal this_$iv = DinoAppKt.getLocalBody();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            TextKt.Text--4IGK_g(label, (Modifier) null, fg, TextUnitKt.getSp(15), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, (($dirty2 >> 3) & 14) | 199680, 0, 130962);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            boolean propagateMinConstraints$iv = ComposerKt.isTraceInProgress();
            if (propagateMinConstraints$iv) {
                ComposerKt.traceEventEnd();
            }
            enabled2 = enabled4;
            danger2 = danger4;
        } else {
            $composer2.skipToGroupEnd();
            enabled2 = z;
            danger2 = z2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final boolean z3 = enabled2;
            final boolean z4 = danger2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.dino.prueba.NotifyScreensKt.Pill.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer, int i6) {
                    NotifyScreensKt.Pill(colors, label, primary, z3, z4, function0, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1), i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:146:0x033c  */
    /* JADX WARN: Code duplicated, block: B:147:0x037a  */
    /* JADX WARN: Code duplicated, block: B:150:0x03fa  */
    public static final void GhostBtn(final Palette colors, final String label, Modifier modifier, ImageVector icon, boolean enabled, boolean danger, boolean filled, final Function0<Unit> function0, Composer $composer, final int $changed, final int i) {
        ImageVector icon2;
        boolean enabled2;
        boolean z;
        Modifier modifier2;
        Function0 factory$iv$iv$iv;
        boolean enabled3;
        boolean danger2;
        boolean filled2;
        ImageVector icon3;
        Composer $composer2 = $composer.startRestartGroup(194118142);
        ComposerKt.sourceInformation($composer2, "C(GhostBtn)P(!1,5,6,4,2)648@26569L768:NotifyScreens.kt#c0lho");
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
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
        } else if (($changed & 896) == 0) {
            $dirty |= $composer2.changed(modifier) ? 256 : 128;
        }
        int i3 = i & 8;
        if (i3 != 0) {
            $dirty |= 3072;
            icon2 = icon;
        } else if (($changed & 7168) == 0) {
            icon2 = icon;
            $dirty |= $composer2.changed(icon2) ? 2048 : 1024;
        } else {
            icon2 = icon;
        }
        int i4 = i & 16;
        if (i4 != 0) {
            $dirty |= 24576;
            enabled2 = enabled;
        } else if ((57344 & $changed) == 0) {
            enabled2 = enabled;
            $dirty |= $composer2.changed(enabled2) ? 16384 : 8192;
        } else {
            enabled2 = enabled;
        }
        int i5 = i & 32;
        if (i5 != 0) {
            $dirty |= 196608;
            z = danger;
        } else if ((458752 & $changed) == 0) {
            z = danger;
            $dirty |= $composer2.changed(z) ? 131072 : 65536;
        } else {
            z = danger;
        }
        int i6 = i & 64;
        if (i6 != 0) {
            $dirty |= 1572864;
        } else if (($changed & 3670016) == 0) {
            $dirty |= $composer2.changed(filled) ? 1048576 : 524288;
        }
        if ((i & 128) != 0) {
            $dirty |= 12582912;
        } else if ((29360128 & $changed) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 8388608 : 4194304;
        }
        if (($dirty & 23967451) == 4793490 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier2 = modifier;
            filled2 = filled;
            enabled3 = enabled2;
            danger2 = z;
            icon3 = icon2;
        } else {
            Modifier modifier3 = i2 != 0 ? (Modifier) Modifier.Companion : modifier;
            if (i3 != 0) {
                icon2 = null;
            }
            if (i4 != 0) {
                enabled2 = true;
            }
            boolean danger3 = i5 != 0 ? false : z;
            boolean filled3 = i6 != 0 ? false : filled;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(194118142, $dirty, -1, "com.dino.prueba.GhostBtn (NotifyScreens.kt:641)");
            }
            long tone = danger3 ? colors.m319getHot0d7_KjU() : colors.m318getCream0d7_KjU();
            long bg = (filled3 && danger3) ? colors.m319getHot0d7_KjU() : colors.m323getPanel0d7_KjU();
            long fg = (filled3 && danger3) ? colors.m322getOnAccent0d7_KjU() : tone;
            modifier2 = modifier3;
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-XHw0xAI$default(BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16))), bg, (Shape) null, 2, (Object) null), Dp.constructor-impl(1), danger3 ? Color.copy-wmQWz5c$default(colors.m319getHot0d7_KjU(), 0.55f, 0.0f, 0.0f, 0.0f, 14, (Object) null) : Color.copy-wmQWz5c$default(colors.m321getMuted0d7_KjU(), 0.28f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16))), enabled2, (String) null, (Role) null, function0, 6, (Object) null), Dp.constructor-impl(14), Dp.constructor-impl(13));
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getCenter();
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            int $changed$iv$iv = (432 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            boolean danger4 = danger3;
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            boolean filled4 = filled3;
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
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                enabled3 = enabled2;
            } else {
                enabled3 = enabled2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i7 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScope rowScope = RowScopeInstance.INSTANCE;
                int i8 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 821787922, "C663@27271L7,663@27224L107:NotifyScreens.kt#c0lho");
                $composer2.startReplaceGroup(1411982493);
                ComposerKt.sourceInformation($composer2, "660@27104L60,661@27177L28");
                if (icon2 != null) {
                    IconKt.Icon-ww6aTOc(icon2, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), fg, $composer2, (($dirty >> 9) & 14) | 432, 0);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer2, 6);
                }
                $composer2.endReplaceGroup();
                CompositionLocal this_$iv = DinoAppKt.getLocalBody();
                ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume = $composer2.consume(this_$iv);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                TextKt.Text--4IGK_g(label, (Modifier) null, fg, TextUnitKt.getSp(15), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, (($dirty >> 3) & 14) | 199680, 0, 130962);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                danger2 = danger4;
                filled2 = filled4;
                icon3 = icon2;
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i9 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            int i10 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 821787922, "C663@27271L7,663@27224L107:NotifyScreens.kt#c0lho");
            $composer2.startReplaceGroup(1411982493);
            ComposerKt.sourceInformation($composer2, "660@27104L60,661@27177L28");
            if (icon2 != null) {
                IconKt.Icon-ww6aTOc(icon2, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), fg, $composer2, (($dirty >> 9) & 14) | 432, 0);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer2, 6);
            }
            $composer2.endReplaceGroup();
            CompositionLocal this_$iv2 = DinoAppKt.getLocalBody();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer2.consume(this_$iv2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            TextKt.Text--4IGK_g(label, (Modifier) null, fg, TextUnitKt.getSp(15), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) objConsume2, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, (($dirty >> 3) & 14) | 199680, 0, 130962);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            danger2 = danger4;
            filled2 = filled4;
            icon3 = icon2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier4 = modifier2;
            final ImageVector imageVector = icon3;
            final boolean z2 = enabled3;
            final boolean z3 = danger2;
            final boolean z4 = filled2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.dino.prueba.NotifyScreensKt.GhostBtn.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer, int i11) {
                    NotifyScreensKt.GhostBtn(colors, label, modifier4, imageVector, z2, z3, z4, function0, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1), i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final JSONObject emptyDraft() throws JSONException {
        LocalDateTime soon = LocalDateTime.now().plusHours(1L).withMinute(0);
        JSONObject jSONObjectPut = new JSONObject().put("titulo", "").put("nota", "").put("fecha", LocalDate.now().toString()).put("hora", soon.toLocalTime().format(DateTimeFormatter.ofPattern("HH:mm"))).put("repetir", "una").put("dias", new JSONArray()).put("diasMes", new JSONArray()).put("cron", "").put("accion", new JSONObject().put("tipo", "ninguna").put("valor", "")).put("activa", true).put("avisarTelegram", false).put("hecha", false);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String actionKind(JSONObject task) {
        String strOptString;
        JSONObject jSONObjectOptJSONObject = task.optJSONObject("accion");
        String str = "ninguna";
        if (jSONObjectOptJSONObject == null || (strOptString = jSONObjectOptJSONObject.optString("tipo")) == null) {
            return "ninguna";
        }
        String str2 = strOptString;
        if (!kotlin.text.StringsKt.isBlank(str2)) {
            str = str2;
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String actionValue(JSONObject task) {
        JSONObject jSONObjectOptJSONObject = task.optJSONObject("accion");
        String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("valor") : null;
        return strOptString == null ? "" : strOptString;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static final String actionLabel(String kind, TaskTexts t) {
        switch (kind.hashCode()) {
            case -1001082275:
                if (kind.equals("programa")) {
                    return t.getActProgram();
                }
                break;
            case 3352:
                if (kind.equals("ia")) {
                    return t.getActAi();
                }
                break;
            case 98618:
                if (kind.equals("cmd")) {
                    return t.getActCmd();
                }
                break;
        }
        return t.getActNone();
    }

    private static final Set<Integer> ints(JSONArray array) {
        if (array == null) {
            return SetsKt.emptySet();
        }
        Iterable $this$map$iv = RangesKt.until(0, array.length());
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        IntIterator it = $this$map$iv.iterator();
        while (it.hasNext()) {
            int item$iv$iv = it.nextInt();
            int it2 = array.optInt(item$iv$iv);
            destination$iv$iv.add(Integer.valueOf(it2));
        }
        return CollectionsKt.toSet((List) destination$iv$iv);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static final String describeUi(JSONObject task, TaskTexts t, String lang) {
        String strOptString = task.optString("hora");
        if (kotlin.text.StringsKt.isBlank(strOptString)) {
            strOptString = "09:00";
        }
        String time = strOptString;
        String strOptString2 = task.optString("repetir");
        if (strOptString2 != null) {
            switch (strOptString2.hashCode()) {
                case -1332079844:
                    if (strOptString2.equals("diario")) {
                        return t.fill(t.getWhenDaily(), TuplesKt.to("time", time));
                    }
                    break;
                case -905995367:
                    if (strOptString2.equals("semana")) {
                        List names = kotlin.text.StringsKt.split$default(t.getWeekNames(), new String[]{","}, false, 0, 6, (Object) null);
                        Iterable $this$mapNotNull$iv = CollectionsKt.sorted(ints(task.optJSONArray("dias")));
                        Collection destination$iv$iv = new ArrayList();
                        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                            int it = ((Number) element$iv$iv$iv).intValue();
                            String str = (String) CollectionsKt.getOrNull(names, it - 1);
                            if (str != null) {
                                destination$iv$iv.add(str);
                            }
                        }
                        String days = CollectionsKt.joinToString$default((List) destination$iv$iv, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
                        return t.fill(t.getWhenWeek(), TuplesKt.to("days", days), TuplesKt.to("time", time));
                    }
                    break;
                case 107995:
                    if (strOptString2.equals("mes")) {
                        return t.fill(t.getWhenMonth(), TuplesKt.to("days", CollectionsKt.joinToString$default(CollectionsKt.sorted(ints(task.optJSONArray("diasMes"))), ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)), TuplesKt.to("time", time));
                    }
                    break;
                case 3062414:
                    if (strOptString2.equals("cron")) {
                        return t.fill(t.getWhenCron(), TuplesKt.to("expr", task.optString("cron")));
                    }
                    break;
            }
        }
        String whenOnce = t.getWhenOnce();
        String strOptString3 = task.optString("fecha");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
        return t.fill(whenOnce, TuplesKt.to("date", formatDate(strOptString3, lang)), TuplesKt.to("time", time));
    }

    private static final String formatDate(String iso, String lang) {
        Locale locale;
        try {
            LocalDate date = LocalDate.parse(iso);
            if (Intrinsics.areEqual(lang, "en")) {
                locale = Locale.US;
            } else if (Intrinsics.areEqual(lang, "hi")) {
                locale = new Locale("hi", "IN");
            } else {
                locale = new Locale("es", "CO");
            }
            String str = date.format(DateTimeFormatter.ofPattern("EEE d MMM", locale));
            Intrinsics.checkNotNull(str);
            return str;
        } catch (Exception e) {
            return iso;
        }
    }

    private static final String formatNext(String iso, TaskTexts t, String lang) {
        String strFill;
        try {
            LocalDateTime moment = LocalDateTime.parse(kotlin.text.StringsKt.take(iso, 16), DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm"));
            String time = moment.toLocalTime().format(DateTimeFormatter.ofPattern("HH:mm"));
            LocalDate today = LocalDate.now();
            LocalDate localDate = moment.toLocalDate();
            if (Intrinsics.areEqual(localDate, today)) {
                strFill = t.fill(t.getToday(), TuplesKt.to("time", time));
            } else if (Intrinsics.areEqual(localDate, today.plusDays(1L))) {
                strFill = t.fill(t.getTomorrow(), TuplesKt.to("time", time));
            } else {
                String string = moment.toLocalDate().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                strFill = formatDate(string, lang) + " · " + time;
            }
            return strFill;
        } catch (Exception e) {
            return iso;
        }
    }
}
