package com.google.common.hash;

import androidx.media3.muxer.MuxerUtil;
import com.google.common.base.Preconditions;
import com.inmobi.media.core.config.models.AdConfig;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
final class FarmHashFingerprint64 extends AbstractNonStreamingHashFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final HashFunction f37443a = null;

    static {
        f37443a = new FarmHashFingerprint64();
    }

    FarmHashFingerprint64() {
    }

    static long f(byte[] r3, int r4, int r5) {
        if (r5 > 32) goto L11;
        if (r5 > 16) goto L9;
        return h(r3, r4, r5);
    L9:
        return j(r3, r4, r5);
    L11:
        if (r5 > 64) goto L15;
        return k(r3, r4, r5);
    L15:
        return m(r3, r4, r5);
    }

    private static long h(byte[] r12, int r13, int r14) {
        if (r14 < 8) goto L7;
        long r9 = (((long) r14) * 2) - 7286425919675154353L;
        long r3 = LittleEndianByteArray.b(r12, r13) - 7286425919675154353L;
        long r15 = LittleEndianByteArray.b(r12, (r13 + r14) - 8);
        return i((Long.rotateRight(r15, 37) * r9) + r3, (Long.rotateRight(r3, 25) + r15) * r9, r9);
    L7:
        if (r14 >= 4) goto L9;
        if (r14 > 0) goto L12;
        return -7286425919675154353L;
    L12:
        return n((((long) ((r12[r13] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) + ((r12[(r14 >> 1) + r13] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8))) * (-7286425919675154353L)) ^ (((long) (r14 + ((r12[r13 + (r14 - 1)] & 255) << 2))) * (-4348849565147123417L))) * (-7286425919675154353L);
    L9:
        return i(((long) r14) + ((((long) LittleEndianByteArray.a(r12, r13)) & MuxerUtil.UNSIGNED_INT_MAX_VALUE) << 3), ((long) LittleEndianByteArray.a(r12, (r13 + r14) - 4)) & MuxerUtil.UNSIGNED_INT_MAX_VALUE, ((long) (r14 * 2)) - 7286425919675154353L);
    }

    private static long i(long r3, long r5, long r7) {
        long r4 = (r3 ^ r5) * r7;
        long r6 = ((r4 ^ (r4 >>> 47)) ^ r5) * r7;
        return (r6 ^ (r6 >>> 47)) * r7;
    }

    private static long j(byte[] r16, int r17, int r18) {
        long r10 = (((long) r18) * 2) - 7286425919675154353L;
        long r3 = LittleEndianByteArray.b(r16, r17) * (-5435081209227447693L);
        long r6 = LittleEndianByteArray.b(r16, r17 + 8);
        int r4 = r17 + r18;
        long r8 = LittleEndianByteArray.b(r16, r4 - 8) * r10;
        return i((Long.rotateRight(r3 + r6, 43) + Long.rotateRight(r8, 30)) + (LittleEndianByteArray.b(r16, r4 - 16) * (-7286425919675154353L)), r8 + (r3 + Long.rotateRight(r6 - 7286425919675154353L, 18)), r10);
    }

    private static long k(byte[] r20, int r21, int r22) {
        long r10 = (((long) r22) * 2) - 7286425919675154353L;
        long r3 = LittleEndianByteArray.b(r20, r21) * (-7286425919675154353L);
        long r6 = LittleEndianByteArray.b(r20, r21 + 8);
        int r4 = r21 + r22;
        long r8 = LittleEndianByteArray.b(r20, r4 - 8) * r10;
        long r14 = (Long.rotateRight(r3 + r6, 43) + Long.rotateRight(r8, 30)) + (LittleEndianByteArray.b(r20, r4 - 16) * (-7286425919675154353L));
        long r9 = i(r14, r8 + (Long.rotateRight(r6 - 7286425919675154353L, 18) + r3), r10);
        long r13 = LittleEndianByteArray.b(r20, r21 + 16) * r10;
        long r15 = LittleEndianByteArray.b(r20, r21 + 24);
        long r7 = (r14 + LittleEndianByteArray.b(r20, r4 - 32)) * r10;
        return i((Long.rotateRight(r13 + r15, 43) + Long.rotateRight(r7, 30)) + ((r9 + LittleEndianByteArray.b(r20, r4 - 24)) * r10), (r13 + Long.rotateRight(r3 + r15, 18)) + r7, r10);
    }

    private static long m(byte[] r32, int r33, int r34) {
        long r3 = 81;
        long r7 = -5435081209227447693L;
        long r4 = (r3 * (-5435081209227447693L)) + 113;
        long r12 = n((r4 * (-7286425919675154353L)) + 113) * (-7286425919675154353L);
        long[] r6 = new long[2];
        long[] r11 = new long[2];
        char r9 = 1;
        int r5 = r34 - 1;
        int r10 = r33 + ((r5 / 64) * 64);
        int r14 = r5 & 63;
        int r15 = r10 + r14;
        int r16 = r15 - 63;
        long r8 = r4;
        long r13 = (r3 * (-7286425919675154353L)) + LittleEndianByteArray.b(r32, r33);
        int r17 = r33;
    L3:
        long r18 = r7;
        long r19 = Long.rotateRight(((r13 + r8) + r6[0]) + LittleEndianByteArray.b(r32, r17 + 8), 37) * r18;
        long r20 = Long.rotateRight((r8 + r6[r9]) + LittleEndianByteArray.b(r32, r17 + 48), 42) * r18;
        long r21 = r19 ^ r11[r9];
        char r22 = r9;
        long r23 = r20 + (r6[0] + LittleEndianByteArray.b(r32, r17 + 40));
        long r110 = Long.rotateRight(r12 + r11[0], 33) * r18;
        o(r32, r17, r6[r22] * r18, r21 + r11[0], r6);
        int r26 = r17;
        long[] r25 = r6;
        o(r32, r26 + 32, r11[r22] + r110, r23 + LittleEndianByteArray.b(r32, r26 + 16), r11);
        r17 = r26 + 64;
        if (r17 == r10) goto L5;
        r13 = r110;
        r7 = r18;
        r12 = r21;
        r9 = r22;
        r8 = r23;
        r6 = r25;
        goto L3
    L5:
        long r30 = ((r21 & 255) << r22) + r18;
        long r24 = r11[0] + ((long) r14);
        r11[0] = r24;
        long r27 = r25[0] + r24;
        r25[0] = r27;
        r11[0] = r11[0] + r27;
        long r28 = Long.rotateRight(((r110 + r23) + r25[0]) + LittleEndianByteArray.b(r32, r15 - 55), 37) * r30;
        long r29 = Long.rotateRight((r23 + r25[r22]) + LittleEndianByteArray.b(r32, r15 - 15), 42) * r30;
        long r111 = r28 ^ (r11[r22] * 9);
        long r31 = r29 + ((r25[0] * 9) + LittleEndianByteArray.b(r32, r15 - 23));
        long r35 = Long.rotateRight(r21 + r11[0], 33) * r30;
        o(r32, r16, r25[r22] * r30, r11[0] + r111, r25);
        o(r32, r15 - 31, r11[r22] + r35, LittleEndianByteArray.b(r32, r15 - 47) + r31, r11);
        return i((i(r25[0], r11[0], r30) + (n(r31) * (-4348849565147123417L))) + r111, i(r25[r22], r11[r22], r30) + r35, r30);
    }

    private static long n(long r3) {
        return r3 ^ (r3 >>> 47);
    }

    private static void o(byte[] r6, int r7, long r8, long r10, long[] r12) {
        long r3 = LittleEndianByteArray.b(r6, r7);
        long r4 = LittleEndianByteArray.b(r6, r7 + 8);
        long r5 = LittleEndianByteArray.b(r6, r7 + 16);
        long r9 = LittleEndianByteArray.b(r6, r7 + 24);
        long r11 = r8 + r3;
        long r13 = (r4 + r11) + r5;
        long r14 = Long.rotateRight((r10 + r11) + r9, 21) + Long.rotateRight(r13, 44);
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
        return "Hashing.farmHashFingerprint64()";
    }
}
