package io.ktor.utils.io.pool;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00028\u0000H$¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0000H$¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00028\u0000¢\u0006\u0004\b\f\u0010\u0007J\u0015\u0010\r\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0000¢\u0006\u0004\b\r\u0010\u000bJ\r\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u0005¨\u0006\u000f"}, d2 = {"Lio/ktor/utils/io/pool/SingleInstancePool;", "", "T", "Lio/ktor/utils/io/pool/ObjectPool;", "<init>", "()V", "d", "()Ljava/lang/Object;", "instance", "", "a", "(Ljava/lang/Object;)V", "H0", "Z", "dispose", "ktor-io"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class SingleInstancePool<T> implements ObjectPool<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f85015a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f85016b = null;

    @NotNull
    private volatile /* synthetic */ int borrowed;

    @NotNull
    private volatile /* synthetic */ int disposed;

    @NotNull
    private volatile /* synthetic */ Object instance;

    static {
        f85015a = AtomicIntegerFieldUpdater.newUpdater(SingleInstancePool.class, "borrowed");
        f85016b = AtomicIntegerFieldUpdater.newUpdater(SingleInstancePool.class, "disposed");
    }

    public SingleInstancePool() {
        this.borrowed = 0;
        this.disposed = 0;
        this.instance = null;
    }

    @Override // io.ktor.utils.io.pool.ObjectPool
    public final Object H0() {
    L2:
        int r3 = this.borrowed;
        if (r3 != 0) goto L10;
        if (f85015a.compareAndSet(this, r3, 1) == false) goto L2;
        Object r4 = d();
        this.instance = r4;
        return r4;
    L10:
        throw new IllegalStateException("Instance is already consumed");
    }

    @Override // io.ktor.utils.io.pool.ObjectPool
    public final void Z(Object r4) {
        Intrinsics.h(r4, "instance");
        if (this.instance != r4) goto L5;
        this.instance = null;
        if (f85016b.compareAndSet(this, 0, 1) == false) goto L17;
        a(r4);
        return;
    L17:
        throw new IllegalStateException("An instance is already disposed");
    L5:
        if (this.instance != null) goto L11;
        if (this.borrowed == 0) goto L11;
        throw new IllegalStateException("Already recycled or an irrelevant instance tried to be recycled");
    L11:
        throw new IllegalStateException("Unable to recycle irrelevant instance");
    }

    protected abstract void a(Object r3);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        ObjectPool.DefaultImpls.a(this);
    }

    protected abstract Object d();

    @Override // io.ktor.utils.io.pool.ObjectPool
    public final void dispose() {
        if (f85016b.compareAndSet(this, 0, 1) == false) goto L9;
        Object r3 = this.instance;
        if (r3 == null) goto L10;
        this.instance = null;
        a(r3);
        return;
    L10:
        return;
    }
}
