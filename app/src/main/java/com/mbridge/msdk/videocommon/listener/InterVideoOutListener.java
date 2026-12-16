package com.mbridge.msdk.videocommon.listener;

import com.mbridge.msdk.foundation.same.report.metrics.c;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.RewardInfo;

/* JADX INFO: loaded from: classes5.dex */
public interface InterVideoOutListener {
    void onAdClose(MBridgeIds r3, RewardInfo r4);

    void onAdCloseWithIVReward(MBridgeIds r3, RewardInfo r4);

    void onAdShow(MBridgeIds r3);

    void onEndcardShow(MBridgeIds r3);

    void onLoadSuccess(MBridgeIds r3);

    void onShowFail(c r3, MBridgeIds r4, String r5);

    void onVideoAdClicked(boolean r3, MBridgeIds r4);

    void onVideoComplete(MBridgeIds r3);

    void onVideoLoadFail(MBridgeIds r3, String r4);

    void onVideoLoadSuccess(MBridgeIds r3);
}
