package com.mbridge.msdk.mbsignalcommon.commonwebview;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class CollapsibleWebView extends CommonWebView {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private CopyOnWriteArrayList<CommonWebView.h> f54877v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private CopyOnWriteArrayList<CommonWebView.h> f54878w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private CopyOnWriteArrayList<e> f54879x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private String f54880y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private String f54881z;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CollapsibleWebView f54882a;

        a(CollapsibleWebView r3) {
            this.f54882a = r3;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            this.f54882a.hideToolBarButton("doCollapse");
            this.f54882a.showToolBarButton("doSpand");
            CollapsibleWebView.a(this.f54882a);
        }
    }

    class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CollapsibleWebView f54883a;

        b(CollapsibleWebView r3) {
            this.f54883a = r3;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            this.f54883a.hideToolBarButton("doSpand");
            this.f54883a.showToolBarButton("doCollapse");
            CollapsibleWebView.b(this.f54883a);
        }
    }

    class c implements CommonWebView.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CollapsibleWebView f54884a;

        c(CollapsibleWebView r3) {
            this.f54884a = r3;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.commonwebview.CommonWebView.i
        public void a(String r3) {
            CollapsibleWebView r4 = this.f54884a;
            CollapsibleWebView.a(r4, r4.f54897j, r3);
        }
    }

    class d extends WebViewClient {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Boolean f54885a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f54886b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CollapsibleWebView f54887c;

        d(CollapsibleWebView r3) {
            this.f54887c = r3;
            this.f54885a = Boolean.FALSE;
            this.f54886b = "";
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView r3, String r4) {
            if (this.f54885a.booleanValue() == true) goto L6;
            CollapsibleWebView.b(this.f54887c, r3, r4);
            this.f54885a = Boolean.FALSE;
            return;
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView r3, String r4, Bitmap r5) {
            if (TextUtils.isEmpty(r4) == true) goto L6;
            this.f54886b = r4;
            return;
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView r3, int r4, String r5, String r6) {
            HashMap r7 = new HashMap();
            r7.put("type", "error");
            r7.put("url", r6);
            r7.put("description", r5);
            if (this.f54885a.booleanValue() == false) goto L5;
        L7:
            CollapsibleWebView.b(this.f54887c, r3, r7);
            return;
        L5:
            if (this.f54886b.equals(r6) == false) goto L7;
            this.f54885a = Boolean.TRUE;
            CollapsibleWebView.a(this.f54887c, r3, r7);
            goto L7
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpError(WebView r4, WebResourceRequest r5, WebResourceResponse r6) {
            HashMap r3 = new HashMap();
            r3.put("type", "http");
            String r7 = r5.getUrl() + "";
            r3.put("url", r7);
            r3.put("statusCode", r6.getStatusCode() + "");
            r3.put("description", "http error");
            if (this.f54885a.booleanValue() == false) goto L5;
        L9:
            CollapsibleWebView.b(this.f54887c, r4, r3);
            return;
        L5:
            if (this.f54886b.equals(r7) == false) goto L7;
        L8:
            this.f54885a = Boolean.TRUE;
            CollapsibleWebView.a(this.f54887c, r4, r3);
            goto L9
        L7:
            if (TextUtils.isEmpty(this.f54886b) == false) goto L9;
            goto L8
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView r3, SslErrorHandler r4, SslError r5) {
            HashMap r6 = new HashMap();
            r6.put("type", "ssl");
            r6.put("url", r5.getUrl());
            r6.put("description", "ssl error");
            if (this.f54885a.booleanValue() == false) goto L5;
        L7:
            CollapsibleWebView.b(this.f54887c, r3, r6);
            return;
        L5:
            if (this.f54886b.equals(r5.getUrl() + "") == false) goto L7;
            this.f54885a = Boolean.TRUE;
            CollapsibleWebView.a(this.f54887c, r3, r6);
            goto L7
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView r3, RenderProcessGoneDetail r4) {
            q0.b("CollapsibleWebView", "WebView called onRenderProcessGone");
            return true;
        }
    }

    public interface e {
        void a(View r3, String r4);

        void a(View r3, Map<String, String> r4);

        void b(View r3, String r4);

        void b(View r3, Map<String, String> r4);
    }

    public CollapsibleWebView(Context r3) {
        super(r3);
    }

    static /* synthetic */ void a(CollapsibleWebView r3) {
        r3.d();
    }

    static /* synthetic */ void b(CollapsibleWebView r3) {
        r3.e();
    }

    private void d() {
        Iterator<CommonWebView.h> r3 = this.f54877v.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        r3.next().a();
        goto L4
    }

    private void e() {
        Iterator<CommonWebView.h> r3 = this.f54878w.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        r3.next().a();
        goto L4
    }

    private ToolBar.b getCollapseButton() {
        return new ToolBar.b("doCollapse").a(false).a("mbridge_arrow_down_white_blackbg").a(new a(this));
    }

    private ToolBar.b getExpandButton() {
        return new ToolBar.b("doSpand").a("mbridge_arrow_up_black").a(new b(this));
    }

    public String getCollapseIconName() {
        return this.f54880y;
    }

    public String getExpandIconName() {
        return this.f54881z;
    }

    @Override // com.mbridge.msdk.mbsignalcommon.commonwebview.CommonWebView
    public void init() {
        super.init();
        this.f54877v = new CopyOnWriteArrayList();
        this.f54878w = new CopyOnWriteArrayList();
        this.f54879x = new CopyOnWriteArrayList();
        this.f54880y = "mbridge_arrow_down_white_blackbg";
        this.f54881z = "mbridge_arrow_up_white";
        useDeeplink();
        initWebViewListener();
        useProgressBar();
        ArrayList<ToolBar.b> r3 = new ArrayList();
        r3.add(getCollapseButton());
        r3.add(getExpandButton());
        useDefaultToolBar();
        useCustomizedToolBar(r3, true);
    }

    public void initWebViewListener() {
        setPageLoadTimtoutListener(new c(this));
        setPageLoadTimtout(CommonWebView.DEFAULT_JUMP_TIMEOUT);
        addWebViewClient(new d(this));
    }

    public void setCollapseIconName(String r3) {
        this.f54880y = r3;
    }

    public void setCollapseListener(CommonWebView.h r3) {
        this.f54877v.add(r3);
    }

    public void setCustomizedToolBarMarginWidthPixel(int r3, int r4, int r5, int r6) {
        RelativeLayout.LayoutParams r7 = (RelativeLayout.LayoutParams) this.f54890c.getLayoutParams();
        r7.setMargins(r3, r4, r5, r6);
        this.f54890c.setLayoutParams(r7);
    }

    public void setExpandIconName(String r3) {
        this.f54881z = r3;
    }

    public void setExpandListener(CommonWebView.h r3) {
        this.f54878w.add(r3);
    }

    public void setPageLoadListener(e r3) {
        this.f54879x.add(r3);
    }

    public CollapsibleWebView(Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
    }

    static /* synthetic */ void a(CollapsibleWebView r3, View r4, String r5) {
        r3.b(r4, r5);
    }

    static /* synthetic */ void b(CollapsibleWebView r3, View r4, String r5) {
        r3.a(r4, r5);
    }

    public CollapsibleWebView(Context r3, @Nullable AttributeSet r4) {
        super(r3, r4);
    }

    static /* synthetic */ void a(CollapsibleWebView r3, View r4, Map r5) {
        r3.b(r4, r5);
    }

    static /* synthetic */ void b(CollapsibleWebView r3, View r4, Map r5) {
        r3.a(r4, r5);
    }

    private void a(View r3, String r4) {
        Iterator<e> r5 = this.f54879x.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r5.next().a(r3, r4);
        goto L4
    }

    private void b(View r3, Map<String, String> r4) {
        Iterator<e> r5 = this.f54879x.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r5.next().b(r3, r4);
        goto L4
    }

    private void a(View r3, Map<String, String> r4) {
        Iterator<e> r5 = this.f54879x.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r5.next().a(r3, r4);
        goto L4
    }

    private void b(View r3, String r4) {
        Iterator<e> r5 = this.f54879x.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r5.next().b(r3, r4);
        goto L4
    }
}
