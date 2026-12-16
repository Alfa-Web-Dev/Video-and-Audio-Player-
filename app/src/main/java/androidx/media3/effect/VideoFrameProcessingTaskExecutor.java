package androidx.media3.effect;

import androidx.annotation.GuardedBy;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.util.GlUtil;
import com.google.common.base.Preconditions;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
final class VideoFrameProcessingTaskExecutor {
    private static final long EXECUTOR_SERVICE_TIMEOUT_MS = 500;
    private final ErrorListener errorListener;

    @GuardedBy("lock")
    private final Queue<Task> highPriorityTasks;
    private final Object lock;

    @GuardedBy("lock")
    private boolean shouldCancelTasks;
    private final boolean shouldShutdownExecutorService;
    private final ExecutorService singleThreadExecutorService;
    private final Future<Thread> threadFuture;

    interface ErrorListener {
        void onError(VideoFrameProcessingException r3);
    }

    interface Task {
        void run() throws VideoFrameProcessingException, GlUtil.GlException;
    }

    public VideoFrameProcessingTaskExecutor(ExecutorService r3, boolean r4, ErrorListener r5) {
        this.singleThreadExecutorService = r3;
        this.threadFuture = r3.submit(new j4());
        this.shouldShutdownExecutorService = r4;
        this.errorListener = r5;
        this.lock = new Object();
        this.highPriorityTasks = new ArrayDeque();
    }

    public static /* synthetic */ void a() {
    }

    public static /* synthetic */ void b(VideoFrameProcessingTaskExecutor r3, Task r4) {
        r3.getClass();
        r4.run();     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        r3.handleException(e);
    }

    public static /* synthetic */ void c(VideoFrameProcessingTaskExecutor r3, boolean r4, Task r5) {
        r3.getClass();
        Object r6 = r3.lock;     // Catch: Exception -> L20
        monitor-enter(r6);     // Catch: Exception -> L20
    L10:
        th = move-exception;
        throw th;     // Catch: Exception -> L20
    L6:
        if (r3.shouldCancelTasks == false) goto L12;
        if (r4 == false) goto L12;
        monitor-exit(r6);     // Catch: Throwable -> L10
        return;
    L12:
        monitor-exit(r6);     // Catch: Throwable -> L10
    L13:
        Object r7 = r3.lock;     // Catch: Exception -> L20
        monitor-enter(r7);     // Catch: Exception -> L20
        Task r8 = r3.highPriorityTasks.poll();     // Catch: Throwable -> L24
        monitor-exit(r7);     // Catch: Throwable -> L24
        if (r8 == null) goto L18;
        r8.run();     // Catch: Exception -> L20
        goto L13
    L18:
        r5.run();     // Catch: Exception -> L20
        return;
    L24:
        th = move-exception;
        throw th;     // Catch: Exception -> L20
    L20:
        e = move-exception;
        r3.handleException(e);
    }

    public static /* synthetic */ void d(VideoFrameProcessingTaskExecutor r3, CountDownLatch r4) {
        Object r5 = r3.lock;
        monitor-enter(r5);
        r3.shouldCancelTasks = false;     // Catch: Throwable -> L9
        monitor-exit(r5);     // Catch: Throwable -> L9
        r4.countDown();
        return;
    L9:
        th = move-exception;
        throw th;
    }

    private void handleException(Exception r3) {
        Object r4 = this.lock;
        monitor-enter(r4);
    L8:
        th = move-exception;
        throw th;
    L5:
        if (this.shouldCancelTasks == false) goto L10;
        monitor-exit(r4);     // Catch: Throwable -> L8
        return;
    L10:
        this.shouldCancelTasks = true;     // Catch: Throwable -> L8
        monitor-exit(r4);     // Catch: Throwable -> L8
        this.errorListener.onError(VideoFrameProcessingException.from(r3));
    }

