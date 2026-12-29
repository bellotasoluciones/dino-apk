package com.dino.prueba;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Strings.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fJ?\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\f2*\u0010\u0012\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u00140\u0013\"\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u0014¢\u0006\u0002\u0010\u0015J\u000e\u0010\u0016\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006¨\u0006\u0017"}, d2 = {"Lcom/dino/prueba/UpdatePromptTexts;", "", "()V", "en", "Lcom/dino/prueba/UpdatePromptText;", "getEn", "()Lcom/dino/prueba/UpdatePromptText;", "es", "getEs", "hi", "getHi", "explain", "", "lang", "problem", "Lcom/dino/prueba/UpdateProblem;", "fill", "template", "pairs", "", "Lkotlin/Pair;", "(Ljava/lang/String;[Lkotlin/Pair;)Ljava/lang/String;", "of", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class UpdatePromptTexts {
    public static final int $stable = 0;
    public static final UpdatePromptTexts INSTANCE = new UpdatePromptTexts();
    private static final UpdatePromptText es = new UpdatePromptText("Actualización disponible", "Hay una nueva versión de Dino ({version}). ¿Quieres descargarla ahora?", "Ahora no", "Descargar", "Descargando… {percent}%", "Revisando que la descarga haya quedado bien…", "La descarga quedó bien. Abriendo la instalación…", "Volver a descargar", "No pude completar la actualización.", "Se cortó la descarga. No llegó el archivo completo.", "El servidor no entregó el archivo ({detail}).", "La descarga quedó incompleta. El tamaño no coincide con el del servidor.", "La descarga llegó vacía.", "El archivo descargado no es un APK.", "Android no pudo leer el APK descargado.", "El APK no es de esta aplicación.", "El APK no es una versión más nueva de Dino.", "La firma del APK no coincide con la de Dino instalado.", "Falta el permiso para instalar aplicaciones.");
    private static final UpdatePromptText en = new UpdatePromptText("Update available", "There is a new Dino version ({version}). Do you want to download it now?", "Not now", "Download", "Downloading… {percent}%", "Checking that the download finished correctly…", "The download is good. Opening the installer…", "Download again", "I could not finish the update.", "The download was interrupted. The full file did not arrive.", "The server did not deliver the file ({detail}).", "The download is incomplete. The size does not match the server.", "The download arrived empty.", "The downloaded file is not an APK.", "Android could not read the downloaded APK.", "The APK is not from this app.", "The APK is not a newer Dino version.", "The APK signature does not match the installed Dino.", "The permission to install apps is missing.");
    private static final UpdatePromptText hi = new UpdatePromptText("अपडेट उपलब्ध", "Dino का नया वर्शन ({version}) है। क्या अभी डाउनलोड करें?", "अभी नहीं", "डाउनलोड", "डाउनलोड हो रहा है… {percent}%", "जाँच रहा हूँ कि डाउनलोड ठीक रहा…", "डाउनलोड ठीक है। इंस्टॉलर खोल रहा हूँ…", "फिर से डाउनलोड करें", "अपडेट पूरा नहीं हो सका।", "डाउनलोड कट गया। पूरी फ़ाइल नहीं आई।", "सर्वर ने फ़ाइल नहीं दी ({detail})।", "डाउनलोड अधूरा रहा। आकार सर्वर से मेल नहीं खाता।", "डाउनलोड खाली आया।", "डाउनलोड की गई फ़ाइल APK नहीं है।", "Android डाउनलोड किया APK नहीं पढ़ सका।", "यह APK इस ऐप का नहीं है।", "यह APK Dino का नया वर्शन नहीं है।", "APK के हस्ताक्षर इंस्टॉल Dino से मेल नहीं खाते।", "ऐप इंस्टॉल करने की अनुमति नहीं है।");

    private UpdatePromptTexts() {
    }

    public final UpdatePromptText getEs() {
        return es;
    }

    public final UpdatePromptText getEn() {
        return en;
    }

    public final UpdatePromptText getHi() {
        return hi;
    }

    public final UpdatePromptText of(String lang) {
        Intrinsics.checkNotNullParameter(lang, "lang");
        if (Intrinsics.areEqual(lang, "en")) {
            return en;
        }
        return Intrinsics.areEqual(lang, "hi") ? hi : es;
    }

    public final String fill(String template, Pair<String, String>... pairs) {
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        String strReplace$default = template;
        for (Pair<String, String> pair : pairs) {
            String key = (String) pair.component1();
            String value = (String) pair.component2();
            strReplace$default = kotlin.text.StringsKt.replace$default(strReplace$default, "{" + key + "}", value, false, 4, (Object) null);
        }
        return strReplace$default;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003f, code lost:
    
        if (r1.equals("noapk") == false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0093, code lost:
    
        if (r1.equals("apk") == false) goto L51;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String explain(java.lang.String r6, com.dino.prueba.UpdateProblem r7) {
        /*
            Method dump skipped, instruction units count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.dino.prueba.UpdatePromptTexts.explain(java.lang.String, com.dino.prueba.UpdateProblem):java.lang.String");
    }
}
