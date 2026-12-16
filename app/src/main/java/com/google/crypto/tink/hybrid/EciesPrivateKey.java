package com.google.crypto.tink.hybrid;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.internal.EllipticCurvesUtil;
import com.google.crypto.tink.subtle.EllipticCurves;
import com.google.crypto.tink.subtle.X25519;
import com.google.crypto.tink.util.SecretBigInteger;
import com.google.crypto.tink.util.SecretBytes;
import com.google.errorprone.annotations.Immutable;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class EciesPrivateKey extends HybridPrivateKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EciesPublicKey f38866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SecretBigInteger f38867b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SecretBytes f38868c;

    private EciesPrivateKey(EciesPublicKey r3, SecretBigInteger r4, SecretBytes r5) {
        this.f38866a = r3;
        this.f38867b = r4;
        this.f38868c = r5;
    }

    public static EciesPrivateKey f(EciesPublicKey r3, SecretBytes r4) {
        if (r3 == null) goto L13;
        if (r3.k() == null) goto L11;
        if (r4 == null) goto L9;
        n(r4.d(InsecureSecretKeyAccess.a()), r3.k().d());
        return new EciesPrivateKey(r3, null, r4);
    L9:
        throw new GeneralSecurityException("ECIES private key cannot be constructed without secret");
    L11:
        throw new GeneralSecurityException("ECIES private key for X25519 curve cannot be constructed with NIST-curve public key");
    L13:
        throw new GeneralSecurityException("ECIES private key cannot be constructed without an ECIES public key");
    }

    public static EciesPrivateKey g(EciesPublicKey r3, SecretBigInteger r4) {
        if (r3 == null) goto L13;
        if (r3.h() == null) goto L11;
        if (r4 == null) goto L9;
        m(r4.b(InsecureSecretKeyAccess.a()), r3.h(), r3.j().e());
        return new EciesPrivateKey(r3, r4, null);
    L9:
        throw new GeneralSecurityException("ECIES private key cannot be constructed without secret");
    L11:
        throw new GeneralSecurityException("ECIES private key for NIST curve cannot be constructed with X25519-curve public key");
    L13:
        throw new GeneralSecurityException("ECIES private key cannot be constructed without an ECIES public key");
    }

    private static ECParameterSpec l(EciesParameters.CurveType r3) {
        if (r3 != EciesParameters.CurveType.f38847b) goto L7;
        return EllipticCurves.q();
    L7:
        if (r3 != EciesParameters.CurveType.f38848c) goto L11;
        return EllipticCurves.r();
    L11:
        if (r3 != EciesParameters.CurveType.f38849d) goto L15;
        return EllipticCurves.s();
    L15:
        throw new IllegalArgumentException("Unable to determine NIST curve type for " + String.valueOf(r3));
    }

    private static void m(BigInteger r3, ECPoint r4, EciesParameters.CurveType r5) {
        BigInteger r6 = l(r5).getOrder();
        if (r3.signum() <= 0) goto L12;
        if (r3.compareTo(r6) >= 0) goto L12;
        if (EllipticCurvesUtil.k(r3, l(r5)).equals(r4) == false) goto L10;
        return;
    L10:
        throw new GeneralSecurityException("Invalid private value");
    L12:
        throw new GeneralSecurityException("Invalid private value");
    }

    private static void n(byte[] r3, byte[] r4) {
        if (r3.length != 32) goto L10;
        if (Arrays.equals(X25519.c(r3), r4) == false) goto L8;
        return;
    L8:
        throw new GeneralSecurityException("Invalid private key for public key.");
    L10:
        throw new GeneralSecurityException("Private key bytes length for X25519 curve must be 32");
    }

    @Override // com.google.crypto.tink.hybrid.HybridPrivateKey, com.google.crypto.tink.Key
    public /* bridge */ /* synthetic */ Parameters b() {
        return i();
    }

    @Override // com.google.crypto.tink.hybrid.HybridPrivateKey
    public /* bridge */ /* synthetic */ HybridParameters d() {
        return i();
    }

    @Override // com.google.crypto.tink.hybrid.HybridPrivateKey
    public /* bridge */ /* synthetic */ HybridPublicKey e() {
        return j();
    }

    public SecretBigInteger h() {
        return this.f38867b;
    }

    public EciesParameters i() {
        return this.f38866a.j();
    }

    public EciesPublicKey j() {
        return this.f38866a;
    }

    public SecretBytes k() {
        return this.f38868c;
    }
}
