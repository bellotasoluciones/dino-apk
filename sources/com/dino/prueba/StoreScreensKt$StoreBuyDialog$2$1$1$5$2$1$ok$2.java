package com.dino.prueba;

import android.content.Context;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: StoreScreens.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.dino.prueba.StoreScreensKt$StoreBuyDialog$2$1$1$5$2$1$ok$2", f = "StoreScreens.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class StoreScreensKt$StoreBuyDialog$2$1$1$5$2$1$ok$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ StoreClient.Modulo $item;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StoreScreensKt$StoreBuyDialog$2$1$1$5$2$1$ok$2(Context context, StoreClient.Modulo modulo, Continuation<? super StoreScreensKt$StoreBuyDialog$2$1$1$5$2$1$ok$2> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$item = modulo;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StoreScreensKt$StoreBuyDialog$2$1$1$5$2$1$ok$2(this.$context, this.$item, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(Intrinsics.areEqual(StoreClient.INSTANCE.confirmar(this.$context, this.$item.getId()).optString("estado"), "comprado"));
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
