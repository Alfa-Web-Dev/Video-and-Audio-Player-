package com.mbridge.msdk.newinterstitial.listener;

import com.mbridge.msdk.foundation.same.report.metrics.c;
import com.mbridge.msdk.newinterstitial.out.NewInterstitialListener;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.RewardInfo;
import com.mbridge.msdk.videocommon.listener.InterVideoOutListener;

/* JADX INFO: loaded from: classes5.dex */
public class a implements InterVideoOutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private NewInterstitialListener f55155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f55156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f55157c;

    public a(NewInterstitialListener r3) {
        this.f55155a = r3;
    }

    @Override // com.mbridge.msdk.videocommon.listener.InterVideoOutListener
    public void onAdClose(MBridgeIds r3, RewardInfo r4) {
        NewInterstitialListener r5 = this.f55155a;
        if (r5 == null) goto L6;
        r5.onAdClose(r3, r4);
        return;
    }

    @Override // com.mbridge.msdk.videocommon.listener.InterVideoOutListener
    public void onAdCloseWithIVReward(MBridgeIds r3, RewardInfo r4) {
        NewInterstitialListener r5 = this.f55155a;
        if (r5 == null) goto L6;
        r5.onAdCloseWithNIReward(r3, r4);
        return;
    }

    @Override // com.mbridge.msdk.videocommon.listener.InterVideoOutListener
    public void onAdShow(MBridgeIds r3) {
        NewInterstitialListener r4 = this.f55155a;
        if (r4 == null) goto L6;
        r4.onAdShow(r3);
        return;
    }

    @Override // com.mbridge.msdk.videocommon.listener.InterVideoOutListener
    public void onEndcardShow(MBridgeIds r3) {
        NewInterstitialListener r4 = this.f55155a;
        if (r4 == null) goto L6;
        r4.onEndcardShow(r3);
        return;
    }

    @Override // com.mbridge.msdk.videocommon.listener.InterVideoOutListener
    public void onLoadSuccess(MBridgeIds r3) {
        NewInterstitialListener r4 = this.f55155a;
        if (r4 == null) goto L6;
        r4.onLoadCampaignSuccess(r3);
        return;
    }

    @Override // com.mbridge.msdk.videocommon.listener.InterVideoOutListener
    public void onShowFail(c r3, MBridgeIds r4, String r5) {
        NewInterstitialListener r6 = this.f55155a;
        if (r6 == null) goto L6;
        r6.onShowFail(r4, r5);
        return;
    }

    @Override // com.mbridge.msdk.videocommon.listener.InterVideoOutListener
    public void onVideoAdClicked(boolean r3, MBridgeIds r4) {
        NewInterstitialListener r5 = this.f55155a;
        if (r5 == null) goto L6;
        r5.onAdClicked(r4);
        return;
    }

    @Override // com.mbridge.msdk.videocommon.listener.InterVideoOutListener
    public void onVideoComplete(MBridgeIds r3) {
        NewInterstitialListener r4 = this.f55155a;
        if (r4 == null) goto L6;
        r4.onVideoComplete(r3);
        return;
    }

    @Override // com.mbridge.msdk.videocommon.listener.InterVideoOutListener
    public void onVideoLoadFail(MBridgeIds r3, String r4) {
        NewInterstitialListener r5 = this.f55155a;
        if (r5 == null) goto L6;
        r5.onResourceLoadFail(r3, r4);
        return;
    }

    @Override // com.mbridge.msdk.videocommon.listener.InterVideoOutListener
    public void onVideoLoadSuccess(MBridgeIds r3) {
        NewInterstitialListener r4 = this.f55155a;
        if (r4 == null) goto L6;
        r4.onResourceLoadSuccess(r3);
        return;
    }

    public a(NewInterstitialListener r3, String r4, boolean r5) {
        this.f55155a = r3;
        this.f55156b = r4;
        this.f55157c = r5;
    }
}
