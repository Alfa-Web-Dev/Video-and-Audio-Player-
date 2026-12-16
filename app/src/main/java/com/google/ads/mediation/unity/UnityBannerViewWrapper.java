package com.google.ads.mediation.unity;

import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.services.banners.BannerView;

/* JADX INFO: loaded from: classes3.dex */
class UnityBannerViewWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BannerView f32693a;

    UnityBannerViewWrapper(BannerView r3) {
        this.f32693a = r3;
    }

    public BannerView a() {
        return this.f32693a;
    }

    public void b(UnityAdsLoadOptions r3) {
        this.f32693a.load(r3);
    }

    public void c(BannerView.IListener r3) {
        this.f32693a.setListener(r3);
    }
}
