package com.dino.prueba;

import kotlin.Metadata;

/* JADX INFO: compiled from: AtlasOrb.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/dino/prueba/Orbit;", "", "radius", "", "tiltX", "tiltY", "speed", "(FFFF)V", "getRadius", "()F", "getSpeed", "getTiltX", "getTiltY", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
final /* data */ class Orbit {
    private final float radius;
    private final float speed;
    private final float tiltX;
    private final float tiltY;

    public static /* synthetic */ Orbit copy$default(Orbit orbit, float f, float f2, float f3, float f4, int i, Object obj) {
        if ((i & 1) != 0) {
            f = orbit.radius;
        }
        if ((i & 2) != 0) {
            f2 = orbit.tiltX;
        }
        if ((i & 4) != 0) {
            f3 = orbit.tiltY;
        }
        if ((i & 8) != 0) {
            f4 = orbit.speed;
        }
        return orbit.copy(f, f2, f3, f4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getRadius() {
        return this.radius;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getTiltX() {
        return this.tiltX;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getTiltY() {
        return this.tiltY;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getSpeed() {
        return this.speed;
    }

    public final Orbit copy(float radius, float tiltX, float tiltY, float speed) {
        return new Orbit(radius, tiltX, tiltY, speed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Orbit)) {
            return false;
        }
        Orbit orbit = (Orbit) other;
        return Float.compare(this.radius, orbit.radius) == 0 && Float.compare(this.tiltX, orbit.tiltX) == 0 && Float.compare(this.tiltY, orbit.tiltY) == 0 && Float.compare(this.speed, orbit.speed) == 0;
    }

    public int hashCode() {
        return (((((Float.hashCode(this.radius) * 31) + Float.hashCode(this.tiltX)) * 31) + Float.hashCode(this.tiltY)) * 31) + Float.hashCode(this.speed);
    }

    public String toString() {
        return "Orbit(radius=" + this.radius + ", tiltX=" + this.tiltX + ", tiltY=" + this.tiltY + ", speed=" + this.speed + ")";
    }

    public Orbit(float radius, float tiltX, float tiltY, float speed) {
        this.radius = radius;
        this.tiltX = tiltX;
        this.tiltY = tiltY;
        this.speed = speed;
    }

    public final float getRadius() {
        return this.radius;
    }

    public final float getSpeed() {
        return this.speed;
    }

    public final float getTiltX() {
        return this.tiltX;
    }

    public final float getTiltY() {
        return this.tiltY;
    }
}
