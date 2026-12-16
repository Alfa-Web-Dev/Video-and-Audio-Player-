package com.google.common.math;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.math.RoundingMode;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class DoubleMath {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final double f37681a = 0.0d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final double[] f37682b = null;

    /* JADX INFO: renamed from: com.google.common.math.DoubleMath$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f37683a = null;

        static {
            int[] r3 = new int[RoundingMode.values().length];
            f37683a = r3;
            r3[RoundingMode.UNNECESSARY.ordinal()] = 1;     // Catch: NoSuchFieldError -> L12
        L20:
            f37683a[RoundingMode.FLOOR.ordinal()] = 2;     // Catch: NoSuchFieldError -> L13
        L24:
            f37683a[RoundingMode.CEILING.ordinal()] = 3;     // Catch: NoSuchFieldError -> L14
        L34:
            f37683a[RoundingMode.DOWN.ordinal()] = 4;     // Catch: NoSuchFieldError -> L15
        L22:
            f37683a[RoundingMode.UP.ordinal()] = 5;     // Catch: NoSuchFieldError -> L16
        L26:
            f37683a[RoundingMode.HALF_EVEN.ordinal()] = 6;     // Catch: NoSuchFieldError -> L17
        L28:
            f37683a[RoundingMode.HALF_UP.ordinal()] = 7;     // Catch: NoSuchFieldError -> L18
        L30:
            f37683a[RoundingMode.HALF_DOWN.ordinal()] = 8;     // Catch: NoSuchFieldError -> L19
            return;
        }
    }

    static {
        f37681a = Math.log(2.0d);
        f37682b = new double[]{1.0d, 2.0922789888E13d, 2.631308369336935E35d, 1.2413915592536073E61d, 1.2688693218588417E89d, 7.156945704626381E118d, 9.916779348709496E149d, 1.974506857221074E182d, 3.856204823625804E215d, 5.5502938327393044E249d, 4.7147236359920616E284d};
    }

    public static boolean a(double r4, double r6, double r8) {
        MathPreconditions.d("tolerance", r8);
        if (Math.copySign(r4 - r6, 1.0d) > r8) goto L5;
        return true;
    L5:
        if (r4 != r6) goto L7;
        return true;
    L7:
        if (Double.isNaN(r4) == true) goto L9;
        return false;
    L9:
        if (Double.isNaN(r6) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public static boolean b(double r3) {
        if (DoubleUtils.c(r3) == true) goto L5;
        return false;
    L5:
        if (r3 != 0.0d) goto L7;
        return true;
    L7:
        if ((52 - Long.numberOfTrailingZeros(DoubleUtils.b(r3))) > Math.getExponent(r3)) goto L13;
        return true;
    L13:
        return false;
    }

    public static boolean c(double r4) {
        if (r4 > 0.0d) goto L5;
    L10:
        return false;
    L5:
        if (DoubleUtils.c(r4) == false) goto L10;
        long r5 = DoubleUtils.b(r4);
        if ((r5 & (r5 - 1)) != 0) goto L10;
        return true;
    }

    public static int d(double r5, RoundingMode r7) {
        boolean r3 = false;
        if (r5 > 0.0d) goto L5;
    L7:
        boolean r4 = false;
    L8:
        Preconditions.e(r4, "x must be positive and finite");
        int r6 = Math.getExponent(r5);
        if (DoubleUtils.d(r5) == true) goto L13;
        return d(r5 * 4.503599627370496E15d, r7) - 52;
    L13:
        switch(AnonymousClass1.f37683a[r7.ordinal()]) {
            case 1: goto L27;
            case 2: goto L28;
            case 3: goto L26;
            case 4: goto L23;
            case 5: goto L19;
            case 6: goto L16;
            case 7: goto L16;
            case 8: goto L16;
            default: goto L15;
        };
    L16:
        double r8 = DoubleUtils.e(r5);
        if ((r8 * r8) <= 2.0d) goto L28;
        r3 = true;
        goto L28
    L19:
        if (r6 < 0) goto L21;
        r3 = true;
    L21:
        boolean r9 = c(r5);
    L22:
        r3 = r3 & (!r9);
        goto L28
    L23:
        if (r6 >= 0) goto L25;
        r3 = true;
    L25:
        r9 = c(r5);
        goto L22
    L26:
        r3 = !c(r5);
        goto L28
    L27:
        MathPreconditions.h(c(r5));
    L28:
        if (r3 == true) goto L30;
        return r6;
    L30:
        return r6 + 1;
    L15:
        throw new AssertionError();
    L5:
        if (DoubleUtils.c(r5) == false) goto L7;
        r4 = true;
        goto L8
    }

    static double e(double r6, RoundingMode r8) {
        if (DoubleUtils.c(r6) == false) goto L45;
        switch(AnonymousClass1.f37683a[r8.ordinal()]) {
            case 1: goto L42;
            case 2: goto L36;
            case 3: goto L29;
            case 4: goto L46;
            case 5: goto L20;
            case 6: goto L18;
            case 7: goto L12;
            case 8: goto L8;
            default: goto L7;
        };
    L8:
        double r3 = Math.rint(r6);
        if (Math.abs(r6 - r3) == 0.5d) goto L49;
        return r3;
    L49:
        return r6;
    L12:
        double r4 = Math.rint(r6);
        if (Math.abs(r6 - r4) == 0.5d) goto L15;
        return r4;
    L15:
        return r6 + Math.copySign(0.5d, r6);
    L42:
        MathPreconditions.h(b(r6));
        return r6;
    L46:
        return r6;
    L7:
        throw new AssertionError();
    L18:
        return Math.rint(r6);
    L20:
        if (b(r6) == true) goto L50;
        long r5 = (long) r6;
        if (r6 <= 0.0d) goto L25;
        int r7 = 1;
    L27:
        return r5 + ((long) r7);
    L25:
        r7 = -1;
        goto L27
    L50:
        return r6;
    L29:
        if (r6 > 0.0d) goto L31;
        return r6;
    L31:
        if (b(r6) == false) goto L34;
        return r6;
    L34:
        return ((long) r6) + 1;
    L36:
        if (r6 < 0.0d) goto L38;
        return r6;
    L38:
        if (b(r6) == false) goto L41;
        return r6;
    L41:
        return ((long) r6) - 1;
    L45:
        throw new ArithmeticException("input is infinite or NaN");
    }

    public static long f(double r7, RoundingMode r9) {
        double r3 = e(r7, r9);
        boolean r4 = false;
        if (((-9.223372036854776E18d) - r3) >= 1.0d) goto L5;
        boolean r5 = true;
    L7:
        if (r3 >= 9.223372036854776E18d) goto L9;
        r4 = true;
    L9:
        MathPreconditions.a(r5 & r4, r7, r9);
        return (long) r3;
    L5:
        r5 = false;
        goto L7
    }
}
