package com.mbridge.msdk.config.component.load.downloader;

import com.mbridge.msdk.config.component.load.downloader.core.i;
import com.mbridge.msdk.config.component.load.downloader.core.l;

/* JADX INFO: loaded from: classes5.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f52250a;

    static /* synthetic */ class a {
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final g f52251a = null;

        static {
            f52251a = new g(null);
        }

        static /* synthetic */ g a() {
            return f52251a;
        }
    }

    /* synthetic */ g(a r3) {
        this();
    }

    public static g a() {
        return b.a();
    }

    public synchronized String b(String r3) {
        monitor-enter(this);
        String r4 = com.mbridge.msdk.config.component.load.downloader.resource.a.a().a(r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r4;
    L6:
        th = move-exception;
        throw th;
    }

    private g() {
        this.f52250a = false;
    }

    public synchronized void a(String r3) {
        monitor-enter(this);
        com.mbridge.msdk.config.component.load.downloader.core.f.a().a(r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public boolean b() {
        return this.f52250a;
    }

    public synchronized com.mbridge.msdk.config.component.load.downloader.core.e a(com.mbridge.msdk.config.component.load.downloader.b<?> r3) {
        monitor-enter(this);
        com.mbridge.msdk.config.component.load.downloader.core.e r4 = new com.mbridge.msdk.config.component.load.downloader.core.e(r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r4;
    L6:
        th = move-exception;
        throw th;
    }

    public void a(f r3) {
        if (this.f52250a == true) goto L6;
        l.c().a(r3);
        i.b().a(r3.e());
        com.mbridge.msdk.config.component.load.downloader.core.f.a().c();
        this.f52250a = true;
        return;
    }
}
