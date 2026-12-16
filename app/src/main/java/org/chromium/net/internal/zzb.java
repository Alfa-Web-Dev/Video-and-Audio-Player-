package org.chromium.net.internal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes7.dex */
final class zzb implements zze {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReentrantReadWriteLock f98588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f98589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicInteger f98590c;

    zzb() {
        this.f98588a = new ReentrantReadWriteLock(false);
        this.f98589b = new HashMap();
        this.f98590c = new AtomicInteger();
        new ArrayList();
    }

    private final void d(int r9, String r10, int r11, int r12, int r13, int r14) {
        ReentrantReadWriteLock r3 = this.f98588a;
        r3.readLock().lock();
        Map r7 = this.f98589b;     // Catch: Throwable -> L28
        zza r4 = (zza) r7.get(r10);     // Catch: Throwable -> L28
        if (r4 != null) goto L25;
        r3.readLock().unlock();
        r3.writeLock().lock();
        zza r5 = (zza) r7.get(r10);     // Catch: Throwable -> L11
        if (r5 == null) goto L9;
        zza r6 = r5;
    L17:
        if (r6.a(r9, r10, r11, r12, r13, r14) == true) goto L19;
        this.f98590c.incrementAndGet();     // Catch: Throwable -> L11
    L19:
        this.f98588a.writeLock().unlock();
        return;
    L9:
        if (r7.size() < 256) goto L13;
        this.f98590c.incrementAndGet();     // Catch: Throwable -> L11
        goto L19
    L13:
        r6 = new zza(r9, r10, r12, r13, r14);     // Catch: Throwable -> L11
        r7.put(r10, r6);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        this.f98588a.writeLock().unlock();
        throw th;
    L25:
        if (r4.a(r9, r10, r11, r12, r13, r14) == true) goto L30;
        this.f98590c.incrementAndGet();     // Catch: Throwable -> L28
    L30:
        this.f98588a.readLock().unlock();
        return;
    L28:
        th = move-exception;
        this.f98588a.readLock().unlock();
        throw th;
    }

    @Override // org.chromium.net.internal.zze
    public final void a(String r8, int r9, int r10, int r11, int r12) {
        d(2, "Net.ProxyChangeListener.RegistrationTime", r9, r10, r11, 50);
    }

    @Override // org.chromium.net.internal.zze
    public final void b(String r8, int r9, int r10, int r11, int r12) {
        d(3, r8, r9, 1, r11, r12);
    }

    @Override // org.chromium.net.internal.zze
    public final void c(String r8, boolean r9) {
        d(1, r8, r9 ? 1 : 0, 0, 0, 0);
    }
}
