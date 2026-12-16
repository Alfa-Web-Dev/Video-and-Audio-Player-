package com.bytedance.sdk.openadsdk.component.reward;

import android.app.Activity;
import android.content.Context;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionListener;
import com.bytedance.sdk.openadsdk.utils.xb;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
class qgq extends PAGInterstitialAd {
    private final String lej;
    private com.bytedance.sdk.openadsdk.qam.lej.nf nf;
    private final com.bytedance.sdk.openadsdk.core.model.qam qam;
    private final mug sh;

    qgq(Context r4, com.bytedance.sdk.openadsdk.core.model.qam r5) {
        this.qam = r5;
        this.lej = xb.qam();
        this.sh = new mug(r4, r5, "fullscreen_interstitial_ad", new AnonymousClass1(this));
    }

    static /* synthetic */ String lej(qgq r3) {
        return r3.lej;
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.core.model.qam nf(qgq r3) {
        return r3.qam;
    }

    static /* synthetic */ mug qam(qgq r3) {
        return r3.sh;
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.qam.lej.nf sh(qgq r3) {
        return r3.nf;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Object getExtraInfo(String r3) {
        return this.sh.qam(r3);
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Map<String, Object> getMediaExtraInfo() {
        return this.sh.nf();
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double r3, String r4, String r5) {
        this.sh.qam(r3, r4, r5);
    }

    @Override // com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd
    public void setAdInteractionCallback(PAGInterstitialAdInteractionCallback r3) {
        this.nf = new com.bytedance.sdk.openadsdk.component.lej.qam(r3, this.qam);
    }

    @Override // com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd
    public void setAdInteractionListener(PAGInterstitialAdInteractionListener r3) {
        this.nf = new com.bytedance.sdk.openadsdk.component.lej.qam(r3, this.qam);
    }

    @Override // com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd
    public void show(Activity r3) {
        this.sh.qam(r3);
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double r3) {
        this.sh.qam(r3);
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.qam.lej.nf qam(qgq r3, com.bytedance.sdk.openadsdk.qam.lej.nf r4) {
        r3.nf = r4;
        return r4;
    }

    public void qam() {
        this.sh.qam();
    }
}
