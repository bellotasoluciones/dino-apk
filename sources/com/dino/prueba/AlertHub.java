package com.dino.prueba;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AlertHub.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000f\u001a\u00020\u0004J&\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0004J\u0016\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0015R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\b¨\u0006\u0019"}, d2 = {"Lcom/dino/prueba/AlertHub;", "", "()V", "calling", "", "getCalling", "()Z", "setCalling", "(Z)V", "chatting", "getChatting", "setChatting", "foreground", "getForeground", "setForeground", "busy", "notice", "", "context", "Landroid/content/Context;", "title", "", "body", "speak", "phrase", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AlertHub {
    private static volatile boolean calling;
    private static volatile boolean chatting;
    private static volatile boolean foreground;
    public static final AlertHub INSTANCE = new AlertHub();
    public static final int $stable = 8;

    private AlertHub() {
    }

    public final boolean getForeground() {
        return foreground;
    }

    public final void setForeground(boolean z) {
        foreground = z;
    }

    public final boolean getCalling() {
        return calling;
    }

    public final void setCalling(boolean z) {
        calling = z;
    }

    public final boolean getChatting() {
        return chatting;
    }

    public final void setChatting(boolean z) {
        chatting = z;
    }

    public final boolean busy() {
        return calling || chatting;
    }

    public final void speak(Context context, final String phrase) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(phrase, "phrase");
        if (kotlin.text.StringsKt.isBlank(phrase)) {
            return;
        }
        final Context app = context.getApplicationContext();
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.dino.prueba.AlertHub$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                AlertHub.speak$lambda$0(app, phrase);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void speak$lambda$0(Context $app, String $phrase) {
        Intrinsics.checkNotNullParameter($phrase, "$phrase");
        AlertVoice alertVoice = AlertVoice.INSTANCE;
        Intrinsics.checkNotNull($app);
        alertVoice.say($app, $phrase);
    }

    public final void notice(Context context, String title, String body, boolean speak) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(body, "body");
        AlertBeep.INSTANCE.play();
        DinoAlerts.INSTANCE.show(context, title, body);
        if (speak) {
            speak(context, body);
        }
    }
}
