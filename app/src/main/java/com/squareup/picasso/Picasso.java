package com.squareup.picasso;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.widget.ImageView;
import android.widget.RemoteViews;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.internal.view.SupportMenu;
import java.io.File;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes6.dex */
public class Picasso {
    static final Handler HANDLER = null;
    static final String TAG = "Picasso";

    @SuppressLint({"StaticFieldLeak"})
    static volatile Picasso singleton;
    final Cache cache;
    private final CleanupThread cleanupThread;
    final Context context;
    final Bitmap.Config defaultBitmapConfig;
    final Dispatcher dispatcher;
    boolean indicatorsEnabled;
    private final Listener listener;
    volatile boolean loggingEnabled;
    final ReferenceQueue<Object> referenceQueue;
    private final List<RequestHandler> requestHandlers;
    private final RequestTransformer requestTransformer;
    boolean shutdown;
    final Stats stats;
    final Map<Object, Action> targetToAction;
    final Map<ImageView, DeferredRequestCreator> targetToDeferredRequestCreator;

    public static class Builder {
        private Cache cache;
        private final Context context;
        private Bitmap.Config defaultBitmapConfig;
        private Downloader downloader;
        private boolean indicatorsEnabled;
        private Listener listener;
        private boolean loggingEnabled;
        private List<RequestHandler> requestHandlers;
        private ExecutorService service;
        private RequestTransformer transformer;

        public Builder(@NonNull Context r3) {
            if (r3 == null) goto L7;
            this.context = r3.getApplicationContext();
            return;
        L7:
            throw new IllegalArgumentException("Context must not be null.");
        }

        public Builder addRequestHandler(@NonNull RequestHandler r3) {
            if (r3 == null) goto L13;
            if (this.requestHandlers != null) goto L7;
            this.requestHandlers = new ArrayList();
        L7:
            if (this.requestHandlers.contains(r3) == true) goto L11;
            this.requestHandlers.add(r3);
            return this;
        L11:
            throw new IllegalStateException("RequestHandler already registered.");
        L13:
            throw new IllegalArgumentException("RequestHandler must not be null.");
        }

        public Picasso build() {
            Context r3 = this.context;
            if (this.downloader != null) goto L6;
            this.downloader = new OkHttp3Downloader(r3);
        L6:
            if (this.cache != null) goto L9;
            this.cache = new LruCache(r3);
        L9:
            if (this.service != null) goto L12;
            this.service = new PicassoExecutorService();
        L12:
            if (this.transformer != null) goto L14;
            this.transformer = RequestTransformer.IDENTITY;
        L14:
            Stats r6 = new Stats(this.cache);
            return new Picasso(r3, new Dispatcher(r3, this.service, Picasso.HANDLER, this.downloader, this.cache, r6), this.cache, this.listener, this.transformer, this.requestHandlers, r6, this.defaultBitmapConfig, this.indicatorsEnabled, this.loggingEnabled);
        }

        public Builder defaultBitmapConfig(@NonNull Bitmap.Config r3) {
            if (r3 == null) goto L6;
            this.defaultBitmapConfig = r3;
            return this;
        L6:
            throw new IllegalArgumentException("Bitmap config must not be null.");
        }

        public Builder downloader(@NonNull Downloader r3) {
            if (r3 == null) goto L10;
            if (this.downloader != null) goto L8;
            this.downloader = r3;
            return this;
        L8:
            throw new IllegalStateException("Downloader already set.");
        L10:
            throw new IllegalArgumentException("Downloader must not be null.");
        }

        public Builder executor(@NonNull ExecutorService r3) {
            if (r3 == null) goto L10;
            if (this.service != null) goto L8;
            this.service = r3;
            return this;
        L8:
            throw new IllegalStateException("Executor service already set.");
        L10:
            throw new IllegalArgumentException("Executor service must not be null.");
        }

        public Builder indicatorsEnabled(boolean r3) {
            this.indicatorsEnabled = r3;
            return this;
        }

        public Builder listener(@NonNull Listener r3) {
            if (r3 == null) goto L10;
            if (this.listener != null) goto L8;
            this.listener = r3;
            return this;
        L8:
            throw new IllegalStateException("Listener already set.");
        L10:
            throw new IllegalArgumentException("Listener must not be null.");
        }

