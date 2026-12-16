package com.bykv.vk.openvk.preload.geckox.f;

import com.bykv.vk.openvk.preload.geckox.utils.FileLock;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<String, Lock> f25776a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static ReentrantLock f25777b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f25778c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private FileLock f25779d;

    static {
        f25776a = new HashMap();
        f25777b = new ReentrantLock();
    }

    private b(String r3, FileLock r4) {
        this.f25778c = r3;
        this.f25779d = r4;
    }

    public static b a(String r3) throws Exception {
        f25777b.lock();
        FileLock r4 = FileLock.a(r3);     // Catch: Exception -> L8
        Map<String, Lock> r5 = f25776a;     // Catch: Exception -> L8
        Lock r6 = r5.get(r3);     // Catch: Exception -> L8
        if (r6 != null) goto L6;
        r6 = new ReentrantLock();     // Catch: Exception -> L8
        r5.put(r3, r6);     // Catch: Exception -> L8
    L6:
        r6.lock();     // Catch: Exception -> L8
        return new b(r3, r4);
    L8:
        e = move-exception;
        f25777b.unlock();
        throw e;
    }

    public final void a() {
        this.f25779d.a();     // Catch: Throwable -> L8
        this.f25779d.b();     // Catch: Throwable -> L8
        Lock r3 = f25776a.get(this.f25778c);     // Catch: Throwable -> L8
        if (r3 != null) goto L6;
    L4:
        f25777b.unlock();
        return;
    L6:
        r3.unlock();     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        f25777b.unlock();
        throw th;
    }
}
