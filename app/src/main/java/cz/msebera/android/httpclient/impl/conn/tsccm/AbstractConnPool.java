package cz.msebera.android.httpclient.impl.conn.tsccm;

import cz.msebera.android.httpclient.conn.ConnectionPoolTimeoutException;
import cz.msebera.android.httpclient.conn.OperatedClientConnection;
import cz.msebera.android.httpclient.conn.routing.HttpRoute;
import cz.msebera.android.httpclient.extras.HttpClientAndroidLog;
import cz.msebera.android.httpclient.impl.conn.IdleConnectionHandler;
import cz.msebera.android.httpclient.util.Args;
import java.io.IOException;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public abstract class AbstractConnPool {
    protected IdleConnectionHandler idleConnHandler;
    protected volatile boolean isShutDown;
    protected Set<BasicPoolEntryRef> issuedConnections;
    protected Set<BasicPoolEntry> leasedConnections;
    private final HttpClientAndroidLog log;
    protected int numConnections;
    protected final Lock poolLock;
    protected ReferenceQueue<Object> refQueue;

    protected AbstractConnPool() {
        this.log = new HttpClientAndroidLog(getClass());
        this.leasedConnections = new HashSet();
        this.idleConnHandler = new IdleConnectionHandler();
        this.poolLock = new ReentrantLock();
    }

    protected void closeConnection(OperatedClientConnection r3) {
        if (r3 == null) goto L10;
        r3.close();     // Catch: IOException -> L5
        return;
    L5:
        e = move-exception;
        this.log.debug("I/O error closing connection", e);
        return;
    }

    public void closeExpiredConnections() {
        this.poolLock.lock();
        this.idleConnHandler.closeExpiredConnections();     // Catch: Throwable -> L6
        this.poolLock.unlock();
        return;
    L6:
        th = move-exception;
        this.poolLock.unlock();
        throw th;
    }

    public void closeIdleConnections(long r3, TimeUnit r4) {
        Args.notNull(r4, "Time unit");
        this.poolLock.lock();
        this.idleConnHandler.closeIdleConnections(r4.toMillis(r3));     // Catch: Throwable -> L6
        this.poolLock.unlock();
        return;
    L6:
        th = move-exception;
        this.poolLock.unlock();
        throw th;
    }

    public abstract void deleteClosedConnections();

    public void enableConnectionGC() throws IllegalStateException {
    }

    public abstract void freeEntry(BasicPoolEntry r3, boolean r4, long r5, TimeUnit r6);

    public final BasicPoolEntry getEntry(HttpRoute r3, Object r4, long r5, TimeUnit r6) throws ConnectionPoolTimeoutException, InterruptedException {
        return requestPoolEntry(r3, r4).getPoolEntry(r5, r6);
    }

    protected abstract void handleLostEntry(HttpRoute r3);

    public void handleReference(Reference<?> r3) {
    }

    public abstract PoolEntryRequest requestPoolEntry(HttpRoute r3, Object r4);

    public void shutdown() {
        this.poolLock.lock();
    L11:
        th = move-exception;
        this.poolLock.unlock();
        throw th;
    L4:
        if (this.isShutDown == false) goto L7;
    L5:
        this.poolLock.unlock();
        return;
    L7:
        Iterator<BasicPoolEntry> r3 = this.leasedConnections.iterator();     // Catch: Throwable -> L11
    L9:
        if (r3.hasNext() == false) goto L13;
        BasicPoolEntry r4 = r3.next();     // Catch: Throwable -> L11
        r3.remove();     // Catch: Throwable -> L11
        closeConnection(r4.getConnection());     // Catch: Throwable -> L11
        goto L9
    L13:
        this.idleConnHandler.removeAll();     // Catch: Throwable -> L11
        this.isShutDown = true;     // Catch: Throwable -> L11
        goto L5
    }
}
