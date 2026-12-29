package com.dino.prueba;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MeetingTexts.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\"\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 )2\u00020\u0001:\u0001)B}\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003¢\u0006\u0002\u0010\u0012J?\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u00032*\u0010%\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030'0&\"\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030'¢\u0006\u0002\u0010(R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0014¨\u0006*"}, d2 = {"Lcom/dino/prueba/MeetingTexts;", "", "panelTitle", "", "panelEmpty", "panelHint", "panelClose", "panelSumming", "openPanel", "statPoints", "statHeard", "noted", "listening", "channel", "stop", "compact", "recording", "liveNotes", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getChannel", "()Ljava/lang/String;", "getCompact", "getListening", "getLiveNotes", "getNoted", "getOpenPanel", "getPanelClose", "getPanelEmpty", "getPanelHint", "getPanelSumming", "getPanelTitle", "getRecording", "getStatHeard", "getStatPoints", "getStop", "fill", "template", "pairs", "", "Lkotlin/Pair;", "(Ljava/lang/String;[Lkotlin/Pair;)Ljava/lang/String;", "Companion", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MeetingTexts {
    public static final int $stable = 0;
    private final String channel;
    private final String compact;
    private final String listening;
    private final String liveNotes;
    private final String noted;
    private final String openPanel;
    private final String panelClose;
    private final String panelEmpty;
    private final String panelHint;
    private final String panelSumming;
    private final String panelTitle;
    private final String recording;
    private final String statHeard;
    private final String statPoints;
    private final String stop;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final MeetingTexts es = new MeetingTexts("Lo que llevo anotado", "Todavía no escuché nada importante. Apenas lo haya, aparece aquí.", "Sigo escuchando. Toca el cuaderno para cerrar o abrir este cuadro.", "Cerrar", "Estoy escribiendo el resumen final…", "Ver lo anotado", "puntos importantes", "tramos escuchados", "Anoté: {text}", "Sigo escuchando…", "Nota de reunión", "Terminar", "Tomando nota", "Grabando", "Apuntes en vivo");
    private static final MeetingTexts en = new MeetingTexts("What I've noted so far", "Nothing important yet. As soon as there is, it shows up here.", "Still listening. Tap the notebook to close or open this box.", "Close", "Writing the final summary…", "See notes", "key points", "segments heard", "Noted: {text}", "Still listening…", "Meeting notes", "Finish", "Taking notes", "Recording", "Live notes");
    private static final MeetingTexts hi = new MeetingTexts("अब तक क्या नोट किया", "अभी तक कुछ ज़रूरी नहीं सुना। जैसे ही होगा, यहाँ दिखेगा।", "मैं सुन रहा हूँ। यह बॉक्स बंद या खोलने के लिए नोटबुक पर टैप करें।", "बंद करें", "अंतिम सारांश लिख रहा हूँ…", "नोट्स देखें", "ज़रूरी बिंदु", "हिस्से सुने", "नोट किया: {text}", "मैं सुन रहा हूँ…", "मीटिंग नोट्स", "खत्म करें", "नोट्स ले रहा हूँ", "रिकॉर्ड हो रहा है", "लाइव नोट्स");

    public MeetingTexts(String panelTitle, String panelEmpty, String panelHint, String panelClose, String panelSumming, String openPanel, String statPoints, String statHeard, String noted, String listening, String channel, String stop, String compact, String recording, String liveNotes) {
        Intrinsics.checkNotNullParameter(panelTitle, "panelTitle");
        Intrinsics.checkNotNullParameter(panelEmpty, "panelEmpty");
        Intrinsics.checkNotNullParameter(panelHint, "panelHint");
        Intrinsics.checkNotNullParameter(panelClose, "panelClose");
        Intrinsics.checkNotNullParameter(panelSumming, "panelSumming");
        Intrinsics.checkNotNullParameter(openPanel, "openPanel");
        Intrinsics.checkNotNullParameter(statPoints, "statPoints");
        Intrinsics.checkNotNullParameter(statHeard, "statHeard");
        Intrinsics.checkNotNullParameter(noted, "noted");
        Intrinsics.checkNotNullParameter(listening, "listening");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(stop, "stop");
        Intrinsics.checkNotNullParameter(compact, "compact");
        Intrinsics.checkNotNullParameter(recording, "recording");
        Intrinsics.checkNotNullParameter(liveNotes, "liveNotes");
        this.panelTitle = panelTitle;
        this.panelEmpty = panelEmpty;
        this.panelHint = panelHint;
        this.panelClose = panelClose;
        this.panelSumming = panelSumming;
        this.openPanel = openPanel;
        this.statPoints = statPoints;
        this.statHeard = statHeard;
        this.noted = noted;
        this.listening = listening;
        this.channel = channel;
        this.stop = stop;
        this.compact = compact;
        this.recording = recording;
        this.liveNotes = liveNotes;
    }

    public final String getPanelTitle() {
        return this.panelTitle;
    }

    public final String getPanelEmpty() {
        return this.panelEmpty;
    }

    public final String getPanelHint() {
        return this.panelHint;
    }

    public final String getPanelClose() {
        return this.panelClose;
    }

    public final String getPanelSumming() {
        return this.panelSumming;
    }

    public final String getOpenPanel() {
        return this.openPanel;
    }

    public final String getStatPoints() {
        return this.statPoints;
    }

    public final String getStatHeard() {
        return this.statHeard;
    }

    public final String getNoted() {
        return this.noted;
    }

    public final String getListening() {
        return this.listening;
    }

    public final String getChannel() {
        return this.channel;
    }

    public final String getStop() {
        return this.stop;
    }

    public final String getCompact() {
        return this.compact;
    }

    public final String getRecording() {
        return this.recording;
    }

    public final String getLiveNotes() {
        return this.liveNotes;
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

    /* JADX INFO: compiled from: MeetingTexts.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/dino/prueba/MeetingTexts$Companion;", "", "()V", "en", "Lcom/dino/prueba/MeetingTexts;", "es", "hi", "of", "lang", "", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final MeetingTexts of(String lang) {
            Intrinsics.checkNotNullParameter(lang, "lang");
            if (Intrinsics.areEqual(lang, "en")) {
                return MeetingTexts.en;
            }
            return Intrinsics.areEqual(lang, "hi") ? MeetingTexts.hi : MeetingTexts.es;
        }
    }
}
