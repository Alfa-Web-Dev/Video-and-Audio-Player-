package com.google.crypto.tink.hybrid;

import com.google.crypto.tink.aead.AesCtrHmacAeadParameters;
import com.google.crypto.tink.aead.AesGcmParameters;
import com.google.crypto.tink.internal.TinkBugException;

/* JADX INFO: loaded from: classes4.dex */
public final class PredefinedHybridParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EciesParameters f38930a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EciesParameters f38931b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EciesParameters f38932c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final HpkeParameters f38933d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final HpkeParameters f38934e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final HpkeParameters f38935f = null;

    static {
        f38930a = (EciesParameters) TinkBugException.a(new j0());
        f38931b = (EciesParameters) TinkBugException.a(new k0());
        f38932c = (EciesParameters) TinkBugException.a(new l0());
        f38933d = (HpkeParameters) TinkBugException.a(new m0());
        f38934e = (HpkeParameters) TinkBugException.a(new n0());
        f38935f = (HpkeParameters) TinkBugException.a(new o0());
    }

    public static /* synthetic */ HpkeParameters a() {
        return HpkeParameters.b().e(HpkeParameters.Variant.f38895b).d(HpkeParameters.KemId.f38893f).c(HpkeParameters.KdfId.f38887c).b(HpkeParameters.AeadId.f38878c).a();
    }

    public static /* synthetic */ EciesParameters b() {
        return EciesParameters.d().b(EciesParameters.CurveType.f38847b).d(EciesParameters.HashType.f38854d).e(EciesParameters.PointFormat.f38859c).g(EciesParameters.Variant.f38862b).c(AesCtrHmacAeadParameters.b().b(16).d(32).f(16).e(16).c(AesCtrHmacAeadParameters.HashType.f38527d).g(AesCtrHmacAeadParameters.Variant.f38533d).a()).a();
    }

    public static /* synthetic */ HpkeParameters c() {
        return HpkeParameters.b().e(HpkeParameters.Variant.f38895b).d(HpkeParameters.KemId.f38890c).c(HpkeParameters.KdfId.f38887c).b(HpkeParameters.AeadId.f38878c).a();
    }

    public static /* synthetic */ EciesParameters d() {
        return EciesParameters.d().b(EciesParameters.CurveType.f38847b).d(EciesParameters.HashType.f38854d).e(EciesParameters.PointFormat.f38859c).g(EciesParameters.Variant.f38862b).c(AesGcmParameters.b().b(12).c(16).d(16).e(AesGcmParameters.Variant.f38579d).a()).a();
    }

    public static /* synthetic */ EciesParameters e() {
        return EciesParameters.d().b(EciesParameters.CurveType.f38847b).d(EciesParameters.HashType.f38854d).e(EciesParameters.PointFormat.f38858b).g(EciesParameters.Variant.f38864d).c(AesGcmParameters.b().b(12).c(16).d(16).e(AesGcmParameters.Variant.f38579d).a()).a();
    }

    public static /* synthetic */ HpkeParameters f() {
        return HpkeParameters.b().e(HpkeParameters.Variant.f38895b).d(HpkeParameters.KemId.f38894g).c(HpkeParameters.KdfId.f38887c).b(HpkeParameters.AeadId.f38880e).a();
    }
}
