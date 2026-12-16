package com.android.billingclient.api;

/* JADX INFO: loaded from: classes2.dex */
final class zzdq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f23760a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static long f23761b = 3000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static long f23762c = 30000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f23763d = 3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile boolean f23764e = true;

    static {
    }

    static int a() {
        return f23763d;
    }

    static long b() {
        return f23762c;
    }

    static long c() {
        return f23761b;
    }

    static void d(long r3) {
        f23762c = r3;
    }

    static void e(int r3) {
        f23763d = r3;
    }

    static void f(long r3) {
        f23761b = r3;
    }

    static void g(boolean r3) {
        f23760a = r3;
    }

    static void h(boolean r3) {
        f23764e = r3;
    }

    static boolean i() {
        return f23764e;
    }

    static boolean j() {
        return f23760a;
    }
}
