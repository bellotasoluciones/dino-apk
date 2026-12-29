package com.dino.prueba;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Strings.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u0004\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/dino/prueba/DeviceIdText;", "", "note", "", "copy", "copied", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCopied", "()Ljava/lang/String;", "getCopy", "getNote", "component1", "component2", "component3", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class DeviceIdText {
    public static final int $stable = 0;
    private final String copied;
    private final String copy;
    private final String note;

    public static /* synthetic */ DeviceIdText copy$default(DeviceIdText deviceIdText, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = deviceIdText.note;
        }
        if ((i & 2) != 0) {
            str2 = deviceIdText.copy;
        }
        if ((i & 4) != 0) {
            str3 = deviceIdText.copied;
        }
        return deviceIdText.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNote() {
        return this.note;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCopy() {
        return this.copy;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCopied() {
        return this.copied;
    }

    public final DeviceIdText copy(String note, String copy, String copied) {
        Intrinsics.checkNotNullParameter(note, "note");
        Intrinsics.checkNotNullParameter(copy, "copy");
        Intrinsics.checkNotNullParameter(copied, "copied");
        return new DeviceIdText(note, copy, copied);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceIdText)) {
            return false;
        }
        DeviceIdText deviceIdText = (DeviceIdText) other;
        return Intrinsics.areEqual(this.note, deviceIdText.note) && Intrinsics.areEqual(this.copy, deviceIdText.copy) && Intrinsics.areEqual(this.copied, deviceIdText.copied);
    }

    public int hashCode() {
        return (((this.note.hashCode() * 31) + this.copy.hashCode()) * 31) + this.copied.hashCode();
    }

    public String toString() {
        return "DeviceIdText(note=" + this.note + ", copy=" + this.copy + ", copied=" + this.copied + ")";
    }

    public DeviceIdText(String note, String copy, String copied) {
        Intrinsics.checkNotNullParameter(note, "note");
        Intrinsics.checkNotNullParameter(copy, "copy");
        Intrinsics.checkNotNullParameter(copied, "copied");
        this.note = note;
        this.copy = copy;
        this.copied = copied;
    }

    public final String getNote() {
        return this.note;
    }

    public final String getCopy() {
        return this.copy;
    }

    public final String getCopied() {
        return this.copied;
    }
}
