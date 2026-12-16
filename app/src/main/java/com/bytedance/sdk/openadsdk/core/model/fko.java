package com.bytedance.sdk.openadsdk.core.model;

import com.bytedance.sdk.openadsdk.utils.sn;

/* JADX INFO: loaded from: classes3.dex */
public class fko {
    private int dvi;
    private long jdl;
    private sn lej;
    private int mug;
    public long nf;
    private long nih;
    private long no;
    private long oe;
    public boolean qam;
    private long qgq;
    private sn sh;
    private long wc;
    private long xi;

    public fko() {
        this.lej = sn.lej();
        this.sh = sn.lej();
    }

    public long jdl() {
        return this.qgq;
    }

    public long lej() {
        return this.wc;
    }

    public void nf(sn r3) {
        this.sh = r3;
        this.xi = r3.qam(this.lej);
    }

    public synchronized int nih() {
        monitor-enter(this);
        int r3 = this.mug;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    public long no() {
        return this.nih;
    }

    public void qam(sn r3, sn r4, int r5, sn r6) {
        this.jdl = r3.qam(this.lej);
        this.wc = r4.qam(r3);
        this.no = r5;
        this.qgq = r6.qam(r4);
    }

    public int qgq() {
        return this.dvi;
    }

    public long sh() {
        return this.no;
    }

    public long wc() {
        return this.xi;
    }

    public long xi() {
        return this.oe;
    }

    public long nf() {
        return this.jdl;
    }

    public void nf(long r3) {
        this.oe = r3;
    }

    public synchronized void nf(int r3) {
        monitor-enter(this);
        this.mug = r3;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public void qam(sn r3) {
        this.lej = r3;
    }

    public sn qam() {
        return this.lej;
    }

    public void qam(long r3) {
        this.nih = r3;
    }

    public void qam(int r3) {
        this.dvi = r3;
    }
}
