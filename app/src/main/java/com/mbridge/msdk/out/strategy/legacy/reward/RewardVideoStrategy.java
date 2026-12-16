package com.mbridge.msdk.out.strategy.legacy.reward;

import android.app.Activity;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.same.report.metrics.d;
import com.mbridge.msdk.foundation.same.report.metrics.e;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.newinterstitial.out.NewInterstitialListener;
import com.mbridge.msdk.newreward.function.common.MBridgeGlobalCommon;
import com.mbridge.msdk.out.strategy.IVideoAdStrategy;
import com.mbridge.msdk.reward.controller.a;
import com.mbridge.msdk.util.b;
import com.mbridge.msdk.video.bt.module.orglistener.g;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class RewardVideoStrategy implements IVideoAdStrategy {
    private static final String TAG = "TraditionalStrategy";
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

    public RewardVideoStrategy(String r3, String r4) {
        this.isSetListenerController = false;
        this.isSilent = 2;
        this.isConfigAlertDialogTextController = false;
        this.placementId = r3;
        this.unitId = r4;
        checkAndCreateController();
    }

    private void checkAndCreateController() {
        if (this.controller != null) goto L5;
        initController();
    L5:
        configController();
    }

    private void configController() {
        if (this.controller != null) goto L6;
        return;
    L6:
        if (this.isSetListenerController == false) goto L13;
        if (b.a() == false) goto L10;
        this.controller.a(new com.mbridge.msdk.video.bt.module.orglistener.a(this.listener, this.unitId, false));
    L11:
        this.isSetListenerController = false;
        goto L13
    L10:
        this.controller.a(new com.mbridge.msdk.video.bt.module.orglistener.a(this.listener));
    L13:
        if (this.isConfigAlertDialogTextController == false) goto L15;
        this.controller.a(this.confirmTitle, this.confirmContent, this.confirmText, this.cancelText);
        this.isConfigAlertDialogTextController = false;
    L15:
        this.controller.f(this.isRewardPlusOpen);
    }

    private void initController() {
    L6:
        th = move-exception;
        q0.b(TAG, th.getMessage(), th);
        return;
    L3:
        if (this.controller != null) goto L8;
        a r3 = new a();     // Catch: Throwable -> L6
        this.controller = r3;     // Catch: Throwable -> L6
        r3.d(false);     // Catch: Throwable -> L6
        this.controller.c(this.placementId, this.unitId);     // Catch: Throwable -> L6
        return;
    }

    @Override // com.mbridge.msdk.out.strategy.IVideoAdStrategy
    public void clearBitmapCache() {
        com.mbridge.msdk.foundation.same.image.b.a(c.n().d()).a();     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        q0.b(TAG, th.getMessage());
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

    @Override // com.mbridge.msdk.out.strategy.IVideoAdStrategy
    public boolean isReady() {
        checkAndCreateController();
        a r3 = this.controller;
        if (r3 != null) goto L5;
        return false;
    L5:
        return r3.c(true);
    }

    @Override // com.mbridge.msdk.out.strategy.IVideoAdStrategy
    public void load() {
        checkAndCreateController();
        if (this.controller == null) goto L6;
        e r3 = d.b().a(0, 94, this.unitId, true, 2);
        this.controller.a(true, r3);
        return;
    }

    @Override // com.mbridge.msdk.out.strategy.IVideoAdStrategy, com.mbridge.msdk.out.strategy.IBaseVideoAdStrategy
    public void loadFormSelfFilling() {
        checkAndCreateController();
        if (this.controller == null) goto L6;
        configController();
        e r3 = d.b().a(0, 94, this.unitId, true, 1);
        this.controller.a(false, r3);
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

    @Override // com.mbridge.msdk.out.strategy.IVideoAdStrategy
    public void setIVRewardEnable(int r3, double r4) {
    }

    @Override // com.mbridge.msdk.out.strategy.IVideoAdStrategy
    public void setInterstitialVideoListener(NewInterstitialListener r3) {
    }

    @Override // com.mbridge.msdk.out.strategy.IVideoAdStrategy, com.mbridge.msdk.out.strategy.IBaseVideoAdStrategy
    public void setRewardPlus(boolean r3) {
        this.isRewardPlusOpen = r3;
        a r4 = this.controller;
        if (r4 == null) goto L6;
        r4.f(r3);
        return;
    }

    @Override // com.mbridge.msdk.out.strategy.IVideoAdStrategy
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
        this.controller.a(new com.mbridge.msdk.video.bt.module.orglistener.a(r5, this.unitId, false));
    L10:
        this.isSetListenerController = false;
        return;
    L9:
        this.controller.a(new com.mbridge.msdk.video.bt.module.orglistener.a(r5));
        goto L10
    }

    @Override // com.mbridge.msdk.out.strategy.IVideoAdStrategy
    public void show() {
        checkAndCreateController();
        if (this.controller == null) goto L6;
        e r3 = d.b().a(0, 94, this.unitId, false, -1);
        r3.a("activity_overload", 0);
        this.controller.a(null, null, null, r3);
        return;
    }

    @Override // com.mbridge.msdk.out.strategy.IVideoAdStrategy
    public void setIVRewardEnable(int r3, int r4) {
    }

    @Override // com.mbridge.msdk.out.strategy.IVideoAdStrategy
    public void show(Activity r8) {
        checkAndCreateController();
        if (this.controller == null) goto L6;
        e r3 = d.b().a(0, 94, this.unitId, false, -1);
        r3.a("activity_overload", 1);
        c.n().a(r8);
        this.controller.a(null, null, null, r3);
        return;
    }

    @Override // com.mbridge.msdk.out.strategy.IVideoAdStrategy
    public void show(String r8) {
        checkAndCreateController();
        if (this.controller == null) goto L6;
        e r3 = d.b().a(0, 94, this.unitId, false, -1);
        r3.a("activity_overload", 0);
        this.controller.a(null, r8, null, r3);
        return;
    }

    @Override // com.mbridge.msdk.out.strategy.IVideoAdStrategy
    public void show(Activity r8, String r9) {
        checkAndCreateController();
        if (this.controller == null) goto L6;
        e r3 = d.b().a(0, 94, this.unitId, false, -1);
        r3.a("activity_overload", 1);
        c.n().a(r8);
        this.controller.a(null, r9, null, r3);
        return;
    }

    @Override // com.mbridge.msdk.out.strategy.IVideoAdStrategy
    public void show(String r8, String r9) {
        checkAndCreateController();
        if (this.controller == null) goto L6;
        e r3 = d.b().a(0, 94, this.unitId, false, -1);
        r3.a("activity_overload", 0);
        this.controller.a(null, r8, r9, r3);
        return;
    }

    @Override // com.mbridge.msdk.out.strategy.IVideoAdStrategy
    public void show(Activity r8, String r9, String r10) {
        checkAndCreateController();
        if (this.controller == null) goto L6;
        e r3 = d.b().a(0, 94, this.unitId, false, -1);
        r3.a("activity_overload", 1);
        c.n().a(r8);
        this.controller.a(null, r9, r10, r3);
        return;
    }
}
