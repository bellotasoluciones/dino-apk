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

/* JADX INFO: compiled from: VaultScreen.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lcom/dino/prueba/VaultStore$Acceso;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.dino.prueba.VaultScreenKt$VaultPanel$3$7$1$4$1$data$1", f = "VaultScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class VaultScreenKt$VaultPanel$3$7$1$4$1$data$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super VaultStore.Acceso>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ VaultStore.Item $item;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VaultScreenKt$VaultPanel$3$7$1$4$1$data$1(Context context, VaultStore.Item item, Continuation<? super VaultScreenKt$VaultPanel$3$7$1$4$1$data$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$item = item;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VaultScreenKt$VaultPanel$3$7$1$4$1$data$1(this.$context, this.$item, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super VaultStore.Acceso> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                return VaultStore.INSTANCE.verAcceso(this.$context, this.$item.getId());
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
