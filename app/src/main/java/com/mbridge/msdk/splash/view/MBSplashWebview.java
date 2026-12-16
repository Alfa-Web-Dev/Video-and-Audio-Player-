package com.mbridge.msdk.splash.view;

import android.content.Context;
import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;

/* JADX INFO: loaded from: classes5.dex */
public class MBSplashWebview extends WindVaneWebView {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f56152r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private AdSession f56153s;

    static {
    }

    public MBSplashWebview(Context r3) {
        super(r3);
        setBackgroundColor(0);
    }

    public void finishAdSession() {
        AdSession r3 = this.f56153s;     // Catch: Exception -> L7
        if (r3 == null) goto L9;
        r3.finish();     // Catch: Exception -> L7
        this.f56153s = null;     // Catch: Exception -> L7
        q0.a("OMSDK", "finish adSession");     // Catch: Exception -> L7
        return;
    L9:
        return;
    L7:
        e = move-exception;
        q0.a("OMSDK", e.getMessage());
    }

    public AdSession getAdSession() {
        return this.f56153s;
    }

    public String getRequestId() {
        return this.f56152r;
    }

    public void setAdSession(AdSession r3) {
        this.f56153s = r3;
    }

    public void setRequestId(String r3) {
        this.f56152r = r3;
    }
}
