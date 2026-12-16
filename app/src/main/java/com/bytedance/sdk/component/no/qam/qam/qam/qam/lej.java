package com.bytedance.sdk.component.no.qam.qam.qam.qam;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.vpf;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class lej {
    private static int lej = 20;
    private boolean jdl;
    protected final List<com.bytedance.sdk.component.no.qam.sh.qam> nf;
    private volatile boolean no;
    private final Context qam;
    private boolean qgq;
    private final List<com.bytedance.sdk.component.no.qam.sh.qam> sh;
    private boolean wc;
    private final Runnable xi;

    static {
    }

    public lej(Context r3) {
        this.nf = new ArrayList();
        this.sh = new ArrayList();
        this.wc = false;
        this.no = false;
        this.qgq = true;
        this.xi = new AnonymousClass1(this);
        this.qam = r3;
        com.bytedance.sdk.component.no.qam.jdl r4 = com.bytedance.sdk.component.no.qam.no.wc().qi();     // Catch: Throwable -> L8
        if (r4 == null) goto L6;
        this.qgq = r4.mug();     // Catch: Throwable -> L8
        this.jdl = r4.cd();     // Catch: Throwable -> L8
        lej = r4.qi();     // Catch: Throwable -> L8
    L6:
        vpf.qam("DBInsertMemRepo", new Object[]{"enableOpt:" + this.qgq + ",BATCH_SIZE:" + lej, Boolean.valueOf(this.jdl)});     // Catch: Throwable -> L8
        return;
    }

    static /* synthetic */ List nf(lej r3) {
        return r3.sh;
    }

    static /* synthetic */ boolean qam(lej r3) {
        return r3.jdl;
    }

    public Context jdl() {
        return this.qam;
    }

    public abstract String nf();

    protected synchronized void sh(List<String> r4) {
        monitor-enter(this);
        if (r4 != null) goto L32;
    L28:
        monitor-exit(this);
        return;
    L32:
    L25:
        th = move-exception;
        throw th;
    L5:
        if (r4.isEmpty() == true) goto L28;
        Iterator<com.bytedance.sdk.component.no.qam.sh.qam> r3 = this.nf.iterator();     // Catch: Throwable -> L18
    L9:
        if (r3.hasNext() == false) goto L20;
        com.bytedance.sdk.component.no.qam.sh.qam r5 = r3.next();     // Catch: Throwable -> L18
        if (r5 == null) goto L9;
        String r6 = r5.lej();     // Catch: Throwable -> L18
        if (TextUtils.isEmpty(r6) == true) goto L9;
        if (r4.contains(r6) == false) goto L9;
        r3.remove();     // Catch: Throwable -> L18
    L20:
        monitor-exit(this);
        return;
    L18:
        th = move-exception;
        nf();     // Catch: Throwable -> L25
        th.getMessage();     // Catch: Throwable -> L25
    }

    protected long wc() {
        return 10000;
    }

    static /* synthetic */ boolean nf(lej r3, boolean r4) {
        r3.wc = r4;
        return r4;
    }

    static /* synthetic */ boolean qam(lej r3, boolean r4) {
        r3.no = r4;
        return r4;
    }

    public void jdl(List<com.bytedance.sdk.component.no.qam.sh.qam> r3) {
        com.bytedance.sdk.component.no.qam.qam.qam.lej.qam(jdl(), nf(), r3);
    }

    private void qam() {
        if (this.wc == true) goto L10;
        if (this.jdl == false) goto L7;
        long r3 = wc();
    L8:
        com.bytedance.sdk.component.no.qam.no.qam.qam().postDelayed(this.xi, r3);
        this.wc = true;
        goto L10
    L7:
        r3 = com.bytedance.sdk.component.no.qam.no.qam.nf();
    L10:
        if (this.qgq == true) goto L13;
        return;
    L13:
        if (this.nf.size() >= lej) goto L15;
        return;
    L15:
        if (this.no == true) goto L21;
        com.bytedance.sdk.component.no.qam.no.qam.qam().removeCallbacks(this.xi);
        com.bytedance.sdk.component.no.qam.no.qam.qam().post(this.xi);
        this.wc = true;
        this.no = true;
        return;
    }

    public synchronized void qam(com.bytedance.sdk.component.no.qam.sh.qam r3) {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (r3.wc() != null) goto L6;
    L11:
        monitor-exit(this);
        return;
    L6:
        if (TextUtils.isEmpty(r3.lej()) == true) goto L11;
        this.nf.add(r3);     // Catch: Throwable -> L9
        qam();     // Catch: Throwable -> L9
        goto L11
    }
}
