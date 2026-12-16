package com.google.crypto.tink.streamingaead;

import com.google.crypto.tink.internal.TinkBugException;

/* JADX INFO: loaded from: classes4.dex */
public final class PredefinedStreamingAeadParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AesCtrHmacStreamingParameters f41336a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AesCtrHmacStreamingParameters f41337b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AesCtrHmacStreamingParameters f41338c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AesCtrHmacStreamingParameters f41339d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AesGcmHkdfStreamingParameters f41340e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final AesGcmHkdfStreamingParameters f41341f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final AesGcmHkdfStreamingParameters f41342g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final AesGcmHkdfStreamingParameters f41343h = null;

    static {
        f41336a = (AesCtrHmacStreamingParameters) TinkBugException.a(new h());
        f41337b = (AesCtrHmacStreamingParameters) TinkBugException.a(new i());
        f41338c = (AesCtrHmacStreamingParameters) TinkBugException.a(new j());
        f41339d = (AesCtrHmacStreamingParameters) TinkBugException.a(new k());
        f41340e = (AesGcmHkdfStreamingParameters) TinkBugException.a(new l());
        f41341f = (AesGcmHkdfStreamingParameters) TinkBugException.a(new m());
        f41342g = (AesGcmHkdfStreamingParameters) TinkBugException.a(new n());
        f41343h = (AesGcmHkdfStreamingParameters) TinkBugException.a(new o());
    }

    public static /* synthetic */ AesGcmHkdfStreamingParameters a() {
        return AesGcmHkdfStreamingParameters.b().e(16).c(16).d(AesGcmHkdfStreamingParameters.HashType.f41333c).b(1048576).a();
    }

    public static /* synthetic */ AesGcmHkdfStreamingParameters b() {
        return AesGcmHkdfStreamingParameters.b().e(32).c(32).d(AesGcmHkdfStreamingParameters.HashType.f41333c).b(4096).a();
    }

    public static /* synthetic */ AesGcmHkdfStreamingParameters c() {
        return AesGcmHkdfStreamingParameters.b().e(16).c(16).d(AesGcmHkdfStreamingParameters.HashType.f41333c).b(4096).a();
    }

    public static /* synthetic */ AesCtrHmacStreamingParameters d() {
        AesCtrHmacStreamingParameters.Builder r3 = AesCtrHmacStreamingParameters.b().g(16).c(16);
        AesCtrHmacStreamingParameters.HashType r4 = AesCtrHmacStreamingParameters.HashType.f41315c;
        return r3.d(r4).e(r4).f(32).b(4096).a();
    }

    public static /* synthetic */ AesCtrHmacStreamingParameters e() {
        AesCtrHmacStreamingParameters.Builder r3 = AesCtrHmacStreamingParameters.b().g(16).c(16);
        AesCtrHmacStreamingParameters.HashType r4 = AesCtrHmacStreamingParameters.HashType.f41315c;
        return r3.d(r4).e(r4).f(32).b(1048576).a();
    }

    public static /* synthetic */ AesGcmHkdfStreamingParameters f() {
        return AesGcmHkdfStreamingParameters.b().e(32).c(32).d(AesGcmHkdfStreamingParameters.HashType.f41333c).b(1048576).a();
    }

    public static /* synthetic */ AesCtrHmacStreamingParameters g() {
        AesCtrHmacStreamingParameters.Builder r3 = AesCtrHmacStreamingParameters.b().g(32).c(32);
        AesCtrHmacStreamingParameters.HashType r4 = AesCtrHmacStreamingParameters.HashType.f41315c;
        return r3.d(r4).e(r4).f(32).b(1048576).a();
    }

    public static /* synthetic */ AesCtrHmacStreamingParameters h() {
        AesCtrHmacStreamingParameters.Builder r3 = AesCtrHmacStreamingParameters.b().g(32).c(32);
        AesCtrHmacStreamingParameters.HashType r4 = AesCtrHmacStreamingParameters.HashType.f41315c;
        return r3.d(r4).e(r4).f(32).b(4096).a();
    }
}
