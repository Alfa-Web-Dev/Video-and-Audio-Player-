package com.google.crypto.tink.subtle;

import com.google.crypto.tink.annotations.Alpha;
import com.google.crypto.tink.internal.Curve25519;
import com.google.crypto.tink.internal.Field25519;
import java.security.InvalidKeyException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
@Alpha
public final class X25519 {
    public static byte[] a(byte[] r3, byte[] r4) {
        if (r3.length != 32) goto L7;
        long[] r5 = new long[11];
        byte[] r6 = Arrays.copyOf(r3, 32);
        r6[0] = (byte) (r6[0] & 248);
        byte r7 = (byte) (r6[31] & 127);
        r6[31] = r7;
        r6[31] = (byte) (r7 | 64);
        Curve25519.b(r5, r6, r4);
        return Field25519.a(r5);
    L7:
        throw new InvalidKeyException("Private key must have 32 bytes.");
    }

    public static byte[] b() {
        byte[] r3 = Random.a(32);
        r3[0] = (byte) (r3[0] | 7);
        byte r4 = (byte) (r3[31] & 63);
        r3[31] = r4;
        r3[31] = (byte) (r4 | 128);
        return r3;
    }

    public static byte[] c(byte[] r3) {
        if (r3.length != 32) goto L7;
        byte[] r4 = new byte[32];
        r4[0] = 9;
        return a(r3, r4);
    L7:
        throw new InvalidKeyException("Private key must have 32 bytes.");
    }
}
