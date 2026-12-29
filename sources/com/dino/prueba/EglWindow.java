package com.dino.prueba;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.view.Surface;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AtlasOrb.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\fR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/dino/prueba/EglWindow;", "", "()V", "androidSurface", "Landroid/view/Surface;", "context", "Landroid/opengl/EGLContext;", "display", "Landroid/opengl/EGLDisplay;", "surface", "Landroid/opengl/EGLSurface;", "close", "", "open", "", "texture", "Landroid/graphics/SurfaceTexture;", "swap", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
final class EglWindow {
    private Surface androidSurface;
    private EGLContext context;
    private EGLDisplay display;
    private EGLSurface surface;

    public EglWindow() {
        EGLDisplay eGLDisplay = EGL14.EGL_NO_DISPLAY;
        Intrinsics.checkNotNullExpressionValue(eGLDisplay, "EGL_NO_DISPLAY");
        this.display = eGLDisplay;
        EGLContext eGLContext = EGL14.EGL_NO_CONTEXT;
        Intrinsics.checkNotNullExpressionValue(eGLContext, "EGL_NO_CONTEXT");
        this.context = eGLContext;
        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
        Intrinsics.checkNotNullExpressionValue(eGLSurface, "EGL_NO_SURFACE");
        this.surface = eGLSurface;
    }

    public final boolean open(SurfaceTexture texture) {
        Intrinsics.checkNotNullParameter(texture, "texture");
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        Intrinsics.checkNotNullExpressionValue(eGLDisplayEglGetDisplay, "eglGetDisplay(...)");
        this.display = eGLDisplayEglGetDisplay;
        if (Intrinsics.areEqual(this.display, EGL14.EGL_NO_DISPLAY)) {
            return false;
        }
        int[] version = new int[2];
        if (!EGL14.eglInitialize(this.display, version, 0, version, 1)) {
            return false;
        }
        int[] attribs = {12352, 68, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12344};
        EGLConfig[] configs = new EGLConfig[1];
        int[] num = new int[1];
        if (!EGL14.eglChooseConfig(this.display, attribs, 0, configs, 0, 1, num, 0) || num[0] == 0) {
            return false;
        }
        int[] ctxAttribs = {12440, 3, 12344};
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(this.display, configs[0], EGL14.EGL_NO_CONTEXT, ctxAttribs, 0);
        Intrinsics.checkNotNullExpressionValue(eGLContextEglCreateContext, "eglCreateContext(...)");
        this.context = eGLContextEglCreateContext;
        if (Intrinsics.areEqual(this.context, EGL14.EGL_NO_CONTEXT)) {
            return false;
        }
        this.androidSurface = new Surface(texture);
        EGLSurface eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(this.display, configs[0], this.androidSurface, new int[]{12344}, 0);
        Intrinsics.checkNotNullExpressionValue(eGLSurfaceEglCreateWindowSurface, "eglCreateWindowSurface(...)");
        this.surface = eGLSurfaceEglCreateWindowSurface;
        if (Intrinsics.areEqual(this.surface, EGL14.EGL_NO_SURFACE)) {
            return false;
        }
        return EGL14.eglMakeCurrent(this.display, this.surface, this.surface, this.context);
    }

    public final void swap() {
        EGL14.eglSwapBuffers(this.display, this.surface);
    }

    public final void close() {
        if (!Intrinsics.areEqual(this.display, EGL14.EGL_NO_DISPLAY)) {
            EGL14.eglMakeCurrent(this.display, EGL14.EGL_NO_SURFACE, EGL14.EGL_NO_SURFACE, EGL14.EGL_NO_CONTEXT);
            if (!Intrinsics.areEqual(this.surface, EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.display, this.surface);
            }
            if (!Intrinsics.areEqual(this.context, EGL14.EGL_NO_CONTEXT)) {
                EGL14.eglDestroyContext(this.display, this.context);
            }
            EGL14.eglTerminate(this.display);
        }
        Surface surface = this.androidSurface;
        if (surface != null) {
            surface.release();
        }
        EGLDisplay eGLDisplay = EGL14.EGL_NO_DISPLAY;
        Intrinsics.checkNotNullExpressionValue(eGLDisplay, "EGL_NO_DISPLAY");
        this.display = eGLDisplay;
        EGLContext eGLContext = EGL14.EGL_NO_CONTEXT;
        Intrinsics.checkNotNullExpressionValue(eGLContext, "EGL_NO_CONTEXT");
        this.context = eGLContext;
        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
        Intrinsics.checkNotNullExpressionValue(eGLSurface, "EGL_NO_SURFACE");
        this.surface = eGLSurface;
        this.androidSurface = null;
    }
}
