package com.bytedance.sdk.component.no.qam.nf;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.sdk.component.no.qam.jdl;
import com.bytedance.sdk.component.no.qam.no;
import java.util.Comparator;
import java.util.concurrent.Executor;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
public class sh {
    public static final AtomicLong jdl = null;
    public static final long no = 0;
    public static final sh qam = null;
    public static long qgq;
    public static final com.bytedance.sdk.component.no.qam.nf.qam.qam sh = null;
    public static final AtomicLong wc = null;
    private final Comparator<com.bytedance.sdk.component.no.qam.sh.qam> dvi;
    public volatile boolean lej;
    public volatile boolean nf;
    private volatile Handler nih;
    private final PriorityBlockingQueue<com.bytedance.sdk.component.no.qam.sh.qam> oe;
    private volatile com.bytedance.sdk.component.no.qam.nf.nf.lej xi;

    static {
        qam = new sh();
        sh = new com.bytedance.sdk.component.no.qam.nf.qam.qam();
        jdl = new AtomicLong(0);
        wc = new AtomicLong(0);
        no = System.currentTimeMillis();
        qgq = 0;
    }

    private sh() {
        this.nf = false;
        this.lej = false;
        Comparator<com.bytedance.sdk.component.no.qam.sh.qam> r3 = new AnonymousClass1(this);
        this.dvi = r3;
        this.oe = new PriorityBlockingQueue(8, r3);
    }

    static /* synthetic */ int qam(sh r3, com.bytedance.sdk.component.no.qam.sh.qam r4, com.bytedance.sdk.component.no.qam.sh.qam r5) {
        return r3.qam(r4, r5);
    }

    public void jdl() {
        com.bytedance.sdk.component.no.qam.lej.nf.qam(sh.ouv(), 1);
        final com.bytedance.sdk.component.no.qam.nf.nf.lej r3 = this.xi;
        if (Looper.myLooper() != Looper.getMainLooper()) goto L12;
        jdl r4 = no.wc().qi();
        if (r4 == null) goto L15;
        Executor r5 = r4.sh();
        if (r5 != null) goto L9;
        r5 = r4.jdl();
    L9:
        if (r5 == null) goto L16;
        final String r6 = "flush";
        r5.execute(new AnonymousClass3(this, r6, r3));
        return;
    L16:
        return;
    L15:
        return;
    L12:
        if (r3 == null) goto L17;
        r3.lej(2);
        return;
    }

    public void lej() {
        if (this.xi != null) goto L5;
        return;
    L5:
        if (this.xi.isAlive() == false) goto L24;
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L8:
        if (this.xi != null) goto L10;
    L17:
        monitor-exit(this);     // Catch: Throwable -> L14
        return;
    L10:
        if (this.xi.isAlive() == false) goto L17;
        if (this.nih == null) goto L16;
        this.nih.removeCallbacksAndMessages(null);     // Catch: Throwable -> L14
    L16:
        this.xi.qam(false);     // Catch: Throwable -> L14
        this.xi.quitSafely();     // Catch: Throwable -> L14
        this.xi = null;     // Catch: Throwable -> L14
        goto L17
    }

    public void nf() {
        sh();
        jdl();
    }

    public boolean sh() {
    L16:
        th = move-exception;
        th.getMessage();
        return false;
    L3:
        if (this.xi == null) goto L5;
        return false;
    L5:
        if (com.bytedance.sdk.component.no.qam.nf.nf() == true) goto L27;
        monitor-enter(this);     // Catch: Throwable -> L16
    L12:
        th = move-exception;
        throw th;     // Catch: Throwable -> L16
    L8:
        if (this.xi != null) goto L14;
        this.xi = new com.bytedance.sdk.component.no.qam.nf.nf.lej(this.oe);     // Catch: Throwable -> L12
        this.xi.start();     // Catch: Throwable -> L12
        monitor-exit(this);     // Catch: Throwable -> L12
        return true;
    L14:
        monitor-exit(this);     // Catch: Throwable -> L16
        return false;
    L27:
        return false;
    }

