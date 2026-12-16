package androidx.media3.common.util;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface Clock {
    public static final Clock DEFAULT = null;

    static {
        DEFAULT = new SystemClock();
    }

    HandlerWrapper createHandler(Looper r3, @Nullable Handler.Callback r4);

    long currentTimeMillis();

    long elapsedRealtime();

    long nanoTime();

    void onThreadBlocked();

    long uptimeMillis();
}
