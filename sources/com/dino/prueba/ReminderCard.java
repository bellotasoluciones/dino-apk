package com.dino.prueba;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReminderCue.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J;\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/dino/prueba/ReminderCard;", "", "id", "", "title", "note", "whenText", "phrase", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getNote", "getPhrase", "getTitle", "getWhenText", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class ReminderCard {
    public static final int $stable = 0;
    private final String id;
    private final String note;
    private final String phrase;
    private final String title;
    private final String whenText;

    public static /* synthetic */ ReminderCard copy$default(ReminderCard reminderCard, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = reminderCard.id;
        }
        if ((i & 2) != 0) {
            str2 = reminderCard.title;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = reminderCard.note;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = reminderCard.whenText;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            str5 = reminderCard.phrase;
        }
        return reminderCard.copy(str, str6, str7, str8, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getNote() {
        return this.note;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getWhenText() {
        return this.whenText;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPhrase() {
        return this.phrase;
    }

    public final ReminderCard copy(String id, String title, String note, String whenText, String phrase) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(note, "note");
        Intrinsics.checkNotNullParameter(whenText, "whenText");
        Intrinsics.checkNotNullParameter(phrase, "phrase");
        return new ReminderCard(id, title, note, whenText, phrase);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReminderCard)) {
            return false;
        }
        ReminderCard reminderCard = (ReminderCard) other;
        return Intrinsics.areEqual(this.id, reminderCard.id) && Intrinsics.areEqual(this.title, reminderCard.title) && Intrinsics.areEqual(this.note, reminderCard.note) && Intrinsics.areEqual(this.whenText, reminderCard.whenText) && Intrinsics.areEqual(this.phrase, reminderCard.phrase);
    }

    public int hashCode() {
        return (((((((this.id.hashCode() * 31) + this.title.hashCode()) * 31) + this.note.hashCode()) * 31) + this.whenText.hashCode()) * 31) + this.phrase.hashCode();
    }

    public String toString() {
        return "ReminderCard(id=" + this.id + ", title=" + this.title + ", note=" + this.note + ", whenText=" + this.whenText + ", phrase=" + this.phrase + ")";
    }

    public ReminderCard(String id, String title, String note, String whenText, String phrase) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(note, "note");
        Intrinsics.checkNotNullParameter(whenText, "whenText");
        Intrinsics.checkNotNullParameter(phrase, "phrase");
        this.id = id;
        this.title = title;
        this.note = note;
        this.whenText = whenText;
        this.phrase = phrase;
    }

    public final String getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getNote() {
        return this.note;
    }

    public final String getWhenText() {
        return this.whenText;
    }

    public final String getPhrase() {
        return this.phrase;
    }
}