    private boolean isRunningOnVideoFrameProcessingThread() throws InterruptedException {
        Thread r3 = this.threadFuture.get(500, TimeUnit.MILLISECONDS);     // Catch: Exception -> L8 InterruptedException -> L10
    L5:
        if (Thread.currentThread() != r3) goto L17;
        return true;
    L17:
        return false;
    L10:
        e = move-exception;
        throw e;
    L8:
        e = move-exception;
        handleException(e);
        return false;
    }

    private Future<?> wrapTaskAndSubmitToExecutorService(final Task r3, final boolean r4) {
        return this.singleThreadExecutorService.submit(new g4(this, r4, r3));
    }

    public void flush() throws InterruptedException {
        Object r3 = this.lock;
        monitor-enter(r3);
        this.shouldCancelTasks = true;     // Catch: Throwable -> L9
        this.highPriorityTasks.clear();     // Catch: Throwable -> L9
        monitor-exit(r3);     // Catch: Throwable -> L9
        final CountDownLatch r4 = new CountDownLatch(1);
        wrapTaskAndSubmitToExecutorService(new k4(this, r4), false);
        r4.await();
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public void invoke(final Task r4) throws InterruptedException {
        if (isRunningOnVideoFrameProcessingThread() == false) goto L20;
        r4.run();     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        handleException(e);
        return;
    L20:
        this.singleThreadExecutorService.submit(new i4(this, r4)).get(500, TimeUnit.MILLISECONDS);     // Catch: Throwable -> L11 ExecutionException -> L13 RuntimeException -> L15
        return;
    L11:
        e = move-exception;
        handleException(e);
    }

    public void release(Task r4) throws InterruptedException {
        Preconditions.z(!isRunningOnVideoFrameProcessingThread());
        Object r3 = this.lock;
        monitor-enter(r3);
        this.shouldCancelTasks = true;     // Catch: Throwable -> L12
        this.highPriorityTasks.clear();     // Catch: Throwable -> L12
        monitor-exit(r3);     // Catch: Throwable -> L12
        wrapTaskAndSubmitToExecutorService(r4, false);
        if (this.shouldShutdownExecutorService == false) goto L17;
        this.singleThreadExecutorService.shutdown();
        if (this.singleThreadExecutorService.awaitTermination(500, TimeUnit.MILLISECONDS) == true) goto L18;
        this.errorListener.onError(new VideoFrameProcessingException("Release timed out. OpenGL resources may not be cleaned up properly."));
        return;
    L18:
        return;
    L17:
        return;
    L12:
        th = move-exception;
        throw th;
    }

    public void submit(Task r3, boolean r4) {
        Object r5 = this.lock;
        monitor-enter(r5);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.shouldCancelTasks == false) goto L21;
        if (r4 == false) goto L21;
        monitor-exit(r5);     // Catch: Throwable -> L9
        return;
    L21:
        wrapTaskAndSubmitToExecutorService(r3, r4);     // Catch: Throwable -> L9 RejectedExecutionException -> L13
        e = null;
    L14:
        monitor-exit(r5);     // Catch: Throwable -> L9
        if (e == null) goto L23;
        handleException(e);
        return;
    L23:
        return;
    L13:
        e = e;
        goto L14
    }

    public void submitWithHighPriority(Task r3) {
        Object r4 = this.lock;
        monitor-enter(r4);
    L8:
        th = move-exception;
        throw th;
    L5:
        if (this.shouldCancelTasks == false) goto L10;
        monitor-exit(r4);     // Catch: Throwable -> L8
        return;
    L10:
        this.highPriorityTasks.add(r3);     // Catch: Throwable -> L8
        monitor-exit(r4);     // Catch: Throwable -> L8
        submit(new h4());
    }

    public void verifyVideoFrameProcessingThread() {
        Preconditions.z(isRunningOnVideoFrameProcessingThread());     // Catch: InterruptedException -> L4
        return;
    L4:
        e = move-exception;
        Thread.currentThread().interrupt();
        handleException(e);
    }

    public void submit(Task r3) {
        submit(r3, true);
    }
}
