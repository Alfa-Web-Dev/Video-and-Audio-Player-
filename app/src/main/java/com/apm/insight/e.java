package com.apm.insight;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import com.apm.insight.runtime.ConfigManager;
import com.apm.insight.runtime.g;
import com.google.android.gms.ads.RequestConfiguration;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f23941a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Application f23942b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static long f23943c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f23944d = "default";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f23945e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    private static com.apm.insight.nativecrash.b f23946f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static ConfigManager f23947g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static a f23948h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile ConcurrentHashMap<Integer, String> f23949i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static g f23950j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static volatile String f23951k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static Object f23952l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static volatile int f23953m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static volatile String f23954n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static int f23955o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static boolean f23956p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static boolean f23957q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static boolean f23958r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static boolean f23959s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static boolean f23960t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static boolean f23961u;

    static {
        f23947g = new ConfigManager();
        f23948h = new a();
        f23950j = null;
        f23951k = null;
        f23952l = new Object();
        f23953m = 0;
        f23955o = 0;
        f23956p = true;
        f23957q = true;
        f23958r = false;
        f23959s = true;
        f23960t = true;
        f23961u = true;
    }

    public e() {
    }

    public static com.apm.insight.nativecrash.b a() {
        if (f23946f != null) goto L6;
        f23946f = g.a(f23941a);
    L6:
        return f23946f;
    }

    public static a b() {
        return f23948h;
    }

    public static g c() {
        if (f23950j != null) goto L13;
        monitor-enter(e.class);
        f23950j = new g();     // Catch: Throwable -> L9
        monitor-exit(e.class);     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    L13:
        return f23950j;
    }

    public static void d(boolean r3) {
        f23959s = r3;
    }

    public static String e() {
        return f() + '_' + Long.toHexString(new Random().nextLong()) + RequestConfiguration.MAX_AD_CONTENT_RATING_G;
    }

    public static String f() {
        if (f23951k != null) goto L16;
        Object r3 = f23952l;
        monitor-enter(r3);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (f23951k != null) goto L11;
        f23951k = Long.toHexString(new Random().nextLong()) + "U";     // Catch: Throwable -> L9
    L11:
        monitor-exit(r3);     // Catch: Throwable -> L9
    L16:
        return f23951k;
    }

    public static Context g() {
        return f23941a;
    }

    public static Application h() {
        return f23942b;
    }

    public static ConfigManager i() {
        return f23947g;
    }

    public static long j() {
        return f23943c;
    }

    public static String k() {
        return f23944d;
    }

    public static void l() {
        f23955o = 1;
    }

    public static int m() {
        return f23955o;
    }

    public static boolean n() {
        return f23945e;
    }

    static void o() {
        f23945e = true;
    }

    public static ConcurrentHashMap<Integer, String> p() {
        return f23949i;
    }

    public static int q() {
        return f23953m;
    }

    public static String r() {
        return f23954n;
    }

    public static boolean s() {
        return f23956p;
    }

    public static boolean t() {
        return f23957q;
    }

    public static boolean u() {
        return f23958r;
    }

    public static boolean v() {
        return f23959s;
    }

    public static boolean w() {
        return f23961u;
    }

    public static boolean x() {
        return f23960t;
    }

    public static boolean y() {
        return false;
    }

    static void b(int r3, String r4) {
        f23953m = r3;
        f23954n = r4;
    }

    public static boolean d() {
        if (f23947g.isDebugMode() == false) goto L12;
        Object r3 = a().a().get("channel");
        if (r3 != null) goto L7;
        String r4 = "unknown";
    L9:
        if (r4.contains("local_test") == false) goto L14;
        return true;
    L14:
        return false;
    L7:
        r4 = String.valueOf(r3);
        goto L9
    L12:
        return false;
    }

    public static void e(boolean r3) {
        f23961u = r3;
    }

    public static void a(com.apm.insight.nativecrash.b r3) {
        f23946f = r3;
    }

    public static void b(boolean r3) {
        f23957q = r3;
    }

    public static void a(Application r3) {
        if (r3 == null) goto L5;
        f23942b = r3;
        return;
    }

    public static void a(Application r3, Context r4) {
        if (f23942b != null) goto L6;
        f23943c = System.currentTimeMillis();
        f23941a = r4;
        f23942b = r3;
        f23951k = Long.toHexString(new Random().nextLong()) + RequestConfiguration.MAX_AD_CONTENT_RATING_G;
        return;
    }

    public static void c(boolean r3) {
        f23958r = r3;
    }

    public static void f(boolean r3) {
        f23960t = r3;
    }

    static void a(Application r3, Context r4, ICommonParams r5) {
        a(r3, r4);
        f23946f = new com.apm.insight.nativecrash.b(f23941a, r5, a());
    }

    public static String a(long r3, CrashType r4, boolean r5, boolean r6) {
        StringBuilder r7 = new StringBuilder();
        r7.append(r3);
        r7.append("_");
        r7.append(r4.getName());
        r7.append('_');
        r7.append(f());
        r7.append('_');
        String r8 = "normal_";
        if (r5 == false) goto L5;
        String r9 = "oom_";
    L6:
        r7.append(r9);
        r7.append(f23943c);
        r7.append('_');
        if (r6 == false) goto L9;
        r8 = "ignore_";
    L9:
        r7.append(r8);
        r7.append(Long.toHexString(new Random().nextLong()));
        r7.append(RequestConfiguration.MAX_AD_CONTENT_RATING_G);
        return r7.toString();
    L5:
        r9 = "normal_";
        goto L6
    }

    static void a(String r3) {
        f23944d = r3;
    }

    static void a(int r3, String r4) {
        if (f23949i == null) goto L5;
    L15:
        f23949i.put(Integer.valueOf(r3), r4);
        return;
    L5:
        monitor-enter(e.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (f23949i != null) goto L11;
        f23949i = new ConcurrentHashMap();     // Catch: Throwable -> L9
    L11:
        monitor-exit(e.class);     // Catch: Throwable -> L9
        goto L15
    }

    public static void a(boolean r3) {
        f23956p = r3;
    }
}
