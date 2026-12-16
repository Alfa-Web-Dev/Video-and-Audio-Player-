package com.google.crypto.tink.subtle;

import com.google.crypto.tink.config.internal.TinkFipsUtil;
import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes4.dex */
public final class AesCtrJceCipher implements IndCpaCipher {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final TinkFipsUtil.AlgorithmFipsCompatibility f41413d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ThreadLocal f41414e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SecretKeySpec f41415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f41416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f41417c;

    static {
        f41413d = TinkFipsUtil.AlgorithmFipsCompatibility.f38784b;
        f41414e = new AnonymousClass1();
    }

    public AesCtrJceCipher(byte[] r3, int r4) {
        if (f41413d.h() == false) goto L12;
        Validators.a(r3.length);
        this.f41415a = new SecretKeySpec(r3, "AES");
        int r5 = ((Cipher) f41414e.get()).getBlockSize();
        this.f41417c = r5;
        if (r4 < 12) goto L10;
        if (r4 > r5) goto L10;
        this.f41416b = r4;
        return;
    L10:
        throw new GeneralSecurityException("invalid IV size");
    L12:
        throw new GeneralSecurityException("Can not use AES-CTR in FIPS-mode, as BoringCrypto module is not available.");
    }

    private void c(byte[] r5, int r6, int r7, byte[] r8, int r9, byte[] r10, boolean r11) {
        Cipher r3 = (Cipher) f41414e.get();
        byte[] r4 = new byte[this.f41417c];
        System.arraycopy(r10, 0, r4, 0, this.f41416b);
        IvParameterSpec r12 = new IvParameterSpec(r4);
        if (r11 == false) goto L6;
        r3.init(1, this.f41415a, r12);
    L8:
        if (r3.doFinal(r5, r6, r7, r8, r9) != r7) goto L11;
        return;
    L11:
        throw new GeneralSecurityException("stored output's length does not match input's length");
    L6:
        r3.init(2, this.f41415a, r12);
        goto L8
    }

    @Override // com.google.crypto.tink.subtle.IndCpaCipher
    public byte[] a(byte[] r11) {
        int r3 = r11.length;
        int r4 = this.f41416b;
        if (r3 > (Integer.MAX_VALUE - r4)) goto L7;
        byte[] r6 = new byte[r11.length + r4];
        byte[] r8 = Random.a(r4);
        System.arraycopy(r8, 0, r6, 0, this.f41416b);
        c(r11, 0, r11.length, r6, this.f41416b, r8, true);
        return r6;
    L7:
        throw new GeneralSecurityException("plaintext length can not exceed " + (Integer.MAX_VALUE - this.f41416b));
    }

    @Override // com.google.crypto.tink.subtle.IndCpaCipher
    public byte[] b(byte[] r11) {
        int r3 = r11.length;
        int r4 = this.f41416b;
        if (r3 < r4) goto L7;
        byte[] r8 = new byte[r4];
        System.arraycopy(r11, 0, r8, 0, r4);
        int r5 = r11.length;
        int r6 = this.f41416b;
        byte[] r7 = new byte[r5 - r6];
        c(r11, r6, r11.length - r6, r7, 0, r8, false);
        return r7;
    L7:
        throw new GeneralSecurityException("ciphertext too short");
    }
}
