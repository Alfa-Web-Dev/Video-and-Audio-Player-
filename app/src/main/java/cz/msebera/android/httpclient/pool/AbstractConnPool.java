package cz.msebera.android.httpclient.pool;

import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.concurrent.FutureCallback;
import cz.msebera.android.httpclient.pool.PoolEntry;
import cz.msebera.android.httpclient.util.Args;
import cz.msebera.android.httpclient.util.Asserts;
import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.SAFE_CONDITIONAL)
public abstract class AbstractConnPool<T, C, E extends PoolEntry<T, C>> implements ConnPool<T, E>, ConnPoolControl<T> {
    private final LinkedList<E> available;
    private final Condition condition;
    private final ConnFactory<T, C> connFactory;
    private volatile int defaultMaxPerRoute;
    private volatile boolean isShutDown;
    private final Set<E> leased;
    private final Lock lock;
    private final Map<T, Integer> maxPerRoute;
    private volatile int maxTotal;
    private final LinkedList<Future<E>> pending;
    private final Map<T, RouteSpecificPool<T, C, E>> routeToPool;
    private volatile int validateAfterInactivity;

    public AbstractConnPool(ConnFactory<T, C> r3, int r4, int r5) {
        this.connFactory = (ConnFactory) Args.notNull(r3, "Connection factory");
        this.defaultMaxPerRoute = Args.positive(r4, "Max per route value");
        this.maxTotal = Args.positive(r5, "Max total value");
        ReentrantLock r6 = new ReentrantLock();
        this.lock = r6;
        this.condition = r6.newCondition();
        this.routeToPool = new HashMap();
        this.leased = new HashSet();
        this.available = new LinkedList();
        this.pending = new LinkedList();
        this.maxPerRoute = new HashMap();
    }

    static /* synthetic */ Lock access$000(AbstractConnPool r3) {
        return r3.lock;
    }

    static /* synthetic */ Condition access$100(AbstractConnPool r3) {
        return r3.condition;
    }

    static /* synthetic */ PoolEntry access$200(AbstractConnPool r3, Object r4, Object r5, long r6, TimeUnit r7, Future r8) throws IOException, InterruptedException, TimeoutException {
        return r3.getPoolEntryBlocking(r4, r5, r6, r7, r8);
    }

    static /* synthetic */ int access$300(AbstractConnPool r3) {
        return r3.validateAfterInactivity;
    }

    private int getMax(T r3) {
        Integer r4 = this.maxPerRoute.get(r3);
        if (r4 == null) goto L7;
        return r4.intValue();
    L7:
        return this.defaultMaxPerRoute;
    }

