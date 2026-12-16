package cz.msebera.android.httpclient.concurrent;

import cz.msebera.android.httpclient.util.Args;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes6.dex */
public class BasicFuture<T> implements Future<T>, Cancellable {
    private final FutureCallback<T> callback;
    private volatile boolean cancelled;
    private volatile boolean completed;
    private volatile Exception ex;
    private volatile T result;

    public BasicFuture(FutureCallback<T> r3) {
        this.callback = r3;
    }

    private T getResult() throws ExecutionException {
        if (this.ex != null) goto L11;
        if (this.cancelled == true) goto L9;
        return this.result;
    L9:
        throw new CancellationException();
    L11:
        throw new ExecutionException(this.ex);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean r3) {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.completed == true) goto L6;
        this.completed = true;     // Catch: Throwable -> L8
        this.cancelled = true;     // Catch: Throwable -> L8
        notifyAll();     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        FutureCallback<T> r4 = this.callback;
        if (r4 == null) goto L15;
        r4.cancelled();
    L15:
        return true;
    L6:
        monitor-exit(this);     // Catch: Throwable -> L8
        return false;
    }

    public boolean completed(T r3) {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.completed == true) goto L6;
        this.completed = true;     // Catch: Throwable -> L8
        this.result = r3;     // Catch: Throwable -> L8
        notifyAll();     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        FutureCallback<T> r4 = this.callback;
        if (r4 == null) goto L15;
        r4.completed(r3);
    L15:
        return true;
    L6:
        monitor-exit(this);     // Catch: Throwable -> L8
        return false;
    }

    public boolean failed(Exception r3) {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.completed == true) goto L6;
        this.completed = true;     // Catch: Throwable -> L8
        this.ex = r3;     // Catch: Throwable -> L8
        notifyAll();     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        FutureCallback<T> r4 = this.callback;
        if (r4 == null) goto L15;
        r4.failed(r3);
    L15:
        return true;
    L6:
        monitor-exit(this);     // Catch: Throwable -> L8
        return false;
    }

    @Override // java.util.concurrent.Future
    public synchronized T get() throws InterruptedException, ExecutionException {
        monitor-enter(this);
    L13:
    L6:
        th = move-exception;
        throw th;
    L4:
        if (this.completed == true) goto L8;
        wait();     // Catch: Throwable -> L6
        goto L13
    L8:
        T r3 = getResult();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.cancelled;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.completed;
    }

    @Override // java.util.concurrent.Future
    public synchronized T get(long r7, TimeUnit r9) throws InterruptedException, ExecutionException, TimeoutException {
        monitor-enter(this);
        Args.notNull(r9, "Time unit");     // Catch: Throwable -> L12
        long r8 = r9.toMillis(r7);     // Catch: Throwable -> L12
        if (r8 > 0) goto L6;
        long r3 = 0;
    L8:
        if (this.completed == false) goto L14;
        T r10 = getResult();     // Catch: Throwable -> L12
        monitor-exit(this);
        return r10;
    L14:
        if (r8 <= 0) goto L27;
        long r4 = r8;
    L16:
        wait(r4);     // Catch: Throwable -> L12
        if (this.completed == true) goto L18;
        r4 = r8 - (System.currentTimeMillis() - r3);     // Catch: Throwable -> L12
        if (r4 > 0) goto L16;
        throw new TimeoutException();     // Catch: Throwable -> L12
    L18:
        T r11 = getResult();     // Catch: Throwable -> L12
        monitor-exit(this);
        return r11;
    L27:
        throw new TimeoutException();     // Catch: Throwable -> L12
    L6:
        r3 = System.currentTimeMillis();     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    }

    @Override // cz.msebera.android.httpclient.concurrent.Cancellable
    public boolean cancel() {
        return cancel(true);
    }
}
