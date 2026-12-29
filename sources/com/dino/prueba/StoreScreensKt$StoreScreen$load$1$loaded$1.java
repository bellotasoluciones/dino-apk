package com.dino.prueba;

import android.content.Context;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: StoreScreens.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "Lcom/dino/prueba/StoreClient$Modulo;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.dino.prueba.StoreScreensKt$StoreScreen$load$1$loaded$1", f = "StoreScreens.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class StoreScreensKt$StoreScreen$load$1$loaded$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends StoreClient.Modulo>>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $lang;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StoreScreensKt$StoreScreen$load$1$loaded$1(Context context, String str, Continuation<? super StoreScreensKt$StoreScreen$load$1$loaded$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$lang = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StoreScreensKt$StoreScreen$load$1$loaded$1(this.$context, this.$lang, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<StoreClient.Modulo>> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                return StoreClient.INSTANCE.cargarCatalogo(this.$context, this.$lang);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
