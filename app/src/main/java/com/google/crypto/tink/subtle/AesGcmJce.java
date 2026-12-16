package com.google.crypto.tink.subtle;

import com.google.crypto.tink.Aead;
import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.aead.AesGcmKey;
import com.google.crypto.tink.aead.internal.AesGcmJceUtil;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.internal.Util;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class AesGcmJce implements Aead {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final TinkFipsUtil.AlgorithmFipsCompatibility f41438c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SecretKey f41439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f41440b;

    static {
        f41438c = TinkFipsUtil.AlgorithmFipsCompatibility.f38784b;
    }

    private AesGcmJce(byte[] r3, com.google.crypto.tink.util.Bytes r4) {
        if (f41438c.h() == false) goto L7;
        this.f41439a = AesGcmJceUtil.c(r3);
        this.f41440b = r4.d();
        return;
    L7:
        throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
    }

    public static Aead c(AesGcmKey r3) {
        if (r3.g().c() != 12) goto L11;
        if (r3.g().e() != 16) goto L9;
        return new AesGcmJce(r3.f().d(InsecureSecretKeyAccess.a()), r3.c());
    L9:
        throw new GeneralSecurityException("Expected tag Size 16, got " + r3.g().e());
    L11:
        throw new GeneralSecurityException("Expected IV Size 12, got " + r3.g().c());
    }

    @Override // com.google.crypto.tink.Aead
    public byte[] a(byte[] r10, byte[] r11) {
        if (r10 == null) goto L18;
        byte[] r3 = Random.a(12);
        AlgorithmParameterSpec r4 = AesGcmJceUtil.a(r3);
        Cipher r5 = AesGcmJceUtil.d();
        r5.init(1, this.f41439a, r4);
        if (r11 != null) goto L6;
    L8:
        int r12 = r5.getOutputSize(r10.length);
        byte[] r6 = this.f41440b;
        if (r12 > (2147483635 - r6.length)) goto L16;
        byte[] r7 = Arrays.copyOf(r6, (r6.length + 12) + r12);
        System.arraycopy(r3, 0, r7, this.f41440b.length, 12);
        if (r5.doFinal(r10, 0, r10.length, r7, this.f41440b.length + 12) != r12) goto L14;
        return r7;
    L14:
        throw new GeneralSecurityException("not enough data written");
    L16:
        throw new GeneralSecurityException("plaintext too long");
    L6:
        if (r11.length == 0) goto L8;
        r5.updateAAD(r11);
        goto L8
    L18:
        throw new NullPointerException("plaintext is null");
    }

    @Override // com.google.crypto.tink.Aead
    public byte[] b(byte[] r6, byte[] r7) {
        if (r6 == null) goto L19;
        int r3 = r6.length;
        byte[] r4 = this.f41440b;
        if (r3 < (r4.length + 28)) goto L17;
        if (Util.f(r4, r6) == false) goto L15;
        AlgorithmParameterSpec r5 = AesGcmJceUtil.b(r6, this.f41440b.length, 12);
        Cipher r8 = AesGcmJceUtil.d();
        r8.init(2, this.f41439a, r5);
        if (r7 != null) goto L10;
    L12:
        byte[] r9 = this.f41440b;
        return r8.doFinal(r6, r9.length + 12, (r6.length - r9.length) - 12);
    L10:
        if (r7.length == 0) goto L12;
        r8.updateAAD(r7);
        goto L12
    L15:
        throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
    L17:
        throw new GeneralSecurityException("ciphertext too short");
    L19:
        throw new NullPointerException("ciphertext is null");
    }

    public AesGcmJce(byte[] r3) {
        this(r3, com.google.crypto.tink.util.Bytes.a(new byte[0]));
    }
}
