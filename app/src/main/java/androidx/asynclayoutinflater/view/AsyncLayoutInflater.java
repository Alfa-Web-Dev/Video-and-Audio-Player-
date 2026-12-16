package androidx.asynclayoutinflater.view;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import androidx.core.util.Pools;
import java.util.concurrent.ArrayBlockingQueue;

/* JADX INFO: loaded from: classes.dex */
public final class AsyncLayoutInflater {
    private static final String TAG = "AsyncLayoutInflater";
    Handler mHandler;
    private Handler.Callback mHandlerCallback;
    InflateThread mInflateThread;
    LayoutInflater mInflater;

    private static class BasicInflater extends LayoutInflater {
        private static final String[] sClassPrefixList = null;

        static {
            sClassPrefixList = new String[]{"android.widget.", "android.webkit.", "android.app."};
        }

        BasicInflater(Context r3) {
            super(r3);
        }

        @Override // android.view.LayoutInflater
        public LayoutInflater cloneInContext(Context r3) {
            return new BasicInflater(r3);
        }

        @Override // android.view.LayoutInflater
        protected View onCreateView(String r5, AttributeSet r6) throws ClassNotFoundException {
            String[] r3 = sClassPrefixList;
            int r4 = r3.length;
            int r7 = 0;
        L3:
            if (r7 >= r4) goto L10;
            View r8 = createView(r5, r3[r7], r6);     // Catch: ClassNotFoundException -> L11
            if (r8 == null) goto L8;
            return r8;
        L8:
            r7 = r7 + 1;
            goto L3
        L10:
            return super.onCreateView(r5, r6);
        }
    }

    private static class InflateRequest {
        OnInflateFinishedListener callback;
        AsyncLayoutInflater inflater;
        ViewGroup parent;
        int resid;
        View view;

        InflateRequest() {
        }
    }

    private static class InflateThread extends Thread {
        private static final InflateThread sInstance = null;
        private ArrayBlockingQueue<InflateRequest> mQueue;
        private Pools.SynchronizedPool<InflateRequest> mRequestPool;

        static {
            InflateThread r3 = new InflateThread();
            sInstance = r3;
            r3.start();
        }

        private InflateThread() {
            this.mQueue = new ArrayBlockingQueue(10);
            this.mRequestPool = new Pools.SynchronizedPool(10);
        }

        public static InflateThread getInstance() {
            return sInstance;
        }

        public void enqueue(InflateRequest r3) {
            this.mQueue.put(r3);     // Catch: InterruptedException -> L4
            return;
        L4:
            e = move-exception;
            throw new RuntimeException("Failed to enqueue async inflate request", e);
        }

        public InflateRequest obtainRequest() {
            InflateRequest r3 = this.mRequestPool.acquire();
            if (r3 == null) goto L5;
            return r3;
        L5:
            return new InflateRequest();
        }

        public void releaseRequest(InflateRequest r3) {
            r3.callback = null;
            r3.inflater = null;
            r3.parent = null;
            r3.resid = 0;
            r3.view = null;
            this.mRequestPool.release(r3);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
        L2:
            runInner();
            goto L2
        }

        public void runInner() {
            InflateRequest r3 = this.mQueue.take();     // Catch: InterruptedException -> L11
            r3.view = r3.inflater.mInflater.inflate(r3.resid, r3.parent, false);     // Catch: RuntimeException -> L7
        L9:
            Message.obtain(r3.inflater.mHandler, 0, r3).sendToTarget();
            return;
        L7:
            e = move-exception;
            Log.w(AsyncLayoutInflater.TAG, "Failed to inflate resource in the background! Retrying on the UI thread", e);
        L11:
            e = move-exception;
            Log.w(AsyncLayoutInflater.TAG, e);
        }
    }

    public interface OnInflateFinishedListener {
        void onInflateFinished(@NonNull View r3, @LayoutRes int r4, @Nullable ViewGroup r5);
    }

    public AsyncLayoutInflater(@NonNull Context r3) {
        this.mHandlerCallback = new AnonymousClass1(this);
        this.mInflater = new BasicInflater(r3);
        this.mHandler = new Handler(this.mHandlerCallback);
        this.mInflateThread = InflateThread.getInstance();
    }

    @UiThread
    public void inflate(@LayoutRes int r3, @Nullable ViewGroup r4, @NonNull OnInflateFinishedListener r5) {
        if (r5 == null) goto L6;
        InflateRequest r6 = this.mInflateThread.obtainRequest();
        r6.inflater = this;
        r6.resid = r3;
        r6.parent = r4;
        r6.callback = r5;
        this.mInflateThread.enqueue(r6);
        return;
    L6:
        throw new NullPointerException("callback argument may not be null!");
    }
}
