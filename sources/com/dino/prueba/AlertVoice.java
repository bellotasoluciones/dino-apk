package com.dino.prueba;

import android.content.Context;
import android.speech.tts.TextToSpeech;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AlertHub.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0004J \u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0004H\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/dino/prueba/AlertVoice;", "", "()V", "pending", "", "ready", "", "tts", "Landroid/speech/tts/TextToSpeech;", "say", "", "context", "Landroid/content/Context;", "phrase", "speakNow", "engine", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
final class AlertVoice {
    public static final AlertVoice INSTANCE = new AlertVoice();
    private static String pending;
    private static boolean ready;
    private static TextToSpeech tts;

    private AlertVoice() {
    }

    public final synchronized void say(final Context context, String phrase) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(phrase, "phrase");
        TextToSpeech current = tts;
        if (current != null && ready) {
            speakNow(context, current, phrase);
            return;
        }
        pending = phrase;
        if (current != null) {
            return;
        }
        tts = new TextToSpeech(context, new TextToSpeech.OnInitListener() { // from class: com.dino.prueba.AlertVoice$$ExternalSyntheticLambda0
            @Override // android.speech.tts.TextToSpeech.OnInitListener
            public final void onInit(int i) {
                AlertVoice.say$lambda$0(context, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void say$lambda$0(Context $context, int status) {
        Intrinsics.checkNotNullParameter($context, "$context");
        boolean z = true;
        ready = status == 0;
        TextToSpeech engine = tts;
        if (engine == null) {
            return;
        }
        String text = pending;
        pending = null;
        if (ready) {
            String str = text;
            if (str != null && !kotlin.text.StringsKt.isBlank(str)) {
                z = false;
            }
            if (!z) {
                INSTANCE.speakNow($context, engine, text);
            }
        }
    }

    private final void speakNow(Context context, TextToSpeech engine, String phrase) {
        Locale locale;
        String lang = new UserStore(context).language();
        if (Intrinsics.areEqual(lang, "en")) {
            locale = Locale.US;
        } else if (Intrinsics.areEqual(lang, "hi")) {
            locale = new Locale("hi", "IN");
        } else {
            locale = new Locale("es", "CO");
        }
        engine.setLanguage(locale);
        engine.speak(phrase, 0, null, "dino-alerta");
    }
}
