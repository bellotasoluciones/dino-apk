package com.dino.prueba;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Strings.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000/\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0003\bä\u0001\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BÝ\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0003\u0012\u0006\u0010\u0017\u001a\u00020\u0003\u0012\u0006\u0010\u0018\u001a\u00020\u0003\u0012\u0006\u0010\u0019\u001a\u00020\u0003\u0012\u0006\u0010\u001a\u001a\u00020\u0003\u0012\u0006\u0010\u001b\u001a\u00020\u0003\u0012\u0006\u0010\u001c\u001a\u00020\u0003\u0012\u0006\u0010\u001d\u001a\u00020\u0003\u0012\u0006\u0010\u001e\u001a\u00020\u0003\u0012\u0006\u0010\u001f\u001a\u00020\u0003\u0012\u0006\u0010 \u001a\u00020\u0003\u0012\u0006\u0010!\u001a\u00020\u0003\u0012\u0006\u0010\"\u001a\u00020\u0003\u0012\u0006\u0010#\u001a\u00020\u0003\u0012\u0006\u0010$\u001a\u00020\u0003\u0012\u0006\u0010%\u001a\u00020\u0003\u0012\u0006\u0010&\u001a\u00020\u0003\u0012\u0006\u0010'\u001a\u00020\u0003\u0012\u0006\u0010(\u001a\u00020\u0003\u0012\u0006\u0010)\u001a\u00020\u0003\u0012\u0006\u0010*\u001a\u00020\u0003\u0012\u0006\u0010+\u001a\u00020\u0003\u0012\u0006\u0010,\u001a\u00020\u0003\u0012\u0006\u0010-\u001a\u00020\u0003\u0012\u0006\u0010.\u001a\u00020\u0003\u0012\u0006\u0010/\u001a\u00020\u0003\u0012\u0006\u00100\u001a\u00020\u0003\u0012\u0006\u00101\u001a\u00020\u0003\u0012\u0006\u00102\u001a\u00020\u0003\u0012\u0006\u00103\u001a\u00020\u0003\u0012\u0006\u00104\u001a\u00020\u0003\u0012\u0006\u00105\u001a\u00020\u0003\u0012\u0006\u00106\u001a\u00020\u0003\u0012\u0006\u00107\u001a\u00020\u0003\u0012\u0006\u00108\u001a\u00020\u0003\u0012\u0006\u00109\u001a\u00020\u0003\u0012\u0006\u0010:\u001a\u00020\u0003\u0012\u0006\u0010;\u001a\u00020\u0003\u0012\u0006\u0010<\u001a\u00020\u0003\u0012\u0006\u0010=\u001a\u00020\u0003\u0012\u0006\u0010>\u001a\u00020\u0003\u0012\u0006\u0010?\u001a\u00020\u0003\u0012\u0006\u0010@\u001a\u00020\u0003\u0012\u0006\u0010A\u001a\u00020\u0003\u0012\u0006\u0010B\u001a\u00020\u0003\u0012\u0006\u0010C\u001a\u00020\u0003\u0012\u0006\u0010D\u001a\u00020\u0003\u0012\u0006\u0010E\u001a\u00020\u0003\u0012\u0006\u0010F\u001a\u00020\u0003\u0012\u0006\u0010G\u001a\u00020\u0003\u0012\u0006\u0010H\u001a\u00020\u0003\u0012\u0006\u0010I\u001a\u00020\u0003\u0012\u0006\u0010J\u001a\u00020\u0003\u0012\u0006\u0010K\u001a\u00020\u0003\u0012\u0006\u0010L\u001a\u00020\u0003\u0012\u0006\u0010M\u001a\u00020\u0003¢\u0006\u0002\u0010NJ\n\u0010\u009b\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u009c\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u009d\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u009e\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u009f\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010 \u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010¡\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010¢\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010£\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010¤\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010¥\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010¦\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010§\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010¨\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010©\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010ª\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010«\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010¬\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u00ad\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010®\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010¯\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010°\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010±\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010²\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010³\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010´\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010µ\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010¶\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010·\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010¸\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010¹\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010º\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010»\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010¼\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010½\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010¾\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010¿\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010À\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010Á\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010Â\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010Ã\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010Ä\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010Å\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010Æ\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010Ç\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010È\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010É\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010Ê\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010Ë\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010Ì\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010Í\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010Î\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010Ï\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010Ð\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010Ñ\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010Ò\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010Ó\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010Ô\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010Õ\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010Ö\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010×\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010Ø\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010Ù\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010Ú\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010Û\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010Ü\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010Ý\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010Þ\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010ß\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010à\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010á\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010â\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010ã\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010ä\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010å\u0001\u001a\u00020\u0003HÆ\u0003Jø\u0005\u0010æ\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u001b\u001a\u00020\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u00032\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u00032\b\b\u0002\u0010\u001f\u001a\u00020\u00032\b\b\u0002\u0010 \u001a\u00020\u00032\b\b\u0002\u0010!\u001a\u00020\u00032\b\b\u0002\u0010\"\u001a\u00020\u00032\b\b\u0002\u0010#\u001a\u00020\u00032\b\b\u0002\u0010$\u001a\u00020\u00032\b\b\u0002\u0010%\u001a\u00020\u00032\b\b\u0002\u0010&\u001a\u00020\u00032\b\b\u0002\u0010'\u001a\u00020\u00032\b\b\u0002\u0010(\u001a\u00020\u00032\b\b\u0002\u0010)\u001a\u00020\u00032\b\b\u0002\u0010*\u001a\u00020\u00032\b\b\u0002\u0010+\u001a\u00020\u00032\b\b\u0002\u0010,\u001a\u00020\u00032\b\b\u0002\u0010-\u001a\u00020\u00032\b\b\u0002\u0010.\u001a\u00020\u00032\b\b\u0002\u0010/\u001a\u00020\u00032\b\b\u0002\u00100\u001a\u00020\u00032\b\b\u0002\u00101\u001a\u00020\u00032\b\b\u0002\u00102\u001a\u00020\u00032\b\b\u0002\u00103\u001a\u00020\u00032\b\b\u0002\u00104\u001a\u00020\u00032\b\b\u0002\u00105\u001a\u00020\u00032\b\b\u0002\u00106\u001a\u00020\u00032\b\b\u0002\u00107\u001a\u00020\u00032\b\b\u0002\u00108\u001a\u00020\u00032\b\b\u0002\u00109\u001a\u00020\u00032\b\b\u0002\u0010:\u001a\u00020\u00032\b\b\u0002\u0010;\u001a\u00020\u00032\b\b\u0002\u0010<\u001a\u00020\u00032\b\b\u0002\u0010=\u001a\u00020\u00032\b\b\u0002\u0010>\u001a\u00020\u00032\b\b\u0002\u0010?\u001a\u00020\u00032\b\b\u0002\u0010@\u001a\u00020\u00032\b\b\u0002\u0010A\u001a\u00020\u00032\b\b\u0002\u0010B\u001a\u00020\u00032\b\b\u0002\u0010C\u001a\u00020\u00032\b\b\u0002\u0010D\u001a\u00020\u00032\b\b\u0002\u0010E\u001a\u00020\u00032\b\b\u0002\u0010F\u001a\u00020\u00032\b\b\u0002\u0010G\u001a\u00020\u00032\b\b\u0002\u0010H\u001a\u00020\u00032\b\b\u0002\u0010I\u001a\u00020\u00032\b\b\u0002\u0010J\u001a\u00020\u00032\b\b\u0002\u0010K\u001a\u00020\u00032\b\b\u0002\u0010L\u001a\u00020\u00032\b\b\u0002\u0010M\u001a\u00020\u0003HÆ\u0001J\u0016\u0010ç\u0001\u001a\u00030è\u00012\t\u0010é\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003JF\u0010ê\u0001\u001a\u00020\u00032\u0007\u0010ë\u0001\u001a\u00020\u00032.\u0010ì\u0001\u001a\u0018\u0012\u0013\b\u0001\u0012\u000f\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030î\u00010í\u0001\"\u000f\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030î\u0001¢\u0006\u0003\u0010ï\u0001J\u000b\u0010ð\u0001\u001a\u00030ñ\u0001HÖ\u0001J\n\u0010ò\u0001\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bO\u0010PR\u0011\u0010/\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010PR\u0011\u0010\u001e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bR\u0010PR\u0011\u0010\u001d\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bS\u0010PR\u0011\u0010\"\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bT\u0010PR\u0011\u0010!\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bU\u0010PR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bV\u0010PR\u0011\u00107\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bW\u0010PR\u0011\u0010 \u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bX\u0010PR\u0011\u0010\u001a\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bY\u0010PR\u0011\u0010\u001b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010PR\u0011\u0010\u001c\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b[\u0010PR\u0011\u0010$\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\\\u0010PR\u0011\u0010'\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b]\u0010PR\u0011\u0010%\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b^\u0010PR\u0011\u0010\u0019\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b_\u0010PR\u0011\u0010#\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b`\u0010PR\u0011\u0010&\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\ba\u0010PR\u0011\u0010\u0018\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bb\u0010PR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bc\u0010PR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bd\u0010PR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\be\u0010PR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bf\u0010PR\u0011\u0010.\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bg\u0010PR\u0011\u0010+\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bh\u0010PR\u0011\u0010*\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bi\u0010PR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bj\u0010PR\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bk\u0010PR\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bl\u0010PR\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bm\u0010PR\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bn\u0010PR\u0011\u0010\u0016\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bo\u0010PR\u0011\u0010\u0017\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bp\u0010PR\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bq\u0010PR\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\br\u0010PR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bs\u0010PR\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bt\u0010PR\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bu\u0010PR\u0011\u0010)\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bv\u0010PR\u0011\u0010(\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bw\u0010PR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bx\u0010PR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\by\u0010PR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bz\u0010PR\u0011\u0010<\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b{\u0010PR\u0011\u0010C\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b|\u0010PR\u0011\u0010=\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b}\u0010PR\u0011\u0010A\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b~\u0010PR\u0011\u0010F\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u007f\u0010PR\u0012\u0010:\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0080\u0001\u0010PR\u0012\u0010@\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0081\u0001\u0010PR\u0012\u0010>\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0082\u0001\u0010PR\u0012\u0010?\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0083\u0001\u0010PR\u0012\u0010E\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0084\u0001\u0010PR\u0012\u0010D\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0085\u0001\u0010PR\u0012\u00109\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0086\u0001\u0010PR\u0012\u0010;\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0087\u0001\u0010PR\u0012\u0010B\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0088\u0001\u0010PR\u0012\u00108\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0089\u0001\u0010PR\u0012\u0010-\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u008a\u0001\u0010PR\u0012\u0010,\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u008b\u0001\u0010PR\u0012\u00102\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u008c\u0001\u0010PR\u0012\u00100\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u008d\u0001\u0010PR\u0012\u00103\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u008e\u0001\u0010PR\u0012\u00104\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u008f\u0001\u0010PR\u0012\u00105\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0090\u0001\u0010PR\u0012\u00101\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0091\u0001\u0010PR\u0012\u00106\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0092\u0001\u0010PR\u0012\u0010\u001f\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0093\u0001\u0010PR\u0012\u0010M\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0094\u0001\u0010PR\u0012\u0010I\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0095\u0001\u0010PR\u0012\u0010H\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0096\u0001\u0010PR\u0012\u0010G\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0097\u0001\u0010PR\u0012\u0010L\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0098\u0001\u0010PR\u0012\u0010K\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0099\u0001\u0010PR\u0012\u0010J\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u009a\u0001\u0010P¨\u0006ó\u0001"}, d2 = {"Lcom/dino/prueba/SetupCopy;", "", "progress", "", "back", "next", "finish", "langTitle", "langNote", "mascotTitle", "mascotNote", "providerTitle", "providerNote", "payUse", "payUseNote", "payTitle", "payBody", "payContact", "payStay", "payClose", "payWa", "payPoint1", "payPoint2", "payPoint3", "keysTitle", "keysNote", "keyGemini", "keyOpenai", "keyTutorial", "chatModel", "callModel", "show", "hide", "checking", "check", "keysOk", "keysEmpty", "keysInvalid", "keysQuota", "keysFail", "permTitle", "permNote", "mustTitle", "mustNote", "restTitle", "restNote", "mustBlock", "battery", "restrictedSettings", "restrictedWarn", "restrictedNote", "restrictedStep1", "restrictedStep2", "restrictedStep3", "screenRestricted", "grant", "regTitle", "regNote", "regName", "regPhone", "regEmail", "regHintTitle", "regNeedName", "regNeedPhone", "regNeedEmail", "regId", "regSending", "regFail", "regNoNet", "regNoId", "regInvalid", "termsTitle", "termsNote", "termsAccept", "welcomeTitle", "welcomeNote", "welcomeBody", "terms", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBack", "()Ljava/lang/String;", "getBattery", "getCallModel", "getChatModel", "getCheck", "getChecking", "getFinish", "getGrant", "getHide", "getKeyGemini", "getKeyOpenai", "getKeyTutorial", "getKeysEmpty", "getKeysFail", "getKeysInvalid", "getKeysNote", "getKeysOk", "getKeysQuota", "getKeysTitle", "getLangNote", "getLangTitle", "getMascotNote", "getMascotTitle", "getMustBlock", "getMustNote", "getMustTitle", "getNext", "getPayBody", "getPayClose", "getPayContact", "getPayPoint1", "getPayPoint2", "getPayPoint3", "getPayStay", "getPayTitle", "getPayUse", "getPayUseNote", "getPayWa", "getPermNote", "getPermTitle", "getProgress", "getProviderNote", "getProviderTitle", "getRegEmail", "getRegFail", "getRegHintTitle", "getRegId", "getRegInvalid", "getRegName", "getRegNeedEmail", "getRegNeedName", "getRegNeedPhone", "getRegNoId", "getRegNoNet", "getRegNote", "getRegPhone", "getRegSending", "getRegTitle", "getRestNote", "getRestTitle", "getRestrictedNote", "getRestrictedSettings", "getRestrictedStep1", "getRestrictedStep2", "getRestrictedStep3", "getRestrictedWarn", "getScreenRestricted", "getShow", "getTerms", "getTermsAccept", "getTermsNote", "getTermsTitle", "getWelcomeBody", "getWelcomeNote", "getWelcomeTitle", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component3", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "component39", "component4", "component40", "component41", "component42", "component43", "component44", "component45", "component46", "component47", "component48", "component49", "component5", "component50", "component51", "component52", "component53", "component54", "component55", "component56", "component57", "component58", "component59", "component6", "component60", "component61", "component62", "component63", "component64", "component65", "component66", "component67", "component68", "component69", "component7", "component70", "component71", "component72", "component73", "component74", "component75", "component8", "component9", "copy", "equals", "", "other", "fill", "template", "pairs", "", "Lkotlin/Pair;", "(Ljava/lang/String;[Lkotlin/Pair;)Ljava/lang/String;", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class SetupCopy {
    public static final int $stable = 0;
    private final String back;
    private final String battery;
    private final String callModel;
    private final String chatModel;
    private final String check;
    private final String checking;
    private final String finish;
    private final String grant;
    private final String hide;
    private final String keyGemini;
    private final String keyOpenai;
    private final String keyTutorial;
    private final String keysEmpty;
    private final String keysFail;
    private final String keysInvalid;
    private final String keysNote;
    private final String keysOk;
    private final String keysQuota;
    private final String keysTitle;
    private final String langNote;
    private final String langTitle;
    private final String mascotNote;
    private final String mascotTitle;
    private final String mustBlock;
    private final String mustNote;
    private final String mustTitle;
    private final String next;
    private final String payBody;
    private final String payClose;
    private final String payContact;
    private final String payPoint1;
    private final String payPoint2;
    private final String payPoint3;
    private final String payStay;
    private final String payTitle;
    private final String payUse;
    private final String payUseNote;
    private final String payWa;
    private final String permNote;
    private final String permTitle;
    private final String progress;
    private final String providerNote;
    private final String providerTitle;
    private final String regEmail;
    private final String regFail;
    private final String regHintTitle;
    private final String regId;
    private final String regInvalid;
    private final String regName;
    private final String regNeedEmail;
    private final String regNeedName;
    private final String regNeedPhone;
    private final String regNoId;
    private final String regNoNet;
    private final String regNote;
    private final String regPhone;
    private final String regSending;
    private final String regTitle;
    private final String restNote;
    private final String restTitle;
    private final String restrictedNote;
    private final String restrictedSettings;
    private final String restrictedStep1;
    private final String restrictedStep2;
    private final String restrictedStep3;
    private final String restrictedWarn;
    private final String screenRestricted;
    private final String show;
    private final String terms;
    private final String termsAccept;
    private final String termsNote;
    private final String termsTitle;
    private final String welcomeBody;
    private final String welcomeNote;
    private final String welcomeTitle;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProgress() {
        return this.progress;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getProviderNote() {
        return this.providerNote;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getPayUse() {
        return this.payUse;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getPayUseNote() {
        return this.payUseNote;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getPayTitle() {
        return this.payTitle;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getPayBody() {
        return this.payBody;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getPayContact() {
        return this.payContact;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getPayStay() {
        return this.payStay;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getPayClose() {
        return this.payClose;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getPayWa() {
        return this.payWa;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getPayPoint1() {
        return this.payPoint1;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBack() {
        return this.back;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getPayPoint2() {
        return this.payPoint2;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getPayPoint3() {
        return this.payPoint3;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getKeysTitle() {
        return this.keysTitle;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getKeysNote() {
        return this.keysNote;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getKeyGemini() {
        return this.keyGemini;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getKeyOpenai() {
        return this.keyOpenai;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getKeyTutorial() {
        return this.keyTutorial;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final String getChatModel() {
        return this.chatModel;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final String getCallModel() {
        return this.callModel;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final String getShow() {
        return this.show;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getNext() {
        return this.next;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final String getHide() {
        return this.hide;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final String getChecking() {
        return this.checking;
    }

    /* JADX INFO: renamed from: component32, reason: from getter */
    public final String getCheck() {
        return this.check;
    }

    /* JADX INFO: renamed from: component33, reason: from getter */
    public final String getKeysOk() {
        return this.keysOk;
    }

    /* JADX INFO: renamed from: component34, reason: from getter */
    public final String getKeysEmpty() {
        return this.keysEmpty;
    }

    /* JADX INFO: renamed from: component35, reason: from getter */
    public final String getKeysInvalid() {
        return this.keysInvalid;
    }

    /* JADX INFO: renamed from: component36, reason: from getter */
    public final String getKeysQuota() {
        return this.keysQuota;
    }

    /* JADX INFO: renamed from: component37, reason: from getter */
    public final String getKeysFail() {
        return this.keysFail;
    }

    /* JADX INFO: renamed from: component38, reason: from getter */
    public final String getPermTitle() {
        return this.permTitle;
    }

    /* JADX INFO: renamed from: component39, reason: from getter */
    public final String getPermNote() {
        return this.permNote;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFinish() {
        return this.finish;
    }

    /* JADX INFO: renamed from: component40, reason: from getter */
    public final String getMustTitle() {
        return this.mustTitle;
    }

    /* JADX INFO: renamed from: component41, reason: from getter */
    public final String getMustNote() {
        return this.mustNote;
    }

    /* JADX INFO: renamed from: component42, reason: from getter */
    public final String getRestTitle() {
        return this.restTitle;
    }

    /* JADX INFO: renamed from: component43, reason: from getter */
    public final String getRestNote() {
        return this.restNote;
    }

    /* JADX INFO: renamed from: component44, reason: from getter */
    public final String getMustBlock() {
        return this.mustBlock;
    }

    /* JADX INFO: renamed from: component45, reason: from getter */
    public final String getBattery() {
        return this.battery;
    }

    /* JADX INFO: renamed from: component46, reason: from getter */
    public final String getRestrictedSettings() {
        return this.restrictedSettings;
    }

    /* JADX INFO: renamed from: component47, reason: from getter */
    public final String getRestrictedWarn() {
        return this.restrictedWarn;
    }

    /* JADX INFO: renamed from: component48, reason: from getter */
    public final String getRestrictedNote() {
        return this.restrictedNote;
    }

    /* JADX INFO: renamed from: component49, reason: from getter */
    public final String getRestrictedStep1() {
        return this.restrictedStep1;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLangTitle() {
        return this.langTitle;
    }

    /* JADX INFO: renamed from: component50, reason: from getter */
    public final String getRestrictedStep2() {
        return this.restrictedStep2;
    }

    /* JADX INFO: renamed from: component51, reason: from getter */
    public final String getRestrictedStep3() {
        return this.restrictedStep3;
    }

    /* JADX INFO: renamed from: component52, reason: from getter */
    public final String getScreenRestricted() {
        return this.screenRestricted;
    }

    /* JADX INFO: renamed from: component53, reason: from getter */
    public final String getGrant() {
        return this.grant;
    }

    /* JADX INFO: renamed from: component54, reason: from getter */
    public final String getRegTitle() {
        return this.regTitle;
    }

    /* JADX INFO: renamed from: component55, reason: from getter */
    public final String getRegNote() {
        return this.regNote;
    }

    /* JADX INFO: renamed from: component56, reason: from getter */
    public final String getRegName() {
        return this.regName;
    }

    /* JADX INFO: renamed from: component57, reason: from getter */
    public final String getRegPhone() {
        return this.regPhone;
    }

    /* JADX INFO: renamed from: component58, reason: from getter */
    public final String getRegEmail() {
        return this.regEmail;
    }

    /* JADX INFO: renamed from: component59, reason: from getter */
    public final String getRegHintTitle() {
        return this.regHintTitle;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getLangNote() {
        return this.langNote;
    }

    /* JADX INFO: renamed from: component60, reason: from getter */
    public final String getRegNeedName() {
        return this.regNeedName;
    }

    /* JADX INFO: renamed from: component61, reason: from getter */
    public final String getRegNeedPhone() {
        return this.regNeedPhone;
    }

    /* JADX INFO: renamed from: component62, reason: from getter */
    public final String getRegNeedEmail() {
        return this.regNeedEmail;
    }

    /* JADX INFO: renamed from: component63, reason: from getter */
    public final String getRegId() {
        return this.regId;
    }

    /* JADX INFO: renamed from: component64, reason: from getter */
    public final String getRegSending() {
        return this.regSending;
    }

    /* JADX INFO: renamed from: component65, reason: from getter */
    public final String getRegFail() {
        return this.regFail;
    }

    /* JADX INFO: renamed from: component66, reason: from getter */
    public final String getRegNoNet() {
        return this.regNoNet;
    }

    /* JADX INFO: renamed from: component67, reason: from getter */
    public final String getRegNoId() {
        return this.regNoId;
    }

    /* JADX INFO: renamed from: component68, reason: from getter */
    public final String getRegInvalid() {
        return this.regInvalid;
    }

    /* JADX INFO: renamed from: component69, reason: from getter */
    public final String getTermsTitle() {
        return this.termsTitle;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getMascotTitle() {
        return this.mascotTitle;
    }

    /* JADX INFO: renamed from: component70, reason: from getter */
    public final String getTermsNote() {
        return this.termsNote;
    }

    /* JADX INFO: renamed from: component71, reason: from getter */
    public final String getTermsAccept() {
        return this.termsAccept;
    }

    /* JADX INFO: renamed from: component72, reason: from getter */
    public final String getWelcomeTitle() {
        return this.welcomeTitle;
    }

    /* JADX INFO: renamed from: component73, reason: from getter */
    public final String getWelcomeNote() {
        return this.welcomeNote;
    }

    /* JADX INFO: renamed from: component74, reason: from getter */
    public final String getWelcomeBody() {
        return this.welcomeBody;
    }

    /* JADX INFO: renamed from: component75, reason: from getter */
    public final String getTerms() {
        return this.terms;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getMascotNote() {
        return this.mascotNote;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getProviderTitle() {
        return this.providerTitle;
    }

    public final SetupCopy copy(String progress, String back, String next, String finish, String langTitle, String langNote, String mascotTitle, String mascotNote, String providerTitle, String providerNote, String payUse, String payUseNote, String payTitle, String payBody, String payContact, String payStay, String payClose, String payWa, String payPoint1, String payPoint2, String payPoint3, String keysTitle, String keysNote, String keyGemini, String keyOpenai, String keyTutorial, String chatModel, String callModel, String show, String hide, String checking, String check, String keysOk, String keysEmpty, String keysInvalid, String keysQuota, String keysFail, String permTitle, String permNote, String mustTitle, String mustNote, String restTitle, String restNote, String mustBlock, String battery, String restrictedSettings, String restrictedWarn, String restrictedNote, String restrictedStep1, String restrictedStep2, String restrictedStep3, String screenRestricted, String grant, String regTitle, String regNote, String regName, String regPhone, String regEmail, String regHintTitle, String regNeedName, String regNeedPhone, String regNeedEmail, String regId, String regSending, String regFail, String regNoNet, String regNoId, String regInvalid, String termsTitle, String termsNote, String termsAccept, String welcomeTitle, String welcomeNote, String welcomeBody, String terms) {
        Intrinsics.checkNotNullParameter(progress, "progress");
        Intrinsics.checkNotNullParameter(back, "back");
        Intrinsics.checkNotNullParameter(next, "next");
        Intrinsics.checkNotNullParameter(finish, "finish");
        Intrinsics.checkNotNullParameter(langTitle, "langTitle");
        Intrinsics.checkNotNullParameter(langNote, "langNote");
        Intrinsics.checkNotNullParameter(mascotTitle, "mascotTitle");
        Intrinsics.checkNotNullParameter(mascotNote, "mascotNote");
        Intrinsics.checkNotNullParameter(providerTitle, "providerTitle");
        Intrinsics.checkNotNullParameter(providerNote, "providerNote");
        Intrinsics.checkNotNullParameter(payUse, "payUse");
        Intrinsics.checkNotNullParameter(payUseNote, "payUseNote");
        Intrinsics.checkNotNullParameter(payTitle, "payTitle");
        Intrinsics.checkNotNullParameter(payBody, "payBody");
        Intrinsics.checkNotNullParameter(payContact, "payContact");
        Intrinsics.checkNotNullParameter(payStay, "payStay");
        Intrinsics.checkNotNullParameter(payClose, "payClose");
        Intrinsics.checkNotNullParameter(payWa, "payWa");
        Intrinsics.checkNotNullParameter(payPoint1, "payPoint1");
        Intrinsics.checkNotNullParameter(payPoint2, "payPoint2");
        Intrinsics.checkNotNullParameter(payPoint3, "payPoint3");
        Intrinsics.checkNotNullParameter(keysTitle, "keysTitle");
        Intrinsics.checkNotNullParameter(keysNote, "keysNote");
        Intrinsics.checkNotNullParameter(keyGemini, "keyGemini");
        Intrinsics.checkNotNullParameter(keyOpenai, "keyOpenai");
        Intrinsics.checkNotNullParameter(keyTutorial, "keyTutorial");
        Intrinsics.checkNotNullParameter(chatModel, "chatModel");
        Intrinsics.checkNotNullParameter(callModel, "callModel");
        Intrinsics.checkNotNullParameter(show, "show");
        Intrinsics.checkNotNullParameter(hide, "hide");
        Intrinsics.checkNotNullParameter(checking, "checking");
        Intrinsics.checkNotNullParameter(check, "check");
        Intrinsics.checkNotNullParameter(keysOk, "keysOk");
        Intrinsics.checkNotNullParameter(keysEmpty, "keysEmpty");
        Intrinsics.checkNotNullParameter(keysInvalid, "keysInvalid");
        Intrinsics.checkNotNullParameter(keysQuota, "keysQuota");
        Intrinsics.checkNotNullParameter(keysFail, "keysFail");
        Intrinsics.checkNotNullParameter(permTitle, "permTitle");
        Intrinsics.checkNotNullParameter(permNote, "permNote");
        Intrinsics.checkNotNullParameter(mustTitle, "mustTitle");
        Intrinsics.checkNotNullParameter(mustNote, "mustNote");
        Intrinsics.checkNotNullParameter(restTitle, "restTitle");
        Intrinsics.checkNotNullParameter(restNote, "restNote");
        Intrinsics.checkNotNullParameter(mustBlock, "mustBlock");
        Intrinsics.checkNotNullParameter(battery, "battery");
        Intrinsics.checkNotNullParameter(restrictedSettings, "restrictedSettings");
        Intrinsics.checkNotNullParameter(restrictedWarn, "restrictedWarn");
        Intrinsics.checkNotNullParameter(restrictedNote, "restrictedNote");
        Intrinsics.checkNotNullParameter(restrictedStep1, "restrictedStep1");
        Intrinsics.checkNotNullParameter(restrictedStep2, "restrictedStep2");
        Intrinsics.checkNotNullParameter(restrictedStep3, "restrictedStep3");
        Intrinsics.checkNotNullParameter(screenRestricted, "screenRestricted");
        Intrinsics.checkNotNullParameter(grant, "grant");
        Intrinsics.checkNotNullParameter(regTitle, "regTitle");
        Intrinsics.checkNotNullParameter(regNote, "regNote");
        Intrinsics.checkNotNullParameter(regName, "regName");
        Intrinsics.checkNotNullParameter(regPhone, "regPhone");
        Intrinsics.checkNotNullParameter(regEmail, "regEmail");
        Intrinsics.checkNotNullParameter(regHintTitle, "regHintTitle");
        Intrinsics.checkNotNullParameter(regNeedName, "regNeedName");
        Intrinsics.checkNotNullParameter(regNeedPhone, "regNeedPhone");
        Intrinsics.checkNotNullParameter(regNeedEmail, "regNeedEmail");
        Intrinsics.checkNotNullParameter(regId, "regId");
        Intrinsics.checkNotNullParameter(regSending, "regSending");
        Intrinsics.checkNotNullParameter(regFail, "regFail");
        Intrinsics.checkNotNullParameter(regNoNet, "regNoNet");
        Intrinsics.checkNotNullParameter(regNoId, "regNoId");
        Intrinsics.checkNotNullParameter(regInvalid, "regInvalid");
        Intrinsics.checkNotNullParameter(termsTitle, "termsTitle");
        Intrinsics.checkNotNullParameter(termsNote, "termsNote");
        Intrinsics.checkNotNullParameter(termsAccept, "termsAccept");
        Intrinsics.checkNotNullParameter(welcomeTitle, "welcomeTitle");
        Intrinsics.checkNotNullParameter(welcomeNote, "welcomeNote");
        Intrinsics.checkNotNullParameter(welcomeBody, "welcomeBody");
        Intrinsics.checkNotNullParameter(terms, "terms");
        return new SetupCopy(progress, back, next, finish, langTitle, langNote, mascotTitle, mascotNote, providerTitle, providerNote, payUse, payUseNote, payTitle, payBody, payContact, payStay, payClose, payWa, payPoint1, payPoint2, payPoint3, keysTitle, keysNote, keyGemini, keyOpenai, keyTutorial, chatModel, callModel, show, hide, checking, check, keysOk, keysEmpty, keysInvalid, keysQuota, keysFail, permTitle, permNote, mustTitle, mustNote, restTitle, restNote, mustBlock, battery, restrictedSettings, restrictedWarn, restrictedNote, restrictedStep1, restrictedStep2, restrictedStep3, screenRestricted, grant, regTitle, regNote, regName, regPhone, regEmail, regHintTitle, regNeedName, regNeedPhone, regNeedEmail, regId, regSending, regFail, regNoNet, regNoId, regInvalid, termsTitle, termsNote, termsAccept, welcomeTitle, welcomeNote, welcomeBody, terms);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SetupCopy)) {
            return false;
        }
        SetupCopy setupCopy = (SetupCopy) other;
        return Intrinsics.areEqual(this.progress, setupCopy.progress) && Intrinsics.areEqual(this.back, setupCopy.back) && Intrinsics.areEqual(this.next, setupCopy.next) && Intrinsics.areEqual(this.finish, setupCopy.finish) && Intrinsics.areEqual(this.langTitle, setupCopy.langTitle) && Intrinsics.areEqual(this.langNote, setupCopy.langNote) && Intrinsics.areEqual(this.mascotTitle, setupCopy.mascotTitle) && Intrinsics.areEqual(this.mascotNote, setupCopy.mascotNote) && Intrinsics.areEqual(this.providerTitle, setupCopy.providerTitle) && Intrinsics.areEqual(this.providerNote, setupCopy.providerNote) && Intrinsics.areEqual(this.payUse, setupCopy.payUse) && Intrinsics.areEqual(this.payUseNote, setupCopy.payUseNote) && Intrinsics.areEqual(this.payTitle, setupCopy.payTitle) && Intrinsics.areEqual(this.payBody, setupCopy.payBody) && Intrinsics.areEqual(this.payContact, setupCopy.payContact) && Intrinsics.areEqual(this.payStay, setupCopy.payStay) && Intrinsics.areEqual(this.payClose, setupCopy.payClose) && Intrinsics.areEqual(this.payWa, setupCopy.payWa) && Intrinsics.areEqual(this.payPoint1, setupCopy.payPoint1) && Intrinsics.areEqual(this.payPoint2, setupCopy.payPoint2) && Intrinsics.areEqual(this.payPoint3, setupCopy.payPoint3) && Intrinsics.areEqual(this.keysTitle, setupCopy.keysTitle) && Intrinsics.areEqual(this.keysNote, setupCopy.keysNote) && Intrinsics.areEqual(this.keyGemini, setupCopy.keyGemini) && Intrinsics.areEqual(this.keyOpenai, setupCopy.keyOpenai) && Intrinsics.areEqual(this.keyTutorial, setupCopy.keyTutorial) && Intrinsics.areEqual(this.chatModel, setupCopy.chatModel) && Intrinsics.areEqual(this.callModel, setupCopy.callModel) && Intrinsics.areEqual(this.show, setupCopy.show) && Intrinsics.areEqual(this.hide, setupCopy.hide) && Intrinsics.areEqual(this.checking, setupCopy.checking) && Intrinsics.areEqual(this.check, setupCopy.check) && Intrinsics.areEqual(this.keysOk, setupCopy.keysOk) && Intrinsics.areEqual(this.keysEmpty, setupCopy.keysEmpty) && Intrinsics.areEqual(this.keysInvalid, setupCopy.keysInvalid) && Intrinsics.areEqual(this.keysQuota, setupCopy.keysQuota) && Intrinsics.areEqual(this.keysFail, setupCopy.keysFail) && Intrinsics.areEqual(this.permTitle, setupCopy.permTitle) && Intrinsics.areEqual(this.permNote, setupCopy.permNote) && Intrinsics.areEqual(this.mustTitle, setupCopy.mustTitle) && Intrinsics.areEqual(this.mustNote, setupCopy.mustNote) && Intrinsics.areEqual(this.restTitle, setupCopy.restTitle) && Intrinsics.areEqual(this.restNote, setupCopy.restNote) && Intrinsics.areEqual(this.mustBlock, setupCopy.mustBlock) && Intrinsics.areEqual(this.battery, setupCopy.battery) && Intrinsics.areEqual(this.restrictedSettings, setupCopy.restrictedSettings) && Intrinsics.areEqual(this.restrictedWarn, setupCopy.restrictedWarn) && Intrinsics.areEqual(this.restrictedNote, setupCopy.restrictedNote) && Intrinsics.areEqual(this.restrictedStep1, setupCopy.restrictedStep1) && Intrinsics.areEqual(this.restrictedStep2, setupCopy.restrictedStep2) && Intrinsics.areEqual(this.restrictedStep3, setupCopy.restrictedStep3) && Intrinsics.areEqual(this.screenRestricted, setupCopy.screenRestricted) && Intrinsics.areEqual(this.grant, setupCopy.grant) && Intrinsics.areEqual(this.regTitle, setupCopy.regTitle) && Intrinsics.areEqual(this.regNote, setupCopy.regNote) && Intrinsics.areEqual(this.regName, setupCopy.regName) && Intrinsics.areEqual(this.regPhone, setupCopy.regPhone) && Intrinsics.areEqual(this.regEmail, setupCopy.regEmail) && Intrinsics.areEqual(this.regHintTitle, setupCopy.regHintTitle) && Intrinsics.areEqual(this.regNeedName, setupCopy.regNeedName) && Intrinsics.areEqual(this.regNeedPhone, setupCopy.regNeedPhone) && Intrinsics.areEqual(this.regNeedEmail, setupCopy.regNeedEmail) && Intrinsics.areEqual(this.regId, setupCopy.regId) && Intrinsics.areEqual(this.regSending, setupCopy.regSending) && Intrinsics.areEqual(this.regFail, setupCopy.regFail) && Intrinsics.areEqual(this.regNoNet, setupCopy.regNoNet) && Intrinsics.areEqual(this.regNoId, setupCopy.regNoId) && Intrinsics.areEqual(this.regInvalid, setupCopy.regInvalid) && Intrinsics.areEqual(this.termsTitle, setupCopy.termsTitle) && Intrinsics.areEqual(this.termsNote, setupCopy.termsNote) && Intrinsics.areEqual(this.termsAccept, setupCopy.termsAccept) && Intrinsics.areEqual(this.welcomeTitle, setupCopy.welcomeTitle) && Intrinsics.areEqual(this.welcomeNote, setupCopy.welcomeNote) && Intrinsics.areEqual(this.welcomeBody, setupCopy.welcomeBody) && Intrinsics.areEqual(this.terms, setupCopy.terms);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((this.progress.hashCode() * 31) + this.back.hashCode()) * 31) + this.next.hashCode()) * 31) + this.finish.hashCode()) * 31) + this.langTitle.hashCode()) * 31) + this.langNote.hashCode()) * 31) + this.mascotTitle.hashCode()) * 31) + this.mascotNote.hashCode()) * 31) + this.providerTitle.hashCode()) * 31) + this.providerNote.hashCode()) * 31) + this.payUse.hashCode()) * 31) + this.payUseNote.hashCode()) * 31) + this.payTitle.hashCode()) * 31) + this.payBody.hashCode()) * 31) + this.payContact.hashCode()) * 31) + this.payStay.hashCode()) * 31) + this.payClose.hashCode()) * 31) + this.payWa.hashCode()) * 31) + this.payPoint1.hashCode()) * 31) + this.payPoint2.hashCode()) * 31) + this.payPoint3.hashCode()) * 31) + this.keysTitle.hashCode()) * 31) + this.keysNote.hashCode()) * 31) + this.keyGemini.hashCode()) * 31) + this.keyOpenai.hashCode()) * 31) + this.keyTutorial.hashCode()) * 31) + this.chatModel.hashCode()) * 31) + this.callModel.hashCode()) * 31) + this.show.hashCode()) * 31) + this.hide.hashCode()) * 31) + this.checking.hashCode()) * 31) + this.check.hashCode()) * 31) + this.keysOk.hashCode()) * 31) + this.keysEmpty.hashCode()) * 31) + this.keysInvalid.hashCode()) * 31) + this.keysQuota.hashCode()) * 31) + this.keysFail.hashCode()) * 31) + this.permTitle.hashCode()) * 31) + this.permNote.hashCode()) * 31) + this.mustTitle.hashCode()) * 31) + this.mustNote.hashCode()) * 31) + this.restTitle.hashCode()) * 31) + this.restNote.hashCode()) * 31) + this.mustBlock.hashCode()) * 31) + this.battery.hashCode()) * 31) + this.restrictedSettings.hashCode()) * 31) + this.restrictedWarn.hashCode()) * 31) + this.restrictedNote.hashCode()) * 31) + this.restrictedStep1.hashCode()) * 31) + this.restrictedStep2.hashCode()) * 31) + this.restrictedStep3.hashCode()) * 31) + this.screenRestricted.hashCode()) * 31) + this.grant.hashCode()) * 31) + this.regTitle.hashCode()) * 31) + this.regNote.hashCode()) * 31) + this.regName.hashCode()) * 31) + this.regPhone.hashCode()) * 31) + this.regEmail.hashCode()) * 31) + this.regHintTitle.hashCode()) * 31) + this.regNeedName.hashCode()) * 31) + this.regNeedPhone.hashCode()) * 31) + this.regNeedEmail.hashCode()) * 31) + this.regId.hashCode()) * 31) + this.regSending.hashCode()) * 31) + this.regFail.hashCode()) * 31) + this.regNoNet.hashCode()) * 31) + this.regNoId.hashCode()) * 31) + this.regInvalid.hashCode()) * 31) + this.termsTitle.hashCode()) * 31) + this.termsNote.hashCode()) * 31) + this.termsAccept.hashCode()) * 31) + this.welcomeTitle.hashCode()) * 31) + this.welcomeNote.hashCode()) * 31) + this.welcomeBody.hashCode()) * 31) + this.terms.hashCode();
    }

    public String toString() {
        return "SetupCopy(progress=" + this.progress + ", back=" + this.back + ", next=" + this.next + ", finish=" + this.finish + ", langTitle=" + this.langTitle + ", langNote=" + this.langNote + ", mascotTitle=" + this.mascotTitle + ", mascotNote=" + this.mascotNote + ", providerTitle=" + this.providerTitle + ", providerNote=" + this.providerNote + ", payUse=" + this.payUse + ", payUseNote=" + this.payUseNote + ", payTitle=" + this.payTitle + ", payBody=" + this.payBody + ", payContact=" + this.payContact + ", payStay=" + this.payStay + ", payClose=" + this.payClose + ", payWa=" + this.payWa + ", payPoint1=" + this.payPoint1 + ", payPoint2=" + this.payPoint2 + ", payPoint3=" + this.payPoint3 + ", keysTitle=" + this.keysTitle + ", keysNote=" + this.keysNote + ", keyGemini=" + this.keyGemini + ", keyOpenai=" + this.keyOpenai + ", keyTutorial=" + this.keyTutorial + ", chatModel=" + this.chatModel + ", callModel=" + this.callModel + ", show=" + this.show + ", hide=" + this.hide + ", checking=" + this.checking + ", check=" + this.check + ", keysOk=" + this.keysOk + ", keysEmpty=" + this.keysEmpty + ", keysInvalid=" + this.keysInvalid + ", keysQuota=" + this.keysQuota + ", keysFail=" + this.keysFail + ", permTitle=" + this.permTitle + ", permNote=" + this.permNote + ", mustTitle=" + this.mustTitle + ", mustNote=" + this.mustNote + ", restTitle=" + this.restTitle + ", restNote=" + this.restNote + ", mustBlock=" + this.mustBlock + ", battery=" + this.battery + ", restrictedSettings=" + this.restrictedSettings + ", restrictedWarn=" + this.restrictedWarn + ", restrictedNote=" + this.restrictedNote + ", restrictedStep1=" + this.restrictedStep1 + ", restrictedStep2=" + this.restrictedStep2 + ", restrictedStep3=" + this.restrictedStep3 + ", screenRestricted=" + this.screenRestricted + ", grant=" + this.grant + ", regTitle=" + this.regTitle + ", regNote=" + this.regNote + ", regName=" + this.regName + ", regPhone=" + this.regPhone + ", regEmail=" + this.regEmail + ", regHintTitle=" + this.regHintTitle + ", regNeedName=" + this.regNeedName + ", regNeedPhone=" + this.regNeedPhone + ", regNeedEmail=" + this.regNeedEmail + ", regId=" + this.regId + ", regSending=" + this.regSending + ", regFail=" + this.regFail + ", regNoNet=" + this.regNoNet + ", regNoId=" + this.regNoId + ", regInvalid=" + this.regInvalid + ", termsTitle=" + this.termsTitle + ", termsNote=" + this.termsNote + ", termsAccept=" + this.termsAccept + ", welcomeTitle=" + this.welcomeTitle + ", welcomeNote=" + this.welcomeNote + ", welcomeBody=" + this.welcomeBody + ", terms=" + this.terms + ")";
    }

    public SetupCopy(String progress, String back, String next, String finish, String langTitle, String langNote, String mascotTitle, String mascotNote, String providerTitle, String providerNote, String payUse, String payUseNote, String payTitle, String payBody, String payContact, String payStay, String payClose, String payWa, String payPoint1, String payPoint2, String payPoint3, String keysTitle, String keysNote, String keyGemini, String keyOpenai, String keyTutorial, String chatModel, String callModel, String show, String hide, String checking, String check, String keysOk, String keysEmpty, String keysInvalid, String keysQuota, String keysFail, String permTitle, String permNote, String mustTitle, String mustNote, String restTitle, String restNote, String mustBlock, String battery, String restrictedSettings, String restrictedWarn, String restrictedNote, String restrictedStep1, String restrictedStep2, String restrictedStep3, String screenRestricted, String grant, String regTitle, String regNote, String regName, String regPhone, String regEmail, String regHintTitle, String regNeedName, String regNeedPhone, String regNeedEmail, String regId, String regSending, String regFail, String regNoNet, String regNoId, String regInvalid, String termsTitle, String termsNote, String termsAccept, String welcomeTitle, String welcomeNote, String welcomeBody, String terms) {
        Intrinsics.checkNotNullParameter(progress, "progress");
        Intrinsics.checkNotNullParameter(back, "back");
        Intrinsics.checkNotNullParameter(next, "next");
        Intrinsics.checkNotNullParameter(finish, "finish");
        Intrinsics.checkNotNullParameter(langTitle, "langTitle");
        Intrinsics.checkNotNullParameter(langNote, "langNote");
        Intrinsics.checkNotNullParameter(mascotTitle, "mascotTitle");
        Intrinsics.checkNotNullParameter(mascotNote, "mascotNote");
        Intrinsics.checkNotNullParameter(providerTitle, "providerTitle");
        Intrinsics.checkNotNullParameter(providerNote, "providerNote");
        Intrinsics.checkNotNullParameter(payUse, "payUse");
        Intrinsics.checkNotNullParameter(payUseNote, "payUseNote");
        Intrinsics.checkNotNullParameter(payTitle, "payTitle");
        Intrinsics.checkNotNullParameter(payBody, "payBody");
        Intrinsics.checkNotNullParameter(payContact, "payContact");
        Intrinsics.checkNotNullParameter(payStay, "payStay");
        Intrinsics.checkNotNullParameter(payClose, "payClose");
        Intrinsics.checkNotNullParameter(payWa, "payWa");
        Intrinsics.checkNotNullParameter(payPoint1, "payPoint1");
        Intrinsics.checkNotNullParameter(payPoint2, "payPoint2");
        Intrinsics.checkNotNullParameter(payPoint3, "payPoint3");
        Intrinsics.checkNotNullParameter(keysTitle, "keysTitle");
        Intrinsics.checkNotNullParameter(keysNote, "keysNote");
        Intrinsics.checkNotNullParameter(keyGemini, "keyGemini");
        Intrinsics.checkNotNullParameter(keyOpenai, "keyOpenai");
        Intrinsics.checkNotNullParameter(keyTutorial, "keyTutorial");
        Intrinsics.checkNotNullParameter(chatModel, "chatModel");
        Intrinsics.checkNotNullParameter(callModel, "callModel");
        Intrinsics.checkNotNullParameter(show, "show");
        Intrinsics.checkNotNullParameter(hide, "hide");
        Intrinsics.checkNotNullParameter(checking, "checking");
        Intrinsics.checkNotNullParameter(check, "check");
        Intrinsics.checkNotNullParameter(keysOk, "keysOk");
        Intrinsics.checkNotNullParameter(keysEmpty, "keysEmpty");
        Intrinsics.checkNotNullParameter(keysInvalid, "keysInvalid");
        Intrinsics.checkNotNullParameter(keysQuota, "keysQuota");
        Intrinsics.checkNotNullParameter(keysFail, "keysFail");
        Intrinsics.checkNotNullParameter(permTitle, "permTitle");
        Intrinsics.checkNotNullParameter(permNote, "permNote");
        Intrinsics.checkNotNullParameter(mustTitle, "mustTitle");
        Intrinsics.checkNotNullParameter(mustNote, "mustNote");
        Intrinsics.checkNotNullParameter(restTitle, "restTitle");
        Intrinsics.checkNotNullParameter(restNote, "restNote");
        Intrinsics.checkNotNullParameter(mustBlock, "mustBlock");
        Intrinsics.checkNotNullParameter(battery, "battery");
        Intrinsics.checkNotNullParameter(restrictedSettings, "restrictedSettings");
        Intrinsics.checkNotNullParameter(restrictedWarn, "restrictedWarn");
        Intrinsics.checkNotNullParameter(restrictedNote, "restrictedNote");
        Intrinsics.checkNotNullParameter(restrictedStep1, "restrictedStep1");
        Intrinsics.checkNotNullParameter(restrictedStep2, "restrictedStep2");
        Intrinsics.checkNotNullParameter(restrictedStep3, "restrictedStep3");
        Intrinsics.checkNotNullParameter(screenRestricted, "screenRestricted");
        Intrinsics.checkNotNullParameter(grant, "grant");
        Intrinsics.checkNotNullParameter(regTitle, "regTitle");
        Intrinsics.checkNotNullParameter(regNote, "regNote");
        Intrinsics.checkNotNullParameter(regName, "regName");
        Intrinsics.checkNotNullParameter(regPhone, "regPhone");
        Intrinsics.checkNotNullParameter(regEmail, "regEmail");
        Intrinsics.checkNotNullParameter(regHintTitle, "regHintTitle");
        Intrinsics.checkNotNullParameter(regNeedName, "regNeedName");
        Intrinsics.checkNotNullParameter(regNeedPhone, "regNeedPhone");
        Intrinsics.checkNotNullParameter(regNeedEmail, "regNeedEmail");
        Intrinsics.checkNotNullParameter(regId, "regId");
        Intrinsics.checkNotNullParameter(regSending, "regSending");
        Intrinsics.checkNotNullParameter(regFail, "regFail");
        Intrinsics.checkNotNullParameter(regNoNet, "regNoNet");
        Intrinsics.checkNotNullParameter(regNoId, "regNoId");
        Intrinsics.checkNotNullParameter(regInvalid, "regInvalid");
        Intrinsics.checkNotNullParameter(termsTitle, "termsTitle");
        Intrinsics.checkNotNullParameter(termsNote, "termsNote");
        Intrinsics.checkNotNullParameter(termsAccept, "termsAccept");
        Intrinsics.checkNotNullParameter(welcomeTitle, "welcomeTitle");
        Intrinsics.checkNotNullParameter(welcomeNote, "welcomeNote");
        Intrinsics.checkNotNullParameter(welcomeBody, "welcomeBody");
        Intrinsics.checkNotNullParameter(terms, "terms");
        this.progress = progress;
        this.back = back;
        this.next = next;
        this.finish = finish;
        this.langTitle = langTitle;
        this.langNote = langNote;
        this.mascotTitle = mascotTitle;
        this.mascotNote = mascotNote;
        this.providerTitle = providerTitle;
        this.providerNote = providerNote;
        this.payUse = payUse;
        this.payUseNote = payUseNote;
        this.payTitle = payTitle;
        this.payBody = payBody;
        this.payContact = payContact;
        this.payStay = payStay;
        this.payClose = payClose;
        this.payWa = payWa;
        this.payPoint1 = payPoint1;
        this.payPoint2 = payPoint2;
        this.payPoint3 = payPoint3;
        this.keysTitle = keysTitle;
        this.keysNote = keysNote;
        this.keyGemini = keyGemini;
        this.keyOpenai = keyOpenai;
        this.keyTutorial = keyTutorial;
        this.chatModel = chatModel;
        this.callModel = callModel;
        this.show = show;
        this.hide = hide;
        this.checking = checking;
        this.check = check;
        this.keysOk = keysOk;
        this.keysEmpty = keysEmpty;
        this.keysInvalid = keysInvalid;
        this.keysQuota = keysQuota;
        this.keysFail = keysFail;
        this.permTitle = permTitle;
        this.permNote = permNote;
        this.mustTitle = mustTitle;
        this.mustNote = mustNote;
        this.restTitle = restTitle;
        this.restNote = restNote;
        this.mustBlock = mustBlock;
        this.battery = battery;
        this.restrictedSettings = restrictedSettings;
        this.restrictedWarn = restrictedWarn;
        this.restrictedNote = restrictedNote;
        this.restrictedStep1 = restrictedStep1;
        this.restrictedStep2 = restrictedStep2;
        this.restrictedStep3 = restrictedStep3;
        this.screenRestricted = screenRestricted;
        this.grant = grant;
        this.regTitle = regTitle;
        this.regNote = regNote;
        this.regName = regName;
        this.regPhone = regPhone;
        this.regEmail = regEmail;
        this.regHintTitle = regHintTitle;
        this.regNeedName = regNeedName;
        this.regNeedPhone = regNeedPhone;
        this.regNeedEmail = regNeedEmail;
        this.regId = regId;
        this.regSending = regSending;
        this.regFail = regFail;
        this.regNoNet = regNoNet;
        this.regNoId = regNoId;
        this.regInvalid = regInvalid;
        this.termsTitle = termsTitle;
        this.termsNote = termsNote;
        this.termsAccept = termsAccept;
        this.welcomeTitle = welcomeTitle;
        this.welcomeNote = welcomeNote;
        this.welcomeBody = welcomeBody;
        this.terms = terms;
    }

    public final String getProgress() {
        return this.progress;
    }

    public final String getBack() {
        return this.back;
    }

    public final String getNext() {
        return this.next;
    }

    public final String getFinish() {
        return this.finish;
    }

    public final String getLangTitle() {
        return this.langTitle;
    }

    public final String getLangNote() {
        return this.langNote;
    }

    public final String getMascotTitle() {
        return this.mascotTitle;
    }

    public final String getMascotNote() {
        return this.mascotNote;
    }

    public final String getProviderTitle() {
        return this.providerTitle;
    }

    public final String getProviderNote() {
        return this.providerNote;
    }

    public final String getPayUse() {
        return this.payUse;
    }

    public final String getPayUseNote() {
        return this.payUseNote;
    }

    public final String getPayTitle() {
        return this.payTitle;
    }

    public final String getPayBody() {
        return this.payBody;
    }

    public final String getPayContact() {
        return this.payContact;
    }

    public final String getPayStay() {
        return this.payStay;
    }

    public final String getPayClose() {
        return this.payClose;
    }

    public final String getPayWa() {
        return this.payWa;
    }

    public final String getPayPoint1() {
        return this.payPoint1;
    }

    public final String getPayPoint2() {
        return this.payPoint2;
    }

    public final String getPayPoint3() {
        return this.payPoint3;
    }

    public final String getKeysTitle() {
        return this.keysTitle;
    }

    public final String getKeysNote() {
        return this.keysNote;
    }

    public final String getKeyGemini() {
        return this.keyGemini;
    }

    public final String getKeyOpenai() {
        return this.keyOpenai;
    }

    public final String getKeyTutorial() {
        return this.keyTutorial;
    }

    public final String getChatModel() {
        return this.chatModel;
    }

    public final String getCallModel() {
        return this.callModel;
    }

    public final String getShow() {
        return this.show;
    }

    public final String getHide() {
        return this.hide;
    }

    public final String getChecking() {
        return this.checking;
    }

    public final String getCheck() {
        return this.check;
    }

    public final String getKeysOk() {
        return this.keysOk;
    }

    public final String getKeysEmpty() {
        return this.keysEmpty;
    }

    public final String getKeysInvalid() {
        return this.keysInvalid;
    }

    public final String getKeysQuota() {
        return this.keysQuota;
    }

    public final String getKeysFail() {
        return this.keysFail;
    }

    public final String getPermTitle() {
        return this.permTitle;
    }

    public final String getPermNote() {
        return this.permNote;
    }

    public final String getMustTitle() {
        return this.mustTitle;
    }

    public final String getMustNote() {
        return this.mustNote;
    }

    public final String getRestTitle() {
        return this.restTitle;
    }

    public final String getRestNote() {
        return this.restNote;
    }

    public final String getMustBlock() {
        return this.mustBlock;
    }

    public final String getBattery() {
        return this.battery;
    }

    public final String getRestrictedSettings() {
        return this.restrictedSettings;
    }

    public final String getRestrictedWarn() {
        return this.restrictedWarn;
    }

    public final String getRestrictedNote() {
        return this.restrictedNote;
    }

    public final String getRestrictedStep1() {
        return this.restrictedStep1;
    }

    public final String getRestrictedStep2() {
        return this.restrictedStep2;
    }

    public final String getRestrictedStep3() {
        return this.restrictedStep3;
    }

    public final String getScreenRestricted() {
        return this.screenRestricted;
    }

    public final String getGrant() {
        return this.grant;
    }

    public final String getRegTitle() {
        return this.regTitle;
    }

    public final String getRegNote() {
        return this.regNote;
    }

    public final String getRegName() {
        return this.regName;
    }

    public final String getRegPhone() {
        return this.regPhone;
    }

    public final String getRegEmail() {
        return this.regEmail;
    }

    public final String getRegHintTitle() {
        return this.regHintTitle;
    }

    public final String getRegNeedName() {
        return this.regNeedName;
    }

    public final String getRegNeedPhone() {
        return this.regNeedPhone;
    }

    public final String getRegNeedEmail() {
        return this.regNeedEmail;
    }

    public final String getRegId() {
        return this.regId;
    }

    public final String getRegSending() {
        return this.regSending;
    }

    public final String getRegFail() {
        return this.regFail;
    }

    public final String getRegNoNet() {
        return this.regNoNet;
    }

    public final String getRegNoId() {
        return this.regNoId;
    }

    public final String getRegInvalid() {
        return this.regInvalid;
    }

    public final String getTermsTitle() {
        return this.termsTitle;
    }

    public final String getTermsNote() {
        return this.termsNote;
    }

    public final String getTermsAccept() {
        return this.termsAccept;
    }

    public final String getWelcomeTitle() {
        return this.welcomeTitle;
    }

    public final String getWelcomeNote() {
        return this.welcomeNote;
    }

    public final String getWelcomeBody() {
        return this.welcomeBody;
    }

    public final String getTerms() {
        return this.terms;
    }

    public final String fill(String template, Pair<String, String>... pairs) {
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        String out = template;
        for (Pair<String, String> pair : pairs) {
            String key = (String) pair.component1();
            String value = (String) pair.component2();
            out = kotlin.text.StringsKt.replace$default(out, "{" + key + "}", value, false, 4, (Object) null);
        }
        return out;
    }
}
