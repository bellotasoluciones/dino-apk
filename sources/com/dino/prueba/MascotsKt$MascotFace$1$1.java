package com.dino.prueba;

import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: Mascots.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.dino.prueba.MascotsKt$MascotFace$1$1", f = "Mascots.kt", i = {}, l = {230, 232}, m = "invokeSuspend", n = {}, s = {})
final class MascotsKt$MascotFace$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $blink$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MascotsKt$MascotFace$1$1(MutableState<Boolean> mutableState, Continuation<? super MascotsKt$MascotFace$1$1> continuation) {
        super(2, continuation);
        this.$blink$delegate = mutableState;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MascotsKt$MascotFace$1$1(this.$blink$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0041 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x0055 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0053 -> B:15:0x0056). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:8:0x001d
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 1
            r3 = 0
            switch(r1) {
                case 0: goto L1d;
                case 1: goto L18;
                case 2: goto L13;
                default: goto Lb;
            }
        Lb:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L13:
            r1 = r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto L56
        L18:
            r1 = r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto L42
        L1d:
            kotlin.ResultKt.throwOnFailure(r9)
            r1 = r8
        L21:
            r4 = 2200(0x898, float:3.083E-42)
            long r4 = (long) r4
            kotlin.ranges.IntRange r6 = new kotlin.ranges.IntRange
            r7 = 3000(0xbb8, float:4.204E-42)
            r6.<init>(r3, r7)
            kotlin.random.Random$Default r7 = kotlin.random.Random.Default
            kotlin.random.Random r7 = (kotlin.random.Random) r7
            int r6 = kotlin.ranges.RangesKt.random(r6, r7)
            long r6 = (long) r6
            long r4 = r4 + r6
            r6 = r1
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            r1.label = r2
            java.lang.Object r4 = kotlinx.coroutines.DelayKt.delay(r4, r6)
            if (r4 != r0) goto L42
            return r0
        L42:
            androidx.compose.runtime.MutableState<java.lang.Boolean> r4 = r1.$blink$delegate
            com.dino.prueba.MascotsKt.access$MascotFace$lambda$17(r4, r2)
            r4 = r1
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r5 = 2
            r1.label = r5
            r5 = 140(0x8c, double:6.9E-322)
            java.lang.Object r4 = kotlinx.coroutines.DelayKt.delay(r5, r4)
            if (r4 != r0) goto L56
            return r0
        L56:
            androidx.compose.runtime.MutableState<java.lang.Boolean> r4 = r1.$blink$delegate
            com.dino.prueba.MascotsKt.access$MascotFace$lambda$17(r4, r3)
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: com.dino.prueba.MascotsKt$MascotFace$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
