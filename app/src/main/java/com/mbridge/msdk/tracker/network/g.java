package com.mbridge.msdk.tracker.network;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes5.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f57034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f57035b;

    public g(String r3, String r4) {
        this.f57034a = r3;
        this.f57035b = r4;
    }

    public final String a() {
        return this.f57034a;
    }

    public final String b() {
        return this.f57035b;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L15:
        return false;
    L8:
        if (g.class != r5.getClass()) goto L15;
        g r6 = (g) r5;
        if (TextUtils.equals(this.f57034a, r6.f57034a) == false) goto L15;
        if (TextUtils.equals(this.f57035b, r6.f57035b) == false) goto L15;
        return true;
    }

    public int hashCode() {
        return (this.f57034a.hashCode() * 31) + this.f57035b.hashCode();
    }

    public String toString() {
        return "Header[name=" + this.f57034a + ",value=" + this.f57035b + "]";
    }
}
