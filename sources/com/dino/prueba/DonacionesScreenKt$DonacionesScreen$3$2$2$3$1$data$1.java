package com.dino.prueba;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: DonacionesScreen.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lcom/dino/prueba/DonateClient$Estado;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.dino.prueba.DonacionesScreenKt$DonacionesScreen$3$2$2$3$1$data$1", f = "DonacionesScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class DonacionesScreenKt$DonacionesScreen$3$2$2$3$1$data$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DonateClient.Estado>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<String> $mensaje$delegate;
    final /* synthetic */ MutableState<String> $nombre$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DonacionesScreenKt$DonacionesScreen$3$2$2$3$1$data$1(Context context, MutableState<String> mutableState, MutableState<String> mutableState2, Continuation<? super DonacionesScreenKt$DonacionesScreen$3$2$2$3$1$data$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$nombre$delegate = mutableState;
        this.$mensaje$delegate = mutableState2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DonacionesScreenKt$DonacionesScreen$3$2$2$3$1$data$1(this.$context, this.$nombre$delegate, this.$mensaje$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super DonateClient.Estado> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                return DonateClient.INSTANCE.comentar(this.$context, kotlin.text.StringsKt.trim(DonacionesScreenKt.DonacionesScreen$lambda$22(this.$nombre$delegate)).toString(), kotlin.text.StringsKt.trim(DonacionesScreenKt.DonacionesScreen$lambda$25(this.$mensaje$delegate)).toString());
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
