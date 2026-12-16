package com.google.crypto.tink.prf.internal;

import com.google.crypto.tink.AccessesPartialKey;
import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.mac.internal.AesUtil;
import com.google.crypto.tink.prf.AesCmacPrfKey;
import com.google.crypto.tink.prf.Prf;
import com.google.crypto.tink.subtle.Bytes;
import com.google.crypto.tink.subtle.Validators;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
@AccessesPartialKey
public final class PrfAesCmac implements Prf {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final TinkFipsUtil.AlgorithmFipsCompatibility f39687d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ThreadLocal f39688e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SecretKey f39689a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f39690b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f39691c;

    static {
        f39687d = TinkFipsUtil.AlgorithmFipsCompatibility.f38783a;
        f39688e = new AnonymousClass1();
    }

    private PrfAesCmac(byte[] r3) {
        Validators.a(r3.length);
        this.f39689a = new SecretKeySpec(r3, "AES");
        d();
    }

    static int b(int r3) {
        if (r3 != 0) goto L6;
        return 1;
    L6:
        return ((r3 - 1) / 16) + 1;
    }

    public static Prf c(AesCmacPrfKey r3) {
        return new PrfAesCmac(r3.e().d(InsecureSecretKeyAccess.a()));
    }

    private void d() {
        Cipher r3 = e();
        r3.init(1, this.f39689a);
        byte[] r4 = AesUtil.b(r3.doFinal(new byte[16]));
        this.f39690b = r4;
        this.f39691c = AesUtil.b(r4);
    }

    private static Cipher e() {
        if (f39687d.h() == false) goto L7;
        return (Cipher) f39688e.get();
    L7:
        throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
    }

    private static void f(byte[] r3, byte[] r4, int r5, byte[] r6) {
        int r7 = 0;
    L4:
        if (r7 >= 16) goto L6;
        r6[r7] = (byte) (r3[r7] ^ r4[r7 + r5]);
        r7 = r7 + 1;
        goto L4
    }

    @Override // com.google.crypto.tink.prf.Prf
    public byte[] a(byte[] r12, int r13) {
        if (r13 > 16) goto L25;
        Cipher r3 = e();
        r3.init(1, this.f39689a);
        int r4 = b(r12.length);
        if ((r4 * 16) != r12.length) goto L7;
        byte[] r5 = Bytes.d(r12, (r4 - 1) * 16, this.f39690b, 0, 16);
    L8:
        byte[] r6 = new byte[16];
        byte[] r7 = new byte[16];
        int r8 = 0;
    L10:
        if (r8 >= (r4 - 1)) goto L16;
        f(r6, r12, r8 * 16, r7);
        if (r3.doFinal(r7, 0, 16, r6) != 16) goto L15;
        r8 = r8 + 1;
        goto L10
    L15:
        throw new IllegalStateException("Cipher didn't write full block");
    L16:
        f(r6, r5, 0, r7);
        if (r3.doFinal(r7, 0, 16, r6) != 16) goto L23;
        if (16 != r13) goto L21;
        return r6;
    L21:
        return Arrays.copyOf(r6, r13);
    L23:
        throw new IllegalStateException("Cipher didn't write full block");
    L7:
        r5 = Bytes.e(AesUtil.a(Arrays.copyOfRange(r12, (r4 - 1) * 16, r12.length)), this.f39691c);
        goto L8
    L25:
        throw new InvalidAlgorithmParameterException("outputLength too large, max is 16 bytes");
    }
}
