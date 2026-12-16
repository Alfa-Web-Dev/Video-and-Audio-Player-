package com.google.android.play.core.splitcompat;

import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class zzd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static ThreadPoolExecutor f34657a;

    public static Executor a() {
        if (f34657a != null) goto L6;
        ThreadPoolExecutor r3 = new ThreadPoolExecutor(1, 1, 10, TimeUnit.SECONDS, new LinkedBlockingQueue(), new zzc());
        f34657a = r3;
        r3.allowCoreThreadTimeOut(true);
    L6:
        return f34657a;
    }
}
