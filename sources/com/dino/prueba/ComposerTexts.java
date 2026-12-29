package com.dino.prueba;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Strings.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\rR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006¨\u0006\u000e"}, d2 = {"Lcom/dino/prueba/ComposerTexts;", "", "()V", "en", "Lcom/dino/prueba/ComposerText;", "getEn", "()Lcom/dino/prueba/ComposerText;", "es", "getEs", "hi", "getHi", "of", "t", "Lcom/dino/prueba/UiText;", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ComposerTexts {
    public static final int $stable = 0;
    public static final ComposerTexts INSTANCE = new ComposerTexts();
    private static final ComposerText es = new ComposerText("Más", "Adjuntar archivo", "Tomar foto", "Cambiar cámara", "Tomar foto", "Hace falta el permiso de la cámara.", "Cerrar");
    private static final ComposerText en = new ComposerText("More", "Attach file", "Take photo", "Switch camera", "Take photo", "Camera permission is needed.", "Close");
    private static final ComposerText hi = new ComposerText("और", "फ़ाइल जोड़ें", "फ़ोटो लें", "कैमरा बदलें", "फ़ोटो लें", "कैमरा अनुमति चाहिए।", "बंद करें");

    private ComposerTexts() {
    }

    public final ComposerText getEs() {
        return es;
    }

    public final ComposerText getEn() {
        return en;
    }

    public final ComposerText getHi() {
        return hi;
    }

    public final ComposerText of(UiText t) {
        Intrinsics.checkNotNullParameter(t, "t");
        if (t == Texts.INSTANCE.getEn()) {
            return en;
        }
        return t == Texts.INSTANCE.getHi() ? hi : es;
    }
}