        public Builder loggingEnabled(boolean r3) {
            this.loggingEnabled = r3;
            return this;
        }

        public Builder memoryCache(@NonNull Cache r3) {
            if (r3 == null) goto L10;
            if (this.cache != null) goto L8;
            this.cache = r3;
            return this;
        L8:
            throw new IllegalStateException("Memory cache already set.");
        L10:
            throw new IllegalArgumentException("Memory cache must not be null.");
        }

        public Builder requestTransformer(@NonNull RequestTransformer r3) {
            if (r3 == null) goto L10;
            if (this.transformer != null) goto L8;
            this.transformer = r3;
            return this;
        L8:
            throw new IllegalStateException("Transformer already set.");
        L10:
            throw new IllegalArgumentException("Transformer must not be null.");
        }
    }

    private static class CleanupThread extends Thread {
        private final Handler handler;
        private final ReferenceQueue<Object> referenceQueue;

        CleanupThread(ReferenceQueue<Object> r3, Handler r4) {
            this.referenceQueue = r3;
            this.handler = r4;
            setDaemon(true);
            setName("Picasso-refQueue");
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Process.setThreadPriority(10);
        L13:
            Action.RequestWeakReference r3 = (Action.RequestWeakReference) this.referenceQueue.remove(1000);     // Catch: Exception -> L6 InterruptedException -> L12
            Message r4 = this.handler.obtainMessage();     // Catch: Exception -> L6 InterruptedException -> L12
            if (r3 != null) goto L5;
            r4.recycle();     // Catch: Exception -> L6 InterruptedException -> L12
            goto L13
        L5:
            r4.what = 3;     // Catch: Exception -> L6 InterruptedException -> L12
            r4.obj = r3.action;     // Catch: Exception -> L6 InterruptedException -> L12
            this.handler.sendMessage(r4);     // Catch: Exception -> L6 InterruptedException -> L12
            goto L13
        L6:
            e = move-exception;
            this.handler.post(new AnonymousClass1(this, e));
            return;
        }

        void shutdown() {
            interrupt();
        }
    }

    public interface Listener {
        void onImageLoadFailed(Picasso r3, Uri r4, Exception r5);
    }

    public static final enum LoadedFrom extends Enum<LoadedFrom> {
        private static final /* synthetic */ LoadedFrom[] $VALUES = null;
        public static final LoadedFrom DISK = null;
        public static final LoadedFrom MEMORY = null;
        public static final LoadedFrom NETWORK = null;
        final int debugColor;

        static {
            LoadedFrom r3 = new LoadedFrom("MEMORY", 0, -16711936);
            MEMORY = r3;
            LoadedFrom r4 = new LoadedFrom("DISK", 1, -16776961);
            DISK = r4;
            LoadedFrom r5 = new LoadedFrom("NETWORK", 2, SupportMenu.CATEGORY_MASK);
            NETWORK = r5;
            $VALUES = new LoadedFrom[]{r3, r4, r5};
        }

        private LoadedFrom(String r3, int r4, int r5) {
            super(r3, r4);
            this.debugColor = r5;
        }

        public static LoadedFrom valueOf(String r3) {
            return (LoadedFrom) Enum.valueOf(LoadedFrom.class, r3);
        }

        public static LoadedFrom[] values() {
            return (LoadedFrom[]) $VALUES.clone();
        }
    }

    public static final enum Priority extends Enum<Priority> {
        private static final /* synthetic */ Priority[] $VALUES = null;
        public static final Priority HIGH = null;
        public static final Priority LOW = null;
        public static final Priority NORMAL = null;

        static {
            Priority r3 = new Priority("LOW", 0);
            LOW = r3;
            Priority r4 = new Priority("NORMAL", 1);
            NORMAL = r4;
            Priority r5 = new Priority("HIGH", 2);
            HIGH = r5;
            $VALUES = new Priority[]{r3, r4, r5};
        }

        private Priority(String r3, int r4) {
            super(r3, r4);
        }

        public static Priority valueOf(String r3) {
            return (Priority) Enum.valueOf(Priority.class, r3);
        }

        public static Priority[] values() {
            return (Priority[]) $VALUES.clone();
        }
    }

    public interface RequestTransformer {
        public static final RequestTransformer IDENTITY = null;

