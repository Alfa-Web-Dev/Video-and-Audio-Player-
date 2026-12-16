package com.google.common.math;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class BigIntegerMath {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final BigInteger f37676a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final double f37677b = 0.0d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final double f37678c = 0.0d;

    /* JADX INFO: renamed from: com.google.common.math.BigIntegerMath$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f37679a = null;

        static {
            int[] r3 = new int[RoundingMode.values().length];
            f37679a = r3;
            r3[RoundingMode.UNNECESSARY.ordinal()] = 1;     // Catch: NoSuchFieldError -> L12
        L20:
            f37679a[RoundingMode.DOWN.ordinal()] = 2;     // Catch: NoSuchFieldError -> L13
        L24:
            f37679a[RoundingMode.FLOOR.ordinal()] = 3;     // Catch: NoSuchFieldError -> L14
        L34:
            f37679a[RoundingMode.UP.ordinal()] = 4;     // Catch: NoSuchFieldError -> L15
        L22:
            f37679a[RoundingMode.CEILING.ordinal()] = 5;     // Catch: NoSuchFieldError -> L16
        L26:
            f37679a[RoundingMode.HALF_DOWN.ordinal()] = 6;     // Catch: NoSuchFieldError -> L17
        L28:
            f37679a[RoundingMode.HALF_UP.ordinal()] = 7;     // Catch: NoSuchFieldError -> L18
        L30:
            f37679a[RoundingMode.HALF_EVEN.ordinal()] = 8;     // Catch: NoSuchFieldError -> L19
            return;
        }
    }

    @GwtIncompatible
    @J2ktIncompatible
    private static class BigIntegerToDoubleRounder extends ToDoubleRounder<BigInteger> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final BigIntegerToDoubleRounder f37680a = null;

        static {
            f37680a = new BigIntegerToDoubleRounder();
        }

        private BigIntegerToDoubleRounder() {
        }
    }

    static {
        f37676a = new BigInteger("16a09e667f3bcc908b2fb1366ea957d3e3adec17512775099da2f590b0667322a", 16);
        f37677b = Math.log(10.0d);
        f37678c = Math.log(2.0d);
    }

    public static BigInteger a(BigInteger r3, BigInteger r4, RoundingMode r5) {
        return new BigDecimal(r3).divide(new BigDecimal(r4), 0, r5).toBigIntegerExact();
    }
}
