package com.dino.prueba;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DinoApp.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J;\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/dino/prueba/ChatLine;", "", "id", "", "who", "Lcom/dino/prueba/ChatWho;", "text", "", "mascota", "imagePath", "(JLcom/dino/prueba/ChatWho;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()J", "getImagePath", "()Ljava/lang/String;", "getMascota", "getText", "getWho", "()Lcom/dino/prueba/ChatWho;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class ChatLine {
    public static final int $stable = 0;
    private final long id;
    private final String imagePath;
    private final String mascota;
    private final String text;
    private final ChatWho who;

    public static /* synthetic */ ChatLine copy$default(ChatLine chatLine, long j, ChatWho chatWho, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            j = chatLine.id;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            chatWho = chatLine.who;
        }
        ChatWho chatWho2 = chatWho;
        if ((i & 4) != 0) {
            str = chatLine.text;
        }
        String str4 = str;
        if ((i & 8) != 0) {
            str2 = chatLine.mascota;
        }
        String str5 = str2;
        if ((i & 16) != 0) {
            str3 = chatLine.imagePath;
        }
        return chatLine.copy(j2, chatWho2, str4, str5, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ChatWho getWho() {
        return this.who;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMascota() {
        return this.mascota;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getImagePath() {
        return this.imagePath;
    }

    public final ChatLine copy(long id, ChatWho who, String text, String mascota, String imagePath) {
        Intrinsics.checkNotNullParameter(who, "who");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(mascota, "mascota");
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        return new ChatLine(id, who, text, mascota, imagePath);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatLine)) {
            return false;
        }
        ChatLine chatLine = (ChatLine) other;
        return this.id == chatLine.id && this.who == chatLine.who && Intrinsics.areEqual(this.text, chatLine.text) && Intrinsics.areEqual(this.mascota, chatLine.mascota) && Intrinsics.areEqual(this.imagePath, chatLine.imagePath);
    }

    public int hashCode() {
        return (((((((Long.hashCode(this.id) * 31) + this.who.hashCode()) * 31) + this.text.hashCode()) * 31) + this.mascota.hashCode()) * 31) + this.imagePath.hashCode();
    }

    public String toString() {
        return "ChatLine(id=" + this.id + ", who=" + this.who + ", text=" + this.text + ", mascota=" + this.mascota + ", imagePath=" + this.imagePath + ")";
    }

    public ChatLine(long id, ChatWho who, String text, String mascota, String imagePath) {
        Intrinsics.checkNotNullParameter(who, "who");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(mascota, "mascota");
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        this.id = id;
        this.who = who;
        this.text = text;
        this.mascota = mascota;
        this.imagePath = imagePath;
    }

    public /* synthetic */ ChatLine(long j, ChatWho chatWho, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, chatWho, str, (i & 8) != 0 ? "" : str2, (i & 16) != 0 ? "" : str3);
    }

    public final long getId() {
        return this.id;
    }

    public final String getImagePath() {
        return this.imagePath;
    }

    public final String getMascota() {
        return this.mascota;
    }

    public final String getText() {
        return this.text;
    }

    public final ChatWho getWho() {
        return this.who;
    }
}
