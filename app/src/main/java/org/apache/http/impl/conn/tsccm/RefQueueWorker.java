package org.apache.http.impl.conn.tsccm;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public class RefQueueWorker implements Runnable {
    protected final RefQueueHandler refHandler;
    protected final ReferenceQueue<?> refQueue;
    protected volatile Thread workerThread;

    public RefQueueWorker(ReferenceQueue<?> r3, RefQueueHandler r4) {
        if (r3 == null) goto L10;
        if (r4 == null) goto L8;
        this.refQueue = r3;
        this.refHandler = r4;
        return;
    L8:
        throw new IllegalArgumentException("Handler must not be null.");
    L10:
        throw new IllegalArgumentException("Queue must not be null.");
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.workerThread != null) goto L6;
        this.workerThread = Thread.currentThread();
    L6:
        if (this.workerThread != Thread.currentThread()) goto L9;
        Reference<? extends Object> r3 = this.refQueue.remove();     // Catch: InterruptedException -> L10
        this.refHandler.handleReference(r3);     // Catch: InterruptedException -> L10
        goto L6
    }

    public void shutdown() {
        Thread r3 = this.workerThread;
        if (r3 == null) goto L6;
        this.workerThread = null;
        r3.interrupt();
        return;
    }

    public String toString() {
        return "RefQueueWorker::" + this.workerThread;
    }
}
