package com.google.crypto.tink.prf;

import com.google.crypto.tink.internal.TinkBugException;

/* JADX INFO: loaded from: classes4.dex */
public final class PredefinedPrfParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HkdfPrfParameters f39658a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HmacPrfParameters f39659b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HmacPrfParameters f39660c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AesCmacPrfParameters f39661d = null;

    static {
        f39658a = (HkdfPrfParameters) TinkBugException.a(new l());
        f39659b = (HmacPrfParameters) TinkBugException.a(new m());
        f39660c = (HmacPrfParameters) TinkBugException.a(new n());
        f39661d = (AesCmacPrfParameters) TinkBugException.a(new o());
    }

    public static /* synthetic */ HmacPrfParameters a() {
        return HmacPrfParameters.b().c(32).b(HmacPrfParameters.HashType.f39654d).a();
    }

    public static /* synthetic */ HmacPrfParameters b() {
        return HmacPrfParameters.b().c(64).b(HmacPrfParameters.HashType.f39656f).a();
    }

    public static /* synthetic */ HkdfPrfParameters c() {
        return HkdfPrfParameters.b().c(32).b(HkdfPrfParameters.HashType.f39635d).a();
    }

    public static /* synthetic */ AesCmacPrfParameters d() {
        return AesCmacPrfParameters.b(32);
    }
}
