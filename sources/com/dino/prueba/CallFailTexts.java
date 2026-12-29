package com.dino.prueba;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CallFailTexts.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0001#B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JO\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001J\u000e\u0010!\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006$"}, d2 = {"Lcom/dino/prueba/CallFailTexts;", "", "failedWhy", "", "micBusy", "keyRejected", "quota", "network", "tooLong", "liveDenied", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFailedWhy", "()Ljava/lang/String;", "getKeyRejected", "getLiveDenied", "getMicBusy", "getNetwork", "getQuota", "getTooLong", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "why", "reason", "Companion", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class CallFailTexts {
    public static final int $stable = 0;
    private final String failedWhy;
    private final String keyRejected;
    private final String liveDenied;
    private final String micBusy;
    private final String network;
    private final String quota;
    private final String tooLong;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final CallFailTexts es = new CallFailTexts("No pude abrir la llamada. {why}", "El micrófono no se pudo usar.", "ChatGPT rechazó la clave.", "ChatGPT no tiene cupo ahora.", "No hubo conexión con ChatGPT.", "Las instrucciones de la llamada eran demasiado largas.", "Esta clave de ChatGPT no puede usar las llamadas.");
    private static final CallFailTexts en = new CallFailTexts("I could not open the call. {why}", "The microphone could not be used.", "ChatGPT rejected the key.", "ChatGPT is out of quota right now.", "There was no connection to ChatGPT.", "The call instructions were too long.", "This ChatGPT key cannot use calls.");
    private static final CallFailTexts hi = new CallFailTexts("कॉल नहीं खुल सकी। {why}", "माइक्रोफ़ोन इस्तेमाल नहीं हो सका।", "ChatGPT ने चाबी अस्वीकार की।", "ChatGPT की सीमा अभी खत्म है।", "ChatGPT से कनेक्शन नहीं हुआ।", "कॉल के निर्देश बहुत लंबे थे।", "यह ChatGPT चाबी कॉल नहीं चला सकती।");

    public static /* synthetic */ CallFailTexts copy$default(CallFailTexts callFailTexts, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        if ((i & 1) != 0) {
            str = callFailTexts.failedWhy;
        }
        if ((i & 2) != 0) {
            str2 = callFailTexts.micBusy;
        }
        String str8 = str2;
        if ((i & 4) != 0) {
            str3 = callFailTexts.keyRejected;
        }
        String str9 = str3;
        if ((i & 8) != 0) {
            str4 = callFailTexts.quota;
        }
        String str10 = str4;
        if ((i & 16) != 0) {
            str5 = callFailTexts.network;
        }
        String str11 = str5;
        if ((i & 32) != 0) {
            str6 = callFailTexts.tooLong;
        }
        String str12 = str6;
        if ((i & 64) != 0) {
            str7 = callFailTexts.liveDenied;
        }
        return callFailTexts.copy(str, str8, str9, str10, str11, str12, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFailedWhy() {
        return this.failedWhy;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMicBusy() {
        return this.micBusy;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getKeyRejected() {
        return this.keyRejected;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getQuota() {
        return this.quota;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getNetwork() {
        return this.network;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTooLong() {
        return this.tooLong;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getLiveDenied() {
        return this.liveDenied;
    }

    public final CallFailTexts copy(String failedWhy, String micBusy, String keyRejected, String quota, String network, String tooLong, String liveDenied) {
        Intrinsics.checkNotNullParameter(failedWhy, "failedWhy");
        Intrinsics.checkNotNullParameter(micBusy, "micBusy");
        Intrinsics.checkNotNullParameter(keyRejected, "keyRejected");
        Intrinsics.checkNotNullParameter(quota, "quota");
        Intrinsics.checkNotNullParameter(network, "network");
        Intrinsics.checkNotNullParameter(tooLong, "tooLong");
        Intrinsics.checkNotNullParameter(liveDenied, "liveDenied");
        return new CallFailTexts(failedWhy, micBusy, keyRejected, quota, network, tooLong, liveDenied);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CallFailTexts)) {
            return false;
        }
        CallFailTexts callFailTexts = (CallFailTexts) other;
        return Intrinsics.areEqual(this.failedWhy, callFailTexts.failedWhy) && Intrinsics.areEqual(this.micBusy, callFailTexts.micBusy) && Intrinsics.areEqual(this.keyRejected, callFailTexts.keyRejected) && Intrinsics.areEqual(this.quota, callFailTexts.quota) && Intrinsics.areEqual(this.network, callFailTexts.network) && Intrinsics.areEqual(this.tooLong, callFailTexts.tooLong) && Intrinsics.areEqual(this.liveDenied, callFailTexts.liveDenied);
    }

    public int hashCode() {
        return (((((((((((this.failedWhy.hashCode() * 31) + this.micBusy.hashCode()) * 31) + this.keyRejected.hashCode()) * 31) + this.quota.hashCode()) * 31) + this.network.hashCode()) * 31) + this.tooLong.hashCode()) * 31) + this.liveDenied.hashCode();
    }

    public String toString() {
        return "CallFailTexts(failedWhy=" + this.failedWhy + ", micBusy=" + this.micBusy + ", keyRejected=" + this.keyRejected + ", quota=" + this.quota + ", network=" + this.network + ", tooLong=" + this.tooLong + ", liveDenied=" + this.liveDenied + ")";
    }

    public CallFailTexts(String failedWhy, String micBusy, String keyRejected, String quota, String network, String tooLong, String liveDenied) {
        Intrinsics.checkNotNullParameter(failedWhy, "failedWhy");
        Intrinsics.checkNotNullParameter(micBusy, "micBusy");
        Intrinsics.checkNotNullParameter(keyRejected, "keyRejected");
        Intrinsics.checkNotNullParameter(quota, "quota");
        Intrinsics.checkNotNullParameter(network, "network");
        Intrinsics.checkNotNullParameter(tooLong, "tooLong");
        Intrinsics.checkNotNullParameter(liveDenied, "liveDenied");
        this.failedWhy = failedWhy;
        this.micBusy = micBusy;
        this.keyRejected = keyRejected;
        this.quota = quota;
        this.network = network;
        this.tooLong = tooLong;
        this.liveDenied = liveDenied;
    }

    public final String getFailedWhy() {
        return this.failedWhy;
    }

    public final String getMicBusy() {
        return this.micBusy;
    }

    public final String getKeyRejected() {
        return this.keyRejected;
    }

    public final String getQuota() {
        return this.quota;
    }

    public final String getNetwork() {
        return this.network;
    }

    public final String getTooLong() {
        return this.tooLong;
    }

    public final String getLiveDenied() {
        return this.liveDenied;
    }

    public final String why(String reason) {
        String clear;
        String detail;
        Intrinsics.checkNotNullParameter(reason, "reason");
        String clean = kotlin.text.StringsKt.trim(reason).toString();
        String low = clean.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(low, "toLowerCase(...)");
        if (kotlin.text.StringsKt.contains$default(low, "audiorecord", false, 2, (Object) null) || kotlin.text.StringsKt.contains$default(low, "audio record", false, 2, (Object) null) || kotlin.text.StringsKt.contains$default(low, "microphone", false, 2, (Object) null) || kotlin.text.StringsKt.contains$default(low, "micrófono", false, 2, (Object) null) || (kotlin.text.StringsKt.contains$default(low, "permission", false, 2, (Object) null) && (kotlin.text.StringsKt.contains$default(low, "record", false, 2, (Object) null) || kotlin.text.StringsKt.contains$default(low, "audio", false, 2, (Object) null) || kotlin.text.StringsKt.contains$default(low, "mic", false, 2, (Object) null)))) {
            clear = this.micBusy;
        } else if (kotlin.text.StringsKt.contains$default(low, "incorrect api key", false, 2, (Object) null) || kotlin.text.StringsKt.contains$default(low, "invalid api key", false, 2, (Object) null) || kotlin.text.StringsKt.contains$default(low, "invalid_api_key", false, 2, (Object) null) || kotlin.text.StringsKt.contains$default(low, "unauthorized", false, 2, (Object) null) || kotlin.text.StringsKt.contains$default(low, "http 401", false, 2, (Object) null) || kotlin.text.StringsKt.contains$default(low, "http 403", false, 2, (Object) null)) {
            clear = this.keyRejected;
        } else if (kotlin.text.StringsKt.contains$default(low, "quota", false, 2, (Object) null) || kotlin.text.StringsKt.contains$default(low, "rate limit", false, 2, (Object) null) || kotlin.text.StringsKt.contains$default(low, "insufficient_quota", false, 2, (Object) null) || kotlin.text.StringsKt.contains$default(low, "http 429", false, 2, (Object) null)) {
            clear = this.quota;
        } else if (kotlin.text.StringsKt.contains$default(low, "unable to resolve", false, 2, (Object) null) || kotlin.text.StringsKt.contains$default(low, "failed to connect", false, 2, (Object) null) || kotlin.text.StringsKt.contains$default(low, "timeout", false, 2, (Object) null) || kotlin.text.StringsKt.contains$default(low, "timed out", false, 2, (Object) null) || kotlin.text.StringsKt.contains$default(low, "network", false, 2, (Object) null) || kotlin.text.StringsKt.contains$default(low, "unreachable", false, 2, (Object) null) || kotlin.text.StringsKt.contains$default(low, "unknownhost", false, 2, (Object) null)) {
            clear = this.network;
        } else if (kotlin.text.StringsKt.contains$default(low, "16384", false, 2, (Object) null) || kotlin.text.StringsKt.contains$default(low, "must not exceed", false, 2, (Object) null) || kotlin.text.StringsKt.contains$default(low, "too long", false, 2, (Object) null)) {
            clear = this.tooLong;
        } else if (kotlin.text.StringsKt.contains$default(low, "does not have access", false, 2, (Object) null) || kotlin.text.StringsKt.contains$default(low, "not allowed to use", false, 2, (Object) null) || kotlin.text.StringsKt.contains$default(low, "model_not_found", false, 2, (Object) null) || kotlin.text.StringsKt.contains$default(low, "does not exist", false, 2, (Object) null) || kotlin.text.StringsKt.contains$default(low, "not available", false, 2, (Object) null)) {
            clear = this.liveDenied;
        } else {
            clear = "";
        }
        if (kotlin.text.StringsKt.isBlank(clear)) {
            detail = clean;
        } else if (kotlin.text.StringsKt.isBlank(clean) || kotlin.text.StringsKt.equals(clean, clear, true)) {
            detail = clear;
        } else {
            detail = clear + " " + clean;
        }
        return kotlin.text.StringsKt.replace$default(this.failedWhy, "{why}", detail, false, 4, (Object) null);
    }

    /* JADX INFO: compiled from: CallFailTexts.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/dino/prueba/CallFailTexts$Companion;", "", "()V", "en", "Lcom/dino/prueba/CallFailTexts;", "es", "hi", "of", "lang", "", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final CallFailTexts of(String lang) {
            Intrinsics.checkNotNullParameter(lang, "lang");
            if (Intrinsics.areEqual(lang, "en")) {
                return CallFailTexts.en;
            }
            return Intrinsics.areEqual(lang, "hi") ? CallFailTexts.hi : CallFailTexts.es;
        }
    }
}
