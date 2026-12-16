package com.bytedance.sdk.openadsdk.core.lej;

import android.view.View;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public class qgq implements PAGBannerAdWrapperListener {
    private final AtomicBoolean lej;
    private final AtomicBoolean nf;
    private final PAGBannerAdInteractionListener qam;

    public qgq(PAGBannerAdInteractionListener r3) {
        this.nf = new AtomicBoolean(false);
        this.lej = new AtomicBoolean(false);
        this.qam = r3;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
    public void onAdClicked() {
        PAGBannerAdInteractionListener r3 = this.qam;
        if (r3 == null) goto L6;
        r3.onAdClicked();
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
    public void onAdDismissed() {
        if (this.lej.compareAndSet(false, true) == false) goto L10;
        PAGBannerAdInteractionListener r3 = this.qam;
        if (r3 == null) goto L9;
        r3.onAdDismissed();
        return;
    L9:
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
    public void onAdShow(View r3, int r4) {
        if (this.nf.compareAndSet(false, true) == false) goto L10;
        PAGBannerAdInteractionListener r5 = this.qam;
        if (r5 == null) goto L9;
        r5.onAdShowed();
        return;
    L9:
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
    public void onRenderFail(View r3, String r4, int r5) {
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
    public void onRenderSuccess(View r3, float r4, float r5) {
    }
}
