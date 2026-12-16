package com.google.crypto.tink.mac;

import com.google.crypto.tink.internal.TinkBugException;

/* JADX INFO: loaded from: classes4.dex */
public final class PredefinedMacParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HmacParameters f39573a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HmacParameters f39574b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HmacParameters f39575c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final HmacParameters f39576d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final HmacParameters f39577e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final AesCmacParameters f39578f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final AesCmacParameters f39579g = null;

    static {
        f39573a = (HmacParameters) TinkBugException.a(new w());
        f39574b = (HmacParameters) TinkBugException.a(new x());
        f39575c = (HmacParameters) TinkBugException.a(new y());
        f39576d = (HmacParameters) TinkBugException.a(new z());
        f39577e = (HmacParameters) TinkBugException.a(new a0());
        f39578f = (AesCmacParameters) TinkBugException.a(new b0());
        f39579g = (AesCmacParameters) TinkBugException.a(new c0());
    }

    public static /* synthetic */ HmacParameters a() {
        return HmacParameters.b().c(32).d(32).e(HmacParameters.Variant.f39555b).b(HmacParameters.HashType.f39551d).a();
    }

    public static /* synthetic */ HmacParameters b() {
        return HmacParameters.b().c(32).d(16).e(HmacParameters.Variant.f39555b).b(HmacParameters.HashType.f39551d).a();
    }

    public static /* synthetic */ HmacParameters c() {
        return HmacParameters.b().c(64).d(64).e(HmacParameters.Variant.f39555b).b(HmacParameters.HashType.f39553f).a();
    }

    public static /* synthetic */ HmacParameters d() {
        return HmacParameters.b().c(32).d(16).e(HmacParameters.Variant.f39558e).b(HmacParameters.HashType.f39551d).a();
    }

    public static /* synthetic */ AesCmacParameters e() {
        return AesCmacParameters.b().b(32).c(16).d(AesCmacParameters.Variant.f39522b).a();
    }

    public static /* synthetic */ HmacParameters f() {
        return HmacParameters.b().c(64).d(32).e(HmacParameters.Variant.f39555b).b(HmacParameters.HashType.f39553f).a();
    }

    public static /* synthetic */ AesCmacParameters g() {
        return AesCmacParameters.b().b(32).c(16).d(AesCmacParameters.Variant.f39525e).a();
    }
}
