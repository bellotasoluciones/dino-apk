package com.dino.prueba;

import kotlin.Metadata;

/* JADX INFO: compiled from: Mascots.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0013\b\u0002\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\f\"\u0004\b\u0015\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/dino/prueba/Speck;", "", "x", "", "y", "r", "speed", "sway", "phase", "alpha", "(FFFFFFF)V", "getAlpha", "()F", "getPhase", "getR", "getSpeed", "getSway", "getX", "setX", "(F)V", "getY", "setY", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
final class Speck {
    private final float alpha;
    private final float phase;
    private final float r;
    private final float speed;
    private final float sway;
    private float x;
    private float y;

    public Speck(float x, float y, float r, float speed, float sway, float phase, float alpha) {
        this.x = x;
        this.y = y;
        this.r = r;
        this.speed = speed;
        this.sway = sway;
        this.phase = phase;
        this.alpha = alpha;
    }

    public final float getX() {
        return this.x;
    }

    public final void setX(float f) {
        this.x = f;
    }

    public final float getY() {
        return this.y;
    }

    public final void setY(float f) {
        this.y = f;
    }

    public final float getR() {
        return this.r;
    }

    public final float getSpeed() {
        return this.speed;
    }

    public final float getSway() {
        return this.sway;
    }

    public final float getPhase() {
        return this.phase;
    }

    public final float getAlpha() {
        return this.alpha;
    }
}
