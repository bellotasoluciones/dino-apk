package com.dino.prueba;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReminderCallTexts.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0002\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\r¨\u0006\u0016"}, d2 = {"Lcom/dino/prueba/ReminderCallTexts;", "", "incoming", "", "answer", "decline", "hangUp", "connecting", "speaking", "listening", "goChat", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAnswer", "()Ljava/lang/String;", "getConnecting", "getDecline", "getGoChat", "getHangUp", "getIncoming", "getListening", "getSpeaking", "Companion", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ReminderCallTexts {
    public static final int $stable = 0;
    private final String answer;
    private final String connecting;
    private final String decline;
    private final String goChat;
    private final String hangUp;
    private final String incoming;
    private final String listening;
    private final String speaking;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final ReminderCallTexts es = new ReminderCallTexts("Recordatorio", "Contestar", "Colgar", "Colgar", "Conectando…", "Te lo estoy diciendo", "Habla cuando quieras", "Ir al chat");
    private static final ReminderCallTexts en = new ReminderCallTexts("Reminder", "Answer", "Decline", "Hang up", "Connecting…", "I'm telling you now", "Speak whenever you want", "Go to chat");
    private static final ReminderCallTexts hi = new ReminderCallTexts("रिमाइंडर", "उठाएँ", "काटें", "कॉल काटें", "जुड़ रहा है…", "अभी बता रहा हूँ", "जब चाहें बोलें", "चैट पर जाएँ");

    public ReminderCallTexts(String incoming, String answer, String decline, String hangUp, String connecting, String speaking, String listening, String goChat) {
        Intrinsics.checkNotNullParameter(incoming, "incoming");
        Intrinsics.checkNotNullParameter(answer, "answer");
        Intrinsics.checkNotNullParameter(decline, "decline");
        Intrinsics.checkNotNullParameter(hangUp, "hangUp");
        Intrinsics.checkNotNullParameter(connecting, "connecting");
        Intrinsics.checkNotNullParameter(speaking, "speaking");
        Intrinsics.checkNotNullParameter(listening, "listening");
        Intrinsics.checkNotNullParameter(goChat, "goChat");
        this.incoming = incoming;
        this.answer = answer;
        this.decline = decline;
        this.hangUp = hangUp;
        this.connecting = connecting;
        this.speaking = speaking;
        this.listening = listening;
        this.goChat = goChat;
    }

    public final String getIncoming() {
        return this.incoming;
    }

    public final String getAnswer() {
        return this.answer;
    }

    public final String getDecline() {
        return this.decline;
    }

    public final String getHangUp() {
        return this.hangUp;
    }

    public final String getConnecting() {
        return this.connecting;
    }

    public final String getSpeaking() {
        return this.speaking;
    }

    public final String getListening() {
        return this.listening;
    }

    public final String getGoChat() {
        return this.goChat;
    }

    /* JADX INFO: compiled from: ReminderCallTexts.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/dino/prueba/ReminderCallTexts$Companion;", "", "()V", "en", "Lcom/dino/prueba/ReminderCallTexts;", "es", "hi", "of", "lang", "", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ReminderCallTexts of(String lang) {
            Intrinsics.checkNotNullParameter(lang, "lang");
            if (Intrinsics.areEqual(lang, "en")) {
                return ReminderCallTexts.en;
            }
            return Intrinsics.areEqual(lang, "hi") ? ReminderCallTexts.hi : ReminderCallTexts.es;
        }
    }
}
