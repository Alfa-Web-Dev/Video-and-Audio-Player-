package com.mbridge.msdk.out.strategy.legacy.interstitial;

import android.app.Activity;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.same.report.metrics.d;
import com.mbridge.msdk.foundation.same.report.metrics.e;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.v0;
import com.mbridge.msdk.newinterstitial.out.NewInterstitialListener;
import com.mbridge.msdk.newreward.function.common.MBridgeGlobalCommon;
import com.mbridge.msdk.out.MBSupportMuteAdType;
import com.mbridge.msdk.out.strategy.IBidVideoAdStrategy;
import com.mbridge.msdk.reward.controller.a;
import com.mbridge.msdk.video.bt.module.orglistener.g;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class BidNewInterstitialStrategy implements IBidVideoAdStrategy {
    private static final String TAG = "BidNewInterstitialStrategy";
    private String cancelText;
    private String confirmContent;
    private String confirmText;
    private String confirmTitle;
    private a controller;
    private boolean isConfigAlertDialogTextController;
    private boolean isSetIVRewardEnable;
    private boolean isSetListenerController;
    private int isSilent;
    private NewInterstitialListener listener;
    private int modeType;
    private String placementId;
    private String unitId;
    private int value;
    private int valueType;

    public BidNewInterstitialStrategy(String r3, String r4) {
        this.isSilent = 2;
        this.isSetListenerController = false;
        this.isConfigAlertDialogTextController = false;
        this.isSetIVRewardEnable = false;
        initData(r3, r4);
    }

    private void checkAndCreateController() {
        if (this.controller != null) goto L6;
        initMBBidRewardVideoHandler(this.placementId, this.unitId);
    L6:
        if (this.isSetListenerController == false) goto L12;
        a r3 = this.controller;
        if (r3 == null) goto L10;
        r3.a(new com.mbridge.msdk.newinterstitial.listener.a(this.listener, this.unitId, true));
    L10:
        this.isSetListenerController = false;
    L12:
        if (this.isConfigAlertDialogTextController == false) goto L18;
        a r4 = this.controller;
        if (r4 == null) goto L16;
        r4.a(this.confirmTitle, this.confirmContent, this.confirmText, this.cancelText);
    L16:
        this.isConfigAlertDialogTextController = false;
    L18:
        if (this.isSetIVRewardEnable == false) goto L23;
        a r5 = this.controller;
        if (r5 == null) goto L24;
        r5.a(this.modeType, this.valueType, this.value);
        this.isSetIVRewardEnable = false;
        return;
    L24:
        return;
    }

    private void initData(String r3, String r4) {
        String r5 = v0.e(r4);
        if (TextUtils.isEmpty(r5) == true) goto L5;
        v0.d(r4, r5);
    L5:
        this.placementId = r3;
        this.unitId = r4;
        checkAndCreateController();
    }

    private void initMBBidRewardVideoHandler(String r3, String r4) {
    L6:
        th = move-exception;
        q0.b(TAG, th.getMessage(), th);
        return;
    L3:
        if (this.controller != null) goto L8;
        a r5 = new a();     // Catch: Throwable -> L6
        this.controller = r5;     // Catch: Throwable -> L6
        r5.d(true);     // Catch: Throwable -> L6
        this.controller.e(true);     // Catch: Throwable -> L6
        this.controller.c(r3, r4);     // Catch: Throwable -> L6
        return;
    }

    private void setIVRewardEnableToController() {
        a r3 = this.controller;
        if (r3 == null) goto L6;
        r3.a(this.modeType, this.valueType, this.value);
        return;
    }

    @Override // com.mbridge.msdk.out.strategy.IBidVideoAdStrategy
    public void clearBitmapCache() {
    }

    @Override // com.mbridge.msdk.out.strategy.IBaseVideoAdStrategy
    public void clearVideoCache() {
        a r3 = this.controller;     // Catch: Exception -> L6
        if (r3 == null) goto L8;
        r3.e();     // Catch: Exception -> L6
        return;
    L8:
        return;
    L6:
        e = move-exception;
        e.printStackTrace();
    }

    @Override // com.mbridge.msdk.out.strategy.IBaseVideoAdStrategy
    public String getCreativeIdWithUnitId() {
        a r3 = this.controller;
        if (r3 != null) goto L5;
        return "";
    L5:
        return r3.j();
    }

    @Override // com.mbridge.msdk.out.strategy.IBaseVideoAdStrategy
    public String getRequestId() {
        a r3 = this.controller;
        if (r3 != null) goto L5;
        return "";
    L5:
        return r3.m();
    }

    @Override // com.mbridge.msdk.out.strategy.IBidVideoAdStrategy
    public boolean isBidReady() {
        checkAndCreateController();
        a r3 = this.controller;
        if (r3 != null) goto L5;
        return false;
    L5:
        return r3.c(true);
    }

    @Override // com.mbridge.msdk.out.strategy.IBaseVideoAdStrategy
    public void loadFormSelfFilling() {
        checkAndCreateController();
        if (this.controller == null) goto L6;
        e r3 = d.b().a(1, MBSupportMuteAdType.INTERSTITIAL_VIDEO, this.unitId, true, 1);
        this.controller.a(false, r3);
        return;
    }

    @Override // com.mbridge.msdk.out.strategy.IBidVideoAdStrategy
    public void loadFromBid(String r8) {
        checkAndCreateController();
        if (this.controller == null) goto L6;
        e r3 = d.b().a(1, MBSupportMuteAdType.INTERSTITIAL_VIDEO, this.unitId, true, 2);
        this.controller.a(true, r8, r3);
        return;
    }

    @Override // com.mbridge.msdk.out.strategy.IBaseVideoAdStrategy
    public void playVideoMute(int r3) {
        this.isSilent = r3;
        a r4 = this.controller;
        if (r4 == null) goto L6;
        r4.a(r3);
        return;
    }

    @Override // com.mbridge.msdk.out.strategy.IBaseVideoAdStrategy
    public void setAlertDialogText(String r3, String r4, String r5, String r6) {
        this.confirmTitle = r3;
        this.confirmContent = r4;
        this.confirmText = r5;
        this.cancelText = r6;
        this.isConfigAlertDialogTextController = true;
        MBridgeGlobalCommon.setAlertDialogText(this.unitId, r3, r4, r5, r6);
    }

    @Override // com.mbridge.msdk.out.strategy.IBaseVideoAdStrategy
    public void setExtraInfo(JSONObject r3) {
        c.n().a(this.unitId, r3);
    }

    @Override // com.mbridge.msdk.out.strategy.IBidVideoAdStrategy
    public void setIVRewardEnable(int r3, int r4) {
        this.modeType = r3;
        this.value = r4;
        this.valueType = com.mbridge.msdk.foundation.same.a.K;
        this.isSetIVRewardEnable = true;
        setIVRewardEnableToController();
    }

    @Override // com.mbridge.msdk.out.strategy.IBidVideoAdStrategy
    public void setInterstitialVideoListener(NewInterstitialListener r5) {
        this.listener = r5;
        this.isSetListenerController = true;
        a r3 = this.controller;
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.u() == true) goto L9;
        this.controller.a(new com.mbridge.msdk.newinterstitial.listener.a(r5, this.unitId, true));
        this.isSetListenerController = false;
        return;
    }

    @Override // com.mbridge.msdk.out.strategy.IBidVideoAdStrategy, com.mbridge.msdk.out.strategy.IBaseVideoAdStrategy
    public void setRewardPlus(boolean r3) {
    }

    @Override // com.mbridge.msdk.out.strategy.IBidVideoAdStrategy
    public void setRewardVideoListener(g r3) {
    }

    @Override // com.mbridge.msdk.out.strategy.IBidVideoAdStrategy
    public void showFromBid() {
        checkAndCreateController();
        if (this.controller == null) goto L6;
        e r3 = d.b().a(1, MBSupportMuteAdType.INTERSTITIAL_VIDEO, this.unitId, false, -1);
        r3.a("activity_overload", 0);
        this.controller.a(null, null, null, r3);
        return;
    }

    @Deprecated
    public void setRewardVideoListener(NewInterstitialListener r5) {
        this.listener = r5;
        this.isSetListenerController = true;
        a r3 = this.controller;
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.u() == true) goto L9;
        this.controller.a(new com.mbridge.msdk.newinterstitial.listener.a(r5, this.unitId, true));
        this.isSetListenerController = false;
        return;
    }

    @Override // com.mbridge.msdk.out.strategy.IBidVideoAdStrategy
    public void setIVRewardEnable(int r3, double r4) {
        this.modeType = r3;
        this.value = (int) (r4 * 100.0d);
        this.valueType = com.mbridge.msdk.foundation.same.a.J;
        this.isSetIVRewardEnable = true;
        setIVRewardEnableToController();
    }

    @Override // com.mbridge.msdk.out.strategy.IBidVideoAdStrategy
    public void showFromBid(Activity r8) {
        checkAndCreateController();
        if (this.controller == null) goto L6;
        e r3 = d.b().a(1, MBSupportMuteAdType.INTERSTITIAL_VIDEO, this.unitId, false, -1);
        r3.a("activity_overload", 1);
        c.n().a(r8);
        this.controller.a(null, null, null, r3);
        return;
    }

    @Override // com.mbridge.msdk.out.strategy.IBidVideoAdStrategy
    public void showFromBid(String r3) {
        showFromBid();
    }

    @Override // com.mbridge.msdk.out.strategy.IBidVideoAdStrategy
    public void showFromBid(String r3, String r4) {
        showFromBid();
    }

    @Override // com.mbridge.msdk.out.strategy.IBidVideoAdStrategy
    public void showFromBid(Activity r3, String r4) {
        showFromBid(r3);
    }

    @Override // com.mbridge.msdk.out.strategy.IBidVideoAdStrategy
    public void showFromBid(Activity r3, String r4, String r5) {
        showFromBid(r3);
    }
}