        static {
            IDENTITY = new AnonymousClass1();
        }

        Request transformRequest(Request r3);
    }

    static {
        final Looper r3 = Looper.getMainLooper();
        HANDLER = new AnonymousClass1(r3);
        singleton = null;
    }

    Picasso(Context r3, Dispatcher r4, Cache r5, Listener r6, RequestTransformer r7, List<RequestHandler> r8, Stats r9, Bitmap.Config r10, boolean r11, boolean r12) {
        this.context = r3;
        this.dispatcher = r4;
        this.cache = r5;
        this.listener = r6;
        this.requestTransformer = r7;
        this.defaultBitmapConfig = r10;
        if (r8 == null) goto L5;
        int r13 = r8.size();
    L6:
        ArrayList r14 = new ArrayList(r13 + 7);
        r14.add(new ResourceRequestHandler(r3));
        if (r8 == null) goto L9;
        r14.addAll(r8);
    L9:
        r14.add(new ContactsPhotoRequestHandler(r3));
        r14.add(new MediaStoreRequestHandler(r3));
        r14.add(new ContentStreamRequestHandler(r3));
        r14.add(new AssetRequestHandler(r3));
        r14.add(new FileRequestHandler(r3));
        r14.add(new NetworkRequestHandler(r4.downloader, r9));
        this.requestHandlers = Collections.unmodifiableList(r14);
        this.stats = r9;
        this.targetToAction = new WeakHashMap();
        this.targetToDeferredRequestCreator = new WeakHashMap();
        this.indicatorsEnabled = r11;
        this.loggingEnabled = r12;
        ReferenceQueue<Object> r15 = new ReferenceQueue();
        this.referenceQueue = r15;
        CleanupThread r16 = new CleanupThread(r15, HANDLER);
        this.cleanupThread = r16;
        r16.start();
        return;
    L5:
        r13 = 0;
        goto L6
    }

    private void deliverAction(Bitmap r3, LoadedFrom r4, Action r5, Exception r6) {
        if (r5.isCancelled() == false) goto L6;
        return;
    L6:
        if (r5.willReplay() == true) goto L9;
        this.targetToAction.remove(r5.getTarget());
    L9:
        if (r3 == null) goto L17;
        if (r4 == null) goto L16;
        r5.complete(r3, r4);
        if (this.loggingEnabled == false) goto L21;
        Utils.log("Main", "completed", r5.request.logId(), "from " + r4);
        return;
    L21:
        return;
    L16:
        throw new AssertionError("LoadedFrom cannot be null.");
    L17:
        r5.error(r6);
        if (this.loggingEnabled == false) goto L22;
        Utils.log("Main", "errored", r5.request.logId(), r6.getMessage());
        return;
    }

