package com.mbridge.msdk.foundation.controller;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.same.report.j;
import com.mbridge.msdk.foundation.tools.g;
import com.mbridge.msdk.foundation.tools.m0;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.s;
import com.mbridge.msdk.foundation.tools.s0;
import com.mbridge.msdk.foundation.tools.v0;
import com.mbridge.msdk.foundation.tools.y0;
import com.mbridge.msdk.setting.h;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f53420q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static HashMap<String, String> f53421r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static com.mbridge.msdk.config.component.status.b f53422s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s f53423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected String f53424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected Context f53425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected String f53426d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private WeakReference<Activity> f53427e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f53428f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f53429g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private JSONObject f53430h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f53431i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f53432j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f53433k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f53434l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ConcurrentHashMap<String, String> f53435m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private WeakReference<Context> f53436n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private JSONObject f53437o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f53438p;

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.controller.a$a, reason: collision with other inner class name */
    class RunnableC0249a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a f53439a;

        RunnableC0249a(a r3) {
            this.f53439a = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.mbridge.msdk.foundation.same.report.crashreport.e.a(this.f53439a.f53425c).a();
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a f53440a;

        b(a r3) {
            this.f53440a = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.mbridge.msdk.foundation.same.report.crashreport.d.c();
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a f53441a;

        c(a r3) {
            this.f53441a = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            a r3 = this.f53441a;     // Catch: Throwable -> L4
            r3.f53424b = (String) y0.a(r3.f53425c, "sp_appId", "");     // Catch: Throwable -> L4
            return;
        L4:
            th = move-exception;
            q0.b(a.f53420q, th.getMessage());
        }
    }

    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a f53442a;

        d(a r3) {
            this.f53442a = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            a r3 = this.f53442a;     // Catch: Throwable -> L4
            a.a(r3, (String) y0.a(r3.f53425c, "sp_appKey", ""));     // Catch: Throwable -> L4
            return;
        L4:
            th = move-exception;
            q0.b(a.f53420q, th.getMessage());
        }
    }

    public interface e {
    }

    static {
        f53420q = com.mbridge.msdk.foundation.controller.c.class.getSimpleName();
        f53421r = new HashMap();
    }

    public a() {
        this.f53423a = new s();
        this.f53430h = new JSONObject();
        this.f53431i = false;
        this.f53435m = new ConcurrentHashMap();
        this.f53438p = 0;
    }

    static /* synthetic */ String a(a r3, String r4) {
        r3.f53432j = r4;
        return r4;
    }

    private void m() {
    L11:
        e = move-exception;
        q0.b(f53420q, e.getMessage());
        return;
    L3:
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.b.i() == true) goto L5;
        return;
    L5:
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_DEVICE_ID) == false) goto L23;
        Object r3 = y0.a(this.f53425c, MBridgeConstans.SP_GA_ID, "");     // Catch: Exception -> L11
        Object r4 = y0.a(this.f53425c, MBridgeConstans.SP_GA_ID_LIMIT, 0);     // Catch: Exception -> L11
        if ((r3 instanceof String) == false) goto L24;
        String r5 = (String) r3;     // Catch: Exception -> L11
        if (TextUtils.isEmpty(r5) == true) goto L13;
        g.a(r5);     // Catch: Exception -> L11
    L15:
        if ((r4 instanceof Integer) == false) goto L25;
        g.a(((Integer) r4).intValue());     // Catch: Exception -> L11
        return;
    L25:
        return;
    L13:
        g.d();     // Catch: Exception -> L11
        goto L15
    L24:
        return;
    }

    protected abstract void a(e r3);

    public void b(int r3) {
        this.f53434l = r3;
    }

    public void c(int r3) {
        this.f53438p = r3;
    }

    public Context d() {
        return this.f53425c;
    }

    public s e() {
        return this.f53423a;
    }

    public Context f() {
        WeakReference<Context> r3 = this.f53436n;
        if (r3 != null) goto L7;
        return null;
    L7:
        return r3.get();
    }

    public int g() {
        return this.f53429g;
    }

    public String h() {
        if (TextUtils.isEmpty(this.f53433k) == false) goto L5;
        return "";
    L5:
        return this.f53433k;
    }

    public String i() {
    L6:
        e = move-exception;
        e.printStackTrace();
        return null;
    L3:
        if (TextUtils.isEmpty(this.f53426d) == false) goto L5;
        Context r3 = this.f53425c;     // Catch: Exception -> L6
        if (r3 == null) goto L16;
        String r4 = r3.getPackageName();     // Catch: Exception -> L6
        this.f53426d = r4;     // Catch: Exception -> L6
        return r4;
    L16:
        return null;
    L5:
        return this.f53426d;
    }

    public String j() {
        if (TextUtils.isEmpty(this.f53433k) == false) goto L5;
        Context r3 = this.f53425c;
        if (r3 != null) goto L9;
        return null;
    L9:
        return (String) y0.a(r3, "sp_wx_appKey", "");
    L5:
        return this.f53433k;
    }

    public JSONObject k() {
        return this.f53437o;
    }

    public int l() {
        return this.f53438p;
    }

    public WeakReference<Activity> a() {
        return this.f53427e;
    }

    public void b(e r5) {
        m0.D(this.f53425c);     // Catch: Exception -> L20
        a(r5);     // Catch: Exception -> L20
        h.a(this.f53425c, this.f53424b);     // Catch: Exception -> L20
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_DEVICE_ID) == true) goto L46;
    L48:
        com.mbridge.msdk.setting.g r6 = h.b().d(com.mbridge.msdk.foundation.controller.c.n().b());     // Catch: Throwable -> L26
        if (r6 != null) goto L28;
        r6 = h.b().a();     // Catch: Throwable -> L26
    L28:
        s r3 = com.mbridge.msdk.foundation.controller.c.n().e();     // Catch: Throwable -> L26
        if (r3 != null) goto L31;
    L36:
        if (r3 != null) goto L38;
        return;
    L38:
        if (r3.a() == false) goto L51;
        com.mbridge.msdk.foundation.same.threadpool.a.c().post(new b(this));     // Catch: Throwable -> L26
    L52:
        return;
    L51:
        return;
    L31:
        if (r3.b() == false) goto L36;
        if (r6 == null) goto L36;
        if (r6.F() != 1) goto L36;
        com.mbridge.msdk.foundation.same.threadpool.a.c().post(new RunnableC0249a(this));     // Catch: Throwable -> L26
    L26:
        th = move-exception;
        q0.b(f53420q, th.getMessage());     // Catch: Exception -> L20
        return;
    L46:
        PackageManager r4 = this.f53425c.getPackageManager();     // Catch: Throwable -> L14 PackageManager.NameNotFoundException -> L22
        if (r4.getApplicationInfo("com.android.vending", 0).enabled == false) goto L10;
        int r7 = 1;
    L11:
        m0.d(r7);     // Catch: Throwable -> L14 PackageManager.NameNotFoundException -> L22
        PackageInfo r8 = r4.getPackageInfo("com.android.vending", 0);     // Catch: Throwable -> L14 PackageManager.NameNotFoundException -> L22
        if (r8 == null) goto L16;
        String r9 = r8.versionName;     // Catch: Throwable -> L14 PackageManager.NameNotFoundException -> L22
    L17:
        m0.f(r9);     // Catch: Throwable -> L14 PackageManager.NameNotFoundException -> L22
    L16:
        r9 = "0";
        goto L17
    L10:
        r7 = 2;
    L22:
        m0.d(0);     // Catch: Exception -> L20
    L14:
        th = move-exception;
        q0.b(f53420q, th.getMessage());     // Catch: Exception -> L20
    L20:
        e = move-exception;
        q0.b(f53420q, e.getMessage());
    }

    public void c(e r4) {
        if (this.f53431i == false) goto L5;
        return;
    L5:
        m();
        JSONObject r3 = new JSONObject();     // Catch: JSONException -> L8
        this.f53437o = r3;     // Catch: JSONException -> L8
        r3.put("webgl", 0);     // Catch: JSONException -> L8
    L10:
        b(r4);
        return;
    L8:
        e = move-exception;
        q0.b(f53420q, e.getMessage());
        goto L10
    }

    public void d(String r3) {
    L8:
        e = move-exception;
        e.printStackTrace();
        return;
    L3:
        if (TextUtils.isEmpty(r3) == true) goto L10;
        this.f53433k = r3;     // Catch: Exception -> L8
        Context r4 = this.f53425c;     // Catch: Exception -> L8
        if (r4 == null) goto L15;
        y0.b(r4, "sp_wx_appKey", r3);     // Catch: Exception -> L8
        return;
    L15:
        return;
    }

    public void e(String r3) {
        this.f53424b = r3;     // Catch: Exception -> L8
        if (TextUtils.isEmpty(r3) == true) goto L10;
        Context r4 = this.f53425c;     // Catch: Exception -> L8
        if (r4 == null) goto L15;
        y0.b(r4, "sp_appId", r3);     // Catch: Exception -> L8
        return;
    L15:
        return;
    L10:
        return;
    L8:
        e = move-exception;
        q0.b(f53420q, e.getMessage());
    }

    public void f(String r3) {
        this.f53432j = r3;     // Catch: Exception -> L8
        if (TextUtils.isEmpty(r3) == true) goto L10;
        Context r4 = this.f53425c;     // Catch: Exception -> L8
        if (r4 == null) goto L15;
        y0.b(r4, "sp_appKey", r3);     // Catch: Exception -> L8
        return;
    L15:
        return;
    L10:
        return;
    L8:
        e = move-exception;
        q0.b(f53420q, e.getMessage());
    }

    public void a(WeakReference<Activity> r3) {
        this.f53427e = r3;
    }

    public void a(Context r3) {
        if ((r3 instanceof Activity) == false) goto L6;
        this.f53436n = new WeakReference(r3);
        return;
    }

    public void a(int r3) {
        this.f53429g = r3;
    }

    public BitmapDrawable a(String r10, int r11) {
        if (TextUtils.isEmpty(r10) == true) goto L27;
        ConcurrentHashMap<String, String> r3 = this.f53435m;
        if (r3 != null) goto L7;
        return null;
    L7:
        if (r3.containsKey(r10) == true) goto L9;
        return null;
    L9:
        if (s0.a().a("w_m_r_l", true) == false) goto L31;
        String r8 = this.f53435m.get(r10);
        BitmapDrawable r4 = v0.n(r8);
        if (TextUtils.isEmpty(r8) == false) goto L14;
        int r5 = 2;
    L16:
        if (TextUtils.isEmpty(r8) == false) goto L19;
        String r6 = "get watermark failed";
    L18:
        String r7 = r6;
        if (r4 != null) goto L24;
        int r9 = 2;
    L25:
        j.a(r10, r11, r5, r7, r9, r8);
        return r4;
    L24:
        r9 = 1;
        goto L25
    L19:
        if (r4 == null) goto L21;
        r6 = "";
        goto L18
    L21:
        r6 = "str to bitmap failed";
        goto L18
    L14:
        r5 = 1;
        goto L16
    L31:
        return null;
    L27:
        return null;
    }

    public String c() {
    L6:
        th = move-exception;
        q0.b(f53420q, th.getMessage());
        return "";
    L3:
        if (TextUtils.isEmpty(this.f53432j) == false) goto L5;
        com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new d(this));     // Catch: Throwable -> L6
        return "";
    L5:
        return this.f53432j;
    }

    public void a(JSONObject r3) {
        this.f53437o = r3;
    }

    public void a(String r3) {
    L11:
        e = move-exception;
        q0.b(f53420q, e.getMessage());
        return;
    L3:
        if (this.f53435m != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r3) == false) goto L7;
        return;
    L7:
        if (this.f53435m.containsKey(r3) == false) goto L19;
        this.f53435m.remove(r3);     // Catch: Exception -> L11
        return;
    }

    public void c(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return;
    L5:
        this.f53426d = r3;
    }

    public void a(String r6, JSONObject r7) {
        if (s0.a().a("w_m_r_l", true) == false) goto L28;
    L8:
        e = move-exception;
        q0.b(f53420q, e.getMessage());
        return;
    L6:
        if (this.f53430h != null) goto L10;
        this.f53430h = r7;     // Catch: Exception -> L8
    L16:
        if (this.f53430h.has(MBridgeConstans.EXTRA_KEY_WM) == true) goto L18;
        return;
    L18:
        if (this.f53435m != null) goto L20;
        this.f53435m = new ConcurrentHashMap();     // Catch: Exception -> L8
    L20:
        this.f53435m.put(r6, this.f53430h.getString(MBridgeConstans.EXTRA_KEY_WM));     // Catch: Exception -> L8
        return;
    L10:
        if (r7 == null) goto L16;
        Iterator<String> r3 = r7.keys();     // Catch: Exception -> L8
    L13:
        if (r3.hasNext() == false) goto L16;
        String r4 = r3.next();     // Catch: Exception -> L8
        this.f53430h.put(r4, r7.get(r4));     // Catch: Exception -> L8
        goto L13
    }

    public String b() {
    L6:
        e = move-exception;
        q0.b(f53420q, e.getMessage());
        return "";
    L3:
        if (TextUtils.isEmpty(this.f53424b) == false) goto L5;
        com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new c(this));     // Catch: Exception -> L6
        return "";
    L5:
        return this.f53424b;
    }

    public void b(String r3) {
        this.f53428f = r3;     // Catch: Exception -> L8
        if (TextUtils.isEmpty(r3) == true) goto L10;
        Context r4 = this.f53425c;     // Catch: Exception -> L8
        if (r4 == null) goto L15;
        y0.b(r4, "applicationIds", r3);     // Catch: Exception -> L8
        return;
    L15:
        return;
    L10:
        return;
    L8:
        e = move-exception;
        q0.b(f53420q, e.getMessage());
    }

    public void b(Context r3) {
        this.f53425c = r3;
    }
}
