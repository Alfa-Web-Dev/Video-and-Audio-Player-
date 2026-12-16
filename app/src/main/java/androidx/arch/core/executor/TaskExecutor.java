package androidx.arch.core.executor;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public abstract class TaskExecutor {
    public TaskExecutor() {
    }

    public abstract void executeOnDiskIO(@NonNull Runnable r3);

    public void executeOnMainThread(@NonNull Runnable r3) {
        if (isMainThread() == false) goto L6;
        r3.run();
        return;
    L6:
        postToMainThread(r3);
    }

    public abstract boolean isMainThread();

    public abstract void postToMainThread(@NonNull Runnable r3);
}