    static /* synthetic */ void qam(sh r3, jdl r4, long r5) {
        r3.qam(r4, r5);
    }

    public PriorityBlockingQueue<com.bytedance.sdk.component.no.qam.sh.qam> qam() {
        return this.oe;
    }

    private int qam(com.bytedance.sdk.component.no.qam.sh.qam r13, com.bytedance.sdk.component.no.qam.sh.qam r14) {
        if (r13 != null) goto L8;
        if (r14 != null) goto L6;
        return 0;
    L6:
        return -1;
    L8:
        if (r14 != null) goto L12;
        return 1;
    L12:
        if (r13.jdl() != r14.jdl()) goto L41;
        if (r13.qam() == null) goto L16;
        long r4 = r13.qam().qam();
        long r6 = r13.qam().nf();
    L18:
        if (r14.qam() == null) goto L20;
        long r8 = r14.qam().qam();
        long r15 = r14.qam().nf();
    L22:
        if (r4 != 0) goto L24;
    L39:
        return 0;
    L24:
        if (r8 == 0) goto L39;
        long r5 = r4 - r8;
        if (Math.abs(r5) <= 2147483647L) goto L29;
        return 0;
    L29:
        if (r5 != 0) goto L38;
        if (r6 != 0) goto L33;
    L36:
        return 0;
    L33:
        if (r15 == 0) goto L36;
        return (int) (r6 - r15);
    L38:
        return (int) r5;
    L20:
        r15 = 0;
        r8 = 0;
        goto L22
    L16:
        r4 = 0;
        r6 = 0;
        goto L18
    L41:
        return r13.jdl() - r14.jdl();
    }

    public void qam(Handler r3) {
        this.nih = r3;
    }

    public void qam(com.bytedance.sdk.component.no.qam.sh.qam r3, int r4) {
        sh();
        jdl r5 = no.wc().qi();
        com.bytedance.sdk.component.no.qam.nf.nf.lej r6 = this.xi;
        if (r6 == null) goto L10;
        qam(r5, r3);
        if (r3.jdl() != 4) goto L7;
        boolean r7 = true;
    L8:
        r6.qam(r3, r7);
        return;
    L7:
        r7 = false;
        goto L8
    }

    private void qam(final jdl r9, com.bytedance.sdk.component.no.qam.sh.qam r10) {
        if (r9 == null) goto L34;
        if (r9.no() == false) goto L34;
        if (r10 != null) goto L7;
    L11:
        long r3 = 0;
    L9:
        final long r6 = r3;
        if (r6 != 1) goto L15;
        qgq = System.currentTimeMillis();     // Catch: Exception -> L30
    L15:
        AtomicLong r11 = sh.pg();     // Catch: Exception -> L30
        com.bytedance.sdk.component.no.qam.lej.nf.qam(r11, 1);     // Catch: Exception -> L30
        if (r11.get() != 200) goto L34;
        if (Looper.getMainLooper() != Looper.myLooper()) goto L27;
        Executor r12 = r9.sh();     // Catch: Exception -> L30
        if (r12 != null) goto L22;
        r12 = r9.jdl();     // Catch: Exception -> L30
    L22:
        if (r12 == null) goto L34;
        final String r4 = "report";
        r12.execute(new AnonymousClass2(this, r4, r9, r6));     // Catch: Exception -> L29
        return;
    L27:
        qam(r9, r6);     // Catch: Exception -> L29
        return;
    L35:
        return;
    L7:
        if (r10.qam() == null) goto L11;
        r3 = r10.qam().nf();     // Catch: Exception -> L30
    }

    private void qam(jdl r3, long r4) {
        com.bytedance.sdk.component.no.qam.nf.nf.lej r5 = this.xi;
        if (r3 == null) goto L8;
        if (r5 == null) goto L9;
        com.bytedance.sdk.component.no.qam.nf.qam.qam r6 = sh;
        r5.qam(r3.qam(r6.nf(r4)), true);
        r6.ny();
        return;
    L9:
        return;
    }
}
