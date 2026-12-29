package com.dino.prueba;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import java.util.List;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONObject;

/* JADX INFO: compiled from: NotifyScreens.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.dino.prueba.NotifyScreensKt$TasksScreen$reload$1", f = "NotifyScreens.kt", i = {}, l = {122, 123}, m = "invokeSuspend", n = {}, s = {})
final class NotifyScreensKt$TasksScreen$reload$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<List<JSONObject>> $tasks$delegate;
    final /* synthetic */ MutableState<Boolean> $telegramBought$delegate;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NotifyScreensKt$TasksScreen$reload$1(Context context, MutableState<List<JSONObject>> mutableState, MutableState<Boolean> mutableState2, Continuation<? super NotifyScreensKt$TasksScreen$reload$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$tasks$delegate = mutableState;
        this.$telegramBought$delegate = mutableState2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NotifyScreensKt$TasksScreen$reload$1(this.$context, this.$tasks$delegate, this.$telegramBought$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.dino.prueba.NotifyScreensKt$TasksScreen$reload$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: NotifyScreens.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "Lorg/json/JSONObject;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.dino.prueba.NotifyScreensKt$TasksScreen$reload$1$1", f = "NotifyScreens.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends JSONObject>>, Object> {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Context context, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$context, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends JSONObject>> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    return TaskStore.INSTANCE.list(this.$context);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0077 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:15:0x0078  */
    public final Object invokeSuspend(Object $result) {
        MutableState<List<JSONObject>> mutableState;
        NotifyScreensKt$TasksScreen$reload$1 notifyScreensKt$TasksScreen$reload$1;
        MutableState<Boolean> mutableState2;
        Object objWithContext;
        MutableState<Boolean> mutableState3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                MutableState<List<JSONObject>> mutableState4 = this.$tasks$delegate;
                this.L$0 = mutableState4;
                this.label = 1;
                Object objWithContext2 = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.$context, null), (Continuation) this);
                if (objWithContext2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objWithContext2;
                mutableState = mutableState4;
                notifyScreensKt$TasksScreen$reload$1 = this;
                mutableState.setValue((List) $result);
                mutableState2 = notifyScreensKt$TasksScreen$reload$1.$telegramBought$delegate;
                notifyScreensKt$TasksScreen$reload$1.L$0 = mutableState2;
                notifyScreensKt$TasksScreen$reload$1.label = 2;
                objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(notifyScreensKt$TasksScreen$reload$1.$context, null), (Continuation) notifyScreensKt$TasksScreen$reload$1);
                if (objWithContext == coroutine_suspended) {
                    mutableState3 = mutableState2;
                    $result = objWithContext;
                    NotifyScreensKt.TasksScreen$lambda$34(mutableState3, ((Boolean) $result).booleanValue());
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            case 1:
                MutableState<List<JSONObject>> mutableState5 = (MutableState) this.L$0;
                ResultKt.throwOnFailure($result);
                mutableState = mutableState5;
                notifyScreensKt$TasksScreen$reload$1 = this;
                mutableState.setValue((List) $result);
                mutableState2 = notifyScreensKt$TasksScreen$reload$1.$telegramBought$delegate;
                notifyScreensKt$TasksScreen$reload$1.L$0 = mutableState2;
                notifyScreensKt$TasksScreen$reload$1.label = 2;
                objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(notifyScreensKt$TasksScreen$reload$1.$context, null), (Continuation) notifyScreensKt$TasksScreen$reload$1);
                if (objWithContext == coroutine_suspended) {
                    mutableState3 = mutableState2;
                    $result = objWithContext;
                    NotifyScreensKt.TasksScreen$lambda$34(mutableState3, ((Boolean) $result).booleanValue());
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            case 2:
                MutableState<Boolean> mutableState6 = (MutableState) this.L$0;
                ResultKt.throwOnFailure($result);
                mutableState3 = mutableState6;
                NotifyScreensKt.TasksScreen$lambda$34(mutableState3, ((Boolean) $result).booleanValue());
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.dino.prueba.NotifyScreensKt$TasksScreen$reload$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: NotifyScreens.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.dino.prueba.NotifyScreensKt$TasksScreen$reload$1$2", f = "NotifyScreens.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Context context, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$context, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    return Boxing.boxBoolean(Intrinsics.areEqual(Shop.INSTANCE.revisar(this.$context, "telegram").getEstado(), "comprado"));
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }
}
