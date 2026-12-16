package com.mbridge.msdk.playercommon.exoplayer2.util;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
final class SystemClock implements Clock {
    SystemClock() {
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.util.Clock
    public HandlerWrapper createHandler(Looper r3, @Nullable Handler.Callback r4) {
        return new SystemHandlerWrapper(new Handler(r3, r4));
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.util.Clock
    public long elapsedRealtime() {
        return android.os.SystemClock.elapsedRealtime();
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.util.Clock
    public void sleep(long r3) {
        android.os.SystemClock.sleep(r3);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.util.Clock
    public long uptimeMillis() {
        return android.os.SystemClock.uptimeMillis();
    }
}
