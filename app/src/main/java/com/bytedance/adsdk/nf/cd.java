package com.bytedance.adsdk.nf;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class cd<K, V> {
    private int jdl;
    private int lej;
    private int nf;
    private int no;
    private final LinkedHashMap<K, V> qam;
    private int qgq;
    private int sh;
    private int wc;

    public cd(int r4) {
        if (r4 <= 0) goto L7;
        this.lej = r4;
        this.qam = new LinkedHashMap(0, 0.75f, true);
        return;
    L7:
        throw new IllegalArgumentException("maxSize <= 0");
    }

    private int lej(K r4, V r5) {
        int r3 = nf(r4, r5);
        if (r3 < 0) goto L6;
        return r3;
    L6:
        throw new IllegalStateException("Negative size: " + r4 + "=" + r5);
    }

    protected int nf(K r3, V r4) {
        return 1;
    }

    public final V qam(K r4) {
        if (r4 == null) goto L34;
        monitor-enter(this);
        V r3 = this.qam.get(r4);     // Catch: Throwable -> L9
        if (r3 == null) goto L11;
        this.no++;     // Catch: Throwable -> L9
        monitor-exit(this);     // Catch: Throwable -> L9
        return r3;
    L11:
        this.qgq++;     // Catch: Throwable -> L9
        monitor-exit(this);     // Catch: Throwable -> L9
        V r5 = nf(r4);
        if (r5 != null) goto L17;
        return null;
    L17:
        monitor-enter(this);
        this.jdl++;     // Catch: Throwable -> L21
        V r6 = this.qam.put(r4, r5);     // Catch: Throwable -> L21
        if (r6 == null) goto L23;
        this.qam.put(r4, r6);     // Catch: Throwable -> L21
    L24:
        monitor-exit(this);     // Catch: Throwable -> L21
        if (r6 == null) goto L27;
        return r6;
    L27:
        qam(this.lej);
        return r5;
    L23:
        this.nf += lej(r4, r5);     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        throw th;
    L9:
        th = move-exception;
        throw th;
    L34:
        throw new NullPointerException("key == null");
    }

    public final synchronized String toString() {
        monitor-enter(this);
        int r3 = this.no;     // Catch: Throwable -> L6
        int r4 = this.qgq + r3;     // Catch: Throwable -> L6
        if (r4 == 0) goto L8;
        int r5 = (r3 * 100) / r4;     // Catch: Throwable -> L6
    L9:
        String r6 = String.format(Locale.US, "LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", new Object[]{Integer.valueOf(this.lej), Integer.valueOf(this.no), Integer.valueOf(this.qgq), Integer.valueOf(r5)});     // Catch: Throwable -> L6
        monitor-exit(this);
        return r6;
    L8:
        r5 = 0;
    L6:
        th = move-exception;
        throw th;
    }

    protected V nf(K r3) {
        return null;
    }

    public final V qam(K r3, V r4) {
        if (r3 == null) goto L16;
        if (r4 == null) goto L16;
        monitor-enter(this);
        this.sh++;     // Catch: Throwable -> L8
        this.nf += lej(r3, r4);     // Catch: Throwable -> L8
        V r5 = this.qam.put(r3, r4);     // Catch: Throwable -> L8
        if (r5 == null) goto L10;
        this.nf -= lej(r3, r5);     // Catch: Throwable -> L8
    L10:
        monitor-exit(this);     // Catch: Throwable -> L8
        qam(this.lej);
        return r5;
    L8:
        th = move-exception;
        throw th;
    L16:
        throw new NullPointerException("key == null || value == null");
    }

    public void qam(int r4) {
    L2:
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.nf < 0) goto L23;
        if (this.qam.isEmpty() == false) goto L13;
        if (this.nf != 0) goto L23;
    L13:
        if (this.nf <= r4) goto L20;
        if (this.qam.isEmpty() == true) goto L20;
        Map.Entry<K, V> r3 = this.qam.entrySet().iterator().next();     // Catch: Throwable -> L10
        K r5 = r3.getKey();     // Catch: Throwable -> L10
        V r6 = r3.getValue();     // Catch: Throwable -> L10
        this.qam.remove(r5);     // Catch: Throwable -> L10
        this.nf -= lej(r5, r6);     // Catch: Throwable -> L10
        this.wc++;     // Catch: Throwable -> L10
        monitor-exit(this);     // Catch: Throwable -> L10
    L20:
        monitor-exit(this);     // Catch: Throwable -> L10
        return;
    L23:
        throw new IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");     // Catch: Throwable -> L10
    }
}
