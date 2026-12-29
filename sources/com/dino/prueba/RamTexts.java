package com.dino.prueba;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RamTexts.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/dino/prueba/RamTexts;", "", "title", "", "body", "ok", "deskAssistant", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBody", "()Ljava/lang/String;", "getDeskAssistant", "getOk", "getTitle", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class RamTexts {
    public static final int $stable = 0;
    private final String body;
    private final String deskAssistant;
    private final String ok;
    private final String title;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final RamTexts es = new RamTexts("Poca memoria", "Este teléfono tiene menos de 4 GB de memoria. Puedes elegir el asistente, pero no se mostrará en pantalla. Tampoco se mostrarán las partículas del fondo.", "Entendido", "Esta opción está desactivada porque el teléfono tiene menos de 4 GB de memoria. El asistente no se puede mostrar. Seguirán las ondas de voz.");
    private static final RamTexts en = new RamTexts("Low memory", "This phone has less than 4 GB of memory. You can choose the assistant, but it will not be shown on screen. The background particles will not be shown either.", "Got it", "This option is off because the phone has less than 4 GB of memory. The assistant cannot be shown. The voice waves will stay.");
    private static final RamTexts hi = new RamTexts("कम मेमोरी", "इस फ़ोन में 4 GB से कम मेमोरी है। आप सहायक चुन सकते हैं, लेकिन वह स्क्रीन पर नहीं दिखेगा। पीछे के कण भी नहीं दिखेंगे।", "समझ गया", "यह विकल्प बंद है क्योंकि फ़ोन में 4 GB से कम मेमोरी है। सहायक नहीं दिखाया जा सकता। आवाज़ की लहरें रहेंगी।");

    public static /* synthetic */ RamTexts copy$default(RamTexts ramTexts, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = ramTexts.title;
        }
        if ((i & 2) != 0) {
            str2 = ramTexts.body;
        }
        if ((i & 4) != 0) {
            str3 = ramTexts.ok;
        }
        if ((i & 8) != 0) {
            str4 = ramTexts.deskAssistant;
        }
        return ramTexts.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOk() {
        return this.ok;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDeskAssistant() {
        return this.deskAssistant;
    }

    public final RamTexts copy(String title, String body, String ok, String deskAssistant) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(ok, "ok");
        Intrinsics.checkNotNullParameter(deskAssistant, "deskAssistant");
        return new RamTexts(title, body, ok, deskAssistant);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RamTexts)) {
            return false;
        }
        RamTexts ramTexts = (RamTexts) other;
        return Intrinsics.areEqual(this.title, ramTexts.title) && Intrinsics.areEqual(this.body, ramTexts.body) && Intrinsics.areEqual(this.ok, ramTexts.ok) && Intrinsics.areEqual(this.deskAssistant, ramTexts.deskAssistant);
    }

    public int hashCode() {
        return (((((this.title.hashCode() * 31) + this.body.hashCode()) * 31) + this.ok.hashCode()) * 31) + this.deskAssistant.hashCode();
    }

    public String toString() {
        return "RamTexts(title=" + this.title + ", body=" + this.body + ", ok=" + this.ok + ", deskAssistant=" + this.deskAssistant + ")";
    }

    public RamTexts(String title, String body, String ok, String deskAssistant) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(ok, "ok");
        Intrinsics.checkNotNullParameter(deskAssistant, "deskAssistant");
        this.title = title;
        this.body = body;
        this.ok = ok;
        this.deskAssistant = deskAssistant;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getBody() {
        return this.body;
    }

    public final String getOk() {
        return this.ok;
    }

    public final String getDeskAssistant() {
        return this.deskAssistant;
    }

    /* JADX INFO: compiled from: RamTexts.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/dino/prueba/RamTexts$Companion;", "", "()V", "en", "Lcom/dino/prueba/RamTexts;", "es", "hi", "of", "lang", "", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final RamTexts of(String lang) {
            Intrinsics.checkNotNullParameter(lang, "lang");
            if (Intrinsics.areEqual(lang, "en")) {
                return RamTexts.en;
            }
            return Intrinsics.areEqual(lang, "hi") ? RamTexts.hi : RamTexts.es;
        }
    }
}
