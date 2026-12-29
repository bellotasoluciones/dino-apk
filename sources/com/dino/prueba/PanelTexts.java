package com.dino.prueba;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Strings.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\rR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006¨\u0006\u000e"}, d2 = {"Lcom/dino/prueba/PanelTexts;", "", "()V", "en", "Lcom/dino/prueba/PanelText;", "getEn", "()Lcom/dino/prueba/PanelText;", "es", "getEs", "hi", "getHi", "of", "t", "Lcom/dino/prueba/UiText;", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PanelTexts {
    public static final int $stable;
    private static final PanelText en;
    private static final PanelText hi;
    public static final PanelTexts INSTANCE = new PanelTexts();
    private static final PanelText es = new PanelText("Buscar conversación", "Ninguna conversación tiene ese nombre.", "Hoy", "Ayer", "Últimos 7 días", "Antes", "{n} conversaciones", "Cerrar", new Locale("es"));

    private PanelTexts() {
    }

    static {
        Locale locale = Locale.ENGLISH;
        Intrinsics.checkNotNullExpressionValue(locale, "ENGLISH");
        en = new PanelText("Search chats", "No chat has that name.", "Today", "Yesterday", "Last 7 days", "Earlier", "{n} chats", "Close", locale);
        hi = new PanelText("बातचीत खोजें", "इस नाम की कोई बातचीत नहीं।", "आज", "कल", "पिछले 7 दिन", "पहले", "{n} बातचीत", "बंद करें", new Locale("hi", "IN"));
        $stable = 8;
    }

    public final PanelText getEs() {
        return es;
    }

    public final PanelText getEn() {
        return en;
    }

    public final PanelText getHi() {
        return hi;
    }

    public final PanelText of(UiText t) {
        Intrinsics.checkNotNullParameter(t, "t");
        if (t == Texts.INSTANCE.getEn()) {
            return en;
        }
        return t == Texts.INSTANCE.getHi() ? hi : es;
    }
}
