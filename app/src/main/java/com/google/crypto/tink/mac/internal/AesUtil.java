package com.google.crypto.tink.mac.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class AesUtil {
    public static byte[] a(byte[] r3) {
        if (r3.length >= 16) goto L7;
        byte[] r4 = Arrays.copyOf(r3, 16);
        r4[r3.length] = -128;
        return r4;
    L7:
        throw new IllegalArgumentException("x must be smaller than a block.");
    }

    public static byte[] b(byte[] r6) {
        if (r6.length != 16) goto L14;
        byte[] r3 = new byte[16];
        int r4 = 0;
    L6:
        if (r4 >= 16) goto L11;
        byte r5 = (byte) ((r6[r4] << 1) & 254);
        r3[r4] = r5;
        if (r4 >= 15) goto L10;
        r3[r4] = (byte) (((byte) ((r6[r4 + 1] >> 7) & 1)) | r5);
    L10:
        r4 = r4 + 1;
        goto L6
    L11:
        r3[15] = (byte) (((byte) ((r6[0] >> 7) & 135)) ^ r3[15]);
        return r3;
    L14:
        throw new IllegalArgumentException("value must be a block.");
    }
}
