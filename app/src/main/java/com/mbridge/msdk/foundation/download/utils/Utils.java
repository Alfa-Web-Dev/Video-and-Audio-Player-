package com.mbridge.msdk.foundation.download.utils;

/* JADX INFO: loaded from: classes5.dex */
public final class Utils {
    private Utils() {
    }

    public static int getDownloadRate(long r3, long r5) {
        if (r3 != 0) goto L5;
        return 0;
    L5:
        if (r5 != 0) goto L8;
        return 0;
    L8:
        if (r3 != r5) goto L12;
        return 100;
    L12:
        return (int) (((r5 * 1.0d) / (r3 * 1.0d)) * 100.0d);
    }
}
