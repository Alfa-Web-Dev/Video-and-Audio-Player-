package com.google.crypto.tink.hybrid;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.internal.EllipticCurvesUtil;
import com.google.crypto.tink.internal.OutputPrefixUtil;
import com.google.crypto.tink.subtle.EllipticCurves;
import com.google.crypto.tink.util.Bytes;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class EciesPublicKey extends HybridPublicKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EciesParameters f38869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ECPoint f38870b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Bytes f38871c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Bytes f38872d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Integer f38873e;

    private EciesPublicKey(EciesParameters r3, ECPoint r4, Bytes r5, Bytes r6, Integer r7) {
        this.f38869a = r3;
        this.f38870b = r4;
        this.f38871c = r5;
        this.f38872d = r6;
        this.f38873e = r7;
    }

    public static EciesPublicKey e(EciesParameters r7, Bytes r8, Integer r9) {
        if (r7.e().equals(EciesParameters.CurveType.f38850e) == false) goto L11;
        l(r7.j(), r9);
        if (r8.c() != 32) goto L9;
        return new EciesPublicKey(r7, null, r8, g(r7.j(), r9), r9);
    L9:
        throw new GeneralSecurityException("Encoded public point byte length for X25519 curve must be 32");
    L11:
        throw new GeneralSecurityException("createForCurveX25519 may only be called with parameters for curve X25519");
    }

    public static EciesPublicKey f(EciesParameters r7, ECPoint r8, Integer r9) {
        if (r7.e().equals(EciesParameters.CurveType.f38850e) == true) goto L7;
        l(r7.j(), r9);
        EllipticCurvesUtil.b(r8, i(r7.e()));
        return new EciesPublicKey(r7, r8, null, g(r7.j(), r9), r9);
    L7:
        throw new GeneralSecurityException("createForNistCurve may only be called with parameters for NIST curve");
    }

    private static Bytes g(EciesParameters.Variant r3, Integer r4) {
        if (r3 == EciesParameters.Variant.f38864d) goto L5;
        if (r4 == null) goto L18;
        if (r3 != EciesParameters.Variant.f38863c) goto L12;
        return OutputPrefixUtil.a(r4.intValue());
    L12:
        if (r3 != EciesParameters.Variant.f38862b) goto L16;
        return OutputPrefixUtil.b(r4.intValue());
    L16:
        throw new IllegalStateException("Unknown EciesParameters.Variant: " + String.valueOf(r3));
    L18:
        throw new IllegalStateException("idRequirement must be non-null for EciesParameters.Variant: " + String.valueOf(r3));
    L5:
        return OutputPrefixUtil.f39147a;
    }

    private static EllipticCurve i(EciesParameters.CurveType r3) {
        if (r3 != EciesParameters.CurveType.f38847b) goto L7;
        return EllipticCurves.q().getCurve();
    L7:
        if (r3 != EciesParameters.CurveType.f38848c) goto L11;
        return EllipticCurves.r().getCurve();
    L11:
        if (r3 != EciesParameters.CurveType.f38849d) goto L15;
        return EllipticCurves.s().getCurve();
    L15:
        throw new IllegalArgumentException("Unable to determine NIST curve type for " + String.valueOf(r3));
    }

    private static void l(EciesParameters.Variant r3, Integer r4) {
        EciesParameters.Variant r5 = EciesParameters.Variant.f38864d;
        if (r3.equals(r5) == true) goto L9;
        if (r4 != null) goto L9;
        throw new GeneralSecurityException("'idRequirement' must be non-null for " + String.valueOf(r3) + " variant.");
    L9:
        if (r3.equals(r5) == false) goto L14;
        if (r4 != null) goto L13;
        return;
    L13:
        throw new GeneralSecurityException("'idRequirement' must be null for NO_PREFIX variant.");
    }

    @Override // com.google.crypto.tink.Key
    public Integer a() {
        return this.f38873e;
    }

    @Override // com.google.crypto.tink.hybrid.HybridPublicKey, com.google.crypto.tink.Key
    public /* bridge */ /* synthetic */ Parameters b() {
        return j();
    }

    @Override // com.google.crypto.tink.hybrid.HybridPublicKey
    public Bytes c() {
        return this.f38872d;
    }

    @Override // com.google.crypto.tink.hybrid.HybridPublicKey
    public /* bridge */ /* synthetic */ HybridParameters d() {
        return j();
    }

    public ECPoint h() {
        return this.f38870b;
    }

    public EciesParameters j() {
        return this.f38869a;
    }

    public Bytes k() {
        return this.f38871c;
    }
}
