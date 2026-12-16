package androidx.work.impl.utils;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.work.Logger;
import androidx.work.RunnableScheduler;
import androidx.work.impl.model.WorkGenerationalId;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class WorkTimer {
    private static final String TAG = null;
    final Map<WorkGenerationalId, TimeLimitExceededListener> mListeners;
    final Object mLock;
    final RunnableScheduler mRunnableScheduler;
    final Map<WorkGenerationalId, WorkTimerRunnable> mTimerMap;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public interface TimeLimitExceededListener {
        void onTimeLimitExceeded(@NonNull WorkGenerationalId r3);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static class WorkTimerRunnable implements Runnable {
        static final String TAG = "WrkTimerRunnable";
        private final WorkGenerationalId mWorkGenerationalId;
        private final WorkTimer mWorkTimer;

        WorkTimerRunnable(@NonNull WorkTimer r3, @NonNull WorkGenerationalId r4) {
            this.mWorkTimer = r3;
            this.mWorkGenerationalId = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object r3 = this.mWorkTimer.mLock;
            monitor-enter(r3);
        L9:
            th = move-exception;
            throw th;
        L5:
            if (this.mWorkTimer.mTimerMap.remove(this.mWorkGenerationalId) == null) goto L11;
            TimeLimitExceededListener r4 = this.mWorkTimer.mListeners.remove(this.mWorkGenerationalId);     // Catch: Throwable -> L9
            if (r4 == null) goto L12;
            r4.onTimeLimitExceeded(this.mWorkGenerationalId);     // Catch: Throwable -> L9
        L12:
            monitor-exit(r3);     // Catch: Throwable -> L9
            return;
        L11:
            Logger.get().debug(TAG, String.format("Timer with %s is already marked as complete.", new Object[]{this.mWorkGenerationalId}));     // Catch: Throwable -> L9
            goto L12
        }
    }

    static {
        TAG = Logger.tagWithPrefix("WorkTimer");
    }

    public WorkTimer(@NonNull RunnableScheduler r3) {
        this.mTimerMap = new HashMap();
        this.mListeners = new HashMap();
        this.mLock = new Object();
        this.mRunnableScheduler = r3;
    }

    @NonNull
    @VisibleForTesting
    public Map<WorkGenerationalId, TimeLimitExceededListener> getListeners() {
        Object r3 = this.mLock;
        monitor-enter(r3);
        Map<WorkGenerationalId, TimeLimitExceededListener> r4 = this.mListeners;     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    @NonNull
    @VisibleForTesting
    public Map<WorkGenerationalId, WorkTimerRunnable> getTimerMap() {
        Object r3 = this.mLock;
        monitor-enter(r3);
        Map<WorkGenerationalId, WorkTimerRunnable> r4 = this.mTimerMap;     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    public void startTimer(@NonNull WorkGenerationalId r6, long r7, @NonNull TimeLimitExceededListener r9) {
        Object r3 = this.mLock;
        monitor-enter(r3);
        Logger.get().debug(TAG, "Starting timer for " + r6);     // Catch: Throwable -> L7
        stopTimer(r6);     // Catch: Throwable -> L7
        WorkTimerRunnable r4 = new WorkTimerRunnable(this, r6);     // Catch: Throwable -> L7
        this.mTimerMap.put(r6, r4);     // Catch: Throwable -> L7
        this.mListeners.put(r6, r9);     // Catch: Throwable -> L7
        this.mRunnableScheduler.scheduleWithDelay(r7, r4);     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void stopTimer(@NonNull WorkGenerationalId r6) {
        Object r3 = this.mLock;
        monitor-enter(r3);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (this.mTimerMap.remove(r6) == null) goto L9;
        Logger.get().debug(TAG, "Stopping timer for " + r6);     // Catch: Throwable -> L7
        this.mListeners.remove(r6);     // Catch: Throwable -> L7
    L9:
        monitor-exit(r3);     // Catch: Throwable -> L7
    }
}
