package com.dino.prueba;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.app.AppOpsManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.provider.Settings;
import android.view.accessibility.AccessibilityManager;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PermissionDoor.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0002J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0018\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u000bJ\u001e\u0010\u0012\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\tJ\u0018\u0010\u0014\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0002J\u0010\u0010\u0015\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\u0016\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u000e\u0010\u0017\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u000bJ\u0018\u0010\u0018\u001a\n \u001a*\u0004\u0018\u00010\u00190\u00192\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0017\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\n\u001a\u00020\u000bH\u0002¢\u0006\u0002\u0010\u001dJ\u000e\u0010\u001e\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u001f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010 \u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/dino/prueba/PermissionDoor;", "", "()V", "KEY_CLEARED", "", "KEY_PENDING", "groupOf", "permission", "installedFromStore", "", "context", "Landroid/content/Context;", "matchesService", "raw", "want", "Landroid/content/ComponentName;", "onReturned", "", "open", "alreadyGranted", "openExact", "openNotifications", "openPermissionSection", "openRestricted", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "readRestrictedMode", "", "(Landroid/content/Context;)Ljava/lang/Integer;", "restrictedReady", "screenListed", "screenOn", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PermissionDoor {
    public static final int $stable = 0;
    public static final PermissionDoor INSTANCE = new PermissionDoor();
    private static final String KEY_CLEARED = "cleared";
    private static final String KEY_PENDING = "pending";

    private PermissionDoor() {
    }

    public final boolean restrictedReady(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (Build.VERSION.SDK_INT < 33 || screenOn(context)) {
            return true;
        }
        Integer restrictedMode = readRestrictedMode(context);
        if (restrictedMode != null) {
            int mode = restrictedMode.intValue();
            return mode == 0;
        }
        if (prefs(context).getBoolean(KEY_CLEARED, false)) {
            return true;
        }
        return installedFromStore(context);
    }

    public final void openRestricted(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putBoolean(KEY_PENDING, true).apply();
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", context.getPackageName(), null));
        try {
            DskGuard.INSTANCE.allowUserLeave();
            context.startActivity(intent);
        } catch (Exception e) {
            prefs(context).edit().putBoolean(KEY_PENDING, false).apply();
        }
    }

    public final void onReturned(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences stored = prefs(context);
        if (stored.getBoolean(KEY_PENDING, false)) {
            stored.edit().putBoolean(KEY_PENDING, false).putBoolean(KEY_CLEARED, true).apply();
        }
    }

    private final SharedPreferences prefs(Context context) {
        return context.getSharedPreferences("dino_restricted", 0);
    }

    private final Integer readRestrictedMode(Context context) {
        Object systemService = context.getSystemService("appops");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.AppOpsManager");
        final AppOpsManager appOps = (AppOpsManager) systemService;
        final int uid = Process.myUid();
        final String pkg = context.getPackageName();
        final String op = "android:access_restricted_settings";
        for (Function0 read : CollectionsKt.listOf(new Function0[]{new Function0<Integer>() { // from class: com.dino.prueba.PermissionDoor.readRestrictedMode.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Integer m327invoke() {
                return Integer.valueOf(appOps.unsafeCheckOpNoThrow(op, uid, pkg));
            }
        }, new Function0<Integer>() { // from class: com.dino.prueba.PermissionDoor.readRestrictedMode.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Integer m328invoke() {
                return Integer.valueOf(appOps.noteOpNoThrow(op, uid, pkg));
            }
        }, new Function0<Integer>() { // from class: com.dino.prueba.PermissionDoor.readRestrictedMode.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Integer m329invoke() {
                return Integer.valueOf(appOps.checkOpNoThrow(op, uid, pkg));
            }
        }})) {
            try {
                return (Integer) read.invoke();
            } catch (Exception e) {
            }
        }
        return null;
    }

    private final boolean installedFromStore(Context context) {
        String installer;
        try {
            if (Build.VERSION.SDK_INT >= 30) {
                installer = context.getPackageManager().getInstallSourceInfo(context.getPackageName()).getInstallingPackageName();
            } else {
                installer = context.getPackageManager().getInstallerPackageName(context.getPackageName());
            }
        } catch (Exception e) {
            installer = null;
        }
        return Intrinsics.areEqual(installer, "com.android.vending");
    }

    public final boolean screenOn(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return DinoAccessibilityService.INSTANCE.getInstance() != null;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x00ef A[LOOP:0: B:31:0x0094->B:61:0x00ef, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:65:0x00f2 A[SYNTHETIC] */
    public final boolean screenListed(Context context) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        ServiceInfo service;
        Intrinsics.checkNotNullParameter(context, "context");
        ComponentName want = new ComponentName(context, (Class<?>) DinoAccessibilityService.class);
        String listed = Settings.Secure.getString(context.getContentResolver(), "enabled_accessibility_services");
        if (listed == null) {
            listed = "";
        }
        boolean z5 = true;
        Iterable $this$any$iv = kotlin.text.StringsKt.split$default(listed, new char[]{':'}, false, 0, 6, (Object) null);
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            Iterator it = $this$any$iv.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object element$iv = it.next();
                    String it2 = (String) element$iv;
                    if (INSTANCE.matchesService(it2, want)) {
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
        } else {
            z = false;
        }
        if (z) {
            return true;
        }
        Object systemService = context.getSystemService("accessibility");
        AccessibilityManager manager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
        if (manager == null) {
            return false;
        }
        Iterable enabledAccessibilityServiceList = manager.getEnabledAccessibilityServiceList(-1);
        Intrinsics.checkNotNullExpressionValue(enabledAccessibilityServiceList, "getEnabledAccessibilityServiceList(...)");
        Iterable $this$any$iv2 = enabledAccessibilityServiceList;
        if (($this$any$iv2 instanceof Collection) && ((Collection) $this$any$iv2).isEmpty()) {
            return false;
        }
        for (Object element$iv2 : $this$any$iv2) {
            AccessibilityServiceInfo info = (AccessibilityServiceInfo) element$iv2;
            String id = info.getId();
            if (id == null) {
                id = "";
            }
            if (INSTANCE.matchesService(id, want)) {
                z2 = z5;
            } else {
                ResolveInfo resolveInfo = info.getResolveInfo();
                if (resolveInfo == null || (service = resolveInfo.serviceInfo) == null) {
                    z2 = z5;
                    z4 = false;
                } else {
                    Intrinsics.checkNotNull(service);
                    z2 = true;
                    z4 = Intrinsics.areEqual(service.packageName, want.getPackageName()) && Intrinsics.areEqual(service.name, want.getClassName());
                }
                if (!z4) {
                    z3 = false;
                }
                z5 = z2;
                if (z3) {
                    return z5;
                }
            }
            z3 = z2;
            z5 = z2;
            if (z3) {
                return z5;
            }
        }
        return false;
    }

    private final boolean matchesService(String raw, ComponentName want) {
        String value = kotlin.text.StringsKt.trim(raw).toString();
        if (value.length() == 0) {
            return false;
        }
        if (kotlin.text.StringsKt.equals(value, want.flattenToString(), true) || kotlin.text.StringsKt.equals(value, want.flattenToShortString(), true)) {
            return true;
        }
        ComponentName parsed = ComponentName.unflattenFromString(value);
        return parsed != null && kotlin.text.StringsKt.equals(parsed.getPackageName(), want.getPackageName(), true) && kotlin.text.StringsKt.equals(parsed.getClassName(), want.getClassName(), true);
    }

    public final boolean open(Context context, String permission, boolean alreadyGranted) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permission, "permission");
        if ((Intrinsics.areEqual(permission, "android.permission.POST_NOTIFICATIONS") && openNotifications(context)) || openExact(context, permission)) {
            return true;
        }
        if (!alreadyGranted) {
            return false;
        }
        openPermissionSection(context);
        return true;
    }

    private final boolean openExact(Context context, String permission) {
        String group = groupOf(permission);
        if (kotlin.text.StringsKt.isBlank(group)) {
            return false;
        }
        Intent $this$openExact_u24lambda_u245 = new Intent("android.intent.action.MANAGE_APP_PERMISSION");
        $this$openExact_u24lambda_u245.putExtra("android.intent.extra.PACKAGE_NAME", context.getPackageName());
        $this$openExact_u24lambda_u245.putExtra("android.intent.extra.USER", Process.myUserHandle());
        $this$openExact_u24lambda_u245.putExtra("android.intent.extra.PERMISSION_NAME", permission);
        $this$openExact_u24lambda_u245.putExtra("android.intent.extra.PERMISSION_GROUP_NAME", group);
        for (String pkg : CollectionsKt.listOf(new String[]{"com.google.android.permissioncontroller", "com.android.permissioncontroller", "com.samsung.android.permissioncontroller"})) {
            try {
                DskGuard.INSTANCE.allowUserLeave();
                context.startActivity(new Intent($this$openExact_u24lambda_u245).setPackage(pkg));
                return true;
            } catch (Exception e) {
            }
        }
        return false;
    }

    private final boolean openNotifications(Context context) {
        Intent intent = new Intent("android.settings.APP_NOTIFICATION_SETTINGS");
        intent.putExtra("android.provider.extra.APP_PACKAGE", context.getPackageName());
        intent.putExtra("android.provider.extra.APP_PACKAGE", context.getPackageName());
        try {
            DskGuard.INSTANCE.allowUserLeave();
            context.startActivity(intent);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private final void openPermissionSection(Context context) {
        Bundle args = new Bundle();
        args.putString(":settings:fragment_args_key", "permission_settings");
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", context.getPackageName(), null));
        intent.putExtra(":settings:fragment_args_key", "permission_settings");
        intent.putExtra(":settings:show_fragment_args", args);
        try {
            DskGuard.INSTANCE.allowUserLeave();
            context.startActivity(intent);
        } catch (Exception e) {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:42:0x007a A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0089 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
    
        if (r4.equals("android.permission.READ_MEDIA_VIDEO") == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0052, code lost:
    
        if (r4.equals("android.permission.READ_MEDIA_IMAGES") == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0057, code lost:
    
        if (android.os.Build.VERSION.SDK_INT < 33) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0059, code lost:
    
        return "android.permission-group.READ_MEDIA_VISUAL";
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:?, code lost:
    
        return "android.permission-group.STORAGE";
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String groupOf(java.lang.String r4) {
        /*
            r3 = this;
            int r0 = r4.hashCode()
            java.lang.String r1 = "android.permission-group.STORAGE"
            r2 = 33
            switch(r0) {
                case -1925850455: goto L7d;
                case -1888586689: goto L71;
                case -63024214: goto L68;
                case -5573545: goto L5c;
                case 175802396: goto L4c;
                case 463403621: goto L40;
                case 691260818: goto L30;
                case 710297143: goto L27;
                case 1831139720: goto L1a;
                case 1977429404: goto Ld;
                default: goto Lb;
            }
        Lb:
            goto L89
        Ld:
            java.lang.String r0 = "android.permission.READ_CONTACTS"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L16
            goto Lb
        L16:
            java.lang.String r1 = "android.permission-group.CONTACTS"
            goto L8b
        L1a:
            java.lang.String r0 = "android.permission.RECORD_AUDIO"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L23
            goto Lb
        L23:
            java.lang.String r1 = "android.permission-group.MICROPHONE"
            goto L8b
        L27:
            java.lang.String r0 = "android.permission.READ_MEDIA_VIDEO"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L55
            goto Lb
        L30:
            java.lang.String r0 = "android.permission.READ_MEDIA_AUDIO"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L39
            goto Lb
        L39:
            int r0 = android.os.Build.VERSION.SDK_INT
            if (r0 < r2) goto L8b
            java.lang.String r1 = "android.permission-group.READ_MEDIA_AURAL"
            goto L8b
        L40:
            java.lang.String r0 = "android.permission.CAMERA"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L49
            goto Lb
        L49:
            java.lang.String r1 = "android.permission-group.CAMERA"
            goto L8b
        L4c:
            java.lang.String r0 = "android.permission.READ_MEDIA_IMAGES"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L55
            goto Lb
        L55:
            int r0 = android.os.Build.VERSION.SDK_INT
            if (r0 < r2) goto L8b
            java.lang.String r1 = "android.permission-group.READ_MEDIA_VISUAL"
            goto L8b
        L5c:
            java.lang.String r0 = "android.permission.READ_PHONE_STATE"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L65
            goto Lb
        L65:
            java.lang.String r1 = "android.permission-group.PHONE"
            goto L8b
        L68:
            java.lang.String r0 = "android.permission.ACCESS_COARSE_LOCATION"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L7a
            goto Lb
        L71:
            java.lang.String r0 = "android.permission.ACCESS_FINE_LOCATION"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L7a
            goto Lb
        L7a:
            java.lang.String r1 = "android.permission-group.LOCATION"
            goto L8b
        L7d:
            java.lang.String r0 = "android.permission.POST_NOTIFICATIONS"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L86
            goto Lb
        L86:
            java.lang.String r1 = "android.permission-group.NOTIFICATIONS"
            goto L8b
        L89:
            java.lang.String r1 = ""
        L8b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.dino.prueba.PermissionDoor.groupOf(java.lang.String):java.lang.String");
    }
}
