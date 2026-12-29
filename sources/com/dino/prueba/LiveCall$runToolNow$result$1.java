package com.dino.prueba;

import android.os.Handler;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: LiveCall.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "line", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
final class LiveCall$runToolNow$result$1 extends Lambda implements Function1<String, Unit> {
    final /* synthetic */ LiveCall this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LiveCall$runToolNow$result$1(LiveCall liveCall) {
        super(1);
        this.this$0 = liveCall;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(LiveCall this$0, String $line) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($line, "$line");
        if (this$0.running.get()) {
            this$0.onTool.invoke($line);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1) {
        invoke((String) p1);
        return Unit.INSTANCE;
    }

    public final void invoke(final String line) {
        Intrinsics.checkNotNullParameter(line, "line");
        Handler handler = this.this$0.main;
        final LiveCall liveCall = this.this$0;
        handler.post(new Runnable() { // from class: com.dino.prueba.LiveCall$runToolNow$result$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                LiveCall$runToolNow$result$1.invoke$lambda$0(liveCall, line);
            }
        });
    }
}
