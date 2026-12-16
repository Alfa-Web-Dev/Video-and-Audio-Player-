package com.google.crypto.tink.subtle;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class Bytes {
    public static byte[] a(byte[]... r7) {
        int r3 = r7.length;
        int r4 = 0;
        int r5 = 0;
    L3:
        if (r4 >= r3) goto L9;
        byte[] r6 = r7[r4];
        if (r5 > (Integer.MAX_VALUE - r6.length)) goto L8;
        r5 = r5 + r6.length;
        r4 = r4 + 1;
        goto L3
    L8:
        throw new GeneralSecurityException("exceeded size limit");
    L9:
        byte[] r8 = new byte[r5];
        int r9 = r7.length;
        int r10 = 0;
        int r11 = 0;
    L10:
        if (r10 >= r9) goto L12;
        byte[] r12 = r7[r10];
        System.arraycopy(r12, 0, r8, r11, r12.length);
        r11 = r11 + r12.length;
        r10 = r10 + 1;
        goto L10
    L12:
        return r8;
    }

    public static final boolean b(byte[] r3, byte[] r4) {
        return MessageDigest.isEqual(r3, r4);
    }

    public static final void c(ByteBuffer r3, ByteBuffer r4, ByteBuffer r5, int r6) {
        if (r6 < 0) goto L14;
        if (r4.remaining() < r6) goto L14;
        if (r5.remaining() < r6) goto L14;
        if (r3.remaining() < r6) goto L14;
        int r7 = 0;
    L10:
        if (r7 >= r6) goto L12;
        r3.put((byte) (r4.get() ^ r5.get()));
        r7 = r7 + 1;
        goto L10
    L12:
        return;
    L14:
        throw new IllegalArgumentException("That combination of buffers, offsets and length to xor result in out-of-bond accesses.");
    }

    public static final byte[] d(byte[] r4, int r5, byte[] r6, int r7, int r8) {
        if (r8 < 0) goto L12;
        if ((r4.length - r8) < r5) goto L12;
        if ((r6.length - r8) < r7) goto L12;
        byte[] r3 = new byte[r8];
        int r9 = 0;
    L8:
        if (r9 >= r8) goto L10;
        r3[r9] = (byte) (r4[r9 + r5] ^ r6[r9 + r7]);
        r9 = r9 + 1;
        goto L8
    L10:
        return r3;
    L12:
        throw new IllegalArgumentException("That combination of buffers, offsets and length to xor result in out-of-bond accesses.");
    }

    public static final byte[] e(byte[] r3, byte[] r4) {
        if (r3.length != r4.length) goto L7;
        return d(r3, 0, r4, 0, r3.length);
    L7:
        throw new IllegalArgumentException("The lengths of x and y should match.");
    }

    public static final byte[] f(byte[] r5, byte[] r6) {
        if (r5.length < r6.length) goto L10;
        int r3 = r5.length - r6.length;
        byte[] r7 = Arrays.copyOf(r5, r5.length);
        int r4 = 0;
    L6:
        if (r4 >= r6.length) goto L8;
        int r8 = r3 + r4;
        r7[r8] = (byte) (r7[r8] ^ r6[r4]);
        r4 = r4 + 1;
        goto L6
    L8:
        return r7;
    L10:
        throw new IllegalArgumentException("xorEnd requires a.length >= b.length");
    }
}
