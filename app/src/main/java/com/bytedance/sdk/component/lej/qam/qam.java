package com.bytedance.sdk.component.lej.qam;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes2.dex */
public class qam {
    long jdl;
    long lej;
    long nf;
    long no;
    long qam;
    long qgq;
    long sh;
    long wc;

    public qam() {
        this.qam = SystemClock.elapsedRealtime();
    }

    public long cd() {
        return this.nf;
    }

    public void dvi() {
        this.no = SystemClock.elapsedRealtime();
    }

    public void jdl() {
        this.wc = SystemClock.elapsedRealtime();
    }

    public void lej() {
        this.jdl = SystemClock.elapsedRealtime();
    }

    public void mug() {
        this.qgq = SystemClock.elapsedRealtime();
    }

    public void nf() {
        this.sh = SystemClock.elapsedRealtime();
    }

    public long nih() {
        return this.no;
    }

    public long no() {
        return this.lej;
    }

    public long oe() {
        return this.qgq;
    }

    public void qam() {
        this.lej = SystemClock.elapsedRealtime();
    }

    public long qgq() {
        return this.sh;
    }

    public void qi() {
        this.nf = SystemClock.elapsedRealtime();
    }

    public long sh() {
        return this.qam;
    }

    public String toString() {
        return "RequestHttpTime{requestBuildTs=" + this.qam + ", asyncCallExecTs=" + this.nf + ", requestStartExecTs=" + this.lej + ", requestConnectStartTs=" + this.sh + ", requestConnectFinishTs=" + this.jdl + ", reqCallServerStartTs=" + this.no + ", reqCallServerFinishTs=" + this.qgq + '}';
    }

    public long wc() {
        return this.wc;
    }

    public long xi() {
        return this.jdl;
    }
}
