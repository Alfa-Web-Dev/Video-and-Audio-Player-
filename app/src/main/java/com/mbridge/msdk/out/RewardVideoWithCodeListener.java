package com.mbridge.msdk.out;

/* JADX INFO: loaded from: classes5.dex */
public abstract class RewardVideoWithCodeListener implements RewardVideoListener {
    public RewardVideoWithCodeListener() {
    }

    @Override // com.mbridge.msdk.out.RewardVideoListener, com.mbridge.msdk.video.bt.module.orglistener.g
    public void onShowFail(MBridgeIds r3, String r4) {
        onShowFailWithCode(r3, com.mbridge.msdk.util.a.b(3000, r4), r4);
    }

    public abstract void onShowFailWithCode(MBridgeIds r3, int r4, String r5);

    @Override // com.mbridge.msdk.out.RewardVideoListener, com.mbridge.msdk.video.bt.module.orglistener.g
    public void onVideoLoadFail(MBridgeIds r3, String r4) {
        onVideoLoadFailWithCode(r3, com.mbridge.msdk.util.a.a(3000, r4), r4);
    }

    public abstract void onVideoLoadFailWithCode(MBridgeIds r3, int r4, String r5);
}
