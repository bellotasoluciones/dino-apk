package com.dino.prueba;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DinoNetTexts.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a?\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012*\u0010\u0003\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00050\u0004\"\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"dinoFill", "", "text", "pairs", "", "Lkotlin/Pair;", "(Ljava/lang/String;[Lkotlin/Pair;)Ljava/lang/String;", "app_debug"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class DinoNetTextsKt {
    public static final String dinoFill(String text, Pair<String, String>... pairArr) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(pairArr, "pairs");
        String out = text;
        for (Pair<String, String> pair : pairArr) {
            String key = (String) pair.component1();
            String value = (String) pair.component2();
            out = kotlin.text.StringsKt.replace$default(out, "{" + key + "}", value, false, 4, (Object) null);
        }
        return out;
    }
}
