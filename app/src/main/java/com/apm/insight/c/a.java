package com.apm.insight.c;

import com.apm.insight.e;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static AtomicBoolean f23926a;

    static {
        f23926a = new AtomicBoolean(false);
    }

    public static boolean a() {
        AtomicBoolean r3 = f23926a;
        monitor-enter(r3);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (f23926a.get() == true) goto L7;
        f23926a.set(true);     // Catch: Throwable -> L9
        monitor-exit(r3);     // Catch: Throwable -> L9
        return b();
    L7:
        monitor-exit(r3);     // Catch: Throwable -> L9
        return false;
    }

    public static boolean b() {
        if (com.apm.insight.runtime.a.g() == true) goto L9;
        return false;
    L9:
        File r3 = new File(e.h().getFilesDir(), "apminsight/crashCommand");     // Catch: Throwable -> L8
        r3.mkdirs();     // Catch: Throwable -> L8
        new File(r3, "0_" + System.currentTimeMillis()).createNewFile();     // Catch: Throwable -> L8
        return true;
    L8:
        return false;
    }
}
