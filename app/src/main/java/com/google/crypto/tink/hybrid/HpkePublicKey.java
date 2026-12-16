package com.google.crypto.tink.hybrid;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.internal.EllipticCurvesUtil;
import com.google.crypto.tink.internal.OutputPrefixUtil;
import com.google.crypto.tink.subtle.EllipticCurves;
import com.google.crypto.tink.util.Bytes;
import com.google.errorprone.annotations.Immutable;
import com.vungle.ads.internal.protos.Sdk;
import java.security.GeneralSecurityException;
import java.security.spec.EllipticCurve;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class HpkePublicKey extends HybridPublicKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HpkeParameters f38907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Bytes f38908b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Bytes f38909c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f38910d;

    private HpkePublicKey(HpkeParameters r3, Bytes r4, Bytes r5, Integer r6) {
        this.f38907a = r3;
        this.f38908b = r4;
        this.f38909c = r5;
        this.f38910d = r6;
    }

    public static HpkePublicKey e(HpkeParameters r3, Bytes r4, Integer r5) {
        k(r3.f(), r5);
        l(r3.e(), r4);
        return new HpkePublicKey(r3, r4, f(r3.f(), r5), r5);
    }

    private static Bytes f(HpkeParameters.Variant r3, Integer r4) {
        if (r3 == HpkeParameters.Variant.f38897d) goto L5;
        if (r4 == null) goto L18;
        if (r3 != HpkeParameters.Variant.f38896c) goto L12;
        return OutputPrefixUtil.a(r4.intValue());
    L12:
        if (r3 != HpkeParameters.Variant.f38895b) goto L16;
        return OutputPrefixUtil.b(r4.intValue());
    L16:
        throw new IllegalStateException("Unknown HpkeParameters.Variant: " + String.valueOf(r3));
    L18:
        throw new IllegalStateException("idRequirement must be non-null for HpkeParameters.Variant " + String.valueOf(r3));
    L5:
        return OutputPrefixUtil.f39147a;
    }

    private static EllipticCurve g(HpkeParameters.KemId r3) {
        if (r3 != HpkeParameters.KemId.f38890c) goto L7;
        return EllipticCurves.q().getCurve();
    L7:
        if (r3 != HpkeParameters.KemId.f38891d) goto L11;
        return EllipticCurves.r().getCurve();
    L11:
        if (r3 != HpkeParameters.KemId.f38892e) goto L15;
        return EllipticCurves.s().getCurve();
    L15:
        throw new IllegalArgumentException("Unable to determine NIST curve type for " + String.valueOf(r3));
    }

    private static boolean j(HpkeParameters.KemId r3) {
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

    private static void k(HpkeParameters.Variant r3, Integer r4) {
        HpkeParameters.Variant r5 = HpkeParameters.Variant.f38897d;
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

    private static void l(HpkeParameters.KemId r3, Bytes r4) {
        m(r3, r4);
        n(r3, r4);
    }

    private static void m(HpkeParameters.KemId r3, Bytes r4) {
        int r5 = r4.c();
        String r6 = "Encoded public key byte length for " + String.valueOf(r3) + " must be %d, not " + r5;
        if (r3 != HpkeParameters.KemId.f38890c) goto L10;
        if (r5 != 65) goto L8;
        return;
    L8:
        throw new GeneralSecurityException(String.format(r6, new Object[]{65}));
    L10:
        if (r3 != HpkeParameters.KemId.f38891d) goto L17;
        if (r5 != 97) goto L15;
        return;
    L15:
        throw new GeneralSecurityException(String.format(r6, new Object[]{97}));
    L17:
        if (r3 != HpkeParameters.KemId.f38892e) goto L24;
        if (r5 != 133) goto L22;
        return;
    L22:
        throw new GeneralSecurityException(String.format(r6, new Object[]{Integer.valueOf(Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE)}));
    L24:
        if (r3 != HpkeParameters.KemId.f38893f) goto L31;
        if (r5 != 32) goto L29;
        return;
    L29:
        throw new GeneralSecurityException(String.format(r6, new Object[]{32}));
    L31:
        if (r3 != HpkeParameters.KemId.f38894g) goto L38;
        if (r5 != 1216) goto L36;
        return;
    L36:
        throw new GeneralSecurityException(String.format(r6, new Object[]{1216}));
    L38:
        throw new GeneralSecurityException("Unable to validate public key length for " + String.valueOf(r3));
    }

    private static void n(HpkeParameters.KemId r3, Bytes r4) {
        if (j(r3) == true) goto L5;
        return;
    L5:
        EllipticCurve r5 = g(r3);
        EllipticCurvesUtil.b(EllipticCurves.w(r5, EllipticCurves.PointFormatType.f41509a, r4.d()), r5);
    }

    @Override // com.google.crypto.tink.Key
    public Integer a() {
        return this.f38910d;
    }

    @Override // com.google.crypto.tink.hybrid.HybridPublicKey, com.google.crypto.tink.Key
    public /* bridge */ /* synthetic */ Parameters b() {
        return h();
    }

    @Override // com.google.crypto.tink.hybrid.HybridPublicKey
    public Bytes c() {
        return this.f38909c;
    }

    @Override // com.google.crypto.tink.hybrid.HybridPublicKey
    public /* bridge */ /* synthetic */ HybridParameters d() {
        return h();
    }

    public HpkeParameters h() {
        return this.f38907a;
    }

    public Bytes i() {
        return this.f38908b;
    }
}
