package com.mbridge.msdk.thrid.okhttp.internal.http2;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.mbridge.msdk.thrid.okio.f f56510d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.mbridge.msdk.thrid.okio.f f56511e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.mbridge.msdk.thrid.okio.f f56512f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final com.mbridge.msdk.thrid.okio.f f56513g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final com.mbridge.msdk.thrid.okio.f f56514h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final com.mbridge.msdk.thrid.okio.f f56515i = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.mbridge.msdk.thrid.okio.f f56516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.mbridge.msdk.thrid.okio.f f56517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f56518c;

    interface a {
    }

    static {
        f56510d = com.mbridge.msdk.thrid.okio.f.c(":");
        f56511e = com.mbridge.msdk.thrid.okio.f.c(":status");
        f56512f = com.mbridge.msdk.thrid.okio.f.c(":method");
        f56513g = com.mbridge.msdk.thrid.okio.f.c(":path");
        f56514h = com.mbridge.msdk.thrid.okio.f.c(":scheme");
        f56515i = com.mbridge.msdk.thrid.okio.f.c(":authority");
    }

    public c(String r3, String r4) {
        this(com.mbridge.msdk.thrid.okio.f.c(r3), com.mbridge.msdk.thrid.okio.f.c(r4));
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof c) == false) goto L10;
        c r5 = (c) r4;
        if (this.f56516a.equals(r5.f56516a) == false) goto L10;
        if (this.f56517b.equals(r5.f56517b) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public int hashCode() {
        return ((this.f56516a.hashCode() + 527) * 31) + this.f56517b.hashCode();
    }

    public String toString() {
        return com.mbridge.msdk.thrid.okhttp.internal.c.a("%s: %s", new Object[]{this.f56516a.m(), this.f56517b.m()});
    }

    public c(com.mbridge.msdk.thrid.okio.f r3, String r4) {
        this(r3, com.mbridge.msdk.thrid.okio.f.c(r4));
    }

    public c(com.mbridge.msdk.thrid.okio.f r3, com.mbridge.msdk.thrid.okio.f r4) {
        this.f56516a = r3;
        this.f56517b = r4;
        this.f56518c = (r3.j() + 32) + r4.j();
    }
}
