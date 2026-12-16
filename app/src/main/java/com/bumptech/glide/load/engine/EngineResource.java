package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.Key;
import com.bumptech.glide.util.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
class EngineResource<Z> implements Resource<Z> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f24787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f24788b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Resource f24789c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ResourceListener f24790d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Key f24791e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f24792f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f24793g;

    interface ResourceListener {
        void c(Key r3, EngineResource r4);
    }

    EngineResource(Resource r3, boolean r4, boolean r5, Key r6, ResourceListener r7) {
        this.f24789c = (Resource) Preconditions.d(r3);
        this.f24787a = r4;
        this.f24788b = r5;
        this.f24791e = r6;
        this.f24790d = (ResourceListener) Preconditions.d(r7);
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public Class a() {
        return this.f24789c.a();
    }

    synchronized void b() {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.f24793g == true) goto L11;
        this.f24792f++;     // Catch: Throwable -> L8
        monitor-exit(this);
        return;
    L11:
        throw new IllegalStateException("Cannot acquire a recycled resource");     // Catch: Throwable -> L8
    }

    Resource c() {
        return this.f24789c;
    }

    boolean d() {
        return this.f24787a;
    }

    void e() {
        monitor-enter(this);
        int r3 = this.f24792f;     // Catch: Throwable -> L13
        if (r3 <= 0) goto L16;
        boolean r4 = true;
        int r5 = r3 - 1;     // Catch: Throwable -> L13
        this.f24792f = r5;     // Catch: Throwable -> L13
        if (r5 == 0) goto L9;
        r4 = false;
    L9:
        monitor-exit(this);     // Catch: Throwable -> L13
        if (r4 == false) goto L20;
        this.f24790d.c(this.f24791e, this);
        return;
    L20:
        return;
    L16:
        throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        throw th;
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public Object get() {
        return this.f24789c.get();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public int getSize() {
        return this.f24789c.getSize();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public synchronized void recycle() {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.f24792f > 0) goto L18;
        if (this.f24793g == true) goto L16;
        this.f24793g = true;     // Catch: Throwable -> L11
        if (this.f24788b == false) goto L13;
        this.f24789c.recycle();     // Catch: Throwable -> L11
    L13:
        monitor-exit(this);
        return;
    L16:
        throw new IllegalStateException("Cannot recycle a resource that has already been recycled");     // Catch: Throwable -> L11
    L18:
        throw new IllegalStateException("Cannot recycle a resource while it is still acquired");     // Catch: Throwable -> L11
    }

    public synchronized String toString() {
        monitor-enter(this);
        String r3 = "EngineResource{isMemoryCacheable=" + this.f24787a + ", listener=" + this.f24790d + ", key=" + this.f24791e + ", acquired=" + this.f24792f + ", isRecycled=" + this.f24793g + ", resource=" + this.f24789c + '}';     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }
}
