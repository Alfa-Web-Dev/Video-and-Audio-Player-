package com.bytedance.sdk.openadsdk.component.reward;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener;
import com.bytedance.sdk.openadsdk.utils.xb;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
class nih extends PAGRewardedAd {
    private final mug jdl;
    private com.bytedance.sdk.openadsdk.qam.jdl.qam lej;
    private final AdSlot nf;
    private final com.bytedance.sdk.openadsdk.core.model.qam qam;
    private final String sh;

    nih(Context r3, com.bytedance.sdk.openadsdk.core.model.qam r4, AdSlot r5) {
        this.qam = r4;
        this.nf = r5;
        this.sh = xb.qam();
        this.jdl = new mug(r3, r4, "rewarded_video", new AnonymousClass1(this));
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.qam.jdl.qam jdl(nih r3) {
        return r3.lej;
    }

    static /* synthetic */ String lej(nih r3) {
        return r3.sh;
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.core.model.qam nf(nih r3) {
        return r3.qam;
    }

    static /* synthetic */ mug qam(nih r3) {
        return r3.jdl;
    }

    static /* synthetic */ AdSlot sh(nih r3) {
        return r3.nf;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Object getExtraInfo(String r3) {
        return this.jdl.qam(r3);
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Map<String, Object> getMediaExtraInfo() {
        return this.jdl.nf();
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double r3, String r4, String r5) {
        this.jdl.qam(r3, r4, r5);
    }

    @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd
    public void setAdInteractionCallback(PAGRewardedAdInteractionCallback r3) {
        this.lej = new dvi(r3, this.qam);
    }

    @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd
    public void setAdInteractionListener(PAGRewardedAdInteractionListener r3) {
        this.lej = new dvi(r3, this.qam);
    }

    @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd
    public void show(@Nullable Activity r3) {
        this.jdl.qam(r3);
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double r3) {
        this.jdl.qam(r3);
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.qam.jdl.qam qam(nih r3, com.bytedance.sdk.openadsdk.qam.jdl.qam r4) {
        r3.lej = r4;
        return r4;
    }

    public void qam() {
        this.jdl.qam();
    }
}
