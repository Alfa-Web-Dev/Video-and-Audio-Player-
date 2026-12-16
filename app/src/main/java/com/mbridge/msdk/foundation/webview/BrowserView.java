package com.mbridge.msdk.foundation.webview;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.m0;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.v0;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes5.dex */
public class BrowserView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CampaignEx f54270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f54271b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e f54272c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private WebView f54273d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ProgressBar f54274e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ToolBar f54275f;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ BrowserView f54276a;

        a(BrowserView r3) {
            this.f54276a = r3;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r6) {
            if (BrowserView.a(this.f54276a) == null) goto L5;
            BrowserView.a(this.f54276a).stopLoading();
        L5:
            String r7 = (String) r6.getTag();
            boolean r3 = false;
            if (TextUtils.equals(r7, com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar.BACKWARD) == false) goto L20;
            BrowserView.b(this.f54276a).getItem(com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar.FORWARD).setEnabled(true);
            if (BrowserView.a(this.f54276a) != null) goto L10;
        L12:
            View r8 = BrowserView.b(this.f54276a).getItem(com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar.BACKWARD);
            if (BrowserView.a(this.f54276a) != null) goto L15;
        L17:
            r8.setEnabled(r3);
            return;
        L15:
            if (BrowserView.a(this.f54276a).canGoBack() == false) goto L17;
            r3 = true;
            goto L17
        L10:
            if (BrowserView.a(this.f54276a).canGoBack() == false) goto L12;
            BrowserView.a(this.f54276a).goBack();
            goto L12
        L20:
            if (TextUtils.equals(r7, com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar.FORWARD) == false) goto L34;
            BrowserView.b(this.f54276a).getItem(com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar.BACKWARD).setEnabled(true);
            if (BrowserView.a(this.f54276a) != null) goto L24;
        L26:
            View r9 = BrowserView.b(this.f54276a).getItem(com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar.FORWARD);
            if (BrowserView.a(this.f54276a) != null) goto L29;
        L31:
            r9.setEnabled(r3);
            return;
        L29:
            if (BrowserView.a(this.f54276a).canGoForward() == false) goto L31;
            r3 = true;
            goto L31
        L24:
            if (BrowserView.a(this.f54276a).canGoForward() == false) goto L26;
            BrowserView.a(this.f54276a).goForward();
            goto L26
        L34:
            if (TextUtils.equals(r7, com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar.REFRESH) == false) goto L51;
            View r10 = BrowserView.b(this.f54276a).getItem(com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar.BACKWARD);
            if (BrowserView.a(this.f54276a) != null) goto L38;
        L40:
            boolean r4 = false;
        L41:
            r10.setEnabled(r4);
            View r11 = BrowserView.b(this.f54276a).getItem(com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar.FORWARD);
            if (BrowserView.a(this.f54276a) != null) goto L44;
        L46:
            r11.setEnabled(r3);
            if (BrowserView.a(this.f54276a) == null) goto L56;
            BrowserView.a(this.f54276a).loadUrl(BrowserView.c(this.f54276a));
            return;
        L56:
            return;
        L44:
            if (BrowserView.a(this.f54276a).canGoForward() == false) goto L46;
            r3 = true;
            goto L46
        L38:
            if (BrowserView.a(this.f54276a).canGoBack() == false) goto L40;
            r4 = true;
            goto L41
        L51:
            if (TextUtils.equals(r7, com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar.EXITS) == true) goto L53;
            return;
        L53:
            if (BrowserView.d(this.f54276a) == null) goto L58;
            BrowserView.d(this.f54276a).a();
            return;
        }
    }

    class b extends WebViewClient {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ BrowserView f54277a;

        b(BrowserView r3) {
            this.f54277a = r3;
        }

        @Override // android.webkit.WebViewClient
        public void onLoadResource(WebView r3, String r4) {
            super.onLoadResource(r3, r4);
            q0.c("BrowserView", "onLoadResource 开始! = " + r4);
            if (BrowserView.d(this.f54277a) == null) goto L6;
            BrowserView.d(this.f54277a).a(r3, r4);
            return;
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView r3, String r4) {
            if (BrowserView.d(this.f54277a) == null) goto L6;
            BrowserView.d(this.f54277a).onPageFinished(r3, r4);
            return;
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView r3, String r4, Bitmap r5) {
            q0.c("BrowserView", "开始! = " + r4);
            BrowserView.a(this.f54277a, r4);
            if (BrowserView.d(this.f54277a) == null) goto L5;
            BrowserView.d(this.f54277a).onPageStarted(r3, r4, r5);
        L5:
            BrowserView.e(this.f54277a).setVisible(true);
            BrowserView.e(this.f54277a).setProgressState(5);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView r3, int r4, String r5, String r6) {
            if (BrowserView.d(this.f54277a) == null) goto L6;
            BrowserView.d(this.f54277a).onReceivedError(r3, r4, r5, r6);
            return;
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView r3, RenderProcessGoneDetail r4) {
            if (r3 == null) goto L11;
            ViewGroup r5 = (ViewGroup) r3.getParent();     // Catch: Throwable -> L7
            if (r5 == null) goto L9;
            r5.removeView(r3);     // Catch: Throwable -> L7
        L9:
            r3.destroy();     // Catch: Throwable -> L7
        L7:
            th = move-exception;
            q0.b("BrowserView", th.getMessage());
            return true;
        L11:
            if (BrowserView.d(this.f54277a) == null) goto L13;
            BrowserView.d(this.f54277a).a();     // Catch: Throwable -> L7
        L13:
            return true;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView r3, String r4) {
            q0.c("BrowserView", "js大跳! = " + r4);
            BrowserView.b(this.f54277a).getItem(com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar.BACKWARD).setEnabled(true);
            BrowserView.b(this.f54277a).getItem(com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar.FORWARD).setEnabled(false);
            if (BrowserView.d(this.f54277a) != null) goto L5;
            return false;
        L5:
            return BrowserView.d(this.f54277a).shouldOverrideUrlLoading(r3, r4);
        }
    }

    class c extends WebChromeClient {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ BrowserView f54278a;

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ c f54279a;

            a(c r3) {
                this.f54279a = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                BrowserView.e(this.f54279a.f54278a).setVisible(false);
            }
        }

        c(BrowserView r3) {
            this.f54278a = r3;
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsAlert(WebView r3, String r4, String r5, JsResult r6) {
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsConfirm(WebView r3, String r4, String r5, JsResult r6) {
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsPrompt(WebView r3, String r4, String r5, String r6, JsPromptResult r7) {
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView r3, int r4) {
            if (r4 != 100) goto L6;
            BrowserView.e(this.f54278a).setProgressState(7);
            new Handler().postDelayed(new a(this), 200);
            return;
        }
    }

    class d extends WebChromeClient {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ BrowserView f54280a;

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ d f54281a;

            a(d r3) {
                this.f54281a = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                BrowserView.e(this.f54281a.f54280a).setVisible(false);
            }
        }

        d(BrowserView r3) {
            this.f54280a = r3;
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView r3, int r4) {
            if (r4 != 100) goto L6;
            BrowserView.e(this.f54280a).setProgressState(7);
            new Handler().postDelayed(new a(this), 200);
            return;
        }
    }

    public interface e {
        void a();

        void a(WebView r3, String r4);

        void onPageFinished(WebView r3, String r4);

        void onPageStarted(WebView r3, String r4, Bitmap r5);

        void onReceivedError(WebView r3, int r4, String r5, String r6);

        boolean shouldOverrideUrlLoading(WebView r3, String r4);
    }

    public BrowserView(Context r3, CampaignEx r4) {
        super(r3);
        this.f54270a = r4;
        init();
    }

    static /* synthetic */ WebView a(BrowserView r3) {
        return r3.f54273d;
    }

    static /* synthetic */ ToolBar b(BrowserView r3) {
        return r3.f54275f;
    }

    static /* synthetic */ String c(BrowserView r3) {
        return r3.f54271b;
    }

    static /* synthetic */ e d(BrowserView r3) {
        return r3.f54272c;
    }

    static /* synthetic */ ProgressBar e(BrowserView r3) {
        return r3.f54274e;
    }

    private WebView getWebView() {
        WebView r3 = new WebView(getContext());
        WebSettings r4 = r3.getSettings();     // Catch: Throwable -> L10
        r4.setJavaScriptEnabled(true);     // Catch: Throwable -> L10
        r4.setCacheMode(-1);     // Catch: Throwable -> L10
        r4.setAllowFileAccess(true);     // Catch: Throwable -> L10
        r4.setBuiltInZoomControls(true);     // Catch: Throwable -> L10
        r4.setJavaScriptCanOpenWindowsAutomatically(true);     // Catch: Throwable -> L10
        r4.setDomStorageEnabled(true);     // Catch: Throwable -> L10
        r4.setSupportZoom(false);     // Catch: Throwable -> L10
        r4.setSavePassword(false);     // Catch: Throwable -> L10
        r4.setDatabaseEnabled(true);     // Catch: Throwable -> L10
        r4.setUseWideViewPort(true);     // Catch: Throwable -> L10
        r4.setLoadWithOverviewMode(true);     // Catch: Throwable -> L10
        r4.setRenderPriority(WebSettings.RenderPriority.HIGH);     // Catch: Throwable -> L10
        if (Build.VERSION.SDK_INT >= 26) goto L30;
    L12:
        r4.setMediaPlaybackRequiresUserGesture(false);     // Catch: Throwable -> L10
        r4.setAllowFileAccessFromFileURLs(false);     // Catch: Throwable -> L10
        r4.setAllowUniversalAccessFromFileURLs(false);     // Catch: Throwable -> L10
        r4.setMixedContentMode(0);     // Catch: Throwable -> L10 Exception -> L15
    L17:
        r4.setDatabaseEnabled(true);     // Catch: Throwable -> L10
        String r5 = getContext().getDir("database", 0).getPath();     // Catch: Throwable -> L10
        r4.setDatabasePath(r5);     // Catch: Throwable -> L10
        r4.setGeolocationEnabled(true);     // Catch: Throwable -> L10
        r4.setGeolocationDatabasePath(r5);     // Catch: Throwable -> L10
        Method r6 = WebSettings.class.getDeclaredMethod("setDisplayZoomControls", new Class[]{Boolean.TYPE});     // Catch: Throwable -> L10 Exception -> L20
        r6.setAccessible(true);     // Catch: Throwable -> L10 Exception -> L20
        r6.invoke(r4, new Object[]{Boolean.FALSE});     // Catch: Throwable -> L10 Exception -> L20
    L24:
        r3.setDownloadListener(new com.mbridge.msdk.foundation.same.webview.a(this.f54270a));
        r3.setWebViewClient(new b(this));
        if (m0.s() > 10) goto L27;
        WebChromeClient r7 = new c(this);
    L28:
        r3.setWebChromeClient(r7);
        return r3;
    L27:
        r7 = new d(this);
        goto L28
    L20:
        e = move-exception;
        q0.b("BrowserView", e.getMessage());     // Catch: Throwable -> L10
        goto L24
    L15:
        e = move-exception;
        q0.b("BrowserView", e.getMessage());     // Catch: Throwable -> L10
        goto L17
    L30:
        androidx.webkit.internal.b.a(r4, false);     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        q0.b("BrowserView", th.getMessage());     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        q0.b("BrowserView", th.getMessage());
        goto L24
    }

    public void destroy() {
        WebView r3 = this.f54273d;     // Catch: Throwable -> L6
        if (r3 == null) goto L8;
        r3.setWebViewClient(null);     // Catch: Throwable -> L6
        this.f54273d.destroy();     // Catch: Throwable -> L6
        this.f54273d = null;     // Catch: Throwable -> L6
        removeAllViews();     // Catch: Throwable -> L6
        return;
    L8:
        return;
    L6:
        th = move-exception;
        q0.b("BrowserView", th.getMessage());
    }

    public void init() {
        setOrientation(1);
        setGravity(17);
        a();
        this.f54274e.initResource(true);
        this.f54275f.getItem(com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar.BACKWARD).setEnabled(false);
        this.f54275f.getItem(com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar.FORWARD).setEnabled(false);
        this.f54275f.setOnItemClickListener(new a(this));
    }

    public void loadUrl(String r3) {
        WebView r4 = this.f54273d;
        if (r4 == null) goto L6;
        r4.loadUrl(r3);
        return;
    }

    public void setListener(e r3) {
        this.f54272c = r3;
    }

    public void setWebView(WebView r3) {
        this.f54273d = r3;
    }

    static /* synthetic */ String a(BrowserView r3, String r4) {
        r3.f54271b = r4;
        return r4;
    }

    private void a() {
        ProgressBar r3 = new ProgressBar(getContext());
        this.f54274e = r3;
        r3.setLayoutParams(new LinearLayout.LayoutParams(-1, 4));
    L6:
        th = move-exception;
        q0.b("BrowserView", "webview is error", th);
    L11:
        this.f54275f = new ToolBar(getContext());
        int r4 = v0.a(getContext(), 40.0f);
        this.f54275f.setLayoutParams(new LinearLayout.LayoutParams(-1, r4));
        this.f54275f.setBackgroundColor(-1);
        addView(this.f54274e);
        WebView r5 = this.f54273d;
        if (r5 == null) goto L14;
        addView(r5);
    L14:
        addView(this.f54275f);
        return;
    L4:
        if (this.f54273d != null) goto L8;
        this.f54273d = getWebView();     // Catch: Throwable -> L6
    L8:
        LinearLayout.LayoutParams r6 = new LinearLayout.LayoutParams(-1, -1);     // Catch: Throwable -> L6
        r6.weight = 1.0f;     // Catch: Throwable -> L6
        this.f54273d.setLayoutParams(r6);     // Catch: Throwable -> L6
        goto L11
    }

    public BrowserView(Context r3) {
        super(r3);
        init();
    }

    public BrowserView(Context r3, AttributeSet r4) {
        super(r3, r4);
        init();
    }
}
