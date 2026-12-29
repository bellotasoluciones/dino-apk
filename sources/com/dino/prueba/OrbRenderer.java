package com.dino.prueba;

import android.opengl.GLES30;
import android.opengl.Matrix;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AtlasOrb.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J~\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u001b2\u0006\u0010&\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020\u0019J\u0006\u0010(\u001a\u00020\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/dino/prueba/OrbRenderer;", "", "()V", "comet", "Lcom/dino/prueba/Program;", "cometColor", "", "core", "glow", "model", "mvp", "proj", "quad", "Lcom/dino/prueba/Mesh;", "sphere", "tmp", "torus", "torusSmall", "view", "draw", "", "width", "", "height", "compact", "", "time", "", "voice", "breath", "live", "Lcom/dino/prueba/LiveLook;", "coreSpin", "coreScale", "cometSpin", "orbitX", "orbitY", "rigX", "rigY", "glowOn", "release", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
final class OrbRenderer {
    private final Program core = new Program(AtlasOrbKt.CORE_VERTEX, AtlasOrbKt.CORE_FRAGMENT);
    private final Program comet = new Program(AtlasOrbKt.COMET_VERTEX, AtlasOrbKt.COMET_FRAGMENT);
    private final Program glow = new Program(AtlasOrbKt.GLOW_VERTEX, AtlasOrbKt.GLOW_FRAGMENT);
    private final Mesh sphere = AtlasOrbKt.sphereMesh(0.82f, 48, 64);
    private final Mesh torus = AtlasOrbKt.torusMesh(false);
    private final Mesh torusSmall = AtlasOrbKt.torusMesh(true);
    private final Mesh quad = AtlasOrbKt.glowQuad();
    private final float[] proj = new float[16];
    private final float[] view = new float[16];
    private final float[] model = new float[16];
    private final float[] mvp = new float[16];
    private final float[] tmp = new float[16];
    private final float[] cometColor = AtlasOrbKt.rgb(16741396);

    public final void draw(int width, int height, boolean compact, float time, float voice, float breath, LiveLook live, float coreSpin, float coreScale, float[] cometSpin, float orbitX, float orbitY, float rigX, float rigY, boolean glowOn) {
        float[] fArr = cometSpin;
        Intrinsics.checkNotNullParameter(live, "live");
        Intrinsics.checkNotNullParameter(fArr, "cometSpin");
        GLES30.glViewport(0, 0, width, height);
        GLES30.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES30.glClear(16640);
        GLES30.glEnable(2929);
        GLES30.glEnable(3042);
        GLES30.glBlendFunc(770, 771);
        float aspect = width / height;
        float fov = compact ? 32.0f : 35.0f;
        float camZ = compact ? 6.8f : 7.6f;
        Matrix.perspectiveM(this.proj, 0, fov, aspect, 0.1f, 50.0f);
        Matrix.setLookAtM(this.view, 0, 0.0f, 0.0f, camZ, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f);
        Matrix.setIdentityM(this.model, 0);
        Matrix.rotateM(this.model, 0, (float) Math.toDegrees(rigY), 0.0f, 1.0f, 0.0f);
        Matrix.rotateM(this.model, 0, (float) Math.toDegrees(rigX), 1.0f, 0.0f, 0.0f);
        float[] fArr2 = this.model;
        float[] rig = Arrays.copyOf(fArr2, fArr2.length);
        Intrinsics.checkNotNullExpressionValue(rig, "copyOf(...)");
        String str = "uMvp";
        if (glowOn) {
            GLES30.glDepthMask(false);
            GLES30.glBlendFunc(770, 1);
            this.glow.use();
            float[] glowModel = Arrays.copyOf(rig, rig.length);
            Intrinsics.checkNotNullExpressionValue(glowModel, "copyOf(...)");
            Matrix.translateM(glowModel, 0, 0.0f, 0.0f, -1.5f);
            float scale = compact ? 2.5f : 4.0f;
            Matrix.scaleM(glowModel, 0, scale, scale, 1.0f);
            AtlasOrbKt.multiply(this.mvp, this.proj, this.view, glowModel);
            this.glow.uniformMat("uMvp", this.mvp);
            this.glow.uniform3("uColor", live.getGlow());
            this.glow.uniform1("uAlpha", live.getGlowPower() * ((0.15f * breath) + 0.85f));
            this.glow.draw(this.quad, 5, 4);
            GLES30.glDepthMask(true);
            GLES30.glBlendFunc(770, 771);
        }
        float[] coreModel = Arrays.copyOf(rig, rig.length);
        Intrinsics.checkNotNullExpressionValue(coreModel, "copyOf(...)");
        Matrix.rotateM(coreModel, 0, (float) Math.toDegrees(coreSpin), 0.0f, 1.0f, 0.0f);
        Matrix.scaleM(coreModel, 0, coreScale, coreScale, coreScale);
        AtlasOrbKt.multiply(this.mvp, this.proj, this.view, coreModel);
        this.core.use();
        this.core.uniformMat("uMvp", this.mvp);
        this.core.uniformMat("uModel", coreModel);
        this.core.uniform3v("uCam", new float[]{0.0f, 0.0f, camZ});
        this.core.uniform1("uTime", time);
        this.core.uniform1("uLevel", voice);
        this.core.uniform1("uWobble", live.getWobble());
        this.core.uniform1("uSwirl", live.getSwirl());
        this.core.uniform3("uDeep", live.getDeep());
        this.core.uniform3("uMilk", live.getMilk());
        this.core.uniform3("uRimTop", live.getRimTop());
        this.core.uniform3("uRimBottom", live.getRimBottom());
        this.core.drawIndexed(this.sphere);
        GLES30.glDepthMask(false);
        GLES30.glBlendFunc(1, 1);
        GLES30.glDisable(2884);
        Mesh mesh = compact ? this.torusSmall : this.torus;
        this.comet.use();
        int i = 0;
        int length = AtlasOrbKt.ORBITS.length;
        while (i < length) {
            Orbit orbit = AtlasOrbKt.ORBITS[i];
            int i2 = length;
            float[] cometModel = Arrays.copyOf(rig, rig.length);
            float[] rig2 = rig;
            Intrinsics.checkNotNullExpressionValue(cometModel, "copyOf(...)");
            float camZ2 = camZ;
            Matrix.rotateM(cometModel, 0, (float) Math.toDegrees(orbitX), 1.0f, 0.0f, 0.0f);
            Matrix.rotateM(cometModel, 0, (float) Math.toDegrees(orbitY), 0.0f, 1.0f, 0.0f);
            Matrix.rotateM(cometModel, 0, (float) Math.toDegrees(orbit.getTiltX()), 1.0f, 0.0f, 0.0f);
            Matrix.rotateM(cometModel, 0, (float) Math.toDegrees(orbit.getTiltY()), 0.0f, 1.0f, 0.0f);
            Matrix.rotateM(cometModel, 0, (float) Math.toDegrees(fArr[i]), 0.0f, 0.0f, 1.0f);
            AtlasOrbKt.multiply(this.mvp, this.proj, this.view, cometModel);
            float tube = compact ? 0.05f : 0.026f;
            this.comet.uniformMat(str, this.mvp);
            this.comet.uniform1("uFlip", orbit.getSpeed() < 0.0f ? 1.0f : 0.0f);
            this.comet.uniform1("uRadius", orbit.getRadius());
            this.comet.uniform1("uCap", (1.35f * tube) / (orbit.getRadius() * 1.727876f));
            this.comet.uniform1("uAlpha", (live.getArcs() * 0.55f) + 0.35f + (0.25f * voice));
            this.comet.uniform3("uColor", this.cometColor);
            this.comet.drawIndexed(mesh);
            i++;
            fArr = cometSpin;
            length = i2;
            rig = rig2;
            str = str;
            camZ = camZ2;
        }
        GLES30.glDepthMask(true);
        GLES30.glBlendFunc(770, 771);
    }

    public final void release() {
        this.core.delete();
        this.comet.delete();
        this.glow.delete();
    }
}
