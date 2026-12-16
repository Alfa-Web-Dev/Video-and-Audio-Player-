package ads_mobile_sdk;

import android.view.View;
import com.google.android.gms.ads.mediation.MediationAppOpenAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.rtb.RtbAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class xd3 extends mf1 implements gg {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RtbAdapter f18262b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f18263c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c52 f18264d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public MediationInterstitialAd f18265e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public MediationRewardedAd f18266f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public MediationAppOpenAd f18267g;

    public xd3(RtbAdapter r3) {
        Intrinsics.h(r3, "rtbAdapter");
        super(r3);
        this.f18262b = r3;
    }
}
