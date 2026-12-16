package com.tiktok.util;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: loaded from: classes6.dex */
public class TTHandlerUtil {
    private static final TTHandlerUtil instance = null;
    private Handler sHandler;

    static {
        instance = new TTHandlerUtil();
    }

    private TTHandlerUtil() {
        this.sHandler = null;
        HandlerThread r3 = new HandlerThread("tiktok");     // Catch: Throwable -> L5
        r3.start();     // Catch: Throwable -> L5
        this.sHandler = new Handler(r3.getLooper());     // Catch: Throwable -> L5
        return;
    }

    public static TTHandlerUtil getInstance() {
        return instance;
    }

    public void post(Runnable r3) {
        if (r3 == null) goto L11;
        Handler r4 = this.sHandler;     // Catch: Throwable -> L8
        if (r4 == null) goto L12;
        r4.post(r3);     // Catch: Throwable -> L8
        return;
    L12:
        return;
    L13:
        return;
    }

    public void postDelayed(Runnable r3, long r4) {
        if (r3 == null) goto L11;
        Handler r5 = this.sHandler;     // Catch: Throwable -> L8
        if (r5 == null) goto L12;
        r5.postDelayed(r3, r4);     // Catch: Throwable -> L8
        return;
    L12:
        return;
    L13:
        return;
    }

    public void removeCallbacks(Runnable r3) {
        if (r3 == null) goto L11;
        Handler r4 = this.sHandler;     // Catch: Throwable -> L8
        if (r4 == null) goto L12;
        r4.removeCallbacks(r3);     // Catch: Throwable -> L8
        return;
    L12:
        return;
    L13:
        return;
    }
}
