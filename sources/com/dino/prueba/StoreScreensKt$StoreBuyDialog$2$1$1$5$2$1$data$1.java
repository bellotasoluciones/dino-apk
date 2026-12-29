package com.dino.prueba;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

/* JADX INFO: compiled from: StoreScreens.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lorg/json/JSONObject;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.dino.prueba.StoreScreensKt$StoreBuyDialog$2$1$1$5$2$1$data$1", f = "StoreScreens.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class StoreScreensKt$StoreBuyDialog$2$1$1$5$2$1$data$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super JSONObject>, Object> {
    final /* synthetic */ String $code;
    final /* synthetic */ StoreClient.Modulo $item;
    final /* synthetic */ String $pc;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StoreScreensKt$StoreBuyDialog$2$1$1$5$2$1$data$1(String str, StoreClient.Modulo modulo, String str2, Continuation<? super StoreScreensKt$StoreBuyDialog$2$1$1$5$2$1$data$1> continuation) {
        super(2, continuation);
        this.$pc = str;
        this.$item = modulo;
        this.$code = str2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StoreScreensKt$StoreBuyDialog$2$1$1$5$2$1$data$1(this.$pc, this.$item, this.$code, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super JSONObject> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                return StoreClient.INSTANCE.cupon(this.$pc, this.$item.getId(), this.$code);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
