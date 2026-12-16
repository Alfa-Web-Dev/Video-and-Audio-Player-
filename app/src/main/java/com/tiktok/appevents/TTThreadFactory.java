package com.tiktok.appevents;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes6.dex */
public class TTThreadFactory implements ThreadFactory {
    static final String TAG = null;

    static {
        TAG = TTInAppPurchaseManager.class.getCanonicalName();
    }

    public TTThreadFactory() {
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable r3) {
        Thread r4 = new Thread(r3);
        r4.setUncaughtExceptionHandler(new AnonymousClass1(this));
        return r4;
    }
}
