package com.dino.prueba;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.media.Image;
import android.media.ImageReader;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import androidx.core.content.ContextCompat;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: PhoneCamera.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\n"}, d2 = {"Lcom/dino/prueba/PhoneCamera;", "", "()V", "cameraId", "", "context", "Landroid/content/Context;", "stored", "snap", "", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PhoneCamera {
    public static final int $stable = 0;
    public static final PhoneCamera INSTANCE = new PhoneCamera();

    private PhoneCamera() {
    }

    public final String cameraId(Context context, String stored) throws CameraAccessException {
        int wanted;
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(stored, "stored");
        CameraManager manager = (CameraManager) context.getSystemService(CameraManager.class);
        String[] ids = manager.getCameraIdList();
        Intrinsics.checkNotNullExpressionValue(ids, "getCameraIdList(...)");
        if (ids.length == 0) {
            throw new IllegalStateException("No hay cámara.");
        }
        if (ArraysKt.contains(ids, stored)) {
            return stored;
        }
        if (Intrinsics.areEqual(stored, "frontal")) {
            wanted = 0;
        } else {
            wanted = 1;
        }
        int length = ids.length;
        int i = 0;
        while (true) {
            if (i < length) {
                str = ids[i];
                Integer facing = (Integer) manager.getCameraCharacteristics(str).get(CameraCharacteristics.LENS_FACING);
                if (facing != null && facing.intValue() == wanted) {
                    break;
                }
                i++;
            } else {
                str = null;
                break;
            }
        }
        if (str != null) {
            return str;
        }
        Object objFirst = ArraysKt.first(ids);
        Intrinsics.checkNotNullExpressionValue(objFirst, "first(...)");
        return (String) objFirst;
    }

    public final byte[] snap(Context context) throws InterruptedException, CameraAccessException {
        Intrinsics.checkNotNullParameter(context, "context");
        if (ContextCompat.checkSelfPermission(context, "android.permission.CAMERA") != 0) {
            throw new SecurityException("Falta el permiso de la cámara.");
        }
        CameraManager manager = (CameraManager) context.getSystemService(CameraManager.class);
        String id = cameraId(context, new UserStore(context).readLook().getCamara());
        CountDownLatch latch = new CountDownLatch(1);
        Ref.ObjectRef jpeg = new Ref.ObjectRef();
        Ref.ObjectRef problem = new Ref.ObjectRef();
        HandlerThread thread = new HandlerThread("dino-camara");
        thread.start();
        Handler handler = new Handler(thread.getLooper());
        manager.openCamera(id, new AnonymousClass1(handler, jpeg, latch, problem), handler);
        latch.await(8L, TimeUnit.SECONDS);
        thread.quitSafely();
        byte[] bArr = (byte[]) jpeg.element;
        if (bArr != null) {
            return bArr;
        }
        String str = (String) problem.element;
        if (str == null) {
            str = "La cámara no respondió.";
        }
        throw new IllegalStateException(str);
    }

    /* JADX INFO: renamed from: com.dino.prueba.PhoneCamera$snap$1, reason: invalid class name */
    /* JADX INFO: compiled from: PhoneCamera.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\n"}, d2 = {"com/dino/prueba/PhoneCamera$snap$1", "Landroid/hardware/camera2/CameraDevice$StateCallback;", "onDisconnected", "", "camera", "Landroid/hardware/camera2/CameraDevice;", "onError", "error", "", "onOpened", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class AnonymousClass1 extends CameraDevice.StateCallback {
        final /* synthetic */ Handler $handler;
        final /* synthetic */ Ref.ObjectRef<byte[]> $jpeg;
        final /* synthetic */ CountDownLatch $latch;
        final /* synthetic */ Ref.ObjectRef<String> $problem;

        AnonymousClass1(Handler $handler, Ref.ObjectRef<byte[]> objectRef, CountDownLatch $latch, Ref.ObjectRef<String> objectRef2) {
            this.$handler = $handler;
            this.$jpeg = objectRef;
            this.$latch = $latch;
            this.$problem = objectRef2;
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(final CameraDevice camera) throws CameraAccessException {
            Intrinsics.checkNotNullParameter(camera, "camera");
            final ImageReader reader = ImageReader.newInstance(1280, 720, 256, 1);
            Intrinsics.checkNotNullExpressionValue(reader, "newInstance(...)");
            final Ref.ObjectRef<byte[]> objectRef = this.$jpeg;
            final CountDownLatch countDownLatch = this.$latch;
            reader.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: com.dino.prueba.PhoneCamera$snap$1$$ExternalSyntheticLambda0
                @Override // android.media.ImageReader.OnImageAvailableListener
                public final void onImageAvailable(ImageReader imageReader) {
                    PhoneCamera.AnonymousClass1.onOpened$lambda$0(objectRef, countDownLatch, camera, reader, imageReader);
                }
            }, this.$handler);
            List<Surface> listListOf = CollectionsKt.listOf(reader.getSurface());
            final Handler handler = this.$handler;
            final Ref.ObjectRef<String> objectRef2 = this.$problem;
            final CountDownLatch countDownLatch2 = this.$latch;
            camera.createCaptureSession(listListOf, new CameraCaptureSession.StateCallback() { // from class: com.dino.prueba.PhoneCamera$snap$1$onOpened$2
                @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
                public void onConfigured(CameraCaptureSession session) throws CameraAccessException {
                    Intrinsics.checkNotNullParameter(session, "session");
                    CaptureRequest.Builder request = camera.createCaptureRequest(2);
                    Intrinsics.checkNotNullExpressionValue(request, "createCaptureRequest(...)");
                    request.addTarget(reader.getSurface());
                    session.capture(request.build(), null, handler);
                }

                @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
                public void onConfigureFailed(CameraCaptureSession session) {
                    Intrinsics.checkNotNullParameter(session, "session");
                    objectRef2.element = "No pude preparar la cámara.";
                    camera.close();
                    countDownLatch2.countDown();
                }
            }, this.$handler);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onOpened$lambda$0(Ref.ObjectRef $jpeg, CountDownLatch $latch, CameraDevice $camera, ImageReader $reader, ImageReader images) {
            Intrinsics.checkNotNullParameter($jpeg, "$jpeg");
            Intrinsics.checkNotNullParameter($latch, "$latch");
            Intrinsics.checkNotNullParameter($camera, "$camera");
            Intrinsics.checkNotNullParameter($reader, "$reader");
            Image image = images.acquireLatestImage();
            if (image == null) {
                return;
            }
            ByteBuffer buffer = image.getPlanes()[0].getBuffer();
            byte[] bytes = new byte[buffer.remaining()];
            buffer.get(bytes);
            image.close();
            $jpeg.element = bytes;
            $latch.countDown();
            $camera.close();
            $reader.close();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(CameraDevice camera) {
            Intrinsics.checkNotNullParameter(camera, "camera");
            camera.close();
            this.$latch.countDown();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(CameraDevice camera, int error) {
            Intrinsics.checkNotNullParameter(camera, "camera");
            this.$problem.element = "La cámara falló (" + error + ").";
            camera.close();
            this.$latch.countDown();
        }
    }
}
