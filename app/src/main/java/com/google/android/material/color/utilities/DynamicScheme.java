package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class DynamicScheme {
    public final double contrastLevel;
    public final TonalPalette errorPalette;
    public final boolean isDark;
    public final TonalPalette neutralPalette;
    public final TonalPalette neutralVariantPalette;
    public final TonalPalette primaryPalette;
    public final TonalPalette secondaryPalette;
    public final int sourceColorArgb;
    public final Hct sourceColorHct;
    public final TonalPalette tertiaryPalette;
    public final Variant variant;

    public DynamicScheme(Hct r3, Variant r4, boolean r5, double r6, TonalPalette r7, TonalPalette r8, TonalPalette r9, TonalPalette r10, TonalPalette r11) {
        this.sourceColorArgb = r3.toInt();
        this.sourceColorHct = r3;
        this.variant = r4;
        this.isDark = r5;
        this.contrastLevel = r6;
        this.primaryPalette = r7;
        this.secondaryPalette = r8;
        this.tertiaryPalette = r9;
        this.neutralPalette = r10;
        this.neutralVariantPalette = r11;
        this.errorPalette = TonalPalette.fromHueAndChroma(25.0d, 84.0d);
    }

    public static double getRotatedHue(Hct r8, double[] r9, double[] r10) {
        double r3 = r8.getHue();
        int r4 = 0;
        if (r10.length == 1) goto L5;
        int r11 = r9.length;
    L8:
        if (r4 > (r11 - 2)) goto L16;
        double r5 = r9[r4];
        int r6 = r4 + 1;
        double r7 = r9[r6];
        if (r5 >= r3) goto L15;
        if (r3 >= r7) goto L15;
        return MathUtils.sanitizeDegreesDouble(r3 + r10[r4]);
    L15:
        r4 = r6;
        goto L8
    L16:
        return r3;
    L5:
        return MathUtils.sanitizeDegreesDouble(r3 + r10[0]);
    }
}
