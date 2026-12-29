package com.dino.prueba;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DinoApp.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
/* synthetic */ class DinoAppKt$AssistantScreen$voices$1$2 extends FunctionReferenceImpl implements Function1<String, String> {
    DinoAppKt$AssistantScreen$voices$1$2(Object obj) {
        super(1, obj, VoiceCopy.class, "tone", "tone(Ljava/lang/String;)Ljava/lang/String;", 0);
    }

    public final String invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((VoiceCopy) this.receiver).tone(p0);
    }
}
