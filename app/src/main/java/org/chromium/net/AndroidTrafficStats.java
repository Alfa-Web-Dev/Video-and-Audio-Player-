package org.chromium.net;

import android.net.TrafficStats;
import android.os.Process;
import internal.org.jni_zero.CalledByNative;

/* JADX INFO: loaded from: classes7.dex */
public class AndroidTrafficStats {
    private AndroidTrafficStats() {
    }

    @CalledByNative
    private static long getCurrentUidRxBytes() {
        long r3 = TrafficStats.getUidRxBytes(Process.myUid());
        if (r3 == (-1)) goto L5;
        return r3;
    L5:
        return 0;
    }

    @CalledByNative
    private static long getCurrentUidTxBytes() {
        long r3 = TrafficStats.getUidTxBytes(Process.myUid());
        if (r3 == (-1)) goto L5;
        return r3;
    L5:
        return 0;
    }

    @CalledByNative
    private static long getTotalRxBytes() {
        long r3 = TrafficStats.getTotalRxBytes();
        if (r3 == (-1)) goto L5;
        return r3;
    L5:
        return 0;
    }

    @CalledByNative
    private static long getTotalTxBytes() {
        long r3 = TrafficStats.getTotalTxBytes();
        if (r3 == (-1)) goto L5;
        return r3;
    L5:
        return 0;
    }
}
