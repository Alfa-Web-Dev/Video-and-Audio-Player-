package com.google.common.math;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
final class DoubleUtils {
    static double a(double r3) {
        Preconditions.d(!Double.isNaN(r3));
        return Math.max(r3, 0.0d);
    }

    static long b(double r3) {
        Preconditions.e(c(r3), "not a normal value");
        int r4 = Math.getExponent(r3);
        long r5 = Double.doubleToRawLongBits(r3) & 4503599627370495L;
        if (r4 != (-1023)) goto L7;
        return r5 << 1;
    L7:
        return r5 | 4503599627370496L;
    }

    static boolean c(double r3) {
        if (Math.getExponent(r3) > 1023) goto L6;
        return true;
    L6:
        return false;
    }

    static boolean d(double r3) {
        if (Math.getExponent(r3) < (-1022)) goto L6;
        return true;
    L6:
        return false;
    }

    static double e(double r3) {
        return Double.longBitsToDouble((Double.doubleToRawLongBits(r3) & 4503599627370495L) | 4607182418800017408L);
    }
}
