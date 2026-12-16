package com.google.crypto.tink.internal;

import com.google.crypto.tink.annotations.Alpha;
import com.inmobi.media.core.config.models.AdConfig;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
@Alpha
public final class Field25519 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f39103a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f39104b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f39105c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f39106d = null;

    static {
        f39103a = new int[]{0, 3, 6, 9, 12, 16, 19, 22, 25, 28};
        f39104b = new int[]{0, 2, 3, 5, 6, 0, 1, 3, 4, 6};
        f39105c = new int[]{67108863, 33554431};
        f39106d = new int[]{26, 25};
    }

    public static byte[] a(long[] r16) {
        long[] r3 = Arrays.copyOf(r16, 10);
        int r4 = 0;
        int r5 = 0;
    L3:
        int r8 = 2;
        if (r5 >= 2) goto L9;
        int r9 = 0;
    L6:
        if (r9 >= 9) goto L8;
        long r10 = r3[r9];
        int r14 = f39106d[r9 & 1];
        int r12 = -((int) (((r10 >> 31) & r10) >> r14));
        r3[r9] = r10 + ((long) (r12 << r14));
        r9 = r9 + 1;
        r3[r9] = r3[r9] - ((long) r12);
        goto L6
    L8:
        long r11 = r3[9];
        int r6 = -((int) (((r11 >> 31) & r11) >> 25));
        r3[9] = r11 + ((long) (r6 << 25));
        r3[0] = r3[0] - (((long) r6) * 19);
        r5 = r5 + 1;
        goto L3
    L9:
        long r13 = r3[0];
        int r7 = -((int) (((r13 >> 31) & r13) >> 26));
        r3[0] = r13 + ((long) (r7 << 26));
        r3[1] = r3[1] - ((long) r7);
        int r15 = 0;
    L10:
        if (r15 >= 2) goto L15;
        int r17 = r4;
    L12:
        if (r17 >= 9) goto L14;
        long r18 = r3[r17];
        int r19 = r17 & 1;
        int r110 = r4;
        int r20 = (int) (r18 >> f39106d[r19]);
        r3[r17] = r18 & ((long) f39105c[r19]);
        r17 = r17 + 1;
        r3[r17] = r3[r17] + ((long) r20);
        r4 = r110;
        r15 = r15;
        goto L12
    L14:
        r15 = r15 + 1;
        goto L10
    L15:
        int r111 = r4;
        long r21 = r3[9];
        r3[9] = r21 & 33554431;
        long r22 = r3[r111] + (((long) ((int) (r21 >> 25))) * 19);
        r3[r111] = r22;
        int r23 = d((int) r22, 67108845);
        int r24 = 1;
    L16:
        if (r24 >= 10) goto L18;
        r23 = r23 & b((int) r3[r24], f39105c[r24 & 1]);
        r24 = r24 + 1;
        goto L16
    L18:
        r3[r111] = r3[r111] - ((long) (67108845 & r23));
        long r25 = 33554431 & r23;
        r3[1] = r3[1] - r25;
    L19:
        if (r8 >= 10) goto L21;
        r3[r8] = r3[r8] - ((long) (67108863 & r23));
        int r26 = r8 + 1;
        r3[r26] = r3[r26] - r25;
        r8 = r8 + 2;
        goto L19
    L21:
        int r27 = r111;
    L22:
        if (r27 >= 10) goto L24;
        r3[r27] = r3[r27] << f39104b[r27];
        r27 = r27 + 1;
        goto L22
    L24:
        byte[] r28 = new byte[32];
        int r29 = r111;
    L25:
        if (r29 >= 10) goto L27;
        int r30 = f39103a[r29];
        long r31 = r28[r30];
        long r32 = r3[r29];
        r28[r30] = (byte) (r31 | (r32 & 255));
        int r33 = r30 + 1;
        r28[r33] = (byte) (((long) r28[r33]) | ((r32 >> 8) & 255));
        int r34 = r30 + 2;
        r28[r34] = (byte) (((long) r28[r34]) | ((r32 >> 16) & 255));
        int r35 = r30 + 3;
        r28[r35] = (byte) (((long) r28[r35]) | ((r32 >> 24) & 255));
        r29 = r29 + 1;
        goto L25
    L27:
        return r28;
    }

    private static int b(int r3, int r4) {
        int r5 = ~(r3 ^ r4);
        int r6 = r5 & (r5 << 16);
        int r7 = r6 & (r6 << 8);
        int r8 = r7 & (r7 << 4);
        int r9 = r8 & (r8 << 2);
        return (r9 & (r9 << 1)) >> 31;
    }

    static long[] c(byte[] r9) {
        long[] r3 = new long[10];
        int r4 = 0;
    L3:
        if (r4 >= 10) goto L5;
        int r5 = f39103a[r4];
        r3[r4] = ((((((long) (r9[r5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) | (((long) (r9[r5 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) << 8)) | (((long) (r9[r5 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) << 16)) | (((long) (r9[r5 + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) << 24)) >> f39104b[r4]) & ((long) f39105c[r4 & 1]);
        r4 = r4 + 1;
        goto L3
    L5:
        return r3;
    }

    private static int d(int r3, int r4) {
        return ~((r3 - r4) >> 31);
    }

    static void e(long[] r11, long[] r12) {
        long[] r3 = new long[10];
        long[] r4 = new long[10];
        long[] r5 = new long[10];
        long[] r6 = new long[10];
        long[] r7 = new long[10];
        long[] r8 = new long[10];
        long[] r9 = new long[10];
        long[] r10 = new long[10];
        long[] r13 = new long[10];
        long[] r14 = new long[10];
        l(r3, r12);
        l(r14, r3);
        l(r13, r14);
        f(r4, r13, r12);
        f(r5, r4, r3);
        l(r13, r5);
        f(r6, r13, r4);
        l(r13, r6);
        l(r14, r13);
        l(r13, r14);
        l(r14, r13);
        l(r13, r14);
        f(r7, r13, r6);
        l(r13, r7);
        l(r14, r13);
        int r15 = 2;
        int r16 = 2;
    L3:
        if (r16 >= 10) goto L5;
        l(r13, r14);
        l(r14, r13);
        r16 = r16 + 2;
        goto L3
    L5:
        f(r8, r14, r7);
        l(r13, r8);
        l(r14, r13);
        int r17 = 2;
    L7:
        if (r17 >= 20) goto L9;
        l(r13, r14);
        l(r14, r13);
        r17 = r17 + 2;
        goto L7
    L9:
        f(r13, r14, r8);
        l(r14, r13);
        l(r13, r14);
        int r18 = 2;
    L10:
        if (r18 >= 10) goto L12;
        l(r14, r13);
        l(r13, r14);
        r18 = r18 + 2;
        goto L10
    L12:
        f(r9, r13, r7);
        l(r13, r9);
        l(r14, r13);
        int r19 = 2;
    L14:
        if (r19 >= 50) goto L16;
        l(r13, r14);
        l(r14, r13);
        r19 = r19 + 2;
        goto L14
    L16:
        f(r10, r14, r9);
        l(r14, r10);
        l(r13, r14);
        int r20 = 2;
    L18:
        if (r20 >= 100) goto L20;
        l(r14, r13);
        l(r13, r14);
        r20 = r20 + 2;
        goto L18
    L20:
        f(r14, r13, r10);
        l(r13, r14);
        l(r14, r13);
    L21:
        if (r15 >= 50) goto L23;
        l(r13, r14);
        l(r14, r13);
        r15 = r15 + 2;
        goto L21
    L23:
        f(r13, r14, r9);
        l(r14, r13);
        l(r13, r14);
        l(r14, r13);
        l(r13, r14);
        l(r14, r13);
        f(r11, r14, r5);
    }

    static void f(long[] r3, long[] r4, long[] r5) {
        long[] r6 = new long[19];
        g(r6, r4, r5);
        h(r6, r3);
    }

    static void g(long[] r44, long[] r45, long[] r46) {
        r44[0] = r45[0] * r46[0];
        long r3 = r45[0];
        long r4 = r46[1] * r3;
        long r6 = r45[1];
        long r8 = r46[0];
        r44[1] = r4 + (r6 * r8);
        long r5 = r45[1];
        long r12 = r46[1];
        r44[2] = (((r5 * 2) * r12) + (r46[2] * r3)) + (r45[2] * r8);
        long r10 = r46[2];
        long r16 = r45[2];
        r44[3] = (((r5 * r10) + (r16 * r12)) + (r46[3] * r3)) + (r45[3] * r8);
        long r18 = r46[3];
        long r22 = r45[3];
        r44[4] = (((r16 * r10) + (((r5 * r18) + (r22 * r12)) * 2)) + (r46[4] * r3)) + (r45[4] * r8);
        long r14 = (r16 * r18) + (r22 * r10);
        long r20 = r46[4];
        long r15 = r14 + (r5 * r20);
        long r24 = r45[4];
        r44[5] = ((r15 + (r24 * r12)) + (r46[5] * r3)) + (r45[5] * r8);
        long r26 = r46[5];
        long r17 = (r22 * r18) + (r5 * r26);
        long r28 = r45[5];
        r44[6] = (((((r17 + (r28 * r12)) * 2) + (r16 * r20)) + (r24 * r10)) + (r46[6] * r3)) + (r45[6] * r8);
        long r19 = (((r22 * r20) + (r24 * r18)) + (r16 * r26)) + (r28 * r10);
        long r30 = r46[6];
        long r110 = r19 + (r5 * r30);
        long r32 = r45[6];
        r44[7] = ((r110 + (r32 * r12)) + (r46[7] * r3)) + (r45[7] * r8);
        long r34 = (r22 * r26) + (r28 * r18);
        long r36 = r46[7];
        long r35 = r34 + (r5 * r36);
        long r38 = r45[7];
        r44[8] = (((((r24 * r20) + ((r35 + (r38 * r12)) * 2)) + (r16 * r30)) + (r32 * r10)) + (r46[8] * r3)) + (r45[8] * r8);
        long r111 = (((((r24 * r26) + (r28 * r20)) + (r22 * r30)) + (r32 * r18)) + (r16 * r36)) + (r38 * r10);
        long r37 = r46[8];
        long r112 = r111 + (r5 * r37);
        long r40 = r45[8];
        r44[9] = ((r112 + (r40 * r12)) + (r3 * r46[9])) + (r45[9] * r8);
        long r7 = ((r28 * r26) + (r22 * r36)) + (r38 * r18);
        long r9 = r46[9];
        long r11 = r45[9];
        r44[10] = ((((((r7 + (r5 * r9)) + (r12 * r11)) * 2) + (r24 * r30)) + (r32 * r20)) + (r16 * r37)) + (r40 * r10);
        r44[11] = (((((((r28 * r30) + (r32 * r26)) + (r24 * r36)) + (r38 * r20)) + (r22 * r37)) + (r40 * r18)) + (r16 * r9)) + (r10 * r11);
        r44[12] = (((r32 * r30) + (((((r28 * r36) + (r38 * r26)) + (r22 * r9)) + (r18 * r11)) * 2)) + (r24 * r37)) + (r40 * r20);
        r44[13] = (((((r32 * r36) + (r38 * r30)) + (r28 * r37)) + (r40 * r26)) + (r24 * r9)) + (r20 * r11);
        r44[14] = (((((r38 * r36) + (r28 * r9)) + (r26 * r11)) * 2) + (r32 * r37)) + (r40 * r30);
        r44[15] = (((r38 * r37) + (r40 * r36)) + (r32 * r9)) + (r30 * r11);
        r44[16] = (r40 * r37) + (((r38 * r9) + (r36 * r11)) * 2);
        r44[17] = (r40 * r9) + (r37 * r11);
        r44[18] = (r11 * 2) * r9;
    }

    static void h(long[] r3, long[] r4) {
        if (r3.length == 19) goto L6;
        long[] r5 = new long[19];
        System.arraycopy(r3, 0, r5, 0, r3.length);
        r3 = r5;
    L6:
        j(r3);
        i(r3);
        System.arraycopy(r3, 0, r4, 0, 10);
    }

    static void i(long[] r14) {
        r14[10] = 0;
        int r4 = 0;
    L4:
        if (r4 >= 10) goto L6;
        long r8 = r14[r4];
        long r6 = r8 / 67108864;
        r14[r4] = r8 - (r6 << 26);
        int r5 = r4 + 1;
        long r9 = r14[r5] + r6;
        r14[r5] = r9;
        long r7 = r9 / 33554432;
        r14[r5] = r9 - (r7 << 25);
        r4 = r4 + 2;
        r14[r4] = r14[r4] + r7;
        goto L4
    L6:
        long r10 = r14[0];
        long r11 = r14[10];
        long r12 = r10 + (r11 << 4);
        r14[0] = r12;
        long r13 = r12 + (r11 << 1);
        r14[0] = r13;
        long r15 = r13 + r11;
        r14[0] = r15;
        r14[10] = 0;
        long r3 = r15 / 67108864;
        r14[0] = r15 - (r3 << 26);
        r14[1] = r14[1] + r3;
    }

    static void j(long[] r9) {
        long r3 = r9[8];
        long r4 = r9[18];
        long r5 = r3 + (r4 << 4);
        r9[8] = r5;
        long r6 = r5 + (r4 << 1);
        r9[8] = r6;
        r9[8] = r6 + r4;
        long r7 = r9[7];
        long r8 = r9[17];
        long r10 = r7 + (r8 << 4);
        r9[7] = r10;
        long r11 = r10 + (r8 << 1);
        r9[7] = r11;
        r9[7] = r11 + r8;
        long r12 = r9[6];
        long r13 = r9[16];
        long r14 = r12 + (r13 << 4);
        r9[6] = r14;
        long r15 = r14 + (r13 << 1);
        r9[6] = r15;
        r9[6] = r15 + r13;
        long r16 = r9[5];
        long r17 = r9[15];
        long r18 = r16 + (r17 << 4);
        r9[5] = r18;
        long r19 = r18 + (r17 << 1);
        r9[5] = r19;
        r9[5] = r19 + r17;
        long r20 = r9[4];
        long r21 = r9[14];
        long r22 = r20 + (r21 << 4);
        r9[4] = r22;
        long r23 = r22 + (r21 << 1);
        r9[4] = r23;
        r9[4] = r23 + r21;
        long r24 = r9[3];
        long r25 = r9[13];
        long r26 = r24 + (r25 << 4);
        r9[3] = r26;
        long r27 = r26 + (r25 << 1);
        r9[3] = r27;
        r9[3] = r27 + r25;
        long r28 = r9[2];
        long r29 = r9[12];
        long r30 = r28 + (r29 << 4);
        r9[2] = r30;
        long r31 = r30 + (r29 << 1);
        r9[2] = r31;
        r9[2] = r31 + r29;
        long r32 = r9[1];
        long r33 = r9[11];
        long r34 = r32 + (r33 << 4);
        r9[1] = r34;
        long r35 = r34 + (r33 << 1);
        r9[1] = r35;
        r9[1] = r35 + r33;
        long r36 = r9[0];
        long r37 = r9[10];
        long r38 = r36 + (r37 << 4);
        r9[0] = r38;
        long r39 = r38 + (r37 << 1);
        r9[0] = r39;
        r9[0] = r39 + r37;
    }

    static void k(long[] r3, long[] r4, long r5) {
        int r6 = 0;
    L4:
        if (r6 >= 10) goto L6;
        r3[r6] = r4[r6] * r5;
        r6 = r6 + 1;
        goto L4
    }

    static void l(long[] r3, long[] r4) {
        long[] r5 = new long[19];
        m(r5, r4);
        h(r5, r3);
    }

    private static void m(long[] r30, long[] r31) {
        long r3 = r31[0];
        r30[0] = r3 * r3;
        long r4 = r31[0];
        r30[1] = (r4 * 2) * r31[1];
        long r5 = r31[1];
        r30[2] = ((r5 * r5) + (r31[2] * r4)) * 2;
        long r6 = r31[2];
        r30[3] = ((r5 * r6) + (r31[3] * r4)) * 2;
        long r15 = r31[3];
        r30[4] = ((r6 * r6) + ((r5 * 4) * r15)) + ((r4 * 2) * r31[4]);
        long r13 = r31[4];
        r30[5] = (((r6 * r15) + (r5 * r13)) + (r31[5] * r4)) * 2;
        long r8 = ((r15 * r15) + (r6 * r13)) + (r31[6] * r4);
        long r20 = r31[5];
        r30[6] = (r8 + ((r5 * 2) * r20)) * 2;
        long r17 = r31[6];
        r30[7] = ((((r15 * r13) + (r6 * r20)) + (r5 * r17)) + (r31[7] * r4)) * 2;
        long r22 = (r6 * r17) + (r31[8] * r4);
        long r24 = r31[7];
        r30[8] = (r13 * r13) + ((r22 + (((r5 * r24) + (r15 * r20)) * 2)) * 2);
        long r9 = ((r13 * r20) + (r15 * r17)) + (r6 * r24);
        long r23 = r31[8];
        r30[9] = ((r9 + (r5 * r23)) + (r4 * r31[9])) * 2;
        long r26 = r31[9];
        r30[10] = ((((r20 * r20) + (r13 * r17)) + (r6 * r23)) + (((r15 * r24) + (r5 * r26)) * 2)) * 2;
        r30[11] = ((((r20 * r17) + (r13 * r24)) + (r15 * r23)) + (r6 * r26)) * 2;
        r30[12] = (r17 * r17) + (((r13 * r23) + (((r20 * r24) + (r15 * r26)) * 2)) * 2);
        r30[13] = (((r17 * r24) + (r20 * r23)) + (r13 * r26)) * 2;
        r30[14] = (((r24 * r24) + (r17 * r23)) + ((r20 * 2) * r26)) * 2;
        r30[15] = ((r24 * r23) + (r17 * r26)) * 2;
        r30[16] = (r23 * r23) + ((r24 * 4) * r26);
        r30[17] = (r23 * 2) * r26;
        r30[18] = (2 * r26) * r26;
    }

    static void n(long[] r3, long[] r4) {
        o(r3, r4, r3);
    }

    static void o(long[] r5, long[] r6, long[] r7) {
        int r3 = 0;
    L4:
        if (r3 >= 10) goto L6;
        r5[r3] = r6[r3] - r7[r3];
        r3 = r3 + 1;
        goto L4
    }

    static void p(long[] r3, long[] r4) {
        q(r3, r3, r4);
    }

    static void q(long[] r5, long[] r6, long[] r7) {
        int r3 = 0;
    L4:
        if (r3 >= 10) goto L6;
        r5[r3] = r6[r3] + r7[r3];
        r3 = r3 + 1;
        goto L4
    }
}
