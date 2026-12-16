package com.google.crypto.tink.subtle;

import com.google.crypto.tink.DeterministicAead;
import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.daead.AesSivKey;
import com.google.crypto.tink.daead.subtle.DeterministicAeads;
import com.google.crypto.tink.mac.internal.AesUtil;
import com.google.crypto.tink.prf.AesCmacPrfKey;
import com.google.crypto.tink.prf.AesCmacPrfParameters;
import com.google.crypto.tink.prf.Prf;
import com.google.crypto.tink.util.SecretBytes;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes4.dex */
public final class AesSiv implements DeterministicAead, DeterministicAeads {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final TinkFipsUtil.AlgorithmFipsCompatibility f41441d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final byte[] f41442e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final byte[] f41443f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ThreadLocal f41444g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Prf f41445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f41446b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f41447c;

    static {
        f41441d = TinkFipsUtil.AlgorithmFipsCompatibility.f38783a;
        f41442e = new byte[16];
        f41443f = new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1};
        f41444g = new AnonymousClass1();
    }

    private AesSiv(byte[] r4, com.google.crypto.tink.util.Bytes r5) {
        if (f41441d.h() == false) goto L14;
        if (r4.length != 32) goto L7;
    L11:
        byte[] r3 = Arrays.copyOfRange(r4, 0, r4.length / 2);
        this.f41446b = Arrays.copyOfRange(r4, r4.length / 2, r4.length);
        this.f41445a = c(r3);
        this.f41447c = r5.d();
        return;
    L7:
        if (r4.length == 64) goto L11;
        throw new InvalidKeyException("invalid key size: " + r4.length + " bytes; key must have 32 or 64 bytes");
    L14:
        throw new GeneralSecurityException("Can not use AES-SIV in FIPS-mode.");
    }

    public static DeterministicAeads b(AesSivKey r3) {
        return new AesSiv(r3.f().d(InsecureSecretKeyAccess.a()), r3.c());
    }

    private static Prf c(byte[] r3) {
        return PrfAesCmac.b(AesCmacPrfKey.d(AesCmacPrfParameters.b(r3.length), SecretBytes.a(r3, InsecureSecretKeyAccess.a())));
    }

    private byte[] d(byte[] r8, byte[]... r9) {
        f(r9.length);
        if (r8.length > (2147483631 - this.f41447c.length)) goto L10;
        Cipher r3 = (Cipher) f41444g.get();
        byte[][] r4 = (byte[][]) Arrays.copyOf(r9, r9.length + 1);
        r4[r9.length] = r8;
        byte[] r10 = e(r4);
        byte[] r5 = (byte[]) r10.clone();
        r5[8] = (byte) (r5[8] & 127);
        r5[12] = (byte) (r5[12] & 127);
        r3.init(1, new SecretKeySpec(this.f41446b, "AES"), new IvParameterSpec(r5));
        byte[] r6 = this.f41447c;
        byte[] r7 = Arrays.copyOf(r6, (r6.length + r10.length) + r8.length);
        System.arraycopy(r10, 0, r7, this.f41447c.length, r10.length);
        if (r3.doFinal(r8, 0, r8.length, r7, this.f41447c.length + r10.length) != r8.length) goto L8;
        return r7;
    L8:
        throw new GeneralSecurityException("not enough data written");
    L10:
        throw new GeneralSecurityException("plaintext too long");
    }

    private byte[] e(byte[]... r7) {
        if (r7.length == 0) goto L5;
        byte[] r3 = this.f41445a.a(f41442e, 16);
        int r4 = 0;
    L8:
        if (r4 >= (r7.length - 1)) goto L13;
        byte[] r5 = r7[r4];
        if (r5 != null) goto L12;
        r5 = new byte[0];
    L12:
        r3 = Bytes.e(AesUtil.b(r3), this.f41445a.a(r5, 16));
        r4 = r4 + 1;
        goto L8
    L13:
        byte[] r8 = r7[r7.length - 1];
        if (r8.length < 16) goto L16;
        byte[] r9 = Bytes.f(r8, r3);
    L18:
        return this.f41445a.a(r9, 16);
    L16:
        r9 = Bytes.e(AesUtil.a(r8), AesUtil.b(r3));
        goto L18
    L5:
        return this.f41445a.a(f41443f, 16);
    }

    private void f(int r4) {
        if (r4 > 126) goto L6;
        return;
    L6:
        throw new GeneralSecurityException("Too many associated datas: " + r4 + " > 126");
    }

    @Override // com.google.crypto.tink.DeterministicAead
    public byte[] a(byte[] r3, byte[] r4) {
        return d(r3, new byte[][]{r4});
    }
}
