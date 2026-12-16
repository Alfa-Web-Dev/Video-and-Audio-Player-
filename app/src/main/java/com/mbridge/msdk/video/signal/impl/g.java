package com.mbridge.msdk.video.signal.impl;

import com.mbridge.msdk.foundation.tools.q0;

/* JADX INFO: loaded from: classes5.dex */
public class g implements com.mbridge.msdk.video.signal.i {
    public g() {
    }

    @Override // com.mbridge.msdk.video.signal.i
    public void a(String r3) {
        q0.a("js", "setOrientation,landscape=" + r3);
    }

    @Override // com.mbridge.msdk.video.signal.i
    public String b() {
        q0.a("js", "getEndScreenInfo");
        return "{}";
    }

    @Override // com.mbridge.msdk.video.signal.i
    public void handlerPlayableException(String r3) {
        q0.a("js", "handlerPlayableException，msg=" + r3);
    }

    @Override // com.mbridge.msdk.video.signal.h
    public void notifyCloseBtn(int r3) {
        q0.a("js", "notifyCloseBtn,state=" + r3);
    }

    @Override // com.mbridge.msdk.video.signal.h
    public void toggleCloseBtn(int r3) {
        q0.a("js", "toggleCloseBtn,state=" + r3);
    }

    @Override // com.mbridge.msdk.video.signal.i
    public void triggerCloseBtn(String r3) {
        q0.a("js", "triggerCloseBtn,state=" + r3);
    }
}
