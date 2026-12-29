package com.dino.prueba;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Strings.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\rR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006¨\u0006\u000e"}, d2 = {"Lcom/dino/prueba/PhoneBoundTexts;", "", "()V", "en", "Lcom/dino/prueba/PhoneBoundText;", "getEn", "()Lcom/dino/prueba/PhoneBoundText;", "es", "getEs", "hi", "getHi", "of", "lang", "", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PhoneBoundTexts {
    public static final int $stable = 0;
    public static final PhoneBoundTexts INSTANCE = new PhoneBoundTexts();
    private static final PhoneBoundText es = new PhoneBoundText("Instalado en otro teléfono", "Este programa es de otro teléfono", "La configuración guardada pertenece a otro teléfono. Para usar Dino aquí hace falta volver a configurarlo.", "Aceptar y reconfigurar", "Preparando…", "No pude reiniciar la configuración. Inténtalo de nuevo.");
    private static final PhoneBoundText en = new PhoneBoundText("Installed on another phone", "This program belongs to another phone", "The saved setup belongs to a different phone. To use Dino here you need to configure it again.", "Accept and reconfigure", "Preparing…", "I could not reset the setup. Please try again.");
    private static final PhoneBoundText hi = new PhoneBoundText("दूसरे फ़ोन पर इंस्टॉल", "यह प्रोग्राम दूसरे फ़ोन का है", "सहेजा सेटअप किसी और फ़ोन का है। यहाँ Dino उपयोग करने के लिए फिर से कॉन्फ़िगर करना होगा।", "स्वीकार करें और फिर से सेट करें", "तैयार हो रहा है…", "सेटअप रीसेट नहीं हो सका। फिर कोशिश करें।");

    private PhoneBoundTexts() {
    }

    public final PhoneBoundText getEs() {
        return es;
    }

    public final PhoneBoundText getEn() {
        return en;
    }

    public final PhoneBoundText getHi() {
        return hi;
    }

    public final PhoneBoundText of(String lang) {
        Intrinsics.checkNotNullParameter(lang, "lang");
        if (Intrinsics.areEqual(lang, "en")) {
            return en;
        }
        return Intrinsics.areEqual(lang, "hi") ? hi : es;
    }
}
