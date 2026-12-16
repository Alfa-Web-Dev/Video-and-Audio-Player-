package com.mbridge.msdk.out.strategy.legacy.reward;

import android.app.Activity;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.same.report.metrics.d;
import com.mbridge.msdk.foundation.same.report.metrics.e;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.v0;
import com.mbridge.msdk.newinterstitial.out.NewInterstitialListener;
import com.mbridge.msdk.newreward.function.common.MBridgeGlobalCommon;
import com.mbridge.msdk.out.strategy.IBidVideoAdStrategy;
import com.mbridge.msdk.reward.controller.a;
import com.mbridge.msdk.util.b;
import com.mbridge.msdk.video.bt.module.orglistener.g;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class BidRewardVideoStrategy implements IBidVideoAdStrategy {
    private static final String TAG = "TraditionalBidStrategy";
    private String cancelText;
    private String confirmContent;
    private String confirmText;
    private String confirmTitle;
    private a controller;
    private boolean isConfigAlertDialogTextController;
    private boolean isRewardPlusOpen;
    private boolean isSetListenerController;
    private int isSilent;
    private g listener;
    private String placementId;
    private String unitId;

    public BidRewardVideoStrategy(String r3, String r4) {
        this.listener = null;
        this.isSilent = 2;
        this.isRewardPlusOpen = false;
        this.isSetListenerController = false;
        this.isConfigAlertDialogTextController = false;
        initData(r3, r4);
    }

    private void checkAndCreateController() {
        if (this.controller != null) goto L5;
        initMBBidRewardVideoHandler(this.placementId, this.unitId);
    L5:
        configController();
    }

    private void configController() {
        if (this.controller != null) goto L6;
        return;
    L6:
        if (this.isSetListenerController == true) goto L8;
    L12:
        this.controller.f(this.isRewardPlusOpen);
        if (this.isConfigAlertDialogTextController == false) goto L16;
        this.controller.a(this.confirmTitle, this.confirmContent, this.confirmText, this.cancelText);
        this.isConfigAlertDialogTextController = false;
        return;
    L16:
        return;
    L8:
        if (b.a() == false) goto L10;
        this.controller.a(new com.mbridge.msdk.video.bt.module.orglistener.a(this.listener, this.unitId, true));
    L11:
        this.isSetListenerController = false;
        goto L12
    L10:
        this.controller.a(new com.mbridge.msdk.video.bt.module.orglistener.a(this.listener));
        goto L11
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
        r5.d(false);     // Catch: Throwable -> L6
        this.controller.e(true);     // Catch: Throwable -> L6
        this.controller.c(r3, r4);     // Catch: Throwable -> L6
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
    }

    @Override // com.mbridge.msdk.out.strategy.IBidVideoAdStrategy
    public void loadFromBid(String r8) {
        checkAndCreateController();
        if (this.controller == null) goto L6;
        e r3 = d.b().a(1, 94, this.unitId, true, 2);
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
    public void setIVRewardEnable(int r3, double r4) {
    }

    @Override // com.mbridge.msdk.out.strategy.IBidVideoAdStrategy
    public void setInterstitialVideoListener(NewInterstitialListener r3) {
    }

    @Override // com.mbridge.msdk.out.strategy.IBidVideoAdStrategy, com.mbridge.msdk.out.strategy.IBaseVideoAdStrategy
    public void setRewardPlus(boolean r3) {
        this.isRewardPlusOpen = r3;
        a r4 = this.controller;
        if (r4 == null) goto L6;
        r4.f(r3);
        return;
    }

    @Override // com.mbridge.msdk.out.strategy.IBidVideoAdStrategy
    public void setRewardVideoListener(g r5) {
        this.listener = r5;
        this.isSetListenerController = true;
        a r3 = this.controller;
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.u() == false) goto L7;
        return;
    L7:
        if (b.a() == false) goto L9;
        this.controller.a(new com.mbridge.msdk.video.bt.module.orglistener.a(r5, this.unitId, true));
    L10:
        this.isSetListenerController = false;
        return;
    L9:
        this.controller.a(new com.mbridge.msdk.video.bt.module.orglistener.a(r5));
        goto L10
    }

    @Override // com.mbridge.msdk.out.strategy.IBidVideoAdStrategy
    public void showFromBid() {
        checkAndCreateController();
        if (this.controller == null) goto L6;
        e r3 = d.b().a(1, 94, this.unitId, false, -1);
        r3.a("activity_overload", 0);
        this.controller.a(null, null, null, r3);
        return;
    }

    @Override // com.mbridge.msdk.out.strategy.IBidVideoAdStrategy
    public void setIVRewardEnable(int r3, int r4) {
    }

    @Override // com.mbridge.msdk.out.strategy.IBidVideoAdStrategy
    public void showFromBid(Activity r8) {
        checkAndCreateController();
        if (this.controller == null) goto L6;
        e r3 = d.b().a(1, 94, this.unitId, false, -1);
        r3.a("activity_overload", 1);
        c.n().a(r8);
        this.controller.a(null, null, null, r3);
        return;
    }

    @Override // com.mbridge.msdk.out.strategy.IBidVideoAdStrategy
    public void showFromBid(String r8) {
        checkAndCreateController();
        if (this.controller == null) goto L6;
        e r3 = d.b().a(1, 94, this.unitId, false, -1);
        r3.a("activity_overload", 0);
        this.controller.a(null, r8, null, r3);
        return;
    }

    @Override // com.mbridge.msdk.out.strategy.IBidVideoAdStrategy
    public void showFromBid(String r8, String r9) {
        checkAndCreateController();
        if (this.controller == null) goto L6;
        e r3 = d.b().a(1, 94, this.unitId, false, -1);
        r3.a("activity_overload", 0);
        this.controller.a(null, r8, r9, r3);
        return;
    }

    @Override // com.mbridge.msdk.out.strategy.IBidVideoAdStrategy
    public void showFromBid(Activity r8, String r9) {
        checkAndCreateController();
        if (this.controller == null) goto L6;
        e r3 = d.b().a(1, 94, this.unitId, false, -1);
        r3.a("activity_overload", 1);
        c.n().a(r8);
        this.controller.a(null, r9, null, r3);
        return;
    }

    @Override // com.mbridge.msdk.out.strategy.IBidVideoAdStrategy
    public void showFromBid(Activity r8, String r9, String r10) {
        checkAndCreateController();
        if (this.controller == null) goto L6;
        e r3 = d.b().a(1, 94, this.unitId, false, -1);
        r3.a("activity_overload", 1);
        c.n().a(r8);
        this.controller.a(null, r9, r10, r3);
        return;
    }
}
