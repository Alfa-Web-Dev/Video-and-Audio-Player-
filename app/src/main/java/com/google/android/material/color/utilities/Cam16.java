package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class Cam16 {
    static final double[][] CAM16RGB_TO_XYZ = null;
    static final double[][] XYZ_TO_CAM16RGB = null;
    private final double astar;
    private final double bstar;
    private final double chroma;
    private final double hue;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final double f34036j;
    private final double jstar;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final double f34037m;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final double f34038q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final double f34039s;
    private final double[] tempArray;

    static {
        XYZ_TO_CAM16RGB = new double[][]{new double[]{0.401288d, 0.650173d, -0.051461d}, new double[]{-0.250268d, 1.204414d, 0.045854d}, new double[]{-0.002079d, 0.048952d, 0.953127d}};
        CAM16RGB_TO_XYZ = new double[][]{new double[]{1.8620678d, -1.0112547d, 0.14918678d}, new double[]{0.38752654d, 0.62144744d, -0.00897398d}, new double[]{-0.0158415d, -0.03412294d, 1.0499644d}};
    }

    private Cam16(double r3, double r4, double r6, double r8, double r10, double r12, double r14, double r16, double r18) {
        this.tempArray = new double[]{0.0d, 0.0d, 0.0d};
        this.hue = r3;
        this.chroma = r4;
        this.f34036j = r6;
        this.f34038q = r8;
        this.f34037m = r10;
        this.f34039s = r12;
        this.jstar = r14;
        this.astar = r16;
        this.bstar = r18;
    }

    public static Cam16 fromInt(int r3) {
        return fromIntInViewingConditions(r3, ViewingConditions.DEFAULT);
    }

    static Cam16 fromIntInViewingConditions(int r18, ViewingConditions r19) {
        double r3 = ColorUtils.linearized((16711680 & r18) >> 16);
        double r4 = ColorUtils.linearized((65280 & r18) >> 8);
        double r5 = ColorUtils.linearized(r18 & 255);
        return fromXyzInViewingConditions(((0.41233895d * r3) + (0.35762064d * r4)) + (0.18051042d * r5), ((0.2126d * r3) + (0.7152d * r4)) + (0.0722d * r5), ((r3 * 0.01932141d) + (r4 * 0.11916382d)) + (r5 * 0.95034478d), r19);
    }

    static Cam16 fromJch(double r7, double r9, double r11) {
        return fromJchInViewingConditions(r7, r9, r11, ViewingConditions.DEFAULT);
    }

    private static Cam16 fromJchInViewingConditions(double r27, double r29, double r31, ViewingConditions r33) {
        double r4 = r27 / 100.0d;
        double r15 = (((4.0d / r33.getC()) * Math.sqrt(r4)) * (r33.getAw() + 4.0d)) * r33.getFlRoot();
        double r17 = r29 * r33.getFlRoot();
        double r19 = Math.sqrt(((r29 / Math.sqrt(r4)) * r33.getC()) / (r33.getAw() + 4.0d)) * 50.0d;
        double r3 = Math.toRadians(r31);
        double r21 = (1.7000000000000002d * r27) / ((0.007d * r27) + 1.0d);
        double r5 = Math.log1p(0.0228d * r17) * 43.859649122807014d;
        return new Cam16(r31, r29, r27, r15, r17, r19, r21, r5 * Math.cos(r3), r5 * Math.sin(r3));
    }

    public static Cam16 fromUcs(double r7, double r9, double r11) {
        return fromUcsInViewingConditions(r7, r9, r11, ViewingConditions.DEFAULT);
    }

    public static Cam16 fromUcsInViewingConditions(double r4, double r6, double r8, ViewingConditions r10) {
        double r3 = (Math.expm1(Math.hypot(r6, r8) * 0.0228d) / 0.0228d) / r10.getFlRoot();
        double r7 = Math.atan2(r8, r6) * 57.29577951308232d;
        if (r7 >= 0.0d) goto L5;
        r7 = r7 + 360.0d;
    L5:
        double r9 = r7;
        return fromJchInViewingConditions(r4 / (1.0d - ((r4 - 100.0d) * 0.007d)), r3, r9, r10);
    }

    static Cam16 fromXyzInViewingConditions(double r35, double r37, double r39, ViewingConditions r41) {
        double[][] r3 = XYZ_TO_CAM16RGB;
        double[] r4 = r3[0];
        double r5 = ((r4[0] * r35) + (r4[1] * r37)) + (r4[2] * r39);
        double[] r6 = r3[1];
        double r7 = ((r6[0] * r35) + (r6[1] * r37)) + (r6[2] * r39);
        double[] r8 = r3[2];
        double r9 = ((r8[0] * r35) + (r8[1] * r37)) + (r8[2] * r39);
        double r10 = r41.getRgbD()[0] * r5;
        double r11 = r41.getRgbD()[1] * r7;
        double r12 = r41.getRgbD()[2] * r9;
        double r13 = Math.pow((r41.getFl() * Math.abs(r10)) / 100.0d, 0.42d);
        double r14 = Math.pow((r41.getFl() * Math.abs(r11)) / 100.0d, 0.42d);
        double r15 = Math.pow((r41.getFl() * Math.abs(r12)) / 100.0d, 0.42d);
        double r16 = ((Math.signum(r10) * 400.0d) * r13) / (r13 + 27.13d);
        double r17 = ((Math.signum(r11) * 400.0d) * r14) / (r14 + 27.13d);
        double r18 = ((Math.signum(r12) * 400.0d) * r15) / (r15 + 27.13d);
        double r19 = (((r16 * 11.0d) + ((-12.0d) * r17)) + r18) / 11.0d;
        double r20 = ((r16 + r17) - (r18 * 2.0d)) / 9.0d;
        double r21 = r17 * 20.0d;
        double r110 = (((r16 * 20.0d) + r21) + (21.0d * r18)) / 20.0d;
        double r22 = (((r16 * 40.0d) + r21) + r18) / 20.0d;
        double r23 = Math.toDegrees(Math.atan2(r20, r19));
        if (r23 >= 0.0d) goto L7;
        r23 = r23 + 360.0d;
    L5:
        double r111 = r23;
        double r24 = Math.toRadians(r111);
        double r25 = Math.pow((r22 * r41.getNbb()) / r41.getAw(), r41.getC() * r41.getZ()) * 100.0d;
        double r112 = r25 / 100.0d;
        double r26 = ((4.0d / r41.getC()) * Math.sqrt(r112)) * (r41.getAw() + 4.0d);
        double r27 = r41.getFlRoot() * r26;
        if (r111 >= 20.14d) goto L12;
        double r113 = r111 + 360.0d;
    L13:
        double r28 = ((((((Math.cos(Math.toRadians(r113) + 2.0d) + 3.8d) * 0.25d) * 3846.153846153846d) * r41.getNc()) * r41.getNcb()) * Math.hypot(r19, r20)) / (r110 + 0.305d);
        double r29 = Math.pow(1.64d - Math.pow(0.29d, r41.getN()), 0.73d) * Math.pow(r28, 0.9d);
        double r114 = r29 * Math.sqrt(r112);
        double r210 = r114 * r41.getFlRoot();
        double r211 = Math.sqrt((r29 * r41.getC()) / (r41.getAw() + 4.0d)) * 50.0d;
        double r212 = (1.7000000000000002d * r25) / ((0.007d * r25) + 1.0d);
        double r30 = Math.log1p(0.0228d * r210) * 43.859649122807014d;
        return new Cam16(r111, r114, r25, r27, r210, r211, r212, r30 * Math.cos(r24), r30 * Math.sin(r24));
    L12:
        r113 = r111;
        goto L13
    L7:
        if (r23 < 360.0d) goto L5;
        r23 = r23 - 360.0d;
        goto L5
    }

    double distance(Cam16 r9) {
        double r3 = getJstar() - r9.getJstar();
        double r4 = getAstar() - r9.getAstar();
        double r5 = getBstar() - r9.getBstar();
        return Math.pow(Math.sqrt(((r3 * r3) + (r4 * r4)) + (r5 * r5)), 0.63d) * 1.41d;
    }

    public double getAstar() {
        return this.astar;
    }

    public double getBstar() {
        return this.bstar;
    }

    public double getChroma() {
        return this.chroma;
    }

    public double getHue() {
        return this.hue;
    }

    public double getJ() {
        return this.f34036j;
    }

    public double getJstar() {
        return this.jstar;
    }

    public double getM() {
        return this.f34037m;
    }

    public double getQ() {
        return this.f34038q;
    }

    public double getS() {
        return this.f34039s;
    }

    public int toInt() {
        return viewed(ViewingConditions.DEFAULT);
    }

    int viewed(ViewingConditions r8) {
        double[] r9 = xyzInViewingConditions(r8, this.tempArray);
        return ColorUtils.argbFromXyz(r9[0], r9[1], r9[2]);
    }

    double[] xyzInViewingConditions(ViewingConditions r21, double[] r22) {
        if (getChroma() != 0.0d) goto L5;
    L8:
        double r3 = 0.0d;
    L9:
        double r4 = Math.pow(r3 / Math.pow(1.64d - Math.pow(0.29d, r21.getN()), 0.73d), 1.1111111111111112d);
        double r6 = Math.toRadians(getHue());
        double r8 = (Math.cos(2.0d + r6) + 3.8d) * 0.25d;
        double r10 = r21.getAw() * Math.pow(getJ() / 100.0d, (1.0d / r21.getC()) / r21.getZ());
        double r9 = ((r8 * 3846.153846153846d) * r21.getNc()) * r21.getNcb();
        double r11 = r10 / r21.getNbb();
        double r12 = Math.sin(r6);
        double r7 = Math.cos(r6);
        double r14 = (((0.305d + r11) * 23.0d) * r4) / (((r9 * 23.0d) + ((11.0d * r4) * r7)) + ((r4 * 108.0d) * r12));
        double r13 = r7 * r14;
        double r15 = r14 * r12;
        double r16 = r11 * 460.0d;
        double r5 = (((451.0d * r13) + r16) + (288.0d * r15)) / 1403.0d;
        double r17 = ((r16 - (891.0d * r13)) - (261.0d * r15)) / 1403.0d;
        double r18 = ((r16 - (r13 * 220.0d)) - (r15 * 6300.0d)) / 1403.0d;
        double r19 = (Math.signum(r5) * (100.0d / r21.getFl())) * Math.pow(Math.max(0.0d, (Math.abs(r5) * 27.13d) / (400.0d - Math.abs(r5))), 2.380952380952381d);
        double r110 = (Math.signum(r17) * (100.0d / r21.getFl())) * Math.pow(Math.max(0.0d, (Math.abs(r17) * 27.13d) / (400.0d - Math.abs(r17))), 2.380952380952381d);
        double r20 = (Math.signum(r18) * (100.0d / r21.getFl())) * Math.pow(Math.max(0.0d, (Math.abs(r18) * 27.13d) / (400.0d - Math.abs(r18))), 2.380952380952381d);
        double r23 = r19 / r21.getRgbD()[0];
        double r111 = r110 / r21.getRgbD()[1];
        double r24 = r20 / r21.getRgbD()[2];
        double[][] r25 = CAM16RGB_TO_XYZ;
        double[] r26 = r25[0];
        double r27 = ((r26[0] * r23) + (r26[1] * r111)) + (r26[2] * r24);
        double[] r28 = r25[1];
        double r112 = ((r28[0] * r23) + (r28[1] * r111)) + (r28[2] * r24);
        double[] r29 = r25[2];
        double r30 = ((r23 * r29[0]) + (r111 * r29[1])) + (r24 * r29[2]);
        if (r22 == null) goto L14;
        r22[0] = r27;
        r22[1] = r112;
        r22[2] = r30;
        return r22;
    L14:
        return new double[]{r27, r112, r30};
    L5:
        if (getJ() == 0.0d) goto L8;
        r3 = getChroma() / Math.sqrt(getJ() / 100.0d);
        goto L9
    }
}
