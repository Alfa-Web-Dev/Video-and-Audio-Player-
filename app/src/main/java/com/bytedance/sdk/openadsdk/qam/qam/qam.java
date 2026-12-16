package com.bytedance.sdk.openadsdk.qam.qam;

import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.il;

/* JADX INFO: loaded from: classes3.dex */
public class qam implements PAGBannerAdLoadListener {
    private final PAGBannerAdLoadListener qam;

    public qam(PAGBannerAdLoadListener r3) {
        this.qam = r3;
    }

    static /* synthetic */ PAGBannerAdLoadListener qam(qam r3) {
        return r3.qam;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    public /* synthetic */ void onAdLoaded(PAGBannerAd r3) {
        qam(r3);
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.no
    public void onError(final int r3, final String r4) {
        if (this.qam != null) goto L5;
        return;
    L5:
        if (r4 != null) goto L8;
        r4 = "Unknown exception.";
    L8:
        il.qam(new AnonymousClass1(this, r3, r4));
    }

    public void qam(final PAGBannerAd r3) {
        if (this.qam != null) goto L5;
        return;
    L5:
        il.qam(new AnonymousClass2(this, r3));
    }
}
