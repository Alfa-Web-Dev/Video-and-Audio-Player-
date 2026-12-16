package com.google.crypto.tink.internal;

import java.lang.reflect.Array;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes4.dex */
final class Ed25519Constants {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final long[] f39077a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final long[] f39078b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final long[] f39079c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final Ed25519.CachedXYT[][] f39080d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final Ed25519.CachedXYT[] f39081e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final BigInteger f39082f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final BigInteger f39083g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final BigInteger f39084h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final BigInteger f39085i = null;

    private static class Point {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private BigInteger f39086a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private BigInteger f39087b;

        /* synthetic */ Point(a r3) {
            this();
        }

        static /* bridge */ /* synthetic */ BigInteger a(Point r3) {
            return r3.f39086a;
        }

        static /* bridge */ /* synthetic */ BigInteger b(Point r3) {
            return r3.f39087b;
        }

        static /* bridge */ /* synthetic */ void c(Point r3, BigInteger r4) {
            r3.f39086a = r4;
        }

        static /* bridge */ /* synthetic */ void d(Point r3, BigInteger r4) {
            r3.f39087b = r4;
        }

        private Point() {
        }
    }

    static {
        BigInteger r3 = BigInteger.valueOf(2).pow(255).subtract(BigInteger.valueOf(19));
        f39082f = r3;
        BigInteger r4 = BigInteger.valueOf(-121665).multiply(BigInteger.valueOf(121666).modInverse(r3)).mod(r3);
        f39083g = r4;
        BigInteger r5 = BigInteger.valueOf(2).multiply(r4).mod(r3);
        f39084h = r5;
        BigInteger r6 = BigInteger.valueOf(2).modPow(r3.subtract(BigInteger.ONE).divide(BigInteger.valueOf(4)), r3);
        f39085i = r6;
        Point r7 = new Point(null);
        Point.d(r7, BigInteger.valueOf(4).multiply(BigInteger.valueOf(5).modInverse(r3)).mod(r3));
        Point.c(r7, c(Point.b(r7)));
        f39077a = Field25519.c(d(r4));
        f39078b = Field25519.c(d(r5));
        f39079c = Field25519.c(d(r6));
        int r8 = 0;
        f39080d = (Ed25519.CachedXYT[][]) Array.newInstance(Ed25519.CachedXYT.class, new int[]{32, 8});
        Point r9 = r7;
        int r10 = 0;
    L3:
        if (r10 >= 32) goto L11;
        int r11 = 0;
        Point r12 = r9;
    L5:
        if (r11 >= 8) goto L7;
        f39080d[r10][r11] = b(r12);
        r12 = a(r12, r9);
        r11 = r11 + 1;
        goto L5
    L7:
        int r13 = 0;
    L8:
        if (r13 >= 8) goto L10;
        r9 = a(r9, r9);
        r13 = r13 + 1;
        goto L8
    L10:
        r10 = r10 + 1;
        goto L3
    L11:
        Point r14 = a(r7, r7);
        f39081e = new Ed25519.CachedXYT[8];
    L12:
        if (r8 >= 8) goto L14;
        f39081e[r8] = b(r7);
        r7 = a(r7, r14);
        r8 = r8 + 1;
        goto L12
    }

    private static Point a(Point r6, Point r7) {
        Point r3 = new Point(null);
        BigInteger r4 = f39083g.multiply(Point.a(r6).multiply(Point.a(r7)).multiply(Point.b(r6)).multiply(Point.b(r7)));
        BigInteger r5 = f39082f;
        BigInteger r8 = r4.mod(r5);
        BigInteger r9 = Point.a(r6).multiply(Point.b(r7)).add(Point.a(r7).multiply(Point.b(r6)));
        BigInteger r10 = BigInteger.ONE;
        Point.c(r3, r9.multiply(r10.add(r8).modInverse(r5)).mod(r5));
        Point.d(r3, Point.b(r6).multiply(Point.b(r7)).add(Point.a(r6).multiply(Point.a(r7))).multiply(r10.subtract(r8).modInverse(r5)).mod(r5));
        return r3;
    }

    private static Ed25519.CachedXYT b(Point r6) {
        BigInteger r3 = Point.b(r6).add(Point.a(r6));
        BigInteger r4 = f39082f;
        return new Ed25519.CachedXYT(Field25519.c(d(r3.mod(r4))), Field25519.c(d(Point.b(r6).subtract(Point.a(r6)).mod(r4))), Field25519.c(d(f39084h.multiply(Point.a(r6)).multiply(Point.b(r6)).mod(r4))));
    }

    private static BigInteger c(BigInteger r5) {
        BigInteger r3 = r5.pow(2);
        BigInteger r4 = BigInteger.ONE;
        BigInteger r6 = r3.subtract(r4);
        BigInteger r7 = f39083g.multiply(r5.pow(2)).add(r4);
        BigInteger r8 = f39082f;
        BigInteger r9 = r6.multiply(r7.modInverse(r8));
        BigInteger r10 = r9.modPow(r8.add(BigInteger.valueOf(3)).divide(BigInteger.valueOf(8)), r8);
        if (r10.pow(2).subtract(r9).mod(r8).equals(BigInteger.ZERO) == true) goto L6;
        r10 = r10.multiply(f39085i).mod(r8);
    L6:
        if (r10.testBit(0) == true) goto L8;
        return r10;
    L8:
        return r8.subtract(r10);
    }

    private static byte[] d(BigInteger r4) {
        byte[] r3 = new byte[32];
        byte[] r5 = r4.toByteArray();
        int r6 = 0;
        System.arraycopy(r5, 0, r3, 32 - r5.length, r5.length);
    L4:
        if (r6 >= 16) goto L6;
        byte r7 = r3[r6];
        int r8 = 31 - r6;
        r3[r6] = r3[r8];
        r3[r8] = r7;
        r6 = r6 + 1;
        goto L4
    L6:
        return r3;
    }
}
