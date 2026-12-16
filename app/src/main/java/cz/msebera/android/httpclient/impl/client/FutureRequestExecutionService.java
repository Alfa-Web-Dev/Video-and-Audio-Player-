package cz.msebera.android.httpclient.impl.client;

import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.client.HttpClient;
import cz.msebera.android.httpclient.client.ResponseHandler;
import cz.msebera.android.httpclient.client.methods.HttpUriRequest;
import cz.msebera.android.httpclient.concurrent.FutureCallback;
import cz.msebera.android.httpclient.protocol.HttpContext;
import java.io.Closeable;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.SAFE)
public class FutureRequestExecutionService implements Closeable {
    private final AtomicBoolean closed;
    private final ExecutorService executorService;
    private final HttpClient httpclient;
    private final FutureRequestExecutionMetrics metrics;

    public FutureRequestExecutionService(HttpClient r3, ExecutorService r4) {
        this.metrics = new FutureRequestExecutionMetrics();
        this.closed = new AtomicBoolean(false);
        this.httpclient = r3;
        this.executorService = r4;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.closed.set(true);
        this.executorService.shutdownNow();
        HttpClient r3 = this.httpclient;
        if ((r3 instanceof Closeable) == false) goto L6;
        ((Closeable) r3).close();
        return;
    }

    public <T> HttpRequestFutureTask<T> execute(HttpUriRequest r3, HttpContext r4, ResponseHandler<T> r5) {
        return execute(r3, r4, r5, null);
    }

    public FutureRequestExecutionMetrics metrics() {
        return this.metrics;
    }

    public <T> HttpRequestFutureTask<T> execute(HttpUriRequest r9, HttpContext r10, ResponseHandler<T> r11, FutureCallback<T> r12) {
        if (this.closed.get() == true) goto L7;
        this.metrics.getScheduledConnections().incrementAndGet();
        HttpRequestFutureTask<T> r13 = new HttpRequestFutureTask(r9, new HttpRequestTaskCallable(this.httpclient, r9, r10, r11, r12, this.metrics));
        this.executorService.execute(r13);
        return r13;
    L7:
        throw new IllegalStateException("Close has been called on this httpclient instance.");
    }
}
