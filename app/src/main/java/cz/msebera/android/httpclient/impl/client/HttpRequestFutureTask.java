package cz.msebera.android.httpclient.impl.client;

import cz.msebera.android.httpclient.client.methods.HttpUriRequest;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes6.dex */
public class HttpRequestFutureTask<V> extends FutureTask<V> {
    private final HttpRequestTaskCallable<V> callable;
    private final HttpUriRequest request;

    public HttpRequestFutureTask(HttpUriRequest r3, HttpRequestTaskCallable<V> r4) {
        super(r4);
        this.request = r3;
        this.callable = r4;
    }

    @Override // java.util.concurrent.FutureTask, java.util.concurrent.Future
    public boolean cancel(boolean r3) {
        this.callable.cancel();
        if (r3 == false) goto L6;
        this.request.abort();
    L6:
        return super.cancel(r3);
    }

    public long endedTime() {
        if (isDone() == false) goto L7;
        return this.callable.getEnded();
    L7:
        throw new IllegalStateException("Task is not done yet");
    }

    public long requestDuration() {
        if (isDone() == false) goto L7;
        return endedTime() - startedTime();
    L7:
        throw new IllegalStateException("Task is not done yet");
    }

    public long scheduledTime() {
        return this.callable.getScheduled();
    }

    public long startedTime() {
        return this.callable.getStarted();
    }

    public long taskDuration() {
        if (isDone() == false) goto L7;
        return endedTime() - scheduledTime();
    L7:
        throw new IllegalStateException("Task is not done yet");
    }

    @Override // java.util.concurrent.FutureTask
    public String toString() {
        return this.request.getRequestLine().getUri();
    }
}
