package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class Blend {
    private Blend() {
    }

    public static int cam16Ucs(int r18, int r19, double r20) {
        Cam16 r3 = Cam16.fromInt(r18);
        Cam16 r4 = Cam16.fromInt(r19);
        double r5 = r3.getJstar();
        double r6 = r3.getAstar();
        double r7 = r3.getBstar();
        double r8 = r4.getJstar();
        double r10 = r4.getAstar();
        return Cam16.fromUcs(r5 + ((r8 - r5) * r20), r6 + ((r10 - r6) * r20), r7 + ((r4.getBstar() - r7) * r20)).toInt();
    }

    public static int harmonize(int r10, int r11) {
        Hct r12 = Hct.fromInt(r10);
        Hct r13 = Hct.fromInt(r11);
        double r3 = Math.min(MathUtils.differenceDegrees(r12.getHue(), r13.getHue()) * 0.5d, 15.0d);
        return Hct.from(MathUtils.sanitizeDegreesDouble(r12.getHue() + (r3 * MathUtils.rotationDirection(r12.getHue(), r13.getHue()))), r12.getChroma(), r12.getTone()).toInt();
    }

    public static int hctHue(int r6, int r7, double r8) {
        Cam16 r9 = Cam16.fromInt(cam16Ucs(r6, r7, r8));
        Cam16 r10 = Cam16.fromInt(r6);
        return Hct.from(r9.getHue(), r10.getChroma(), ColorUtils.lstarFromArgb(r6)).toInt();
    }
}
