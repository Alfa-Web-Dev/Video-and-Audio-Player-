package com.bykv.vk.openvk.preload.geckox.utils;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public class f implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile f f25838a;

    public f() {
    }

    public static f a() {
        if (f25838a != null) goto L16;
        monitor-enter(f.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (f25838a != null) goto L11;
        f25838a = new f();     // Catch: Throwable -> L9
    L11:
        monitor-exit(f.class);     // Catch: Throwable -> L9
    L16:
        return f25838a;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable r3) {
        com.bykv.vk.openvk.preload.geckox.b.t().execute(r3);
    }
}
