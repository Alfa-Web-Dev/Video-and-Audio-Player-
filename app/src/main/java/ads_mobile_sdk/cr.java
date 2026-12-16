package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.Ad;
import com.google.android.libraries.ads.mobile.sdk.common.ResponseInfo;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class cr implements Ad {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final sk1 f2278a;

    public cr(sk1 r3) {
        Intrinsics.h(r3, "internalAd");
        this.f2278a = r3;
    }

    public sk1 a() {
        return this.f2278a;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.common.Ad
    public void destroy() {
        a().destroy();
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.common.Ad
    public final String getAdUnitId() {
        return a().getAdUnitId();
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.common.Ad
    public final ResponseInfo getResponseInfo() {
        return a().getResponseInfo();
    }
}
