package com.google.crypto.tink.internal;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class BigIntegerEncoding {
    public static BigInteger a(byte[] r3) {
        return new BigInteger(1, r3);
    }

    public static byte[] b(BigInteger r3) {
        if (r3.signum() == (-1)) goto L7;
        return r3.toByteArray();
    L7:
        throw new IllegalArgumentException("n must not be negative");
    }

    public static byte[] c(BigInteger r4, int r5) {
        if (r4.signum() == (-1)) goto L22;
        byte[] r6 = r4.toByteArray();
        if (r6.length != r5) goto L7;
        return r6;
    L7:
        int r3 = r5 + 1;
        if (r6.length > r3) goto L20;
        if (r6.length == r3) goto L12;
        byte[] r7 = new byte[r5];
        System.arraycopy(r6, 0, r7, r5 - r6.length, r6.length);
        return r7;
    L12:
        if (r6[0] != 0) goto L16;
        return Arrays.copyOfRange(r6, 1, r6.length);
    L16:
        throw new GeneralSecurityException("integer too large");
    L20:
        throw new GeneralSecurityException("integer too large");
    L22:
        throw new IllegalArgumentException("integer must be nonnegative");
    }
}
