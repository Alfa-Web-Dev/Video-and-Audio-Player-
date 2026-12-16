package com.tiktok.appevents;

import com.tiktok.TikTokBusinessSdk;
import com.tiktok.util.TTUtil;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes6.dex */
class TTEdpAppEventsQueue {
    private static final String TAG = "TTEdpAppEventsQueue";
    private static List<TTAppEvent> memory;

    static {
        memory = new CopyOnWriteArrayList();
    }

    private TTEdpAppEventsQueue() {
    }

    public static synchronized void addEvent(TTAppEvent r3) {
        monitor-enter(TTEdpAppEventsQueue.class);
        TTUtil.checkThread(TAG);     // Catch: Throwable -> L7
        memory.add(r3);     // Catch: Throwable -> L7
        notifyChange();     // Catch: Throwable -> L7
        monitor-exit(TTEdpAppEventsQueue.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static synchronized void clearAll() {
        monitor-enter(TTEdpAppEventsQueue.class);
        TTUtil.checkThread(TAG);     // Catch: Throwable -> L7
        memory = new CopyOnWriteArrayList();     // Catch: Throwable -> L7
        notifyChange();     // Catch: Throwable -> L7
    L5:
        monitor-exit(TTEdpAppEventsQueue.class);
    }

    public static synchronized List<TTAppEvent> exportAllEvents() {
        monitor-enter(TTEdpAppEventsQueue.class);
        List<TTAppEvent> r3 = memory;     // Catch: Throwable -> L7
        memory = new CopyOnWriteArrayList();     // Catch: Throwable -> L7
        notifyChange();     // Catch: Throwable -> L7
        monitor-exit(TTEdpAppEventsQueue.class);
        return r3;
    L7:
        th = move-exception;
        throw th;
    }

    private static void notifyChange() {
        TikTokBusinessSdk.MemoryListener r3 = TikTokBusinessSdk.memoryListener;
        if (r3 == null) goto L6;
        r3.onMemoryChange(memory.size());
    L6:
        if (TikTokBusinessSdk.nextTimeFlushListener == null) goto L9;
        int r4 = 100 - size();
        TikTokBusinessSdk.nextTimeFlushListener.thresholdLeft(100, Math.max(r4, 0));
        return;
    }

    public static synchronized int size() {
        monitor-enter(TTEdpAppEventsQueue.class);
        int r3 = memory.size();     // Catch: Throwable -> L7
        monitor-exit(TTEdpAppEventsQueue.class);
        return r3;
    L7:
        th = move-exception;
        throw th;
    }
}
