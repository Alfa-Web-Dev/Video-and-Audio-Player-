package com.google.crypto.tink.aead.internal;

import com.google.crypto.tink.config.internal.TinkFipsUtil;
import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;

/* JADX INFO: loaded from: classes4.dex */
public final class InsecureNonceAesGcmJce {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final TinkFipsUtil.AlgorithmFipsCompatibility f38736b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SecretKey f38737a;

    static {
        f38736b = TinkFipsUtil.AlgorithmFipsCompatibility.f38784b;
    }

    public InsecureNonceAesGcmJce(byte[] r3) {
        if (f38736b.h() == false) goto L7;
        this.f38737a = AesGcmJceUtil.c(r3);
        return;
    L7:
        throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
    }

    public byte[] a(byte[] r4, byte[] r5, int r6, byte[] r7) {
        if (r4.length != 12) goto L16;
        if (r5.length < (r6 + 16)) goto L14;
        AlgorithmParameterSpec r8 = AesGcmJceUtil.a(r4);
        Cipher r3 = AesGcmJceUtil.d();
        r3.init(2, this.f38737a, r8);
        if (r7 == null) goto L12;
        if (r7.length == 0) goto L12;
        r3.updateAAD(r7);
    L12:
        return r3.doFinal(r5, r6, r5.length - r6);
    L14:
        throw new GeneralSecurityException("ciphertext too short");
    L16:
        throw new GeneralSecurityException("iv is wrong size");
    }

    public byte[] b(byte[] r7, byte[] r8, int r9, byte[] r10) {
        if (r7.length != 12) goto L19;
        AlgorithmParameterSpec r11 = AesGcmJceUtil.a(r7);
        Cipher r3 = AesGcmJceUtil.d();
        r3.init(1, this.f38737a, r11);
        if (r10 != null) goto L7;
    L9:
        int r12 = r3.getOutputSize(r8.length);
        if (r12 > (Integer.MAX_VALUE - r9)) goto L17;
        byte[] r4 = new byte[r9 + r12];
        if (r3.doFinal(r8, 0, r8.length, r4, r9) != r12) goto L15;
        return r4;
    L15:
        throw new GeneralSecurityException("not enough data written");
    L17:
        throw new GeneralSecurityException("plaintext too long");
    L7:
        if (r10.length == 0) goto L9;
        r3.updateAAD(r10);
        goto L9
    L19:
        throw new GeneralSecurityException("iv is wrong size");
    }
}
