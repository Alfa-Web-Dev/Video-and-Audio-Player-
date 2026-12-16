package com.bykv.vk.openvk.preload.geckox.f;

import android.os.Process;
import android.util.Pair;
import com.bykv.vk.openvk.preload.geckox.utils.FileLock;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<String, Pair<FileLock, AtomicLong>> f25780a = null;

    static {
        f25780a = new HashMap();
    }

    public static void a(String r6) throws Exception {
        Map<String, Pair<FileLock, AtomicLong>> r3 = f25780a;
        monitor-enter(r3);
        Pair<FileLock, AtomicLong> r4 = r3.get(r6);     // Catch: Throwable -> L7
        if (r4 != null) goto L9;
        Pair<FileLock, AtomicLong> r5 = new Pair(FileLock.a(r6, Process.myPid()), new AtomicLong(0));     // Catch: Throwable -> L7
        r3.put(r6, r5);     // Catch: Throwable -> L7
        r4 = r5;
    L9:
        ((AtomicLong) r4.second).incrementAndGet();     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static void b(String r6) throws Exception {
        Map<String, Pair<FileLock, AtomicLong>> r3 = f25780a;
        monitor-enter(r3);
        Pair<FileLock, AtomicLong> r4 = r3.get(r6);     // Catch: Throwable -> L10
        if (r4 == null) goto L17;
        long r5 = ((AtomicLong) r4.second).decrementAndGet();     // Catch: Throwable -> L10
        if (r5 < 0) goto L15;
        if (r5 != 0) goto L12;
        ((FileLock) r4.first).a();     // Catch: Throwable -> L10
        r3.remove(r6);     // Catch: Throwable -> L10
    L12:
        monitor-exit(r3);     // Catch: Throwable -> L10
        return;
    L15:
        throw new RuntimeException("using.lock count illegal");     // Catch: Throwable -> L10
    L17:
        throw new RuntimeException("using.lock illegal state");     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }

    public static void c(String r6) throws Exception {
        Map<String, Pair<FileLock, AtomicLong>> r3 = f25780a;
        monitor-enter(r3);
        FileLock r4 = FileLock.b(r6);     // Catch: Throwable -> L8
        if (r4 != null) goto L10;
        monitor-exit(r3);     // Catch: Throwable -> L8
        return;
    L10:
        Pair<FileLock, AtomicLong> r5 = r3.get(r6);     // Catch: Throwable -> L8
        if (r5 != null) goto L13;
    L17:
        File r7 = new File(r6).getParentFile();     // Catch: Throwable -> L8
        final File r8 = new File(r7.getAbsolutePath() + "--pending-delete");     // Catch: Throwable -> L8
        if (r7.renameTo(r8) == false) goto L20;
        r4.a();     // Catch: Throwable -> L8
        r4.b();     // Catch: Throwable -> L8
        com.bykv.vk.openvk.preload.geckox.utils.c.a().execute(new AnonymousClass1(r8));     // Catch: Throwable -> L8
    L20:
        monitor-exit(r3);     // Catch: Throwable -> L8
        return;
    L13:
        if (((AtomicLong) r5.second).get() == 0) goto L17;
        r4.a();     // Catch: Throwable -> L8
        FileLock.a(r6, Process.myPid());     // Catch: Throwable -> L8
        monitor-exit(r3);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }
}
