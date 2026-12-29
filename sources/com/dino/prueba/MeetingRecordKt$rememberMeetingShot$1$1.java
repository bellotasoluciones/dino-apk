package com.dino.prueba;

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
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: MeetingRecord.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.dino.prueba.MeetingRecordKt$rememberMeetingShot$1$1", f = "MeetingRecord.kt", i = {}, l = {82}, m = "invokeSuspend", n = {}, s = {})
final class MeetingRecordKt$rememberMeetingShot$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<MeetingNotes.Shot> $shot$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MeetingRecordKt$rememberMeetingShot$1$1(MutableState<MeetingNotes.Shot> mutableState, Continuation<? super MeetingRecordKt$rememberMeetingShot$1$1> continuation) {
        super(2, continuation);
        this.$shot$delegate = mutableState;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MeetingRecordKt$rememberMeetingShot$1$1(this.$shot$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        do {
            this.$shot$delegate.setValue(MeetingNotes.INSTANCE.shot());
            this.label = 1;
        } while (DelayKt.delay(70L, (Continuation) this) != coroutine_suspended);
        return coroutine_suspended;
    }
}
