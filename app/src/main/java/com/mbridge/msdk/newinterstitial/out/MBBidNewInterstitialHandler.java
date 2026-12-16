package com.mbridge.msdk.newinterstitial.out;

import android.content.Context;
import com.mbridge.msdk.out.MBSupportMuteAdType;
import com.mbridge.msdk.out.strategy.base.BidAdHandler;
import com.mbridge.msdk.out.strategy.component.BidComponentStrategy;
import com.mbridge.msdk.out.strategy.legacy.interstitial.BidNewInterstitialStrategy;

/* JADX INFO: loaded from: classes5.dex */
public class MBBidNewInterstitialHandler extends BidAdHandler {
    public MBBidNewInterstitialHandler(Context r3, String r4, String r5) {
        super(r3, r4, r5);
    }

    @Override // com.mbridge.msdk.out.strategy.base.BaseAdHandler
    protected void initStrategy(String r3, String r4) {
        this.legacyBidVideoAdStrategy = new BidNewInterstitialStrategy(r4, r3);
        this.componentBidVideoAdStrategy = new BidComponentStrategy(r4, r3, MBSupportMuteAdType.INTERSTITIAL_VIDEO);
    }

    public MBBidNewInterstitialHandler(String r3, String r4) {
        super(r3, r4);
    }
}
