package com.dino.prueba;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Strings.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J?\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2*\u0010\u000e\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u00100\u000f\"\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u0010¢\u0006\u0002\u0010\u0011J\u000e\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\fR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006¨\u0006\u0014"}, d2 = {"Lcom/dino/prueba/StoreTexts;", "", "()V", "en", "Lcom/dino/prueba/StoreText;", "getEn", "()Lcom/dino/prueba/StoreText;", "es", "getEs", "hi", "getHi", "fill", "", "template", "pairs", "", "Lkotlin/Pair;", "(Ljava/lang/String;[Lkotlin/Pair;)Ljava/lang/String;", "of", "lang", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class StoreTexts {
    public static final int $stable = 0;
    public static final StoreTexts INSTANCE = new StoreTexts();
    private static final StoreText es = new StoreText("Tienda", "Módulos, prueba y compra", "Cargando la tienda…", "No pude conectar con la tienda.", "Reintentar", "La tienda todavía no tiene módulos.", "Buscar por nombre", "Ordenar", "Por defecto", "Menor precio", "Mayor precio", "Compras", "Todas", "Compradas", "Sin comprar", "Ningún módulo coincide.", "Comprar", "Comprado", "Quiero la prueba gratis por {dias} días", "Gratis", "Prueba pedida", "No pude guardar la prueba.", "Este teléfono todavía no está registrado.", "Prueba gratuita", "{dias} días de prueba", "La prueba terminó", "Días", "Horas", "Min", "Seg", "Comprar ahora", "Compra única por {precio}. Se paga una sola vez y el módulo queda en este teléfono.", "Continuar", "No pude abrir el pago.", "No se puede comprar en este momento. Inténtelo de nuevo más tarde.", "¿Tienes problemas con el pago? Escríbenos y te ayudamos.", "Colocar cupón", "Qué es un cupón", "Usa cupones para hacer compras gratis. Para obtener cupones síguenos en las redes sociales.", "Ver la tarjeta", "Ese cupón no es válido.", "Este cupón se encuentra agotado.", "Faltan {segundos} s", "Este módulo solo está disponible en otras versiones de Dino. Por favor actualiza Dino en Ajustes para poder conseguir este módulo.", "Revisando este módulo…", "No pudimos verificar los datos de este módulo en este teléfono. Borramos solo este registro para proteger la compra. En unos segundos se vuelve a abrir.", "No pude revisar el tiempo de la prueba. Mira la conexión e inténtalo de nuevo.", "Esperando la confirmación del pago…", "Cerrar", "Inténtalo más tarde", "El registro de este teléfono todavía no quedó en el servidor. Cuando se complete, la tienda y los módulos vuelven a funcionar.");
    private static final StoreText en = new StoreText("Store", "Modules, trial and purchase", "Loading the store…", "I couldn't connect to the store.", "Try again", "The store has no modules yet.", "Search by name", "Sort", "Default", "Lowest price", "Highest price", "Purchases", "All", "Purchased", "Not purchased", "No module matches.", "Buy", "Owned", "I want the free {dias}-day trial", "Free", "Trial requested", "I couldn't save the trial.", "This phone is not registered yet.", "Free trial", "{dias} trial days", "The trial ended", "Days", "Hours", "Min", "Sec", "Buy now", "One-time purchase for {precio}. You pay once and the module stays on this phone.", "Continue", "I couldn't open the payment.", "You can't buy right now. Try again later.", "Having trouble paying? Write to us and we'll help.", "Enter a coupon", "What a coupon is", "Use coupons to buy for free. To get coupons, follow us on social media.", "See the card", "That coupon is not valid.", "This coupon has run out.", "{segundos}s left", "This module is only available in other versions of Dino. Please update Dino in Settings to get this module.", "Checking this module…", "We couldn't verify this module's data on this phone. We removed only this record to protect the purchase. It will open again in a few seconds.", "I couldn't check the trial time. Look at the connection and try again.", "Waiting for the payment confirmation…", "Close", "Try again later", "This phone’s registration has not reached the server yet. When it does, the store and modules will work again.");
    private static final StoreText hi = new StoreText("स्टोर", "मॉड्यूल, ट्रायल और खरीद", "स्टोर लोड हो रहा है…", "स्टोर से कनेक्ट नहीं हो सका।", "फिर कोशिश करें", "स्टोर में अभी कोई मॉड्यूल नहीं है।", "नाम से खोजें", "क्रम", "सामान्य", "कम कीमत", "ज़्यादा कीमत", "खरीद", "सभी", "खरीदे हुए", "बिना खरीदे", "कोई मॉड्यूल नहीं मिला।", "खरीदें", "खरीदा हुआ", "मुझे {dias} दिन का मुफ़्त ट्रायल चाहिए", "मुफ़्त", "ट्रायल माँग लिया", "ट्रायल सहेज नहीं हो सका।", "यह फ़ोन अभी पंजीकृत नहीं है।", "मुफ़्त ट्रायल", "{dias} दिन की परीक्षा", "ट्रायल खत्म हो गया", "दिन", "घंटे", "मि", "से", "अभी खरीदें", "{precio} की एक बार की खरीद। एक बार भुगतान करें और मॉड्यूल इस फ़ोन पर रह जाता है।", "जारी रखें", "भुगतान नहीं खुल सका।", "अभी खरीद नहीं हो सकती। बाद में फिर कोशिश करें।", "भुगतान में समस्या है? हमें लिखें, हम मदद करेंगे।", "कूपन डालें", "कूपन क्या है", "मुफ़्त खरीदारी के लिए कूपन इस्तेमाल करें। कूपन पाने के लिए हमें सोशल मीडिया पर फ़ॉलो करें।", "कार्ड देखें", "यह कूपन मान्य नहीं है।", "यह कूपन खत्म हो गया है।", "{segundos} सेकंड", "यह मॉड्यूल Dino के दूसरे संस्करणों में ही उपलब्ध है। इसे पाने के लिए सेटिंग्स में Dino अपडेट करें।", "यह मॉड्यूल जाँचा जा रहा है…", "इस फ़ोन पर इस मॉड्यूल का डेटा जाँचा नहीं जा सका। खरीदारी की सुरक्षा के लिए सिर्फ़ यही रिकॉर्ड हटाया गया। कुछ सेकंड में यह फिर खुलेगा।", "ट्रायल का समय नहीं देखा जा सका। कनेक्शन देखकर फिर कोशिश करें।", "भुगतान की पुष्टि का इंतज़ार…", "बंद करें", "बाद में कोशिश करें", "इस फ़ोन का पंजीकरण अभी सर्वर तक नहीं पहुँचा। पूरा होते ही स्टोर और मॉड्यूल फिर चलेंगे।");

    private StoreTexts() {
    }

    public final StoreText getEs() {
        return es;
    }

    public final StoreText getEn() {
        return en;
    }

    public final StoreText getHi() {
        return hi;
    }

    public final StoreText of(String lang) {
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
}
