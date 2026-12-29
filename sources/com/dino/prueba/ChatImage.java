package com.dino.prueba;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GeminiClient.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/dino/prueba/ChatImage;", "", "mime", "", "bytes", "", "(Ljava/lang/String;[B)V", "getBytes", "()[B", "getMime", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class ChatImage {
    public static final int $stable = 8;
    private final byte[] bytes;
    private final String mime;

    public static /* synthetic */ ChatImage copy$default(ChatImage chatImage, String str, byte[] bArr, int i, Object obj) {
        if ((i & 1) != 0) {
            str = chatImage.mime;
        }
        if ((i & 2) != 0) {
            bArr = chatImage.bytes;
        }
        return chatImage.copy(str, bArr);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMime() {
        return this.mime;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final byte[] getBytes() {
        return this.bytes;
    }

    public final ChatImage copy(String mime, byte[] bytes) {
        Intrinsics.checkNotNullParameter(mime, "mime");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return new ChatImage(mime, bytes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatImage)) {
            return false;
        }
        ChatImage chatImage = (ChatImage) other;
        return Intrinsics.areEqual(this.mime, chatImage.mime) && Intrinsics.areEqual(this.bytes, chatImage.bytes);
    }

    public int hashCode() {
        return (this.mime.hashCode() * 31) + Arrays.hashCode(this.bytes);
    }

    public String toString() {
        return "ChatImage(mime=" + this.mime + ", bytes=" + Arrays.toString(this.bytes) + ")";
    }

    public ChatImage(String mime, byte[] bytes) {
        Intrinsics.checkNotNullParameter(mime, "mime");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        this.mime = mime;
        this.bytes = bytes;
    }

    public final byte[] getBytes() {
        return this.bytes;
    }

    public final String getMime() {
        return this.mime;
    }
}
