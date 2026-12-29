package com.dino.prueba;

import androidx.compose.ui.graphics.vector.ImageVector;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DinoApp.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/dino/prueba/SettingsItem;", "", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "title", "", "sub", "storeIcon", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getIcon", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "getStoreIcon", "()Ljava/lang/String;", "getSub", "getTitle", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
final /* data */ class SettingsItem {
    private final ImageVector icon;
    private final String storeIcon;
    private final String sub;
    private final String title;

    public static /* synthetic */ SettingsItem copy$default(SettingsItem settingsItem, ImageVector imageVector, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            imageVector = settingsItem.icon;
        }
        if ((i & 2) != 0) {
            str = settingsItem.title;
        }
        if ((i & 4) != 0) {
            str2 = settingsItem.sub;
        }
        if ((i & 8) != 0) {
            str3 = settingsItem.storeIcon;
        }
        return settingsItem.copy(imageVector, str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ImageVector getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSub() {
        return this.sub;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getStoreIcon() {
        return this.storeIcon;
    }

    public final SettingsItem copy(ImageVector icon, String title, String sub, String storeIcon) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(sub, "sub");
        Intrinsics.checkNotNullParameter(storeIcon, "storeIcon");
        return new SettingsItem(icon, title, sub, storeIcon);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SettingsItem)) {
            return false;
        }
        SettingsItem settingsItem = (SettingsItem) other;
        return Intrinsics.areEqual(this.icon, settingsItem.icon) && Intrinsics.areEqual(this.title, settingsItem.title) && Intrinsics.areEqual(this.sub, settingsItem.sub) && Intrinsics.areEqual(this.storeIcon, settingsItem.storeIcon);
    }

    public int hashCode() {
        return (((((this.icon.hashCode() * 31) + this.title.hashCode()) * 31) + this.sub.hashCode()) * 31) + this.storeIcon.hashCode();
    }

    public String toString() {
        return "SettingsItem(icon=" + this.icon + ", title=" + this.title + ", sub=" + this.sub + ", storeIcon=" + this.storeIcon + ")";
    }

    public SettingsItem(ImageVector icon, String title, String sub, String storeIcon) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(sub, "sub");
        Intrinsics.checkNotNullParameter(storeIcon, "storeIcon");
        this.icon = icon;
        this.title = title;
        this.sub = sub;
        this.storeIcon = storeIcon;
    }

    public /* synthetic */ SettingsItem(ImageVector imageVector, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(imageVector, str, str2, (i & 8) != 0 ? "" : str3);
    }

    public final ImageVector getIcon() {
        return this.icon;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getSub() {
        return this.sub;
    }

    public final String getStoreIcon() {
        return this.storeIcon;
    }
}
