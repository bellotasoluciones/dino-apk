package com.dino.prueba;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotifTexts.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b$\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u0007\u0018\u0000 .2\u00020\u0001:\u0001.B\u0085\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003¢\u0006\u0002\u0010\u0013J?\u0010%\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u00032*\u0010'\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030)0(\"\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030)¢\u0006\u0002\u0010*J\u000e\u0010+\u001a\u00020\u00032\u0006\u0010,\u001a\u00020-R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0015R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0015¨\u0006/"}, d2 = {"Lcom/dino/prueba/NotifTexts;", "", "title", "", "sub", "note", "netSection", "netNote", "tasksSection", "tasksNote", "netStatus", "netPhraseMb", "netPhraseKb", "reminder", "reminderLine", "reminderNote", "opening", "working", "lateSkip", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLateSkip", "()Ljava/lang/String;", "getNetNote", "getNetPhraseKb", "getNetPhraseMb", "getNetSection", "getNetStatus", "getNote", "getOpening", "getReminder", "getReminderLine", "getReminderNote", "getSub", "getTasksNote", "getTasksSection", "getTitle", "getWorking", "fill", "template", "pairs", "", "Lkotlin/Pair;", "(Ljava/lang/String;[Lkotlin/Pair;)Ljava/lang/String;", "netPhrase", "kbps", "", "Companion", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class NotifTexts {
    public static final int $stable = 0;
    private final String lateSkip;
    private final String netNote;
    private final String netPhraseKb;
    private final String netPhraseMb;
    private final String netSection;
    private final String netStatus;
    private final String note;
    private final String opening;
    private final String reminder;
    private final String reminderLine;
    private final String reminderNote;
    private final String sub;
    private final String tasksNote;
    private final String tasksSection;
    private final String title;
    private final String working;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final NotifTexts es = new NotifTexts("Notificaciones", "Salida de datos y avisos de tareas", "Aquí decides qué avisos puede darte Dino: la salida de datos de este teléfono y las alertas de tareas y recordatorios.", "Aviso de salida de datos", "Vigila solo lo que sale de este teléfono. Si no estás en el chat ni en una llamada, suena un pitido, llega la notificación y Dino te dice en voz alta que revises si fuiste tú, igual que en Windows. Habla porque así te enteras aunque no estés mirando la pantalla. Si estás hablando o escribiendo, no interrumpe. Si apagas este ajuste, deja de mirar la red por completo.", "Alertas de tareas y recordatorios", "Cuando llega un recordatorio, se abre la pantalla como una llamada: suena el tono del teléfono, vibra y, si contestas, Dino te lo dice. Las tareas salen como notificación normal, con un pitido, y al terminar avisan el resultado. Dino no las lee en voz alta. Las acciones se ejecutan igual aunque apagues esto.", "Envío de datos", "Se ha detectado un envío de datos desde tu teléfono, a {amount} MB por segundo. Revisa si eres tú. Si no eres tú, toma acciones.", "Se ha detectado un envío de datos desde tu teléfono, a {amount} KB por segundo. Revisa si eres tú. Si no eres tú, toma acciones.", "Recordatorio", "Te recuerdo: {title}.", "Te recuerdo: {title}. {note}", "Te recuerdo: {title}. Ya lo estoy abriendo.", "Es hora de {title}. Ya me pongo con ello y te aviso cuando termine.", "");
    private static final NotifTexts en = new NotifTexts("Notifications", "Outbound data and task alerts", "Choose which alerts Dino can give you: data leaving this phone, and task and reminder alerts.", "Outbound data alert", "It watches only what leaves this phone. While you are not in the chat or on a call, a short chime plays, the notification arrives, and Dino says out loud that you should check if it was you, the same as on Windows. It speaks so you notice even if you are not looking at the screen. It stays quiet while you are talking or typing. Turning this off stops watching the network completely.", "Task and reminder alerts", "When a reminder arrives, the screen opens like a call: the phone ringtone plays, it vibrates, and if you answer Dino tells you. Tasks show as a normal notification with a short chime and, when finished, they report the result. Dino does not read them out loud. Actions still run if you turn this off.", "Data leaving", "A data upload was detected from your phone, at {amount} megabytes per second. Check if it is you. If it is not you, take action.", "A data upload was detected from your phone, at {amount} kilobytes per second. Check if it is you. If it is not you, take action.", "Reminder", "Reminder: {title}.", "Reminder: {title}. {note}", "Reminder: {title}. Opening it now.", "It's time for {title}. I'm on it, I'll tell you when it's done.", "");
    private static final NotifTexts hi = new NotifTexts("सूचनाएँ", "डेटा निकलना और कार्यों की चेतावनी", "यहाँ चुनें कि Dino कौन से अलर्ट दे: इस फ़ोन से निकलता डेटा, और कार्य व रिमाइंडर की चेतावनियाँ।", "डेटा निकलने की चेतावनी", "यह सिर्फ़ इस फ़ोन से बाहर जाने वाला डेटा देखता है। जब आप चैट या कॉल में नहीं होते, एक छोटी घंटी बजती है, सूचना आती है और Dino Windows की तरह ज़ोर से कहता है कि जाँचें कि यह आप थे। वह इसलिए बोलता है ताकि स्क्रीन न देख रहे हों तब भी पता चल जाए। बात या लिखते समय बीच में नहीं आता। यह सेटिंग बंद करने पर नेटवर्क देखना पूरी तरह रुक जाता है।", "कार्य और रिमाइंडर चेतावनियाँ", "रिमाइंडर आने पर स्क्रीन कॉल की तरह खुलती है: फ़ोन का टोन बजता है, कंपन होता है और अगर आप उठाएँ तो Dino बताता है। कार्य सामान्य सूचना की तरह आते हैं, एक छोटी घंटी के साथ, और खत्म होने पर नतीजा बताते हैं। Dino उन्हें ज़ोर से नहीं पढ़ता। इसे बंद करने पर भी कार्रवाइयाँ चलती रहती हैं।", "डेटा भेजा जा रहा है", "आपके फ़ोन से डेटा भेजा जा रहा है, {amount} MB प्रति सेकंड। जाँचें कि यह आप थे। अगर आप नहीं थे, तो कार्रवाई करें।", "आपके फ़ोन से डेटा भेजा जा रहा है, {amount} KB प्रति सेकंड। जाँचें कि यह आप थे। अगर आप नहीं थे, तो कार्रवाई करें।", "रिमाइंडर", "याद दिलाता हूँ: {title}।", "याद दिलाता हूँ: {title}। {note}", "याद दिलाता हूँ: {title}। अभी खोल रहा हूँ।", "{title} का समय हो गया। मैं यह कर रहा हूँ और खत्म होने पर बताऊँगा।", "");

    public NotifTexts(String title, String sub, String note, String netSection, String netNote, String tasksSection, String tasksNote, String netStatus, String netPhraseMb, String netPhraseKb, String reminder, String reminderLine, String reminderNote, String opening, String working, String lateSkip) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(sub, "sub");
        Intrinsics.checkNotNullParameter(note, "note");
        Intrinsics.checkNotNullParameter(netSection, "netSection");
        Intrinsics.checkNotNullParameter(netNote, "netNote");
        Intrinsics.checkNotNullParameter(tasksSection, "tasksSection");
        Intrinsics.checkNotNullParameter(tasksNote, "tasksNote");
        Intrinsics.checkNotNullParameter(netStatus, "netStatus");
        Intrinsics.checkNotNullParameter(netPhraseMb, "netPhraseMb");
        Intrinsics.checkNotNullParameter(netPhraseKb, "netPhraseKb");
        Intrinsics.checkNotNullParameter(reminder, "reminder");
        Intrinsics.checkNotNullParameter(reminderLine, "reminderLine");
        Intrinsics.checkNotNullParameter(reminderNote, "reminderNote");
        Intrinsics.checkNotNullParameter(opening, "opening");
        Intrinsics.checkNotNullParameter(working, "working");
        Intrinsics.checkNotNullParameter(lateSkip, "lateSkip");
        this.title = title;
        this.sub = sub;
        this.note = note;
        this.netSection = netSection;
        this.netNote = netNote;
        this.tasksSection = tasksSection;
        this.tasksNote = tasksNote;
        this.netStatus = netStatus;
        this.netPhraseMb = netPhraseMb;
        this.netPhraseKb = netPhraseKb;
        this.reminder = reminder;
        this.reminderLine = reminderLine;
        this.reminderNote = reminderNote;
        this.opening = opening;
        this.working = working;
        this.lateSkip = lateSkip;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getSub() {
        return this.sub;
    }

    public final String getNote() {
        return this.note;
    }

    public final String getNetSection() {
        return this.netSection;
    }

    public final String getNetNote() {
        return this.netNote;
    }

    public final String getTasksSection() {
        return this.tasksSection;
    }

    public final String getTasksNote() {
        return this.tasksNote;
    }

    public final String getNetStatus() {
        return this.netStatus;
    }

    public final String getNetPhraseMb() {
        return this.netPhraseMb;
    }

    public final String getNetPhraseKb() {
        return this.netPhraseKb;
    }

    public final String getReminder() {
        return this.reminder;
    }

    public final String getReminderLine() {
        return this.reminderLine;
    }

    public final String getReminderNote() {
        return this.reminderNote;
    }

    public final String getOpening() {
        return this.opening;
    }

    public final String getWorking() {
        return this.working;
    }

    public final String getLateSkip() {
        return this.lateSkip;
    }

    public final String netPhrase(double kbps) {
        if (kbps >= 1024.0d) {
            String str = this.netPhraseMb;
            String str2 = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(kbps / 1024.0d)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            String rate = fill(str, TuplesKt.to("amount", str2));
            return rate;
        }
        String str3 = this.netPhraseKb;
        String str4 = String.format("%.0f", Arrays.copyOf(new Object[]{Double.valueOf(kbps)}, 1));
        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
        String rate2 = fill(str3, TuplesKt.to("amount", str4));
        return rate2;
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

    /* JADX INFO: compiled from: NotifTexts.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/dino/prueba/NotifTexts$Companion;", "", "()V", "en", "Lcom/dino/prueba/NotifTexts;", "es", "hi", "of", "lang", "", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final NotifTexts of(String lang) {
            Intrinsics.checkNotNullParameter(lang, "lang");
            if (Intrinsics.areEqual(lang, "en")) {
                return NotifTexts.en;
            }
            return Intrinsics.areEqual(lang, "hi") ? NotifTexts.hi : NotifTexts.es;
        }
    }
}
