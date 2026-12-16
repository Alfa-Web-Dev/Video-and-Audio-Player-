package com.mbridge.msdk.foundation.tools;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes5.dex */
public final class l0 {
    public static final long a() {
        long r3 = System.currentTimeMillis() - SystemClock.elapsedRealtime();     // Catch: Exception -> L9
        if (r3 <= 0) goto L8;
        return (r3 / 10) * 10;
    L8:
        return 0;
    }
}
