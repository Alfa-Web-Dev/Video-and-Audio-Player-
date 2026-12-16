package com.mbridge.msdk.mbbanner.common.data;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f54482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f54483b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f54484c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f54485d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f54486e;

    public b(String r3, String r4, int r5, int r6) {
        this.f54484c = "";
        this.f54482a = r3;
        this.f54483b = r4;
        this.f54485d = r5;
        this.f54486e = r6;
    }

    public void a(int r3) {
        this.f54485d = r3;
    }

    public void b(String r3) {
        this.f54483b = r3;
    }

    public int c() {
        return this.f54485d;
    }

    public String d() {
        return this.f54483b;
    }

    public String a() {
        return this.f54484c;
    }

    public int b() {
        return this.f54486e;
    }

    public void a(String r3) {
        this.f54484c = r3;
    }
}
