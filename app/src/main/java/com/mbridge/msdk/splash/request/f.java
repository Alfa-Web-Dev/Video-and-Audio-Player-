package com.mbridge.msdk.splash.request;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f56016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f56017b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f56018c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f56019d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f56020e;

    public f() {
    }

    public void a(String r3) {
        this.f56017b = r3;
    }

    public int b() {
        return this.f56019d;
    }

    public int c() {
        return this.f56018c;
    }

    public int d() {
        return this.f56016a;
    }

    public String e() {
        return this.f56017b;
    }

    @NonNull
    public String toString() {
        return "NativeAdvancedV3ParamsEntity{reqType=" + this.f56016a + ", session_id='" + this.f56017b + "', offset=" + this.f56018c + ", expectWidth=" + this.f56019d + ", expectHeight=" + this.f56020e + '}';
    }

    public int a() {
        return this.f56020e;
    }

    public void b(int r3) {
        this.f56019d = r3;
    }

    public void c(int r3) {
        this.f56018c = r3;
    }

    public void d(int r3) {
        this.f56016a = r3;
    }

    public void a(int r3) {
        this.f56020e = r3;
    }
}
