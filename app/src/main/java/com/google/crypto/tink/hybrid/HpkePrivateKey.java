package com.google.crypto.tink.hybrid;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.internal.BigIntegerEncoding;
import com.google.crypto.tink.internal.EllipticCurvesUtil;
import com.google.crypto.tink.subtle.EllipticCurves;
import com.google.crypto.tink.subtle.X25519;
import com.google.crypto.tink.util.SecretBytes;
import com.google.errorprone.annotations.Immutable;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.spec.ECParameterSpec;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class HpkePrivateKey extends HybridPrivateKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HpkePublicKey f38899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SecretBytes f38900b;

    private HpkePrivateKey(HpkePublicKey r3, SecretBytes r4) {
        this.f38899a = r3;
        this.f38900b = r4;
    }

    public static HpkePrivateKey f(HpkePublicKey r3, SecretBytes r4) {
        if (r3 == null) goto L9;
        if (r4 == null) goto L7;
        m(r3.h().e(), r4);
        l(r3.h().e(), r3.i().d(), r4.d(InsecureSecretKeyAccess.a()));
        return new HpkePrivateKey(r3, r4);
    L7:
        throw new GeneralSecurityException("HPKE private key cannot be constructed without secret");
    L9:
        throw new GeneralSecurityException("HPKE private key cannot be constructed without an HPKE public key");
    }

    private static ECParameterSpec g(HpkeParameters.KemId r3) {
        if (r3 != HpkeParameters.KemId.f38890c) goto L7;
        return EllipticCurves.q();
    L7:
        if (r3 != HpkeParameters.KemId.f38891d) goto L11;
        return EllipticCurves.r();
    L11:
        if (r3 != HpkeParameters.KemId.f38892e) goto L15;
        return EllipticCurves.s();
    L15:
        throw new IllegalArgumentException("Unable to determine NIST curve params for " + String.valueOf(r3));
    }

    private static boolean k(HpkeParameters.KemId r3) {
        if (r3 != HpkeParameters.KemId.f38890c) goto L5;
        return true;
    L5:
        if (r3 != HpkeParameters.KemId.f38891d) goto L7;
        return true;
    L7:
        if (r3 == HpkeParameters.KemId.f38892e) goto L14;
        return false;
    L14:
        return true;
    }

    private static void l(HpkeParameters.KemId r3, byte[] r4, byte[] r5) {
        if (k(r3) == false) goto L16;
        ECParameterSpec r6 = g(r3);
        BigInteger r7 = r6.getOrder();
        BigInteger r8 = BigIntegerEncoding.a(r5);
        if (r8.signum() <= 0) goto L14;
        if (r8.compareTo(r7) >= 0) goto L14;
        if (EllipticCurvesUtil.k(r8, r6).equals(EllipticCurves.w(r6.getCurve(), EllipticCurves.PointFormatType.f41509a, r4)) == false) goto L12;
        return;
    L12:
        throw new GeneralSecurityException("Invalid private key for public key.");
    L14:
        throw new GeneralSecurityException("Invalid private key.");
    L16:
        if (r3 != HpkeParameters.KemId.f38893f) goto L23;
        if (Arrays.equals(X25519.c(r5), r4) == false) goto L21;
        return;
    L21:
        throw new GeneralSecurityException("Invalid private key for public key.");
    L23:
        if (r3 != HpkeParameters.KemId.f38894g) goto L26;
        return;
    L26:
        throw new IllegalArgumentException("Unable to validate key pair for " + String.valueOf(r3));
    }

    private static void m(HpkeParameters.KemId r5, SecretBytes r6) {
        int r7 = r6.c();
        String r3 = "Encoded private key byte length for " + String.valueOf(r5) + " must be %d, not " + r7;
        if (r5 != HpkeParameters.KemId.f38890c) goto L9;
        if (r7 != 32) goto L7;
        return;
    L7:
        throw new GeneralSecurityException(String.format(r3, new Object[]{32}));
    L9:
        if (r5 != HpkeParameters.KemId.f38891d) goto L16;
        if (r7 != 48) goto L14;
        return;
    L14:
        throw new GeneralSecurityException(String.format(r3, new Object[]{48}));
    L16:
        if (r5 != HpkeParameters.KemId.f38892e) goto L23;
        if (r7 != 66) goto L21;
        return;
    L21:
        throw new GeneralSecurityException(String.format(r3, new Object[]{66}));
    L23:
        if (r5 != HpkeParameters.KemId.f38893f) goto L29;
        if (r7 != 32) goto L27;
        return;
    L27:
        throw new GeneralSecurityException(String.format(r3, new Object[]{32}));
    L29:
        if (r5 != HpkeParameters.KemId.f38894g) goto L35;
        if (r7 != 32) goto L33;
        return;
    L33:
        throw new GeneralSecurityException(String.format(r3, new Object[]{32}));
    L35:
        throw new GeneralSecurityException("Unable to validate private key length for " + String.valueOf(r5));
    }

    @Override // com.google.crypto.tink.hybrid.HybridPrivateKey, com.google.crypto.tink.Key
    public /* bridge */ /* synthetic */ Parameters b() {
        return h();
    }

    @Override // com.google.crypto.tink.hybrid.HybridPrivateKey
    public /* bridge */ /* synthetic */ HybridParameters d() {
        return h();
    }

    @Override // com.google.crypto.tink.hybrid.HybridPrivateKey
    public /* bridge */ /* synthetic */ HybridPublicKey e() {
        return j();
    }

    public HpkeParameters h() {
        return this.f38899a.h();
    }

    public SecretBytes i() {
        return this.f38900b;
    }

    public HpkePublicKey j() {
        return this.f38899a;
    }
}
