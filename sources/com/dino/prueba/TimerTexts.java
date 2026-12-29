package com.dino.prueba;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TimerTexts.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b>\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 E2\u00020\u0001:\u0001EBí\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0003\u0012\u0006\u0010\u0017\u001a\u00020\u0003\u0012\u0006\u0010\u0018\u001a\u00020\u0003\u0012\u0006\u0010\u0019\u001a\u00020\u0003\u0012\u0006\u0010\u001a\u001a\u00020\u0003\u0012\u0006\u0010\u001b\u001a\u00020\u0003\u0012\u0006\u0010\u001c\u001a\u00020\u0003\u0012\u0006\u0010\u001d\u001a\u00020\u0003\u0012\u0006\u0010\u001e\u001a\u00020\u0003\u0012\u0006\u0010\u001f\u001a\u00020\u0003¢\u0006\u0002\u0010 J?\u0010?\u001a\u00020\u00032\u0006\u0010@\u001a\u00020\u00032*\u0010A\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030C0B\"\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030C¢\u0006\u0002\u0010DR\u0011\u0010\u001f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u001e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\"R\u0011\u0010\u001a\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\"R\u0011\u0010\u0019\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\"R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\"R\u0011\u0010\u0018\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\"R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\"R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\"R\u0011\u0010\u001c\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\"R\u0011\u0010\u001b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\"R\u0011\u0010\u001d\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\"R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\"R\u0011\u0010\u0017\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\"R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\"R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\"R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\"R\u0011\u0010\u0016\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\"R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\"R\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\"R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\"R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\"R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u0010\"R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u0010\"R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u0010\"R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u0010\"R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b<\u0010\"R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b=\u0010\"R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b>\u0010\"¨\u0006F"}, d2 = {"Lcom/dino/prueba/TimerTexts;", "", "title", "", "sub", "note", "countdown", "stopwatch", "hours", "minutes", "seconds", "titleLabel", "titlePh", "noteLabel", "notePh", "start", "pause", "resume", "stop", "left", "elapsed", "paused", "onlyOne", "needTime", "fail", "doneTitle", "doneBody", "liveLeft", "liveElapsed", "livePaused", "channelLive", "channelDone", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getChannelDone", "()Ljava/lang/String;", "getChannelLive", "getCountdown", "getDoneBody", "getDoneTitle", "getElapsed", "getFail", "getHours", "getLeft", "getLiveElapsed", "getLiveLeft", "getLivePaused", "getMinutes", "getNeedTime", "getNote", "getNoteLabel", "getNotePh", "getOnlyOne", "getPause", "getPaused", "getResume", "getSeconds", "getStart", "getStop", "getStopwatch", "getSub", "getTitle", "getTitleLabel", "getTitlePh", "fill", "template", "pairs", "", "Lkotlin/Pair;", "(Ljava/lang/String;[Lkotlin/Pair;)Ljava/lang/String;", "Companion", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class TimerTexts {
    public static final int $stable = 0;
    private final String channelDone;
    private final String channelLive;
    private final String countdown;
    private final String doneBody;
    private final String doneTitle;
    private final String elapsed;
    private final String fail;
    private final String hours;
    private final String left;
    private final String liveElapsed;
    private final String liveLeft;
    private final String livePaused;
    private final String minutes;
    private final String needTime;
    private final String note;
    private final String noteLabel;
    private final String notePh;
    private final String onlyOne;
    private final String pause;
    private final String paused;
    private final String resume;
    private final String seconds;
    private final String start;
    private final String stop;
    private final String stopwatch;
    private final String sub;
    private final String title;
    private final String titleLabel;
    private final String titlePh;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final TimerTexts es = new TimerTexts("Temporizador", "Cuenta regresiva o cronómetro", "Una cuenta regresiva con título y nota, o un cronómetro. Solo puede haber uno activo a la vez. Mientras corre, la barra de notificaciones muestra cuánto falta o cuánto lleva. Al terminar sale un aviso arriba, sin llamada. También puedes pedírselo al asistente.", "Temporizador", "Cronómetro", "Horas", "Minutos", "Segundos", "Título", "Ej: Sacar el pan del horno", "Nota", "Lo que quieres ver al terminar", "Iniciar", "Pausar", "Reanudar", "Detener", "Faltan", "Lleva", "En pausa", "Ya hay uno activo. Detenlo para crear otro.", "Pon cuánto tiempo quieres.", "No pude hacerlo.", "Temporizador", "Terminó el temporizador{title}.{note}", "Faltan {time}", "Lleva {time}", "En pausa · {time}", "Temporizador en curso", "Aviso del temporizador");
    private static final TimerTexts en = new TimerTexts("Timer", "Countdown or stopwatch", "A countdown with a title and note, or a stopwatch. Only one can run at a time. While it runs, the notification bar shows how much is left or how long it has been going. When it ends, a notice appears at the top, without a call. You can also ask the assistant.", "Timer", "Stopwatch", "Hours", "Minutes", "Seconds", "Title", "E.g. Take the bread out", "Note", "What you want to see when it ends", "Start", "Pause", "Resume", "Stop", "Left", "Elapsed", "Paused", "One is already running. Stop it to start another.", "Set how long you want.", "I could not do that.", "Timer", "The timer{title} is done.{note}", "{time} left", "{time} elapsed", "Paused · {time}", "Timer running", "Timer alert");
    private static final TimerTexts hi = new TimerTexts("टाइमर", "उलटी गिनती या स्टॉपवॉच", "शीर्षक और नोट के साथ उलटी गिनती, या स्टॉपवॉच। एक समय में केवल एक चल सकता है। चलते समय सूचना पट्टी दिखाती है कि कितना बाकी है या कितना बीता। खत्म होने पर ऊपर सूचना आती है, कॉल नहीं। आप सहायक से भी कह सकते हैं।", "टाइमर", "स्टॉपवॉच", "घंटे", "मिनट", "सेकंड", "शीर्षक", "जैसे: ओवन से ब्रेड निकालें", "नोट", "खत्म होने पर क्या दिखाना है", "शुरू करें", "रोकें", "फिर से चलाएँ", "बंद करें", "बाकी", "बीता", "रुका हुआ", "पहले से एक चल रहा है। दूसरा शुरू करने से पहले उसे बंद करें।", "कितना समय चाहिए, वह लिखें।", "यह नहीं हो सका।", "टाइमर", "टाइमर{title} पूरा हुआ।{note}", "{time} बाकी", "{time} बीता", "रुका हुआ · {time}", "चल रहा टाइमर", "टाइमर की सूचना");

    public TimerTexts(String title, String sub, String note, String countdown, String stopwatch, String hours, String minutes, String seconds, String titleLabel, String titlePh, String noteLabel, String notePh, String start, String pause, String resume, String stop, String left, String elapsed, String paused, String onlyOne, String needTime, String fail, String doneTitle, String doneBody, String liveLeft, String liveElapsed, String livePaused, String channelLive, String channelDone) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(sub, "sub");
        Intrinsics.checkNotNullParameter(note, "note");
        Intrinsics.checkNotNullParameter(countdown, "countdown");
        Intrinsics.checkNotNullParameter(stopwatch, "stopwatch");
        Intrinsics.checkNotNullParameter(hours, "hours");
        Intrinsics.checkNotNullParameter(minutes, "minutes");
        Intrinsics.checkNotNullParameter(seconds, "seconds");
        Intrinsics.checkNotNullParameter(titleLabel, "titleLabel");
        Intrinsics.checkNotNullParameter(titlePh, "titlePh");
        Intrinsics.checkNotNullParameter(noteLabel, "noteLabel");
        Intrinsics.checkNotNullParameter(notePh, "notePh");
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(pause, "pause");
        Intrinsics.checkNotNullParameter(resume, "resume");
        Intrinsics.checkNotNullParameter(stop, "stop");
        Intrinsics.checkNotNullParameter(left, "left");
        Intrinsics.checkNotNullParameter(elapsed, "elapsed");
        Intrinsics.checkNotNullParameter(paused, "paused");
        Intrinsics.checkNotNullParameter(onlyOne, "onlyOne");
        Intrinsics.checkNotNullParameter(needTime, "needTime");
        Intrinsics.checkNotNullParameter(fail, "fail");
        Intrinsics.checkNotNullParameter(doneTitle, "doneTitle");
        Intrinsics.checkNotNullParameter(doneBody, "doneBody");
        Intrinsics.checkNotNullParameter(liveLeft, "liveLeft");
        Intrinsics.checkNotNullParameter(liveElapsed, "liveElapsed");
        Intrinsics.checkNotNullParameter(livePaused, "livePaused");
        Intrinsics.checkNotNullParameter(channelLive, "channelLive");
        Intrinsics.checkNotNullParameter(channelDone, "channelDone");
        this.title = title;
        this.sub = sub;
        this.note = note;
        this.countdown = countdown;
        this.stopwatch = stopwatch;
        this.hours = hours;
        this.minutes = minutes;
        this.seconds = seconds;
        this.titleLabel = titleLabel;
        this.titlePh = titlePh;
        this.noteLabel = noteLabel;
        this.notePh = notePh;
        this.start = start;
        this.pause = pause;
        this.resume = resume;
        this.stop = stop;
        this.left = left;
        this.elapsed = elapsed;
        this.paused = paused;
        this.onlyOne = onlyOne;
        this.needTime = needTime;
        this.fail = fail;
        this.doneTitle = doneTitle;
        this.doneBody = doneBody;
        this.liveLeft = liveLeft;
        this.liveElapsed = liveElapsed;
        this.livePaused = livePaused;
        this.channelLive = channelLive;
        this.channelDone = channelDone;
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

    public final String getCountdown() {
        return this.countdown;
    }

    public final String getStopwatch() {
        return this.stopwatch;
    }

    public final String getHours() {
        return this.hours;
    }

    public final String getMinutes() {
        return this.minutes;
    }

    public final String getSeconds() {
        return this.seconds;
    }

    public final String getTitleLabel() {
        return this.titleLabel;
    }

    public final String getTitlePh() {
        return this.titlePh;
    }

    public final String getNoteLabel() {
        return this.noteLabel;
    }

    public final String getNotePh() {
        return this.notePh;
    }

    public final String getStart() {
        return this.start;
    }

    public final String getPause() {
        return this.pause;
    }

    public final String getResume() {
        return this.resume;
    }

    public final String getStop() {
        return this.stop;
    }

    public final String getLeft() {
        return this.left;
    }

    public final String getElapsed() {
        return this.elapsed;
    }

    public final String getPaused() {
        return this.paused;
    }

    public final String getOnlyOne() {
        return this.onlyOne;
    }

    public final String getNeedTime() {
        return this.needTime;
    }

    public final String getFail() {
        return this.fail;
    }

    public final String getDoneTitle() {
        return this.doneTitle;
    }

    public final String getDoneBody() {
        return this.doneBody;
    }

    public final String getLiveLeft() {
        return this.liveLeft;
    }

    public final String getLiveElapsed() {
        return this.liveElapsed;
    }

    public final String getLivePaused() {
        return this.livePaused;
    }

    public final String getChannelLive() {
        return this.channelLive;
    }

    public final String getChannelDone() {
        return this.channelDone;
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

    /* JADX INFO: compiled from: TimerTexts.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/dino/prueba/TimerTexts$Companion;", "", "()V", "en", "Lcom/dino/prueba/TimerTexts;", "es", "hi", "of", "lang", "", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final TimerTexts of(String lang) {
            Intrinsics.checkNotNullParameter(lang, "lang");
            String strAsLang = Texts.INSTANCE.asLang(lang);
            if (Intrinsics.areEqual(strAsLang, "en")) {
                return TimerTexts.en;
            }
            return Intrinsics.areEqual(strAsLang, "hi") ? TimerTexts.hi : TimerTexts.es;
        }
    }
}
