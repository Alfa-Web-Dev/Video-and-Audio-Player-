package com.mbridge.msdk.videocommon.setting;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.mbridge.msdk.foundation.tools.k0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class c {
    private static g W;
    public static String X;
    private int A;
    private int B;
    private int C;
    private int D;
    private int E;
    private int F;
    private int G;
    private int H;
    private int I;
    private String J;
    private int K;
    private String L;
    private int M;
    private String N;
    private String O;
    private String P;
    private int Q;
    private int R;
    private int S;
    private String T;
    private JSONArray U;
    private JSONObject V;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f58449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f58450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<com.mbridge.msdk.videocommon.entity.b> f58451c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f58452d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f58453e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f58454f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f58455g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f58456h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f58457i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f58458j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f58459k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f58460l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f58461m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f58462n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f58463o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f58464p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f58465q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private double f58466r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f58467s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ArrayList<Integer> f58468t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f58469u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f58470v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f58471w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f58472x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f58473y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f58474z;

    static {
    }

    public c() {
        this.f58453e = -1;
        this.f58454f = 0;
        this.f58455g = 0;
        this.f58456h = 1;
        this.f58457i = 1;
        this.f58458j = 1;
        this.f58459k = 1;
        this.f58460l = 5;
        this.f58461m = 1;
        this.f58462n = 3;
        this.f58463o = 80;
        this.f58464p = 100;
        this.f58465q = 0;
        this.f58466r = 1.0d;
        this.f58467s = -1;
        this.f58469u = 3;
        this.f58470v = 1;
        this.f58471w = 100;
        this.f58472x = 60;
        this.f58473y = 0;
        this.f58474z = 70;
        this.A = 0;
        this.B = -1;
        this.C = -1;
        this.D = -1;
        this.F = 20;
        this.H = 0;
        this.I = 1;
        this.J = "";
        this.K = 1;
        this.L = "";
        this.M = 1;
        this.N = "Virtual Item";
        this.O = "";
        this.P = "";
        this.Q = 0;
        this.R = 1;
        this.S = 60;
        this.T = "";
    }

    public void A(int r3) {
        this.f58473y = r3;
    }

    public void B(int r3) {
        this.f58470v = r3;
    }

    public void C(int r3) {
        this.f58463o = r3;
    }

    public int D() {
        return this.D;
    }

    public int E() {
        return this.C;
    }

    public int F() {
        return this.B;
    }

    public void G(int r3) {
        this.D = r3;
    }

    public void H(int r3) {
        this.C = r3;
    }

    public void I(int r3) {
        this.B = r3;
    }

    public void a(ArrayList<Integer> r3) {
        this.f58468t = r3;
    }

    public void b(String r3) {
        this.O = r3;
        com.mbridge.msdk.foundation.controller.a.f53421r.put(this.f58449a, r3);
    }

    public void c(int r3) {
        if (r3 > 0) goto L5;
        this.K = 1;
        return;
    L5:
        this.K = r3;
    }

    public void d(int r3) {
        this.H = r3;
    }

    public void e(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        this.N = this.J;
        return;
    L6:
        this.N = r3;
    }

    public void f(String r3) {
        this.f58450b = r3;
    }

    public void g(String r3) {
        this.P = r3;
    }

    public int h() {
        return this.f58455g;
    }

    public void i(String r3) {
        this.J = r3;
    }

    public void j(int r3) {
        this.f58455g = r3;
    }

    public int k() {
        return this.A;
    }

    public void l(int r3) {
        this.M = r3;
    }

    public void m(int r3) {
        this.A = r3;
    }

    public void n(int r3) {
        this.f58461m = r3;
    }

    public void o(int r3) {
        this.G = r3;
    }

    public int p() {
        return this.f58471w;
    }

    public int q() {
        return this.f58472x;
    }

    public int r() {
        return this.f58460l;
    }

    public void s(int r3) {
        this.f58471w = r3;
    }

    public void t(int r3) {
        this.f58472x = r3;
    }

    public int u() {
        return this.f58453e;
    }

    public void v(int r3) {
        this.f58454f = r3;
    }

    public void w(int r3) {
        this.f58453e = r3;
    }

    public String x() {
        return this.P;
    }

    public int y() {
        return this.f58473y;
    }

    public void z(int r3) {
        this.f58467s = r3;
    }

    public int A() {
        return this.f58470v;
    }

    public JSONArray B() {
        return this.U;
    }

    public int C() {
        return this.R;
    }

    public void D(int r3) {
        this.f58462n = r3;
    }

    public void E(int r3) {
        this.f58459k = r3;
    }

    public void F(int r3) {
        this.R = r3;
    }

    public String G() {
        return this.T;
    }

    public JSONObject H() {
        JSONObject r3 = new JSONObject();
        r3.put("unitId", this.f58449a);     // Catch: Exception -> L11
        r3.put("callbackType", this.f58456h);     // Catch: Exception -> L11
        List<com.mbridge.msdk.videocommon.entity.b> r4 = this.f58451c;     // Catch: Exception -> L11
        if (r4 != null) goto L6;
    L14:
        r3.put("aqn", this.f58457i);     // Catch: Exception -> L11
        r3.put("acn", this.f58458j);     // Catch: Exception -> L11
        r3.put("vcn", this.f58459k);     // Catch: Exception -> L11
        r3.put("offset", this.f58460l);     // Catch: Exception -> L11
        r3.put("dlnet", this.f58461m);     // Catch: Exception -> L11
        r3.put("tv_start", this.f58462n);     // Catch: Exception -> L11
        r3.put("tv_end", this.f58463o);     // Catch: Exception -> L11
        r3.put(CampaignEx.JSON_KEY_READY_RATE, this.f58464p);     // Catch: Exception -> L11
        r3.put("endscreen_type", this.G);     // Catch: Exception -> L11
        r3.put("daily_play_cap", this.A);     // Catch: Exception -> L11
        r3.put("video_skip_time", this.B);     // Catch: Exception -> L11
        r3.put("video_skip_result", this.C);     // Catch: Exception -> L11
        r3.put("video_interactive_type", this.D);     // Catch: Exception -> L11
        r3.put("orientation", this.f58473y);     // Catch: Exception -> L11
        r3.put("close_button_delay", this.E);     // Catch: Exception -> L11
        r3.put("playclosebtn_tm", this.f58453e);     // Catch: Exception -> L11
        r3.put("play_ctdown", this.f58454f);     // Catch: Exception -> L11
        r3.put("close_alert", this.f58455g);     // Catch: Exception -> L11
        r3.put("rfpv", this.f58467s);     // Catch: Exception -> L11
        r3.put("vdcmp", this.f58466r);     // Catch: Exception -> L11
        JSONArray r5 = new JSONArray();     // Catch: Exception -> L11
        ArrayList<Integer> r6 = this.f58468t;     // Catch: Exception -> L11
        if (r6 != null) goto L17;
    L23:
        r3.put("atl_dyt", this.f58469u);     // Catch: Exception -> L11
        r3.put("tmorl", this.f58470v);     // Catch: Exception -> L11
        r3.put("placementid", this.f58450b);     // Catch: Exception -> L11
        r3.put("ltafemty", this.f58471w);     // Catch: Exception -> L11
        r3.put("ltorwc", this.f58472x);     // Catch: Exception -> L11
        r3.put(RewardPlus.AMOUNT_MAX, this.H);     // Catch: Exception -> L11
        r3.put(RewardPlus.CALLBACK_RULE, this.I);     // Catch: Exception -> L11
        r3.put(RewardPlus.VIRTUAL_CURRENCY, this.J);     // Catch: Exception -> L11
        r3.put(RewardPlus.AMOUNT, this.K);     // Catch: Exception -> L11
        r3.put("icon", this.L);     // Catch: Exception -> L11
        r3.put(RewardPlus.CURRENCY_ID, this.M);     // Catch: Exception -> L11
        r3.put("name", this.N);     // Catch: Exception -> L11
        r3.put("isDefault", this.Q);     // Catch: Exception -> L11
        r3.put("video_error_rule", this.R);     // Catch: Exception -> L11
        r3.put("loadtmo", this.S);     // Catch: Exception -> L11
        r3.put("vtag", this.T);     // Catch: Exception -> L11
        return r3;
    L17:
        if (r6.size() <= 0) goto L22;
        Iterator<Integer> r7 = this.f58468t.iterator();     // Catch: Exception -> L11
    L20:
        if (r7.hasNext() == false) goto L22;
        r5.put(r7.next());     // Catch: Exception -> L11
    L22:
        r3.put("atl_type", r5);     // Catch: Exception -> L11
        goto L23
    L6:
        if (r4.size() <= 0) goto L14;
        JSONArray r8 = new JSONArray();     // Catch: Exception -> L11
        Iterator<com.mbridge.msdk.videocommon.entity.b> r9 = this.f58451c.iterator();     // Catch: Exception -> L11
    L9:
        if (r9.hasNext() == false) goto L13;
        com.mbridge.msdk.videocommon.entity.b r10 = r9.next();     // Catch: Exception -> L11
        JSONObject r11 = new JSONObject();     // Catch: Exception -> L11
        r11.put("id", r10.a());     // Catch: Exception -> L11
        r11.put("timeout", r10.b());     // Catch: Exception -> L11
        r8.put(r11);     // Catch: Exception -> L11
        goto L9
    L13:
        r3.put("adSourceList", r8);     // Catch: Exception -> L11
    L11:
        e = move-exception;
        e.printStackTrace();
        return r3;
    }

    public String a() {
        return this.O;
    }

    public int d() {
        return this.K;
    }

    public int f() {
        return this.f58469u;
    }

    public void g(int r3) {
        this.I = r3;
    }

    public void h(int r3) {
        this.f58456h = r3;
    }

    public int i() {
        return this.E;
    }

    public void j(String r3) {
        this.T = r3;
    }

    public void k(int r3) {
        this.E = r3;
    }

    public int l() {
        return this.f58461m;
    }

    public int m() {
        return this.G;
    }

    public int n() {
        return this.f58474z;
    }

    public int o() {
        return this.S;
    }

    public void p(int r3) {
        this.f58474z = r3;
    }

    public void q(int r3) {
        this.Q = r3;
    }

    public void r(int r3) {
        this.S = r3;
    }

    public String s() {
        return this.N;
    }

    public String t() {
        return this.f58450b;
    }

    public void u(int r3) {
        this.f58460l = r3;
    }

    public int v() {
        return this.F;
    }

    public int w() {
        return this.f58464p;
    }

    public void x(int r3) {
        this.F = r3;
    }

    public void y(int r3) {
        this.f58464p = r3;
    }

    public Queue<Integer> z() {
        List<com.mbridge.msdk.videocommon.entity.b> r3 = this.f58451c;     // Catch: Exception -> L16
        if (r3 != null) goto L6;
    L18:
        return null;
    L6:
        if (r3.size() <= 0) goto L18;
        LinkedList r4 = new LinkedList();     // Catch: Exception -> L16
        int r5 = 0;
    L21:
    L13:
        Exception e3 = e;
    L19:
        e3.printStackTrace();
        return r4;
    L10:
        if (r5 >= this.f58451c.size()) goto L15;
        r4.add(Integer.valueOf(this.f58451c.get(r5).b()));     // Catch: Exception -> L13
        r5 = r5 + 1;
        goto L21
    L15:
        return r4;
    L16:
        e = move-exception;
        r4 = null;
        e3 = e;
        goto L19
    }

    public void a(long r3) {
        this.f58452d = r3;
    }

    public int b() {
        return this.f58458j;
    }

    public String c() {
        return X;
    }

    public void d(String r3) {
        this.L = r3;
    }

    public void f(int r3) {
        this.f58469u = r3;
    }

    public int g() {
        return this.f58465q;
    }

    public void h(String r3) {
        this.f58449a = r3;
    }

    public void i(int r3) {
        this.f58465q = r3;
    }

    public long j() {
        return this.f58452d;
    }

    public void a(List<com.mbridge.msdk.videocommon.entity.b> r3) {
        this.f58451c = r3;
    }

    public void b(int r3) {
        this.f58458j = r3;
    }

    public void c(String r3) {
        X = r3;
    }

    public int e() {
        return this.f58457i;
    }

    public void a(double r3) {
        this.f58466r = r3;
    }

    public void b(JSONObject r3) {
        this.V = r3;
    }

    public void e(int r3) {
        this.f58457i = r3;
    }

    public boolean a(int r3) {
        ArrayList<Integer> r4 = this.f58468t;
        if (r4 != null) goto L5;
        return false;
    L5:
        if (r4.size() > 0) goto L7;
        return false;
    L7:
        return this.f58468t.contains(Integer.valueOf(r3));
    }

    public static c a(String r10) {
        if (W != null) goto L5;
        W = g.a(com.mbridge.msdk.foundation.controller.c.n().d());
    L5:
        c r3 = null;
        if (TextUtils.isEmpty(r10) == false) goto L52;
    L50:
        return r3;
    L52:
        JSONObject r4 = new JSONObject(r10);     // Catch: Exception -> L48
        String r11 = r4.optString("vtag", "");     // Catch: Exception -> L48
        String r5 = r4.optString("rid", "");     // Catch: Exception -> L48
        JSONArray r6 = r4.optJSONArray("unitSetting");     // Catch: Exception -> L48
        if (r6 == null) goto L50;
        JSONObject r7 = r6.optJSONObject(0);     // Catch: Exception -> L48
        if (r7 == null) goto L50;
        String r8 = r7.optString("unitId");     // Catch: Exception -> L48
        if (TextUtils.isEmpty(r8) == true) goto L50;
        c r9 = new c();     // Catch: Exception -> L48
        r9.j(r11);     // Catch: Exception -> L46
        r9.g(r5);     // Catch: Exception -> L46
        List<com.mbridge.msdk.videocommon.entity.b> r12 = com.mbridge.msdk.videocommon.entity.b.a(r7.optJSONArray("adSourceList"));     // Catch: Exception -> L46
        r9.h(r8);     // Catch: Exception -> L46
        r9.a(r12);     // Catch: Exception -> L46
        r9.h(r7.optInt("callbackType"));     // Catch: Exception -> L46
        int r13 = r7.optInt("aqn", 1);     // Catch: Exception -> L46
        if (r13 > 0) goto L17;
        r13 = 1;
    L17:
        r9.e(r13);     // Catch: Exception -> L46
        int r14 = r7.optInt("acn", 1);     // Catch: Exception -> L46
        if (r14 >= 0) goto L20;
        r14 = 1;
    L20:
        r9.b(r14);     // Catch: Exception -> L46
        r9.E(r7.optInt("vcn", 5));     // Catch: Exception -> L46
        r9.u(r7.optInt("offset", 5));     // Catch: Exception -> L46
        r9.n(r7.optInt("dlnet", 1));     // Catch: Exception -> L46
        r9.o(r7.optInt("endscreen_type", 2));     // Catch: Exception -> L46
        int r15 = 3;
        r9.D(r7.optInt("tv_start", 3));     // Catch: Exception -> L46
        r9.C(r7.optInt("tv_end", 80));     // Catch: Exception -> L46
        r9.y(r7.optInt(CampaignEx.JSON_KEY_READY_RATE, 100));     // Catch: Exception -> L46
        r9.i(r7.optInt("cd_rate", 0));     // Catch: Exception -> L46
        r9.a(r4.optLong("current_time"));     // Catch: Exception -> L46
        r9.A(r7.optInt("orientation", 0));     // Catch: Exception -> L46
        r9.m(r7.optInt("daily_play_cap", 0));     // Catch: Exception -> L46
        r9.I(r7.optInt("video_skip_time", -1));     // Catch: Exception -> L46
        r9.H(r7.optInt("video_skip_result", 2));     // Catch: Exception -> L46
        r9.G(r7.optInt("video_interactive_type", -1));     // Catch: Exception -> L46
        r9.k(r7.optInt("close_button_delay", 1));     // Catch: Exception -> L46
        r9.w(r7.optInt("playclosebtn_tm", -1));     // Catch: Exception -> L46
        r9.v(r7.optInt("play_ctdown", 0));     // Catch: Exception -> L46
        r9.j(r7.optInt("close_alert", 0));     // Catch: Exception -> L46
        r9.x(r7.optInt("rdrct", 20));     // Catch: Exception -> L46
        r9.p(r7.optInt("load_global_timeout", 70));     // Catch: Exception -> L46
        r9.z(r7.optInt("rfpv", -1));     // Catch: Exception -> L46
        r9.a(r7.optDouble("vdcmp", 1.0d));     // Catch: Exception -> L46
        r9.c(r7.optString("atzu"));     // Catch: Exception -> L46
        JSONArray r16 = r7.optJSONArray("atl_type");     // Catch: Exception -> L46
        ArrayList<Integer> r17 = new ArrayList();     // Catch: Exception -> L46
        if (r16 == null) goto L28;
        int r18 = 0;
    L24:
        if (r18 >= r16.length()) goto L29;
        r17.add(Integer.valueOf(r16.getInt(r18)));     // Catch: Exception -> L26
        r18 = r18 + 1;     // Catch: Exception -> L26
    L29:
        r9.a(r17);     // Catch: Exception -> L26
    L32:
        int r19 = r7.optInt("atl_dyt", 0);     // Catch: Exception -> L46
        if (r19 <= 0) goto L35;
        r15 = r19;
    L35:
        r9.f(r15);     // Catch: Exception -> L46
        int r110 = r7.optInt("tmorl", 1);     // Catch: Exception -> L46
        if (r110 > 2) goto L38;
        if (r110 <= 0) goto L38;
    L39:
        r9.B(r110);     // Catch: Exception -> L46
        r9.f(r7.optString("placementid"));     // Catch: Exception -> L46
        r9.s(r7.optInt("ltafemty", 10));     // Catch: Exception -> L46
        r9.t(r7.optInt("ltorwc", 60));     // Catch: Exception -> L46
        r9.b(r7.optString("ab_id"));     // Catch: Exception -> L46
        r9.d(r7.optInt(RewardPlus.AMOUNT_MAX, 0));     // Catch: Exception -> L46
        r9.g(r7.optInt(RewardPlus.CALLBACK_RULE, 1));     // Catch: Exception -> L46
        r9.i(r7.optString(RewardPlus.VIRTUAL_CURRENCY, ""));     // Catch: Exception -> L46
        r9.c(r7.optInt(RewardPlus.AMOUNT, 1));     // Catch: Exception -> L46
        r9.d(r7.optString("icon", ""));     // Catch: Exception -> L46
        r9.l(r7.optInt(RewardPlus.CURRENCY_ID, 1));     // Catch: Exception -> L46
        r9.e(r7.optString("name", "Virtual Item"));     // Catch: Exception -> L46
        r9.F(r7.optInt("video_error_rule", 1));     // Catch: Exception -> L46
        r9.r(r7.optInt("loadtmo", 60));     // Catch: Exception -> L46
        r9.a(r7.optJSONArray("local_cache_info"));     // Catch: Exception -> L46
        String r111 = r7.optString("retry_strategy");     // Catch: Exception -> L51
        if (TextUtils.isEmpty(r111) == true) goto L45;
        String r112 = k0.a(r111);     // Catch: Exception -> L51
        if (TextUtils.isEmpty(r112) == true) goto L45;
        r9.b(new JSONObject(r112));     // Catch: Exception -> L51
    L45:
        return r9;
    L38:
        r110 = 1;
        goto L39
    L28:
        r17.add(4);     // Catch: Exception -> L26
        r17.add(6);     // Catch: Exception -> L26
    L26:
        e = move-exception;
        e.printStackTrace();     // Catch: Exception -> L46
    L46:
        e = e;
        r3 = r9;
    L49:
        e.printStackTrace();
    L48:
        e = e;
        goto L49
    }

    public static c a(JSONObject r10) {
        c r3 = null;
        if (r10 != null) goto L40;
    L38:
        return r3;
    L40:
        c r4 = new c();     // Catch: Exception -> L36
        r4.a(com.mbridge.msdk.videocommon.entity.b.a(r10.optJSONArray("adSourceList")));     // Catch: Exception -> L34
        r4.h(r10.optInt("callbackType"));     // Catch: Exception -> L34
        int r5 = r10.optInt("aqn", 1);     // Catch: Exception -> L34
        if (r5 > 0) goto L8;
        r5 = 1;
    L8:
        r4.e(r5);     // Catch: Exception -> L34
        int r6 = r10.optInt("acn", 1);     // Catch: Exception -> L34
        if (r6 >= 0) goto L11;
        r6 = 1;
    L11:
        r4.b(r6);     // Catch: Exception -> L34
        r4.E(r10.optInt("vcn", 5));     // Catch: Exception -> L34
        r4.u(r10.optInt("offset", 5));     // Catch: Exception -> L34
        r4.n(r10.optInt("dlnet", 1));     // Catch: Exception -> L34
        r4.o(r10.optInt("endscreen_type", 2));     // Catch: Exception -> L34
        r4.D(r10.optInt("tv_start", 3));     // Catch: Exception -> L34
        r4.C(r10.optInt("tv_end", 80));     // Catch: Exception -> L34
        r4.y(r10.optInt(CampaignEx.JSON_KEY_READY_RATE, 100));     // Catch: Exception -> L34
        r4.a(r10.optLong("current_time"));     // Catch: Exception -> L34
        r4.A(r10.optInt("orientation", 0));     // Catch: Exception -> L34
        r4.m(r10.optInt("daily_play_cap", 0));     // Catch: Exception -> L34
        r4.I(r10.optInt("video_skip_time", -1));     // Catch: Exception -> L34
        r4.H(r10.optInt("video_skip_result", 2));     // Catch: Exception -> L34
        r4.G(r10.optInt("video_interactive_type", -1));     // Catch: Exception -> L34
        r4.k(r10.optInt("close_button_delay", 1));     // Catch: Exception -> L34
        r4.w(r10.optInt("playclosebtn_tm", -1));     // Catch: Exception -> L34
        r4.v(r10.optInt("play_ctdown", 0));     // Catch: Exception -> L34
        r4.j(r10.optInt("close_alert", 0));     // Catch: Exception -> L34
        r4.x(r10.optInt("rdrct", 20));     // Catch: Exception -> L34
        r4.z(r10.optInt("rfpv", -1));     // Catch: Exception -> L34
        r4.a(r10.optDouble("vdcmp", 1.0d));     // Catch: Exception -> L34
        r4.p(r10.optInt("load_global_timeout", 70));     // Catch: Exception -> L34
        JSONArray r7 = r10.optJSONArray("atl_type");     // Catch: Exception -> L34
        ArrayList<Integer> r8 = new ArrayList();     // Catch: Exception -> L34
        if (r7 == null) goto L19;
        int r9 = 0;
    L15:
        if (r9 >= r7.length()) goto L20;
        r8.add(Integer.valueOf(r7.getInt(r9)));     // Catch: Exception -> L17
        r9 = r9 + 1;     // Catch: Exception -> L17
    L20:
        r4.a(r8);     // Catch: Exception -> L17
    L23:
        r4.f(r10.optInt("atl_dyt", 3));     // Catch: Exception -> L34
        int r11 = r10.optInt("tmorl", 1);     // Catch: Exception -> L34
        if (r11 > 2) goto L26;
        if (r11 <= 0) goto L26;
    L27:
        r4.B(r11);     // Catch: Exception -> L34
        r4.f(r10.optString("placementid"));     // Catch: Exception -> L34
        r4.s(r10.optInt("ltafemty", 10));     // Catch: Exception -> L34
        r4.t(r10.optInt("ltorwc", 60));     // Catch: Exception -> L34
        r4.b(r10.optString("ab_id"));     // Catch: Exception -> L34
        r4.g(r10.optString("rid", ""));     // Catch: Exception -> L34
        r4.d(r10.optInt(RewardPlus.AMOUNT_MAX, 0));     // Catch: Exception -> L34
        r4.g(r10.optInt(RewardPlus.CALLBACK_RULE, 1));     // Catch: Exception -> L34
        r4.i(r10.optString(RewardPlus.VIRTUAL_CURRENCY, ""));     // Catch: Exception -> L34
        r4.c(r10.optInt(RewardPlus.AMOUNT, 1));     // Catch: Exception -> L34
        r4.d(r10.optString("icon", ""));     // Catch: Exception -> L34
        r4.l(r10.optInt(RewardPlus.CURRENCY_ID, 1));     // Catch: Exception -> L34
        r4.e(r10.optString("name", "Virtual Item"));     // Catch: Exception -> L34
        r4.F(r10.optInt("video_error_rule", 1));     // Catch: Exception -> L34
        r4.r(r10.optInt("loadtmo", 60));     // Catch: Exception -> L34
        r4.j(r10.optString("vtag", ""));     // Catch: Exception -> L34
        r4.a(r10.optJSONArray("local_cache_info"));     // Catch: Exception -> L34
        String r12 = r10.optString("retry_strategy");     // Catch: Exception -> L39
        if (TextUtils.isEmpty(r12) == true) goto L33;
        String r13 = k0.a(r12);     // Catch: Exception -> L39
        if (TextUtils.isEmpty(r13) == true) goto L33;
        r4.b(new JSONObject(r13));     // Catch: Exception -> L39
    L33:
        return r4;
    L26:
        r11 = 1;
        goto L27
    L19:
        r8.add(4);     // Catch: Exception -> L17
        r8.add(6);     // Catch: Exception -> L17
    L17:
        e = move-exception;
        e.printStackTrace();     // Catch: Exception -> L34
    L34:
        e = e;
        r3 = r4;
    L37:
        e.printStackTrace();
    L36:
        e = e;
        goto L37
    }

    public void a(JSONArray r3) {
        this.U = r3;
    }
}
