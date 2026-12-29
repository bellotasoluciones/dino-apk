package com.dino.prueba;

import android.os.Handler;
import android.webkit.JavascriptInterface;
import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotesScreen.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"com/dino/prueba/NotesScreenKt$RichNote$2$1$1", "", "changed", "", "html", "", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class NotesScreenKt$RichNote$2$1$1 {
    final /* synthetic */ State<Function1<String, Unit>> $latest;
    final /* synthetic */ Handler $main;

    NotesScreenKt$RichNote$2$1$1(Handler $main, State<? extends Function1<? super String, Unit>> state) {
        this.$main = $main;
        this.$latest = state;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void changed$lambda$0(State $latest, String $html) {
        Intrinsics.checkNotNullParameter($latest, "$latest");
        Intrinsics.checkNotNullParameter($html, "$html");
        ((Function1) $latest.getValue()).invoke($html);
    }

    @JavascriptInterface
    public final void changed(final String html) {
        Intrinsics.checkNotNullParameter(html, "html");
        Handler handler = this.$main;
        final State<Function1<String, Unit>> state = this.$latest;
        handler.post(new Runnable() { // from class: com.dino.prueba.NotesScreenKt$RichNote$2$1$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                NotesScreenKt$RichNote$2$1$1.changed$lambda$0(state, html);
            }
        });
    }
}
