package com.mbridge.msdk.config.dynamic.baseview.webview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.mbridge.msdk.config.dynamic.baseview.cusview.XMLView;
import com.mbridge.msdk.config.dynamic.baseview.webview.client.b;
import com.mbridge.msdk.config.dynamic.utils.d;
import com.mbridge.msdk.config.dynamic.utils.f;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class ComponentWebView extends WebView implements com.mbridge.msdk.config.dynamic.baseview.inter.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f52708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f52709b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.mbridge.msdk.config.dynamic.baseview.webview.client.a f52710c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f52711d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private XMLView f52712e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f52713f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f52714g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f52715h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f52716i;

    public ComponentWebView(@NonNull Context r3) {
        super(r3);
        this.f52708a = "ComponentWebView";
        this.f52715h = -1;
        a();
    }

    public static /* synthetic */ void a(ComponentWebView r3, View r4) {
        r3.a(r4);
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    private void b() {
        setHorizontalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
        WebSettings r3 = getSettings();
        r3.setUserAgentString(r3.getUserAgentString() + " WindVane/3.0.2");
        r3.setJavaScriptEnabled(true);
        r3.setCacheMode(-1);
        r3.setAllowFileAccess(true);
        r3.setJavaScriptCanOpenWindowsAutomatically(true);
        r3.setDomStorageEnabled(true);
        r3.setSupportZoom(false);
        r3.setBuiltInZoomControls(true);
        r3.setDisplayZoomControls(false);
        r3.setSavePassword(false);
        r3.setDatabaseEnabled(true);
        r3.setUseWideViewPort(true);
        r3.setLoadWithOverviewMode(true);
        r3.setRenderPriority(WebSettings.RenderPriority.HIGH);
        if (Build.VERSION.SDK_INT < 26) goto L5;
        androidx.webkit.internal.b.a(r3, false);
    L5:
        r3.setMediaPlaybackRequiresUserGesture(false);
        r3.setAllowFileAccessFromFileURLs(false);
        r3.setAllowUniversalAccessFromFileURLs(false);
        r3.setMixedContentMode(0);
        r3.setDatabaseEnabled(true);
        String r4 = getContext().getDir("database", 0).getPath();
        r3.setDatabasePath(r4);
        r3.setGeolocationEnabled(true);
        r3.setGeolocationDatabasePath(r4);
    }

    @Override // android.webkit.WebView
    public void destroy() {
        if (this.f52711d == false) goto L11;
        return;
    L11:
        this.f52711d = true;     // Catch: Throwable -> L8
        setVisibility(8);     // Catch: Throwable -> L8
        removeAllViews();     // Catch: Throwable -> L8
        setDownloadListener(null);     // Catch: Throwable -> L8
        destroy();     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        q0.b("ComponentWebView", th.getMessage());
    }

    public long getClickTimeStamp() {
        return this.f52715h;
    }

    public float getxInScreen() {
        return this.f52713f;
    }

    public float getyInScreen() {
        return this.f52714g;
    }

    public boolean hasXmlUrl() {
        return !TextUtils.isEmpty(this.f52716i);
    }

    public boolean isDestroyed() {
        return this.f52711d;
    }

    public void loadXMLUrl() {
        if (TextUtils.isEmpty(this.f52716i) == true) goto L6;
        loadUrl(this.f52716i);
        return;
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f52712e = d.a(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        destroy();
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent r4) {
    L6:
        e = move-exception;
        q0.b("ComponentWebView", "处理触摸事件异常: " + e.getMessage());
    L9:
        return super.onTouchEvent(r4);
    L3:
        if (r4.getAction() != 0) goto L9;
        this.f52713f = r4.getRawX();     // Catch: Exception -> L6
        this.f52714g = r4.getRawY();     // Catch: Exception -> L6
        this.f52715h = System.currentTimeMillis();     // Catch: Exception -> L6
        goto L9
    }

    public void setViewClickListener() {
        setOnClickListener(new a(this));
    }

    public void setWebViewEventListener(com.mbridge.msdk.config.dynamic.baseview.webview.listener.a r3) {
        b r4 = this.f52709b;
        if (r4 == null) goto L5;
        r4.a(r3);
    L5:
        com.mbridge.msdk.config.dynamic.baseview.webview.client.a r5 = this.f52710c;
        if (r5 == null) goto L9;
        r5.a(r3);
        return;
    }

    @Override // com.mbridge.msdk.config.dynamic.baseview.inter.a
    public void setXmlData(Map<String, Object> r3) {
        if (r3 == null) goto L20;
        String r4 = String.valueOf(r3.get("clickable"));     // Catch: Exception -> L9
        if (TextUtils.isEmpty(r4) == false) goto L7;
    L11:
        Object r5 = r3.get("data");     // Catch: Exception -> L9
        if ((r5 instanceof String) == false) goto L19;
        setXmlUrl(String.valueOf(r5));     // Catch: Exception -> L9
        return;
    L19:
        return;
    L7:
        if (r4.equals("true") == false) goto L11;
        setViewClickListener();     // Catch: Exception -> L9
    L9:
        e = move-exception;
        q0.b("ComponentWebView", "setXmlData异常: " + e.getMessage());
        return;
    }

    public void setXmlUrl(String r3) {
        this.f52716i = r3;
    }

    @Override // com.mbridge.msdk.config.dynamic.baseview.inter.a
    public void updateBindData(String r3, Object r4) {
    }

    private void a() {
        b();
        b r3 = new b();
        this.f52709b = r3;
        setWebViewClient(r3);
        com.mbridge.msdk.config.dynamic.baseview.webview.client.a r4 = new com.mbridge.msdk.config.dynamic.baseview.webview.client.a();
        this.f52710c = r4;
        setWebChromeClient(r4);
    }

    public ComponentWebView(@NonNull Context r3, @Nullable AttributeSet r4) {
        super(r3);
        this.f52708a = "ComponentWebView";
        this.f52715h = -1;
        a();
    }

    private /* synthetic */ void a(View r3) {
        XMLView r4 = this.f52712e;
        if (r4 == null) goto L5;
        r4.updateTouchView(r3);
    L5:
        f.a(this.f52712e, r3.getTag(), null);
    }

    public ComponentWebView(@NonNull Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.f52708a = "ComponentWebView";
        this.f52715h = -1;
        a();
    }

    @RequiresApi(api = 21)
    public ComponentWebView(@NonNull Context r3, @Nullable AttributeSet r4, int r5, int r6) {
        super(r3, r4, r5, r6);
        this.f52708a = "ComponentWebView";
        this.f52715h = -1;
        a();
    }
}
