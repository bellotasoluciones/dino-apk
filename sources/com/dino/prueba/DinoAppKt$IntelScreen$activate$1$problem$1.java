package com.dino.prueba;

import kotlin.Metadata;
import kotlin.Result;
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
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.dino.prueba.DinoAppKt$IntelScreen$activate$1$problem$1", f = "DinoApp.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class DinoAppKt$IntelScreen$activate$1$problem$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ String $provider;
    final /* synthetic */ String $secret;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DinoAppKt$IntelScreen$activate$1$problem$1(String str, String str2, Continuation<? super DinoAppKt$IntelScreen$activate$1$problem$1> continuation) {
        super(2, continuation);
        this.$provider = str;
        this.$secret = str2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Continuation<Unit> dinoAppKt$IntelScreen$activate$1$problem$1 = new DinoAppKt$IntelScreen$activate$1$problem$1(this.$provider, this.$secret, continuation);
        dinoAppKt$IntelScreen$activate$1$problem$1.L$0 = obj;
        return dinoAppKt$IntelScreen$activate$1$problem$1;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                String str = this.$provider;
                String str2 = this.$secret;
                try {
                    Result.Companion companion = Result.Companion;
                    obj2 = Result.constructor-impl(SetupNet.INSTANCE.probe(str, str2));
                    break;
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                }
                return Result.exceptionOrNull-impl(obj2) == null ? obj2 : "fail";
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
