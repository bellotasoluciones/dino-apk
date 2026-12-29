package com.dino.prueba;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AtlasTexts.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/dino/prueba/AtlasTexts;", "", "checking", "", "(Ljava/lang/String;)V", "getChecking", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class AtlasTexts {
    public static final int $stable = 0;
    private final String checking;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final AtlasTexts es = new AtlasTexts("Comprobando Atlas…");
    private static final AtlasTexts en = new AtlasTexts("Checking Atlas…");
    private static final AtlasTexts hi = new AtlasTexts("Atlas जाँचा जा रहा है…");

    public static /* synthetic */ AtlasTexts copy$default(AtlasTexts atlasTexts, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = atlasTexts.checking;
        }
        return atlasTexts.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getChecking() {
        return this.checking;
    }

    public final AtlasTexts copy(String checking) {
        Intrinsics.checkNotNullParameter(checking, "checking");
        return new AtlasTexts(checking);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AtlasTexts) && Intrinsics.areEqual(this.checking, ((AtlasTexts) other).checking);
    }

    public int hashCode() {
        return this.checking.hashCode();
    }

    public String toString() {
        return "AtlasTexts(checking=" + this.checking + ")";
    }

    public AtlasTexts(String checking) {
        Intrinsics.checkNotNullParameter(checking, "checking");
        this.checking = checking;
    }

    public final String getChecking() {
        return this.checking;
    }

    /* JADX INFO: compiled from: AtlasTexts.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/dino/prueba/AtlasTexts$Companion;", "", "()V", "en", "Lcom/dino/prueba/AtlasTexts;", "es", "hi", "of", "lang", "", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final AtlasTexts of(String lang) {
            Intrinsics.checkNotNullParameter(lang, "lang");
            if (Intrinsics.areEqual(lang, "en")) {
                return AtlasTexts.en;
            }
            return Intrinsics.areEqual(lang, "hi") ? AtlasTexts.hi : AtlasTexts.es;
        }
    }
}
