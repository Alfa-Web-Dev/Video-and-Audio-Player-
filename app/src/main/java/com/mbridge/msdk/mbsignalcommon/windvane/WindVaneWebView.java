package com.mbridge.msdk.mbsignalcommon.windvane;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.v0;
import com.mbridge.msdk.mbsignalcommon.base.BaseWebView;
import com.unity3d.ads.adplayer.AndroidWebViewClient;

/* JADX INFO: loaded from: classes5.dex */
public class WindVaneWebView extends BaseWebView {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected j f54959d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected b f54960e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected e f54961f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Object f54962g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Object f54963h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f54964i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private c f54965j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f54966k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f54967l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private CampaignEx f54968m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f54969n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f54970o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f54971p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f54972q;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ WindVaneWebView f54973a;

        a(WindVaneWebView r3) {
            this.f54973a = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            WindVaneWebView.a(this.f54973a, true);
            this.f54973a.destroy();
        }
    }

    public WindVaneWebView(Context r3) {
        super(r3);
        this.f54970o = false;
        this.f54971p = 0.0f;
        this.f54972q = 0.0f;
    }

    static /* synthetic */ boolean a(WindVaneWebView r3, boolean r4) {
        r3.f54970o = r4;
        return r4;
    }

    public void clearWebView() {
        if (this.f54970o == true) goto L6;
        loadUrl(AndroidWebViewClient.BLANK_PAGE);
        return;
    }

    public CampaignEx getCampaignEx() {
        return this.f54968m;
    }

    public String getCampaignId() {
        return this.f54964i;
    }

    public Object getJsObject(String r3) {
        e r4 = this.f54961f;
        if (r4 != null) goto L7;
        return null;
    L7:
        return r4.a(r3);
    }

    public String getLocalRequestId() {
        return this.f54967l;
    }

    public Object getMraidObject() {
        return this.f54963h;
    }

    public Object getObject() {
        return this.f54962g;
    }

    public String getRid() {
        return this.f54966k;
    }

    public b getSignalCommunication() {
        return this.f54960e;
    }

    public c getWebViewListener() {
        return this.f54965j;
    }

    public boolean isDestoryed() {
        return this.f54970o;
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent r8) {
        com.mbridge.msdk.mbsignalcommon.base.b r3 = this.mWebViewClient;
        if (r3 == null) goto L32;
        if ((r3.a() instanceof IntentFilter) == false) goto L32;
        String r4 = getUrl();
        if (TextUtils.isEmpty(r4) == true) goto L32;
        if (r4.contains("https://play.google.com") == false) goto L32;
        if (r8.getAction() != 0) goto L13;
        this.f54971p = r8.getRawX();
        this.f54972q = r8.getRawY();
        goto L32
    L13:
        float r5 = r8.getRawX() - this.f54971p;
        float r6 = r8.getY() - this.f54972q;
        if (r5 >= 0.0f) goto L18;
        if ((r5 * (-1.0f)) > 48) goto L32;
    L18:
        if (r5 <= 0.0f) goto L22;
        if (r5 > 48) goto L32;
    L22:
        if (r6 >= 0.0f) goto L26;
        if (((-1.0f) * r6) > 48) goto L32;
    L26:
        if (r6 > 0.0f) goto L28;
    L29:
        setClickable(false);
        return true;
    L28:
        if (r6 <= 48) goto L29;
    L32:
        return super.onTouchEvent(r8);
    }

    public void registerWindVanePlugin(Class r3) {
        e r4 = this.f54961f;
        if (r4 != null) goto L5;
        return;
    L5:
        r4.a(r3.getSimpleName(), r3);
    }

    public void release() {
        if (this.f54970o == true) goto L19;
        com.mbridge.msdk.foundation.same.report.metrics.e r3 = new com.mbridge.msdk.foundation.same.report.metrics.e();     // Catch: Exception -> L17
        r3.a("type", Integer.valueOf(this.f54969n));     // Catch: Exception -> L17
        if (this.f54968m == null) goto L19;
        com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000135", this.f54968m, r3);     // Catch: Exception -> L17
    L19:
        setVisibility(8);     // Catch: Throwable -> L11
        removeAllViews();     // Catch: Throwable -> L11
        setDownloadListener(null);     // Catch: Throwable -> L11
        this.f54962g = null;     // Catch: Throwable -> L11
        int r4 = v0.b(getContext());     // Catch: Throwable -> L11
        if (r4 != 0) goto L13;
        this.f54970o = true;     // Catch: Throwable -> L11
        destroy();     // Catch: Throwable -> L11
    L18:
        return;
    L13:
        new Handler().postDelayed(new a(this), r4 * 1000);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        th.printStackTrace();
    }

    public void setApiManagerContext(Context r3) {
        e r4 = this.f54961f;
        if (r4 == null) goto L6;
        r4.a(r3);
        return;
    }

    public void setApiManagerJSFactory(Object r3) {
        e r4 = this.f54961f;
        if (r4 == null) goto L6;
        r4.a(r3);
        return;
    }

    public void setCampaignEx(CampaignEx r3) {
        this.f54968m = r3;
    }

    public void setCampaignId(String r3) {
        this.f54964i = r3;
    }

    public void setLocalRequestId(String r3) {
        this.f54967l = r3;
    }

    public void setMraidObject(Object r3) {
        this.f54963h = r3;
    }

    public void setObject(Object r3) {
        this.f54962g = r3;
    }

    public void setRid(String r3) {
        this.f54966k = r3;
    }

    public void setSignalCommunication(b r3) {
        this.f54960e = r3;
        r3.a(this);
    }

    public void setTempTypeForMetrics(int r3) {
        this.f54969n = r3;
    }

    public void setWebViewChromeClient(j r3) {
        this.f54959d = r3;
        setWebChromeClient(r3);
    }

    public void setWebViewListener(c r3) {
        this.f54965j = r3;
        j r4 = this.f54959d;
        if (r4 == null) goto L5;
        r4.a(r3);
    L5:
        com.mbridge.msdk.mbsignalcommon.base.b r5 = this.mWebViewClient;
        if (r5 == null) goto L9;
        r5.a(r3);
        return;
    }

    public void setWebViewTransparent() {
        super.setTransparent();
    }

    @Override // com.mbridge.msdk.mbsignalcommon.base.BaseWebView
    protected void a() {
        super.a();
        getSettings().setSavePassword(false);
        getSettings().setUserAgentString(getSettings().getUserAgentString() + " WindVane/3.0.2");
        if (this.f54959d != null) goto L5;
        this.f54959d = new j(this);
    L5:
        setWebViewChromeClient(this.f54959d);
        k r3 = new k();
        this.mWebViewClient = r3;
        setWebViewClient(r3);
        if (this.f54960e != null) goto L8;
        b r4 = new h(this.f54859a);
        this.f54960e = r4;
        setSignalCommunication(r4);
    L8:
        this.f54961f = new e(this.f54859a, this);
    }

    public WindVaneWebView(Context r3, AttributeSet r4) {
        super(r3, r4);
        this.f54970o = false;
        this.f54971p = 0.0f;
        this.f54972q = 0.0f;
    }

    public WindVaneWebView(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.f54970o = false;
        this.f54971p = 0.0f;
        this.f54972q = 0.0f;
    }
}
