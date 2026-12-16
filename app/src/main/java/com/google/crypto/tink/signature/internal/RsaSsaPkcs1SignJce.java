package com.google.crypto.tink.signature.internal;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.PublicKeySign;
import com.google.crypto.tink.PublicKeyVerify;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.signature.RsaSsaPkcs1Parameters;
import com.google.crypto.tink.signature.RsaSsaPkcs1PrivateKey;
import com.google.crypto.tink.subtle.Bytes;
import com.google.crypto.tink.subtle.EngineFactory;
import com.google.crypto.tink.subtle.RsaSsaPkcs1VerifyJce;
import com.google.crypto.tink.subtle.Validators;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.Provider;
import java.security.Signature;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.spec.RSAPrivateCrtKeySpec;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class RsaSsaPkcs1SignJce implements PublicKeySign {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final TinkFipsUtil.AlgorithmFipsCompatibility f41222g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final byte[] f41223h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final byte[] f41224i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final byte[] f41225j = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RSAPrivateCrtKey f41226a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f41227b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f41228c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f41229d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final PublicKeyVerify f41230e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Provider f41231f;

    static {
        f41222g = TinkFipsUtil.AlgorithmFipsCompatibility.f38784b;
        f41223h = new byte[0];
        f41224i = new byte[]{0};
        f41225j = new byte[]{1, 2, 3};
    }

    private RsaSsaPkcs1SignJce(RSAPrivateCrtKey r3, RsaSsaPkcs1Parameters.HashType r4, byte[] r5, byte[] r6, PublicKeyVerify r7, Provider r8) {
        if (f41222g.h() == false) goto L7;
        e(r4);
        Validators.c(r3.getModulus().bitLength());
        Validators.d(r3.getPublicExponent());
        this.f41226a = r3;
        this.f41227b = RsaSsaPkcs1VerifyConscrypt.e(r4);
        this.f41228c = r5;
        this.f41229d = r6;
        this.f41230e = r7;
        this.f41231f = r8;
        return;
    L7:
        throw new GeneralSecurityException("Can not use RSA PKCS1.5 in FIPS-mode, as BoringCrypto module is not available.");
    }

    public static PublicKeySign b(RsaSsaPkcs1PrivateKey r3) {
        return c(r3, RsaSsaPkcs1VerifyConscrypt.b());
    }

    private static PublicKeySign c(RsaSsaPkcs1PrivateKey r11, Provider r12) {
        if (r12 == null) goto L5;
        KeyFactory r3 = KeyFactory.getInstance("RSA", r12);
    L6:
        RSAPrivateCrtKey r4 = (RSAPrivateCrtKey) r3.generatePrivate(new RSAPrivateCrtKeySpec(r11.n().g(), r11.h().e(), r11.m().b(InsecureSecretKeyAccess.a()), r11.k().b(InsecureSecretKeyAccess.a()), r11.l().b(InsecureSecretKeyAccess.a()), r11.i().b(InsecureSecretKeyAccess.a()), r11.j().b(InsecureSecretKeyAccess.a()), r11.g().b(InsecureSecretKeyAccess.a())));
        if (r12 == null) goto L10;
        PublicKeyVerify r5 = RsaSsaPkcs1VerifyConscrypt.d(r11.n(), r12);
    L9:
        PublicKeyVerify r6 = r5;
        RsaSsaPkcs1Parameters.HashType r7 = r11.h().c();
        byte[] r8 = r11.c().d();
        if (r11.h().f().equals(RsaSsaPkcs1Parameters.Variant.f40962d) == false) goto L15;
        byte[] r13 = f41224i;
    L16:
        RsaSsaPkcs1SignJce r9 = new RsaSsaPkcs1SignJce(r4, r7, r8, r13, r6, r12);
        r9.a(f41225j);
        return r9;
    L15:
        r13 = f41223h;
        goto L16
    L10:
        r5 = RsaSsaPkcs1VerifyJce.b(r11.n());
        goto L9
    L5:
        r3 = (KeyFactory) EngineFactory.f41523h.a("RSA");
        goto L6
    }

    private Signature d() {
        Provider r3 = this.f41231f;
        if (r3 == null) goto L7;
        return Signature.getInstance(this.f41227b, r3);
    L7:
        return (Signature) EngineFactory.f41519d.a(this.f41227b);
    }

    private static void e(RsaSsaPkcs1Parameters.HashType r3) {
        if (r3 != RsaSsaPkcs1Parameters.HashType.f40956b) goto L5;
        return;
    L5:
        if (r3 != RsaSsaPkcs1Parameters.HashType.f40957c) goto L7;
        return;
    L7:
        if (r3 != RsaSsaPkcs1Parameters.HashType.f40958d) goto L10;
        return;
    L10:
        throw new GeneralSecurityException("Unsupported hash: " + String.valueOf(r3));
    }

    @Override // com.google.crypto.tink.PublicKeySign
    public byte[] a(byte[] r4) {
        Signature r3 = d();
        r3.initSign(this.f41226a);
        r3.update(r4);
        byte[] r5 = this.f41229d;
        if (r5.length <= 0) goto L5;
        r3.update(r5);
    L5:
        byte[] r6 = r3.sign();
        byte[] r7 = this.f41228c;
        if (r7.length <= 0) goto L13;
        r6 = Bytes.a(new byte[][]{r7, r6});
    L13:
        this.f41230e.a(r6, r4);     // Catch: GeneralSecurityException -> L10
        return r6;
    L10:
        e = move-exception;
        throw new IllegalStateException("RSA signature computation error", e);
    }
}
