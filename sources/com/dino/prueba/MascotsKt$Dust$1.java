package com.dino.prueba;

import androidx.compose.runtime.MonotonicFrameClockKt;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableLongState;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.random.Random;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: Mascots.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.dino.prueba.MascotsKt$Dust$1", f = "Mascots.kt", i = {}, l = {92}, m = "invokeSuspend", n = {}, s = {})
final class MascotsKt$Dust$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableLongState $lastNanos$delegate;
    final /* synthetic */ MutableFloatState $now$delegate;
    final /* synthetic */ List<Speck> $specks;
    final /* synthetic */ float $spread;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MascotsKt$Dust$1(List<Speck> list, float f, MutableLongState mutableLongState, MutableFloatState mutableFloatState, Continuation<? super MascotsKt$Dust$1> continuation) {
        super(2, continuation);
        this.$specks = list;
        this.$spread = f;
        this.$lastNanos$delegate = mutableLongState;
        this.$now$delegate = mutableFloatState;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MascotsKt$Dust$1(this.$specks, this.$spread, this.$lastNanos$delegate, this.$now$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        final List<Speck> list;
        final float f;
        final MutableLongState mutableLongState;
        final MutableFloatState mutableFloatState;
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
            list = this.$specks;
            f = this.$spread;
            mutableLongState = this.$lastNanos$delegate;
            mutableFloatState = this.$now$delegate;
            this.label = 1;
        } while (MonotonicFrameClockKt.withFrameNanos(new Function1<Long, Unit>() { // from class: com.dino.prueba.MascotsKt$Dust$1.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                invoke(((Number) p1).longValue());
                return Unit.INSTANCE;
            }

            public final void invoke(long nanos) {
                float dt = MascotsKt.Dust_euL9pac$lambda$6(mutableLongState) == 0 ? 0.016666668f : RangesKt.coerceIn((nanos - MascotsKt.Dust_euL9pac$lambda$6(mutableLongState)) / 1.0E9f, 0.0f, 0.05f);
                mutableLongState.setLongValue(nanos);
                mutableFloatState.setFloatValue(nanos / 1.0E9f);
                float frames = 60.0f * dt;
                for (Speck speck : list) {
                    speck.setY(speck.getY() - (speck.getSpeed() * frames));
                    if (speck.getY() < 0.12f) {
                        speck.setY(0.78f);
                        speck.setX(((Random.Default.nextFloat() - 0.5f) * f) + 0.5f);
                    }
                }
            }
        }, (Continuation) this) != coroutine_suspended);
        return coroutine_suspended;
    }
}
