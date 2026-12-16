package com.vungle.ads.internal.network;

import android.os.Build;
import com.vungle.ads.BuildConfig;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public abstract class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f81000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f81001b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f81002c;

    static {
        f81000a = a();
    }

    public static void a(String r3) {
        f81001b = r3;
    }

    public static String b() {
        return f81001b;
    }

    public static void c(String r3) {
        Intrinsics.h(r3, "<set-?>");
        f81000a = r3;
    }

    public static String d() {
        return f81000a;
    }

    public static String a() {
        StringBuilder r3 = new StringBuilder();
        if (Intrinsics.c("Amazon", Build.MANUFACTURER) == false) goto L5;
        String r4 = "VungleAmazon/";
    L6:
        r3.append(r4);
        r3.append(BuildConfig.VERSION_NAME);
        return r3.toString();
    L5:
        r4 = "VungleDroid/";
        goto L6
    }

    public static void b(String r3) {
        f81002c = r3;
    }

    public static String c() {
        return f81002c;
    }
}
