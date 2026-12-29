package com.dino.prueba;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PoliciesTexts.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/dino/prueba/PoliciesTexts;", "", "title", "", "sub", "heading", "note", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getHeading", "()Ljava/lang/String;", "getNote", "getSub", "getTitle", "Companion", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PoliciesTexts {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String heading;
    private final String note;
    private final String sub;
    private final String title;

    public PoliciesTexts(String title, String sub, String heading, String note) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(sub, "sub");
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(note, "note");
        this.title = title;
        this.sub = sub;
        this.heading = heading;
        this.note = note;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getSub() {
        return this.sub;
    }

    public final String getHeading() {
        return this.heading;
    }

    public final String getNote() {
        return this.note;
    }

    /* JADX INFO: compiled from: PoliciesTexts.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/dino/prueba/PoliciesTexts$Companion;", "", "()V", "of", "Lcom/dino/prueba/PoliciesTexts;", "lang", "", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PoliciesTexts of(String lang) {
            Intrinsics.checkNotNullParameter(lang, "lang");
            if (Intrinsics.areEqual(lang, "en")) {
                return new PoliciesTexts("Policies", "Read again the terms you accepted.", "Terms and policies", "You can read again the terms you accepted when setting up Dino.");
            }
            if (Intrinsics.areEqual(lang, "hi")) {
                return new PoliciesTexts("नीतियाँ", "स्वीकार की गई शर्तें फिर से पढ़ें।", "नियम और नीतियाँ", "Dino सेट करते समय स्वीकार की गई शर्तें फिर से पढ़ सकते हैं।");
            }
            return new PoliciesTexts("Políticas", "Vuelve a leer las condiciones que aceptaste.", "Términos y políticas", "Puedes volver a leer las condiciones que aceptaste al configurar Dino.");
        }
    }
}
