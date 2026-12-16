package org.chromium.base;

import android.os.StrictMode;
import java.io.Closeable;

/* JADX INFO: loaded from: classes7.dex */
public class zzv implements Closeable {
    public zzv() {
    }

    public static zzv d() {
        zzu r3 = null;
        TraceEvent r4 = TraceEvent.a("StrictModeContext.allowAllVmPolicies", null);
        StrictMode.VmPolicy r5 = StrictMode.getVmPolicy();     // Catch: Throwable -> L7
        StrictMode.setVmPolicy(StrictMode.VmPolicy.LAX);     // Catch: Throwable -> L7
        zzt r6 = new zzt(r5, r3);     // Catch: Throwable -> L7
        if (r4 == null) goto L6;
        r4.close();
    L6:
        return r6;
    L7:
        th = move-exception;
        if (r4 != null) goto L14;
    L13:
        throw th;
    L14:
        r4.close();     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        th.addSuppressed(th);
        goto L13
    }

    public static zzv h() {
        zzu r3 = null;
        TraceEvent r4 = TraceEvent.a("StrictModeContext.allowDiskReads", null);
        zzt r5 = new zzt(StrictMode.allowThreadDiskReads(), r3);     // Catch: Throwable -> L7
        if (r4 == null) goto L6;
        r4.close();
    L6:
        return r5;
    L7:
        th = move-exception;
        if (r4 != null) goto L16;
    L13:
        throw th;
    L16:
        r4.close();     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        th.addSuppressed(th);
        goto L13
    }

    public static zzv k() {
        zzu r3 = null;
        TraceEvent r4 = TraceEvent.a("StrictModeContext.allowDiskWrites", null);
        zzt r5 = new zzt(StrictMode.allowThreadDiskWrites(), r3);     // Catch: Throwable -> L7
        if (r4 == null) goto L6;
        r4.close();
    L6:
        return r5;
    L7:
        th = move-exception;
        if (r4 != null) goto L16;
    L13:
        throw th;
    L16:
        r4.close();     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        th.addSuppressed(th);
        goto L13
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
