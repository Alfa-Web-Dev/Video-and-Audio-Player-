package com.google.crypto.tink.signature.internal;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.PublicKeySign;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.internal.ConscryptUtil;
import com.google.crypto.tink.signature.CompositeMlDsaParameters;
import com.google.crypto.tink.signature.CompositeMlDsaPrivateKey;
import com.google.crypto.tink.signature.EcdsaPrivateKey;
import com.google.crypto.tink.signature.Ed25519PrivateKey;
import com.google.crypto.tink.signature.RsaSsaPkcs1PrivateKey;
import com.google.crypto.tink.signature.RsaSsaPssPrivateKey;
import com.google.errorprone.annotations.Immutable;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.Signature;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class CompositeMlDsaSignConscrypt implements PublicKeySign {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final TinkFipsUtil.AlgorithmFipsCompatibility f41116f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f41117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PrivateKey f41118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f41119c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f41120d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Provider f41121e;

    static {
        f41116f = TinkFipsUtil.AlgorithmFipsCompatibility.f38783a;
    }

    private CompositeMlDsaSignConscrypt(byte[] r3, PrivateKey r4, String r5, int r6, Provider r7) {
        this.f41117a = r3;
        this.f41118b = r4;
        this.f41119c = r5;
        this.f41120d = r6;
        this.f41121e = r7;
    }

    public static PublicKeySign b(CompositeMlDsaPrivateKey r3) {
        Provider r4 = ConscryptUtil.a();
        if (r4 == null) goto L7;
        return c(r3, r4);
    L7:
        throw new GeneralSecurityException("Obtaining Conscrypt provider failed");
    }

    public static PublicKeySign c(CompositeMlDsaPrivateKey r12, Provider r13) {
        Objects.requireNonNull(r13);
        if (f41116f.h() == false) goto L39;
        CompositeMlDsaParameters r3 = r12.i();
        byte[] r4 = r12.h().h().d(InsecureSecretKeyAccess.a());
        if (r3.c().equals(CompositeMlDsaParameters.ClassicalAlgorithm.f40807b) == false) goto L8;
        byte[] r5 = ((Ed25519PrivateKey) r12.g()).h().d(InsecureSecretKeyAccess.a());
    L33:
        byte[] r6 = new byte[r4.length + r5.length];
        int r7 = 0;
        System.arraycopy(r4, 0, r6, 0, r4.length);
        System.arraycopy(r5, 0, r6, r4.length, r5.length);
        String r9 = CompositeMlDsaUtil.a(r3);
        PrivateKey r8 = KeyFactory.getInstance(r9, r13).generatePrivate(new CompositeMlDsaVerifyConscrypt.RawKeySpec(r6));
        if (CompositeMlDsaUtil.l(r9) == true) goto L36;
        r7 = CompositeMlDsaUtil.k(r3);
    L36:
        int r10 = r7;
        Charset r11 = StandardCharsets.UTF_8;
        CompositeMlDsaVerifyConscrypt.c(r12.j(), r13).a(d("test workload".getBytes(r11), r12.c().d(), r8, r9, r10, r13), "test workload".getBytes(r11));
        return new CompositeMlDsaSignConscrypt(r12.c().d(), r8, r9, r10, r13);
    L8:
        if (r3.c().equals(CompositeMlDsaParameters.ClassicalAlgorithm.f40808c) == false) goto L10;
    L32:
        r5 = EcdsaAsn1Util.b((EcdsaPrivateKey) r12.g(), InsecureSecretKeyAccess.a());
        goto L33
    L10:
        if (r3.c().equals(CompositeMlDsaParameters.ClassicalAlgorithm.f40809d) == true) goto L32;
        if (r3.c().equals(CompositeMlDsaParameters.ClassicalAlgorithm.f40810e) == true) goto L32;
        if (r3.c().equals(CompositeMlDsaParameters.ClassicalAlgorithm.f40811f) == false) goto L17;
    L31:
        r5 = RsaAsn1Util.e((RsaSsaPssPrivateKey) r12.g());
        goto L33
    L17:
        if (r3.c().equals(CompositeMlDsaParameters.ClassicalAlgorithm.f40812g) == true) goto L31;
        if (r3.c().equals(CompositeMlDsaParameters.ClassicalAlgorithm.f40813h) == true) goto L31;
        if (r3.c().equals(CompositeMlDsaParameters.ClassicalAlgorithm.f40814i) == false) goto L24;
    L30:
        r5 = RsaAsn1Util.c((RsaSsaPkcs1PrivateKey) r12.g());
        goto L33
    L24:
        if (r3.c().equals(CompositeMlDsaParameters.ClassicalAlgorithm.f40815j) == true) goto L30;
        if (r3.c().equals(CompositeMlDsaParameters.ClassicalAlgorithm.f40816k) == true) goto L30;
        throw new GeneralSecurityException("Unsupported classical algorithm: " + String.valueOf(r3.c()));
    L39:
        throw new GeneralSecurityException("Can not use Composite ML-DSA in FIPS-mode, as it is not yet certified in Conscrypt.");
    }

    private static byte[] d(byte[] r3, byte[] r4, PrivateKey r5, String r6, int r7, Provider r8) {
        Signature r9 = Signature.getInstance(r6, r8);
        r9.initSign(r5);
        r9.update(r3);
        if (CompositeMlDsaUtil.l(r6) == false) goto L9;
        byte[] r10 = r9.sign();
        if (r4.length != 0) goto L7;
        return r10;
    L7:
        byte[] r11 = new byte[r4.length + r10.length];
        System.arraycopy(r4, 0, r11, 0, r4.length);
        System.arraycopy(r10, 0, r11, r4.length, r10.length);
        return r11;
    L9:
        byte[] r12 = new byte[r4.length + r7];
        if (r4.length <= 0) goto L12;
        System.arraycopy(r4, 0, r12, 0, r4.length);
    L12:
        r9.sign(r12, r4.length, r7);
        return r12;
    }

    @Override // com.google.crypto.tink.PublicKeySign
    public byte[] a(byte[] r7) {
        return d(r7, this.f41117a, this.f41118b, this.f41119c, this.f41120d, this.f41121e);
    }
}
