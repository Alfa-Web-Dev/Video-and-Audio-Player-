package com.apm.insight.runtime.a;

import android.app.Application;
import android.content.Context;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import cz.msebera.android.httpclient.message.TokenParser;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f24224a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f24225b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f24226c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f24227d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f24228e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static long f24229f = -1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static volatile b f24230z;
    private int A;
    private int B;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Application f24231g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Context f24232h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<String> f24233i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private List<Long> f24234j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private List<String> f24235k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private List<Long> f24236l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private LinkedList<a> f24237m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f24238n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f24239o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f24240p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f24241q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f24242r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f24243s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private String f24244t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f24245u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f24246v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f24247w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f24248x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f24249y;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f24251a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f24252b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f24253c;

        a(String r3, String r4, long r5) {
            this.f24252b = r4;
            this.f24253c = r5;
            this.f24251a = r3;
        }

        public final String toString() {
            return com.apm.insight.l.b.a().format(new Date(this.f24253c)) + " : " + this.f24251a + TokenParser.SP + this.f24252b;
        }
    }

    static {
    }

    private b(@NonNull Application r3) {
        this.f24233i = new ArrayList();
        this.f24234j = new ArrayList();
        this.f24235k = new ArrayList();
        this.f24236l = new ArrayList();
        this.f24237m = new LinkedList();
        this.f24248x = false;
        this.f24249y = -1;
        this.A = 50;
        this.f24232h = r3;
        this.f24231g = r3;
        if (r3 == null) goto L9;
        Application.ActivityLifecycleCallbacks r4 = new AnonymousClass1(this);     // Catch: Throwable -> L6
        this.f24231g.registerActivityLifecycleCallbacks(r4);     // Catch: Throwable -> L6
        return;
    L10:
        return;
    }

    static /* synthetic */ int a(int r3) {
        f24227d = r3;
        return r3;
    }

    static /* synthetic */ long b(b r3, long r4) {
        r3.f24241q = r4;
        return r4;
    }

    static /* synthetic */ long c(b r3) {
        return r3.f24239o;
    }

    static /* synthetic */ long d(b r3, long r4) {
        r3.f24245u = r4;
        return r4;
    }

    static /* synthetic */ long e(b r3, long r4) {
        r3.f24249y = r4;
        return r4;
    }

    static /* synthetic */ long f(b r3) {
        return r3.f24241q;
    }

    static /* synthetic */ int g(b r3) {
        int r4 = r3.B;
        r3.B = r4 + 1;
        return r4;
    }

    static /* synthetic */ boolean h(b r3) {
        return r3.f24248x;
    }

    static /* synthetic */ long i(b r3) {
        return r3.f24243s;
    }

    static /* synthetic */ String j(b r3) {
        return r3.f24244t;
    }

    static /* synthetic */ String k(b r3) {
        return r3.f24242r;
    }

    static /* synthetic */ int l(b r3) {
        int r4 = r3.B;
        r3.B = r4 - 1;
        return r4;
    }

    static /* synthetic */ int m(b r3) {
        return r3.B;
    }

    static /* synthetic */ int n(b r3) {
        r3.B = 0;
        return 0;
    }

    static /* synthetic */ long o(b r3) {
        return r3.f24245u;
    }

    static /* synthetic */ String p(b r3) {
        return r3.f24246v;
    }

    static /* synthetic */ long q(b r3) {
        return r3.f24247w;
    }

    static /* synthetic */ List r(b r3) {
        return r3.f24235k;
    }

    static /* synthetic */ List s(b r3) {
        return r3.f24236l;
    }

    static /* synthetic */ long a(long r3) {
        f24229f = r3;
        return r3;
    }

    static /* synthetic */ String b(b r3, String r4) {
        r3.f24240p = r4;
        return r4;
    }

    static /* synthetic */ long c(b r3, long r4) {
        r3.f24243s = r4;
        return r4;
    }

    static /* synthetic */ String d(b r3, String r4) {
        r3.f24244t = r4;
        return r4;
    }

    static /* synthetic */ String e(b r3) {
        return r3.f24240p;
    }

    static /* synthetic */ long f(b r3, long r4) {
        r3.f24247w = r4;
        return r4;
    }

    static /* synthetic */ boolean j() {
        return f24224a;
    }

    static /* synthetic */ boolean k() {
        f24224a = false;
        return false;
    }

    static /* synthetic */ boolean l() {
        return f24226c;
    }

    static /* synthetic */ boolean m() {
        return f24225b;
    }

    private JSONArray n() {
        JSONArray r3 = new JSONArray();
        List<String> r4 = this.f24233i;
        if (r4 != null) goto L5;
    L12:
        return r3;
    L5:
        if (r4.isEmpty() == true) goto L12;
        int r5 = 0;
    L9:
        if (r5 >= this.f24233i.size()) goto L12;
        r3.put(a(this.f24233i.get(r5), this.f24234j.get(r5).longValue()));     // Catch: Throwable -> L13
        r5 = r5 + 1;
        goto L9
    }

    private JSONArray o() {
        JSONArray r3 = new JSONArray();
        List<String> r4 = this.f24235k;
        if (r4 != null) goto L5;
    L12:
        return r3;
    L5:
        if (r4.isEmpty() == true) goto L12;
        int r5 = 0;
    L9:
        if (r5 >= this.f24235k.size()) goto L12;
        r3.put(a(this.f24235k.get(r5), this.f24236l.get(r5).longValue()));     // Catch: Throwable -> L13
        r5 = r5 + 1;
        goto L9
    }

    public final JSONObject g() {
        JSONObject r3 = new JSONObject();
        if (com.apm.insight.e.w() == true) goto L7;
    L5:
        return r3;
    L7:
        r3.put("last_create_activity", a(this.f24238n, this.f24239o));     // Catch: JSONException -> L6
        r3.put("last_start_activity", a(this.f24240p, this.f24241q));     // Catch: JSONException -> L6
        r3.put("last_resume_activity", a(this.f24242r, this.f24243s));     // Catch: JSONException -> L6
        r3.put("last_pause_activity", a(this.f24244t, this.f24245u));     // Catch: JSONException -> L6
        r3.put("last_stop_activity", a(this.f24246v, this.f24247w));     // Catch: JSONException -> L6
        r3.put("alive_activities", n());     // Catch: JSONException -> L6
        r3.put("finish_activities", o());     // Catch: JSONException -> L6
        goto L5
    }

    @NonNull
    public final String h() {
        return String.valueOf(this.f24242r);
    }

    public final JSONArray i() {
        JSONArray r3 = new JSONArray();
        Iterator r4 = new ArrayList(this.f24237m).iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        r3.put(((a) r4.next()).toString());
        goto L4
    L6:
        return r3;
    }

    static /* synthetic */ long a(b r3, long r4) {
        r3.f24239o = r4;
        return r4;
    }

    static /* synthetic */ List b(b r3) {
        return r3.f24233i;
    }

    static /* synthetic */ String c(b r3, String r4) {
        r3.f24242r = r4;
        return r4;
    }

    static /* synthetic */ List d(b r3) {
        return r3.f24234j;
    }

    static /* synthetic */ String e(b r3, String r4) {
        r3.f24246v = r4;
        return r4;
    }

    public final boolean f() {
        return this.f24248x;
    }

    static /* synthetic */ String a(b r3) {
        return r3.f24238n;
    }

    static /* synthetic */ boolean b(boolean r3) {
        f24226c = r3;
        return r3;
    }

    public static long c() {
        return f24229f;
    }

    public static b d() {
        if (f24230z != null) goto L16;
        monitor-enter(b.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (f24230z != null) goto L11;
        f24230z = new b(com.apm.insight.e.h());     // Catch: Throwable -> L9
    L11:
        monitor-exit(b.class);     // Catch: Throwable -> L9
    L16:
        return f24230z;
    }

    public final long e() {
        return SystemClock.uptimeMillis() - this.f24249y;
    }

    static /* synthetic */ String a(b r3, String r4) {
        r3.f24238n = r4;
        return r4;
    }

    public static int b() {
        int r3 = f24227d;
        if (r3 == 1) goto L5;
        return r3;
    L5:
        if (f24228e == false) goto L8;
        return 2;
    L8:
        return 1;
    }

    static /* synthetic */ boolean a(b r3, boolean r4) {
        r3.f24248x = r4;
        return r4;
    }

    static /* synthetic */ boolean a(boolean r3) {
        f24225b = r3;
        return r3;
    }

    public static void a() {
        f24228e = true;
    }

    private static JSONObject a(String r3, long r4) {
        JSONObject r5 = new JSONObject();
        r5.put("name", r3);     // Catch: JSONException -> L5
        r5.put("time", r4);     // Catch: JSONException -> L5
    L4:
        return r5;
    }

    static /* synthetic */ void a(b r3, String r4, long r5, String r6) {
        if (com.apm.insight.e.w() == false) goto L17;
        if (r3.f24237m.size() < r3.A) goto L9;
        a r7 = r3.f24237m.poll();     // Catch: Throwable -> L14
        if (r7 == null) goto L10;
        r3.f24237m.add(r7);     // Catch: Throwable -> L14
    L10:
        if (r7 != null) goto L12;
        r7 = new a(r4, r6, r5);     // Catch: Throwable -> L14
        r3.f24237m.add(r7);     // Catch: Throwable -> L14
    L12:
        r7.f24252b = r6;     // Catch: Throwable -> L14
        r7.f24251a = r4;     // Catch: Throwable -> L14
        r7.f24253c = r5;     // Catch: Throwable -> L14
        return;
    L9:
        r7 = null;
    L18:
        return;
    }
}
