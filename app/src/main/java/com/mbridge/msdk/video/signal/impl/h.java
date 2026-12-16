package com.mbridge.msdk.video.signal.impl;

import com.mbridge.msdk.foundation.tools.q0;

/* JADX INFO: loaded from: classes5.dex */
public class h implements com.mbridge.msdk.video.signal.j {
    public h() {
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void alertWebViewShowed() {
        q0.a("DefaultJSVideoModule", "alertWebViewShowed:");
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void closeVideoOperate(int r3, int r4) {
        q0.a("DefaultJSVideoModule", "closeOperte:close=" + r3 + "closeViewVisible=" + r4);
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void dismissAllAlert() {
        q0.a("DefaultJSVideoModule", "dismissAllAlert");
    }

    @Override // com.mbridge.msdk.video.signal.j
    public int getBorderViewHeight() {
        return 0;
    }

    @Override // com.mbridge.msdk.video.signal.j
    public int getBorderViewLeft() {
        return 0;
    }

    @Override // com.mbridge.msdk.video.signal.j
    public int getBorderViewRadius() {
        return 0;
    }

    @Override // com.mbridge.msdk.video.signal.j
    public int getBorderViewTop() {
        return 0;
    }

    @Override // com.mbridge.msdk.video.signal.j
    public int getBorderViewWidth() {
        return 0;
    }

    @Override // com.mbridge.msdk.video.signal.j
    public String getCurrentProgress() {
        q0.a("DefaultJSVideoModule", "getCurrentProgress");
        return "{}";
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void hideAlertView(int r3) {
        q0.a("DefaultJSVideoModule", "hideAlertView:");
    }

    @Override // com.mbridge.msdk.video.signal.j
    public boolean isH5Canvas() {
        return false;
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void notifyCloseBtn(int r3) {
        q0.a("DefaultJSVideoModule", "notifyCloseBtn:" + r3);
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void progressBarOperate(int r3) {
        q0.a("DefaultJSVideoModule", "progressBarOperate:progressViewVisible=" + r3);
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void progressOperate(int r3, int r4) {
        q0.a("DefaultJSVideoModule", "progressOperate:progress=" + r3 + "progressViewVisible=" + r4);
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void setCover(boolean r3) {
        q0.a("DefaultJSVideoModule", "setCover:" + r3);
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void setMiniEndCardState(boolean r3) {
        q0.a("DefaultJSVideoModule", "setMiniEndCardState");
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void setScaleFitXY(int r3) {
        q0.a("DefaultJSVideoModule", "setScaleFitXY:" + r3);
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void setVisible(int r3) {
        q0.a("DefaultJSVideoModule", "setVisible:" + r3);
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void showAlertView() {
        q0.a("DefaultJSVideoModule", "showAlertView:");
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void showIVRewardAlertView(String r3) {
        q0.a("DefaultJSVideoModule", "showAlertView:");
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void showVideoLocation(int r3, int r4, int r5, int r6, int r7, int r8, int r9, int r10, int r11) {
        q0.a("DefaultJSVideoModule", "showVideoLocation:marginTop=" + r3 + ",marginLeft=" + r4 + ",width=" + r5 + ",height=" + r6 + ",radius=" + r7 + ",borderTop=" + r8 + ",borderTop=" + r8 + ",borderLeft=" + r9 + ",borderWidth=" + r10 + ",borderHeight=" + r11);
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void soundOperate(int r3, int r4) {
        q0.a("DefaultJSVideoModule", "soundOperate:mute=" + r3 + ",soundViewVisible=" + r4);
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void videoOperate(int r3) {
        q0.a("DefaultJSVideoModule", "videoOperate:" + r3);
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void soundOperate(int r3, int r4, String r5) {
        q0.a("DefaultJSVideoModule", "soundOperate:mute=" + r3 + ",soundViewVisible=" + r4 + ",pt=" + r5);
    }
}
