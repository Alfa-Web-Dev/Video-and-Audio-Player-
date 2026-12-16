package com.google.crypto.tink.aead.internal;

import com.google.crypto.tink.Aead;
import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.aead.XChaCha20Poly1305Key;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.internal.Util;
import com.google.crypto.tink.subtle.Random;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.Provider;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class XChaCha20Poly1305Jce implements Aead {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final TinkFipsUtil.AlgorithmFipsCompatibility f38761d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f38762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f38763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider f38764c;

    static {
        f38761d = TinkFipsUtil.AlgorithmFipsCompatibility.f38783a;
    }

    private XChaCha20Poly1305Jce(byte[] r3, byte[] r4, Provider r5) {
        if (f38761d.h() == false) goto L11;
        if (r3.length != 32) goto L9;
        this.f38762a = r3;
        this.f38763b = r4;
        this.f38764c = r5;
        return;
    L9:
        throw new InvalidKeyException("The key length in bytes must be 32.");
    L11:
        throw new GeneralSecurityException("Can not use ChaCha20Poly1305 in FIPS-mode.");
    }

    public static Aead c(XChaCha20Poly1305Key r4) {
        Cipher r3 = ChaCha20Poly1305Jce.e();
        return new XChaCha20Poly1305Jce(r4.f().d(InsecureSecretKeyAccess.a()), r4.c().d(), r3.getProvider());
    }

    static byte[] d(byte[] r4) {
        byte[] r3 = new byte[12];
        System.arraycopy(r4, 16, r3, 4, 8);
        return r3;
    }

    public static boolean e() {
        return ChaCha20Poly1305Jce.f();
    }

    @Override // com.google.crypto.tink.Aead
    public byte[] a(byte[] r12, byte[] r13) {
        if (r12 == null) goto L18;
        byte[] r3 = Random.a(24);
        SecretKeySpec r4 = new SecretKeySpec(ChaCha20Util.a(this.f38762a, r3), "ChaCha20");
        IvParameterSpec r5 = new IvParameterSpec(d(r3));
        Cipher r6 = ChaCha20Poly1305Jce.d(this.f38764c);
        r6.init(1, r4, r5);
        if (r13 != null) goto L6;
    L8:
        int r14 = r6.getOutputSize(r12.length);
        byte[] r7 = this.f38763b;
        if (r14 > (2147483623 - r7.length)) goto L16;
        byte[] r9 = Arrays.copyOf(r7, (r7.length + 24) + r14);
        System.arraycopy(r3, 0, r9, this.f38763b.length, 24);
        if (r6.doFinal(r12, 0, r12.length, r9, this.f38763b.length + 24) != r14) goto L14;
        return r9;
    L14:
        throw new GeneralSecurityException("not enough data written");
    L16:
        throw new GeneralSecurityException("plaintext too long");
    L6:
        if (r13.length == 0) goto L8;
        r6.updateAAD(r13);
        goto L8
    L18:
        throw new NullPointerException("plaintext is null");
    }

    @Override // com.google.crypto.tink.Aead
    public byte[] b(byte[] r6, byte[] r7) {
        if (r6 == null) goto L19;
        int r3 = r6.length;
        byte[] r4 = this.f38763b;
        if (r3 < (r4.length + 40)) goto L17;
        if (Util.f(r4, r6) == false) goto L15;
        byte[] r5 = new byte[24];
        System.arraycopy(r6, this.f38763b.length, r5, 0, 24);
        SecretKeySpec r8 = new SecretKeySpec(ChaCha20Util.a(this.f38762a, r5), "ChaCha20");
        IvParameterSpec r9 = new IvParameterSpec(d(r5));
        Cipher r10 = ChaCha20Poly1305Jce.d(this.f38764c);
        r10.init(2, r8, r9);
        if (r7 != null) goto L10;
    L12:
        byte[] r11 = this.f38763b;
        return r10.doFinal(r6, r11.length + 24, (r6.length - r11.length) - 24);
    L10:
        if (r7.length == 0) goto L12;
        r10.updateAAD(r7);
        goto L12
    L15:
        throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
    L17:
        throw new GeneralSecurityException("ciphertext too short");
    L19:
        throw new NullPointerException("ciphertext is null");
    }
}
