package com.dino.prueba;

import android.content.Context;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TelegramBot.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.dino.prueba.TelegramBot$decir$reply$1", f = "TelegramBot.kt", i = {}, l = {438}, m = "invokeSuspend", n = {}, s = {})
final class TelegramBot$decir$reply$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ List<Pair<String, String>> $historial;
    final /* synthetic */ List<ChatImage> $images;
    final /* synthetic */ String $nombre;
    final /* synthetic */ UserStore $store;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TelegramBot$decir$reply$1(UserStore userStore, Context context, List<Pair<String, String>> list, String str, List<ChatImage> list2, Continuation<? super TelegramBot$decir$reply$1> continuation) {
        super(2, continuation);
        this.$store = userStore;
        this.$context = context;
        this.$historial = list;
        this.$nombre = str;
        this.$images = list2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TelegramBot$decir$reply$1(this.$store, this.$context, this.$historial, this.$nombre, this.$images, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objAsk = new GeminiClient(this.$store, new PhoneTools(this.$context)).ask(CollectionsKt.toList(this.$historial), this.$nombre, this.$images, true, new Function1<String, Unit>() { // from class: com.dino.prueba.TelegramBot$decir$reply$1.1
                    public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                        invoke((String) p1);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(String it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                    }
                }, (Continuation) this);
                return objAsk == coroutine_suspended ? coroutine_suspended : objAsk;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
