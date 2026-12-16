package com.mbridge.msdk.out;

/* JADX INFO: loaded from: classes5.dex */
public abstract class BannerAdWithCodeListener implements BannerAdListener {
    public BannerAdWithCodeListener() {
    }

    @Override // com.mbridge.msdk.out.BannerAdListener
    public void onLoadFailed(MBridgeIds r3, String r4) {
        onLoadFailedWithCode(r3, com.mbridge.msdk.util.a.a(2000, r4), r4);
    }

    public abstract void onLoadFailedWithCode(MBridgeIds r3, int r4, String r5);
}
