package com.mbridge.msdk.playercommon.exoplayer2.upstream;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.TraceUtil;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes5.dex */
public final class Loader implements LoaderErrorThrower {
    public static final int DONT_RETRY = 2;
    public static final int DONT_RETRY_FATAL = 3;
    public static final int RETRY = 0;
    public static final int RETRY_RESET_ERROR_COUNT = 1;
    private LoadTask<? extends Loadable> currentTask;
    private final ExecutorService downloadExecutorService;
    private IOException fatalError;

    public interface Callback<T extends Loadable> {
        void onLoadCanceled(T r3, long r4, long r5, boolean r6);

        void onLoadCompleted(T r3, long r4, long r5);

        int onLoadError(T r3, long r4, long r5, IOException r6);
    }

    @SuppressLint({"HandlerLeak"})
    private final class LoadTask<T extends Loadable> extends Handler implements Runnable {
        private static final int MSG_CANCEL = 1;
        private static final int MSG_END_OF_SOURCE = 2;
        private static final int MSG_FATAL_ERROR = 4;
        private static final int MSG_IO_EXCEPTION = 3;
        private static final int MSG_START = 0;
        private static final String TAG = "LoadTask";

        @Nullable
        private Callback<T> callback;
        private volatile boolean canceled;
        private IOException currentError;
        public final int defaultMinRetryCount;
        private int errorCount;
        private volatile Thread executorThread;
        private final T loadable;
        private volatile boolean released;
        private final long startTimeMs;
        final /* synthetic */ Loader this$0;

        public LoadTask(Loader r3, Looper r4, T r5, Callback<T> r6, int r7, long r8) {
            this.this$0 = r3;
            super(r4);
            this.loadable = r5;
            this.callback = r6;
            this.defaultMinRetryCount = r7;
            this.startTimeMs = r8;
        }

        private void execute() {
            this.currentError = null;
            Loader.access$200(this.this$0).execute(Loader.access$000(this.this$0));
        }

        private void finish() {
            Loader.access$002(this.this$0, null);
        }

        private long getRetryDelayMillis() {
            return Math.min((this.errorCount - 1) * 1000, 5000);
        }

        public void cancel(boolean r10) {
            this.released = r10;
            this.currentError = null;
            if (hasMessages(0) == false) goto L7;
            removeMessages(0);
            if (r10 == true) goto L10;
            sendEmptyMessage(1);
        L10:
            if (r10 == false) goto L13;
            finish();
            long r4 = SystemClock.elapsedRealtime();
            this.callback.onLoadCanceled(this.loadable, r4, r4 - this.startTimeMs, true);
            this.callback = null;
            return;
        L13:
            return;
        L7:
            this.canceled = true;
            this.loadable.cancelLoad();
            if (this.executorThread == null) goto L10;
            this.executorThread.interrupt();
            goto L10
        }

        @Override // android.os.Handler
        public void handleMessage(Message r12) {
            if (this.released == true) goto L44;
            int r3 = r12.what;
            if (r3 != 0) goto L10;
            execute();
            return;
        L10:
            if (r3 == 4) goto L40;
            finish();
            long r4 = SystemClock.elapsedRealtime();
            long r6 = r4 - this.startTimeMs;
            if (this.canceled == false) goto L15;
            this.callback.onLoadCanceled(this.loadable, r4, r6, false);
            return;
        L15:
            int r5 = r12.what;
            int r7 = 1;
            if (r5 != 1) goto L18;
            this.callback.onLoadCanceled(this.loadable, r4, r6, false);
            return;
        L18:
            if (r5 != 2) goto L20;
            this.callback.onLoadCompleted(this.loadable, r4, r6);     // Catch: RuntimeException -> L34
            return;
        L34:
            e = move-exception;
            Log.e(TAG, "Unexpected exception handling load completed", e);
            Loader.access$102(this.this$0, new UnexpectedLoaderException(e));
            return;
        L20:
            if (r5 != 3) goto L45;
            IOException r8 = (IOException) r12.obj;
            this.currentError = r8;
            int r13 = this.callback.onLoadError(this.loadable, r4, r6, r8);
            if (r13 != 3) goto L26;
            Loader.access$102(this.this$0, this.currentError);
            return;
        L26:
            if (r13 == 2) goto L43;
            if (r13 == 1) goto L30;
            r7 = 1 + this.errorCount;
        L30:
            this.errorCount = r7;
            start(getRetryDelayMillis());
            return;
        L43:
            return;
        L45:
            return;
        L40:
            throw ((Error) r12.obj);
        }

