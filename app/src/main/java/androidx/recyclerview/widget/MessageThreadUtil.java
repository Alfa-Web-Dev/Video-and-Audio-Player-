package androidx.recyclerview.widget;

import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
class MessageThreadUtil<T> implements ThreadUtil<T> {

    /* JADX INFO: renamed from: androidx.recyclerview.widget.MessageThreadUtil$1, reason: invalid class name */
    class AnonymousClass1 implements ThreadUtil.MainThreadCallback<T> {
        static final int ADD_TILE = 2;
        static final int REMOVE_TILE = 3;
        static final int UPDATE_ITEM_COUNT = 1;
        private final Handler mMainThreadHandler;
        private Runnable mMainThreadRunnable;
        final MessageQueue mQueue;
        final /* synthetic */ MessageThreadUtil this$0;
        final /* synthetic */ ThreadUtil.MainThreadCallback val$callback;

        AnonymousClass1(MessageThreadUtil r3, ThreadUtil.MainThreadCallback r4) {
            this.this$0 = r3;
            this.val$callback = r4;
            this.mQueue = new MessageQueue();
            this.mMainThreadHandler = new Handler(Looper.getMainLooper());
            this.mMainThreadRunnable = new RunnableC00121(this);
        }

        private void sendMessage(SyncQueueItem r3) {
            this.mQueue.sendMessage(r3);
            this.mMainThreadHandler.post(this.mMainThreadRunnable);
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.MainThreadCallback
        public void addTile(int r3, TileList.Tile<T> r4) {
            sendMessage(SyncQueueItem.obtainMessage(2, r3, r4));
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.MainThreadCallback
        public void removeTile(int r3, int r4) {
            sendMessage(SyncQueueItem.obtainMessage(3, r3, r4));
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.MainThreadCallback
        public void updateItemCount(int r3, int r4) {
            sendMessage(SyncQueueItem.obtainMessage(1, r3, r4));
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.MessageThreadUtil$2, reason: invalid class name */
    class AnonymousClass2 implements ThreadUtil.BackgroundCallback<T> {
        static final int LOAD_TILE = 3;
        static final int RECYCLE_TILE = 4;
        static final int REFRESH = 1;
        static final int UPDATE_RANGE = 2;
        private Runnable mBackgroundRunnable;
        AtomicBoolean mBackgroundRunning;
        private final Executor mExecutor;
        final MessageQueue mQueue;
        final /* synthetic */ MessageThreadUtil this$0;
        final /* synthetic */ ThreadUtil.BackgroundCallback val$callback;

        AnonymousClass2(MessageThreadUtil r3, ThreadUtil.BackgroundCallback r4) {
            this.this$0 = r3;
            this.val$callback = r4;
            this.mQueue = new MessageQueue();
            this.mExecutor = AsyncTask.THREAD_POOL_EXECUTOR;
            this.mBackgroundRunning = new AtomicBoolean(false);
            this.mBackgroundRunnable = new AnonymousClass1(this);
        }

        private void maybeExecuteBackgroundRunnable() {
            if (this.mBackgroundRunning.compareAndSet(false, true) == false) goto L6;
            this.mExecutor.execute(this.mBackgroundRunnable);
            return;
        }

        private void sendMessage(SyncQueueItem r3) {
            this.mQueue.sendMessage(r3);
            maybeExecuteBackgroundRunnable();
        }

        private void sendMessageAtFrontOfQueue(SyncQueueItem r3) {
            this.mQueue.sendMessageAtFrontOfQueue(r3);
            maybeExecuteBackgroundRunnable();
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.BackgroundCallback
        public void loadTile(int r3, int r4) {
            sendMessage(SyncQueueItem.obtainMessage(3, r3, r4));
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.BackgroundCallback
        public void recycleTile(TileList.Tile<T> r3) {
            sendMessage(SyncQueueItem.obtainMessage(4, 0, r3));
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.BackgroundCallback
        public void refresh(int r3) {
            sendMessageAtFrontOfQueue(SyncQueueItem.obtainMessage(1, r3, null));
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.BackgroundCallback
        public void updateRange(int r8, int r9, int r10, int r11, int r12) {
            sendMessageAtFrontOfQueue(SyncQueueItem.obtainMessage(2, r8, r9, r10, r11, r12, null));
        }
    }

    static class MessageQueue {
        private SyncQueueItem mRoot;

        MessageQueue() {
        }

        synchronized SyncQueueItem next() {
            monitor-enter(this);
            SyncQueueItem r3 = this.mRoot;     // Catch: Throwable -> L11
            if (r3 != null) goto L8;
            monitor-exit(this);
            return null;
        L8:
            this.mRoot = r3.next;     // Catch: Throwable -> L11
            monitor-exit(this);
            return r3;
        L11:
            th = move-exception;
            throw th;
        }

        synchronized void removeMessages(int r5) {
            monitor-enter(this);
        L23:
            SyncQueueItem r3 = this.mRoot;     // Catch: Throwable -> L8
            if (r3 == null) goto L10;
            if (r3.what != r5) goto L10;
            this.mRoot = r3.next;     // Catch: Throwable -> L8
            r3.recycle();     // Catch: Throwable -> L8
        L10:
            if (r3 == null) goto L19;
            SyncQueueItem r4 = r3.next;     // Catch: Throwable -> L8
        L12:
            if (r4 == null) goto L19;
            SyncQueueItem r6 = r4.next;     // Catch: Throwable -> L8
            if (r4.what != r5) goto L17;
            r3.next = r6;     // Catch: Throwable -> L8
            r4.recycle();     // Catch: Throwable -> L8
        L18:
            r4 = r6;
            goto L12
        L17:
            r3 = r4;
        L19:
            monitor-exit(this);
            return;
        L8:
            th = move-exception;
            throw th;
        }

        synchronized void sendMessage(SyncQueueItem r3) {
            monitor-enter(this);
            SyncQueueItem r4 = this.mRoot;     // Catch: Throwable -> L8
            if (r4 != null) goto L10;
            this.mRoot = r3;     // Catch: Throwable -> L8
            monitor-exit(this);
            return;
        L10:
            SyncQueueItem r5 = r4.next;     // Catch: Throwable -> L8
            if (r5 == null) goto L13;
            r4 = r5;
            goto L10
        L13:
            r4.next = r3;     // Catch: Throwable -> L8
            monitor-exit(this);
            return;
        L8:
            th = move-exception;
            throw th;
        }

        synchronized void sendMessageAtFrontOfQueue(SyncQueueItem r3) {
            monitor-enter(this);
            r3.next = this.mRoot;     // Catch: Throwable -> L6
            this.mRoot = r3;     // Catch: Throwable -> L6
            monitor-exit(this);
            return;
        L6:
            th = move-exception;
            throw th;
        }
    }

    static class SyncQueueItem {
        private static SyncQueueItem sPool;
        private static final Object sPoolLock = null;
        public int arg1;
        public int arg2;
        public int arg3;
        public int arg4;
        public int arg5;
        public Object data;
        SyncQueueItem next;
        public int what;

        static {
            sPoolLock = new Object();
        }

        SyncQueueItem() {
        }

        static SyncQueueItem obtainMessage(int r3, int r4, int r5, int r6, int r7, int r8, Object r9) {
            Object r10 = sPoolLock;
            monitor-enter(r10);
            SyncQueueItem r11 = sPool;     // Catch: Throwable -> L7
            if (r11 != null) goto L9;
            r11 = new SyncQueueItem();     // Catch: Throwable -> L7
        L10:
            r11.what = r3;     // Catch: Throwable -> L7
            r11.arg1 = r4;     // Catch: Throwable -> L7
            r11.arg2 = r5;     // Catch: Throwable -> L7
            r11.arg3 = r6;     // Catch: Throwable -> L7
            r11.arg4 = r7;     // Catch: Throwable -> L7
            r11.arg5 = r8;     // Catch: Throwable -> L7
            r11.data = r9;     // Catch: Throwable -> L7
            monitor-exit(r10);     // Catch: Throwable -> L7
            return r11;
        L9:
            sPool = r11.next;     // Catch: Throwable -> L7
            r11.next = null;     // Catch: Throwable -> L7
        L7:
            th = move-exception;
            throw th;
        }

        void recycle() {
            this.next = null;
            this.arg5 = 0;
            this.arg4 = 0;
            this.arg3 = 0;
            this.arg2 = 0;
            this.arg1 = 0;
            this.what = 0;
            this.data = null;
            Object r3 = sPoolLock;
            monitor-enter(r3);
            SyncQueueItem r4 = sPool;     // Catch: Throwable -> L7
            if (r4 == null) goto L9;
            this.next = r4;     // Catch: Throwable -> L7
        L9:
            sPool = this;     // Catch: Throwable -> L7
            monitor-exit(r3);     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            throw th;
        }

        static SyncQueueItem obtainMessage(int r7, int r8, int r9) {
            return obtainMessage(r7, r8, r9, 0, 0, 0, null);
        }

        static SyncQueueItem obtainMessage(int r7, int r8, Object r9) {
            return obtainMessage(r7, r8, 0, 0, 0, 0, r9);
        }
    }

    MessageThreadUtil() {
    }

    @Override // androidx.recyclerview.widget.ThreadUtil
    public ThreadUtil.BackgroundCallback<T> getBackgroundProxy(ThreadUtil.BackgroundCallback<T> r3) {
        return new AnonymousClass2(this, r3);
    }

    @Override // androidx.recyclerview.widget.ThreadUtil
    public ThreadUtil.MainThreadCallback<T> getMainThreadProxy(ThreadUtil.MainThreadCallback<T> r3) {
        return new AnonymousClass1(this, r3);
    }
}
