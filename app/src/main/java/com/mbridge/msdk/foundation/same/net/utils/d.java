package com.mbridge.msdk.foundation.same.net.utils;

import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.DomainNameUtils;
import com.mbridge.msdk.foundation.same.report.m;
import com.mbridge.msdk.foundation.same.report.n;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.s0;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.tracker.network.toolbox.i;
import com.mbridge.msdk.tracker.p;
import com.mbridge.msdk.tracker.u;
import com.mbridge.msdk.tracker.x;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public class d {
    public String A;
    private String B;
    public String C;
    public String D;
    private String E;
    public String F;
    private String G;
    public String H;
    private String I;
    public String J;
    public String K;
    private String L;
    public String M;
    private String N;
    public String O;
    private String P;
    public String Q;
    public String R;
    private String S;
    public String T;
    public String U;
    private String V;
    public String W;
    public String X;
    private String Y;
    public String Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f53890a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private String f53891a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f53892b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public String f53893b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f53894c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private String f53895c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f53896d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public String f53897d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f53898e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private boolean f53899e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f53900f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f53901f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f53902g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f53903h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f53904i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f53905j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f53906k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f53907l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f53908m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f53909n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f53910o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f53911p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f53912q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f53913r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f53914s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f53915t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ArrayList<String> f53916u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f53917v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f53918w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ArrayList<String> f53919x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f53920y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private String f53921z;

    static /* synthetic */ class a {
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final d f53922a = null;

        static {
            f53922a = new d(null);
        }

        static /* synthetic */ d a() {
            return f53922a;
        }
    }

    /* synthetic */ d(a r3) {
        this();
    }

    private boolean a(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L7;
        return false;
    L7:
        return Pattern.compile("(https|http)://[-A-Za-z0-9{}+&@#/%?=~_|!:,.;]+[-A-Za-z0-9+&@#/%=~_|]").matcher(r3.trim()).matches();
    }

    private void b() {
        this.M = this.f53900f + this.L;
    }

    private void c() {
        this.A = this.f53920y + this.f53921z;
        this.H = this.f53920y + this.G;
        i.b().f(this.f53920y);
    }

    public static d h() {
        return b.a();
    }

    public void d(int r3) {
        this.f53901f0 = r3;
    }

    public void e() {
        this.Q = this.f53904i + this.P;
        this.C = this.f53904i + this.B;
        this.T = this.f53904i + this.S;
        this.J = this.f53904i + this.I;
        this.W = this.f53904i + this.V;
    }

    public void f() {
        this.R = this.f53908m + this.P;
        this.D = this.f53908m + this.B;
        this.U = this.f53908m + this.S;
        this.K = this.f53908m + this.I;
        this.X = this.f53908m + this.V;
    }

    public boolean g() {
    L11:
        th = move-exception;
        q0.a("RequestUrlUtil", th.getMessage());
        return false;
    L4:
        if (this.f53914s == true) goto L13;
        ArrayList<String> r3 = this.f53916u;     // Catch: Throwable -> L11
        if (r3 == null) goto L22;
        if (this.f53917v > (r3.size() - 1)) goto L22;
        this.f53904i = this.f53916u.get(this.f53917v);     // Catch: Throwable -> L11
        e();     // Catch: Throwable -> L11
        return true;
    L22:
        if (this.f53913r == false) goto L24;
        this.f53917v = 0;     // Catch: Throwable -> L11
        this.f53918w = 0;     // Catch: Throwable -> L11
    L24:
        return false;
    L13:
        ArrayList<String> r4 = this.f53919x;     // Catch: Throwable -> L11
        if (r4 == null) goto L22;
        if (this.f53918w > (r4.size() - 1)) goto L22;
        if (a(this.f53919x.get(this.f53918w)) == true) goto L20;
        this.f53908m = this.f53919x.get(this.f53918w);     // Catch: Throwable -> L11
        f();     // Catch: Throwable -> L11
    L20:
        return true;
    }

    public int i() {
        return this.f53901f0;
    }

    public void j() {
        g r3 = h.b().d(com.mbridge.msdk.foundation.controller.c.n().b());
        if (r3 == null) goto L61;
        com.mbridge.msdk.setting.a r4 = r3.j();
        if (r4 == null) goto L7;
        this.f53907l = r4.f();
        this.f53911p = r4.g();
        this.f53903h = r4.e();
        a();
    L7:
        com.mbridge.msdk.setting.d r5 = r3.z();
        if (r5 == null) goto L11;
        this.f53906k = r5.d();
        this.f53910o = r5.e();
        this.f53900f = r5.c();
        b();
        a(r3);
    L11:
        if (r3.r0() != 2) goto L13;
        boolean r6 = true;
    L14:
        this.f53914s = r6;
        this.f53915t = r3.r0();
        a(!r3.b(2));
        if (r3.D() != null) goto L17;
    L54:
        String r7 = r3.v();
        if (TextUtils.isEmpty(r7) == true) goto L57;
        this.f53904i = r7;
        e();
        this.f53916u.add(0, r7);
    L57:
        String r8 = r3.w();
        if (TextUtils.isEmpty(r8) == true) goto L62;
        this.f53908m = r8;
        f();
        this.f53919x.add(0, r8);
        return;
    L62:
        return;
    L17:
        if (r3.D().size() <= 0) goto L54;
        HashMap<String, String> r9 = r3.D();
        if (r9 == null) goto L54;
        if (r9.size() <= 0) goto L54;
        if (r9.containsKey("v") == false) goto L30;
        if (TextUtils.isEmpty(r9.get("v")) == true) goto L30;
        if (a(r9.get("v")) == false) goto L30;
        this.f53898e = r9.get("v");
        d();
    L30:
        if (r9.containsKey(CampaignEx.JSON_KEY_HB) == false) goto L37;
        if (TextUtils.isEmpty(r9.get(CampaignEx.JSON_KEY_HB)) == true) goto L37;
        if (a(r9.get(CampaignEx.JSON_KEY_HB)) == false) goto L37;
        this.f53920y = r9.get(CampaignEx.JSON_KEY_HB);
        c();
    L37:
        if (r9.containsKey("lg") == false) goto L45;
        if (TextUtils.isEmpty(r9.get("lg")) == true) goto L45;
        String r10 = r9.get("lg");
        if (a(r10) == false) goto L43;
        this.f53896d = r10;
        goto L45
    L43:
        this.f53905j = r10;
    L45:
        if (r9.containsKey("lgt") == false) goto L54;
        if (TextUtils.isEmpty(r9.get("lgt")) == true) goto L54;
        String r11 = r9.get("lgt");
        if (a(r11) == false) goto L53;
        String r12 = b(r11);
        if (TextUtils.isEmpty(r12) == true) goto L54;
        this.f53905j = r12;
        goto L54
    L53:
        this.f53905j = r11;
        goto L54
    L13:
        r6 = false;
        goto L14
    }

    private d() {
        this.f53890a = "RequestUrlUtil";
        this.f53892b = DomainNameUtils.getInstance().DEFAULT_HOST_APPLETS;
        this.f53894c = DomainNameUtils.getInstance().DEFAULT_CDN_SPARE_SETTING_URL;
        this.f53896d = DomainNameUtils.getInstance().DEFAULT_HOST_ANALYTICS;
        this.f53898e = DomainNameUtils.getInstance().DEFAULT_HOST_API;
        this.f53900f = DomainNameUtils.getInstance().DEFAULT_HOST_MONITOR_DEFAULT;
        this.f53902g = DomainNameUtils.getInstance().DEFAULT_HOST_PRIVACY;
        this.f53903h = DomainNameUtils.getInstance().DEFAULT_HOST_REVENUE_DEFAULT;
        this.f53904i = DomainNameUtils.getInstance().DEFAULT_HOST_SETTING;
        this.f53905j = DomainNameUtils.getInstance().DEFAULT_HOST_TCP_ANALYTICS;
        this.f53906k = DomainNameUtils.getInstance().DEFAULT_HOST_TCP_MONITOR;
        this.f53907l = DomainNameUtils.getInstance().DEFAULT_HOST_TCP_REVENUE;
        this.f53908m = DomainNameUtils.getInstance().DEFAULT_HOST_TCP_SETTING;
        this.f53909n = 9377;
        this.f53910o = 9377;
        this.f53911p = 9988;
        this.f53912q = 9377;
        this.f53913r = false;
        this.f53914s = false;
        this.f53915t = 1;
        this.f53916u = DomainNameUtils.getInstance().SPARE_SETTING_HOST;
        this.f53917v = 0;
        this.f53918w = 0;
        this.f53919x = DomainNameUtils.getInstance().SPARE_TCP_SETTING_HOST;
        this.f53920y = DomainNameUtils.getInstance().DEFAULT_HB_HOST;
        this.f53921z = "/bid";
        this.A = this.f53920y + this.f53921z;
        this.B = "/sdk/customid";
        this.C = this.f53904i + this.B;
        this.D = this.f53908m + this.B;
        this.E = "/image";
        this.F = this.f53898e + this.E;
        this.G = "/load";
        this.H = this.f53920y + this.G;
        this.I = "/mapping";
        this.J = this.f53904i + this.I;
        this.K = this.f53908m + this.I;
        this.L = "";
        this.M = this.f53903h + this.L;
        this.N = "/batchPaidEvent";
        this.O = this.f53903h + this.N;
        this.P = "/setting";
        this.Q = this.f53904i + this.P;
        this.R = this.f53908m + this.P;
        this.S = "/rewardsetting";
        this.T = this.f53904i + this.S;
        this.U = this.f53908m + this.S;
        this.V = "/appwall/setting";
        this.W = this.f53904i + this.V;
        this.X = this.f53908m + this.V;
        this.Y = "/openapi/ad/v3";
        this.Z = this.f53898e + this.Y;
        this.f53891a0 = "/openapi/ad/v4";
        this.f53893b0 = this.f53898e + this.f53891a0;
        this.f53895c0 = "/openapi/ad/v5";
        this.f53897d0 = this.f53898e + this.f53895c0;
        this.f53899e0 = true;
        this.f53901f0 = 0;
    }

    private String b(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L10;
        return "";
    L10:
        return Uri.parse(r3).getHost();
    L7:
        th = move-exception;
        q0.b("RequestUrlUtil", th.getMessage());
        return "";
    }

    private void d() {
        this.Z = this.f53898e + this.Y;
        this.f53893b0 = this.f53898e + this.f53891a0;
        this.f53897d0 = this.f53898e + this.f53895c0;
        this.F = this.f53898e + this.E;
    }

    public void c(int r3) {
        this.f53912q = r3;
    }

    public String a(String r3, int r4) {
    L8:
        e = move-exception;
        q0.b("RequestUrlUtil", e.getMessage());
    L14:
        if ((r4 % 2) != 0) goto L17;
        return this.f53897d0;
    L17:
        return this.Z;
    L3:
        if (TextUtils.isEmpty(r3) == true) goto L14;
        String[] r5 = r3.split("_");     // Catch: Exception -> L8
        if (r5.length <= 1) goto L11;
        return a(true, r5[1]);
    L11:
        return a(true, "");
    }

    public void b(int r3) {
        this.f53909n = r3;
    }

    public String a(boolean r3, String r4) {
        if (r3 == false) goto L13;
        if (this.H.contains("{}") == false) goto L11;
        if (TextUtils.isEmpty(r4) == true) goto L11;
        return this.H.replace("{}", r4 + "-");
    L11:
        return this.H.replace("{}", "");
    L13:
        return this.A.replace("{}", "");
    }

    public void a(boolean r3) {
        this.f53899e0 = r3;
    }

    private void a() {
        this.O = this.f53903h + this.N;
    }

    private void a(g r6) {
        if (r6 == null) goto L16;
        com.mbridge.msdk.setting.d r7 = r6.z();
        if (r7 != null) goto L7;
        return;
    L7:
        if (r7.a() == 1) goto L15;
        int r3 = s0.a().b("monitor", "type", s0.a().b("t_r_t", 1));
        if (r3 == 0) goto L12;
        if (r3 == 1) goto L12;
        r3 = 0;
    L12:
        x r4 = new x.b().a(new com.mbridge.msdk.foundation.same.report.d()).a(new n()).a(r3, a(r3)).a(s0.a().b("t_m_e_t", 604800000)).b(s0.a().b("t_m_e_s", 50)).d(s0.a().b("t_m_r_c", 50)).c(s0.a().b("t_m_t", 15000)).e(s0.a().b("t_m_r_t_s", 1)).a();
        u.a().a(com.mbridge.msdk.foundation.controller.c.n().d(), r4, r7.b() * 1000, com.mbridge.msdk.foundation.same.report.c.b());
        return;
    L15:
        return;
    }

    private p a(int r4) {
        if (r4 != 1) goto L7;
        return new p(new m((byte) 2), h().f53906k, h().f53910o);
    L7:
        return new p(new com.mbridge.msdk.tracker.network.toolbox.h(), h().M, 0);
    }
}
