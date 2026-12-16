package com.mbridge.msdk.newinterstitial.out;

import android.content.Context;
import com.mbridge.msdk.out.MBSupportMuteAdType;
import com.mbridge.msdk.out.strategy.base.NonBidAdHandler;
import com.mbridge.msdk.out.strategy.component.ComponentStrategy;
import com.mbridge.msdk.out.strategy.legacy.interstitial.NewInterstitialStrategy;

/* JADX INFO: loaded from: classes5.dex */
public class MBNewInterstitialHandler extends NonBidAdHandler {
    public MBNewInterstitialHandler(Context r3, String r4, String r5) {
        super(r3, r4, r5);
    }

    @Override // com.mbridge.msdk.out.strategy.base.BaseAdHandler
    protected void initStrategy(String r3, String r4) {
        this.legacyVideoAdStrategy = new NewInterstitialStrategy(r4, r3);
        this.componentAdStrategy = new ComponentStrategy(r4, r3, MBSupportMuteAdType.INTERSTITIAL_VIDEO);
    }

    public MBNewInterstitialHandler(String r3, String r4) {
        super(r3, r4);
    }
}
