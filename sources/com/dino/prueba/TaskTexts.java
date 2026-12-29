package com.dino.prueba;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TaskTexts.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\u001f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0003\b\u008e\u0001\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u0095\u00012\u00020\u0001:\u0002\u0095\u0001B\u00ad\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0003\u0012\u0006\u0010\u0017\u001a\u00020\u0003\u0012\u0006\u0010\u0018\u001a\u00020\u0003\u0012\u0006\u0010\u0019\u001a\u00020\u0003\u0012\u0006\u0010\u001a\u001a\u00020\u0003\u0012\u0006\u0010\u001b\u001a\u00020\u0003\u0012\u0006\u0010\u001c\u001a\u00020\u0003\u0012\u0006\u0010\u001d\u001a\u00020\u0003\u0012\u0006\u0010\u001e\u001a\u00020\u0003\u0012\u0006\u0010\u001f\u001a\u00020\u0003\u0012\u0006\u0010 \u001a\u00020\u0003\u0012\u0006\u0010!\u001a\u00020\u0003\u0012\u0006\u0010\"\u001a\u00020\u0003\u0012\u0006\u0010#\u001a\u00020\u0003\u0012\u0006\u0010$\u001a\u00020\u0003\u0012\u0006\u0010%\u001a\u00020\u0003\u0012\u0006\u0010&\u001a\u00020\u0003\u0012\u0006\u0010'\u001a\u00020\u0003\u0012\u0006\u0010(\u001a\u00020\u0003\u0012\u0006\u0010)\u001a\u00020\u0003\u0012\u0006\u0010*\u001a\u00020\u0003\u0012\u0006\u0010+\u001a\u00020\u0003\u0012\u0006\u0010,\u001a\u00020\u0003\u0012\u0006\u0010-\u001a\u00020\u0003\u0012\u0006\u0010.\u001a\u00020\u0003\u0012\u0006\u0010/\u001a\u00020\u0003\u0012\u0006\u00100\u001a\u00020\u0003\u0012\u0006\u00101\u001a\u00020\u0003\u0012\u0006\u00102\u001a\u00020\u0003\u0012\u0006\u00103\u001a\u00020\u0003\u0012\u0006\u00104\u001a\u00020\u0003\u0012\u0006\u00105\u001a\u00020\u0003\u0012\u0006\u00106\u001a\u00020\u0003\u0012\u0006\u00107\u001a\u00020\u0003\u0012\u0006\u00108\u001a\u00020\u0003\u0012\u0006\u00109\u001a\u00020\u0003\u0012\u0006\u0010:\u001a\u00020\u0003\u0012\u0006\u0010;\u001a\u00020\u0003\u0012\u0006\u0010<\u001a\u00020\u0003\u0012\u0006\u0010=\u001a\u00020\u0003\u0012\u0006\u0010>\u001a\u00020\u0003\u0012\u0006\u0010?\u001a\u00020\u0003\u0012\u0006\u0010@\u001a\u00020\u0003\u0012\u0006\u0010A\u001a\u00020\u0003\u0012\u0006\u0010B\u001a\u00020\u0003\u0012\u0006\u0010C\u001a\u00020\u0003\u0012\u0006\u0010D\u001a\u00020\u0003\u0012\u0006\u0010E\u001a\u00020\u0003\u0012\u0006\u0010F\u001a\u00020\u0003\u0012\u0006\u0010G\u001a\u00020\u0003¢\u0006\u0002\u0010HJF\u0010\u008f\u0001\u001a\u00020\u00032\u0007\u0010\u0090\u0001\u001a\u00020\u00032.\u0010\u0091\u0001\u001a\u0018\u0012\u0013\b\u0001\u0012\u000f\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0093\u00010\u0092\u0001\"\u000f\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0093\u0001¢\u0006\u0003\u0010\u0094\u0001R\u0011\u0010$\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bI\u0010JR\u0011\u0010#\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bK\u0010JR\u0011\u0010!\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bL\u0010JR\u0011\u0010\"\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bM\u0010JR\u0011\u0010 \u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bN\u0010JR\u0011\u0010+\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bO\u0010JR\u0011\u0010,\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bP\u0010JR\u0011\u0010&\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010JR\u0011\u0010%\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bR\u0010JR\u0011\u0010'\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bS\u0010JR\u0011\u00100\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bT\u0010JR\u0011\u0010*\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bU\u0010JR\u0011\u0010)\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bV\u0010JR\u0011\u0010\u0017\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bW\u0010JR\u0011\u0010\u001c\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bX\u0010JR\u0011\u0010\u001d\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bY\u0010JR\u0011\u0010\u001b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010JR\u0011\u0010\u001f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b[\u0010JR\u0011\u0010\u001e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\\\u0010JR\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b]\u0010JR\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b^\u0010JR\u0011\u00101\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b_\u0010JR\u0011\u00102\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b`\u0010JR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\ba\u0010JR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bb\u0010JR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bc\u0010JR\u0011\u0010G\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bd\u0010JR\u0011\u0010F\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\be\u0010JR\u0011\u00106\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bf\u0010JR\u0011\u0010D\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bg\u0010JR\u0011\u0010E\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bh\u0010JR\u0011\u0010:\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bi\u0010JR\u0011\u0010B\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bj\u0010JR\u0011\u0010C\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bk\u0010JR\u0011\u0010\u0016\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bl\u0010JR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bm\u0010JR\u0011\u00107\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bn\u0010JR\u0011\u00108\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bo\u0010JR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bp\u0010JR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bq\u0010JR\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\br\u0010JR\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bs\u0010JR\u0011\u00109\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bt\u0010JR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bu\u0010JR\u0011\u0010\u001a\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bv\u0010JR\u0011\u0010(\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bw\u0010JR\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bx\u0010JR\u0011\u0010/\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\by\u0010JR\u0011\u00105\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bz\u0010JR\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b{\u0010JR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b|\u0010JR\u0011\u0010-\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b}\u0010JR\u0011\u0010.\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b~\u0010JR\u0011\u00103\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u007f\u0010JR\u0012\u00104\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0080\u0001\u0010JR\u0012\u0010\u0011\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0081\u0001\u0010JR\u0012\u0010\u0002\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0082\u0001\u0010JR\u0012\u0010\u000b\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0083\u0001\u0010JR\u0012\u0010\f\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0084\u0001\u0010JR\u0012\u0010;\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0085\u0001\u0010JR\u0012\u0010<\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0086\u0001\u0010JR\u0012\u0010\u0015\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0087\u0001\u0010JR\u0012\u0010\u0019\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0088\u0001\u0010JR\u0012\u0010\u0018\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0089\u0001\u0010JR\u0012\u0010A\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u008a\u0001\u0010JR\u0012\u0010>\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u008b\u0001\u0010JR\u0012\u0010@\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u008c\u0001\u0010JR\u0012\u0010=\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u008d\u0001\u0010JR\u0012\u0010?\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u008e\u0001\u0010J¨\u0006\u0096\u0001"}, d2 = {"Lcom/dino/prueba/TaskTexts;", "", "title", "", "sub", "note", "newItem", "editTitle", "pending", "done", "empty", "titleLabel", "titlePh", "noteLabel", "notePh", "date", "start", "time", "repeat", "once", "daily", "week", "month", "cron", "weekShort", "weekNames", "pickDays", "cronLabel", "cronHelp", "cronHourly", "cronWeekdays", "cronMonthly", "action", "actNone", "actProgram", "actCmd", "actAi", "aiPh", "aiNote", "aiRunning", "programPh", "cmdPh", "cmdNote", "active", "activeNote", "telegram", "telegramNote", "save", "cancel", "delete", "deleteSure", "test", "tested", "saved", "fail", "next", "noNext", "paused", "last", "today", "tomorrow", "whenOnce", "whenDaily", "whenWeek", "whenMonth", "whenCron", "markDone", "markUndo", "kindReminder", "kindTask", "exactNeed", "exactAsk", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getActAi", "()Ljava/lang/String;", "getActCmd", "getActNone", "getActProgram", "getAction", "getActive", "getActiveNote", "getAiNote", "getAiPh", "getAiRunning", "getCancel", "getCmdNote", "getCmdPh", "getCron", "getCronHelp", "getCronHourly", "getCronLabel", "getCronMonthly", "getCronWeekdays", "getDaily", "getDate", "getDelete", "getDeleteSure", "getDone", "getEditTitle", "getEmpty", "getExactAsk", "getExactNeed", "getFail", "getKindReminder", "getKindTask", "getLast", "getMarkDone", "getMarkUndo", "getMonth", "getNewItem", "getNext", "getNoNext", "getNote", "getNoteLabel", "getNotePh", "getOnce", "getPaused", "getPending", "getPickDays", "getProgramPh", "getRepeat", "getSave", "getSaved", "getStart", "getSub", "getTelegram", "getTelegramNote", "getTest", "getTested", "getTime", "getTitle", "getTitleLabel", "getTitlePh", "getToday", "getTomorrow", "getWeek", "getWeekNames", "getWeekShort", "getWhenCron", "getWhenDaily", "getWhenMonth", "getWhenOnce", "getWhenWeek", "fill", "template", "pairs", "", "Lkotlin/Pair;", "(Ljava/lang/String;[Lkotlin/Pair;)Ljava/lang/String;", "Companion", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class TaskTexts {
    public static final int $stable = 0;
    private final String actAi;
    private final String actCmd;
    private final String actNone;
    private final String actProgram;
    private final String action;
    private final String active;
    private final String activeNote;
    private final String aiNote;
    private final String aiPh;
    private final String aiRunning;
    private final String cancel;
    private final String cmdNote;
    private final String cmdPh;
    private final String cron;
    private final String cronHelp;
    private final String cronHourly;
    private final String cronLabel;
    private final String cronMonthly;
    private final String cronWeekdays;
    private final String daily;
    private final String date;
    private final String delete;
    private final String deleteSure;
    private final String done;
    private final String editTitle;
    private final String empty;
    private final String exactAsk;
    private final String exactNeed;
    private final String fail;
    private final String kindReminder;
    private final String kindTask;
    private final String last;
    private final String markDone;
    private final String markUndo;
    private final String month;
    private final String newItem;
    private final String next;
    private final String noNext;
    private final String note;
    private final String noteLabel;
    private final String notePh;
    private final String once;
    private final String paused;
    private final String pending;
    private final String pickDays;
    private final String programPh;
    private final String repeat;
    private final String save;
    private final String saved;
    private final String start;
    private final String sub;
    private final String telegram;
    private final String telegramNote;
    private final String test;
    private final String tested;
    private final String time;
    private final String title;
    private final String titleLabel;
    private final String titlePh;
    private final String today;
    private final String tomorrow;
    private final String week;
    private final String weekNames;
    private final String weekShort;
    private final String whenCron;
    private final String whenDaily;
    private final String whenMonth;
    private final String whenOnce;
    private final String whenWeek;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final TaskTexts es = new TaskTexts("Tareas y recordatorios", "Avisos, repeticiones y acciones", "Un recordatorio solo te avisa a la fecha y hora que elijas. Si además le pones una acción (abrir una app, un comando o ejecutar con IA) pasa a ser una tarea. También puedes pedírselos al asistente hablando o en el chat. Todo se guarda en tu carpeta user.", "Nuevo", "Editar", "Pendientes", "Hechas", "No hay nada aquí todavía.", "Título", "Ej: Pagar el arriendo", "Nota", "Detalles que quieras ver en el aviso", "Fecha", "Desde", "Hora", "Repetir", "Una vez", "Diario", "Semana", "Mes", "Cron", "L,M,X,J,V,S,D", "lunes,martes,miércoles,jueves,viernes,sábado,domingo", "Elige los días", "Expresión cron", "Cinco campos: minuto, hora, día del mes, mes y día de la semana (0 o 7 es domingo). Ej: */15 9-17 * * 1-5 avisa cada 15 minutos de 9 a 17, de lunes a viernes.", "Cada hora", "Lun a vie 8:00", "Día 1, 9:00", "Acción al avisar", "Ninguna", "Abrir app", "Comando sh", "Ejecutar con IA", "Ej: abre la cámara y dime qué ves", "Al llegar la hora, la IA lee el título, la nota y este texto, y lo ejecuta. Si dejas esto vacío, usa el título y la nota.", "La IA lo está ejecutando…", "Nombre de la app, un archivo o una dirección web", "Ej: ls /sdcard/Download", "Corre en la terminal sh del teléfono, sin root. El resultado queda guardado en la tarea.", "Avisos activos", "Apágalo para pausar la tarea sin borrarla.", "Avisar por Telegram", "Cuando llegue la hora, el bot te escribe.", "Guardar tarea", "Cancelar", "Borrar", "Sí, borrar", "Probar acción ahora", "Acción ejecutada", "Guardado", "No pude guardar la tarea.", "Próximo aviso: {when}", "Sin próximo aviso", "En pausa", "Último resultado", "Hoy {time}", "Mañana {time}", "El {date} a las {time}", "Todos los días a las {time}", "Cada {days} a las {time}", "Los días {days} de cada mes a las {time}", "Cron {expr}", "Marcar como hecha", "Volver a pendiente", "Recordatorio", "Tarea", "Para que el aviso llegue a la hora exacta, Android pide permiso de alarmas.", "Permitir alarmas exactas");
    private static final TaskTexts en = new TaskTexts("Tasks & reminders", "Alerts, repeats and actions", "A reminder just alerts you at the date and time you choose. If you also give it an action (open an app, run a command, or run it with AI) it becomes a task. You can also ask the assistant by voice or in the chat. Everything is saved in your user folder.", "New", "Edit", "Pending", "Done", "Nothing here yet.", "Title", "E.g. Pay the rent", "Note", "Details you want to see in the reminder", "Date", "From", "Time", "Repeat", "Once", "Daily", "Week", "Month", "Cron", "M,T,W,T,F,S,S", "Monday,Tuesday,Wednesday,Thursday,Friday,Saturday,Sunday", "Pick the days", "Cron expression", "Five fields: minute, hour, day of month, month and day of week (0 or 7 is Sunday). E.g. */15 9-17 * * 1-5 reminds every 15 minutes from 9 to 17, Monday to Friday.", "Every hour", "Mon–Fri 8:00", "Day 1, 9:00", "Action when it reminds", "None", "Open app", "sh command", "Run with AI", "E.g. open the camera and tell me what you see", "When the time comes, the AI reads the title, the note and this text, and does it. If you leave this empty, it uses the title and the note.", "The AI is doing it…", "App name, a file or a web address", "E.g. ls /sdcard/Download", "Runs in the phone sh terminal, without root. The result is saved in the task.", "Reminders on", "Turn it off to pause the task without deleting it.", "Notify on Telegram", "When the time comes, the bot writes to you.", "Save task", "Cancel", "Delete", "Yes, delete", "Test action now", "Action ran", "Saved", "I couldn't save the task.", "Next reminder: {when}", "No upcoming reminder", "Paused", "Last result", "Today {time}", "Tomorrow {time}", "On {date} at {time}", "Every day at {time}", "Every {days} at {time}", "On days {days} of each month at {time}", "Cron {expr}", "Mark as done", "Mark as pending", "Reminder", "Task", "For the alert to arrive at the exact time, Android asks for alarm permission.", "Allow exact alarms");
    private static final TaskTexts hi = new TaskTexts("कार्य और रिमाइंडर", "चेतावनी, दोहराव और कार्रवाई", "रिमाइंडर आपके चुने हुए दिन और समय पर बस याद दिलाता है। अगर आप कोई कार्रवाई भी जोड़ें (ऐप खोलना, कमांड चलाना या AI से चलवाना) तो वह कार्य बन जाता है। आप सहायक से बोलकर या चैट में भी कह सकते हैं। सब कुछ आपके user फ़ोल्डर में सहेजा जाता है।", "नया", "बदलें", "बाकी", "पूरे", "यहाँ अभी कुछ नहीं है।", "शीर्षक", "जैसे: किराया भरना", "नोट", "रिमाइंडर में दिखने वाली जानकारी", "तारीख", "से", "समय", "दोहराएँ", "एक बार", "रोज़", "सप्ताह", "महीना", "Cron", "सो,मं,बु,गु,शु,श,र", "सोमवार,मंगलवार,बुधवार,गुरुवार,शुक्रवार,शनिवार,रविवार", "दिन चुनें", "Cron एक्सप्रेशन", "पाँच हिस्से: मिनट, घंटा, महीने का दिन, महीना और सप्ताह का दिन (0 या 7 रविवार है)। जैसे: */15 9-17 * * 1-5 सोमवार से शुक्रवार, 9 से 17 बजे तक हर 15 मिनट।", "हर घंटे", "सोम–शुक्र 8:00", "दिन 1, 9:00", "याद दिलाते समय कार्रवाई", "कोई नहीं", "ऐप खोलें", "sh कमांड", "AI से चलाएँ", "उदा: कैमरा खोलो और बताओ क्या दिख रहा है", "समय आने पर AI शीर्षक, नोट और यह पाठ पढ़कर उसे करता है। खाली छोड़ें तो शीर्षक और नोट का उपयोग करता है।", "AI इसे कर रहा है…", "ऐप का नाम, कोई फ़ाइल या वेब पता", "जैसे: ls /sdcard/Download", "फ़ोन के sh टर्मिनल में बिना root चलता है। नतीजा कार्य में सहेजा जाता है।", "रिमाइंडर चालू", "कार्य मिटाए बिना रोकने के लिए बंद करें।", "Telegram पर सूचित करें", "समय आने पर बॉट आपको लिखता है।", "कार्य सहेजें", "रद्द करें", "मिटाएँ", "हाँ, मिटाएँ", "कार्रवाई अभी आज़माएँ", "कार्रवाई चल गई", "सहेजा गया", "कार्य सहेजा नहीं जा सका।", "अगला रिमाइंडर: {when}", "कोई अगला रिमाइंडर नहीं", "रुका हुआ", "पिछला नतीजा", "आज {time}", "कल {time}", "{date} को {time} बजे", "रोज़ {time} बजे", "हर {days} {time} बजे", "हर महीने {days} तारीख को {time} बजे", "Cron {expr}", "पूरा करें", "फिर से बाकी", "रिमाइंडर", "कार्य", "ठीक समय पर सूचना के लिए Android अलार्म की अनुमति माँगता है।", "सटीक अलार्म दें");

    public TaskTexts(String title, String sub, String note, String newItem, String editTitle, String pending, String done, String empty, String titleLabel, String titlePh, String noteLabel, String notePh, String date, String start, String time, String repeat, String once, String daily, String week, String month, String cron, String weekShort, String weekNames, String pickDays, String cronLabel, String cronHelp, String cronHourly, String cronWeekdays, String cronMonthly, String action, String actNone, String actProgram, String actCmd, String actAi, String aiPh, String aiNote, String aiRunning, String programPh, String cmdPh, String cmdNote, String active, String activeNote, String telegram, String telegramNote, String save, String cancel, String delete, String deleteSure, String test, String tested, String saved, String fail, String next, String noNext, String paused, String last, String today, String tomorrow, String whenOnce, String whenDaily, String whenWeek, String whenMonth, String whenCron, String markDone, String markUndo, String kindReminder, String kindTask, String exactNeed, String exactAsk) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(sub, "sub");
        Intrinsics.checkNotNullParameter(note, "note");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        Intrinsics.checkNotNullParameter(editTitle, "editTitle");
        Intrinsics.checkNotNullParameter(pending, "pending");
        Intrinsics.checkNotNullParameter(done, "done");
        Intrinsics.checkNotNullParameter(empty, "empty");
        Intrinsics.checkNotNullParameter(titleLabel, "titleLabel");
        Intrinsics.checkNotNullParameter(titlePh, "titlePh");
        Intrinsics.checkNotNullParameter(noteLabel, "noteLabel");
        Intrinsics.checkNotNullParameter(notePh, "notePh");
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(repeat, "repeat");
        Intrinsics.checkNotNullParameter(once, "once");
        Intrinsics.checkNotNullParameter(daily, "daily");
        Intrinsics.checkNotNullParameter(week, "week");
        Intrinsics.checkNotNullParameter(month, "month");
        Intrinsics.checkNotNullParameter(cron, "cron");
        Intrinsics.checkNotNullParameter(weekShort, "weekShort");
        Intrinsics.checkNotNullParameter(weekNames, "weekNames");
        Intrinsics.checkNotNullParameter(pickDays, "pickDays");
        Intrinsics.checkNotNullParameter(cronLabel, "cronLabel");
        Intrinsics.checkNotNullParameter(cronHelp, "cronHelp");
        Intrinsics.checkNotNullParameter(cronHourly, "cronHourly");
        Intrinsics.checkNotNullParameter(cronWeekdays, "cronWeekdays");
        Intrinsics.checkNotNullParameter(cronMonthly, "cronMonthly");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(actNone, "actNone");
        Intrinsics.checkNotNullParameter(actProgram, "actProgram");
        Intrinsics.checkNotNullParameter(actCmd, "actCmd");
        Intrinsics.checkNotNullParameter(actAi, "actAi");
        Intrinsics.checkNotNullParameter(aiPh, "aiPh");
        Intrinsics.checkNotNullParameter(aiNote, "aiNote");
        Intrinsics.checkNotNullParameter(aiRunning, "aiRunning");
        Intrinsics.checkNotNullParameter(programPh, "programPh");
        Intrinsics.checkNotNullParameter(cmdPh, "cmdPh");
        Intrinsics.checkNotNullParameter(cmdNote, "cmdNote");
        Intrinsics.checkNotNullParameter(active, "active");
        Intrinsics.checkNotNullParameter(activeNote, "activeNote");
        Intrinsics.checkNotNullParameter(telegram, "telegram");
        Intrinsics.checkNotNullParameter(telegramNote, "telegramNote");
        Intrinsics.checkNotNullParameter(save, "save");
        Intrinsics.checkNotNullParameter(cancel, "cancel");
        Intrinsics.checkNotNullParameter(delete, "delete");
        Intrinsics.checkNotNullParameter(deleteSure, "deleteSure");
        Intrinsics.checkNotNullParameter(test, "test");
        Intrinsics.checkNotNullParameter(tested, "tested");
        Intrinsics.checkNotNullParameter(saved, "saved");
        Intrinsics.checkNotNullParameter(fail, "fail");
        Intrinsics.checkNotNullParameter(next, "next");
        Intrinsics.checkNotNullParameter(noNext, "noNext");
        Intrinsics.checkNotNullParameter(paused, "paused");
        Intrinsics.checkNotNullParameter(last, "last");
        Intrinsics.checkNotNullParameter(today, "today");
        Intrinsics.checkNotNullParameter(tomorrow, "tomorrow");
        Intrinsics.checkNotNullParameter(whenOnce, "whenOnce");
        Intrinsics.checkNotNullParameter(whenDaily, "whenDaily");
        Intrinsics.checkNotNullParameter(whenWeek, "whenWeek");
        Intrinsics.checkNotNullParameter(whenMonth, "whenMonth");
        Intrinsics.checkNotNullParameter(whenCron, "whenCron");
        Intrinsics.checkNotNullParameter(markDone, "markDone");
        Intrinsics.checkNotNullParameter(markUndo, "markUndo");
        Intrinsics.checkNotNullParameter(kindReminder, "kindReminder");
        Intrinsics.checkNotNullParameter(kindTask, "kindTask");
        Intrinsics.checkNotNullParameter(exactNeed, "exactNeed");
        Intrinsics.checkNotNullParameter(exactAsk, "exactAsk");
        this.title = title;
        this.sub = sub;
        this.note = note;
        this.newItem = newItem;
        this.editTitle = editTitle;
        this.pending = pending;
        this.done = done;
        this.empty = empty;
        this.titleLabel = titleLabel;
        this.titlePh = titlePh;
        this.noteLabel = noteLabel;
        this.notePh = notePh;
        this.date = date;
        this.start = start;
        this.time = time;
        this.repeat = repeat;
        this.once = once;
        this.daily = daily;
        this.week = week;
        this.month = month;
        this.cron = cron;
        this.weekShort = weekShort;
        this.weekNames = weekNames;
        this.pickDays = pickDays;
        this.cronLabel = cronLabel;
        this.cronHelp = cronHelp;
        this.cronHourly = cronHourly;
        this.cronWeekdays = cronWeekdays;
        this.cronMonthly = cronMonthly;
        this.action = action;
        this.actNone = actNone;
        this.actProgram = actProgram;
        this.actCmd = actCmd;
        this.actAi = actAi;
        this.aiPh = aiPh;
        this.aiNote = aiNote;
        this.aiRunning = aiRunning;
        this.programPh = programPh;
        this.cmdPh = cmdPh;
        this.cmdNote = cmdNote;
        this.active = active;
        this.activeNote = activeNote;
        this.telegram = telegram;
        this.telegramNote = telegramNote;
        this.save = save;
        this.cancel = cancel;
        this.delete = delete;
        this.deleteSure = deleteSure;
        this.test = test;
        this.tested = tested;
        this.saved = saved;
        this.fail = fail;
        this.next = next;
        this.noNext = noNext;
        this.paused = paused;
        this.last = last;
        this.today = today;
        this.tomorrow = tomorrow;
        this.whenOnce = whenOnce;
        this.whenDaily = whenDaily;
        this.whenWeek = whenWeek;
        this.whenMonth = whenMonth;
        this.whenCron = whenCron;
        this.markDone = markDone;
        this.markUndo = markUndo;
        this.kindReminder = kindReminder;
        this.kindTask = kindTask;
        this.exactNeed = exactNeed;
        this.exactAsk = exactAsk;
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

    public final String getNewItem() {
        return this.newItem;
    }

    public final String getEditTitle() {
        return this.editTitle;
    }

    public final String getPending() {
        return this.pending;
    }

    public final String getDone() {
        return this.done;
    }

    public final String getEmpty() {
        return this.empty;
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

    public final String getDate() {
        return this.date;
    }

    public final String getStart() {
        return this.start;
    }

    public final String getTime() {
        return this.time;
    }

    public final String getRepeat() {
        return this.repeat;
    }

    public final String getOnce() {
        return this.once;
    }

    public final String getDaily() {
        return this.daily;
    }

    public final String getWeek() {
        return this.week;
    }

    public final String getMonth() {
        return this.month;
    }

    public final String getCron() {
        return this.cron;
    }

    public final String getWeekShort() {
        return this.weekShort;
    }

    public final String getWeekNames() {
        return this.weekNames;
    }

    public final String getPickDays() {
        return this.pickDays;
    }

    public final String getCronLabel() {
        return this.cronLabel;
    }

    public final String getCronHelp() {
        return this.cronHelp;
    }

    public final String getCronHourly() {
        return this.cronHourly;
    }

    public final String getCronWeekdays() {
        return this.cronWeekdays;
    }

    public final String getCronMonthly() {
        return this.cronMonthly;
    }

    public final String getAction() {
        return this.action;
    }

    public final String getActNone() {
        return this.actNone;
    }

    public final String getActProgram() {
        return this.actProgram;
    }

    public final String getActCmd() {
        return this.actCmd;
    }

    public final String getActAi() {
        return this.actAi;
    }

    public final String getAiPh() {
        return this.aiPh;
    }

    public final String getAiNote() {
        return this.aiNote;
    }

    public final String getAiRunning() {
        return this.aiRunning;
    }

    public final String getProgramPh() {
        return this.programPh;
    }

    public final String getCmdPh() {
        return this.cmdPh;
    }

    public final String getCmdNote() {
        return this.cmdNote;
    }

    public final String getActive() {
        return this.active;
    }

    public final String getActiveNote() {
        return this.activeNote;
    }

    public final String getTelegram() {
        return this.telegram;
    }

    public final String getTelegramNote() {
        return this.telegramNote;
    }

    public final String getSave() {
        return this.save;
    }

    public final String getCancel() {
        return this.cancel;
    }

    public final String getDelete() {
        return this.delete;
    }

    public final String getDeleteSure() {
        return this.deleteSure;
    }

    public final String getTest() {
        return this.test;
    }

    public final String getTested() {
        return this.tested;
    }

    public final String getSaved() {
        return this.saved;
    }

    public final String getFail() {
        return this.fail;
    }

    public final String getNext() {
        return this.next;
    }

    public final String getNoNext() {
        return this.noNext;
    }

    public final String getPaused() {
        return this.paused;
    }

    public final String getLast() {
        return this.last;
    }

    public final String getToday() {
        return this.today;
    }

    public final String getTomorrow() {
        return this.tomorrow;
    }

    public final String getWhenOnce() {
        return this.whenOnce;
    }

    public final String getWhenDaily() {
        return this.whenDaily;
    }

    public final String getWhenWeek() {
        return this.whenWeek;
    }

    public final String getWhenMonth() {
        return this.whenMonth;
    }

    public final String getWhenCron() {
        return this.whenCron;
    }

    public final String getMarkDone() {
        return this.markDone;
    }

    public final String getMarkUndo() {
        return this.markUndo;
    }

    public final String getKindReminder() {
        return this.kindReminder;
    }

    public final String getKindTask() {
        return this.kindTask;
    }

    public final String getExactNeed() {
        return this.exactNeed;
    }

    public final String getExactAsk() {
        return this.exactAsk;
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

    /* JADX INFO: compiled from: TaskTexts.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/dino/prueba/TaskTexts$Companion;", "", "()V", "en", "Lcom/dino/prueba/TaskTexts;", "es", "hi", "of", "lang", "", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final TaskTexts of(String lang) {
            Intrinsics.checkNotNullParameter(lang, "lang");
            if (Intrinsics.areEqual(lang, "en")) {
                return TaskTexts.en;
            }
            return Intrinsics.areEqual(lang, "hi") ? TaskTexts.hi : TaskTexts.es;
        }
    }
}
