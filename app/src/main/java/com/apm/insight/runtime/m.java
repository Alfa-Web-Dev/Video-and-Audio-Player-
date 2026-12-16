package com.apm.insight.runtime;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: loaded from: classes2.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile p f24313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile Handler f24314b;

    static {
    }

    public m() {
    }

    public static p a() {
        if (f24313a != null) goto L6;
        b();
    L6:
        return f24313a;
    }

    private static HandlerThread b() {
        if (f24313a != null) goto L16;
        monitor-enter(m.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (f24313a != null) goto L11;
        p r3 = new p("default_npth_thread");     // Catch: Throwable -> L9
        f24313a = r3;     // Catch: Throwable -> L9
        r3.b();     // Catch: Throwable -> L9
    L11:
        monitor-exit(m.class);     // Catch: Throwable -> L9
    L16:
        return f24313a.c();
    }
}
