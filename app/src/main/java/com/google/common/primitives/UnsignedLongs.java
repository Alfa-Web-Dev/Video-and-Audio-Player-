package com.google.common.primitives;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.math.BigInteger;
import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class UnsignedLongs {

    static final enum LexicographicalComparator extends Enum<LexicographicalComparator> implements Comparator<long[]> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final LexicographicalComparator f37901a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final /* synthetic */ LexicographicalComparator[] f37902b = null;

        static {
            f37901a = new LexicographicalComparator("INSTANCE", 0);
            f37902b = d();
        }

        private LexicographicalComparator(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ LexicographicalComparator[] d() {
            return new LexicographicalComparator[]{f37901a};
        }

        public static LexicographicalComparator valueOf(String r3) {
            return (LexicographicalComparator) Enum.valueOf(LexicographicalComparator.class, r3);
        }

        public static LexicographicalComparator[] values() {
            return (LexicographicalComparator[]) f37902b.clone();
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(long[] r3, long[] r4) {
            return f(r3, r4);
        }

        public int f(long[] r8, long[] r9) {
            int r3 = Math.min(r8.length, r9.length);
            int r4 = 0;
        L3:
            if (r4 >= r3) goto L10;
            long r5 = r8[r4];
            long r6 = r9[r4];
            if (r5 != r6) goto L7;
            r4 = r4 + 1;
            goto L3
        L7:
            return UnsignedLongs.a(r5, r6);
        L10:
            return r8.length - r9.length;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "UnsignedLongs.lexicographicalComparator()";
        }
    }

    private static final class ParseOverflowDetection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final long[] f37903a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final int[] f37904b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final int[] f37905c = null;

        static {
            f37903a = new long[37];
            f37904b = new int[37];
            f37905c = new int[37];
            BigInteger r3 = new BigInteger("10000000000000000", 16);
            int r4 = 2;
        L4:
            if (r4 > 36) goto L6;
            long r5 = r4;
            f37903a[r4] = UnsignedLongs.b(-1, r5);
            f37904b[r4] = (int) UnsignedLongs.d(-1, r5);
            f37905c[r4] = r3.toString(r4).length() - 1;
            r4 = r4 + 1;
            goto L4
        }
    }

    public static int a(long r3, long r4) {
        return Longs.d(c(r3), c(r4));
    }

    public static long b(long r5, long r7) {
        if (r7 >= 0) goto L10;
        if (a(r5, r7) >= 0) goto L7;
        return 0;
    L7:
        return 1;
    L10:
        if (r5 >= 0) goto L12;
        int r3 = 1;
        long r4 = ((r5 >>> 1) / r7) << 1;
        if (a(r5 - (r4 * r7), r7) >= 0) goto L18;
        r3 = 0;
    L18:
        return r4 + ((long) r3);
    L12:
        return r5 / r7;
    }

    private static long c(long r3) {
        return r3 ^ Long.MIN_VALUE;
    }

    public static long d(long r5, long r7) {
        if (r7 >= 0) goto L10;
        if (a(r5, r7) >= 0) goto L8;
        return r5;
    L8:
        return r5 - r7;
    L10:
        if (r5 >= 0) goto L12;
        long r6 = r5 - ((((r5 >>> 1) / r7) << 1) * r7);
        if (a(r6, r7) >= 0) goto L18;
        r7 = 0;
    L18:
        return r6 - r7;
    L12:
        return r5 % r7;
    }

    public static String e(long r3) {
        return f(r3, 10);
    }

    public static String f(long r9, int r11) {
        if (r11 >= 2) goto L5;
    L7:
        boolean r3 = false;
    L8:
        Preconditions.g(r3, "radix (%s) must be between Character.MIN_RADIX and Character.MAX_RADIX", r11);
        if (r9 != 0) goto L12;
        return "0";
    L12:
        if (r9 > 0) goto L14;
        int r4 = 64;
        char[] r5 = new char[64];
        int r6 = r11 - 1;
        if ((r11 & r6) != 0) goto L22;
        int r7 = Integer.numberOfTrailingZeros(r11);
    L18:
        r4 = r4 - 1;
        r5[r4] = Character.forDigit(((int) r9) & r6, r11);
        r9 = r9 >>> r7;
        if (r9 != 0) goto L18;
    L31:
        return new String(r5, r4, 64 - r4);
    L22:
        if ((r11 & 1) != 0) goto L24;
        long r8 = (r9 >>> 1) / ((long) (r11 >>> 1));
    L25:
        long r10 = r11;
        int r12 = 63;
        r5[63] = Character.forDigit((int) (r9 - (r8 * r10)), r11);
    L27:
        if (r8 <= 0) goto L29;
        r12 = r12 - 1;
        r5[r12] = Character.forDigit((int) (r8 % r10), r11);
        r8 = r8 / r10;
        goto L27
    L29:
        r4 = r12;
        goto L31
    L24:
        r8 = b(r9, r11);
        goto L25
    L14:
        return Long.toString(r9, r11);
    L5:
        if (r11 > 36) goto L7;
        r3 = true;
        goto L8
    }
}
