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

/* JADX INFO: compiled from: NotesScreen.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.dino.prueba.NotesScreenKt$NotesPanel$askDelete$2", f = "NotesScreen.kt", i = {}, l = {366}, m = "invokeSuspend", n = {}, s = {})
final class NotesScreenKt$NotesPanel$askDelete$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $id;
    final /* synthetic */ MutableState<List<JSONObject>> $items$delegate;
    final /* synthetic */ MutableState<Boolean> $loaded$delegate;
    final /* synthetic */ MutableState<String> $order$delegate;
    final /* synthetic */ MutableState<String> $reading$delegate;
    final /* synthetic */ CoroutineScope $scope;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NotesScreenKt$NotesPanel$askDelete$2(String str, Context context, MutableState<String> mutableState, CoroutineScope coroutineScope, MutableState<String> mutableState2, MutableState<List<JSONObject>> mutableState3, MutableState<Boolean> mutableState4, Continuation<? super NotesScreenKt$NotesPanel$askDelete$2> continuation) {
        super(2, continuation);
        this.$id = str;
        this.$context = context;
        this.$reading$delegate = mutableState;
        this.$scope = coroutineScope;
        this.$order$delegate = mutableState2;
        this.$items$delegate = mutableState3;
        this.$loaded$delegate = mutableState4;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NotesScreenKt$NotesPanel$askDelete$2(this.$id, this.$context, this.$reading$delegate, this.$scope, this.$order$delegate, this.$items$delegate, this.$loaded$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.dino.prueba.NotesScreenKt$NotesPanel$askDelete$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: NotesScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.dino.prueba.NotesScreenKt$NotesPanel$askDelete$2$1", f = "NotesScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $id;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Context context, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$id = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$context, this.$id, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    return Boxing.boxBoolean(NoteStore.INSTANCE.delete(this.$context, this.$id));
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object invokeSuspend(Object $result) {
        NotesScreenKt$NotesPanel$askDelete$2 notesScreenKt$NotesPanel$askDelete$2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                if (BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.$context, this.$id, null), (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                notesScreenKt$NotesPanel$askDelete$2 = this;
                break;
                break;
            case 1:
                notesScreenKt$NotesPanel$askDelete$2 = this;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (Intrinsics.areEqual(NotesScreenKt.NotesPanel$lambda$64(notesScreenKt$NotesPanel$askDelete$2.$reading$delegate), notesScreenKt$NotesPanel$askDelete$2.$id)) {
            notesScreenKt$NotesPanel$askDelete$2.$reading$delegate.setValue(null);
        }
        NotesScreenKt.NotesPanel$reload$75(notesScreenKt$NotesPanel$askDelete$2.$scope, notesScreenKt$NotesPanel$askDelete$2.$context, notesScreenKt$NotesPanel$askDelete$2.$order$delegate, notesScreenKt$NotesPanel$askDelete$2.$items$delegate, notesScreenKt$NotesPanel$askDelete$2.$loaded$delegate);
        return Unit.INSTANCE;
    }
}
