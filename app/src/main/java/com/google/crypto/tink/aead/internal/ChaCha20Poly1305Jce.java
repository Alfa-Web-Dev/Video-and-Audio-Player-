package com.google.crypto.tink.aead.internal;

import com.google.crypto.tink.Aead;
import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.aead.ChaCha20Poly1305Key;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.internal.Util;
import com.google.crypto.tink.subtle.EngineFactory;
import com.google.crypto.tink.subtle.Hex;
import com.google.crypto.tink.subtle.Random;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.Provider;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class ChaCha20Poly1305Jce implements Aead {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final TinkFipsUtil.AlgorithmFipsCompatibility f38724d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final byte[] f38725e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final byte[] f38726f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final byte[] f38727g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SecretKey f38728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f38729b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider f38730c;

    static {
        f38724d = TinkFipsUtil.AlgorithmFipsCompatibility.f38783a;
        f38725e = Hex.a("808182838485868788898a8b8c8d8e8f909192939495969798999a9b9c9d9e9f");
        f38726f = Hex.a("070000004041424344454647");
        f38727g = Hex.a("a0784d7a4716f3feb4f64e7f4b39bf04");
    }

    private ChaCha20Poly1305Jce(byte[] r3, byte[] r4, Provider r5) {
        if (f38724d.h() == false) goto L11;
        if (r3.length != 32) goto L9;
        this.f38728a = new SecretKeySpec(r3, "ChaCha20");
        this.f38729b = r4;
        this.f38730c = r5;
        return;
    L9:
        throw new InvalidKeyException("The key length in bytes must be 32.");
    L11:
        throw new GeneralSecurityException("Can not use ChaCha20Poly1305 in FIPS-mode.");
    }

    public static Aead c(ChaCha20Poly1305Key r4) {
        Cipher r3 = e();
        return new ChaCha20Poly1305Jce(r4.f().d(InsecureSecretKeyAccess.a()), r4.c().d(), r3.getProvider());
    }

    static Cipher d(Provider r3) {
        return Cipher.getInstance("ChaCha20-Poly1305", r3);
    }

    static Cipher e() {
        Cipher r3 = (Cipher) EngineFactory.f41517b.a("ChaCha20-Poly1305");
        if (g(r3) == false) goto L6;
        return r3;
    L6:
        throw new GeneralSecurityException("JCE does not support algorithm: ChaCha20-Poly1305");
    }

    public static boolean f() {
        e();     // Catch: GeneralSecurityException -> L5
        return true;
    L5:
        return false;
    }

    private static boolean g(Cipher r7) {
        IvParameterSpec r3 = new IvParameterSpec(f38726f);     // Catch: GeneralSecurityException -> L11
        byte[] r4 = f38725e;     // Catch: GeneralSecurityException -> L11
        r7.init(2, new SecretKeySpec(r4, "ChaCha20"), r3);     // Catch: GeneralSecurityException -> L11
        byte[] r5 = f38727g;     // Catch: GeneralSecurityException -> L11
        if (r7.doFinal(r5).length == 0) goto L6;
        return false;
    L6:
        r7.init(2, new SecretKeySpec(r4, "ChaCha20"), r3);     // Catch: GeneralSecurityException -> L11
        if (r7.doFinal(r5).length == 0) goto L9;
        return false;
    L9:
        return true;
    L11:
        return false;
    }

    @Override // com.google.crypto.tink.Aead
    public byte[] a(byte[] r11, byte[] r12) {
        if (r11 == null) goto L18;
        byte[] r3 = Random.a(12);
        IvParameterSpec r4 = new IvParameterSpec(r3);
        Cipher r5 = d(this.f38730c);
        r5.init(1, this.f38728a, r4);
        if (r12 != null) goto L6;
    L8:
        int r13 = r5.getOutputSize(r11.length);
        byte[] r6 = this.f38729b;
        if (r13 > (2147483635 - r6.length)) goto L16;
        byte[] r8 = Arrays.copyOf(r6, (r6.length + 12) + r13);
        System.arraycopy(r3, 0, r8, this.f38729b.length, 12);
        if (r5.doFinal(r11, 0, r11.length, r8, this.f38729b.length + 12) != r13) goto L14;
        return r8;
    L14:
        throw new GeneralSecurityException("not enough data written");
    L16:
        throw new GeneralSecurityException("plaintext too long");
    L6:
        if (r12.length == 0) goto L8;
        r5.updateAAD(r12);
        goto L8
    L18:
        throw new NullPointerException("plaintext is null");
    }

    @Override // com.google.crypto.tink.Aead
    public byte[] b(byte[] r6, byte[] r7) {
        if (r6 == null) goto L19;
        int r3 = r6.length;
        byte[] r4 = this.f38729b;
        if (r3 < (r4.length + 28)) goto L17;
        if (Util.f(r4, r6) == false) goto L15;
        byte[] r5 = new byte[12];
        System.arraycopy(r6, this.f38729b.length, r5, 0, 12);
        IvParameterSpec r8 = new IvParameterSpec(r5);
        Cipher r9 = d(this.f38730c);
        r9.init(2, this.f38728a, r8);
        if (r7 != null) goto L10;
    L12:
        byte[] r10 = this.f38729b;
        return r9.doFinal(r6, r10.length + 12, (r6.length - r10.length) - 12);
    L10:
        if (r7.length == 0) goto L12;
        r9.updateAAD(r7);
        goto L12
    L15:
        throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
    L17:
        throw new GeneralSecurityException("ciphertext too short");
    L19:
        throw new NullPointerException("ciphertext is null");
    }
}
