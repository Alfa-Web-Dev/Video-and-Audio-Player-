package com.bykv.vk.openvk.preload.geckox.utils;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public class c implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile c f25836a;

    public c() {
    }

    public static c a() {
        if (f25836a != null) goto L16;
        monitor-enter(c.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (f25836a != null) goto L11;
        f25836a = new c();     // Catch: Throwable -> L9
    L11:
        monitor-exit(c.class);     // Catch: Throwable -> L9
    L16:
        return f25836a;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable r3) {
        com.bykv.vk.openvk.preload.geckox.b.t().execute(r3);
    }
}
