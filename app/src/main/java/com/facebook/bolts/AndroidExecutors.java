package com.facebook.bolts;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00052\u00020\u0001:\u0002\u0005\u0006B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/facebook/bolts/AndroidExecutors;", "", "()V", "uiThread", "Ljava/util/concurrent/Executor;", "Companion", "UIThreadExecutor", "facebook-bolts_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AndroidExecutors {
    private static final int CORE_POOL_SIZE = 0;
    private static final int CPU_COUNT = 0;

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    private static final AndroidExecutors INSTANCE = null;
    private static final long KEEP_ALIVE_TIME = 1;
    private static final int MAX_POOL_SIZE = 0;

    @NotNull
    private final Executor uiThread;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u000b\u001a\u00020\fH\u0007J\b\u0010\r\u001a\u00020\u000eH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/facebook/bolts/AndroidExecutors$Companion;", "", "()V", "CORE_POOL_SIZE", "", "CPU_COUNT", "INSTANCE", "Lcom/facebook/bolts/AndroidExecutors;", "KEEP_ALIVE_TIME", "", "MAX_POOL_SIZE", "newCachedThreadPool", "Ljava/util/concurrent/ExecutorService;", "uiThread", "Ljava/util/concurrent/Executor;", "facebook-bolts_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        @JvmStatic
        @NotNull
        public final ExecutorService newCachedThreadPool() {
            ThreadPoolExecutor r3 = new ThreadPoolExecutor(AndroidExecutors.access$getCORE_POOL_SIZE$cp(), AndroidExecutors.access$getMAX_POOL_SIZE$cp(), 1, TimeUnit.SECONDS, new LinkedBlockingQueue());
            r3.allowCoreThreadTimeOut(true);
            return r3;
        }

        @JvmStatic
        @NotNull
        public final Executor uiThread() {
            return AndroidExecutors.access$getUiThread$p(AndroidExecutors.access$getINSTANCE$cp());
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/facebook/bolts/AndroidExecutors$UIThreadExecutor;", "Ljava/util/concurrent/Executor;", "()V", "execute", "", "command", "Ljava/lang/Runnable;", "facebook-bolts_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class UIThreadExecutor implements Executor {
        public UIThreadExecutor() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(@NotNull Runnable r3) {
            Intrinsics.h(r3, "command");
            new Handler(Looper.getMainLooper()).post(r3);
        }
    }

    static {
        Companion = new Companion(null);
        INSTANCE = new AndroidExecutors();
        int r3 = Runtime.getRuntime().availableProcessors();
        CPU_COUNT = r3;
        CORE_POOL_SIZE = r3 + 1;
        MAX_POOL_SIZE = (r3 * 2) + 1;
    }

    private AndroidExecutors() {
        this.uiThread = new UIThreadExecutor();
    }

    public static final /* synthetic */ int access$getCORE_POOL_SIZE$cp() {
        return CORE_POOL_SIZE;
    }

    public static final /* synthetic */ AndroidExecutors access$getINSTANCE$cp() {
        return INSTANCE;
    }

    public static final /* synthetic */ int access$getMAX_POOL_SIZE$cp() {
        return MAX_POOL_SIZE;
    }

    public static final /* synthetic */ Executor access$getUiThread$p(AndroidExecutors r3) {
        return r3.uiThread;
    }

    @JvmStatic
    @NotNull
    public static final ExecutorService newCachedThreadPool() {
        return Companion.newCachedThreadPool();
    }

    @JvmStatic
    @NotNull
    public static final Executor uiThread() {
        return Companion.uiThread();
    }
}
