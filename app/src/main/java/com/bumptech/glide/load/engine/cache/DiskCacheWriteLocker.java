package com.bumptech.glide.load.engine.cache;

import com.bumptech.glide.util.Preconditions;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes2.dex */
final class DiskCacheWriteLocker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f24895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WriteLockPool f24896b;

    private static class WriteLock {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Lock f24897a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f24898b;

        WriteLock() {
            this.f24897a = new ReentrantLock();
        }
    }

    private static class WriteLockPool {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Queue f24899a;

        WriteLockPool() {
            this.f24899a = new ArrayDeque();
        }

        WriteLock a() {
            Queue r3 = this.f24899a;
            monitor-enter(r3);
            WriteLock r4 = (WriteLock) this.f24899a.poll();     // Catch: Throwable -> L10
            monitor-exit(r3);     // Catch: Throwable -> L10
            if (r4 == null) goto L8;
            return r4;
        L8:
            return new WriteLock();
        L10:
            th = move-exception;
            throw th;
        }

        void b(WriteLock r4) {
            Queue r3 = this.f24899a;
            monitor-enter(r3);
        L7:
            th = move-exception;
            throw th;
        L5:
            if (this.f24899a.size() >= 10) goto L9;
            this.f24899a.offer(r4);     // Catch: Throwable -> L7
        L9:
            monitor-exit(r3);     // Catch: Throwable -> L7
        }
    }

    DiskCacheWriteLocker() {
        this.f24895a = new HashMap();
        this.f24896b = new WriteLockPool();
    }

    void a(String r3) {
        monitor-enter(this);
        WriteLock r4 = (WriteLock) this.f24895a.get(r3);     // Catch: Throwable -> L6
        if (r4 != null) goto L8;
        r4 = this.f24896b.a();     // Catch: Throwable -> L6
        this.f24895a.put(r3, r4);     // Catch: Throwable -> L6
    L8:
        r4.f24898b++;     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        r4.f24897a.lock();
        return;
    L6:
        th = move-exception;
        throw th;
    }

    void b(String r6) {
        monitor-enter(this);
        WriteLock r3 = (WriteLock) Preconditions.d(this.f24895a.get(r6));     // Catch: Throwable -> L10
        int r4 = r3.f24898b;     // Catch: Throwable -> L10
        if (r4 < 1) goto L18;
        int r5 = r4 - 1;     // Catch: Throwable -> L10
        r3.f24898b = r5;     // Catch: Throwable -> L10
        if (r5 != 0) goto L14;
        WriteLock r7 = (WriteLock) this.f24895a.remove(r6);     // Catch: Throwable -> L10
        if (r7.equals(r3) == false) goto L13;
        this.f24896b.b(r7);     // Catch: Throwable -> L10
        goto L14
    L13:
        throw new IllegalStateException("Removed the wrong lock, expected to remove: " + r3 + ", but actually removed: " + r7 + ", safeKey: " + r6);     // Catch: Throwable -> L10
    L14:
        monitor-exit(this);     // Catch: Throwable -> L10
        r3.f24897a.unlock();
        return;
    L18:
        throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + r6 + ", interestedThreads: " + r3.f24898b);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }
}
