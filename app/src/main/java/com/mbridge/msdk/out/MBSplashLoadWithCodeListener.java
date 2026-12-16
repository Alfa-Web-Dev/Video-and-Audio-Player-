package com.mbridge.msdk.out;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MBSplashLoadWithCodeListener implements MBSplashLoadListener {
    public MBSplashLoadWithCodeListener() {
    }

    @Override // com.mbridge.msdk.out.MBSplashLoadListener
    public void onLoadFailed(MBridgeIds r3, String r4, int r5) {
        onLoadFailedWithCode(r3, com.mbridge.msdk.util.a.a(5000, r4), r4, r5);
    }

    public abstract void onLoadFailedWithCode(MBridgeIds r3, int r4, String r5, int r6);
}
