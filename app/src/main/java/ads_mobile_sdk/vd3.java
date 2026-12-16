package ads_mobile_sdk;

import com.google.android.gms.ads.mediation.MediationRewardedAd;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class vd3 extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ xd3 f16635a;

    public vd3(xd3 r3) {
        this.f16635a = r3;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object r3) {
        MediationRewardedAd r4 = (MediationRewardedAd) r3;
        Intrinsics.h(r4, "mediationAd");
        xd3 r5 = this.f16635a;
        r5.getClass();
        Intrinsics.h(r4, "<set-?>");
        r5.f18266f = r4;
        return Unit.f86163a;
    }
}
