package com.mbridge.msdk.foundation.download.core;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes5.dex */
public class PriorityThreadFactory implements ThreadFactory {
    private final int threadPriority;

    PriorityThreadFactory(int r3) {
        this.threadPriority = r3;
    }

    static /* synthetic */ int access$000(PriorityThreadFactory r3) {
        return r3.threadPriority;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(final Runnable r3) {
        Thread r4 = new Thread(new AnonymousClass1(this, r3));
        r4.setName("mb_download_thread");
        return r4;
    }
}
