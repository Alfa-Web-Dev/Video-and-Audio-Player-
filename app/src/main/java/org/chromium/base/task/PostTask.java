package org.chromium.base.task;

import android.os.Looper;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import org.chromium.base.ThreadUtils;

/* JADX INFO: loaded from: classes7.dex */
public final class PostTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f97638a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static List f97639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static zzc f97640c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final zzf[] f97641d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f97642e = 0;

    static {
        f97638a = new Object();
        f97639b = new ArrayList();
        f97640c = new zzc();
        f97641d = new zzf[10];
        int r3 = 0;
    L4:
        if (r3 > 5) goto L6;
        TaskRunnerImpl r4 = new TaskRunnerImpl(r3);
        f97641d[r3] = r4;
        r3 = r3 + 1;
        goto L4
    L6:
        int r5 = 6;
    L8:
        if (r5 > 9) goto L10;
        zzj r6 = new zzj(r5);
        f97641d[r5] = r6;
        r5 = r5 + 1;
        goto L8
    }

    static Executor a() {
        return f97640c;
    }

    public static void b(int r3, Runnable r4, long r5, zzd r6) {
        f97641d[r3].s0(r4, 0, null);
    }

    public static void c(int r3, Runnable r4, zzd r5) {
        if (ThreadUtils.a().getLooper() != Looper.myLooper()) goto L6;
        d(7);
        r4.run();
        return;
    L6:
        b(7, r4, 0, null);
    }

    static boolean d(int r3) {
        return true;
    }

    static boolean e(TaskRunnerImpl r3) {
        Object r4 = f97638a;
        monitor-enter(r4);
        List r5 = f97639b;     // Catch: Throwable -> L9
        if (r5 != null) goto L11;
        monitor-exit(r4);     // Catch: Throwable -> L9
        return false;
    L11:
        r5.add(r3);     // Catch: Throwable -> L9
        monitor-exit(r4);     // Catch: Throwable -> L9
        return true;
    L9:
        th = move-exception;
        throw th;
    }
}
