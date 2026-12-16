package com.mbridge.msdk.newinterstitial.out;

import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.RewardInfo;

/* JADX INFO: loaded from: classes5.dex */
public interface NewInterstitialListener {
    void onAdClicked(MBridgeIds r3);

    void onAdClose(MBridgeIds r3, RewardInfo r4);

    void onAdCloseWithNIReward(MBridgeIds r3, RewardInfo r4);

    void onAdShow(MBridgeIds r3);

    void onEndcardShow(MBridgeIds r3);

    void onLoadCampaignSuccess(MBridgeIds r3);

    void onResourceLoadFail(MBridgeIds r3, String r4);

    void onResourceLoadSuccess(MBridgeIds r3);

    void onShowFail(MBridgeIds r3, String r4);

    void onVideoComplete(MBridgeIds r3);
}
