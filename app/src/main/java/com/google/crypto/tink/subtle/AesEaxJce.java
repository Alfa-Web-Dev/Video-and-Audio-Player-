package com.google.crypto.tink.subtle;

import com.google.crypto.tink.Aead;
import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.aead.AesEaxKey;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.internal.Util;
import com.google.crypto.tink.prf.AesCmacPrfKey;
import com.google.crypto.tink.prf.AesCmacPrfParameters;
import com.google.crypto.tink.prf.Prf;
import com.google.crypto.tink.util.SecretBytes;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes4.dex */
public final class AesEaxJce implements Aead {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final TinkFipsUtil.AlgorithmFipsCompatibility f41418e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final ThreadLocal f41419f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f41420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Prf f41421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SecretKeySpec f41422c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f41423d;

    static {
        f41418e = TinkFipsUtil.AlgorithmFipsCompatibility.f38783a;
        f41419f = new AnonymousClass1();
    }

    private AesEaxJce(byte[] r3, int r4, byte[] r5) {
        if (f41418e.h() == false) goto L14;
        if (r4 != 12) goto L7;
    L11:
        this.f41423d = r4;
        Validators.a(r3.length);
        this.f41422c = new SecretKeySpec(r3, "AES");
        this.f41421b = d(r3);
        this.f41420a = r5;
        return;
    L7:
        if (r4 == 16) goto L11;
        throw new IllegalArgumentException("IV size should be either 12 or 16 bytes");
    L14:
        throw new GeneralSecurityException("Can not use AES-EAX in FIPS-mode.");
    }

    public static Aead c(AesEaxKey r3) {
        if (f41418e.h() == false) goto L11;
        if (r3.g().e() != 16) goto L9;
        return new AesEaxJce(r3.f().d(InsecureSecretKeyAccess.a()), r3.g().c(), r3.c().d());
    L9:
        throw new GeneralSecurityException("AesEaxJce only supports 16 byte tag size, not " + r3.g().e());
    L11:
        throw new GeneralSecurityException("Can not use AES-EAX in FIPS-mode.");
    }

    private static Prf d(byte[] r3) {
        return PrfAesCmac.b(AesCmacPrfKey.d(AesCmacPrfParameters.b(r3.length), SecretBytes.a(r3, InsecureSecretKeyAccess.a())));
    }

    private byte[] e(int r3, byte[] r4, int r5, int r6) {
        byte[] r7 = new byte[r6 + 16];
        r7[15] = (byte) r3;
        System.arraycopy(r4, r5, r7, 16, r6);
        return this.f41421b.a(r7, 16);
    }

    @Override // com.google.crypto.tink.Aead
    public byte[] a(byte[] r12, byte[] r13) {
        int r3 = r12.length;
        byte[] r4 = this.f41420a;
        int r5 = Integer.MAX_VALUE - r4.length;
        int r6 = this.f41423d;
        if (r3 > ((r5 - r6) - 16)) goto L12;
        byte[] r9 = Arrays.copyOf(r4, ((r4.length + r6) + r12.length) + 16);
        byte[] r7 = Random.a(this.f41423d);
        int r8 = 0;
        System.arraycopy(r7, 0, r9, this.f41420a.length, this.f41423d);
        byte[] r10 = e(0, r7, 0, r7.length);
        if (r13 != null) goto L7;
        r13 = new byte[0];
    L7:
        byte[] r14 = e(1, r13, 0, r13.length);
        Cipher r11 = (Cipher) f41419f.get();
        r11.init(1, this.f41422c, new IvParameterSpec(r10));
        r11.doFinal(r12, 0, r12.length, r9, this.f41420a.length + this.f41423d);
        byte[] r15 = e(2, r9, this.f41420a.length + this.f41423d, r12.length);
        int r16 = (this.f41420a.length + r12.length) + this.f41423d;
    L8:
        if (r8 >= 16) goto L10;
        r9[r16 + r8] = (byte) ((r14[r8] ^ r10[r8]) ^ r15[r8]);
        r8 = r8 + 1;
        goto L8
    L10:
        return r9;
    L12:
        throw new GeneralSecurityException("plaintext too long");
    }

    @Override // com.google.crypto.tink.Aead
    public byte[] b(byte[] r11, byte[] r12) {
        int r3 = r11.length;
        byte[] r4 = this.f41420a;
        int r5 = ((r3 - r4.length) - this.f41423d) - 16;
        if (r5 < 0) goto L20;
        if (Util.f(r4, r11) == false) goto L18;
        int r6 = 0;
        byte[] r7 = e(0, r11, this.f41420a.length, this.f41423d);
        if (r12 != null) goto L9;
        r12 = new byte[0];
    L9:
        byte[] r13 = e(1, r12, 0, r12.length);
        byte[] r8 = e(2, r11, this.f41420a.length + this.f41423d, r5);
        int r9 = r11.length - 16;
        byte r10 = 0;
    L10:
        if (r6 >= 16) goto L12;
        r10 = (byte) (r10 | (((r11[r9 + r6] ^ r13[r6]) ^ r7[r6]) ^ r8[r6]));
        r6 = r6 + 1;
        goto L10
    L12:
        if (r10 != 0) goto L16;
        Cipher r14 = (Cipher) f41419f.get();
        r14.init(1, this.f41422c, new IvParameterSpec(r7));
        return r14.doFinal(r11, this.f41420a.length + this.f41423d, r5);
    L16:
        throw new AEADBadTagException("tag mismatch");
    L18:
        throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
    L20:
        throw new GeneralSecurityException("ciphertext too short");
    }
}
