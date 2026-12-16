package com.mbridge.msdk.playercommon.exoplayer2.util;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public interface Clock {
    public static final Clock DEFAULT = null;

    static {
        DEFAULT = new SystemClock();
    }

    HandlerWrapper createHandler(Looper r3, @Nullable Handler.Callback r4);

    long elapsedRealtime();

    void sleep(long r3);

    long uptimeMillis();
}
