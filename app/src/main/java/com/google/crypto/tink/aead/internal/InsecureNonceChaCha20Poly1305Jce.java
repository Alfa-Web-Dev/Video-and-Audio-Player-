package com.google.crypto.tink.aead.internal;

import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.Provider;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class InsecureNonceChaCha20Poly1305Jce {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final TinkFipsUtil.AlgorithmFipsCompatibility f38743c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SecretKey f38744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider f38745b;

    static {
        f38743c = TinkFipsUtil.AlgorithmFipsCompatibility.f38783a;
    }

    private InsecureNonceChaCha20Poly1305Jce(byte[] r3, Provider r4) {
        if (f38743c.h() == false) goto L11;
        if (r3.length != 32) goto L9;
        this.f38744a = new SecretKeySpec(r3, "ChaCha20");
        this.f38745b = r4;
        return;
    L9:
        throw new InvalidKeyException("The key length in bytes must be 32.");
    L11:
        throw new GeneralSecurityException("Can not use ChaCha20Poly1305 in FIPS-mode.");
    }

    public static InsecureNonceChaCha20Poly1305Jce a(byte[] r3) {
        return new InsecureNonceChaCha20Poly1305Jce(r3, ChaCha20Poly1305Jce.e().getProvider());
    }

    public static boolean c() {
        return ChaCha20Poly1305Jce.f();
    }

    public byte[] b(byte[] r8, byte[] r9, int r10, byte[] r11) {
        if (r9 == null) goto L22;
        if (r8.length != 12) goto L20;
        IvParameterSpec r3 = new IvParameterSpec(r8);
        Cipher r4 = ChaCha20Poly1305Jce.d(this.f38745b);
        r4.init(1, this.f38744a, r3);
        if (r11 != null) goto L8;
    L10:
        int r12 = r4.getOutputSize(r9.length);
        if (r12 > (Integer.MAX_VALUE - r10)) goto L18;
        byte[] r5 = new byte[r10 + r12];
        if (r4.doFinal(r9, 0, r9.length, r5, r10) != r12) goto L16;
        return r5;
    L16:
        throw new GeneralSecurityException("not enough data written");
    L18:
        throw new GeneralSecurityException("plaintext too long");
    L8:
        if (r11.length == 0) goto L10;
        r4.updateAAD(r11);
        goto L10
    L20:
        throw new GeneralSecurityException("nonce length must be 12 bytes.");
    L22:
        throw new NullPointerException("plaintext is null");
    }
}
