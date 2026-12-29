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

/* JADX INFO: compiled from: DinoApp.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.dino.prueba.DinoAppKt$DinoApp$19$1", f = "DinoApp.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class DinoAppKt$DinoApp$19$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $calling;
    final /* synthetic */ boolean $connecting;
    final /* synthetic */ Place $place;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DinoAppKt$DinoApp$19$1(boolean z, boolean z2, Place place, Continuation<? super DinoAppKt$DinoApp$19$1> continuation) {
        super(2, continuation);
        this.$calling = z;
        this.$connecting = z2;
        this.$place = place;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DinoAppKt$DinoApp$19$1(this.$calling, this.$connecting, this.$place, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                AlertHub.INSTANCE.setCalling(this.$calling || this.$connecting);
                AlertHub.INSTANCE.setChatting(this.$place == Place.Chat);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
