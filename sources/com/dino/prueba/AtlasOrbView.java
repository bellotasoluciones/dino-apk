package com.dino.prueba;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.MotionEvent;
import android.view.TextureView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AtlasOrb.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u001a\u001a\u00020\u001bH\u0014J\b\u0010\u001c\u001a\u00020\u001bH\u0014J \u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020!H\u0016J\u0010\u0010#\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J \u0010$\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020!H\u0016J\u0010\u0010%\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\u0010\u0010&\u001a\u00020\u00072\u0006\u0010'\u001a\u00020(H\u0016J \u0010)\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020!H\u0002J\b\u0010*\u001a\u00020\u001bH\u0002R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006+"}, d2 = {"Lcom/dino/prueba/AtlasOrbView;", "Landroid/view/TextureView;", "Landroid/view/TextureView$SurfaceTextureListener;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "compact", "", "getCompact", "()Z", "setCompact", "(Z)V", "pose", "Lcom/dino/prueba/MascotPose;", "getPose", "()Lcom/dino/prueba/MascotPose;", "setPose", "(Lcom/dino/prueba/MascotPose;)V", "thread", "Lcom/dino/prueba/OrbThread;", "voice", "", "getVoice", "()F", "setVoice", "(F)V", "onAttachedToWindow", "", "onDetachedFromWindow", "onSurfaceTextureAvailable", "surface", "Landroid/graphics/SurfaceTexture;", "width", "", "height", "onSurfaceTextureDestroyed", "onSurfaceTextureSizeChanged", "onSurfaceTextureUpdated", "onTouchEvent", "event", "Landroid/view/MotionEvent;", "start", "stop", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AtlasOrbView extends TextureView implements TextureView.SurfaceTextureListener {
    public static final int $stable = 8;
    private volatile boolean compact;
    private volatile MascotPose pose;
    private OrbThread thread;
    private volatile float voice;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AtlasOrbView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.pose = MascotPose.Idle;
        this.voice = -1.0f;
        setOpaque(false);
        setClickable(false);
        setFocusable(false);
        setSurfaceTextureListener(this);
    }

    public final MascotPose getPose() {
        return this.pose;
    }

    public final void setPose(MascotPose mascotPose) {
        Intrinsics.checkNotNullParameter(mascotPose, "<set-?>");
        this.pose = mascotPose;
    }

    public final float getVoice() {
        return this.voice;
    }

    public final void setVoice(float f) {
        this.voice = f;
    }

    public final boolean getCompact() {
        return this.compact;
    }

    public final void setCompact(boolean z) {
        this.compact = z;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surface, int width, int height) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        start(surface, width, height);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int width, int height) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        OrbThread orbThread = this.thread;
        if (orbThread != null) {
            orbThread.resize(width, height);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        stop();
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
    }

    @Override // android.view.TextureView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        SurfaceTexture texture = getSurfaceTexture();
        if (texture != null && this.thread == null && getWidth() > 0 && getHeight() > 0) {
            start(texture, getWidth(), getHeight());
        }
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        stop();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        OrbThread orbThread;
        Intrinsics.checkNotNullParameter(event, "event");
        if (getWidth() > 0 && getHeight() > 0 && (orbThread = this.thread) != null) {
            orbThread.pointer(((event.getX() / getWidth()) * 2.0f) - 1.0f, ((event.getY() / getHeight()) * 2.0f) - 1.0f);
            return false;
        }
        return false;
    }

    private final void start(SurfaceTexture surface, int width, int height) {
        stop();
        OrbThread it = new OrbThread(this, surface, width, height);
        it.start();
        this.thread = it;
    }

    private final void stop() {
        OrbThread current = this.thread;
        if (current == null) {
            return;
        }
        this.thread = null;
        current.halt();
    }
}