    public static Picasso get() {
        if (singleton != null) goto L20;
        monitor-enter(Picasso.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (singleton != null) goto L15;
        Context r3 = PicassoProvider.context;     // Catch: Throwable -> L11
        if (r3 == null) goto L14;
        singleton = new Builder(r3).build();     // Catch: Throwable -> L11
        goto L15
    L14:
        throw new IllegalStateException("context == null");     // Catch: Throwable -> L11
    L15:
        monitor-exit(Picasso.class);     // Catch: Throwable -> L11
    L20:
        return singleton;
    }

    public static void setSingletonInstance(@NonNull Picasso r3) {
        if (r3 == null) goto L17;
        monitor-enter(Picasso.class);
    L10:
        th = move-exception;
        throw th;
    L6:
        if (singleton != null) goto L13;
        singleton = r3;     // Catch: Throwable -> L10
        monitor-exit(Picasso.class);     // Catch: Throwable -> L10
        return;
    L13:
        throw new IllegalStateException("Singleton instance already exists.");     // Catch: Throwable -> L10
    L17:
        throw new IllegalArgumentException("Picasso must not be null.");
    }

    public boolean areIndicatorsEnabled() {
        return this.indicatorsEnabled;
    }

    void cancelExistingRequest(Object r3) {
        Utils.checkMain();
        Action r4 = this.targetToAction.remove(r3);
        if (r4 == null) goto L6;
        r4.cancel();
        this.dispatcher.dispatchCancel(r4);
    L6:
        if ((r3 instanceof ImageView) == false) goto L11;
        Map<ImageView, DeferredRequestCreator> r5 = this.targetToDeferredRequestCreator;
        DeferredRequestCreator r6 = r5.remove((ImageView) r3);
        if (r6 == null) goto L12;
        r6.cancel();
        return;
    L12:
        return;
    }

    public void cancelRequest(@NonNull ImageView r3) {
        if (r3 == null) goto L6;
        cancelExistingRequest(r3);
        return;
    L6:
        throw new IllegalArgumentException("view cannot be null.");
    }

    public void cancelTag(@NonNull Object r7) {
        Utils.checkMain();
        if (r7 == null) goto L18;
        ArrayList r3 = new ArrayList(this.targetToAction.values());
        int r4 = r3.size();
        int r5 = 0;
        int r6 = 0;
    L5:
        if (r6 >= r4) goto L10;
        Action r8 = (Action) r3.get(r6);
        if (r7.equals(r8.getTag()) == false) goto L9;
        cancelExistingRequest(r8.getTarget());
    L9:
        r6 = r6 + 1;
        goto L5
    L10:
        ArrayList r9 = new ArrayList(this.targetToDeferredRequestCreator.values());
        int r10 = r9.size();
    L11:
        if (r5 >= r10) goto L16;
        DeferredRequestCreator r11 = (DeferredRequestCreator) r9.get(r5);
        if (r7.equals(r11.getTag()) == false) goto L15;
        r11.cancel();
    L15:
        r5 = r5 + 1;
        goto L11
    L16:
        return;
    L18:
        throw new IllegalArgumentException("Cannot cancel requests with null tag.");
    }

    void complete(BitmapHunter r8) {
        Action r3 = r8.getAction();
        List<Action> r4 = r8.getActions();
        int r5 = 0;
        if (r4 != null) goto L5;
    L7:
        boolean r6 = false;
    L8:
        if (r3 != null) goto L12;
        if (r6 == true) goto L12;
        return;
    L12:
        Uri r7 = r8.getData().uri;
        Exception r9 = r8.getException();
        Bitmap r10 = r8.getResult();
        LoadedFrom r11 = r8.getLoadedFrom();
        if (r3 == null) goto L15;
        deliverAction(r10, r11, r3, r9);
    L15:
        if (r6 == false) goto L19;
        int r12 = r4.size();
    L17:
        if (r5 >= r12) goto L19;
        deliverAction(r10, r11, r4.get(r5), r9);
        r5 = r5 + 1;
    L19:
        Listener r13 = this.listener;
        if (r13 == null) goto L25;
        if (r9 == null) goto L26;
        r13.onImageLoadFailed(this, r7, r9);
        return;
    L26:
        return;
    L25:
        return;
    L5:
        if (r4.isEmpty() == true) goto L7;
        r6 = true;
        goto L8
    }

    void defer(ImageView r3, DeferredRequestCreator r4) {
        if (this.targetToDeferredRequestCreator.containsKey(r3) == false) goto L5;
        cancelExistingRequest(r3);
    L5:
        this.targetToDeferredRequestCreator.put(r3, r4);
    }

    void enqueueAndSubmit(Action r3) {
        Object r4 = r3.getTarget();
        if (r4 != null) goto L5;
    L7:
        submit(r3);
        return;
    L5:
        if (this.targetToAction.get(r4) == r3) goto L7;
        cancelExistingRequest(r4);
        this.targetToAction.put(r4, r3);
        goto L7
    }

    List<RequestHandler> getRequestHandlers() {
        return this.requestHandlers;
    }

    public StatsSnapshot getSnapshot() {
        return this.stats.createSnapshot();
    }

    public void invalidate(@Nullable Uri r3) {
        if (r3 == null) goto L5;
        this.cache.clearKeyUri(r3.toString());
        return;
    }

    public boolean isLoggingEnabled() {
        return this.loggingEnabled;
    }

    public RequestCreator load(@Nullable Uri r3) {
        return new RequestCreator(this, r3, 0);
    }

    public void pauseTag(@NonNull Object r3) {
        if (r3 == null) goto L6;
        this.dispatcher.dispatchPauseTag(r3);
        return;
    L6:
        throw new IllegalArgumentException("tag == null");
    }

    Bitmap quickMemoryCacheCheck(String r3) {
        Bitmap r4 = this.cache.get(r3);
        if (r4 == null) goto L6;
        this.stats.dispatchCacheHit();
        return r4;
    L6:
        this.stats.dispatchCacheMiss();
        return r4;
    }

    void resumeAction(Action r5) {
        if (MemoryPolicy.shouldReadFromMemoryCache(r5.memoryPolicy) == false) goto L5;
        Bitmap r3 = quickMemoryCacheCheck(r5.getKey());
    L7:
        if (r3 == null) goto L12;
        LoadedFrom r4 = LoadedFrom.MEMORY;
        deliverAction(r3, r4, r5, null);
        if (this.loggingEnabled == false) goto L16;
        Utils.log("Main", "completed", r5.request.logId(), "from " + r4);
        return;
    L16:
        return;
    L12:
        enqueueAndSubmit(r5);
        if (this.loggingEnabled == false) goto L17;
        Utils.log("Main", "resumed", r5.request.logId());
        return;
    L17:
        return;
    L5:
        r3 = null;
        goto L7
    }

    public void resumeTag(@NonNull Object r3) {
        if (r3 == null) goto L6;
        this.dispatcher.dispatchResumeTag(r3);
        return;
    L6:
        throw new IllegalArgumentException("tag == null");
    }

    public void setIndicatorsEnabled(boolean r3) {
        this.indicatorsEnabled = r3;
    }

    public void setLoggingEnabled(boolean r3) {
        this.loggingEnabled = r3;
    }

    public void shutdown() {
        if (this == singleton) goto L14;
        if (this.shutdown == false) goto L7;
        return;
    L7:
        this.cache.clear();
        this.cleanupThread.shutdown();
        this.stats.shutdown();
        this.dispatcher.shutdown();
        Iterator<DeferredRequestCreator> r3 = this.targetToDeferredRequestCreator.values().iterator();
    L9:
        if (r3.hasNext() == false) goto L11;
        r3.next().cancel();
        goto L9
    L11:
        this.targetToDeferredRequestCreator.clear();
        this.shutdown = true;
        return;
    L14:
        throw new UnsupportedOperationException("Default singleton instance cannot be shutdown.");
    }

    void submit(Action r3) {
        this.dispatcher.dispatchSubmit(r3);
    }

    Request transformRequest(Request r4) {
        Request r3 = this.requestTransformer.transformRequest(r4);
        if (r3 == null) goto L6;
        return r3;
    L6:
        throw new IllegalStateException("Request transformer " + this.requestTransformer.getClass().getCanonicalName() + " returned null for " + r4);
    }

    public void invalidate(@Nullable String r3) {
        if (r3 == null) goto L5;
        invalidate(Uri.parse(r3));
        return;
    }

    public RequestCreator load(@Nullable String r3) {
        if (r3 != null) goto L6;
        return new RequestCreator(this, null, 0);
    L6:
        if (r3.trim().length() == 0) goto L10;
        return load(Uri.parse(r3));
    L10:
        throw new IllegalArgumentException("Path must not be empty.");
    }

    public void cancelRequest(@NonNull Target r3) {
        if (r3 == null) goto L6;
        cancelExistingRequest(r3);
        return;
    L6:
        throw new IllegalArgumentException("target cannot be null.");
    }

    public void invalidate(@NonNull File r3) {
        if (r3 == null) goto L6;
        invalidate(Uri.fromFile(r3));
        return;
    L6:
        throw new IllegalArgumentException("file == null");
    }

    public void cancelRequest(@NonNull RemoteViews r3, @IdRes int r4) {
        if (r3 == null) goto L6;
        cancelExistingRequest(new RemoteViewsAction.RemoteViewsTarget(r3, r4));
        return;
    L6:
        throw new IllegalArgumentException("remoteViews cannot be null.");
    }

    public RequestCreator load(@NonNull File r3) {
        if (r3 != null) goto L6;
        return new RequestCreator(this, null, 0);
    L6:
        return load(Uri.fromFile(r3));
    }

    public RequestCreator load(@DrawableRes int r3) {
        if (r3 == 0) goto L6;
        return new RequestCreator(this, null, r3);
    L6:
        throw new IllegalArgumentException("Resource ID must not be zero.");
    }
}
