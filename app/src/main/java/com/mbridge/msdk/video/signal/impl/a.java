package com.mbridge.msdk.video.signal.impl;

import android.app.Activity;
import com.iab.omid.library.mmadbridge.adsession.AdEvents;
import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.iab.omid.library.mmadbridge.adsession.media.MediaEvents;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.out.Campaign;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a implements com.mbridge.msdk.video.signal.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected boolean f58271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected boolean f58272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f58273c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f58274d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f58275e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected int f58276f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected int f58277g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected int f58278h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected int f58279i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected String f58280j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected com.mbridge.msdk.videocommon.setting.c f58281k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected com.mbridge.msdk.click.a f58282l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public com.mbridge.msdk.video.signal.a.InterfaceC0339a f58283m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected int f58284n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected int f58285o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private AdSession f58286p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private MediaEvents f58287q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private AdEvents f58288r;

    /* JADX INFO: renamed from: com.mbridge.msdk.video.signal.impl.a$a, reason: collision with other inner class name */
    public static class C0340a implements com.mbridge.msdk.video.signal.a.InterfaceC0339a {
        public C0340a() {
        }

        @Override // com.mbridge.msdk.video.signal.a.InterfaceC0339a
        public void a(boolean r3) {
            q0.a("DefaultJSCommon", "onStartInstall");
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public void onDismissLoading(Campaign r3) {
            q0.a("DefaultJSCommon", "onDismissLoading,campaign:" + r3);
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public void onDownloadFinish(Campaign r3) {
            q0.a("DefaultJSCommon", "onDownloadFinish,campaign:" + r3);
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public void onDownloadProgress(int r3) {
            q0.a("DefaultJSCommon", "onDownloadProgress,progress:" + r3);
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public void onDownloadStart(Campaign r3) {
            q0.a("DefaultJSCommon", "onDownloadStart,campaign:" + r3);
        }

        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public void onFinishRedirection(Campaign r3, String r4) {
            q0.a("DefaultJSCommon", "onFinishRedirection,campaign:" + r3 + ",url:" + r4);
        }

        @Override // com.mbridge.msdk.video.signal.a.InterfaceC0339a
        public void onInitSuccess() {
            q0.a("DefaultJSCommon", "onInitSuccess");
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public boolean onInterceptDefaultLoadingDialog() {
            q0.a("DefaultJSCommon", "onInterceptDefaultLoadingDialog");
            return false;
        }

        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public void onRedirectionFailed(Campaign r3, String r4) {
            q0.a("DefaultJSCommon", "onFinishRedirection,campaign:" + r3 + ",url:" + r4);
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public void onShowLoading(Campaign r3) {
            q0.a("DefaultJSCommon", "onShowLoading,campaign:" + r3);
        }

        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public void onStartRedirection(Campaign r3, String r4) {
            q0.a("DefaultJSCommon", "onStartRedirection,campaign:" + r3 + ",url:" + r4);
        }

        @Override // com.mbridge.msdk.video.signal.a.InterfaceC0339a
        public void a(int r3, String r4) {
            q0.a("DefaultJSCommon", "onH5Error,code:" + r3 + "，msg:" + r4);
        }

        @Override // com.mbridge.msdk.video.signal.a.InterfaceC0339a
        public void a() {
            q0.a("DefaultJSCommon", "videoLocationReady");
        }
    }

    public static class b implements com.mbridge.msdk.video.signal.a.InterfaceC0339a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private com.mbridge.msdk.video.signal.d f58289a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private com.mbridge.msdk.video.signal.a.InterfaceC0339a f58290b;

        public b(com.mbridge.msdk.video.signal.d r3, com.mbridge.msdk.video.signal.a.InterfaceC0339a r4) {
            this.f58289a = r3;
            this.f58290b = r4;
        }

        @Override // com.mbridge.msdk.video.signal.a.InterfaceC0339a
        public void a(boolean r3) {
            com.mbridge.msdk.video.signal.a.InterfaceC0339a r4 = this.f58290b;
            if (r4 == null) goto L6;
            r4.a(r3);
            return;
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public void onDismissLoading(Campaign r3) {
            com.mbridge.msdk.video.signal.a.InterfaceC0339a r4 = this.f58290b;
            if (r4 == null) goto L6;
            r4.onDismissLoading(r3);
            return;
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public void onDownloadFinish(Campaign r3) {
            com.mbridge.msdk.video.signal.a.InterfaceC0339a r4 = this.f58290b;
            if (r4 == null) goto L6;
            r4.onDownloadFinish(r3);
            return;
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public void onDownloadProgress(int r3) {
            com.mbridge.msdk.video.signal.a.InterfaceC0339a r4 = this.f58290b;
            if (r4 == null) goto L6;
            r4.onDownloadProgress(r3);
            return;
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public void onDownloadStart(Campaign r3) {
            com.mbridge.msdk.video.signal.a.InterfaceC0339a r4 = this.f58290b;
            if (r4 == null) goto L6;
            r4.onDownloadStart(r3);
            return;
        }

        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public void onFinishRedirection(Campaign r3, String r4) {
            com.mbridge.msdk.video.signal.a.InterfaceC0339a r5 = this.f58290b;
            if (r5 == null) goto L5;
            r5.onFinishRedirection(r3, r4);
        L5:
            com.mbridge.msdk.video.signal.d r6 = this.f58289a;
            if (r6 == null) goto L9;
            r6.f();
            return;
        }

        @Override // com.mbridge.msdk.video.signal.a.InterfaceC0339a
        public void onInitSuccess() {
            com.mbridge.msdk.video.signal.a.InterfaceC0339a r3 = this.f58290b;
            if (r3 == null) goto L6;
            r3.onInitSuccess();
            return;
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public boolean onInterceptDefaultLoadingDialog() {
            com.mbridge.msdk.video.signal.a.InterfaceC0339a r3 = this.f58290b;
            if (r3 != null) goto L5;
            return false;
        L5:
            if (r3.onInterceptDefaultLoadingDialog() == false) goto L10;
            return true;
        L10:
            return false;
        }

        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public void onRedirectionFailed(Campaign r3, String r4) {
            com.mbridge.msdk.video.signal.a.InterfaceC0339a r5 = this.f58290b;
            if (r5 == null) goto L5;
            r5.onRedirectionFailed(r3, r4);
        L5:
            com.mbridge.msdk.video.signal.d r6 = this.f58289a;
            if (r6 == null) goto L9;
            r6.f();
            return;
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public void onShowLoading(Campaign r3) {
            com.mbridge.msdk.video.signal.a.InterfaceC0339a r4 = this.f58290b;
            if (r4 == null) goto L6;
            r4.onShowLoading(r3);
            return;
        }

        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public void onStartRedirection(Campaign r3, String r4) {
            com.mbridge.msdk.video.signal.a.InterfaceC0339a r5 = this.f58290b;
            if (r5 == null) goto L6;
            r5.onStartRedirection(r3, r4);
            return;
        }

        @Override // com.mbridge.msdk.video.signal.a.InterfaceC0339a
        public void a(int r3, String r4) {
            com.mbridge.msdk.video.signal.a.InterfaceC0339a r5 = this.f58290b;
            if (r5 == null) goto L6;
            r5.a(r3, r4);
            return;
        }

        @Override // com.mbridge.msdk.video.signal.a.InterfaceC0339a
        public void a() {
            com.mbridge.msdk.video.signal.a.InterfaceC0339a r3 = this.f58290b;
            if (r3 == null) goto L6;
            r3.a();
            return;
        }
    }

    public a() {
        this.f58271a = false;
        this.f58272b = false;
        this.f58273c = 0;
        this.f58274d = 0;
        this.f58275e = 0;
        this.f58276f = 0;
        this.f58277g = 0;
        this.f58278h = 1;
        this.f58279i = -1;
        this.f58283m = new C0340a();
        this.f58284n = 2;
        this.f58285o = 2;
        this.f58286p = null;
        this.f58287q = null;
        this.f58288r = null;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void a(boolean r3) {
        q0.a("DefaultJSCommon", "setIsShowingTransparent:" + r3);
        this.f58272b = r3;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void b(int r3) {
        this.f58273c = r3;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void c(int r3) {
        this.f58275e = r3;
    }

    @Override // com.mbridge.msdk.video.signal.e
    public void click(int r3, String r4) {
        q0.a("DefaultJSCommon", "click:type" + r3 + ",pt:" + r4);
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void d(int r3) {
        q0.a("DefaultJSCommon", "setAlertDialogRole " + r3);
        this.f58278h = r3;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void e(int r3) {
        this.f58274d = r3;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public String f(int r3) {
        q0.a("DefaultJSCommon", "getSDKInfo");
        return "{}";
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void g(int r3) {
        this.f58284n = r3;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void h() {
    }

    @Override // com.mbridge.msdk.video.signal.e
    public void handlerH5Exception(int r3, String r4) {
        q0.a("DefaultJSCommon", "handlerH5Exception,code=" + r3 + ",msg:" + r4);
    }

    @Override // com.mbridge.msdk.video.signal.a
    public int i() {
        return this.f58279i;
    }

    public AdEvents j() {
        return this.f58288r;
    }

    public AdSession k() {
        return this.f58286p;
    }

    public int l() {
        if (this.f58273c != 0) goto L8;
        if (this.f58272b == false) goto L8;
        this.f58273c = 1;
    L8:
        return this.f58273c;
    }

    public int m() {
        if (this.f58274d != 0) goto L8;
        if (this.f58272b == false) goto L8;
        this.f58274d = 1;
    L8:
        return this.f58274d;
    }

    public int n() {
        if (this.f58275e != 0) goto L8;
        if (this.f58272b == false) goto L8;
        this.f58275e = 1;
    L8:
        return this.f58275e;
    }

    public MediaEvents o() {
        return this.f58287q;
    }

    public boolean p() {
        return this.f58272b;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void release() {
        q0.a("DefaultJSCommon", "release");
        com.mbridge.msdk.click.a r3 = this.f58282l;
        if (r3 == null) goto L6;
        r3.a(false);
        this.f58282l.a(null);
        this.f58282l.c();
        return;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void setActivity(Activity r3) {
        q0.a("DefaultJSCommon", "setActivity ");
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void setAdEvents(AdEvents r3) {
        this.f58288r = r3;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void setAdSession(AdSession r3) {
        this.f58286p = r3;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void setRewardUnitSetting(com.mbridge.msdk.videocommon.setting.c r3) {
        q0.a("DefaultJSCommon", "setSetting:" + r3);
        this.f58281k = r3;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void setUnitId(String r3) {
        q0.a("DefaultJSCommon", "setUnitId:" + r3);
        this.f58280j = r3;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void setVideoEvents(MediaEvents r3) {
        this.f58287q = r3;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void setWebViewFront(int r3) {
        this.f58277g = r3;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public int b() {
        return this.f58277g;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public String c() {
        q0.a("DefaultJSCommon", "init");
        return "{}";
    }

    @Override // com.mbridge.msdk.video.signal.a
    public String e() {
        q0.a("DefaultJSCommon", "getNotchArea");
        return null;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public String g() {
        return "{}";
    }

    @Override // com.mbridge.msdk.video.signal.a
    public boolean a() {
        return this.f58271a;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void b(boolean r3) {
        this.f58271a = r3;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public int d() {
        q0.a("DefaultJSCommon", "getAlertDialogRole " + this.f58278h);
        return this.f58278h;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void f() {
        q0.a("DefaultJSCommon", "finish");
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void a(com.mbridge.msdk.video.signal.a.InterfaceC0339a r3) {
        q0.a("DefaultJSCommon", "setTrackingListener:" + r3);
        this.f58283m = r3;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void a(int r3, String r4) {
        q0.a("DefaultJSCommon", "statistics,type:" + r3 + ",json:" + r4);
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void a(int r3) {
        this.f58279i = r3;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void a(String r3) {
        q0.a("DefaultJSCommon", "setNotchArea");
    }
}
