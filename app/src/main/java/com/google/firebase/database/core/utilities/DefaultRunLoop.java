package com.google.firebase.database.core.utilities;

import androidx.documentfile.provider.b;
import com.google.firebase.database.DatabaseException;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.core.RunLoop;
import com.google.firebase.database.core.ThreadInitializer;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public abstract class DefaultRunLoop implements RunLoop {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ScheduledThreadPoolExecutor f43485a;

    /* JADX INFO: renamed from: com.google.firebase.database.core.utilities.DefaultRunLoop$1, reason: invalid class name */
    class AnonymousClass1 extends ScheduledThreadPoolExecutor implements AutoCloseable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DefaultRunLoop f43486a;

        AnonymousClass1(DefaultRunLoop r3, int r4, ThreadFactory r5) {
            this.f43486a = r3;
            super(r4, r5);
        }

        @Override // java.util.concurrent.ThreadPoolExecutor
        protected void afterExecute(Runnable r3, Throwable r4) {
            super.afterExecute(r3, r4);
            if (r4 == null) goto L5;
        L15:
            if (r4 == null) goto L21;
            this.f43486a.g(r4);
            return;
        L21:
            return;
        L5:
            if ((r3 instanceof Future) == false) goto L15;
            Future r5 = (Future) r3;
        L13:
            Thread.currentThread().interrupt();
        L11:
            e = move-exception;
            r4 = e.getCause();
            goto L15
        L8:
            if (r5.isDone() == false) goto L15;
            r5.get();     // Catch: ExecutionException -> L11 InterruptedException -> L13 CancellationException -> L18
            goto L15
        }

        @Override // java.lang.AutoCloseable
        public /* synthetic */ void close() {
            b.a(this);
        }
    }

    private class FirebaseThreadFactory implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DefaultRunLoop f43487a;

        private FirebaseThreadFactory(DefaultRunLoop r3) {
            this.f43487a = r3;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable r3) {
            Thread r4 = this.f43487a.e().newThread(r3);
            ThreadInitializer r5 = this.f43487a.f();
            r5.a(r4, "FirebaseDatabaseWorker");
            r5.b(r4, true);
            r5.c(r4, new AnonymousClass1(this));
            return r4;
        }

        /* synthetic */ FirebaseThreadFactory(DefaultRunLoop r3, AnonymousClass1 r4) {
            this(r3);
        }
    }

    public DefaultRunLoop() {
        AnonymousClass1 r3 = new AnonymousClass1(this, 1, new FirebaseThreadFactory(this, null));
        this.f43485a = r3;
        r3.setKeepAliveTime(3, TimeUnit.SECONDS);
    }

    public static String h(Throwable r3) {
        if ((r3 instanceof OutOfMemoryError) == false) goto L7;
        return "Firebase Database encountered an OutOfMemoryError. You may need to reduce the amount of data you are syncing to the client (e.g. by using queries or syncing a deeper path). See https://firebase.google.com/docs/database/ios/structure-data#best_practices_for_data_structure and https://firebase.google.com/docs/database/android/retrieve-data#filtering_data";
    L7:
        if ((r3 instanceof NoClassDefFoundError) == false) goto L11;
        return "A symbol that the Firebase Database SDK depends on failed to load. This usually indicates that your project includes an incompatible version of another Firebase dependency. If updating your dependencies to the latest version does not resolve this issue, please file a report at https://github.com/firebase/firebase-android-sdk";
    L11:
        if ((r3 instanceof DatabaseException) == false) goto L15;
        return "";
    L15:
        return "Uncaught exception in Firebase Database runloop (" + FirebaseDatabase.h() + "). If you are not already on the latest version of the Firebase SDKs, try updating your dependencies. Should this problem persist, please file a report at https://github.com/firebase/firebase-android-sdk";
    }

    @Override // com.google.firebase.database.core.RunLoop
    public void a() {
        this.f43485a.setCorePoolSize(1);
    }

    @Override // com.google.firebase.database.core.RunLoop
    public void b(Runnable r3) {
        this.f43485a.execute(r3);
    }

    @Override // com.google.firebase.database.core.RunLoop
    public ScheduledFuture c(Runnable r3, long r4) {
        return this.f43485a.schedule(r3, r4, TimeUnit.MILLISECONDS);
    }

    public ScheduledExecutorService d() {
        return this.f43485a;
    }

    protected ThreadFactory e() {
        return Executors.defaultThreadFactory();
    }

    protected ThreadInitializer f() {
        return ThreadInitializer.f43390a;
    }

    public abstract void g(Throwable r3);

    @Override // com.google.firebase.database.core.RunLoop
    public void shutdown() {
        this.f43485a.setCorePoolSize(0);
    }
}
