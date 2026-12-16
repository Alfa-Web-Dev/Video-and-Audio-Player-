package com.mbridge.msdk.foundation.same.report.metrics;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class c implements Serializable, Cloneable {
    private int A;
    private int B;
    private CampaignEx C;
    private CopyOnWriteArrayList<CampaignEx> D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f54024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, Map<String, String>> f54025b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, Map<String, String>> f54026c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map<String, Map<String, String>> f54027d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Map<String, Long> f54028e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.mbridge.msdk.foundation.error.b f54029f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f54030g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private CopyOnWriteArrayList<CampaignEx> f54031h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f54032i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f54033j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f54034k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f54035l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f54036m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f54037n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f54038o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f54039p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f54040q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f54041r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f54042s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f54043t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f54044u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f54045v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f54046w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f54047x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f54048y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f54049z;

    public c() {
        this.f54024a = false;
        this.f54025b = new HashMap();
        this.f54026c = new HashMap();
        this.f54027d = new HashMap();
        this.f54028e = new HashMap();
        this.f54030g = "";
        this.f54031h = new CopyOnWriteArrayList();
        this.f54042s = -1;
        this.f54044u = false;
        this.f54046w = false;
        this.D = new CopyOnWriteArrayList();
    }

    public int A() {
        return this.B;
    }

    public String B() {
        if (TextUtils.isEmpty(this.f54032i) == false) goto L5;
    L18:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L23;
        e.printStackTrace();
    L23:
        return this.f54032i;
    L7:
        if (TextUtils.isEmpty(this.f54032i) == false) goto L23;
        String r3 = this.f54030g + this.f54041r;     // Catch: Exception -> L18
        Map<String, Map<String, String>> r4 = this.f54025b;     // Catch: Exception -> L18
        if (r4 == null) goto L23;
        if (r4.containsKey(r3) == false) goto L23;
        Map<String, String> r5 = this.f54025b.get(r3);     // Catch: Exception -> L18
        if (r5 == null) goto L23;
        if (r5.containsKey(MBridgeConstans.PROPERTIES_UNIT_ID) == false) goto L23;
        this.f54032i = r5.get(MBridgeConstans.PROPERTIES_UNIT_ID);     // Catch: Exception -> L18
        goto L23
    L5:
        return this.f54032i;
    }

    public String C() {
        return this.f54037n;
    }

    public boolean D() {
        return this.f54044u;
    }

    public boolean E() {
        return this.f54046w;
    }

    public boolean F() {
        return this.f54045v;
    }

    public boolean G() {
        return this.f54024a;
    }

    public void a(boolean r3) {
        this.f54044u = r3;
    }

    public void b(List<CampaignEx> r3) {
        if (r3 == null) goto L18;
    L8:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L20;
        e.printStackTrace();
        return;
    L20:
        return;
    L4:
        if (r3.size() > 0) goto L6;
        return;
    L6:
        if (this.D.isEmpty() == true) goto L10;
        this.D.clear();     // Catch: Exception -> L8
    L10:
        this.D.addAll(r3);     // Catch: Exception -> L8
        return;
    }

    public Map<String, String> c(String r7) {
        if (TextUtils.isEmpty(r7) == false) goto L6;
        return null;
    L6:
        e r3 = new e();
        this.f54041r = r7;     // Catch: Exception -> L10
        r3.a("ts", Long.valueOf(System.currentTimeMillis()));     // Catch: Exception -> L10
        if (TextUtils.isEmpty(B()) == true) goto L13;
        r3.a(MBridgeConstans.PROPERTIES_UNIT_ID, B());     // Catch: Exception -> L10
    L13:
        if (this.f54033j == 0) goto L16;
        r3.a("adtp", Integer.valueOf(g()));     // Catch: Exception -> L10
    L16:
        if (TextUtils.isEmpty(s()) == true) goto L19;
        r3.a(CampaignEx.JSON_KEY_HB, s());     // Catch: Exception -> L10
    L19:
        if (TextUtils.isEmpty(l()) == true) goto L22;
        r3.a("bid_tk", l());     // Catch: Exception -> L10
    L22:
        if (TextUtils.isEmpty(r7) == true) goto L25;
        r3.a("key", r7);     // Catch: Exception -> L10
    L25:
        if (Arrays.asList(b.f54009a).contains(r7) == false) goto L33;
        if (D() == false) goto L29;
        String r4 = "1";
    L30:
        r3.a("from_cache", r4);     // Catch: Exception -> L10
        goto L33
    L29:
        r4 = "2";
    L33:
        if ("2000047".contains(r7) == false) goto L40;
        com.mbridge.msdk.foundation.error.b r5 = u();     // Catch: Exception -> L10
        if (r5 == null) goto L40;
        r3.a("type", Integer.valueOf(r5.h()));     // Catch: Exception -> L10
        r3.a("reason", r5.l());     // Catch: Exception -> L10
        if (TextUtils.isEmpty(r5.m()) == true) goto L40;
        r3.a("reason_d", r5.m());     // Catch: Exception -> L10
        r3.a("type_d", Integer.valueOf(r5.n()));     // Catch: Exception -> L10
    L40:
        if ("2000048".contains(r7) == false) goto L47;
        com.mbridge.msdk.foundation.error.b r8 = u();     // Catch: Exception -> L10
        if (r8 == null) goto L47;
        if (TextUtils.isEmpty(r8.m()) == true) goto L47;
        r3.a("type", Integer.valueOf(r8.n()));     // Catch: Exception -> L10
        r3.a("reason", r8.m());     // Catch: Exception -> L10
    L47:
        if (this.f54033j != 296) goto L49;
        r3.a("auto_load", j());     // Catch: Exception -> L10
        r3.a("auto_refresh", Integer.valueOf(i()));     // Catch: Exception -> L10
        r3.a("auto_refresh_interval", Integer.valueOf(k()));     // Catch: Exception -> L10
        r3.a(TTContentsEventConstants.Params.EVENT_PROPERTY_CONTENT_TYPE, Integer.valueOf(p()));     // Catch: Exception -> L10
        r3.a("temp_display_type", Integer.valueOf(A()));     // Catch: Exception -> L10
    L49:
        a(r3);     // Catch: Exception -> L10
    L55:
        return r3.a();
    L10:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L55;
        e.printStackTrace();
        goto L55
    }

    @NonNull
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public void d(String r4) {
        if (this.f54028e != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r4) == true) goto L9;
        this.f54028e.put(r4, Long.valueOf(System.currentTimeMillis()));
        return;
    }

    public void e(int r3) {
        this.f54042s = r3;
    }

    public void f(String r3) {
        this.f54040q = r3;
    }

    public int g() {
        return this.f54033j;
    }

    public void h(String r3) {
        this.f54039p = r3;
    }

    public void i(String r3) {
        this.f54030g = r3;
    }

    public void j(String r3) {
        this.f54041r = r3;
    }

    public void k(String r3) {
        this.f54035l = r3;
    }

    public String l() {
        return this.f54034k;
    }

    public List<CampaignEx> m() {
        return this.f54031h;
    }

    public CampaignEx n() {
        return this.C;
    }

    public List<CampaignEx> o() {
        return this.D;
    }

    public int p() {
        return this.A;
    }

    public int q() {
        return this.f54042s;
    }

    public int r() {
        return this.f54043t;
    }

    public String s() {
        return this.f54039p;
    }

    public String t() {
        return this.f54030g;
    }

    public com.mbridge.msdk.foundation.error.b u() {
        return this.f54029f;
    }

    public Map<String, Map<String, String>> v() {
        return this.f54027d;
    }

    public Map<String, Map<String, String>> w() {
        return this.f54025b;
    }

    public String x() {
        return this.f54035l;
    }

    public String y() {
        return this.f54038o;
    }

    public String z() {
        return this.f54036m;
    }

    public void a(List<CampaignEx> r3) {
        if (r3 == null) goto L18;
    L8:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L20;
        e.printStackTrace();
        return;
    L20:
        return;
    L4:
        if (r3.isEmpty() == false) goto L6;
        return;
    L6:
        if (this.f54031h.isEmpty() == true) goto L10;
        this.f54031h.clear();     // Catch: Exception -> L8
    L10:
        this.f54031h.addAll(r3);     // Catch: Exception -> L8
        return;
    }

    public void e(String r3) {
        if (TextUtils.isEmpty(r3) == true) goto L21;
        String r4 = this.f54030g + r3;     // Catch: Exception -> L11
        Map<String, Map<String, String>> r5 = this.f54025b;     // Catch: Exception -> L11
        if (r5 != null) goto L8;
        return;
    L8:
        if (r5.containsKey(r4) == false) goto L19;
        this.f54025b.remove(r4);     // Catch: Exception -> L11
        return;
    L19:
        return;
    L11:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L20;
        e.printStackTrace();
        return;
    L20:
        return;
    }

    public void f(int r3) {
        this.f54043t = r3;
    }

    public void g(String r3) {
        this.f54034k = r3;
    }

    public int i() {
        return this.f54048y;
    }

    public String j() {
        return this.f54040q;
    }

    public int k() {
        return this.f54049z;
    }

    public void l(String r3) {
        this.f54038o = r3;
    }

    public void m(String r3) {
        this.f54036m = r3;
    }

    public void n(String r3) {
        this.f54032i = r3;
    }

    public void o(String r3) {
        this.f54037n = r3;
    }

    public void d(boolean r3) {
        this.f54047x = r3;
    }

    public void g(int r3) {
        this.B = r3;
    }

    public void d(int r3) {
        this.A = r3;
    }

    public void b(String r3, e r4) {
        if (TextUtils.isEmpty(r3) == true) goto L23;
        if (r4 == null) goto L26;
        String r5 = this.f54030g + r3;     // Catch: Exception -> L14
        Map<String, Map<String, String>> r6 = this.f54026c;     // Catch: Exception -> L14
        if (r6 != null) goto L9;
        return;
    L9:
        if (r6.containsKey(r5) == false) goto L16;
        Map<String, String> r7 = this.f54026c.get(r5);     // Catch: Exception -> L14
        if (r7 == null) goto L16;
        r7.putAll(r4.a());     // Catch: Exception -> L14
        return;
    L16:
        this.f54026c.put(r5, r4.a());     // Catch: Exception -> L14
        return;
    L14:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L25;
        e.printStackTrace();
        return;
    L25:
        return;
    L26:
        return;
    }

    public void a(CampaignEx r5) {
        this.C = r5;
        if (r5 == null) goto L50;
        CopyOnWriteArrayList<CampaignEx> r3 = this.D;     // Catch: Exception -> L17
        int r4 = 0;
        if (r3 != null) goto L8;
    L20:
        CopyOnWriteArrayList<CampaignEx> r6 = this.f54031h;     // Catch: Exception -> L17
        if (r6 != null) goto L23;
        return;
    L23:
        if (r6.isEmpty() == false) goto L25;
        return;
    L25:
        if (r4 >= this.f54031h.size()) goto L51;
        if (this.f54031h.get(r4) == null) goto L32;
        if (this.f54031h.get(r4).getId().equals(r5.getId()) == false) goto L32;
        this.f54031h.set(r4, r5);     // Catch: Exception -> L17
        return;
    L32:
        r4 = r4 + 1;
        goto L25
    L51:
        return;
    L8:
        if (r3.isEmpty() == true) goto L20;
        int r7 = 0;
    L11:
        if (r7 >= this.D.size()) goto L20;
        if (this.D.get(r7) == null) goto L19;
        if (this.D.get(r7).getId().equals(r5.getId()) == false) goto L19;
        this.D.set(r7, r5);     // Catch: Exception -> L17
    L19:
        r7 = r7 + 1;     // Catch: Exception -> L17
    L17:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L49;
        e.printStackTrace();
        return;
    L49:
        return;
    }

    public c(boolean r3) {
        this.f54024a = false;
        this.f54025b = new HashMap();
        this.f54026c = new HashMap();
        this.f54027d = new HashMap();
        this.f54028e = new HashMap();
        this.f54030g = "";
        this.f54031h = new CopyOnWriteArrayList();
        this.f54042s = -1;
        this.f54044u = false;
        this.f54046w = false;
        this.D = new CopyOnWriteArrayList();
        this.f54024a = r3;
    }

    public long b(String r5) {
    L12:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L21;
        e.printStackTrace();
    L21:
        return 0;
    L4:
        if (TextUtils.isEmpty(r5) == true) goto L21;
        Map<String, Long> r3 = this.f54028e;     // Catch: Exception -> L12
        if (r3 == null) goto L21;
        if (r3.containsKey(r5) == false) goto L21;
        Long r6 = this.f54028e.get(r5);     // Catch: Exception -> L12
        if (r6 == null) goto L14;
        long r4 = r6.longValue();     // Catch: Exception -> L12
    L15:
        return System.currentTimeMillis() - r4;
    L14:
        r4 = 0;
        goto L15
    }

    public void a(int r3) {
        this.f54033j = r3;
    }

    public Map<String, String> a(String r3) {
        HashMap r4 = new HashMap();
        if (this.f54026c.containsKey(r3) == true) goto L5;
        return r4;
    L5:
        return this.f54026c.remove(r3);
    }

    public void b(boolean r3) {
        this.f54046w = r3;
    }

    public void a(String r3, e r4) {
        if (TextUtils.isEmpty(r3) == true) goto L23;
        if (r4 == null) goto L26;
        String r5 = this.f54030g + r3;     // Catch: Exception -> L14
        Map<String, Map<String, String>> r6 = this.f54025b;     // Catch: Exception -> L14
        if (r6 != null) goto L9;
        return;
    L9:
        if (r6.containsKey(r5) == false) goto L16;
        Map<String, String> r7 = this.f54025b.get(r5);     // Catch: Exception -> L14
        if (r7 == null) goto L16;
        r7.putAll(r4.a());     // Catch: Exception -> L14
        return;
    L16:
        this.f54025b.put(r5, r4.a());     // Catch: Exception -> L14
        return;
    L14:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L25;
        e.printStackTrace();
        return;
    L25:
        return;
    L26:
        return;
    }

    public void b(int r3) {
        this.f54048y = r3;
    }

    private void a(e r4) {
        if ("2000126".equals(this.f54041r) == false) goto L8;
        String r3 = com.mbridge.msdk.foundation.same.net.d.a(l());
        if (r4 == null) goto L9;
        r4.a("dns_ty", Integer.valueOf(com.mbridge.msdk.setting.e.a().a(r3)));
        r4.a("dns_hs", r3);
        return;
    L9:
        return;
    }

    public void a(com.mbridge.msdk.foundation.error.b r3) {
        this.f54029f = r3;
    }

    public void c(boolean r3) {
        this.f54045v = r3;
    }

    public void c(int r3) {
        this.f54049z = r3;
    }
}
