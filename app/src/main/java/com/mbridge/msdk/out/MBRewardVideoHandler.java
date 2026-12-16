package com.mbridge.msdk.out;

import android.content.Context;
import com.mbridge.msdk.out.strategy.base.NonBidAdHandler;
import com.mbridge.msdk.out.strategy.component.ComponentStrategy;
import com.mbridge.msdk.out.strategy.legacy.reward.RewardVideoStrategy;

/* JADX INFO: loaded from: classes5.dex */
public class MBRewardVideoHandler extends NonBidAdHandler {
    private static final String TAG = "MBRewardVideoHandler";

    public MBRewardVideoHandler(Context r3, String r4, String r5) {
        super(r3, r4, r5);
    }

    @Override // com.mbridge.msdk.out.strategy.base.BaseAdHandler
    protected void initStrategy(String r3, String r4) {
        this.legacyVideoAdStrategy = new RewardVideoStrategy(r4, r3);
        this.componentAdStrategy = new ComponentStrategy(r4, r3, 94);
    }

    public MBRewardVideoHandler(String r3, String r4) {
        super(r3, r4);
    }
}
