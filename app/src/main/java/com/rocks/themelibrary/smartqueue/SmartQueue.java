package com.rocks.themelibrary.smartqueue;

/* JADX INFO: loaded from: classes6.dex */
public final class SmartQueue {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile SmartQueueController f76474a;

    public static void a(SmartQueueController r3) {
        if (f76474a != r3) goto L6;
        f76474a = null;
        return;
    }

    public static boolean b() {
        SmartQueueController r3 = f76474a;
        if (r3 != null) goto L10;
    L8:
        return false;
    L10:
        if (r3.isActive() == false) goto L8;
        return true;
    }

    public static boolean c() {
        SmartQueueController r3 = f76474a;
        if (r3 != null) goto L12;
    L10:
        return false;
    L12:
        if (r3.isActive() == false) goto L10;
        if (r3.a() == false) goto L10;
        return true;
    }

    public static void d() {
        SmartQueueController r3 = f76474a;
        if (r3 == null) goto L9;
        r3.c();     // Catch: Throwable -> L6
        return;
    L10:
        return;
    }

    public static boolean e() {
        SmartQueueController r3 = f76474a;
        if (r3 != null) goto L12;
    L10:
        return false;
    L12:
        if (r3.isActive() == false) goto L10;
        if (r3.b() == false) goto L10;
        return true;
    }

    public static boolean f() {
        SmartQueueController r3 = f76474a;
        if (r3 != null) goto L12;
    L10:
        return false;
    L12:
        if (r3.isActive() == false) goto L10;
        if (r3.d() == false) goto L10;
        return true;
    }

    public static void g(SmartQueueController r3) {
        f76474a = r3;
    }
}
