package cz.msebera.android.httpclient.impl.bootstrap;

import androidx.documentfile.provider.b;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
class WorkerPoolExecutor extends ThreadPoolExecutor implements AutoCloseable {
    private final Map<Worker, Boolean> workerSet;

    public WorkerPoolExecutor(int r3, int r4, long r5, TimeUnit r6, BlockingQueue<Runnable> r7, ThreadFactory r8) {
        super(r3, r4, r5, r6, r7, r8);
        this.workerSet = new ConcurrentHashMap();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    protected void afterExecute(Runnable r3, Throwable r4) {
        if ((r3 instanceof Worker) == false) goto L6;
        this.workerSet.remove(r3);
        return;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    protected void beforeExecute(Thread r3, Runnable r4) {
        if ((r4 instanceof Worker) == false) goto L6;
        this.workerSet.put((Worker) r4, Boolean.TRUE);
        return;
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        b.a(this);
    }

    public Set<Worker> getWorkers() {
        return new HashSet(this.workerSet.keySet());
    }
}
