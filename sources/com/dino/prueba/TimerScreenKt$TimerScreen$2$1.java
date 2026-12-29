package com.dino.prueba;

import androidx.compose.runtime.MutableDoubleState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: TimerScreen.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.dino.prueba.TimerScreenKt$TimerScreen$2$1", f = "TimerScreen.kt", i = {}, l = {92}, m = "invokeSuspend", n = {}, s = {})
final class TimerScreenKt$TimerScreen$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableDoubleState $tick$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TimerScreenKt$TimerScreen$2$1(MutableDoubleState mutableDoubleState, Continuation<? super TimerScreenKt$TimerScreen$2$1> continuation) {
        super(2, continuation);
        this.$tick$delegate = mutableDoubleState;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TimerScreenKt$TimerScreen$2$1(this.$tick$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        do {
            this.$tick$delegate.setDoubleValue(System.currentTimeMillis() / 1000.0d);
            this.label = 1;
        } while (DelayKt.delay(200L, (Continuation) this) != coroutine_suspended);
        return coroutine_suspended;
    }
}
