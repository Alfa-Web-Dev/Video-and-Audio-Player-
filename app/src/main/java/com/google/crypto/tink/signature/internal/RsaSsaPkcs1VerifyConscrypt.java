package com.google.crypto.tink.signature.internal;

import com.facebook.internal.security.OidcSecurityUtil;
import com.google.crypto.tink.PublicKeyVerify;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.internal.ConscryptUtil;
import com.google.crypto.tink.internal.Util;
import com.google.crypto.tink.signature.RsaSsaPkcs1Parameters;
import com.google.crypto.tink.signature.RsaSsaPkcs1PublicKey;
import com.google.crypto.tink.subtle.Validators;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.Signature;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAPublicKeySpec;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class RsaSsaPkcs1VerifyConscrypt implements PublicKeyVerify {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final TinkFipsUtil.AlgorithmFipsCompatibility f41232f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final byte[] f41233g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final byte[] f41234h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RSAPublicKey f41235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f41236b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f41237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f41238d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Provider f41239e;

    static {
        f41232f = TinkFipsUtil.AlgorithmFipsCompatibility.f38784b;
        f41233g = new byte[0];
        f41234h = new byte[]{0};
    }

    private RsaSsaPkcs1VerifyConscrypt(RSAPublicKey r3, RsaSsaPkcs1Parameters.HashType r4, byte[] r5, byte[] r6, Provider r7) {
        if (f41232f.h() == false) goto L7;
        Validators.c(r3.getModulus().bitLength());
        Validators.d(r3.getPublicExponent());
        this.f41235a = r3;
        this.f41236b = e(r4);
        this.f41237c = r5;
        this.f41238d = r6;
        this.f41239e = r7;
        return;
    L7:
        throw new GeneralSecurityException("Can not use RSA-PKCS1.5 in FIPS-mode, as BoringCrypto module is not available.");
    }

    static Provider b() {
        if (Util.e() == false) goto L9;
        if (Util.c().intValue() > 21) goto L9;
        return null;
    L9:
        return ConscryptUtil.a();
    }

    public static PublicKeyVerify c(RsaSsaPkcs1PublicKey r3) {
        Provider r4 = b();
        if (r4 == null) goto L7;
        return d(r3, r4);
    L7:
        throw new NoSuchProviderException("RSA-PKCS1.5 using Conscrypt is not supported.");
    }

    public static PublicKeyVerify d(RsaSsaPkcs1PublicKey r7, Provider r8) {
        RSAPublicKey r3 = (RSAPublicKey) KeyFactory.getInstance("RSA", r8).generatePublic(new RSAPublicKeySpec(r7.g(), r7.h().e()));
        RsaSsaPkcs1Parameters.HashType r4 = r7.h().c();
        byte[] r5 = r7.c().d();
        if (r7.h().f().equals(RsaSsaPkcs1Parameters.Variant.f40962d) == false) goto L6;
        byte[] r9 = f41234h;
    L8:
        return new RsaSsaPkcs1VerifyConscrypt(r3, r4, r5, r9, r8);
    L6:
        r9 = f41233g;
        goto L8
    }

    public static String e(RsaSsaPkcs1Parameters.HashType r3) {
        if (r3 != RsaSsaPkcs1Parameters.HashType.f40956b) goto L7;
        return OidcSecurityUtil.SIGNATURE_ALGORITHM_SHA256;
    L7:
        if (r3 != RsaSsaPkcs1Parameters.HashType.f40957c) goto L11;
        return "SHA384withRSA";
    L11:
        if (r3 != RsaSsaPkcs1Parameters.HashType.f40958d) goto L15;
        return "SHA512withRSA";
    L15:
        throw new GeneralSecurityException("unknown hash type");
    }

    @Override // com.google.crypto.tink.PublicKeyVerify
    public void a(byte[] r3, byte[] r4) {
        if (Util.f(this.f41237c, r3) == false) goto L15;
        Signature r5 = Signature.getInstance(this.f41236b, this.f41239e);
        r5.initVerify(this.f41235a);
        r5.update(r4);
        byte[] r6 = this.f41238d;
        if (r6.length <= 0) goto L16;
        r5.update(r6);
    L16:
        boolean r7 = r5.verify(Arrays.copyOfRange(r3, this.f41237c.length, r3.length));     // Catch: RuntimeException -> L9
    L10:
        if (r7 == false) goto L13;
        return;
    L13:
        throw new GeneralSecurityException("Invalid signature");
    L9:
        r7 = false;
        goto L10
    L15:
        throw new GeneralSecurityException("Invalid signature (output prefix mismatch)");
    }
}
