package com.dino.prueba;

import android.graphics.SurfaceTexture;
import android.util.Log;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: AtlasOrb.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0002\u0010\tJ\u0006\u0010\u0011\u001a\u00020\u0012J\u0016\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000bJ\u0016\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0007J\b\u0010\u0019\u001a\u00020\u0012H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/dino/prueba/OrbThread;", "Ljava/lang/Thread;", "host", "Lcom/dino/prueba/AtlasOrbView;", "texture", "Landroid/graphics/SurfaceTexture;", "startW", "", "startH", "(Lcom/dino/prueba/AtlasOrbView;Landroid/graphics/SurfaceTexture;II)V", "pointerX", "", "pointerY", "running", "", "viewH", "viewW", "halt", "", "pointer", "x", "y", "resize", "width", "height", "run", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
final class OrbThread extends Thread {
    private final AtlasOrbView host;
    private volatile float pointerX;
    private volatile float pointerY;
    private volatile boolean running;
    private final SurfaceTexture texture;
    private volatile int viewH;
    private volatile int viewW;

    /* JADX INFO: compiled from: AtlasOrb.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MascotPose.values().length];
            try {
                iArr[MascotPose.Talking.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[MascotPose.Thinking.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[MascotPose.Working.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[MascotPose.Writing.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrbThread(AtlasOrbView host, SurfaceTexture texture, int startW, int startH) {
        super("atlas-orb");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(texture, "texture");
        this.host = host;
        this.texture = texture;
        this.running = true;
        this.viewW = RangesKt.coerceAtLeast(startW, 1);
        this.viewH = RangesKt.coerceAtLeast(startH, 1);
    }

    public final void resize(int width, int height) {
        this.viewW = RangesKt.coerceAtLeast(width, 1);
        this.viewH = RangesKt.coerceAtLeast(height, 1);
    }

    public final void pointer(float x, float y) {
        this.pointerX = x;
        this.pointerY = y;
    }

    public final void halt() {
        this.running = false;
        interrupt();
        try {
            join(800L);
        } catch (InterruptedException e) {
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:103:0x0199  */
    /* JADX WARN: Code duplicated, block: B:104:0x019b  */
    /* JADX WARN: Code duplicated, block: B:105:0x019f  */
    /* JADX WARN: Code duplicated, block: B:112:0x01be  */
    /* JADX WARN: Code duplicated, block: B:115:0x01c5 A[Catch: all -> 0x014c, TRY_LEAVE, TryCatch #6 {all -> 0x014c, blocks: (B:89:0x0147, B:97:0x0168, B:111:0x01b0, B:115:0x01c5), top: B:195:0x0147 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:129:0x022f  */
    /* JADX WARN: Code duplicated, block: B:136:0x024e A[Catch: all -> 0x0231, TRY_ENTER, TRY_LEAVE, TryCatch #9 {all -> 0x0231, blocks: (B:125:0x0228, B:136:0x024e), top: B:201:0x0228 }] */
    /* JADX WARN: Code duplicated, block: B:145:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:146:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:184:0x031d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:199:0x00f9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:201:0x0228 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:217:0x0336 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x008b  */
    /* JADX WARN: Code duplicated, block: B:32:0x008d  */
    /* JADX WARN: Code duplicated, block: B:35:0x0092 A[Catch: all -> 0x0078, TRY_ENTER, TryCatch #12 {all -> 0x0078, blocks: (B:19:0x006d, B:21:0x0071, B:35:0x0092, B:37:0x0096, B:39:0x009a, B:46:0x00a6), top: B:207:0x006d }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:53:0x00bd A[Catch: all -> 0x03bc, TryCatch #14 {all -> 0x03bc, blocks: (B:51:0x00b2, B:52:0x00ba, B:53:0x00bd, B:55:0x00c1, B:62:0x00f5), top: B:211:0x00b2 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f5 A[Catch: all -> 0x03bc, TRY_LEAVE, TryCatch #14 {all -> 0x03bc, blocks: (B:51:0x00b2, B:52:0x00ba, B:53:0x00bd, B:55:0x00c1, B:62:0x00f5), top: B:211:0x00b2 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:67:0x00fe A[Catch: all -> 0x010e, TRY_LEAVE, TryCatch #8 {all -> 0x010e, blocks: (B:64:0x00f9, B:67:0x00fe), top: B:199:0x00f9 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0102  */
    /* JADX WARN: Code duplicated, block: B:70:0x0106 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x0108  */
    /* JADX WARN: Code duplicated, block: B:72:0x010c  */
    /* JADX WARN: Code duplicated, block: B:78:0x0124  */
    /* JADX WARN: Code duplicated, block: B:79:0x0128  */
    /* JADX WARN: Code duplicated, block: B:85:0x013a  */
    /* JADX WARN: Code duplicated, block: B:88:0x0142  */
    /* JADX WARN: Code duplicated, block: B:92:0x015c  */
    /* JADX WARN: Code duplicated, block: B:99:0x018a  */
    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws Throwable {
        boolean z;
        boolean listening;
        boolean z2;
        boolean talking;
        MascotPose lastPose;
        MascotPose mascotPose;
        float spoken;
        float f;
        float target;
        float f2;
        float level;
        boolean z3;
        boolean voiced;
        float heard;
        float fMax;
        float f3;
        float beat;
        float fSin;
        float fExp;
        float voice;
        boolean compact;
        int i;
        int length;
        boolean z4;
        long wait;
        boolean wasListening;
        OrbThread orbThread = this;
        EglWindow egl = new EglWindow();
        if (!egl.open(orbThread.texture)) {
            Log.e("AtlasOrb", "No pude abrir OpenGL");
            return;
        }
        try {
            OrbRenderer renderer = new OrbRenderer();
            long last = System.nanoTime();
            LiveLook live = LiveLook.INSTANCE.idle();
            MascotPose lastPose2 = MascotPose.Idle;
            float[] cometSpin = new float[5];
            float rigY = 0.0f;
            float rigY2 = 0.0f;
            float rigX = 0.0f;
            MascotPose lastPose3 = lastPose2;
            float kick = 0.0f;
            float kick2 = 0.0f;
            long last2 = last;
            float time = 0.0f;
            while (orbThread.running && !isInterrupted()) {
                try {
                    long now = System.nanoTime();
                    float rigX2 = rigY2;
                    float rigY3 = rigY;
                    try {
                        float dt = Math.min(0.05f, (now - last2) / 1.0E9f);
                        float time2 = time + dt;
                        try {
                            MascotPose pose = orbThread.host.getPose();
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        if (pose != MascotPose.Listening) {
                                                            try {
                                                                if (pose != MascotPose.Alert && pose != MascotPose.Transcribing) {
                                                                    z = false;
                                                                }
                                                                listening = z;
                                                                if (pose == MascotPose.Talking) {
                                                                    z2 = true;
                                                                } else {
                                                                    z2 = false;
                                                                }
                                                                talking = z2;
                                                                if (pose != lastPose3) {
                                                                    if (lastPose3 != MascotPose.Listening || lastPose3 == MascotPose.Alert || lastPose3 == MascotPose.Transcribing) {
                                                                        wasListening = true;
                                                                    } else {
                                                                        wasListening = false;
                                                                    }
                                                                    if (listening && !wasListening && lastPose3 != MascotPose.Talking) {
                                                                        kick = 1.0f;
                                                                    }
                                                                    lastPose = pose;
                                                                } else {
                                                                    lastPose = lastPose3;
                                                                }
                                                                switch (WhenMappings.$EnumSwitchMapping$0[pose.ordinal()]) {
                                                                    case 1:
                                                                    case 2:
                                                                    case 3:
                                                                    case 4:
                                                                        mascotPose = pose;
                                                                        break;
                                                                    default:
                                                                        mascotPose = MascotPose.Idle;
                                                                        break;
                                                                }
                                                                Look look = AtlasOrbKt.lookOf(mascotPose);
                                                                float ease = 1.0f - ((float) Math.exp((-dt) * 3.5f));
                                                                live.lerp(look, ease);
                                                                spoken = orbThread.host.getVoice();
                                                                if (spoken < 0.0f && (listening || talking)) {
                                                                    f = spoken;
                                                                } else if (talking) {
                                                                    f = 0.35f;
                                                                } else {
                                                                    if (pose != MascotPose.Working) {
                                                                        try {
                                                                            if (pose == MascotPose.Writing) {
                                                                                if (pose == MascotPose.Thinking) {
                                                                                    f = 0.12f;
                                                                                } else if (listening) {
                                                                                    f = 0.06f;
                                                                                } else {
                                                                                    f = 0.0f;
                                                                                }
                                                                            }
                                                                        } catch (Throwable th) {
                                                                            th = th;
                                                                            renderer.release();
                                                                            egl.close();
                                                                            throw th;
                                                                        }
                                                                    }
                                                                    f = 0.22f;
                                                                }
                                                                target = f;
                                                                if (target > kick2) {
                                                                    f2 = 0.45f;
                                                                } else {
                                                                    f2 = 0.08f;
                                                                }
                                                                float rise = f2;
                                                                level = kick2 + ((target - kick2) * rise);
                                                                if (!listening || talking) {
                                                                    z3 = true;
                                                                } else {
                                                                    z3 = false;
                                                                }
                                                                voiced = z3;
                                                                if (voiced) {
                                                                    try {
                                                                        heard = Math.min(0.6f, 1.2f * level);
                                                                    } catch (Throwable th2) {
                                                                        th = th2;
                                                                        renderer.release();
                                                                        egl.close();
                                                                        throw th;
                                                                    }
                                                                } else {
                                                                    heard = 0.0f;
                                                                }
                                                                if (talking || level >= 0.04f) {
                                                                    fMax = 0.0f;
                                                                } else {
                                                                    fMax = Math.max(0.0f, ((float) Math.sin(time2 * 9.1f)) * ((float) Math.sin((3.7f * time2) + 1.0f))) * 0.5f;
                                                                }
                                                                float speech = fMax;
                                                                switch (WhenMappings.$EnumSwitchMapping$0[pose.ordinal()]) {
                                                                    case 2:
                                                                        f3 = 1.4f;
                                                                        break;
                                                                    case 3:
                                                                    case 4:
                                                                        f3 = 0.9f;
                                                                        break;
                                                                    default:
                                                                        f3 = 0.0f;
                                                                        break;
                                                                }
                                                                beat = f3;
                                                                if (listening || level >= 0.04f) {
                                                                    fSin = 0.0f;
                                                                } else {
                                                                    fSin = ((((float) Math.sin(2.6f * time2)) * 0.5f) + 0.5f) * 0.32f;
                                                                }
                                                                float listenPulse = fSin;
                                                                if (beat > 0.0f) {
                                                                    fExp = ((float) Math.exp((-((time2 % beat) / beat)) * 4.0f)) * 0.5f;
                                                                } else {
                                                                    fExp = 0.0f;
                                                                }
                                                                float rhythm = Math.max(listenPulse, fExp);
                                                                float kick3 = Math.max(0.0f, kick - (0.9f * dt));
                                                                voice = Math.min(0.6f, Math.max(Math.max(heard, speech), Math.max(rhythm, kick3 * 0.6f)));
                                                                float breath = (((float) Math.sin(time2 * 1.4f)) * 0.5f) + 0.5f;
                                                                float coreSpin = rigX + (dt * 0.15f);
                                                                if (!this.host.getCompact()) {
                                                                    try {
                                                                        if (this.viewW < 280) {
                                                                            compact = false;
                                                                        }
                                                                        length = AtlasOrbKt.ORBITS.length;
                                                                        for (i = 0; i < length; i++) {
                                                                            cometSpin[i] = cometSpin[i] + (AtlasOrbKt.ORBITS[i].getSpeed() * dt * ((live.getRingSpeed() * 1.4f) + 0.7f + (1.5f * voice)));
                                                                        }
                                                                        float rigY4 = rigY3 + (((this.pointerX * 0.22f) - rigY3) * ease);
                                                                        float rigX3 = rigX2 + (((this.pointerY * 0.16f) - rigX2) * ease);
                                                                        int i2 = this.viewW;
                                                                        int i3 = this.viewH;
                                                                        float f4 = (0.14f * voice) + 1.0f + (0.015f * breath);
                                                                        float rhythm2 = time2 * 0.3f;
                                                                        float fSin2 = ((float) Math.sin(rhythm2)) * 0.1f;
                                                                        float fCos = ((float) Math.cos(0.23f * time2)) * 0.15f;
                                                                        if (pose != MascotPose.Talking) {
                                                                            z4 = true;
                                                                        } else {
                                                                            z4 = false;
                                                                        }
                                                                        float[] cometSpin2 = cometSpin;
                                                                        renderer.draw(i2, i3, compact, time2, voice, breath, live, coreSpin, f4, cometSpin, fSin2, fCos, rigX3, rigY4, z4);
                                                                        egl.swap();
                                                                        wait = 16 - ((System.nanoTime() - now) / 1000000);
                                                                        if (wait > 0) {
                                                                            try {
                                                                                Thread.sleep(wait);
                                                                            } catch (InterruptedException e) {
                                                                            }
                                                                        }
                                                                        orbThread = this;
                                                                        last2 = now;
                                                                        time = time2;
                                                                        lastPose3 = lastPose;
                                                                        kick2 = level;
                                                                        rigX = coreSpin;
                                                                        kick = kick3;
                                                                        rigY = rigY4;
                                                                        rigY2 = rigX3;
                                                                        cometSpin = cometSpin2;
                                                                    } catch (Throwable th3) {
                                                                        th = th3;
                                                                        renderer.release();
                                                                        egl.close();
                                                                        throw th;
                                                                    }
                                                                }
                                                                compact = true;
                                                                length = AtlasOrbKt.ORBITS.length;
                                                                while (i < length) {
                                                                    cometSpin[i] = cometSpin[i] + (AtlasOrbKt.ORBITS[i].getSpeed() * dt * ((live.getRingSpeed() * 1.4f) + 0.7f + (1.5f * voice)));
                                                                }
                                                                float rigY5 = rigY3 + (((this.pointerX * 0.22f) - rigY3) * ease);
                                                                float rigX4 = rigX2 + (((this.pointerY * 0.16f) - rigX2) * ease);
                                                                int i4 = this.viewW;
                                                                int i5 = this.viewH;
                                                                float f5 = (0.14f * voice) + 1.0f + (0.015f * breath);
                                                                float rhythm3 = time2 * 0.3f;
                                                                float fSin3 = ((float) Math.sin(rhythm3)) * 0.1f;
                                                                float fCos2 = ((float) Math.cos(0.23f * time2)) * 0.15f;
                                                                if (pose != MascotPose.Talking) {
                                                                    z4 = true;
                                                                } else {
                                                                    z4 = false;
                                                                }
                                                                float[] cometSpin3 = cometSpin;
                                                                renderer.draw(i4, i5, compact, time2, voice, breath, live, coreSpin, f5, cometSpin, fSin3, fCos2, rigX4, rigY5, z4);
                                                                egl.swap();
                                                                wait = 16 - ((System.nanoTime() - now) / 1000000);
                                                                if (wait > 0) {
                                                                    Thread.sleep(wait);
                                                                }
                                                                orbThread = this;
                                                                last2 = now;
                                                                time = time2;
                                                                lastPose3 = lastPose;
                                                                kick2 = level;
                                                                rigX = coreSpin;
                                                                kick = kick3;
                                                                rigY = rigY5;
                                                                rigY2 = rigX4;
                                                                cometSpin = cometSpin3;
                                                            } catch (Throwable th4) {
                                                                th = th4;
                                                                renderer.release();
                                                                egl.close();
                                                                throw th;
                                                            }
                                                        }
                                                        if (!this.host.getCompact()) {
                                                            if (this.viewW < 280) {
                                                                compact = false;
                                                            }
                                                            length = AtlasOrbKt.ORBITS.length;
                                                            while (i < length) {
                                                                cometSpin[i] = cometSpin[i] + (AtlasOrbKt.ORBITS[i].getSpeed() * dt * ((live.getRingSpeed() * 1.4f) + 0.7f + (1.5f * voice)));
                                                            }
                                                            float rigY6 = rigY3 + (((this.pointerX * 0.22f) - rigY3) * ease);
                                                            float rigX5 = rigX2 + (((this.pointerY * 0.16f) - rigX2) * ease);
                                                            int i6 = this.viewW;
                                                            int i7 = this.viewH;
                                                            float f6 = (0.14f * voice) + 1.0f + (0.015f * breath);
                                                            float rhythm4 = time2 * 0.3f;
                                                            float fSin4 = ((float) Math.sin(rhythm4)) * 0.1f;
                                                            float fCos3 = ((float) Math.cos(0.23f * time2)) * 0.15f;
                                                            if (pose != MascotPose.Talking) {
                                                                z4 = true;
                                                            } else {
                                                                z4 = false;
                                                            }
                                                            float[] cometSpin4 = cometSpin;
                                                            renderer.draw(i6, i7, compact, time2, voice, breath, live, coreSpin, f6, cometSpin, fSin4, fCos3, rigX5, rigY6, z4);
                                                            egl.swap();
                                                            wait = 16 - ((System.nanoTime() - now) / 1000000);
                                                            if (wait > 0) {
                                                                Thread.sleep(wait);
                                                            }
                                                            orbThread = this;
                                                            last2 = now;
                                                            time = time2;
                                                            lastPose3 = lastPose;
                                                            kick2 = level;
                                                            rigX = coreSpin;
                                                            kick = kick3;
                                                            rigY = rigY6;
                                                            rigY2 = rigX5;
                                                            cometSpin = cometSpin4;
                                                        }
                                                        renderer.draw(i6, i7, compact, time2, voice, breath, live, coreSpin, f6, cometSpin, fSin4, fCos3, rigX5, rigY6, z4);
                                                        egl.swap();
                                                        wait = 16 - ((System.nanoTime() - now) / 1000000);
                                                        if (wait > 0) {
                                                            Thread.sleep(wait);
                                                        }
                                                        orbThread = this;
                                                        last2 = now;
                                                        time = time2;
                                                        lastPose3 = lastPose;
                                                        kick2 = level;
                                                        rigX = coreSpin;
                                                        kick = kick3;
                                                        rigY = rigY6;
                                                        rigY2 = rigX5;
                                                        cometSpin = cometSpin4;
                                                    } catch (Throwable th5) {
                                                        th = th5;
                                                        renderer.release();
                                                        egl.close();
                                                        throw th;
                                                    }
                                                    int i8 = this.viewW;
                                                    int i9 = this.viewH;
                                                    float f7 = (0.14f * voice) + 1.0f + (0.015f * breath);
                                                    float rhythm5 = time2 * 0.3f;
                                                    float fSin5 = ((float) Math.sin(rhythm5)) * 0.1f;
                                                    float fCos4 = ((float) Math.cos(0.23f * time2)) * 0.15f;
                                                    if (pose != MascotPose.Talking) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                    float[] cometSpin5 = cometSpin;
                                                } catch (Throwable th6) {
                                                    th = th6;
                                                }
                                                float rigX6 = rigX2 + (((this.pointerY * 0.16f) - rigX2) * ease);
                                            } catch (Throwable th7) {
                                                th = th7;
                                            }
                                            compact = true;
                                            length = AtlasOrbKt.ORBITS.length;
                                            while (i < length) {
                                                cometSpin[i] = cometSpin[i] + (AtlasOrbKt.ORBITS[i].getSpeed() * dt * ((live.getRingSpeed() * 1.4f) + 0.7f + (1.5f * voice)));
                                            }
                                            float rigY7 = rigY3 + (((this.pointerX * 0.22f) - rigY3) * ease);
                                        } catch (Throwable th8) {
                                            th = th8;
                                        }
                                        voice = Math.min(0.6f, Math.max(Math.max(heard, speech), Math.max(rhythm, kick3 * 0.6f)));
                                        float breath2 = (((float) Math.sin(time2 * 1.4f)) * 0.5f) + 0.5f;
                                        float coreSpin2 = rigX + (dt * 0.15f);
                                    } catch (Throwable th9) {
                                        th = th9;
                                    }
                                    switch (WhenMappings.$EnumSwitchMapping$0[pose.ordinal()]) {
                                        case 2:
                                            f3 = 1.4f;
                                            break;
                                        case 3:
                                        case 4:
                                            f3 = 0.9f;
                                            break;
                                        default:
                                            f3 = 0.0f;
                                            break;
                                    }
                                    beat = f3;
                                    if (listening) {
                                        fSin = 0.0f;
                                    } else {
                                        fSin = 0.0f;
                                    }
                                    float listenPulse2 = fSin;
                                    if (beat > 0.0f) {
                                        fExp = ((float) Math.exp((-((time2 % beat) / beat)) * 4.0f)) * 0.5f;
                                    } else {
                                        fExp = 0.0f;
                                    }
                                    float rhythm6 = Math.max(listenPulse2, fExp);
                                    float kick4 = Math.max(0.0f, kick - (0.9f * dt));
                                } catch (Throwable th10) {
                                    th = th10;
                                }
                                switch (WhenMappings.$EnumSwitchMapping$0[pose.ordinal()]) {
                                    case 1:
                                    case 2:
                                    case 3:
                                    case 4:
                                        mascotPose = pose;
                                        break;
                                    default:
                                        mascotPose = MascotPose.Idle;
                                        break;
                                }
                                Look look2 = AtlasOrbKt.lookOf(mascotPose);
                                float ease2 = 1.0f - ((float) Math.exp((-dt) * 3.5f));
                                live.lerp(look2, ease2);
                                spoken = orbThread.host.getVoice();
                                if (spoken < 0.0f) {
                                }
                                if (talking) {
                                    f = 0.35f;
                                } else {
                                    if (pose != MascotPose.Working) {
                                        if (pose == MascotPose.Writing) {
                                            if (pose == MascotPose.Thinking) {
                                                f = 0.12f;
                                            } else if (listening) {
                                                f = 0.06f;
                                            } else {
                                                f = 0.0f;
                                            }
                                        }
                                    }
                                    f = 0.22f;
                                }
                                target = f;
                                if (target > kick2) {
                                    f2 = 0.45f;
                                } else {
                                    f2 = 0.08f;
                                }
                                float rise2 = f2;
                                level = kick2 + ((target - kick2) * rise2);
                                if (listening) {
                                    z3 = true;
                                } else {
                                    z3 = true;
                                }
                                voiced = z3;
                                if (voiced) {
                                    heard = Math.min(0.6f, 1.2f * level);
                                } else {
                                    heard = 0.0f;
                                }
                                if (talking) {
                                    fMax = 0.0f;
                                } else {
                                    fMax = 0.0f;
                                }
                                float speech2 = fMax;
                            } catch (Throwable th11) {
                                th = th11;
                            }
                            z = true;
                            listening = z;
                            if (pose == MascotPose.Talking) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            talking = z2;
                            if (pose != lastPose3) {
                                if (lastPose3 != MascotPose.Listening) {
                                    wasListening = true;
                                } else {
                                    wasListening = true;
                                }
                                if (listening) {
                                    kick = 1.0f;
                                }
                                lastPose = pose;
                            } else {
                                lastPose = lastPose3;
                            }
                        } catch (Throwable th12) {
                            th = th12;
                        }
                    } catch (Throwable th13) {
                        th = th13;
                    }
                } catch (Throwable th14) {
                    th = th14;
                }
            }
            renderer.release();
            egl.close();
        } catch (Exception error) {
            Log.e("AtlasOrb", "Shader", error);
            egl.close();
        }
    }
}
