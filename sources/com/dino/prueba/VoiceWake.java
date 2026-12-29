package com.dino.prueba;

import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.speech.RecognitionListener;
import android.speech.SpeechRecognizer;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;

/* JADX INFO: compiled from: VoiceWake.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000g\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e*\u0001\u001e\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010#\u001a\u00020\u00182\u0006\u0010$\u001a\u00020\u0004H\u0002J\u0006\u0010%\u001a\u00020\u0018J\u0010\u0010&\u001a\u00020\u00182\u0006\u0010$\u001a\u00020\u0004H\u0002J\u0018\u0010'\u001a\u00020\u00182\u0006\u0010$\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\fH\u0002J\u0012\u0010)\u001a\u00020\b2\b\u0010*\u001a\u0004\u0018\u00010+H\u0002J\b\u0010,\u001a\u00020\u0018H\u0002J\b\u0010-\u001a\u00020\u0018H\u0002J\u0010\u0010.\u001a\u00020\u00182\u0006\u0010$\u001a\u00020\u0004H\u0002J\u000e\u0010/\u001a\u00020\n2\u0006\u00100\u001a\u00020\nJ,\u00101\u001a\u00020\u00182\u0006\u0010$\u001a\u00020\u00042\u0006\u00100\u001a\u00020\n2\u0006\u00102\u001a\u00020\n2\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017J\u0006\u00104\u001a\u00020\u0018J\u0016\u00105\u001a\b\u0012\u0004\u0012\u00020\n0\"2\u0006\u00106\u001a\u00020\nH\u0002J\u0010\u00107\u001a\u00020\u00182\u0006\u0010$\u001a\u00020\u0004H\u0002J\b\u00108\u001a\u00020\u0018H\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000e@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001fR \u0010 \u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\"0!X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/dino/prueba/VoiceWake;", "", "()V", "app", "Landroid/content/Context;", "hushStreams", "", "hushed", "", "language", "", "lastPulse", "", "<set-?>", "", "level", "getLevel", "()F", "listening", "main", "Landroid/os/Handler;", "mascot", "onName", "Lkotlin/Function0;", "", "recognizer", "Landroid/speech/SpeechRecognizer;", "running", "savedVolume", "watch", "com/dino/prueba/VoiceWake$watch$1", "Lcom/dino/prueba/VoiceWake$watch$1;", "words", "", "", "hush", "context", "kick", "listen", "listenLater", "waitMs", "matches", "bundle", "Landroid/os/Bundle;", "pulse", "release", "restart", "spoken", "mascotId", "start", "lang", "heard", "stop", "tokens", "phrase", "unhush", "wake", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class VoiceWake {
    public static final int $stable;
    private static Context app;
    private static boolean hushed;
    private static long lastPulse;
    private static volatile float level;
    private static boolean listening;
    private static SpeechRecognizer recognizer;
    private static boolean running;
    private static final int[] savedVolume;
    private static final VoiceWake$watch$1 watch;
    public static final VoiceWake INSTANCE = new VoiceWake();
    private static final Map<String, List<String>> words = MapsKt.mapOf(new Pair[]{TuplesKt.to("dino", CollectionsKt.listOf(new String[]{"dino", "dina"})), TuplesKt.to("luna", CollectionsKt.listOf(new String[]{"luna", "lunas"})), TuplesKt.to("panter", CollectionsKt.listOf(new String[]{"panter", "panther"})), TuplesKt.to("atlas", CollectionsKt.listOf("atlas")), TuplesKt.to("sara", CollectionsKt.listOf("sara"))});
    private static final Handler main = new Handler(Looper.getMainLooper());
    private static String mascot = "dino";
    private static String language = "es";
    private static Function0<Unit> onName = new Function0<Unit>() { // from class: com.dino.prueba.VoiceWake$onName$1
        public /* bridge */ /* synthetic */ Object invoke() {
            m456invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m456invoke() {
        }
    };
    private static final int[] hushStreams = {1, 5, 3};

    private VoiceWake() {
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [com.dino.prueba.VoiceWake$watch$1] */
    static {
        int length = hushStreams.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = -1;
        }
        savedVolume = iArr;
        watch = new Runnable() { // from class: com.dino.prueba.VoiceWake$watch$1
            @Override // java.lang.Runnable
            public void run() {
                Context context;
                if (VoiceWake.running && (context = VoiceWake.app) != null) {
                    VoiceWake.INSTANCE.hush(context);
                    if (System.currentTimeMillis() - VoiceWake.lastPulse > 12000) {
                        VoiceWake.INSTANCE.restart(context);
                    }
                    VoiceWake.main.postDelayed(this, 8000L);
                }
            }
        };
        $stable = 8;
    }

    public final float getLevel() {
        return level;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x003c A[ORIG_RETURN, RETURN] */
    public final String spoken(String mascotId) {
        Intrinsics.checkNotNullParameter(mascotId, "mascotId");
        switch (mascotId) {
            case "panter":
                return "Panter";
            case "luna":
                return "Luna";
            case "sara":
                return "Sara IA";
            case "atlas":
                return "Atlas";
            default:
                return "Dino";
        }
    }

    public final void start(Context context, String mascotId, String lang, Function0<Unit> heard) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mascotId, "mascotId");
        Intrinsics.checkNotNullParameter(lang, "lang");
        Intrinsics.checkNotNullParameter(heard, "heard");
        String lowerCase = mascotId.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        mascot = lowerCase;
        language = lang;
        onName = heard;
        app = context.getApplicationContext();
        if (SpeechRecognizer.isRecognitionAvailable(context)) {
            if (running) {
                kick();
                return;
            }
            running = true;
            lastPulse = System.currentTimeMillis();
            Context context2 = app;
            if (context2 == null) {
                return;
            }
            hush(context2);
            main.removeCallbacks(watch);
            main.post(new Runnable() { // from class: com.dino.prueba.VoiceWake$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    VoiceWake.start$lambda$0();
                }
            });
            main.postDelayed(watch, 3000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$0() {
        VoiceWake voiceWake = INSTANCE;
        Context context = app;
        if (context == null) {
            return;
        }
        voiceWake.listen(context);
    }

    public final void kick() {
        final Context context = app;
        if (context != null && running) {
            main.post(new Runnable() { // from class: com.dino.prueba.VoiceWake$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    VoiceWake.kick$lambda$1(context);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void kick$lambda$1(Context $context) {
        Intrinsics.checkNotNullParameter($context, "$context");
        if (running) {
            INSTANCE.hush($context);
            if (recognizer == null || System.currentTimeMillis() - lastPulse > 2500) {
                INSTANCE.restart($context);
            }
        }
    }

    public final void stop() {
        running = false;
        level = 0.0f;
        main.removeCallbacks(watch);
        main.post(new Runnable() { // from class: com.dino.prueba.VoiceWake$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                VoiceWake.stop$lambda$3();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void stop$lambda$3() {
        INSTANCE.release();
        Context it = app;
        if (it != null) {
            INSTANCE.unhush(it);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void restart(Context context) {
        if (running) {
            release();
            lastPulse = System.currentTimeMillis();
            listen(context);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void release() {
        Unit unit;
        Unit unit2;
        listening = false;
        try {
            Result.Companion companion = Result.Companion;
            VoiceWake voiceWake = this;
            SpeechRecognizer speechRecognizer = recognizer;
            if (speechRecognizer != null) {
                speechRecognizer.cancel();
                unit2 = Unit.INSTANCE;
            } else {
                unit2 = null;
            }
            Result.constructor-impl(unit2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        try {
            Result.Companion companion3 = Result.Companion;
            VoiceWake voiceWake2 = this;
            SpeechRecognizer speechRecognizer2 = recognizer;
            if (speechRecognizer2 != null) {
                speechRecognizer2.destroy();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th2));
        }
        recognizer = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void listenLater(final Context context, long waitMs) {
        if (running) {
            listening = false;
            main.postDelayed(new Runnable() { // from class: com.dino.prueba.VoiceWake$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    VoiceWake.listenLater$lambda$6(context);
                }
            }, waitMs);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listenLater$lambda$6(Context $context) {
        Intrinsics.checkNotNullParameter($context, "$context");
        INSTANCE.listen($context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void pulse() {
        lastPulse = System.currentTimeMillis();
    }

    private final void listen(final Context context) {
        String locale;
        Object obj;
        if (!running || listening) {
            return;
        }
        pulse();
        hush(context);
        listening = true;
        SpeechRecognizer created = recognizer;
        if (created == null) {
            created = SpeechRecognizer.createSpeechRecognizer(context);
            recognizer = created;
            created.setRecognitionListener(new RecognitionListener() { // from class: com.dino.prueba.VoiceWake$listen$speech$1$1
                @Override // android.speech.RecognitionListener
                public void onReadyForSpeech(Bundle params) {
                    VoiceWake.INSTANCE.pulse();
                }

                @Override // android.speech.RecognitionListener
                public void onBeginningOfSpeech() {
                    VoiceWake.INSTANCE.pulse();
                }

                @Override // android.speech.RecognitionListener
                public void onRmsChanged(float rmsdB) {
                    VoiceWake voiceWake = VoiceWake.INSTANCE;
                    VoiceWake.level = RangesKt.coerceIn((2.0f + rmsdB) / 12.0f, 0.0f, 1.0f);
                }

                @Override // android.speech.RecognitionListener
                public void onBufferReceived(byte[] buffer) {
                    VoiceWake.INSTANCE.pulse();
                }

                @Override // android.speech.RecognitionListener
                public void onEndOfSpeech() {
                    VoiceWake.INSTANCE.pulse();
                }

                @Override // android.speech.RecognitionListener
                public void onEvent(int eventType, Bundle params) {
                    VoiceWake.INSTANCE.pulse();
                }

                @Override // android.speech.RecognitionListener
                public void onError(int error) {
                    VoiceWake.INSTANCE.pulse();
                    boolean quiet = error == 7 || error == 6;
                    if (!quiet) {
                        VoiceWake.INSTANCE.release();
                    }
                    VoiceWake.INSTANCE.listenLater(context, quiet ? 450L : 900L);
                }

                @Override // android.speech.RecognitionListener
                public void onPartialResults(Bundle partialResults) {
                    VoiceWake.INSTANCE.pulse();
                    if (VoiceWake.INSTANCE.matches(partialResults)) {
                        VoiceWake.INSTANCE.wake();
                    }
                }

                @Override // android.speech.RecognitionListener
                public void onResults(Bundle results) {
                    VoiceWake.INSTANCE.pulse();
                    if (VoiceWake.INSTANCE.matches(results)) {
                        VoiceWake.INSTANCE.wake();
                    } else {
                        VoiceWake.INSTANCE.listenLater(context, 450L);
                    }
                }
            });
        }
        String str = language;
        if (Intrinsics.areEqual(str, "en")) {
            locale = "en-US";
        } else {
            locale = Intrinsics.areEqual(str, "hi") ? "hi-IN" : "es-ES";
        }
        Intent intent = new Intent("android.speech.action.RECOGNIZE_SPEECH").putExtra("android.speech.extra.LANGUAGE_MODEL", "free_form").putExtra("android.speech.extra.LANGUAGE", locale).putExtra("android.speech.extra.PARTIAL_RESULTS", true).putExtra("android.speech.extra.MAX_RESULTS", 3).putExtra("android.speech.extras.SPEECH_INPUT_MINIMUM_LENGTH_MILLIS", 60000).putExtra("android.speech.extras.SPEECH_INPUT_COMPLETE_SILENCE_LENGTH_MILLIS", 8000).putExtra("android.speech.extras.SPEECH_INPUT_POSSIBLY_COMPLETE_SILENCE_LENGTH_MILLIS", 8000);
        Intrinsics.checkNotNullExpressionValue(intent, "putExtra(...)");
        try {
            Result.Companion companion = Result.Companion;
            VoiceWake voiceWake = this;
            created.startListening(intent);
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.exceptionOrNull-impl(obj) != null) {
            INSTANCE.release();
            INSTANCE.listenLater(context, 900L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hush(Context context) {
        AudioManager audio = (AudioManager) context.getSystemService(AudioManager.class);
        if (audio == null) {
            return;
        }
        hushed = true;
        int[] $this$forEachIndexed$iv = hushStreams;
        int index$iv = 0;
        int length = $this$forEachIndexed$iv.length;
        int i = 0;
        while (i < length) {
            int item$iv = $this$forEachIndexed$iv[i];
            int index$iv2 = index$iv + 1;
            int index = index$iv;
            VoiceWake voiceWake = INSTANCE;
            try {
                Result.Companion companion = Result.Companion;
                int current = audio.getStreamVolume(item$iv);
                if (savedVolume[index] < 0) {
                    savedVolume[index] = current;
                }
                if (current > 0) {
                    audio.setStreamVolume(item$iv, 0, 0);
                }
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            i++;
            index$iv = index$iv2;
        }
    }

    private final void unhush(Context context) {
        if (hushed) {
            hushed = false;
            AudioManager audio = (AudioManager) context.getSystemService(AudioManager.class);
            if (audio == null) {
                return;
            }
            int[] $this$forEachIndexed$iv = hushStreams;
            int index$iv = 0;
            int length = $this$forEachIndexed$iv.length;
            int i = 0;
            while (i < length) {
                int item$iv = $this$forEachIndexed$iv[i];
                int index$iv2 = index$iv + 1;
                int volume = savedVolume[index$iv];
                savedVolume[index$iv] = -1;
                if (volume >= 0) {
                    VoiceWake voiceWake = INSTANCE;
                    try {
                        Result.Companion companion = Result.Companion;
                        audio.setStreamVolume(item$iv, volume, 0);
                        Result.constructor-impl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        Result.constructor-impl(ResultKt.createFailure(th));
                    }
                }
                i++;
                index$iv = index$iv2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:68:0x0146 A[LOOP:0: B:18:0x0042->B:68:0x0146, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:71:0x0144 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v20 */
    public final boolean matches(Bundle bundle) {
        boolean z;
        boolean z2;
        List said;
        List wanted;
        ?? r0;
        List wanted2;
        boolean z3;
        List said2 = bundle != null ? bundle.getStringArrayList("results_recognition") : null;
        if (said2 == null) {
            said2 = CollectionsKt.emptyList();
        }
        List wanted3 = words.get(mascot);
        if (wanted3 == null) {
            wanted3 = CollectionsKt.listOf(mascot);
        }
        List $this$any$iv = said2;
        if (($this$any$iv instanceof Collection) && $this$any$iv.isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            String phrase = (String) element$iv;
            VoiceWake voiceWake = INSTANCE;
            Intrinsics.checkNotNull(phrase);
            Iterable iterable = voiceWake.tokens(phrase);
            Iterable $this$any$iv2 = iterable;
            if (!($this$any$iv2 instanceof Collection) || !((Collection) $this$any$iv2).isEmpty()) {
                Iterator it = $this$any$iv2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    Object element$iv2 = it.next();
                    String token = (String) element$iv2;
                    List $this$any$iv3 = wanted3;
                    if (!($this$any$iv3 instanceof Collection) || !$this$any$iv3.isEmpty()) {
                        Iterator it2 = $this$any$iv3.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                z2 = false;
                                break;
                            }
                            Object element$iv3 = it2.next();
                            String it3 = (String) element$iv3;
                            if (Intrinsics.areEqual(it3, token)) {
                                z2 = true;
                                break;
                            }
                        }
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
            }
            if (z) {
                said = said2;
                wanted = wanted3;
            } else {
                List $this$any$iv4 = wanted3;
                int $i$f$any = 0;
                if (($this$any$iv4 instanceof Collection) && $this$any$iv4.isEmpty()) {
                    said = said2;
                    wanted = wanted3;
                    wanted2 = null;
                    z3 = false;
                } else {
                    Iterator it4 = $this$any$iv4.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            said = said2;
                            wanted = wanted3;
                            wanted2 = null;
                            z3 = false;
                            break;
                        }
                        Object element$iv4 = it4.next();
                        String word = (String) element$iv4;
                        Iterable $this$any$iv5 = $this$any$iv4;
                        int $i$f$any2 = $i$f$any;
                        said = said2;
                        wanted = wanted3;
                        wanted2 = null;
                        if (kotlin.text.StringsKt.contains$default(CollectionsKt.joinToString$default(iterable, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), word, false, 2, (Object) null)) {
                            z3 = true;
                            break;
                        }
                        $this$any$iv4 = $this$any$iv5;
                        $i$f$any = $i$f$any2;
                        wanted3 = wanted;
                        said2 = said;
                    }
                }
                if (!z3) {
                    r0 = wanted2;
                }
                if (r0 != 0) {
                    return true;
                }
                wanted3 = wanted;
                said2 = said;
            }
            r0 = 1;
            if (r0 != 0) {
                return true;
            }
            wanted3 = wanted;
            said2 = said;
        }
        return false;
    }

    private final List<String> tokens(String phrase) {
        String strNormalize = Normalizer.normalize(phrase, Normalizer.Form.NFD);
        Intrinsics.checkNotNullExpressionValue(strNormalize, "normalize(...)");
        String plain = new Regex("\\p{Mn}+").replace(strNormalize, "").toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(plain, "toLowerCase(...)");
        Iterable $this$filter$iv = new Regex("[^\\p{L}\\p{N}]+").split(plain, 0);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            if (!kotlin.text.StringsKt.isBlank(it)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void wake() {
        if (running) {
            running = false;
            listening = false;
            main.removeCallbacks(watch);
            release();
            Context it = app;
            if (it != null) {
                INSTANCE.unhush(it);
            }
            final Function0<Unit> function0 = onName;
            main.post(new Runnable() { // from class: com.dino.prueba.VoiceWake$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    VoiceWake.wake$lambda$20(function0);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wake$lambda$20(Function0 $fire) {
        Intrinsics.checkNotNullParameter($fire, "$fire");
        $fire.invoke();
    }
}
