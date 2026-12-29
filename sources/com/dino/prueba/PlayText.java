package com.dino.prueba;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Strings.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003JY\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\r¨\u0006$"}, d2 = {"Lcom/dino/prueba/PlayText;", "", "sleepy", "", "writing", "ball", "wander", "dance", "stretch", "look", "knock", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBall", "()Ljava/lang/String;", "getDance", "getKnock", "getLook", "getSleepy", "getStretch", "getWander", "getWriting", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class PlayText {
    public static final int $stable = 0;
    private final String ball;
    private final String dance;
    private final String knock;
    private final String look;
    private final String sleepy;
    private final String stretch;
    private final String wander;
    private final String writing;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSleepy() {
        return this.sleepy;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getWriting() {
        return this.writing;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBall() {
        return this.ball;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getWander() {
        return this.wander;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDance() {
        return this.dance;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getStretch() {
        return this.stretch;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getLook() {
        return this.look;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getKnock() {
        return this.knock;
    }

    public final PlayText copy(String sleepy, String writing, String ball, String wander, String dance, String stretch, String look, String knock) {
        Intrinsics.checkNotNullParameter(sleepy, "sleepy");
        Intrinsics.checkNotNullParameter(writing, "writing");
        Intrinsics.checkNotNullParameter(ball, "ball");
        Intrinsics.checkNotNullParameter(wander, "wander");
        Intrinsics.checkNotNullParameter(dance, "dance");
        Intrinsics.checkNotNullParameter(stretch, "stretch");
        Intrinsics.checkNotNullParameter(look, "look");
        Intrinsics.checkNotNullParameter(knock, "knock");
        return new PlayText(sleepy, writing, ball, wander, dance, stretch, look, knock);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlayText)) {
            return false;
        }
        PlayText playText = (PlayText) other;
        return Intrinsics.areEqual(this.sleepy, playText.sleepy) && Intrinsics.areEqual(this.writing, playText.writing) && Intrinsics.areEqual(this.ball, playText.ball) && Intrinsics.areEqual(this.wander, playText.wander) && Intrinsics.areEqual(this.dance, playText.dance) && Intrinsics.areEqual(this.stretch, playText.stretch) && Intrinsics.areEqual(this.look, playText.look) && Intrinsics.areEqual(this.knock, playText.knock);
    }

    public int hashCode() {
        return (((((((((((((this.sleepy.hashCode() * 31) + this.writing.hashCode()) * 31) + this.ball.hashCode()) * 31) + this.wander.hashCode()) * 31) + this.dance.hashCode()) * 31) + this.stretch.hashCode()) * 31) + this.look.hashCode()) * 31) + this.knock.hashCode();
    }

    public String toString() {
        return "PlayText(sleepy=" + this.sleepy + ", writing=" + this.writing + ", ball=" + this.ball + ", wander=" + this.wander + ", dance=" + this.dance + ", stretch=" + this.stretch + ", look=" + this.look + ", knock=" + this.knock + ")";
    }

    public PlayText(String sleepy, String writing, String ball, String wander, String dance, String stretch, String look, String knock) {
        Intrinsics.checkNotNullParameter(sleepy, "sleepy");
        Intrinsics.checkNotNullParameter(writing, "writing");
        Intrinsics.checkNotNullParameter(ball, "ball");
        Intrinsics.checkNotNullParameter(wander, "wander");
        Intrinsics.checkNotNullParameter(dance, "dance");
        Intrinsics.checkNotNullParameter(stretch, "stretch");
        Intrinsics.checkNotNullParameter(look, "look");
        Intrinsics.checkNotNullParameter(knock, "knock");
        this.sleepy = sleepy;
        this.writing = writing;
        this.ball = ball;
        this.wander = wander;
        this.dance = dance;
        this.stretch = stretch;
        this.look = look;
        this.knock = knock;
    }

    public final String getSleepy() {
        return this.sleepy;
    }

    public final String getWriting() {
        return this.writing;
    }

    public final String getBall() {
        return this.ball;
    }

    public final String getWander() {
        return this.wander;
    }

    public final String getDance() {
        return this.dance;
    }

    public final String getStretch() {
        return this.stretch;
    }

    public final String getLook() {
        return this.look;
    }

    public final String getKnock() {
        return this.knock;
    }
}
