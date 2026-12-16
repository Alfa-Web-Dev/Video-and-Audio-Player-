package com.tiktok.util;

import android.os.Parcel;
import java.io.Closeable;
import java.net.HttpURLConnection;

/* JADX INFO: loaded from: classes6.dex */
public final class IOUtils {
    public IOUtils() {
    }

    public static void close(Closeable... r3) {
        if (r3 != null) goto L13;
        return;
    L13:
        int r4 = r3.length;     // Catch: Throwable -> L10
        int r5 = 0;
    L4:
        if (r5 >= r4) goto L18;
        r3[r5].close();     // Catch: Throwable -> L9
    L7:
        r5 = r5 + 1;
        goto L4
    L18:
        return;
    }

    public static void close(Parcel... r3) {
        if (r3 != null) goto L13;
        return;
    L13:
        int r4 = r3.length;     // Catch: Throwable -> L10
        int r5 = 0;
    L4:
        if (r5 >= r4) goto L18;
        r3[r5].recycle();     // Catch: Throwable -> L9
    L7:
        r5 = r5 + 1;
        goto L4
    L18:
        return;
    }

    public static void close(HttpURLConnection... r3) {
        if (r3 != null) goto L13;
        return;
    L13:
        int r4 = r3.length;     // Catch: Throwable -> L10
        int r5 = 0;
    L4:
        if (r5 >= r4) goto L18;
        r3[r5].disconnect();     // Catch: Throwable -> L9
    L7:
        r5 = r5 + 1;
        goto L4
    L18:
        return;
    }
}
