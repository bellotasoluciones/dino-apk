package com.dino.prueba;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotesTexts.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\bp\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 w2\u00020\u0001:\u0001wBµ\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0003\u0012\u0006\u0010\u0017\u001a\u00020\u0003\u0012\u0006\u0010\u0018\u001a\u00020\u0003\u0012\u0006\u0010\u0019\u001a\u00020\u0003\u0012\u0006\u0010\u001a\u001a\u00020\u0003\u0012\u0006\u0010\u001b\u001a\u00020\u0003\u0012\u0006\u0010\u001c\u001a\u00020\u0003\u0012\u0006\u0010\u001d\u001a\u00020\u0003\u0012\u0006\u0010\u001e\u001a\u00020\u0003\u0012\u0006\u0010\u001f\u001a\u00020\u0003\u0012\u0006\u0010 \u001a\u00020\u0003\u0012\u0006\u0010!\u001a\u00020\u0003\u0012\u0006\u0010\"\u001a\u00020\u0003\u0012\u0006\u0010#\u001a\u00020\u0003\u0012\u0006\u0010$\u001a\u00020\u0003\u0012\u0006\u0010%\u001a\u00020\u0003\u0012\u0006\u0010&\u001a\u00020\u0003\u0012\u0006\u0010'\u001a\u00020\u0003\u0012\u0006\u0010(\u001a\u00020\u0003\u0012\u0006\u0010)\u001a\u00020\u0003\u0012\u0006\u0010*\u001a\u00020\u0003\u0012\u0006\u0010+\u001a\u00020\u0003\u0012\u0006\u0010,\u001a\u00020\u0003\u0012\u0006\u0010-\u001a\u00020\u0003\u0012\u0006\u0010.\u001a\u00020\u0003\u0012\u0006\u0010/\u001a\u00020\u0003\u0012\u0006\u00100\u001a\u00020\u0003\u0012\u0006\u00101\u001a\u00020\u0003\u0012\u0006\u00102\u001a\u00020\u0003\u0012\u0006\u00103\u001a\u00020\u0003\u0012\u0006\u00104\u001a\u00020\u0003\u0012\u0006\u00105\u001a\u00020\u0003\u0012\u0006\u00106\u001a\u00020\u0003\u0012\u0006\u00107\u001a\u00020\u0003\u0012\u0006\u00108\u001a\u00020\u0003¢\u0006\u0002\u00109J?\u0010q\u001a\u00020\u00032\u0006\u0010r\u001a\u00020\u00032*\u0010s\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030u0t\"\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030u¢\u0006\u0002\u0010vR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0011\u0010\u0016\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b<\u0010;R\u0011\u0010\u001b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b=\u0010;R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b>\u0010;R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b?\u0010;R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b@\u0010;R\u0011\u0010\u0017\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bA\u0010;R\u0011\u0010\u0018\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bB\u0010;R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bC\u0010;R\u0011\u0010\u001a\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bD\u0010;R\u0011\u00101\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bE\u0010;R\u0011\u00105\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bF\u0010;R\u0011\u00108\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bG\u0010;R\u0011\u00102\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bH\u0010;R\u0011\u00106\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bI\u0010;R\u0011\u00107\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010;R\u0011\u00104\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bK\u0010;R\u0011\u00100\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bL\u0010;R\u0011\u0010/\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bM\u0010;R\u0011\u00103\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bN\u0010;R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bO\u0010;R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bP\u0010;R\u0011\u0010 \u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010;R\u0011\u0010\u001f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bR\u0010;R\u0011\u0010#\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bS\u0010;R\u0011\u0010\"\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bT\u0010;R\u0011\u0010!\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bU\u0010;R\u0011\u0010\u001d\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bV\u0010;R\u0011\u0010\u001e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bW\u0010;R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bX\u0010;R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bY\u0010;R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010;R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b[\u0010;R\u0011\u0010+\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\\\u0010;R\u0011\u0010(\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b]\u0010;R\u0011\u0010.\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b^\u0010;R\u0011\u0010%\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b_\u0010;R\u0011\u0010,\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b`\u0010;R\u0011\u0010'\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\ba\u0010;R\u0011\u0010)\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bb\u0010;R\u0011\u0010&\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bc\u0010;R\u0011\u0010*\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bd\u0010;R\u0011\u0010-\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\be\u0010;R\u0011\u0010$\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bf\u0010;R\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bg\u0010;R\u0011\u0010\u0019\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bh\u0010;R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bi\u0010;R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bj\u0010;R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bk\u0010;R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bl\u0010;R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bm\u0010;R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bn\u0010;R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bo\u0010;R\u0011\u0010\u001c\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bp\u0010;¨\u0006x"}, d2 = {"Lcom/dino/prueba/NotesTexts;", "", "title", "", "sub", "note", "search", "sortName", "sortDate", "newNote", "all", "noFolder", "empty", "noResults", "titleLabel", "titlePh", "folder", "folderPh", "date", "content", "contentPh", "save", "cancel", "delete", "deleteSure", "saved", "fail", "chars", "updated", "meetingStart", "meetingStop", "meetingLive", "meetingHelp", "meetingReadOnly", "meetingPoints", "meetingOnePoint", "panelTitle", "panelCount", "panelOne", "panelEmpty", "panelBlank", "panelHint", "panelReadHint", "panelBack", "panelDelete", "panelSure", "panelClose", "fmtTitle", "fmtSubtitle", "fmtBold", "fmtItalic", "fmtUnderline", "fmtStrike", "fmtBullets", "fmtNumbers", "fmtQuote", "fmtClear", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAll", "()Ljava/lang/String;", "getCancel", "getChars", "getContent", "getContentPh", "getDate", "getDelete", "getDeleteSure", "getEmpty", "getFail", "getFmtBold", "getFmtBullets", "getFmtClear", "getFmtItalic", "getFmtNumbers", "getFmtQuote", "getFmtStrike", "getFmtSubtitle", "getFmtTitle", "getFmtUnderline", "getFolder", "getFolderPh", "getMeetingHelp", "getMeetingLive", "getMeetingOnePoint", "getMeetingPoints", "getMeetingReadOnly", "getMeetingStart", "getMeetingStop", "getNewNote", "getNoFolder", "getNoResults", "getNote", "getPanelBack", "getPanelBlank", "getPanelClose", "getPanelCount", "getPanelDelete", "getPanelEmpty", "getPanelHint", "getPanelOne", "getPanelReadHint", "getPanelSure", "getPanelTitle", "getSave", "getSaved", "getSearch", "getSortDate", "getSortName", "getSub", "getTitle", "getTitleLabel", "getTitlePh", "getUpdated", "fill", "template", "pairs", "", "Lkotlin/Pair;", "(Ljava/lang/String;[Lkotlin/Pair;)Ljava/lang/String;", "Companion", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class NotesTexts {
    public static final int $stable = 0;
    private final String all;
    private final String cancel;
    private final String chars;
    private final String content;
    private final String contentPh;
    private final String date;
    private final String delete;
    private final String deleteSure;
    private final String empty;
    private final String fail;
    private final String fmtBold;
    private final String fmtBullets;
    private final String fmtClear;
    private final String fmtItalic;
    private final String fmtNumbers;
    private final String fmtQuote;
    private final String fmtStrike;
    private final String fmtSubtitle;
    private final String fmtTitle;
    private final String fmtUnderline;
    private final String folder;
    private final String folderPh;
    private final String meetingHelp;
    private final String meetingLive;
    private final String meetingOnePoint;
    private final String meetingPoints;
    private final String meetingReadOnly;
    private final String meetingStart;
    private final String meetingStop;
    private final String newNote;
    private final String noFolder;
    private final String noResults;
    private final String note;
    private final String panelBack;
    private final String panelBlank;
    private final String panelClose;
    private final String panelCount;
    private final String panelDelete;
    private final String panelEmpty;
    private final String panelHint;
    private final String panelOne;
    private final String panelReadHint;
    private final String panelSure;
    private final String panelTitle;
    private final String save;
    private final String saved;
    private final String search;
    private final String sortDate;
    private final String sortName;
    private final String sub;
    private final String title;
    private final String titleLabel;
    private final String titlePh;
    private final String updated;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final NotesTexts es = new NotesTexts("Notas", "Carpetas, búsqueda y reuniones", "Tus notas con fecha y hora, ordenadas en carpetas. El asistente puede crearlas, buscarlas en todo tu historial, ordenarlas y tomar nota de reuniones escuchando el micrófono. Todo se guarda en tu carpeta user.", "Buscar en tus notas…", "Nombre", "Fecha", "Nueva nota", "Todas", "Sin carpeta", "Todavía no hay notas.", "No encontré notas con eso.", "Título", "Ej: Ideas para el proyecto", "Carpeta", "Ej: Trabajo", "Fecha y hora", "Contenido", "Escribe tu nota…", "Guardar", "Cancelar", "Borrar", "¿Seguro? Toca otra vez", "Nota guardada", "No pude guardar la nota.", "{count} caracteres", "Editada {when}", "Tomar nota de reunión", "Terminar y resumir", "Tomando nota", "Escucho el micrófono del teléfono y voy anotando lo importante. Al terminar dejo la nota en la carpeta Reuniones.", "Esta nota se está escribiendo en vivo con la reunión.", "{count} puntos", "1 punto", "Tus notas", "{count} notas", "1 nota", "No hay notas aquí todavía.", "Nota vacía", "Toca una para leerla. Pídeme que las ordene, busque o cree otra.", "Pídeme que la edite, la mueva de carpeta o la resuma.", "Volver a la lista", "Borrar nota", "¿Borrar?", "Cerrar", "Título", "Subtítulo", "Negrita", "Cursiva", "Subrayado", "Tachado", "Lista con viñetas", "Lista numerada", "Cita", "Quitar formato");
    private static final NotesTexts en = new NotesTexts("Notes", "Folders, search and meetings", "Your notes with date and time, sorted into folders. The assistant can create them, search your whole history, organize them and take meeting notes by listening to the microphone. Everything is saved in your user folder.", "Search your notes…", "Name", "Date", "New note", "All", "No folder", "No notes yet.", "No notes match that.", "Title", "E.g. Project ideas", "Folder", "E.g. Work", "Date and time", "Content", "Write your note…", "Save", "Cancel", "Delete", "Sure? Tap again", "Note saved", "I couldn't save the note.", "{count} characters", "Edited {when}", "Take meeting notes", "Finish and summarize", "Taking notes", "I listen to the phone microphone and note what matters. When it ends I leave the note in the Meetings folder.", "This note is being written live from the meeting.", "{count} points", "1 point", "Your notes", "{count} notes", "1 note", "No notes here yet.", "Empty note", "Tap one to read it. Ask me to sort, search or create another.", "Ask me to edit it, move it to a folder or summarize it.", "Back to the list", "Delete note", "Delete?", "Close", "Title", "Subtitle", "Bold", "Italic", "Underline", "Strikethrough", "Bulleted list", "Numbered list", "Quote", "Clear formatting");
    private static final NotesTexts hi = new NotesTexts("नोट्स", "फ़ोल्डर, खोज और मीटिंग", "तारीख और समय के साथ आपके नोट्स, फ़ोल्डरों में। सहायक इन्हें बना सकता है, पूरे इतिहास में खोज सकता है, व्यवस्थित कर सकता है और माइक्रोफ़ोन सुनकर मीटिंग के नोट्स ले सकता है। सब कुछ आपके user फ़ोल्डर में सहेजा जाता है।", "अपने नोट्स में खोजें…", "नाम", "तारीख", "नया नोट", "सभी", "बिना फ़ोल्डर", "अभी कोई नोट नहीं।", "इससे मेल खाता कोई नोट नहीं।", "शीर्षक", "जैसे: प्रोजेक्ट के विचार", "फ़ोल्डर", "जैसे: काम", "तारीख और समय", "सामग्री", "अपना नोट लिखें…", "सहेजें", "रद्द करें", "हटाएँ", "पक्का? फिर से दबाएँ", "नोट सहेजा गया", "नोट सहेजा नहीं जा सका।", "{count} अक्षर", "बदला गया {when}", "मीटिंग नोट्स लें", "खत्म करें और सारांश बनाएँ", "नोट्स ले रहा हूँ", "मैं फ़ोन का माइक्रोफ़ोन सुनता हूँ और ज़रूरी बातें लिखता हूँ। खत्म होने पर नोट Reuniones फ़ोल्डर में रहता है।", "यह नोट मीटिंग से लाइव लिखा जा रहा है।", "{count} बिंदु", "1 बिंदु", "आपके नोट्स", "{count} नोट्स", "1 नोट", "यहाँ अभी कोई नोट नहीं है।", "खाली नोट", "पढ़ने के लिए किसी पर टैप करें। मुझसे इन्हें छाँटने, खोजने या नया बनाने को कहें।", "मुझसे इसे बदलने, फ़ोल्डर में डालने या सारांश बनाने को कहें।", "सूची पर वापस", "नोट हटाएँ", "हटाएँ?", "बंद करें", "शीर्षक", "उपशीर्षक", "मोटा", "तिरछा", "रेखांकित", "काटा हुआ", "बिंदु सूची", "क्रमांक सूची", "उद्धरण", "स्वरूप हटाएँ");

    public NotesTexts(String title, String sub, String note, String search, String sortName, String sortDate, String newNote, String all, String noFolder, String empty, String noResults, String titleLabel, String titlePh, String folder, String folderPh, String date, String content, String contentPh, String save, String cancel, String delete, String deleteSure, String saved, String fail, String chars, String updated, String meetingStart, String meetingStop, String meetingLive, String meetingHelp, String meetingReadOnly, String meetingPoints, String meetingOnePoint, String panelTitle, String panelCount, String panelOne, String panelEmpty, String panelBlank, String panelHint, String panelReadHint, String panelBack, String panelDelete, String panelSure, String panelClose, String fmtTitle, String fmtSubtitle, String fmtBold, String fmtItalic, String fmtUnderline, String fmtStrike, String fmtBullets, String fmtNumbers, String fmtQuote, String fmtClear) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(sub, "sub");
        Intrinsics.checkNotNullParameter(note, "note");
        Intrinsics.checkNotNullParameter(search, "search");
        Intrinsics.checkNotNullParameter(sortName, "sortName");
        Intrinsics.checkNotNullParameter(sortDate, "sortDate");
        Intrinsics.checkNotNullParameter(newNote, "newNote");
        Intrinsics.checkNotNullParameter(all, "all");
        Intrinsics.checkNotNullParameter(noFolder, "noFolder");
        Intrinsics.checkNotNullParameter(empty, "empty");
        Intrinsics.checkNotNullParameter(noResults, "noResults");
        Intrinsics.checkNotNullParameter(titleLabel, "titleLabel");
        Intrinsics.checkNotNullParameter(titlePh, "titlePh");
        Intrinsics.checkNotNullParameter(folder, "folder");
        Intrinsics.checkNotNullParameter(folderPh, "folderPh");
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(contentPh, "contentPh");
        Intrinsics.checkNotNullParameter(save, "save");
        Intrinsics.checkNotNullParameter(cancel, "cancel");
        Intrinsics.checkNotNullParameter(delete, "delete");
        Intrinsics.checkNotNullParameter(deleteSure, "deleteSure");
        Intrinsics.checkNotNullParameter(saved, "saved");
        Intrinsics.checkNotNullParameter(fail, "fail");
        Intrinsics.checkNotNullParameter(chars, "chars");
        Intrinsics.checkNotNullParameter(updated, "updated");
        Intrinsics.checkNotNullParameter(meetingStart, "meetingStart");
        Intrinsics.checkNotNullParameter(meetingStop, "meetingStop");
        Intrinsics.checkNotNullParameter(meetingLive, "meetingLive");
        Intrinsics.checkNotNullParameter(meetingHelp, "meetingHelp");
        Intrinsics.checkNotNullParameter(meetingReadOnly, "meetingReadOnly");
        Intrinsics.checkNotNullParameter(meetingPoints, "meetingPoints");
        Intrinsics.checkNotNullParameter(meetingOnePoint, "meetingOnePoint");
        Intrinsics.checkNotNullParameter(panelTitle, "panelTitle");
        Intrinsics.checkNotNullParameter(panelCount, "panelCount");
        Intrinsics.checkNotNullParameter(panelOne, "panelOne");
        Intrinsics.checkNotNullParameter(panelEmpty, "panelEmpty");
        Intrinsics.checkNotNullParameter(panelBlank, "panelBlank");
        Intrinsics.checkNotNullParameter(panelHint, "panelHint");
        Intrinsics.checkNotNullParameter(panelReadHint, "panelReadHint");
        Intrinsics.checkNotNullParameter(panelBack, "panelBack");
        Intrinsics.checkNotNullParameter(panelDelete, "panelDelete");
        Intrinsics.checkNotNullParameter(panelSure, "panelSure");
        Intrinsics.checkNotNullParameter(panelClose, "panelClose");
        Intrinsics.checkNotNullParameter(fmtTitle, "fmtTitle");
        Intrinsics.checkNotNullParameter(fmtSubtitle, "fmtSubtitle");
        Intrinsics.checkNotNullParameter(fmtBold, "fmtBold");
        Intrinsics.checkNotNullParameter(fmtItalic, "fmtItalic");
        Intrinsics.checkNotNullParameter(fmtUnderline, "fmtUnderline");
        Intrinsics.checkNotNullParameter(fmtStrike, "fmtStrike");
        Intrinsics.checkNotNullParameter(fmtBullets, "fmtBullets");
        Intrinsics.checkNotNullParameter(fmtNumbers, "fmtNumbers");
        Intrinsics.checkNotNullParameter(fmtQuote, "fmtQuote");
        Intrinsics.checkNotNullParameter(fmtClear, "fmtClear");
        this.title = title;
        this.sub = sub;
        this.note = note;
        this.search = search;
        this.sortName = sortName;
        this.sortDate = sortDate;
        this.newNote = newNote;
        this.all = all;
        this.noFolder = noFolder;
        this.empty = empty;
        this.noResults = noResults;
        this.titleLabel = titleLabel;
        this.titlePh = titlePh;
        this.folder = folder;
        this.folderPh = folderPh;
        this.date = date;
        this.content = content;
        this.contentPh = contentPh;
        this.save = save;
        this.cancel = cancel;
        this.delete = delete;
        this.deleteSure = deleteSure;
        this.saved = saved;
        this.fail = fail;
        this.chars = chars;
        this.updated = updated;
        this.meetingStart = meetingStart;
        this.meetingStop = meetingStop;
        this.meetingLive = meetingLive;
        this.meetingHelp = meetingHelp;
        this.meetingReadOnly = meetingReadOnly;
        this.meetingPoints = meetingPoints;
        this.meetingOnePoint = meetingOnePoint;
        this.panelTitle = panelTitle;
        this.panelCount = panelCount;
        this.panelOne = panelOne;
        this.panelEmpty = panelEmpty;
        this.panelBlank = panelBlank;
        this.panelHint = panelHint;
        this.panelReadHint = panelReadHint;
        this.panelBack = panelBack;
        this.panelDelete = panelDelete;
        this.panelSure = panelSure;
        this.panelClose = panelClose;
        this.fmtTitle = fmtTitle;
        this.fmtSubtitle = fmtSubtitle;
        this.fmtBold = fmtBold;
        this.fmtItalic = fmtItalic;
        this.fmtUnderline = fmtUnderline;
        this.fmtStrike = fmtStrike;
        this.fmtBullets = fmtBullets;
        this.fmtNumbers = fmtNumbers;
        this.fmtQuote = fmtQuote;
        this.fmtClear = fmtClear;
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

    public final String getSearch() {
        return this.search;
    }

    public final String getSortName() {
        return this.sortName;
    }

    public final String getSortDate() {
        return this.sortDate;
    }

    public final String getNewNote() {
        return this.newNote;
    }

    public final String getAll() {
        return this.all;
    }

    public final String getNoFolder() {
        return this.noFolder;
    }

    public final String getEmpty() {
        return this.empty;
    }

    public final String getNoResults() {
        return this.noResults;
    }

    public final String getTitleLabel() {
        return this.titleLabel;
    }

    public final String getTitlePh() {
        return this.titlePh;
    }

    public final String getFolder() {
        return this.folder;
    }

    public final String getFolderPh() {
        return this.folderPh;
    }

    public final String getDate() {
        return this.date;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getContentPh() {
        return this.contentPh;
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

    public final String getSaved() {
        return this.saved;
    }

    public final String getFail() {
        return this.fail;
    }

    public final String getChars() {
        return this.chars;
    }

    public final String getUpdated() {
        return this.updated;
    }

    public final String getMeetingStart() {
        return this.meetingStart;
    }

    public final String getMeetingStop() {
        return this.meetingStop;
    }

    public final String getMeetingLive() {
        return this.meetingLive;
    }

    public final String getMeetingHelp() {
        return this.meetingHelp;
    }

    public final String getMeetingReadOnly() {
        return this.meetingReadOnly;
    }

    public final String getMeetingPoints() {
        return this.meetingPoints;
    }

    public final String getMeetingOnePoint() {
        return this.meetingOnePoint;
    }

    public final String getPanelTitle() {
        return this.panelTitle;
    }

    public final String getPanelCount() {
        return this.panelCount;
    }

    public final String getPanelOne() {
        return this.panelOne;
    }

    public final String getPanelEmpty() {
        return this.panelEmpty;
    }

    public final String getPanelBlank() {
        return this.panelBlank;
    }

    public final String getPanelHint() {
        return this.panelHint;
    }

    public final String getPanelReadHint() {
        return this.panelReadHint;
    }

    public final String getPanelBack() {
        return this.panelBack;
    }

    public final String getPanelDelete() {
        return this.panelDelete;
    }

    public final String getPanelSure() {
        return this.panelSure;
    }

    public final String getPanelClose() {
        return this.panelClose;
    }

    public final String getFmtTitle() {
        return this.fmtTitle;
    }

    public final String getFmtSubtitle() {
        return this.fmtSubtitle;
    }

    public final String getFmtBold() {
        return this.fmtBold;
    }

    public final String getFmtItalic() {
        return this.fmtItalic;
    }

    public final String getFmtUnderline() {
        return this.fmtUnderline;
    }

    public final String getFmtStrike() {
        return this.fmtStrike;
    }

    public final String getFmtBullets() {
        return this.fmtBullets;
    }

    public final String getFmtNumbers() {
        return this.fmtNumbers;
    }

    public final String getFmtQuote() {
        return this.fmtQuote;
    }

    public final String getFmtClear() {
        return this.fmtClear;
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

    /* JADX INFO: compiled from: NotesTexts.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/dino/prueba/NotesTexts$Companion;", "", "()V", "en", "Lcom/dino/prueba/NotesTexts;", "es", "hi", "of", "lang", "", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final NotesTexts of(String lang) {
            Intrinsics.checkNotNullParameter(lang, "lang");
            if (Intrinsics.areEqual(lang, "en")) {
                return NotesTexts.en;
            }
            return Intrinsics.areEqual(lang, "hi") ? NotesTexts.hi : NotesTexts.es;
        }
    }
}
