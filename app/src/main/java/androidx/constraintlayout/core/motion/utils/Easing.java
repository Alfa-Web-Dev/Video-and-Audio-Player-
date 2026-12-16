package androidx.constraintlayout.core.motion.utils;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class Easing {
    private static final String ACCELERATE = "cubic(0.4, 0.05, 0.8, 0.7)";
    private static final String ACCELERATE_NAME = "accelerate";
    private static final String ANTICIPATE = "cubic(0.36, 0, 0.66, -0.56)";
    private static final String ANTICIPATE_NAME = "anticipate";
    private static final String DECELERATE = "cubic(0.0, 0.0, 0.2, 0.95)";
    private static final String DECELERATE_NAME = "decelerate";
    private static final String LINEAR = "cubic(1, 1, 0, 0)";
    private static final String LINEAR_NAME = "linear";
    public static String[] NAMED_EASING = null;
    private static final String OVERSHOOT = "cubic(0.34, 1.56, 0.64, 1)";
    private static final String OVERSHOOT_NAME = "overshoot";
    private static final String STANDARD = "cubic(0.4, 0.0, 0.2, 1)";
    private static final String STANDARD_NAME = "standard";
    static Easing sDefault;
    String mStr;

    static class CubicEasing extends Easing {
        private static double sDError = 1.0E-4d;
        private static double sError = 0.01d;
        double mX1;
        double mX2;
        double mY1;
        double mY2;

        static {
        }

        CubicEasing(String r6) {
            this.mStr = r6;
            int r3 = r6.indexOf(40);
            int r4 = r6.indexOf(44, r3);
            this.mX1 = Double.parseDouble(r6.substring(r3 + 1, r4).trim());
            int r5 = r4 + 1;
            int r7 = r6.indexOf(44, r5);
            this.mY1 = Double.parseDouble(r6.substring(r5, r7).trim());
            int r8 = r7 + 1;
            int r9 = r6.indexOf(44, r8);
            this.mX2 = Double.parseDouble(r6.substring(r8, r9).trim());
            int r10 = r9 + 1;
            this.mY2 = Double.parseDouble(r6.substring(r10, r6.indexOf(41, r10)).trim());
        }

        private double getDiffX(double r13) {
            double r3 = 1.0d - r13;
            double r8 = this.mX1;
            double r10 = this.mX2;
            return ((((r3 * 3.0d) * r3) * r8) + (((r3 * 6.0d) * r13) * (r10 - r8))) + (((3.0d * r13) * r13) * (1.0d - r10));
        }

        private double getDiffY(double r13) {
            double r3 = 1.0d - r13;
            double r8 = this.mY1;
            double r10 = this.mY2;
            return ((((r3 * 3.0d) * r3) * r8) + (((r3 * 6.0d) * r13) * (r10 - r8))) + (((3.0d * r13) * r13) * (1.0d - r10));
        }

        private double getX(double r7) {
            double r3 = 1.0d - r7;
            double r4 = 3.0d * r3;
            double r5 = (r3 * r4) * r7;
            double r6 = (r4 * r7) * r7;
            double r8 = (r7 * r7) * r7;
            return ((this.mX1 * r5) + (this.mX2 * r6)) + r8;
        }

        private double getY(double r7) {
            double r3 = 1.0d - r7;
            double r4 = 3.0d * r3;
            double r5 = (r3 * r4) * r7;
            double r6 = (r4 * r7) * r7;
            double r8 = (r7 * r7) * r7;
            return ((this.mY1 * r5) + (this.mY2 * r6)) + r8;
        }

        @Override // androidx.constraintlayout.core.motion.utils.Easing
        public double get(double r9) {
            if (r9 > 0.0d) goto L6;
            return 0.0d;
        L6:
            if (r9 < 1.0d) goto L8;
            return 1.0d;
        L8:
            double r3 = 0.5d;
            double r4 = 0.5d;
        L10:
            if (r3 <= sError) goto L15;
            r3 = r3 * 0.5d;
            if (getX(r4) < r9) goto L13;
            r4 = r4 - r3;
            goto L10
        L13:
            r4 = r4 + r3;
            goto L10
        L15:
            double r5 = r4 - r3;
            double r6 = getX(r5);
            double r7 = r4 + r3;
            double r8 = getX(r7);
            double r10 = getY(r5);
            return (((getY(r7) - r10) * (r9 - r6)) / (r8 - r6)) + r10;
        }

        @Override // androidx.constraintlayout.core.motion.utils.Easing
        public double getDiff(double r9) {
            double r3 = 0.5d;
            double r4 = 0.5d;
        L4:
            if (r3 <= sDError) goto L9;
            r3 = r3 * 0.5d;
            if (getX(r4) < r9) goto L7;
            r4 = r4 - r3;
            goto L4
        L7:
            r4 = r4 + r3;
            goto L4
        L9:
            double r10 = r4 - r3;
            double r5 = getX(r10);
            double r6 = r4 + r3;
            double r7 = getX(r6);
            return (getY(r6) - getY(r10)) / (r7 - r5);
        }

        void setup(double r3, double r4, double r5, double r7) {
            this.mX1 = r3;
            this.mY1 = r4;
            this.mX2 = r5;
            this.mY2 = r7;
        }

        CubicEasing(double r3, double r4, double r5, double r7) {
            setup(r3, r4, r5, r7);
        }
    }

    static {
        sDefault = new Easing();
        NAMED_EASING = new String[]{"standard", ACCELERATE_NAME, DECELERATE_NAME, LINEAR_NAME};
    }

    public Easing() {
        this.mStr = "identity";
    }

    public static Easing getInterpolator(String r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        if (r3.startsWith("cubic") == false) goto L10;
        return new CubicEasing(r3);
    L10:
        if (r3.startsWith("spline") == false) goto L14;
        return new StepCurve(r3);
    L14:
        if (r3.startsWith("Schlick") == true) goto L16;
        byte r4 = -1;
        switch(r3.hashCode()) {
            case -1354466595: goto L41;
            case -1263948740: goto L37;
            case -1197605014: goto L33;
            case -1102672091: goto L29;
            case -749065269: goto L25;
            case 1312628413: goto L21;
            default: goto L44;
        };
    L44:
        switch(r4) {
            case 0: goto L58;
            case 1: goto L56;
            case 2: goto L54;
            case 3: goto L52;
            case 4: goto L50;
            case 5: goto L48;
            default: goto L45;
        };
    L45:
        System.err.println("transitionEasing syntax error syntax:transitionEasing=\"cubic(1.0,0.5,0.0,0.6)\" or " + Arrays.toString(NAMED_EASING));
        return sDefault;
    L48:
        return new CubicEasing(STANDARD);
    L50:
        return new CubicEasing(OVERSHOOT);
    L52:
        return new CubicEasing(LINEAR);
    L54:
        return new CubicEasing(ANTICIPATE);
    L56:
        return new CubicEasing(DECELERATE);
    L58:
        return new CubicEasing(ACCELERATE);
    L21:
        if (r3.equals("standard") == false) goto L44;
        r4 = 5;
        goto L44
    L25:
        if (r3.equals(OVERSHOOT_NAME) == false) goto L44;
        r4 = 4;
        goto L44
    L29:
        if (r3.equals(LINEAR_NAME) == false) goto L44;
        r4 = 3;
        goto L44
    L33:
        if (r3.equals(ANTICIPATE_NAME) == false) goto L44;
        r4 = 2;
        goto L44
    L37:
        if (r3.equals(DECELERATE_NAME) == false) goto L44;
        r4 = 1;
        goto L44
    L41:
        if (r3.equals(ACCELERATE_NAME) == false) goto L44;
        r4 = 0;
        goto L44
    L16:
        return new Schlick(r3);
    }

    public double get(double r3) {
        return r3;
    }

    public double getDiff(double r3) {
        return 1.0d;
    }

    public String toString() {
        return this.mStr;
    }
}
