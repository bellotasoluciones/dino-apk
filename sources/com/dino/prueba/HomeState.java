package com.dino.prueba;

import androidx.compose.runtime.LongState;
import androidx.compose.runtime.MutableLongState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotLongStateKt;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0014\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b \n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b:\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b:\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u0007\u0010\u00ad\u0002\u001a\u00020UR+\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R+\u0010\u0015\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0016\u0010\u0010\"\u0004\b\u0017\u0010\u0012R+\u0010\u0019\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u0014\u001a\u0004\b\u001a\u0010\u0010\"\u0004\b\u001b\u0010\u0012R+\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\f\u001a\u00020\u001d8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b#\u0010\u0014\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R+\u0010%\u001a\u00020$2\u0006\u0010\f\u001a\u00020$8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b*\u0010\u0014\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R+\u0010+\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00078F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b0\u0010\u0014\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R+\u00101\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00078F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b4\u0010\u0014\u001a\u0004\b2\u0010-\"\u0004\b3\u0010/R+\u00105\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b8\u0010\u0014\u001a\u0004\b6\u0010\u0010\"\u0004\b7\u0010\u0012R+\u00109\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b<\u0010\u0014\u001a\u0004\b:\u0010\u0010\"\u0004\b;\u0010\u0012R+\u0010=\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00078F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b@\u0010\u0014\u001a\u0004\b>\u0010-\"\u0004\b?\u0010/R+\u0010A\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00078F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bD\u0010\u0014\u001a\u0004\bB\u0010-\"\u0004\bC\u0010/R7\u0010G\u001a\b\u0012\u0004\u0012\u00020F0E2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020F0E8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bL\u0010\u0014\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR+\u0010M\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bP\u0010\u0014\u001a\u0004\bN\u0010\u0010\"\u0004\bO\u0010\u0012R+\u0010Q\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bT\u0010\u0014\u001a\u0004\bR\u0010\u0010\"\u0004\bS\u0010\u0012R+\u0010V\u001a\u00020U2\u0006\u0010\f\u001a\u00020U8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR+\u0010]\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00078F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b`\u0010\u0014\u001a\u0004\b^\u0010-\"\u0004\b_\u0010/R+\u0010a\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bd\u0010\u0014\u001a\u0004\bb\u0010\u0010\"\u0004\bc\u0010\u0012R7\u0010f\u001a\b\u0012\u0004\u0012\u00020e0E2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020e0E8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bi\u0010\u0014\u001a\u0004\bg\u0010I\"\u0004\bh\u0010KR+\u0010j\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bm\u0010\u0014\u001a\u0004\bk\u0010\u0010\"\u0004\bl\u0010\u0012R+\u0010n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00078F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bq\u0010\u0014\u001a\u0004\bo\u0010-\"\u0004\bp\u0010/R+\u0010r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00078F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bu\u0010\u0014\u001a\u0004\bs\u0010-\"\u0004\bt\u0010/R+\u0010v\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b{\u0010\u0014\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR+\u0010|\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00078F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u007f\u0010\u0014\u001a\u0004\b}\u0010-\"\u0004\b~\u0010/R\u001c\u0010\u0080\u0001\u001a\n\u0012\u0005\u0012\u00030\u0082\u00010\u0081\u0001¢\u0006\n\n\u0000\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001R1\u0010\u0085\u0001\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n8F@FX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\b\u008a\u0001\u0010\u0014\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001\"\u0006\b\u0088\u0001\u0010\u0089\u0001R/\u0010\u008b\u0001\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u008e\u0001\u0010\u0014\u001a\u0005\b\u008c\u0001\u0010\u0010\"\u0005\b\u008d\u0001\u0010\u0012R1\u0010\u008f\u0001\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00038F@FX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\b\u0094\u0001\u0010\u0014\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001R/\u0010\u0095\u0001\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u0098\u0001\u0010\u0014\u001a\u0005\b\u0096\u0001\u0010\u0010\"\u0005\b\u0097\u0001\u0010\u0012R/\u0010\u0099\u0001\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u009c\u0001\u0010\u0014\u001a\u0005\b\u009a\u0001\u0010\u0010\"\u0005\b\u009b\u0001\u0010\u0012R/\u0010\u009d\u0001\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b \u0001\u0010\u0014\u001a\u0005\b\u009e\u0001\u0010\u0010\"\u0005\b\u009f\u0001\u0010\u0012R/\u0010¡\u0001\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b¤\u0001\u0010\u0014\u001a\u0005\b¢\u0001\u0010\u0010\"\u0005\b£\u0001\u0010\u0012R/\u0010¥\u0001\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b¨\u0001\u0010\u0014\u001a\u0005\b¦\u0001\u0010\u0010\"\u0005\b§\u0001\u0010\u0012R/\u0010©\u0001\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00078F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b¬\u0001\u0010\u0014\u001a\u0005\bª\u0001\u0010-\"\u0005\b«\u0001\u0010/R/\u0010\u00ad\u0001\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b°\u0001\u0010\u0014\u001a\u0005\b®\u0001\u0010\u0010\"\u0005\b¯\u0001\u0010\u0012R/\u0010±\u0001\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00078F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b´\u0001\u0010\u0014\u001a\u0005\b²\u0001\u0010-\"\u0005\b³\u0001\u0010/R/\u0010µ\u0001\u001a\u00020U2\u0006\u0010\f\u001a\u00020U8F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b¸\u0001\u0010\\\u001a\u0005\b¶\u0001\u0010X\"\u0005\b·\u0001\u0010ZR/\u0010¹\u0001\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b¼\u0001\u0010\u0014\u001a\u0005\bº\u0001\u0010\u0010\"\u0005\b»\u0001\u0010\u0012R=\u0010¾\u0001\u001a\t\u0012\u0005\u0012\u00030½\u00010E2\r\u0010\f\u001a\t\u0012\u0005\u0012\u00030½\u00010E8F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\bÁ\u0001\u0010\u0014\u001a\u0005\b¿\u0001\u0010I\"\u0005\bÀ\u0001\u0010KR/\u0010Â\u0001\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\bÅ\u0001\u0010\u0014\u001a\u0005\bÃ\u0001\u0010\u0010\"\u0005\bÄ\u0001\u0010\u0012R3\u0010Ç\u0001\u001a\u00030Æ\u00012\u0007\u0010\f\u001a\u00030Æ\u00018F@FX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\bÌ\u0001\u0010\u0014\u001a\u0006\bÈ\u0001\u0010É\u0001\"\u0006\bÊ\u0001\u0010Ë\u0001R3\u0010Î\u0001\u001a\u00030Í\u00012\u0007\u0010\f\u001a\u00030Í\u00018F@FX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\bÓ\u0001\u0010\u0014\u001a\u0006\bÏ\u0001\u0010Ð\u0001\"\u0006\bÑ\u0001\u0010Ò\u0001R/\u0010Ô\u0001\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b×\u0001\u0010\u0014\u001a\u0005\bÕ\u0001\u0010\u0010\"\u0005\bÖ\u0001\u0010\u0012R7\u0010Ù\u0001\u001a\u0005\u0018\u00010Ø\u00012\t\u0010\f\u001a\u0005\u0018\u00010Ø\u00018F@FX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\bÞ\u0001\u0010\u0014\u001a\u0006\bÚ\u0001\u0010Û\u0001\"\u0006\bÜ\u0001\u0010Ý\u0001R/\u0010ß\u0001\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\bâ\u0001\u0010\u0014\u001a\u0005\bà\u0001\u0010\u0010\"\u0005\bá\u0001\u0010\u0012R3\u0010ã\u0001\u001a\u00030Æ\u00012\u0007\u0010\f\u001a\u00030Æ\u00018F@FX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\bæ\u0001\u0010\u0014\u001a\u0006\bä\u0001\u0010É\u0001\"\u0006\bå\u0001\u0010Ë\u0001R=\u0010ç\u0001\u001a\t\u0012\u0005\u0012\u00030½\u00010E2\r\u0010\f\u001a\t\u0012\u0005\u0012\u00030½\u00010E8F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\bê\u0001\u0010\u0014\u001a\u0005\bè\u0001\u0010I\"\u0005\bé\u0001\u0010KR/\u0010ë\u0001\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\bî\u0001\u0010\u0014\u001a\u0005\bì\u0001\u0010\u0010\"\u0005\bí\u0001\u0010\u0012R/\u0010ï\u0001\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00078F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\bò\u0001\u0010\u0014\u001a\u0005\bð\u0001\u0010-\"\u0005\bñ\u0001\u0010/R/\u0010ó\u0001\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\bö\u0001\u0010\u0014\u001a\u0005\bô\u0001\u0010\u0010\"\u0005\bõ\u0001\u0010\u0012R/\u0010÷\u0001\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\bú\u0001\u0010\u0014\u001a\u0005\bø\u0001\u0010\u0010\"\u0005\bù\u0001\u0010\u0012R/\u0010û\u0001\u001a\u00020U2\u0006\u0010\f\u001a\u00020U8B@BX\u0082\u008e\u0002¢\u0006\u0015\n\u0005\bþ\u0001\u0010\\\u001a\u0005\bü\u0001\u0010X\"\u0005\bý\u0001\u0010ZR/\u0010ÿ\u0001\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u0082\u0002\u0010\u0014\u001a\u0005\b\u0080\u0002\u0010\u0010\"\u0005\b\u0081\u0002\u0010\u0012R/\u0010\u0083\u0002\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u0086\u0002\u0010\u0014\u001a\u0005\b\u0084\u0002\u0010\u0010\"\u0005\b\u0085\u0002\u0010\u0012R/\u0010\u0087\u0002\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00078F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u008a\u0002\u0010\u0014\u001a\u0005\b\u0088\u0002\u0010-\"\u0005\b\u0089\u0002\u0010/R/\u0010\u008b\u0002\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u008e\u0002\u0010\u0014\u001a\u0005\b\u008c\u0002\u0010\u0010\"\u0005\b\u008d\u0002\u0010\u0012R/\u0010\u008f\u0002\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u0092\u0002\u0010\u0014\u001a\u0005\b\u0090\u0002\u0010\u0010\"\u0005\b\u0091\u0002\u0010\u0012R3\u0010\u0094\u0002\u001a\u00030\u0093\u00022\u0007\u0010\f\u001a\u00030\u0093\u00028F@FX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\b\u0099\u0002\u0010\u0014\u001a\u0006\b\u0095\u0002\u0010\u0096\u0002\"\u0006\b\u0097\u0002\u0010\u0098\u0002R/\u0010\u009a\u0002\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00078F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u009d\u0002\u0010\u0014\u001a\u0005\b\u009b\u0002\u0010-\"\u0005\b\u009c\u0002\u0010/R3\u0010\u009f\u0002\u001a\u00030\u009e\u00022\u0007\u0010\f\u001a\u00030\u009e\u00028F@FX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\b¤\u0002\u0010\u0014\u001a\u0006\b \u0002\u0010¡\u0002\"\u0006\b¢\u0002\u0010£\u0002R/\u0010¥\u0002\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b¨\u0002\u0010\u0014\u001a\u0005\b¦\u0002\u0010\u0010\"\u0005\b§\u0002\u0010\u0012R/\u0010©\u0002\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b¬\u0002\u0010\u0014\u001a\u0005\bª\u0002\u0010\u0010\"\u0005\b«\u0002\u0010\u0012¨\u0006®\u0002"}, d2 = {"Lcom/dino/prueba/HomeState;", "", "initialMascot", "Lcom/dino/prueba/MascotKind;", "initialKeys", "Lcom/dino/prueba/UserStore$Keys;", "initialChat", "", "initialLang", "initialLook", "Lcom/dino/prueba/UserStore$Look;", "(Lcom/dino/prueba/MascotKind;Lcom/dino/prueba/UserStore$Keys;Ljava/lang/String;Ljava/lang/String;Lcom/dino/prueba/UserStore$Look;)V", "<set-?>", "", "atlasChecking", "getAtlasChecking", "()Z", "setAtlasChecking", "(Z)V", "atlasChecking$delegate", "Landroidx/compose/runtime/MutableState;", "batteryFree", "getBatteryFree", "setBatteryFree", "batteryFree$delegate", "busy", "getBusy", "setBusy", "busy$delegate", "", "callBars", "getCallBars", "()[F", "setCallBars", "([F)V", "callBars$delegate", "", "callLevel", "getCallLevel", "()F", "setCallLevel", "(F)V", "callLevel$delegate", "callTool", "getCallTool", "()Ljava/lang/String;", "setCallTool", "(Ljava/lang/String;)V", "callTool$delegate", "callWho", "getCallWho", "setCallWho", "callWho$delegate", "calling", "getCalling", "setCalling", "calling$delegate", "canInstallApps", "getCanInstallApps", "setCanInstallApps", "canInstallApps$delegate", "chatId", "getChatId", "setChatId", "chatId$delegate", "chatTitle", "getChatTitle", "setChatTitle", "chatTitle$delegate", "", "Lcom/dino/prueba/UserStore$ChatSummary;", "chats", "getChats", "()Ljava/util/List;", "setChats", "(Ljava/util/List;)V", "chats$delegate", "connecting", "getConnecting", "setConnecting", "connecting$delegate", "deskAssistant", "getDeskAssistant", "setDeskAssistant", "deskAssistant$delegate", "", "deskReturnAt", "getDeskReturnAt", "()J", "setDeskReturnAt", "(J)V", "deskReturnAt$delegate", "Landroidx/compose/runtime/MutableLongState;", "draft", "getDraft", "setDraft", "draft$delegate", "dskMode", "getDskMode", "setDskMode", "dskMode$delegate", "Lcom/dino/prueba/PendingFile;", "files", "getFiles", "setFiles", "files$delegate", "historyOpen", "getHistoryOpen", "setHistoryOpen", "historyOpen$delegate", "homeNote", "getHomeNote", "setHomeNote", "homeNote$delegate", "intelNote", "getIntelNote", "setIntelNote", "intelNote$delegate", "keys", "getKeys", "()Lcom/dino/prueba/UserStore$Keys;", "setKeys", "(Lcom/dino/prueba/UserStore$Keys;)V", "keys$delegate", "lang", "getLang", "setLang", "lang$delegate", "lines", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "Lcom/dino/prueba/ChatLine;", "getLines", "()Landroidx/compose/runtime/snapshots/SnapshotStateList;", "look", "getLook", "()Lcom/dino/prueba/UserStore$Look;", "setLook", "(Lcom/dino/prueba/UserStore$Look;)V", "look$delegate", "lowRam", "getLowRam", "setLowRam", "lowRam$delegate", "mascot", "getMascot", "()Lcom/dino/prueba/MascotKind;", "setMascot", "(Lcom/dino/prueba/MascotKind;)V", "mascot$delegate", "meetingLive", "getMeetingLive", "setMeetingLive", "meetingLive$delegate", "meetingOpen", "getMeetingOpen", "setMeetingOpen", "meetingOpen$delegate", "micMuted", "getMicMuted", "setMicMuted", "micMuted$delegate", "needWifi", "getNeedWifi", "setNeedWifi", "needWifi$delegate", "needsSetup", "getNeedsSetup", "setNeedsSetup", "needsSetup$delegate", "notesHighlight", "getNotesHighlight", "setNotesHighlight", "notesHighlight$delegate", "notesOpen", "getNotesOpen", "setNotesOpen", "notesOpen$delegate", "notesOrder", "getNotesOrder", "setNotesOrder", "notesOrder$delegate", "notesStamp", "getNotesStamp", "setNotesStamp", "notesStamp$delegate", "permCheck", "getPermCheck", "setPermCheck", "permCheck$delegate", "Lcom/dino/prueba/PermRow;", "permRows", "getPermRows", "setPermRows", "permRows$delegate", "phoneMismatch", "getPhoneMismatch", "setPhoneMismatch", "phoneMismatch$delegate", "Lcom/dino/prueba/Place;", "place", "getPlace", "()Lcom/dino/prueba/Place;", "setPlace", "(Lcom/dino/prueba/Place;)V", "place$delegate", "Lcom/dino/prueba/MascotPose;", "pose", "getPose", "()Lcom/dino/prueba/MascotPose;", "setPose", "(Lcom/dino/prueba/MascotPose;)V", "pose$delegate", "ramWarn", "getRamWarn", "setRamWarn", "ramWarn$delegate", "Lcom/dino/prueba/ReminderCard;", "reminder", "getReminder", "()Lcom/dino/prueba/ReminderCard;", "setReminder", "(Lcom/dino/prueba/ReminderCard;)V", "reminder$delegate", "reminderAnswered", "getReminderAnswered", "setReminderAnswered", "reminderAnswered$delegate", "returnPlace", "getReturnPlace", "setReturnPlace", "returnPlace$delegate", "rows", "getRows", "setRows", "rows$delegate", "saraBlocked", "getSaraBlocked", "setSaraBlocked", "saraBlocked$delegate", "saraFail", "getSaraFail", "setSaraFail", "saraFail$delegate", "saraListed", "getSaraListed", "setSaraListed", "saraListed$delegate", "saraLoading", "getSaraLoading", "setSaraLoading", "saraLoading$delegate", "seed", "getSeed", "setSeed", "seed$delegate", "showHelp", "getShowHelp", "setShowHelp", "showHelp$delegate", "showRestrictedHelp", "getShowRestrictedHelp", "setShowRestrictedHelp", "showRestrictedHelp$delegate", "storeFocus", "getStoreFocus", "setStoreFocus", "storeFocus$delegate", "updateBusy", "getUpdateBusy", "setUpdateBusy", "updateBusy$delegate", "updateError", "getUpdateError", "setUpdateError", "updateError$delegate", "Lcom/dino/prueba/UpdateView;", "updateInfo", "getUpdateInfo", "()Lcom/dino/prueba/UpdateView;", "setUpdateInfo", "(Lcom/dino/prueba/UpdateView;)V", "updateInfo$delegate", "updateMsg", "getUpdateMsg", "setUpdateMsg", "updateMsg$delegate", "", "updatePercent", "getUpdatePercent", "()I", "setUpdatePercent", "(I)V", "updatePercent$delegate", "updatePrompt", "getUpdatePrompt", "setUpdatePrompt", "updatePrompt$delegate", "updateRetry", "getUpdateRetry", "setUpdateRetry", "updateRetry$delegate", "nextId", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class HomeState {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: atlasChecking$delegate, reason: from kotlin metadata */
    private final MutableState atlasChecking;

    /* JADX INFO: renamed from: batteryFree$delegate, reason: from kotlin metadata */
    private final MutableState batteryFree;

    /* JADX INFO: renamed from: busy$delegate, reason: from kotlin metadata */
    private final MutableState busy;

    /* JADX INFO: renamed from: callBars$delegate, reason: from kotlin metadata */
    private final MutableState callBars;

    /* JADX INFO: renamed from: callLevel$delegate, reason: from kotlin metadata */
    private final MutableState callLevel;

    /* JADX INFO: renamed from: callTool$delegate, reason: from kotlin metadata */
    private final MutableState callTool;

    /* JADX INFO: renamed from: callWho$delegate, reason: from kotlin metadata */
    private final MutableState callWho;

    /* JADX INFO: renamed from: calling$delegate, reason: from kotlin metadata */
    private final MutableState calling;

    /* JADX INFO: renamed from: canInstallApps$delegate, reason: from kotlin metadata */
    private final MutableState canInstallApps;

    /* JADX INFO: renamed from: chatId$delegate, reason: from kotlin metadata */
    private final MutableState chatId;

    /* JADX INFO: renamed from: chatTitle$delegate, reason: from kotlin metadata */
    private final MutableState chatTitle;

    /* JADX INFO: renamed from: chats$delegate, reason: from kotlin metadata */
    private final MutableState chats;

    /* JADX INFO: renamed from: connecting$delegate, reason: from kotlin metadata */
    private final MutableState connecting;

    /* JADX INFO: renamed from: deskAssistant$delegate, reason: from kotlin metadata */
    private final MutableState deskAssistant;

    /* JADX INFO: renamed from: deskReturnAt$delegate, reason: from kotlin metadata */
    private final MutableLongState deskReturnAt;

    /* JADX INFO: renamed from: draft$delegate, reason: from kotlin metadata */
    private final MutableState draft;

    /* JADX INFO: renamed from: dskMode$delegate, reason: from kotlin metadata */
    private final MutableState dskMode;

    /* JADX INFO: renamed from: files$delegate, reason: from kotlin metadata */
    private final MutableState files;

    /* JADX INFO: renamed from: historyOpen$delegate, reason: from kotlin metadata */
    private final MutableState historyOpen;

    /* JADX INFO: renamed from: homeNote$delegate, reason: from kotlin metadata */
    private final MutableState homeNote;

    /* JADX INFO: renamed from: intelNote$delegate, reason: from kotlin metadata */
    private final MutableState intelNote;

    /* JADX INFO: renamed from: keys$delegate, reason: from kotlin metadata */
    private final MutableState keys;

    /* JADX INFO: renamed from: lang$delegate, reason: from kotlin metadata */
    private final MutableState lang;
    private final SnapshotStateList<ChatLine> lines;

    /* JADX INFO: renamed from: look$delegate, reason: from kotlin metadata */
    private final MutableState look;

    /* JADX INFO: renamed from: lowRam$delegate, reason: from kotlin metadata */
    private final MutableState lowRam;

    /* JADX INFO: renamed from: mascot$delegate, reason: from kotlin metadata */
    private final MutableState mascot;

    /* JADX INFO: renamed from: meetingLive$delegate, reason: from kotlin metadata */
    private final MutableState meetingLive;

    /* JADX INFO: renamed from: meetingOpen$delegate, reason: from kotlin metadata */
    private final MutableState meetingOpen;

    /* JADX INFO: renamed from: micMuted$delegate, reason: from kotlin metadata */
    private final MutableState micMuted;

    /* JADX INFO: renamed from: needWifi$delegate, reason: from kotlin metadata */
    private final MutableState needWifi;

    /* JADX INFO: renamed from: needsSetup$delegate, reason: from kotlin metadata */
    private final MutableState needsSetup;

    /* JADX INFO: renamed from: notesHighlight$delegate, reason: from kotlin metadata */
    private final MutableState notesHighlight;

    /* JADX INFO: renamed from: notesOpen$delegate, reason: from kotlin metadata */
    private final MutableState notesOpen;

    /* JADX INFO: renamed from: notesOrder$delegate, reason: from kotlin metadata */
    private final MutableState notesOrder;

    /* JADX INFO: renamed from: notesStamp$delegate, reason: from kotlin metadata */
    private final MutableLongState notesStamp;

    /* JADX INFO: renamed from: permCheck$delegate, reason: from kotlin metadata */
    private final MutableState permCheck;

    /* JADX INFO: renamed from: permRows$delegate, reason: from kotlin metadata */
    private final MutableState permRows;

    /* JADX INFO: renamed from: phoneMismatch$delegate, reason: from kotlin metadata */
    private final MutableState phoneMismatch;

    /* JADX INFO: renamed from: place$delegate, reason: from kotlin metadata */
    private final MutableState place;

    /* JADX INFO: renamed from: pose$delegate, reason: from kotlin metadata */
    private final MutableState pose;

    /* JADX INFO: renamed from: ramWarn$delegate, reason: from kotlin metadata */
    private final MutableState ramWarn;

    /* JADX INFO: renamed from: reminder$delegate, reason: from kotlin metadata */
    private final MutableState reminder;

    /* JADX INFO: renamed from: reminderAnswered$delegate, reason: from kotlin metadata */
    private final MutableState reminderAnswered;

    /* JADX INFO: renamed from: returnPlace$delegate, reason: from kotlin metadata */
    private final MutableState returnPlace;

    /* JADX INFO: renamed from: rows$delegate, reason: from kotlin metadata */
    private final MutableState rows;

    /* JADX INFO: renamed from: saraBlocked$delegate, reason: from kotlin metadata */
    private final MutableState saraBlocked;

    /* JADX INFO: renamed from: saraFail$delegate, reason: from kotlin metadata */
    private final MutableState saraFail;

    /* JADX INFO: renamed from: saraListed$delegate, reason: from kotlin metadata */
    private final MutableState saraListed;

    /* JADX INFO: renamed from: saraLoading$delegate, reason: from kotlin metadata */
    private final MutableState saraLoading;

    /* JADX INFO: renamed from: seed$delegate, reason: from kotlin metadata */
    private final MutableLongState seed;

    /* JADX INFO: renamed from: showHelp$delegate, reason: from kotlin metadata */
    private final MutableState showHelp;

    /* JADX INFO: renamed from: showRestrictedHelp$delegate, reason: from kotlin metadata */
    private final MutableState showRestrictedHelp;

    /* JADX INFO: renamed from: storeFocus$delegate, reason: from kotlin metadata */
    private final MutableState storeFocus;

    /* JADX INFO: renamed from: updateBusy$delegate, reason: from kotlin metadata */
    private final MutableState updateBusy;

    /* JADX INFO: renamed from: updateError$delegate, reason: from kotlin metadata */
    private final MutableState updateError;

    /* JADX INFO: renamed from: updateInfo$delegate, reason: from kotlin metadata */
    private final MutableState updateInfo;

    /* JADX INFO: renamed from: updateMsg$delegate, reason: from kotlin metadata */
    private final MutableState updateMsg;

    /* JADX INFO: renamed from: updatePercent$delegate, reason: from kotlin metadata */
    private final MutableState updatePercent;

    /* JADX INFO: renamed from: updatePrompt$delegate, reason: from kotlin metadata */
    private final MutableState updatePrompt;

    /* JADX INFO: renamed from: updateRetry$delegate, reason: from kotlin metadata */
    private final MutableState updateRetry;

    public HomeState(MascotKind initialMascot, UserStore.Keys initialKeys, String initialChat, String initialLang, UserStore.Look initialLook) {
        Intrinsics.checkNotNullParameter(initialMascot, "initialMascot");
        Intrinsics.checkNotNullParameter(initialKeys, "initialKeys");
        Intrinsics.checkNotNullParameter(initialChat, "initialChat");
        Intrinsics.checkNotNullParameter(initialLang, "initialLang");
        Intrinsics.checkNotNullParameter(initialLook, "initialLook");
        this.mascot = SnapshotStateKt.mutableStateOf$default(initialMascot, (SnapshotMutationPolicy) null, 2, (Object) null);
        this.pose = SnapshotStateKt.mutableStateOf$default(MascotPose.Idle, (SnapshotMutationPolicy) null, 2, (Object) null);
        this.place = SnapshotStateKt.mutableStateOf$default(Place.Home, (SnapshotMutationPolicy) null, 2, (Object) null);
        this.returnPlace = SnapshotStateKt.mutableStateOf$default(Place.Home, (SnapshotMutationPolicy) null, 2, (Object) null);
        this.calling = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
        this.connecting = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
        this.callWho = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
        float[] fArr = new float[24];
        for (int i = 0; i < 24; i++) {
            fArr[i] = 0.1f;
        }
        this.callBars = SnapshotStateKt.mutableStateOf$default(fArr, (SnapshotMutationPolicy) null, 2, (Object) null);
        this.callTool = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
        this.callLevel = SnapshotStateKt.mutableStateOf$default(Float.valueOf(0.0f), (SnapshotMutationPolicy) null, 2, (Object) null);
        this.micMuted = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
        this.homeNote = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
        this.historyOpen = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
        this.chats = SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), (SnapshotMutationPolicy) null, 2, (Object) null);
        this.chatId = SnapshotStateKt.mutableStateOf$default(initialChat, (SnapshotMutationPolicy) null, 2, (Object) null);
        this.chatTitle = SnapshotStateKt.mutableStateOf$default(Texts.INSTANCE.of(initialLang).getNewChat(), (SnapshotMutationPolicy) null, 2, (Object) null);
        this.lang = SnapshotStateKt.mutableStateOf$default(Texts.INSTANCE.asLang(initialLang), (SnapshotMutationPolicy) null, 2, (Object) null);
        this.keys = SnapshotStateKt.mutableStateOf$default(initialKeys, (SnapshotMutationPolicy) null, 2, (Object) null);
        this.look = SnapshotStateKt.mutableStateOf$default(initialLook, (SnapshotMutationPolicy) null, 2, (Object) null);
        this.intelNote = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
        this.rows = SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), (SnapshotMutationPolicy) null, 2, (Object) null);
        this.showHelp = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
        this.showRestrictedHelp = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
        this.draft = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
        this.files = SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), (SnapshotMutationPolicy) null, 2, (Object) null);
        this.busy = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
        this.updateInfo = SnapshotStateKt.mutableStateOf$default(new UpdateView(null, null, null, null, false, false, null, null, null, null, null, null, null, 8191, null), (SnapshotMutationPolicy) null, 2, (Object) null);
        this.updateBusy = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
        this.updateMsg = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
        this.updateError = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
        this.updatePercent = SnapshotStateKt.mutableStateOf$default(0, (SnapshotMutationPolicy) null, 2, (Object) null);
        this.canInstallApps = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
        this.needsSetup = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
        this.phoneMismatch = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
        this.updatePrompt = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
        this.updateRetry = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
        this.batteryFree = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
        this.permCheck = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
        this.permRows = SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), (SnapshotMutationPolicy) null, 2, (Object) null);
        this.notesOpen = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
        this.notesHighlight = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
        this.notesOrder = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
        this.notesStamp = SnapshotLongStateKt.mutableLongStateOf(0L);
        this.meetingOpen = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
        this.meetingLive = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
        this.reminder = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
        this.reminderAnswered = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
        this.saraListed = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
        this.saraLoading = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
        this.saraBlocked = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
        this.atlasChecking = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
        this.storeFocus = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
        this.saraFail = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
        this.dskMode = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
        this.deskAssistant = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
        this.lowRam = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
        this.ramWarn = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
        this.deskReturnAt = SnapshotLongStateKt.mutableLongStateOf(0L);
        this.needWifi = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
        this.lines = SnapshotStateKt.mutableStateListOf();
        this.seed = SnapshotLongStateKt.mutableLongStateOf(1L);
    }

    public final MascotKind getMascot() {
        State $this$getValue$iv = this.mascot;
        return (MascotKind) $this$getValue$iv.getValue();
    }

    public final void setMascot(MascotKind mascotKind) {
        Intrinsics.checkNotNullParameter(mascotKind, "<set-?>");
        MutableState $this$setValue$iv = this.mascot;
        $this$setValue$iv.setValue(mascotKind);
    }

    public final MascotPose getPose() {
        State $this$getValue$iv = this.pose;
        return (MascotPose) $this$getValue$iv.getValue();
    }

    public final void setPose(MascotPose mascotPose) {
        Intrinsics.checkNotNullParameter(mascotPose, "<set-?>");
        MutableState $this$setValue$iv = this.pose;
        $this$setValue$iv.setValue(mascotPose);
    }

    public final Place getPlace() {
        State $this$getValue$iv = this.place;
        return (Place) $this$getValue$iv.getValue();
    }

    public final void setPlace(Place place) {
        Intrinsics.checkNotNullParameter(place, "<set-?>");
        MutableState $this$setValue$iv = this.place;
        $this$setValue$iv.setValue(place);
    }

    public final Place getReturnPlace() {
        State $this$getValue$iv = this.returnPlace;
        return (Place) $this$getValue$iv.getValue();
    }

    public final void setReturnPlace(Place place) {
        Intrinsics.checkNotNullParameter(place, "<set-?>");
        MutableState $this$setValue$iv = this.returnPlace;
        $this$setValue$iv.setValue(place);
    }

    public final boolean getCalling() {
        State $this$getValue$iv = this.calling;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setCalling(boolean z) {
        MutableState $this$setValue$iv = this.calling;
        Object value$iv = Boolean.valueOf(z);
        $this$setValue$iv.setValue(value$iv);
    }

    public final boolean getConnecting() {
        State $this$getValue$iv = this.connecting;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setConnecting(boolean z) {
        MutableState $this$setValue$iv = this.connecting;
        Object value$iv = Boolean.valueOf(z);
        $this$setValue$iv.setValue(value$iv);
    }

    public final String getCallWho() {
        State $this$getValue$iv = this.callWho;
        return (String) $this$getValue$iv.getValue();
    }

    public final void setCallWho(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        MutableState $this$setValue$iv = this.callWho;
        $this$setValue$iv.setValue(str);
    }

    public final float[] getCallBars() {
        State $this$getValue$iv = this.callBars;
        return (float[]) $this$getValue$iv.getValue();
    }

    public final void setCallBars(float[] fArr) {
        Intrinsics.checkNotNullParameter(fArr, "<set-?>");
        MutableState $this$setValue$iv = this.callBars;
        $this$setValue$iv.setValue(fArr);
    }

    public final String getCallTool() {
        State $this$getValue$iv = this.callTool;
        return (String) $this$getValue$iv.getValue();
    }

    public final void setCallTool(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        MutableState $this$setValue$iv = this.callTool;
        $this$setValue$iv.setValue(str);
    }

    public final float getCallLevel() {
        State $this$getValue$iv = this.callLevel;
        return ((Number) $this$getValue$iv.getValue()).floatValue();
    }

    public final void setCallLevel(float f) {
        MutableState $this$setValue$iv = this.callLevel;
        Object value$iv = Float.valueOf(f);
        $this$setValue$iv.setValue(value$iv);
    }

    public final boolean getMicMuted() {
        State $this$getValue$iv = this.micMuted;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setMicMuted(boolean z) {
        MutableState $this$setValue$iv = this.micMuted;
        Object value$iv = Boolean.valueOf(z);
        $this$setValue$iv.setValue(value$iv);
    }

    public final String getHomeNote() {
        State $this$getValue$iv = this.homeNote;
        return (String) $this$getValue$iv.getValue();
    }

    public final void setHomeNote(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        MutableState $this$setValue$iv = this.homeNote;
        $this$setValue$iv.setValue(str);
    }

    public final boolean getHistoryOpen() {
        State $this$getValue$iv = this.historyOpen;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setHistoryOpen(boolean z) {
        MutableState $this$setValue$iv = this.historyOpen;
        Object value$iv = Boolean.valueOf(z);
        $this$setValue$iv.setValue(value$iv);
    }

    public final List<UserStore.ChatSummary> getChats() {
        State $this$getValue$iv = this.chats;
        return (List) $this$getValue$iv.getValue();
    }

    public final void setChats(List<UserStore.ChatSummary> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        MutableState $this$setValue$iv = this.chats;
        $this$setValue$iv.setValue(list);
    }

    public final String getChatId() {
        State $this$getValue$iv = this.chatId;
        return (String) $this$getValue$iv.getValue();
    }

    public final void setChatId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        MutableState $this$setValue$iv = this.chatId;
        $this$setValue$iv.setValue(str);
    }

    public final String getChatTitle() {
        State $this$getValue$iv = this.chatTitle;
        return (String) $this$getValue$iv.getValue();
    }

    public final void setChatTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        MutableState $this$setValue$iv = this.chatTitle;
        $this$setValue$iv.setValue(str);
    }

    public final String getLang() {
        State $this$getValue$iv = this.lang;
        return (String) $this$getValue$iv.getValue();
    }

    public final void setLang(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        MutableState $this$setValue$iv = this.lang;
        $this$setValue$iv.setValue(str);
    }

    public final UserStore.Keys getKeys() {
        State $this$getValue$iv = this.keys;
        return (UserStore.Keys) $this$getValue$iv.getValue();
    }

    public final void setKeys(UserStore.Keys keys) {
        Intrinsics.checkNotNullParameter(keys, "<set-?>");
        MutableState $this$setValue$iv = this.keys;
        $this$setValue$iv.setValue(keys);
    }

    public final UserStore.Look getLook() {
        State $this$getValue$iv = this.look;
        return (UserStore.Look) $this$getValue$iv.getValue();
    }

    public final void setLook(UserStore.Look look) {
        Intrinsics.checkNotNullParameter(look, "<set-?>");
        MutableState $this$setValue$iv = this.look;
        $this$setValue$iv.setValue(look);
    }

    public final String getIntelNote() {
        State $this$getValue$iv = this.intelNote;
        return (String) $this$getValue$iv.getValue();
    }

    public final void setIntelNote(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        MutableState $this$setValue$iv = this.intelNote;
        $this$setValue$iv.setValue(str);
    }

    public final List<PermRow> getRows() {
        State $this$getValue$iv = this.rows;
        return (List) $this$getValue$iv.getValue();
    }

    public final void setRows(List<PermRow> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        MutableState $this$setValue$iv = this.rows;
        $this$setValue$iv.setValue(list);
    }

    public final boolean getShowHelp() {
        State $this$getValue$iv = this.showHelp;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setShowHelp(boolean z) {
        MutableState $this$setValue$iv = this.showHelp;
        Object value$iv = Boolean.valueOf(z);
        $this$setValue$iv.setValue(value$iv);
    }

    public final boolean getShowRestrictedHelp() {
        State $this$getValue$iv = this.showRestrictedHelp;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setShowRestrictedHelp(boolean z) {
        MutableState $this$setValue$iv = this.showRestrictedHelp;
        Object value$iv = Boolean.valueOf(z);
        $this$setValue$iv.setValue(value$iv);
    }

    public final String getDraft() {
        State $this$getValue$iv = this.draft;
        return (String) $this$getValue$iv.getValue();
    }

    public final void setDraft(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        MutableState $this$setValue$iv = this.draft;
        $this$setValue$iv.setValue(str);
    }

    public final List<PendingFile> getFiles() {
        State $this$getValue$iv = this.files;
        return (List) $this$getValue$iv.getValue();
    }

    public final void setFiles(List<PendingFile> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        MutableState $this$setValue$iv = this.files;
        $this$setValue$iv.setValue(list);
    }

    public final boolean getBusy() {
        State $this$getValue$iv = this.busy;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setBusy(boolean z) {
        MutableState $this$setValue$iv = this.busy;
        Object value$iv = Boolean.valueOf(z);
        $this$setValue$iv.setValue(value$iv);
    }

    public final UpdateView getUpdateInfo() {
        State $this$getValue$iv = this.updateInfo;
        return (UpdateView) $this$getValue$iv.getValue();
    }

    public final void setUpdateInfo(UpdateView updateView) {
        Intrinsics.checkNotNullParameter(updateView, "<set-?>");
        MutableState $this$setValue$iv = this.updateInfo;
        $this$setValue$iv.setValue(updateView);
    }

    public final boolean getUpdateBusy() {
        State $this$getValue$iv = this.updateBusy;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setUpdateBusy(boolean z) {
        MutableState $this$setValue$iv = this.updateBusy;
        Object value$iv = Boolean.valueOf(z);
        $this$setValue$iv.setValue(value$iv);
    }

    public final String getUpdateMsg() {
        State $this$getValue$iv = this.updateMsg;
        return (String) $this$getValue$iv.getValue();
    }

    public final void setUpdateMsg(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        MutableState $this$setValue$iv = this.updateMsg;
        $this$setValue$iv.setValue(str);
    }

    public final boolean getUpdateError() {
        State $this$getValue$iv = this.updateError;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setUpdateError(boolean z) {
        MutableState $this$setValue$iv = this.updateError;
        Object value$iv = Boolean.valueOf(z);
        $this$setValue$iv.setValue(value$iv);
    }

    public final int getUpdatePercent() {
        State $this$getValue$iv = this.updatePercent;
        return ((Number) $this$getValue$iv.getValue()).intValue();
    }

    public final void setUpdatePercent(int i) {
        MutableState $this$setValue$iv = this.updatePercent;
        Object value$iv = Integer.valueOf(i);
        $this$setValue$iv.setValue(value$iv);
    }

    public final boolean getCanInstallApps() {
        State $this$getValue$iv = this.canInstallApps;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setCanInstallApps(boolean z) {
        MutableState $this$setValue$iv = this.canInstallApps;
        Object value$iv = Boolean.valueOf(z);
        $this$setValue$iv.setValue(value$iv);
    }

    public final boolean getNeedsSetup() {
        State $this$getValue$iv = this.needsSetup;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setNeedsSetup(boolean z) {
        MutableState $this$setValue$iv = this.needsSetup;
        Object value$iv = Boolean.valueOf(z);
        $this$setValue$iv.setValue(value$iv);
    }

    public final boolean getPhoneMismatch() {
        State $this$getValue$iv = this.phoneMismatch;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setPhoneMismatch(boolean z) {
        MutableState $this$setValue$iv = this.phoneMismatch;
        Object value$iv = Boolean.valueOf(z);
        $this$setValue$iv.setValue(value$iv);
    }

    public final boolean getUpdatePrompt() {
        State $this$getValue$iv = this.updatePrompt;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setUpdatePrompt(boolean z) {
        MutableState $this$setValue$iv = this.updatePrompt;
        Object value$iv = Boolean.valueOf(z);
        $this$setValue$iv.setValue(value$iv);
    }

    public final boolean getUpdateRetry() {
        State $this$getValue$iv = this.updateRetry;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setUpdateRetry(boolean z) {
        MutableState $this$setValue$iv = this.updateRetry;
        Object value$iv = Boolean.valueOf(z);
        $this$setValue$iv.setValue(value$iv);
    }

    public final boolean getBatteryFree() {
        State $this$getValue$iv = this.batteryFree;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setBatteryFree(boolean z) {
        MutableState $this$setValue$iv = this.batteryFree;
        Object value$iv = Boolean.valueOf(z);
        $this$setValue$iv.setValue(value$iv);
    }

    public final boolean getPermCheck() {
        State $this$getValue$iv = this.permCheck;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setPermCheck(boolean z) {
        MutableState $this$setValue$iv = this.permCheck;
        Object value$iv = Boolean.valueOf(z);
        $this$setValue$iv.setValue(value$iv);
    }

    public final List<PermRow> getPermRows() {
        State $this$getValue$iv = this.permRows;
        return (List) $this$getValue$iv.getValue();
    }

    public final void setPermRows(List<PermRow> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        MutableState $this$setValue$iv = this.permRows;
        $this$setValue$iv.setValue(list);
    }

    public final boolean getNotesOpen() {
        State $this$getValue$iv = this.notesOpen;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setNotesOpen(boolean z) {
        MutableState $this$setValue$iv = this.notesOpen;
        Object value$iv = Boolean.valueOf(z);
        $this$setValue$iv.setValue(value$iv);
    }

    public final String getNotesHighlight() {
        State $this$getValue$iv = this.notesHighlight;
        return (String) $this$getValue$iv.getValue();
    }

    public final void setNotesHighlight(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        MutableState $this$setValue$iv = this.notesHighlight;
        $this$setValue$iv.setValue(str);
    }

    public final String getNotesOrder() {
        State $this$getValue$iv = this.notesOrder;
        return (String) $this$getValue$iv.getValue();
    }

    public final void setNotesOrder(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        MutableState $this$setValue$iv = this.notesOrder;
        $this$setValue$iv.setValue(str);
    }

    public final long getNotesStamp() {
        LongState $this$getValue$iv = this.notesStamp;
        return $this$getValue$iv.getLongValue();
    }

    public final void setNotesStamp(long j) {
        MutableLongState $this$setValue$iv = this.notesStamp;
        $this$setValue$iv.setLongValue(j);
    }

    public final boolean getMeetingOpen() {
        State $this$getValue$iv = this.meetingOpen;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setMeetingOpen(boolean z) {
        MutableState $this$setValue$iv = this.meetingOpen;
        Object value$iv = Boolean.valueOf(z);
        $this$setValue$iv.setValue(value$iv);
    }

    public final boolean getMeetingLive() {
        State $this$getValue$iv = this.meetingLive;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setMeetingLive(boolean z) {
        MutableState $this$setValue$iv = this.meetingLive;
        Object value$iv = Boolean.valueOf(z);
        $this$setValue$iv.setValue(value$iv);
    }

    public final ReminderCard getReminder() {
        State $this$getValue$iv = this.reminder;
        return (ReminderCard) $this$getValue$iv.getValue();
    }

    public final void setReminder(ReminderCard reminderCard) {
        MutableState $this$setValue$iv = this.reminder;
        $this$setValue$iv.setValue(reminderCard);
    }

    public final boolean getReminderAnswered() {
        State $this$getValue$iv = this.reminderAnswered;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setReminderAnswered(boolean z) {
        MutableState $this$setValue$iv = this.reminderAnswered;
        Object value$iv = Boolean.valueOf(z);
        $this$setValue$iv.setValue(value$iv);
    }

    public final boolean getSaraListed() {
        State $this$getValue$iv = this.saraListed;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setSaraListed(boolean z) {
        MutableState $this$setValue$iv = this.saraListed;
        Object value$iv = Boolean.valueOf(z);
        $this$setValue$iv.setValue(value$iv);
    }

    public final boolean getSaraLoading() {
        State $this$getValue$iv = this.saraLoading;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setSaraLoading(boolean z) {
        MutableState $this$setValue$iv = this.saraLoading;
        Object value$iv = Boolean.valueOf(z);
        $this$setValue$iv.setValue(value$iv);
    }

    public final boolean getSaraBlocked() {
        State $this$getValue$iv = this.saraBlocked;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setSaraBlocked(boolean z) {
        MutableState $this$setValue$iv = this.saraBlocked;
        Object value$iv = Boolean.valueOf(z);
        $this$setValue$iv.setValue(value$iv);
    }

    public final boolean getAtlasChecking() {
        State $this$getValue$iv = this.atlasChecking;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setAtlasChecking(boolean z) {
        MutableState $this$setValue$iv = this.atlasChecking;
        Object value$iv = Boolean.valueOf(z);
        $this$setValue$iv.setValue(value$iv);
    }

    public final String getStoreFocus() {
        State $this$getValue$iv = this.storeFocus;
        return (String) $this$getValue$iv.getValue();
    }

    public final void setStoreFocus(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        MutableState $this$setValue$iv = this.storeFocus;
        $this$setValue$iv.setValue(str);
    }

    public final String getSaraFail() {
        State $this$getValue$iv = this.saraFail;
        return (String) $this$getValue$iv.getValue();
    }

    public final void setSaraFail(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        MutableState $this$setValue$iv = this.saraFail;
        $this$setValue$iv.setValue(str);
    }

    public final boolean getDskMode() {
        State $this$getValue$iv = this.dskMode;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setDskMode(boolean z) {
        MutableState $this$setValue$iv = this.dskMode;
        Object value$iv = Boolean.valueOf(z);
        $this$setValue$iv.setValue(value$iv);
    }

    public final boolean getDeskAssistant() {
        State $this$getValue$iv = this.deskAssistant;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setDeskAssistant(boolean z) {
        MutableState $this$setValue$iv = this.deskAssistant;
        Object value$iv = Boolean.valueOf(z);
        $this$setValue$iv.setValue(value$iv);
    }

    public final boolean getLowRam() {
        State $this$getValue$iv = this.lowRam;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setLowRam(boolean z) {
        MutableState $this$setValue$iv = this.lowRam;
        Object value$iv = Boolean.valueOf(z);
        $this$setValue$iv.setValue(value$iv);
    }

    public final boolean getRamWarn() {
        State $this$getValue$iv = this.ramWarn;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setRamWarn(boolean z) {
        MutableState $this$setValue$iv = this.ramWarn;
        Object value$iv = Boolean.valueOf(z);
        $this$setValue$iv.setValue(value$iv);
    }

    public final long getDeskReturnAt() {
        LongState $this$getValue$iv = this.deskReturnAt;
        return $this$getValue$iv.getLongValue();
    }

    public final void setDeskReturnAt(long j) {
        MutableLongState $this$setValue$iv = this.deskReturnAt;
        $this$setValue$iv.setLongValue(j);
    }

    public final boolean getNeedWifi() {
        State $this$getValue$iv = this.needWifi;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setNeedWifi(boolean z) {
        MutableState $this$setValue$iv = this.needWifi;
        Object value$iv = Boolean.valueOf(z);
        $this$setValue$iv.setValue(value$iv);
    }

    public final SnapshotStateList<ChatLine> getLines() {
        return this.lines;
    }

    private final long getSeed() {
        LongState $this$getValue$iv = this.seed;
        return $this$getValue$iv.getLongValue();
    }

    private final void setSeed(long j) {
        MutableLongState $this$setValue$iv = this.seed;
        $this$setValue$iv.setLongValue(j);
    }

    public final long nextId() {
        long seed = getSeed();
        setSeed(1 + seed);
        return seed;
    }
}
