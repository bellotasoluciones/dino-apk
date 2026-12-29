package com.dino.prueba;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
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
import androidx.compose.material.icons.rounded.LockKt;
import androidx.compose.material.icons.rounded.RefreshKt;
import androidx.compose.material.icons.rounded.WifiKt;
import androidx.compose.material.icons.rounded.WifiOffKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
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
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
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
import androidx.compose.ui.text.input.PasswordVisualTransformation;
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
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: DeskWifiScreen.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a\u001d\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006¨\u0006\u0007²\u0006\u0010\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u008a\u008e\u0002²\u0006\n\u0010\u000b\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010\r\u001a\u00020\fX\u008a\u008e\u0002²\u0006\f\u0010\u000e\u001a\u0004\u0018\u00010\nX\u008a\u008e\u0002²\u0006\n\u0010\u000f\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010\u0010\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010\u0011\u001a\u00020\u0005X\u008a\u008e\u0002"}, d2 = {"DeskWifiScreen", "", "colors", "Lcom/dino/prueba/Palette;", "lang", "", "(Lcom/dino/prueba/Palette;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "app_debug", "spots", "", "Lcom/dino/prueba/WifiSpot;", "wifiOn", "", "canScan", "picked", "password", "joining", "note"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class DeskWifiScreenKt {
    public static final void DeskWifiScreen(final Palette colors, final String lang, Composer $composer, final int $changed) {
        Object value$iv;
        Object value$iv2;
        Object value$iv3;
        Object value$iv4;
        Object value$iv5;
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Function0 factory$iv$iv$iv3;
        Function0 factory$iv$iv$iv4;
        Function0 factory$iv$iv$iv5;
        Function0 factory$iv$iv$iv6;
        MutableState wifiOn$delegate;
        Function0 factory$iv$iv$iv7;
        Function0 factory$iv$iv$iv8;
        Composer $composer2;
        final MutableState picked$delegate;
        Object value$iv6;
        Intrinsics.checkNotNullParameter(colors, "colors");
        Intrinsics.checkNotNullParameter(lang, "lang");
        Composer $composer3 = $composer.startRestartGroup(978756692);
        ComposerKt.sourceInformation($composer3, "C(DeskWifiScreen)58@2578L7,61@2726L50,62@2795L52,63@2867L53,64@2939L44,65@3004L31,66@3055L31,67@3103L31,68@3152L129,71@3286L160,76@3451L262,84@3718L74,87@3797L6461,219@10343L17,219@10362L3075,219@10317L3120:DeskWifiScreen.kt#c0lho");
        int $dirty = $changed;
        if (($changed & 14) == 0) {
            $dirty |= $composer3.changed(colors) ? 4 : 2;
        }
        if (($changed & 112) == 0) {
            $dirty |= $composer3.changed(lang) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 91) == 18 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(978756692, $dirty2, -1, "com.dino.prueba.DeskWifiScreen (DeskWifiScreen.kt:56)");
            }
            final DskTexts copy = DskTexts.INSTANCE.of(lang);
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Context context = (Context) objConsume;
            final FontFamily display = Intrinsics.areEqual(lang, "hi") ? LookKt.getHindiDisplay() : LookKt.getDisplayFont();
            final FontFamily body = Intrinsics.areEqual(lang, "hi") ? LookKt.getHindiBody() : LookKt.getBodyFont();
            $composer3.startReplaceGroup(-427135282);
            ComposerKt.sourceInformation($composer3, "CC(remember):DeskWifiScreen.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                value$iv = SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            final MutableState spots$delegate = (MutableState) value$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-427133072);
            ComposerKt.sourceInformation($composer3, "CC(remember):DeskWifiScreen.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                value$iv2 = SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(DeskNet.INSTANCE.wifiOn(context)), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv2;
            }
            final MutableState wifiOn$delegate2 = (MutableState) value$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-427130767);
            ComposerKt.sourceInformation($composer3, "CC(remember):DeskWifiScreen.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                value$iv3 = SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(DeskNet.INSTANCE.canScan(context)), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv3);
            } else {
                value$iv3 = it$iv3;
            }
            final MutableState canScan$delegate = (MutableState) value$iv3;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-427128472);
            ComposerKt.sourceInformation($composer3, "CC(remember):DeskWifiScreen.kt#9igjgp");
            Object it$iv4 = $composer3.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                value$iv4 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv4);
            } else {
                value$iv4 = it$iv4;
            }
            final MutableState picked$delegate2 = (MutableState) value$iv4;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-427126405);
            ComposerKt.sourceInformation($composer3, "CC(remember):DeskWifiScreen.kt#9igjgp");
            Object it$iv5 = $composer3.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                value$iv5 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv5);
            } else {
                value$iv5 = it$iv5;
            }
            final MutableState password$delegate = (MutableState) value$iv5;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-427124773);
            ComposerKt.sourceInformation($composer3, "CC(remember):DeskWifiScreen.kt#9igjgp");
            Object value$iv7 = $composer3.rememberedValue();
            if (value$iv7 == Composer.Companion.getEmpty()) {
                value$iv7 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv7);
            }
            final MutableState joining$delegate = (MutableState) value$iv7;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-427123237);
            ComposerKt.sourceInformation($composer3, "CC(remember):DeskWifiScreen.kt#9igjgp");
            Object value$iv8 = $composer3.rememberedValue();
            if (value$iv8 == Composer.Companion.getEmpty()) {
                value$iv8 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv8);
            }
            final MutableState note$delegate = (MutableState) value$iv8;
            $composer3.endReplaceGroup();
            ManagedActivityResultLauncher nearby = ActivityResultRegistryKt.rememberLauncherForActivityResult(new ActivityResultContracts.RequestPermission(), new Function1<Boolean, Unit>() { // from class: com.dino.prueba.DeskWifiScreenKt$DeskWifiScreen$nearby$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    invoke(((Boolean) p1).booleanValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(boolean it) {
                    DeskWifiScreenKt.DeskWifiScreen$lambda$8(canScan$delegate, DeskNet.INSTANCE.canScan(context));
                }
            }, $composer3, 8);
            EffectsKt.LaunchedEffect(Unit.INSTANCE, new AnonymousClass1(nearby, canScan$delegate, null), $composer3, 70);
            EffectsKt.LaunchedEffect(Boolean.valueOf(DeskWifiScreen$lambda$7(canScan$delegate)), new AnonymousClass2(context, wifiOn$delegate2, canScan$delegate, spots$delegate, null), $composer3, 64);
            EffectsKt.DisposableEffect(Unit.INSTANCE, new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: com.dino.prueba.DeskWifiScreenKt.DeskWifiScreen.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public final DisposableEffectResult invoke(DisposableEffectScope $this$DisposableEffect) {
                    Intrinsics.checkNotNullParameter($this$DisposableEffect, "$this$DisposableEffect");
                    final Context context2 = context;
                    return new DisposableEffectResult() { // from class: com.dino.prueba.DeskWifiScreenKt$DeskWifiScreen$3$invoke$$inlined$onDispose$1
                        public void dispose() {
                            DeskNet.INSTANCE.stop(context2);
                        }
                    };
                }
            }, $composer3, 6);
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(WindowInsetsPadding_androidKt.navigationBarsPadding(WindowInsetsPadding_androidKt.statusBarsPadding(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), colors.m320getInk0d7_KjU(), (Shape) null, 2, (Object) null))), Dp.constructor-impl(22), Dp.constructor-impl(18));
            ComposerKt.sourceInformationMarkerStart($composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (0 << 3) & 112;
            String str = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0 factory$iv$iv$iv9 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            String str2 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
            ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv9;
                $composer3.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv9;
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
            ComposerKt.sourceInformationMarkerStart($composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            int i2 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -622873672, "C95@4028L6224:DeskWifiScreen.kt#c0lho");
            Modifier modifier$iv2 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
            String str3 = "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart($composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            int $changed$iv$iv2 = (6 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
            CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
            Function0 factory$iv$iv$iv10 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv2 = factory$iv$iv$iv10;
                $composer3.createNode(factory$iv$iv$iv2);
            } else {
                factory$iv$iv$iv2 = factory$iv$iv$iv10;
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
            ComposerKt.sourceInformationMarkerStart($composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            int i4 = ((6 >> 6) & 112) | 6;
            ColumnScope $this$DeskWifiScreen_u24lambda_u2429_u24lambda_u2428 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 97270224, "C96@4073L388,105@4474L269,113@4756L266,121@5035L1206,143@6254L30,147@6398L21,144@6297L3945:DeskWifiScreen.kt#c0lho");
            Modifier modifier$iv3 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(56)), RoundedCornerShapeKt.getCircleShape()), Color.copy-wmQWz5c$default(colors.m317getAccent0d7_KjU(), 0.16f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
            Alignment contentAlignment$iv2 = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
            int $changed$iv$iv3 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
            CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
            Function0 factory$iv$iv$iv11 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv3 = factory$iv$iv$iv11;
                $composer3.createNode(factory$iv$iv$iv3);
            } else {
                factory$iv$iv$iv3 = factory$iv$iv$iv11;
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
            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
            int i6 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 662801971, "C103@4328L119:DeskWifiScreen.kt#c0lho");
            IconKt.Icon-ww6aTOc(WifiOffKt.getWifiOff(Icons.Rounded.INSTANCE), copy.getWifiTitle(), SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(28)), colors.m317getAccent0d7_KjU(), $composer3, 384, 0);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            TextKt.Text--4IGK_g(copy.getWifiTitle(), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(16), 0.0f, 0.0f, 13, (Object) null), colors.m318getCream0d7_KjU(), TextUnitKt.getSp(26), (FontStyle) null, FontWeight.Companion.getSemiBold(), display, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 199728, 0, 130960);
            TextKt.Text--4IGK_g(copy.getWifiLead(), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(8), 0.0f, Dp.constructor-impl(16), 5, (Object) null), colors.m321getMuted0d7_KjU(), TextUnitKt.getSp(15), (FontStyle) null, (FontWeight) null, body, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(22), 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 3120, 6, 129968);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            ComposerKt.sourceInformationMarkerStart($composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, $composer3, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            int $changed$iv$iv4 = (438 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
            CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer3, modifierFillMaxWidth$default);
            Function0 factory$iv$iv$iv12 = ComposeUiNode.Companion.getConstructor();
            int $i$f$Row = $changed$iv$iv4 << 6;
            int $changed$iv$iv$iv4 = ($i$f$Row & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv4 = factory$iv$iv$iv12;
                $composer3.createNode(factory$iv$iv$iv4);
            } else {
                factory$iv$iv$iv4 = factory$iv$iv$iv12;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv4);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
            int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScope rowScope = RowScopeInstance.INSTANCE;
            int i8 = ((438 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 663736466, "C126@5243L112,127@5372L855:DeskWifiScreen.kt#c0lho");
            TextKt.Text--4IGK_g(copy.getWifiList(), (Modifier) null, colors.m318getCream0d7_KjU(), TextUnitKt.getSp(16), (FontStyle) null, FontWeight.Companion.getSemiBold(), body, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 199680, 0, 130962);
            Modifier modifier = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-XHw0xAI$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(99))), colors.m323getPanel0d7_KjU(), (Shape) null, 2, (Object) null), false, (String) null, (Role) null, new Function0<Unit>() { // from class: com.dino.prueba.DeskWifiScreenKt$DeskWifiScreen$4$1$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m9invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m9invoke() {
                    DeskWifiScreenKt.DeskWifiScreen$lambda$5(wifiOn$delegate2, DeskNet.INSTANCE.wifiOn(context));
                    DeskWifiScreenKt.DeskWifiScreen$lambda$2(spots$delegate, (DeskWifiScreenKt.DeskWifiScreen$lambda$4(wifiOn$delegate2) && DeskWifiScreenKt.DeskWifiScreen$lambda$7(canScan$delegate)) ? DeskNet.INSTANCE.scan(context) : CollectionsKt.emptyList());
                }
            }, 7, (Object) null), Dp.constructor-impl(12), Dp.constructor-impl(8));
            Alignment.Vertical centerVertically2 = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6));
            ComposerKt.sourceInformationMarkerStart($composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontal, centerVertically2, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            int $changed$iv$iv5 = (432 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv5 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
            CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer3, modifier);
            Function0 factory$iv$iv$iv13 = ComposeUiNode.Companion.getConstructor();
            int $i$f$Layout = $changed$iv$iv5 << 6;
            int $changed$iv$iv$iv5 = ($i$f$Layout & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv5 = factory$iv$iv$iv13;
                $composer3.createNode(factory$iv$iv$iv5);
            } else {
                factory$iv$iv$iv5 = factory$iv$iv$iv13;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv5.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), block$iv$iv$iv5);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
            int i9 = ($changed$iv$iv$iv5 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            int i10 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -90587412, "C139@5986L121,140@6128L81:DeskWifiScreen.kt#c0lho");
            IconKt.Icon-ww6aTOc(RefreshKt.getRefresh(Icons.Rounded.INSTANCE), copy.getWifiRefresh(), SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), colors.m317getAccent0d7_KjU(), $composer3, 384, 0);
            TextKt.Text--4IGK_g(copy.getWifiRefresh(), (Modifier) null, colors.m318getCream0d7_KjU(), TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, body, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 3072, 0, 130994);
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
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer3, 6);
            Modifier modifier$iv4 = ScrollKt.verticalScroll$default(ColumnScope.weight$default($this$DeskWifiScreen_u24lambda_u2429_u24lambda_u2428, Modifier.Companion, 1.0f, false, 2, (Object) null), ScrollKt.rememberScrollState(0, $composer3, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null);
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
            ComposerKt.sourceInformationMarkerStart($composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv6 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv6 = (48 << 3) & 112;
            int $i$f$Layout2 = 0;
            ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv6 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
            CompositionLocalMap localMap$iv$iv6 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer3, modifier$iv4);
            Function0 factory$iv$iv$iv14 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv6 = factory$iv$iv$iv14;
                $composer3.createNode(factory$iv$iv$iv6);
            } else {
                factory$iv$iv$iv6 = factory$iv$iv$iv14;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv6 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv6.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv6.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv6))) {
                $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), block$iv$iv$iv6);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
            int i11 = ($changed$iv$iv$iv6 >> 6) & 14;
            int i12 = 0;
            ComposerKt.sourceInformationMarkerStart($composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            int i13 = ((48 >> 6) & 112) | 6;
            final ColumnScope $this$DeskWifiScreen_u24lambda_u2429_u24lambda_u2428_u24lambda_u2427 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 665088655, "C:DeskWifiScreen.kt#c0lho");
            if (!DeskWifiScreen$lambda$4(wifiOn$delegate2)) {
                $composer3.startReplaceGroup(665012301);
                ComposerKt.sourceInformation($composer3, "151@6556L77,152@6654L690");
                TextKt.Text--4IGK_g(copy.getWifiOff(), (Modifier) null, colors.m321getMuted0d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, body, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 3072, 0, 130994);
                TextKt.Text--4IGK_g(copy.getWifiOpen(), PaddingKt.padding-VpY3zN4(ClickableKt.clickable-XHw0xAI$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16))), colors.m317getAccent0d7_KjU(), (Shape) null, 2, (Object) null), false, (String) null, (Role) null, new Function0<Unit>() { // from class: com.dino.prueba.DeskWifiScreenKt$DeskWifiScreen$4$1$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m10invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m10invoke() {
                        DskGuard.INSTANCE.allowUserLeave();
                        ColumnScope columnScope = $this$DeskWifiScreen_u24lambda_u2429_u24lambda_u2428_u24lambda_u2427;
                        Context context2 = context;
                        try {
                            Result.Companion companion = Result.Companion;
                            context2.startActivity(new Intent("android.settings.WIFI_SETTINGS"));
                            Result.constructor-impl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.Companion;
                            Result.constructor-impl(ResultKt.createFailure(th));
                        }
                    }
                }, 7, (Object) null), Dp.constructor-impl(16), Dp.constructor-impl(10)), colors.m322getOnAccent0d7_KjU(), 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), body, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 196608, 0, 130968);
                $composer3.endReplaceGroup();
                wifiOn$delegate = wifiOn$delegate2;
            } else if (!DeskWifiScreen$lambda$7(canScan$delegate)) {
                $composer3.startReplaceGroup(665831631);
                ComposerKt.sourceInformation($composer3, "167@7404L82");
                TextKt.Text--4IGK_g(copy.getWifiNeedScan(), (Modifier) null, colors.m321getMuted0d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, body, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 3072, 0, 130994);
                $composer3.endReplaceGroup();
                wifiOn$delegate = wifiOn$delegate2;
            } else if (DeskWifiScreen$lambda$1(spots$delegate).isEmpty()) {
                $composer3.startReplaceGroup(665979346);
                ComposerKt.sourceInformation($composer3, "169@7553L79");
                TextKt.Text--4IGK_g(copy.getWifiEmpty(), (Modifier) null, colors.m321getMuted0d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, body, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 3072, 0, 130994);
                $composer3.endReplaceGroup();
                wifiOn$delegate = wifiOn$delegate2;
            } else {
                $composer3.startReplaceGroup(666173561);
                ComposerKt.sourceInformation($composer3, "*172@7726L2274");
                Iterable $this$forEach$iv = DeskWifiScreen$lambda$1(spots$delegate);
                int $i$f$forEach = 0;
                for (Object element$iv : $this$forEach$iv) {
                    final WifiSpot spot = (WifiSpot) element$iv;
                    ColumnScope $this$DeskWifiScreen_u24lambda_u2429_u24lambda_u2428_u24lambda_u2428 = $this$DeskWifiScreen_u24lambda_u2429_u24lambda_u2428_u24lambda_u2427;
                    Iterable $this$forEach$iv2 = $this$forEach$iv;
                    int $i$f$forEach2 = $i$f$forEach;
                    MutableState wifiOn$delegate3 = wifiOn$delegate2;
                    int $i$f$Layout3 = $i$f$Layout2;
                    CompositionLocalMap localMap$iv$iv7 = localMap$iv$iv6;
                    Modifier modifier2 = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-XHw0xAI$default(BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(18))), colors.m323getPanel0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(1), Color.copy-wmQWz5c$default(colors.m317getAccent0d7_KjU(), 0.16f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(18))), kotlin.text.StringsKt.isBlank(DeskWifiScreen$lambda$16(joining$delegate)), (String) null, (Role) null, new Function0<Unit>() { // from class: com.dino.prueba.DeskWifiScreenKt$DeskWifiScreen$4$1$3$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m11invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m11invoke() {
                            note$delegate.setValue("");
                            if (spot.getLocked()) {
                                picked$delegate2.setValue(spot);
                                password$delegate.setValue("");
                                return;
                            }
                            joining$delegate.setValue(spot.getSsid());
                            DeskNet deskNet = DeskNet.INSTANCE;
                            Context context2 = context;
                            WifiSpot wifiSpot = spot;
                            final DskTexts dskTexts = copy;
                            final MutableState<String> mutableState = joining$delegate;
                            final MutableState<String> mutableState2 = note$delegate;
                            deskNet.connect(context2, wifiSpot, "", new Function1<Boolean, Unit>() { // from class: com.dino.prueba.DeskWifiScreenKt$DeskWifiScreen$4$1$3$2$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                    invoke(((Boolean) p1).booleanValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(boolean ok) {
                                    mutableState.setValue("");
                                    if (ok) {
                                        return;
                                    }
                                    mutableState2.setValue(dskTexts.getWifiFail());
                                }
                            });
                        }
                    }, 6, (Object) null), Dp.constructor-impl(14), Dp.constructor-impl(14));
                    Alignment.Vertical centerVertically3 = Alignment.Companion.getCenterVertically();
                    Arrangement.Horizontal horizontal2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12));
                    int i14 = i12;
                    ComposerKt.sourceInformationMarkerStart($composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv7 = RowKt.rowMeasurePolicy(horizontal2, centerVertically3, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    int $changed$iv$iv7 = (432 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, str);
                    int compositeKeyHash$iv$iv7 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                    CompositionLocalMap localMap$iv$iv8 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer3, modifier2);
                    Function0 factory$iv$iv$iv15 = ComposeUiNode.Companion.getConstructor();
                    int $i$f$Row2 = $changed$iv$iv7 << 6;
                    int $changed$iv$iv$iv7 = ($i$f$Row2 & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -692256719, str2);
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        factory$iv$iv$iv7 = factory$iv$iv$iv15;
                        $composer3.createNode(factory$iv$iv$iv7);
                    } else {
                        factory$iv$iv$iv7 = factory$iv$iv$iv15;
                        $composer3.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv7 = Updater.constructor-impl($composer3);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv7 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv7.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv7.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv7))) {
                        $this$Layout_u24lambda_u240$iv$iv7.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv7));
                        $this$Layout_u24lambda_u240$iv$iv7.apply(Integer.valueOf(compositeKeyHash$iv$iv7), block$iv$iv$iv7);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
                    int i15 = ($changed$iv$iv$iv7 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    int i16 = ((432 >> 6) & 112) | 6;
                    RowScope $this$DeskWifiScreen_u24lambda_u2429_u24lambda_u2428_u24lambda_u2427_u24lambda_u2426_u24lambda_u2425 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1211403574, "C195@9056L111,196@9196L552:DeskWifiScreen.kt#c0lho");
                    IconKt.Icon-ww6aTOc(WifiKt.getWifi(Icons.Rounded.INSTANCE), spot.getSsid(), SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(22)), colors.m317getAccent0d7_KjU(), $composer3, 384, 0);
                    Modifier modifier$iv5 = RowScope.weight$default($this$DeskWifiScreen_u24lambda_u2429_u24lambda_u2428_u24lambda_u2427_u24lambda_u2426_u24lambda_u2425, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    ComposerKt.sourceInformationMarkerStart($composer3, -483455358, str3);
                    Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                    String str4 = str3;
                    Alignment.Horizontal horizontalAlignment$iv3 = Alignment.Companion.getStart();
                    int $changed$iv$iv$iv8 = ((0 >> 3) & 14) | ((0 >> 3) & 112);
                    MeasurePolicy measurePolicy$iv8 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer3, $changed$iv$iv$iv8);
                    int $changed$iv$iv8 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, str);
                    int compositeKeyHash$iv$iv8 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                    CompositionLocalMap localMap$iv$iv9 = $composer3.getCurrentCompositionLocalMap();
                    String str5 = str;
                    Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer3, modifier$iv5);
                    Function0 factory$iv$iv$iv16 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv9 = (($changed$iv$iv8 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -692256719, str2);
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        factory$iv$iv$iv8 = factory$iv$iv$iv16;
                        $composer3.createNode(factory$iv$iv$iv8);
                    } else {
                        factory$iv$iv$iv8 = factory$iv$iv$iv16;
                        $composer3.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv8 = Updater.constructor-impl($composer3);
                    String str6 = str2;
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv8, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv9, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv8 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv8.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv8.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv8))) {
                        $this$Layout_u24lambda_u240$iv$iv8.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv8));
                        $this$Layout_u24lambda_u240$iv$iv8.apply(Integer.valueOf(compositeKeyHash$iv$iv8), block$iv$iv$iv8);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv8, ComposeUiNode.Companion.getSetModifier());
                    int i17 = ($changed$iv$iv$iv9 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                    int i18 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -137192223, "C197@9258L108,198@9399L319:DeskWifiScreen.kt#c0lho");
                    TextKt.Text--4IGK_g(spot.getSsid(), (Modifier) null, colors.m318getCream0d7_KjU(), TextUnitKt.getSp(16), (FontStyle) null, FontWeight.Companion.getSemiBold(), body, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 199680, 0, 130962);
                    TextKt.Text--4IGK_g(Intrinsics.areEqual(DeskWifiScreen$lambda$16(joining$delegate), spot.getSsid()) ? copy.getWifiJoining() : copy.wifiSignal(spot.getLevel()), (Modifier) null, colors.m321getMuted0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, body, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 3072, 0, 130994);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.startReplaceGroup(-1623468100);
                    ComposerKt.sourceInformation($composer3, "206@9828L116");
                    if (spot.getLocked()) {
                        IconKt.Icon-ww6aTOc(LockKt.getLock(Icons.Rounded.INSTANCE), copy.getWifiLocked(), SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), colors.m321getMuted0d7_KjU(), $composer3, 384, 0);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    i12 = i14;
                    $this$DeskWifiScreen_u24lambda_u2429_u24lambda_u2428_u24lambda_u2427 = $this$DeskWifiScreen_u24lambda_u2429_u24lambda_u2428_u24lambda_u2428;
                    $this$forEach$iv = $this$forEach$iv2;
                    $i$f$forEach = $i$f$forEach2;
                    wifiOn$delegate2 = wifiOn$delegate3;
                    $i$f$Layout2 = $i$f$Layout3;
                    localMap$iv$iv6 = localMap$iv$iv7;
                    str3 = str4;
                    str = str5;
                    str2 = str6;
                }
                wifiOn$delegate = wifiOn$delegate2;
                $composer3.endReplaceGroup();
            }
            $composer3.startReplaceGroup(-671172572);
            ComposerKt.sourceInformation($composer3, "212@10102L108");
            if (!kotlin.text.StringsKt.isBlank(DeskWifiScreen$lambda$19(note$delegate))) {
                TextKt.Text--4IGK_g(DeskWifiScreen$lambda$19(note$delegate), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(6), 0.0f, 0.0f, 13, (Object) null), colors.m319getHot0d7_KjU(), TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, body, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 3120, 0, 130992);
            }
            $composer3.endReplaceGroup();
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
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final WifiSpot chosen = DeskWifiScreen$lambda$10(picked$delegate2);
            if (chosen != null) {
                $composer2 = $composer3;
                $composer2.startReplaceGroup(-426891571);
                ComposerKt.sourceInformation($composer2, "CC(remember):DeskWifiScreen.kt#9igjgp");
                Object it$iv6 = $composer2.rememberedValue();
                if (it$iv6 == Composer.Companion.getEmpty()) {
                    picked$delegate = picked$delegate2;
                    value$iv6 = new Function0<Unit>() { // from class: com.dino.prueba.DeskWifiScreenKt$DeskWifiScreen$5$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m12invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m12invoke() {
                            picked$delegate.setValue(null);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv6);
                } else {
                    picked$delegate = picked$delegate2;
                    value$iv6 = it$iv6;
                }
                $composer2.endReplaceGroup();
                final MutableState picked$delegate3 = picked$delegate;
                AndroidDialog_androidKt.Dialog((Function0) value$iv6, (DialogProperties) null, ComposableLambdaKt.rememberComposableLambda(-1494531450, true, new Function2<Composer, Integer, Unit>() { // from class: com.dino.prueba.DeskWifiScreenKt.DeskWifiScreen.6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Code duplicated, block: B:47:0x04c2  */
                    /* JADX WARN: Code duplicated, block: B:48:0x04d2  */
                    /* JADX WARN: Code duplicated, block: B:51:0x0608  */
                    /* JADX WARN: Code duplicated, block: B:54:? A[RETURN, SYNTHETIC] */
                    public final void invoke(Composer $composer4, int $changed2) {
                        Function0 factory$iv$iv$iv17;
                        final MutableState<String> mutableState;
                        MeasurePolicy measurePolicy$iv9;
                        Object it$iv7;
                        Object value$iv9;
                        ComposerKt.sourceInformation($composer4, "C220@10376L3051:DeskWifiScreen.kt#c0lho");
                        if (($changed2 & 11) == 2 && $composer4.getSkipping()) {
                            $composer4.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1494531450, $changed2, -1, "com.dino.prueba.DeskWifiScreen.<anonymous> (DeskWifiScreen.kt:220)");
                        }
                        Modifier modifier$iv6 = PaddingKt.padding-3ABfNKs(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(24))), colors.m323getPanel0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(20));
                        final WifiSpot wifiSpot = chosen;
                        Palette palette = colors;
                        FontFamily fontFamily = display;
                        final DskTexts dskTexts = copy;
                        FontFamily fontFamily2 = body;
                        MutableState<String> mutableState2 = password$delegate;
                        final MutableState<WifiSpot> mutableState3 = picked$delegate3;
                        final Context context2 = context;
                        final MutableState<String> mutableState4 = joining$delegate;
                        final MutableState<String> mutableState5 = note$delegate;
                        ComposerKt.sourceInformationMarkerStart($composer4, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv4 = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv10 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer4, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv9 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer4, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv9 = ComposablesKt.getCurrentCompositeKeyHash($composer4, 0);
                        CompositionLocalMap localMap$iv$iv10 = $composer4.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer4, modifier$iv6);
                        Function0 factory$iv$iv$iv18 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv10 = (($changed$iv$iv9 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!($composer4.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer4.startReusableNode();
                        if ($composer4.getInserting()) {
                            factory$iv$iv$iv17 = factory$iv$iv$iv18;
                            $composer4.createNode(factory$iv$iv$iv17);
                        } else {
                            factory$iv$iv$iv17 = factory$iv$iv$iv18;
                            $composer4.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv9 = Updater.constructor-impl($composer4);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, measurePolicy$iv10, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, localMap$iv$iv10, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv9 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv9.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv9.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv9))) {
                            $this$Layout_u24lambda_u240$iv$iv9.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv9));
                            $this$Layout_u24lambda_u240$iv$iv9.apply(Integer.valueOf(compositeKeyHash$iv$iv9), block$iv$iv$iv9);
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, materialized$iv$iv9, ComposeUiNode.Companion.getSetModifier());
                        int i19 = ($changed$iv$iv$iv10 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer4, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                        int i20 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer4, 103653465, "C227@10613L113,228@10743L139,231@10989L17,229@10899L660,242@11576L1837:DeskWifiScreen.kt#c0lho");
                        TextKt.Text--4IGK_g(wifiSpot.getSsid(), (Modifier) null, palette.m318getCream0d7_KjU(), TextUnitKt.getSp(20), (FontStyle) null, FontWeight.Companion.getSemiBold(), fontFamily, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer4, 199680, 0, 130962);
                        TextKt.Text--4IGK_g(dskTexts.getWifiPassword(), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(8), 0.0f, Dp.constructor-impl(10), 5, (Object) null), palette.m321getMuted0d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, fontFamily2, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer4, 3120, 0, 130992);
                        String strDeskWifiScreen$lambda$13 = DeskWifiScreenKt.DeskWifiScreen$lambda$13(mutableState2);
                        VisualTransformation passwordVisualTransformation = new PasswordVisualTransformation((char) 0, 1, (DefaultConstructorMarker) null);
                        TextStyle textStyle = new TextStyle(palette.m318getCream0d7_KjU(), TextUnitKt.getSp(16), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, fontFamily2, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777180, (DefaultConstructorMarker) null);
                        Brush solidColor = new SolidColor(palette.m317getAccent0d7_KjU(), (DefaultConstructorMarker) null);
                        Modifier modifier3 = PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(14))), palette.m320getInk0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(12), Dp.constructor-impl(12));
                        $composer4.startReplaceGroup(2081562891);
                        ComposerKt.sourceInformation($composer4, "CC(remember):DeskWifiScreen.kt#9igjgp");
                        Object value$iv10 = $composer4.rememberedValue();
                        if (value$iv10 == Composer.Companion.getEmpty()) {
                            mutableState = mutableState2;
                            value$iv10 = (Function1) new Function1<String, Unit>() { // from class: com.dino.prueba.DeskWifiScreenKt$DeskWifiScreen$6$1$1$1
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
                                    mutableState.setValue(it);
                                }
                            };
                            $composer4.updateRememberedValue(value$iv10);
                        } else {
                            mutableState = mutableState2;
                        }
                        $composer4.endReplaceGroup();
                        BasicTextFieldKt.BasicTextField(strDeskWifiScreen$lambda$13, (Function1) value$iv10, modifier3, false, false, textStyle, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, passwordVisualTransformation, (Function1) null, (MutableInteractionSource) null, solidColor, (Function3) null, $composer4, 100663344, 0, 46808);
                        Modifier modifier$iv7 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(16), 0.0f, 0.0f, 13, (Object) null);
                        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
                        ComposerKt.sourceInformationMarkerStart($composer4, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
                        MeasurePolicy measurePolicy$iv11 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer4, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                        int $changed$iv$iv10 = (54 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer4, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv10 = ComposablesKt.getCurrentCompositeKeyHash($composer4, 0);
                        CompositionLocalMap localMap$iv$iv11 = $composer4.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer4, modifier$iv7);
                        Function0 factory$iv$iv$iv19 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv11 = (($changed$iv$iv10 << 6) & 896) | 6;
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
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, measurePolicy$iv11, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, localMap$iv$iv11, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv10 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv10.getInserting()) {
                            measurePolicy$iv9 = measurePolicy$iv11;
                            if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv10.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv10))) {
                            }
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, materialized$iv$iv10, ComposeUiNode.Companion.getSetModifier());
                            int i21 = ($changed$iv$iv$iv11 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer4, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                            int i22 = ((54 >> 6) & 112) | 6;
                            RowScope $this$invoke_u24lambda_u243_u24lambda_u242 = RowScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart($composer4, 670269561, "C256@12182L17,248@11810L552,260@12383L1012:DeskWifiScreen.kt#c0lho");
                            String wifiCancel = dskTexts.getWifiCancel();
                            long jM318getCream0d7_KjU = palette.m318getCream0d7_KjU();
                            Modifier modifier4 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(RowScope.weight$default($this$invoke_u24lambda_u243_u24lambda_u242, Modifier.Companion, 1.0f, false, 2, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(14))), palette.m320getInk0d7_KjU(), (Shape) null, 2, (Object) null);
                            $composer4.startReplaceGroup(-671104726);
                            ComposerKt.sourceInformation($composer4, "CC(remember):DeskWifiScreen.kt#9igjgp");
                            it$iv7 = $composer4.rememberedValue();
                            if (it$iv7 == Composer.Companion.getEmpty()) {
                                value$iv9 = (Function0) new Function0<Unit>() { // from class: com.dino.prueba.DeskWifiScreenKt$DeskWifiScreen$6$1$2$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m13invoke();
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m13invoke() {
                                        mutableState3.setValue(null);
                                    }
                                };
                                $composer4.updateRememberedValue(value$iv9);
                            } else {
                                value$iv9 = it$iv7;
                            }
                            $composer4.endReplaceGroup();
                            TextKt.Text--4IGK_g(wifiCancel, PaddingKt.padding-VpY3zN4$default(ClickableKt.clickable-XHw0xAI$default(modifier4, false, (String) null, (Role) null, (Function0) value$iv9, 7, (Object) null), 0.0f, Dp.constructor-impl(12), 1, (Object) null), jM318getCream0d7_KjU, 0L, (FontStyle) null, (FontWeight) null, fontFamily2, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer4, 0, 0, 130488);
                            final MutableState<String> mutableState6 = mutableState;
                            TextKt.Text--4IGK_g(dskTexts.getWifiJoin(), PaddingKt.padding-VpY3zN4$default(ClickableKt.clickable-XHw0xAI$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(RowScope.weight$default($this$invoke_u24lambda_u243_u24lambda_u242, Modifier.Companion, 1.0f, false, 2, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(14))), palette.m317getAccent0d7_KjU(), (Shape) null, 2, (Object) null), false, (String) null, (Role) null, new Function0<Unit>() { // from class: com.dino.prueba.DeskWifiScreenKt$DeskWifiScreen$6$1$2$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m14invoke();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m14invoke() {
                                    String secret = DeskWifiScreenKt.DeskWifiScreen$lambda$13(mutableState6);
                                    mutableState3.setValue(null);
                                    mutableState4.setValue(wifiSpot.getSsid());
                                    DeskNet deskNet = DeskNet.INSTANCE;
                                    Context context3 = context2;
                                    WifiSpot wifiSpot2 = wifiSpot;
                                    final DskTexts dskTexts2 = dskTexts;
                                    final MutableState<String> mutableState7 = mutableState4;
                                    final MutableState<String> mutableState8 = mutableState5;
                                    deskNet.connect(context3, wifiSpot2, secret, new Function1<Boolean, Unit>() { // from class: com.dino.prueba.DeskWifiScreenKt$DeskWifiScreen$6$1$2$2.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                            invoke(((Boolean) p1).booleanValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(boolean ok) {
                                            mutableState7.setValue("");
                                            if (ok) {
                                                return;
                                            }
                                            mutableState8.setValue(dskTexts2.getWifiFail());
                                        }
                                    });
                                }
                            }, 7, (Object) null), 0.0f, Dp.constructor-impl(12), 1, (Object) null), palette.m322getOnAccent0d7_KjU(), 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), fontFamily2, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer4, 196608, 0, 130456);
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
                        measurePolicy$iv9 = measurePolicy$iv11;
                        $this$Layout_u24lambda_u240$iv$iv10.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv10));
                        $this$Layout_u24lambda_u240$iv$iv10.apply(Integer.valueOf(compositeKeyHash$iv$iv10), block$iv$iv$iv10);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, materialized$iv$iv10, ComposeUiNode.Companion.getSetModifier());
                        int i23 = ($changed$iv$iv$iv11 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer4, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        int i24 = ((54 >> 6) & 112) | 6;
                        RowScope $this$invoke_u24lambda_u243_u24lambda_u243 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer4, 670269561, "C256@12182L17,248@11810L552,260@12383L1012:DeskWifiScreen.kt#c0lho");
                        String wifiCancel2 = dskTexts.getWifiCancel();
                        long jM318getCream0d7_KjU2 = palette.m318getCream0d7_KjU();
                        Modifier modifier5 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(RowScope.weight$default($this$invoke_u24lambda_u243_u24lambda_u243, Modifier.Companion, 1.0f, false, 2, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(14))), palette.m320getInk0d7_KjU(), (Shape) null, 2, (Object) null);
                        $composer4.startReplaceGroup(-671104726);
                        ComposerKt.sourceInformation($composer4, "CC(remember):DeskWifiScreen.kt#9igjgp");
                        it$iv7 = $composer4.rememberedValue();
                        if (it$iv7 == Composer.Companion.getEmpty()) {
                            value$iv9 = (Function0) new Function0<Unit>() { // from class: com.dino.prueba.DeskWifiScreenKt$DeskWifiScreen$6$1$2$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m13invoke();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m13invoke() {
                                    mutableState3.setValue(null);
                                }
                            };
                            $composer4.updateRememberedValue(value$iv9);
                        } else {
                            value$iv9 = it$iv7;
                        }
                        $composer4.endReplaceGroup();
                        TextKt.Text--4IGK_g(wifiCancel2, PaddingKt.padding-VpY3zN4$default(ClickableKt.clickable-XHw0xAI$default(modifier5, false, (String) null, (Role) null, (Function0) value$iv9, 7, (Object) null), 0.0f, Dp.constructor-impl(12), 1, (Object) null), jM318getCream0d7_KjU2, 0L, (FontStyle) null, (FontWeight) null, fontFamily2, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer4, 0, 0, 130488);
                        final MutableState<String> mutableState7 = mutableState;
                        TextKt.Text--4IGK_g(dskTexts.getWifiJoin(), PaddingKt.padding-VpY3zN4$default(ClickableKt.clickable-XHw0xAI$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(RowScope.weight$default($this$invoke_u24lambda_u243_u24lambda_u243, Modifier.Companion, 1.0f, false, 2, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(14))), palette.m317getAccent0d7_KjU(), (Shape) null, 2, (Object) null), false, (String) null, (Role) null, new Function0<Unit>() { // from class: com.dino.prueba.DeskWifiScreenKt$DeskWifiScreen$6$1$2$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            public /* bridge */ /* synthetic */ Object invoke() {
                                m14invoke();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m14invoke() {
                                String secret = DeskWifiScreenKt.DeskWifiScreen$lambda$13(mutableState7);
                                mutableState3.setValue(null);
                                mutableState4.setValue(wifiSpot.getSsid());
                                DeskNet deskNet = DeskNet.INSTANCE;
                                Context context3 = context2;
                                WifiSpot wifiSpot2 = wifiSpot;
                                final DskTexts dskTexts2 = dskTexts;
                                final MutableState<String> mutableState8 = mutableState4;
                                final MutableState<String> mutableState9 = mutableState5;
                                deskNet.connect(context3, wifiSpot2, secret, new Function1<Boolean, Unit>() { // from class: com.dino.prueba.DeskWifiScreenKt$DeskWifiScreen$6$1$2$2.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                        invoke(((Boolean) p1).booleanValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(boolean ok) {
                                        mutableState8.setValue("");
                                        if (ok) {
                                            return;
                                        }
                                        mutableState9.setValue(dskTexts2.getWifiFail());
                                    }
                                });
                            }
                        }, 7, (Object) null), 0.0f, Dp.constructor-impl(12), 1, (Object) null), palette.m322getOnAccent0d7_KjU(), 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), fontFamily2, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer4, 196608, 0, 130456);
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
                }, $composer2, 54), $composer2, 390, 2);
            } else {
                $composer2 = $composer3;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.dino.prueba.DeskWifiScreenKt.DeskWifiScreen.7
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer, int i19) {
                    DeskWifiScreenKt.DeskWifiScreen(colors, lang, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1));
                }
            });
        }
    }

    private static final List<WifiSpot> DeskWifiScreen$lambda$1(MutableState<List<WifiSpot>> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (List) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DeskWifiScreen$lambda$2(MutableState<List<WifiSpot>> mutableState, List<WifiSpot> list) {
        mutableState.setValue(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean DeskWifiScreen$lambda$4(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DeskWifiScreen$lambda$5(MutableState<Boolean> mutableState, boolean value) {
        Object value$iv = Boolean.valueOf(value);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean DeskWifiScreen$lambda$7(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DeskWifiScreen$lambda$8(MutableState<Boolean> mutableState, boolean value) {
        Object value$iv = Boolean.valueOf(value);
        mutableState.setValue(value$iv);
    }

    private static final WifiSpot DeskWifiScreen$lambda$10(MutableState<WifiSpot> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (WifiSpot) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String DeskWifiScreen$lambda$13(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    private static final String DeskWifiScreen$lambda$16(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    private static final String DeskWifiScreen$lambda$19(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: renamed from: com.dino.prueba.DeskWifiScreenKt$DeskWifiScreen$1, reason: invalid class name */
    /* JADX INFO: compiled from: DeskWifiScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.dino.prueba.DeskWifiScreenKt$DeskWifiScreen$1", f = "DeskWifiScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MutableState<Boolean> $canScan$delegate;
        final /* synthetic */ ManagedActivityResultLauncher<String, Boolean> $nearby;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ManagedActivityResultLauncher<String, Boolean> managedActivityResultLauncher, MutableState<Boolean> mutableState, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$nearby = managedActivityResultLauncher;
            this.$canScan$delegate = mutableState;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$nearby, this.$canScan$delegate, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    if (Build.VERSION.SDK_INT >= 33 && !DeskWifiScreenKt.DeskWifiScreen$lambda$7(this.$canScan$delegate)) {
                        this.$nearby.launch("android.permission.NEARBY_WIFI_DEVICES");
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: com.dino.prueba.DeskWifiScreenKt$DeskWifiScreen$2, reason: invalid class name */
    /* JADX INFO: compiled from: DeskWifiScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.dino.prueba.DeskWifiScreenKt$DeskWifiScreen$2", f = "DeskWifiScreen.kt", i = {}, l = {82}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MutableState<Boolean> $canScan$delegate;
        final /* synthetic */ Context $context;
        final /* synthetic */ MutableState<List<WifiSpot>> $spots$delegate;
        final /* synthetic */ MutableState<Boolean> $wifiOn$delegate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Context context, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, MutableState<List<WifiSpot>> mutableState3, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$wifiOn$delegate = mutableState;
            this.$canScan$delegate = mutableState2;
            this.$spots$delegate = mutableState3;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$context, this.$wifiOn$delegate, this.$canScan$delegate, this.$spots$delegate, continuation);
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
                DeskWifiScreenKt.DeskWifiScreen$lambda$5(this.$wifiOn$delegate, DeskNet.INSTANCE.wifiOn(this.$context));
                DeskWifiScreenKt.DeskWifiScreen$lambda$8(this.$canScan$delegate, DeskNet.INSTANCE.canScan(this.$context));
                DeskWifiScreenKt.DeskWifiScreen$lambda$2(this.$spots$delegate, (DeskWifiScreenKt.DeskWifiScreen$lambda$4(this.$wifiOn$delegate) && DeskWifiScreenKt.DeskWifiScreen$lambda$7(this.$canScan$delegate)) ? DeskNet.INSTANCE.scan(this.$context) : CollectionsKt.emptyList());
                this.label = 1;
            } while (DelayKt.delay(7000L, (Continuation) this) != coroutine_suspended);
            return coroutine_suspended;
        }
    }
}
