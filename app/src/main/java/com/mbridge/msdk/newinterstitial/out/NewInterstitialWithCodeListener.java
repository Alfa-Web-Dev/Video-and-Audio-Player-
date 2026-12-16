package com.mbridge.msdk.newinterstitial.out;

import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.util.a;

/* JADX INFO: loaded from: classes5.dex */
public abstract class NewInterstitialWithCodeListener implements NewInterstitialListener {
    public NewInterstitialWithCodeListener() {
    }

    @Override // com.mbridge.msdk.newinterstitial.out.NewInterstitialListener
    public void onResourceLoadFail(MBridgeIds r3, String r4) {
        onResourceLoadFailWithCode(r3, a.a(3000, r4), r4);
    }

    public abstract void onResourceLoadFailWithCode(MBridgeIds r3, int r4, String r5);

    @Override // com.mbridge.msdk.newinterstitial.out.NewInterstitialListener
    public void onShowFail(MBridgeIds r3, String r4) {
        onShowFailWithCode(r3, a.b(3000, r4), r4);
    }

    public abstract void onShowFailWithCode(MBridgeIds r3, int r4, String r5);
}
