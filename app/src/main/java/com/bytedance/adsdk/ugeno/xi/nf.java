package com.bytedance.adsdk.ugeno.xi;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes2.dex */
public abstract class nf {
    private DataSetObserver nf;
    private final DataSetObservable qam;

    public nf() {
        this.qam = new DataSetObservable();
    }

    public void lej() {
        monitor-enter(this);
        DataSetObserver r3 = this.nf;     // Catch: Throwable -> L6
        if (r3 == null) goto L8;
        r3.onChanged();     // Catch: Throwable -> L6
    L8:
        monitor-exit(this);     // Catch: Throwable -> L6
        this.qam.notifyChanged();
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public Parcelable nf() {
        return null;
    }

    public float qam(int r3) {
        return 1.0f;
    }

    public abstract int qam();

    public abstract boolean qam(View r3, Object r4);

    public int qam(Object r3) {
        return -1;
    }

    public Object qam(ViewGroup r3, int r4) {
        return qam(r3, r4);
    }

    public void qam(ViewGroup r3, int r4, Object r5) {
        qam(r3, r4, r5);
    }

    @Deprecated
    public Object qam(View r3, int r4) {
        throw new UnsupportedOperationException("Required method instantiateItem was not overridden");
    }

    @Deprecated
    public void qam(View r3, int r4, Object r5) {
        throw new UnsupportedOperationException("Required method destroyItem was not overridden");
    }

    void qam(DataSetObserver r3) {
        monitor-enter(this);
        this.nf = r3;     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