    private RouteSpecificPool<T, C, E> getPool(final T r3) {
        RouteSpecificPool<T, C, E> r4 = this.routeToPool.get(r3);
        if (r4 != null) goto L6;
        RouteSpecificPool<T, C, E> r5 = (RouteSpecificPool<T, C, E>) new AnonymousClass1(this, r3, r3);
        this.routeToPool.put(r3, r5);
        return r5;
    L6:
        return r4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private E getPoolEntryBlocking(T r7, Object r8, long r9, TimeUnit r11, Future<E> r12) throws IOException, InterruptedException, TimeoutException {
        if (r9 <= 0) goto L5;
        Date r3 = new Date(System.currentTimeMillis() + r11.toMillis(r9));
    L6:
        this.lock.lock();
        RouteSpecificPool r10 = getPool(r7);     // Catch: Throwable -> L15
    L8:
        boolean r13 = true;
        Asserts.check(!this.isShutDown, "Connection pool shut down");     // Catch: Throwable -> L15
    L9:
        E r14 = (E) r10.getFree(r8);
        if (r14 == null) goto L20;
        if (r14.isExpired(System.currentTimeMillis()) == false) goto L18;
        r14.close();     // Catch: Throwable -> L15
    L18:
        if (r14.isClosed() == false) goto L20;
        this.available.remove(r14);     // Catch: Throwable -> L15
        r10.free(r14, false);     // Catch: Throwable -> L15
    L20:
        if (r14 != null) goto L21;
        int r15 = getMax(r7);     // Catch: Throwable -> L15
        int r4 = Math.max(0, (r10.getAllocatedCount() + 1) - r15);     // Catch: Throwable -> L15
        if (r4 <= 0) goto L33;
        int r5 = 0;
    L27:
        if (r5 >= r4) goto L33;
        PoolEntry r6 = r10.getLastUsed();     // Catch: Throwable -> L15
        if (r6 == null) goto L33;
        r6.close();     // Catch: Throwable -> L15
        this.available.remove(r6);     // Catch: Throwable -> L15
        r10.remove(r6);     // Catch: Throwable -> L15
        r5 = r5 + 1;     // Catch: Throwable -> L15
    L33:
        if (r10.getAllocatedCount() >= r15) goto L71;
        int r16 = Math.max(this.maxTotal - this.leased.size(), 0);     // Catch: Throwable -> L15
        if (r16 <= 0) goto L71;
        if (this.available.size() > (r16 - 1)) goto L39;
    L41:
        E r17 = (E) r10.add(this.connFactory.create(r7));
        this.leased.add(r17);     // Catch: Throwable -> L15
        this.lock.unlock();
        return r17;
    L39:
        if (this.available.isEmpty() == true) goto L41;
        E r18 = this.available.removeLast();     // Catch: Throwable -> L15
        r18.close();     // Catch: Throwable -> L15
        getPool(r18.getRoute()).remove(r18);     // Catch: Throwable -> L15
    L71:
    L50:
        th = move-exception;
        r10.unqueue(r12);     // Catch: Throwable -> L15
        this.pending.remove(r12);     // Catch: Throwable -> L15
        throw th;     // Catch: Throwable -> L15
    L46:
        if (r12.isCancelled() == true) goto L66;
        r10.queue(r12);     // Catch: Throwable -> L50
        this.pending.add(r12);     // Catch: Throwable -> L50
        if (r3 == null) goto L52;
        r13 = this.condition.awaitUntil(r3);     // Catch: Throwable -> L50
    L54:
        if (r12.isCancelled() == true) goto L64;
        r10.unqueue(r12);     // Catch: Throwable -> L15
        this.pending.remove(r12);     // Catch: Throwable -> L15
        if (r13 == true) goto L8;
        if (r3 == null) goto L8;
        if (r3.getTime() > System.currentTimeMillis()) goto L8;
        throw new TimeoutException("Timeout waiting for connection");     // Catch: Throwable -> L15
    L64:
        throw new InterruptedException("Operation interrupted");     // Catch: Throwable -> L50
    L52:
        this.condition.await();     // Catch: Throwable -> L50
        goto L54
    L66:
        throw new InterruptedException("Operation interrupted");     // Catch: Throwable -> L50
    L21:
        this.available.remove(r14);     // Catch: Throwable -> L15
        this.leased.add(r14);     // Catch: Throwable -> L15
        onReuse(r14);     // Catch: Throwable -> L15
        this.lock.unlock();
        return r14;
    L15:
        th = move-exception;
        this.lock.unlock();
        throw th;
    L5:
        r3 = null;
        goto L6
    }

    private void purgePoolMap() {
        Iterator<Map.Entry<T, RouteSpecificPool<T, C, E>>> r3 = this.routeToPool.entrySet().iterator();
    L4:
        if (r3.hasNext() == false) goto L8;
        RouteSpecificPool<T, C, E> r4 = r3.next().getValue();
        if ((r4.getPendingCount() + r4.getAllocatedCount()) != 0) goto L4;
        r3.remove();
        goto L4
    }

    public void closeExpired() {
        final long r3 = System.currentTimeMillis();
        enumAvailable(new AnonymousClass4(this, r3));
    }

    public void closeIdle(long r3, TimeUnit r5) {
        Args.notNull(r5, "Time unit");
        long r4 = r5.toMillis(r3);
        if (r4 >= 0) goto L5;
        r4 = 0;
    L5:
        final long r6 = System.currentTimeMillis() - r4;
        enumAvailable(new AnonymousClass3(this, r6));
    }

    protected abstract E createEntry(T r3, C r4);

    protected void enumAvailable(PoolEntryCallback<T, C> r4) {
        this.lock.lock();
        Iterator<E> r3 = this.available.iterator();     // Catch: Throwable -> L9
    L5:
        if (r3.hasNext() == false) goto L11;
        E r5 = r3.next();     // Catch: Throwable -> L9
        r4.process(r5);     // Catch: Throwable -> L9
        if (r5.isClosed() == false) goto L5;
        getPool(r5.getRoute()).remove(r5);     // Catch: Throwable -> L9
        r3.remove();     // Catch: Throwable -> L9
        goto L5
    L11:
        purgePoolMap();     // Catch: Throwable -> L9
        this.lock.unlock();
        return;
    L9:
        th = move-exception;
        this.lock.unlock();
        throw th;
    }

    protected void enumLeased(PoolEntryCallback<T, C> r3) {
        this.lock.lock();
        Iterator<E> r4 = this.leased.iterator();     // Catch: Throwable -> L8
    L5:
        if (r4.hasNext() == false) goto L10;
        r3.process(r4.next());     // Catch: Throwable -> L8
        goto L5
    L10:
        this.lock.unlock();
        return;
    L8:
        th = move-exception;
        this.lock.unlock();
        throw th;
    }

    @Override // cz.msebera.android.httpclient.pool.ConnPoolControl
    public int getDefaultMaxPerRoute() {
        this.lock.lock();
        int r3 = this.defaultMaxPerRoute;     // Catch: Throwable -> L6
        this.lock.unlock();
        return r3;
    L6:
        th = move-exception;
        this.lock.unlock();
        throw th;
    }

    @Override // cz.msebera.android.httpclient.pool.ConnPoolControl
    public int getMaxPerRoute(T r3) {
        Args.notNull(r3, "Route");
        this.lock.lock();
        int r4 = getMax(r3);     // Catch: Throwable -> L6
        this.lock.unlock();
        return r4;
    L6:
        th = move-exception;
        this.lock.unlock();
        throw th;
    }

    @Override // cz.msebera.android.httpclient.pool.ConnPoolControl
    public int getMaxTotal() {
        this.lock.lock();
        int r3 = this.maxTotal;     // Catch: Throwable -> L6
        this.lock.unlock();
        return r3;
    L6:
        th = move-exception;
        this.lock.unlock();
        throw th;
    }

    public Set<T> getRoutes() {
        this.lock.lock();
        HashSet r3 = new HashSet(this.routeToPool.keySet());     // Catch: Throwable -> L6
        this.lock.unlock();
        return r3;
    L6:
        th = move-exception;
        this.lock.unlock();
        throw th;
    }

    @Override // cz.msebera.android.httpclient.pool.ConnPoolControl
    public PoolStats getStats(T r5) {
        Args.notNull(r5, "Route");
        this.lock.lock();
        RouteSpecificPool<T, C, E> r3 = getPool(r5);     // Catch: Throwable -> L6
        PoolStats r4 = new PoolStats(r3.getLeasedCount(), r3.getPendingCount(), r3.getAvailableCount(), getMax(r5));     // Catch: Throwable -> L6
        this.lock.unlock();
        return r4;
    L6:
        th = move-exception;
        this.lock.unlock();
        throw th;
    }

    @Override // cz.msebera.android.httpclient.pool.ConnPoolControl
    public PoolStats getTotalStats() {
        this.lock.lock();
        PoolStats r3 = new PoolStats(this.leased.size(), this.pending.size(), this.available.size(), this.maxTotal);     // Catch: Throwable -> L6
        this.lock.unlock();
        return r3;
    L6:
        th = move-exception;
        this.lock.unlock();
        throw th;
    }

    public int getValidateAfterInactivity() {
        return this.validateAfterInactivity;
    }

    public boolean isShutdown() {
        return this.isShutDown;
    }

    @Override // cz.msebera.android.httpclient.pool.ConnPool
    public Future<E> lease(final T r3, final Object r4, final FutureCallback<E> r5) {
        Args.notNull(r3, "Route");
        Asserts.check(!this.isShutDown, "Connection pool shut down");
        return (Future<E>) new AnonymousClass2(this, r5, r3, r4);
    }

    protected void onLease(E r3) {
    }

    protected void onRelease(E r3) {
    }

    protected void onReuse(E r3) {
    }

    @Override // cz.msebera.android.httpclient.pool.ConnPool
    public /* bridge */ /* synthetic */ void release(Object r3, boolean r4) {
        release((PoolEntry) r3, r4);
    }

    @Override // cz.msebera.android.httpclient.pool.ConnPoolControl
    public void setDefaultMaxPerRoute(int r3) {
        Args.positive(r3, "Max per route value");
        this.lock.lock();
        this.defaultMaxPerRoute = r3;     // Catch: Throwable -> L6
        this.lock.unlock();
        return;
    L6:
        th = move-exception;
        this.lock.unlock();
        throw th;
    }

    @Override // cz.msebera.android.httpclient.pool.ConnPoolControl
    public void setMaxPerRoute(T r3, int r4) {
        Args.notNull(r3, "Route");
        this.lock.lock();
        if (r4 <= (-1)) goto L7;
        this.maxPerRoute.put(r3, Integer.valueOf(r4));     // Catch: Throwable -> L5
    L8:
        this.lock.unlock();
        return;
    L7:
        this.maxPerRoute.remove(r3);     // Catch: Throwable -> L5
    L5:
        th = move-exception;
        this.lock.unlock();
        throw th;
    }

    @Override // cz.msebera.android.httpclient.pool.ConnPoolControl
    public void setMaxTotal(int r3) {
        Args.positive(r3, "Max value");
        this.lock.lock();
        this.maxTotal = r3;     // Catch: Throwable -> L6
        this.lock.unlock();
        return;
    L6:
        th = move-exception;
        this.lock.unlock();
        throw th;
    }

    public void setValidateAfterInactivity(int r3) {
        this.validateAfterInactivity = r3;
    }

    public void shutdown() throws IOException {
        if (this.isShutDown == false) goto L5;
        return;
    L5:
        this.isShutDown = true;
        this.lock.lock();
        Iterator<E> r3 = this.available.iterator();     // Catch: Throwable -> L10
    L8:
        if (r3.hasNext() == false) goto L12;
        r3.next().close();     // Catch: Throwable -> L10
        goto L8
    L12:
        Iterator<E> r4 = this.leased.iterator();     // Catch: Throwable -> L10
    L14:
        if (r4.hasNext() == false) goto L16;
        r4.next().close();     // Catch: Throwable -> L10
        goto L14
    L16:
        Iterator<RouteSpecificPool<T, C, E>> r5 = this.routeToPool.values().iterator();     // Catch: Throwable -> L10
    L18:
        if (r5.hasNext() == false) goto L20;
        r5.next().shutdown();     // Catch: Throwable -> L10
        goto L18
    L20:
        this.routeToPool.clear();     // Catch: Throwable -> L10
        this.leased.clear();     // Catch: Throwable -> L10
        this.available.clear();     // Catch: Throwable -> L10
        this.lock.unlock();
        return;
    L10:
        th = move-exception;
        this.lock.unlock();
        throw th;
    }

    public String toString() {
        this.lock.lock();
        String r3 = "[leased: " + this.leased + "][available: " + this.available + "][pending: " + this.pending + "]";     // Catch: Throwable -> L6
        this.lock.unlock();
        return r3;
    L6:
        th = move-exception;
        this.lock.unlock();
        throw th;
    }

    protected boolean validate(E r3) {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void release(E r3, boolean r4) {
        this.lock.lock();
    L10:
        th = move-exception;
        this.lock.unlock();
        throw th;
    L4:
        if (this.leased.remove(r3) == false) goto L19;
        RouteSpecificPool r5 = getPool(r3.getRoute());     // Catch: Throwable -> L10
        r5.free(r3, r4);     // Catch: Throwable -> L10
        if (r4 == true) goto L8;
    L12:
        r3.close();     // Catch: Throwable -> L10
    L13:
        onRelease(r3);     // Catch: Throwable -> L10
        Future<E> r6 = r5.nextPending();     // Catch: Throwable -> L10
        if (r6 == null) goto L16;
        this.pending.remove(r6);     // Catch: Throwable -> L10
    L17:
        if (r6 == null) goto L19;
        this.condition.signalAll();     // Catch: Throwable -> L10
        goto L19
    L16:
        r6 = this.pending.poll();     // Catch: Throwable -> L10
        goto L17
    L8:
        if (this.isShutDown == true) goto L12;
        this.available.addFirst(r3);     // Catch: Throwable -> L10
    L19:
        this.lock.unlock();
    }

    public Future<E> lease(T r3, Object r4) {
        return lease(r3, r4, null);
    }
}
