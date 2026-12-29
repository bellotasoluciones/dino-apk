package com.dino.prueba;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DinoNetTexts.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\u0013\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0003\b³\u0001\b\u0007\u0018\u0000 µ\u00012\u00020\u0001:\u0002µ\u0001BÅ\u0005\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0003\u0012\u0006\u0010\u0017\u001a\u00020\u0003\u0012\u0006\u0010\u0018\u001a\u00020\u0003\u0012\u0006\u0010\u0019\u001a\u00020\u0003\u0012\u0006\u0010\u001a\u001a\u00020\u0003\u0012\u0006\u0010\u001b\u001a\u00020\u0003\u0012\u0006\u0010\u001c\u001a\u00020\u0003\u0012\u0006\u0010\u001d\u001a\u00020\u0003\u0012\u0006\u0010\u001e\u001a\u00020\u0003\u0012\u0006\u0010\u001f\u001a\u00020\u0003\u0012\u0006\u0010 \u001a\u00020\u0003\u0012\u0006\u0010!\u001a\u00020\u0003\u0012\u0006\u0010\"\u001a\u00020\u0003\u0012\u0006\u0010#\u001a\u00020\u0003\u0012\u0006\u0010$\u001a\u00020\u0003\u0012\u0006\u0010%\u001a\u00020\u0003\u0012\u0006\u0010&\u001a\u00020\u0003\u0012\u0006\u0010'\u001a\u00020\u0003\u0012\u0006\u0010(\u001a\u00020\u0003\u0012\u0006\u0010)\u001a\u00020\u0003\u0012\u0006\u0010*\u001a\u00020\u0003\u0012\u0006\u0010+\u001a\u00020\u0003\u0012\u0006\u0010,\u001a\u00020\u0003\u0012\u0006\u0010-\u001a\u00020\u0003\u0012\u0006\u0010.\u001a\u00020\u0003\u0012\u0006\u0010/\u001a\u00020\u0003\u0012\u0006\u00100\u001a\u00020\u0003\u0012\u0006\u00101\u001a\u00020\u0003\u0012\u0006\u00102\u001a\u00020\u0003\u0012\u0006\u00103\u001a\u00020\u0003\u0012\u0006\u00104\u001a\u00020\u0003\u0012\u0006\u00105\u001a\u00020\u0003\u0012\u0006\u00106\u001a\u00020\u0003\u0012\u0006\u00107\u001a\u00020\u0003\u0012\u0006\u00108\u001a\u00020\u0003\u0012\u0006\u00109\u001a\u00020\u0003\u0012\u0006\u0010:\u001a\u00020\u0003\u0012\u0006\u0010;\u001a\u00020\u0003\u0012\u0006\u0010<\u001a\u00020\u0003\u0012\u0006\u0010=\u001a\u00020\u0003\u0012\u0006\u0010>\u001a\u00020\u0003\u0012\u0006\u0010?\u001a\u00020\u0003\u0012\u0006\u0010@\u001a\u00020\u0003\u0012\u0006\u0010A\u001a\u00020\u0003\u0012\u0006\u0010B\u001a\u00020\u0003\u0012\u0006\u0010C\u001a\u00020\u0003\u0012\u0006\u0010D\u001a\u00020\u0003\u0012\u0006\u0010E\u001a\u00020\u0003\u0012\u0006\u0010F\u001a\u00020\u0003\u0012\u0006\u0010G\u001a\u00020\u0003\u0012\u0006\u0010H\u001a\u00020\u0003\u0012\u0006\u0010I\u001a\u00020\u0003\u0012\u0006\u0010J\u001a\u00020\u0003\u0012\u0006\u0010K\u001a\u00020\u0003\u0012\u0006\u0010L\u001a\u00020\u0003\u0012\u0006\u0010M\u001a\u00020\u0003\u0012\u0006\u0010N\u001a\u00020\u0003\u0012\u0006\u0010O\u001a\u00020\u0003\u0012\u0006\u0010P\u001a\u00020\u0003\u0012\u0006\u0010Q\u001a\u00020\u0003\u0012\u0006\u0010R\u001a\u00020\u0003\u0012\u0006\u0010S\u001a\u00020\u0003\u0012\u0006\u0010T\u001a\u00020\u0003\u0012\u0006\u0010U\u001a\u00020\u0003\u0012\u0006\u0010V\u001a\u00020\u0003\u0012\u0006\u0010W\u001a\u00020\u0003\u0012\u0006\u0010X\u001a\u00020\u0003\u0012\u0006\u0010Y\u001a\u00020\u0003\u0012\u0006\u0010Z\u001a\u00020\u0003¢\u0006\u0002\u0010[R\u0011\u00100\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\\\u0010]R\u0011\u00101\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b^\u0010]R\u0011\u0010,\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b_\u0010]R\u0011\u0010(\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b`\u0010]R\u0011\u0010'\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\ba\u0010]R\u0011\u0010+\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bb\u0010]R\u0011\u0010*\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bc\u0010]R\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bd\u0010]R\u0011\u0010T\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\be\u0010]R\u0011\u0010\u001b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bf\u0010]R\u0011\u00106\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bg\u0010]R\u0011\u00109\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bh\u0010]R\u0011\u0010/\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bi\u0010]R\u0011\u00105\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bj\u0010]R\u0011\u00107\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bk\u0010]R\u0011\u0010M\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bl\u0010]R\u0011\u0010\u001e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bm\u0010]R\u0011\u0010\u001f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bn\u0010]R\u0011\u0010U\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bo\u0010]R\u0011\u0010\u0018\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bp\u0010]R\u0011\u0010)\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bq\u0010]R\u0011\u00102\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\br\u0010]R\u0011\u0010.\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bs\u0010]R\u0011\u0010-\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bt\u0010]R\u0011\u0010N\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bu\u0010]R\u0011\u0010\u001a\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bv\u0010]R\u0011\u0010?\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bw\u0010]R\u0011\u0010@\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bx\u0010]R\u0011\u0010>\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\by\u0010]R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bz\u0010]R\u0011\u0010B\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b{\u0010]R\u0011\u0010X\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b|\u0010]R\u0011\u0010Z\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b}\u0010]R\u0011\u0010Y\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b~\u0010]R\u0011\u0010V\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u007f\u0010]R\u0012\u0010\u0005\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0080\u0001\u0010]R\u0012\u0010\u001c\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0081\u0001\u0010]R\u0012\u0010\u0017\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0082\u0001\u0010]R\u0012\u0010\u0006\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0083\u0001\u0010]R\u0012\u0010S\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0084\u0001\u0010]R\u0012\u0010\u0007\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0085\u0001\u0010]R\u0012\u0010\t\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0086\u0001\u0010]R\u0012\u0010R\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0087\u0001\u0010]R\u0012\u0010\n\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0088\u0001\u0010]R\u0012\u0010\r\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0089\u0001\u0010]R\u0012\u0010\u000e\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u008a\u0001\u0010]R\u0012\u0010#\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u008b\u0001\u0010]R\u0012\u0010\u0019\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u008c\u0001\u0010]R\u0012\u0010\u001d\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u008d\u0001\u0010]R\u0012\u0010\u0014\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u008e\u0001\u0010]R\u0012\u0010\u0013\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u008f\u0001\u0010]R\u0012\u0010C\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0090\u0001\u0010]R\u0012\u0010=\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0091\u0001\u0010]R\u0012\u0010%\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0092\u0001\u0010]R\u0012\u0010&\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0093\u0001\u0010]R\u0012\u0010$\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0094\u0001\u0010]R\u0012\u0010;\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0095\u0001\u0010]R\u0012\u0010F\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0096\u0001\u0010]R\u0012\u0010K\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0097\u0001\u0010]R\u0012\u0010G\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0098\u0001\u0010]R\u0012\u0010H\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0099\u0001\u0010]R\u0012\u0010D\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u009a\u0001\u0010]R\u0012\u0010E\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u009b\u0001\u0010]R\u0012\u0010L\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u009c\u0001\u0010]R\u0012\u0010I\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u009d\u0001\u0010]R\u0012\u0010J\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u009e\u0001\u0010]R\u0012\u0010 \u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u009f\u0001\u0010]R\u0012\u0010!\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b \u0001\u0010]R\u0012\u0010\b\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b¡\u0001\u0010]R\u0012\u0010<\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b¢\u0001\u0010]R\u0012\u0010\u0011\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b£\u0001\u0010]R\u0012\u0010\u0010\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b¤\u0001\u0010]R\u0012\u0010\u000f\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b¥\u0001\u0010]R\u0012\u00108\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b¦\u0001\u0010]R\u0012\u00104\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b§\u0001\u0010]R\u0012\u00103\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b¨\u0001\u0010]R\u0012\u0010:\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b©\u0001\u0010]R\u0012\u0010O\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\bª\u0001\u0010]R\u0012\u0010\u0004\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b«\u0001\u0010]R\u0012\u0010W\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b¬\u0001\u0010]R\u0012\u0010Q\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u00ad\u0001\u0010]R\u0012\u0010P\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b®\u0001\u0010]R\u0012\u0010\u0002\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b¯\u0001\u0010]R\u0012\u0010A\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b°\u0001\u0010]R\u0012\u0010\u000b\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b±\u0001\u0010]R\u0012\u0010\f\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b²\u0001\u0010]R\u0012\u0010\u0016\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b³\u0001\u0010]R\u0012\u0010\"\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b´\u0001\u0010]¨\u0006¶\u0001"}, d2 = {"Lcom/dino/prueba/DinoNetTexts;", "", "title", "", "sub", "intro", "myName", "nameHint", "save", "nameSaved", "nameShort", "visible", "visibleNote", "needName", "needVisible", "search", "scanning", "scanLeft", "found", "noneFound", "noWifi", "add", "waiting", "linkedOk", "denied", "noAnswer", "failed", "already", "linked", "noLinked", "confirmEach", "confirmNote", "remove", "removeSure", "yes", "no", "pairTitle", "pairBody", "pairHow", "acceptFree", "acceptAsk", "deny", "actionTitle", "actionBody", "accept", "doingTitle", "doingBody", "channel", "about", "aboutMore", "deviceId", "sendFile", "sendAi", "chat", "call", "chatHint", "send", "cancel", "sending", "receiving", "savedIn", "open", "fileFail", "fileCancel", "fileDone", "toName", "fromName", "ofSize", "recvFolder", "recvFolderNote", "recvChange", "recvDefault", "recvFail", "recvSaved", "recvUsual", "recvChosen", "recvPhone", "close", "doingWhat", "sentOk", "tabSearch", "tabLinked", "nameSavedAlert", "nameEdit", "allow", "connectedWho", "instructionLabel", "tabHistory", "historyEmpty", "historySent", "historyReceived", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAbout", "()Ljava/lang/String;", "getAboutMore", "getAccept", "getAcceptAsk", "getAcceptFree", "getActionBody", "getActionTitle", "getAdd", "getAllow", "getAlready", "getCall", "getCancel", "getChannel", "getChat", "getChatHint", "getClose", "getConfirmEach", "getConfirmNote", "getConnectedWho", "getDenied", "getDeny", "getDeviceId", "getDoingBody", "getDoingTitle", "getDoingWhat", "getFailed", "getFileCancel", "getFileDone", "getFileFail", "getFound", "getFromName", "getHistoryEmpty", "getHistoryReceived", "getHistorySent", "getInstructionLabel", "getIntro", "getLinked", "getLinkedOk", "getMyName", "getNameEdit", "getNameHint", "getNameSaved", "getNameSavedAlert", "getNameShort", "getNeedName", "getNeedVisible", "getNo", "getNoAnswer", "getNoLinked", "getNoWifi", "getNoneFound", "getOfSize", "getOpen", "getPairBody", "getPairHow", "getPairTitle", "getReceiving", "getRecvChange", "getRecvChosen", "getRecvDefault", "getRecvFail", "getRecvFolder", "getRecvFolderNote", "getRecvPhone", "getRecvSaved", "getRecvUsual", "getRemove", "getRemoveSure", "getSave", "getSavedIn", "getScanLeft", "getScanning", "getSearch", "getSend", "getSendAi", "getSendFile", "getSending", "getSentOk", "getSub", "getTabHistory", "getTabLinked", "getTabSearch", "getTitle", "getToName", "getVisible", "getVisibleNote", "getWaiting", "getYes", "Companion", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DinoNetTexts {
    public static final int $stable = 0;
    private final String about;
    private final String aboutMore;
    private final String accept;
    private final String acceptAsk;
    private final String acceptFree;
    private final String actionBody;
    private final String actionTitle;
    private final String add;
    private final String allow;
    private final String already;
    private final String call;
    private final String cancel;
    private final String channel;
    private final String chat;
    private final String chatHint;
    private final String close;
    private final String confirmEach;
    private final String confirmNote;
    private final String connectedWho;
    private final String denied;
    private final String deny;
    private final String deviceId;
    private final String doingBody;
    private final String doingTitle;
    private final String doingWhat;
    private final String failed;
    private final String fileCancel;
    private final String fileDone;
    private final String fileFail;
    private final String found;
    private final String fromName;
    private final String historyEmpty;
    private final String historyReceived;
    private final String historySent;
    private final String instructionLabel;
    private final String intro;
    private final String linked;
    private final String linkedOk;
    private final String myName;
    private final String nameEdit;
    private final String nameHint;
    private final String nameSaved;
    private final String nameSavedAlert;
    private final String nameShort;
    private final String needName;
    private final String needVisible;
    private final String no;
    private final String noAnswer;
    private final String noLinked;
    private final String noWifi;
    private final String noneFound;
    private final String ofSize;
    private final String open;
    private final String pairBody;
    private final String pairHow;
    private final String pairTitle;
    private final String receiving;
    private final String recvChange;
    private final String recvChosen;
    private final String recvDefault;
    private final String recvFail;
    private final String recvFolder;
    private final String recvFolderNote;
    private final String recvPhone;
    private final String recvSaved;
    private final String recvUsual;
    private final String remove;
    private final String removeSure;
    private final String save;
    private final String savedIn;
    private final String scanLeft;
    private final String scanning;
    private final String search;
    private final String send;
    private final String sendAi;
    private final String sendFile;
    private final String sending;
    private final String sentOk;
    private final String sub;
    private final String tabHistory;
    private final String tabLinked;
    private final String tabSearch;
    private final String title;
    private final String toName;
    private final String visible;
    private final String visibleNote;
    private final String waiting;
    private final String yes;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final DinoNetTexts es = new DinoNetTexts("Conexiones", "Encuentra y vincula otros Dinos en tu red", "Primero ponle un nombre a este dispositivo. Así te ven los otros Dinos.", "Nombre de este dispositivo", "Por ejemplo: Celular de Yesid", "Guardar", "Nombre guardado.", "El nombre necesita al menos 2 letras.", "Que otros Dinos me encuentren", "Si lo apagas, nadie te ve y tú tampoco puedes buscar.", "Primero guarda el nombre de este dispositivo.", "Prende «Que otros Dinos me encuentren» para poder buscar.", "Buscar", "Buscando otros Dinos…", "Quedan {n} s", "Encontrados", "No encontré otros Dinos. Revisa que el otro esté en la misma red, con su nombre guardado y la búsqueda prendida.", "Conéctate a una red WiFi para buscar.", "Agregar", "Esperando que {name} acepte…", "{name} quedó vinculado.", "{name} no aceptó la vinculación.", "{name} no contestó.", "No pude conectar con {name}.", "Vinculado", "Dinos vinculados", "Todavía no hay Dinos vinculados.", "Confirmar cada acción", "Si está prendido, te pregunto antes de cada acción que pida este Dino. Si está apagado, las hace sin preguntar.", "Quitar", "¿Quitar a {name}? Tendrán que vincularse otra vez.", "Sí", "No", "Un Dino se quiere conectar", "{name} ({device}, {os}) quiere vincularse con este Dino.", "Si aceptas, elige si sus acciones se hacen sin preguntar o si te confirmo cada una.", "Aceptar sin confirmar", "Aceptar y confirmar cada acción", "Denegar", "{name} quiere hacer algo", "{name} pide: {what}", "Aceptar", "{name} está ejecutando acciones", "{what}", "Conexiones", "Conexiones une este dispositivo con los demás teléfonos y computadores donde tienes Dino, siempre que estén en la misma red. Desde aquí le pides a tu Dino que haga algo en otro equipo, por ejemplo «en el Dino de la oficina abre el informe», y ese Dino lo hace con sus propias herramientas.", "Tú decides quién se conecta: cada vinculación se acepta en el otro equipo, y en cada Dino vinculado eliges si sus pedidos se hacen directo o si te pide permiso antes de cada acción. Nada sale de tu red.", "ID", "Mandar archivos", "Mandar una instrucción con IA", "Chat", "Llamada", "Escribe lo que quieres pedirle", "Enviar", "Cancelar", "Enviando {file} a {name}", "{name} te está enviando un archivo", "Se guardó en", "Abrir", "No se pudo enviar el archivo.", "Envío cancelado.", "Archivo enviado.", "Para {name}", "De {name}", "{done} de {total}", "Carpeta de los archivos que recibes", "Solo se usa cuando te mandan un archivo. Si te piden buscar algo en este equipo, se busca en cualquier carpeta.", "Cambiar carpeta", "Usar la de siempre", "No pude usar esa carpeta.", "Los archivos que recibas se guardarán ahí.", "La de siempre", "Carpeta elegida", "La que elige el teléfono", "Cerrar", "{name} está mandando una instrucción", "Listo.", "Buscar", "Vinculados", "Se guardó. Ahora puedes activar que encuentren tu dispositivo.", "Toca el nombre para editarlo.", "Permitir", "Se conectó {name}", "Instrucción", "Historial", "Todavía no hay peticiones.", "Enviado", "Recibido");
    private static final DinoNetTexts en = new DinoNetTexts("Connections", "Find and link other Dinos on your network", "First give this device a name. That is how other Dinos see you.", "Name of this device", "For example: Yesid's phone", "Save", "Name saved.", "The name needs at least 2 letters.", "Let other Dinos find me", "If you turn it off, nobody sees you and you cannot search either.", "First save the name of this device.", "Turn on \"Let other Dinos find me\" to search.", "Search", "Looking for other Dinos…", "{n} s left", "Found", "No other Dinos found. Check that the other one is on the same network, with its name saved and search turned on.", "Connect to a WiFi network to search.", "Add", "Waiting for {name} to accept…", "{name} is now linked.", "{name} did not accept the link.", "{name} did not answer.", "Could not connect to {name}.", "Linked", "Linked Dinos", "No linked Dinos yet.", "Confirm every action", "When on, I ask you before every action this Dino requests. When off, they run without asking.", "Remove", "Remove {name}? You will have to link again.", "Yes", "No", "A Dino wants to connect", "{name} ({device}, {os}) wants to link with this Dino.", "If you accept, choose whether its actions run without asking or I confirm each one with you.", "Accept without confirming", "Accept and confirm every action", "Deny", "{name} wants to do something", "{name} asks: {what}", "Accept", "{name} is running actions", "{what}", "Connections", "Connections links this device with the other phones and computers where you have Dino, as long as they are on the same network. From here you ask your Dino to do something on another device, for example \"on the office Dino, open the report\", and that Dino does it with its own tools.", "You decide who connects: every link is accepted on the other device, and for each linked Dino you choose whether its requests run directly or it asks your permission before every action. Nothing leaves your network.", "ID", "Send files", "Send an instruction with AI", "Chat", "Call", "Write what you want to ask", "Send", "Cancel", "Sending {file} to {name}", "{name} is sending you a file", "Saved in", "Open", "The file could not be sent.", "Send cancelled.", "File sent.", "To {name}", "From {name}", "{done} of {total}", "Folder for files you receive", "This is only used when someone sends you a file. If you are asked to search this device, the search can look in any folder.", "Change folder", "Use the usual folder", "I could not use that folder.", "Files you receive will be saved there.", "Usual folder", "Chosen folder", "The one the phone chooses", "Close", "{name} is sending an instruction", "Done.", "Search", "Linked", "Saved. Now you can turn on letting others find your device.", "Tap the name to edit it.", "Allow", "{name} connected", "Instruction", "History", "No requests yet.", "Sent", "Received");
    private static final DinoNetTexts hi = new DinoNetTexts("कनेक्शन", "अपने नेटवर्क पर दूसरे Dino खोजें और जोड़ें", "पहले इस डिवाइस को एक नाम दें। दूसरे Dino आपको इसी नाम से देखेंगे।", "इस डिवाइस का नाम", "जैसे: येसिद का फ़ोन", "सहेजें", "नाम सहेजा गया।", "नाम में कम से कम 2 अक्षर चाहिए।", "दूसरे Dino मुझे खोज सकें", "इसे बंद करने पर कोई आपको नहीं देखेगा और आप भी खोज नहीं पाएँगे।", "पहले इस डिवाइस का नाम सहेजें।", "खोजने के लिए «दूसरे Dino मुझे खोज सकें» चालू करें।", "खोजें", "दूसरे Dino खोजे जा रहे हैं…", "{n} सेकंड बाकी", "मिले", "कोई दूसरा Dino नहीं मिला। देखें कि दूसरा उसी नेटवर्क पर हो, उसका नाम सहेजा हो और खोज चालू हो।", "खोजने के लिए WiFi नेटवर्क से जुड़ें।", "जोड़ें", "{name} की स्वीकृति का इंतज़ार…", "{name} जुड़ गया।", "{name} ने जुड़ना स्वीकार नहीं किया।", "{name} ने जवाब नहीं दिया।", "{name} से जुड़ नहीं सका।", "जुड़ा हुआ", "जुड़े हुए Dino", "अभी कोई Dino जुड़ा नहीं है।", "हर काम की पुष्टि करें", "चालू होने पर यह Dino जो भी काम माँगे, पहले आपसे पूछूँगा। बंद होने पर बिना पूछे करेगा।", "हटाएँ", "{name} को हटाएँ? फिर से जोड़ना पड़ेगा।", "हाँ", "नहीं", "एक Dino जुड़ना चाहता है", "{name} ({device}, {os}) इस Dino से जुड़ना चाहता है।", "स्वीकार करने पर चुनें कि उसके काम बिना पूछे हों या हर काम की पुष्टि आपसे लूँ।", "बिना पुष्टि स्वीकार करें", "स्वीकार करें और हर काम की पुष्टि लें", "मना करें", "{name} कुछ करना चाहता है", "{name} माँगता है: {what}", "स्वीकार करें", "{name} काम कर रहा है", "{what}", "कनेक्शन", "कनेक्शन इस डिवाइस को उन दूसरे फ़ोन और कंप्यूटर से जोड़ता है जहाँ आपका Dino है, बशर्ते वे एक ही नेटवर्क पर हों। यहाँ से आप अपने Dino से किसी दूसरे डिवाइस पर कुछ करने को कह सकते हैं, जैसे «ऑफ़िस वाले Dino में रिपोर्ट खोलो», और वह Dino अपने औज़ारों से उसे करता है।", "कौन जुड़े, यह आप तय करते हैं: हर जुड़ाव दूसरे डिवाइस पर स्वीकार होता है, और हर जुड़े Dino के लिए आप चुनते हैं कि उसके काम सीधे हों या हर काम से पहले आपसे पूछा जाए। कुछ भी आपके नेटवर्क से बाहर नहीं जाता।", "ID", "फ़ाइलें भेजें", "AI से निर्देश भेजें", "चैट", "कॉल", "जो माँगना है वह लिखें", "भेजें", "रद्द करें", "{name} को {file} भेजा जा रहा है", "{name} आपको एक फ़ाइल भेज रहा है", "यहाँ सहेजा गया", "खोलें", "फ़ाइल नहीं भेजी जा सकी।", "भेजना रद्द हुआ।", "फ़ाइल भेज दी गई।", "{name} के लिए", "{name} से", "{total} में से {done}", "मिलने वाली फ़ाइलों का फ़ोल्डर", "यह सिर्फ़ तब लगता है जब आपको फ़ाइल भेजी जाए। अगर इस डिवाइस पर कुछ खोजने को कहा जाए, तो खोज किसी भी फ़ोल्डर में हो सकती है।", "फ़ोल्डर बदलें", "हमेशा वाला फ़ोल्डर रखें", "वह फ़ोल्डर इस्तेमाल नहीं हो सका।", "जो फ़ाइलें मिलेंगी वे वहीं सहेजी जाएँगी।", "हमेशा वाला", "चुना हुआ फ़ोल्डर", "जो फ़ोन चुनता है", "बंद करें", "{name} एक निर्देश भेज रहा है", "हो गया।", "खोजें", "जुड़े हुए", "सहेज लिया गया। अब आप चालू कर सकते हैं कि आपका डिवाइस मिल सके।", "नाम बदलने के लिए उसे छुएँ।", "अनुमति दें", "{name} जुड़ा", "निर्देश", "इतिहास", "अभी कोई अनुरोध नहीं है।", "भेजा गया", "मिला");

    public DinoNetTexts(String title, String sub, String intro, String myName, String nameHint, String save, String nameSaved, String nameShort, String visible, String visibleNote, String needName, String needVisible, String search, String scanning, String scanLeft, String found, String noneFound, String noWifi, String add, String waiting, String linkedOk, String denied, String noAnswer, String failed, String already, String linked, String noLinked, String confirmEach, String confirmNote, String remove, String removeSure, String yes, String no, String pairTitle, String pairBody, String pairHow, String acceptFree, String acceptAsk, String deny, String actionTitle, String actionBody, String accept, String doingTitle, String doingBody, String channel, String about, String aboutMore, String deviceId, String sendFile, String sendAi, String chat, String call, String chatHint, String send, String cancel, String sending, String receiving, String savedIn, String open, String fileFail, String fileCancel, String fileDone, String toName, String fromName, String ofSize, String recvFolder, String recvFolderNote, String recvChange, String recvDefault, String recvFail, String recvSaved, String recvUsual, String recvChosen, String recvPhone, String close, String doingWhat, String sentOk, String tabSearch, String tabLinked, String nameSavedAlert, String nameEdit, String allow, String connectedWho, String instructionLabel, String tabHistory, String historyEmpty, String historySent, String historyReceived) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(sub, "sub");
        Intrinsics.checkNotNullParameter(intro, "intro");
        Intrinsics.checkNotNullParameter(myName, "myName");
        Intrinsics.checkNotNullParameter(nameHint, "nameHint");
        Intrinsics.checkNotNullParameter(save, "save");
        Intrinsics.checkNotNullParameter(nameSaved, "nameSaved");
        Intrinsics.checkNotNullParameter(nameShort, "nameShort");
        Intrinsics.checkNotNullParameter(visible, "visible");
        Intrinsics.checkNotNullParameter(visibleNote, "visibleNote");
        Intrinsics.checkNotNullParameter(needName, "needName");
        Intrinsics.checkNotNullParameter(needVisible, "needVisible");
        Intrinsics.checkNotNullParameter(search, "search");
        Intrinsics.checkNotNullParameter(scanning, "scanning");
        Intrinsics.checkNotNullParameter(scanLeft, "scanLeft");
        Intrinsics.checkNotNullParameter(found, "found");
        Intrinsics.checkNotNullParameter(noneFound, "noneFound");
        Intrinsics.checkNotNullParameter(noWifi, "noWifi");
        Intrinsics.checkNotNullParameter(add, "add");
        Intrinsics.checkNotNullParameter(waiting, "waiting");
        Intrinsics.checkNotNullParameter(linkedOk, "linkedOk");
        Intrinsics.checkNotNullParameter(denied, "denied");
        Intrinsics.checkNotNullParameter(noAnswer, "noAnswer");
        Intrinsics.checkNotNullParameter(failed, "failed");
        Intrinsics.checkNotNullParameter(already, "already");
        Intrinsics.checkNotNullParameter(linked, "linked");
        Intrinsics.checkNotNullParameter(noLinked, "noLinked");
        Intrinsics.checkNotNullParameter(confirmEach, "confirmEach");
        Intrinsics.checkNotNullParameter(confirmNote, "confirmNote");
        Intrinsics.checkNotNullParameter(remove, "remove");
        Intrinsics.checkNotNullParameter(removeSure, "removeSure");
        Intrinsics.checkNotNullParameter(yes, "yes");
        Intrinsics.checkNotNullParameter(no, "no");
        Intrinsics.checkNotNullParameter(pairTitle, "pairTitle");
        Intrinsics.checkNotNullParameter(pairBody, "pairBody");
        Intrinsics.checkNotNullParameter(pairHow, "pairHow");
        Intrinsics.checkNotNullParameter(acceptFree, "acceptFree");
        Intrinsics.checkNotNullParameter(acceptAsk, "acceptAsk");
        Intrinsics.checkNotNullParameter(deny, "deny");
        Intrinsics.checkNotNullParameter(actionTitle, "actionTitle");
        Intrinsics.checkNotNullParameter(actionBody, "actionBody");
        Intrinsics.checkNotNullParameter(accept, "accept");
        Intrinsics.checkNotNullParameter(doingTitle, "doingTitle");
        Intrinsics.checkNotNullParameter(doingBody, "doingBody");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(about, "about");
        Intrinsics.checkNotNullParameter(aboutMore, "aboutMore");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(sendFile, "sendFile");
        Intrinsics.checkNotNullParameter(sendAi, "sendAi");
        Intrinsics.checkNotNullParameter(chat, "chat");
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(chatHint, "chatHint");
        Intrinsics.checkNotNullParameter(send, "send");
        Intrinsics.checkNotNullParameter(cancel, "cancel");
        Intrinsics.checkNotNullParameter(sending, "sending");
        Intrinsics.checkNotNullParameter(receiving, "receiving");
        Intrinsics.checkNotNullParameter(savedIn, "savedIn");
        Intrinsics.checkNotNullParameter(open, "open");
        Intrinsics.checkNotNullParameter(fileFail, "fileFail");
        Intrinsics.checkNotNullParameter(fileCancel, "fileCancel");
        Intrinsics.checkNotNullParameter(fileDone, "fileDone");
        Intrinsics.checkNotNullParameter(toName, "toName");
        Intrinsics.checkNotNullParameter(fromName, "fromName");
        Intrinsics.checkNotNullParameter(ofSize, "ofSize");
        Intrinsics.checkNotNullParameter(recvFolder, "recvFolder");
        Intrinsics.checkNotNullParameter(recvFolderNote, "recvFolderNote");
        Intrinsics.checkNotNullParameter(recvChange, "recvChange");
        Intrinsics.checkNotNullParameter(recvDefault, "recvDefault");
        Intrinsics.checkNotNullParameter(recvFail, "recvFail");
        Intrinsics.checkNotNullParameter(recvSaved, "recvSaved");
        Intrinsics.checkNotNullParameter(recvUsual, "recvUsual");
        Intrinsics.checkNotNullParameter(recvChosen, "recvChosen");
        Intrinsics.checkNotNullParameter(recvPhone, "recvPhone");
        Intrinsics.checkNotNullParameter(close, "close");
        Intrinsics.checkNotNullParameter(doingWhat, "doingWhat");
        Intrinsics.checkNotNullParameter(sentOk, "sentOk");
        Intrinsics.checkNotNullParameter(tabSearch, "tabSearch");
        Intrinsics.checkNotNullParameter(tabLinked, "tabLinked");
        Intrinsics.checkNotNullParameter(nameSavedAlert, "nameSavedAlert");
        Intrinsics.checkNotNullParameter(nameEdit, "nameEdit");
        Intrinsics.checkNotNullParameter(allow, "allow");
        Intrinsics.checkNotNullParameter(connectedWho, "connectedWho");
        Intrinsics.checkNotNullParameter(instructionLabel, "instructionLabel");
        Intrinsics.checkNotNullParameter(tabHistory, "tabHistory");
        Intrinsics.checkNotNullParameter(historyEmpty, "historyEmpty");
        Intrinsics.checkNotNullParameter(historySent, "historySent");
        Intrinsics.checkNotNullParameter(historyReceived, "historyReceived");
        this.title = title;
        this.sub = sub;
        this.intro = intro;
        this.myName = myName;
        this.nameHint = nameHint;
        this.save = save;
        this.nameSaved = nameSaved;
        this.nameShort = nameShort;
        this.visible = visible;
        this.visibleNote = visibleNote;
        this.needName = needName;
        this.needVisible = needVisible;
        this.search = search;
        this.scanning = scanning;
        this.scanLeft = scanLeft;
        this.found = found;
        this.noneFound = noneFound;
        this.noWifi = noWifi;
        this.add = add;
        this.waiting = waiting;
        this.linkedOk = linkedOk;
        this.denied = denied;
        this.noAnswer = noAnswer;
        this.failed = failed;
        this.already = already;
        this.linked = linked;
        this.noLinked = noLinked;
        this.confirmEach = confirmEach;
        this.confirmNote = confirmNote;
        this.remove = remove;
        this.removeSure = removeSure;
        this.yes = yes;
        this.no = no;
        this.pairTitle = pairTitle;
        this.pairBody = pairBody;
        this.pairHow = pairHow;
        this.acceptFree = acceptFree;
        this.acceptAsk = acceptAsk;
        this.deny = deny;
        this.actionTitle = actionTitle;
        this.actionBody = actionBody;
        this.accept = accept;
        this.doingTitle = doingTitle;
        this.doingBody = doingBody;
        this.channel = channel;
        this.about = about;
        this.aboutMore = aboutMore;
        this.deviceId = deviceId;
        this.sendFile = sendFile;
        this.sendAi = sendAi;
        this.chat = chat;
        this.call = call;
        this.chatHint = chatHint;
        this.send = send;
        this.cancel = cancel;
        this.sending = sending;
        this.receiving = receiving;
        this.savedIn = savedIn;
        this.open = open;
        this.fileFail = fileFail;
        this.fileCancel = fileCancel;
        this.fileDone = fileDone;
        this.toName = toName;
        this.fromName = fromName;
        this.ofSize = ofSize;
        this.recvFolder = recvFolder;
        this.recvFolderNote = recvFolderNote;
        this.recvChange = recvChange;
        this.recvDefault = recvDefault;
        this.recvFail = recvFail;
        this.recvSaved = recvSaved;
        this.recvUsual = recvUsual;
        this.recvChosen = recvChosen;
        this.recvPhone = recvPhone;
        this.close = close;
        this.doingWhat = doingWhat;
        this.sentOk = sentOk;
        this.tabSearch = tabSearch;
        this.tabLinked = tabLinked;
        this.nameSavedAlert = nameSavedAlert;
        this.nameEdit = nameEdit;
        this.allow = allow;
        this.connectedWho = connectedWho;
        this.instructionLabel = instructionLabel;
        this.tabHistory = tabHistory;
        this.historyEmpty = historyEmpty;
        this.historySent = historySent;
        this.historyReceived = historyReceived;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getSub() {
        return this.sub;
    }

    public final String getIntro() {
        return this.intro;
    }

    public final String getMyName() {
        return this.myName;
    }

    public final String getNameHint() {
        return this.nameHint;
    }

    public final String getSave() {
        return this.save;
    }

    public final String getNameSaved() {
        return this.nameSaved;
    }

    public final String getNameShort() {
        return this.nameShort;
    }

    public final String getVisible() {
        return this.visible;
    }

    public final String getVisibleNote() {
        return this.visibleNote;
    }

    public final String getNeedName() {
        return this.needName;
    }

    public final String getNeedVisible() {
        return this.needVisible;
    }

    public final String getSearch() {
        return this.search;
    }

    public final String getScanning() {
        return this.scanning;
    }

    public final String getScanLeft() {
        return this.scanLeft;
    }

    public final String getFound() {
        return this.found;
    }

    public final String getNoneFound() {
        return this.noneFound;
    }

    public final String getNoWifi() {
        return this.noWifi;
    }

    public final String getAdd() {
        return this.add;
    }

    public final String getWaiting() {
        return this.waiting;
    }

    public final String getLinkedOk() {
        return this.linkedOk;
    }

    public final String getDenied() {
        return this.denied;
    }

    public final String getNoAnswer() {
        return this.noAnswer;
    }

    public final String getFailed() {
        return this.failed;
    }

    public final String getAlready() {
        return this.already;
    }

    public final String getLinked() {
        return this.linked;
    }

    public final String getNoLinked() {
        return this.noLinked;
    }

    public final String getConfirmEach() {
        return this.confirmEach;
    }

    public final String getConfirmNote() {
        return this.confirmNote;
    }

    public final String getRemove() {
        return this.remove;
    }

    public final String getRemoveSure() {
        return this.removeSure;
    }

    public final String getYes() {
        return this.yes;
    }

    public final String getNo() {
        return this.no;
    }

    public final String getPairTitle() {
        return this.pairTitle;
    }

    public final String getPairBody() {
        return this.pairBody;
    }

    public final String getPairHow() {
        return this.pairHow;
    }

    public final String getAcceptFree() {
        return this.acceptFree;
    }

    public final String getAcceptAsk() {
        return this.acceptAsk;
    }

    public final String getDeny() {
        return this.deny;
    }

    public final String getActionTitle() {
        return this.actionTitle;
    }

    public final String getActionBody() {
        return this.actionBody;
    }

    public final String getAccept() {
        return this.accept;
    }

    public final String getDoingTitle() {
        return this.doingTitle;
    }

    public final String getDoingBody() {
        return this.doingBody;
    }

    public final String getChannel() {
        return this.channel;
    }

    public final String getAbout() {
        return this.about;
    }

    public final String getAboutMore() {
        return this.aboutMore;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getSendFile() {
        return this.sendFile;
    }

    public final String getSendAi() {
        return this.sendAi;
    }

    public final String getChat() {
        return this.chat;
    }

    public final String getCall() {
        return this.call;
    }

    public final String getChatHint() {
        return this.chatHint;
    }

    public final String getSend() {
        return this.send;
    }

    public final String getCancel() {
        return this.cancel;
    }

    public final String getSending() {
        return this.sending;
    }

    public final String getReceiving() {
        return this.receiving;
    }

    public final String getSavedIn() {
        return this.savedIn;
    }

    public final String getOpen() {
        return this.open;
    }

    public final String getFileFail() {
        return this.fileFail;
    }

    public final String getFileCancel() {
        return this.fileCancel;
    }

    public final String getFileDone() {
        return this.fileDone;
    }

    public final String getToName() {
        return this.toName;
    }

    public final String getFromName() {
        return this.fromName;
    }

    public final String getOfSize() {
        return this.ofSize;
    }

    public final String getRecvFolder() {
        return this.recvFolder;
    }

    public final String getRecvFolderNote() {
        return this.recvFolderNote;
    }

    public final String getRecvChange() {
        return this.recvChange;
    }

    public final String getRecvDefault() {
        return this.recvDefault;
    }

    public final String getRecvFail() {
        return this.recvFail;
    }

    public final String getRecvSaved() {
        return this.recvSaved;
    }

    public final String getRecvUsual() {
        return this.recvUsual;
    }

    public final String getRecvChosen() {
        return this.recvChosen;
    }

    public final String getRecvPhone() {
        return this.recvPhone;
    }

    public final String getClose() {
        return this.close;
    }

    public final String getDoingWhat() {
        return this.doingWhat;
    }

    public final String getSentOk() {
        return this.sentOk;
    }

    public final String getTabSearch() {
        return this.tabSearch;
    }

    public final String getTabLinked() {
        return this.tabLinked;
    }

    public final String getNameSavedAlert() {
        return this.nameSavedAlert;
    }

    public final String getNameEdit() {
        return this.nameEdit;
    }

    public final String getAllow() {
        return this.allow;
    }

    public final String getConnectedWho() {
        return this.connectedWho;
    }

    public final String getInstructionLabel() {
        return this.instructionLabel;
    }

    public final String getTabHistory() {
        return this.tabHistory;
    }

    public final String getHistoryEmpty() {
        return this.historyEmpty;
    }

    public final String getHistorySent() {
        return this.historySent;
    }

    public final String getHistoryReceived() {
        return this.historyReceived;
    }

    /* JADX INFO: compiled from: DinoNetTexts.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/dino/prueba/DinoNetTexts$Companion;", "", "()V", "en", "Lcom/dino/prueba/DinoNetTexts;", "es", "hi", "of", "lang", "", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final DinoNetTexts of(String lang) {
            Intrinsics.checkNotNullParameter(lang, "lang");
            String strAsLang = Texts.INSTANCE.asLang(lang);
            if (Intrinsics.areEqual(strAsLang, "en")) {
                return DinoNetTexts.en;
            }
            return Intrinsics.areEqual(strAsLang, "hi") ? DinoNetTexts.hi : DinoNetTexts.es;
        }
    }
}
