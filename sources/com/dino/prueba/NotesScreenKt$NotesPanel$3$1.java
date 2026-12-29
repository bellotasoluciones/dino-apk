package com.dino.prueba;

import androidx.compose.runtime.MutableState;
import java.util.Collection;
import java.util.List;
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

/* JADX INFO: compiled from: NotesScreen.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.dino.prueba.NotesScreenKt$NotesPanel$3$1", f = "NotesScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class NotesScreenKt$NotesPanel$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<List<JSONObject>> $items$delegate;
    final /* synthetic */ MutableState<Boolean> $loaded$delegate;
    final /* synthetic */ MutableState<String> $reading$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NotesScreenKt$NotesPanel$3$1(MutableState<String> mutableState, MutableState<Boolean> mutableState2, MutableState<List<JSONObject>> mutableState3, Continuation<? super NotesScreenKt$NotesPanel$3$1> continuation) {
        super(2, continuation);
        this.$reading$delegate = mutableState;
        this.$loaded$delegate = mutableState2;
        this.$items$delegate = mutableState3;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NotesScreenKt$NotesPanel$3$1(this.$reading$delegate, this.$loaded$delegate, this.$items$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                if (NotesScreenKt.NotesPanel$lambda$64(this.$reading$delegate) != null && NotesScreenKt.NotesPanel$lambda$73(this.$loaded$delegate)) {
                    Iterable $this$none$iv = NotesScreenKt.NotesPanel$lambda$55(this.$items$delegate);
                    MutableState<String> mutableState = this.$reading$delegate;
                    boolean z = true;
                    if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
                        for (Object element$iv : $this$none$iv) {
                            JSONObject it = (JSONObject) element$iv;
                            if (Intrinsics.areEqual(it.optString("id"), NotesScreenKt.NotesPanel$lambda$64(mutableState))) {
                                z = false;
                            }
                        }
                    }
                    if (z) {
                        this.$reading$delegate.setValue(null);
                    }
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
