package androidx.javascriptengine.common;

import androidx.annotation.GuardedBy;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes.dex */
public final class SequencedExecutor implements Executor {
    private final Executor mInner;

    @GuardedBy("mLock")
    private boolean mIsDraining;
    private final Object mLock;

    @GuardedBy("mLock")
    private ArrayDeque<Runnable> mQueue;

    public SequencedExecutor(Executor r3) {
        this.mLock = new Object();
        this.mQueue = new ArrayDeque();
        this.mIsDraining = false;
        this.mInner = r3;
    }

    public static /* synthetic */ void a(SequencedExecutor r3) {
        r3.drainOnInner();
    }

    private void drainOnInner() {
        Object r3 = this.mLock;
        monitor-enter(r3);
        ArrayDeque<Runnable> r4 = this.mQueue;     // Catch: Throwable -> L9
        if (r4 != null) goto L11;
        this.mIsDraining = false;     // Catch: Throwable -> L9
        monitor-exit(r3);     // Catch: Throwable -> L9
        return;
    L11:
        Runnable r5 = r4.poll();     // Catch: Throwable -> L9
        if (r5 != null) goto L16;
        this.mIsDraining = false;     // Catch: Throwable -> L9
        monitor-exit(r3);     // Catch: Throwable -> L9
        return;
    L16:
        monitor-exit(r3);     // Catch: Throwable -> L9
        boolean r6 = true;
        r5.run();     // Catch: Throwable -> L44
        Object r7 = this.mLock;
        monitor-enter(r7);
        ArrayDeque<Runnable> r8 = this.mQueue;     // Catch: Throwable -> L26
        if (r8 != null) goto L24;
    L28:
        this.mIsDraining = false;     // Catch: Throwable -> L26
        r6 = false;
    L29:
        monitor-exit(r7);     // Catch: Throwable -> L26
        if (r6 == true) goto L83;
        return;
    L83:
        this.mInner.execute(new a(this));     // Catch: RejectedExecutionException -> L33
        return;
    L34:
        monitor-enter(this.mLock);
        this.mIsDraining = false;     // Catch: Throwable -> L38
        this.mQueue = null;     // Catch: Throwable -> L38
        return;
    L38:
        th = move-exception;
        throw th;
    L24:
        if (r8.isEmpty() == false) goto L29;
    L26:
        th = move-exception;
        throw th;
    L44:
        th = move-exception;
        monitor-enter(this.mLock);
    L52:
        th = move-exception;
        throw th;
    L48:
        if (this.mQueue != null) goto L50;
    L54:
        this.mIsDraining = false;     // Catch: Throwable -> L52
        r6 = false;
    L55:
        if (r6 == true) goto L79;
    L67:
        throw th;
    L79:
        this.mInner.execute(new a(this));     // Catch: RejectedExecutionException -> L59
    L60:
        monitor-enter(this.mLock);
        this.mIsDraining = false;     // Catch: Throwable -> L64
        this.mQueue = null;     // Catch: Throwable -> L64
    L64:
        th = move-exception;
        throw th;
    L50:
        if (this.mQueue.isEmpty() == false) goto L55;
    L9:
        th = move-exception;
        throw th;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable r3) {
        Object r4 = this.mLock;
        monitor-enter(r4);
        ArrayDeque<Runnable> r5 = this.mQueue;     // Catch: Throwable -> L8
        if (r5 != null) goto L10;
        monitor-exit(r4);     // Catch: Throwable -> L8
        return;
    L10:
        r5.add(r3);     // Catch: Throwable -> L8
        if (this.mIsDraining == false) goto L14;
        monitor-exit(r4);     // Catch: Throwable -> L8
        return;
    L14:
        this.mIsDraining = true;     // Catch: Throwable -> L8
        monitor-exit(r4);     // Catch: Throwable -> L8
        this.mInner.execute(new a(this));     // Catch: RejectedExecutionException -> L18
        return;
    L19:
        monitor-enter(this.mLock);
        this.mIsDraining = false;     // Catch: Throwable -> L24
        this.mQueue = null;     // Catch: Throwable -> L24
        return;
    L24:
        th = move-exception;
        throw th;
    L8:
        th = move-exception;
        throw th;
    }
}
