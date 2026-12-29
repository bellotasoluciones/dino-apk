package com.dino.prueba;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PermCheck.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/dino/prueba/PermCheckCopy;", "", "title", "", "note", "(Ljava/lang/String;Ljava/lang/String;)V", "getNote", "()Ljava/lang/String;", "getTitle", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
final /* data */ class PermCheckCopy {
    private final String note;
    private final String title;

    public static /* synthetic */ PermCheckCopy copy$default(PermCheckCopy permCheckCopy, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = permCheckCopy.title;
        }
        if ((i & 2) != 0) {
            str2 = permCheckCopy.note;
        }
        return permCheckCopy.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNote() {
        return this.note;
    }

    public final PermCheckCopy copy(String title, String note) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(note, "note");
        return new PermCheckCopy(title, note);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PermCheckCopy)) {
            return false;
        }
        PermCheckCopy permCheckCopy = (PermCheckCopy) other;
        return Intrinsics.areEqual(this.title, permCheckCopy.title) && Intrinsics.areEqual(this.note, permCheckCopy.note);
    }

    public int hashCode() {
        return (this.title.hashCode() * 31) + this.note.hashCode();
    }

    public String toString() {
        return "PermCheckCopy(title=" + this.title + ", note=" + this.note + ")";
    }

    public PermCheckCopy(String title, String note) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(note, "note");
        this.title = title;
        this.note = note;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getNote() {
        return this.note;
    }
}
