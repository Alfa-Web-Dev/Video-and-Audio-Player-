package com.mbridge.msdk.out;

import android.content.Context;
import com.mbridge.msdk.out.strategy.base.BidAdHandler;
import com.mbridge.msdk.out.strategy.component.BidComponentStrategy;
import com.mbridge.msdk.out.strategy.legacy.reward.BidRewardVideoStrategy;

/* JADX INFO: loaded from: classes5.dex */
public class MBBidRewardVideoHandler extends BidAdHandler {
    private static final String TAG = "MBBidRewardVideoHandler";

    public MBBidRewardVideoHandler(Context r3, String r4, String r5) {
        super(r3, r4, r5);
    }

    @Override // com.mbridge.msdk.out.strategy.base.BaseAdHandler
    protected void initStrategy(String r3, String r4) {
        this.legacyBidVideoAdStrategy = new BidRewardVideoStrategy(r4, r3);
        this.componentBidVideoAdStrategy = new BidComponentStrategy(r4, r3, 94);
    }

    public MBBidRewardVideoHandler(String r3, String r4) {
        super(r3, r4);
    }
}
