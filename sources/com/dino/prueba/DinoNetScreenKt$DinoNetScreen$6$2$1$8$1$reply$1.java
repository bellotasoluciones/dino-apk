package com.dino.prueba;

import android.content.Context;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: DinoNetScreen.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.dino.prueba.DinoNetScreenKt$DinoNetScreen$6$2$1$8$1$reply$1", f = "DinoNetScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class DinoNetScreenKt$DinoNetScreen$6$2$1$8$1$reply$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ DinoNet.Link $current;
    final /* synthetic */ String $text;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DinoNetScreenKt$DinoNetScreen$6$2$1$8$1$reply$1(Context context, DinoNet.Link link, String str, Continuation<? super DinoNetScreenKt$DinoNetScreen$6$2$1$8$1$reply$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$current = link;
        this.$text = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DinoNetScreenKt$DinoNetScreen$6$2$1$8$1$reply$1(this.$context, this.$current, this.$text, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                return DinoNet.INSTANCE.commandId(this.$context, this.$current.getId(), this.$text);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
