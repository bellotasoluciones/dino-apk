package com.dino.prueba;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: DinoApp.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.dino.prueba.DinoAppKt$BootRow$2$1", f = "DinoApp.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class DinoAppKt$BootRow$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ UserStore.Look $look;
    final /* synthetic */ Function1<UserStore.Look, Unit> $onLook;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    DinoAppKt$BootRow$2$1(Function1<? super UserStore.Look, Unit> function1, UserStore.Look look, Continuation<? super DinoAppKt$BootRow$2$1> continuation) {
        super(2, continuation);
        this.$onLook = function1;
        this.$look = look;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DinoAppKt$BootRow$2$1(this.$onLook, this.$look, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                Function1<UserStore.Look, Unit> function1 = this.$onLook;
                UserStore.Look look = this.$look;
                function1.invoke(look.copy((127 & 1) != 0 ? look.genero : null, (127 & 2) != 0 ? look.vozGemini : null, (127 & 4) != 0 ? look.vozOpenai : null, (127 & 8) != 0 ? look.sensibilidad : null, (127 & 16) != 0 ? look.camara : null, (127 & 32) != 0 ? look.microfono : null, (127 & 64) != 0 ? look.activarVoz : false, (127 & 128) != 0 ? look.alPrender : false));
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
