package com.mbridge.msdk.video.signal.impl;

import com.mbridge.msdk.foundation.tools.q0;

/* JADX INFO: loaded from: classes5.dex */
public class e implements com.mbridge.msdk.video.signal.f, com.mbridge.msdk.video.signal.h {
    public e() {
    }

    @Override // com.mbridge.msdk.video.signal.f
    public void configurationChanged(int r3, int r4, int r5) {
    }

    @Override // com.mbridge.msdk.video.signal.f
    public boolean endCardShowing() {
        q0.a("DefaultJSContainerModule", "endCardShowing");
        return true;
    }

    @Override // com.mbridge.msdk.video.signal.f
    public void hideAlertWebview() {
        q0.a("DefaultJSContainerModule", "hideAlertWebview ,msg=");
    }

    @Override // com.mbridge.msdk.video.signal.f
    public void ivRewardAdsWithoutVideo(String r3) {
        q0.a("DefaultJSContainerModule", "ivRewardAdsWithoutVideo,params=");
    }

    @Override // com.mbridge.msdk.video.signal.f
    public boolean miniCardShowing() {
        q0.a("DefaultJSContainerModule", "miniCardShowing");
        return false;
    }

    @Override // com.mbridge.msdk.video.signal.f
    public void readyStatus(int r3) {
        q0.a("DefaultJSContainerModule", "readyStatus:isReady=" + r3);
    }

    @Override // com.mbridge.msdk.video.signal.f
    public void resizeMiniCard(int r3, int r4, int r5) {
        q0.a("DefaultJSContainerModule", "showMiniCard width = " + r3 + " height = " + r4 + " radius = " + r5);
    }

    @Override // com.mbridge.msdk.video.signal.f
    public boolean showAlertWebView() {
        q0.a("DefaultJSContainerModule", "showAlertWebView ,msg=");
        return false;
    }

    @Override // com.mbridge.msdk.video.signal.f
    public void showEndcard(int r3) {
        q0.a("DefaultJSContainerModule", "showEndcard,type=" + r3);
    }

    @Override // com.mbridge.msdk.video.signal.f
    public void showMiniCard(int r3, int r4, int r5, int r6, int r7) {
        q0.a("DefaultJSContainerModule", "showMiniCard top = " + r3 + " left = " + r4 + " width = " + r5 + " height = " + r6 + " radius = " + r7);
    }

    @Override // com.mbridge.msdk.video.signal.f
    public void showVideoClickView(int r3) {
        q0.a("DefaultJSContainerModule", "showVideoClickView:" + r3);
    }

    @Override // com.mbridge.msdk.video.signal.f
    public void showVideoEndCover() {
        q0.a("DefaultJSContainerModule", "showVideoEndCover");
    }
}
