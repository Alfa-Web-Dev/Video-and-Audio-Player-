package com.mbridge.msdk.mbsignalcommon.base;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.mbridge.msdk.foundation.tools.q0;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"NewApi"})
public class BaseWebView extends WebView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Context f54859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View.OnTouchListener f54860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View.OnTouchListener f54861c;
    public long lastTouchTime;
    public b mWebViewClient;

    class a implements View.OnTouchListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ BaseWebView f54862a;

        a(BaseWebView r3) {
            this.f54862a = r3;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View r4, MotionEvent r5) {
            if (r5.getAction() != 0) goto L6;
            BaseWebView r3 = this.f54862a;
            r3.lastTouchTime = System.currentTimeMillis();
        L6:
            if (BaseWebView.a(this.f54862a) != null) goto L8;
            return false;
        L8:
            return BaseWebView.a(this.f54862a).onTouch(r4, r5);
        }
    }

    public BaseWebView(Context r3) {
        super(r3);
        this.lastTouchTime = 0;
        this.f54861c = new a(this);
        this.f54859a = r3;
        a();
    }

    static /* synthetic */ View.OnTouchListener a(BaseWebView r3) {
        return r3.f54860b;
    }

    @Override // android.webkit.WebView
    public void reload() {
        super.reload();
    }

    public void setFilter(com.mbridge.msdk.mbsignalcommon.base.a r3) {
        b r4 = this.mWebViewClient;
        if (r4 == null) goto L6;
        r4.a(r3);
        return;
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener r3) {
        this.f54860b = r3;
    }

    public void setTransparent() {
        setLayerType(1, null);
        setBackgroundColor(0);
    }

    @Override // android.webkit.WebView
    public void setWebViewClient(WebViewClient r3) {
        super.setWebViewClient(r3);
        if ((r3 instanceof b) == false) goto L6;
        this.mWebViewClient = (b) r3;
        return;
    }

    protected void a() {
        if (this.mWebViewClient != null) goto L5;
        b r3 = new b();
        this.mWebViewClient = r3;
        setWebViewClient(r3);
    L5:
        setHorizontalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
        WebSettings r4 = getSettings();
        r4.setJavaScriptEnabled(true);
        r4.setCacheMode(-1);
        r4.setAllowFileAccess(true);
        r4.setBuiltInZoomControls(true);
        r4.setJavaScriptCanOpenWindowsAutomatically(true);
        r4.setDomStorageEnabled(true);
        r4.setSupportZoom(false);
        r4.setSavePassword(false);
        r4.setDatabaseEnabled(true);
        r4.setUseWideViewPort(true);
        r4.setLoadWithOverviewMode(true);
        r4.setRenderPriority(WebSettings.RenderPriority.HIGH);
    L10:
        th = move-exception;
        q0.b("BaseWebView", th.getMessage());
    L12:
        r4.setMediaPlaybackRequiresUserGesture(false);
        r4.setAllowFileAccessFromFileURLs(false);
        r4.setAllowUniversalAccessFromFileURLs(false);
        r4.setMixedContentMode(0);     // Catch: Exception -> L15
    L17:
        r4.setDatabaseEnabled(true);
        String r5 = this.f54859a.getDir("database", 0).getPath();
        r4.setDatabasePath(r5);
        r4.setGeolocationEnabled(true);
        r4.setGeolocationDatabasePath(r5);
        Method r6 = WebSettings.class.getDeclaredMethod("setDisplayZoomControls", new Class[]{Boolean.TYPE});     // Catch: Exception -> L20
        r6.setAccessible(true);     // Catch: Exception -> L20
        r6.invoke(r4, new Object[]{Boolean.FALSE});     // Catch: Exception -> L20
    L22:
        super.setOnTouchListener(this.f54861c);
        return;
    L20:
        e = move-exception;
        q0.b("BaseWebView", e.getMessage());
    L15:
        e = move-exception;
        q0.b("BaseWebView", e.getMessage());
        goto L17
    L7:
        if (Build.VERSION.SDK_INT < 26) goto L12;
        androidx.webkit.internal.b.a(r4, false);     // Catch: Throwable -> L10
        goto L12
    }

    public BaseWebView(Context r3, AttributeSet r4) {
        super(r3, r4);
        this.lastTouchTime = 0;
        this.f54861c = new a(this);
        this.f54859a = r3;
        a();
    }

    public BaseWebView(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.lastTouchTime = 0;
        this.f54861c = new a(this);
        this.f54859a = r3;
        a();
    }
}
