package com.dino.prueba;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONObject;

/* JADX INFO: compiled from: NotesScreen.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.dino.prueba.NotesScreenKt$NotesPanel$reload$1", f = "NotesScreen.kt", i = {}, l = {322}, m = "invokeSuspend", n = {}, s = {})
final class NotesScreenKt$NotesPanel$reload$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<List<JSONObject>> $items$delegate;
    final /* synthetic */ MutableState<Boolean> $loaded$delegate;
    final /* synthetic */ MutableState<String> $order$delegate;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NotesScreenKt$NotesPanel$reload$1(Context context, MutableState<String> mutableState, MutableState<List<JSONObject>> mutableState2, MutableState<Boolean> mutableState3, Continuation<? super NotesScreenKt$NotesPanel$reload$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$order$delegate = mutableState;
        this.$items$delegate = mutableState2;
        this.$loaded$delegate = mutableState3;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NotesScreenKt$NotesPanel$reload$1(this.$context, this.$order$delegate, this.$items$delegate, this.$loaded$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.dino.prueba.NotesScreenKt$NotesPanel$reload$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: NotesScreen.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "Lorg/json/JSONObject;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.dino.prueba.NotesScreenKt$NotesPanel$reload$1$1", f = "NotesScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends JSONObject>>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ MutableState<String> $order$delegate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Context context, MutableState<String> mutableState, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$order$delegate = mutableState;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$context, this.$order$delegate, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends JSONObject>> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    return NoteStore.INSTANCE.list(this.$context, null, NotesScreenKt.NotesPanel$lambda$58(this.$order$delegate));
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object invokeSuspend(Object $result) {
        NotesScreenKt$NotesPanel$reload$1 notesScreenKt$NotesPanel$reload$1;
        MutableState<List<JSONObject>> mutableState;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                notesScreenKt$NotesPanel$reload$1 = this;
                mutableState = notesScreenKt$NotesPanel$reload$1.$items$delegate;
                notesScreenKt$NotesPanel$reload$1.L$0 = mutableState;
                notesScreenKt$NotesPanel$reload$1.label = 1;
                Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(notesScreenKt$NotesPanel$reload$1.$context, notesScreenKt$NotesPanel$reload$1.$order$delegate, null), (Continuation) notesScreenKt$NotesPanel$reload$1);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objWithContext;
                break;
            case 1:
                MutableState<List<JSONObject>> mutableState2 = (MutableState) this.L$0;
                ResultKt.throwOnFailure($result);
                mutableState = mutableState2;
                notesScreenKt$NotesPanel$reload$1 = this;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        mutableState.setValue((List) $result);
        NotesScreenKt.NotesPanel$lambda$74(notesScreenKt$NotesPanel$reload$1.$loaded$delegate, true);
        return Unit.INSTANCE;
    }
}
