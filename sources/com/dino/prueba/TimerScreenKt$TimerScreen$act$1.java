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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONObject;

/* JADX INFO: compiled from: TimerScreen.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.dino.prueba.TimerScreenKt$TimerScreen$act$1", f = "TimerScreen.kt", i = {}, l = {101}, m = "invokeSuspend", n = {}, s = {})
final class TimerScreenKt$TimerScreen$act$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $block;
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<String> $error$delegate;
    final /* synthetic */ MutableState<JSONObject> $item$delegate;
    final /* synthetic */ CoroutineScope $scope;
    final /* synthetic */ TimerTexts $t;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TimerScreenKt$TimerScreen$act$1(TimerTexts timerTexts, Function0<Unit> function0, CoroutineScope coroutineScope, Context context, MutableState<JSONObject> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, Continuation<? super TimerScreenKt$TimerScreen$act$1> continuation) {
        super(2, continuation);
        this.$t = timerTexts;
        this.$block = function0;
        this.$scope = coroutineScope;
        this.$context = context;
        this.$item$delegate = mutableState;
        this.$error$delegate = mutableState2;
        this.$busy$delegate = mutableState3;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TimerScreenKt$TimerScreen$act$1(this.$t, this.$block, this.$scope, this.$context, this.$item$delegate, this.$error$delegate, this.$busy$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x005f A[Catch: all -> 0x0017, TryCatch #1 {all -> 0x0017, blocks: (B:7:0x0013, B:18:0x003f, B:24:0x0057, B:26:0x005f, B:28:0x0069, B:29:0x006f, B:32:0x0079, B:31:0x0073), top: B:38:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0069 A[Catch: all -> 0x0017, TryCatch #1 {all -> 0x0017, blocks: (B:7:0x0013, B:18:0x003f, B:24:0x0057, B:26:0x005f, B:28:0x0069, B:29:0x006f, B:32:0x0079, B:31:0x0073), top: B:38:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0073 A[Catch: all -> 0x0017, TryCatch #1 {all -> 0x0017, blocks: (B:7:0x0013, B:18:0x003f, B:24:0x0057, B:26:0x005f, B:28:0x0069, B:29:0x006f, B:32:0x0079, B:31:0x0073), top: B:38:0x0013 }] */
    public final Object invokeSuspend(Object $result) throws Throwable {
        Throwable th;
        TimerScreenKt$TimerScreen$act$1 timerScreenKt$TimerScreen$act$1;
        Exception caught;
        String message;
        String fail;
        String fail2;
        TimerTexts timerTexts;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                try {
                    this.label = 1;
                    if (BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.$block, null), (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    timerScreenKt$TimerScreen$act$1 = this;
                    TimerScreenKt.TimerScreen$reload(timerScreenKt$TimerScreen$act$1.$scope, timerScreenKt$TimerScreen$act$1.$context, timerScreenKt$TimerScreen$act$1.$item$delegate);
                    TimerScreenKt.TimerScreen$lambda$26(timerScreenKt$TimerScreen$act$1.$busy$delegate, false);
                    return Unit.INSTANCE;
                } catch (Exception e) {
                    caught = e;
                    timerScreenKt$TimerScreen$act$1 = this;
                    MutableState<String> mutableState = timerScreenKt$TimerScreen$act$1.$error$delegate;
                    message = caught.getMessage();
                    if (message != null) {
                        fail2 = message;
                        timerTexts = timerScreenKt$TimerScreen$act$1.$t;
                        if (kotlin.text.StringsKt.isBlank(fail2)) {
                            fail2 = timerTexts.getFail();
                        }
                        fail = fail2;
                        if (fail == null) {
                            fail = timerScreenKt$TimerScreen$act$1.$t.getFail();
                        }
                    } else {
                        fail = timerScreenKt$TimerScreen$act$1.$t.getFail();
                    }
                    mutableState.setValue(fail);
                    TimerScreenKt.TimerScreen$reload(timerScreenKt$TimerScreen$act$1.$scope, timerScreenKt$TimerScreen$act$1.$context, timerScreenKt$TimerScreen$act$1.$item$delegate);
                } catch (Throwable th2) {
                    th = th2;
                    timerScreenKt$TimerScreen$act$1 = this;
                    TimerScreenKt.TimerScreen$lambda$26(timerScreenKt$TimerScreen$act$1.$busy$delegate, false);
                    throw th;
                }
                break;
            case 1:
                timerScreenKt$TimerScreen$act$1 = this;
                try {
                    try {
                        ResultKt.throwOnFailure($result);
                        TimerScreenKt.TimerScreen$reload(timerScreenKt$TimerScreen$act$1.$scope, timerScreenKt$TimerScreen$act$1.$context, timerScreenKt$TimerScreen$act$1.$item$delegate);
                        break;
                    } catch (Exception e2) {
                        caught = e2;
                        MutableState<String> mutableState2 = timerScreenKt$TimerScreen$act$1.$error$delegate;
                        message = caught.getMessage();
                        if (message != null) {
                            fail2 = message;
                            timerTexts = timerScreenKt$TimerScreen$act$1.$t;
                            if (kotlin.text.StringsKt.isBlank(fail2)) {
                                fail2 = timerTexts.getFail();
                            }
                            fail = fail2;
                            if (fail == null) {
                                fail = timerScreenKt$TimerScreen$act$1.$t.getFail();
                            }
                        } else {
                            fail = timerScreenKt$TimerScreen$act$1.$t.getFail();
                        }
                        mutableState2.setValue(fail);
                        TimerScreenKt.TimerScreen$reload(timerScreenKt$TimerScreen$act$1.$scope, timerScreenKt$TimerScreen$act$1.$context, timerScreenKt$TimerScreen$act$1.$item$delegate);
                        break;
                    }
                    TimerScreenKt.TimerScreen$lambda$26(timerScreenKt$TimerScreen$act$1.$busy$delegate, false);
                    return Unit.INSTANCE;
                } catch (Throwable th3) {
                    th = th3;
                    TimerScreenKt.TimerScreen$lambda$26(timerScreenKt$TimerScreen$act$1.$busy$delegate, false);
                    throw th;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.dino.prueba.TimerScreenKt$TimerScreen$act$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: TimerScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.dino.prueba.TimerScreenKt$TimerScreen$act$1$1", f = "TimerScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Function0<Unit> function0, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$block = function0;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$block, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    this.$block.invoke();
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }
}
