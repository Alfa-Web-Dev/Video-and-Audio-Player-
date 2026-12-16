package com.google.common.math;

import com.google.common.annotations.GwtCompatible;
import java.math.RoundingMode;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
final class MathPreconditions {
    static void a(boolean r3, double r4, RoundingMode r5) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new ArithmeticException("rounded value is out of range for input " + r4 + " and rounding mode " + r5);
    }

    static void b(boolean r3, String r4, int r5, int r6) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new ArithmeticException("overflow: " + r4 + "(" + r5 + ", " + r6 + ")");
    }

    static void c(boolean r3, String r4, long r5, long r6) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new ArithmeticException("overflow: " + r4 + "(" + r5 + ", " + r6 + ")");
    }

    static double d(String r3, double r4) {
        if (r4 < 0.0d) goto L6;
        return r4;
    L6:
        throw new IllegalArgumentException(r3 + " (" + r4 + ") must be >= 0");
    }

    static int e(String r3, int r4) {
        if (r4 < 0) goto L5;
        return r4;
    L5:
        throw new IllegalArgumentException(r3 + " (" + r4 + ") must be >= 0");
    }

    static long f(String r3, long r4) {
        if (r4 < 0) goto L6;
        return r4;
    L6:
        throw new IllegalArgumentException(r3 + " (" + r4 + ") must be >= 0");
    }

    static int g(String r3, int r4) {
        if (r4 <= 0) goto L5;
        return r4;
    L5:
        throw new IllegalArgumentException(r3 + " (" + r4 + ") must be > 0");
    }

    static void h(boolean r3) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
    }
}
