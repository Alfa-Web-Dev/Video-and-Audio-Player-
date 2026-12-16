package com.mbridge.msdk.scheme.applet;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.q0;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AppletSchemeCallBack implements IAppletSchemeCallBack {
    private static final String TAG = "AppletSchemeCallBack";

    public AppletSchemeCallBack() {
    }

    @Override // com.mbridge.msdk.scheme.applet.IAppletSchemeCallBack
    public void onAppletSchemeRequestFailed(int r3, String r4, String r5) {
        onRequestFailed(r3, r4, r5);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L11;
        q0.b(TAG, e.getMessage());
        return;
    }

    @Override // com.mbridge.msdk.scheme.applet.IAppletSchemeCallBack
    public void onAppletSchemeRequestStart() {
        onRequestStart();     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L11;
        q0.b(TAG, e.getMessage());
        return;
    }

    @Override // com.mbridge.msdk.scheme.applet.IAppletSchemeCallBack
    public void onAppletSchemeRequestSuccess(String r3) {
        onRequestSuccess(r3);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L11;
        q0.b(TAG, e.getMessage());
        return;
    }

    @Override // com.mbridge.msdk.scheme.applet.IAppletSchemeCallBack
    public void onNetworkError(int r3, String r4, String r5) {
        onRequestFailed(r3, r4, r5);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L11;
        q0.b(TAG, e.getMessage());
        return;
    }

    protected abstract void onRequestFailed(int r3, String r4, String r5);

    protected abstract void onRequestStart();

    protected abstract void onRequestSuccess(String r3);
}
