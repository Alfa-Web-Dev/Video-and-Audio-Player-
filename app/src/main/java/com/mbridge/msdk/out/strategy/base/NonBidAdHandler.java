package com.mbridge.msdk.out.strategy.base;

import android.app.Activity;
import android.content.Context;
import com.mbridge.msdk.config.manager.a;
import com.mbridge.msdk.newinterstitial.out.NewInterstitialListener;
import com.mbridge.msdk.out.strategy.IVideoAdStrategy;
import com.mbridge.msdk.video.bt.module.orglistener.g;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public abstract class NonBidAdHandler extends BaseAdHandler {
    protected IVideoAdStrategy componentAdStrategy;
    protected IVideoAdStrategy legacyVideoAdStrategy;

    public NonBidAdHandler(Context r3, String r4, String r5) {
        super(r3, r4, r5);
    }

    public void clearVideoCache() {
        if (a.c().d() == false) goto L6;
        this.componentAdStrategy.clearVideoCache();
        return;
    L6:
        this.legacyVideoAdStrategy.clearVideoCache();
    }

    public String getCreativeIdWithUnitId() {
        if (a.c().d() == false) goto L7;
        return this.componentAdStrategy.getCreativeIdWithUnitId();
    L7:
        return this.legacyVideoAdStrategy.getCreativeIdWithUnitId();
    }

    public String getRequestId() {
        if (a.c().d() == false) goto L7;
        return this.componentAdStrategy.getRequestId();
    L7:
        return this.legacyVideoAdStrategy.getRequestId();
    }

    public boolean isReady() {
        if (a.c().d() == false) goto L7;
        return this.componentAdStrategy.isReady();
    L7:
        return this.legacyVideoAdStrategy.isReady();
    }

    public void load() {
        if (a.c().d() == false) goto L6;
        this.componentAdStrategy.load();
        return;
    L6:
        this.legacyVideoAdStrategy.load();
    }

    public void loadFormSelfFilling() {
        if (a.c().d() == false) goto L6;
        this.componentAdStrategy.loadFormSelfFilling();
        return;
    L6:
        this.legacyVideoAdStrategy.loadFormSelfFilling();
    }

    public void playVideoMute(int r3) {
        if (a.c().d() == false) goto L6;
        this.componentAdStrategy.playVideoMute(r3);
        return;
    L6:
        this.legacyVideoAdStrategy.playVideoMute(r3);
    }

    public void setAlertDialogText(String r3, String r4, String r5, String r6) {
        if (a.c().d() == false) goto L6;
        this.componentAdStrategy.setAlertDialogText(r3, r4, r5, r6);
        return;
    L6:
        this.legacyVideoAdStrategy.setAlertDialogText(r3, r4, r5, r6);
    }

    @Override // com.mbridge.msdk.out.BaseExtraInterfaceForHandler
    public void setExtraInfo(JSONObject r3) {
        if (a.c().d() == false) goto L6;
        this.componentAdStrategy.setExtraInfo(r3);
        return;
    L6:
        this.legacyVideoAdStrategy.setExtraInfo(r3);
    }

    public void setIVRewardEnable(int r3, int r4) {
        if (a.c().d() == false) goto L6;
        this.componentAdStrategy.setIVRewardEnable(r3, r4);
        return;
    L6:
        this.legacyVideoAdStrategy.setIVRewardEnable(r3, r4);
    }

    public void setInterstitialVideoListener(NewInterstitialListener r3) {
        if (a.c().d() == false) goto L6;
        this.componentAdStrategy.setInterstitialVideoListener(r3);
        return;
    L6:
        this.legacyVideoAdStrategy.setInterstitialVideoListener(r3);
    }

    public void setRewardPlus(boolean r3) {
        if (a.c().d() == false) goto L6;
        this.componentAdStrategy.setRewardPlus(r3);
        return;
    L6:
        this.legacyVideoAdStrategy.setRewardPlus(r3);
    }

    public void setRewardVideoListener(g r3) {
        if (a.c().d() == false) goto L6;
        this.componentAdStrategy.setRewardVideoListener(r3);
        return;
    L6:
        this.legacyVideoAdStrategy.setRewardVideoListener(r3);
    }

    public void show() {
        if (a.c().d() == false) goto L6;
        this.componentAdStrategy.show();
        return;
    L6:
        this.legacyVideoAdStrategy.show();
    }

    public NonBidAdHandler(String r3, String r4) {
        super(r3, r4);
    }

    public void setIVRewardEnable(int r3, double r4) {
        if (a.c().d() == false) goto L6;
        this.componentAdStrategy.setIVRewardEnable(r3, r4);
        return;
    L6:
        this.legacyVideoAdStrategy.setIVRewardEnable(r3, r4);
    }

    public void show(Activity r3) {
        if (a.c().d() == false) goto L6;
        this.componentAdStrategy.show(r3);
        return;
    L6:
        this.legacyVideoAdStrategy.show(r3);
    }

    public void show(String r3) {
        if (a.c().d() == false) goto L6;
        this.componentAdStrategy.show(r3);
        return;
    L6:
        this.legacyVideoAdStrategy.show(r3);
    }

    public void show(String r3, String r4) {
        if (a.c().d() == false) goto L6;
        this.componentAdStrategy.show(r3, r4);
        return;
    L6:
        this.legacyVideoAdStrategy.show(r3, r4);
    }

    public void show(Activity r3, String r4) {
        if (a.c().d() == false) goto L6;
        this.componentAdStrategy.show(r3, r4);
        return;
    L6:
        this.legacyVideoAdStrategy.show(r3, r4);
    }

    public void show(Activity r3, String r4, String r5) {
        if (a.c().d() == false) goto L6;
        this.componentAdStrategy.show(r3, r4, r5);
        return;
    L6:
        this.legacyVideoAdStrategy.show(r3, r4, r5);
    }
}
