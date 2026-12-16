package ads_mobile_sdk;

import android.view.View;
import com.google.android.gms.ads.mediation.Adapter;
import com.google.android.gms.ads.mediation.MediationAppOpenAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class dz1 extends mf1 implements gg {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f3315b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c52 f3316c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public MediationInterstitialAd f3317d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public MediationRewardedAd f3318e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public MediationAppOpenAd f3319f;

    public dz1(Adapter r3) {
        Intrinsics.h(r3, "adapter");
        super(r3);
    }
}
