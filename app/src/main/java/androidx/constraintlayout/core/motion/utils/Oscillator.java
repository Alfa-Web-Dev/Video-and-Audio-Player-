package androidx.constraintlayout.core.motion.utils;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class Oscillator {
    public static final int BOUNCE = 6;
    public static final int COS_WAVE = 5;
    public static final int CUSTOM = 7;
    public static final int REVERSE_SAW_WAVE = 4;
    public static final int SAW_WAVE = 3;
    public static final int SIN_WAVE = 0;
    public static final int SQUARE_WAVE = 1;
    public static String TAG = "Oscillator";
    public static final int TRIANGLE_WAVE = 2;
    double[] mArea;
    MonotonicCurveFit mCustomCurve;
    String mCustomType;
    private boolean mNormalized;
    double mPI2;
    float[] mPeriod;
    double[] mPosition;
    int mType;

    static {
    }

    public Oscillator() {
        this.mPeriod = new float[0];
        this.mPosition = new double[0];
        this.mPI2 = 6.283185307179586d;
        this.mNormalized = false;
    }

    public void addPoint(double r5, float r7) {
        int r3 = this.mPeriod.length + 1;
        int r4 = Arrays.binarySearch(this.mPosition, r5);
        if (r4 >= 0) goto L5;
        r4 = (-r4) - 1;
    L5:
        this.mPosition = Arrays.copyOf(this.mPosition, r3);
        this.mPeriod = Arrays.copyOf(this.mPeriod, r3);
        this.mArea = new double[r3];
        double[] r6 = this.mPosition;
        System.arraycopy(r6, r4, r6, r4 + 1, (r3 - r4) - 1);
        this.mPosition[r4] = r5;
        this.mPeriod[r4] = r7;
        this.mNormalized = false;
    }

    double getDP(double r11) {
        if (r11 > 0.0d) goto L6;
        return 0.0d;
    L6:
        if (r11 < 1.0d) goto L8;
        return 1.0d;
    L8:
        int r3 = Arrays.binarySearch(this.mPosition, r11);
        if (r3 >= 0) goto L11;
        r3 = (-r3) - 1;
    L11:
        float[] r4 = this.mPeriod;
        float r5 = r4[r3];
        int r6 = r3 - 1;
        float r7 = r4[r6];
        double r8 = r5 - r7;
        double[] r9 = this.mPosition;
        double r10 = r9[r3];
        double r12 = r9[r6];
        double r13 = r8 / (r10 - r12);
        return (r11 * r13) + (((double) r7) - (r13 * r12));
    }

    double getP(double r11) {
        if (r11 > 0.0d) goto L6;
        return 0.0d;
    L6:
        if (r11 < 1.0d) goto L8;
        return 1.0d;
    L8:
        int r3 = Arrays.binarySearch(this.mPosition, r11);
        if (r3 >= 0) goto L11;
        r3 = (-r3) - 1;
    L11:
        float[] r4 = this.mPeriod;
        float r5 = r4[r3];
        int r6 = r3 - 1;
        float r7 = r4[r6];
        double r8 = r5 - r7;
        double[] r9 = this.mPosition;
        double r10 = r9[r3];
        double r12 = r9[r6];
        double r13 = r8 / (r10 - r12);
        return (this.mArea[r6] + ((((double) r7) - (r13 * r12)) * (r11 - r12))) + ((r13 * ((r11 * r11) - (r12 * r12))) / 2.0d);
    }

    public double getSlope(double r5, double r7, double r9) {
        double r8 = r7 + getP(r5);
        double r6 = getDP(r5) + r9;
        switch(this.mType) {
            case 1: goto L18;
            case 2: goto L17;
            case 3: goto L15;
            case 4: goto L13;
            case 5: goto L10;
            case 6: goto L9;
            case 7: goto L7;
            default: goto L4;
        };
    L4:
        double r10 = this.mPI2;
        return (r6 * r10) * Math.cos(r10 * r8);
    L10:
        double r11 = this.mPI2;
        return ((-r11) * r6) * Math.sin(r11 * r8);
    L18:
        return 0.0d;
    L7:
        return this.mCustomCurve.getSlope(r8 % 1.0d, 0);
    L9:
        return (r6 * 4.0d) * ((((r8 * 4.0d) + 2.0d) % 4.0d) - 2.0d);
    L13:
        return (-r6) * 2.0d;
    L15:
        return r6 * 2.0d;
    L17:
        return (r6 * 4.0d) * Math.signum((((r8 * 4.0d) + 3.0d) % 4.0d) - 2.0d);
    }

    public double getValue(double r8, double r10) {
        double r9 = getP(r8) + r10;
        switch(this.mType) {
            case 1: goto L18;
            case 2: goto L16;
            case 3: goto L15;
            case 4: goto L13;
            case 5: goto L12;
            case 6: goto L8;
            case 7: goto L7;
            default: goto L5;
        };
    L8:
        double r11 = 1.0d - Math.abs(((r9 * 4.0d) % 4.0d) - 2.0d);
        double r12 = r11 * r11;
    L10:
        return 1.0d - r12;
    L13:
        r12 = ((r9 * 2.0d) + 1.0d) % 2.0d;
        goto L10
    L16:
        r12 = Math.abs((((r9 * 4.0d) + 1.0d) % 4.0d) - 2.0d);
        goto L10
    L5:
        return Math.sin(this.mPI2 * r9);
    L7:
        return this.mCustomCurve.getPos(r9 % 1.0d, 0);
    L12:
        return Math.cos(this.mPI2 * (r10 + r9));
    L15:
        return (((r9 * 2.0d) + 1.0d) % 2.0d) - 1.0d;
    L18:
        return Math.signum(0.5d - (r9 % 1.0d));
    }

    public void normalize() {
        double r4 = 0.0d;
        int r3 = 0;
    L3:
        float[] r6 = this.mPeriod;
        if (r3 >= r6.length) goto L6;
        r4 = r4 + ((double) r6[r3]);
        r3 = r3 + 1;
        goto L3
    L6:
        double r7 = 0.0d;
        int r8 = 1;
    L7:
        float[] r9 = this.mPeriod;
        if (r8 >= r9.length) goto L10;
        int r10 = r8 - 1;
        float r12 = (r9[r10] + r9[r8]) / 2.0f;
        double[] r11 = this.mPosition;
        r7 = r7 + ((r11[r8] - r11[r10]) * ((double) r12));
        r8 = r8 + 1;
        goto L7
    L10:
        int r13 = 0;
    L11:
        float[] r14 = this.mPeriod;
        if (r13 >= r14.length) goto L14;
        r14[r13] = r14[r13] * ((float) (r4 / r7));
        r13 = r13 + 1;
        goto L11
    L14:
        this.mArea[0] = 0.0d;
        int r5 = 1;
    L15:
        float[] r15 = this.mPeriod;
        if (r5 >= r15.length) goto L18;
        int r16 = r5 - 1;
        float r17 = (r15[r16] + r15[r5]) / 2.0f;
        double[] r18 = this.mPosition;
        double r19 = r18[r5] - r18[r16];
        double[] r20 = this.mArea;
        r20[r5] = r20[r16] + (r19 * ((double) r17));
        r5 = r5 + 1;
        goto L15
    L18:
        this.mNormalized = true;
    }

    public void setType(int r3, String r4) {
        this.mType = r3;
        this.mCustomType = r4;
        if (r4 == null) goto L6;
        this.mCustomCurve = MonotonicCurveFit.buildWave(r4);
        return;
    }

    public String toString() {
        return "pos =" + Arrays.toString(this.mPosition) + " period=" + Arrays.toString(this.mPeriod);
    }
}
