package com.google.crypto.tink.subtle;

import java.security.GeneralSecurityException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes4.dex */
public final class Hkdf {
    public static byte[] a(byte[] r3, byte[] r4, String r5, byte[] r6, byte[] r7, int r8) {
        return b(r5, Bytes.a(new byte[][]{r3, r4}), r6, r7, r8);
    }

    public static byte[] b(String r4, byte[] r5, byte[] r6, byte[] r7, int r8) {
        Mac r3 = (Mac) EngineFactory.f41518c.a(r4);
        if (r8 > (r3.getMacLength() * 255)) goto L17;
        if (r6 != null) goto L6;
    L9:
        r3.init(new SecretKeySpec(new byte[r3.getMacLength()], r4));
    L10:
        byte[] r9 = new byte[r8];
        r3.init(new SecretKeySpec(r3.doFinal(r5), r4));
        byte[] r10 = new byte[0];
        int r11 = 1;
        int r12 = 0;
    L11:
        r3.update(r10);
        r3.update(r7);
        r3.update((byte) r11);
        r10 = r3.doFinal();
        if ((r10.length + r12) >= r8) goto L14;
        System.arraycopy(r10, 0, r9, r12, r10.length);
        r12 = r12 + r10.length;
        r11 = r11 + 1;
        goto L11
    L14:
        System.arraycopy(r10, 0, r9, r12, r8 - r12);
        return r9;
    L6:
        if (r6.length == 0) goto L9;
        r3.init(new SecretKeySpec(r6, r4));
        goto L10
    L17:
        throw new GeneralSecurityException("size too large");
    }
}
