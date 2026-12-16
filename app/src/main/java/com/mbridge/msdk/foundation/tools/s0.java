package com.mbridge.msdk.foundation.tools;

import android.text.TextUtils;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f54230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f54231b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f54232c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f54233d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile JSONObject f54234e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f54235f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile ConcurrentHashMap<String, Boolean> f54236g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile ConcurrentHashMap<String, Integer> f54237h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile ConcurrentHashMap<String, String> f54238i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private volatile com.mbridge.msdk.setting.g f54239j;

    static /* synthetic */ class a {
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final s0 f54240a = null;

        static {
            f54240a = new s0(null);
        }

        static /* synthetic */ s0 a() {
            return f54240a;
        }
    }

    /* synthetic */ s0(a r3) {
        this();
    }

    public static s0 a() {
        return b.a();
    }

    private static Integer b(String r3, ConcurrentHashMap<String, Integer> r4) {
        return r4.get(r3);
    L4:
        return null;
    }

    private static String c(String r3, ConcurrentHashMap<String, String> r4) {
        return r4.get(r3);
    L4:
        return null;
    }

    private ConcurrentHashMap<String, String> d() {
        Object r3 = this.f54231b;
        monitor-enter(r3);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (this.f54238i != null) goto L9;
        this.f54238i = new ConcurrentHashMap();     // Catch: Throwable -> L7
    L9:
        monitor-exit(r3);     // Catch: Throwable -> L7
        return this.f54238i;
    }

    private boolean e() {
        if (this.f54239j.E() != 1) goto L5;
        return true;
    L5:
        return false;
    }

    private s0() {
        this.f54230a = new Object();
        this.f54231b = new Object();
        this.f54232c = new Object();
        this.f54233d = new Object();
    }

    private int a(String r3, String r4, int r5) {
        if (a(true) == false) goto L15;
    L13:
        return r5;
    L15:
        String r6 = this.f54234e.optString(r3, "");     // Catch: Exception -> L14
        if (TextUtils.isEmpty(r6) == true) goto L13;
        String r7 = k0.a(r6);     // Catch: Exception -> L14
        if (TextUtils.isEmpty(r7) == true) goto L13;
        return new JSONObject(r7).optInt(r4, r5);
    }

    private ConcurrentHashMap<String, Integer> c() {
        Object r3 = this.f54230a;
        monitor-enter(r3);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (this.f54237h != null) goto L9;
        this.f54237h = new ConcurrentHashMap();     // Catch: Throwable -> L7
    L9:
        monitor-exit(r3);     // Catch: Throwable -> L7
        return this.f54237h;
    }

    public int b(String r3, int r4) {
        if (TextUtils.isEmpty(r3) == true) goto L14;
        ConcurrentHashMap<String, Integer> r5 = c();     // Catch: Exception -> L15
        Integer r6 = b(r3, r5);     // Catch: Exception -> L15
        if (r6 != null) goto L8;
        Integer r7 = Integer.valueOf(a(r3, r4));     // Catch: Exception -> L11
    L12:
        r5.put(r3, r7);     // Catch: Exception -> L15
        return r7.intValue();
    L11:
        r7 = Integer.valueOf(r4);     // Catch: Exception -> L15
        goto L12
    L8:
        return r6.intValue();
    L14:
        return r4;
    }

    private int a(String r3, int r4) {
        if (a(true) == false) goto L9;
    L7:
        return r4;
    L9:
        return this.f54234e.optInt(r3, r4);
    }

    public String b(String r3, String r4, boolean r5) {
        if (TextUtils.isEmpty(r3) == true) goto L15;
        ConcurrentHashMap<String, String> r6 = d();     // Catch: Exception -> L16
        if (r5 == false) goto L19;
        String r7 = c(r3, r6);     // Catch: Exception -> L16
        if (r7 == null) goto L19;
        return r7;
    L19:
        String r8 = a(r3, r4, r5);     // Catch: Exception -> L12
    L13:
        r6.put(r3, r8);     // Catch: Exception -> L16
        return r8;
    L12:
        r8 = r4;
    L15:
        return r4;
    }

    private String a(String r3, String r4, boolean r5) {
        if (a(r5) == false) goto L9;
    L7:
        return r4;
    L9:
        return this.f54234e.optString(r3, r4);
    }

    public boolean a(String r3, boolean r4) {
        return b(r3, r4, true);
    L5:
        return r4;
    }

    private static Boolean a(String r3, ConcurrentHashMap<String, Boolean> r4) {
        return r4.get(r3);
    L4:
        return null;
    }

    private boolean a(String r3, boolean r4, boolean r5) {
        if (a(r5) == false) goto L13;
    L11:
        return r4;
    L13:
        if (this.f54234e.optInt(r3, r4 ? 1 : 0) == 0) goto L9;
        return true;
    L9:
        return false;
    }

    public int b(String r4, String r5, int r6) {
    L18:
        return r6;
    L3:
        if (TextUtils.isEmpty(r4) == true) goto L17;
        if (TextUtils.isEmpty(r5) == true) goto L17;
        String r3 = r4 + "_" + r5;     // Catch: Exception -> L18
        ConcurrentHashMap<String, Integer> r7 = c();     // Catch: Exception -> L18
        Integer r8 = b(r3, r7);     // Catch: Exception -> L18
        if (r8 != null) goto L10;
        Integer r9 = Integer.valueOf(a(r4, r5, r6));     // Catch: Exception -> L13
    L14:
        r7.put(r3, r9);     // Catch: Exception -> L18
        return r9.intValue();
    L13:
        r9 = Integer.valueOf(r6);     // Catch: Exception -> L18
        goto L14
    L10:
        return r8.intValue();
    L17:
        return b(r5, r6);
    }

    private boolean a(boolean r3) {
        Object r4 = this.f54233d;
        monitor-enter(r4);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.f54239j != null) goto L7;
    L37:
        if (TextUtils.isEmpty(this.f54235f) == false) goto L17;
        String r5 = com.mbridge.msdk.foundation.controller.c.n().b();     // Catch: Throwable -> L10 Exception -> L19
        this.f54235f = r5;     // Catch: Throwable -> L10 Exception -> L19
        if (TextUtils.isEmpty(r5) == false) goto L17;
        this.f54235f = com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a("app_id");     // Catch: Throwable -> L10 Exception -> L19
    L17:
        this.f54239j = com.mbridge.msdk.setting.h.b().b(this.f54235f);     // Catch: Throwable -> L10 Exception -> L19
    L22:
        if (this.f54239j == null) goto L24;
        this.f54234e = this.f54239j.n0();     // Catch: Throwable -> L10
    L24:
        monitor-exit(r4);     // Catch: Throwable -> L10
        if (this.f54239j != null) goto L28;
    L31:
        return true;
    L28:
        if (this.f54234e == null) goto L31;
        return false;
    L20:
        this.f54239j = null;     // Catch: Throwable -> L10
        goto L22
    L7:
        if (e() == true) goto L37;
        if (r3 == true) goto L22;
        goto L37
    }

    public boolean b(String r3, boolean r4, boolean r5) {
        if (TextUtils.isEmpty(r3) == true) goto L16;
        ConcurrentHashMap<String, Boolean> r6 = b();     // Catch: Exception -> L17
        if (r5 == false) goto L19;
        Boolean r7 = a(r3, r6);     // Catch: Exception -> L17
        if (r7 == null) goto L19;
        return r7.booleanValue();
    L19:
        Boolean r8 = Boolean.valueOf(a(r3, r4, r5));     // Catch: Exception -> L13
    L14:
        r6.put(r3, r8);     // Catch: Exception -> L17
        return r8.booleanValue();
    L13:
        r8 = Boolean.valueOf(r4);     // Catch: Exception -> L17
    L16:
        return r4;
    }

    private ConcurrentHashMap<String, Boolean> b() {
        Object r3 = this.f54232c;
        monitor-enter(r3);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (this.f54236g != null) goto L9;
        this.f54236g = new ConcurrentHashMap();     // Catch: Throwable -> L7
    L9:
        monitor-exit(r3);     // Catch: Throwable -> L7
        return this.f54236g;
    }
}
