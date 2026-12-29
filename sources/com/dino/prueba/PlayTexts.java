package com.dino.prueba;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Strings.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\rJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0010R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/dino/prueba/PlayTexts;", "", "()V", "en", "Lcom/dino/prueba/PlayText;", "getEn", "()Lcom/dino/prueba/PlayText;", "es", "getEs", "hi", "getHi", "of", "t", "Lcom/dino/prueba/UiText;", "play", "", "Lcom/dino/prueba/MascotPlay;", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PlayTexts {
    public static final int $stable = 0;
    public static final PlayTexts INSTANCE = new PlayTexts();
    private static final PlayText es = new PlayText("Dormitando", "Escribiendo", "Jugando con la pelota", "Dando un paseo", "Bailando", "Estirándose", "Mirando por ahí", "Tocando");
    private static final PlayText en = new PlayText("Dozing", "Writing", "Playing with a ball", "Taking a walk", "Dancing", "Stretching", "Looking around", "Knocking");
    private static final PlayText hi = new PlayText("ऊँघ रहा है", "लिख रहा है", "गेंद से खेल रहा है", "टहल रहा है", "नाच रहा है", "अंगड़ाई ले रहा है", "इधर-उधर देख रहा है", "खटखटा रहा है");

    /* JADX INFO: compiled from: Strings.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MascotPlay.values().length];
            try {
                iArr[MascotPlay.Ball.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[MascotPlay.Wander.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[MascotPlay.Dance.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[MascotPlay.Stretch.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[MascotPlay.Look.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[MascotPlay.Knock.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr[MascotPlay.Rest.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private PlayTexts() {
    }

    public final PlayText getEs() {
        return es;
    }

    public final PlayText getEn() {
        return en;
    }

    public final PlayText getHi() {
        return hi;
    }

    public final PlayText of(UiText t) {
        Intrinsics.checkNotNullParameter(t, "t");
        if (t == Texts.INSTANCE.getEn()) {
            return en;
        }
        return t == Texts.INSTANCE.getHi() ? hi : es;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final String play(UiText t, MascotPlay play) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(t, "t");
        Intrinsics.checkNotNullParameter(play, "play");
        switch (WhenMappings.$EnumSwitchMapping$0[play.ordinal()]) {
            case 1:
                return of(t).getBall();
            case 2:
                return of(t).getWander();
            case 3:
                return of(t).getDance();
            case 4:
                return of(t).getStretch();
            case 5:
                return of(t).getLook();
            case 6:
                return of(t).getKnock();
            case 7:
                return "";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
