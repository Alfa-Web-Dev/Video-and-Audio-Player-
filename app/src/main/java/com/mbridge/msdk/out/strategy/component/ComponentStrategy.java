package com.mbridge.msdk.out.strategy.component;

import android.app.Activity;
import com.facebook.AccessToken;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.out.strategy.IVideoAdStrategy;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class ComponentStrategy extends BaseComponentStrategy implements IVideoAdStrategy {
    public ComponentStrategy(String r3, String r4, int r5) {
        super(r3, r4, r5);
    }

    @Override // com.mbridge.msdk.out.strategy.IVideoAdStrategy
    public boolean isReady() {
        return isReadyWithSyncWait(false);
    L5:
        e = move-exception;
        q0.b("BaseComponentStrategy", "ComponentBidStrategy isBidReady error: " + e.getMessage(), e);
        return false;
    }

    @Override // com.mbridge.msdk.out.strategy.IVideoAdStrategy
    public void load() {
        HashMap r3 = new HashMap();
        r3.put("bid_token", "");
        r3.put("is_hb", 0);
        sendApiCallEvent(com.mbridge.msdk.config.component.common.util.c.a(), "c1", r3);
    }

    @Override // com.mbridge.msdk.out.strategy.IVideoAdStrategy, com.mbridge.msdk.out.strategy.IBaseVideoAdStrategy
    public void loadFormSelfFilling() {
    }

    @Override // com.mbridge.msdk.out.strategy.IVideoAdStrategy
    public void show() {
        HashMap r3 = new HashMap();
        r3.put(AccessToken.USER_ID_KEY, this.userId);
        r3.put("user_extra_data", this.extraData);
        r3.put("is_hb", 0);
        sendApiCallEvent(com.mbridge.msdk.config.component.common.util.c.a(), "c2", r3);
    }

    @Override // com.mbridge.msdk.out.strategy.IVideoAdStrategy
    public void show(Activity r3) {
        com.mbridge.msdk.foundation.controller.c.n().a(r3);
        show();
    }

    @Override // com.mbridge.msdk.out.strategy.IVideoAdStrategy
    public void show(String r3) {
        this.userId = r3;
        show();
    }

    @Override // com.mbridge.msdk.out.strategy.IVideoAdStrategy
    public void show(Activity r3, String r4) {
        this.userId = r4;
        com.mbridge.msdk.foundation.controller.c.n().a(r3);
        show();
    }

    @Override // com.mbridge.msdk.out.strategy.IVideoAdStrategy
    public void show(String r3, String r4) {
        this.userId = r3;
        this.extraData = r4;
        show();
    }

    @Override // com.mbridge.msdk.out.strategy.IVideoAdStrategy
    public void show(Activity r3, String r4, String r5) {
        this.userId = r4;
        this.extraData = r5;
        com.mbridge.msdk.foundation.controller.c.n().a(r3);
        show();
    }
}
