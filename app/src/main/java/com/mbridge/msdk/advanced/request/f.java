package com.mbridge.msdk.advanced.request;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f51555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f51556b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f51557c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f51558d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f51559e;

    public f() {
    }

    public void a(String r3) {
        this.f51556b = r3;
    }

    public int b() {
        return this.f51558d;
    }

    public int c() {
        return this.f51557c;
    }

    public int d() {
        return this.f51555a;
    }

    public String e() {
        return this.f51556b;
    }

    @NonNull
    public String toString() {
        return "NativeAdvancedV3ParamsEntity{reqType=" + this.f51555a + ", session_id='" + this.f51556b + "', offset=" + this.f51557c + ", expectWidth=" + this.f51558d + ", expectHeight=" + this.f51559e + '}';
    }

    public int a() {
        return this.f51559e;
    }

    public void b(int r3) {
        this.f51558d = r3;
    }

    public void c(int r3) {
        this.f51557c = r3;
    }

    public void d(int r3) {
        this.f51555a = r3;
    }

    public void a(int r3) {
        this.f51559e = r3;
    }
}
