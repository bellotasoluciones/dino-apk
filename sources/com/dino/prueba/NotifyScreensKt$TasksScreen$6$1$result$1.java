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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

/* JADX INFO: compiled from: NotifyScreens.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.dino.prueba.NotifyScreensKt$TasksScreen$6$1$result$1", f = "NotifyScreens.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class NotifyScreensKt$TasksScreen$6$1$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ JSONObject $current;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NotifyScreensKt$TasksScreen$6$1$result$1(Context context, JSONObject jSONObject, Continuation<? super NotifyScreensKt$TasksScreen$6$1$result$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$current = jSONObject;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NotifyScreensKt$TasksScreen$6$1$result$1(this.$context, this.$current, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                TaskStore taskStore = TaskStore.INSTANCE;
                Context context = this.$context;
                String strOptString = this.$current.optString("id");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                return taskStore.test(context, strOptString);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
