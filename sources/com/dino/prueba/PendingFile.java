package com.dino.prueba;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DinoApp.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J=\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/dino/prueba/PendingFile;", "", "id", "", "name", "", "body", "image", "Lcom/dino/prueba/ChatImage;", "path", "(JLjava/lang/String;Ljava/lang/String;Lcom/dino/prueba/ChatImage;Ljava/lang/String;)V", "getBody", "()Ljava/lang/String;", "getId", "()J", "getImage", "()Lcom/dino/prueba/ChatImage;", "getName", "getPath", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class PendingFile {
    public static final int $stable = ChatImage.$stable;
    private final String body;
    private final long id;
    private final ChatImage image;
    private final String name;
    private final String path;

    public static /* synthetic */ PendingFile copy$default(PendingFile pendingFile, long j, String str, String str2, ChatImage chatImage, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            j = pendingFile.id;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            str = pendingFile.name;
        }
        String str4 = str;
        if ((i & 4) != 0) {
            str2 = pendingFile.body;
        }
        String str5 = str2;
        if ((i & 8) != 0) {
            chatImage = pendingFile.image;
        }
        ChatImage chatImage2 = chatImage;
        if ((i & 16) != 0) {
            str3 = pendingFile.path;
        }
        return pendingFile.copy(j2, str4, str5, chatImage2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ChatImage getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    public final PendingFile copy(long id, String name, String body, ChatImage image, String path) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(path, "path");
        return new PendingFile(id, name, body, image, path);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PendingFile)) {
            return false;
        }
        PendingFile pendingFile = (PendingFile) other;
        return this.id == pendingFile.id && Intrinsics.areEqual(this.name, pendingFile.name) && Intrinsics.areEqual(this.body, pendingFile.body) && Intrinsics.areEqual(this.image, pendingFile.image) && Intrinsics.areEqual(this.path, pendingFile.path);
    }

    public int hashCode() {
        return (((((((Long.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + this.body.hashCode()) * 31) + (this.image == null ? 0 : this.image.hashCode())) * 31) + this.path.hashCode();
    }

    public String toString() {
        return "PendingFile(id=" + this.id + ", name=" + this.name + ", body=" + this.body + ", image=" + this.image + ", path=" + this.path + ")";
    }

    public PendingFile(long id, String name, String body, ChatImage image, String path) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(path, "path");
        this.id = id;
        this.name = name;
        this.body = body;
        this.image = image;
        this.path = path;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PendingFile(long j, String str, String str2, ChatImage chatImage, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        ChatImage chatImage2;
        String str4;
        if ((i & 8) == 0) {
            chatImage2 = chatImage;
        } else {
            chatImage2 = null;
        }
        if ((i & 16) == 0) {
            str4 = str3;
        } else {
            str4 = "";
        }
        this(j, str, str2, chatImage2, str4);
    }

    public final long getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getBody() {
        return this.body;
    }

    public final ChatImage getImage() {
        return this.image;
    }

    public final String getPath() {
        return this.path;
    }
}
