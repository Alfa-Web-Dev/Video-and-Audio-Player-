package com.inmobi.media;

/* JADX INFO: loaded from: classes5.dex */
public final class M2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f47037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f47038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f47039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f47040d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f47041e;

    public M2() {
        this.f47037a = -1;
        this.f47038b = -1;
        this.f47039c = -1;
        this.f47040d = -1;
    }

    public final String a() {
        int r3 = this.f47037a;
        if (r3 != (-1)) goto L9;
        if (this.f47038b != (-1)) goto L9;
        return null;
    L9:
        return r3 + "_" + this.f47038b;
    }

    public final String b() {
        int r3 = this.f47039c;
        if (r3 != (-1)) goto L9;
        if (this.f47040d != (-1)) goto L9;
        return null;
    L9:
        return r3 + "_" + this.f47040d;
    }
}
