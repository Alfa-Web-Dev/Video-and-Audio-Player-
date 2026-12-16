package com.mbridge.msdk.setting;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f55738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f55739b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f55740c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f55741d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f55742e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f55743f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f55744g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f55745h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f55746i;

    public d() {
        this.f55738a = 1;
        this.f55739b = 1;
        this.f55740c = 0;
        this.f55741d = 30;
        this.f55742e = 0;
        this.f55746i = 0;
    }

    public static d a(String r3) {
        JSONObject r4 = new JSONObject(r3);     // Catch: Exception -> L7
        d r5 = new d();     // Catch: Exception -> L7
        r5.b(r4.optString("h_d", com.mbridge.msdk.foundation.same.net.utils.d.h().f53900f));     // Catch: Exception -> L5
        r5.c(r4.optString("t_d", com.mbridge.msdk.foundation.same.net.utils.d.h().f53906k));     // Catch: Exception -> L5
        r5.c(r4.optInt("t_p", com.mbridge.msdk.foundation.same.net.utils.d.h().f53910o));     // Catch: Exception -> L5
        r5.d(r4.optInt("type", 1));     // Catch: Exception -> L5
        r5.b(r4.optInt("d_t", 30));     // Catch: Exception -> L5
        r5.a(r4.optInt("d_a", 0));     // Catch: Exception -> L5
        return r5;
    L5:
        Exception e3 = e;
    L9:
        e3.printStackTrace();
        return r5;
    L7:
        e = move-exception;
        e3 = e;
        r5 = null;
        goto L9
    }

    public int b() {
        return this.f55741d;
    }

    public String c() {
        return this.f55743f;
    }

    public String d() {
        return this.f55744g;
    }

    public int e() {
        return this.f55745h;
    }

    public void b(int r3) {
        this.f55741d = r3;
    }

    public void c(String r3) {
        this.f55744g = r3;
    }

    public void d(int r3) {
        this.f55746i = r3;
    }

    public void b(String r3) {
        this.f55743f = r3;
    }

    public void c(int r3) {
        this.f55745h = r3;
    }

    public int a() {
        return this.f55740c;
    }

    public void a(int r3) {
        this.f55740c = r3;
    }
}
