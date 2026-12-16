package com.bumptech.glide.load.engine;

import androidx.core.util.Pools;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.pool.FactoryPools;
import com.bumptech.glide.util.pool.StateVerifier;

/* JADX INFO: loaded from: classes2.dex */
final class LockedResource<Z> implements Resource<Z>, FactoryPools.Poolable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Pools.Pool f24809e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final StateVerifier f24810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Resource f24811b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f24812c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f24813d;

    static {
        f24809e = FactoryPools.d(20, new AnonymousClass1());
    }

    LockedResource() {
        this.f24810a = StateVerifier.a();
    }

    private void b(Resource r3) {
        this.f24813d = false;
        this.f24812c = true;
        this.f24811b = r3;
    }

    static LockedResource c(Resource r3) {
        LockedResource r4 = (LockedResource) Preconditions.d((LockedResource) f24809e.acquire());
        r4.b(r3);
        return r4;
    }

    private void d() {
        this.f24811b = null;
        f24809e.release(this);
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public Class a() {
        return this.f24811b.a();
    }

    @Override // com.bumptech.glide.util.pool.FactoryPools.Poolable
    public StateVerifier e() {
        return this.f24810a;
    }

    synchronized void f() {
        monitor-enter(this);
        this.f24810a.c();     // Catch: Throwable -> L9
        if (this.f24812c == false) goto L14;
        this.f24812c = false;     // Catch: Throwable -> L9
        if (this.f24813d == false) goto L11;
        recycle();     // Catch: Throwable -> L9
    L11:
        monitor-exit(this);
        return;
    L14:
        throw new IllegalStateException("Already unlocked");     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public Object get() {
        return this.f24811b.get();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public int getSize() {
        return this.f24811b.getSize();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public synchronized void recycle() {
        monitor-enter(this);
        this.f24810a.c();     // Catch: Throwable -> L7
        this.f24813d = true;     // Catch: Throwable -> L7
        if (this.f24812c == true) goto L9;
        this.f24811b.recycle();     // Catch: Throwable -> L7
        d();     // Catch: Throwable -> L7
    L9:
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
