package com.pgl.ssdk;

import android.os.HandlerThread;

/* JADX INFO: loaded from: classes5.dex */
public class az {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a2<a0> f58675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a3 f58676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a3 f58677c;

    static /* synthetic */ class a {
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final az f58678a = null;

        static {
            f58678a = new az(null);
        }

        static /* synthetic */ az a() {
            return f58678a;
        }
    }

    private az() {
        this.f58675a = a2.a(2);
    }

    private a0 a(a3.a r3, String r4) {
        HandlerThread r5 = new HandlerThread(r4);     // Catch: Throwable -> L4
        r5.start();     // Catch: Throwable -> L4
        return new a0(r5, r3);
    L4:
        return null;
    }

    public a3 b() {
        if (this.f58677c != null) goto L16;
        monitor-enter(az.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (this.f58677c != null) goto L11;
        this.f58677c = a("pags_net_handler");     // Catch: Throwable -> L9
    L11:
        monitor-exit(az.class);     // Catch: Throwable -> L9
    L16:
        return this.f58677c;
    }

    public a3 c() {
        if (this.f58676b != null) goto L16;
        monitor-enter(az.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (this.f58676b != null) goto L11;
        this.f58676b = a("pags_ssdk_handler");     // Catch: Throwable -> L9
    L11:
        monitor-exit(az.class);     // Catch: Throwable -> L9
    L16:
        return this.f58676b;
    }

    /* synthetic */ az(a r3) {
        this();
    }

    public a3 a(String r3) {
        return b(null, r3);
    }

    public a3 b(a3.a r3, String r4) {
        a0 r5 = (a0) this.f58675a.a();
        if (r5 == null) goto L7;
        r5.a(r3);
        r5.a(r4);
        return r5;
    L7:
        return a(r3, r4);
    }

    public static az a() {
        return b.a();
    }
}
