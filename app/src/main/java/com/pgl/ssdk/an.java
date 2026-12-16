package com.pgl.ssdk;

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class an {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f58652a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f58653b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static List<String> f58654c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f58655d = "api16-access-ttp.tiktokpangle.us";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String[] f58656e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static int f58657f = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static int f58658g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static String f58659h = "";

    static {
        f58656e = new String[]{"api16-access-ttp.tiktokpangle.us", "api16-access-ttp-b.tiktokpangle.us", "api16-access-ttp.tiktokpangle-b.us", "api16-access-ttp-b.tiktokpangle-b.us"};
    }

    public static String a() {
        if (f58652a != 1) goto L6;
        return "VA";
    L6:
        return "SG";
    }

    public static String b() {
        return f58659h;
    }

    public static void c() {
        f58658g = 0;
    }

    public static String a(Context r3) {
        if (TextUtils.isEmpty(f58653b) == false) goto L5;
        if (f58657f != Integer.MIN_VALUE) goto L17;
        f58657f = aw.a(r3, "domain_index", 0);     // Catch: Throwable -> L19
    L17:
        String[] r4 = f58656e;     // Catch: Throwable -> L19
        return r4[f58657f % r4.length];
    L20:
        return f58655d;
    L5:
        if (f58658g <= 0) goto L13;
        List<String> r5 = f58654c;
        if (r5 == null) goto L13;
        if (r5.isEmpty() == true) goto L13;
        List<String> r6 = f58654c;
        return r6.get((f58658g - 1) % r6.size());
    L13:
        return f58653b;
    }

    public static void b(Context r3) {
        if (TextUtils.isEmpty(f58653b) == false) goto L10;
        int r4 = f58657f;
        if (r4 >= Integer.MAX_VALUE) goto L8;
        int r5 = r4 + 1;
        f58657f = r5;
        aw.b(r3, "domain_index", r5);
        return;
    L8:
        f58657f = 0;
        return;
    L10:
        List<String> r6 = f58654c;
        if (r6 != null) goto L13;
    L18:
        f58658g = 0;
        return;
    L13:
        if (r6.isEmpty() == true) goto L18;
        if (f58658g >= f58654c.size()) goto L18;
        f58658g++;
    }

    public static void a(int r3) {
        f58652a = r3;
    }

    public static void b(String r3) {
        f58659h = r3;
    }

    public static void a(String r3) {
        if (TextUtils.isEmpty(r3) == true) goto L6;
        f58653b = r3;
        return;
    }

    public static void a(Set<String> r3) {
        if (r3 == null) goto L5;
        f58654c = new ArrayList(r3);
        return;
    }
}
