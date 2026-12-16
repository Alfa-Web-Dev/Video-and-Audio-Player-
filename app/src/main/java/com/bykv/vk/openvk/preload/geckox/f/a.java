package com.bykv.vk.openvk.preload.geckox.f;

import com.bykv.vk.openvk.preload.geckox.utils.FileLock;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<String, Lock> f25773a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FileLock f25774b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f25775c;

    static {
        f25773a = new HashMap();
    }

    private a(String r3, FileLock r4) {
        this.f25775c = r3;
        this.f25774b = r4;
    }

    public static a a(String r4) throws Exception {
        Map<String, Lock> r3 = f25773a;
        monitor-enter(r3);
        Lock r5 = r3.get(r4);     // Catch: Throwable -> L7
        if (r5 != null) goto L10;
        r5 = new ReentrantLock();     // Catch: Throwable -> L7
        r3.put(r4, r5);     // Catch: Throwable -> L7
    L10:
        if (r5.tryLock() == true) goto L28;
        monitor-exit(r3);     // Catch: Throwable -> L7
        return null;
    L28:
        FileLock r6 = FileLock.c(r4);     // Catch: Throwable -> L7 Exception -> L21
        if (r6 != null) goto L18;
        r5.unlock();     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return null;
    L18:
        a r7 = new a(r4, r6);     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return r7;
    L21:
        e = move-exception;
        r5.lock();     // Catch: Throwable -> L7
        com.bykv.vk.openvk.preload.geckox.utils.a.a(new RuntimeException(e));     // Catch: Throwable -> L7
        return null;
    L7:
        th = move-exception;
        throw th;
    }

    public final void a() {
        Map<String, Lock> r3 = f25773a;
        monitor-enter(r3);
        this.f25774b.a();     // Catch: Throwable -> L10
        this.f25774b.b();     // Catch: Throwable -> L10
        r3.get(this.f25775c).unlock();     // Catch: Throwable -> L8
        monitor-exit(r3);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    L10:
        th = move-exception;
        f25773a.get(this.f25775c).unlock();     // Catch: Throwable -> L8
        throw th;     // Catch: Throwable -> L8
    }
}
