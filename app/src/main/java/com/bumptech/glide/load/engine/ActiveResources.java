package com.bumptech.glide.load.engine;

import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.util.Preconditions;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes2.dex */
final class ActiveResources {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f24616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f24617b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Map f24618c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ReferenceQueue f24619d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private EngineResource.ResourceListener f24620e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile boolean f24621f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile DequeuedResourceCallback f24622g;

    @VisibleForTesting
    interface DequeuedResourceCallback {
        void a();
    }

    @VisibleForTesting
    static final class ResourceWeakReference extends WeakReference<EngineResource<?>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Key f24626a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final boolean f24627b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Resource f24628c;

        ResourceWeakReference(Key r3, EngineResource r4, ReferenceQueue r5, boolean r6) {
            super(r4, r5);
            this.f24626a = (Key) Preconditions.d(r3);
            if (r4.d() == false) goto L6;
            if (r6 == false) goto L6;
            Resource r7 = (Resource) Preconditions.d(r4.c());
        L7:
            this.f24628c = r7;
            this.f24627b = r4.d();
            return;
        L6:
            r7 = null;
            goto L7
        }

        void a() {
            this.f24628c = null;
            clear();
        }
    }

    ActiveResources(boolean r3) {
        this(r3, Executors.newSingleThreadExecutor(new AnonymousClass1()));
    }

    synchronized void a(Key r4, EngineResource r5) {
        monitor-enter(this);
        ResourceWeakReference r3 = new ResourceWeakReference(r4, r5, this.f24619d, this.f24616a);     // Catch: Throwable -> L7
        ResourceWeakReference r6 = (ResourceWeakReference) this.f24618c.put(r4, r3);     // Catch: Throwable -> L7
        if (r6 == null) goto L9;
        r6.a();     // Catch: Throwable -> L7
    L9:
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    void b() {
    L3:
        if (this.f24621f == true) goto L9;
        c((ResourceWeakReference) this.f24619d.remove());     // Catch: InterruptedException -> L8
        DequeuedResourceCallback r3 = this.f24622g;     // Catch: InterruptedException -> L8
        if (r3 == null) goto L3;
        r3.a();     // Catch: InterruptedException -> L8
    L8:
        Thread.currentThread().interrupt();
        goto L3
    }

    void c(ResourceWeakReference r8) {
        monitor-enter(this);
        this.f24618c.remove(r8.f24626a);     // Catch: Throwable -> L11
        if (r8.f24627b == false) goto L13;
        Resource r3 = r8.f24628c;     // Catch: Throwable -> L11
        if (r3 == null) goto L13;
        monitor-exit(this);     // Catch: Throwable -> L11
        EngineResource r4 = new EngineResource(r3, true, false, r8.f24626a, this.f24620e);
        this.f24620e.c(r8.f24626a, r4);
        return;
    L13:
        monitor-exit(this);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;
    }

    synchronized void d(Key r3) {
        monitor-enter(this);
        ResourceWeakReference r4 = (ResourceWeakReference) this.f24618c.remove(r3);     // Catch: Throwable -> L7
        if (r4 == null) goto L9;
        r4.a();     // Catch: Throwable -> L7
    L9:
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    synchronized EngineResource e(Key r3) {
        monitor-enter(this);
        ResourceWeakReference r4 = (ResourceWeakReference) this.f24618c.get(r3);     // Catch: Throwable -> L12
        if (r4 != null) goto L8;
        monitor-exit(this);
        return null;
    L8:
        EngineResource<?> r5 = r4.get();     // Catch: Throwable -> L12
        if (r5 != null) goto L14;
        c(r4);     // Catch: Throwable -> L12
    L14:
        monitor-exit(this);
        return r5;
    L12:
        th = move-exception;
        throw th;
    }

    void f(EngineResource.ResourceListener r3) {
        monitor-enter(r3);
        monitor-enter(this);     // Catch: Throwable -> L8
        this.f24620e = r3;     // Catch: Throwable -> L10
        monitor-exit(this);     // Catch: Throwable -> L10
        monitor-exit(r3);     // Catch: Throwable -> L8
        return;
    L10:
        th = move-exception;
        throw th;     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        throw th;
    }

    ActiveResources(boolean r3, Executor r4) {
        this.f24618c = new HashMap();
        this.f24619d = new ReferenceQueue();
        this.f24616a = r3;
        this.f24617b = r4;
        r4.execute(new AnonymousClass2(this));
    }
}
