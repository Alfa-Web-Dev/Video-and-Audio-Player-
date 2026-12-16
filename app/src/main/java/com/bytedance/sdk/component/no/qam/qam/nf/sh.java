package com.bytedance.sdk.component.no.qam.qam.nf;

import com.bytedance.sdk.component.no.qam.sh.qam;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes2.dex */
public abstract class sh<T extends com.bytedance.sdk.component.no.qam.sh.qam> {
    private Queue<String> lej;
    private Queue<T> nf;
    private com.bytedance.sdk.component.no.qam.sh.nf.qam qam;
    private String sh;

    public sh(com.bytedance.sdk.component.no.qam.sh.nf.qam r3, Queue<String> r4, String r5) {
        this.nf = new ConcurrentLinkedQueue();
        this.qam = r3;
        this.lej = r4;
        this.sh = r5;
    }

    public synchronized boolean nf(int r5, int r6) {
        monitor-enter(this);
        int r7 = this.nf.size();     // Catch: Throwable -> L22
        int r3 = this.qam.qam();     // Catch: Throwable -> L22
        if (r5 == 2) goto L12;
        if (r5 == 1) goto L12;
        monitor-exit(this);
        if (r7 < r3) goto L11;
        return true;
    L11:
        return false;
    L12:
        if (com.bytedance.sdk.component.no.qam.lej.qam.lej() == false) goto L18;
        monitor-exit(this);
        if (r7 <= 0) goto L17;
        return true;
    L17:
        return false;
    L18:
        monitor-exit(this);
        if (r7 < r3) goto L21;
        return true;
    L21:
        return false;
    L22:
        th = move-exception;
        throw th;
    }

    public void qam(T r3) {
        Queue<T> r4 = this.nf;
        if (r4 == null) goto L7;
        if (r3 == null) goto L8;
        r4.offer(r3);
        return;
    L8:
        return;
    }

    public synchronized List<com.bytedance.sdk.component.no.qam.sh.qam> qam(int r3, int r4) {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (nf(r3, r4) == false) goto L15;
        ArrayList r5 = new ArrayList(this.qam.qam());     // Catch: Throwable -> L11
    L6:
        T r6 = this.nf.poll();     // Catch: Throwable -> L11
        if (r6 == null) goto L13;
        r5.add(r6);     // Catch: Throwable -> L11
        if (r5.size() != this.qam.nf()) goto L6;
    L13:
        monitor-exit(this);
        return r5;
    L15:
        monitor-exit(this);
        return null;
    }

    public synchronized void qam(int r3, List<T> r4) {
        monitor-enter(this);
        if (r3 != (-1)) goto L6;
    L22:
        this.nf.size();     // Catch: Throwable -> L17
        monitor-exit(this);
        return;
    L6:
        if (r3 == 200) goto L22;
        if (r3 == 509) goto L22;
        if (r4 == null) goto L19;
        Iterator<T> r5 = r4.iterator();     // Catch: Throwable -> L17
    L13:
        if (r5.hasNext() == false) goto L19;
        T r6 = r5.next();     // Catch: Throwable -> L17
        if (r6 == null) goto L13;
        r6.qam(r6.nih() + 1);     // Catch: Throwable -> L17
    L19:
        this.nf.addAll(r4);     // Catch: Throwable -> L17
        monitor-exit(this);
        return;
    L17:
        th = move-exception;
        throw th;
    }
}
