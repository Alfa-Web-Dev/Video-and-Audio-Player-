package androidx.media3.exoplayer.util;

import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.UnstableApi;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface ReleasableExecutor extends Executor {
    static <T extends Executor> ReleasableExecutor from(final T r3, final Consumer<T> r4) {
        return new AnonymousClass1(r3, r4);
    }

    void release();
}
