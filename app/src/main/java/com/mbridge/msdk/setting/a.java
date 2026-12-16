package com.mbridge.msdk.setting;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f55634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f55635b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f55636c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f55637d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f55638e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f55639f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f55640g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f55641h;

    public a() {
        this.f55634a = 1;
        this.f55635b = 0;
        this.f55636c = 0;
        this.f55637d = 0;
        this.f55641h = 0;
    }

    public static a a(String r4) {
        JSONObject r3 = new JSONObject(r4);     // Catch: Exception -> L7
        a r5 = new a();     // Catch: Exception -> L7
        r5.b(r3.optString("http_domain", com.mbridge.msdk.foundation.same.net.utils.d.h().f53903h));     // Catch: Exception -> L5
        r5.c(r3.optString("tcp_domain", com.mbridge.msdk.foundation.same.net.utils.d.h().f53907l));     // Catch: Exception -> L5
        r5.e(r3.optInt("tcp_port", com.mbridge.msdk.foundation.same.net.utils.d.h().f53911p));     // Catch: Exception -> L5
        r5.f(r3.optInt("type", 0));     // Catch: Exception -> L5
        r5.a(r3.optInt("batch_size", 1));     // Catch: Exception -> L5
        r5.c(r3.optInt(TypedValues.TransitionType.S_DURATION, 0));     // Catch: Exception -> L5
        r5.b(r3.optInt("disable", 0));     // Catch: Exception -> L5
        r5.d(r3.optInt("e_t_l", 0));     // Catch: Exception -> L5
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
        return this.f55635b;
    }

    public int c() {
        return this.f55636c;
    }

    public int d() {
        return this.f55637d;
    }

    public String e() {
        return this.f55638e;
    }

    public String f() {
        return this.f55639f;
    }

    public int g() {
        return this.f55640g;
    }

    public int h() {
        return this.f55641h;
    }

    public void b(int r3) {
        this.f55635b = r3;
    }

    public void c(int r3) {
        this.f55636c = r3;
    }

    public void d(int r3) {
        this.f55637d = r3;
    }

    public void e(int r3) {
        this.f55640g = r3;
    }

    public void f(int r3) {
        this.f55641h = r3;
    }

    public void b(String r3) {
        this.f55638e = r3;
    }

    public void c(String r3) {
        this.f55639f = r3;
    }

    public int a() {
        return this.f55634a;
    }

    public void a(int r3) {
        if (r3 >= 1) goto L5;
        r3 = 1;
    L5:
        this.f55634a = r3;
    }
}
