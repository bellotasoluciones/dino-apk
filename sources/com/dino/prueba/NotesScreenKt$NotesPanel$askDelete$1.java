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
@DebugMetadata(c = "com.dino.prueba.NotesScreenKt$NotesPanel$askDelete$1", f = "NotesScreen.kt", i = {}, l = {359}, m = "invokeSuspend", n = {}, s = {})
final class NotesScreenKt$NotesPanel$askDelete$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $id;
    final /* synthetic */ MutableState<String> $sure$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NotesScreenKt$NotesPanel$askDelete$1(String str, MutableState<String> mutableState, Continuation<? super NotesScreenKt$NotesPanel$askDelete$1> continuation) {
        super(2, continuation);
        this.$id = str;
        this.$sure$delegate = mutableState;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NotesScreenKt$NotesPanel$askDelete$1(this.$id, this.$sure$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        NotesScreenKt$NotesPanel$askDelete$1 notesScreenKt$NotesPanel$askDelete$1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                if (DelayKt.delay(3500L, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                notesScreenKt$NotesPanel$askDelete$1 = this;
                break;
                break;
            case 1:
                notesScreenKt$NotesPanel$askDelete$1 = this;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (Intrinsics.areEqual(NotesScreenKt.NotesPanel$lambda$67(notesScreenKt$NotesPanel$askDelete$1.$sure$delegate), notesScreenKt$NotesPanel$askDelete$1.$id)) {
            notesScreenKt$NotesPanel$askDelete$1.$sure$delegate.setValue("");
        }
        return Unit.INSTANCE;
    }
}
