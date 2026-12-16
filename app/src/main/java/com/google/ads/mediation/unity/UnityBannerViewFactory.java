package com.google.ads.mediation.unity;

import android.content.Context;
import com.unity3d.services.banners.BannerView;
import com.unity3d.services.banners.UnityBannerSize;

/* JADX INFO: loaded from: classes3.dex */
class UnityBannerViewFactory {
    UnityBannerViewFactory() {
    }

    UnityBannerViewWrapper a(Context r3, String r4, UnityBannerSize r5) {
        return new UnityBannerViewWrapper(new BannerView(r3, r4, r5));
    }
}
