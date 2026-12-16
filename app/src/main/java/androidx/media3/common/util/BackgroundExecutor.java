package androidx.media3.common.util;

import androidx.annotation.Nullable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class BackgroundExecutor {

    @Nullable
    private static Executor staticInstance;

    private BackgroundExecutor() {
    }

    public static synchronized Executor get() {
        monitor-enter(BackgroundExecutor.class);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (staticInstance != null) goto L9;
        staticInstance = Util.newSingleThreadExecutor("ExoPlayer:BackgroundExecutor");     // Catch: Throwable -> L7
    L9:
        Executor r3 = staticInstance;     // Catch: Throwable -> L7
        monitor-exit(BackgroundExecutor.class);
        return r3;
    }

    public static synchronized void set(Executor r3) {
        monitor-enter(BackgroundExecutor.class);
        staticInstance = r3;     // Catch: Throwable -> L7
        monitor-exit(BackgroundExecutor.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
