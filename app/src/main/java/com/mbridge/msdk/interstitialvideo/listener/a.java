package com.mbridge.msdk.interstitialvideo.listener;

import com.mbridge.msdk.foundation.same.report.metrics.c;
import com.mbridge.msdk.interstitialvideo.out.InterstitialVideoListener;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.RewardInfo;
import com.mbridge.msdk.videocommon.listener.InterVideoOutListener;

/* JADX INFO: loaded from: classes5.dex */
public class a implements InterVideoOutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private InterstitialVideoListener f54416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f54417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f54418c;

    public a(InterstitialVideoListener r3) {
        this.f54416a = r3;
    }

    @Override // com.mbridge.msdk.videocommon.listener.InterVideoOutListener
    public void onAdClose(MBridgeIds r3, RewardInfo r4) {
        InterstitialVideoListener r5 = this.f54416a;
        if (r5 == null) goto L6;
        r5.onAdClose(r3, r4);
        return;
    }

    @Override // com.mbridge.msdk.videocommon.listener.InterVideoOutListener
    public void onAdCloseWithIVReward(MBridgeIds r3, RewardInfo r4) {
        InterstitialVideoListener r5 = this.f54416a;
        if (r5 == null) goto L6;
        r5.onAdCloseWithIVReward(r3, r4);
        return;
    }

    @Override // com.mbridge.msdk.videocommon.listener.InterVideoOutListener
    public void onAdShow(MBridgeIds r3) {
        InterstitialVideoListener r4 = this.f54416a;
        if (r4 == null) goto L6;
        r4.onAdShow(r3);
        return;
    }

    @Override // com.mbridge.msdk.videocommon.listener.InterVideoOutListener
    public void onEndcardShow(MBridgeIds r3) {
        InterstitialVideoListener r4 = this.f54416a;
        if (r4 == null) goto L6;
        r4.onEndcardShow(r3);
        return;
    }

    @Override // com.mbridge.msdk.videocommon.listener.InterVideoOutListener
    public void onLoadSuccess(MBridgeIds r3) {
        InterstitialVideoListener r4 = this.f54416a;
        if (r4 == null) goto L6;
        r4.onLoadSuccess(r3);
        return;
    }

    @Override // com.mbridge.msdk.videocommon.listener.InterVideoOutListener
    public void onShowFail(c r3, MBridgeIds r4, String r5) {
        InterstitialVideoListener r6 = this.f54416a;
        if (r6 == null) goto L6;
        r6.onShowFail(r4, r5);
        return;
    }

    @Override // com.mbridge.msdk.videocommon.listener.InterVideoOutListener
    public void onVideoAdClicked(boolean r3, MBridgeIds r4) {
        InterstitialVideoListener r5 = this.f54416a;
        if (r5 == null) goto L6;
        r5.onVideoAdClicked(r4);
        return;
    }

    @Override // com.mbridge.msdk.videocommon.listener.InterVideoOutListener
    public void onVideoComplete(MBridgeIds r3) {
        InterstitialVideoListener r4 = this.f54416a;
        if (r4 == null) goto L6;
        r4.onVideoComplete(r3);
        return;
    }

    @Override // com.mbridge.msdk.videocommon.listener.InterVideoOutListener
    public void onVideoLoadFail(MBridgeIds r3, String r4) {
        InterstitialVideoListener r5 = this.f54416a;
        if (r5 == null) goto L6;
        r5.onVideoLoadFail(r3, r4);
        return;
    }

    @Override // com.mbridge.msdk.videocommon.listener.InterVideoOutListener
    public void onVideoLoadSuccess(MBridgeIds r3) {
        InterstitialVideoListener r4 = this.f54416a;
        if (r4 == null) goto L6;
        r4.onVideoLoadSuccess(r3);
        return;
    }

    public a(InterstitialVideoListener r3, String r4, boolean r5) {
        this.f54416a = r3;
        this.f54417b = r4;
        this.f54418c = r5;
    }
}
