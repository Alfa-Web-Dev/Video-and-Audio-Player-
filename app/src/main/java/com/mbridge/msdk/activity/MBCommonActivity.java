package com.mbridge.msdk.activity;

import android.os.Build;
import android.os.Bundle;
import com.mbridge.msdk.foundation.webview.BrowserView;
import com.mbridge.msdk.foundation.webview.b;

/* JADX INFO: loaded from: classes5.dex */
public class MBCommonActivity extends DomainMBCommonActivity {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f51383e = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f51384d;

    public MBCommonActivity() {
        this.f51384d = false;
    }

    @Override // android.app.Activity
    public void finish() {
        BrowserView r3 = this.browserView;
        if (r3 == null) goto L5;
        r3.setListener(null);
        this.browserView.destroy();
    L5:
        BrowserView r4 = b.f54331a.remove(this.f51370a);
        if (r4 == null) goto L8;
        r4.setListener(null);
        r4.destroy();
    L8:
        this.f51384d = true;
        super.finish();
    }

    @Override // com.mbridge.msdk.activity.DomainMBCommonActivity, android.app.Activity
    public void onCreate(Bundle r3) {
        if (Build.VERSION.SDK_INT == 26) goto L5;
        setRequestedOrientation(1);
    L5:
        super.onCreate(r3);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (this.f51384d == true) goto L11;
        BrowserView r3 = this.browserView;
        if (r3 == null) goto L7;
        r3.setListener(null);
        this.browserView.destroy();
    L7:
        BrowserView r4 = b.f54331a.remove(this.f51370a);
        if (r4 == null) goto L12;
        r4.setListener(null);
        r4.destroy();
        return;
    L12:
        return;
    }
}
