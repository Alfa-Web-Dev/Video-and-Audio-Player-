package com.bytedance.sdk.openadsdk.core.qgq;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.sdk.openadsdk.core.settings.dvi;
import com.bytedance.sdk.openadsdk.core.xp;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: loaded from: classes3.dex */
public class qam {
    private static volatile long lej;
    private static volatile boolean nf;
    private static volatile qam qam;
    private Handler jdl;
    private final Queue<C0117qam> sh;
    private final dvi wc;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.qgq.qam$qam, reason: collision with other inner class name */
    private static class C0117qam {
        private final String nf;
        private final long qam;

        /* synthetic */ C0117qam(long r3, String r4, AnonymousClass1 r5) {
            this(r3, r4);
        }

        static /* synthetic */ String nf(C0117qam r3) {
            return r3.nf;
        }

        static /* synthetic */ long qam(C0117qam r3) {
            return r3.qam;
        }

        private C0117qam(long r3, String r4) {
            this.qam = r3;
            this.nf = r4;
        }
    }

    private qam() {
        this.sh = new LinkedList();
        this.wc = xp.sh();
    }

    private synchronized boolean nf(String r10) {
        monitor-enter(this);
        long r3 = System.currentTimeMillis();     // Catch: Throwable -> L13
        int r4 = this.wc.fko();     // Catch: Throwable -> L13
        long r5 = this.wc.ssv();     // Catch: Throwable -> L13
        AnonymousClass1 r6 = null;
        if (this.sh.size() > 0) goto L6;
    L16:
        this.sh.offer(new C0117qam(r3, r10, r6));     // Catch: Throwable -> L13
    L17:
        monitor-exit(this);
        return false;
    L6:
        if (this.sh.size() < r4) goto L16;
        long r7 = Math.abs(r3 - C0117qam.qam(this.sh.peek()));     // Catch: Throwable -> L13
        if (r7 > r5) goto L15;
        nf(r5 - r7);     // Catch: Throwable -> L13
        monitor-exit(this);
        return true;
    L15:
        this.sh.poll();     // Catch: Throwable -> L13
        this.sh.offer(new C0117qam(r3, r10, r6));     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        throw th;
    }

    static /* synthetic */ void qam(qam r3, boolean r4) {
        r3.qam(r4);
    }

    public synchronized String lej() {
        monitor-enter(this);
        HashMap r3 = new HashMap();     // Catch: Throwable -> L9
        Iterator<C0117qam> r4 = this.sh.iterator();     // Catch: Throwable -> L9
    L5:
        if (r4.hasNext() == false) goto L12;
        C0117qam r5 = r4.next();     // Catch: Throwable -> L9
        if (r3.containsKey(C0117qam.nf(r5)) == true) goto L8;
        r3.put(C0117qam.nf(r5), 1);     // Catch: Throwable -> L9
        goto L5
    L8:
        r3.put(C0117qam.nf(r5), Integer.valueOf(((Integer) r3.get(C0117qam.nf(r5))).intValue() + 1));     // Catch: Throwable -> L9
        goto L5
    L12:
        Iterator r6 = r3.keySet().iterator();     // Catch: Throwable -> L9
        String r7 = "";
        int r8 = Integer.MIN_VALUE;
    L13:
        if (r6.hasNext() == false) goto L18;
        String r9 = (String) r6.next();     // Catch: Throwable -> L9
        int r10 = ((Integer) r3.get(r9)).intValue();     // Catch: Throwable -> L9
        if (r8 >= r10) goto L13;
        r7 = r9;
        r8 = r10;
        goto L13
    L18:
        monitor-exit(this);
        return r7;
    L9:
        th = move-exception;
        throw th;
    }

    public static qam qam() {
        if (qam != null) goto L16;
        monitor-enter(qam.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (qam != null) goto L11;
        qam = new qam();     // Catch: Throwable -> L9
    L11:
        monitor-exit(qam.class);     // Catch: Throwable -> L9
    L16:
        return qam;
    }

    public synchronized boolean qam(String r3) {
        monitor-enter(this);
    L6:
        th = move-exception;
        throw th;
    L4:
        if (nf(r3) == false) goto L8;
        qam(true);     // Catch: Throwable -> L6
        qam(lej);     // Catch: Throwable -> L6
    L9:
        boolean r4 = nf;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r4;
    L8:
        qam(false);     // Catch: Throwable -> L6
        goto L9
    }

    private synchronized void qam(long r3) {
        monitor-enter(this);
    L6:
        th = move-exception;
        throw th;
    L4:
        if (this.jdl != null) goto L8;
        this.jdl = new Handler(Looper.getMainLooper());     // Catch: Throwable -> L6
    L8:
        this.jdl.postDelayed(new AnonymousClass1(this), r3);     // Catch: Throwable -> L6
        monitor-exit(this);
    }

    public synchronized boolean nf() {
        monitor-enter(this);
        boolean r3 = nf;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    private synchronized void nf(long r3) {
        monitor-enter(this);
        lej = r3;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    private synchronized void qam(boolean r3) {
        monitor-enter(this);
        nf = r3;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
