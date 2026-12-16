package com.mbridge.msdk.out.strategy.component;

import android.app.Activity;
import com.facebook.AccessToken;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.out.strategy.IBidVideoAdStrategy;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class BidComponentStrategy extends BaseComponentStrategy implements IBidVideoAdStrategy {
    public BidComponentStrategy(String r3, String r4, int r5) {
        super(r3, r4, r5);
    }

    @Override // com.mbridge.msdk.out.strategy.IBidVideoAdStrategy
    public boolean isBidReady() {
        return isReadyWithSyncWait(true);
    L5:
        e = move-exception;
        q0.b("BaseComponentStrategy", "ComponentBidStrategy isBidReady error: " + e.getMessage(), e);
        return false;
    }

    @Override // com.mbridge.msdk.out.strategy.IBaseVideoAdStrategy
    public void loadFormSelfFilling() {
    }

    @Override // com.mbridge.msdk.out.strategy.IBidVideoAdStrategy
    public void loadFromBid(String r3) {
        this.bidToken = r3;     // Catch: Exception -> L4
        HashMap r4 = new HashMap();     // Catch: Exception -> L4
        r4.put("bid_token", r3);     // Catch: Exception -> L4
        r4.put("is_hb", 1);     // Catch: Exception -> L4
        sendApiCallEvent(com.mbridge.msdk.config.component.common.util.c.a(), "c1", r4);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        q0.b("BaseComponentStrategy", "ComponentBidStrategy loadFromBid error: " + e.getMessage(), e);
    }

    @Override // com.mbridge.msdk.out.strategy.IBidVideoAdStrategy
    public void showFromBid() {
        HashMap r3 = new HashMap();     // Catch: Exception -> L4
        r3.put(AccessToken.USER_ID_KEY, this.userId);     // Catch: Exception -> L4
        r3.put("user_extra_data", this.extraData);     // Catch: Exception -> L4
        r3.put("bid_token", this.bidToken);     // Catch: Exception -> L4
        r3.put("is_hb", 1);     // Catch: Exception -> L4
        sendApiCallEvent(com.mbridge.msdk.config.component.common.util.c.a(), "c2", r3);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        q0.b("BaseComponentStrategy", "ComponentBidStrategy showFromBid error: " + e.getMessage(), e);
    }

    @Override // com.mbridge.msdk.out.strategy.IBidVideoAdStrategy
    public void showFromBid(Activity r3) {
        com.mbridge.msdk.foundation.controller.c.n().a(r3);
        showFromBid();
    }

    @Override // com.mbridge.msdk.out.strategy.IBidVideoAdStrategy
    public void showFromBid(String r3) {
        this.userId = r3;
        showFromBid();
    }

    @Override // com.mbridge.msdk.out.strategy.IBidVideoAdStrategy
    public void showFromBid(String r3, String r4) {
        this.userId = r3;
        this.extraData = r4;
        showFromBid();
    }

    @Override // com.mbridge.msdk.out.strategy.IBidVideoAdStrategy
    public void showFromBid(Activity r3, String r4) {
        this.userId = r4;
        com.mbridge.msdk.foundation.controller.c.n().a(r3);
        showFromBid();
    }

    @Override // com.mbridge.msdk.out.strategy.IBidVideoAdStrategy
    public void showFromBid(Activity r3, String r4, String r5) {
        this.userId = r4;
        this.extraData = r5;
        com.mbridge.msdk.foundation.controller.c.n().a(r3);
        showFromBid();
    }
}
