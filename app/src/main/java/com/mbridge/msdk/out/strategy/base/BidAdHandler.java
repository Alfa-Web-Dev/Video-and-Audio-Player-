package com.mbridge.msdk.out.strategy.base;

import android.app.Activity;
import android.content.Context;
import com.mbridge.msdk.config.manager.a;
import com.mbridge.msdk.newinterstitial.out.NewInterstitialListener;
import com.mbridge.msdk.out.strategy.IBidVideoAdStrategy;
import com.mbridge.msdk.video.bt.module.orglistener.g;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public abstract class BidAdHandler extends BaseAdHandler {
    protected IBidVideoAdStrategy componentBidVideoAdStrategy;
    protected IBidVideoAdStrategy legacyBidVideoAdStrategy;

    public BidAdHandler(String r3, String r4) {
        super(r3, r4);
    }

    public void clearVideoCache() {
        if (a.c().d() == false) goto L6;
        this.componentBidVideoAdStrategy.clearVideoCache();
        return;
    L6:
        this.legacyBidVideoAdStrategy.clearVideoCache();
    }

    public String getCreativeIdWithUnitId() {
        if (a.c().d() == false) goto L7;
        return this.componentBidVideoAdStrategy.getCreativeIdWithUnitId();
    L7:
        return this.legacyBidVideoAdStrategy.getCreativeIdWithUnitId();
    }

    public String getRequestId() {
        if (a.c().d() == false) goto L7;
        return this.componentBidVideoAdStrategy.getRequestId();
    L7:
        return this.legacyBidVideoAdStrategy.getRequestId();
    }

    public boolean isBidReady() {
        if (a.c().d() == false) goto L7;
        return this.componentBidVideoAdStrategy.isBidReady();
    L7:
        return this.legacyBidVideoAdStrategy.isBidReady();
    }

    public void loadFromBid(String r3) {
        if (a.c().d() == false) goto L6;
        this.componentBidVideoAdStrategy.loadFromBid(r3);
        return;
    L6:
        this.legacyBidVideoAdStrategy.loadFromBid(r3);
    }

    public void playVideoMute(int r3) {
        if (a.c().d() == false) goto L6;
        this.componentBidVideoAdStrategy.playVideoMute(r3);
        return;
    L6:
        this.legacyBidVideoAdStrategy.playVideoMute(r3);
    }

    public void setAlertDialogText(String r3, String r4, String r5, String r6) {
        if (a.c().d() == false) goto L6;
        this.componentBidVideoAdStrategy.setAlertDialogText(r3, r4, r5, r6);
        return;
    L6:
        this.legacyBidVideoAdStrategy.setAlertDialogText(r3, r4, r5, r6);
    }

    @Override // com.mbridge.msdk.out.BaseExtraInterfaceForHandler
    public void setExtraInfo(JSONObject r3) {
        if (a.c().d() == false) goto L6;
        this.componentBidVideoAdStrategy.setExtraInfo(r3);
        return;
    L6:
        this.legacyBidVideoAdStrategy.setExtraInfo(r3);
    }

    public void setIVRewardEnable(int r3, int r4) {
        if (a.c().d() == false) goto L6;
        this.componentBidVideoAdStrategy.setIVRewardEnable(r3, r4);
        return;
    L6:
        this.legacyBidVideoAdStrategy.setIVRewardEnable(r3, r4);
    }

    public void setInterstitialVideoListener(NewInterstitialListener r3) {
        if (a.c().d() == false) goto L6;
        this.componentBidVideoAdStrategy.setInterstitialVideoListener(r3);
        return;
    L6:
        this.legacyBidVideoAdStrategy.setInterstitialVideoListener(r3);
    }

    public void setRewardPlus(boolean r3) {
        if (a.c().d() == false) goto L6;
        this.componentBidVideoAdStrategy.setRewardPlus(r3);
        return;
    L6:
        this.legacyBidVideoAdStrategy.setRewardPlus(r3);
    }

    public void setRewardVideoListener(g r3) {
        if (a.c().d() == false) goto L6;
        this.componentBidVideoAdStrategy.setRewardVideoListener(r3);
        return;
    L6:
        this.legacyBidVideoAdStrategy.setRewardVideoListener(r3);
    }

    public void showFromBid() {
        if (a.c().d() == false) goto L6;
        this.componentBidVideoAdStrategy.showFromBid();
        return;
    L6:
        this.legacyBidVideoAdStrategy.showFromBid();
    }

    public BidAdHandler(Context r3, String r4, String r5) {
        super(r3, r4, r5);
    }

    public void setIVRewardEnable(int r3, double r4) {
        if (a.c().d() == false) goto L6;
        this.componentBidVideoAdStrategy.setIVRewardEnable(r3, r4);
        return;
    L6:
        this.legacyBidVideoAdStrategy.setIVRewardEnable(r3, r4);
    }

    public void showFromBid(Activity r3) {
        if (a.c().d() == false) goto L6;
        this.componentBidVideoAdStrategy.showFromBid(r3);
        return;
    L6:
        this.legacyBidVideoAdStrategy.showFromBid(r3);
    }

    public void showFromBid(String r3) {
        if (a.c().d() == false) goto L6;
        this.componentBidVideoAdStrategy.showFromBid(r3);
        return;
    L6:
        this.legacyBidVideoAdStrategy.showFromBid(r3);
    }

    public void showFromBid(String r3, String r4) {
        if (a.c().d() == false) goto L6;
        this.componentBidVideoAdStrategy.showFromBid(r3, r4);
        return;
    L6:
        this.legacyBidVideoAdStrategy.showFromBid(r3, r4);
    }

    public void showFromBid(Activity r3, String r4) {
        if (a.c().d() == false) goto L6;
        this.componentBidVideoAdStrategy.showFromBid(r3, r4);
        return;
    L6:
        this.legacyBidVideoAdStrategy.showFromBid(r3, r4);
    }

    public void showFromBid(Activity r3, String r4, String r5) {
        if (a.c().d() == false) goto L6;
        this.componentBidVideoAdStrategy.showFromBid(r3, r4, r5);
        return;
    L6:
        this.legacyBidVideoAdStrategy.showFromBid(r3, r4, r5);
    }
}
