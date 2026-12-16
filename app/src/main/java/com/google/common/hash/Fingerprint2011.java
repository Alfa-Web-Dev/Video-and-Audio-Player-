package com.google.common.hash;

import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
final class Fingerprint2011 extends AbstractNonStreamingHashFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final HashFunction f37444a = null;

    static {
        f37444a = new Fingerprint2011();
    }

    Fingerprint2011() {
    }

    static long f(byte[] r8, int r9, int r10) {
        if (r10 > 32) goto L6;
        long r3 = k(r8, r9, r10, -1397348546323613475L);
    L9:
        long r4 = -6505348102511208375L;
        if (r10 < 8) goto L12;
        long r5 = LittleEndianByteArray.b(r8, r9);
    L14:
        if (r10 < 9) goto L16;
        r4 = LittleEndianByteArray.b(r8, (r9 + r10) - 8);
    L16:
        long r11 = i(r3 + r4, r5);
        if (r11 == 0) goto L23;
        if (r11 == 1) goto L23;
        return r11;
    L23:
        return r11 - 2;
    L12:
        r5 = -6505348102511208375L;
        goto L14
    L6:
        if (r10 > 64) goto L8;
        r3 = j(r8, r9, r10);
        goto L9
    L8:
        r3 = h(r8, r9, r10);
        goto L9
    }

    private static long h(byte[] r22, int r23, int r24) {
        byte[] r3 = r22;
        long r8 = LittleEndianByteArray.b(r22, r23);
        int r10 = r23 + r24;
        long r4 = LittleEndianByteArray.b(r3, r10 - 16) ^ (-8261664234251669945L);
        long r13 = (-6505348102511208375L) ^ LittleEndianByteArray.b(r3, r10 - 56);
        long[] r6 = new long[2];
        long[] r15 = new long[2];
        long r5 = r24;
        n(r3, r10 - 64, r5, r4, r6);
        n(r3, r10 - 32, r5 * (-8261664234251669945L), -6505348102511208375L, r15);
        long[] r11 = r15;
        long r14 = r13 + (m(r6[1]) * (-8261664234251669945L));
        long r7 = Long.rotateRight(r8 + r14, 39) * (-8261664234251669945L);
        int r9 = (r24 - 1) & (-64);
        long r12 = Long.rotateRight(r4, 33) * (-8261664234251669945L);
        long r16 = r7;
        int r17 = r23;
    L3:
        long r18 = Long.rotateRight(((r16 + r12) + r6[0]) + LittleEndianByteArray.b(r3, r17 + 16), 37) * (-8261664234251669945L);
        long r19 = Long.rotateRight((r12 + r6[1]) + LittleEndianByteArray.b(r3, r17 + 48), 42) * (-8261664234251669945L);
        long r110 = r11[1] ^ r18;
        long r111 = r19 ^ r6[0];
        long r112 = Long.rotateRight(r11[0] ^ r14, 33);
        n(r3, r17, r6[1] * (-8261664234251669945L), r11[0] + r110, r6);
        int r21 = r17;
        long[] r20 = r11;
        r12 = r111;
        n(r22, r21 + 32, r11[1] + r112, r12, r20);
        r17 = r21 + 64;
        r9 = r9 - 64;
        if (r9 == 0) goto L6;
        r3 = r22;
        r11 = r20;
        r16 = r112;
        r14 = r110;
        goto L3
    L6:
        return i((i(r6[0], r20[0]) + (m(r12) * (-8261664234251669945L))) + r110, i(r6[1], r20[1]) + r112);
    }

    static long i(long r5, long r7) {
        long r8 = (r7 ^ r5) * (-4132994306676758123L);
        long r6 = (r5 ^ (r8 ^ (r8 >>> 47))) * (-4132994306676758123L);
        return (r6 ^ (r6 >>> 47)) * (-4132994306676758123L);
    }

    private static long j(byte[] r22, int r23, int r24) {
        long r3 = LittleEndianByteArray.b(r22, r23 + 24);
        int r4 = r23 + r24;
        int r8 = r4 - 16;
        long r5 = LittleEndianByteArray.b(r22, r23) + ((((long) r24) + LittleEndianByteArray.b(r22, r8)) * (-6505348102511208375L));
        long r6 = Long.rotateRight(r5 + r3, 52);
        long r13 = Long.rotateRight(r5, 37);
        long r7 = r5 + LittleEndianByteArray.b(r22, r23 + 8);
        long r14 = r13 + Long.rotateRight(r7, 7);
        int r9 = r23 + 16;
        long r10 = r7 + LittleEndianByteArray.b(r22, r9);
        long r11 = r3 + r10;
        long r12 = (r6 + Long.rotateRight(r10, 31)) + r14;
        long r15 = LittleEndianByteArray.b(r22, r9) + LittleEndianByteArray.b(r22, r4 - 32);
        long r16 = LittleEndianByteArray.b(r22, r4 - 8);
        long r17 = Long.rotateRight(r15 + r16, 52);
        long r18 = Long.rotateRight(r15, 37);
        long r19 = r15 + LittleEndianByteArray.b(r22, r4 - 24);
        long r110 = r18 + Long.rotateRight(r19, 7);
        long r20 = r19 + LittleEndianByteArray.b(r22, r8);
        return m((m(((r11 + ((r17 + Long.rotateRight(r20, 31)) + r110)) * (-4288712594273399085L)) + (((r16 + r20) + r12) * (-6505348102511208375L))) * (-6505348102511208375L)) + r12) * (-4288712594273399085L);
    }

    static long k(byte[] r6, int r7, int r8, long r9) {
        int r3 = r8 & (-8);
        int r4 = r8 & 7;
        long r10 = r9 ^ (((long) r8) * (-4132994306676758123L));
        int r11 = 0;
    L3:
        if (r11 >= r3) goto L5;
        r10 = (r10 ^ (m(LittleEndianByteArray.b(r6, r7 + r11) * (-4132994306676758123L)) * (-4132994306676758123L))) * (-4132994306676758123L);
        r11 = r11 + 8;
        goto L3
    L5:
        if (r4 == 0) goto L8;
        r10 = (LittleEndianByteArray.c(r6, r7 + r3, r4) ^ r10) * (-4132994306676758123L);
    L8:
        return m(m(r10) * (-4132994306676758123L));
    }

    private static long m(long r3) {
        return r3 ^ (r3 >>> 47);
    }

    private static void n(byte[] r6, int r7, long r8, long r10, long[] r12) {
        long r3 = LittleEndianByteArray.b(r6, r7);
        long r4 = LittleEndianByteArray.b(r6, r7 + 8);
        long r5 = LittleEndianByteArray.b(r6, r7 + 16);
        long r9 = LittleEndianByteArray.b(r6, r7 + 24);
        long r11 = r8 + r3;
        long r13 = (r4 + r11) + r5;
        long r14 = Long.rotateRight((r10 + r11) + r9, 51) + Long.rotateRight(r13, 23);
        r12[0] = r13 + r9;
        r12[1] = r14 + r11;
    }

    @Override // com.google.common.hash.AbstractNonStreamingHashFunction
    public HashCode b(byte[] r3, int r4, int r5) {
        Preconditions.y(r4, r4 + r5, r3.length);
        return HashCode.n(f(r3, r4, r5));
    }

    @Override // com.google.common.hash.HashFunction
    public int d() {
        return 64;
    }

    public String toString() {
        return "Hashing.fingerprint2011()";
    }
}
