package com.google.crypto.tink.internal;

import com.google.crypto.tink.annotations.Alpha;
import com.google.crypto.tink.subtle.Bytes;
import com.google.crypto.tink.subtle.Hex;
import com.inmobi.media.core.config.models.AdConfig;
import java.security.InvalidKeyException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
@Alpha
public final class Curve25519 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final byte[][] f39062a = null;

    static {
        f39062a = new byte[][]{new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new byte[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new byte[]{-32, -21, 122, 124, 59, 65, -72, -82, 22, 86, -29, -6, -15, -97, -60, 106, -38, 9, -115, -21, -100, 50, -79, -3, -122, 98, 5, 22, 95, 73, -72, 0}, new byte[]{95, -100, -107, -68, -93, 80, -116, 36, -79, -48, -79, 85, -100, -125, -17, 91, 4, 68, 92, -60, 88, 28, -114, -122, -40, 34, 78, -35, -48, -97, 17, 87}, new byte[]{-20, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 127}, new byte[]{-19, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 127}, new byte[]{-18, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 127}};
    }

    static void a(long[] r6, long[] r7, int r8) {
        int r9 = -r8;
        int r3 = 0;
    L4:
        if (r3 >= 10) goto L6;
        long r4 = r6[r3];
        r6[r3] = ((int) r4) ^ ((((int) r4) ^ ((int) r7[r3])) & r9);
        r3 = r3 + 1;
        goto L4
    }

    public static void b(long[] r17, byte[] r18, byte[] r19) {
        long[] r10 = Field25519.c(f(r19));
        long[] r3 = new long[19];
        long[] r4 = new long[19];
        r4[0] = 1;
        long[] r6 = new long[19];
        r6[0] = 1;
        long[] r7 = new long[19];
        long[] r8 = new long[19];
        long[] r9 = new long[19];
        r9[0] = 1;
        long[] r12 = new long[19];
        long[] r5 = new long[19];
        r5[0] = 1;
        System.arraycopy(r10, 0, r3, 0, 10);
        int r14 = 0;
    L4:
        if (r14 >= 32) goto L10;
        int r15 = r18[31 - r14] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        long[] r11 = r8;
        long[] r13 = r9;
        long[] r16 = r3;
        long[] r20 = r4;
        long[] r21 = r12;
        long[] r22 = r5;
        int r23 = 0;
    L7:
        if (r23 >= 8) goto L9;
        int r110 = (r15 >> (7 - r23)) & 1;
        e(r6, r16, r110);
        e(r7, r20, r110);
        d(r21, r22, r11, r13, r6, r7, r16, r20, r10);
        e(r21, r11, r110);
        e(r22, r13, r110);
        r23 = r23 + 1;
        long[] r111 = r6;
        r6 = r21;
        r21 = r111;
        long[] r112 = r7;
        r7 = r22;
        r22 = r112;
        long[] r113 = r16;
        r16 = r11;
        r11 = r113;
        long[] r114 = r20;
        r20 = r13;
        r13 = r114;
        goto L7
    L9:
        r14 = r14 + 1;
        r12 = r21;
        r5 = r22;
        r3 = r16;
        r4 = r20;
        r8 = r11;
        r9 = r13;
        goto L4
    L10:
        long[] r24 = new long[10];
        Field25519.e(r24, r7);
        Field25519.f(r17, r6, r24);
        if (c(r10, r17, r3, r4) == false) goto L14;
        return;
    L14:
        throw new IllegalStateException("Arithmetic error in curve multiplication with the public key: " + Hex.b(r19));
    }

    private static boolean c(long[] r8, long[] r9, long[] r10, long[] r11) {
        long[] r3 = new long[10];
        long[] r4 = new long[10];
        long[] r5 = new long[11];
        long[] r6 = new long[11];
        long[] r7 = new long[11];
        Field25519.f(r3, r8, r9);
        Field25519.q(r4, r8, r9);
        long[] r12 = new long[10];
        r12[0] = 486662;
        Field25519.q(r6, r4, r12);
        Field25519.f(r6, r6, r11);
        Field25519.p(r6, r10);
        Field25519.f(r6, r6, r3);
        Field25519.f(r6, r6, r10);
        Field25519.k(r5, r6, 4);
        Field25519.i(r5);
        Field25519.f(r6, r3, r11);
        Field25519.o(r6, r6, r11);
        Field25519.f(r7, r4, r10);
        Field25519.q(r6, r6, r7);
        Field25519.l(r6, r6);
        return Bytes.b(Field25519.a(r5), Field25519.a(r6));
    }

    private static void d(long[] r13, long[] r14, long[] r15, long[] r16, long[] r17, long[] r18, long[] r19, long[] r20, long[] r21) {
        long[] r5 = Arrays.copyOf(r17, 10);
        long[] r7 = new long[19];
        long[] r8 = new long[19];
        long[] r9 = new long[19];
        long[] r10 = new long[19];
        long[] r11 = new long[19];
        long[] r12 = new long[19];
        long[] r6 = new long[19];
        Field25519.p(r17, r18);
        Field25519.n(r18, r5);
        long[] r22 = Arrays.copyOf(r19, 10);
        Field25519.p(r19, r20);
        Field25519.n(r20, r22);
        Field25519.g(r10, r19, r18);
        Field25519.g(r11, r17, r20);
        Field25519.j(r10);
        Field25519.i(r10);
        Field25519.j(r11);
        Field25519.i(r11);
        System.arraycopy(r10, 0, r22, 0, 10);
        Field25519.p(r10, r11);
        Field25519.n(r11, r22);
        Field25519.l(r6, r10);
        Field25519.l(r12, r11);
        Field25519.g(r11, r12, r21);
        Field25519.j(r11);
        Field25519.i(r11);
        System.arraycopy(r6, 0, r15, 0, 10);
        System.arraycopy(r11, 0, r16, 0, 10);
        Field25519.l(r8, r17);
        Field25519.l(r9, r18);
        Field25519.g(r13, r8, r9);
        Field25519.j(r13);
        Field25519.i(r13);
        Field25519.n(r9, r8);
        Arrays.fill(r7, 10, 18, 0);
        Field25519.k(r7, r9, 121665);
        Field25519.i(r7);
        Field25519.p(r7, r8);
        Field25519.g(r14, r9, r7);
        Field25519.j(r14);
        Field25519.i(r14);
    }

    static void e(long[] r6, long[] r7, int r8) {
        int r9 = -r8;
        int r3 = 0;
    L4:
        if (r3 >= 10) goto L6;
        long r4 = r6[r3];
        int r5 = (((int) r4) ^ ((int) r7[r3])) & r9;
        r6[r3] = ((int) r4) ^ r5;
        r7[r3] = ((int) r7[r3]) ^ r5;
        r3 = r3 + 1;
        goto L4
    }

    private static byte[] f(byte[] r3) {
        if (r3.length != 32) goto L14;
        byte[] r4 = Arrays.copyOf(r3, r3.length);
        r4[31] = (byte) (r4[31] & 127);
        int r5 = 0;
    L5:
        byte[][] r6 = f39062a;
        if (r5 >= r6.length) goto L12;
        if (Bytes.b(r6[r5], r4) == true) goto L11;
        r5 = r5 + 1;
        goto L5
    L11:
        throw new InvalidKeyException("Banned public key: " + Hex.b(r6[r5]));
    L12:
        return r4;
    L14:
        throw new InvalidKeyException("Public key length is not 32-byte");
    }
}
