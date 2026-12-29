package com.dino.prueba;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Strings.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\rR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006¨\u0006\u000e"}, d2 = {"Lcom/dino/prueba/TelegramTexts;", "", "()V", "en", "Lcom/dino/prueba/TelegramText;", "getEn", "()Lcom/dino/prueba/TelegramText;", "es", "getEs", "hi", "getHi", "of", "lang", "", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class TelegramTexts {
    public static final int $stable = 0;
    public static final TelegramTexts INSTANCE = new TelegramTexts();
    private static final TelegramText es = new TelegramText("Telegram", "Bot de Telegram", "Solo se conecta con un bot. Sigue los pasos en orden y pega el token abajo. Dino no pide la contraseña de Telegram ni la cuenta.", "Datos guardados", "Faltan datos", "La forma fácil. Creas un bot y pegas el token que te entrega. No es tu cuenta ni tu contraseña.", "Abre Telegram y entra al chat de ", ". Es el bot oficial. Si ves otro con un nombre parecido, no es.", "Escribe /newbot y envíalo.", "Te pide un nombre para mostrar. Puede llevar espacios. Por ejemplo: Dino de Ana.", "Luego te pide un usuario. Sin espacios, termina en bot y no puede estar ocupado. Por ejemplo: dino_ana_bot. Si dice que ya existe, inventa otro.", "BotFather responde con el token. Es una sola línea: números, dos puntos y letras. Cópiala completa, sin espacios ni texto de más.", "Pégala en Token del bot y pulsa Guardar conexión.", "Token del bot", "La línea completa de BotFather. Lleva números, dos puntos y letras.", "Guardar conexión", "Quedó guardado en este teléfono.", "Quién puede escribirle", "La primera persona que le escribe al bot queda guardada sola. Aquí agregas o quitas a las demás. Cada una lleva su id de Telegram y un nombre.", "Todavía no hay nadie. El primero que le escriba al bot queda guardado.", "Nombre", "Id de Telegram", "Agregar", "Guardar nombre", "Quitar", "El bot está escuchando", "El bot no está escuchando");
    private static final TelegramText en = new TelegramText("Telegram", "Telegram bot", "This only connects with a bot. Follow the steps in order and paste the token below. Dino does not ask for your Telegram password or your account.", "Saved", "Details missing", "The easy way. You create a bot and paste the token it gives you. This is not your account or your password.", "Open Telegram and open the chat ", ". That is the official bot. Skip any other with a similar name.", "Type /newbot and send it.", "It asks for a display name. Spaces are fine. For example: Ana's Dino.", "Then it asks for a username. No spaces, it must end in bot, and it must be free. For example: dino_ana_bot. If it is taken, try another.", "BotFather replies with the token. It is one line: numbers, a colon and letters. Copy the whole line, with nothing extra.", "Paste it in Bot token and press Save connection.", "Bot token", "The full line from BotFather. It has numbers, a colon and letters.", "Save connection", "Saved on this phone.", "Who can write to it", "The first person who writes to the bot is saved alone. Here you add or remove the others. Each one has a Telegram id and a name.", "Nobody yet. The first person who writes to the bot is saved.", "Name", "Telegram id", "Add", "Save name", "Remove", "The bot is listening", "The bot is not listening");
    private static final TelegramText hi = new TelegramText("Telegram", "Telegram बॉट", "सिर्फ़ बॉट से जुड़ता है। चरणों को क्रम से करें और नीचे टोकन चिपकाएँ। Dino Telegram का पासवर्ड या खाता नहीं माँगता।", "सहेजा गया", "डेटा बाकी है", "आसान तरीका। एक बॉट बनाते हैं और जो टोकन मिले उसे चिपकाते हैं। यह आपका खाता या पासवर्ड नहीं है।", "Telegram खोलें और ", " की चैट खोलें। वही आधिकारिक बॉट है। मिलता-जुलता नाम वाला दूसरा बॉट न खोलें।", "/newbot लिखकर भेजें।", "यह दिखने वाला नाम माँगता है। स्पेस चलते हैं। उदाहरण: Dino de Ana।", "फिर यूज़रनेम माँगता है। स्पेस नहीं, आखिर में bot, और खाली होना चाहिए। उदाहरण: dino_ana_bot। अगर लिया हुआ हो तो दूसरा लिखें।", "BotFather टोकन देता है। एक पंक्ति: अंक, कोलन और अक्षर। पूरी कॉपी करें, अतिरिक्त लिखावट नहीं।", "इसे बॉट टोकन में चिपकाएँ और कनेक्शन सहेजें दबाएँ।", "बॉट टोकन", "BotFather की पूरी पंक्ति। उसमें अंक, कोलन और अक्षर होते हैं।", "कनेक्शन सहेजें", "इस फ़ोन पर सहेजा गया।", "कौन लिख सकता है", "बॉट को लिखने वाला पहला व्यक्ति अकेला सहेजा जाता है। यहाँ बाकी लोगों को जोड़ें या हटाएँ। हर एक का Telegram id और नाम होता है।", "अभी कोई नहीं। बॉट को लिखने वाला पहला व्यक्ति सहेजा जाएगा।", "नाम", "Telegram id", "जोड़ें", "नाम सहेजें", "हटाएँ", "बॉट सुन रहा है", "बॉट नहीं सुन रहा");

    private TelegramTexts() {
    }

    public final TelegramText getEs() {
        return es;
    }

    public final TelegramText getEn() {
        return en;
    }

    public final TelegramText getHi() {
        return hi;
    }

    public final TelegramText of(String lang) {
        Intrinsics.checkNotNullParameter(lang, "lang");
        if (Intrinsics.areEqual(lang, "en")) {
            return en;
        }
        return Intrinsics.areEqual(lang, "hi") ? hi : es;
    }
}
