package com.google.crypto.tink.aead.internal;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
final class ChaCha20Util {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f38735a = null;

    static {
        f38735a = h(new byte[]{101, 120, 112, 97, 110, 100, 32, 51, 50, 45, 98, 121, 116, 101, 32, 107});
    }

    static byte[] a(byte[] r3, byte[] r4) {
        return g(b(h(r3), h(r4)));
    }

    static int[] b(int[] r4, int[] r5) {
        int[] r3 = new int[16];
        e(r3, r4);
        r3[12] = r5[0];
        r3[13] = r5[1];
        r3[14] = r5[2];
        r3[15] = r5[3];
        f(r3);
        r3[4] = r3[12];
        r3[5] = r3[13];
        r3[6] = r3[14];
        r3[7] = r3[15];
        return Arrays.copyOf(r3, 8);
    }

    static void c(int[] r3, int r4, int r5, int r6, int r7) {
        int r8 = r3[r4] + r3[r5];
        r3[r4] = r8;
        int r9 = d(r8 ^ r3[r7], 16);
        r3[r7] = r9;
        int r10 = r3[r6] + r9;
        r3[r6] = r10;
        int r11 = d(r3[r5] ^ r10, 12);
        r3[r5] = r11;
        int r12 = r3[r4] + r11;
        r3[r4] = r12;
        int r13 = d(r3[r7] ^ r12, 8);
        r3[r7] = r13;
        int r14 = r3[r6] + r13;
        r3[r6] = r14;
        r3[r5] = d(r3[r5] ^ r14, 7);
    }

    private static int d(int r3, int r4) {
        int r5 = r3 << r4;
        return (r3 >>> (-r4)) | r5;
    }

    static void e(int[] r3, int[] r4) {
        int[] r5 = f38735a;
        System.arraycopy(r5, 0, r3, 0, r5.length);
        System.arraycopy(r4, 0, r3, r5.length, 8);
    }

    static void f(int[] r16) {
        int r3 = 0;
    L4:
        if (r3 >= 10) goto L6;
        c(r16, 0, 4, 8, 12);
        c(r16, 1, 5, 9, 13);
        c(r16, 2, 6, 10, 14);
        c(r16, 3, 7, 11, 15);
        c(r16, 0, 5, 10, 15);
        c(r16, 1, 6, 11, 12);
        c(r16, 2, 7, 8, 13);
        c(r16, 3, 4, 9, 14);
        r3 = r3 + 1;
        goto L4
    }

    static byte[] g(int[] r3) {
        ByteBuffer r4 = ByteBuffer.allocate(r3.length * 4).order(ByteOrder.LITTLE_ENDIAN);
        r4.asIntBuffer().put(r3);
        return r4.array();
    }

    static int[] h(byte[] r3) {
        if ((r3.length % 4) != 0) goto L7;
        IntBuffer r4 = ByteBuffer.wrap(r3).order(ByteOrder.LITTLE_ENDIAN).asIntBuffer();
        int[] r5 = new int[r4.remaining()];
        r4.get(r5);
        return r5;
    L7:
        throw new IllegalArgumentException("invalid input length");
    }
}
