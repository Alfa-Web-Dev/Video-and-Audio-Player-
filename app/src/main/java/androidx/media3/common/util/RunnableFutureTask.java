package androidx.media3.common.util;

import androidx.annotation.Nullable;
import java.lang.Exception;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public abstract class RunnableFutureTask<R, E extends Exception> implements RunnableFuture<R> {
    private final Object cancelLock;
    private boolean canceled;

    @Nullable
    private Exception exception;
    private final ConditionVariable finished;

    @Nullable
    private R result;
    private final ConditionVariable started;

    @Nullable
    private Thread workThread;

    protected RunnableFutureTask() {
        this.started = new ConditionVariable();
        this.finished = new ConditionVariable();
        this.cancelLock = new Object();
    }

    @UnknownNull
    private R getResult() throws ExecutionException {
        if (this.canceled == true) goto L11;
        if (this.exception != null) goto L9;
        return this.result;
    L9:
        throw new ExecutionException(this.exception);
    L11:
        throw new CancellationException();
    }

    public final void blockUntilFinished() {
        this.finished.blockUninterruptible();
    }

    public final void blockUntilStarted() {
        this.started.blockUninterruptible();
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean r4) {
        Object r3 = this.cancelLock;
        monitor-enter(r3);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (this.canceled == true) goto L19;
        if (this.finished.isOpen() == true) goto L19;
        this.canceled = true;     // Catch: Throwable -> L13
        cancelWork();     // Catch: Throwable -> L13
        Thread r5 = this.workThread;     // Catch: Throwable -> L13
        if (r5 == null) goto L15;
        if (r4 == false) goto L16;
        r5.interrupt();     // Catch: Throwable -> L13
    L16:
        monitor-exit(r3);     // Catch: Throwable -> L13
        return true;
    L15:
        this.started.open();     // Catch: Throwable -> L13
        this.finished.open();     // Catch: Throwable -> L13
    L19:
        monitor-exit(r3);     // Catch: Throwable -> L13
        return false;
    }

    protected void cancelWork() {
    }

    @UnknownNull
    protected abstract R doWork() throws Exception;

    @Override // java.util.concurrent.Future
    @UnknownNull
    public final R get() throws ExecutionException, InterruptedException {
        this.finished.block();
        return getResult();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.canceled;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.finished.isOpen();
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        Object r3 = this.cancelLock;
        monitor-enter(r3);
    L8:
        th = move-exception;
        throw th;
    L5:
        if (this.canceled == false) goto L10;
        monitor-exit(r3);     // Catch: Throwable -> L8
        return;
    L10:
        this.workThread = Thread.currentThread();     // Catch: Throwable -> L8
        monitor-exit(r3);     // Catch: Throwable -> L8
        this.started.open();
        this.result = doWork();     // Catch: Throwable -> L22 Exception -> L24
        Object r4 = this.cancelLock;
        monitor-enter(r4);
        this.finished.open();     // Catch: Throwable -> L19
        this.workThread = null;     // Catch: Throwable -> L19
        Thread.interrupted();     // Catch: Throwable -> L19
        monitor-exit(r4);     // Catch: Throwable -> L19
        return;
    L19:
        th = move-exception;
        throw th;
    L22:
        th = move-exception;
        monitor-enter(this.cancelLock);
        this.finished.open();     // Catch: Throwable -> L39
        this.workThread = null;     // Catch: Throwable -> L39
        Thread.interrupted();     // Catch: Throwable -> L39
        throw th;
    L39:
        th = move-exception;
        throw th;
    L24:
        e = move-exception;
        this.exception = e;     // Catch: Throwable -> L22
        monitor-enter(this.cancelLock);
        this.finished.open();     // Catch: Throwable -> L31
        this.workThread = null;     // Catch: Throwable -> L31
        Thread.interrupted();     // Catch: Throwable -> L31
        return;
    L31:
        th = move-exception;
        throw th;
    }

    @Override // java.util.concurrent.Future
    @UnknownNull
    public final R get(long r3, TimeUnit r4) throws ExecutionException, InterruptedException, TimeoutException {
        long r5 = TimeUnit.MILLISECONDS.convert(r3, r4);
        if (this.finished.block(r5) == false) goto L7;
        return getResult();
    L7:
        throw new TimeoutException();
    }
}
