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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: NotesScreen.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.dino.prueba.NotesScreenKt$NotesPanel$2$1", f = "NotesScreen.kt", i = {}, l = {337}, m = "invokeSuspend", n = {}, s = {})
final class NotesScreenKt$NotesPanel$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $folder$delegate;
    final /* synthetic */ String $highlight;
    final /* synthetic */ MutableState<String> $lit$delegate;
    final /* synthetic */ MutableState<String> $order$delegate;
    final /* synthetic */ String $orderHint;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NotesScreenKt$NotesPanel$2$1(String str, String str2, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, Continuation<? super NotesScreenKt$NotesPanel$2$1> continuation) {
        super(2, continuation);
        this.$orderHint = str;
        this.$highlight = str2;
        this.$order$delegate = mutableState;
        this.$lit$delegate = mutableState2;
        this.$folder$delegate = mutableState3;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NotesScreenKt$NotesPanel$2$1(this.$orderHint, this.$highlight, this.$order$delegate, this.$lit$delegate, this.$folder$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        NotesScreenKt$NotesPanel$2$1 notesScreenKt$NotesPanel$2$1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (Intrinsics.areEqual(this.$orderHint, "fecha") || Intrinsics.areEqual(this.$orderHint, "nombre")) {
                    this.$order$delegate.setValue(this.$orderHint);
                }
                this.$lit$delegate.setValue(this.$highlight);
                if (!kotlin.text.StringsKt.isBlank(this.$highlight)) {
                    this.$folder$delegate.setValue(null);
                }
                this.label = 1;
                if (DelayKt.delay(6000L, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                notesScreenKt$NotesPanel$2$1 = this;
                break;
                break;
            case 1:
                notesScreenKt$NotesPanel$2$1 = this;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        notesScreenKt$NotesPanel$2$1.$lit$delegate.setValue("");
        return Unit.INSTANCE;
    }
}
