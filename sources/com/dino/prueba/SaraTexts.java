package com.dino.prueba;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SaraTexts.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b?\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 K2\u00020\u0001:\u0001KB¥\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0003¢\u0006\u0002\u0010\u0017J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003JÑ\u0001\u0010A\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u0003HÆ\u0001J\u0013\u0010B\u001a\u00020C2\b\u0010D\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0016\u0010E\u001a\u00020\u00032\u0006\u0010F\u001a\u00020\u00032\u0006\u0010G\u001a\u00020CJ\t\u0010H\u001a\u00020IHÖ\u0001J\t\u0010J\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0011\u0010\u0016\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0019R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0019R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0019R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0019R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0019R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0019R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0019R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0019R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0019¨\u0006L"}, d2 = {"Lcom/dino/prueba/SaraTexts;", "", "tag", "", "open", "explain", "notice", "accept", "activate", "revoke", "revokeDo", "offline", "loading", "localTitle", "localBody", "localClose", "failTitle", "failNet", "failHttp", "failBlock", "failEmpty", "failSwitch", "failClose", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAccept", "()Ljava/lang/String;", "getActivate", "getExplain", "getFailBlock", "getFailClose", "getFailEmpty", "getFailHttp", "getFailNet", "getFailSwitch", "getFailTitle", "getLoading", "getLocalBody", "getLocalClose", "getLocalTitle", "getNotice", "getOffline", "getOpen", "getRevoke", "getRevokeDo", "getTag", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "failBody", "reason", "switched", "hashCode", "", "toString", "Companion", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class SaraTexts {
    public static final int $stable = 0;
    private final String accept;
    private final String activate;
    private final String explain;
    private final String failBlock;
    private final String failClose;
    private final String failEmpty;
    private final String failHttp;
    private final String failNet;
    private final String failSwitch;
    private final String failTitle;
    private final String loading;
    private final String localBody;
    private final String localClose;
    private final String localTitle;
    private final String notice;
    private final String offline;
    private final String open;
    private final String revoke;
    private final String revokeDo;
    private final String tag;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final SaraTexts es = new SaraTexts("Instrucciones propias", "Activar nueva mascota", "Este asistente es solo para testigos de Jehová. Activarlo asume que lo vas a usar respetando las creencias de los testigos de Jehová y bajo tu responsabilidad. Es el único asistente que tiene instrucciones propias a seguir. Su uso se puede revocar.", "⚠️ Aviso importante: SARA.IA es una aplicación independiente diseñada como asistente personal. No reemplaza ni pretende sustituir ninguna app oficial de JW.ORG. Su contenido está basado en información pública de la organización para facilitar el estudio y organización de los Testigos de Jehová.", "Aceptar", "Activar", "Revocar mascota", "Revocar", "No se pudo conectar. Intente más tarde.", "Descargando instrucciones…", "Sara IA", "Sara IA no se puede usar con modelos locales. Usa modelos en la nube para tener acceso a este asistente.", "Entendido", "No se pudieron descargar las instrucciones", "No hubo conexión para bajar las instrucciones de Sara IA.", "El servidor no entregó las instrucciones de Sara IA.", "La descarga de las instrucciones de Sara IA fue bloqueada.", "Las instrucciones de Sara IA llegaron vacías o incompletas.", "El asistente volvió a Dino.", "Entendido");
    private static final SaraTexts en = new SaraTexts("Her own instructions", "Activate new mascot", "This assistant is only for Jehovah's Witnesses. Activating it means you will use it while respecting the beliefs of Jehovah's Witnesses, and that you do so under your own responsibility. It is the only assistant that has its own instructions to follow. Its use can be revoked.", "⚠️ Important notice: SARA.IA is an independent application designed as a personal assistant. It does not replace and is not intended to substitute any official JW.ORG app. Its content is based on public information from the organization to facilitate the study and organization of Jehovah's Witnesses.", "Accept", "Activate", "Revoke mascot", "Revoke", "Could not connect. Try again later.", "Downloading instructions…", "Sara IA", "Sara IA cannot be used with local models. Use cloud models to access this assistant.", "Got it", "The instructions could not be downloaded", "There was no connection to download Sara IA instructions.", "The server did not deliver Sara IA instructions.", "The download of Sara IA instructions was blocked.", "Sara IA instructions arrived empty or incomplete.", "The assistant went back to Dino.", "Got it");
    private static final SaraTexts hi = new SaraTexts("अपने निर्देश", "नया मासकॉट चालू करें", "यह सहायक केवल यहोवा के साक्षियों के लिए है। इसे चालू करने का अर्थ है कि आप इसका उपयोग यहोवा के साक्षियों की मान्यताओं का सम्मान करते हुए करेंगे, और यह आपकी अपनी ज़िम्मेदारी पर है। यही एकमात्र सहायक है जिसके अपने निर्देश हैं। इसका उपयोग वापस लिया जा सकता है।", "⚠️ महत्वपूर्ण सूचना: SARA.IA एक स्वतंत्र ऐप है जिसे व्यक्तिगत सहायक के रूप में बनाया गया है। यह JW.ORG के किसी आधिकारिक ऐप की जगह नहीं लेता और न ही उसकी जगह लेने का दावा करता है। इसकी सामग्री संगठन की सार्वजनिक जानकारी पर आधारित है, ताकि यहोवा के साक्षियों के अध्ययन और व्यवस्था में मदद मिले।", "स्वीकार करें", "चालू करें", "मासकॉट हटाएँ", "हटाएँ", "कनेक्ट नहीं हो सका। बाद में कोशिश करें।", "निर्देश डाउनलोड हो रहे हैं…", "Sara IA", "Sara IA लोकल मॉडल के साथ नहीं चल सकती। इस सहायक के लिए क्लाउड मॉडल इस्तेमाल करें।", "समझ गया", "निर्देश डाउनलोड नहीं हो सके", "Sara IA के निर्देश डाउनलोड करने के लिए कनेक्शन नहीं मिला।", "सर्वर ने Sara IA के निर्देश नहीं दिए।", "Sara IA के निर्देशों का डाउनलोड रोक दिया गया।", "Sara IA के निर्देश खाली या अधूरे आए।", "सहायक वापस Dino पर चला गया।", "समझ गया");

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTag() {
        return this.tag;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getLoading() {
        return this.loading;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getLocalTitle() {
        return this.localTitle;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getLocalBody() {
        return this.localBody;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getLocalClose() {
        return this.localClose;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getFailTitle() {
        return this.failTitle;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getFailNet() {
        return this.failNet;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getFailHttp() {
        return this.failHttp;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getFailBlock() {
        return this.failBlock;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getFailEmpty() {
        return this.failEmpty;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getFailSwitch() {
        return this.failSwitch;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOpen() {
        return this.open;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getFailClose() {
        return this.failClose;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getExplain() {
        return this.explain;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getNotice() {
        return this.notice;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAccept() {
        return this.accept;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getActivate() {
        return this.activate;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getRevoke() {
        return this.revoke;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getRevokeDo() {
        return this.revokeDo;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getOffline() {
        return this.offline;
    }

    public final SaraTexts copy(String tag, String open, String explain, String notice, String accept, String activate, String revoke, String revokeDo, String offline, String loading, String localTitle, String localBody, String localClose, String failTitle, String failNet, String failHttp, String failBlock, String failEmpty, String failSwitch, String failClose) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(open, "open");
        Intrinsics.checkNotNullParameter(explain, "explain");
        Intrinsics.checkNotNullParameter(notice, "notice");
        Intrinsics.checkNotNullParameter(accept, "accept");
        Intrinsics.checkNotNullParameter(activate, "activate");
        Intrinsics.checkNotNullParameter(revoke, "revoke");
        Intrinsics.checkNotNullParameter(revokeDo, "revokeDo");
        Intrinsics.checkNotNullParameter(offline, "offline");
        Intrinsics.checkNotNullParameter(loading, "loading");
        Intrinsics.checkNotNullParameter(localTitle, "localTitle");
        Intrinsics.checkNotNullParameter(localBody, "localBody");
        Intrinsics.checkNotNullParameter(localClose, "localClose");
        Intrinsics.checkNotNullParameter(failTitle, "failTitle");
        Intrinsics.checkNotNullParameter(failNet, "failNet");
        Intrinsics.checkNotNullParameter(failHttp, "failHttp");
        Intrinsics.checkNotNullParameter(failBlock, "failBlock");
        Intrinsics.checkNotNullParameter(failEmpty, "failEmpty");
        Intrinsics.checkNotNullParameter(failSwitch, "failSwitch");
        Intrinsics.checkNotNullParameter(failClose, "failClose");
        return new SaraTexts(tag, open, explain, notice, accept, activate, revoke, revokeDo, offline, loading, localTitle, localBody, localClose, failTitle, failNet, failHttp, failBlock, failEmpty, failSwitch, failClose);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SaraTexts)) {
            return false;
        }
        SaraTexts saraTexts = (SaraTexts) other;
        return Intrinsics.areEqual(this.tag, saraTexts.tag) && Intrinsics.areEqual(this.open, saraTexts.open) && Intrinsics.areEqual(this.explain, saraTexts.explain) && Intrinsics.areEqual(this.notice, saraTexts.notice) && Intrinsics.areEqual(this.accept, saraTexts.accept) && Intrinsics.areEqual(this.activate, saraTexts.activate) && Intrinsics.areEqual(this.revoke, saraTexts.revoke) && Intrinsics.areEqual(this.revokeDo, saraTexts.revokeDo) && Intrinsics.areEqual(this.offline, saraTexts.offline) && Intrinsics.areEqual(this.loading, saraTexts.loading) && Intrinsics.areEqual(this.localTitle, saraTexts.localTitle) && Intrinsics.areEqual(this.localBody, saraTexts.localBody) && Intrinsics.areEqual(this.localClose, saraTexts.localClose) && Intrinsics.areEqual(this.failTitle, saraTexts.failTitle) && Intrinsics.areEqual(this.failNet, saraTexts.failNet) && Intrinsics.areEqual(this.failHttp, saraTexts.failHttp) && Intrinsics.areEqual(this.failBlock, saraTexts.failBlock) && Intrinsics.areEqual(this.failEmpty, saraTexts.failEmpty) && Intrinsics.areEqual(this.failSwitch, saraTexts.failSwitch) && Intrinsics.areEqual(this.failClose, saraTexts.failClose);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((this.tag.hashCode() * 31) + this.open.hashCode()) * 31) + this.explain.hashCode()) * 31) + this.notice.hashCode()) * 31) + this.accept.hashCode()) * 31) + this.activate.hashCode()) * 31) + this.revoke.hashCode()) * 31) + this.revokeDo.hashCode()) * 31) + this.offline.hashCode()) * 31) + this.loading.hashCode()) * 31) + this.localTitle.hashCode()) * 31) + this.localBody.hashCode()) * 31) + this.localClose.hashCode()) * 31) + this.failTitle.hashCode()) * 31) + this.failNet.hashCode()) * 31) + this.failHttp.hashCode()) * 31) + this.failBlock.hashCode()) * 31) + this.failEmpty.hashCode()) * 31) + this.failSwitch.hashCode()) * 31) + this.failClose.hashCode();
    }

    public String toString() {
        return "SaraTexts(tag=" + this.tag + ", open=" + this.open + ", explain=" + this.explain + ", notice=" + this.notice + ", accept=" + this.accept + ", activate=" + this.activate + ", revoke=" + this.revoke + ", revokeDo=" + this.revokeDo + ", offline=" + this.offline + ", loading=" + this.loading + ", localTitle=" + this.localTitle + ", localBody=" + this.localBody + ", localClose=" + this.localClose + ", failTitle=" + this.failTitle + ", failNet=" + this.failNet + ", failHttp=" + this.failHttp + ", failBlock=" + this.failBlock + ", failEmpty=" + this.failEmpty + ", failSwitch=" + this.failSwitch + ", failClose=" + this.failClose + ")";
    }

    public SaraTexts(String tag, String open, String explain, String notice, String accept, String activate, String revoke, String revokeDo, String offline, String loading, String localTitle, String localBody, String localClose, String failTitle, String failNet, String failHttp, String failBlock, String failEmpty, String failSwitch, String failClose) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(open, "open");
        Intrinsics.checkNotNullParameter(explain, "explain");
        Intrinsics.checkNotNullParameter(notice, "notice");
        Intrinsics.checkNotNullParameter(accept, "accept");
        Intrinsics.checkNotNullParameter(activate, "activate");
        Intrinsics.checkNotNullParameter(revoke, "revoke");
        Intrinsics.checkNotNullParameter(revokeDo, "revokeDo");
        Intrinsics.checkNotNullParameter(offline, "offline");
        Intrinsics.checkNotNullParameter(loading, "loading");
        Intrinsics.checkNotNullParameter(localTitle, "localTitle");
        Intrinsics.checkNotNullParameter(localBody, "localBody");
        Intrinsics.checkNotNullParameter(localClose, "localClose");
        Intrinsics.checkNotNullParameter(failTitle, "failTitle");
        Intrinsics.checkNotNullParameter(failNet, "failNet");
        Intrinsics.checkNotNullParameter(failHttp, "failHttp");
        Intrinsics.checkNotNullParameter(failBlock, "failBlock");
        Intrinsics.checkNotNullParameter(failEmpty, "failEmpty");
        Intrinsics.checkNotNullParameter(failSwitch, "failSwitch");
        Intrinsics.checkNotNullParameter(failClose, "failClose");
        this.tag = tag;
        this.open = open;
        this.explain = explain;
        this.notice = notice;
        this.accept = accept;
        this.activate = activate;
        this.revoke = revoke;
        this.revokeDo = revokeDo;
        this.offline = offline;
        this.loading = loading;
        this.localTitle = localTitle;
        this.localBody = localBody;
        this.localClose = localClose;
        this.failTitle = failTitle;
        this.failNet = failNet;
        this.failHttp = failHttp;
        this.failBlock = failBlock;
        this.failEmpty = failEmpty;
        this.failSwitch = failSwitch;
        this.failClose = failClose;
    }

    public final String getTag() {
        return this.tag;
    }

    public final String getOpen() {
        return this.open;
    }

    public final String getExplain() {
        return this.explain;
    }

    public final String getNotice() {
        return this.notice;
    }

    public final String getAccept() {
        return this.accept;
    }

    public final String getActivate() {
        return this.activate;
    }

    public final String getRevoke() {
        return this.revoke;
    }

    public final String getRevokeDo() {
        return this.revokeDo;
    }

    public final String getOffline() {
        return this.offline;
    }

    public final String getLoading() {
        return this.loading;
    }

    public final String getLocalTitle() {
        return this.localTitle;
    }

    public final String getLocalBody() {
        return this.localBody;
    }

    public final String getLocalClose() {
        return this.localClose;
    }

    public final String getFailTitle() {
        return this.failTitle;
    }

    public final String getFailNet() {
        return this.failNet;
    }

    public final String getFailHttp() {
        return this.failHttp;
    }

    public final String getFailBlock() {
        return this.failBlock;
    }

    public final String getFailEmpty() {
        return this.failEmpty;
    }

    public final String getFailSwitch() {
        return this.failSwitch;
    }

    public final String getFailClose() {
        return this.failClose;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x0031  */
    public final String failBody(String reason, boolean switched) {
        String why;
        Intrinsics.checkNotNullParameter(reason, "reason");
        switch (reason) {
            case "bloqueo":
                why = this.failBlock;
                break;
            case "http":
                why = this.failHttp;
                break;
            case "vacio":
                why = this.failEmpty;
                break;
            default:
                why = this.failNet;
                break;
        }
        if (!switched) {
            return why;
        }
        return why + " " + this.failSwitch;
    }

    /* JADX INFO: compiled from: SaraTexts.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/dino/prueba/SaraTexts$Companion;", "", "()V", "en", "Lcom/dino/prueba/SaraTexts;", "es", "hi", "of", "lang", "", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SaraTexts of(String lang) {
            Intrinsics.checkNotNullParameter(lang, "lang");
            if (Intrinsics.areEqual(lang, "en")) {
                return SaraTexts.en;
            }
            return Intrinsics.areEqual(lang, "hi") ? SaraTexts.hi : SaraTexts.es;
        }
    }
}
