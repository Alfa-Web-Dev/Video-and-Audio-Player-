package com.mbridge.msdk.foundation.entity;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.mbridge.msdk.foundation.tools.m0;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class n {
    public static int N = 1;
    public static int O;
    private String A;
    private String B;
    private int C;
    private String D;
    private String E;
    private int F;
    private String G;
    private String H;
    private String I;
    private int J;
    private long K;
    private String L;
    private int M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, String> f53672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f53673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f53674c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f53675d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f53676e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f53677f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f53678g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f53679h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f53680i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f53681j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f53682k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f53683l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f53684m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f53685n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f53686o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f53687p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f53688q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f53689r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f53690s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f53691t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f53692u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f53693v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private String f53694w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f53695x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private String f53696y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private String f53697z;

    static {
    }

    public n(String r3, int r4, int r5, int r6, int r7, String r8, String r9, int r10, String r11, int r12, String r13) {
        this.f53672a = null;
        this.f53675d = 0;
        this.f53691t = 0;
        this.F = 0;
        this.f53688q = r3;
        this.f53692u = r4;
        this.f53693v = r13;
        this.f53687p = r5;
        this.M = r6;
        this.J = r7;
    L7:
        e = move-exception;
        e.printStackTrace();
    L9:
        this.f53695x = r9;
        this.C = r10;
        this.f53680i = r11;
        this.K = r12;
        return;
    L4:
        if (TextUtils.isEmpty(r8) == true) goto L9;
        this.f53694w = URLEncoder.encode(r8, "utf-8");     // Catch: UnsupportedEncodingException -> L7
        goto L9
    }

    public String A() {
        return this.H;
    }

    public String B() {
        return this.I;
    }

    public int C() {
        return this.J;
    }

    public long D() {
        return this.K;
    }

    public String E() {
        return this.L;
    }

    public int F() {
        return this.M;
    }

    public String a() {
        return this.f53673b;
    }

    public void b(String r3) {
        this.f53677f = r3;
    }

    public void c(String r3) {
        if (TextUtils.isEmpty(r3) == true) goto L6;
        this.f53678g = URLEncoder.encode(r3);
        return;
    }

    public String d() {
        return this.f53677f;
    }

    public String e() {
        return this.f53678g;
    }

    public String f() {
        return this.f53679h;
    }

    public String g() {
        return this.f53680i;
    }

    public String h() {
        return this.f53681j;
    }

    public String i() {
        return this.f53682k;
    }

    public void j(String r3) {
        this.f53688q = r3;
    }

    public String k() {
        return this.f53684m;
    }

    public void l(String r3) {
        this.f53693v = r3;
    }

    public void m(String r3) {
        this.f53695x = r3;
    }

    public String n() {
        return this.f53688q;
    }

    public void o(String r3) {
        this.f53697z = r3;
    }

    public void p(String r3) {
        this.A = r3;
    }

    public int q() {
        return this.f53692u;
    }

    public String r() {
        return this.f53693v;
    }

    public String s() {
        return this.f53694w;
    }

    public String t() {
        if (TextUtils.isEmpty(this.f53695x) == false) goto L7;
        return "";
    L7:
        return this.f53695x;
    }

    @NonNull
    public String toString() {
        return "RewardReportData [key=" + this.f53688q + ", networkType=" + this.f53692u + ", isCompleteView=" + this.f53687p + ", watchedMillis=" + this.M + ", videoLength=" + this.J + ", offerUrl=" + this.f53694w + ", reason=" + this.f53695x + ", result=" + this.C + ", duration=" + this.f53680i + ", videoSize=" + this.K + "]";
    }

    public void u(String r3) {
        this.I = r3;
    }

    public String v() {
        return this.f53697z;
    }

    public String w() {
        return this.A;
    }

    public int x() {
        return this.C;
    }

    public int y() {
        return this.F;
    }

    public String z() {
        return this.G;
    }

    public void a(String r3) {
        this.f53673b = r3;
    }

    public int b() {
        return this.f53674c;
    }

    public void d(String r3) {
        this.f53679h = r3;
    }

    public void e(String r3) {
        this.f53680i = r3;
    }

    public void f(String r3) {
        this.f53681j = r3;
    }

    public void g(String r3) {
    L6:
        e = move-exception;
        e.printStackTrace();
        return;
    L3:
        if (TextUtils.isEmpty(r3) == true) goto L8;
        this.f53682k = URLEncoder.encode(r3, "utf-8");     // Catch: Exception -> L6
        return;
    }

    public void h(String r3) {
        this.f53683l = r3;
    }

    public void i(String r3) {
    L6:
        e = move-exception;
        e.printStackTrace();
        return;
    L3:
        if (TextUtils.isEmpty(r3) == true) goto L8;
        this.f53686o = URLEncoder.encode(r3, "utf-8");     // Catch: Exception -> L6
        return;
    }

    public String j() {
        return this.f53683l;
    }

    public void k(String r3) {
        this.f53690s = r3;
    }

    public String l() {
        return this.f53686o;
    }

    public int m() {
        return this.f53687p;
    }

    public void n(String r3) {
        this.f53696y = r3;
    }

    public String o() {
        return this.f53689r;
    }

    public int p() {
        return this.f53691t;
    }

    public void q(String r3) {
        this.B = r3;
    }

    public void r(String r3) {
        this.D = r3;
    }

    public void s(String r3) {
        this.E = r3;
    }

    public void t(String r3) {
    L6:
        e = move-exception;
        e.printStackTrace();
        return;
    L3:
        if (TextUtils.isEmpty(r3) == true) goto L8;
        this.G = URLEncoder.encode(r3, "utf-8");     // Catch: UnsupportedEncodingException -> L6
        return;
    }

    public String u() {
        return this.f53696y;
    }

    public void v(String r3) {
    L6:
        e = move-exception;
        e.printStackTrace();
        return;
    L3:
        if (TextUtils.isEmpty(r3) == true) goto L8;
        this.L = URLEncoder.encode(r3, "utf-8");     // Catch: Exception -> L6
        return;
    }

    public void a(int r3) {
        this.f53674c = r3;
    }

    public void b(int r3) {
        this.f53691t = r3;
    }

    public void c(int r3) {
        this.f53692u = r3;
    }

    public void d(int r3) {
        this.C = r3;
    }

    public void e(int r3) {
        this.F = r3;
    }

    public String a(String r3, String r4) {
        if (TextUtils.isEmpty(r3) == true) goto L12;
        Map<String, String> r5 = this.f53672a;
        if (r5 == null) goto L12;
        String r6 = r5.get(r3);     // Catch: Exception -> L13
        if (TextUtils.isEmpty(r6) == true) goto L12;
        return r6;
    L12:
        return r4;
    }

    public void b(String r3, String r4) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r4) == false) goto L8;
        return;
    L8:
        if (this.f53672a != null) goto L13;
        this.f53672a = new HashMap();
    L13:
        this.f53672a.put(r3, r4);     // Catch: Exception -> L12
        return;
    }

    public int c() {
        return this.f53676e;
    }

    public n() {
        this.f53672a = null;
        this.f53675d = 0;
        this.f53691t = 0;
        this.F = 0;
    }

    public n(String r3, int r4, String r5, String r6, String r7) {
        this.f53672a = null;
        this.f53675d = 0;
        this.f53691t = 0;
        this.F = 0;
        this.f53688q = r3;
        this.f53693v = r7;
        this.f53692u = r4;
        if (TextUtils.isEmpty(r5) == false) goto L10;
    L8:
        this.f53695x = r6;
        return;
    L10:
        this.f53694w = URLEncoder.encode(r5, "utf-8");     // Catch: UnsupportedEncodingException -> L6
    L6:
        e = move-exception;
        e.printStackTrace();
        goto L8
    }

    public n(String r3, int r4, int r5, String r6, int r7, String r8, int r9, String r10) {
        this.f53672a = null;
        this.f53675d = 0;
        this.f53691t = 0;
        this.F = 0;
        this.f53688q = r3;
        this.f53692u = r4;
        this.f53693v = r10;
        this.J = r5;
        if (TextUtils.isEmpty(r6) == false) goto L10;
    L8:
        this.C = r7;
        this.f53680i = r8;
        this.K = r9;
        return;
    L10:
        this.f53694w = URLEncoder.encode(r6, "utf-8");     // Catch: UnsupportedEncodingException -> L6
    L6:
        e = move-exception;
        e.printStackTrace();
        goto L8
    }

    public n(Context r3, CampaignEx r4, int r5, String r6, long r7, int r8) {
        this.f53672a = null;
        this.f53675d = 0;
        this.f53691t = 0;
        this.F = 0;
        if (r8 != 1) goto L5;
    L12:
        this.f53688q = "m_download_end";
    L13:
        int r9 = m0.s(r3);
        this.f53692u = r9;
        this.f53693v = m0.a(r3, r9);
        this.J = r4.getVideoLength();
        this.f53696y = r4.getRequestId();
        this.f53697z = r4.getRequestIdNotice();
        if (TextUtils.isEmpty(this.f53694w) == false) goto L29;
    L24:
        this.C = r5;
        this.f53680i = r6;
        if (r7 != 0) goto L27;
        r7 = r4.getVideoSize();
    L27:
        this.K = r7;
        return;
    L29:
    L18:
        e = move-exception;
        e.printStackTrace();
        goto L24
    L16:
        if (r4.getNoticeUrl() != null) goto L20;
        String r10 = r4.getClickURL();     // Catch: UnsupportedEncodingException -> L18
    L21:
        this.f53694w = URLEncoder.encode(r10, "utf-8");     // Catch: UnsupportedEncodingException -> L18
        goto L24
    L20:
        r10 = r4.getNoticeUrl();     // Catch: UnsupportedEncodingException -> L18
        goto L21
    L5:
        if (r8 == 287) goto L12;
        if (r8 == 94) goto L12;
        if (r8 != 95) goto L13;
        this.f53688q = "2000025";
        goto L13
    }

    public n(String r3, String r4, String r5, String r6, String r7, String r8, int r9, String r10) {
        this.f53672a = null;
        this.f53675d = 0;
        this.f53691t = 0;
        this.F = 0;
        this.f53688q = r3;
        this.f53684m = r4;
        this.H = r5;
        this.f53689r = r6;
        this.I = r7;
        this.f53677f = r8;
        this.f53692u = r9;
        this.f53693v = r10;
    }

    public n(String r3) {
        this.f53672a = null;
        this.f53675d = 0;
        this.f53691t = 0;
        this.F = 0;
        this.f53685n = r3;
    }

    public n(String r3, int r4, String r5, String r6, String r7, String r8, String r9, String r10) {
        this.f53672a = null;
        this.f53675d = 0;
        this.f53691t = 0;
        this.F = 0;
        this.f53688q = r3;
        this.C = r4;
        this.f53680i = r5;
    L7:
        e = move-exception;
        e.printStackTrace();
    L9:
        this.f53677f = r7;
        this.I = r8;
        this.f53695x = r9;
        this.f53681j = r10;
        if (Integer.valueOf(r5).intValue() <= com.mbridge.msdk.foundation.same.a.L) goto L15;
        this.C = 2;
        return;
    L15:
        return;
    L4:
        if (TextUtils.isEmpty(r6) == true) goto L9;
        this.f53682k = URLEncoder.encode(r6, "utf-8");     // Catch: UnsupportedEncodingException -> L7
        goto L9
    }

    public n(String r3, String r4, String r5, String r6, String r7, int r8) {
        this.f53672a = null;
        this.f53675d = 0;
        this.f53691t = 0;
        this.F = 0;
        this.f53688q = r3;
        this.f53677f = r4;
        this.f53696y = r5;
        this.f53697z = r6;
        this.I = r7;
        this.f53692u = r8;
    }

    public n(String r3, String r4, String r5, String r6, String r7, int r8, int r9, String r10) {
        this.f53672a = null;
        this.f53675d = 0;
        this.f53691t = 0;
        this.F = 0;
        this.f53688q = r3;
        this.f53677f = r4;
        this.f53696y = r5;
        this.f53697z = r6;
        this.I = r7;
        this.f53692u = r8;
        this.f53695x = r10;
        this.f53676e = r9;
    }
}
