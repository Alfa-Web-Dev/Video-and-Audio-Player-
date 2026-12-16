package com.mbridge.msdk.advanced.view;

import android.content.Context;
import android.content.IntentFilter;
import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.mbridge.msdk.advanced.common.NetWorkStateReceiver;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;

/* JADX INFO: loaded from: classes5.dex */
public class MBNativeAdvancedWebview extends WindVaneWebView {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f51600t = "MBNativeAdvancedWebview";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private AdSession f51601r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private NetWorkStateReceiver f51602s;

    static {
    }

    public MBNativeAdvancedWebview(Context r3) {
        super(r3);
        setBackgroundColor(0);
    }

    public void finishAdSession() {
        AdSession r3 = this.f51601r;     // Catch: Exception -> L7
        if (r3 == null) goto L9;
        r3.finish();     // Catch: Exception -> L7
        this.f51601r = null;     // Catch: Exception -> L7
        q0.a("OMSDK", "finish adSession");     // Catch: Exception -> L7
        return;
    L9:
        return;
    L7:
        e = move-exception;
        q0.a("OMSDK", e.getMessage());
    }

    public AdSession getAdSession() {
        return this.f51601r;
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        registerNetWorkReceiver();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        unregisterNetWorkReceiver();
    }

    public void registerNetWorkReceiver() {
    L5:
        th = move-exception;
        q0.a(f51600t, th.getMessage());
        return;
    L3:
        if (this.f51602s != null) goto L7;
        this.f51602s = new NetWorkStateReceiver(this);     // Catch: Throwable -> L5
    L7:
        IntentFilter r3 = new IntentFilter();     // Catch: Throwable -> L5
        r3.addAction("android.net.conn.CONNECTIVITY_CHANGE");     // Catch: Throwable -> L5
        getContext().registerReceiver(this.f51602s, r3);     // Catch: Throwable -> L5
    }

    public void setAdSession(AdSession r3) {
        this.f51601r = r3;
    }

    public void unregisterNetWorkReceiver() {
        NetWorkStateReceiver r3 = this.f51602s;     // Catch: Throwable -> L6
        if (r3 == null) goto L8;
        r3.a();     // Catch: Throwable -> L6
        getContext().unregisterReceiver(this.f51602s);     // Catch: Throwable -> L6
        return;
    L8:
        return;
    L6:
        th = move-exception;
        q0.a(f51600t, th.getMessage());
    }
}
