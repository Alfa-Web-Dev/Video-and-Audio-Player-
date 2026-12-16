package com.mbridge.msdk.advanced.middle;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.mbridge.msdk.advanced.view.MBNativeAdvancedView;
import com.mbridge.msdk.advanced.view.MBNativeAdvancedWebview;
import com.mbridge.msdk.advanced.view.MBOutNativeAdvancedViewGroup;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.m0;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.mbsignalcommon.windvane.f;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.NativeAdvancedAdListener;
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.setting.j;
import com.mbridge.msdk.setting.l;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class c {
    private static String G = "NativeAdvancedProvider";
    private boolean A;
    private boolean B;
    private boolean C;
    private boolean D;
    public boolean E;
    private ViewTreeObserver.OnScrollChangedListener F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f51520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f51521b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MBridgeIds f51522c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.mbridge.msdk.advanced.manager.b f51523d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.mbridge.msdk.advanced.manager.c f51524e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f51525f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private NativeAdvancedAdListener f51526g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private d f51527h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private MBNativeAdvancedView f51528i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private MBNativeAdvancedWebview f51529j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private com.mbridge.msdk.advanced.view.a f51530k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private l f51531l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f51532m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private j f51533n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f51534o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f51535p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f51536q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f51537r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f51538s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f51539t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f51540u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f51541v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Object f51542w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private JSONObject f51543x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f51544y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private MBOutNativeAdvancedViewGroup f51545z;

    class a implements ViewTreeObserver.OnScrollChangedListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f51546a;

        /* JADX INFO: renamed from: com.mbridge.msdk.advanced.middle.c$a$a, reason: collision with other inner class name */
        class RunnableC0230a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ a f51547a;

            RunnableC0230a(a r3) {
                this.f51547a = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                c.a(this.f51547a.f51546a, true);
            }
        }

        a(c r3) {
            this.f51546a = r3;
        }

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public void onScrollChanged() {
            if (c.a(this.f51546a) == false) goto L14;
            c.a(this.f51546a, false);
            if (c.b(this.f51546a) == null) goto L12;
            c.b(this.f51546a).postDelayed(new RunnableC0230a(this), 1000);
        L12:
            c.c(this.f51546a);     // Catch: Exception -> L9
            return;
        L9:
            e = move-exception;
            q0.b(c.a(), e.getMessage());
            return;
        }
    }

    static {
    }

    public c(String r3, String r4, Activity r5) {
        this.f51534o = -1;
        this.f51535p = false;
        this.f51536q = 0;
        this.f51537r = false;
        this.f51538s = 0;
        this.f51539t = false;
        this.f51540u = 0;
        this.f51541v = 0;
        this.f51542w = new Object();
        this.f51544y = false;
        this.D = true;
        this.E = false;
        this.F = new a(this);
        if (TextUtils.isEmpty(r3) == false) goto L5;
        String r6 = "";
    L6:
        this.f51521b = r6;
        this.f51520a = r4;
        this.f51522c = new MBridgeIds(r3, r4);
        a(r5);
        return;
    L5:
        r6 = r3;
        goto L6
    }

    static /* synthetic */ boolean a(c r3) {
        return r3.D;
    }

    static /* synthetic */ MBOutNativeAdvancedViewGroup b(c r3) {
        return r3.f51545z;
    }

    static /* synthetic */ void c(c r3) {
        r3.i();
    }

    private void e(int r5) {
        MBNativeAdvancedWebview r3 = this.f51529j;
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.isDestoryed() == true) goto L16;
    L10:
        th = move-exception;
        q0.a(G, th.getMessage());
        return;
    L7:
        if (this.f51529j == null) goto L17;
        JSONObject r4 = new JSONObject();     // Catch: Throwable -> L10
        r4.put("netstat", r5);     // Catch: Throwable -> L10
        f.a().a(this.f51529j, "onNetstatChanged", Base64.encodeToString(r4.toString().getBytes(), 2));     // Catch: Throwable -> L10
        return;
    L17:
        return;
    }

    private void j() {
        a(this.f51534o);
        c(this.f51536q);
        g(this.f51538s);
        a(this.f51543x);
        e(m0.s(com.mbridge.msdk.foundation.controller.c.n().d()));
    }

    public MBOutNativeAdvancedViewGroup d() {
        return this.f51545z;
    }

    public int f() {
        return this.f51534o;
    }

    public boolean g() {
        return this.f51532m;
    }

    public void h(int r3) {
        this.f51539t = true;
        g(r3);
    }

    public void i(int r3) {
        if (r3 == 1) goto L18;
        if (r3 == 2) goto L14;
        if (r3 == 3) goto L10;
    L26:
        i();     // Catch: Exception -> L23
        return;
    L23:
        e = move-exception;
        q0.b(G, e.getMessage());
        return;
    L10:
        if (this.C == true) goto L28;
        this.C = true;
        goto L26
    L28:
        return;
    L14:
        if (this.B == true) goto L29;
        this.B = true;
        goto L26
    L29:
        return;
    L18:
        if (this.A == false) goto L20;
        return;
    L20:
        this.A = true;
        goto L26
    }

    static /* synthetic */ boolean a(c r3, boolean r4) {
        r3.D = r4;
        return r4;
    }

    private void g(int r4) {
        if (this.f51539t == false) goto L10;
        this.f51538s = r4;
        MBNativeAdvancedWebview r3 = this.f51529j;
        if (r3 != null) goto L7;
        return;
    L7:
        if (r3.isDestoryed() == true) goto L12;
        com.mbridge.msdk.advanced.signal.a.a(this.f51529j, "setVideoPlayMode", "autoPlay", Integer.valueOf(r4));
        return;
    L12:
        return;
    }

    public void b(JSONObject r3) {
        this.f51544y = true;
        a(r3);
    }

    public void c(String r3) {
        b r4 = new b(this, this.f51522c);
        this.f51525f = r4;
        r4.a(this.f51526g);
        this.f51525f.a(r3);
        a(r3, 2);
    }

    public void d(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L8;
        NativeAdvancedAdListener r4 = this.f51526g;
        if (r4 == null) goto L10;
        r4.onLoadFailed(this.f51522c, "bid  token is null or empty");
        return;
    L10:
        return;
    L8:
        c(r3);
    }

    public void f(int r3) {
        if (r3 != 1) goto L5;
        this.A = false;
    L12:
        h();
        return;
    L5:
        if (r3 != 2) goto L7;
        this.B = false;
        goto L12
    L7:
        if (r3 != 3) goto L12;
        this.C = false;
        goto L12
    }

    static /* synthetic */ String a() {
        return G;
    }

    private void h() {
        com.mbridge.msdk.advanced.manager.c r3 = this.f51524e;
        if (r3 == null) goto L6;
        r3.e();
        return;
    }

    public void a(boolean r3) {
        this.f51532m = r3;
    }

    public boolean b(String r9) {
        if (this.f51545z != null) goto L5;
        return false;
    L5:
        if (com.mbridge.msdk.advanced.manager.d.a(this.f51528i, this.f51521b, this.f51520a, r9, this.f51534o, false, true) == null) goto L10;
        return true;
    L10:
        return false;
    }

    private void a(JSONObject r4) {
        if (this.f51544y == false) goto L10;
        this.f51543x = r4;
        MBNativeAdvancedWebview r3 = this.f51529j;
        if (r3 != null) goto L7;
        return;
    L7:
        if (r3.isDestoryed() == true) goto L12;
        com.mbridge.msdk.advanced.signal.a.a(this.f51529j, "setStyleList", "", r4);
        return;
    L12:
        return;
    }

    public void b(int r3) {
        this.f51535p = true;
        a(r3);
    }

    private void c(int r4) {
        if (this.f51537r == false) goto L10;
        this.f51536q = r4;
        MBNativeAdvancedWebview r3 = this.f51529j;
        if (r3 != null) goto L7;
        return;
    L7:
        if (r3.isDestoryed() == true) goto L12;
        com.mbridge.msdk.advanced.signal.a.a(this.f51529j, "setVolume", CampaignEx.JSON_NATIVE_VIDEO_MUTE, Integer.valueOf(r4));
        return;
    L12:
        return;
    }

    public void d(int r3) {
        this.f51537r = true;
        c(r3);
    }

    public void b(int r3, int r4) {
        a(r3, r4);
    }

    public String e() {
        if (this.E == false) goto L8;
        com.mbridge.msdk.advanced.manager.c r3 = this.f51524e;
        if (r3 != null) goto L7;
        return "";
    L7:
        return r3.c();
    L8:
        com.mbridge.msdk.advanced.manager.b r4 = this.f51523d;
        if (r4 != null) goto L11;
        return "";
    L11:
        return r4.d();
    }

    public void b(CampaignEx r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (this.f51531l != null) goto L6;
        this.f51531l = h.b().c(com.mbridge.msdk.foundation.controller.c.n().b(), this.f51520a);
    L6:
        this.f51527h = new d(this, this.f51526g, r4);
        q0.a(G, "show start");
        if (this.f51540u != 0) goto L9;
    L13:
        d r5 = this.f51527h;
        if (r5 == null) goto L18;
        r5.a(this.f51522c, "width or height is 0  or width or height is too small");
        return;
    L18:
        return;
    L9:
        if (this.f51541v == 0) goto L13;
        a(r4, false);
    }

    private void i() {
        if (this.A == true) goto L5;
        return;
    L5:
        if (this.B == true) goto L7;
        return;
    L7:
        if (this.C == false) goto L16;
        CampaignEx r3 = com.mbridge.msdk.advanced.manager.d.a(this.f51528i, this.f51521b, this.f51520a, "", this.f51534o, true, true);
        com.mbridge.msdk.advanced.manager.c r4 = this.f51524e;
        if (r4 == null) goto L12;
        r4.f();
    L12:
        b(r3);
        return;
    }

    public void a(NativeAdvancedAdListener r3) {
        this.f51526g = r3;
    }

    private void a(int r4) {
        if (this.f51535p == false) goto L15;
        this.f51534o = r4;
        MBNativeAdvancedWebview r5 = this.f51529j;
        if (r5 != null) goto L7;
        return;
    L7:
        if (r5.isDestoryed() == true) goto L17;
        int r6 = this.f51534o;
        if (r6 != 1) goto L12;
        this.f51524e.a(true);
        com.mbridge.msdk.advanced.signal.a.a(this.f51529j, "showCloseButton", "", null);
        return;
    L12:
        if (r6 != 0) goto L18;
        this.f51524e.a(false);
        com.mbridge.msdk.advanced.signal.a.a(this.f51529j, "hideCloseButton", "", null);
        return;
    L18:
        return;
    L17:
        return;
    }

    public String c() {
        if (this.E == false) goto L8;
        com.mbridge.msdk.advanced.manager.c r3 = this.f51524e;
        if (r3 != null) goto L7;
        return "";
    L7:
        return r3.a();
    L8:
        com.mbridge.msdk.advanced.manager.b r4 = this.f51523d;
        if (r4 != null) goto L11;
        return "";
    L11:
        return r4.c();
    }

    public void b() {
        if (this.f51526g == null) goto L6;
        this.f51526g = null;
    L6:
        if (this.f51525f == null) goto L9;
        this.f51525f = null;
    L9:
        if (this.f51527h == null) goto L11;
        this.f51527h = null;
    L11:
        com.mbridge.msdk.advanced.manager.b r3 = this.f51523d;
        if (r3 == null) goto L14;
        r3.a(null);
        this.f51523d.e();
    L14:
        com.mbridge.msdk.advanced.manager.c r4 = this.f51524e;
        if (r4 == null) goto L17;
        r4.g();
    L17:
        MBNativeAdvancedView r5 = this.f51528i;
        if (r5 == null) goto L20;
        r5.destroy();
    L20:
        com.mbridge.msdk.advanced.common.c.b(this.f51521b + this.f51520a + e());
        com.mbridge.msdk.advanced.view.a r6 = this.f51530k;
        if (r6 == null) goto L23;
        r6.b();
    L23:
        MBOutNativeAdvancedViewGroup r7 = this.f51545z;
        if (r7 == null) goto L27;
        r7.getViewTreeObserver().removeOnScrollChangedListener(this.F);
        this.f51545z.removeAllViews();
        this.f51545z = null;
        return;
    }

    void a(CampaignEx r4, boolean r5) {
        j();
        MBOutNativeAdvancedViewGroup r3 = this.f51545z;
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.getParent() == null) goto L19;
        if (r4 == null) goto L14;
        if (r5 == false) goto L14;
        if (this.f51531l != null) goto L12;
        this.f51531l = h.b().c(com.mbridge.msdk.foundation.controller.c.n().b(), this.f51520a);
    L12:
        this.f51527h = new d(this, this.f51526g, r4);
    L14:
        if (this.f51524e != null) goto L16;
        com.mbridge.msdk.advanced.manager.c r6 = new com.mbridge.msdk.advanced.manager.c(com.mbridge.msdk.foundation.controller.c.n().d(), this.f51521b, this.f51520a);
        this.f51524e = r6;
        r6.a(this);
    L16:
        a(r4);
        return;
    }

    private void a(CampaignEx r4) {
        if (com.mbridge.msdk.advanced.manager.d.a(this.f51528i, r4, this.f51521b, this.f51520a) == true) goto L5;
        return;
    L5:
        this.f51524e.a(this.f51527h);
        q0.b(G, "start show process");
        this.f51524e.a(r4, this.f51528i, true);
    }

    private void a(String r6, int r7) {
        this.D = true;
        Object r3 = this.f51542w;
        monitor-enter(r3);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.f51532m == true) goto L7;
        this.f51532m = true;     // Catch: Throwable -> L9
        monitor-exit(r3);     // Catch: Throwable -> L9
        if (this.f51540u == 0) goto L46;
        if (this.f51541v == 0) goto L46;
        if (this.f51528i == null) goto L23;
        boolean r4 = com.mbridge.msdk.mbsignalcommon.webEnvCheck.a.b(com.mbridge.msdk.foundation.controller.c.n().d());     // Catch: Exception -> L28
    L30:
        if (r4 == false) goto L32;
        this.f51528i.clearResStateAndRemoveClose();
        l r5 = h.b().a(com.mbridge.msdk.foundation.controller.c.n().b(), this.f51520a);
        this.f51531l = r5;
        if (r5 != null) goto L38;
        this.f51531l = l.k(this.f51520a);
    L38:
        if (this.f51523d != null) goto L40;
        this.f51523d = new com.mbridge.msdk.advanced.manager.b(this.f51521b, this.f51520a, 0);
    L40:
        b r8 = this.f51525f;
        if (r8 == null) goto L43;
        r8.a(r6);
        this.f51523d.a(this.f51525f);
    L43:
        this.f51528i.resetLoadState();
        this.f51523d.a(this.f51528i);
        this.f51523d.a(this.f51531l);
        this.f51523d.a(this.f51540u, this.f51541v);
        this.f51523d.a(this.f51534o);
        this.f51523d.b(r6, r7);
        return;
    L32:
        if (this.f51525f == null) goto L55;
        com.mbridge.msdk.foundation.error.b r9 = new com.mbridge.msdk.foundation.error.b(880029);
        this.f51525f.a(r9, r7);
        return;
    L55:
        return;
    L28:
        e = move-exception;
        q0.b(G, e.getMessage());
        r4 = false;
        goto L30
    L23:
        if (this.f51525f == null) goto L54;
        com.mbridge.msdk.foundation.error.b r10 = new com.mbridge.msdk.foundation.error.b(880030);
        this.f51525f.a(r10, r7);
        return;
    L54:
        return;
    L46:
        if (this.f51525f == null) goto L57;
        com.mbridge.msdk.foundation.error.b r11 = new com.mbridge.msdk.foundation.error.b(880028);
        this.f51525f.a(r11, r7);
        return;
    L57:
        return;
    L7:
        if (this.f51525f == null) goto L11;
        com.mbridge.msdk.foundation.error.b r12 = new com.mbridge.msdk.foundation.error.b(880016, "current unit is loading");     // Catch: Throwable -> L9
        this.f51525f.a(r12, r7);     // Catch: Throwable -> L9
        this.f51532m = true;     // Catch: Throwable -> L9
    L11:
        monitor-exit(r3);     // Catch: Throwable -> L9
    }

    private void a(Activity r5) {
        if (this.f51524e != null) goto L6;
        com.mbridge.msdk.advanced.manager.c r3 = new com.mbridge.msdk.advanced.manager.c(com.mbridge.msdk.foundation.controller.c.n().d(), this.f51521b, this.f51520a);
        this.f51524e = r3;
        r3.a(this);
    L6:
        if (this.f51529j != null) goto L23;
        this.f51529j = new MBNativeAdvancedWebview(com.mbridge.msdk.foundation.controller.c.n().d());     // Catch: Exception -> L9
    L12:
        if (this.f51530k == null) goto L50;
    L17:
        MBNativeAdvancedWebview r4 = this.f51529j;
        if (r4 == null) goto L23;
        com.mbridge.msdk.advanced.view.a r6 = this.f51530k;
        if (r6 == null) goto L23;
        r4.setWebViewClient(r6);
        goto L23
    L50:
        this.f51530k = new com.mbridge.msdk.advanced.view.a(this.f51520a, this.f51524e.b(), this);     // Catch: Exception -> L15
    L15:
        e = move-exception;
        q0.b(G, e.getMessage());
    L9:
        e = move-exception;
        q0.b(G, e.getMessage());
    L23:
        if (this.f51528i != null) goto L34;
        Context r7 = com.mbridge.msdk.foundation.controller.c.n().d();
        Context r8 = r5;
        if (r5 != null) goto L28;
        r8 = r7;
    L28:
        MBNativeAdvancedView r9 = new MBNativeAdvancedView(r8);
        this.f51528i = r9;
        r9.setAdvancedNativeWebview(this.f51529j);
        MBNativeAdvancedWebview r10 = this.f51529j;
        if (r10 == null) goto L34;
        if (r10.getParent() != null) goto L34;
        this.f51528i.addView(this.f51529j, new ViewGroup.LayoutParams(-1, -1));
    L34:
        if (this.f51545z != null) goto L44;
        this.f51545z = new MBOutNativeAdvancedViewGroup(com.mbridge.msdk.foundation.controller.c.n().d());
        if (this.f51540u != 0) goto L38;
    L41:
        ViewGroup.LayoutParams r11 = new ViewGroup.LayoutParams(-1, -1);
    L42:
        this.f51545z.setLayoutParams(r11);
        this.f51545z.setProvider(this);
        this.f51545z.addView(this.f51528i);
        this.f51545z.getViewTreeObserver().addOnScrollChangedListener(this.F);
        goto L44
    L38:
        if (this.f51541v == 0) goto L41;
        r11 = new ViewGroup.LayoutParams(this.f51540u, this.f51541v);
    L44:
        if (this.f51533n != null) goto L46;
        this.f51533n = new j();
    L46:
        this.f51533n.a(com.mbridge.msdk.foundation.controller.c.n().d(), com.mbridge.msdk.foundation.controller.c.n().b(), com.mbridge.msdk.foundation.controller.c.n().c(), this.f51520a);
    }

    public String a(String r3) {
        com.mbridge.msdk.advanced.manager.b r4 = this.f51523d;
        if (r4 != null) goto L5;
        return "";
    L5:
        return r4.a(r3);
    }

    private void a(int r3, int r4) {
        if (r3 <= 0) goto L6;
        if (r4 <= 0) goto L7;
        this.f51541v = r3;
        this.f51540u = r4;
        ViewGroup.LayoutParams r5 = new ViewGroup.LayoutParams(r4, r3);
        this.f51545z.setLayoutParams(r5);
        return;
    L7:
        return;
    }
}
