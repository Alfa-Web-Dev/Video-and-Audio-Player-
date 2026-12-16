package androidx.constraintlayout.core.motion.utils;

/* JADX INFO: loaded from: classes.dex */
public class Schlick extends Easing {
    private static final boolean DEBUG = false;
    double mEps;
    double mS;
    double mT;

    Schlick(String r6) {
        this.mStr = r6;
        int r3 = r6.indexOf(40);
        int r4 = r6.indexOf(44, r3);
        this.mS = Double.parseDouble(r6.substring(r3 + 1, r4).trim());
        int r5 = r4 + 1;
        this.mT = Double.parseDouble(r6.substring(r5, r6.indexOf(44, r5)).trim());
    }

    private double dfunc(double r13) {
        double r3 = this.mT;
        if (r13 >= r3) goto L6;
        double r4 = this.mS;
        return ((r4 * r3) * r3) / ((((r3 - r13) * r4) + r13) * ((r4 * (r3 - r13)) + r13));
    L6:
        double r5 = this.mS;
        return (((r3 - 1.0d) * r5) * (r3 - 1.0d)) / (((((-r5) * (r3 - r13)) - r13) + 1.0d) * ((((-r5) * (r3 - r13)) - r13) + 1.0d));
    }

    private double func(double r9) {
        double r3 = this.mT;
        if (r9 >= r3) goto L7;
        return (r3 * r9) / (r9 + (this.mS * (r3 - r9)));
    L7:
        return ((1.0d - r3) * (r9 - 1.0d)) / ((1.0d - r9) - (this.mS * (r3 - r9)));
    }

    @Override // androidx.constraintlayout.core.motion.utils.Easing
    public double get(double r3) {
        return func(r3);
    }

    @Override // androidx.constraintlayout.core.motion.utils.Easing
    public double getDiff(double r3) {
        return dfunc(r3);
    }
}
