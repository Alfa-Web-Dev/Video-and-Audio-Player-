package androidx.constraintlayout.core.motion.utils;

import java.lang.reflect.Array;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class StepCurve extends Easing {
    private static final boolean DEBUG = false;
    MonotonicCurveFit mCurveFit;

    StepCurve(String r9) {
        this.mStr = r9;
        double[] r3 = new double[r9.length() / 2];
        int r4 = r9.indexOf(40) + 1;
        int r5 = r9.indexOf(44, r4);
        int r6 = 0;
    L4:
        if (r5 == (-1)) goto L6;
        r3[r6] = Double.parseDouble(r9.substring(r4, r5).trim());
        r4 = r5 + 1;
        r5 = r9.indexOf(44, r4);
        r6 = r6 + 1;
        goto L4
    L6:
        String r10 = r9.substring(r4, r9.indexOf(41, r4)).trim();
        r3[r6] = Double.parseDouble(r10);
        this.mCurveFit = genSpline(Arrays.copyOf(r3, r6 + 1));
    }

    private static MonotonicCurveFit genSpline(String r5) {
        String[] r6 = r5.split("\\s+");
        int r3 = r6.length;
        double[] r4 = new double[r3];
        int r7 = 0;
    L3:
        if (r7 >= r3) goto L6;
        r4[r7] = Double.parseDouble(r6[r7]);
        r7 = r7 + 1;
        goto L3
    L6:
        return genSpline(r4);
    }

    @Override // androidx.constraintlayout.core.motion.utils.Easing
    public double get(double r3) {
        return this.mCurveFit.getPos(r3, 0);
    }

    @Override // androidx.constraintlayout.core.motion.utils.Easing
    public double getDiff(double r3) {
        return this.mCurveFit.getSlope(r3, 0);
    }

    private static MonotonicCurveFit genSpline(double[] r18) {
        int r3 = (r18.length * 3) - 2;
        int r4 = r18.length - 1;
        double r5 = 1.0d / ((double) r4);
        double[][] r6 = (double[][]) Array.newInstance(Double.TYPE, new int[]{r3, 1});
        double[] r7 = new double[r3];
        int r9 = 0;
    L4:
        if (r9 >= r18.length) goto L9;
        double r10 = r18[r9];
        int r12 = r9 + r4;
        r6[r12][0] = r10;
        double r13 = ((double) r9) * r5;
        r7[r12] = r13;
        if (r9 <= 0) goto L8;
        int r14 = (r4 * 2) + r9;
        r6[r14][0] = r10 + 1.0d;
        r7[r14] = r13 + 1.0d;
        int r15 = r9 - 1;
        r6[r15][0] = (r10 - 1.0d) - r5;
        r7[r15] = (r13 - 1.0d) - r5;
    L8:
        r9 = r9 + 1;
        goto L4
    L9:
        MonotonicCurveFit r8 = new MonotonicCurveFit(r7, r6);
        System.out.println(" 0 " + r8.getPos(0.0d, 0));
        System.out.println(" 1 " + r8.getPos(1.0d, 0));
        return r8;
    }
}
