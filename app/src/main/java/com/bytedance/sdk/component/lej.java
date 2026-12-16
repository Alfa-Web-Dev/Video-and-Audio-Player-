package com.bytedance.sdk.component;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.GuardedBy;
import es.dmoral.toasty.BuildConfig;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes2.dex */
public class lej {

    @GuardedBy("sLock")
    private static final LinkedList<Runnable> lej = null;

    @GuardedBy("sLock")
    private static volatile Handler nf;
    private static final Object qam = null;
    private static Object sh;

    private static class qam extends Handler {
        qam(Looper r3) {
            super(r3);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r5) {
            if (r5.what != 1) goto L11;
            lej.qam();     // Catch: OutOfMemoryError -> L6
            return;
        L6:
            e = move-exception;
            com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTD", "b9ocgAapbMO3RcVWyCC1LU7rKaIMrmLvgUTTUYkD", "U+8jkQ+5RMKTWdZaiQ==", BuildConfig.VERSION_CODE);
            return;
        }
    }

    static {
        qam = new Object();
        lej = new LinkedList();
        sh = new Object();
    }

    private static void lej() {
        Object r3 = sh;
        monitor-enter(r3);
        Object r4 = qam;     // Catch: Throwable -> L14
        monitor-enter(r4);     // Catch: Throwable -> L14
        LinkedList<Runnable> r5 = lej;     // Catch: Throwable -> L18
        LinkedList r6 = (LinkedList) r5.clone();     // Catch: Throwable -> L18
        r5.clear();     // Catch: Throwable -> L18
        nf().removeMessages(1);     // Catch: Throwable -> L18
        monitor-exit(r4);     // Catch: Throwable -> L18
    L9:
        if (r6.size() <= 0) goto L16;
        Iterator r7 = r6.iterator();     // Catch: Throwable -> L14
    L12:
        if (r7.hasNext() == false) goto L16;
        ((Runnable) r7.next()).run();     // Catch: Throwable -> L14
    L16:
        monitor-exit(r3);     // Catch: Throwable -> L14
        return;
    L18:
        th = move-exception;
        throw th;     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    }

    private static Handler nf() {
        if (nf != null) goto L23;
        Object r3 = qam;
        monitor-enter(r3);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (nf != null) goto L17;
        nf.qam r4 = nf.qam;     // Catch: Throwable -> L11
        if (r4 == null) goto L13;
        HandlerThread r5 = r4.qam("queued-work-looper", -2);     // Catch: Throwable -> L11
    L14:
        if (r5 != null) goto L16;
        r5 = new HandlerThread("queued-work-looper", -2);     // Catch: Throwable -> L11
        r5.start();     // Catch: Throwable -> L11
    L16:
        nf = new qam(r5.getLooper());     // Catch: Throwable -> L11
        goto L17
    L13:
        r5 = null;
    L17:
        Handler r6 = nf;     // Catch: Throwable -> L11
        monitor-exit(r3);     // Catch: Throwable -> L11
        return r6;
    L23:
        return nf;
    }

    static /* synthetic */ void qam() {
        lej();
    }

    public static void qam(Runnable r4, boolean r5) {
        Handler r3 = nf();     // Catch: OutOfMemoryError -> L14
        Object r6 = qam;     // Catch: OutOfMemoryError -> L14
        monitor-enter(r6);     // Catch: OutOfMemoryError -> L14
        lej.add(r4);     // Catch: Throwable -> L7
        if (r5 == false) goto L9;
        r3.sendEmptyMessageDelayed(1, 100);     // Catch: Throwable -> L7
    L10:
        monitor-exit(r6);     // Catch: Throwable -> L7
        return;
    L9:
        r3.sendEmptyMessage(1);     // Catch: Throwable -> L7
    L7:
        th = move-exception;
        throw th;     // Catch: OutOfMemoryError -> L14
    L14:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTD", "b9ocgAapbMO3RcVW", "SvsogAY=", 74);
    }
}
