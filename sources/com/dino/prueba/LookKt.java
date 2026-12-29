package com.dino.prueba;

import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.text.font.Font;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontFamilyKt;
import androidx.compose.ui.text.font.FontKt;
import androidx.compose.ui.text.font.FontWeight;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Look.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r\"\u0011\u0010\u0000\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0011\u0010\u0004\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0003\"\u0011\u0010\u0006\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0003\"\u0011\u0010\b\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0003¨\u0006\u000e"}, d2 = {"BodyFont", "Landroidx/compose/ui/text/font/FontFamily;", "getBodyFont", "()Landroidx/compose/ui/text/font/FontFamily;", "DisplayFont", "getDisplayFont", "HindiBody", "getHindiBody", "HindiDisplay", "getHindiDisplay", "paletteOf", "Lcom/dino/prueba/Palette;", "kind", "Lcom/dino/prueba/MascotKind;", "app_debug"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class LookKt {
    private static final FontFamily DisplayFont = FontFamilyKt.FontFamily(new Font[]{FontKt.Font-YpTlLL0$default(R.font.nunito_semibold, FontWeight.Companion.getSemiBold(), 0, 0, 12, (Object) null)});
    private static final FontFamily BodyFont = FontFamilyKt.FontFamily(new Font[]{FontKt.Font-YpTlLL0$default(R.font.plusjakartasans_regular, FontWeight.Companion.getNormal(), 0, 0, 12, (Object) null)});
    private static final FontFamily HindiDisplay = FontFamilyKt.FontFamily(new Font[]{FontKt.Font-YpTlLL0$default(R.font.noto_sans_devanagari_semibold, FontWeight.Companion.getSemiBold(), 0, 0, 12, (Object) null)});
    private static final FontFamily HindiBody = FontFamilyKt.FontFamily(new Font[]{FontKt.Font-YpTlLL0$default(R.font.noto_sans_devanagari, FontWeight.Companion.getNormal(), 0, 0, 12, (Object) null)});

    /* JADX INFO: compiled from: Look.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MascotKind.values().length];
            try {
                iArr[MascotKind.Dino.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[MascotKind.Luna.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[MascotKind.Panter.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[MascotKind.Atlas.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[MascotKind.Sara.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Palette paletteOf(MascotKind kind) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(kind, "kind");
        switch (WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]) {
            case 1:
                return new Palette(ColorKt.Color(4278915085L), ColorKt.Color(4279112720L), ColorKt.Color(4279771419L), ColorKt.Color(4293850863L), ColorKt.Color(4286550661L), ColorKt.Color(4286502560L), ColorKt.Color(4278985750L), ColorKt.Color(4293954092L), null);
            case 2:
                return new Palette(ColorKt.Color(4278848794L), ColorKt.Color(4279046434L), ColorKt.Color(4279771190L), ColorKt.Color(4293849595L), ColorKt.Color(4286679464L), ColorKt.Color(4290036724L), ColorKt.Color(4279310138L), ColorKt.Color(4294099546L), null);
            case 3:
                return new Palette(ColorKt.Color(4279044882L), ColorKt.Color(4279307799L), ColorKt.Color(4280162599L), ColorKt.Color(4294242040L), ColorKt.Color(4287266710L), ColorKt.Color(4294099278L), ColorKt.Color(4280950021L), ColorKt.Color(4294930321L), null);
            case 4:
                return new Palette(ColorKt.Color(4278653976L), ColorKt.Color(4278984228L), ColorKt.Color(4279644216L), ColorKt.Color(4294373864L), ColorKt.Color(4287273622L), ColorKt.Color(4294941244L), ColorKt.Color(4280947720L), ColorKt.Color(4286573055L), null);
            case 5:
                return new Palette(ColorKt.Color(4279504412L), ColorKt.Color(4279898662L), ColorKt.Color(4280424498L), ColorKt.Color(4294373883L), ColorKt.Color(4288318127L), ColorKt.Color(4284169352L), ColorKt.Color(4294439676L), ColorKt.Color(4290222816L), null);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final FontFamily getDisplayFont() {
        return DisplayFont;
    }

    public static final FontFamily getBodyFont() {
        return BodyFont;
    }

    public static final FontFamily getHindiDisplay() {
        return HindiDisplay;
    }

    public static final FontFamily getHindiBody() {
        return HindiBody;
    }
}
