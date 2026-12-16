package com.bytedance.adsdk.ugeno.nf.nf;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: loaded from: classes2.dex */
final class jdl {
    private static Handler nf;
    private static HandlerThread qam;
    private volatile int dvi;
    private wc jdl;
    private final sh lej;
    private volatile int nih;
    private final Object no;
    private final Runnable oe;
    private volatile boolean qgq;
    private wc sh;
    private wc wc;
    private long xi;

    jdl(nf r3) {
        this.sh = new wc();
        this.jdl = new wc();
        this.wc = new wc();
        this.no = new Object();
        this.oe = new AnonymousClass1(this);
        this.lej = new sh(r3);
    }

    static /* synthetic */ sh jdl(jdl r3) {
        return r3.lej;
    }

    static /* synthetic */ int lej(jdl r3) {
        return r3.nih;
    }

    static /* synthetic */ long nf(jdl r3) {
        return r3.xi;
    }

    static /* synthetic */ Handler no() {
        return qgq();
    }

    static /* synthetic */ long qam(jdl r3, long r4) {
        r3.xi = r4;
        return r4;
    }

    static /* synthetic */ wc qgq(jdl r3) {
        return r3.jdl;
    }

    static /* synthetic */ int sh(jdl r3) {
        return r3.dvi;
    }

    static /* synthetic */ wc wc(jdl r3) {
        return r3.sh;
    }

    static /* synthetic */ wc nf(jdl r3, wc r4) {
        r3.sh = r4;
        return r4;
    }

    static /* synthetic */ Object no(jdl r3) {
        return r3.no;
    }

    static /* synthetic */ wc qam(jdl r3, wc r4) {
        r3.jdl = r4;
        return r4;
    }

    private static synchronized Handler qgq() {
        monitor-enter(jdl.class);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (qam != null) goto L9;
        HandlerThread r3 = new HandlerThread("ugen-particle-physics", 10);     // Catch: Throwable -> L7
        qam = r3;     // Catch: Throwable -> L7
        r3.start();     // Catch: Throwable -> L7
        nf = new Handler(qam.getLooper());     // Catch: Throwable -> L7
    L9:
        Handler r4 = nf;     // Catch: Throwable -> L7
        monitor-exit(jdl.class);
        return r4;
    }

    void jdl() {
        this.qgq = false;
        qgq().removeCallbacks(this.oe);
    }

    nf.sh[] lej() {
        return this.lej.qam();
    }

    void sh() {
        if (this.qgq == false) goto L5;
        return;
    L5:
        this.qgq = true;
        this.xi = 0;
        qgq().post(this.oe);
    }

    void wc() {
        jdl();
        Object r3 = this.no;
        monitor-enter(r3);
        this.sh = new wc();     // Catch: Throwable -> L7
        this.jdl = new wc();     // Catch: Throwable -> L7
        this.wc = new wc();     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    static /* synthetic */ boolean qam(jdl r3) {
        return r3.qgq;
    }

    nf nf() {
        return this.lej.nf();
    }

    void qam(int r3, int r4) {
        this.nih = r3;
        this.dvi = r4;
    }

    wc qam() {
        Object r3 = this.no;
        monitor-enter(r3);
        wc r4 = this.wc;     // Catch: Throwable -> L7
        wc r5 = this.jdl;     // Catch: Throwable -> L7
        this.wc = r5;     // Catch: Throwable -> L7
        this.jdl = r4;     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return r5;
    L7:
        th = move-exception;
        throw th;
    }
}
