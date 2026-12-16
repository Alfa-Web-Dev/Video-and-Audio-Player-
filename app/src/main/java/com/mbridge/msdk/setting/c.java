package com.mbridge.msdk.setting;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class c {
    private String A;
    private int B;
    private String C;
    private int D;
    private int E;
    private int F;
    private int G;
    private int H;
    private int I;
    private int J;
    private String K;
    private String L;
    private String M;
    private int N;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f55712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<Integer> f55713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<Integer> f55714c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f55715d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f55716e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f55717f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f55718g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f55719h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f55720i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f55721j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f55722k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f55723l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f55724m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f55725n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f55726o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f55727p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f55728q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f55729r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f55730s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f55731t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f55732u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f55733v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f55734w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f55735x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f55736y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private String f55737z;

    public c() {
        this.f55712a = "";
        this.f55721j = 0;
        this.f55733v = 30;
        this.f55734w = 1;
        this.f55735x = 10;
        this.f55736y = 60;
        this.B = 1;
        this.C = "";
        this.F = 100;
        this.G = 60;
        this.H = 5000;
        this.J = 1;
        this.L = "";
        this.M = "";
    }

    public static l a(JSONObject r8) {
        l r3 = null;
        if (r8 != null) goto L38;
    L35:
        return r3;
    L38:
        l r4 = new l();     // Catch: Exception -> L33
        r4.e(r8.optString("unitId"));     // Catch: Exception -> L13
        r4.a(r8.optString("ab_id"));     // Catch: Exception -> L13
        r4.f(r8.optString("rid"));     // Catch: Exception -> L13
        JSONArray r5 = r8.optJSONArray("adSourceList");     // Catch: Exception -> L13
        if (r5 != null) goto L8;
    L16:
        JSONArray r6 = r8.optJSONArray("ad_source_timeout");     // Catch: Exception -> L13
        if (r6 != null) goto L19;
    L25:
        r4.x(r8.optInt("tpqn"));     // Catch: Exception -> L13
        r4.c(r8.optInt("aqn"));     // Catch: Exception -> L13
        r4.b(r8.optInt("acn"));     // Catch: Exception -> L13
        r4.z(r8.optInt("wt"));     // Catch: Exception -> L13
        int r7 = 1;
        r4.o(r8.optInt("iscasf", 1));     // Catch: Exception -> L13
        r4.w(r8.optInt("spmxrt", 5000));     // Catch: Exception -> L13
        r4.c(r8.optLong("current_time"));     // Catch: Exception -> L13
        r4.r(r8.optInt("offset"));     // Catch: Exception -> L13
        r4.d(r8.optLong("dlct", 3600));     // Catch: Exception -> L13
        r4.d(r8.optInt("autoplay", 0));     // Catch: Exception -> L13
        r4.k(r8.optInt("dlnet", 2));     // Catch: Exception -> L13
        r4.c(r8.optString("no_offer"));     // Catch: Exception -> L13
        r4.f(r8.optInt("cb_type"));     // Catch: Exception -> L13
        r4.b(r8.optLong("clct", 86400));     // Catch: Exception -> L13
        r4.a(r8.optLong("clcq", 300));     // Catch: Exception -> L13
        r4.u(r8.optInt(CampaignEx.JSON_KEY_READY_RATE, 100));     // Catch: Exception -> L13
        r4.g(r8.optInt("cd_rate", 0));     // Catch: Exception -> L13
        r4.i(r8.optInt(HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT, 1));     // Catch: Exception -> L13
        r4.m(r8.optInt("impt", 0));     // Catch: Exception -> L13
        r4.l(r8.optInt("icon_type", 1));     // Catch: Exception -> L13
        r4.b(r8.optString("no_ads_url", ""));     // Catch: Exception -> L13
        r4.t(r8.optInt("playclosebtn_tm", -1));     // Catch: Exception -> L13
        r4.s(r8.optInt("play_ctdown", 0));     // Catch: Exception -> L13
        r4.h(r8.optInt("close_alert", 0));     // Catch: Exception -> L13
        r4.n(r8.optInt("intershowlimit", 30));     // Catch: Exception -> L13
        r4.v(r8.optInt("refreshFq", 60));     // Catch: Exception -> L13
        r4.e(r8.optInt("closeBtn", 0));     // Catch: Exception -> L13
        int r9 = r8.optInt("tmorl", 1);     // Catch: Exception -> L13
        if (r9 > 2) goto L30;
        if (r9 <= 0) goto L30;
        r7 = r9;
    L30:
        r4.y(r7);     // Catch: Exception -> L13
        r4.d(r8.optString("placementid", ""));     // Catch: Exception -> L13
        r4.p(r8.optInt("ltafemty", 10));     // Catch: Exception -> L13
        r4.q(r8.optInt("ltorwc", 60));     // Catch: Exception -> L13
        r4.g(r8.optString("vtag", ""));     // Catch: Exception -> L13
        return r4;
    L19:
        if (r6.length() <= 0) goto L25;
        ArrayList r10 = new ArrayList();     // Catch: Exception -> L13
        int r11 = 0;
    L22:
        if (r11 >= r6.length()) goto L24;
        r10.add(Integer.valueOf(r6.optInt(r11)));     // Catch: Exception -> L13
        r11 = r11 + 1;     // Catch: Exception -> L13
        goto L22
    L24:
        r4.b(r10);     // Catch: Exception -> L13
        goto L25
    L8:
        if (r5.length() <= 0) goto L16;
        ArrayList r12 = new ArrayList();     // Catch: Exception -> L13
        int r13 = 0;
    L11:
        if (r13 >= r5.length()) goto L15;
        r12.add(Integer.valueOf(r5.optInt(r13)));     // Catch: Exception -> L13
        r13 = r13 + 1;     // Catch: Exception -> L13
        goto L11
    L15:
        r4.a(r12);     // Catch: Exception -> L13
    L13:
        e = e;
        r3 = r4;
    L34:
        e.printStackTrace();
    L33:
        e = e;
        goto L34
    }

    public int A() {
        return this.D;
    }

    public int B() {
        return this.E;
    }

    public int C() {
        return this.F;
    }

    public int D() {
        return this.G;
    }

    public int E() {
        return this.H;
    }

    public int F() {
        return this.I;
    }

    public int G() {
        return this.J;
    }

    public String H() {
        return this.K;
    }

    public String I() {
        return this.L;
    }

    public String J() {
        return this.M;
    }

    public int K() {
        return this.N;
    }

    public int L() {
        return this.f55718g;
    }

    public JSONObject M() {
        JSONObject r3 = new JSONObject();
        List<Integer> r4 = b();     // Catch: Exception -> L10
        int r5 = 0;
        if (r4 != null) goto L6;
    L13:
        List<Integer> r6 = c();     // Catch: Exception -> L10
        if (r6 != null) goto L16;
    L21:
        r3.put("tpqn", F());     // Catch: Exception -> L10
        r3.put("aqn", f());     // Catch: Exception -> L10
        r3.put("acn", e());     // Catch: Exception -> L10
        r3.put("wt", K());     // Catch: Exception -> L10
        r3.put("current_time", o());     // Catch: Exception -> L10
        r3.put("offset", y());     // Catch: Exception -> L10
        r3.put("dlct", p());     // Catch: Exception -> L10
        r3.put("autoplay", L());     // Catch: Exception -> L10
        r3.put("dlnet", q());     // Catch: Exception -> L10
        r3.put("no_offer", x());     // Catch: Exception -> L10
        r3.put("cb_type", h());     // Catch: Exception -> L10
        r3.put("clct", k());     // Catch: Exception -> L10
        r3.put("clcq", j());     // Catch: Exception -> L10
        r3.put(CampaignEx.JSON_KEY_READY_RATE, C());     // Catch: Exception -> L10
        r3.put(HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT, m());     // Catch: Exception -> L10
        r3.put("impt", s());     // Catch: Exception -> L10
        r3.put("icon_type", r());     // Catch: Exception -> L10
        r3.put("no_ads_url", w());     // Catch: Exception -> L10
        r3.put("playclosebtn_tm", B());     // Catch: Exception -> L10
        r3.put("play_ctdown", A());     // Catch: Exception -> L10
        r3.put("close_alert", l());     // Catch: Exception -> L10
        r3.put("closeBtn", g());     // Catch: Exception -> L10
        r3.put("refreshFq", D());     // Catch: Exception -> L10
        r3.put("countdown", n());     // Catch: Exception -> L10
        r3.put("allowSkip", d());     // Catch: Exception -> L10
        r3.put("tmorl", G());     // Catch: Exception -> L10
        r3.put("unitId", H());     // Catch: Exception -> L10
        r3.put("placementid", z());     // Catch: Exception -> L10
        r3.put("ltafemty", u());     // Catch: Exception -> L10
        r3.put("ltorwc", v());     // Catch: Exception -> L10
        r3.put("vtag", J());     // Catch: Exception -> L10
        return r3;
    L16:
        if (r6.size() <= 0) goto L21;
        int r7 = r6.size();     // Catch: Exception -> L10
        JSONArray r8 = new JSONArray();     // Catch: Exception -> L10
    L18:
        if (r5 >= r7) goto L20;
        r8.put(r6.get(r5));     // Catch: Exception -> L10
        r5 = r5 + 1;     // Catch: Exception -> L10
        goto L18
    L20:
        r3.put("ad_source_timeout", r8);     // Catch: Exception -> L10
        goto L21
    L6:
        if (r4.size() <= 0) goto L13;
        int r9 = r4.size();     // Catch: Exception -> L10
        JSONArray r10 = new JSONArray();     // Catch: Exception -> L10
        int r11 = 0;
    L8:
        if (r11 >= r9) goto L12;
        r10.put(r4.get(r11));     // Catch: Exception -> L10
        r11 = r11 + 1;     // Catch: Exception -> L10
        goto L8
    L12:
        r3.put("adSourceList", r10);     // Catch: Exception -> L10
    L10:
        e = move-exception;
        e.printStackTrace();
        return r3;
    }

    public List<Integer> b() {
        return this.f55713b;
    }

    public void c(String r3) {
        this.A = r3;
    }

    public void d(int r3) {
        this.f55718g = r3;
    }

    public int e() {
        return this.f55716e;
    }

    public int f() {
        return this.f55717f;
    }

    public int g() {
        return this.f55719h;
    }

    public int h() {
        return this.f55720i;
    }

    public int i() {
        return this.f55721j;
    }

    public long j() {
        return this.f55722k;
    }

    public long k() {
        return this.f55723l;
    }

    public int l() {
        return this.f55724m;
    }

    public int m() {
        return this.f55725n;
    }

    public int n() {
        return this.f55726o;
    }

    public long o() {
        return this.f55727p;
    }

    public long p() {
        return this.f55728q;
    }

    public int q() {
        return this.f55729r;
    }

    public int r() {
        return this.f55731t;
    }

    public int s() {
        return this.f55732u;
    }

    public int t() {
        return this.f55734w;
    }

    public String toString() {
        List<Integer> r3 = this.f55713b;
        String r4 = "";
        if (r3 == null) goto L11;
        if (r3.size() <= 0) goto L11;
        Iterator<Integer> r5 = this.f55713b.iterator();
    L8:
        if (r5.hasNext() == false) goto L11;
        r4 = r4 + r5.next() + ",";
    L11:
        return "offset = " + y() + " unitId = " + this.K + " fbPlacementId = " + this.f55730s + r4;
    }

    public int u() {
        return this.f55735x;
    }

    public int v() {
        return this.f55736y;
    }

    public String w() {
        return this.f55737z;
    }

    public String x() {
        return this.A;
    }

    public void y(int r3) {
        this.J = r3;
    }

    public String z() {
        return this.C;
    }

    public void b(List<Integer> r3) {
        this.f55714c = r3;
    }

    public List<Integer> c() {
        return this.f55714c;
    }

    public int d() {
        return this.f55715d;
    }

    public void e(int r3) {
        this.f55719h = r3;
    }

    public void f(int r3) {
        this.f55720i = r3;
    }

    public void g(int r3) {
        this.f55721j = r3;
    }

    public void h(int r3) {
        this.f55724m = r3;
    }

    public void i(int r3) {
        this.f55725n = r3;
    }

    public void j(int r3) {
        this.f55726o = r3;
    }

    public void k(int r3) {
        this.f55729r = r3;
    }

    public void l(int r3) {
        this.f55731t = r3;
    }

    public void m(int r3) {
        this.f55732u = r3;
    }

    public void n(int r3) {
        this.f55733v = r3;
    }

    public void o(int r3) {
        this.f55734w = r3;
    }

    public void p(int r3) {
        this.f55735x = r3;
    }

    public void q(int r3) {
        this.f55736y = r3;
    }

    public void r(int r3) {
        this.B = r3;
    }

    public void s(int r3) {
        this.D = r3;
    }

    public void t(int r3) {
        this.E = r3;
    }

    public void u(int r3) {
        this.F = r3;
    }

    public void v(int r3) {
        this.G = r3;
    }

    public void w(int r3) {
        this.H = r3;
    }

    public void x(int r3) {
        this.I = r3;
    }

    public int y() {
        return this.B;
    }

    public void z(int r3) {
        this.N = r3;
    }

    public void b(int r3) {
        this.f55716e = r3;
    }

    public void c(int r3) {
        this.f55717f = r3;
    }

    public void d(long r3) {
        this.f55728q = r3;
    }

    public void e(String r3) {
        this.K = r3;
    }

    public void f(String r3) {
        this.L = r3;
    }

    public void g(String r3) {
        this.M = r3;
    }

    public void b(long r3) {
        this.f55723l = r3;
    }

    public void c(long r3) {
        this.f55727p = r3;
    }

    public void d(String r3) {
        this.C = r3;
    }

    public void b(String r3) {
        this.f55737z = r3;
    }

    public String a() {
        return this.f55712a;
    }

    public void a(String r3) {
        this.f55712a = r3;
        com.mbridge.msdk.foundation.controller.a.f53421r.put(this.K, r3);
    }

    public void a(List<Integer> r3) {
        this.f55713b = r3;
    }

    public void a(int r3) {
        this.f55715d = r3;
    }

    public void a(long r3) {
        this.f55722k = r3;
    }
}
