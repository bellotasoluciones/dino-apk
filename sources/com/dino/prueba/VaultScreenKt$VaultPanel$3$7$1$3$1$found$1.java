package com.dino.prueba;

import android.content.Context;
import kotlin.Metadata;
import kotlin.Pair;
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
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0012\n\u0002\u0018\u0002\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001*\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.dino.prueba.VaultScreenKt$VaultPanel$3$7$1$3$1$found$1", f = "VaultScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class VaultScreenKt$VaultPanel$3$7$1$3$1$found$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends String, ? extends byte[]>>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ VaultStore.Item $item;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VaultScreenKt$VaultPanel$3$7$1$3$1$found$1(Context context, VaultStore.Item item, Continuation<? super VaultScreenKt$VaultPanel$3$7$1$3$1$found$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$item = item;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VaultScreenKt$VaultPanel$3$7$1$3$1$found$1(this.$context, this.$item, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<String, byte[]>> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                return VaultStore.INSTANCE.leerArchivo(this.$context, this.$item.getId());
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
