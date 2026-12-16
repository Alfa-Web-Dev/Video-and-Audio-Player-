package com.google.crypto.tink.aead;

import com.google.crypto.tink.internal.TinkBugException;

/* JADX INFO: loaded from: classes4.dex */
public final class PredefinedAeadParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AesGcmParameters f38661a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AesGcmParameters f38662b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AesEaxParameters f38663c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AesEaxParameters f38664d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AesCtrHmacAeadParameters f38665e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final AesCtrHmacAeadParameters f38666f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ChaCha20Poly1305Parameters f38667g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final XChaCha20Poly1305Parameters f38668h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final XAesGcmParameters f38669i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final XAesGcmParameters f38670j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final XAesGcmParameters f38671k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final XAesGcmParameters f38672l = null;

    static {
        f38661a = (AesGcmParameters) TinkBugException.a(new d2());
        f38662b = (AesGcmParameters) TinkBugException.a(new e2());
        f38663c = (AesEaxParameters) TinkBugException.a(new f2());
        f38664d = (AesEaxParameters) TinkBugException.a(new g2());
        f38665e = (AesCtrHmacAeadParameters) TinkBugException.a(new h2());
        f38666f = (AesCtrHmacAeadParameters) TinkBugException.a(new i2());
        f38667g = ChaCha20Poly1305Parameters.b(ChaCha20Poly1305Parameters.Variant.f38608b);
        f38668h = XChaCha20Poly1305Parameters.c(XChaCha20Poly1305Parameters.Variant.f38693b);
        f38669i = (XAesGcmParameters) TinkBugException.a(new j2());
        f38670j = (XAesGcmParameters) TinkBugException.a(new k2());
        XAesGcmParameters r3 = (XAesGcmParameters) TinkBugException.a(new l2());
        f38671k = r3;
        f38672l = r3;
    }

    public static /* synthetic */ AesCtrHmacAeadParameters a() {
        return AesCtrHmacAeadParameters.b().b(32).d(32).f(32).e(16).c(AesCtrHmacAeadParameters.HashType.f38527d).g(AesCtrHmacAeadParameters.Variant.f38531b).a();
    }

    public static /* synthetic */ AesEaxParameters b() {
        return AesEaxParameters.b().b(16).c(32).d(16).e(AesEaxParameters.Variant.f38553b).a();
    }

    public static /* synthetic */ XAesGcmParameters c() {
        return XAesGcmParameters.b(XAesGcmParameters.Variant.f38681b, 12);
    }

    public static /* synthetic */ XAesGcmParameters d() {
        return XAesGcmParameters.b(XAesGcmParameters.Variant.f38682c, 8);
    }

    public static /* synthetic */ AesGcmParameters e() {
        return AesGcmParameters.b().b(12).c(16).d(16).e(AesGcmParameters.Variant.f38577b).a();
    }

    public static /* synthetic */ XAesGcmParameters f() {
        return XAesGcmParameters.b(XAesGcmParameters.Variant.f38682c, 12);
    }

    public static /* synthetic */ AesEaxParameters g() {
        return AesEaxParameters.b().b(16).c(16).d(16).e(AesEaxParameters.Variant.f38553b).a();
    }

    public static /* synthetic */ AesCtrHmacAeadParameters h() {
        return AesCtrHmacAeadParameters.b().b(16).d(32).f(16).e(16).c(AesCtrHmacAeadParameters.HashType.f38527d).g(AesCtrHmacAeadParameters.Variant.f38531b).a();
    }

    public static /* synthetic */ AesGcmParameters i() {
        return AesGcmParameters.b().b(12).c(32).d(16).e(AesGcmParameters.Variant.f38577b).a();
    }
}
