package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class ViewingConditions {
    public static final ViewingConditions DEFAULT = null;
    private final double aw;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final double f34050c;
    private final double fl;
    private final double flRoot;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final double f34051n;
    private final double nbb;
    private final double nc;
    private final double ncb;
    private final double[] rgbD;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final double f34052z;

    static {
        DEFAULT = defaultWithBackgroundLstar(50.0d);
    }

    private ViewingConditions(double r3, double r4, double r5, double r7, double r9, double r11, double[] r13, double r14, double r16, double r18) {
        this.f34051n = r3;
        this.aw = r4;
        this.nbb = r5;
        this.ncb = r7;
        this.f34050c = r9;
        this.nc = r11;
        this.rgbD = r13;
        this.fl = r14;
        this.flRoot = r16;
        this.f34052z = r18;
    }

    public static ViewingConditions defaultWithBackgroundLstar(double r8) {
        return make(ColorUtils.whitePointD65(), (ColorUtils.yFromLstar(50.0d) * 63.66197723675813d) / 100.0d, r8, 2.0d, false);
    }

    public static ViewingConditions make(double[] r43, double r44, double r46, double r48, boolean r50) {
        double r4 = Math.max(0.1d, r46);
        double[][] r6 = Cam16.XYZ_TO_CAM16RGB;
        double r8 = r43[0];
        double[] r10 = r6[0];
        double r11 = r10[0] * r8;
        double r14 = r43[1];
        double r12 = r11 + (r10[1] * r14);
        double r17 = r43[2];
        double r13 = r12 + (r10[2] * r17);
        double[] r15 = r6[1];
        double r19 = ((r15[0] * r8) + (r15[1] * r14)) + (r15[2] * r17);
        double[] r7 = r6[2];
        double r9 = ((r8 * r7[0]) + (r14 * r7[1])) + (r17 * r7[2]);
        double r34 = (r48 / 10.0d) + 0.8d;
        if (r34 < 0.9d) goto L6;
        double r16 = MathUtils.lerp(0.59d, 0.69d, (r34 - 0.9d) * 10.0d);
    L5:
        double r32 = r16;
        if (r50 == false) goto L10;
        double r25 = 1.0d;
    L11:
        double r3 = MathUtils.clampDouble(0.0d, 1.0d, r25);
        double[] r5 = {(((100.0d / r13) * r3) + 1.0d) - r3, (((100.0d / r19) * r3) + 1.0d) - r3, (((100.0d / r9) * r3) + 1.0d) - r3};
        double r23 = 5.0d * r44;
        double r26 = 1.0d / (r23 + 1.0d);
        double r27 = ((r26 * r26) * r26) * r26;
        double r18 = 1.0d - r27;
        double r20 = (r27 * r44) + (((r18 * 0.1d) * r18) * Math.cbrt(r23));
        double r21 = ColorUtils.yFromLstar(r4) / r43[1];
        double r41 = Math.sqrt(r21) + 1.48d;
        double r28 = 0.725d / Math.pow(r21, 0.2d);
        double[] r110 = {Math.pow(((r5[0] * r20) * r13) / 100.0d, 0.42d), Math.pow(((r5[1] * r20) * r19) / 100.0d, 0.42d), Math.pow(((r5[2] * r20) * r9) / 100.0d, 0.42d)};
        double r22 = r110[0];
        double r111 = (r22 * 400.0d) / (r22 + 27.13d);
        double r24 = r110[1];
        double r112 = (r24 * 400.0d) / (r24 + 27.13d);
        double r29 = r110[2];
        double[] r30 = {r111, r112, (400.0d * r29) / (r29 + 27.13d)};
        return new ViewingConditions(r21, (((r30[0] * 2.0d) + r30[1]) + (r30[2] * 0.05d)) * r28, r28, r28, r32, r34, r5, r20, Math.pow(r20, 0.25d), r41);
    L10:
        r25 = (1.0d - (Math.exp(((-r44) - 42.0d) / 92.0d) * 0.2777777777777778d)) * r34;
        goto L11
    L6:
        r16 = MathUtils.lerp(0.525d, 0.59d, (r34 - 0.8d) * 10.0d);
        goto L5
    }

    public double getAw() {
        return this.aw;
    }

    double getC() {
        return this.f34050c;
    }

    double getFl() {
        return this.fl;
    }

    public double getFlRoot() {
        return this.flRoot;
    }

    public double getN() {
        return this.f34051n;
    }

    public double getNbb() {
        return this.nbb;
    }

    double getNc() {
        return this.nc;
    }

    double getNcb() {
        return this.ncb;
    }

    public double[] getRgbD() {
        return this.rgbD;
    }

    double getZ() {
        return this.f34052z;
    }
}
