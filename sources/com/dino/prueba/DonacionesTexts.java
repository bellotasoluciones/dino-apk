package com.dino.prueba;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DonacionesTexts.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\bi\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 r2\u00020\u0001:\u0001rB\u0095\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0003\u0012\u0006\u0010\u0017\u001a\u00020\u0003\u0012\u0006\u0010\u0018\u001a\u00020\u0003\u0012\u0006\u0010\u0019\u001a\u00020\u0003\u0012\u0006\u0010\u001a\u001a\u00020\u0003\u0012\u0006\u0010\u001b\u001a\u00020\u0003\u0012\u0006\u0010\u001c\u001a\u00020\u0003\u0012\u0006\u0010\u001d\u001a\u00020\u0003\u0012\u0006\u0010\u001e\u001a\u00020\u0003\u0012\u0006\u0010\u001f\u001a\u00020\u0003\u0012\u0006\u0010 \u001a\u00020\u0003\u0012\u0006\u0010!\u001a\u00020\u0003\u0012\u0006\u0010\"\u001a\u00020\u0003\u0012\u0006\u0010#\u001a\u00020\u0003\u0012\u0006\u0010$\u001a\u00020\u0003¢\u0006\u0002\u0010%J\t\u0010I\u001a\u00020\u0003HÆ\u0003J\t\u0010J\u001a\u00020\u0003HÆ\u0003J\t\u0010K\u001a\u00020\u0003HÆ\u0003J\t\u0010L\u001a\u00020\u0003HÆ\u0003J\t\u0010M\u001a\u00020\u0003HÆ\u0003J\t\u0010N\u001a\u00020\u0003HÆ\u0003J\t\u0010O\u001a\u00020\u0003HÆ\u0003J\t\u0010P\u001a\u00020\u0003HÆ\u0003J\t\u0010Q\u001a\u00020\u0003HÆ\u0003J\t\u0010R\u001a\u00020\u0003HÆ\u0003J\t\u0010S\u001a\u00020\u0003HÆ\u0003J\t\u0010T\u001a\u00020\u0003HÆ\u0003J\t\u0010U\u001a\u00020\u0003HÆ\u0003J\t\u0010V\u001a\u00020\u0003HÆ\u0003J\t\u0010W\u001a\u00020\u0003HÆ\u0003J\t\u0010X\u001a\u00020\u0003HÆ\u0003J\t\u0010Y\u001a\u00020\u0003HÆ\u0003J\t\u0010Z\u001a\u00020\u0003HÆ\u0003J\t\u0010[\u001a\u00020\u0003HÆ\u0003J\t\u0010\\\u001a\u00020\u0003HÆ\u0003J\t\u0010]\u001a\u00020\u0003HÆ\u0003J\t\u0010^\u001a\u00020\u0003HÆ\u0003J\t\u0010_\u001a\u00020\u0003HÆ\u0003J\t\u0010`\u001a\u00020\u0003HÆ\u0003J\t\u0010a\u001a\u00020\u0003HÆ\u0003J\t\u0010b\u001a\u00020\u0003HÆ\u0003J\t\u0010c\u001a\u00020\u0003HÆ\u0003J\t\u0010d\u001a\u00020\u0003HÆ\u0003J\t\u0010e\u001a\u00020\u0003HÆ\u0003J\t\u0010f\u001a\u00020\u0003HÆ\u0003J\t\u0010g\u001a\u00020\u0003HÆ\u0003J\t\u0010h\u001a\u00020\u0003HÆ\u0003J\t\u0010i\u001a\u00020\u0003HÆ\u0003J\t\u0010j\u001a\u00020\u0003HÆ\u0003JÝ\u0002\u0010k\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u001b\u001a\u00020\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u00032\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u00032\b\b\u0002\u0010\u001f\u001a\u00020\u00032\b\b\u0002\u0010 \u001a\u00020\u00032\b\b\u0002\u0010!\u001a\u00020\u00032\b\b\u0002\u0010\"\u001a\u00020\u00032\b\b\u0002\u0010#\u001a\u00020\u00032\b\b\u0002\u0010$\u001a\u00020\u0003HÆ\u0001J\u0013\u0010l\u001a\u00020m2\b\u0010n\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010o\u001a\u00020pHÖ\u0001J\t\u0010q\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010'R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010'R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010'R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010'R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010'R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010'R\u0011\u0010#\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010'R\u0011\u0010\"\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010'R\u0011\u0010\u001f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010'R\u0011\u0010\u001e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010'R\u0011\u0010 \u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010'R\u0011\u0010!\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010'R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010'R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010'R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010'R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010'R\u0011\u0010$\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u0010'R\u0011\u0010\u0018\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u0010'R\u0011\u0010\u001a\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u0010'R\u0011\u0010\u0017\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u0010'R\u0011\u0010\u0019\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b<\u0010'R\u0011\u0010\u0016\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b=\u0010'R\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b>\u0010'R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b?\u0010'R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b@\u0010'R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bA\u0010'R\u0011\u0010\u001b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bB\u0010'R\u0011\u0010\u001d\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bC\u0010'R\u0011\u0010\u001c\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bD\u0010'R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bE\u0010'R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bF\u0010'R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bG\u0010'R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bH\u0010'¨\u0006s"}, d2 = {"Lcom/dino/prueba/DonacionesTexts;", "", "title", "", "sub", "eyebrow", "headline", "lead", "donate", "voices", "voicesSub", "imageAlt", "amountTitle", "amountHint", "amountLabel", "amountGo", "amountCancel", "amountMin", "payWait", "payOk", "payFail", "noteTitle", "noteSub", "name", "msg", "namePh", "msgPh", "save", "saving", "saved", "errName", "errMsg", "errPay", "errRepeat", "errLimit", "errGeneral", "loadFail", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAmountCancel", "()Ljava/lang/String;", "getAmountGo", "getAmountHint", "getAmountLabel", "getAmountMin", "getAmountTitle", "getDonate", "getErrGeneral", "getErrLimit", "getErrMsg", "getErrName", "getErrPay", "getErrRepeat", "getEyebrow", "getHeadline", "getImageAlt", "getLead", "getLoadFail", "getMsg", "getMsgPh", "getName", "getNamePh", "getNoteSub", "getNoteTitle", "getPayFail", "getPayOk", "getPayWait", "getSave", "getSaved", "getSaving", "getSub", "getTitle", "getVoices", "getVoicesSub", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component3", "component30", "component31", "component32", "component33", "component34", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class DonacionesTexts {
    public static final int $stable = 0;
    private final String amountCancel;
    private final String amountGo;
    private final String amountHint;
    private final String amountLabel;
    private final String amountMin;
    private final String amountTitle;
    private final String donate;
    private final String errGeneral;
    private final String errLimit;
    private final String errMsg;
    private final String errName;
    private final String errPay;
    private final String errRepeat;
    private final String eyebrow;
    private final String headline;
    private final String imageAlt;
    private final String lead;
    private final String loadFail;
    private final String msg;
    private final String msgPh;
    private final String name;
    private final String namePh;
    private final String noteSub;
    private final String noteTitle;
    private final String payFail;
    private final String payOk;
    private final String payWait;
    private final String save;
    private final String saved;
    private final String saving;
    private final String sub;
    private final String title;
    private final String voices;
    private final String voicesSub;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final DonacionesTexts es = new DonacionesTexts("Donaciones", "Apoya a Dino y deja tu comentario", "Apoya a Dino", "Si Dino te ayuda, ayúdalo a crecer", "Con tu donación, Dino puede seguir mejorando y recibiendo actualizaciones. Al donar, tu comentario queda aquí, y todas las personas que tengan Dino instalado podrán leerlo.", "Donar a Dino", "Mensajes de quienes apoyan a Dino", "Al donar, puedes dejar tu nombre y un mensaje aquí.", "Dino abrazando un corazón para las donaciones", "¿Cuánto quieres donar?", "El mínimo es 2.000 pesos colombianos.", "Cantidad en pesos", "Ir a pagar", "Cancelar", "La donación no puede ser menor de 2.000 pesos colombianos.", "Estamos esperando que se confirme el pago. Puedes seguir aquí o volver después.", "Gracias por apoyar a Dino. Ya puedes dejar tu comentario.", "El pago no se completó. Puedes intentarlo de nuevo.", "Deja tu mensaje", "Tu nombre y tu mensaje aparecerán aquí y en la página de Dino.", "Tu nombre", "Tu mensaje", "Cómo quieres que aparezca", "¿Qué te gusta de Dino?", "Guardar", "Guardando…", "Tu mensaje ya está publicado.", "Escribe tu nombre (mínimo 2 letras).", "Escribe un mensaje (mínimo 3 letras).", "Solo se puede comentar cuando la donación está aprobada.", "Ya dejaste un mensaje con esta donación.", "Has enviado varios intentos seguidos. Inténtalo más tarde.", "No pude completar eso. Inténtalo de nuevo.", "No pude cargar los mensajes.");
    private static final DonacionesTexts en = new DonacionesTexts("Donations", "Support Dino and leave your comment", "Support Dino", "If Dino helps you, help Dino grow", "With your donation, Dino can keep improving and getting updates. When you donate, your comment stays here, and everyone who has Dino installed will be able to read it.", "Donate to Dino", "Messages from people who support Dino", "When you donate, you can leave your name and a message here.", "Dino hugging a heart for donations", "How much do you want to donate?", "The minimum is 2,000 Colombian pesos.", "Amount in pesos", "Go to payment", "Cancel", "The donation cannot be less than 2,000 Colombian pesos.", "We are waiting for the payment to be confirmed. You can stay here or come back later.", "Thank you for supporting Dino. You can leave your comment now.", "The payment was not completed. You can try again.", "Leave your message", "Your name and message will appear here and on Dino’s page.", "Your name", "Your message", "How you want it to appear", "What do you like about Dino?", "Save", "Saving…", "Your message is now published.", "Type your name (at least 2 letters).", "Type a message (at least 3 letters).", "You can comment only after the donation is approved.", "You already left a message with this donation.", "You sent several attempts in a row. Try again later.", "I couldn’t complete that. Please try again.", "I couldn’t load the messages.");
    private static final DonacionesTexts hi = new DonacionesTexts("दान", "Dino का साथ दें और अपनी टिप्पणी छोड़ें", "Dino का साथ दें", "अगर Dino आपकी मदद करता है, तो उसे बढ़ने में मदद करें", "आपके दान से Dino बेहतर होता रहेगा और अपडेट पाता रहेगा। दान करने पर आपकी टिप्पणी यहाँ रहती है, और जिनके पास Dino इंस्टॉल है वे सभी उसे पढ़ सकेंगे।", "Dino को दान दें", "Dino का साथ देने वालों के संदेश", "दान करने पर आप यहाँ अपना नाम और संदेश छोड़ सकते हैं।", "दान के लिए दिल गले लगाए Dino", "आप कितना दान करना चाहते हैं?", "न्यूनतम 2.000 कोलंबियाई पेसो है।", "राशि पेसो में", "भुगतान पर जाएँ", "रद्द करें", "दान 2.000 कोलंबियाई पेसो से कम नहीं हो सकता।", "हम भुगतान की पुष्टि का इंतज़ार कर रहे हैं। आप यहाँ रह सकते हैं या बाद में लौट सकते हैं।", "Dino का साथ देने के लिए धन्यवाद। अब आप अपनी टिप्पणी छोड़ सकते हैं।", "भुगतान पूरा नहीं हुआ। आप फिर कोशिश कर सकते हैं।", "अपना संदेश छोड़ें", "आपका नाम और संदेश यहाँ और Dino के पेज पर दिखेगा।", "आपका नाम", "आपका संदेश", "आप किस नाम से दिखना चाहते हैं", "आपको Dino में क्या पसंद है?", "सहेजें", "सहेजा जा रहा है…", "आपका संदेश प्रकाशित हो गया।", "अपना नाम लिखें (कम से कम 2 अक्षर)।", "संदेश लिखें (कम से कम 3 अक्षर)।", "दान स्वीकार होने के बाद ही टिप्पणी की जा सकती है।", "आप इस दान से पहले ही संदेश छोड़ चुके हैं।", "आपने लगातार कई कोशिशें कीं। बाद में कोशिश करें।", "यह पूरा नहीं हो सका। फिर कोशिश करें।", "संदेश लोड नहीं हो सके।");

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getAmountTitle() {
        return this.amountTitle;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getAmountHint() {
        return this.amountHint;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getAmountLabel() {
        return this.amountLabel;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getAmountGo() {
        return this.amountGo;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getAmountCancel() {
        return this.amountCancel;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getAmountMin() {
        return this.amountMin;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getPayWait() {
        return this.payWait;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getPayOk() {
        return this.payOk;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getPayFail() {
        return this.payFail;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getNoteTitle() {
        return this.noteTitle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSub() {
        return this.sub;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getNoteSub() {
        return this.noteSub;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getMsg() {
        return this.msg;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getNamePh() {
        return this.namePh;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getMsgPh() {
        return this.msgPh;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getSave() {
        return this.save;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getSaving() {
        return this.saving;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final String getSaved() {
        return this.saved;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final String getErrName() {
        return this.errName;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final String getErrMsg() {
        return this.errMsg;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEyebrow() {
        return this.eyebrow;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final String getErrPay() {
        return this.errPay;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final String getErrRepeat() {
        return this.errRepeat;
    }

    /* JADX INFO: renamed from: component32, reason: from getter */
    public final String getErrLimit() {
        return this.errLimit;
    }

    /* JADX INFO: renamed from: component33, reason: from getter */
    public final String getErrGeneral() {
        return this.errGeneral;
    }

    /* JADX INFO: renamed from: component34, reason: from getter */
    public final String getLoadFail() {
        return this.loadFail;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getHeadline() {
        return this.headline;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLead() {
        return this.lead;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDonate() {
        return this.donate;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getVoices() {
        return this.voices;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getVoicesSub() {
        return this.voicesSub;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getImageAlt() {
        return this.imageAlt;
    }

    public final DonacionesTexts copy(String title, String sub, String eyebrow, String headline, String lead, String donate, String voices, String voicesSub, String imageAlt, String amountTitle, String amountHint, String amountLabel, String amountGo, String amountCancel, String amountMin, String payWait, String payOk, String payFail, String noteTitle, String noteSub, String name, String msg, String namePh, String msgPh, String save, String saving, String saved, String errName, String errMsg, String errPay, String errRepeat, String errLimit, String errGeneral, String loadFail) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(sub, "sub");
        Intrinsics.checkNotNullParameter(eyebrow, "eyebrow");
        Intrinsics.checkNotNullParameter(headline, "headline");
        Intrinsics.checkNotNullParameter(lead, "lead");
        Intrinsics.checkNotNullParameter(donate, "donate");
        Intrinsics.checkNotNullParameter(voices, "voices");
        Intrinsics.checkNotNullParameter(voicesSub, "voicesSub");
        Intrinsics.checkNotNullParameter(imageAlt, "imageAlt");
        Intrinsics.checkNotNullParameter(amountTitle, "amountTitle");
        Intrinsics.checkNotNullParameter(amountHint, "amountHint");
        Intrinsics.checkNotNullParameter(amountLabel, "amountLabel");
        Intrinsics.checkNotNullParameter(amountGo, "amountGo");
        Intrinsics.checkNotNullParameter(amountCancel, "amountCancel");
        Intrinsics.checkNotNullParameter(amountMin, "amountMin");
        Intrinsics.checkNotNullParameter(payWait, "payWait");
        Intrinsics.checkNotNullParameter(payOk, "payOk");
        Intrinsics.checkNotNullParameter(payFail, "payFail");
        Intrinsics.checkNotNullParameter(noteTitle, "noteTitle");
        Intrinsics.checkNotNullParameter(noteSub, "noteSub");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(namePh, "namePh");
        Intrinsics.checkNotNullParameter(msgPh, "msgPh");
        Intrinsics.checkNotNullParameter(save, "save");
        Intrinsics.checkNotNullParameter(saving, "saving");
        Intrinsics.checkNotNullParameter(saved, "saved");
        Intrinsics.checkNotNullParameter(errName, "errName");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        Intrinsics.checkNotNullParameter(errPay, "errPay");
        Intrinsics.checkNotNullParameter(errRepeat, "errRepeat");
        Intrinsics.checkNotNullParameter(errLimit, "errLimit");
        Intrinsics.checkNotNullParameter(errGeneral, "errGeneral");
        Intrinsics.checkNotNullParameter(loadFail, "loadFail");
        return new DonacionesTexts(title, sub, eyebrow, headline, lead, donate, voices, voicesSub, imageAlt, amountTitle, amountHint, amountLabel, amountGo, amountCancel, amountMin, payWait, payOk, payFail, noteTitle, noteSub, name, msg, namePh, msgPh, save, saving, saved, errName, errMsg, errPay, errRepeat, errLimit, errGeneral, loadFail);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DonacionesTexts)) {
            return false;
        }
        DonacionesTexts donacionesTexts = (DonacionesTexts) other;
        return Intrinsics.areEqual(this.title, donacionesTexts.title) && Intrinsics.areEqual(this.sub, donacionesTexts.sub) && Intrinsics.areEqual(this.eyebrow, donacionesTexts.eyebrow) && Intrinsics.areEqual(this.headline, donacionesTexts.headline) && Intrinsics.areEqual(this.lead, donacionesTexts.lead) && Intrinsics.areEqual(this.donate, donacionesTexts.donate) && Intrinsics.areEqual(this.voices, donacionesTexts.voices) && Intrinsics.areEqual(this.voicesSub, donacionesTexts.voicesSub) && Intrinsics.areEqual(this.imageAlt, donacionesTexts.imageAlt) && Intrinsics.areEqual(this.amountTitle, donacionesTexts.amountTitle) && Intrinsics.areEqual(this.amountHint, donacionesTexts.amountHint) && Intrinsics.areEqual(this.amountLabel, donacionesTexts.amountLabel) && Intrinsics.areEqual(this.amountGo, donacionesTexts.amountGo) && Intrinsics.areEqual(this.amountCancel, donacionesTexts.amountCancel) && Intrinsics.areEqual(this.amountMin, donacionesTexts.amountMin) && Intrinsics.areEqual(this.payWait, donacionesTexts.payWait) && Intrinsics.areEqual(this.payOk, donacionesTexts.payOk) && Intrinsics.areEqual(this.payFail, donacionesTexts.payFail) && Intrinsics.areEqual(this.noteTitle, donacionesTexts.noteTitle) && Intrinsics.areEqual(this.noteSub, donacionesTexts.noteSub) && Intrinsics.areEqual(this.name, donacionesTexts.name) && Intrinsics.areEqual(this.msg, donacionesTexts.msg) && Intrinsics.areEqual(this.namePh, donacionesTexts.namePh) && Intrinsics.areEqual(this.msgPh, donacionesTexts.msgPh) && Intrinsics.areEqual(this.save, donacionesTexts.save) && Intrinsics.areEqual(this.saving, donacionesTexts.saving) && Intrinsics.areEqual(this.saved, donacionesTexts.saved) && Intrinsics.areEqual(this.errName, donacionesTexts.errName) && Intrinsics.areEqual(this.errMsg, donacionesTexts.errMsg) && Intrinsics.areEqual(this.errPay, donacionesTexts.errPay) && Intrinsics.areEqual(this.errRepeat, donacionesTexts.errRepeat) && Intrinsics.areEqual(this.errLimit, donacionesTexts.errLimit) && Intrinsics.areEqual(this.errGeneral, donacionesTexts.errGeneral) && Intrinsics.areEqual(this.loadFail, donacionesTexts.loadFail);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((this.title.hashCode() * 31) + this.sub.hashCode()) * 31) + this.eyebrow.hashCode()) * 31) + this.headline.hashCode()) * 31) + this.lead.hashCode()) * 31) + this.donate.hashCode()) * 31) + this.voices.hashCode()) * 31) + this.voicesSub.hashCode()) * 31) + this.imageAlt.hashCode()) * 31) + this.amountTitle.hashCode()) * 31) + this.amountHint.hashCode()) * 31) + this.amountLabel.hashCode()) * 31) + this.amountGo.hashCode()) * 31) + this.amountCancel.hashCode()) * 31) + this.amountMin.hashCode()) * 31) + this.payWait.hashCode()) * 31) + this.payOk.hashCode()) * 31) + this.payFail.hashCode()) * 31) + this.noteTitle.hashCode()) * 31) + this.noteSub.hashCode()) * 31) + this.name.hashCode()) * 31) + this.msg.hashCode()) * 31) + this.namePh.hashCode()) * 31) + this.msgPh.hashCode()) * 31) + this.save.hashCode()) * 31) + this.saving.hashCode()) * 31) + this.saved.hashCode()) * 31) + this.errName.hashCode()) * 31) + this.errMsg.hashCode()) * 31) + this.errPay.hashCode()) * 31) + this.errRepeat.hashCode()) * 31) + this.errLimit.hashCode()) * 31) + this.errGeneral.hashCode()) * 31) + this.loadFail.hashCode();
    }

    public String toString() {
        return "DonacionesTexts(title=" + this.title + ", sub=" + this.sub + ", eyebrow=" + this.eyebrow + ", headline=" + this.headline + ", lead=" + this.lead + ", donate=" + this.donate + ", voices=" + this.voices + ", voicesSub=" + this.voicesSub + ", imageAlt=" + this.imageAlt + ", amountTitle=" + this.amountTitle + ", amountHint=" + this.amountHint + ", amountLabel=" + this.amountLabel + ", amountGo=" + this.amountGo + ", amountCancel=" + this.amountCancel + ", amountMin=" + this.amountMin + ", payWait=" + this.payWait + ", payOk=" + this.payOk + ", payFail=" + this.payFail + ", noteTitle=" + this.noteTitle + ", noteSub=" + this.noteSub + ", name=" + this.name + ", msg=" + this.msg + ", namePh=" + this.namePh + ", msgPh=" + this.msgPh + ", save=" + this.save + ", saving=" + this.saving + ", saved=" + this.saved + ", errName=" + this.errName + ", errMsg=" + this.errMsg + ", errPay=" + this.errPay + ", errRepeat=" + this.errRepeat + ", errLimit=" + this.errLimit + ", errGeneral=" + this.errGeneral + ", loadFail=" + this.loadFail + ")";
    }

    public DonacionesTexts(String title, String sub, String eyebrow, String headline, String lead, String donate, String voices, String voicesSub, String imageAlt, String amountTitle, String amountHint, String amountLabel, String amountGo, String amountCancel, String amountMin, String payWait, String payOk, String payFail, String noteTitle, String noteSub, String name, String msg, String namePh, String msgPh, String save, String saving, String saved, String errName, String errMsg, String errPay, String errRepeat, String errLimit, String errGeneral, String loadFail) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(sub, "sub");
        Intrinsics.checkNotNullParameter(eyebrow, "eyebrow");
        Intrinsics.checkNotNullParameter(headline, "headline");
        Intrinsics.checkNotNullParameter(lead, "lead");
        Intrinsics.checkNotNullParameter(donate, "donate");
        Intrinsics.checkNotNullParameter(voices, "voices");
        Intrinsics.checkNotNullParameter(voicesSub, "voicesSub");
        Intrinsics.checkNotNullParameter(imageAlt, "imageAlt");
        Intrinsics.checkNotNullParameter(amountTitle, "amountTitle");
        Intrinsics.checkNotNullParameter(amountHint, "amountHint");
        Intrinsics.checkNotNullParameter(amountLabel, "amountLabel");
        Intrinsics.checkNotNullParameter(amountGo, "amountGo");
        Intrinsics.checkNotNullParameter(amountCancel, "amountCancel");
        Intrinsics.checkNotNullParameter(amountMin, "amountMin");
        Intrinsics.checkNotNullParameter(payWait, "payWait");
        Intrinsics.checkNotNullParameter(payOk, "payOk");
        Intrinsics.checkNotNullParameter(payFail, "payFail");
        Intrinsics.checkNotNullParameter(noteTitle, "noteTitle");
        Intrinsics.checkNotNullParameter(noteSub, "noteSub");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(namePh, "namePh");
        Intrinsics.checkNotNullParameter(msgPh, "msgPh");
        Intrinsics.checkNotNullParameter(save, "save");
        Intrinsics.checkNotNullParameter(saving, "saving");
        Intrinsics.checkNotNullParameter(saved, "saved");
        Intrinsics.checkNotNullParameter(errName, "errName");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        Intrinsics.checkNotNullParameter(errPay, "errPay");
        Intrinsics.checkNotNullParameter(errRepeat, "errRepeat");
        Intrinsics.checkNotNullParameter(errLimit, "errLimit");
        Intrinsics.checkNotNullParameter(errGeneral, "errGeneral");
        Intrinsics.checkNotNullParameter(loadFail, "loadFail");
        this.title = title;
        this.sub = sub;
        this.eyebrow = eyebrow;
        this.headline = headline;
        this.lead = lead;
        this.donate = donate;
        this.voices = voices;
        this.voicesSub = voicesSub;
        this.imageAlt = imageAlt;
        this.amountTitle = amountTitle;
        this.amountHint = amountHint;
        this.amountLabel = amountLabel;
        this.amountGo = amountGo;
        this.amountCancel = amountCancel;
        this.amountMin = amountMin;
        this.payWait = payWait;
        this.payOk = payOk;
        this.payFail = payFail;
        this.noteTitle = noteTitle;
        this.noteSub = noteSub;
        this.name = name;
        this.msg = msg;
        this.namePh = namePh;
        this.msgPh = msgPh;
        this.save = save;
        this.saving = saving;
        this.saved = saved;
        this.errName = errName;
        this.errMsg = errMsg;
        this.errPay = errPay;
        this.errRepeat = errRepeat;
        this.errLimit = errLimit;
        this.errGeneral = errGeneral;
        this.loadFail = loadFail;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getSub() {
        return this.sub;
    }

    public final String getEyebrow() {
        return this.eyebrow;
    }

    public final String getHeadline() {
        return this.headline;
    }

    public final String getLead() {
        return this.lead;
    }

    public final String getDonate() {
        return this.donate;
    }

    public final String getVoices() {
        return this.voices;
    }

    public final String getVoicesSub() {
        return this.voicesSub;
    }

    public final String getImageAlt() {
        return this.imageAlt;
    }

    public final String getAmountTitle() {
        return this.amountTitle;
    }

    public final String getAmountHint() {
        return this.amountHint;
    }

    public final String getAmountLabel() {
        return this.amountLabel;
    }

    public final String getAmountGo() {
        return this.amountGo;
    }

    public final String getAmountCancel() {
        return this.amountCancel;
    }

    public final String getAmountMin() {
        return this.amountMin;
    }

    public final String getPayWait() {
        return this.payWait;
    }

    public final String getPayOk() {
        return this.payOk;
    }

    public final String getPayFail() {
        return this.payFail;
    }

    public final String getNoteTitle() {
        return this.noteTitle;
    }

    public final String getNoteSub() {
        return this.noteSub;
    }

    public final String getName() {
        return this.name;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final String getNamePh() {
        return this.namePh;
    }

    public final String getMsgPh() {
        return this.msgPh;
    }

    public final String getSave() {
        return this.save;
    }

    public final String getSaving() {
        return this.saving;
    }

    public final String getSaved() {
        return this.saved;
    }

    public final String getErrName() {
        return this.errName;
    }

    public final String getErrMsg() {
        return this.errMsg;
    }

    public final String getErrPay() {
        return this.errPay;
    }

    public final String getErrRepeat() {
        return this.errRepeat;
    }

    public final String getErrLimit() {
        return this.errLimit;
    }

    public final String getErrGeneral() {
        return this.errGeneral;
    }

    public final String getLoadFail() {
        return this.loadFail;
    }

    /* JADX INFO: compiled from: DonacionesTexts.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/dino/prueba/DonacionesTexts$Companion;", "", "()V", "en", "Lcom/dino/prueba/DonacionesTexts;", "es", "hi", "of", "lang", "", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final DonacionesTexts of(String lang) {
            Intrinsics.checkNotNullParameter(lang, "lang");
            if (Intrinsics.areEqual(lang, "en")) {
                return DonacionesTexts.en;
            }
            return Intrinsics.areEqual(lang, "hi") ? DonacionesTexts.hi : DonacionesTexts.es;
        }
    }
}
