package com.bytedance.sdk.component.wc.nf.lej.qam;

import java.lang.ref.SoftReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class lej<K, V> {
    private int nf;
    private final LinkedHashMap<K, SoftReference<V>> qam;

    public lej(int r4) {
        this.nf = r4;
        this.qam = new LinkedHashMap(0, 0.75f, true);
    }

    public synchronized V qam(K r3) {
        monitor-enter(this);
        V r4 = null;
        if (r3 != null) goto L25;
        monitor-exit(this);
        return null;
    L25:
    L19:
        th = move-exception;
        throw th;
    L8:
        if (this.nf > 0) goto L11;
        monitor-exit(this);
        return null;
    L11:
        SoftReference<V> r5 = this.qam.get(r3);     // Catch: Throwable -> L19
        if (r5 == null) goto L21;
        r4 = r5.get();     // Catch: Throwable -> L19
        if (r4 == null) goto L17;
        monitor-exit(this);
        return r4;
    L17:
        this.qam.remove(r3);     // Catch: Throwable -> L19
    L21:
        monitor-exit(this);
        return r4;
    }

    public final synchronized String toString() {
        monitor-enter(this);
        String r3 = String.format("LruCache[maxCount=%d,size=%d]", new Object[]{Integer.valueOf(this.nf), Integer.valueOf(this.qam.size())});     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void qam(K r3, V r4) {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L4:
        if (this.nf > 0) goto L7;
        monitor-exit(this);
        return;
    L7:
        if (r3 == null) goto L18;
        if (r4 == null) goto L18;
        this.qam.put(r3, new SoftReference(r4));     // Catch: Throwable -> L14
        int r5 = this.qam.size();     // Catch: Throwable -> L14
        int r6 = this.nf;     // Catch: Throwable -> L14
        if (r5 <= r6) goto L16;
        qam((int) (((double) r6) * 0.7d));     // Catch: Throwable -> L14
    L16:
        monitor-exit(this);
        return;
    L18:
        monitor-exit(this);
    }

    public synchronized void qam(int r4) {
        monitor-enter(this);
        int r3 = this.qam.size() - r4;     // Catch: Throwable -> L9
        if (r3 <= 0) goto L11;
        Iterator<Map.Entry<K, SoftReference<V>>> r5 = this.qam.entrySet().iterator();     // Catch: Throwable -> L9
        int r6 = 0;
    L6:
        if (r6 >= r3) goto L11;
        r5.next();     // Catch: Throwable -> L9
        r5.remove();     // Catch: Throwable -> L9
        r6 = r6 + 1;
    L11:
        if (r4 != 0) goto L14;
        monitor-exit(this);
        return;
    L14:
        Iterator<Map.Entry<K, SoftReference<V>>> r7 = this.qam.entrySet().iterator();     // Catch: Throwable -> L9
    L15:
        if (r7.hasNext() == false) goto L21;
        if (r7.next().getValue().get() != null) goto L15;
        r7.remove();     // Catch: Throwable -> L9
        goto L15
    L21:
        monitor-exit(this);
        return;
    L9:
        th = move-exception;
        throw th;
    }
}
