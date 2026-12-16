package com.bytedance.adsdk.nf;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes2.dex */
public class mug<T> {
    public static Executor qam;
    private volatile oe<T> jdl;
    private final Set<dvi<Throwable>> lej;
    private final Set<dvi<T>> nf;
    private final Handler sh;

    private static class qam<T> extends FutureTask<oe<T>> {
        private mug<T> qam;

        qam(mug<T> r3, Callable<oe<T>> r4) {
            super(r4);
            this.qam = r3;
        }

        @Override // java.util.concurrent.FutureTask
        protected void done() {
        L9:
            th = move-exception;
            this.qam = null;
            throw th;
        L4:
            if (isCancelled() == false) goto L20;
            this.qam = null;
            return;
        L20:
            mug.qam(this.qam, get());     // Catch: Throwable -> L9 Throwable -> L11 InterruptedException -> L13
        L15:
            this.qam = null;
            return;
        L11:
            e = move-exception;
            mug.qam(this.qam, new oe(e));     // Catch: Throwable -> L9
            goto L15
        }
    }

    static {
        qam = Executors.newCachedThreadPool();
    }

    public mug(Callable<oe<T>> r3) {
        this(r3, false);
    }

    static /* synthetic */ oe qam(mug r3) {
        return r3.jdl;
    }

    public synchronized mug<T> lej(dvi<Throwable> r3) {
        monitor-enter(this);
        oe<T> r4 = this.jdl;     // Catch: Throwable -> L8
        if (r4 != null) goto L6;
    L10:
        this.lej.add(r3);     // Catch: Throwable -> L8
        monitor-exit(this);
        return this;
    L6:
        if (r4.nf() == null) goto L10;
        r3.qam(r4.nf());     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        throw th;
    }

    public synchronized mug<T> nf(dvi<T> r3) {
        monitor-enter(this);
        this.nf.remove(r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return this;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized mug<T> sh(dvi<Throwable> r3) {
        monitor-enter(this);
        this.lej.remove(r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return this;
    L6:
        th = move-exception;
        throw th;
    }

    mug(Callable<oe<T>> r3, boolean r4) {
        this.nf = new LinkedHashSet(1);
        this.lej = new LinkedHashSet(1);
        this.sh = new Handler(Looper.getMainLooper());
        this.jdl = null;
        if (r4 == true) goto L11;
        qam.execute(new qam(this, r3));
        return;
    L11:
        qam(r3.call());     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        qam(new oe(th));
    }

    static /* synthetic */ void qam(mug r3, oe r4) {
        r3.qam(r4);
    }

    static /* synthetic */ void qam(mug r3, Object r4) {
        r3.qam(r4);
    }

    static /* synthetic */ void qam(mug r3, Throwable r4) {
        r3.qam(r4);
    }

    private void qam(oe<T> r3) {
        if (this.jdl != null) goto L7;
        this.jdl = r3;
        qam();
        return;
    L7:
        throw new IllegalStateException("A task may only be set once.");
    }

    public synchronized mug<T> qam(dvi<T> r3) {
        monitor-enter(this);
        oe<T> r4 = this.jdl;     // Catch: Throwable -> L8
        if (r4 != null) goto L6;
    L10:
        this.nf.add(r3);     // Catch: Throwable -> L8
        monitor-exit(this);
        return this;
    L6:
        if (r4.qam() == null) goto L10;
        r3.qam(r4.qam());     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        throw th;
    }

    private void qam() {
        this.sh.post(new AnonymousClass1(this));
    }

    private synchronized void qam(T r3) {
        monitor-enter(this);
        Iterator r4 = new ArrayList(this.nf).iterator();     // Catch: Throwable -> L8
    L5:
        if (r4.hasNext() == false) goto L10;
        ((dvi) r4.next()).qam(r3);     // Catch: Throwable -> L8
        goto L5
    L10:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    private synchronized void qam(Throwable r3) {
        monitor-enter(this);
        ArrayList r4 = new ArrayList(this.lej);     // Catch: Throwable -> L12
        if (r4.isEmpty() == false) goto L7;
        monitor-exit(this);
        return;
    L7:
        Iterator r5 = r4.iterator();     // Catch: Throwable -> L12
    L9:
        if (r5.hasNext() == false) goto L14;
        ((dvi) r5.next()).qam(r3);     // Catch: Throwable -> L12
        goto L9
    L14:
        monitor-exit(this);
        return;
    L12:
        th = move-exception;
        throw th;
    }
}
