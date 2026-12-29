package com.dino.prueba;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiManager;
import android.net.wifi.WifiNetworkSpecifier;
import android.net.wifi.WifiSsid;
import android.os.Build;
import androidx.core.content.ContextCompat;
import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeskNet.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ2\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\u0010J\u0010\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u000e\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u00162\u0006\u0010\u0007\u001a\u00020\bJ\u0010\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u000e\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/dino/prueba/DeskNet;", "", "()V", "callback", "Landroid/net/ConnectivityManager$NetworkCallback;", "canScan", "", "context", "Landroid/content/Context;", "connect", "", "spot", "Lcom/dino/prueba/WifiSpot;", "password", "", "onDone", "Lkotlin/Function1;", "locked", "result", "Landroid/net/wifi/ScanResult;", "online", "scan", "", "ssidOf", "stop", "wifiOn", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DeskNet {
    private static ConnectivityManager.NetworkCallback callback;
    public static final DeskNet INSTANCE = new DeskNet();
    public static final int $stable = 8;

    private DeskNet() {
    }

    public final boolean online(Context context) {
        Network network;
        NetworkCapabilities caps;
        Intrinsics.checkNotNullParameter(context, "context");
        ConnectivityManager manager = (ConnectivityManager) context.getSystemService(ConnectivityManager.class);
        if (manager == null || (network = manager.getActiveNetwork()) == null || (caps = manager.getNetworkCapabilities(network)) == null) {
            return false;
        }
        boolean linked = caps.hasTransport(1) || caps.hasTransport(0) || caps.hasTransport(3);
        return linked && caps.hasCapability(12) && caps.hasCapability(16);
    }

    public final boolean wifiOn(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        WifiManager wifi = (WifiManager) context.getApplicationContext().getSystemService(WifiManager.class);
        if (wifi == null) {
            return false;
        }
        return wifi.isWifiEnabled();
    }

    public final boolean canScan(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        boolean fine = ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_FINE_LOCATION") == 0;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean nearby = ContextCompat.checkSelfPermission(context, "android.permission.NEARBY_WIFI_DEVICES") == 0;
            return nearby || fine;
        }
        return fine;
    }

    public final List<WifiSpot> scan(Context context) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        WifiManager wifi = (WifiManager) context.getApplicationContext().getSystemService(WifiManager.class);
        if (wifi == null) {
            return CollectionsKt.emptyList();
        }
        try {
            Result.Companion companion = Result.Companion;
            DeskNet deskNet = this;
            Result.constructor-impl(Boolean.valueOf(wifi.startScan()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        LinkedHashMap found = new LinkedHashMap();
        try {
            Result.Companion companion3 = Result.Companion;
            DeskNet deskNet2 = this;
            obj = Result.constructor-impl(wifi.getScanResults());
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        List<ScanResult> results = (List) obj;
        if (results == null) {
            results = CollectionsKt.emptyList();
        }
        for (ScanResult result : results) {
            Intrinsics.checkNotNull(result);
            String ssid = ssidOf(result);
            if (!kotlin.text.StringsKt.isBlank(ssid)) {
                int iCalculateSignalLevel = WifiManager.calculateSignalLevel(result.level, 4);
                boolean zLocked = locked(result);
                String str = result.capabilities;
                if (str == null) {
                    str = "";
                }
                WifiSpot spot = new WifiSpot(ssid, iCalculateSignalLevel, zLocked, kotlin.text.StringsKt.contains$default(str, "SAE", false, 2, (Object) null));
                WifiSpot previous = (WifiSpot) found.get(ssid);
                if (previous == null || spot.getLevel() > previous.getLevel()) {
                    found.put(ssid, spot);
                }
            }
        }
        Collection collectionValues = found.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        final Comparator comparator = new Comparator() { // from class: com.dino.prueba.DeskNet$scan$$inlined$compareByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                WifiSpot it = (WifiSpot) t2;
                Integer numValueOf = Integer.valueOf(it.getLevel());
                WifiSpot it2 = (WifiSpot) t;
                return ComparisonsKt.compareValues(numValueOf, Integer.valueOf(it2.getLevel()));
            }
        };
        return CollectionsKt.sortedWith(collectionValues, new Comparator() { // from class: com.dino.prueba.DeskNet$scan$$inlined$thenBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int previousCompare = comparator.compare(t, t2);
                if (previousCompare != 0) {
                    return previousCompare;
                }
                WifiSpot it = (WifiSpot) t;
                String lowerCase = it.getSsid().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                WifiSpot it2 = (WifiSpot) t2;
                String lowerCase2 = it2.getSsid().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                return ComparisonsKt.compareValues(lowerCase, lowerCase2);
            }
        });
    }

    public final void connect(Context context, WifiSpot spot, String password, final Function1<? super Boolean, Unit> onDone) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(spot, "spot");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(onDone, "onDone");
        stop(context);
        if (Build.VERSION.SDK_INT < 29) {
            onDone.invoke(false);
            return;
        }
        WifiNetworkSpecifier.Builder builder = new WifiNetworkSpecifier.Builder().setSsid(spot.getSsid());
        Intrinsics.checkNotNullExpressionValue(builder, "setSsid(...)");
        if (spot.getLocked()) {
            if (password.length() < 8) {
                onDone.invoke(false);
                return;
            } else if (!spot.getSae() || Build.VERSION.SDK_INT < 29) {
                builder.setWpa2Passphrase(password);
            } else {
                builder.setWpa3Passphrase(password);
            }
        }
        NetworkRequest request = new NetworkRequest.Builder().addTransportType(1).setNetworkSpecifier(builder.build()).build();
        ConnectivityManager manager = (ConnectivityManager) context.getSystemService(ConnectivityManager.class);
        if (manager == null) {
            onDone.invoke(false);
            return;
        }
        ConnectivityManager.NetworkCallback networkCallback = new ConnectivityManager.NetworkCallback() { // from class: com.dino.prueba.DeskNet$connect$next$1
            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(Network network) {
                Intrinsics.checkNotNullParameter(network, "network");
                onDone.invoke(true);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onUnavailable() {
                onDone.invoke(false);
            }
        };
        callback = networkCallback;
        DskGuard.INSTANCE.allowUserLeave();
        try {
            manager.requestNetwork(request, networkCallback, 30000);
        } catch (Exception e) {
            callback = null;
            onDone.invoke(false);
        }
    }

    public final void stop(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ConnectivityManager.NetworkCallback current = callback;
        if (current == null) {
            return;
        }
        callback = null;
        ConnectivityManager manager = (ConnectivityManager) context.getSystemService(ConnectivityManager.class);
        if (manager == null) {
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            DeskNet deskNet = this;
            manager.unregisterNetworkCallback(current);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    private final String ssidOf(ScanResult result) {
        String str = "";
        if (Build.VERSION.SDK_INT >= 33) {
            WifiSsid wifiSsid = result.getWifiSsid();
            String string = wifiSsid != null ? wifiSsid.toString() : null;
            if (string != null) {
                str = string;
            }
        } else {
            String str2 = result.SSID;
            if (str2 != null) {
                str = str2;
            }
        }
        String raw = str;
        return kotlin.text.StringsKt.trim(kotlin.text.StringsKt.trim(raw).toString(), new char[]{'\"'});
    }

    private final boolean locked(ScanResult result) {
        String str = result.capabilities;
        if (str == null) {
            str = "";
        }
        String caps = str.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(caps, "toUpperCase(...)");
        return kotlin.text.StringsKt.contains$default(caps, "WEP", false, 2, (Object) null) || kotlin.text.StringsKt.contains$default(caps, "WPA", false, 2, (Object) null) || kotlin.text.StringsKt.contains$default(caps, "SAE", false, 2, (Object) null) || kotlin.text.StringsKt.contains$default(caps, "EAP", false, 2, (Object) null);
    }
}
