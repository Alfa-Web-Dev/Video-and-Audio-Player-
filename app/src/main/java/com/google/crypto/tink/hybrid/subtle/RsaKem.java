package com.google.crypto.tink.hybrid.subtle;

import com.google.crypto.tink.internal.BigIntegerEncoding;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.PublicKey;
import java.security.SecureRandom;
import javax.crypto.Cipher;

/* JADX INFO: loaded from: classes4.dex */
class RsaKem {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final byte[] f39042a = null;

    static {
        f39042a = new byte[0];
    }

    static int a(BigInteger r3) {
        return (r3.bitLength() + 7) / 8;
    }

    static byte[] b(BigInteger r4) {
        int r3 = a(r4);
        SecureRandom r5 = new SecureRandom();
    L3:
        BigInteger r6 = new BigInteger(r4.bitLength(), r5);
        if (r6.signum() <= 0) goto L3;
        if (r6.compareTo(r4) >= 0) goto L3;
        return BigIntegerEncoding.c(r6, r3);
    L9:
        e = move-exception;
        throw new IllegalStateException("Unable to convert BigInteger to byte array", e);
    }

    static byte[] c(PublicKey r3, byte[] r4) {
        Cipher r5 = Cipher.getInstance("RSA/ECB/NoPadding");
        r5.init(1, r3);
        return r5.doFinal(r4);
    L5:
        e = move-exception;
        throw new GeneralSecurityException(e);
    }
}
