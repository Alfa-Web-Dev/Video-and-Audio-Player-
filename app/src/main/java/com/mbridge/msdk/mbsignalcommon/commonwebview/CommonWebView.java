package com.mbridge.msdk.mbsignalcommon.commonwebview;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.foundation.tools.v0;
import com.mbridge.msdk.foundation.webview.ProgressBar;
import com.mbridge.msdk.mbsignalcommon.base.BaseWebView;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class CommonWebView extends LinearLayout {
    public static int DEFAULT_JUMP_TIMEOUT = 10000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f54888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f54889b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected ToolBar f54890c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected ToolBar f54891d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected ProgressBar f54892e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private RelativeLayout f54893f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private View.OnClickListener f54894g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.mbridge.msdk.mbsignalcommon.commonwebview.b f54895h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.mbridge.msdk.mbsignalcommon.commonwebview.a f54896i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected BaseWebView f54897j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View.OnClickListener f54898k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private View.OnClickListener f54899l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private View.OnClickListener f54900m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private View.OnClickListener f54901n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Handler f54902o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f54903p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private WebViewClient f54904q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f54905r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private i f54906s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f54907t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Runnable f54908u;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CommonWebView f54909a;

        a(CommonWebView r3) {
            this.f54909a = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            q0.b("CommonWebView", "webview js!！超时上限：" + CommonWebView.a(this.f54909a) + "ms");
            if (CommonWebView.b(this.f54909a) == null) goto L6;
            CommonWebView.a(this.f54909a, false);
            CommonWebView.b(this.f54909a).a(CommonWebView.f(this.f54909a));
            return;
        }
    }

    class b extends WebViewClient {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CommonWebView f54910a;

        b(CommonWebView r3) {
            this.f54910a = r3;
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView r3, String r4, Bitmap r5) {
            q0.c("CommonWebView", "newProgress! 开始! = " + r4);
            this.f54910a.f54892e.setVisible(true);
            this.f54910a.f54892e.setProgressState(5);
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView r3, RenderProcessGoneDetail r4) {
            if (r3 != null) goto L16;
        L15:
            return true;
        L16:
            ViewGroup r5 = (ViewGroup) r3.getParent();     // Catch: Throwable -> L7
            if (r5 == null) goto L10;
            r5.removeView(r3);     // Catch: Throwable -> L7
        L10:
            if ((r3 instanceof WindVaneWebView) == false) goto L12;
            ((WindVaneWebView) r3).release();     // Catch: Throwable -> L7
            goto L15
        L12:
            r3.destroy();     // Catch: Throwable -> L7
        L7:
            th = move-exception;
            q0.b("CommonWebView", th.getMessage());
            goto L15
        }
    }

    class c extends WebChromeClient {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CommonWebView f54911a;

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ c f54912a;

            a(c r3) {
                this.f54912a = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f54912a.f54911a.f54892e.setVisible(false);
            }
        }

        c(CommonWebView r3) {
            this.f54911a = r3;
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView r3, int r4) {
            q0.c("CommonWebView", "newProgress! = " + r4);
            if (r4 != 100) goto L6;
            this.f54911a.f54892e.setProgressState(7);
            new Handler().postDelayed(new a(this), 200);
            return;
        }
    }

    class d implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CommonWebView f54913a;

        d(CommonWebView r3) {
            this.f54913a = r3;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r6) {
            BaseWebView r3 = this.f54913a.f54897j;
            if (r3 == null) goto L41;
            r3.stopLoading();
            String r4 = (String) r6.getTag();
            if (TextUtils.equals(r4, ToolBar.BACKWARD) == false) goto L14;
            this.f54913a.f54891d.getItem(ToolBar.FORWARD).setEnabled(true);
            if (this.f54913a.f54897j.canGoBack() == false) goto L9;
            this.f54913a.f54897j.goBack();
        L9:
            this.f54913a.f54891d.getItem(ToolBar.BACKWARD).setEnabled(this.f54913a.f54897j.canGoBack());
            if (CommonWebView.g(this.f54913a) == null) goto L42;
            CommonWebView.g(this.f54913a).onClick(r6);
            return;
        L42:
            return;
        L14:
            if (TextUtils.equals(r4, ToolBar.FORWARD) == false) goto L23;
            this.f54913a.f54891d.getItem(ToolBar.BACKWARD).setEnabled(true);
            if (this.f54913a.f54897j.canGoForward() == false) goto L18;
            this.f54913a.f54897j.goForward();
        L18:
            this.f54913a.f54891d.getItem(ToolBar.FORWARD).setEnabled(this.f54913a.f54897j.canGoForward());
            if (CommonWebView.h(this.f54913a) == null) goto L43;
            CommonWebView.h(this.f54913a).onClick(r6);
            return;
        L43:
            return;
        L23:
            if (TextUtils.equals(r4, ToolBar.REFRESH) == false) goto L29;
            this.f54913a.f54891d.getItem(ToolBar.BACKWARD).setEnabled(this.f54913a.f54897j.canGoBack());
            this.f54913a.f54891d.getItem(ToolBar.FORWARD).setEnabled(this.f54913a.f54897j.canGoForward());
            this.f54913a.f54897j.reload();
            if (CommonWebView.i(this.f54913a) == null) goto L44;
            CommonWebView.i(this.f54913a).onClick(r6);
            return;
        L44:
            return;
        L29:
            if (TextUtils.equals(r4, ToolBar.EXITS) == false) goto L35;
            if (CommonWebView.j(this.f54913a) == null) goto L45;
            CommonWebView.j(this.f54913a).onClick(r6);
            return;
        L45:
            return;
        L35:
            if (TextUtils.equals(r4, ToolBar.OPEN_BY_BROWSER) == true) goto L37;
            return;
        L37:
            if (CommonWebView.k(this.f54913a) == null) goto L39;
            CommonWebView.k(this.f54913a).onClick(r6);
        L39:
            com.mbridge.msdk.click.c.c(this.f54913a.getContext(), this.f54913a.f54897j.getUrl());
            return;
        }
    }

    class e extends WebViewClient {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CommonWebView f54914a;

        e(CommonWebView r3) {
            this.f54914a = r3;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView r3, String r4) {
            this.f54914a.f54891d.getItem(ToolBar.BACKWARD).setEnabled(true);
            this.f54914a.f54891d.getItem(ToolBar.FORWARD).setEnabled(false);
            return false;
        }
    }

    class f extends WebViewClient {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CommonWebView f54915a;

        f(CommonWebView r3) {
            this.f54915a = r3;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView r3, String r4) {
            if (u0.a.b(r4) == false) goto L6;
            u0.a.a(this.f54915a.getContext(), r4, null);
        L6:
            return CommonWebView.a(this.f54915a, r3, r4);
        }
    }

    class g extends WebViewClient {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CommonWebView f54916a;

        g(CommonWebView r3) {
            this.f54916a = r3;
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView r3, String r4) {
            CommonWebView.a(this.f54916a, false);
            CommonWebView.d(this.f54916a);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView r3, String r4, Bitmap r5) {
            CommonWebView.a(this.f54916a, r4);
            if (CommonWebView.e(this.f54916a) == true) goto L6;
            CommonWebView.a(this.f54916a, true);
            CommonWebView.c(this.f54916a);
            return;
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView r3, int r4, String r5, String r6) {
            CommonWebView.a(this.f54916a, false);
            CommonWebView.d(this.f54916a);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView r3, String r4) {
            CommonWebView.a(this.f54916a, r4);
            if (CommonWebView.e(this.f54916a) == false) goto L5;
            CommonWebView.d(this.f54916a);
        L5:
            CommonWebView.a(this.f54916a, true);
            CommonWebView.c(this.f54916a);
            return false;
        }
    }

    public interface h {
        void a();
    }

    public interface i {
        void a(String r3);
    }

    static {
    }

    public CommonWebView(Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.f54908u = new a(this);
        init();
    }

    static /* synthetic */ int a(CommonWebView r3) {
        return r3.f54903p;
    }

    static /* synthetic */ i b(CommonWebView r3) {
        return r3.f54906s;
    }

    static /* synthetic */ void c(CommonWebView r3) {
        r3.c();
    }

    static /* synthetic */ void d(CommonWebView r3) {
        r3.a();
    }

    static /* synthetic */ boolean e(CommonWebView r3) {
        return r3.f54907t;
    }

    static /* synthetic */ String f(CommonWebView r3) {
        return r3.f54905r;
    }

    static /* synthetic */ View.OnClickListener g(CommonWebView r3) {
        return r3.f54898k;
    }

    static /* synthetic */ View.OnClickListener h(CommonWebView r3) {
        return r3.f54899l;
    }

    static /* synthetic */ View.OnClickListener i(CommonWebView r3) {
        return r3.f54900m;
    }

    static /* synthetic */ View.OnClickListener j(CommonWebView r3) {
        return r3.f54894g;
    }

    static /* synthetic */ View.OnClickListener k(CommonWebView r3) {
        return r3.f54901n;
    }

    public void addWebChromeClient(WebChromeClient r3) {
        this.f54896i.a(r3);
    }

    public void addWebViewClient(WebViewClient r3) {
        this.f54895h.a(r3);
    }

    public View findToolBarButton(String r3) {
        ToolBar r4 = this.f54890c;
        if (r4 == null) goto L5;
        View r5 = r4.getItem(r3);
    L6:
        if (r5 != null) goto L11;
        ToolBar r6 = this.f54891d;
        if (r6 == null) goto L11;
        return r6.getItem(r3);
    L11:
        return r5;
    L5:
        r5 = null;
        goto L6
    }

    public String getUrl() {
        BaseWebView r3 = this.f54897j;
        if (r3 != null) goto L7;
        return "";
    L7:
        return r3.getUrl();
    }

    public WebView getWebView() {
        return this.f54897j;
    }

    public void hideCustomizedToolBar() {
        ToolBar r3 = this.f54890c;
        if (r3 == null) goto L6;
        r3.setVisibility(8);
        return;
    }

    public void hideDefaultToolBar() {
        ToolBar r3 = this.f54891d;
        if (r3 == null) goto L6;
        r3.setVisibility(8);
        return;
    }

    public void hideToolBarButton(String r3) {
        View r4 = findToolBarButton(r3);
        if (r4 == null) goto L6;
        r4.setVisibility(8);
        return;
    }

    public void hideToolBarTitle() {
        this.f54890c.hideTitle();
    }

    public void init() {
        setOrientation(1);
        setGravity(17);
        this.f54893f = new RelativeLayout(getContext());
        LinearLayout.LayoutParams r3 = new LinearLayout.LayoutParams(-1, -1);
        r3.weight = 1.0f;
        addView(this.f54893f, r3);
        this.f54888a = v0.a(getContext(), 40.0f);
        this.f54889b = v0.a(getContext(), 40.0f);
        this.f54895h = new com.mbridge.msdk.mbsignalcommon.commonwebview.b();
        this.f54896i = new com.mbridge.msdk.mbsignalcommon.commonwebview.a();
        initWebview();
    }

    public void initWebview() {
    L5:
        th = move-exception;
        q0.b("CommonWebView", "webview is error", th);
    L10:
        this.f54893f.addView(this.f54897j);
        return;
    L3:
        if (this.f54897j != null) goto L7;
        this.f54897j = new BaseWebView(getContext());     // Catch: Throwable -> L5
    L7:
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(-1, -1);     // Catch: Throwable -> L5
        r3.addRule(10);     // Catch: Throwable -> L5
        this.f54897j.setLayoutParams(r3);     // Catch: Throwable -> L5
        BaseWebView r4 = this.f54897j;     // Catch: Throwable -> L5
        com.mbridge.msdk.mbsignalcommon.base.b r5 = r4.mWebViewClient;     // Catch: Throwable -> L5
        r4.setWebViewClient(this.f54895h);     // Catch: Throwable -> L5
        this.f54897j.setWebChromeClient(this.f54896i);     // Catch: Throwable -> L5
        addWebViewClient(r5);     // Catch: Throwable -> L5
        goto L10
    }

    public void loadUrl(String r3) {
        this.f54897j.loadUrl(r3);
        if (this.f54904q == null) goto L6;
        c();
        return;
    }

    public void onBackwardClicked(View.OnClickListener r3) {
        this.f54898k = r3;
    }

    public void onForwardClicked(View.OnClickListener r3) {
        this.f54899l = r3;
    }

    public void onOpenByBrowserClicked(View.OnClickListener r3) {
        this.f54901n = r3;
    }

    public void onRefreshClicked(View.OnClickListener r3) {
        this.f54900m = r3;
    }

    public void removeWebChromeClient(WebChromeClient r3) {
        this.f54896i.b(r3);
    }

    public void removeWebViewClient(WebViewClient r3) {
        this.f54895h.b(r3);
    }

    public void setCustomizedToolBarFloating() {
        ((ViewGroup) this.f54890c.getParent()).removeView(this.f54890c);
        this.f54893f.addView(this.f54890c);
    }

    public void setCustomizedToolBarUnfloating() {
        ((ViewGroup) this.f54890c.getParent()).removeView(this.f54890c);
        addView(this.f54890c, 0);
    }

    public void setExitsClickListener(View.OnClickListener r3) {
        this.f54894g = r3;
    }

    public void setPageLoadTimtout(int r3) {
        this.f54903p = r3;
        if (this.f54902o != null) goto L6;
        this.f54902o = new Handler(Looper.getMainLooper());
    L6:
        if (this.f54904q != null) goto L9;
        g r4 = new g(this);
        this.f54904q = r4;
        addWebViewClient(r4);
        return;
    }

    public void setPageLoadTimtoutListener(i r3) {
        this.f54906s = r3;
    }

    public void setToolBarTitle(String r3, int r4) {
        this.f54890c.setTitle(r3, r4);
    }

    public void setWebChromeClient(WebChromeClient r3) {
        addWebChromeClient(r3);
    }

    public void setWebViewClient(WebViewClient r3) {
        addWebViewClient(r3);
    }

    public void showCustomizedToolBar() {
        ToolBar r3 = this.f54890c;
        if (r3 == null) goto L6;
        r3.setVisibility(0);
        return;
    }

    public void showDefaultToolBar() {
        ToolBar r3 = this.f54891d;
        if (r3 == null) goto L6;
        r3.setVisibility(0);
        return;
    }

    public void showToolBarButton(String r3) {
        View r4 = findToolBarButton(r3);
        if (r4 == null) goto L6;
        r4.setVisibility(0);
        return;
    }

    public void showToolBarTitle() {
        this.f54890c.showTitle();
    }

    public void useCustomizedToolBar(ArrayList<ToolBar.b> r3, boolean r4) {
        a(r3, r4);
    }

    public void useDeeplink() {
        addWebViewClient(new f(this));
    }

    public void useDefaultToolBar() {
        b();
    }

    public void useProgressBar() {
        ProgressBar r3 = new ProgressBar(getContext());
        this.f54892e = r3;
        r3.setLayoutParams(new LinearLayout.LayoutParams(-1, 4));
        addWebViewClient(new b(this));
        addWebChromeClient(new c(this));
        addView(this.f54892e);
        this.f54892e.initResource(true);
    }

    static /* synthetic */ boolean a(CommonWebView r3, boolean r4) {
        r3.f54907t = r4;
        return r4;
    }

    private void b() {
        if (this.f54891d == null) goto L5;
        return;
    L5:
        this.f54891d = new ToolBar(getContext());
        LinearLayout.LayoutParams r3 = new LinearLayout.LayoutParams(-1, this.f54889b);
        r3.bottomMargin = 0;
        this.f54891d.setLayoutParams(r3);
        this.f54891d.setBackgroundColor(-1);
        this.f54891d.setOnItemClickListener(new d(this));
        addWebViewClient(new e(this));
        addView(this.f54891d);
    }

    private void c() {
        this.f54902o.postDelayed(this.f54908u, this.f54903p);
    }

    public void setToolBarTitle(String r3) {
        this.f54890c.setTitle(r3);
    }

    public void useCustomizedToolBar(ArrayList<ToolBar.b> r3) {
        a(r3, false);
    }

    static /* synthetic */ String a(CommonWebView r3, String r4) {
        r3.f54905r = r4;
        return r4;
    }

    public CommonWebView(Context r3, @Nullable AttributeSet r4) {
        super(r3, r4);
        this.f54908u = new a(this);
        init();
    }

    static /* synthetic */ boolean a(CommonWebView r3, WebView r4, String r5) {
        return r3.a(r4, r5);
    }

    private void a(ArrayList<ToolBar.b> r4, boolean r5) {
        if (this.f54890c == null) goto L5;
        return;
    L5:
        ToolBar.a r3 = new ToolBar.a();
        r3.a(40);
        r3.b(80);
        ToolBar r6 = new ToolBar(getContext(), r3, r4);
        this.f54890c = r6;
        r6.setBackgroundColor(Color.argb(153, 255, 255, 255));
        if (r5 == false) goto L9;
        RelativeLayout.LayoutParams r7 = new RelativeLayout.LayoutParams(-1, this.f54888a);
        r7.addRule(10);
        this.f54890c.setLayoutParams(r7);
        this.f54893f.addView(this.f54890c);
        return;
    L9:
        LinearLayout.LayoutParams r8 = new LinearLayout.LayoutParams(-1, this.f54888a);
        this.f54890c.setLayoutParams(r8);
        addView(this.f54890c, 0);
    }

    public CommonWebView(Context r3) {
        super(r3);
        this.f54908u = new a(this);
        init();
    }

    private boolean a(WebView r9, String r10) {
        boolean r3 = false;
    L35:
        th = move-exception;
        q0.b("CommonWebView", th.getMessage());
        return false;
    L4:
        if (TextUtils.isEmpty(r10) == false) goto L6;
        return false;
    L6:
        Uri r4 = Uri.parse(r10);     // Catch: Throwable -> L35
        if (r4.getScheme().equals("http") == false) goto L9;
    L50:
        return false;
    L9:
        if (r4.getScheme().equals("https") == true) goto L50;
        if (r4.getScheme().equals("intent") == false) goto L38;
        Intent r5 = Intent.parseUri(r10, 1);     // Catch: Throwable -> L35
        String r6 = r5.getPackage();     // Catch: Throwable -> L20
        if (TextUtils.isEmpty(r6) == false) goto L17;
    L54:
        String r7 = r5.getStringExtra("browser_fallback_url");     // Catch: Throwable -> L30
        if (TextUtils.isEmpty(r7) == true) goto L38;
        Uri r8 = Uri.parse(r10);     // Catch: Throwable -> L30
        if (r8.getScheme().equals("http") == false) goto L27;
    L32:
        r9.loadUrl(r7);     // Catch: Throwable -> L30
        return false;
    L27:
        if (r8.getScheme().equals("https") == true) goto L32;
        r10 = r7;
    L30:
        th = move-exception;
        q0.b("CommonWebView", th.getMessage());     // Catch: Throwable -> L35
        goto L38
    L17:
        if (getContext().getPackageManager().getLaunchIntentForPackage(r6) == null) goto L54;
        r5.setComponent(null);     // Catch: Throwable -> L20
        r5.setSelector(null);     // Catch: Throwable -> L20
        r5.setFlags(268435456);     // Catch: Throwable -> L20
        getContext().startActivity(r5);     // Catch: Throwable -> L20
        return true;
    L20:
        th = move-exception;
        q0.b("CommonWebView", th.getMessage());     // Catch: Throwable -> L35
    L38:
        if (com.mbridge.msdk.click.c.d(getContext(), r10) == false) goto L42;
        q0.b("CommonWebView", "openDeepLink");     // Catch: Throwable -> L35
        return true;
    L42:
        if (TextUtils.isEmpty(r10) == true) goto L50;
        if (r10.startsWith("http") == false) goto L46;
    L47:
        r3 = true;
    L49:
        return !r3;
    L46:
        if (r10.startsWith("https") == false) goto L49;
        goto L47
    }

    private void a() {
        this.f54902o.removeCallbacks(this.f54908u);
    }
}
