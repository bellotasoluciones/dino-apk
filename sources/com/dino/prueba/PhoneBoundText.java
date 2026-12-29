package com.dino.prueba;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Strings.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003JE\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/dino/prueba/PhoneBoundText;", "", "badge", "", "title", "body", "accept", "working", "fail", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAccept", "()Ljava/lang/String;", "getBadge", "getBody", "getFail", "getTitle", "getWorking", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class PhoneBoundText {
    public static final int $stable = 0;
    private final String accept;
    private final String badge;
    private final String body;
    private final String fail;
    private final String title;
    private final String working;

    public static /* synthetic */ PhoneBoundText copy$default(PhoneBoundText phoneBoundText, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = phoneBoundText.badge;
        }
        if ((i & 2) != 0) {
            str2 = phoneBoundText.title;
        }
        String str7 = str2;
        if ((i & 4) != 0) {
            str3 = phoneBoundText.body;
        }
        String str8 = str3;
        if ((i & 8) != 0) {
            str4 = phoneBoundText.accept;
        }
        String str9 = str4;
        if ((i & 16) != 0) {
            str5 = phoneBoundText.working;
        }
        String str10 = str5;
        if ((i & 32) != 0) {
            str6 = phoneBoundText.fail;
        }
        return phoneBoundText.copy(str, str7, str8, str9, str10, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBadge() {
        return this.badge;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAccept() {
        return this.accept;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getWorking() {
        return this.working;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getFail() {
        return this.fail;
    }

    public final PhoneBoundText copy(String badge, String title, String body, String accept, String working, String fail) {
        Intrinsics.checkNotNullParameter(badge, "badge");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(accept, "accept");
        Intrinsics.checkNotNullParameter(working, "working");
        Intrinsics.checkNotNullParameter(fail, "fail");
        return new PhoneBoundText(badge, title, body, accept, working, fail);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhoneBoundText)) {
            return false;
        }
        PhoneBoundText phoneBoundText = (PhoneBoundText) other;
        return Intrinsics.areEqual(this.badge, phoneBoundText.badge) && Intrinsics.areEqual(this.title, phoneBoundText.title) && Intrinsics.areEqual(this.body, phoneBoundText.body) && Intrinsics.areEqual(this.accept, phoneBoundText.accept) && Intrinsics.areEqual(this.working, phoneBoundText.working) && Intrinsics.areEqual(this.fail, phoneBoundText.fail);
    }

    public int hashCode() {
        return (((((((((this.badge.hashCode() * 31) + this.title.hashCode()) * 31) + this.body.hashCode()) * 31) + this.accept.hashCode()) * 31) + this.working.hashCode()) * 31) + this.fail.hashCode();
    }

    public String toString() {
        return "PhoneBoundText(badge=" + this.badge + ", title=" + this.title + ", body=" + this.body + ", accept=" + this.accept + ", working=" + this.working + ", fail=" + this.fail + ")";
    }

    public PhoneBoundText(String badge, String title, String body, String accept, String working, String fail) {
        Intrinsics.checkNotNullParameter(badge, "badge");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(accept, "accept");
        Intrinsics.checkNotNullParameter(working, "working");
        Intrinsics.checkNotNullParameter(fail, "fail");
        this.badge = badge;
        this.title = title;
        this.body = body;
        this.accept = accept;
        this.working = working;
        this.fail = fail;
    }

    public final String getBadge() {
        return this.badge;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getBody() {
        return this.body;
    }

    public final String getAccept() {
        return this.accept;
    }

    public final String getWorking() {
        return this.working;
    }

    public final String getFail() {
        return this.fail;
    }
}
