package com.dino.prueba;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Strings.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JO\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006!"}, d2 = {"Lcom/dino/prueba/ComposerText;", "", "more", "", "attachFile", "takePhoto", "switchCamera", "capture", "cameraNeed", "close", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAttachFile", "()Ljava/lang/String;", "getCameraNeed", "getCapture", "getClose", "getMore", "getSwitchCamera", "getTakePhoto", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class ComposerText {
    public static final int $stable = 0;
    private final String attachFile;
    private final String cameraNeed;
    private final String capture;
    private final String close;
    private final String more;
    private final String switchCamera;
    private final String takePhoto;

    public static /* synthetic */ ComposerText copy$default(ComposerText composerText, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        if ((i & 1) != 0) {
            str = composerText.more;
        }
        if ((i & 2) != 0) {
            str2 = composerText.attachFile;
        }
        String str8 = str2;
        if ((i & 4) != 0) {
            str3 = composerText.takePhoto;
        }
        String str9 = str3;
        if ((i & 8) != 0) {
            str4 = composerText.switchCamera;
        }
        String str10 = str4;
        if ((i & 16) != 0) {
            str5 = composerText.capture;
        }
        String str11 = str5;
        if ((i & 32) != 0) {
            str6 = composerText.cameraNeed;
        }
        String str12 = str6;
        if ((i & 64) != 0) {
            str7 = composerText.close;
        }
        return composerText.copy(str, str8, str9, str10, str11, str12, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMore() {
        return this.more;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAttachFile() {
        return this.attachFile;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTakePhoto() {
        return this.takePhoto;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSwitchCamera() {
        return this.switchCamera;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCapture() {
        return this.capture;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCameraNeed() {
        return this.cameraNeed;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getClose() {
        return this.close;
    }

    public final ComposerText copy(String more, String attachFile, String takePhoto, String switchCamera, String capture, String cameraNeed, String close) {
        Intrinsics.checkNotNullParameter(more, "more");
        Intrinsics.checkNotNullParameter(attachFile, "attachFile");
        Intrinsics.checkNotNullParameter(takePhoto, "takePhoto");
        Intrinsics.checkNotNullParameter(switchCamera, "switchCamera");
        Intrinsics.checkNotNullParameter(capture, "capture");
        Intrinsics.checkNotNullParameter(cameraNeed, "cameraNeed");
        Intrinsics.checkNotNullParameter(close, "close");
        return new ComposerText(more, attachFile, takePhoto, switchCamera, capture, cameraNeed, close);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ComposerText)) {
            return false;
        }
        ComposerText composerText = (ComposerText) other;
        return Intrinsics.areEqual(this.more, composerText.more) && Intrinsics.areEqual(this.attachFile, composerText.attachFile) && Intrinsics.areEqual(this.takePhoto, composerText.takePhoto) && Intrinsics.areEqual(this.switchCamera, composerText.switchCamera) && Intrinsics.areEqual(this.capture, composerText.capture) && Intrinsics.areEqual(this.cameraNeed, composerText.cameraNeed) && Intrinsics.areEqual(this.close, composerText.close);
    }

    public int hashCode() {
        return (((((((((((this.more.hashCode() * 31) + this.attachFile.hashCode()) * 31) + this.takePhoto.hashCode()) * 31) + this.switchCamera.hashCode()) * 31) + this.capture.hashCode()) * 31) + this.cameraNeed.hashCode()) * 31) + this.close.hashCode();
    }

    public String toString() {
        return "ComposerText(more=" + this.more + ", attachFile=" + this.attachFile + ", takePhoto=" + this.takePhoto + ", switchCamera=" + this.switchCamera + ", capture=" + this.capture + ", cameraNeed=" + this.cameraNeed + ", close=" + this.close + ")";
    }

    public ComposerText(String more, String attachFile, String takePhoto, String switchCamera, String capture, String cameraNeed, String close) {
        Intrinsics.checkNotNullParameter(more, "more");
        Intrinsics.checkNotNullParameter(attachFile, "attachFile");
        Intrinsics.checkNotNullParameter(takePhoto, "takePhoto");
        Intrinsics.checkNotNullParameter(switchCamera, "switchCamera");
        Intrinsics.checkNotNullParameter(capture, "capture");
        Intrinsics.checkNotNullParameter(cameraNeed, "cameraNeed");
        Intrinsics.checkNotNullParameter(close, "close");
        this.more = more;
        this.attachFile = attachFile;
        this.takePhoto = takePhoto;
        this.switchCamera = switchCamera;
        this.capture = capture;
        this.cameraNeed = cameraNeed;
        this.close = close;
    }

    public final String getMore() {
        return this.more;
    }

    public final String getAttachFile() {
        return this.attachFile;
    }

    public final String getTakePhoto() {
        return this.takePhoto;
    }

    public final String getSwitchCamera() {
        return this.switchCamera;
    }

    public final String getCapture() {
        return this.capture;
    }

    public final String getCameraNeed() {
        return this.cameraNeed;
    }

    public final String getClose() {
        return this.close;
    }
}
