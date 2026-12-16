package com.bumptech.glide.load.engine;

import androidx.annotation.VisibleForTesting;
import androidx.core.util.Pools;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.executor.GlideExecutor;
import com.bumptech.glide.request.ResourceCallback;
import com.bumptech.glide.util.Executors;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.pool.FactoryPools;
import com.bumptech.glide.util.pool.StateVerifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
class EngineJob<R> implements DecodeJob.Callback<R>, FactoryPools.Poolable {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final EngineResourceFactory f24745z = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ResourceCallbacksAndExecutors f24746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final StateVerifier f24747b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final EngineResource.ResourceListener f24748c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Pools.Pool f24749d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final EngineResourceFactory f24750e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final EngineJobListener f24751f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final GlideExecutor f24752g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final GlideExecutor f24753h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final GlideExecutor f24754i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final GlideExecutor f24755j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AtomicInteger f24756k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Key f24757l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f24758m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f24759n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f24760o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f24761p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Resource f24762q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    DataSource f24763r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f24764s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    GlideException f24765t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f24766u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    EngineResource f24767v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private DecodeJob f24768w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private volatile boolean f24769x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f24770y;

    private class CallLoadFailed implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ResourceCallback f24771a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ EngineJob f24772b;

        CallLoadFailed(EngineJob r3, ResourceCallback r4) {
            this.f24772b = r3;
            this.f24771a = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object r3 = this.f24771a.g();
            monitor-enter(r3);
            EngineJob r4 = this.f24772b;     // Catch: Throwable -> L15
            monitor-enter(r4);     // Catch: Throwable -> L15
        L9:
            th = move-exception;
            throw th;     // Catch: Throwable -> L15
        L7:
            if (this.f24772b.f24746a.d(this.f24771a) == false) goto L11;
            this.f24772b.f(this.f24771a);     // Catch: Throwable -> L9
        L11:
            this.f24772b.i();     // Catch: Throwable -> L9
            monitor-exit(r4);     // Catch: Throwable -> L9
            monitor-exit(r3);     // Catch: Throwable -> L15
            return;
        L15:
            th = move-exception;
            throw th;
        }
    }

    private class CallResourceReady implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ResourceCallback f24773a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ EngineJob f24774b;

        CallResourceReady(EngineJob r3, ResourceCallback r4) {
            this.f24774b = r3;
            this.f24773a = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object r3 = this.f24773a.g();
            monitor-enter(r3);
            EngineJob r4 = this.f24774b;     // Catch: Throwable -> L15
            monitor-enter(r4);     // Catch: Throwable -> L15
        L9:
            th = move-exception;
            throw th;     // Catch: Throwable -> L15
        L7:
            if (this.f24774b.f24746a.d(this.f24773a) == false) goto L11;
            this.f24774b.f24767v.b();     // Catch: Throwable -> L9
            this.f24774b.g(this.f24773a);     // Catch: Throwable -> L9
            this.f24774b.r(this.f24773a);     // Catch: Throwable -> L9
        L11:
            this.f24774b.i();     // Catch: Throwable -> L9
            monitor-exit(r4);     // Catch: Throwable -> L9
            monitor-exit(r3);     // Catch: Throwable -> L15
            return;
        L15:
            th = move-exception;
            throw th;
        }
    }

    @VisibleForTesting
    static class EngineResourceFactory {
        EngineResourceFactory() {
        }

        public EngineResource a(Resource r7, boolean r8, Key r9, EngineResource.ResourceListener r10) {
            return new EngineResource(r7, r8, true, r9, r10);
        }
    }

    static final class ResourceCallbackAndExecutor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ResourceCallback f24775a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Executor f24776b;

        ResourceCallbackAndExecutor(ResourceCallback r3, Executor r4) {
            this.f24775a = r3;
            this.f24776b = r4;
        }

        public boolean equals(Object r3) {
            if ((r3 instanceof ResourceCallbackAndExecutor) == true) goto L5;
            return false;
        L5:
            return this.f24775a.equals(((ResourceCallbackAndExecutor) r3).f24775a);
        }

        public int hashCode() {
            return this.f24775a.hashCode();
        }
    }

    static final class ResourceCallbacksAndExecutors implements Iterable<ResourceCallbackAndExecutor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f24777a;

        ResourceCallbacksAndExecutors() {
            this(new ArrayList(2));
        }

        private static ResourceCallbackAndExecutor f(ResourceCallback r3) {
            return new ResourceCallbackAndExecutor(r3, Executors.a());
        }

        void a(ResourceCallback r3, Executor r4) {
            this.f24777a.add(new ResourceCallbackAndExecutor(r3, r4));
        }

        void clear() {
            this.f24777a.clear();
        }

        boolean d(ResourceCallback r3) {
            return this.f24777a.contains(f(r3));
        }

        ResourceCallbacksAndExecutors e() {
            return new ResourceCallbacksAndExecutors(new ArrayList(this.f24777a));
        }

        void g(ResourceCallback r3) {
            this.f24777a.remove(f(r3));
        }

        boolean isEmpty() {
            return this.f24777a.isEmpty();
        }

        @Override // java.lang.Iterable
        public Iterator<ResourceCallbackAndExecutor> iterator() {
            return this.f24777a.iterator();
        }

        int size() {
            return this.f24777a.size();
        }

        ResourceCallbacksAndExecutors(List r3) {
            this.f24777a = r3;
        }
    }

    static {
        f24745z = new EngineResourceFactory();
    }

    EngineJob(GlideExecutor r10, GlideExecutor r11, GlideExecutor r12, GlideExecutor r13, EngineJobListener r14, EngineResource.ResourceListener r15, Pools.Pool r16) {
        this(r10, r11, r12, r13, r14, r15, r16, f24745z);
    }

    private GlideExecutor j() {
        if (this.f24759n == false) goto L7;
        return this.f24754i;
    L7:
        if (this.f24760o == false) goto L11;
        return this.f24755j;
    L11:
        return this.f24753h;
    }

    private boolean m() {
        if (this.f24766u == false) goto L5;
        return true;
    L5:
        if (this.f24764s == false) goto L7;
        return true;
    L7:
        if (this.f24769x == true) goto L14;
        return false;
    L14:
        return true;
    }

    private synchronized void q() {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.f24757l == null) goto L11;
        this.f24746a.clear();     // Catch: Throwable -> L8
        this.f24757l = null;     // Catch: Throwable -> L8
        this.f24767v = null;     // Catch: Throwable -> L8
        this.f24762q = null;     // Catch: Throwable -> L8
        this.f24766u = false;     // Catch: Throwable -> L8
        this.f24769x = false;     // Catch: Throwable -> L8
        this.f24764s = false;     // Catch: Throwable -> L8
        this.f24770y = false;     // Catch: Throwable -> L8
        this.f24768w.G(false);     // Catch: Throwable -> L8
        this.f24768w = null;     // Catch: Throwable -> L8
        this.f24765t = null;     // Catch: Throwable -> L8
        this.f24763r = null;     // Catch: Throwable -> L8
        this.f24749d.release(this);     // Catch: Throwable -> L8
        monitor-exit(this);
        return;
    L11:
        throw new IllegalArgumentException();     // Catch: Throwable -> L8
    }

    synchronized void a(ResourceCallback r3, Executor r4) {
        monitor-enter(this);
        this.f24747b.c();     // Catch: Throwable -> L6
        this.f24746a.a(r3, r4);     // Catch: Throwable -> L6
        if (this.f24764s == false) goto L9;
        k(1);     // Catch: Throwable -> L6
        r4.execute(new CallResourceReady(this, r3));     // Catch: Throwable -> L6
    L12:
        monitor-exit(this);
        return;
    L9:
        if (this.f24766u == false) goto L11;
        k(1);     // Catch: Throwable -> L6
        r4.execute(new CallLoadFailed(this, r3));     // Catch: Throwable -> L6
        goto L12
    L11:
        Preconditions.a(!this.f24769x, "Cannot add callbacks to a cancelled EngineJob");     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.bumptech.glide.load.engine.DecodeJob.Callback
    public void b(GlideException r3) {
        monitor-enter(this);
        this.f24765t = r3;     // Catch: Throwable -> L7
        monitor-exit(this);     // Catch: Throwable -> L7
        n();
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.bumptech.glide.load.engine.DecodeJob.Callback
    public void c(Resource r3, DataSource r4, boolean r5) {
        monitor-enter(this);
        this.f24762q = r3;     // Catch: Throwable -> L7
        this.f24763r = r4;     // Catch: Throwable -> L7
        this.f24770y = r5;     // Catch: Throwable -> L7
        monitor-exit(this);     // Catch: Throwable -> L7
        o();
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.bumptech.glide.load.engine.DecodeJob.Callback
    public void d(DecodeJob r3) {
        j().execute(r3);
    }

    @Override // com.bumptech.glide.util.pool.FactoryPools.Poolable
    public StateVerifier e() {
        return this.f24747b;
    }

    void f(ResourceCallback r3) {
        r3.b(this.f24765t);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        throw new CallbackException(th);
    }

    void g(ResourceCallback r4) {
        r4.c(this.f24767v, this.f24763r, this.f24770y);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        throw new CallbackException(th);
    }

    void h() {
        if (m() == false) goto L5;
        return;
    L5:
        this.f24769x = true;
        this.f24768w.h();
        this.f24751f.b(this, this.f24757l);
    }

    void i() {
        monitor-enter(this);
        this.f24747b.c();     // Catch: Throwable -> L10
        Preconditions.a(m(), "Not yet complete!");     // Catch: Throwable -> L10
        int r3 = this.f24756k.decrementAndGet();     // Catch: Throwable -> L10
        if (r3 < 0) goto L6;
        boolean r4 = true;
    L7:
        Preconditions.a(r4, "Can't decrement below 0");     // Catch: Throwable -> L10
        if (r3 != 0) goto L12;
        EngineResource r5 = this.f24767v;     // Catch: Throwable -> L10
        q();     // Catch: Throwable -> L10
    L13:
        monitor-exit(this);     // Catch: Throwable -> L10
        if (r5 == null) goto L21;
        r5.e();
        return;
    L21:
        return;
    L12:
        r5 = null;
        goto L13
    L6:
        r4 = false;
    L10:
        th = move-exception;
        throw th;
    }

    synchronized void k(int r3) {
        monitor-enter(this);
        Preconditions.a(m(), "Not yet complete!");     // Catch: Throwable -> L9
        if (this.f24756k.getAndAdd(r3) != 0) goto L11;
        EngineResource r4 = this.f24767v;     // Catch: Throwable -> L9
        if (r4 == null) goto L11;
        r4.b();     // Catch: Throwable -> L9
    L11:
        monitor-exit(this);
        return;
    L9:
        th = move-exception;
        throw th;
    }

    synchronized EngineJob l(Key r3, boolean r4, boolean r5, boolean r6, boolean r7) {
        monitor-enter(this);
        this.f24757l = r3;     // Catch: Throwable -> L6
        this.f24758m = r4;     // Catch: Throwable -> L6
        this.f24759n = r5;     // Catch: Throwable -> L6
        this.f24760o = r6;     // Catch: Throwable -> L6
        this.f24761p = r7;     // Catch: Throwable -> L6
        monitor-exit(this);
        return this;
    L6:
        th = move-exception;
        throw th;
    }

    void n() {
        monitor-enter(this);
        this.f24747b.c();     // Catch: Throwable -> L8
        if (this.f24769x == false) goto L11;
        q();     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        return;
    L11:
        if (this.f24746a.isEmpty() == true) goto L25;
        if (this.f24766u == true) goto L23;
        this.f24766u = true;     // Catch: Throwable -> L8
        Key r3 = this.f24757l;     // Catch: Throwable -> L8
        ResourceCallbacksAndExecutors r4 = this.f24746a.e();     // Catch: Throwable -> L8
        k(r4.size() + 1);     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        this.f24751f.a(this, r3, null);
        Iterator<ResourceCallbackAndExecutor> r5 = r4.iterator();
    L18:
        if (r5.hasNext() == false) goto L20;
        ResourceCallbackAndExecutor r6 = r5.next();
        r6.f24776b.execute(new CallLoadFailed(this, r6.f24775a));
        goto L18
    L20:
        i();
        return;
    L23:
        throw new IllegalStateException("Already failed once");     // Catch: Throwable -> L8
    L25:
        throw new IllegalStateException("Received an exception without any callbacks to notify");     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        throw th;
    }

    void o() {
        monitor-enter(this);
        this.f24747b.c();     // Catch: Throwable -> L8
        if (this.f24769x == false) goto L11;
        this.f24762q.recycle();     // Catch: Throwable -> L8
        q();     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        return;
    L11:
        if (this.f24746a.isEmpty() == true) goto L25;
        if (this.f24764s == true) goto L23;
        this.f24767v = this.f24750e.a(this.f24762q, this.f24758m, this.f24757l, this.f24748c);     // Catch: Throwable -> L8
        this.f24764s = true;     // Catch: Throwable -> L8
        ResourceCallbacksAndExecutors r3 = this.f24746a.e();     // Catch: Throwable -> L8
        k(r3.size() + 1);     // Catch: Throwable -> L8
        Key r4 = this.f24757l;     // Catch: Throwable -> L8
        EngineResource r5 = this.f24767v;     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        this.f24751f.a(this, r4, r5);
        Iterator<ResourceCallbackAndExecutor> r6 = r3.iterator();
    L18:
        if (r6.hasNext() == false) goto L20;
        ResourceCallbackAndExecutor r7 = r6.next();
        r7.f24776b.execute(new CallResourceReady(this, r7.f24775a));
        goto L18
    L20:
        i();
        return;
    L23:
        throw new IllegalStateException("Already have resource");     // Catch: Throwable -> L8
    L25:
        throw new IllegalStateException("Received a resource without any callbacks to notify");     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        throw th;
    }

    boolean p() {
        return this.f24761p;
    }

    synchronized void r(ResourceCallback r3) {
        monitor-enter(this);
        this.f24747b.c();     // Catch: Throwable -> L10
        this.f24746a.g(r3);     // Catch: Throwable -> L10
        if (this.f24746a.isEmpty() == false) goto L15;
        h();     // Catch: Throwable -> L10
        if (this.f24764s == true) goto L13;
        if (this.f24766u == false) goto L15;
    L13:
        if (this.f24756k.get() != 0) goto L15;
        q();     // Catch: Throwable -> L10
    L15:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public synchronized void s(DecodeJob r3) {
        monitor-enter(this);
        this.f24768w = r3;     // Catch: Throwable -> L6
        if (r3.O() == false) goto L8;
        GlideExecutor r4 = this.f24752g;     // Catch: Throwable -> L6
    L9:
        r4.execute(r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L8:
        r4 = j();     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        throw th;
    }

    EngineJob(GlideExecutor r3, GlideExecutor r4, GlideExecutor r5, GlideExecutor r6, EngineJobListener r7, EngineResource.ResourceListener r8, Pools.Pool r9, EngineResourceFactory r10) {
        this.f24746a = new ResourceCallbacksAndExecutors();
        this.f24747b = StateVerifier.a();
        this.f24756k = new AtomicInteger();
        this.f24752g = r3;
        this.f24753h = r4;
        this.f24754i = r5;
        this.f24755j = r6;
        this.f24751f = r7;
        this.f24748c = r8;
        this.f24749d = r9;
        this.f24750e = r10;
    }
}
