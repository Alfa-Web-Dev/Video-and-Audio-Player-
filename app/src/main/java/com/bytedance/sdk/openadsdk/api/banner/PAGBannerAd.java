package com.bytedance.sdk.openadsdk.api.banner;

import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.api.PAGClientBidding;
import com.bytedance.sdk.openadsdk.api.PangleAd;
import com.bytedance.sdk.openadsdk.api.factory.ISDKTypeFactory;
import com.bytedance.sdk.openadsdk.common.wc;

/* JADX INFO: loaded from: classes3.dex */
public abstract class PAGBannerAd implements PAGClientBidding, PangleAd {
    public PAGBannerAd() {
    }

    public static void loadAd(@NonNull String r3, @NonNull PAGBannerRequest r4, @NonNull PAGBannerAdLoadListener r5) {
        ISDKTypeFactory r6 = wc.qam(r5);
        if (r6 == null) goto L6;
        r6.createADTypeLoaderFactory(r3).createBannerAdLoader().loadAd(r3, r4, r5);
        return;
    }

    public abstract void destroy();

    public abstract PAGBannerSize getBannerSize();

    public abstract View getBannerView();

    public abstract void setAdInteractionCallback(PAGBannerAdInteractionCallback r3);

    public abstract void setAdInteractionListener(PAGBannerAdInteractionListener r3);

    public static void loadAd(@NonNull String r3, @NonNull PAGBannerRequest r4, @NonNull final PAGBannerAdLoadCallback r5) {
        loadAd(r3, r4, new AnonymousClass1(r5));
    }
}
