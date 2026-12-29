package com.dino.prueba;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Strings.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\fHÆ\u0003Jc\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000f¨\u0006)"}, d2 = {"Lcom/dino/prueba/PanelText;", "", "search", "", "noMatch", "today", "yesterday", "week", "older", "count", "close", "locale", "Ljava/util/Locale;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;)V", "getClose", "()Ljava/lang/String;", "getCount", "getLocale", "()Ljava/util/Locale;", "getNoMatch", "getOlder", "getSearch", "getToday", "getWeek", "getYesterday", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class PanelText {
    public static final int $stable = 8;
    private final String close;
    private final String count;
    private final Locale locale;
    private final String noMatch;
    private final String older;
    private final String search;
    private final String today;
    private final String week;
    private final String yesterday;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSearch() {
        return this.search;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNoMatch() {
        return this.noMatch;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getToday() {
        return this.today;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getYesterday() {
        return this.yesterday;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getWeek() {
        return this.week;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getOlder() {
        return this.older;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCount() {
        return this.count;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getClose() {
        return this.close;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Locale getLocale() {
        return this.locale;
    }

    public final PanelText copy(String search, String noMatch, String today, String yesterday, String week, String older, String count, String close, Locale locale) {
        Intrinsics.checkNotNullParameter(search, "search");
        Intrinsics.checkNotNullParameter(noMatch, "noMatch");
        Intrinsics.checkNotNullParameter(today, "today");
        Intrinsics.checkNotNullParameter(yesterday, "yesterday");
        Intrinsics.checkNotNullParameter(week, "week");
        Intrinsics.checkNotNullParameter(older, "older");
        Intrinsics.checkNotNullParameter(count, "count");
        Intrinsics.checkNotNullParameter(close, "close");
        Intrinsics.checkNotNullParameter(locale, "locale");
        return new PanelText(search, noMatch, today, yesterday, week, older, count, close, locale);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PanelText)) {
            return false;
        }
        PanelText panelText = (PanelText) other;
        return Intrinsics.areEqual(this.search, panelText.search) && Intrinsics.areEqual(this.noMatch, panelText.noMatch) && Intrinsics.areEqual(this.today, panelText.today) && Intrinsics.areEqual(this.yesterday, panelText.yesterday) && Intrinsics.areEqual(this.week, panelText.week) && Intrinsics.areEqual(this.older, panelText.older) && Intrinsics.areEqual(this.count, panelText.count) && Intrinsics.areEqual(this.close, panelText.close) && Intrinsics.areEqual(this.locale, panelText.locale);
    }

    public int hashCode() {
        return (((((((((((((((this.search.hashCode() * 31) + this.noMatch.hashCode()) * 31) + this.today.hashCode()) * 31) + this.yesterday.hashCode()) * 31) + this.week.hashCode()) * 31) + this.older.hashCode()) * 31) + this.count.hashCode()) * 31) + this.close.hashCode()) * 31) + this.locale.hashCode();
    }

    public String toString() {
        return "PanelText(search=" + this.search + ", noMatch=" + this.noMatch + ", today=" + this.today + ", yesterday=" + this.yesterday + ", week=" + this.week + ", older=" + this.older + ", count=" + this.count + ", close=" + this.close + ", locale=" + this.locale + ")";
    }

    public PanelText(String search, String noMatch, String today, String yesterday, String week, String older, String count, String close, Locale locale) {
        Intrinsics.checkNotNullParameter(search, "search");
        Intrinsics.checkNotNullParameter(noMatch, "noMatch");
        Intrinsics.checkNotNullParameter(today, "today");
        Intrinsics.checkNotNullParameter(yesterday, "yesterday");
        Intrinsics.checkNotNullParameter(week, "week");
        Intrinsics.checkNotNullParameter(older, "older");
        Intrinsics.checkNotNullParameter(count, "count");
        Intrinsics.checkNotNullParameter(close, "close");
        Intrinsics.checkNotNullParameter(locale, "locale");
        this.search = search;
        this.noMatch = noMatch;
        this.today = today;
        this.yesterday = yesterday;
        this.week = week;
        this.older = older;
        this.count = count;
        this.close = close;
        this.locale = locale;
    }

    public final String getSearch() {
        return this.search;
    }

    public final String getNoMatch() {
        return this.noMatch;
    }

    public final String getToday() {
        return this.today;
    }

    public final String getYesterday() {
        return this.yesterday;
    }

    public final String getWeek() {
        return this.week;
    }

    public final String getOlder() {
        return this.older;
    }

    public final String getCount() {
        return this.count;
    }

    public final String getClose() {
        return this.close;
    }

    public final Locale getLocale() {
        return this.locale;
    }
}
