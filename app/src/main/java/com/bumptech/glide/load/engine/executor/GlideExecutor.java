package com.bumptech.glide.load.engine.executor;

import android.text.TextUtils;
import androidx.documentfile.provider.b;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class GlideExecutor implements ExecutorService, AutoCloseable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f24937b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile int f24938c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f24939a;

    /* JADX INFO: renamed from: com.bumptech.glide.load.engine.executor.GlideExecutor$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f24940a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f24941b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f24942c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ThreadFactory f24943d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private UncaughtThrowableStrategy f24944e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f24945f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f24946g;

        Builder(boolean r3) {
            this.f24943d = new DefaultPriorityThreadFactory(null);
            this.f24944e = UncaughtThrowableStrategy.f24958d;
            this.f24940a = r3;
        }

        public GlideExecutor a() {
            if (TextUtils.isEmpty(this.f24945f) == true) goto L10;
            ThreadPoolExecutor r3 = new ThreadPoolExecutor(this.f24941b, this.f24942c, this.f24946g, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new DefaultThreadFactory(this.f24943d, this.f24945f, this.f24944e, this.f24940a));
            if (this.f24946g == 0) goto L8;
            r3.allowCoreThreadTimeOut(true);
        L8:
            return new GlideExecutor(r3);
        L10:
            throw new IllegalArgumentException("Name must be non-null and non-empty, but given: " + this.f24945f);
        }

        public Builder b(String r3) {
            this.f24945f = r3;
            return this;
        }

        public Builder c(int r3) {
            this.f24941b = r3;
            this.f24942c = r3;
            return this;
        }
    }

    private static final class DefaultPriorityThreadFactory implements ThreadFactory {
        private DefaultPriorityThreadFactory() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(final Runnable r3) {
            return new AnonymousClass1(this, r3);
        }

        /* synthetic */ DefaultPriorityThreadFactory(AnonymousClass1 r3) {
            this();
        }
    }

    private static final class DefaultThreadFactory implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ThreadFactory f24948a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f24949b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final UncaughtThrowableStrategy f24950c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final boolean f24951d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final AtomicInteger f24952e;

        DefaultThreadFactory(ThreadFactory r3, String r4, UncaughtThrowableStrategy r5, boolean r6) {
            this.f24952e = new AtomicInteger();
            this.f24948a = r3;
            this.f24949b = r4;
            this.f24950c = r5;
            this.f24951d = r6;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(final Runnable r3) {
            Thread r4 = this.f24948a.newThread(new AnonymousClass1(this, r3));
            r4.setName("glide-" + this.f24949b + "-thread-" + this.f24952e.getAndIncrement());
            return r4;
        }
    }

    public interface UncaughtThrowableStrategy {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final UncaughtThrowableStrategy f24955a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final UncaughtThrowableStrategy f24956b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final UncaughtThrowableStrategy f24957c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final UncaughtThrowableStrategy f24958d = null;

        static {
            f24955a = new AnonymousClass1();
            UncaughtThrowableStrategy r3 = new AnonymousClass2();
            f24956b = r3;
            f24957c = new AnonymousClass3();
            f24958d = r3;
        }

        void a(Throwable r3);
    }

    static {
        f24937b = TimeUnit.SECONDS.toMillis(10);
    }

    GlideExecutor(ExecutorService r3) {
        this.f24939a = r3;
    }

    static int d() {
        if (h() < 4) goto L6;
        return 2;
    L6:
        return 1;
    }

    public static int h() {
        if (f24938c != 0) goto L6;
        f24938c = Math.min(4, RuntimeCompat.a());
    L6:
        return f24938c;
    }

    public static Builder k() {
        int r3 = d();
        return new Builder(true).c(r3).b("animation");
    }

    public static GlideExecutor l() {
        return k().a();
    }

    public static Builder m() {
        return new Builder(true).c(1).b("disk-cache");
    }

    public static GlideExecutor n() {
        return m().a();
    }

    public static Builder p() {
        return new Builder(false).c(h()).b("source");
    }

    public static GlideExecutor q() {
        return p().a();
    }

    public static GlideExecutor r() {
        return new GlideExecutor(new ThreadPoolExecutor(0, Integer.MAX_VALUE, f24937b, TimeUnit.MILLISECONDS, new SynchronousQueue(), new DefaultThreadFactory(new DefaultPriorityThreadFactory(null), "source-unlimited", UncaughtThrowableStrategy.f24958d, false)));
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long r3, TimeUnit r4) {
        return this.f24939a.awaitTermination(r3, r4);
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        b.a(this);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable r3) {
        this.f24939a.execute(r3);
    }

    @Override // java.util.concurrent.ExecutorService
    public List invokeAll(Collection r3) {
        return this.f24939a.invokeAll(r3);
    }

    @Override // java.util.concurrent.ExecutorService
    public Object invokeAny(Collection r3) {
        return this.f24939a.invokeAny(r3);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.f24939a.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.f24939a.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        this.f24939a.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public List shutdownNow() {
        return this.f24939a.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Runnable r3) {
        return this.f24939a.submit(r3);
    }

    public String toString() {
        return this.f24939a.toString();
    }

    @Override // java.util.concurrent.ExecutorService
    public List invokeAll(Collection r3, long r4, TimeUnit r5) {
        return this.f24939a.invokeAll(r3, r4, r5);
    }

    @Override // java.util.concurrent.ExecutorService
    public Object invokeAny(Collection r3, long r4, TimeUnit r5) {
        return this.f24939a.invokeAny(r3, r4, r5);
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Runnable r3, Object r4) {
        return this.f24939a.submit(r3, r4);
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Callable r3) {
        return this.f24939a.submit(r3);
    }
}
