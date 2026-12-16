package com.fasterxml.jackson.core;

/* JADX INFO: loaded from: classes3.dex */
public abstract class JsonStreamContext {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f31817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f31818b;

    protected JsonStreamContext() {
    }

    public final int a() {
        int r3 = this.f31818b;
        if (r3 >= 0) goto L6;
        return 0;
    L6:
        return r3;
    }

    public final int b() {
        return this.f31818b + 1;
    }

    public final String c() {
        int r3 = this.f31817a;
        if (r3 != 0) goto L5;
        return "ROOT";
    L5:
        if (r3 != 1) goto L7;
        return "ARRAY";
    L7:
        if (r3 == 2) goto L10;
        return "?";
    L10:
        return "OBJECT";
    }

    public final boolean d() {
        if (this.f31817a != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean e() {
        if (this.f31817a != 2) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean f() {
        if (this.f31817a != 0) goto L6;
        return true;
    L6:
        return false;
    }
}
