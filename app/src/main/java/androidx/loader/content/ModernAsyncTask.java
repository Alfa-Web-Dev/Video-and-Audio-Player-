package androidx.loader.content;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
abstract class ModernAsyncTask<Result> {
    private static final String LOG_TAG = "AsyncTask";
    private static Handler sHandler;
    final AtomicBoolean mCancelled;
    private final FutureTask<Result> mFuture;
    private volatile Status mStatus;
    final AtomicBoolean mTaskInvoked;

    /* JADX INFO: renamed from: androidx.loader.content.ModernAsyncTask$4, reason: invalid class name */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$androidx$loader$content$ModernAsyncTask$Status = null;

        static {
            int[] r3 = new int[Status.values().length];
            $SwitchMap$androidx$loader$content$ModernAsyncTask$Status = r3;
            r3[Status.RUNNING.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L8:
            $SwitchMap$androidx$loader$content$ModernAsyncTask$Status[Status.FINISHED.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
            return;
        }
    }

    public static final enum Status extends Enum<Status> {
        private static final /* synthetic */ Status[] $VALUES = null;
        public static final Status FINISHED = null;
        public static final Status PENDING = null;
        public static final Status RUNNING = null;

        static {
            Status r3 = new Status("PENDING", 0);
            PENDING = r3;
            Status r4 = new Status("RUNNING", 1);
            RUNNING = r4;
            Status r5 = new Status("FINISHED", 2);
            FINISHED = r5;
            $VALUES = new Status[]{r3, r4, r5};
        }

        private Status(String r3, int r4) {
            super(r3, r4);
        }

        public static Status valueOf(String r3) {
            return (Status) Enum.valueOf(Status.class, r3);
        }

        public static Status[] values() {
            return (Status[]) $VALUES.clone();
        }
    }

    ModernAsyncTask() {
        this.mStatus = Status.PENDING;
        this.mCancelled = new AtomicBoolean();
        this.mTaskInvoked = new AtomicBoolean();
        final Callable<Result> r3 = new AnonymousClass1(this);
        this.mFuture = new AnonymousClass2(this, r3);
    }

    private static Handler getHandler() {
        monitor-enter(ModernAsyncTask.class);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (sHandler != null) goto L9;
        sHandler = new Handler(Looper.getMainLooper());     // Catch: Throwable -> L7
    L9:
        Handler r3 = sHandler;     // Catch: Throwable -> L7
        monitor-exit(ModernAsyncTask.class);     // Catch: Throwable -> L7
        return r3;
    }

    public final boolean cancel(boolean r3) {
        this.mCancelled.set(true);
        return this.mFuture.cancel(r3);
    }

    protected abstract Result doInBackground();

    public final void executeOnExecutor(@NonNull Executor r3) {
        if (this.mStatus == Status.PENDING) goto L14;
        int r4 = AnonymousClass4.$SwitchMap$androidx$loader$content$ModernAsyncTask$Status[this.mStatus.ordinal()];
        if (r4 == 1) goto L13;
        if (r4 == 2) goto L11;
        throw new IllegalStateException("We should never reach this state");
    L11:
        throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
    L13:
        throw new IllegalStateException("Cannot execute task: the task is already running.");
    L14:
        this.mStatus = Status.RUNNING;
        r3.execute(this.mFuture);
    }

    void finish(Result r3) {
        if (isCancelled() == false) goto L5;
        onCancelled(r3);
    L6:
        this.mStatus = Status.FINISHED;
        return;
    L5:
        onPostExecute(r3);
        goto L6
    }

    public final boolean isCancelled() {
        return this.mCancelled.get();
    }

    protected void onCancelled(Result r3) {
    }

    protected void onPostExecute(Result r3) {
    }

    void postResult(final Result r3) {
        getHandler().post(new AnonymousClass3(this, r3));
    }

    void postResultIfNotInvoked(Result r3) {
        if (this.mTaskInvoked.get() == true) goto L6;
        postResult(r3);
        return;
    }
}
