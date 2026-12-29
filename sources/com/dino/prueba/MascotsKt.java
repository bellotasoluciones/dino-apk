package com.dino.prueba;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.InfiniteRepeatableSpec;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.InfiniteTransitionKt;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.FloatState;
import androidx.compose.runtime.LongState;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableLongState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotLongStateKt;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.CornerRadiusKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.PathEffect;
import androidx.compose.ui.graphics.PathOperation;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.StrokeJoin;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.DrawTransform;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.graphics.vector.PathParser;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Mascots.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000~\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0014\n\u0002\b\u001c\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\t\n\u0002\b\u0005\u001a8\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00042\b\b\u0002\u0010&\u001a\u00020'2\b\b\u0002\u0010(\u001a\u00020)2\b\b\u0002\u0010*\u001a\u00020+H\u0007ø\u0001\u0000¢\u0006\u0004\b,\u0010-\u001aW\u0010.\u001a\u00020$2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u0002022\b\b\u0002\u0010&\u001a\u00020'2\b\b\u0002\u00103\u001a\u00020+2\b\b\u0002\u00104\u001a\u0002052\u0010\b\u0002\u00106\u001a\n\u0012\u0004\u0012\u00020$\u0018\u0001072\b\b\u0002\u00108\u001a\u000209H\u0007¢\u0006\u0002\u0010:\u001a\u0010\u0010;\u001a\u00020+2\u0006\u0010<\u001a\u00020+H\u0002\u001a \u0010=\u001a\u00020\u00012\u0006\u0010>\u001a\u00020+2\u0006\u0010?\u001a\u00020+2\u0006\u0010@\u001a\u00020+H\u0002\u001a\u0010\u0010A\u001a\u00020+2\u0006\u00101\u001a\u000202H\u0002\u001a\u0010\u0010B\u001a\u00020\u00012\u0006\u0010C\u001a\u00020DH\u0002\u001a$\u0010E\u001a\u00020$*\u00020F2\u0006\u0010G\u001a\u00020+2\u0006\u0010H\u001a\u00020+2\u0006\u0010I\u001a\u000209H\u0002\u001a>\u0010J\u001a\u00020$*\u00020F2\u0006\u0010>\u001a\u00020+2\u0006\u0010?\u001a\u00020+2\u0006\u0010K\u001a\u00020+2\u0006\u0010L\u001a\u00020+2\u0006\u0010M\u001a\u00020\u0004H\u0002ø\u0001\u0000¢\u0006\u0004\bN\u0010O\u001a$\u0010P\u001a\u00020$*\u00020F2\u0006\u0010G\u001a\u00020+2\u0006\u0010H\u001a\u00020+2\u0006\u0010@\u001a\u00020+H\u0002\u001a$\u0010Q\u001a\u00020$*\u00020F2\u0006\u00101\u001a\u0002022\u0006\u0010R\u001a\u00020+2\u0006\u0010S\u001a\u00020+H\u0002\u001aD\u0010T\u001a\u00020$*\u00020F2\u0006\u00101\u001a\u0002022\u0006\u0010I\u001a\u0002092\u0006\u0010U\u001a\u00020+2\u0006\u0010V\u001a\u00020+2\u0006\u0010W\u001a\u00020+2\u0006\u0010X\u001a\u00020+2\u0006\u0010Y\u001a\u00020+H\u0002\u001a<\u0010Z\u001a\u00020$*\u00020F2\u0006\u00101\u001a\u0002022\u0006\u0010I\u001a\u0002092\u0006\u0010U\u001a\u00020+2\u0006\u0010V\u001a\u00020+2\u0006\u0010W\u001a\u00020+2\u0006\u0010X\u001a\u00020+H\u0002\u001aD\u0010[\u001a\u00020$*\u00020F2\u0006\u00101\u001a\u0002022\u0006\u0010I\u001a\u0002092\u0006\u0010Y\u001a\u00020+2\u0006\u0010U\u001a\u00020+2\u0006\u0010V\u001a\u00020+2\u0006\u0010W\u001a\u00020+2\u0006\u0010X\u001a\u00020+H\u0002\u001a$\u0010\\\u001a\u00020$*\u00020F2\u0006\u00101\u001a\u0002022\u0006\u00104\u001a\u0002052\u0006\u0010Y\u001a\u00020+H\u0002\u001aL\u0010]\u001a\u00020$*\u00020F2\u0006\u0010^\u001a\u00020\u00012\f\u0010_\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010>\u001a\u00020+2\u0006\u0010?\u001a\u00020+2\u0006\u0010`\u001a\u00020\u00042\u0006\u0010a\u001a\u00020+H\u0002ø\u0001\u0000¢\u0006\u0004\bb\u0010c\u001aW\u0010d\u001a\u00020$*\u00020F2\u0006\u00101\u001a\u0002022\u0006\u0010?\u001a\u00020+2\u0006\u0010U\u001a\u00020+2\u0006\u0010e\u001a\u00020\u00042\u0006\u0010f\u001a\u00020\u00042\u0017\u0010g\u001a\u0013\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020$0h¢\u0006\u0002\biH\u0002ø\u0001\u0000¢\u0006\u0004\bj\u0010k\u001a>\u0010l\u001a\u00020$*\u00020F2\u0006\u0010m\u001a\u00020D2\u0006\u0010G\u001a\u00020+2\u0006\u0010H\u001a\u00020+2\u0006\u0010n\u001a\u00020+2\u0006\u0010M\u001a\u00020\u0004H\u0002ø\u0001\u0000¢\u0006\u0004\bo\u0010p\u001aN\u0010q\u001a\u00020$*\u00020F2\u0006\u0010>\u001a\u00020+2\u0006\u0010?\u001a\u00020+2\u0006\u0010K\u001a\u00020+2\u0006\u0010L\u001a\u00020+2\u0006\u0010r\u001a\u00020\u00042\u0006\u0010`\u001a\u00020\u00042\u0006\u0010a\u001a\u00020+H\u0002ø\u0001\u0000¢\u0006\u0004\bs\u0010t\u001a\\\u0010u\u001a\u00020$*\u00020F2\u0006\u0010^\u001a\u00020\u00012\u0006\u0010G\u001a\u00020+2\u0006\u0010H\u001a\u00020+2\u0006\u0010v\u001a\u00020+2\u0006\u0010n\u001a\u00020+2\f\u0010_\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010`\u001a\u00020\u00042\u0006\u0010a\u001a\u00020+H\u0002ø\u0001\u0000¢\u0006\u0004\bw\u0010x\u001aV\u0010y\u001a\u00020$*\u00020F2\u0006\u0010G\u001a\u00020+2\u0006\u0010H\u001a\u00020+2\u0006\u0010I\u001a\u0002092\u0006\u0010K\u001a\u00020+2\u0006\u0010L\u001a\u00020+2\u0006\u0010z\u001a\u00020\u00042\u0006\u0010{\u001a\u00020\u00042\u0006\u0010|\u001a\u00020+H\u0002ø\u0001\u0000¢\u0006\u0004\b}\u0010~\u001a0\u0010\u007f\u001a\u00020$*\u00020F2\u0006\u0010G\u001a\u00020+2\u0006\u0010H\u001a\u00020+2\u0006\u0010z\u001a\u00020\u0004H\u0002ø\u0001\u0000¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a.\u0010\u0082\u0001\u001a\u00020$*\u00020F2\u0006\u0010G\u001a\u00020+2\u0006\u0010H\u001a\u00020+2\u0006\u0010Y\u001a\u00020+2\u0007\u0010\u0083\u0001\u001a\u00020+H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\b\"\u000e\u0010\t\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\b\"\u000e\u0010\u000b\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\b\"\u000e\u0010\u000f\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0010\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0011\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0012\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0013\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0014\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0015\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0016\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0017\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0018\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0019\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u001a\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u001b\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u001c\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u001d\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010!\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0084\u0001²\u0006\u000b\u0010\u0085\u0001\u001a\u00020+X\u008a\u008e\u0002²\u0006\f\u0010\u0086\u0001\u001a\u00030\u0087\u0001X\u008a\u008e\u0002²\u0006\u000b\u0010\u0088\u0001\u001a\u00020+X\u008a\u0084\u0002²\u0006\n\u0010U\u001a\u00020+X\u008a\u0084\u0002²\u0006\u000b\u0010\u0089\u0001\u001a\u00020+X\u008a\u0084\u0002²\u0006\u000b\u0010\u008a\u0001\u001a\u00020+X\u008a\u0084\u0002²\u0006\u000b\u0010\u008b\u0001\u001a\u00020+X\u008a\u0084\u0002²\u0006\n\u0010R\u001a\u00020+X\u008a\u0084\u0002²\u0006\n\u0010S\u001a\u00020+X\u008a\u0084\u0002²\u0006\n\u0010I\u001a\u000209X\u008a\u008e\u0002²\u0006\u000b\u0010\u008c\u0001\u001a\u00020+X\u008a\u008e\u0002"}, d2 = {"crest", "Landroidx/compose/ui/graphics/Path;", "crestColors", "", "Landroidx/compose/ui/graphics/Color;", "dinoBack", "", "", "[[F", "dinoBody", "dinoCrest", "dinoHead", "dinoSmile", "dinoTail", "dinoTailSpikes", "lunaBody", "lunaHalo", "lunaMareA", "lunaMareB", "lunaSmile", "lunaStem", "panterBody", "panterBrowL", "panterBrowR", "panterCollar", "panterHead", "panterMouth", "panterNose", "panterTail", "panterTuft", "skinDino", "skinLuna", "skinPanter", "spike", "spikeColors", "Dust", "", "tint", "modifier", "Landroidx/compose/ui/Modifier;", "count", "", "spread", "", "Dust-euL9pac", "(JLandroidx/compose/ui/Modifier;IFLandroidx/compose/runtime/Composer;II)V", "MascotFace", "kind", "Lcom/dino/prueba/MascotKind;", "pose", "Lcom/dino/prueba/MascotPose;", "voice", "play", "Lcom/dino/prueba/MascotPlay;", "onPoke", "Lkotlin/Function0;", "busy", "", "(Lcom/dino/prueba/MascotKind;Lcom/dino/prueba/MascotPose;Landroidx/compose/ui/Modifier;FLcom/dino/prueba/MascotPlay;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/Composer;II)V", "absSin", "value", "circlePath", "cx", "cy", "r", "gazeOf", "svg", "d", "", "catEye", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "x", "y", "blink", "cheek", "rx", "ry", "color", "cheek-kKL39v8", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;FFFFJ)V", "crater", "drawAtlas", "spin", "pulse", "drawDino", "open", "arm", "gazeX", "gazeY", "beat", "drawLuna", "drawPanter", "extras", "fillStroke", "path", "colors", "stroke", "width", "fillStroke-hftG7rw", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;Landroidx/compose/ui/graphics/Path;Ljava/util/List;FFJF)V", "mouth", "lip", "tongue", "idle", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "mouth-ulV41r8", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;Lcom/dino/prueba/MascotPose;FFJJLkotlin/jvm/functions/Function1;)V", "note", "text", "size", "note-kKL39v8", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;Ljava/lang/String;FFFJ)V", "ovalStroke", "fill", "ovalStroke-b2xZFOE", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;FFFFJJF)V", "plate", "deg", "plate-Mcns07U", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;Landroidx/compose/ui/graphics/Path;FFFFLjava/util/List;JF)V", "roundEye", "ink", "iris", "shine", "roundEye-XfLwLrM", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;FFZFFJJF)V", "sleepEye", "sleepEye-g2O1Hgs", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;FFJ)V", "spark", "delay", "app_debug", "now", "lastNanos", "", "chatter", "lean", "hop", "bob", "clock"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class MascotsKt {
    private static final Path lunaBody = svg("M120 64 C171 64 197 104 197 150 C197 198 164 222 120 222 C76 222 43 198 43 150 C43 104 69 64 120 64 Z");
    private static final Path lunaMareA = svg("M58 112 C64 96 82 92 90 102 C96 110 86 120 74 122 C64 124 56 120 58 112 Z");
    private static final Path lunaMareB = svg("M150 196 C160 186 178 186 182 194 C184 202 170 210 158 208 C150 206 146 202 150 196 Z");
    private static final Path lunaStem = svg("M120 68 Q112 56 120 44");
    private static final Path lunaHalo = svg("M90 50 A30 7 0 0 0 150 50");
    private static final Path dinoBody = svg("M70 164 C56 204 72 240 118 240 C164 240 180 204 166 164 Z");
    private static final Path dinoHead = svg("M120 56 C168 56 199 86 199 121 C199 158 168 182 120 182 C72 182 41 158 41 121 C41 86 72 56 120 56 Z");
    private static final Path dinoTail = svg("M150 198 C182 192 212 192 234 204 C228 220 192 232 150 230 Z");
    private static final Path dinoSmile = svg("M108 146 Q120 166 132 146 Z");
    private static final Path lunaSmile = svg("M109 168 Q120 186 131 168 Z");
    private static final Path panterBody = svg("M76 166 C62 204 70 238 120 239 C170 238 178 204 164 166 Z");
    private static final Path panterHead = svg("M120 52 C171 52 199 84 199 117 C199 151 172 172 120 172 C68 172 41 151 41 117 C41 84 69 52 120 52 Z");
    private static final Path panterTail = svg("M156 228 C198 232 216 200 208 172 C204 158 194 152 198 140");
    private static final Path panterTuft = svg("M110 54 Q116 44 120 53 Q125 43 131 54");
    private static final Path panterBrowL = svg("M86 93 Q94 89.5 101 92.5");
    private static final Path panterBrowR = svg("M139 92.5 Q146 89.5 154 93");
    private static final Path panterMouth = svg("M113 141.5 Q116.5 148 120 142 Q123.5 148 127 141.5");
    private static final Path panterNose = svg("M114 131 Q120 128 126 131 Q124 137 120 138 Q116 137 114 131 Z");
    private static final Path panterCollar = svg("M78 160 Q120 180 162 160 L163 169 Q120 190 77 169 Z");
    private static final Path spike = svg("M-15 9 C-15 -6 -8 -22 0 -22 C8 -22 15 -6 15 9 Z");
    private static final Path crest = svg("M-16 14 C-18 2 -12 -16 -6 -26 C-2 -31 2 -31 6 -26 C12 -16 18 2 16 14 C8 18 -8 18 -16 14 Z");
    private static final List<Color> skinDino = CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4292670934L)), Color.box-impl(ColorKt.Color(4289453735L)), Color.box-impl(ColorKt.Color(4287023243L))});
    private static final List<Color> skinLuna = CollectionsKt.listOf(new Color[]{Color.box-impl(Color.Companion.getWhite-0d7_KjU()), Color.box-impl(ColorKt.Color(4293191924L)), Color.box-impl(ColorKt.Color(4289377492L))});
    private static final List<Color> skinPanter = CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4282201924L)), Color.box-impl(ColorKt.Color(4280623403L)), Color.box-impl(ColorKt.Color(4279702555L))});
    private static final List<Color> spikeColors = CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4294956442L)), Color.box-impl(ColorKt.Color(4293889845L))});
    private static final List<Color> crestColors = CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4294964948L)), Color.box-impl(ColorKt.Color(4294952298L)), Color.box-impl(ColorKt.Color(4293888558L))});
    private static final float[][] dinoBack = {new float[]{146.0f, 62.0f, -70.0f, 0.85f}, new float[]{178.0f, 80.0f, -40.0f, 1.0f}, new float[]{195.0f, 110.0f, -10.0f, 1.0f}, new float[]{190.0f, 142.0f, 20.0f, 0.9f}, new float[]{170.0f, 178.0f, 10.0f, 0.75f}};
    private static final float[][] dinoTailSpikes = {new float[]{178.0f, 196.0f, -92.0f, 0.78f}, new float[]{200.0f, 196.5f, -80.0f, 0.68f}, new float[]{219.0f, 201.0f, -60.0f, 0.56f}};
    private static final float[][] dinoCrest = {new float[]{96.0f, 64.0f, -24.0f, 0.78f}, new float[]{110.0f, 58.0f, -11.0f, 0.98f}, new float[]{120.0f, 55.0f, 0.0f, 1.08f}, new float[]{130.0f, 58.0f, 11.0f, 0.98f}, new float[]{144.0f, 64.0f, 24.0f, 0.78f}};

    /* JADX INFO: compiled from: Mascots.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MascotPose.values().length];
            try {
                iArr[MascotPose.Listening.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[MascotPose.Working.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[MascotPose.Talking.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[MascotPose.Alert.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[MascotPose.Thinking.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[MascotPose.Transcribing.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr[MascotPose.Writing.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr[MascotPose.Sleepy.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr[MascotPose.Idle.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final Path svg(String d) {
        return PathParser.toPath$default(new PathParser().parsePathString(d), (Path) null, 1, (Object) null);
    }

    /* JADX INFO: renamed from: Dust-euL9pac, reason: not valid java name */
    public static final void m256DusteuL9pac(final long tint, Modifier modifier, int count, float spread, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        int i2;
        float spread2;
        int count2;
        Object value$iv;
        Object value$iv2;
        Object value$iv3;
        Modifier modifier3;
        float spread3;
        int count3;
        Composer $composer2 = $composer.startRestartGroup(-437408771);
        ComposerKt.sourceInformation($composer2, "C(Dust)P(3:c#ui.graphics.Color,1)74@3019L544,87@3579L36,88@3637L35,89@3677L652,106@4334L786:Mascots.kt#c0lho");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 14) == 0) {
            $dirty |= $composer2.changed(tint) ? 4 : 2;
        }
        int i3 = i & 2;
        if (i3 != 0) {
            $dirty |= 48;
            modifier2 = modifier;
        } else if (($changed & 112) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 32 : 16;
        } else {
            modifier2 = modifier;
        }
        int i4 = i & 4;
        if (i4 != 0) {
            $dirty |= 384;
            i2 = count;
        } else if (($changed & 896) == 0) {
            i2 = count;
            $dirty |= $composer2.changed(i2) ? 256 : 128;
        } else {
            i2 = count;
        }
        int i5 = i & 8;
        if (i5 != 0) {
            $dirty |= 3072;
            spread2 = spread;
        } else if (($changed & 7168) == 0) {
            spread2 = spread;
            $dirty |= $composer2.changed(spread2) ? 2048 : 1024;
        } else {
            spread2 = spread;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 5851) != 1170 || !$composer2.getSkipping()) {
            Modifier modifier4 = i3 != 0 ? (Modifier) Modifier.Companion : modifier2;
            int count4 = i4 != 0 ? 34 : i2;
            if (i5 != 0) {
                spread2 = 0.46f;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-437408771, $dirty2, -1, "com.dino.prueba.Dust (Mascots.kt:73)");
            }
            $composer2.startReplaceGroup(-1234883276);
            ComposerKt.sourceInformation($composer2, "CC(remember):Mascots.kt#9igjgp");
            boolean invalid$iv = (($dirty2 & 896) == 256) | (($dirty2 & 7168) == 2048);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                ArrayList arrayList = new ArrayList(count4);
                int i6 = 0;
                while (i6 < count4) {
                    arrayList.add(new Speck(((Random.Default.nextFloat() - 0.5f) * spread2) + 0.5f, ((Random.Default.nextFloat() - 0.5f) * 0.62f) + 0.46f, (Random.Default.nextFloat() * 3.2f) + 1.1f, (Random.Default.nextFloat() * 2.8E-4f) + 1.2E-4f, (Random.Default.nextFloat() * 0.018f) + 0.006f, Random.Default.nextFloat() * 6.2831855f, (Random.Default.nextFloat() * 0.42f) + 0.18f));
                    i6++;
                    count4 = count4;
                }
                count2 = count4;
                value$iv = arrayList;
                $composer2.updateRememberedValue(value$iv);
            } else {
                count2 = count4;
                value$iv = it$iv;
            }
            final List specks = (List) value$iv;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1234865864);
            ComposerKt.sourceInformation($composer2, "CC(remember):Mascots.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                value$iv2 = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                $composer2.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv2;
            }
            final MutableFloatState now$delegate = (MutableFloatState) value$iv2;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1234864009);
            ComposerKt.sourceInformation($composer2, "CC(remember):Mascots.kt#9igjgp");
            Object it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                value$iv3 = SnapshotLongStateKt.mutableLongStateOf(0L);
                $composer2.updateRememberedValue(value$iv3);
            } else {
                value$iv3 = it$iv3;
            }
            MutableLongState lastNanos$delegate = (MutableLongState) value$iv3;
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(specks, Float.valueOf(spread2), new MascotsKt$Dust$1(specks, spread2, lastNanos$delegate, now$delegate, null), $composer2, (($dirty2 >> 6) & 112) | 520);
            CanvasKt.Canvas(SizeKt.fillMaxSize$default(modifier4, 0.0f, 1, (Object) null), new Function1<DrawScope, Unit>() { // from class: com.dino.prueba.MascotsKt$Dust$2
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
                    float t = MascotsKt.Dust_euL9pac$lambda$3(now$delegate);
                    for (Speck speck : specks) {
                        float x = (speck.getX() + (((float) Math.sin((0.7f * t) + speck.getPhase())) * speck.getSway())) * Size.getWidth-impl($this$Canvas.getSize-NH-jbRc());
                        float y = speck.getY() * Size.getHeight-impl($this$Canvas.getSize-NH-jbRc());
                        float radius = speck.getR() * 4.2f * $this$Canvas.getDensity();
                        DrawScope.drawCircle-V9BoPsw$default($this$Canvas, Brush.Companion.radialGradient-P_Vx-Ks$default(Brush.Companion, new Pair[]{TuplesKt.to(Float.valueOf(0.0f), Color.box-impl(Color.copy-wmQWz5c$default(tint, speck.getAlpha(), 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(0.45f), Color.box-impl(Color.copy-wmQWz5c$default(tint, speck.getAlpha() * 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(1.0f), Color.box-impl(Color.copy-wmQWz5c$default(tint, 0.0f, 0.0f, 0.0f, 0.0f, 14, (Object) null)))}, OffsetKt.Offset(x, y), radius, 0, 8, (Object) null), radius, OffsetKt.Offset(x, y), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
                    }
                }
            }, $composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier4;
            spread3 = spread2;
            count3 = count2;
        } else {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
            spread3 = spread2;
            count3 = i2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier5 = modifier3;
            final int i7 = count3;
            final float f = spread3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.dino.prueba.MascotsKt$Dust$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer, int i8) {
                    MascotsKt.m256DusteuL9pac(tint, modifier5, i7, f, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1), i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float Dust_euL9pac$lambda$3(MutableFloatState $now$delegate) {
        FloatState $this$getValue$iv = (FloatState) $now$delegate;
        return $this$getValue$iv.getFloatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long Dust_euL9pac$lambda$6(MutableLongState $lastNanos$delegate) {
        LongState $this$getValue$iv = (LongState) $lastNanos$delegate;
        return $this$getValue$iv.getLongValue();
    }

    public static final void MascotFace(final MascotKind kind, final MascotPose pose, Modifier modifier, float voice, MascotPlay play, Function0<Unit> function0, boolean busy, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        float f;
        MascotPlay mascotPlay;
        Function0<Unit> function1;
        boolean z;
        Modifier modifier3;
        float voice2;
        MascotPlay play2;
        Function0<Unit> function2;
        boolean busy2;
        float fCoerceIn;
        float tiltTarget;
        Object value$iv;
        Object value$iv2;
        MascotsKt$MascotFace$1$1 value$iv3;
        MascotsKt$MascotFace$2$1 value$iv4;
        Composer $composer2;
        Object value$iv5;
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(pose, "pose");
        Composer $composer3 = $composer.startRestartGroup(624144165);
        ComposerKt.sourceInformation($composer3, "C(MascotFace)P(1,5,2,6,4,3)187@8294L44,188@8365L211,199@8743L55,205@8944L89,206@9049L93,207@9165L203,213@9392L178,219@9595L210,225@9823L34,226@9875L36,227@9937L168,227@9916L189,235@10131L99,235@10110L120,295@12657L3227,295@12641L3243:Mascots.kt#c0lho");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 14) == 0) {
            $dirty |= $composer3.changed(kind) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 112) == 0) {
            $dirty |= $composer3.changed(pose) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            modifier2 = modifier;
        } else if (($changed & 896) == 0) {
            modifier2 = modifier;
            $dirty |= $composer3.changed(modifier2) ? 256 : 128;
        } else {
            modifier2 = modifier;
        }
        int i3 = i & 8;
        if (i3 != 0) {
            $dirty |= 3072;
            f = voice;
        } else if (($changed & 7168) == 0) {
            f = voice;
            $dirty |= $composer3.changed(f) ? 2048 : 1024;
        } else {
            f = voice;
        }
        int i4 = i & 16;
        if (i4 != 0) {
            $dirty |= 24576;
            mascotPlay = play;
        } else if (($changed & 57344) == 0) {
            mascotPlay = play;
            $dirty |= $composer3.changed(mascotPlay) ? 16384 : 8192;
        } else {
            mascotPlay = play;
        }
        int i5 = i & 32;
        if (i5 != 0) {
            $dirty |= 196608;
            function1 = function0;
        } else if (($changed & 458752) == 0) {
            function1 = function0;
            $dirty |= $composer3.changedInstance(function1) ? 131072 : 65536;
        } else {
            function1 = function0;
        }
        int i6 = i & 64;
        if (i6 != 0) {
            $dirty |= 1572864;
            z = busy;
        } else if (($changed & 3670016) == 0) {
            z = busy;
            $dirty |= $composer3.changed(z) ? 1048576 : 524288;
        } else {
            z = busy;
        }
        if (($dirty & 2995931) == 599186 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            modifier3 = modifier2;
            voice2 = f;
            play2 = mascotPlay;
            function2 = function1;
            $composer2 = $composer3;
            busy2 = z;
        } else {
            modifier3 = i2 != 0 ? (Modifier) Modifier.Companion : modifier2;
            voice2 = i3 != 0 ? -1.0f : f;
            play2 = i4 != 0 ? MascotPlay.Rest : mascotPlay;
            function2 = i5 != 0 ? null : function1;
            busy2 = i6 != 0 ? false : z;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(624144165, $dirty, -1, "com.dino.prueba.MascotFace (Mascots.kt:186)");
            }
            InfiniteTransition motion = InfiniteTransitionKt.rememberInfiniteTransition("mascot", $composer3, 6, 0);
            int $dirty2 = $dirty;
            State chatter$delegate = InfiniteTransitionKt.animateFloat(motion, 0.15f, 0.85f, AnimationSpecKt.infiniteRepeatable-9IiC70o$default(AnimationSpecKt.tween$default(230, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), RepeatMode.Reverse, 0L, 4, (Object) null), "chatter", $composer3, InfiniteTransition.$stable | 25008 | (InfiniteRepeatableSpec.$stable << 9), 0);
            if (pose != MascotPose.Talking) {
                fCoerceIn = 0.0f;
            } else {
                fCoerceIn = voice2 >= 0.0f ? RangesKt.coerceIn(1.8f * voice2, 0.0f, 1.0f) : MascotFace$lambda$8(chatter$delegate);
            }
            float wanted = fCoerceIn;
            final State open$delegate = AnimateAsStateKt.animateFloatAsState(wanted, AnimationSpecKt.tween$default(70, 0, (Easing) null, 6, (Object) null), 0.0f, "mouth", (Function1) null, $composer3, 3120, 20);
            switch (WhenMappings.$EnumSwitchMapping$0[pose.ordinal()]) {
                case 1:
                    tiltTarget = -4.0f;
                    break;
                case 2:
                    tiltTarget = 2.0f;
                    break;
                default:
                    tiltTarget = 0.0f;
                    break;
            }
            final State lean$delegate = AnimateAsStateKt.animateFloatAsState(tiltTarget, AnimationSpecKt.tween$default(420, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "lean", (Function1) null, $composer3, 3072, 20);
            final State hop$delegate = AnimateAsStateKt.animateFloatAsState(pose == MascotPose.Listening ? -5.0f : 0.0f, AnimationSpecKt.tween$default(380, 0, (Easing) null, 6, (Object) null), 0.0f, "hop", (Function1) null, $composer3, 3120, 20);
            final State bob$delegate = InfiniteTransitionKt.animateFloat(motion, 0.0f, -7.0f, AnimationSpecKt.infiniteRepeatable-9IiC70o$default(AnimationSpecKt.tween$default(1300, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), RepeatMode.Reverse, 0L, 4, (Object) null), "bob", $composer3, InfiniteTransition.$stable | 25008 | (InfiniteRepeatableSpec.$stable << 9), 0);
            final State spin$delegate = InfiniteTransitionKt.animateFloat(motion, 0.0f, 360.0f, AnimationSpecKt.infiniteRepeatable-9IiC70o$default(AnimationSpecKt.tween$default(9000, 0, EasingKt.getLinearEasing(), 2, (Object) null), (RepeatMode) null, 0L, 6, (Object) null), "spin", $composer3, InfiniteTransition.$stable | 25008 | (InfiniteRepeatableSpec.$stable << 9), 0);
            final State pulse$delegate = InfiniteTransitionKt.animateFloat(motion, 0.92f, 1.06f, AnimationSpecKt.infiniteRepeatable-9IiC70o$default(AnimationSpecKt.tween$default(1100, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), RepeatMode.Reverse, 0L, 4, (Object) null), "pulse", $composer3, InfiniteTransition.$stable | 25008 | (InfiniteRepeatableSpec.$stable << 9), 0);
            $composer3.startReplaceGroup(-876294582);
            ComposerKt.sourceInformation($composer3, "CC(remember):Mascots.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                value$iv = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            final MutableState blink$delegate = (MutableState) value$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-876292916);
            ComposerKt.sourceInformation($composer3, "CC(remember):Mascots.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                value$iv2 = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                $composer3.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv2;
            }
            final MutableFloatState clock$delegate = (MutableFloatState) value$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-876290800);
            ComposerKt.sourceInformation($composer3, "CC(remember):Mascots.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                value$iv3 = new MascotsKt$MascotFace$1$1(blink$delegate, null);
                $composer3.updateRememberedValue(value$iv3);
            } else {
                value$iv3 = it$iv3;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(kind, (Function2) value$iv3, $composer3, ($dirty2 & 14) | 64);
            Unit unit = Unit.INSTANCE;
            $composer3.startReplaceGroup(-876284661);
            ComposerKt.sourceInformation($composer3, "CC(remember):Mascots.kt#9igjgp");
            Object it$iv4 = $composer3.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                value$iv4 = new MascotsKt$MascotFace$2$1(clock$delegate, null);
                $composer3.updateRememberedValue(value$iv4);
            } else {
                value$iv4 = it$iv4;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2) value$iv4, $composer3, 70);
            Modifier faceMod = function2 != null ? ClickableKt.clickable-XHw0xAI$default(modifier3, false, (String) null, (Role) null, function2, 7, (Object) null) : modifier3;
            $composer3.startReplaceGroup(-876278137);
            ComposerKt.sourceInformation($composer3, "242@10428L322,242@10363L387");
            if (kind == MascotKind.Sara) {
                BoxWithConstraintsKt.BoxWithConstraints(faceMod, Alignment.Companion.getCenter(), false, ComposableLambdaKt.rememberComposableLambda(132476374, true, new Function3<BoxWithConstraintsScope, Composer, Integer, Unit>() { // from class: com.dino.prueba.MascotsKt.MascotFace.3
                    {
                        super(3);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((BoxWithConstraintsScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(BoxWithConstraintsScope $this$BoxWithConstraints, Composer $composer4, int $changed2) {
                        Intrinsics.checkNotNullParameter($this$BoxWithConstraints, "$this$BoxWithConstraints");
                        ComposerKt.sourceInformation($composer4, "C245@10525L35,244@10492L248:Mascots.kt#c0lho");
                        int $dirty3 = $changed2;
                        if (($changed2 & 14) == 0) {
                            $dirty3 |= $composer4.changed($this$BoxWithConstraints) ? 4 : 2;
                        }
                        int $dirty4 = $dirty3;
                        if (($dirty4 & 91) != 18 || !$composer4.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(132476374, $dirty4, -1, "com.dino.prueba.MascotFace.<anonymous> (Mascots.kt:243)");
                            }
                            float side = ComparisonsKt.minOf(Dp.box-impl($this$BoxWithConstraints.getMaxWidth-D9Ej5fM()), Dp.box-impl($this$BoxWithConstraints.getMaxHeight-D9Ej5fM())).unbox-impl();
                            ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.ic_sara, $composer4, 0), kind.getLabel(), ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, side), RoundedCornerShapeKt.getCircleShape()), (Alignment) null, ContentScale.Companion.getCrop(), 0.0f, (ColorFilter) null, $composer4, 24584, 104);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer4.skipToGroupEnd();
                    }
                }, $composer3, 54), $composer3, 3120, 4);
                $composer3.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final Modifier modifier4 = modifier3;
                    final float f2 = voice2;
                    final MascotPlay mascotPlay2 = play2;
                    final Function0<Unit> function3 = function2;
                    final boolean z2 = busy2;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.dino.prueba.MascotsKt.MascotFace.4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer, int i7) {
                            MascotsKt.MascotFace(kind, pose, modifier4, f2, mascotPlay2, function3, z2, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1), i);
                        }
                    });
                    return;
                }
                return;
            }
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-876262260);
            ComposerKt.sourceInformation($composer3, "281@12164L440,254@10816L1799");
            if (kind == MascotKind.Atlas) {
                AnonymousClass5 anonymousClass5 = new Function1<Context, FrameLayout>() { // from class: com.dino.prueba.MascotsKt.MascotFace.5
                    public final FrameLayout invoke(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        FrameLayout $this$invoke_u24lambda_u243 = new FrameLayout(context);
                        $this$invoke_u24lambda_u243.setClickable(false);
                        $this$invoke_u24lambda_u243.setFocusable(false);
                        $this$invoke_u24lambda_u243.addView(new AtlasOrbView(context), new FrameLayout.LayoutParams(-1, -1));
                        FrameLayout $this$invoke_u24lambda_u243_u24lambda_u242 = new FrameLayout(context);
                        $this$invoke_u24lambda_u243_u24lambda_u242.setVisibility(8);
                        $this$invoke_u24lambda_u243_u24lambda_u242.setClickable(false);
                        GradientDrawable $this$invoke_u24lambda_u243_u24lambda_u242_u24lambda_u240 = new GradientDrawable();
                        $this$invoke_u24lambda_u243_u24lambda_u242_u24lambda_u240.setShape(1);
                        $this$invoke_u24lambda_u243_u24lambda_u242_u24lambda_u240.setColor(1795162112);
                        $this$invoke_u24lambda_u243_u24lambda_u242.setBackground($this$invoke_u24lambda_u243_u24lambda_u242_u24lambda_u240);
                        ProgressBar $this$invoke_u24lambda_u243_u24lambda_u242_u24lambda_u241 = new ProgressBar(context);
                        $this$invoke_u24lambda_u243_u24lambda_u242_u24lambda_u241.setIndeterminate(true);
                        int side = (int) (28 * $this$invoke_u24lambda_u243_u24lambda_u242.getResources().getDisplayMetrics().density);
                        $this$invoke_u24lambda_u243_u24lambda_u242.addView($this$invoke_u24lambda_u243_u24lambda_u242_u24lambda_u241, new FrameLayout.LayoutParams(side, side, 17));
                        $this$invoke_u24lambda_u243.addView($this$invoke_u24lambda_u243_u24lambda_u242, new FrameLayout.LayoutParams(-1, -1, 17));
                        return $this$invoke_u24lambda_u243;
                    }
                };
                $composer3.startReplaceGroup(-876219264);
                ComposerKt.sourceInformation($composer3, "CC(remember):Mascots.kt#9igjgp");
                boolean invalid$iv = (($dirty2 & 112) == 32) | (($dirty2 & 7168) == 2048) | (($dirty2 & 14) == 4) | $composer3.changed(open$delegate) | (($dirty2 & 3670016) == 1048576);
                Object it$iv5 = $composer3.rememberedValue();
                if (invalid$iv || it$iv5 == Composer.Companion.getEmpty()) {
                    final float f3 = voice2;
                    final boolean z3 = busy2;
                    value$iv5 = new Function1<FrameLayout, Unit>() { // from class: com.dino.prueba.MascotsKt$MascotFace$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                            invoke((FrameLayout) p1);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(FrameLayout holder) {
                            Intrinsics.checkNotNullParameter(holder, "holder");
                            View childAt = holder.getChildAt(0);
                            Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type com.dino.prueba.AtlasOrbView");
                            AtlasOrbView orb = (AtlasOrbView) childAt;
                            orb.setPose(pose);
                            float fMascotFace$lambda$9 = -1.0f;
                            if (f3 >= 0.0f) {
                                if (kind == MascotKind.Atlas) {
                                    fMascotFace$lambda$9 = f3;
                                } else if (pose == MascotPose.Talking) {
                                    fMascotFace$lambda$9 = MascotsKt.MascotFace$lambda$9(open$delegate);
                                }
                            }
                            orb.setVoice(fMascotFace$lambda$9);
                            holder.getChildAt(1).setVisibility(z3 ? 0 : 8);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv5);
                } else {
                    value$iv5 = it$iv5;
                }
                $composer3.endReplaceGroup();
                AndroidView_androidKt.AndroidView(anonymousClass5, faceMod, (Function1) value$iv5, $composer3, 6, 0);
                $composer3.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer3.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup2 != null) {
                    final Modifier modifier5 = modifier3;
                    final float f4 = voice2;
                    final MascotPlay mascotPlay3 = play2;
                    final Function0<Unit> function4 = function2;
                    final boolean z4 = busy2;
                    scopeUpdateScopeEndRestartGroup2.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.dino.prueba.MascotsKt.MascotFace.7
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer, int i7) {
                            MascotsKt.MascotFace(kind, pose, modifier5, f4, mascotPlay3, function4, z4, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1), i);
                        }
                    });
                    return;
                }
                return;
            }
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-876200701);
            ComposerKt.sourceInformation($composer3, "CC(remember):Mascots.kt#9igjgp");
            boolean invalid$iv2 = (($dirty2 & 112) == 32) | (($dirty2 & 57344) == 16384) | $composer3.changed(bob$delegate) | $composer3.changed(open$delegate) | $composer3.changed(pulse$delegate) | $composer3.changed(hop$delegate) | $composer3.changed(lean$delegate) | (($dirty2 & 14) == 4) | $composer3.changed(spin$delegate);
            Object value$iv6 = $composer3.rememberedValue();
            if (invalid$iv2 || value$iv6 == Composer.Companion.getEmpty()) {
                final MascotPlay mascotPlay4 = play2;
                value$iv6 = new Function1<DrawScope, Unit>() { // from class: com.dino.prueba.MascotsKt$MascotFace$8$1

                    /* JADX INFO: compiled from: Mascots.kt */
                    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                    public /* synthetic */ class WhenMappings {
                        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
                        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
                        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

                        static {
                            int[] iArr = new int[MascotPose.values().length];
                            try {
                                iArr[MascotPose.Working.ordinal()] = 1;
                            } catch (NoSuchFieldError e) {
                            }
                            try {
                                iArr[MascotPose.Writing.ordinal()] = 2;
                            } catch (NoSuchFieldError e2) {
                            }
                            try {
                                iArr[MascotPose.Thinking.ordinal()] = 3;
                            } catch (NoSuchFieldError e3) {
                            }
                            $EnumSwitchMapping$0 = iArr;
                            int[] iArr2 = new int[MascotPlay.values().length];
                            try {
                                iArr2[MascotPlay.Dance.ordinal()] = 1;
                            } catch (NoSuchFieldError e4) {
                            }
                            try {
                                iArr2[MascotPlay.Ball.ordinal()] = 2;
                            } catch (NoSuchFieldError e5) {
                            }
                            try {
                                iArr2[MascotPlay.Wander.ordinal()] = 3;
                            } catch (NoSuchFieldError e6) {
                            }
                            try {
                                iArr2[MascotPlay.Stretch.ordinal()] = 4;
                            } catch (NoSuchFieldError e7) {
                            }
                            try {
                                iArr2[MascotPlay.Knock.ordinal()] = 5;
                            } catch (NoSuchFieldError e8) {
                            }
                            $EnumSwitchMapping$1 = iArr2;
                            int[] iArr3 = new int[MascotKind.values().length];
                            try {
                                iArr3[MascotKind.Dino.ordinal()] = 1;
                            } catch (NoSuchFieldError e9) {
                            }
                            try {
                                iArr3[MascotKind.Luna.ordinal()] = 2;
                            } catch (NoSuchFieldError e10) {
                            }
                            try {
                                iArr3[MascotKind.Panter.ordinal()] = 3;
                            } catch (NoSuchFieldError e11) {
                            }
                            try {
                                iArr3[MascotKind.Atlas.ordinal()] = 4;
                            } catch (NoSuchFieldError e12) {
                            }
                            try {
                                iArr3[MascotKind.Sara.ordinal()] = 5;
                            } catch (NoSuchFieldError e13) {
                            }
                            $EnumSwitchMapping$2 = iArr3;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1) throws Throwable {
                        invoke((DrawScope) p1);
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Code duplicated, block: B:120:0x032e  */
                    /* JADX WARN: Code duplicated, block: B:124:0x033b  */
                    /* JADX WARN: Code duplicated, block: B:125:0x034b  */
                    /* JADX WARN: Code duplicated, block: B:126:0x035b A[Catch: all -> 0x0320, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0320, blocks: (B:114:0x0317, B:126:0x035b), top: B:163:0x0317 }] */
                    /* JADX WARN: Code duplicated, block: B:133:0x03a2 A[Catch: all -> 0x03c4, TRY_LEAVE, TryCatch #4 {all -> 0x03c4, blocks: (B:130:0x0389, B:133:0x03a2), top: B:172:0x0338 }] */
                    /* JADX WARN: Code duplicated, block: B:137:0x03ca  */
                    /* JADX WARN: Code duplicated, block: B:169:0x0376 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    public final void invoke(DrawScope $this$Canvas) throws Throwable {
                        float fSin;
                        float fMascotFace$lambda$12;
                        float arm;
                        float gazeX;
                        long previousSize$iv;
                        boolean z5;
                        boolean shut;
                        long previousSize$iv2;
                        Intrinsics.checkNotNullParameter($this$Canvas, "$this$Canvas");
                        float sx = Size.getWidth-impl($this$Canvas.getSize-NH-jbRc()) / 240.0f;
                        float sy = Size.getHeight-impl($this$Canvas.getSize-NH-jbRc()) / 260.0f;
                        float beat = MascotsKt.MascotFace$lambda$19(clock$delegate);
                        float f5 = 0.0f;
                        if (pose == MascotPose.Thinking) {
                            fSin = ((float) Math.sin(2.4f * beat)) * 4.0f;
                        } else if (mascotPlay4 == MascotPlay.Dance) {
                            fSin = ((float) Math.sin(beat * 10.5f)) * 10.0f;
                        } else if (mascotPlay4 == MascotPlay.Look) {
                            fSin = beat % 6.0f < 2.0f ? -6.0f : beat % 6.0f < 4.0f ? 6.0f : 0.0f;
                        } else if (pose == MascotPose.Sleepy) {
                            fSin = -5.0f;
                        } else {
                            fSin = pose == MascotPose.Talking ? ((float) Math.sin(beat * 7.0f)) * 1.5f : 0.0f;
                        }
                        float sway = fSin;
                        if (mascotPlay4 == MascotPlay.Dance) {
                            fMascotFace$lambda$12 = (-MascotsKt.absSin(10.5f * beat)) * 12.0f;
                        } else if (mascotPlay4 == MascotPlay.Wander) {
                            fMascotFace$lambda$12 = (-MascotsKt.absSin(14.0f * beat)) * 7.0f;
                        } else if (mascotPlay4 == MascotPlay.Ball) {
                            fMascotFace$lambda$12 = (-MascotsKt.absSin(beat * 3.9f)) * 14.0f;
                        } else if (pose == MascotPose.Talking) {
                            fMascotFace$lambda$12 = (MascotsKt.MascotFace$lambda$12(bob$delegate) * 1.25f) - (MascotsKt.MascotFace$lambda$9(open$delegate) * 5.0f);
                        } else if (pose == MascotPose.Working || pose == MascotPose.Writing) {
                            fMascotFace$lambda$12 = (MascotsKt.MascotFace$lambda$12(bob$delegate) * 0.5f) + ((MascotsKt.MascotFace$lambda$14(pulse$delegate) - 1.0f) * 40.0f);
                        } else if (pose == MascotPose.Sleepy) {
                            fMascotFace$lambda$12 = ((float) Math.sin(beat * 2.0f)) * 3.0f;
                        } else {
                            fMascotFace$lambda$12 = (pose == MascotPose.Alert || pose == MascotPose.Listening) ? MascotsKt.MascotFace$lambda$11(hop$delegate) + (((float) Math.sin(beat * 5.0f)) * 2.0f) : MascotsKt.MascotFace$lambda$12(bob$delegate);
                        }
                        float bounce = fMascotFace$lambda$12;
                        float slide = mascotPlay4 == MascotPlay.Wander ? ((float) Math.sin(beat * 0.7f)) * 28.0f : 0.0f;
                        float face = (mascotPlay4 != MascotPlay.Wander || ((float) Math.sin((double) (beat * 0.7f))) >= -0.15f) ? 1.0f : -1.0f;
                        float stretchX = mascotPlay4 == MascotPlay.Stretch ? (RangesKt.coerceAtLeast((float) Math.sin(beat * 1.5f), 0.0f) * 0.06f) + 1.0f : 1.0f;
                        float stretchY = mascotPlay4 == MascotPlay.Stretch ? (MascotsKt.absSin(beat * 1.5f) * 0.1f) + 1.0f : 1.0f;
                        switch (WhenMappings.$EnumSwitchMapping$1[mascotPlay4.ordinal()]) {
                            case 1:
                            case 2:
                                arm = ((float) Math.sin(8.0f * beat)) * 18.0f;
                                break;
                            case 3:
                                arm = ((float) Math.sin(beat * 7.0f)) * 16.0f;
                                break;
                            case 4:
                                arm = 28.0f;
                                break;
                            case 5:
                                arm = ((float) Math.sin(9.0f * beat)) <= 0.0f ? 4.0f : 22.0f;
                                break;
                            default:
                                switch (WhenMappings.$EnumSwitchMapping$0[pose.ordinal()]) {
                                    case 1:
                                        arm = ((float) Math.sin(11.0f * beat)) * 12.0f;
                                        break;
                                    case 2:
                                        arm = ((float) Math.sin(beat * 16.0f)) * 8.0f;
                                        break;
                                    case 3:
                                        arm = -16.0f;
                                        break;
                                    default:
                                        arm = 0.0f;
                                        break;
                                }
                                break;
                        }
                        if (mascotPlay4 == MascotPlay.Look && beat % 6.0f < 2.0f) {
                            gazeX = -5.0f;
                        } else if (mascotPlay4 != MascotPlay.Look || beat % 6.0f >= 4.0f) {
                            gazeX = mascotPlay4 == MascotPlay.Ball ? ((float) Math.sin(beat * 3.9f)) * 4.0f : 0.0f;
                        } else {
                            gazeX = 5.0f;
                        }
                        float fGazeOf = MascotsKt.gazeOf(pose);
                        if (mascotPlay4 == MascotPlay.Look && beat % 6.0f >= 4.4f) {
                            f5 = -4.0f;
                        }
                        float gazeY = fGazeOf + f5;
                        State<Float> state = hop$delegate;
                        State<Float> state2 = lean$delegate;
                        MascotPose mascotPose = pose;
                        MascotKind mascotKind = kind;
                        MascotPlay mascotPlay5 = mascotPlay4;
                        MutableState<Boolean> mutableState = blink$delegate;
                        State<Float> state3 = open$delegate;
                        State<Float> state4 = spin$delegate;
                        State<Float> state5 = pulse$delegate;
                        DrawContext $this$withTransform_u24lambda_u246$iv = $this$Canvas.getDrawContext();
                        float arm2 = arm;
                        float gazeX2 = gazeX;
                        long previousSize$iv3 = $this$withTransform_u24lambda_u246$iv.getSize-NH-jbRc();
                        $this$withTransform_u24lambda_u246$iv.getCanvas().save();
                        try {
                            DrawTransform $this$invoke_u24lambda_u240 = $this$withTransform_u24lambda_u246$iv.getTransform();
                            try {
                                MascotPlay mascotPlay6 = mascotPlay5;
                                $this$invoke_u24lambda_u240.scale-0AR0LA0(sx, sy, Offset.Companion.getZero-F1C5BW0());
                                $this$invoke_u24lambda_u240.translate(slide, bounce + MascotsKt.MascotFace$lambda$11(state));
                                try {
                                    try {
                                        $this$invoke_u24lambda_u240.scale-0AR0LA0(face * stretchX, stretchY, OffsetKt.Offset(120.0f, 236.0f));
                                        try {
                                            $this$invoke_u24lambda_u240.rotate-Uv8p0NA(MascotsKt.MascotFace$lambda$10(state2) + sway, OffsetKt.Offset(120.0f, 236.0f));
                                            DrawScope.drawOval-n-J9OG0$default($this$Canvas, Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.32f, 0.0f, 0.0f, 0.0f, 14, (Object) null), OffsetKt.Offset(60.0f, 236.0f), androidx.compose.ui.geometry.SizeKt.Size(120.0f, 16.0f), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
                                            if (mascotPose == MascotPose.Sleepy) {
                                                z5 = true;
                                                shut = z5;
                                                switch (WhenMappings.$EnumSwitchMapping$2[mascotKind.ordinal()]) {
                                                    case 1:
                                                        previousSize$iv2 = previousSize$iv3;
                                                        mascotPlay6 = mascotPlay6;
                                                        mascotPose = mascotPose;
                                                        beat = beat;
                                                        MascotsKt.drawDino($this$Canvas, mascotPose, shut, MascotsKt.MascotFace$lambda$9(state3), arm2, gazeX2, gazeY, beat);
                                                        MascotsKt.extras($this$Canvas, mascotPose, mascotPlay6, beat);
                                                        $this$withTransform_u24lambda_u246$iv.getCanvas().restore();
                                                        $this$withTransform_u24lambda_u246$iv.setSize-uvyYCjk(previousSize$iv2);
                                                        return;
                                                    case 2:
                                                        MascotsKt.drawLuna($this$Canvas, mascotPose, shut, MascotsKt.MascotFace$lambda$9(state3), arm2, gazeX2, gazeY);
                                                        MascotsKt.extras($this$Canvas, mascotPose, mascotPlay6, beat);
                                                        $this$withTransform_u24lambda_u246$iv.getCanvas().restore();
                                                        $this$withTransform_u24lambda_u246$iv.setSize-uvyYCjk(previousSize$iv2);
                                                        return;
                                                    case 3:
                                                        MascotsKt.drawPanter($this$Canvas, mascotPose, shut, beat, MascotsKt.MascotFace$lambda$9(state3), arm2, gazeX2, gazeY);
                                                        MascotsKt.extras($this$Canvas, mascotPose, mascotPlay6, beat);
                                                        $this$withTransform_u24lambda_u246$iv.getCanvas().restore();
                                                        $this$withTransform_u24lambda_u246$iv.setSize-uvyYCjk(previousSize$iv2);
                                                        return;
                                                    case 4:
                                                        MascotsKt.drawAtlas($this$Canvas, mascotPose, MascotsKt.MascotFace$lambda$13(state4), MascotsKt.MascotFace$lambda$14(state5));
                                                        mascotPose = mascotPose;
                                                        beat = beat;
                                                        previousSize$iv2 = previousSize$iv3;
                                                        mascotPlay6 = mascotPlay6;
                                                        MascotsKt.extras($this$Canvas, mascotPose, mascotPlay6, beat);
                                                        $this$withTransform_u24lambda_u246$iv.getCanvas().restore();
                                                        $this$withTransform_u24lambda_u246$iv.setSize-uvyYCjk(previousSize$iv2);
                                                        return;
                                                    case 5:
                                                        mascotPose = mascotPose;
                                                        beat = beat;
                                                        previousSize$iv2 = previousSize$iv3;
                                                        mascotPlay6 = mascotPlay6;
                                                        MascotsKt.extras($this$Canvas, mascotPose, mascotPlay6, beat);
                                                        $this$withTransform_u24lambda_u246$iv.getCanvas().restore();
                                                        $this$withTransform_u24lambda_u246$iv.setSize-uvyYCjk(previousSize$iv2);
                                                        return;
                                                    default:
                                                        mascotPose = mascotPose;
                                                        beat = beat;
                                                        previousSize$iv2 = previousSize$iv3;
                                                        mascotPlay6 = mascotPlay6;
                                                        MascotsKt.extras($this$Canvas, mascotPose, mascotPlay6, beat);
                                                        $this$withTransform_u24lambda_u246$iv.getCanvas().restore();
                                                        $this$withTransform_u24lambda_u246$iv.setSize-uvyYCjk(previousSize$iv2);
                                                        return;
                                                }
                                            }
                                            try {
                                                if (MascotsKt.MascotFace$lambda$16(mutableState)) {
                                                    z5 = true;
                                                } else {
                                                    z5 = false;
                                                }
                                                shut = z5;
                                                try {
                                                    switch (WhenMappings.$EnumSwitchMapping$2[mascotKind.ordinal()]) {
                                                        case 1:
                                                            previousSize$iv2 = previousSize$iv3;
                                                            try {
                                                                mascotPlay6 = mascotPlay6;
                                                                mascotPose = mascotPose;
                                                                beat = beat;
                                                                try {
                                                                    MascotsKt.drawDino($this$Canvas, mascotPose, shut, MascotsKt.MascotFace$lambda$9(state3), arm2, gazeX2, gazeY, beat);
                                                                    try {
                                                                        MascotsKt.extras($this$Canvas, mascotPose, mascotPlay6, beat);
                                                                        $this$withTransform_u24lambda_u246$iv.getCanvas().restore();
                                                                        $this$withTransform_u24lambda_u246$iv.setSize-uvyYCjk(previousSize$iv2);
                                                                        return;
                                                                    } catch (Throwable th) {
                                                                        th = th;
                                                                        previousSize$iv = previousSize$iv2;
                                                                    }
                                                                } catch (Throwable th2) {
                                                                    th = th2;
                                                                    previousSize$iv = previousSize$iv2;
                                                                }
                                                            } catch (Throwable th3) {
                                                                th = th3;
                                                                previousSize$iv = previousSize$iv2;
                                                            }
                                                            break;
                                                        case 2:
                                                            MascotsKt.drawLuna($this$Canvas, mascotPose, shut, MascotsKt.MascotFace$lambda$9(state3), arm2, gazeX2, gazeY);
                                                            MascotsKt.extras($this$Canvas, mascotPose, mascotPlay6, beat);
                                                            $this$withTransform_u24lambda_u246$iv.getCanvas().restore();
                                                            $this$withTransform_u24lambda_u246$iv.setSize-uvyYCjk(previousSize$iv2);
                                                            return;
                                                        case 3:
                                                            try {
                                                                MascotsKt.drawPanter($this$Canvas, mascotPose, shut, beat, MascotsKt.MascotFace$lambda$9(state3), arm2, gazeX2, gazeY);
                                                                MascotsKt.extras($this$Canvas, mascotPose, mascotPlay6, beat);
                                                                $this$withTransform_u24lambda_u246$iv.getCanvas().restore();
                                                                $this$withTransform_u24lambda_u246$iv.setSize-uvyYCjk(previousSize$iv2);
                                                                return;
                                                            } catch (Throwable th4) {
                                                                th = th4;
                                                                previousSize$iv = previousSize$iv3;
                                                            }
                                                            break;
                                                        case 4:
                                                            MascotsKt.drawAtlas($this$Canvas, mascotPose, MascotsKt.MascotFace$lambda$13(state4), MascotsKt.MascotFace$lambda$14(state5));
                                                            mascotPose = mascotPose;
                                                            beat = beat;
                                                            previousSize$iv2 = previousSize$iv3;
                                                            mascotPlay6 = mascotPlay6;
                                                            MascotsKt.extras($this$Canvas, mascotPose, mascotPlay6, beat);
                                                            $this$withTransform_u24lambda_u246$iv.getCanvas().restore();
                                                            $this$withTransform_u24lambda_u246$iv.setSize-uvyYCjk(previousSize$iv2);
                                                            return;
                                                        case 5:
                                                            mascotPose = mascotPose;
                                                            beat = beat;
                                                            previousSize$iv2 = previousSize$iv3;
                                                            mascotPlay6 = mascotPlay6;
                                                            MascotsKt.extras($this$Canvas, mascotPose, mascotPlay6, beat);
                                                            $this$withTransform_u24lambda_u246$iv.getCanvas().restore();
                                                            $this$withTransform_u24lambda_u246$iv.setSize-uvyYCjk(previousSize$iv2);
                                                            return;
                                                        default:
                                                            mascotPose = mascotPose;
                                                            beat = beat;
                                                            previousSize$iv2 = previousSize$iv3;
                                                            mascotPlay6 = mascotPlay6;
                                                            MascotsKt.extras($this$Canvas, mascotPose, mascotPlay6, beat);
                                                            $this$withTransform_u24lambda_u246$iv.getCanvas().restore();
                                                            $this$withTransform_u24lambda_u246$iv.setSize-uvyYCjk(previousSize$iv2);
                                                            return;
                                                    }
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    previousSize$iv = previousSize$iv2;
                                                }
                                            } catch (Throwable th6) {
                                                th = th6;
                                                previousSize$iv = previousSize$iv3;
                                            }
                                        } catch (Throwable th7) {
                                            th = th7;
                                            previousSize$iv = previousSize$iv3;
                                        }
                                    } catch (Throwable th8) {
                                        th = th8;
                                        previousSize$iv = previousSize$iv3;
                                    }
                                } catch (Throwable th9) {
                                    th = th9;
                                    previousSize$iv = previousSize$iv3;
                                }
                            } catch (Throwable th10) {
                                th = th10;
                                previousSize$iv = previousSize$iv3;
                            }
                        } catch (Throwable th11) {
                            th = th11;
                            previousSize$iv = previousSize$iv3;
                        }
                        $this$withTransform_u24lambda_u246$iv.getCanvas().restore();
                        $this$withTransform_u24lambda_u246$iv.setSize-uvyYCjk(previousSize$iv);
                        throw th;
                    }
                };
                $composer3.updateRememberedValue(value$iv6);
            }
            $composer3.endReplaceGroup();
            $composer2 = $composer3;
            CanvasKt.Canvas(faceMod, (Function1) value$iv6, $composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup3 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup3 != null) {
            final Modifier modifier6 = modifier3;
            final float f5 = voice2;
            final MascotPlay mascotPlay5 = play2;
            final Function0<Unit> function5 = function2;
            final boolean z5 = busy2;
            scopeUpdateScopeEndRestartGroup3.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.dino.prueba.MascotsKt.MascotFace.9
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer, int i7) {
                    MascotsKt.MascotFace(kind, pose, modifier6, f5, mascotPlay5, function5, z5, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1), i);
                }
            });
        }
    }

    private static final float MascotFace$lambda$8(State<Float> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float MascotFace$lambda$9(State<Float> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float MascotFace$lambda$10(State<Float> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float MascotFace$lambda$11(State<Float> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float MascotFace$lambda$12(State<Float> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float MascotFace$lambda$13(State<Float> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float MascotFace$lambda$14(State<Float> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean MascotFace$lambda$16(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MascotFace$lambda$17(MutableState<Boolean> mutableState, boolean value) {
        Object value$iv = Boolean.valueOf(value);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float MascotFace$lambda$19(MutableFloatState $clock$delegate) {
        FloatState $this$getValue$iv = (FloatState) $clock$delegate;
        return $this$getValue$iv.getFloatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float absSin(float value) {
        return Math.abs((float) Math.sin(value));
    }

    /* JADX INFO: renamed from: mouth-ulV41r8, reason: not valid java name */
    private static final void m259mouthulV41r8(DrawScope $this$mouth_u2dulV41r8, MascotPose pose, float cy, float open, long lip, long tongue, Function1<? super DrawScope, Unit> function1) {
        switch (WhenMappings.$EnumSwitchMapping$0[pose.ordinal()]) {
            case 1:
            case 4:
                DrawScope.drawOval-n-J9OG0$default($this$mouth_u2dulV41r8, lip, OffsetKt.Offset(114.0f, cy - 6.0f), androidx.compose.ui.geometry.SizeKt.Size(12.0f, 12.0f), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
                DrawScope.drawOval-n-J9OG0$default($this$mouth_u2dulV41r8, Color.copy-wmQWz5c$default(tongue, 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), OffsetKt.Offset(116.5f, cy + 1.0f), androidx.compose.ui.geometry.SizeKt.Size(7.0f, 3.5f), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
                break;
            case 2:
            case 6:
                Path line = AndroidPath_androidKt.Path();
                line.moveTo(110.0f, cy - 1.0f);
                line.quadraticBezierTo(120.0f, 5.0f + cy, 130.0f, cy - 1.0f);
                DrawScope.drawPath-LG529CI$default($this$mouth_u2dulV41r8, line, lip, 0.0f, new Stroke(3.0f, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), 0, (PathEffect) null, 26, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
                break;
            case 3:
                float h = 4.0f + (RangesKt.coerceIn(open, 0.0f, 1.0f) * 15.0f);
                float w = (RangesKt.coerceIn(open, 0.0f, 1.0f) * 5.0f) + 15.0f;
                DrawScope.drawOval-n-J9OG0$default($this$mouth_u2dulV41r8, lip, OffsetKt.Offset(120.0f - (w / 2.0f), cy - (h / 2.0f)), androidx.compose.ui.geometry.SizeKt.Size(w, h), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
                if (h > 8.0f) {
                    DrawScope.drawOval-n-J9OG0$default($this$mouth_u2dulV41r8, tongue, OffsetKt.Offset(120.0f - (0.3f * w), ((h / 2.0f) + cy) - 5.5f), androidx.compose.ui.geometry.SizeKt.Size(0.6f * w, 5.0f), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
                }
                break;
            case 5:
                Path wave = AndroidPath_androidKt.Path();
                wave.moveTo(109.0f, cy);
                wave.quadraticBezierTo(114.5f, cy - 4.0f, 120.0f, cy);
                wave.quadraticBezierTo(125.5f, 4.0f + cy, 131.0f, cy);
                DrawScope.drawPath-LG529CI$default($this$mouth_u2dulV41r8, wave, lip, 0.0f, new Stroke(3.0f, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), 0, (PathEffect) null, 26, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
                break;
            case 7:
                DrawScope.drawOval-n-J9OG0$default($this$mouth_u2dulV41r8, lip, OffsetKt.Offset(113.0f, cy - 5.0f), androidx.compose.ui.geometry.SizeKt.Size(14.0f, 10.0f), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
                break;
            case 8:
                DrawScope.drawOval-n-J9OG0$default($this$mouth_u2dulV41r8, lip, OffsetKt.Offset(116.0f, cy - 3.0f), androidx.compose.ui.geometry.SizeKt.Size(8.0f, 6.4f), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
                break;
            case 9:
                function1.invoke($this$mouth_u2dulV41r8);
                break;
            default:
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float gazeOf(MascotPose pose) {
        switch (WhenMappings.$EnumSwitchMapping$0[pose.ordinal()]) {
            case 2:
            case 7:
                return 2.0f;
            case 3:
            case 4:
            default:
                return 0.0f;
            case 5:
                return -4.0f;
            case 6:
                return -1.5f;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void drawDino(DrawScope $this$drawDino, MascotPose pose, boolean blink, float open, float arm, float gazeX, float gazeY, float beat) throws Throwable {
        float f;
        long previousSize$iv$iv;
        DrawContext $this$withTransform_u24lambda_u246$iv$iv;
        long ink = ColorKt.Color(4283406940L);
        long spikeInk = ColorKt.Color(4292442154L);
        switch (WhenMappings.$EnumSwitchMapping$0[pose.ordinal()]) {
            case 1:
            case 4:
                f = 18.0f;
                break;
            case 2:
                f = 22.0f;
                break;
            case 3:
                f = 7.0f;
                break;
            default:
                f = 1.7f;
                break;
        }
        float tailSpeed = f;
        float tail = ((float) Math.sin(beat * tailSpeed)) * ((pose == MascotPose.Idle || pose == MascotPose.Talking) ? 6.0f : 12.0f);
        long pivot$iv = OffsetKt.Offset(150.0f, 214.0f);
        DrawContext $this$withTransform_u24lambda_u246$iv$iv2 = $this$drawDino.getDrawContext();
        long previousSize$iv$iv2 = $this$withTransform_u24lambda_u246$iv$iv2.getSize-NH-jbRc();
        $this$withTransform_u24lambda_u246$iv$iv2.getCanvas().save();
        try {
            DrawTransform $this$rotate_Rg1IO4c_u24lambda_u240$iv = $this$withTransform_u24lambda_u246$iv$iv2.getTransform();
            $this$rotate_Rg1IO4c_u24lambda_u240$iv.rotate-Uv8p0NA(tail, pivot$iv);
            Object[] $this$forEach$iv = dinoTailSpikes;
            for (Object element$iv : $this$forEach$iv) {
                try {
                    float[] it = (float[]) element$iv;
                    m262plateMcns07U($this$drawDino, spike, it[0], it[1], it[2] + 90.0f, it[3], spikeColors, spikeInk, 1.4f);
                } catch (Throwable th) {
                    th = th;
                    previousSize$iv$iv = previousSize$iv$iv2;
                    $this$withTransform_u24lambda_u246$iv$iv = $this$withTransform_u24lambda_u246$iv$iv2;
                    $this$withTransform_u24lambda_u246$iv$iv.getCanvas().restore();
                    $this$withTransform_u24lambda_u246$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
                    throw th;
                }
            }
            try {
                m258fillStrokehftG7rw($this$drawDino, dinoTail, skinDino, 0.4f, 0.3f, ink, 2.4f);
                DrawScope.drawPath-LG529CI$default($this$drawDino, svg("M160 222 C190 224 214 218 228 210"), Color.copy-wmQWz5c$default(ColorKt.Color(4294173880L), 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, new Stroke(5.0f, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), 0, (PathEffect) null, 26, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
                $this$withTransform_u24lambda_u246$iv$iv2.getCanvas().restore();
                $this$withTransform_u24lambda_u246$iv$iv2.setSize-uvyYCjk(previousSize$iv$iv2);
                Object[] $this$forEach$iv2 = dinoBack;
                for (Object element$iv2 : $this$forEach$iv2) {
                    float[] it2 = (float[]) element$iv2;
                    m262plateMcns07U($this$drawDino, spike, it2[0], it2[1], it2[2] + 90.0f, it2[3], spikeColors, spikeInk, 1.4f);
                }
                Object[] $this$forEachIndexed$iv = dinoCrest;
                int index$iv = 0;
                int length = $this$forEachIndexed$iv.length;
                int i = 0;
                while (i < length) {
                    Object item$iv = $this$forEachIndexed$iv[i];
                    int index$iv2 = index$iv + 1;
                    float[] item = (float[]) item$iv;
                    int index = index$iv;
                    m262plateMcns07U($this$drawDino, crest, item[0], item[1], item[2], item[3], index == 2 ? crestColors : spikeColors, spikeInk, 1.3f);
                    i++;
                    index$iv = index$iv2;
                }
                m258fillStrokehftG7rw($this$drawDino, dinoBody, skinDino, 0.4f, 0.3f, ink, 2.4f);
                DrawScope.drawOval-n-J9OG0$default($this$drawDino, ColorKt.Color(4294700484L), OffsetKt.Offset(85.0f, 181.0f), androidx.compose.ui.geometry.SizeKt.Size(66.0f, 54.0f), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
                m261ovalStrokeb2xZFOE($this$drawDino, 90.0f, 236.0f, 20.0f, 12.0f, ColorKt.Color(4288402843L), ink, 2.4f);
                m261ovalStrokeb2xZFOE($this$drawDino, 146.0f, 236.0f, 20.0f, 12.0f, ColorKt.Color(4288402843L), ink, 2.4f);
                for (Object element$iv3 : CollectionsKt.listOf(new Float[]{Float.valueOf(80.0f), Float.valueOf(89.0f), Float.valueOf(98.0f), Float.valueOf(136.0f), Float.valueOf(145.0f), Float.valueOf(154.0f)})) {
                    float toe = ((Number) element$iv3).floatValue();
                    DrawScope.drawOval-n-J9OG0$default($this$drawDino, ColorKt.Color(4294964960L), OffsetKt.Offset(toe - 3.4f, 240.4f), androidx.compose.ui.geometry.SizeKt.Size(6.8f, 5.2f), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
                }
                m261ovalStrokeb2xZFOE($this$drawDino, 72.0f, 198.0f - arm, 10.0f, 16.0f, ColorKt.Color(4289125284L), ink, 2.4f);
                m258fillStrokehftG7rw($this$drawDino, dinoHead, skinDino, 0.4f, 0.3f, ink, 2.4f);
                DrawScope.drawOval-n-J9OG0$default($this$drawDino, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), OffsetKt.Offset(66.0f, 71.0f), androidx.compose.ui.geometry.SizeKt.Size(44.0f, 18.0f), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
                m257cheekkKL39v8($this$drawDino, 72.0f, 148.0f, 13.0f, 8.0f, Color.copy-wmQWz5c$default(ColorKt.Color(4294939784L), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null));
                m257cheekkKL39v8($this$drawDino, 168.0f, 148.0f, 13.0f, 8.0f, Color.copy-wmQWz5c$default(ColorKt.Color(4294939784L), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null));
                float eyeTall = (pose == MascotPose.Listening || pose == MascotPose.Alert) ? 18.5f : 17.0f;
                if (pose == MascotPose.Sleepy) {
                    m264sleepEyeg2O1Hgs($this$drawDino, 94.0f, 124.0f, ColorKt.Color(4281015572L));
                    m264sleepEyeg2O1Hgs($this$drawDino, 146.0f, 124.0f, ColorKt.Color(4281015572L));
                } else {
                    m263roundEyeXfLwLrM($this$drawDino, gazeX + 94.0f, gazeY + 124.0f, blink, 15.0f, eyeTall, ColorKt.Color(4280947720L), ColorKt.Color(4290274335L), 5.4f);
                    m263roundEyeXfLwLrM($this$drawDino, gazeX + 146.0f, gazeY + 124.0f, blink, 15.0f, eyeTall, ColorKt.Color(4280947720L), ColorKt.Color(4290274335L), 5.4f);
                }
                m259mouthulV41r8($this$drawDino, pose, 150.0f, open, ColorKt.Color(4286198820L), ColorKt.Color(4294938502L), new Function1<DrawScope, Unit>() { // from class: com.dino.prueba.MascotsKt.drawDino.5
                    public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                        invoke((DrawScope) p1);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(DrawScope $this$mouth) {
                        Intrinsics.checkNotNullParameter($this$mouth, "$this$mouth");
                        DrawScope.drawPath-LG529CI$default($this$mouth, MascotsKt.dinoSmile, ColorKt.Color(4286198820L), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 60, (Object) null);
                        DrawScope.drawOval-n-J9OG0$default($this$mouth, ColorKt.Color(4294938502L), OffsetKt.Offset(114.0f, 151.5f), androidx.compose.ui.geometry.SizeKt.Size(12.0f, 7.0f), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
                    }
                });
                m261ovalStrokeb2xZFOE($this$drawDino, 164.0f, arm + 198.0f, 10.0f, 16.0f, ColorKt.Color(4289125284L), ink, 2.4f);
            } catch (Throwable th2) {
                th = th2;
                previousSize$iv$iv = previousSize$iv$iv2;
                $this$withTransform_u24lambda_u246$iv$iv = $this$withTransform_u24lambda_u246$iv$iv2;
                $this$withTransform_u24lambda_u246$iv$iv.getCanvas().restore();
                $this$withTransform_u24lambda_u246$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            previousSize$iv$iv = previousSize$iv$iv2;
            $this$withTransform_u24lambda_u246$iv$iv = $this$withTransform_u24lambda_u246$iv$iv2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void drawLuna(DrawScope $this$drawLuna, MascotPose pose, boolean blink, float open, float arm, float gazeX, float gazeY) throws Throwable {
        long ink = ColorKt.Color(4287404228L);
        DrawScope.drawOval-n-J9OG0$default($this$drawLuna, Color.copy-wmQWz5c$default(ColorKt.Color(4292863999L), 0.55f, 0.0f, 0.0f, 0.0f, 14, (Object) null), OffsetKt.Offset(90.0f, 43.0f), androidx.compose.ui.geometry.SizeKt.Size(60.0f, 14.0f), 0.0f, new Stroke(2.6f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 104, (Object) null);
        DrawScope.drawPath-LG529CI$default($this$drawLuna, lunaStem, ColorKt.Color(4291087590L), 0.0f, new Stroke(4.0f, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), 0, (PathEffect) null, 26, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
        DrawScope.drawCircle-VaOC9Bg$default($this$drawLuna, Color.copy-wmQWz5c$default(ColorKt.Color(4294956684L), 0.45f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 18.0f, OffsetKt.Offset(120.0f, 32.0f), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
        Path $this$drawLuna_u24lambda_u2432 = AndroidPath_androidKt.Path();
        Path.addOval$default($this$drawLuna_u24lambda_u2432, new Rect(107.0f, 19.0f, 133.0f, 45.0f), (Path.Direction) null, 2, (Object) null);
        Path $this$drawLuna_u24lambda_u2433 = AndroidPath_androidKt.Path();
        Path.addOval$default($this$drawLuna_u24lambda_u2433, new Rect(116.0f, 16.0f, 138.0f, 38.0f), (Path.Direction) null, 2, (Object) null);
        Path crescent = AndroidPath_androidKt.Path();
        crescent.op-N5in7k0($this$drawLuna_u24lambda_u2432, $this$drawLuna_u24lambda_u2433, PathOperation.Companion.getDifference-b3I0S0c());
        DrawScope.drawPath-GBMwjPU$default($this$drawLuna, crescent, Brush.Companion.radialGradient-P_Vx-Ks$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4294966248L)), Color.box-impl(ColorKt.Color(4294953322L))}), OffsetKt.Offset(116.0f, 26.0f), 18.0f, 0, 8, (Object) null), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 60, (Object) null);
        m261ovalStrokeb2xZFOE($this$drawLuna, 94.0f, 219.0f, 17.0f, 10.0f, ColorKt.Color(4292073964L), ink, 2.0f);
        m261ovalStrokeb2xZFOE($this$drawLuna, 146.0f, 219.0f, 17.0f, 10.0f, ColorKt.Color(4292073964L), ink, 2.0f);
        m258fillStrokehftG7rw($this$drawLuna, lunaBody, skinLuna, 0.4f, 0.32f, ink, 2.0f);
        DrawScope.drawPath-LG529CI$default($this$drawLuna, lunaMareA, Color.copy-wmQWz5c$default(ColorKt.Color(4291021796L), 0.55f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 60, (Object) null);
        DrawScope.drawPath-LG529CI$default($this$drawLuna, lunaMareB, Color.copy-wmQWz5c$default(ColorKt.Color(4291021796L), 0.55f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 60, (Object) null);
        crater($this$drawLuna, 162.0f, 98.0f, 9.0f);
        crater($this$drawLuna, 182.0f, 132.0f, 6.0f);
        crater($this$drawLuna, 64.0f, 188.0f, 7.0f);
        crater($this$drawLuna, 98.0f, 204.0f, 5.0f);
        crater($this$drawLuna, 140.0f, 80.0f, 4.5f);
        crater($this$drawLuna, 186.0f, 168.0f, 4.0f);
        DrawScope.drawOval-n-J9OG0$default($this$drawLuna, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), OffsetKt.Offset(72.0f, 86.0f), androidx.compose.ui.geometry.SizeKt.Size(40.0f, 20.0f), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
        m257cheekkKL39v8($this$drawLuna, 80.0f, 166.0f, 12.0f, 7.0f, Color.copy-wmQWz5c$default(ColorKt.Color(4294941358L), 0.55f, 0.0f, 0.0f, 0.0f, 14, (Object) null));
        m257cheekkKL39v8($this$drawLuna, 160.0f, 166.0f, 12.0f, 7.0f, Color.copy-wmQWz5c$default(ColorKt.Color(4294941358L), 0.55f, 0.0f, 0.0f, 0.0f, 14, (Object) null));
        float eyeTall = (pose == MascotPose.Listening || pose == MascotPose.Alert) ? 17.5f : 16.0f;
        if (pose == MascotPose.Sleepy) {
            m264sleepEyeg2O1Hgs($this$drawLuna, 98.0f, 142.0f, ColorKt.Color(4280034128L));
            m264sleepEyeg2O1Hgs($this$drawLuna, 142.0f, 142.0f, ColorKt.Color(4280034128L));
        } else {
            m263roundEyeXfLwLrM($this$drawLuna, gazeX + 98.0f, gazeY + 142.0f, blink, 14.0f, eyeTall, ColorKt.Color(4279507780L), ColorKt.Color(4282209960L), 5.6f);
            m263roundEyeXfLwLrM($this$drawLuna, gazeX + 142.0f, gazeY + 142.0f, blink, 14.0f, eyeTall, ColorKt.Color(4279507780L), ColorKt.Color(4282209960L), 5.6f);
        }
        m259mouthulV41r8($this$drawLuna, pose, 174.0f, open, ColorKt.Color(4283051863L), ColorKt.Color(4294938524L), new Function1<DrawScope, Unit>() { // from class: com.dino.prueba.MascotsKt.drawLuna.1
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                invoke((DrawScope) p1);
                return Unit.INSTANCE;
            }

            public final void invoke(DrawScope $this$mouth) {
                Intrinsics.checkNotNullParameter($this$mouth, "$this$mouth");
                DrawScope.drawPath-LG529CI$default($this$mouth, MascotsKt.lunaSmile, ColorKt.Color(4283051863L), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 60, (Object) null);
                DrawScope.drawOval-n-J9OG0$default($this$mouth, ColorKt.Color(4294938524L), OffsetKt.Offset(114.5f, 173.8f), androidx.compose.ui.geometry.SizeKt.Size(11.0f, 6.4f), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
            }
        });
        m261ovalStrokeb2xZFOE($this$drawLuna, 56.0f, 170.0f - arm, 10.0f, 15.0f, ColorKt.Color(4293520888L), ink, 2.0f);
        m261ovalStrokeb2xZFOE($this$drawLuna, 184.0f, arm + 170.0f, 10.0f, 15.0f, ColorKt.Color(4293520888L), ink, 2.0f);
        DrawScope.drawPath-LG529CI$default($this$drawLuna, lunaHalo, ColorKt.Color(4292863999L), 0.0f, new Stroke(2.6f, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), 0, (PathEffect) null, 26, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void drawPanter(DrawScope $this$drawPanter, MascotPose pose, boolean blink, float beat, float open, float arm, float gazeX, float gazeY) throws Throwable {
        float f;
        float top$iv;
        long ink = ColorKt.Color(4284174182L);
        float f2 = 12.0f;
        switch (WhenMappings.$EnumSwitchMapping$0[pose.ordinal()]) {
            case 1:
            case 4:
                f = 12.0f;
                break;
            case 2:
                f = 16.0f;
                break;
            case 3:
            default:
                f = 1.6f;
                break;
        }
        float tailSpeed = f;
        float fSin = (float) Math.sin(beat * tailSpeed);
        if (pose != MascotPose.Alert && pose != MascotPose.Listening && pose != MascotPose.Working) {
            f2 = 8.0f;
        }
        float shift = fSin * f2;
        $this$drawPanter.getDrawContext().getTransform().translate(shift, 0.0f);
        try {
            top$iv = 0.0f;
            try {
                DrawScope.drawPath-LG529CI$default($this$drawPanter, panterTail, ink, 0.0f, new Stroke(18.0f, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), 0, (PathEffect) null, 26, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
                DrawScope.drawPath-LG529CI$default($this$drawPanter, panterTail, ColorKt.Color(4280623403L), 0.0f, new Stroke(13.5f, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), 0, (PathEffect) null, 26, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
                $this$drawPanter.getDrawContext().getTransform().translate(-shift, -0.0f);
                m258fillStrokehftG7rw($this$drawPanter, circlePath(64.0f, 68.0f, 25.0f), skinPanter, 0.38f, 0.28f, ink, 2.2f);
                DrawScope.drawCircle-VaOC9Bg$default($this$drawPanter, ColorKt.Color(4294090926L), 14.5f, OffsetKt.Offset(67.0f, 71.0f), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
                m258fillStrokehftG7rw($this$drawPanter, circlePath(176.0f, 68.0f, 25.0f), skinPanter, 0.38f, 0.28f, ink, 2.2f);
                DrawScope.drawCircle-VaOC9Bg$default($this$drawPanter, ColorKt.Color(4294090926L), 14.5f, OffsetKt.Offset(173.0f, 71.0f), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
                m258fillStrokehftG7rw($this$drawPanter, panterBody, skinPanter, 0.38f, 0.28f, ink, 2.2f);
                m261ovalStrokeb2xZFOE($this$drawPanter, 80.0f, 222.0f, 20.0f, 17.0f, ColorKt.Color(4281017905L), ink, 2.2f);
                m261ovalStrokeb2xZFOE($this$drawPanter, 160.0f, 222.0f, 20.0f, 17.0f, ColorKt.Color(4281017905L), ink, 2.2f);
                m261ovalStrokeb2xZFOE($this$drawPanter, 104.0f, 208.0f - (0.4f * arm), 11.0f, 24.0f, ColorKt.Color(4281017905L), ink, 2.2f);
                m261ovalStrokeb2xZFOE($this$drawPanter, 102.0f, 236.0f, 14.0f, 9.0f, ColorKt.Color(4281017905L), ink, 2.2f);
                m261ovalStrokeb2xZFOE($this$drawPanter, 138.0f, 236.0f, 14.0f, 9.0f, ColorKt.Color(4281017905L), ink, 2.2f);
                m258fillStrokehftG7rw($this$drawPanter, panterHead, skinPanter, 0.38f, 0.28f, ink, 2.2f);
                DrawScope.drawPath-LG529CI$default($this$drawPanter, panterTuft, ink, 0.0f, new Stroke(2.2f, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), StrokeJoin.Companion.getRound-LxFBmk8(), (PathEffect) null, 18, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
                DrawScope.drawOval-n-J9OG0$default($this$drawPanter, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), OffsetKt.Offset(64.0f, 67.0f), androidx.compose.ui.geometry.SizeKt.Size(44.0f, 18.0f), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
                DrawScope.drawPath-LG529CI$default($this$drawPanter, panterBrowL, ColorKt.Color(4285358200L), 0.0f, new Stroke(2.4f, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), 0, (PathEffect) null, 26, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
                DrawScope.drawPath-LG529CI$default($this$drawPanter, panterBrowR, ColorKt.Color(4285358200L), 0.0f, new Stroke(2.4f, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), 0, (PathEffect) null, 26, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
                m257cheekkKL39v8($this$drawPanter, 70.0f, 139.0f, 14.0f, 8.5f, Color.copy-wmQWz5c$default(ColorKt.Color(4294935959L), 0.55f, 0.0f, 0.0f, 0.0f, 14, (Object) null));
                m257cheekkKL39v8($this$drawPanter, 170.0f, 139.0f, 14.0f, 8.5f, Color.copy-wmQWz5c$default(ColorKt.Color(4294935959L), 0.55f, 0.0f, 0.0f, 0.0f, 14, (Object) null));
                if (pose == MascotPose.Sleepy) {
                    m264sleepEyeg2O1Hgs($this$drawPanter, 94.0f, 116.0f, ColorKt.Color(4293974208L));
                    m264sleepEyeg2O1Hgs($this$drawPanter, 146.0f, 116.0f, ColorKt.Color(4293974208L));
                } else {
                    catEye($this$drawPanter, gazeX + 94.0f, gazeY + 116.0f, blink);
                    catEye($this$drawPanter, gazeX + 146.0f, gazeY + 116.0f, blink);
                }
                DrawScope.drawPath-LG529CI$default($this$drawPanter, panterNose, ColorKt.Color(4293954204L), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 60, (Object) null);
                m259mouthulV41r8($this$drawPanter, pose, 143.0f, open, ColorKt.Color(4291056754L), ColorKt.Color(4293954204L), new Function1<DrawScope, Unit>() { // from class: com.dino.prueba.MascotsKt.drawPanter.2
                    public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                        invoke((DrawScope) p1);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(DrawScope $this$mouth) {
                        Intrinsics.checkNotNullParameter($this$mouth, "$this$mouth");
                        DrawScope.drawPath-LG529CI$default($this$mouth, MascotsKt.panterMouth, ColorKt.Color(4293376452L), 0.0f, new Stroke(2.6f, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), 0, (PathEffect) null, 26, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
                    }
                });
                DrawScope.drawPath-LG529CI$default($this$drawPanter, panterCollar, ColorKt.Color(4283118704L), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 60, (Object) null);
                DrawScope.drawPath-LG529CI$default($this$drawPanter, panterCollar, ColorKt.Color(4281147205L), 0.0f, new Stroke(1.5f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
                DrawScope.drawCircle-VaOC9Bg$default($this$drawPanter, ColorKt.Color(4294231898L), 3.0f, OffsetKt.Offset(120.0f, 180.0f), 0.0f, new Stroke(2.0f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 104, (Object) null);
                Path charm = AndroidPath_androidKt.Path();
                Path.addOval$default(charm, new Rect(110.0f, 182.0f, 130.0f, 202.0f), (Path.Direction) null, 2, (Object) null);
                Path $this$drawPanter_u24lambda_u2437 = AndroidPath_androidKt.Path();
                Path.addOval$default($this$drawPanter_u24lambda_u2437, new Rect(117.5f, 178.5f, 134.5f, 195.5f), (Path.Direction) null, 2, (Object) null);
                Path $this$drawPanter_u24lambda_u2438 = AndroidPath_androidKt.Path();
                $this$drawPanter_u24lambda_u2438.op-N5in7k0(charm, $this$drawPanter_u24lambda_u2437, PathOperation.Companion.getDifference-b3I0S0c());
                DrawScope.drawPath-GBMwjPU$default($this$drawPanter, $this$drawPanter_u24lambda_u2438, Brush.Companion.radialGradient-P_Vx-Ks$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4294966248L)), Color.box-impl(ColorKt.Color(4294953322L))}), OffsetKt.Offset(116.0f, 188.0f), 14.0f, 0, 8, (Object) null), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 60, (Object) null);
                m261ovalStrokeb2xZFOE($this$drawPanter, 136.0f, (0.4f * arm) + 208.0f, 11.0f, 24.0f, ColorKt.Color(4281017905L), ink, 2.2f);
            } catch (Throwable th) {
                th = th;
                $this$drawPanter.getDrawContext().getTransform().translate(-shift, -top$iv);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            top$iv = 0.0f;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void drawAtlas(DrawScope $this$drawAtlas, MascotPose pose, float spin, float pulse) throws Throwable {
        long previousSize$iv$iv;
        DrawContext $this$withTransform_u24lambda_u246$iv$iv;
        long previousSize$iv$iv2;
        DrawContext $this$withTransform_u24lambda_u246$iv$iv2;
        long core = pose == MascotPose.Working ? ColorKt.Color(4286573055L) : ColorKt.Color(4294941244L);
        DrawScope.drawCircle-VaOC9Bg$default($this$drawAtlas, Color.copy-wmQWz5c$default(core, 0.18f, 0.0f, 0.0f, 0.0f, 14, (Object) null), pulse * 78.0f, OffsetKt.Offset(120.0f, 130.0f), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
        long pivot$iv = OffsetKt.Offset(120.0f, 130.0f);
        DrawContext $this$withTransform_u24lambda_u246$iv$iv3 = $this$drawAtlas.getDrawContext();
        long previousSize$iv$iv3 = $this$withTransform_u24lambda_u246$iv$iv3.getSize-NH-jbRc();
        $this$withTransform_u24lambda_u246$iv$iv3.getCanvas().save();
        try {
            DrawTransform $this$rotate_Rg1IO4c_u24lambda_u240$iv = $this$withTransform_u24lambda_u246$iv$iv3.getTransform();
            $this$rotate_Rg1IO4c_u24lambda_u240$iv.rotate-Uv8p0NA(spin, pivot$iv);
            previousSize$iv$iv = previousSize$iv$iv3;
            try {
                DrawScope.drawArc-yD3GUKo$default($this$drawAtlas, ColorKt.Color(4294955168L), 20.0f, 220.0f, false, OffsetKt.Offset(58.0f, 68.0f), androidx.compose.ui.geometry.SizeKt.Size(124.0f, 124.0f), 0.0f, new Stroke(3.0f, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), 0, (PathEffect) null, 26, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 832, (Object) null);
                $this$withTransform_u24lambda_u246$iv$iv3.getCanvas().restore();
                $this$withTransform_u24lambda_u246$iv$iv3.setSize-uvyYCjk(previousSize$iv$iv);
                float degrees$iv = (-spin) * 0.6f;
                long pivot$iv2 = OffsetKt.Offset(120.0f, 130.0f);
                DrawContext $this$withTransform_u24lambda_u246$iv$iv4 = $this$drawAtlas.getDrawContext();
                long previousSize$iv$iv4 = $this$withTransform_u24lambda_u246$iv$iv4.getSize-NH-jbRc();
                $this$withTransform_u24lambda_u246$iv$iv4.getCanvas().save();
                try {
                    DrawTransform $this$rotate_Rg1IO4c_u24lambda_u240$iv2 = $this$withTransform_u24lambda_u246$iv$iv4.getTransform();
                    $this$rotate_Rg1IO4c_u24lambda_u240$iv2.rotate-Uv8p0NA(degrees$iv, pivot$iv2);
                    previousSize$iv$iv2 = previousSize$iv$iv4;
                    $this$withTransform_u24lambda_u246$iv$iv2 = $this$withTransform_u24lambda_u246$iv$iv4;
                    try {
                        DrawScope.drawArc-yD3GUKo$default($this$drawAtlas, ColorKt.Color(4286573055L), 200.0f, 120.0f, false, OffsetKt.Offset(74.0f, 84.0f), androidx.compose.ui.geometry.SizeKt.Size(92.0f, 92.0f), 0.0f, new Stroke(2.4f, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), 0, (PathEffect) null, 26, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 832, (Object) null);
                        $this$withTransform_u24lambda_u246$iv$iv2.getCanvas().restore();
                        $this$withTransform_u24lambda_u246$iv$iv2.setSize-uvyYCjk(previousSize$iv$iv2);
                        DrawScope.drawCircle-V9BoPsw$default($this$drawAtlas, Brush.Companion.radialGradient-P_Vx-Ks$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4294963684L)), Color.box-impl(core), Color.box-impl(ColorKt.Color(4280947720L))}), OffsetKt.Offset(112.0f, 118.0f), 48.0f, 0, 8, (Object) null), pulse * 42.0f, OffsetKt.Offset(120.0f, 130.0f), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
                        DrawScope.drawCircle-VaOC9Bg$default($this$drawAtlas, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 8.0f, OffsetKt.Offset(108.0f, 118.0f), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
                    } catch (Throwable th) {
                        th = th;
                        $this$withTransform_u24lambda_u246$iv$iv2.getCanvas().restore();
                        $this$withTransform_u24lambda_u246$iv$iv2.setSize-uvyYCjk(previousSize$iv$iv2);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    previousSize$iv$iv2 = previousSize$iv$iv4;
                    $this$withTransform_u24lambda_u246$iv$iv2 = $this$withTransform_u24lambda_u246$iv$iv4;
                }
            } catch (Throwable th3) {
                th = th3;
                $this$withTransform_u24lambda_u246$iv$iv = $this$withTransform_u24lambda_u246$iv$iv3;
                $this$withTransform_u24lambda_u246$iv$iv.getCanvas().restore();
                $this$withTransform_u24lambda_u246$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            previousSize$iv$iv = previousSize$iv$iv3;
            $this$withTransform_u24lambda_u246$iv$iv = $this$withTransform_u24lambda_u246$iv$iv3;
        }
    }

    /* JADX INFO: renamed from: sleepEye-g2O1Hgs, reason: not valid java name */
    private static final void m264sleepEyeg2O1Hgs(DrawScope $this$sleepEye_u2dg2O1Hgs, float x, float y, long ink) {
        Path lid = AndroidPath_androidKt.Path();
        lid.moveTo(x - 12.0f, y);
        lid.quadraticBezierTo(x, 9.0f + y, 12.0f + x, y);
        DrawScope.drawPath-LG529CI$default($this$sleepEye_u2dg2O1Hgs, lid, ink, 0.0f, new Stroke(3.6f, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), 0, (PathEffect) null, 26, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void extras(DrawScope $this$extras, MascotPose pose, MascotPlay play, float beat) {
        if (pose == MascotPose.Talking) {
            float wave = (1.1f * beat) % 1.0f;
            DrawScope.drawArc-yD3GUKo$default($this$extras, Color.copy-wmQWz5c$default(ColorKt.Color(4294941244L), 1.0f - wave, 0.0f, 0.0f, 0.0f, 14, (Object) null), -40.0f, 80.0f, false, OffsetKt.Offset(196.0f, 118.0f), androidx.compose.ui.geometry.SizeKt.Size((wave * 16.0f) + 28.0f, 36.0f), 0.0f, new Stroke(3.0f, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), 0, (PathEffect) null, 26, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 832, (Object) null);
            DrawScope.drawArc-yD3GUKo$default($this$extras, Color.copy-wmQWz5c$default(ColorKt.Color(4294941244L), 1.0f - wave, 0.0f, 0.0f, 0.0f, 14, (Object) null), 140.0f, 80.0f, false, OffsetKt.Offset(16.0f - (wave * 16.0f), 118.0f), androidx.compose.ui.geometry.SizeKt.Size((wave * 16.0f) + 28.0f, 36.0f), 0.0f, new Stroke(3.0f, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), 0, (PathEffect) null, 26, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 832, (Object) null);
        }
        if (pose == MascotPose.Thinking) {
            DrawScope.drawCircle-VaOC9Bg$default($this$extras, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.9f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 4.0f, OffsetKt.Offset(168.0f, 98.0f), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
            DrawScope.drawCircle-VaOC9Bg$default($this$extras, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.9f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 6.5f, OffsetKt.Offset(180.0f, 82.0f), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
            DrawScope.drawCircle-VaOC9Bg$default($this$extras, Color.Companion.getWhite-0d7_KjU(), 13.0f, OffsetKt.Offset(198.0f, 58.0f), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
            DrawScope.drawCircle-VaOC9Bg$default($this$extras, Color.Companion.getWhite-0d7_KjU(), 14.0f, OffsetKt.Offset(213.0f, 52.0f), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
            DrawScope.drawCircle-VaOC9Bg$default($this$extras, Color.Companion.getWhite-0d7_KjU(), 10.0f, OffsetKt.Offset(226.0f, 61.0f), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
            float blinkDot = ((int) (beat * 2.0f)) % 2 == 0 ? 1.0f : 0.35f;
            DrawScope.drawCircle-VaOC9Bg$default($this$extras, Color.copy-wmQWz5c$default(ColorKt.Color(4282003292L), blinkDot, 0.0f, 0.0f, 0.0f, 14, (Object) null), 2.6f, OffsetKt.Offset(202.0f, 61.0f), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
            float f = blinkDot;
            DrawScope.drawCircle-VaOC9Bg$default($this$extras, Color.copy-wmQWz5c$default(ColorKt.Color(4282003292L), f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 2.6f, OffsetKt.Offset(212.0f, 61.0f), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
            DrawScope.drawCircle-VaOC9Bg$default($this$extras, Color.copy-wmQWz5c$default(ColorKt.Color(4282003292L), f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 2.6f, OffsetKt.Offset(222.0f, 61.0f), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
        }
        if (pose == MascotPose.Working) {
            float degrees$iv = beat * 80.0f;
            long pivot$iv = OffsetKt.Offset(50.0f, 76.0f);
            DrawContext $this$withTransform_u24lambda_u246$iv$iv = $this$extras.getDrawContext();
            long previousSize$iv$iv = $this$withTransform_u24lambda_u246$iv$iv.getSize-NH-jbRc();
            $this$withTransform_u24lambda_u246$iv$iv.getCanvas().save();
            try {
                DrawTransform $this$rotate_Rg1IO4c_u24lambda_u240$iv = $this$withTransform_u24lambda_u246$iv$iv.getTransform();
                $this$rotate_Rg1IO4c_u24lambda_u240$iv.rotate-Uv8p0NA(degrees$iv, pivot$iv);
                DrawScope.drawCircle-VaOC9Bg$default($this$extras, ColorKt.Color(4294941244L), 12.0f, OffsetKt.Offset(50.0f, 76.0f), 0.0f, new Stroke(3.0f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 104, (Object) null);
                DrawScope.drawCircle-VaOC9Bg$default($this$extras, ColorKt.Color(4294955168L), 3.5f, OffsetKt.Offset(50.0f, 76.0f), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
                $this$withTransform_u24lambda_u246$iv$iv.getCanvas().restore();
                $this$withTransform_u24lambda_u246$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
                float degrees$iv2 = 110.0f * (-beat);
                long pivot$iv2 = OffsetKt.Offset(30.0f, 56.0f);
                DrawContext $this$withTransform_u24lambda_u246$iv$iv2 = $this$extras.getDrawContext();
                long previousSize$iv$iv2 = $this$withTransform_u24lambda_u246$iv$iv2.getSize-NH-jbRc();
                $this$withTransform_u24lambda_u246$iv$iv2.getCanvas().save();
                try {
                    DrawTransform $this$rotate_Rg1IO4c_u24lambda_u240$iv2 = $this$withTransform_u24lambda_u246$iv$iv2.getTransform();
                    $this$rotate_Rg1IO4c_u24lambda_u240$iv2.rotate-Uv8p0NA(degrees$iv2, pivot$iv2);
                    DrawScope.drawCircle-VaOC9Bg$default($this$extras, ColorKt.Color(4294941244L), 7.0f, OffsetKt.Offset(30.0f, 56.0f), 0.0f, new Stroke(2.4f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 104, (Object) null);
                    $this$withTransform_u24lambda_u246$iv$iv2.getCanvas().restore();
                    $this$withTransform_u24lambda_u246$iv$iv2.setSize-uvyYCjk(previousSize$iv$iv2);
                } catch (Throwable th) {
                    $this$withTransform_u24lambda_u246$iv$iv2.getCanvas().restore();
                    $this$withTransform_u24lambda_u246$iv$iv2.setSize-uvyYCjk(previousSize$iv$iv2);
                    throw th;
                }
            } catch (Throwable th2) {
                $this$withTransform_u24lambda_u246$iv$iv.getCanvas().restore();
                $this$withTransform_u24lambda_u246$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
                throw th2;
            }
        }
        if (pose == MascotPose.Writing) {
            DrawScope.drawRoundRect-u-Aw5IA$default($this$extras, ColorKt.Color(4294964968L), OffsetKt.Offset(150.0f, 182.0f), androidx.compose.ui.geometry.SizeKt.Size(56.0f, 42.0f), CornerRadiusKt.CornerRadius(6.0f, 6.0f), (DrawStyle) null, 0.0f, (ColorFilter) null, 0, 240, (Object) null);
            long ink = ColorKt.Color(4286208570L);
            DrawScope.drawLine-NGM6Ib0$default($this$extras, ink, OffsetKt.Offset(159.0f, 194.0f), OffsetKt.Offset(197.0f, 194.0f), 2.0f, 0, (PathEffect) null, 0.0f, (ColorFilter) null, 0, 496, (Object) null);
            DrawScope.drawLine-NGM6Ib0$default($this$extras, ink, OffsetKt.Offset(159.0f, 203.0f), OffsetKt.Offset(197.0f, 203.0f), 2.0f, 0, (PathEffect) null, 0.0f, (ColorFilter) null, 0, 496, (Object) null);
            DrawScope.drawLine-NGM6Ib0$default($this$extras, ink, OffsetKt.Offset(159.0f, 212.0f), OffsetKt.Offset(185.0f, 212.0f), 2.0f, 0, (PathEffect) null, 0.0f, (ColorFilter) null, 0, 496, (Object) null);
            float tip = (((float) Math.sin(beat * 16.0f)) * 4.0f) + 42.0f;
            DrawScope.drawLine-NGM6Ib0$default($this$extras, ColorKt.Color(4294954842L), OffsetKt.Offset(tip + 150.0f, 168.0f), OffsetKt.Offset(158.0f + tip, 186.0f), 4.0f, StrokeCap.Companion.getRound-KaPHkGw(), (PathEffect) null, 0.0f, (ColorFilter) null, 0, 480, (Object) null);
        }
        if (pose == MascotPose.Transcribing) {
            for (int i = 0; i < 5; i++) {
                int index = i;
                float h = (absSin((8.0f * beat) + index) * 20.0f) + 10.0f;
                DrawScope.drawRoundRect-u-Aw5IA$default($this$extras, ColorKt.Color(4294941244L), OffsetKt.Offset((index * 7.0f) + 204.0f, 134.0f - h), androidx.compose.ui.geometry.SizeKt.Size(4.0f, h), CornerRadiusKt.CornerRadius(2.0f, 2.0f), (DrawStyle) null, 0.0f, (ColorFilter) null, 0, 240, (Object) null);
            }
        }
        if (pose == MascotPose.Sleepy) {
            m260notekKL39v8($this$extras, "z", 160.0f, 94.0f - ((beat * 18.0f) % 28.0f), 16.0f, ColorKt.Color(4290299112L));
            m260notekKL39v8($this$extras, "z", 174.0f, 74.0f - (((14.0f * beat) + 8.0f) % 28.0f), 18.0f, ColorKt.Color(4290299112L));
            m260notekKL39v8($this$extras, "Z", 190.0f, 52.0f - (((12.0f * beat) + 16.0f) % 28.0f), 22.0f, ColorKt.Color(4290299112L));
        }
        if (play == MascotPlay.Ball) {
            float it = (0.625f * beat) % 2.0f;
            if (it > 1.0f) {
                it = 2.0f - it;
            }
            float x = (it * 208.0f) + 16.0f;
            float y = 230.0f - (absSin(3.9f * beat) * 150.0f);
            DrawScope.drawCircle-VaOC9Bg$default($this$extras, ColorKt.Color(4292905532L), 15.0f, OffsetKt.Offset(x, y), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
            DrawScope.drawCircle-VaOC9Bg$default($this$extras, Color.Companion.getWhite-0d7_KjU(), 3.0f, OffsetKt.Offset(x, y), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
            DrawScope.drawCircle-VaOC9Bg$default($this$extras, Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.25f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 15.0f, OffsetKt.Offset(x, y), 0.0f, new Stroke(1.5f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 104, (Object) null);
        }
        if (play == MascotPlay.Dance) {
            m260notekKL39v8($this$extras, "♪", 30.0f, 90.0f - ((22.0f * beat) % 36.0f), 26.0f, ColorKt.Color(4294941244L));
            m260notekKL39v8($this$extras, "♫", 196.0f, 70.0f - (((beat * 18.0f) + 10.0f) % 36.0f), 30.0f, ColorKt.Color(4294941244L));
            m260notekKL39v8($this$extras, "♪", 44.0f, 50.0f - (((16.0f * beat) + 18.0f) % 36.0f), 26.0f, ColorKt.Color(4294941244L));
        }
    }

    private static final void spark(DrawScope $this$spark, float x, float y, float beat, float delay) {
        float pulse = (absSin((beat + delay) * 6.0f) * 0.45f) + 0.55f;
        float size = 7.0f * pulse;
        Path path = AndroidPath_androidKt.Path();
        path.moveTo(x, y - size);
        path.quadraticBezierTo(x + 1.5f, y - 1.5f, x + size, y);
        path.quadraticBezierTo(x + 1.5f, y + 1.5f, x, y + size);
        path.quadraticBezierTo(x - 1.5f, y + 1.5f, x - size, y);
        path.quadraticBezierTo(x - 1.5f, y - 1.5f, x, y - size);
        DrawScope.drawPath-LG529CI$default($this$spark, path, Color.copy-wmQWz5c$default(ColorKt.Color(4294959242L), pulse, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 60, (Object) null);
    }

    /* JADX INFO: renamed from: note-kKL39v8, reason: not valid java name */
    private static final void m260notekKL39v8(DrawScope $this$note_u2dkKL39v8, String text, float x, float y, float size, long color) {
        Paint paint = new Paint();
        paint.setColor(ColorKt.toArgb-8_81llA(color));
        paint.setTextSize(size);
        paint.setAntiAlias(true);
        AndroidCanvas_androidKt.getNativeCanvas($this$note_u2dkKL39v8.getDrawContext().getCanvas()).drawText(text, x, y, paint);
    }

    /* JADX INFO: renamed from: fillStroke-hftG7rw, reason: not valid java name */
    private static final void m258fillStrokehftG7rw(DrawScope $this$fillStroke_u2dhftG7rw, Path path, List<Color> list, float cx, float cy, long stroke, float width) {
        Rect box = path.getBounds();
        long center = OffsetKt.Offset(box.getLeft() + (box.getWidth() * cx), box.getTop() + (box.getHeight() * cy));
        float radius = Math.max(box.getWidth(), box.getHeight()) * 0.8f;
        DrawScope.drawPath-GBMwjPU$default($this$fillStroke_u2dhftG7rw, path, Brush.Companion.radialGradient-P_Vx-Ks$default(Brush.Companion, list, center, RangesKt.coerceAtLeast(radius, 1.0f), 0, 8, (Object) null), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 60, (Object) null);
        DrawScope.drawPath-LG529CI$default($this$fillStroke_u2dhftG7rw, path, stroke, 0.0f, new Stroke(width, 0.0f, 0, StrokeJoin.Companion.getRound-LxFBmk8(), (PathEffect) null, 22, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
    }

    /* JADX INFO: renamed from: plate-Mcns07U, reason: not valid java name */
    private static final void m262plateMcns07U(DrawScope $this$plate_u2dMcns07U, Path path, float x, float y, float deg, float size, List<Color> list, long stroke, float width) {
        DrawContext $this$withTransform_u24lambda_u246$iv = $this$plate_u2dMcns07U.getDrawContext();
        long previousSize$iv = $this$withTransform_u24lambda_u246$iv.getSize-NH-jbRc();
        $this$withTransform_u24lambda_u246$iv.getCanvas().save();
        try {
            DrawTransform $this$plate_Mcns07U_u24lambda_u2448 = $this$withTransform_u24lambda_u246$iv.getTransform();
            $this$plate_Mcns07U_u24lambda_u2448.translate(x, y);
            $this$plate_Mcns07U_u24lambda_u2448.rotate-Uv8p0NA(deg, Offset.Companion.getZero-F1C5BW0());
            $this$plate_Mcns07U_u24lambda_u2448.scale-0AR0LA0(size, size, Offset.Companion.getZero-F1C5BW0());
            DrawScope.drawPath-GBMwjPU$default($this$plate_u2dMcns07U, path, Brush.Companion.radialGradient-P_Vx-Ks$default(Brush.Companion, list, OffsetKt.Offset(-4.0f, -8.0f), 28.0f, 0, 8, (Object) null), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 60, (Object) null);
            DrawScope.drawPath-LG529CI$default($this$plate_u2dMcns07U, path, stroke, 0.0f, new Stroke(width, 0.0f, 0, StrokeJoin.Companion.getRound-LxFBmk8(), (PathEffect) null, 22, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
        } finally {
            $this$withTransform_u24lambda_u246$iv.getCanvas().restore();
            $this$withTransform_u24lambda_u246$iv.setSize-uvyYCjk(previousSize$iv);
        }
    }

    /* JADX INFO: renamed from: ovalStroke-b2xZFOE, reason: not valid java name */
    private static final void m261ovalStrokeb2xZFOE(DrawScope $this$ovalStroke_u2db2xZFOE, float cx, float cy, float rx, float ry, long fill, long stroke, float width) {
        long top = OffsetKt.Offset(cx - rx, cy - ry);
        long size = androidx.compose.ui.geometry.SizeKt.Size(rx * 2.0f, 2.0f * ry);
        DrawScope.drawOval-n-J9OG0$default($this$ovalStroke_u2db2xZFOE, fill, top, size, 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
        DrawScope.drawOval-n-J9OG0$default($this$ovalStroke_u2db2xZFOE, stroke, top, size, 0.0f, new Stroke(width, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 104, (Object) null);
    }

    /* JADX INFO: renamed from: cheek-kKL39v8, reason: not valid java name */
    private static final void m257cheekkKL39v8(DrawScope $this$cheek_u2dkKL39v8, float cx, float cy, float rx, float ry, long color) {
        DrawScope.drawOval-n-J9OG0$default($this$cheek_u2dkKL39v8, color, OffsetKt.Offset(cx - rx, cy - ry), androidx.compose.ui.geometry.SizeKt.Size(rx * 2.0f, 2.0f * ry), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
    }

    private static final void crater(DrawScope $this$crater, float x, float y, float r) {
        DrawScope.drawCircle-VaOC9Bg$default($this$crater, ColorKt.Color(4290956003L), r, OffsetKt.Offset(x, y), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
        DrawScope.drawArc-yD3GUKo$default($this$crater, Color.copy-wmQWz5c$default(ColorKt.Color(4294375679L), 0.9f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 20.0f, 140.0f, false, OffsetKt.Offset(x - r, y - r), androidx.compose.ui.geometry.SizeKt.Size(r * 2.0f, 2.0f * r), 0.0f, new Stroke(1.6f, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), 0, (PathEffect) null, 26, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 832, (Object) null);
    }

    /* JADX INFO: renamed from: roundEye-XfLwLrM, reason: not valid java name */
    private static final void m263roundEyeXfLwLrM(DrawScope $this$roundEye_u2dXfLwLrM, float x, float y, boolean blink, float rx, float ry, long ink, long iris, float shine) throws Throwable {
        long previousSize$iv;
        DrawContext $this$withTransform_u24lambda_u246$iv;
        DrawContext $this$withTransform_u24lambda_u246$iv2 = $this$roundEye_u2dXfLwLrM.getDrawContext();
        long previousSize$iv2 = $this$withTransform_u24lambda_u246$iv2.getSize-NH-jbRc();
        $this$withTransform_u24lambda_u246$iv2.getCanvas().save();
        try {
            DrawTransform $this$roundEye_XfLwLrM_u24lambda_u2450 = $this$withTransform_u24lambda_u246$iv2.getTransform();
            $this$roundEye_XfLwLrM_u24lambda_u2450.translate(x, y);
            $this$roundEye_XfLwLrM_u24lambda_u2450.scale-0AR0LA0(1.0f, blink ? 0.1f : 1.0f, Offset.Companion.getZero-F1C5BW0());
            try {
                DrawScope.drawOval-n-J9OG0$default($this$roundEye_u2dXfLwLrM, ink, OffsetKt.Offset(-rx, -ry), androidx.compose.ui.geometry.SizeKt.Size(rx * 2.0f, 2.0f * ry), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
                DrawScope.drawOval-n-J9OG0$default($this$roundEye_u2dXfLwLrM, Color.copy-wmQWz5c$default(iris, 0.75f, 0.0f, 0.0f, 0.0f, 14, (Object) null), OffsetKt.Offset((-rx) * 0.66f, 7.0f - (0.4f * ry)), androidx.compose.ui.geometry.SizeKt.Size(1.32f * rx, 0.8f * ry), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
                DrawScope.drawCircle-VaOC9Bg$default($this$roundEye_u2dXfLwLrM, Color.Companion.getWhite-0d7_KjU(), shine, OffsetKt.Offset(5.0f, -6.0f), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
                DrawScope.drawCircle-VaOC9Bg$default($this$roundEye_u2dXfLwLrM, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.82f, 0.0f, 0.0f, 0.0f, 14, (Object) null), shine * 0.45f, OffsetKt.Offset(-5.0f, 6.0f), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
                $this$withTransform_u24lambda_u246$iv2.getCanvas().restore();
                $this$withTransform_u24lambda_u246$iv2.setSize-uvyYCjk(previousSize$iv2);
            } catch (Throwable th) {
                th = th;
                $this$withTransform_u24lambda_u246$iv = $this$withTransform_u24lambda_u246$iv2;
                previousSize$iv = previousSize$iv2;
                $this$withTransform_u24lambda_u246$iv.getCanvas().restore();
                $this$withTransform_u24lambda_u246$iv.setSize-uvyYCjk(previousSize$iv);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            previousSize$iv = previousSize$iv2;
            $this$withTransform_u24lambda_u246$iv = $this$withTransform_u24lambda_u246$iv2;
        }
    }

    private static final void catEye(DrawScope $this$catEye, float x, float y, boolean blink) throws Throwable {
        long previousSize$iv;
        DrawContext $this$withTransform_u24lambda_u246$iv;
        DrawContext $this$withTransform_u24lambda_u246$iv2 = $this$catEye.getDrawContext();
        long previousSize$iv2 = $this$withTransform_u24lambda_u246$iv2.getSize-NH-jbRc();
        $this$withTransform_u24lambda_u246$iv2.getCanvas().save();
        try {
            DrawTransform $this$catEye_u24lambda_u2452 = $this$withTransform_u24lambda_u246$iv2.getTransform();
            $this$catEye_u24lambda_u2452.translate(x, y + 1.0f);
            $this$catEye_u24lambda_u2452.scale-0AR0LA0(1.0f, blink ? 0.1f : 1.0f, Offset.Companion.getZero-F1C5BW0());
            try {
                DrawScope.drawOval-n-J9OG0$default($this$catEye, ColorKt.Color(4280947718L), OffsetKt.Offset(-16.5f, -18.0f), androidx.compose.ui.geometry.SizeKt.Size(33.0f, 36.0f), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
                DrawScope.drawOval-n-J9OG0$default($this$catEye, Color.copy-wmQWz5c$default(ColorKt.Color(4294040772L), 0.55f, 0.0f, 0.0f, 0.0f, 14, (Object) null), OffsetKt.Offset(-16.5f, -18.0f), androidx.compose.ui.geometry.SizeKt.Size(33.0f, 36.0f), 0.0f, new Stroke(1.8f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 104, (Object) null);
                DrawScope.drawOval-n-J9OG0$default($this$catEye, Color.copy-wmQWz5c$default(ColorKt.Color(4291396642L), 0.85f, 0.0f, 0.0f, 0.0f, 14, (Object) null), OffsetKt.Offset(-12.0f, -0.5f), androidx.compose.ui.geometry.SizeKt.Size(24.0f, 17.0f), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
                DrawScope.drawOval-n-J9OG0$default($this$catEye, Color.copy-wmQWz5c$default(ColorKt.Color(4294296410L), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), OffsetKt.Offset(-7.0f, 1.5f), androidx.compose.ui.geometry.SizeKt.Size(14.0f, 9.0f), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
                DrawScope.drawCircle-VaOC9Bg$default($this$catEye, Color.Companion.getWhite-0d7_KjU(), 6.2f, OffsetKt.Offset(5.5f, -6.5f), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
                DrawScope.drawCircle-VaOC9Bg$default($this$catEye, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.9f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 2.8f, OffsetKt.Offset(-5.5f, 5.0f), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
                DrawScope.drawCircle-VaOC9Bg$default($this$catEye, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 1.4f, OffsetKt.Offset(7.0f, 8.0f), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
                $this$withTransform_u24lambda_u246$iv2.getCanvas().restore();
                $this$withTransform_u24lambda_u246$iv2.setSize-uvyYCjk(previousSize$iv2);
            } catch (Throwable th) {
                th = th;
                $this$withTransform_u24lambda_u246$iv = $this$withTransform_u24lambda_u246$iv2;
                previousSize$iv = previousSize$iv2;
                $this$withTransform_u24lambda_u246$iv.getCanvas().restore();
                $this$withTransform_u24lambda_u246$iv.setSize-uvyYCjk(previousSize$iv);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            previousSize$iv = previousSize$iv2;
            $this$withTransform_u24lambda_u246$iv = $this$withTransform_u24lambda_u246$iv2;
        }
    }

    private static final Path circlePath(float cx, float cy, float r) {
        Path $this$circlePath_u24lambda_u2454 = AndroidPath_androidKt.Path();
        Path.addOval$default($this$circlePath_u24lambda_u2454, new Rect(cx - r, cy - r, cx + r, cy + r), (Path.Direction) null, 2, (Object) null);
        return $this$circlePath_u24lambda_u2454;
    }
}
