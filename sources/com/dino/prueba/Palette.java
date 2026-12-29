package com.dino.prueba;

import androidx.compose.ui.graphics.Color;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Look.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0002\u0010\u000bJ\u0016\u0010\u0016\u001a\u00020\u0003HÆ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\rJ\u0016\u0010\u0018\u001a\u00020\u0003HÆ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\rJ\u0016\u0010\u001a\u001a\u00020\u0003HÆ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\rJ\u0016\u0010\u001c\u001a\u00020\u0003HÆ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\rJ\u0016\u0010\u001e\u001a\u00020\u0003HÆ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010\rJ\u0016\u0010 \u001a\u00020\u0003HÆ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b!\u0010\rJ\u0016\u0010\"\u001a\u00020\u0003HÆ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b#\u0010\rJ\u0016\u0010$\u001a\u00020\u0003HÆ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b%\u0010\rJc\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001ø\u0001\u0000¢\u0006\u0004\b'\u0010(J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020/HÖ\u0001R\u0019\u0010\b\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0006\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u000f\u0010\rR\u0019\u0010\n\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0010\u0010\rR\u0019\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0011\u0010\rR\u0019\u0010\u0007\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0012\u0010\rR\u0019\u0010\t\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0013\u0010\rR\u0019\u0010\u0005\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0014\u0010\rR\u0019\u0010\u0004\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0015\u0010\r\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00060"}, d2 = {"Lcom/dino/prueba/Palette;", "", "ink", "Landroidx/compose/ui/graphics/Color;", "stage", "panel", "cream", "muted", "accent", "onAccent", "hot", "(JJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getAccent-0d7_KjU", "()J", "J", "getCream-0d7_KjU", "getHot-0d7_KjU", "getInk-0d7_KjU", "getMuted-0d7_KjU", "getOnAccent-0d7_KjU", "getPanel-0d7_KjU", "getStage-0d7_KjU", "component1", "component1-0d7_KjU", "component2", "component2-0d7_KjU", "component3", "component3-0d7_KjU", "component4", "component4-0d7_KjU", "component5", "component5-0d7_KjU", "component6", "component6-0d7_KjU", "component7", "component7-0d7_KjU", "component8", "component8-0d7_KjU", "copy", "copy-FD3wquc", "(JJJJJJJJ)Lcom/dino/prueba/Palette;", "equals", "", "other", "hashCode", "", "toString", "", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class Palette {
    public static final int $stable = 0;
    private final long accent;
    private final long cream;
    private final long hot;
    private final long ink;
    private final long muted;
    private final long onAccent;
    private final long panel;
    private final long stage;

    public /* synthetic */ Palette(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, j3, j4, j5, j6, j7, j8);
    }

    /* JADX INFO: renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
    public final long getInk() {
        return this.ink;
    }

    /* JADX INFO: renamed from: component2-0d7_KjU, reason: not valid java name and from getter */
    public final long getStage() {
        return this.stage;
    }

    /* JADX INFO: renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
    public final long getPanel() {
        return this.panel;
    }

    /* JADX INFO: renamed from: component4-0d7_KjU, reason: not valid java name and from getter */
    public final long getCream() {
        return this.cream;
    }

    /* JADX INFO: renamed from: component5-0d7_KjU, reason: not valid java name and from getter */
    public final long getMuted() {
        return this.muted;
    }

    /* JADX INFO: renamed from: component6-0d7_KjU, reason: not valid java name and from getter */
    public final long getAccent() {
        return this.accent;
    }

    /* JADX INFO: renamed from: component7-0d7_KjU, reason: not valid java name and from getter */
    public final long getOnAccent() {
        return this.onAccent;
    }

    /* JADX INFO: renamed from: component8-0d7_KjU, reason: not valid java name and from getter */
    public final long getHot() {
        return this.hot;
    }

    /* JADX INFO: renamed from: copy-FD3wquc, reason: not valid java name */
    public final Palette m316copyFD3wquc(long ink, long stage, long panel, long cream, long muted, long accent, long onAccent, long hot) {
        return new Palette(ink, stage, panel, cream, muted, accent, onAccent, hot, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Palette)) {
            return false;
        }
        Palette palette = (Palette) other;
        return Color.equals-impl0(this.ink, palette.ink) && Color.equals-impl0(this.stage, palette.stage) && Color.equals-impl0(this.panel, palette.panel) && Color.equals-impl0(this.cream, palette.cream) && Color.equals-impl0(this.muted, palette.muted) && Color.equals-impl0(this.accent, palette.accent) && Color.equals-impl0(this.onAccent, palette.onAccent) && Color.equals-impl0(this.hot, palette.hot);
    }

    public int hashCode() {
        return (((((((((((((Color.hashCode-impl(this.ink) * 31) + Color.hashCode-impl(this.stage)) * 31) + Color.hashCode-impl(this.panel)) * 31) + Color.hashCode-impl(this.cream)) * 31) + Color.hashCode-impl(this.muted)) * 31) + Color.hashCode-impl(this.accent)) * 31) + Color.hashCode-impl(this.onAccent)) * 31) + Color.hashCode-impl(this.hot);
    }

    public String toString() {
        return "Palette(ink=" + Color.toString-impl(this.ink) + ", stage=" + Color.toString-impl(this.stage) + ", panel=" + Color.toString-impl(this.panel) + ", cream=" + Color.toString-impl(this.cream) + ", muted=" + Color.toString-impl(this.muted) + ", accent=" + Color.toString-impl(this.accent) + ", onAccent=" + Color.toString-impl(this.onAccent) + ", hot=" + Color.toString-impl(this.hot) + ")";
    }

    private Palette(long ink, long stage, long panel, long cream, long muted, long accent, long onAccent, long hot) {
        this.ink = ink;
        this.stage = stage;
        this.panel = panel;
        this.cream = cream;
        this.muted = muted;
        this.accent = accent;
        this.onAccent = onAccent;
        this.hot = hot;
    }

    /* JADX INFO: renamed from: getInk-0d7_KjU, reason: not valid java name */
    public final long m320getInk0d7_KjU() {
        return this.ink;
    }

    /* JADX INFO: renamed from: getStage-0d7_KjU, reason: not valid java name */
    public final long m324getStage0d7_KjU() {
        return this.stage;
    }

    /* JADX INFO: renamed from: getPanel-0d7_KjU, reason: not valid java name */
    public final long m323getPanel0d7_KjU() {
        return this.panel;
    }

    /* JADX INFO: renamed from: getCream-0d7_KjU, reason: not valid java name */
    public final long m318getCream0d7_KjU() {
        return this.cream;
    }

    /* JADX INFO: renamed from: getMuted-0d7_KjU, reason: not valid java name */
    public final long m321getMuted0d7_KjU() {
        return this.muted;
    }

    /* JADX INFO: renamed from: getAccent-0d7_KjU, reason: not valid java name */
    public final long m317getAccent0d7_KjU() {
        return this.accent;
    }

    /* JADX INFO: renamed from: getOnAccent-0d7_KjU, reason: not valid java name */
    public final long m322getOnAccent0d7_KjU() {
        return this.onAccent;
    }

    /* JADX INFO: renamed from: getHot-0d7_KjU, reason: not valid java name */
    public final long m319getHot0d7_KjU() {
        return this.hot;
    }
}
