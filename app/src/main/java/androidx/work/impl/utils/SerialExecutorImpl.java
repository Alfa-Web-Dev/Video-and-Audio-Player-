package androidx.work.impl.utils;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.work.impl.utils.taskexecutor.SerialExecutor;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public class SerialExecutorImpl implements SerialExecutor {

    @GuardedBy("mLock")
    private Runnable mActive;
    private final Executor mExecutor;
    final Object mLock;
    private final ArrayDeque<Task> mTasks;

    static class Task implements Runnable {
        final Runnable mRunnable;
        final SerialExecutorImpl mSerialExecutor;

        Task(@NonNull SerialExecutorImpl r3, @NonNull Runnable r4) {
            this.mSerialExecutor = r3;
            this.mRunnable = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.mRunnable.run();     // Catch: Throwable -> L11
            Object r3 = this.mSerialExecutor.mLock;
            monitor-enter(r3);
            this.mSerialExecutor.scheduleNext();     // Catch: Throwable -> L8
            monitor-exit(r3);     // Catch: Throwable -> L8
            return;
        L8:
            th = move-exception;
            throw th;
        L11:
            th = move-exception;
            monitor-enter(this.mSerialExecutor.mLock);
            this.mSerialExecutor.scheduleNext();     // Catch: Throwable -> L17
            throw th;
        L17:
            th = move-exception;
            throw th;
        }
    }

    public SerialExecutorImpl(@NonNull Executor r3) {
        this.mExecutor = r3;
        this.mTasks = new ArrayDeque();
        this.mLock = new Object();
    }

    @Override // java.util.concurrent.Executor
    public void execute(@NonNull Runnable r4) {
        Object r3 = this.mLock;
        monitor-enter(r3);
        this.mTasks.add(new Task(this, r4));     // Catch: Throwable -> L7
        if (this.mActive != null) goto L9;
        scheduleNext();     // Catch: Throwable -> L7
    L9:
        monitor-exit(r3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @NonNull
    @VisibleForTesting
    public Executor getDelegatedExecutor() {
        return this.mExecutor;
    }

    @Override // androidx.work.impl.utils.taskexecutor.SerialExecutor
    public boolean hasPendingTasks() {
        Object r3 = this.mLock;
        monitor-enter(r3);
        boolean r4 = !this.mTasks.isEmpty();     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    @GuardedBy("mLock")
    void scheduleNext() {
        Task r3 = this.mTasks.poll();
        this.mActive = r3;
        if (r3 == null) goto L6;
        this.mExecutor.execute(r3);
        return;
    }
}
