package com.dino.prueba;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AtlasOrb.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0012\b\u0002\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\t¢\u0006\u0002\u0010\u000eR\u0011\u0010\r\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/dino/prueba/Look;", "", "deep", "", "milk", "rimTop", "rimBottom", "glow", "glowPower", "", "swirl", "wobble", "ringSpeed", "arcs", "([F[F[F[F[FFFFFF)V", "getArcs", "()F", "getDeep", "()[F", "getGlow", "getGlowPower", "getMilk", "getRimBottom", "getRimTop", "getRingSpeed", "getSwirl", "getWobble", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
final class Look {
    private final float arcs;
    private final float[] deep;
    private final float[] glow;
    private final float glowPower;
    private final float[] milk;
    private final float[] rimBottom;
    private final float[] rimTop;
    private final float ringSpeed;
    private final float swirl;
    private final float wobble;

    public Look(float[] deep, float[] milk, float[] rimTop, float[] rimBottom, float[] glow, float glowPower, float swirl, float wobble, float ringSpeed, float arcs) {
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

    public final float getSwirl() {
        return this.swirl;
    }

    public final float getWobble() {
        return this.wobble;
    }

    public final float getRingSpeed() {
        return this.ringSpeed;
    }

    public final float getArcs() {
        return this.arcs;
    }
}
