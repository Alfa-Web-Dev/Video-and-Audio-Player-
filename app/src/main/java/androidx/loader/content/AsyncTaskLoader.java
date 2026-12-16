package androidx.loader.content;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.SystemClock;
import android.text.format.DateUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AsyncTaskLoader<D> extends Loader<D> {
    private static final boolean DEBUG = false;
    private static final String TAG = "AsyncTaskLoader";
    private volatile AsyncTaskLoader<D>.LoadTask mCancellingTask;
    private Executor mExecutor;
    private Handler mHandler;
    private long mLastLoadCompleteTime;
    private volatile AsyncTaskLoader<D>.LoadTask mTask;
    private long mUpdateThrottle;

    final class LoadTask extends ModernAsyncTask<D> implements Runnable {
        final /* synthetic */ AsyncTaskLoader this$0;
        boolean waiting;

        LoadTask(AsyncTaskLoader r3) {
            this.this$0 = r3;
        }

        @Override // androidx.loader.content.ModernAsyncTask
        protected D doInBackground() {
            return (D) this.this$0.onLoadInBackground();
        L4:
            e = move-exception;
            if (isCancelled() == false) goto L9;
            return null;
        L9:
            throw e;
        }

        @Override // androidx.loader.content.ModernAsyncTask
        protected void onCancelled(D r3) {
            this.this$0.dispatchOnCancelled(this, r3);
        }

        @Override // androidx.loader.content.ModernAsyncTask
        protected void onPostExecute(D r3) {
            this.this$0.dispatchOnLoadComplete(this, r3);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.waiting = false;
            this.this$0.executePendingTask();
        }
    }

    public AsyncTaskLoader(@NonNull Context r3) {
        super(r3);
        this.mLastLoadCompleteTime = -10000;
    }

    public void cancelLoadInBackground() {
    }

    void dispatchOnCancelled(AsyncTaskLoader<D>.LoadTask r3, D r4) {
        onCanceled(r4);
        if (this.mCancellingTask != r3) goto L6;
        rollbackContentChanged();
        this.mLastLoadCompleteTime = SystemClock.uptimeMillis();
        this.mCancellingTask = null;
        deliverCancellation();
        executePendingTask();
        return;
    }

    void dispatchOnLoadComplete(AsyncTaskLoader<D>.LoadTask r3, D r4) {
        if (this.mTask == r3) goto L7;
        dispatchOnCancelled(r3, r4);
        return;
    L7:
        if (isAbandoned() == false) goto L10;
        onCanceled(r4);
        return;
    L10:
        commitContentChanged();
        this.mLastLoadCompleteTime = SystemClock.uptimeMillis();
        this.mTask = null;
        deliverResult(r4);
    }

    @Override // androidx.loader.content.Loader
    @Deprecated
    public void dump(String r5, FileDescriptor r6, PrintWriter r7, String[] r8) {
        super.dump(r5, r6, r7, r8);
        if (this.mTask == null) goto L6;
        r7.print(r5);
        r7.print("mTask=");
        r7.print(this.mTask);
        r7.print(" waiting=");
        r7.println(this.mTask.waiting);
    L6:
        if (this.mCancellingTask == null) goto L9;
        r7.print(r5);
        r7.print("mCancellingTask=");
        r7.print(this.mCancellingTask);
        r7.print(" waiting=");
        r7.println(this.mCancellingTask.waiting);
    L9:
        if (this.mUpdateThrottle == 0) goto L16;
        r7.print(r5);
        r7.print("mUpdateThrottle=");
        TimeUnit r9 = TimeUnit.MILLISECONDS;
        r7.print(DateUtils.formatElapsedTime(r9.toSeconds(this.mUpdateThrottle)));
        r7.print(" mLastLoadCompleteTime=");
        if (this.mLastLoadCompleteTime != (-10000)) goto L13;
        String r10 = "--";
    L14:
        r7.print(r10);
        r7.println();
        return;
    L13:
        r10 = "-" + DateUtils.formatElapsedTime(r9.toSeconds(SystemClock.uptimeMillis() - this.mLastLoadCompleteTime));
        goto L14
    }

    void executePendingTask() {
        if (this.mCancellingTask == null) goto L5;
        return;
    L5:
        if (this.mTask != null) goto L7;
        return;
    L7:
        if (this.mTask.waiting == false) goto L10;
        this.mTask.waiting = false;
        this.mHandler.removeCallbacks(this.mTask);
    L10:
        if (this.mUpdateThrottle <= 0) goto L16;
        if (SystemClock.uptimeMillis() >= (this.mLastLoadCompleteTime + this.mUpdateThrottle)) goto L16;
        this.mTask.waiting = true;
        this.mHandler.postAtTime(this.mTask, this.mLastLoadCompleteTime + this.mUpdateThrottle);
        return;
    L16:
        if (this.mExecutor != null) goto L18;
        this.mExecutor = getExecutor();
    L18:
        this.mTask.executeOnExecutor(this.mExecutor);
    }

    @NonNull
    protected Executor getExecutor() {
        return AsyncTask.THREAD_POOL_EXECUTOR;
    }

    public boolean isLoadInBackgroundCanceled() {
        if (this.mCancellingTask == null) goto L6;
        return true;
    L6:
        return false;
    }

    @Nullable
    public abstract D loadInBackground();

    @Override // androidx.loader.content.Loader
    protected boolean onCancelLoad() {
        if (this.mTask != null) goto L5;
        return false;
    L5:
        if (isStarted() == true) goto L8;
        onContentChanged();
    L8:
        if (this.mCancellingTask == null) goto L15;
        if (this.mTask.waiting == false) goto L12;
        this.mTask.waiting = false;
        this.mHandler.removeCallbacks(this.mTask);
    L12:
        this.mTask = null;
        return false;
    L15:
        if (this.mTask.waiting == false) goto L18;
        this.mTask.waiting = false;
        this.mHandler.removeCallbacks(this.mTask);
        this.mTask = null;
        return false;
    L18:
        boolean r3 = this.mTask.cancel(false);
        if (r3 == false) goto L21;
        this.mCancellingTask = this.mTask;
        cancelLoadInBackground();
    L21:
        this.mTask = null;
        return r3;
    }

    public void onCanceled(@Nullable D r3) {
    }

    @Override // androidx.loader.content.Loader
    protected void onForceLoad() {
        super.onForceLoad();
        cancelLoad();
        this.mTask = new LoadTask(this);
        executePendingTask();
    }

    @Nullable
    protected D onLoadInBackground() {
        return loadInBackground();
    }

    public void setUpdateThrottle(long r3) {
        this.mUpdateThrottle = r3;
        if (r3 == 0) goto L6;
        this.mHandler = new Handler();
        return;
    }
}