        public void maybeThrowError(int r3) throws IOException {
            IOException r4 = this.currentError;
            if (r4 != null) goto L5;
            return;
        L5:
            if (this.errorCount <= r3) goto L9;
            throw r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.executorThread = Thread.currentThread();     // Catch: Error -> L8 OutOfMemoryError -> L10 Exception -> L12 IOException -> L14 InterruptedException -> L33
            if (this.canceled == true) goto L20;
            TraceUtil.beginSection("load:" + this.loadable.getClass().getSimpleName());     // Catch: Error -> L8 OutOfMemoryError -> L10 Exception -> L12 IOException -> L14 InterruptedException -> L33
            this.loadable.load();     // Catch: Throwable -> L16
            TraceUtil.endSection();     // Catch: Error -> L8 OutOfMemoryError -> L10 Exception -> L12 IOException -> L14 InterruptedException -> L33
        L16:
            th = move-exception;
            TraceUtil.endSection();     // Catch: Error -> L8 OutOfMemoryError -> L10 Exception -> L12 IOException -> L14 InterruptedException -> L33
            throw th;     // Catch: Error -> L8 OutOfMemoryError -> L10 Exception -> L12 IOException -> L14 InterruptedException -> L33
        L20:
            if (this.released == true) goto L43;
            sendEmptyMessage(2);     // Catch: Error -> L8 OutOfMemoryError -> L10 Exception -> L12 IOException -> L14 InterruptedException -> L33
            return;
        L43:
            return;
        L14:
            e = move-exception;
            if (this.released == true) goto L50;
            obtainMessage(3, e).sendToTarget();
            return;
        L50:
            return;
        L10:
            e = move-exception;
            Log.e(TAG, "OutOfMemory error loading stream", e);
            if (this.released == true) goto L44;
            obtainMessage(3, new UnexpectedLoaderException(e)).sendToTarget();
            return;
        L44:
            return;
        L8:
            e = move-exception;
            Log.e(TAG, "Unexpected error loading stream", e);
            if (this.released == true) goto L26;
            obtainMessage(4, e).sendToTarget();
        L26:
            throw e;
        L33:
            Assertions.checkState(this.canceled);
            if (this.released == true) goto L48;
            sendEmptyMessage(2);
            return;
        L48:
            return;
        L12:
            e = move-exception;
            Log.e(TAG, "Unexpected exception loading stream", e);
            if (this.released == true) goto L46;
            obtainMessage(3, new UnexpectedLoaderException(e)).sendToTarget();
            return;
        }

        public void start(long r5) {
            if (Loader.access$000(this.this$0) != null) goto L5;
            boolean r3 = true;
        L6:
            Assertions.checkState(r3);
            Loader.access$002(this.this$0, this);
            if (r5 <= 0) goto L10;
            sendEmptyMessageDelayed(0, r5);
            return;
        L10:
            execute();
            return;
        L5:
            r3 = false;
            goto L6
        }
    }

    public interface Loadable {
        void cancelLoad();

        void load() throws IOException, InterruptedException;
    }

    public interface ReleaseCallback {
        void onLoaderReleased();
    }

    private static final class ReleaseTask implements Runnable {
        private final ReleaseCallback callback;

        public ReleaseTask(ReleaseCallback r3) {
            this.callback = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.callback.onLoaderReleased();
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface RetryAction {
    }

    public static final class UnexpectedLoaderException extends IOException {
        public UnexpectedLoaderException(Throwable r3) {
            super("Unexpected " + r3.getClass().getSimpleName() + ": " + r3.getMessage(), r3);
        }
    }

    public Loader(String r3) {
        this.downloadExecutorService = Util.newSingleThreadExecutor(r3);
    }

    static /* synthetic */ LoadTask access$000(Loader r3) {
        return r3.currentTask;
    }

    static /* synthetic */ LoadTask access$002(Loader r3, LoadTask r4) {
        r3.currentTask = r4;
        return r4;
    }

    static /* synthetic */ IOException access$102(Loader r3, IOException r4) {
        r3.fatalError = r4;
        return r4;
    }

    static /* synthetic */ ExecutorService access$200(Loader r3) {
        return r3.downloadExecutorService;
    }

    public void cancelLoading() {
        this.currentTask.cancel(false);
    }

    public boolean isLoading() {
        if (this.currentTask == null) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.LoaderErrorThrower
    public void maybeThrowError() throws IOException {
        maybeThrowError(Integer.MIN_VALUE);
    }

    public void release() {
        release(null);
    }

    public <T extends Loadable> long startLoading(T r9, Callback<T> r10, int r11) {
        Looper r3 = Looper.myLooper();
        if (r3 == null) goto L5;
        boolean r4 = true;
    L6:
        Assertions.checkState(r4);
        this.fatalError = null;
        long r6 = SystemClock.elapsedRealtime();
        new LoadTask(this, r3, r9, r10, r11, r6).start(0);
        return r6;
    L5:
        r4 = false;
        goto L6
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.LoaderErrorThrower
    public void maybeThrowError(int r3) throws IOException {
        IOException r4 = this.fatalError;
        if (r4 != null) goto L11;
        LoadTask<? extends Loadable> r5 = this.currentTask;
        if (r5 != null) goto L7;
        return;
    L7:
        if (r3 != Integer.MIN_VALUE) goto L9;
        r3 = r5.defaultMinRetryCount;
    L9:
        r5.maybeThrowError(r3);
        return;
    L11:
        throw r4;
    }

    public void release(@Nullable ReleaseCallback r3) {
        LoadTask<? extends Loadable> r4 = this.currentTask;
        if (r4 == null) goto L5;
        r4.cancel(true);
    L5:
        if (r3 == null) goto L7;
        this.downloadExecutorService.execute(new ReleaseTask(r3));
    L7:
        this.downloadExecutorService.shutdown();
    }
}
