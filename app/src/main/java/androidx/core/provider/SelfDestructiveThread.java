package androidx.core.provider;

import android.os.Handler;
import android.os.HandlerThread;
import androidx.annotation.GuardedBy;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
@Deprecated
public class SelfDestructiveThread {
    private static final int MSG_DESTRUCTION = 0;
    private static final int MSG_INVOKE_RUNNABLE = 1;
    private Handler.Callback mCallback;
    private final int mDestructAfterMillisec;

    @GuardedBy("mLock")
    private int mGeneration;

    @GuardedBy("mLock")
    private Handler mHandler;
    private final Object mLock;
    private final int mPriority;

    @GuardedBy("mLock")
    private HandlerThread mThread;
    private final String mThreadName;

    public interface ReplyCallback<T> {
        void onReply(T r3);
    }

    public SelfDestructiveThread(String r3, int r4, int r5) {
        this.mLock = new Object();
        this.mCallback = new AnonymousClass1(this);
        this.mThreadName = r3;
        this.mPriority = r4;
        this.mDestructAfterMillisec = r5;
        this.mGeneration = 0;
    }

    private void post(Runnable r6) {
        Object r3 = this.mLock;
        monitor-enter(r3);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (this.mThread != null) goto L9;
        HandlerThread r4 = new HandlerThread(this.mThreadName, this.mPriority);     // Catch: Throwable -> L7
        this.mThread = r4;     // Catch: Throwable -> L7
        r4.start();     // Catch: Throwable -> L7
        this.mHandler = new Handler(this.mThread.getLooper(), this.mCallback);     // Catch: Throwable -> L7
        this.mGeneration++;     // Catch: Throwable -> L7
    L9:
        this.mHandler.removeMessages(0);     // Catch: Throwable -> L7
        Handler r5 = this.mHandler;     // Catch: Throwable -> L7
        r5.sendMessage(r5.obtainMessage(1, r6));     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
    }

    @VisibleForTesting
    public int getGeneration() {
        Object r3 = this.mLock;
        monitor-enter(r3);
        int r4 = this.mGeneration;     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    @VisibleForTesting
    public boolean isRunning() {
        Object r3 = this.mLock;
        monitor-enter(r3);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.mThread == null) goto L7;
        boolean r4 = true;
    L8:
        monitor-exit(r3);     // Catch: Throwable -> L10
        return r4;
    L7:
        r4 = false;
        goto L8
    }

    void onDestruction() {
        Object r3 = this.mLock;
        monitor-enter(r3);
    L8:
        th = move-exception;
        throw th;
    L5:
        if (this.mHandler.hasMessages(1) == false) goto L10;
        monitor-exit(r3);     // Catch: Throwable -> L8
        return;
    L10:
        this.mThread.quit();     // Catch: Throwable -> L8
        this.mThread = null;     // Catch: Throwable -> L8
        this.mHandler = null;     // Catch: Throwable -> L8
        monitor-exit(r3);     // Catch: Throwable -> L8
    }

    void onInvokeRunnable(Runnable r5) {
        r5.run();
        Object r6 = this.mLock;
        monitor-enter(r6);
        this.mHandler.removeMessages(0);     // Catch: Throwable -> L7
        Handler r3 = this.mHandler;     // Catch: Throwable -> L7
        r3.sendMessageDelayed(r3.obtainMessage(0), this.mDestructAfterMillisec);     // Catch: Throwable -> L7
        monitor-exit(r6);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public <T> void postAndReply(final Callable<T> r3, final ReplyCallback<T> r4) {
        final Handler r5 = CalleeHandler.create();
        post(new AnonymousClass2(this, r3, r5, r4));
    }

    public <T> T postAndWait(final Callable<T> r10, int r11) throws InterruptedException {
        final ReentrantLock r4 = new ReentrantLock();
        final Condition r6 = r4.newCondition();
        final AtomicReference r3 = new AtomicReference();
        final AtomicBoolean r5 = new AtomicBoolean(true);
        post(new AnonymousClass3(this, r3, r10, r4, r5, r6));
        r4.lock();
    L8:
        th = move-exception;
        r4.unlock();
        throw th;
    L4:
        if (r5.get() == true) goto L10;
        T r12 = (T) r3.get();
        r4.unlock();
        return r12;
    L10:
        long r13 = TimeUnit.MILLISECONDS.toNanos(r11);     // Catch: Throwable -> L8
    L25:
        r13 = r6.awaitNanos(r13);     // Catch: Throwable -> L8 InterruptedException -> L24
    L13:
        if (r5.get() == false) goto L14;
        if (r13 > 0) goto L25;
        throw new InterruptedException("timeout");     // Catch: Throwable -> L8
    L14:
        T r14 = (T) r3.get();
        r4.unlock();
        return r14;
    }
}
