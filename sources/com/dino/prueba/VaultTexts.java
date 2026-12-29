package com.dino.prueba;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VaultTexts.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\u0013\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0003\b\u0087\u0001\b\u0007\u0018\u0000 \u0089\u00012\u00020\u0001:\u0002\u0089\u0001B\u0095\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0003\u0012\u0006\u0010\u0017\u001a\u00020\u0003\u0012\u0006\u0010\u0018\u001a\u00020\u0003\u0012\u0006\u0010\u0019\u001a\u00020\u0003\u0012\u0006\u0010\u001a\u001a\u00020\u0003\u0012\u0006\u0010\u001b\u001a\u00020\u0003\u0012\u0006\u0010\u001c\u001a\u00020\u0003\u0012\u0006\u0010\u001d\u001a\u00020\u0003\u0012\u0006\u0010\u001e\u001a\u00020\u0003\u0012\u0006\u0010\u001f\u001a\u00020\u0003\u0012\u0006\u0010 \u001a\u00020\u0003\u0012\u0006\u0010!\u001a\u00020\u0003\u0012\u0006\u0010\"\u001a\u00020\u0003\u0012\u0006\u0010#\u001a\u00020\u0003\u0012\u0006\u0010$\u001a\u00020\u0003\u0012\u0006\u0010%\u001a\u00020\u0003\u0012\u0006\u0010&\u001a\u00020\u0003\u0012\u0006\u0010'\u001a\u00020\u0003\u0012\u0006\u0010(\u001a\u00020\u0003\u0012\u0006\u0010)\u001a\u00020\u0003\u0012\u0006\u0010*\u001a\u00020\u0003\u0012\u0006\u0010+\u001a\u00020\u0003\u0012\u0006\u0010,\u001a\u00020\u0003\u0012\u0006\u0010-\u001a\u00020\u0003\u0012\u0006\u0010.\u001a\u00020\u0003\u0012\u0006\u0010/\u001a\u00020\u0003\u0012\u0006\u00100\u001a\u00020\u0003\u0012\u0006\u00101\u001a\u00020\u0003\u0012\u0006\u00102\u001a\u00020\u0003\u0012\u0006\u00103\u001a\u00020\u0003\u0012\u0006\u00104\u001a\u00020\u0003\u0012\u0006\u00105\u001a\u00020\u0003\u0012\u0006\u00106\u001a\u00020\u0003\u0012\u0006\u00107\u001a\u00020\u0003\u0012\u0006\u00108\u001a\u00020\u0003\u0012\u0006\u00109\u001a\u00020\u0003\u0012\u0006\u0010:\u001a\u00020\u0003\u0012\u0006\u0010;\u001a\u00020\u0003\u0012\u0006\u0010<\u001a\u00020\u0003\u0012\u0006\u0010=\u001a\u00020\u0003\u0012\u0006\u0010>\u001a\u00020\u0003\u0012\u0006\u0010?\u001a\u00020\u0003\u0012\u0006\u0010@\u001a\u00020\u0003\u0012\u0006\u0010A\u001a\u00020\u0003\u0012\u0006\u0010B\u001a\u00020\u0003\u0012\u0006\u0010C\u001a\u00020\u0003\u0012\u0006\u0010D\u001a\u00020\u0003¢\u0006\u0002\u0010ER\u0011\u0010>\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bF\u0010GR\u0011\u0010D\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bH\u0010GR\u0011\u0010?\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bI\u0010GR\u0011\u0010@\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010GR\u0011\u0010A\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bK\u0010GR\u0011\u0010/\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bL\u0010GR\u0011\u00101\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bM\u0010GR\u0011\u00100\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bN\u0010GR\u0011\u0010<\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bO\u0010GR\u0011\u0010\u0019\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bP\u0010GR\u0011\u00104\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010GR\u0011\u00105\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bR\u0010GR\u0011\u0010\u0018\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bS\u0010GR\u0011\u0010\u0016\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bT\u0010GR\u0011\u0010-\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bU\u0010GR\u0011\u0010.\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bV\u0010GR\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bW\u0010GR\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bX\u0010GR\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bY\u0010GR\u0011\u00106\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010GR\u0011\u00108\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b[\u0010GR\u0011\u0010;\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\\\u0010GR\u0011\u00109\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b]\u0010GR\u0011\u00107\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b^\u0010GR\u0011\u0010:\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b_\u0010GR\u0011\u00103\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b`\u0010GR\u0011\u00102\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\ba\u0010GR\u0011\u0010!\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bb\u0010GR\u0011\u0010(\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bc\u0010GR\u0011\u0010*\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bd\u0010GR\u0011\u0010'\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\be\u0010GR\u0011\u0010#\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bf\u0010GR\u0011\u0010$\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bg\u0010GR\u0011\u0010)\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bh\u0010GR\u0011\u0010\"\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bi\u0010GR\u0011\u0010&\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bj\u0010GR\u0011\u0010%\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bk\u0010GR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bl\u0010GR\u0011\u0010\u001f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bm\u0010GR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bn\u0010GR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bo\u0010GR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bp\u0010GR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bq\u0010GR\u0011\u0010B\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\br\u0010GR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bs\u0010GR\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bt\u0010GR\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bu\u0010GR\u0011\u0010+\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bv\u0010GR\u0011\u0010,\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bw\u0010GR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bx\u0010GR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\by\u0010GR\u0011\u0010C\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bz\u0010GR\u0011\u0010=\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b{\u0010GR\u0011\u0010\u0017\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b|\u0010GR\u0011\u0010\u001b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b}\u0010GR\u0011\u0010\u001a\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b~\u0010GR\u0011\u0010 \u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u007f\u0010GR\u0012\u0010\u001c\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0080\u0001\u0010GR\u0012\u0010\u001e\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0081\u0001\u0010GR\u0012\u0010\u001d\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0082\u0001\u0010GR\u0012\u0010\u0004\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0083\u0001\u0010GR\u0012\u0010\u0002\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0084\u0001\u0010GR\u0012\u0010\u000e\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0085\u0001\u0010GR\u0012\u0010\u000f\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0086\u0001\u0010GR\u0012\u0010\u0010\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0087\u0001\u0010GR\u0012\u0010\f\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0088\u0001\u0010G¨\u0006\u008a\u0001"}, d2 = {"Lcom/dino/prueba/VaultTexts;", "", "title", "", "sub", "lead", "notes", "noteTitle", "noteBody", "noteSave", "noteNeed", "passwords", "user", "password", "url", "urlEmpty", "urlOptional", "passSave", "passNeed", "files", "fileSave", "fileNeed", "fileBig", "saved", "error", "empty", "searchName", "searchFile", "sort", "sortName", "sortDate", "noMatch", "show", "hide", "keyTitle", "keyRepeat", "keySave", "keyWarnTitle", "keyWarn", "keyNeed", "keyHint", "keyShort", "keyMismatch", "passTitle", "passTitleNeed", "fileName", "fileNameNeed", "download", "downloaded", "downloadFail", "gateTitle", "gateBody", "enter", "enterFail", "forgot", "forgotWarn", "forgotBody", "forgotReset", "forgotYes", "forgotNo", "edit", "saveEdit", "cancel", "delete", "deleteAsk", "deleteBody", "noteTitleNeed", "pickFile", "checking", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCancel", "()Ljava/lang/String;", "getChecking", "getDelete", "getDeleteAsk", "getDeleteBody", "getDownload", "getDownloadFail", "getDownloaded", "getEdit", "getEmpty", "getEnter", "getEnterFail", "getError", "getFileBig", "getFileName", "getFileNameNeed", "getFileNeed", "getFileSave", "getFiles", "getForgot", "getForgotBody", "getForgotNo", "getForgotReset", "getForgotWarn", "getForgotYes", "getGateBody", "getGateTitle", "getHide", "getKeyHint", "getKeyMismatch", "getKeyNeed", "getKeyRepeat", "getKeySave", "getKeyShort", "getKeyTitle", "getKeyWarn", "getKeyWarnTitle", "getLead", "getNoMatch", "getNoteBody", "getNoteNeed", "getNoteSave", "getNoteTitle", "getNoteTitleNeed", "getNotes", "getPassNeed", "getPassSave", "getPassTitle", "getPassTitleNeed", "getPassword", "getPasswords", "getPickFile", "getSaveEdit", "getSaved", "getSearchFile", "getSearchName", "getShow", "getSort", "getSortDate", "getSortName", "getSub", "getTitle", "getUrl", "getUrlEmpty", "getUrlOptional", "getUser", "Companion", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class VaultTexts {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String cancel;
    private final String checking;
    private final String delete;
    private final String deleteAsk;
    private final String deleteBody;
    private final String download;
    private final String downloadFail;
    private final String downloaded;
    private final String edit;
    private final String empty;
    private final String enter;
    private final String enterFail;
    private final String error;
    private final String fileBig;
    private final String fileName;
    private final String fileNameNeed;
    private final String fileNeed;
    private final String fileSave;
    private final String files;
    private final String forgot;
    private final String forgotBody;
    private final String forgotNo;
    private final String forgotReset;
    private final String forgotWarn;
    private final String forgotYes;
    private final String gateBody;
    private final String gateTitle;
    private final String hide;
    private final String keyHint;
    private final String keyMismatch;
    private final String keyNeed;
    private final String keyRepeat;
    private final String keySave;
    private final String keyShort;
    private final String keyTitle;
    private final String keyWarn;
    private final String keyWarnTitle;
    private final String lead;
    private final String noMatch;
    private final String noteBody;
    private final String noteNeed;
    private final String noteSave;
    private final String noteTitle;
    private final String noteTitleNeed;
    private final String notes;
    private final String passNeed;
    private final String passSave;
    private final String passTitle;
    private final String passTitleNeed;
    private final String password;
    private final String passwords;
    private final String pickFile;
    private final String saveEdit;
    private final String saved;
    private final String searchFile;
    private final String searchName;
    private final String show;
    private final String sort;
    private final String sortDate;
    private final String sortName;
    private final String sub;
    private final String title;
    private final String url;
    private final String urlEmpty;
    private final String urlOptional;
    private final String user;

    public VaultTexts(String title, String sub, String lead, String notes, String noteTitle, String noteBody, String noteSave, String noteNeed, String passwords, String user, String password, String url, String urlEmpty, String urlOptional, String passSave, String passNeed, String files, String fileSave, String fileNeed, String fileBig, String saved, String error, String empty, String searchName, String searchFile, String sort, String sortName, String sortDate, String noMatch, String show, String hide, String keyTitle, String keyRepeat, String keySave, String keyWarnTitle, String keyWarn, String keyNeed, String keyHint, String keyShort, String keyMismatch, String passTitle, String passTitleNeed, String fileName, String fileNameNeed, String download, String downloaded, String downloadFail, String gateTitle, String gateBody, String enter, String enterFail, String forgot, String forgotWarn, String forgotBody, String forgotReset, String forgotYes, String forgotNo, String edit, String saveEdit, String cancel, String delete, String deleteAsk, String deleteBody, String noteTitleNeed, String pickFile, String checking) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(sub, "sub");
        Intrinsics.checkNotNullParameter(lead, "lead");
        Intrinsics.checkNotNullParameter(notes, "notes");
        Intrinsics.checkNotNullParameter(noteTitle, "noteTitle");
        Intrinsics.checkNotNullParameter(noteBody, "noteBody");
        Intrinsics.checkNotNullParameter(noteSave, "noteSave");
        Intrinsics.checkNotNullParameter(noteNeed, "noteNeed");
        Intrinsics.checkNotNullParameter(passwords, "passwords");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(urlEmpty, "urlEmpty");
        Intrinsics.checkNotNullParameter(urlOptional, "urlOptional");
        Intrinsics.checkNotNullParameter(passSave, "passSave");
        Intrinsics.checkNotNullParameter(passNeed, "passNeed");
        Intrinsics.checkNotNullParameter(files, "files");
        Intrinsics.checkNotNullParameter(fileSave, "fileSave");
        Intrinsics.checkNotNullParameter(fileNeed, "fileNeed");
        Intrinsics.checkNotNullParameter(fileBig, "fileBig");
        Intrinsics.checkNotNullParameter(saved, "saved");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(empty, "empty");
        Intrinsics.checkNotNullParameter(searchName, "searchName");
        Intrinsics.checkNotNullParameter(searchFile, "searchFile");
        Intrinsics.checkNotNullParameter(sort, "sort");
        Intrinsics.checkNotNullParameter(sortName, "sortName");
        Intrinsics.checkNotNullParameter(sortDate, "sortDate");
        Intrinsics.checkNotNullParameter(noMatch, "noMatch");
        Intrinsics.checkNotNullParameter(show, "show");
        Intrinsics.checkNotNullParameter(hide, "hide");
        Intrinsics.checkNotNullParameter(keyTitle, "keyTitle");
        Intrinsics.checkNotNullParameter(keyRepeat, "keyRepeat");
        Intrinsics.checkNotNullParameter(keySave, "keySave");
        Intrinsics.checkNotNullParameter(keyWarnTitle, "keyWarnTitle");
        Intrinsics.checkNotNullParameter(keyWarn, "keyWarn");
        Intrinsics.checkNotNullParameter(keyNeed, "keyNeed");
        Intrinsics.checkNotNullParameter(keyHint, "keyHint");
        Intrinsics.checkNotNullParameter(keyShort, "keyShort");
        Intrinsics.checkNotNullParameter(keyMismatch, "keyMismatch");
        Intrinsics.checkNotNullParameter(passTitle, "passTitle");
        Intrinsics.checkNotNullParameter(passTitleNeed, "passTitleNeed");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(fileNameNeed, "fileNameNeed");
        Intrinsics.checkNotNullParameter(download, "download");
        Intrinsics.checkNotNullParameter(downloaded, "downloaded");
        Intrinsics.checkNotNullParameter(downloadFail, "downloadFail");
        Intrinsics.checkNotNullParameter(gateTitle, "gateTitle");
        Intrinsics.checkNotNullParameter(gateBody, "gateBody");
        Intrinsics.checkNotNullParameter(enter, "enter");
        Intrinsics.checkNotNullParameter(enterFail, "enterFail");
        Intrinsics.checkNotNullParameter(forgot, "forgot");
        Intrinsics.checkNotNullParameter(forgotWarn, "forgotWarn");
        Intrinsics.checkNotNullParameter(forgotBody, "forgotBody");
        Intrinsics.checkNotNullParameter(forgotReset, "forgotReset");
        Intrinsics.checkNotNullParameter(forgotYes, "forgotYes");
        Intrinsics.checkNotNullParameter(forgotNo, "forgotNo");
        Intrinsics.checkNotNullParameter(edit, "edit");
        Intrinsics.checkNotNullParameter(saveEdit, "saveEdit");
        Intrinsics.checkNotNullParameter(cancel, "cancel");
        Intrinsics.checkNotNullParameter(delete, "delete");
        Intrinsics.checkNotNullParameter(deleteAsk, "deleteAsk");
        Intrinsics.checkNotNullParameter(deleteBody, "deleteBody");
        Intrinsics.checkNotNullParameter(noteTitleNeed, "noteTitleNeed");
        Intrinsics.checkNotNullParameter(pickFile, "pickFile");
        Intrinsics.checkNotNullParameter(checking, "checking");
        this.title = title;
        this.sub = sub;
        this.lead = lead;
        this.notes = notes;
        this.noteTitle = noteTitle;
        this.noteBody = noteBody;
        this.noteSave = noteSave;
        this.noteNeed = noteNeed;
        this.passwords = passwords;
        this.user = user;
        this.password = password;
        this.url = url;
        this.urlEmpty = urlEmpty;
        this.urlOptional = urlOptional;
        this.passSave = passSave;
        this.passNeed = passNeed;
        this.files = files;
        this.fileSave = fileSave;
        this.fileNeed = fileNeed;
        this.fileBig = fileBig;
        this.saved = saved;
        this.error = error;
        this.empty = empty;
        this.searchName = searchName;
        this.searchFile = searchFile;
        this.sort = sort;
        this.sortName = sortName;
        this.sortDate = sortDate;
        this.noMatch = noMatch;
        this.show = show;
        this.hide = hide;
        this.keyTitle = keyTitle;
        this.keyRepeat = keyRepeat;
        this.keySave = keySave;
        this.keyWarnTitle = keyWarnTitle;
        this.keyWarn = keyWarn;
        this.keyNeed = keyNeed;
        this.keyHint = keyHint;
        this.keyShort = keyShort;
        this.keyMismatch = keyMismatch;
        this.passTitle = passTitle;
        this.passTitleNeed = passTitleNeed;
        this.fileName = fileName;
        this.fileNameNeed = fileNameNeed;
        this.download = download;
        this.downloaded = downloaded;
        this.downloadFail = downloadFail;
        this.gateTitle = gateTitle;
        this.gateBody = gateBody;
        this.enter = enter;
        this.enterFail = enterFail;
        this.forgot = forgot;
        this.forgotWarn = forgotWarn;
        this.forgotBody = forgotBody;
        this.forgotReset = forgotReset;
        this.forgotYes = forgotYes;
        this.forgotNo = forgotNo;
        this.edit = edit;
        this.saveEdit = saveEdit;
        this.cancel = cancel;
        this.delete = delete;
        this.deleteAsk = deleteAsk;
        this.deleteBody = deleteBody;
        this.noteTitleNeed = noteTitleNeed;
        this.pickFile = pickFile;
        this.checking = checking;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getSub() {
        return this.sub;
    }

    public final String getLead() {
        return this.lead;
    }

    public final String getNotes() {
        return this.notes;
    }

    public final String getNoteTitle() {
        return this.noteTitle;
    }

    public final String getNoteBody() {
        return this.noteBody;
    }

    public final String getNoteSave() {
        return this.noteSave;
    }

    public final String getNoteNeed() {
        return this.noteNeed;
    }

    public final String getPasswords() {
        return this.passwords;
    }

    public final String getUser() {
        return this.user;
    }

    public final String getPassword() {
        return this.password;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getUrlEmpty() {
        return this.urlEmpty;
    }

    public final String getUrlOptional() {
        return this.urlOptional;
    }

    public final String getPassSave() {
        return this.passSave;
    }

    public final String getPassNeed() {
        return this.passNeed;
    }

    public final String getFiles() {
        return this.files;
    }

    public final String getFileSave() {
        return this.fileSave;
    }

    public final String getFileNeed() {
        return this.fileNeed;
    }

    public final String getFileBig() {
        return this.fileBig;
    }

    public final String getSaved() {
        return this.saved;
    }

    public final String getError() {
        return this.error;
    }

    public final String getEmpty() {
        return this.empty;
    }

    public final String getSearchName() {
        return this.searchName;
    }

    public final String getSearchFile() {
        return this.searchFile;
    }

    public final String getSort() {
        return this.sort;
    }

    public final String getSortName() {
        return this.sortName;
    }

    public final String getSortDate() {
        return this.sortDate;
    }

    public final String getNoMatch() {
        return this.noMatch;
    }

    public final String getShow() {
        return this.show;
    }

    public final String getHide() {
        return this.hide;
    }

    public final String getKeyTitle() {
        return this.keyTitle;
    }

    public final String getKeyRepeat() {
        return this.keyRepeat;
    }

    public final String getKeySave() {
        return this.keySave;
    }

    public final String getKeyWarnTitle() {
        return this.keyWarnTitle;
    }

    public final String getKeyWarn() {
        return this.keyWarn;
    }

    public final String getKeyNeed() {
        return this.keyNeed;
    }

    public final String getKeyHint() {
        return this.keyHint;
    }

    public final String getKeyShort() {
        return this.keyShort;
    }

    public final String getKeyMismatch() {
        return this.keyMismatch;
    }

    public final String getPassTitle() {
        return this.passTitle;
    }

    public final String getPassTitleNeed() {
        return this.passTitleNeed;
    }

    public final String getFileName() {
        return this.fileName;
    }

    public final String getFileNameNeed() {
        return this.fileNameNeed;
    }

    public final String getDownload() {
        return this.download;
    }

    public final String getDownloaded() {
        return this.downloaded;
    }

    public final String getDownloadFail() {
        return this.downloadFail;
    }

    public final String getGateTitle() {
        return this.gateTitle;
    }

    public final String getGateBody() {
        return this.gateBody;
    }

    public final String getEnter() {
        return this.enter;
    }

    public final String getEnterFail() {
        return this.enterFail;
    }

    public final String getForgot() {
        return this.forgot;
    }

    public final String getForgotWarn() {
        return this.forgotWarn;
    }

    public final String getForgotBody() {
        return this.forgotBody;
    }

    public final String getForgotReset() {
        return this.forgotReset;
    }

    public final String getForgotYes() {
        return this.forgotYes;
    }

    public final String getForgotNo() {
        return this.forgotNo;
    }

    public final String getEdit() {
        return this.edit;
    }

    public final String getSaveEdit() {
        return this.saveEdit;
    }

    public final String getCancel() {
        return this.cancel;
    }

    public final String getDelete() {
        return this.delete;
    }

    public final String getDeleteAsk() {
        return this.deleteAsk;
    }

    public final String getDeleteBody() {
        return this.deleteBody;
    }

    public final String getNoteTitleNeed() {
        return this.noteTitleNeed;
    }

    public final String getPickFile() {
        return this.pickFile;
    }

    public final String getChecking() {
        return this.checking;
    }

    /* JADX INFO: compiled from: VaultTexts.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/dino/prueba/VaultTexts$Companion;", "", "()V", "of", "Lcom/dino/prueba/VaultTexts;", "lang", "", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final VaultTexts of(String lang) {
            Intrinsics.checkNotNullParameter(lang, "lang");
            if (Intrinsics.areEqual(lang, "en")) {
                return VaultTextsKt.en;
            }
            return Intrinsics.areEqual(lang, "hi") ? VaultTextsKt.hi : VaultTextsKt.es;
        }
    }
}
