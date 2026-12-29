package com.dino.prueba;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Strings.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\rR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006¨\u0006\u000e"}, d2 = {"Lcom/dino/prueba/DeviceIdTexts;", "", "()V", "en", "Lcom/dino/prueba/DeviceIdText;", "getEn", "()Lcom/dino/prueba/DeviceIdText;", "es", "getEs", "hi", "getHi", "of", "lang", "", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DeviceIdTexts {
    public static final int $stable = 0;
    public static final DeviceIdTexts INSTANCE = new DeviceIdTexts();
    private static final DeviceIdText es = new DeviceIdText("Es el identificador de este teléfono. Pertenece solo a este aparato.", "Copiar ID", "ID copiado");
    private static final DeviceIdText en = new DeviceIdText("This is the identifier for this phone. It belongs only to this device.", "Copy ID", "ID copied");
    private static final DeviceIdText hi = new DeviceIdText("यह इस फ़ोन का पहचानकर्ता है। केवल इसी डिवाइस का है।", "ID कॉपी करें", "ID कॉपी हो गया");

    private DeviceIdTexts() {
    }

    public final DeviceIdText getEs() {
        return es;
    }

    public final DeviceIdText getEn() {
        return en;
    }

    public final DeviceIdText getHi() {
        return hi;
    }

    public final DeviceIdText of(String lang) {
        Intrinsics.checkNotNullParameter(lang, "lang");
        if (Intrinsics.areEqual(lang, "en")) {
            return en;
        }
        return Intrinsics.areEqual(lang, "hi") ? hi : es;
    }
}
