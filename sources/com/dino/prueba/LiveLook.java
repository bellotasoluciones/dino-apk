package com.dino.prueba;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AtlasOrb.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0018\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000 &2\u00020\u0001:\u0001&BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\t¢\u0006\u0002\u0010\u000eJ\u0016\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\tR\u001a\u0010\r\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0010\"\u0004\b\u0017\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u001a\u0010\f\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0010\"\u0004\b\u001c\u0010\u0012R\u001a\u0010\n\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u0012R\u001a\u0010\u000b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0010\"\u0004\b \u0010\u0012¨\u0006'"}, d2 = {"Lcom/dino/prueba/LiveLook;", "", "deep", "", "milk", "rimTop", "rimBottom", "glow", "glowPower", "", "swirl", "wobble", "ringSpeed", "arcs", "([F[F[F[F[FFFFFF)V", "getArcs", "()F", "setArcs", "(F)V", "getDeep", "()[F", "getGlow", "getGlowPower", "setGlowPower", "getMilk", "getRimBottom", "getRimTop", "getRingSpeed", "setRingSpeed", "getSwirl", "setSwirl", "getWobble", "setWobble", "lerp", "", "look", "Lcom/dino/prueba/Look;", "ease", "Companion", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
final class LiveLook {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private float arcs;
    private final float[] deep;
    private final float[] glow;
    private float glowPower;
    private final float[] milk;
    private final float[] rimBottom;
    private final float[] rimTop;
    private float ringSpeed;
    private float swirl;
    private float wobble;

    public LiveLook(float[] deep, float[] milk, float[] rimTop, float[] rimBottom, float[] glow, float glowPower, float swirl, float wobble, float ringSpeed, float arcs) {
        Intrinsics.checkNotNullParameter(deep, "deep");
        Intrinsics.checkNotNullParameter(milk, "milk");
        Intrinsics.checkNotNullParameter(rimTop, "rimTop");
        Intrinsics.checkNotNullParameter(rimBottom, "rimBottom");
        Intrinsics.checkNotNullParameter(glow, "glow");
        this.deep = deep;
        this.milk = milk;
        this.rimTop = rimTop;
        this.rimBottom = rimBottom;
        this.glow = glow;
        this.glowPower = glowPower;
        this.swirl = swirl;
        this.wobble = wobble;
        this.ringSpeed = ringSpeed;
        this.arcs = arcs;
    }

    public final float[] getDeep() {
        return this.deep;
    }

    public final float[] getMilk() {
        return this.milk;
    }

    public final float[] getRimTop() {
        return this.rimTop;
    }

    public final float[] getRimBottom() {
        return this.rimBottom;
    }

    public final float[] getGlow() {
        return this.glow;
    }

    public final float getGlowPower() {
        return this.glowPower;
    }

    public final void setGlowPower(float f) {
        this.glowPower = f;
    }

    public final float getSwirl() {
        return this.swirl;
    }

    public final void setSwirl(float f) {
        this.swirl = f;
    }

    public final float getWobble() {
        return this.wobble;
    }

    public final void setWobble(float f) {
        this.wobble = f;
    }

    public final float getRingSpeed() {
        return this.ringSpeed;
    }

    public final void setRingSpeed(float f) {
        this.ringSpeed = f;
    }

    public final float getArcs() {
        return this.arcs;
    }

    public final void setArcs(float f) {
        this.arcs = f;
    }

    public final void lerp(Look look, float ease) {
        Intrinsics.checkNotNullParameter(look, "look");
        AtlasOrbKt.mix(this.deep, look.getDeep(), ease);
        AtlasOrbKt.mix(this.milk, look.getMilk(), ease);
        AtlasOrbKt.mix(this.rimTop, look.getRimTop(), ease);
        AtlasOrbKt.mix(this.rimBottom, look.getRimBottom(), ease);
        AtlasOrbKt.mix(this.glow, look.getGlow(), ease);
        this.glowPower += (look.getGlowPower() - this.glowPower) * ease;
        this.swirl += (look.getSwirl() - this.swirl) * ease;
        this.wobble += (look.getWobble() - this.wobble) * ease;
        this.ringSpeed += (look.getRingSpeed() - this.ringSpeed) * ease;
        this.arcs += (look.getArcs() - this.arcs) * ease;
    }

    /* JADX INFO: compiled from: AtlasOrb.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/dino/prueba/LiveLook$Companion;", "", "()V", "idle", "Lcom/dino/prueba/LiveLook;", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final LiveLook idle() throws NoWhenBranchMatchedException {
            Look look = AtlasOrbKt.lookOf(MascotPose.Idle);
            float[] deep = look.getDeep();
            float[] fArrCopyOf = Arrays.copyOf(deep, deep.length);
            Intrinsics.checkNotNullExpressionValue(fArrCopyOf, "copyOf(...)");
            float[] milk = look.getMilk();
            float[] fArrCopyOf2 = Arrays.copyOf(milk, milk.length);
            Intrinsics.checkNotNullExpressionValue(fArrCopyOf2, "copyOf(...)");
            float[] rimTop = look.getRimTop();
            float[] fArrCopyOf3 = Arrays.copyOf(rimTop, rimTop.length);
            Intrinsics.checkNotNullExpressionValue(fArrCopyOf3, "copyOf(...)");
            float[] rimBottom = look.getRimBottom();
            float[] fArrCopyOf4 = Arrays.copyOf(rimBottom, rimBottom.length);
            Intrinsics.checkNotNullExpressionValue(fArrCopyOf4, "copyOf(...)");
            float[] glow = look.getGlow();
            float[] fArrCopyOf5 = Arrays.copyOf(glow, glow.length);
            Intrinsics.checkNotNullExpressionValue(fArrCopyOf5, "copyOf(...)");
            return new LiveLook(fArrCopyOf, fArrCopyOf2, fArrCopyOf3, fArrCopyOf4, fArrCopyOf5, look.getGlowPower(), look.getSwirl(), look.getWobble(), look.getRingSpeed(), look.getArcs());
        }
    }
}
