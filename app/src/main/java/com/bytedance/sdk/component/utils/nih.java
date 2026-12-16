package com.bytedance.sdk.component.utils;

import java.io.Closeable;

/* JADX INFO: loaded from: classes2.dex */
public class nih {
    public static void qam(Closeable r4) {
        if (r4 != null) goto L13;
        return;
    L13:
        r4.close();     // Catch: Exception -> L6 RuntimeException -> L9
        return;
    L9:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "csEYgQqweg==", "WOIihgaNfM6FXttE", 15);
        throw e;
    L6:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "csEYgQqweg==", "WOIihgaNfM6FXttE", 17);
    }
}
