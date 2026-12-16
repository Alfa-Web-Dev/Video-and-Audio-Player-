package com.mbridge.msdk.foundation.same;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile b f53783b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Boolean f53784a;

    static {
    }

    private b() {
        this.f53784a = null;
    }

    public static b b() {
        if (f53783b != null) goto L16;
        monitor-enter(b.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (f53783b != null) goto L11;
        f53783b = new b();     // Catch: Throwable -> L9
    L11:
        monitor-exit(b.class);     // Catch: Throwable -> L9
    L16:
        return f53783b;
    }

    public Boolean a() {
        return this.f53784a;
    }
}
