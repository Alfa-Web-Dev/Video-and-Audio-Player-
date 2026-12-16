package com.mbridge.msdk.foundation.tools;

import android.text.TextUtils;
import android.util.Log;
import com.mbridge.msdk.MBridgeConstans;

/* JADX INFO: loaded from: classes5.dex */
public class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f54212a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f54213b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f54214c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f54215d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f54216e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f54217f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f54218g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f54219h = true;

    static {
        if (MBridgeConstans.DEBUG == true) goto L6;
        f54218g = false;
        f54212a = false;
        f54214c = false;
        f54219h = false;
        f54213b = false;
        f54217f = false;
        f54216e = false;
        f54215d = false;
        return;
    }

    public static void a(String r3, String r4) {
        if (f54212a == true) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r4) == true) goto L9;
        Log.d(a(r3), r4);
        return;
    }

    public static void b(String r3, String r4) {
        if (f54213b == false) goto L7;
        if (r4 == null) goto L8;
        Log.e(a(r3), r4);
        return;
    L8:
        return;
    }

    public static void c(String r3, String r4) {
        if (f54214c == true) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r4) == true) goto L9;
        Log.i(a(r3), r4);
        return;
    }

    public static void d(String r3, String r4) {
        if (f54219h == true) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r4) == true) goto L9;
        Log.w(a(r3), r4);
        return;
    }

    public static void b(String r3, String r4, Throwable r5) {
        if (f54213b == false) goto L8;
        if (r4 == null) goto L9;
        if (r5 == null) goto L10;
        Log.e(a(r3), r4, r5);
        return;
    L10:
        return;
    L9:
        return;
    }

    private static String a(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return r3;
    L5:
        return "MBRIDGE_" + r3;
    }

    public static void c(String r3, String r4, Throwable r5) {
        if (f54219h == true) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r4) == true) goto L9;
        Log.w(a(r3), r4, r5);
        return;
    }

    public static void a(String r3, String r4, Throwable r5) {
        if (f54212a == true) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r4) == true) goto L9;
        Log.d(a(r3), r4, r5);
        return;
    }

    public static void a(String r3, Throwable r4) {
        if (f54219h == false) goto L7;
        if (r4 == null) goto L8;
        Log.w(a(r3), r4);
        return;
    L8:
        return;
    }
}
