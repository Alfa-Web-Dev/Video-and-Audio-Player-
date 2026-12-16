package com.mbridge.msdk.setting;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.UserDataStore;
import com.inmobi.media.core.config.models.AdConfig;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.FastKV;
import com.mbridge.msdk.foundation.tools.a1;
import com.mbridge.msdk.foundation.tools.d0;
import com.mbridge.msdk.foundation.tools.i0;
import com.mbridge.msdk.foundation.tools.k0;
import com.mbridge.msdk.foundation.tools.q0;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    public static int f55642h1 = 1500;
    private String A;
    private int A0;
    private String B;
    private int B0;
    private int C;
    private int C0;
    private String D;
    private int D0;
    private String E;
    private boolean E0;
    private long F;
    private int F0;
    private int G;
    private JSONArray G0;
    private ArrayList<Integer> H;
    private JSONObject H0;
    private d I;
    private String I0;
    private C0305b J;
    private long J0;
    private int K;
    private int K0;
    private long L;
    private int L0;
    private int M;
    private long M0;
    private int N;
    private int N0;
    private HashMap<String, String> O;
    private long O0;
    private String P;
    private boolean P0;
    private boolean Q;
    private int Q0;
    private int R;
    private int R0;
    private boolean S;
    private int S0;
    private boolean T;
    private int T0;
    private int U;
    private String U0;
    private int V;
    private String V0;
    private int W;
    private int W0;
    private String X;
    private int X0;
    private Map<String, String> Y;
    private int Y0;
    private String Z;
    private long Z0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f55643a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private int f55644a0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    private String f55645a1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private JSONArray f55646b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private int f55647b0;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private int f55648b1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private JSONArray f55649c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private int f55650c0;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    private int f55651c1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f55652d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private int f55653d0;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private int f55654d1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f55655e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private int f55656e0;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    private String f55657e1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f55658f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f55659f0;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    private int f55660f1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f55661g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private String f55662g0;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    private String f55663g1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f55664h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private int f55665h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f55666i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private int f55667i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f55668j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private int f55669j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f55670k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private String f55671k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f55672l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private String f55673l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f55674m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private String f55675m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private List<com.mbridge.msdk.foundation.entity.a> f55676n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private String f55677n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f55678o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private int f55679o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f55680p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f55681p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private com.mbridge.msdk.setting.a f55682q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private int f55683q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f55684r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private int f55685r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Map<String, a> f55686s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private int f55687s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f55688t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private String f55689t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f55690u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private String f55691u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f55692v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private long f55693v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f55694w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private long f55695w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f55696x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private List<Integer> f55697x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private String f55698y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private int f55699y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private String f55700z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private int f55701z0;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List<String> f55702a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<String> f55703b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List<String> f55704c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private List<String> f55705d;

        public a() {
        }

        public List<String> a() {
            return this.f55702a;
        }

        public List<String> b() {
            return this.f55703b;
        }

        public List<String> c() {
            return this.f55704c;
        }

        public List<String> d() {
            return this.f55705d;
        }

        public void a(JSONObject r3) {
            JSONArray r4 = r3.optJSONArray("x");     // Catch: Exception -> L5
            if (r4 == null) goto L7;
            this.f55704c = d0.a(r4);     // Catch: Exception -> L5
        L7:
            JSONArray r5 = r3.optJSONArray("y");     // Catch: Exception -> L5
            if (r5 == null) goto L10;
            this.f55705d = d0.a(r5);     // Catch: Exception -> L5
        L10:
            JSONArray r6 = r3.optJSONArray("width");     // Catch: Exception -> L5
            if (r6 == null) goto L13;
            this.f55703b = d0.a(r6);     // Catch: Exception -> L5
        L13:
            JSONArray r7 = r3.optJSONArray("height");     // Catch: Exception -> L5
            if (r7 == null) goto L23;
            this.f55702a = d0.a(r7);     // Catch: Exception -> L5
            return;
        L23:
            return;
        L5:
            e = move-exception;
            if (MBridgeConstans.DEBUG == false) goto L24;
            e.printStackTrace();
            return;
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.setting.b$b, reason: collision with other inner class name */
    public static class C0305b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f55706a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private JSONArray f55707b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f55708c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f55709d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f55710e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f55711f;

        public C0305b() {
        }

        public static C0305b a(JSONObject r5) {
            if (r5 != null) goto L4;
            r5 = new JSONObject();
        L4:
            C0305b r3 = new C0305b();
            Context r4 = com.mbridge.msdk.foundation.controller.c.n().d();
            r3.f55711f = r5.optString("title", r4.getString(i0.a(r4, "mbridge_cm_feedback_dialog_title", TypedValues.Custom.S_STRING)));
            r3.f55706a = r5.optString("cancel", r4.getString(i0.a(r4, "mbridge_cm_feedback_dialog_close_close", TypedValues.Custom.S_STRING)));
            r3.f55709d = r5.optString("submit", r4.getString(i0.a(r4, "mbridge_cm_feedback_dialog_close_submit", TypedValues.Custom.S_STRING)));
            r3.f55710e = r5.optString("submit_notice", r4.getString(i0.a(r4, "mbridge_cm_feedback_dialog_submit_notice", TypedValues.Custom.S_STRING)));
            r3.f55708c = r5.optString("privacy", r4.getString(i0.a(r4, "mbridge_cm_feedback_dialog_privacy_des", TypedValues.Custom.S_STRING)));
            JSONArray r6 = r5.optJSONArray(HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT);
            r3.f55707b = r6;
            if (r6 != null) goto L7;
            JSONArray r7 = new JSONArray();
            r3.f55707b = r7;
            r7.put(r4.getString(i0.a(r4, "mbridge_cm_feedback_dialog_content_not_play", TypedValues.Custom.S_STRING)));
            r3.f55707b.put(r4.getString(i0.a(r4, "mbridge_cm_feedback_dialog_content_sound_problems", TypedValues.Custom.S_STRING)));
            r3.f55707b.put(r4.getString(i0.a(r4, "mbridge_cm_feedback_dialog_content_misleading", TypedValues.Custom.S_STRING)));
            r3.f55707b.put(r4.getString(i0.a(r4, "mbridge_cm_feedback_dialog_content_fraud", TypedValues.Custom.S_STRING)));
            r3.f55707b.put(r4.getString(i0.a(r4, "mbridge_cm_feedback_dialog_content_por_violence", TypedValues.Custom.S_STRING)));
            r3.f55707b.put(r4.getString(i0.a(r4, "mbridge_cm_feedback_dialog_content_other", TypedValues.Custom.S_STRING)));
        L7:
            return r3;
        }

        public JSONArray b() {
            return this.f55707b;
        }

        public String c() {
            return this.f55708c;
        }

        public String d() {
            return this.f55709d;
        }

        public String e() {
            return this.f55710e;
        }

        public String f() {
            return this.f55711f;
        }

        public String a() {
            return this.f55706a;
        }
    }

    static {
    }

    public b() {
        this.f55643a = false;
        this.f55646b = new JSONArray();
        this.f55649c = new JSONArray();
        this.f55652d = "";
        this.f55655e = 0;
        this.f55658f = 0;
        this.f55661g = 2;
        this.f55664h = 0;
        this.f55666i = "";
        this.f55668j = "";
        this.f55670k = "";
        this.f55674m = 0;
        this.f55678o = 0;
        this.f55692v = 1;
        this.f55694w = false;
        this.f55696x = "";
        this.f55698y = "";
        this.f55700z = "";
        this.A = "";
        this.B = "";
        this.C = AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL;
        this.D = com.mbridge.msdk.foundation.same.net.utils.d.h().f53904i;
        this.E = com.mbridge.msdk.foundation.same.net.utils.d.h().f53908m;
        this.G = f55642h1;
        this.K = 0;
        this.L = 86400;
        this.M = 0;
        this.N = 3;
        this.Q = true;
        this.R = 0;
        this.S = false;
        this.T = false;
        this.V = 0;
        this.W = 0;
        this.Z = "1.0";
        this.f55644a0 = 30;
        this.f55647b0 = 9377;
        this.f55650c0 = 0;
        this.f55653d0 = 5;
        this.f55656e0 = 1;
        this.f55659f0 = 8000;
        this.f55662g0 = "";
        this.f55667i0 = 10;
        this.f55669j0 = AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL;
        this.f55675m0 = "";
        this.f55677n0 = "";
        this.f55689t0 = "";
        this.f55691u0 = "";
        this.f55697x0 = new ArrayList();
        this.f55699y0 = 3;
        this.f55701z0 = 0;
        this.A0 = 3;
        this.B0 = 0;
        this.C0 = 10;
        this.D0 = 600;
        this.F0 = 0;
        this.I0 = "";
        this.K0 = 8000;
        this.L0 = 1;
        this.M0 = 10;
        this.N0 = 3;
        this.Q0 = 1;
        this.R0 = 1;
        this.S0 = 1;
        this.T0 = 1;
        this.U0 = "";
        this.W0 = 1300;
        this.X0 = 0;
        this.Y0 = 0;
        this.Z0 = 3600;
        this.f55645a1 = "";
    }

    public static String a(Context r4, String r5) {
        g r3 = h.b().d(com.mbridge.msdk.foundation.controller.c.n().b());     // Catch: Throwable -> L20
        if (r3 != null) goto L6;
        return "";
    L6:
        if (r3.H() == null) goto L30;
        String r6 = Uri.parse(r5).getHost();     // Catch: Throwable -> L20
        Iterator<Map.Entry<String, String>> r7 = r3.H().entrySet().iterator();     // Catch: Throwable -> L20
    L10:
        if (r7.hasNext() == false) goto L32;
        String r8 = r7.next().getKey();     // Catch: Throwable -> L20
        if (TextUtils.isEmpty(r6) == true) goto L10;
        if (r6.contains(r8) == false) goto L10;
        String r9 = r3.H().get(r8);     // Catch: Throwable -> L20
        if (TextUtils.isEmpty(r9) == false) goto L18;
        return "";
    L18:
        return r9.replace("{gaid}", com.mbridge.msdk.foundation.tools.g.d());
    L32:
        return "";
    L30:
        return "";
    L31:
        return "";
    }

    public C0305b A() {
        return this.J;
    }

    public String A0() {
        return this.V0;
    }

    public long B() {
        return this.L;
    }

    public int B0() {
        return this.W0;
    }

    public int C() {
        return this.N;
    }

    public int C0() {
        return this.X0;
    }

    public HashMap<String, String> D() {
        return this.O;
    }

    public int D0() {
        return this.Y0;
    }

    public void E(int r3) {
        this.f55648b1 = r3;
    }

    public boolean E0() {
        return this.Q;
    }

    public int F() {
        return this.U;
    }

    public boolean F0() {
        return this.f55688t;
    }

    public int G() {
        return this.V;
    }

    public boolean G0() {
        return this.f55694w;
    }

    public Map<String, String> H() {
        return this.Y;
    }

    public boolean H0() {
        return this.S;
    }

    public JSONArray I() {
        return this.f55646b;
    }

    public boolean I0() {
        return this.f55643a;
    }

    public JSONArray J() {
        return this.f55649c;
    }

    public boolean J0() {
        if (TextUtils.isEmpty(this.B) == false) goto L5;
        return false;
    L5:
        if (TextUtils.isEmpty(this.f55700z) == false) goto L7;
        return false;
    L7:
        if (TextUtils.isEmpty(this.A) == false) goto L9;
        return false;
    L9:
        if (TextUtils.isEmpty(this.f55696x) == true) goto L16;
        return true;
    L16:
        return false;
    }

    public String K() {
        return this.Z;
    }

    public boolean K0() {
        if (TextUtils.isEmpty(this.B) == false) goto L5;
        return false;
    L5:
        if (TextUtils.isEmpty(this.f55700z) == false) goto L7;
        return false;
    L7:
        if (TextUtils.isEmpty(this.A) == false) goto L9;
        return false;
    L9:
        if (TextUtils.isEmpty(this.f55698y) == true) goto L16;
        return true;
    L16:
        return false;
    }

    public int L() {
        return this.f55656e0;
    }

    public boolean L0() {
        return this.T;
    }

    public int M() {
        return this.f55659f0;
    }

    public boolean M0() {
        return this.E0;
    }

    public int N() {
        return this.f55665h0;
    }

    public boolean N0() {
        return this.P0;
    }

    public int O() {
        return this.f55669j0;
    }

    public void O0() {
        String r3 = Locale.getDefault().getLanguage();
        if (K0() == true) goto L11;
        if (TextUtils.isEmpty(r3) == false) goto L7;
    L9:
        this.B = "Confirm to close? ";
        this.f55700z = "You will not be rewarded after closing the window";
        this.A = "Close it";
        this.f55698y = "Continue";
        goto L11
    L7:
        if (r3.equals("zh") == false) goto L9;
        this.B = "确认关闭？";
        this.f55700z = "关闭后您将不会获得任何奖励噢~ ";
        this.A = "确认关闭";
        this.f55698y = "继续观看";
    L11:
        if (J0() == false) goto L13;
        return;
    L13:
        if (TextUtils.isEmpty(r3) == false) goto L15;
    L18:
        this.B = "Confirm to close? ";
        this.f55700z = "You will not be rewarded after closing the window";
        this.A = "Close it";
        this.f55696x = "Continue";
        return;
    L15:
        if (r3.equals("zh") == false) goto L18;
        this.B = "确认关闭？";
        this.f55700z = "关闭后您将不会获得任何奖励噢~ ";
        this.A = "确认关闭";
        this.f55696x = "继续试玩";
    }

    public String P() {
        return this.f55671k0;
    }

    public String Q() {
        return this.f55673l0;
    }

    public String R() {
        return this.f55645a1;
    }

    public long S() {
        return this.Z0;
    }

    public int T() {
        return this.f55648b1;
    }

    public String U() {
        return this.f55675m0;
    }

    public String V() {
        return this.f55677n0;
    }

    public int W() {
        return this.f55679o0;
    }

    public int X() {
        return this.f55681p0;
    }

    public int Y() {
        return this.f55685r0;
    }

    public int Z() {
        return this.f55687s0;
    }

    public void a0(int r3) {
        this.W0 = r3;
    }

    public void b(Map<String, String> r3) {
        this.Y = r3;
    }

    public long b0() {
        return this.f55693v0;
    }

    public void c(int r3) {
        this.f55655e = r3;
    }

    public long c0() {
        if (this.f55695w0 > 0) goto L6;
        this.f55695w0 = 7200;
    L6:
        return this.f55695w0;
    }

    public void d(long r3) {
        this.Z0 = r3;
    }

    public String d0() {
        return this.f55657e1;
    }

    public void e(int r3) {
        this.f55661g = r3;
    }

    public int e0() {
        return this.f55654d1;
    }

    public void f(int r3) {
        this.f55664h = r3;
    }

    public int f0() {
        return this.f55699y0;
    }

    public void g(int r3) {
        this.f55672l = r3;
    }

    public int g0() {
        return this.f55701z0;
    }

    public void h(int r3) {
        this.f55674m = r3;
    }

    public int h0() {
        return this.A0;
    }

    public void i(int r3) {
        this.f55678o = r3;
    }

    public int i0() {
        return this.B0;
    }

    public com.mbridge.msdk.setting.a j() {
        return this.f55682q;
    }

    public int j0() {
        return this.C0;
    }

    public String k() {
        return this.f55684r;
    }

    public int k0() {
        return this.D0;
    }

    public Map<String, a> l() {
        return this.f55686s;
    }

    public int l0() {
        return this.F0;
    }

    public int m() {
        return this.f55690u;
    }

    public JSONArray m0() {
        return this.G0;
    }

    public int n() {
        return this.f55692v;
    }

    public JSONObject n0() {
        return this.H0;
    }

    public void o(int r3) {
        this.K = r3;
    }

    public String o0() {
        return this.I0;
    }

    public String p() {
        return this.f55696x;
    }

    public long p0() {
        return this.J0;
    }

    public String q() {
        return this.f55698y;
    }

    public int q0() {
        return this.K0;
    }

    public String r() {
        return this.f55700z;
    }

    public int r0() {
        return this.L0;
    }

    public String s() {
        return this.A;
    }

    public long s0() {
        return this.M0 * 1000;
    }

    public void t(String r3) {
        this.f55645a1 = r3;
    }

    public int t0() {
        return this.N0;
    }

    public String toString() {
        return " cfc=" + this.f55690u + " getpf=" + this.L + " rurl=" + this.E0;
    }

    public int u() {
        return this.C;
    }

    public long u0() {
        return this.O0;
    }

    public String v() {
        return this.D;
    }

    public int v0() {
        return this.Q0;
    }

    public String w() {
        return this.E;
    }

    public int w0() {
        return this.R0;
    }

    public long x() {
        return this.F;
    }

    public int x0() {
        return this.S0;
    }

    public ArrayList<Integer> y() {
        return this.H;
    }

    public int y0() {
        return this.T0;
    }

    public d z() {
        return this.I;
    }

    public String z0() {
        return this.U0;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static g b(JSONObject r22) {
        if (r22 != null) goto L209;
        return null;
    L209:
        g r12 = new g();     // Catch: Exception -> L198
        r12.c(r22);     // Catch: Exception -> L195
        r12.f(r22.optString("cc"));     // Catch: Exception -> L195
        r12.s(r22.optString("mv_wildcard", "<mvpackage>mbridge</mvpackage>"));     // Catch: Exception -> L195
        r12.j(r22.optInt("cfc"));     // Catch: Exception -> L195
        r12.c(r22.optLong("getpf"));     // Catch: Exception -> L195
        r12.b(r22.optLong("current_time"));     // Catch: Exception -> L195
        r12.b(r22.optBoolean("cfb"));     // Catch: Exception -> L195
        r12.a(r22.optLong("awct"));     // Catch: Exception -> L195
        if (r22.optLong(CampaignEx.JSON_KEY_PLCT) != 0) goto L233;
        long r14 = 3600;
    L9:
        g r13 = r12;
        r13.e(r14);     // Catch: Exception -> L44
        r13.g(r22.optBoolean("rurl"));     // Catch: Exception -> L44
        r13.i(r22.optLong("uct"));     // Catch: Exception -> L44
        r13.h(r22.optBoolean("ujds"));     // Catch: Exception -> L44
        r13.I(r22.optInt("n2"));     // Catch: Exception -> L44
        r13.J(r22.optInt("n3"));     // Catch: Exception -> L44
        r13.s(r22.optInt("is_startup_crashsystem", 1));     // Catch: Exception -> L44
        r13.H(r22.optInt("pcrn"));     // Catch: Exception -> L44
        r13.G(r22.optInt("pcon", 0));     // Catch: Exception -> L44
        if (r22.optLong(CampaignEx.JSON_KEY_PLCTB) != r15) goto L16;
        long r17 = 7200;
    L17:
        r13.f(r17);     // Catch: Exception -> L44
        r13.H(r22.optInt("pcrn", 100));     // Catch: Exception -> L44
        r13.F(r22.optInt("opent", 1));     // Catch: Exception -> L44
        r13.g(r22.optLong("sfct", 1800));     // Catch: Exception -> L44
        r13.Y(r22.optInt("upgd", 1));     // Catch: Exception -> L44
        r13.Z(r22.optInt("upsrl", 1));     // Catch: Exception -> L44
        r13.X(r22.optInt("updevid", 1));     // Catch: Exception -> L44
        r13.S(r22.optInt("sc", 0));     // Catch: Exception -> L44
        r13.W(r22.optInt("up_tips", 1));     // Catch: Exception -> L44
        int r8 = -1;
        r13.t(r22.optInt("iseu", -1));     // Catch: Exception -> L44
        r13.p(r22.optString("jm_unit"));     // Catch: Exception -> L44
        JSONArray r3 = r22.optJSONArray("atf");     // Catch: Exception -> L33
        if (r3 != null) goto L21;
    L36:
        int r18 = -1;
        ArrayList r11 = null;
    L37:
        if (r11 == null) goto L41;
        r13.a(r11);     // Catch: Exception -> L29
    L29:
        e = e;
    L40:
        e.printStackTrace();     // Catch: Exception -> L44
    L41:
        r13.g(r22.optInt("adct", 259200));     // Catch: Exception -> L44
        r13.k(r22.optString("confirm_title", ""));     // Catch: Exception -> L44
        r13.i(r22.optString("confirm_description", ""));     // Catch: Exception -> L44
        r13.j(r22.optString("confirm_t", ""));     // Catch: Exception -> L44
        r13.h(r22.optString("confirm_c_rv", ""));     // Catch: Exception -> L44
        r13.g(r22.optString("confirm_c_play", ""));     // Catch: Exception -> L44
        r13.c(r22.optString("adchoice_icon", ""));     // Catch: Exception -> L44
        r13.d(r22.optString("adchoice_link", ""));     // Catch: Exception -> L44
        r13.e(r22.optString("adchoice_size", ""));     // Catch: Exception -> L44
        r13.w(r22.optString("platform_logo", ""));     // Catch: Exception -> L44
        r13.x(r22.optString("platform_name", ""));     // Catch: Exception -> L44
        r13.a(a(r22.optString("cdnate_cfg", "")));     // Catch: Exception -> L44
        r13.i(r22.optInt("atrqt", 0));     // Catch: Exception -> L44
        r13.u(r22.optInt("iupdid", 0));     // Catch: Exception -> L44
        r13.D(r22.optInt("mcs", AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL));     // Catch: Exception -> L44
        r13.b(r22.optString("ab_id", ""));     // Catch: Exception -> L44
        r13.z(r22.optString("rid", ""));     // Catch: Exception -> L44
        r13.q(r22.optString("log_rate", "-1"));     // Catch: Exception -> L44
        r13.v(r22.optString("omsdkjs_url", ""));     // Catch: Exception -> L44
        r13.u(r22.optString("omsdkjs_h5_url", ""));     // Catch: Exception -> L44
        r13.N(r22.optInt("rty_tk_clk", 0));     // Catch: Exception -> L44
        r13.P(r22.optInt("rty_tk_imp", 0));     // Catch: Exception -> L44
        r13.O(r22.optInt("rty_cnt", 3));     // Catch: Exception -> L44
        r13.R(r22.optInt("rty_to", 600));     // Catch: Exception -> L44
        r13.Q(r22.optInt("rty_inr", 10));     // Catch: Exception -> L44
        r13.n(r22.optString("dns"));     // Catch: Exception -> L44
        r13.v(r22.optString("omsdkjs_url", ""));     // Catch: Exception -> L44
        r13.u(r22.optString("omsdkjs_h5_url", ""));     // Catch: Exception -> L44
        long r6 = r22.optLong("tcto");     // Catch: Exception -> L44
        if (r6 != 0) goto L46;
        r13.h(10);     // Catch: Exception -> L44
    L55:
        r13.r(r22.optString("mraid_js"));     // Catch: Exception -> L44
        r13.C(r22.optString("web_env_url"));     // Catch: Exception -> L44
        int r4 = r22.optInt("alrbs", 0);     // Catch: Exception -> L44
        if (r4 > 2) goto L58;
        if (r4 < 0) goto L58;
    L59:
        r13.h(r4);     // Catch: Exception -> L44
        r13.e(r22.optBoolean("GDPR_area", false));     // Catch: Exception -> L44
        r13.m(r22.optInt(UserDataStore.CITY, AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL));     // Catch: Exception -> L44
        JSONArray r5 = r22.optJSONArray("ercd");     // Catch: Exception -> L44
        if (r5 != null) goto L62;
    L73:
        String r7 = r22.optString("hst");     // Catch: Exception -> L44
        if (TextUtils.isEmpty(r7) == false) goto L211;
    L92:
        JSONArray r9 = r22.optJSONArray("refactor_switch");     // Catch: Exception -> L44
        if (r9 != null) goto L95;
    L231:
        int r10 = r22.optInt("lqcnt", 30);     // Catch: Exception -> L204
        int r15 = r22.optInt("lqto", 5);     // Catch: Exception -> L204
        int r16 = r22.optInt("lqswt", 0);     // Catch: Exception -> L204
        int r19 = r22.optInt("lqtype", 1);     // Catch: Exception -> L204
        r13.y(r15);     // Catch: Exception -> L204
        r13.v(r10);     // Catch: Exception -> L204
        r13.x(r16);     // Catch: Exception -> L204
        r13.z(r19);     // Catch: Exception -> L204
        r13.a(r22.optJSONArray("lg_bl"));     // Catch: Exception -> L204
        r13.b(r22.optJSONArray("lg_wl"));     // Catch: Exception -> L204
        r13.b0(r22.optInt("lg_wl_rt"));     // Catch: Exception -> L204
        r13.T(r22.optInt("srml", 8000));     // Catch: Exception -> L204
        r13.A(r22.optInt("lrml", 8000));     // Catch: Exception -> L204
        r13.a0(r22.optInt("wgl_d_ms", 1300));     // Catch: Exception -> L204
        r13.n(r22.optInt("dp_ct", f55642h1));     // Catch: Exception -> L204
        int r20 = Integer.parseInt(k0.a(r22.optString("lqpt")));     // Catch: Exception -> L204
        if (r20 <= 0) goto L114;
        if (r20 >= 65535) goto L114;
        r13.w(r20);     // Catch: Exception -> L204
    L114:
        r13.c0(r22.optInt("wvddt", 0));     // Catch: Exception -> L44
        r13.l(r22.optString("hst_st", ""));     // Catch: Exception -> L44
        r13.m(r22.optString("hst_st_t", ""));     // Catch: Exception -> L44
        int r21 = r22.optInt(CmcdData.STREAM_TYPE_LIVE, 3);     // Catch: Exception -> L125
        if (r22.optInt(CampaignEx.JSON_KEY_AD_K, 0) != 1) goto L118;
        boolean r23 = true;
    L120:
        if (r22.optInt(CmcdData.OBJECT_TYPE_MANIFEST, 1) != 1) goto L122;
        boolean r24 = true;
    L123:
        r13.M(r21);     // Catch: Exception -> L125
        r13.f(r23);     // Catch: Exception -> L125
        r13.a(r24);     // Catch: Exception -> L125
    L127:
        r13.o(r22.optInt("fbk_swt", 0));     // Catch: Exception -> L44
        r13.a(C0305b.a(r22.optJSONObject("fbk")));     // Catch: Exception -> L44
        int r25 = r22.optInt("ad_connection_timeout", com.mbridge.msdk.foundation.same.a.f53771o);     // Catch: Exception -> L205
        int r26 = r22.optInt("ad_read_timeout", com.mbridge.msdk.foundation.same.a.f53773q);     // Catch: Exception -> L205
        int r27 = r22.optInt("ad_write_timeout", com.mbridge.msdk.foundation.same.a.f53775s);     // Catch: Exception -> L205
        int r28 = r22.optInt("ad_retry_count", com.mbridge.msdk.foundation.same.a.f53774r);     // Catch: Exception -> L205
        if (r25 > 0) goto L131;
        r25 = com.mbridge.msdk.foundation.same.a.f53771o;     // Catch: Exception -> L205
    L131:
        r13.c(r25);     // Catch: Exception -> L205
        if (r26 > 0) goto L134;
        r26 = com.mbridge.msdk.foundation.same.a.f53773q;     // Catch: Exception -> L205
    L134:
        r13.d(r26);     // Catch: Exception -> L205
        if (r27 > 0) goto L137;
        r27 = com.mbridge.msdk.foundation.same.a.f53775s;     // Catch: Exception -> L205
    L137:
        r13.f(r27);     // Catch: Exception -> L205
        if (r28 >= 0) goto L140;
        r28 = com.mbridge.msdk.foundation.same.a.f53774r;     // Catch: Exception -> L205
    L140:
        r13.e(r28);     // Catch: Exception -> L205
        int r29 = r22.optInt("max_download_task_size", 10);     // Catch: Exception -> L205
        if (r29 > 0) goto L143;
        r29 = 10;
    L143:
        r13.C(r29);     // Catch: Exception -> L205
        r13.B(r22.optInt("max_bitmap_cache_size", 10));     // Catch: Exception -> L205
        r13.V(r22.optInt("t_t", 3));     // Catch: Exception -> L205
        r13.q(r22.optInt("h_t", 3));     // Catch: Exception -> L205
        r13.p(r22.optInt("gtp"));     // Catch: Exception -> L205
        r13.d(r22.optLong("i_i_t", 3600));     // Catch: Exception -> L205
        r13.t(r22.optString(com.mbridge.msdk.foundation.entity.b.JSON_KEY_C_I, ""));     // Catch: Exception -> L205
        r13.E(r22.optInt("n_c_u_p", 0));     // Catch: Exception -> L205
    L225:
        r13.o(r22.optString("http_track_url", ""));     // Catch: Exception -> L206
    L145:
        r13.U(r22.optInt("st_net", 1));     // Catch: Exception -> L44
        r13.B(r22.optString("vtag", ""));     // Catch: Exception -> L44
        if (r22.optInt("check_webview", 0) != 0) goto L151;
        boolean r30 = false;
    L152:
        r13.c(r30);     // Catch: Exception -> L208
    L156:
        r13.A(r22.optString("swxid"));     // Catch: Exception -> L44
        r13.c(r22.optJSONArray("sdk_filters"));     // Catch: Exception -> L44
        r13.k(r22.optInt("ch_nv_im_cb", 1));     // Catch: Exception -> L207
    L219:
    L169:
        r13.d(true);     // Catch: Exception -> L44
    L229:
        a(r22);     // Catch: Exception -> L172
    L174:
        String r31 = r22.optString("bcp");     // Catch: Exception -> L44
        if (TextUtils.isEmpty(r31) == true) goto L177;
        r13.a(com.mbridge.msdk.setting.a.a(k0.a(r31)));     // Catch: Exception -> L44
    L177:
        String r32 = r22.optString("monitor");     // Catch: Exception -> L44
        if (TextUtils.isEmpty(r32) == true) goto L181;
        r13.a(d.a(k0.a(r32)));     // Catch: Exception -> L44
    L181:
        if (r22.has("new_pipeline_id") == false) goto L184;
        r13.K(r22.optInt("new_pipeline_id"));     // Catch: Exception -> L44
    L184:
        if (r22.has("p_p_c_id") == false) goto L187;
        r13.L(r22.optInt("p_p_c_id"));     // Catch: Exception -> L44
    L187:
        if (r22.has("p_p_c") == false) goto L190;
        r13.y(r22.optString("p_p_c"));     // Catch: Exception -> L44
    L190:
        if (r22.has("c_m_l_id") == false) goto L262;
        r13.l(r22.optInt("c_m_l_id"));     // Catch: Exception -> L44
    L262:
        return r13;
    L172:
        e = move-exception;
        e.printStackTrace();     // Catch: Exception -> L44
        goto L174
    L164:
        if (r22.optInt("do_us_fi_re", 1) == 0) goto L166;
        boolean r33 = true;
    L167:
        r13.d(r33);     // Catch: Exception -> L169
    L166:
        r33 = false;
    L162:
        r13.k(1);     // Catch: Exception -> L44
        goto L219
    L151:
        r30 = true;
    L155:
        r13.c(false);     // Catch: Exception -> L44
        goto L156
    L122:
        r24 = false;
        goto L123
    L118:
        r23 = false;
    L125:
        e = move-exception;
        q0.b("Setting", e.getMessage());     // Catch: Exception -> L44
        goto L127
    L95:
        if (r9.length() <= 0) goto L231;
        int r34 = 0;
    L98:
        if (r34 >= r9.length()) goto L231;
        JSONObject r35 = r9.getJSONObject(r34);     // Catch: Exception -> L44
        Iterator<String> r36 = r35.keys();     // Catch: Exception -> L44
    L101:
        if (r36.hasNext() == false) goto L108;
        String r110 = r36.next();     // Catch: Exception -> L44
        if (TextUtils.isEmpty(r110) == true) goto L101;
        if (r35.getBoolean(r110) == false) goto L101;
        r13.a(Integer.parseInt(r110));     // Catch: Exception -> L44
        goto L101
    L108:
        r34 = r34 + 1;
        goto L98
    L211:
        JSONObject r37 = new JSONObject(k0.a(r7));     // Catch: Exception -> L85
        Iterator<String> r38 = r37.keys();     // Catch: Exception -> L85
        HashMap<String, String> r39 = new HashMap();     // Catch: Exception -> L85
    L77:
        if (r38.hasNext() == false) goto L88;
        String r40 = r38.next();     // Catch: Exception -> L85
        if (TextUtils.isEmpty(r40) == true) goto L77;
        if (TextUtils.isEmpty(r37.optString(r40)) == true) goto L77;
        if (TextUtils.isEmpty(k0.a(r37.optString(r40))) == true) goto L77;
        r39.put(r40, r37.optString(r40));     // Catch: Exception -> L85
        goto L77
    L88:
        if (r39.size() <= 0) goto L92;
        r13.a(r39);     // Catch: Exception -> L85
    L85:
        e = move-exception;
        q0.b("SETTING", e.getMessage());     // Catch: Exception -> L44
        goto L92
    L62:
        if (r5.length() <= 0) goto L73;
        ArrayList<Integer> r41 = new ArrayList();     // Catch: Exception -> L44
        int r42 = 0;
    L65:
        if (r42 >= r5.length()) goto L71;
        int r43 = r5.optInt(r42);     // Catch: Exception -> L44
        if (r43 == 0) goto L69;
        r41.add(Integer.valueOf(r43));     // Catch: Exception -> L44
    L69:
        r42 = r42 + 1;     // Catch: Exception -> L44
        goto L65
    L71:
        if (r41.size() <= 0) goto L73;
        r41.add(Integer.valueOf(r18));     // Catch: Exception -> L44
        r13.a(r41);     // Catch: Exception -> L44
    L58:
        r4 = 0;
        goto L59
    L46:
        r13.h(r6);     // Catch: Exception -> L44
        JSONArray r44 = r22.optJSONArray("jt");     // Catch: Exception -> L44
        if (r44 == null) goto L55;
        if (r44.length() <= 0) goto L55;
        HashMap r45 = new HashMap();     // Catch: Exception -> L44
        int r46 = 0;
    L52:
        if (r46 >= r44.length()) goto L54;
        JSONObject r111 = r44.optJSONObject(r46);     // Catch: Exception -> L44
        r45.put(r111.optString("domain"), r111.optString(IjkMediaMeta.IJKM_KEY_FORMAT));     // Catch: Exception -> L44
        r46 = r46 + 1;     // Catch: Exception -> L44
        goto L52
    L54:
        r13.b(r45);     // Catch: Exception -> L44
        goto L55
    L21:
        if (r3.length() <= 0) goto L36;
        r11 = new ArrayList();     // Catch: Exception -> L33
        int r112 = 0;
    L24:
        if (r112 >= r3.length()) goto L35;
        String r113 = r3.optString(r112);     // Catch: Exception -> L33
        if (a1.b(r113) == false) goto L31;
        r18 = r8;
        JSONObject r47 = new JSONObject(r113);     // Catch: Exception -> L29
        r11.add(new com.mbridge.msdk.foundation.entity.a(r47.optInt("adtype"), r47.optString("unitid")));     // Catch: Exception -> L29
    L32:
        r112 = r112 + 1;     // Catch: Exception -> L29
        r8 = r18;
        goto L24
    L31:
        r18 = r8;
        goto L32
    L35:
        r18 = r8;
    L33:
        e = e;
        r18 = r8;
        goto L40
    L16:
        r17 = r22.optLong(CampaignEx.JSON_KEY_PLCTB);     // Catch: Exception -> L44
    L44:
        e = e;
    L197:
        g r114 = r13;
    L200:
        e.printStackTrace();
        return r114;
    L233:
        r14 = r22.optLong(CampaignEx.JSON_KEY_PLCT);     // Catch: Exception -> L193
    L193:
        e = e;
        r13 = r12;
    L195:
        e = e;
        r13 = r12;
    L198:
        e = e;
        r114 = null;
        goto L200
    }

    public void A(int r3) {
        this.f55659f0 = r3;
    }

    public void B(int r3) {
        if (r3 <= 0) goto L5;
        this.f55667i0 = r3;
        return;
    }

    public void C(int r3) {
        this.f55665h0 = r3;
    }

    public void D(int r3) {
        this.f55669j0 = r3;
    }

    public int E() {
        return this.R;
    }

    public void F(int r3) {
        this.f55679o0 = r3;
    }

    public void G(int r3) {
        this.f55683q0 = r3;
    }

    public void H(int r3) {
        this.f55681p0 = r3;
    }

    public void I(int r3) {
        this.f55685r0 = r3;
    }

    public void J(int r3) {
        this.f55687s0 = r3;
    }

    public void K(int r3) {
        this.f55651c1 = r3;
    }

    public void L(int r3) {
        this.f55654d1 = r3;
    }

    public void M(int r3) {
        this.f55699y0 = r3;
    }

    public void N(int r3) {
        this.f55701z0 = r3;
    }

    public void O(int r3) {
        this.A0 = r3;
    }

    public void P(int r3) {
        this.B0 = r3;
    }

    public void Q(int r3) {
        this.C0 = r3;
    }

    public void R(int r3) {
        this.D0 = r3;
    }

    public void S(int r3) {
        this.F0 = r3;
    }

    public void T(int r3) {
        this.K0 = r3;
    }

    public void U(int r3) {
        this.L0 = r3;
    }

    public void V(int r3) {
        this.N0 = r3;
    }

    public void W(int r3) {
        this.Q0 = r3;
    }

    public void X(int r3) {
        this.R0 = r3;
    }

    public void Y(int r3) {
        this.S0 = r3;
    }

    public void Z(int r3) {
        this.T0 = r3;
    }

    public int a0() {
        return this.f55651c1;
    }

    public void b0(int r3) {
        this.X0 = r3;
    }

    public void c(String r3) {
        this.f55666i = r3;
    }

    public void d(int r3) {
        this.f55658f = r3;
    }

    public void e(String r3) {
        this.f55670k = r3;
    }

    public int f() {
        return this.f55674m;
    }

    public List<com.mbridge.msdk.foundation.entity.a> g() {
        return this.f55676n;
    }

    public int h() {
        return this.f55678o;
    }

    public long i() {
        return this.f55680p;
    }

    public void j(int r3) {
        this.f55690u = r3;
    }

    public void k(int r3) {
        this.f55692v = r3;
    }

    public void l(String r3) {
        this.D = r3;
    }

    public void m(int r3) {
        this.C = r3;
    }

    public void n(int r3) {
        this.G = r3;
        com.mbridge.msdk.click.utils.a.f51794d = r3;
    }

    public void o(String r3) {
        this.P = r3;
    }

    public void p(int r3) {
        this.M = r3;
        com.mbridge.msdk.foundation.same.net.utils.d.h().d(r3);
    }

    public void q(int r3) {
        this.N = r3;
    }

    public void r(int r3) {
        this.R = r3;
    }

    public void s(int r3) {
        this.U = r3;
    }

    public String t() {
        return this.B;
    }

    public void u(int r3) {
        this.W = r3;
    }

    public void v(int r3) {
        this.f55644a0 = r3;
    }

    public void w(int r3) {
        this.f55647b0 = r3;
        com.mbridge.msdk.foundation.same.net.utils.d.h().b(r3);
        com.mbridge.msdk.foundation.same.net.utils.d.h().c(r3);
    }

    public void x(int r3) {
        this.f55650c0 = r3;
    }

    public void y(int r3) {
        this.f55653d0 = r3;
    }

    public void z(int r3) {
        this.f55656e0 = r3;
    }

    public void A(String r3) {
        if (TextUtils.isEmpty(this.f55662g0) == true) goto L8;
        this.f55662g0 = r3;
        if (TextUtils.isEmpty(com.mbridge.msdk.foundation.controller.c.n().j()) == false) goto L9;
        com.mbridge.msdk.foundation.controller.c.n().d(this.f55662g0);
        return;
    L9:
        return;
    }

    public void B(String r3) {
        this.U0 = r3;
    }

    public void C(String r3) {
        this.V0 = r3;
    }

    public String c() {
        return this.f55668j;
    }

    public void d(String r3) {
        this.f55668j = r3;
    }

    public int e() {
        return this.f55672l;
    }

    public void f(String r3) {
        this.f55684r = r3;
    }

    public void g(String r3) {
        this.f55696x = r3;
    }

    public void h(String r3) {
        this.f55698y = r3;
    }

    public void i(String r3) {
        this.f55700z = r3;
    }

    public void j(String r3) {
        this.A = r3;
    }

    public void k(String r3) {
        this.B = r3;
    }

    public void l(int r3) {
        this.f55660f1 = r3;
    }

    public void m(String r3) {
        this.E = r3;
    }

    public int o() {
        return this.f55660f1;
    }

    public void q(String r3) {
        this.Z = r3;
    }

    public void r(String r3) {
        this.f55671k0 = r3;
    }

    public void s(String r3) {
        this.f55673l0 = r3;
    }

    public void t(int r3) {
        this.V = r3;
    }

    public void u(String r3) {
        this.f55675m0 = r3;
    }

    public void v(String r3) {
        this.f55677n0 = r3;
    }

    public void x(String r3) {
        this.f55691u0 = r3;
    }

    public void y(String r3) {
        this.f55657e1 = r3;
    }

    public void z(String r3) {
        this.I0 = r3;
    }

    public void c(long r3) {
        this.L = r3;
    }

    public void c0(int r3) {
        this.Y0 = r3;
    }

    public String d() {
        return this.f55670k;
    }

    public void e(long r3) {
        this.f55693v0 = r3;
    }

    public void f(long r3) {
        this.f55695w0 = r3;
    }

    public void g(long r3) {
        this.J0 = r3;
    }

    public void h(long r3) {
        this.M0 = r3;
    }

    public void i(long r3) {
        this.O0 = r3;
    }

    public void n(String r3) {
        this.f55663g1 = r3;
        if (TextUtils.isEmpty(r3) == true) goto L6;
        e.a().b(k0.a(r3));
        return;
    }

    public void p(String r3) {
        this.X = r3;
    }

    public void c(JSONArray r3) {
        this.G0 = r3;
    }

    public void d(boolean r3) {
        this.S = r3;
    }

    public void e(boolean r3) {
        this.f55643a = r3;
    }

    public void f(boolean r3) {
        this.T = r3;
    }

    public void g(boolean r3) {
        this.E0 = r3;
    }

    public void h(boolean r3) {
        this.P0 = r3;
    }

    public void w(String r3) {
        this.f55689t0 = r3;
    }

    public void c(JSONObject r3) {
        this.H0 = r3;
    }

    public void c(boolean r3) {
        this.f55694w = r3;
    }

    public static Map<String, a> a(String r6) {
        /*  JADX ERROR: Simple mode code generation failed
            java.lang.IndexOutOfBoundsException: Index 0 out of bounds for length 0
            	at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
            	at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
            	at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
            	at java.base/java.util.Objects.checkIndex(Objects.java:385)
            	at java.base/java.util.ArrayList.get(ArrayList.java:427)
            	at jadx.core.codegen.MethodGen.generateSimpleCode(MethodGen.java:354)
            	at jadx.core.codegen.MethodGen.addSimpleMethodCode(MethodGen.java:316)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:279)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
            */
        /*
            r0 = 0
            boolean r1 = android.text.TextUtils.isEmpty(r6)     // Catch: java.lang.Exception -> L31 org.json.JSONException -> L33
            if (r1 == 0) goto L8
            return r0
        L8:
            java.util.HashMap r1 = new java.util.HashMap     // Catch: java.lang.Exception -> L31 org.json.JSONException -> L33
            r1.<init>()     // Catch: java.lang.Exception -> L31 org.json.JSONException -> L33
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Exception -> L31 org.json.JSONException -> L33
            r2.<init>(r6)     // Catch: java.lang.Exception -> L31 org.json.JSONException -> L33
            java.util.Iterator r6 = r2.keys()     // Catch: java.lang.Exception -> L31 org.json.JSONException -> L33
        L16:
            boolean r3 = r6.hasNext()     // Catch: java.lang.Exception -> L31 org.json.JSONException -> L33
            if (r3 == 0) goto L39
            java.lang.Object r3 = r6.next()     // Catch: java.lang.Exception -> L31 org.json.JSONException -> L33
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Exception -> L31 org.json.JSONException -> L33
            com.mbridge.msdk.setting.b$a r4 = new com.mbridge.msdk.setting.b$a     // Catch: java.lang.Exception -> L31 org.json.JSONException -> L33
            r4.<init>()     // Catch: java.lang.Exception -> L31 org.json.JSONException -> L33
            org.json.JSONObject r5 = r2.optJSONObject(r3)     // Catch: java.lang.Exception -> L31 org.json.JSONException -> L33
            if (r5 == 0) goto L35
            r4.a(r5)     // Catch: java.lang.Exception -> L31 org.json.JSONException -> L33
            goto L35
        L31:
            r6 = move-exception
            goto L3a
        L33:
            r6 = move-exception
            goto L42
        L35:
            r1.put(r3, r4)     // Catch: java.lang.Exception -> L31 org.json.JSONException -> L33
            goto L16
        L39:
            return r1
        L3a:
            boolean r1 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r1 == 0) goto L49
            r6.printStackTrace()
            goto L49
        L42:
            boolean r1 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r1 == 0) goto L49
            r6.printStackTrace()
        L49:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.setting.b.a(java.lang.String):java.util.Map");
    }

    public void a(int r3) {
        this.f55697x0.add(Integer.valueOf(r3));
    }

    private static void a(JSONObject r9) {
        FastKV r3 = null;
        if (com.mbridge.msdk.foundation.controller.d.a().e() == false) goto L6;
        r3 = new FastKV.Builder(com.mbridge.msdk.foundation.same.directory.e.b(com.mbridge.msdk.foundation.same.directory.c.f53819l), k0.a("H+tU+FeXHM==")).build();     // Catch: Exception -> L46
    L6:
        if (r3 != null) goto L57;
        Context r4 = com.mbridge.msdk.foundation.controller.c.n().d();     // Catch: Exception -> L43
        if (r9 == null) goto L64;
        if (r4 == null) goto L65;
        String r6 = r9.optString(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B);     // Catch: Exception -> L43
        if (TextUtils.isEmpty(r6) == false) goto L31;
    L35:
        String r10 = r9.optString("c");     // Catch: Exception -> L43
        if (TextUtils.isEmpty(r10) == false) goto L38;
        return;
    L38:
        if (TextUtils.equals(com.mbridge.msdk.foundation.same.a.f53763g, r10) == true) goto L67;
        com.mbridge.msdk.foundation.same.a.f53763g = r10;     // Catch: Exception -> L43
        com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a("c", com.mbridge.msdk.foundation.same.a.f53763g);     // Catch: Exception -> L43
        SharedPreferences r11 = r4.getSharedPreferences(k0.a("H+tU+FeXHM=="), 0);     // Catch: Exception -> L43
        if (r11 == null) goto L68;
        SharedPreferences.Editor r12 = r11.edit();     // Catch: Exception -> L43
        r12.putString(k0.a("H+tU+Fz8"), com.mbridge.msdk.foundation.same.a.f53763g);     // Catch: Exception -> L43
        r12.apply();     // Catch: Exception -> L43
        return;
    L68:
        return;
    L67:
        return;
    L31:
        if (TextUtils.equals(com.mbridge.msdk.foundation.same.a.V, r6) == true) goto L35;
        com.mbridge.msdk.foundation.same.a.V = r6;     // Catch: Exception -> L43
        com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, com.mbridge.msdk.foundation.same.a.V);     // Catch: Exception -> L43
        SharedPreferences r5 = r4.getSharedPreferences(k0.a("H+tU+FeXHM=="), 0);     // Catch: Exception -> L43
        if (r5 == null) goto L35;
        SharedPreferences.Editor r7 = r5.edit();     // Catch: Exception -> L43
        r7.putString(k0.a("H+tU+bfPhM=="), com.mbridge.msdk.foundation.same.a.V);     // Catch: Exception -> L43
        r7.apply();     // Catch: Exception -> L43
        goto L35
    L65:
        return;
    L64:
        return;
    L43:
        e = move-exception;
        e.printStackTrace();
        return;
    L57:
        Context r8 = com.mbridge.msdk.foundation.controller.c.n().d();     // Catch: Exception -> L23
        if (r9 == null) goto L59;
        if (r8 == null) goto L60;
        String r13 = r9.optString(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B);     // Catch: Exception -> L23
        if (TextUtils.isEmpty(r13) == false) goto L13;
    L16:
        String r14 = r9.optString("c");     // Catch: Exception -> L23
        if (TextUtils.isEmpty(r14) == false) goto L19;
        return;
    L19:
        if (TextUtils.equals(com.mbridge.msdk.foundation.same.a.f53763g, r14) == true) goto L62;
        com.mbridge.msdk.foundation.same.a.f53763g = r14;     // Catch: Exception -> L23
        com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a("c", com.mbridge.msdk.foundation.same.a.f53763g);     // Catch: Exception -> L23
        r3.putString(k0.a("H+tU+Fz8"), com.mbridge.msdk.foundation.same.a.f53763g);     // Catch: Exception -> L48
        return;
    L71:
        return;
    L62:
        return;
    L13:
        if (TextUtils.equals(com.mbridge.msdk.foundation.same.a.V, r13) == true) goto L16;
        com.mbridge.msdk.foundation.same.a.V = r13;     // Catch: Exception -> L23
        com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, com.mbridge.msdk.foundation.same.a.V);     // Catch: Exception -> L23
        r3.putString(k0.a("H+tU+bfPhM=="), com.mbridge.msdk.foundation.same.a.V);     // Catch: Exception -> L47
        goto L16
    L60:
        return;
    L59:
        return;
    L23:
        e = move-exception;
        e.printStackTrace();
    }

    public String a() {
        return this.f55652d;
    }

    public void a(List<com.mbridge.msdk.foundation.entity.a> r3) {
        this.f55676n = r3;
    }

    public void a(long r3) {
        this.f55680p = r3;
    }

    public void a(com.mbridge.msdk.setting.a r3) {
        this.f55682q = r3;
    }

    public void a(Map<String, a> r3) {
        this.f55686s = r3;
    }

    public void a(ArrayList<Integer> r3) {
        this.H = r3;
    }

    public void a(d r3) {
        this.I = r3;
    }

    public void a(C0305b r3) {
        this.J = r3;
    }

    public void a(HashMap<String, String> r3) {
        this.O = r3;
    }

    public void a(JSONArray r3) {
        if (r3 != null) goto L4;
        r3 = new JSONArray();
        r3.put("2000088");
    L4:
        this.f55646b = r3;
    }

    public void a(boolean r3) {
        this.Q = r3;
    }

    public void b(String r3) {
        this.f55652d = r3;
    }

    public String b() {
        return this.f55666i;
    }

    public void b(long r3) {
        this.F = r3;
    }

    public void b(JSONArray r3) {
        if (r3 != null) goto L4;
        r3 = new JSONArray();
        r3.put("2000041");
        r3.put("2000042");
        r3.put("2000032");
        r3.put("2000079");
    L4:
        this.f55649c = r3;
    }

    public void b(boolean r3) {
        this.f55688t = r3;
    }

    public boolean b(int r3) {
        return this.f55697x0.contains(Integer.valueOf(r3));
    }
}
