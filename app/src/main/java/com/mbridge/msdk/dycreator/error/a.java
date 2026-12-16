package com.mbridge.msdk.dycreator.error;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f53300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f53301b;

    public a(b r3) {
        if (r3 == null) goto L6;
        this.f53300a = r3.g();
        this.f53301b = r3.h();
        return;
    }

    public String toString() {
        return "DyError{errorCode=" + this.f53300a + '}';
    }

    public a(int r3, String r4) {
        this.f53300a = r3;
        this.f53301b = r4;
    }
}
