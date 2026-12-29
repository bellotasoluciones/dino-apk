package com.dino.prueba;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.GestureDescription;
import android.graphics.Bitmap;
import android.graphics.Path;
import android.hardware.HardwareBuffer;
import android.os.Build;
import android.os.Bundle;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import java.io.ByteArrayOutputStream;
import java.util.Arrays;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: DinoAccessibilityService.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 #2\u00020\u0001:\u0002#$B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rJ\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0010H\u0016J\b\u0010\u0014\u001a\u00020\u0010H\u0016J\b\u0010\u0015\u001a\u00020\u0010H\u0014J&\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u0018J\u0016\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u0018J\u000e\u0010\u001f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\rJ\f\u0010!\u001a\u00020\u0004*\u00020\"H\u0002¨\u0006%"}, d2 = {"Lcom/dino/prueba/DinoAccessibilityService;", "Landroid/accessibilityservice/AccessibilityService;", "()V", "capture", "Lcom/dino/prueba/DinoAccessibilityService$Shot;", "captureOnce", "gesture", "", "path", "Landroid/graphics/Path;", "durationMs", "", "key", "", "name", "onAccessibilityEvent", "", "event", "Landroid/view/accessibility/AccessibilityEvent;", "onDestroy", "onInterrupt", "onServiceConnected", "swipe", "x1", "", "y1", "x2", "y2", "tap", "x", "y", "typeText", "text", "toShot", "Landroid/graphics/Bitmap;", "Companion", "Shot", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DinoAccessibilityService extends AccessibilityService {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static volatile DinoAccessibilityService instance;
    private static volatile Function0<Unit> onChange;

    /* JADX INFO: compiled from: DinoAccessibilityService.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/dino/prueba/DinoAccessibilityService$Shot;", "", "jpeg", "", "width", "", "height", "([BII)V", "getHeight", "()I", "getJpeg", "()[B", "getWidth", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Shot {
        public static final int $stable = 8;
        private final int height;
        private final byte[] jpeg;
        private final int width;

        public static /* synthetic */ Shot copy$default(Shot shot, byte[] bArr, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                bArr = shot.jpeg;
            }
            if ((i3 & 2) != 0) {
                i = shot.width;
            }
            if ((i3 & 4) != 0) {
                i2 = shot.height;
            }
            return shot.copy(bArr, i, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final byte[] getJpeg() {
            return this.jpeg;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getWidth() {
            return this.width;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getHeight() {
            return this.height;
        }

        public final Shot copy(byte[] jpeg, int width, int height) {
            Intrinsics.checkNotNullParameter(jpeg, "jpeg");
            return new Shot(jpeg, width, height);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Shot)) {
                return false;
            }
            Shot shot = (Shot) other;
            return Intrinsics.areEqual(this.jpeg, shot.jpeg) && this.width == shot.width && this.height == shot.height;
        }

        public int hashCode() {
            return (((Arrays.hashCode(this.jpeg) * 31) + Integer.hashCode(this.width)) * 31) + Integer.hashCode(this.height);
        }

        public String toString() {
            return "Shot(jpeg=" + Arrays.toString(this.jpeg) + ", width=" + this.width + ", height=" + this.height + ")";
        }

        public Shot(byte[] jpeg, int width, int height) {
            Intrinsics.checkNotNullParameter(jpeg, "jpeg");
            this.jpeg = jpeg;
            this.width = width;
            this.height = height;
        }

        public final int getHeight() {
            return this.height;
        }

        public final byte[] getJpeg() {
            return this.jpeg;
        }

        public final int getWidth() {
            return this.width;
        }
    }

    @Override // android.accessibilityservice.AccessibilityService
    protected void onServiceConnected() {
        super.onServiceConnected();
        instance = this;
        Function0<Unit> function0 = onChange;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        if (Intrinsics.areEqual(instance, this)) {
            instance = null;
        }
        Function0<Unit> function0 = onChange;
        if (function0 != null) {
            function0.invoke();
        }
        super.onDestroy();
    }

    @Override // android.accessibilityservice.AccessibilityService
    public void onAccessibilityEvent(AccessibilityEvent event) {
    }

    @Override // android.accessibilityservice.AccessibilityService
    public void onInterrupt() {
    }

    public final Shot capture() throws InterruptedException {
        if (Build.VERSION.SDK_INT < 30) {
            return null;
        }
        final CountDownLatch done = new CountDownLatch(1);
        final Ref.ObjectRef bitmap = new Ref.ObjectRef();
        final Ref.IntRef failure = new Ref.IntRef();
        takeScreenshot(0, getMainExecutor(), new AccessibilityService.TakeScreenshotCallback() { // from class: com.dino.prueba.DinoAccessibilityService.capture.1
            @Override // android.accessibilityservice.AccessibilityService.TakeScreenshotCallback
            public void onSuccess(AccessibilityService.ScreenshotResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                HardwareBuffer hardware = result.getHardwareBuffer();
                Intrinsics.checkNotNullExpressionValue(hardware, "getHardwareBuffer(...)");
                try {
                    Bitmap raw = Bitmap.wrapHardwareBuffer(hardware, result.getColorSpace());
                    bitmap.element = raw != null ? raw.copy(Bitmap.Config.ARGB_8888, false) : null;
                    if (raw != null) {
                        raw.recycle();
                    }
                } finally {
                    hardware.close();
                    done.countDown();
                }
            }

            @Override // android.accessibilityservice.AccessibilityService.TakeScreenshotCallback
            public void onFailure(int errorCode) {
                failure.element = errorCode;
                done.countDown();
            }
        });
        if (!done.await(5L, TimeUnit.SECONDS) || bitmap.element == null) {
            if (failure.element != 3) {
                return null;
            }
            Thread.sleep(900L);
            return captureOnce();
        }
        Bitmap bitmap2 = (Bitmap) bitmap.element;
        if (bitmap2 != null) {
            return toShot(bitmap2);
        }
        return null;
    }

    private final Shot captureOnce() {
        Bitmap bitmap;
        if (Build.VERSION.SDK_INT < 30) {
            return null;
        }
        final CountDownLatch done = new CountDownLatch(1);
        final Ref.ObjectRef bitmap2 = new Ref.ObjectRef();
        takeScreenshot(0, getMainExecutor(), new AccessibilityService.TakeScreenshotCallback() { // from class: com.dino.prueba.DinoAccessibilityService.captureOnce.1
            @Override // android.accessibilityservice.AccessibilityService.TakeScreenshotCallback
            public void onSuccess(AccessibilityService.ScreenshotResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                HardwareBuffer hardware = result.getHardwareBuffer();
                Intrinsics.checkNotNullExpressionValue(hardware, "getHardwareBuffer(...)");
                try {
                    Bitmap raw = Bitmap.wrapHardwareBuffer(hardware, result.getColorSpace());
                    bitmap2.element = raw != null ? raw.copy(Bitmap.Config.ARGB_8888, false) : null;
                    if (raw != null) {
                        raw.recycle();
                    }
                } finally {
                    hardware.close();
                    done.countDown();
                }
            }

            @Override // android.accessibilityservice.AccessibilityService.TakeScreenshotCallback
            public void onFailure(int errorCode) {
                done.countDown();
            }
        });
        if (done.await(5L, TimeUnit.SECONDS) && (bitmap = (Bitmap) bitmap2.element) != null) {
            return toShot(bitmap);
        }
        return null;
    }

    public final String tap(float x, float y) throws InterruptedException {
        Path path = new Path();
        path.moveTo(x, y);
        path.lineTo(x + 1.0f, 1.0f + y);
        boolean ok = gesture(path, 80L);
        String lang = ScreenControl.INSTANCE.getLang();
        if (Intrinsics.areEqual(lang, "en")) {
            return ok ? "I tapped the screen." : "The tap did not finish.";
        }
        if (Intrinsics.areEqual(lang, "hi")) {
            return ok ? "स्क्रीन छुई।" : "टैप पूरा नहीं हुआ।";
        }
        return ok ? "Toqué la pantalla." : "El toque no se completó.";
    }

    public final String swipe(float x1, float y1, float x2, float y2) throws InterruptedException {
        Path path = new Path();
        path.moveTo(x1, y1);
        path.lineTo(x2, y2);
        boolean ok = gesture(path, 420L);
        String lang = ScreenControl.INSTANCE.getLang();
        if (Intrinsics.areEqual(lang, "en")) {
            return ok ? "I swiped." : "The swipe did not finish.";
        }
        if (Intrinsics.areEqual(lang, "hi")) {
            return ok ? "स्लाइड किया।" : "स्लाइड पूरा नहीं हुआ।";
        }
        return ok ? "Deslicé." : "El desliz no se completó.";
    }

    public final String typeText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        UiText copy = Texts.INSTANCE.of(ScreenControl.INSTANCE.getLang());
        boolean z = false;
        if (text.length() == 0) {
            return copy.getNoTypeText();
        }
        AccessibilityNodeInfo root = getRootInActiveWindow();
        if (root == null) {
            return copy.getNoWindow();
        }
        AccessibilityNodeInfo focused = root.findFocus(1);
        if (focused != null && focused.isEditable()) {
            z = true;
        }
        AccessibilityNodeInfo target = z ? focused : null;
        if (target == null) {
            return copy.getNoFocus();
        }
        target.performAction(1);
        Bundle args = new Bundle();
        args.putCharSequence("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE", text);
        boolean ok = target.performAction(2097152, args);
        String lang = ScreenControl.INSTANCE.getLang();
        if (Intrinsics.areEqual(lang, "en")) {
            return ok ? "I typed the text." : "That field did not accept the text.";
        }
        if (Intrinsics.areEqual(lang, "hi")) {
            return ok ? "पाठ लिख दिया।" : "उस फ़ील्ड ने पाठ नहीं लिया।";
        }
        return ok ? "Escribí el texto." : "Ese campo no aceptó el texto.";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:32:0x0074  */
    /* JADX WARN: Code duplicated, block: B:34:0x0078  */
    /* JADX WARN: Code duplicated, block: B:35:0x007e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0094  */
    /* JADX WARN: Code duplicated, block: B:39:0x009c  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:44:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c6  */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0036, code lost:
    
        if (r1.equals("enter") == false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003f, code lost:
    
        if (r1.equals("atras") == false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0048, code lost:
    
        if (r1.equals("home") == false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0051, code lost:
    
        if (r1.equals("back") == false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005b, code lost:
    
        if (r1.equals("inicio") == false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x005e, code lost:
    
        r3 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00e2, code lost:
    
        if (r1.equals("enviar") == false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00f6, code lost:
    
        return com.dino.prueba.Texts.INSTANCE.of(com.dino.prueba.ScreenControl.INSTANCE.getLang()).getTapSend();
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String key(java.lang.String r6) {
        /*
            Method dump skipped, instruction units count: 324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.dino.prueba.DinoAccessibilityService.key(java.lang.String):java.lang.String");
    }

    private final boolean gesture(Path path, long durationMs) throws InterruptedException {
        GestureDescription.StrokeDescription stroke = new GestureDescription.StrokeDescription(path, 0L, durationMs);
        GestureDescription gesture = new GestureDescription.Builder().addStroke(stroke).build();
        final CountDownLatch done = new CountDownLatch(1);
        final Ref.BooleanRef ok = new Ref.BooleanRef();
        boolean dispatched = dispatchGesture(gesture, new AccessibilityService.GestureResultCallback() { // from class: com.dino.prueba.DinoAccessibilityService$gesture$dispatched$1
            @Override // android.accessibilityservice.AccessibilityService.GestureResultCallback
            public void onCompleted(GestureDescription gestureDescription) {
                ok.element = true;
                done.countDown();
            }

            @Override // android.accessibilityservice.AccessibilityService.GestureResultCallback
            public void onCancelled(GestureDescription gestureDescription) {
                done.countDown();
            }
        }, null);
        if (!dispatched) {
            return false;
        }
        done.await(3L, TimeUnit.SECONDS);
        return ok.element;
    }

    private final Shot toShot(Bitmap $this$toShot) {
        byte[] bytes;
        int longSide = RangesKt.coerceAtLeast(Math.max($this$toShot.getWidth(), $this$toShot.getHeight()), 1);
        float scale = Math.min(1.0f, 1280.0f / longSide);
        int w = RangesKt.coerceAtLeast((int) ($this$toShot.getWidth() * scale), 1);
        int h = RangesKt.coerceAtLeast((int) ($this$toShot.getHeight() * scale), 1);
        Bitmap scaled = (w == $this$toShot.getWidth() && h == $this$toShot.getHeight()) ? $this$toShot : Bitmap.createScaledBitmap($this$toShot, w, h, true);
        Intrinsics.checkNotNull(scaled);
        int quality = 70;
        do {
            ByteArrayOutputStream stream = new ByteArrayOutputStream();
            scaled.compress(Bitmap.CompressFormat.JPEG, quality, stream);
            bytes = stream.toByteArray();
            Intrinsics.checkNotNullExpressionValue(bytes, "toByteArray(...)");
            quality -= 15;
            if (bytes.length <= 350000) {
                break;
            }
        } while (quality >= 30);
        Shot shot = new Shot(bytes, $this$toShot.getWidth(), $this$toShot.getHeight());
        if (scaled != $this$toShot) {
            scaled.recycle();
        }
        $this$toShot.recycle();
        return shot;
    }

    /* JADX INFO: compiled from: DinoAccessibilityService.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/dino/prueba/DinoAccessibilityService$Companion;", "", "()V", "<set-?>", "Lcom/dino/prueba/DinoAccessibilityService;", "instance", "getInstance", "()Lcom/dino/prueba/DinoAccessibilityService;", "onChange", "Lkotlin/Function0;", "", "getOnChange", "()Lkotlin/jvm/functions/Function0;", "setOnChange", "(Lkotlin/jvm/functions/Function0;)V", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final DinoAccessibilityService getInstance() {
            return DinoAccessibilityService.instance;
        }

        public final Function0<Unit> getOnChange() {
            return DinoAccessibilityService.onChange;
        }

        public final void setOnChange(Function0<Unit> function0) {
            DinoAccessibilityService.onChange = function0;
        }
    }
}
