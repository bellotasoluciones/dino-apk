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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: NotesScreen.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.dino.prueba.NotesScreenKt$NotesScreen$toggleMeeting$1$1$result$1", f = "NotesScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class NotesScreenKt$NotesScreen$toggleMeeting$1$1$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<Boolean> $meetingLive$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NotesScreenKt$NotesScreen$toggleMeeting$1$1$result$1(Context context, MutableState<Boolean> mutableState, Continuation<? super NotesScreenKt$NotesScreen$toggleMeeting$1$1$result$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$meetingLive$delegate = mutableState;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NotesScreenKt$NotesScreen$toggleMeeting$1$1$result$1(this.$context, this.$meetingLive$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) throws JSONException {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                if (NotesScreenKt.NotesScreen$lambda$28(this.$meetingLive$delegate)) {
                    MeetingNotes meetingNotes = MeetingNotes.INSTANCE;
                    Context context = this.$context;
                    JSONObject jSONObjectPut = new JSONObject().put("accion", "detener");
                    Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                    return meetingNotes.act(context, jSONObjectPut);
                }
                MeetingNotes meetingNotes2 = MeetingNotes.INSTANCE;
                Context context2 = this.$context;
                JSONObject jSONObjectPut2 = new JSONObject().put("accion", "iniciar").put("confirmado", true);
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "put(...)");
                return meetingNotes2.act(context2, jSONObjectPut2);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
