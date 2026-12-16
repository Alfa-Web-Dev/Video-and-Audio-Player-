package androidx.media3.exoplayer.upstream;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.TraceUtil;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.util.ReleasableExecutor;
import com.google.common.base.Preconditions;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class Loader implements LoaderErrorThrower {
    private static final int ACTION_TYPE_DONT_RETRY = 2;
    private static final int ACTION_TYPE_DONT_RETRY_FATAL = 3;
    private static final int ACTION_TYPE_RETRY = 0;
    private static final int ACTION_TYPE_RETRY_AND_RESET_ERROR_COUNT = 1;
    public static final LoadErrorAction DONT_RETRY = null;
    public static final LoadErrorAction DONT_RETRY_FATAL = null;
    public static final LoadErrorAction RETRY = null;
    public static final LoadErrorAction RETRY_RESET_ERROR_COUNT = null;
    private static final String THREAD_NAME_PREFIX = "ExoPlayer:Loader:";

    @Nullable
    private LoadTask<? extends Loadable> currentTask;
    private final ReleasableExecutor downloadExecutor;

    @Nullable
    private IOException fatalError;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.upstream.Loader$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public interface Callback<T extends Loadable> {
        void onLoadCanceled(T r3, long r4, long r5, boolean r6);

        void onLoadCompleted(T r3, long r4, long r5);

        LoadErrorAction onLoadError(T r3, long r4, long r5, IOException r6, int r7);

        default void onLoadStarted(T r3, long r4, long r5, int r6) {
        }
    }

    public static final class LoadErrorAction {
        private final long retryDelayMillis;
        private final int type;

        /* synthetic */ LoadErrorAction(int r3, long r4, AnonymousClass1 r5) {
            this(r3, r4);
        }

        static /* synthetic */ int access$300(LoadErrorAction r3) {
            return r3.type;
        }

        static /* synthetic */ long access$400(LoadErrorAction r3) {
            return r3.retryDelayMillis;
        }

        public boolean isRetry() {
            int r3 = this.type;
            if (r3 == 0) goto L8;
            if (r3 == 1) goto L8;
            return false;
        L8:
            return true;
        }

        private LoadErrorAction(int r3, long r4) {
            this.type = r3;
            this.retryDelayMillis = r4;
        }
    }

    @SuppressLint({"HandlerLeak"})
    private final class LoadTask<T extends Loadable> extends Handler implements Runnable {
        private static final int MSG_FATAL_ERROR = 4;
        private static final int MSG_FINISH = 2;
        private static final int MSG_IO_EXCEPTION = 3;
        private static final int MSG_START = 1;
        private static final String TAG = "LoadTask";

        @Nullable
        private Callback<T> callback;
        private boolean canceled;

        @Nullable
        private IOException currentError;
        public final int defaultMinRetryCount;
        private int errorCount;

        @Nullable
        private Thread executorThread;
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
            long r3 = SystemClock.elapsedRealtime();
            long r4 = r3 - this.startTimeMs;
            ((Callback) Preconditions.t(this.callback)).onLoadStarted(this.loadable, r3, r4, this.errorCount);
            this.currentError = null;
            Loader.access$500(this.this$0).execute((Runnable) Preconditions.t(Loader.access$100(this.this$0)));
        }

        private void finish() {
            Loader.access$102(this.this$0, null);
        }

        private long getRetryDelayMillis() {
            return Math.min((this.errorCount - 1) * 1000, 5000);
        }

        public void cancel(boolean r9) {
            this.released = r9;
            this.currentError = null;
            if (hasMessages(1) == false) goto L7;
            this.canceled = true;
            removeMessages(1);
            if (r9 == true) goto L14;
            sendEmptyMessage(2);
        L14:
            if (r9 == false) goto L21;
            finish();
            long r3 = SystemClock.elapsedRealtime();
            ((Callback) Preconditions.t(this.callback)).onLoadCanceled(this.loadable, r3, r3 - this.startTimeMs, true);
            this.callback = null;
            return;
        L21:
            return;
        L7:
            monitor-enter(this);
            this.canceled = true;     // Catch: Throwable -> L11
            this.loadable.cancelLoad();     // Catch: Throwable -> L11
            Thread r4 = this.executorThread;     // Catch: Throwable -> L11
            if (r4 == null) goto L13;
            r4.interrupt();     // Catch: Throwable -> L11
        L13:
            monitor-exit(this);     // Catch: Throwable -> L11
        L11:
            th = move-exception;
            throw th;
        }

        @Override // android.os.Handler
        public void handleMessage(Message r13) {
            if (this.released == true) goto L45;
            int r3 = r13.what;
            if (r3 != 1) goto L10;
            execute();
            return;
        L10:
            if (r3 == 4) goto L41;
            finish();
            long r5 = SystemClock.elapsedRealtime();
            long r7 = r5 - this.startTimeMs;
            Callback r4 = (Callback) Preconditions.t(this.callback);
            if (this.canceled == false) goto L15;
            r4.onLoadCanceled(this.loadable, r5, r7, false);
            return;
        L15:
            int r6 = r13.what;
            if (r6 != 2) goto L18;
            r4.onLoadCompleted(this.loadable, r5, r7);     // Catch: RuntimeException -> L37
            return;
        L37:
            e = move-exception;
            Log.e(TAG, "Unexpected exception handling load completed", e);
            Loader.access$202(this.this$0, new UnexpectedLoaderException(e));
            return;
        L18:
            if (r6 != 3) goto L46;
            IOException r9 = (IOException) r13.obj;
            this.currentError = r9;
            int r10 = this.errorCount + 1;
            this.errorCount = r10;
            LoadErrorAction r14 = r4.onLoadError(this.loadable, r5, r7, r9, r10);
            if (LoadErrorAction.access$300(r14) != 3) goto L25;
            Loader.access$202(this.this$0, this.currentError);
            return;
        L25:
            if (LoadErrorAction.access$300(r14) != 2) goto L27;
            return;
        L27:
            if (LoadErrorAction.access$300(r14) != 1) goto L30;
            this.errorCount = 1;
        L30:
            if (LoadErrorAction.access$400(r14) == (-9223372036854775807L)) goto L32;
            long r8 = LoadErrorAction.access$400(r14);
        L33:
            start(r8);
            return;
        L32:
            r8 = getRetryDelayMillis();
            goto L33
        L46:
            return;
        L41:
            throw ((Error) r13.obj);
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
            monitor-enter(this);     // Catch: Error -> L10 OutOfMemoryError -> L12 Exception -> L14 IOException -> L16
            boolean r3 = this.canceled;     // Catch: Throwable -> L32
            this.executorThread = Thread.currentThread();     // Catch: Throwable -> L32
            monitor-exit(this);     // Catch: Throwable -> L32
            if (r3 == true) goto L21;
            TraceUtil.beginSection("load:" + this.loadable.getClass().getSimpleName());     // Catch: Error -> L10 OutOfMemoryError -> L12 Exception -> L14 IOException -> L16
            this.loadable.load();     // Catch: Throwable -> L18
            TraceUtil.endSection();     // Catch: Error -> L10 OutOfMemoryError -> L12 Exception -> L14 IOException -> L16
        L18:
            th = move-exception;
            TraceUtil.endSection();     // Catch: Error -> L10 OutOfMemoryError -> L12 Exception -> L14 IOException -> L16
            throw th;     // Catch: Error -> L10 OutOfMemoryError -> L12 Exception -> L14 IOException -> L16
        L21:
            monitor-enter(this);     // Catch: Error -> L10 OutOfMemoryError -> L12 Exception -> L14 IOException -> L16
            this.executorThread = null;     // Catch: Throwable -> L29
            Thread.interrupted();     // Catch: Throwable -> L29
            monitor-exit(this);     // Catch: Throwable -> L29
            if (this.released == true) goto L56;
            sendEmptyMessage(2);     // Catch: Error -> L10 OutOfMemoryError -> L12 Exception -> L14 IOException -> L16
            return;
        L56:
            return;
        L29:
            th = move-exception;
            throw th;     // Catch: Error -> L10 OutOfMemoryError -> L12 Exception -> L14 IOException -> L16
        L32:
            th = move-exception;
            throw th;     // Catch: Error -> L10 OutOfMemoryError -> L12 Exception -> L14 IOException -> L16
        L16:
            e = move-exception;
            if (this.released == true) goto L61;
            obtainMessage(3, e).sendToTarget();
            return;
        L61:
            return;
        L10:
            e = move-exception;
            if (this.released == true) goto L38;
            Log.e(TAG, "Unexpected error loading stream", e);
            obtainMessage(4, e).sendToTarget();
        L38:
            throw e;
        L14:
            e = move-exception;
            if (this.released == true) goto L59;
            Log.e(TAG, "Unexpected exception loading stream", e);
            obtainMessage(3, new UnexpectedLoaderException(e)).sendToTarget();
            return;
        L59:
            return;
        L12:
            e = move-exception;
            if (this.released == true) goto L57;
            Log.e(TAG, "OutOfMemory error loading stream", e);
            obtainMessage(3, new UnexpectedLoaderException(e)).sendToTarget();
            return;
        }

        public void start(long r5) {
            if (Loader.access$100(this.this$0) != null) goto L5;
            boolean r3 = true;
        L6:
            Preconditions.z(r3);
            Loader.access$102(this.this$0, this);
            if (r5 <= 0) goto L10;
            sendEmptyMessageDelayed(1, r5);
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

        void load() throws IOException;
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

    public static final class UnexpectedLoaderException extends IOException {
        public UnexpectedLoaderException(Throwable r4) {
            StringBuilder r3 = new StringBuilder();
            r3.append("Unexpected ");
            r3.append(r4.getClass().getSimpleName());
            if (r4.getMessage() == null) goto L5;
            String r5 = ": " + r4.getMessage();
        L6:
            r3.append(r5);
            super(r3.toString(), r4);
            return;
        L5:
            r5 = "";
            goto L6
        }
    }

    static {
        long r3 = -9223372036854775807L;
        RETRY = createRetryAction(false, -9223372036854775807L);
        RETRY_RESET_ERROR_COUNT = createRetryAction(true, -9223372036854775807L);
        AnonymousClass1 r4 = null;
        DONT_RETRY = new LoadErrorAction(2, r3, r4);
        DONT_RETRY_FATAL = new LoadErrorAction(3, r3, r4);
    }

    public Loader(String r3) {
        this(ReleasableExecutor.from(Util.newSingleThreadExecutor(THREAD_NAME_PREFIX + r3), new d()));
    }

    static /* synthetic */ LoadTask access$100(Loader r3) {
        return r3.currentTask;
    }

    static /* synthetic */ LoadTask access$102(Loader r3, LoadTask r4) {
        r3.currentTask = r4;
        return r4;
    }

    static /* synthetic */ IOException access$202(Loader r3, IOException r4) {
        r3.fatalError = r4;
        return r4;
    }

    static /* synthetic */ ReleasableExecutor access$500(Loader r3) {
        return r3.downloadExecutor;
    }

    public static LoadErrorAction createRetryAction(boolean r3, long r4) {
        int r5 = r3 ? 1 : 0;
        return new LoadErrorAction(r5, r4, null);
    }

    public void cancelLoading() {
        ((LoadTask) Preconditions.t(this.currentTask)).cancel(false);
    }

    public void clearFatalError() {
        this.fatalError = null;
    }

    public boolean hasFatalError() {
        if (this.fatalError == null) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean isLoading() {
        if (this.currentTask == null) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // androidx.media3.exoplayer.upstream.LoaderErrorThrower
    public void maybeThrowError() throws IOException {
        maybeThrowError(Integer.MIN_VALUE);
    }

    public void release() {
        release(null);
    }

    public <T extends Loadable> long startLoading(T r10, Callback<T> r11, int r12) {
        Looper r3 = (Looper) Preconditions.t(Looper.myLooper());
        this.fatalError = null;
        long r7 = SystemClock.elapsedRealtime();
        new LoadTask(this, r3, r10, r11, r12, r7).start(0);
        return r7;
    }

    @Override // androidx.media3.exoplayer.upstream.LoaderErrorThrower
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
        this.downloadExecutor.execute(new ReleaseTask(r3));
    L7:
        this.downloadExecutor.release();
    }

    public Loader(ReleasableExecutor r3) {
        this.downloadExecutor = r3;
    }
}
