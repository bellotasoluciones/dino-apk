package com.dino.prueba;

import androidx.compose.ui.graphics.vector.ImageVector;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DinoApp.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003¢\u0006\u0002\u0010\u000bJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0013J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003JB\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011¨\u0006\""}, d2 = {"Lcom/dino/prueba/PermRow;", "", "label", "", "ok", "", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "action", "Lcom/dino/prueba/PermAction;", "permission", "(Ljava/lang/String;Ljava/lang/Boolean;Landroidx/compose/ui/graphics/vector/ImageVector;Lcom/dino/prueba/PermAction;Ljava/lang/String;)V", "getAction", "()Lcom/dino/prueba/PermAction;", "getIcon", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "getLabel", "()Ljava/lang/String;", "getOk", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getPermission", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;Landroidx/compose/ui/graphics/vector/ImageVector;Lcom/dino/prueba/PermAction;Ljava/lang/String;)Lcom/dino/prueba/PermRow;", "equals", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class PermRow {
    public static final int $stable = 0;
    private final PermAction action;
    private final ImageVector icon;
    private final String label;
    private final Boolean ok;
    private final String permission;

    public static /* synthetic */ PermRow copy$default(PermRow permRow, String str, Boolean bool, ImageVector imageVector, PermAction permAction, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = permRow.label;
        }
        if ((i & 2) != 0) {
            bool = permRow.ok;
        }
        Boolean bool2 = bool;
        if ((i & 4) != 0) {
            imageVector = permRow.icon;
        }
        ImageVector imageVector2 = imageVector;
        if ((i & 8) != 0) {
            permAction = permRow.action;
        }
        PermAction permAction2 = permAction;
        if ((i & 16) != 0) {
            str2 = permRow.permission;
        }
        return permRow.copy(str, bool2, imageVector2, permAction2, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getOk() {
        return this.ok;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ImageVector getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PermAction getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPermission() {
        return this.permission;
    }

    public final PermRow copy(String label, Boolean ok, ImageVector icon, PermAction action, String permission) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(permission, "permission");
        return new PermRow(label, ok, icon, action, permission);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PermRow)) {
            return false;
        }
        PermRow permRow = (PermRow) other;
        return Intrinsics.areEqual(this.label, permRow.label) && Intrinsics.areEqual(this.ok, permRow.ok) && Intrinsics.areEqual(this.icon, permRow.icon) && this.action == permRow.action && Intrinsics.areEqual(this.permission, permRow.permission);
    }

    public int hashCode() {
        return (((((((this.label.hashCode() * 31) + (this.ok == null ? 0 : this.ok.hashCode())) * 31) + this.icon.hashCode()) * 31) + this.action.hashCode()) * 31) + this.permission.hashCode();
    }

    public String toString() {
        return "PermRow(label=" + this.label + ", ok=" + this.ok + ", icon=" + this.icon + ", action=" + this.action + ", permission=" + this.permission + ")";
    }

    public PermRow(String label, Boolean ok, ImageVector icon, PermAction action, String permission) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(permission, "permission");
        this.label = label;
        this.ok = ok;
        this.icon = icon;
        this.action = action;
        this.permission = permission;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PermRow(String str, Boolean bool, ImageVector imageVector, PermAction permAction, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        PermAction permAction2;
        String str3;
        if ((i & 8) == 0) {
            permAction2 = permAction;
        } else {
            permAction2 = PermAction.None;
        }
        if ((i & 16) == 0) {
            str3 = str2;
        } else {
            str3 = "";
        }
        this(str, bool, imageVector, permAction2, str3);
    }

    public final String getLabel() {
        return this.label;
    }

    public final Boolean getOk() {
        return this.ok;
    }

    public final ImageVector getIcon() {
        return this.icon;
    }

    public final PermAction getAction() {
        return this.action;
    }

    public final String getPermission() {
        return this.permission;
    }
}
