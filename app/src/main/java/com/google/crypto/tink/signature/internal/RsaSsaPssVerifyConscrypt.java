package com.google.crypto.tink.signature.internal;

import com.google.crypto.tink.PublicKeyVerify;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.internal.ConscryptUtil;
import com.google.crypto.tink.internal.Util;
import com.google.crypto.tink.signature.RsaSsaPssParameters;
import com.google.crypto.tink.signature.RsaSsaPssPublicKey;
import com.google.crypto.tink.subtle.Validators;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.Signature;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.security.spec.RSAPublicKeySpec;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class RsaSsaPssVerifyConscrypt implements PublicKeyVerify {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final TinkFipsUtil.AlgorithmFipsCompatibility f41256g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final byte[] f41257h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final byte[] f41258i = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RSAPublicKey f41259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f41260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PSSParameterSpec f41261c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f41262d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte[] f41263e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Provider f41264f;

    static {
        f41256g = TinkFipsUtil.AlgorithmFipsCompatibility.f38784b;
        f41257h = new byte[0];
        f41258i = new byte[]{0};
    }

    private RsaSsaPssVerifyConscrypt(RSAPublicKey r3, RsaSsaPssParameters.HashType r4, RsaSsaPssParameters.HashType r5, int r6, byte[] r7, byte[] r8, Provider r9) {
        if (f41256g.h() == false) goto L11;
        if (r4.equals(r5) == false) goto L9;
        Validators.c(r3.getModulus().bitLength());
        Validators.d(r3.getPublicExponent());
        this.f41259a = r3;
        this.f41260b = e(r4);
        this.f41261c = h(r4, r5, r6);
        this.f41262d = r7;
        this.f41263e = r8;
        this.f41264f = r9;
        return;
    L9:
        throw new GeneralSecurityException("sigHash and mgf1Hash must be the same");
    L11:
        throw new GeneralSecurityException("Cannot use RSA SSA PSS in FIPS-mode, as BoringCrypto module is not available.");
    }

    static Provider b() {
        if (Util.e() == false) goto L9;
        if (Util.c().intValue() > 23) goto L9;
        return null;
    L9:
        return ConscryptUtil.a();
    }

    public static PublicKeyVerify c(RsaSsaPssPublicKey r3) {
        return d(r3, b());
    }

    public static PublicKeyVerify d(RsaSsaPssPublicKey r9, Provider r10) {
        if (r10 == null) goto L11;
        RSAPublicKey r3 = (RSAPublicKey) KeyFactory.getInstance("RSA", r10).generatePublic(new RSAPublicKeySpec(r9.g(), r9.h().e()));
        RsaSsaPssParameters r4 = r9.h();
        RsaSsaPssParameters.HashType r5 = r4.g();
        RsaSsaPssParameters.HashType r6 = r4.c();
        int r7 = r4.f();
        byte[] r8 = r9.c().d();
        if (r9.h().h().equals(RsaSsaPssParameters.Variant.f41013d) == false) goto L7;
        byte[] r11 = f41258i;
    L9:
        return new RsaSsaPssVerifyConscrypt(r3, r5, r6, r7, r8, r11, r10);
    L7:
        r11 = f41257h;
        goto L9
    L11:
        throw new NoSuchProviderException("RSA SSA PSS using Conscrypt is not supported.");
    }

    static String e(RsaSsaPssParameters.HashType r3) {
        if (r3 != RsaSsaPssParameters.HashType.f41007b) goto L7;
        return "SHA256withRSA/PSS";
    L7:
        if (r3 != RsaSsaPssParameters.HashType.f41008c) goto L11;
        return "SHA384withRSA/PSS";
    L11:
        if (r3 != RsaSsaPssParameters.HashType.f41009d) goto L15;
        return "SHA512withRSA/PSS";
    L15:
        throw new IllegalArgumentException("Unsupported hash: " + String.valueOf(r3));
    }

    private static String f(RsaSsaPssParameters.HashType r3) {
        if (r3 != RsaSsaPssParameters.HashType.f41007b) goto L7;
        return "SHA-256";
    L7:
        if (r3 != RsaSsaPssParameters.HashType.f41008c) goto L11;
        return "SHA-384";
    L11:
        if (r3 != RsaSsaPssParameters.HashType.f41009d) goto L15;
        return "SHA-512";
    L15:
        throw new IllegalArgumentException("Unsupported MD hash: " + String.valueOf(r3));
    }

    private static MGF1ParameterSpec g(RsaSsaPssParameters.HashType r3) {
        if (r3 != RsaSsaPssParameters.HashType.f41007b) goto L7;
        return MGF1ParameterSpec.SHA256;
    L7:
        if (r3 != RsaSsaPssParameters.HashType.f41008c) goto L11;
        return MGF1ParameterSpec.SHA384;
    L11:
        if (r3 != RsaSsaPssParameters.HashType.f41009d) goto L15;
        return MGF1ParameterSpec.SHA512;
    L15:
        throw new IllegalArgumentException("Unsupported MGF1 hash: " + String.valueOf(r3));
    }

    static PSSParameterSpec h(RsaSsaPssParameters.HashType r6, RsaSsaPssParameters.HashType r7, int r8) {
        return new PSSParameterSpec(f(r6), "MGF1", g(r7), r8, 1);
    }

    @Override // com.google.crypto.tink.PublicKeyVerify
    public void a(byte[] r4, byte[] r5) {
        if (Util.f(this.f41262d, r4) == false) goto L13;
        Signature r3 = Signature.getInstance(this.f41260b, this.f41264f);
        r3.initVerify(this.f41259a);
        r3.setParameter(this.f41261c);
        r3.update(r5);
        byte[] r6 = this.f41263e;
        if (r6.length <= 0) goto L7;
        r3.update(r6);
    L7:
        byte[] r7 = this.f41262d;
        if (r3.verify(r4, r7.length, r4.length - r7.length) == false) goto L11;
        return;
    L11:
        throw new GeneralSecurityException("signature verification failed");
    L13:
        throw new GeneralSecurityException("Invalid signature (output prefix mismatch)");
    }
}
