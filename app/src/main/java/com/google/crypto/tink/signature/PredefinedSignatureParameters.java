package com.google.crypto.tink.signature;

import com.google.crypto.tink.internal.TinkBugException;

/* JADX INFO: loaded from: classes4.dex */
public final class PredefinedSignatureParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EcdsaParameters f40922a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EcdsaParameters f40923b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EcdsaParameters f40924c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final EcdsaParameters f40925d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final EcdsaParameters f40926e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final EcdsaParameters f40927f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final EcdsaParameters f40928g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final EcdsaParameters f40929h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Ed25519Parameters f40930i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Ed25519Parameters f40931j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final RsaSsaPkcs1Parameters f40932k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final RsaSsaPkcs1Parameters f40933l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final RsaSsaPkcs1Parameters f40934m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final RsaSsaPssParameters f40935n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final RsaSsaPssParameters f40936o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final MlDsaParameters f40937p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final MlDsaParameters f40938q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final SlhDsaParameters f40939r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final SlhDsaParameters f40940s = null;

    static {
        f40922a = (EcdsaParameters) TinkBugException.a(new n());
        f40923b = (EcdsaParameters) TinkBugException.a(new o());
        f40924c = (EcdsaParameters) TinkBugException.a(new p());
        f40925d = (EcdsaParameters) TinkBugException.a(new q());
        f40926e = (EcdsaParameters) TinkBugException.a(new r());
        f40927f = (EcdsaParameters) TinkBugException.a(new s());
        f40928g = (EcdsaParameters) TinkBugException.a(new t());
        f40929h = (EcdsaParameters) TinkBugException.a(new u());
        f40930i = (Ed25519Parameters) TinkBugException.a(new v());
        f40931j = (Ed25519Parameters) TinkBugException.a(new w());
        f40932k = (RsaSsaPkcs1Parameters) TinkBugException.a(new x());
        f40933l = (RsaSsaPkcs1Parameters) TinkBugException.a(new y());
        f40934m = (RsaSsaPkcs1Parameters) TinkBugException.a(new z());
        f40935n = (RsaSsaPssParameters) TinkBugException.a(new a0());
        f40936o = (RsaSsaPssParameters) TinkBugException.a(new b0());
        f40937p = (MlDsaParameters) TinkBugException.a(new c0());
        f40938q = (MlDsaParameters) TinkBugException.a(new d0());
        f40939r = (SlhDsaParameters) TinkBugException.a(new e0());
        f40940s = (SlhDsaParameters) TinkBugException.a(new f0());
    }

    public static /* synthetic */ EcdsaParameters a() {
        return EcdsaParameters.b().c(EcdsaParameters.HashType.f40857d).b(EcdsaParameters.CurveType.f40852e).d(EcdsaParameters.SignatureEncoding.f40860c).e(EcdsaParameters.Variant.f40862b).a();
    }

    public static /* synthetic */ EcdsaParameters b() {
        return EcdsaParameters.b().c(EcdsaParameters.HashType.f40857d).b(EcdsaParameters.CurveType.f40851d).d(EcdsaParameters.SignatureEncoding.f40860c).e(EcdsaParameters.Variant.f40862b).a();
    }

    public static /* synthetic */ Ed25519Parameters c() {
        return Ed25519Parameters.b(Ed25519Parameters.Variant.f40885b);
    }

    public static /* synthetic */ SlhDsaParameters d() {
        return SlhDsaParameters.b(SlhDsaParameters.Variant.f41092b);
    }

    public static /* synthetic */ RsaSsaPkcs1Parameters e() {
        return RsaSsaPkcs1Parameters.b().b(RsaSsaPkcs1Parameters.HashType.f40958d).c(4096).d(RsaSsaPkcs1Parameters.f40945e).e(RsaSsaPkcs1Parameters.Variant.f40960b).a();
    }

    public static /* synthetic */ EcdsaParameters f() {
        return EcdsaParameters.b().d(EcdsaParameters.SignatureEncoding.f40859b).b(EcdsaParameters.CurveType.f40851d).c(EcdsaParameters.HashType.f40857d).e(EcdsaParameters.Variant.f40862b).a();
    }

    public static /* synthetic */ EcdsaParameters g() {
        return EcdsaParameters.b().c(EcdsaParameters.HashType.f40855b).b(EcdsaParameters.CurveType.f40850c).d(EcdsaParameters.SignatureEncoding.f40860c).e(EcdsaParameters.Variant.f40865e).a();
    }

    public static /* synthetic */ EcdsaParameters h() {
        return EcdsaParameters.b().c(EcdsaParameters.HashType.f40857d).b(EcdsaParameters.CurveType.f40852e).d(EcdsaParameters.SignatureEncoding.f40859b).e(EcdsaParameters.Variant.f40862b).a();
    }

    public static /* synthetic */ MlDsaParameters i() {
        return MlDsaParameters.b(MlDsaParameters.MlDsaInstance.f40905c, MlDsaParameters.Variant.f40909c);
    }

    public static /* synthetic */ MlDsaParameters j() {
        return MlDsaParameters.b(MlDsaParameters.MlDsaInstance.f40905c, MlDsaParameters.Variant.f40908b);
    }

    public static /* synthetic */ RsaSsaPssParameters k() {
        RsaSsaPssParameters.Builder r3 = RsaSsaPssParameters.b();
        RsaSsaPssParameters.HashType r4 = RsaSsaPssParameters.HashType.f41009d;
        return r3.f(r4).b(r4).e(64).c(4096).d(RsaSsaPssParameters.f40992g).g(RsaSsaPssParameters.Variant.f41011b).a();
    }

    public static /* synthetic */ Ed25519Parameters l() {
        return Ed25519Parameters.b(Ed25519Parameters.Variant.f40888e);
    }

    public static /* synthetic */ RsaSsaPkcs1Parameters m() {
        return RsaSsaPkcs1Parameters.b().b(RsaSsaPkcs1Parameters.HashType.f40956b).c(3072).d(RsaSsaPkcs1Parameters.f40945e).e(RsaSsaPkcs1Parameters.Variant.f40963e).a();
    }

    public static /* synthetic */ EcdsaParameters n() {
        return EcdsaParameters.b().d(EcdsaParameters.SignatureEncoding.f40859b).b(EcdsaParameters.CurveType.f40850c).c(EcdsaParameters.HashType.f40855b).e(EcdsaParameters.Variant.f40865e).a();
    }

    public static /* synthetic */ EcdsaParameters o() {
        return EcdsaParameters.b().c(EcdsaParameters.HashType.f40855b).b(EcdsaParameters.CurveType.f40850c).d(EcdsaParameters.SignatureEncoding.f40860c).e(EcdsaParameters.Variant.f40862b).a();
    }

    public static /* synthetic */ RsaSsaPssParameters p() {
        RsaSsaPssParameters.Builder r3 = RsaSsaPssParameters.b();
        RsaSsaPssParameters.HashType r4 = RsaSsaPssParameters.HashType.f41007b;
        return r3.f(r4).b(r4).e(32).c(3072).d(RsaSsaPssParameters.f40992g).g(RsaSsaPssParameters.Variant.f41011b).a();
    }

    public static /* synthetic */ SlhDsaParameters q() {
        return SlhDsaParameters.b(SlhDsaParameters.Variant.f41093c);
    }

    public static /* synthetic */ RsaSsaPkcs1Parameters r() {
        return RsaSsaPkcs1Parameters.b().b(RsaSsaPkcs1Parameters.HashType.f40956b).c(3072).d(RsaSsaPkcs1Parameters.f40945e).e(RsaSsaPkcs1Parameters.Variant.f40960b).a();
    }

    public static /* synthetic */ EcdsaParameters s() {
        return EcdsaParameters.b().d(EcdsaParameters.SignatureEncoding.f40859b).b(EcdsaParameters.CurveType.f40850c).c(EcdsaParameters.HashType.f40855b).e(EcdsaParameters.Variant.f40862b).a();
    }
}
