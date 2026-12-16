package org.apache.http.impl.conn.tsccm;

import java.util.Date;
import java.util.concurrent.locks.Condition;
import org.apache.http.annotation.NotThreadSafe;

/* JADX INFO: loaded from: classes7.dex */
@NotThreadSafe
public class WaitingThread {
    private boolean aborted;
    private final Condition cond;
    private final RouteSpecificPool pool;
    private Thread waiter;

    public WaitingThread(Condition r3, RouteSpecificPool r4) {
        if (r3 == null) goto L7;
        this.cond = r3;
        this.pool = r4;
        return;
    L7:
        throw new IllegalArgumentException("Condition must not be null.");
    }

    public boolean await(Date r4) throws InterruptedException {
        if (this.waiter != null) goto L23;
        if (this.aborted == true) goto L21;
        this.waiter = Thread.currentThread();
        if (r4 == null) goto L11;
        boolean r5 = this.cond.awaitUntil(r4);     // Catch: Throwable -> L9
    L13:
        if (this.aborted == true) goto L17;
        this.waiter = null;
        return r5;
    L17:
        throw new InterruptedException("Operation interrupted");     // Catch: Throwable -> L9
    L11:
        this.cond.await();     // Catch: Throwable -> L9
        r5 = true;
    L9:
        th = move-exception;
        this.waiter = null;
        throw th;
    L21:
        throw new InterruptedException("Operation interrupted");
    L23:
        throw new IllegalStateException("A thread is already waiting on this object.\ncaller: " + Thread.currentThread() + "\nwaiter: " + this.waiter);
    }

    public final Condition getCondition() {
        return this.cond;
    }

    public final RouteSpecificPool getPool() {
        return this.pool;
    }

    public final Thread getThread() {
        return this.waiter;
    }

    public void interrupt() {
        this.aborted = true;
        this.cond.signalAll();
    }

    public void wakeup() {
        if (this.waiter == null) goto L7;
        this.cond.signalAll();
        return;
    L7:
        throw new IllegalStateException("Nobody waiting on this object.");
    }
}
