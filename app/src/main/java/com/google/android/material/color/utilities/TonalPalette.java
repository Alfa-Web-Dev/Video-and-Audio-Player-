package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class TonalPalette {
    Map<Integer, Integer> cache;
    double chroma;
    double hue;
    Hct keyColor;

    private TonalPalette(double r3, double r4, Hct r6) {
        this.cache = new HashMap();
        this.hue = r3;
        this.chroma = r4;
        this.keyColor = r6;
    }

    private static Hct createKeyColor(double r15, double r17) {
        Hct r6 = Hct.from(r15, r17, 50.0d);
        double r3 = Math.abs(r6.getChroma() - r17);
        double r13 = 1.0d;
    L4:
        if (r13 >= 50.0d) goto L15;
        if (Math.round(r17) == Math.round(r6.getChroma())) goto L15;
        Hct r11 = Hct.from(r15, r17, 50.0d + r13);
        double r7 = Math.abs(r11.getChroma() - r17);
        if (r7 >= r3) goto L11;
        r3 = r7;
        r6 = r11;
    L11:
        Hct r12 = Hct.from(r15, r17, 50.0d - r13);
        double r8 = Math.abs(r12.getChroma() - r17);
        if (r8 >= r3) goto L14;
        r3 = r8;
        r6 = r12;
    L14:
        r13 = r13 + 1.0d;
    L15:
        return r6;
    }

    public static TonalPalette fromHct(Hct r6) {
        return new TonalPalette(r6.getHue(), r6.getChroma(), r6);
    }

    public static TonalPalette fromHueAndChroma(double r6, double r8) {
        return new TonalPalette(r6, r8, createKeyColor(r6, r8));
    }

    public static TonalPalette fromInt(int r3) {
        return fromHct(Hct.fromInt(r3));
    }

    public double getChroma() {
        return this.chroma;
    }

    public Hct getHct(double r7) {
        return Hct.from(this.hue, this.chroma, r7);
    }

    public double getHue() {
        return this.hue;
    }

    public Hct getKeyColor() {
        return this.keyColor;
    }

    public int tone(int r8) {
        Integer r3 = this.cache.get(Integer.valueOf(r8));
        if (r3 != null) goto L6;
        r3 = Integer.valueOf(Hct.from(this.hue, this.chroma, r8).toInt());
        this.cache.put(Integer.valueOf(r8), r3);
    L6:
        return r3.intValue();
    }
}
