package androidx.arch.core.executor;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class ArchTaskExecutor extends TaskExecutor {

    @NonNull
    private static final Executor sIOThreadExecutor = null;
    private static volatile ArchTaskExecutor sInstance;

    @NonNull
    private static final Executor sMainThreadExecutor = null;

    @NonNull
    private final TaskExecutor mDefaultTaskExecutor;

    @NonNull
    private TaskExecutor mDelegate;

    static {
        sMainThreadExecutor = new a();
        sIOThreadExecutor = new b();
    }

    private ArchTaskExecutor() {
        DefaultTaskExecutor r3 = new DefaultTaskExecutor();
        this.mDefaultTaskExecutor = r3;
        this.mDelegate = r3;
    }

    public static /* synthetic */ void a(Runnable r3) {
        getInstance().postToMainThread(r3);
    }

    public static /* synthetic */ void b(Runnable r3) {
        getInstance().executeOnDiskIO(r3);
    }

    @NonNull
    public static Executor getIOThreadExecutor() {
        return sIOThreadExecutor;
    }

    @NonNull
    public static ArchTaskExecutor getInstance() {
        if (sInstance == null) goto L7;
        return sInstance;
    L7:
        monitor-enter(ArchTaskExecutor.class);
    L11:
        th = move-exception;
        throw th;
    L9:
        if (sInstance != null) goto L13;
        sInstance = new ArchTaskExecutor();     // Catch: Throwable -> L11
    L13:
        monitor-exit(ArchTaskExecutor.class);     // Catch: Throwable -> L11
        return sInstance;
    }

    @NonNull
    public static Executor getMainThreadExecutor() {
        return sMainThreadExecutor;
    }

    @Override // androidx.arch.core.executor.TaskExecutor
    public void executeOnDiskIO(@NonNull Runnable r3) {
        this.mDelegate.executeOnDiskIO(r3);
    }

    @Override // androidx.arch.core.executor.TaskExecutor
    public boolean isMainThread() {
        return this.mDelegate.isMainThread();
    }

    @Override // androidx.arch.core.executor.TaskExecutor
    public void postToMainThread(@NonNull Runnable r3) {
        this.mDelegate.postToMainThread(r3);
    }

    public void setDelegate(@Nullable TaskExecutor r3) {
        if (r3 != null) goto L4;
        r3 = this.mDefaultTaskExecutor;
    L4:
        this.mDelegate = r3;
    }
}
