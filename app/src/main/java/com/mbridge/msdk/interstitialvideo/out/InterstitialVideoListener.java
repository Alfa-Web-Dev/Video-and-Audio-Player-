package com.mbridge.msdk.interstitialvideo.out;

import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.RewardInfo;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public interface InterstitialVideoListener {
    void onAdClose(MBridgeIds r3, RewardInfo r4);

    void onAdCloseWithIVReward(MBridgeIds r3, RewardInfo r4);

    void onAdShow(MBridgeIds r3);

    void onEndcardShow(MBridgeIds r3);

    void onLoadSuccess(MBridgeIds r3);

    void onShowFail(MBridgeIds r3, String r4);

    void onVideoAdClicked(MBridgeIds r3);

    void onVideoComplete(MBridgeIds r3);

    void onVideoLoadFail(MBridgeIds r3, String r4);

    void onVideoLoadSuccess(MBridgeIds r3);
}
