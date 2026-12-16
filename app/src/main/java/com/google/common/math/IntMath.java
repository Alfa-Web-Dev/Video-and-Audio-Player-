package com.google.common.math;

import androidx.media3.common.PlaybackException;
import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import com.google.common.primitives.Ints;
import com.inmobi.media.core.config.models.AdConfig;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.math.RoundingMode;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class IntMath {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final byte[] f37684a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int[] f37685b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int[] f37686c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f37687d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static int[] f37688e;

    /* JADX INFO: renamed from: com.google.common.math.IntMath$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f37689a = null;

        static {
            int[] r3 = new int[RoundingMode.values().length];
            f37689a = r3;
            r3[RoundingMode.UNNECESSARY.ordinal()] = 1;     // Catch: NoSuchFieldError -> L12
        L20:
            f37689a[RoundingMode.DOWN.ordinal()] = 2;     // Catch: NoSuchFieldError -> L13
        L24:
            f37689a[RoundingMode.FLOOR.ordinal()] = 3;     // Catch: NoSuchFieldError -> L14
        L34:
            f37689a[RoundingMode.UP.ordinal()] = 4;     // Catch: NoSuchFieldError -> L15
        L22:
            f37689a[RoundingMode.CEILING.ordinal()] = 5;     // Catch: NoSuchFieldError -> L16
        L26:
            f37689a[RoundingMode.HALF_DOWN.ordinal()] = 6;     // Catch: NoSuchFieldError -> L17
        L28:
            f37689a[RoundingMode.HALF_UP.ordinal()] = 7;     // Catch: NoSuchFieldError -> L18
        L30:
            f37689a[RoundingMode.HALF_EVEN.ordinal()] = 8;     // Catch: NoSuchFieldError -> L19
            return;
        }
    }

    static {
        f37684a = new byte[]{9, 9, 9, 8, 8, 8, 7, 7, 7, 6, 6, 6, 6, 5, 5, 5, 4, 4, 4, 3, 3, 3, 3, 2, 2, 2, 1, 1, 1, 0, 0, 0, 0};
        f37685b = new int[]{1, 10, 100, 1000, 10000, 100000, PlaybackException.CUSTOM_ERROR_CODE_BASE, 10000000, 100000000, 1000000000};
        f37686c = new int[]{3, 31, 316, 3162, 31622, 316227, 3162277, 31622776, 316227766, Integer.MAX_VALUE};
        f37687d = new int[]{1, 1, 2, 6, 24, AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL, 720, 5040, 40320, 362880, 3628800, 39916800, 479001600};
        f37688e = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE, 65536, 2345, 477, 193, 110, 75, 58, 49, 43, 39, 37, 35, 34, 34, 33};
    }

    public static int a(int r5, int r6) {
        MathPreconditions.e("n", r5);
        MathPreconditions.e(CampaignEx.JSON_KEY_AD_K, r6);
        int r3 = 0;
        if (r6 > r5) goto L5;
        boolean r4 = true;
    L6:
        Preconditions.h(r4, "k (%s) > n (%s)", r6, r5);
        if (r6 <= (r5 >> 1)) goto L9;
        r6 = r5 - r6;
    L9:
        int[] r7 = f37688e;
        if (r6 < r7.length) goto L12;
        return Integer.MAX_VALUE;
    L12:
        if (r5 > r7[r6]) goto L26;
        if (r6 == 0) goto L21;
        if (r6 == 1) goto L25;
        long r8 = 1;
    L17:
        if (r3 >= r6) goto L20;
        long r9 = r8 * ((long) (r5 - r3));
        r3 = r3 + 1;
        r8 = r9 / ((long) r3);
        goto L17
    L20:
        return (int) r8;
    L25:
        return r5;
    L21:
        return 1;
    L26:
        return Integer.MAX_VALUE;
    L5:
        r4 = false;
        goto L6
    }

    public static int b(int r5, int r6) {
        long r3 = ((long) r5) + ((long) r6);
        int r4 = (int) r3;
        if (r3 != r4) goto L5;
        boolean r7 = true;
    L6:
        MathPreconditions.b(r7, "checkedAdd", r5, r6);
        return r4;
    L5:
        r7 = false;
        goto L6
    }

    public static int c(int r5, int r6) {
        long r3 = ((long) r5) * ((long) r6);
        int r4 = (int) r3;
        if (r3 != r4) goto L5;
        boolean r7 = true;
    L6:
        MathPreconditions.b(r7, "checkedMultiply", r5, r6);
        return r4;
    L5:
        r7 = false;
        goto L6
    }

    public static int d(int r5, int r6, RoundingMode r7) {
        Preconditions.t(r7);
        if (r6 == 0) goto L42;
        int r3 = r5 / r6;
        int r4 = r5 - (r6 * r3);
        if (r4 != 0) goto L7;
        return r3;
    L7:
        boolean r8 = true;
        int r9 = ((r5 ^ r6) >> 31) | 1;
        switch(AnonymousClass1.f37689a[r7.ordinal()]) {
            case 1: goto L36;
            case 2: goto L40;
            case 3: goto L33;
            case 4: goto L35;
            case 5: goto L30;
            case 6: goto L11;
            case 7: goto L11;
            case 8: goto L11;
            default: goto L10;
        };
    L11:
        int r10 = Math.abs(r4);
        int r11 = r10 - (Math.abs(r6) - r10);
        if (r11 == 0) goto L14;
        if (r11 > 0) goto L35;
        return r3;
    L14:
        if (r7 == RoundingMode.HALF_UP) goto L35;
        if (r7 != RoundingMode.HALF_EVEN) goto L18;
        boolean r12 = true;
    L20:
        if ((r3 & 1) != 0) goto L24;
        r8 = false;
    L24:
        if ((r12 & r8) == true) goto L35;
        return r3;
    L18:
        r12 = false;
        goto L20
    L30:
        if (r9 > 0) goto L35;
        return r3;
    L33:
        if (r9 < 0) goto L35;
        return r3;
    L36:
        if (r4 == 0) goto L39;
        r8 = false;
    L39:
        MathPreconditions.h(r8);
    L40:
        return r3;
    L10:
        throw new AssertionError();
    L35:
        return r3 + r9;
    L42:
        throw new ArithmeticException("/ by zero");
    }

    public static int e(int r3) {
        MathPreconditions.e("n", r3);
        int[] r4 = f37687d;
        if (r3 < r4.length) goto L5;
        return Integer.MAX_VALUE;
    L5:
        return r4[r3];
    }

    public static boolean f(int r4) {
        boolean r3 = false;
        if (r4 <= 0) goto L5;
        boolean r5 = true;
    L7:
        if ((r4 & (r4 - 1)) != 0) goto L10;
        r3 = true;
    L10:
        return r5 & r3;
    L5:
        r5 = false;
        goto L7
    }

    static int g(int r3, int r4) {
        return (~(~(r3 - r4))) >>> 31;
    }

    public static int h(int r3, RoundingMode r4) {
        MathPreconditions.g("x", r3);
        switch(AnonymousClass1.f37689a[r4.ordinal()]) {
            case 1: goto L10;
            case 2: goto L12;
            case 3: goto L12;
            case 4: goto L9;
            case 5: goto L9;
            case 6: goto L6;
            case 7: goto L6;
            case 8: goto L6;
            default: goto L5;
        };
    L6:
        int r5 = Integer.numberOfLeadingZeros(r3);
        return (31 - r5) + g((-1257966797) >>> r5, r3);
    L10:
        MathPreconditions.h(f(r3));
        goto L12
    L5:
        throw new AssertionError();
    L9:
        return 32 - Integer.numberOfLeadingZeros(r3 - 1);
    L12:
        return 31 - Integer.numberOfLeadingZeros(r3);
    }

    public static int i(int r3, int r4) {
        return Ints.o(((long) r3) + ((long) r4));
    }

    public static int j(int r3, int r4) {
        return Ints.o(((long) r3) * ((long) r4));
    }
}
