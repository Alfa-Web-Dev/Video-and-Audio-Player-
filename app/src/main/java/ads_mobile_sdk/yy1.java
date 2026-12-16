package ads_mobile_sdk;

import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class yy1 extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ dz1 f19545a;

    public yy1(dz1 r3) {
        this.f19545a = r3;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object r3) {
        MediationInterstitialAd r4 = (MediationInterstitialAd) r3;
        Intrinsics.h(r4, "mediationAd");
        dz1 r5 = this.f19545a;
        monitor-enter(r5);
        Intrinsics.h(r4, "<set-?>");     // Catch: Throwable -> L7
        r5.f3317d = r4;     // Catch: Throwable -> L7
        Unit r6 = Unit.f86163a;     // Catch: Throwable -> L7
        monitor-exit(r5);
        return r6;
    L7:
        th = move-exception;
        throw th;
    }
}
