package com.bytedance.sdk.component.adexpress.qam.nf;

import android.content.Context;
import android.text.TextUtils;
import java.io.File;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
public class jdl extends lej {
    private static volatile jdl nf;
    private static File qam;
    private boolean jdl;
    private AtomicBoolean lej;
    private AtomicInteger no;
    private AtomicLong qgq;
    private AtomicBoolean sh;
    private AtomicBoolean wc;

    private jdl() {
        this.lej = new AtomicBoolean(true);
        this.sh = new AtomicBoolean(false);
        this.jdl = false;
        this.wc = new AtomicBoolean(false);
        this.no = new AtomicInteger(0);
        this.qgq = new AtomicLong();
        xi();
    }

    public static jdl nf() {
        if (nf != null) goto L16;
        monitor-enter(jdl.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (nf != null) goto L11;
        nf = new jdl();     // Catch: Throwable -> L9
    L11:
        monitor-exit(jdl.class);     // Catch: Throwable -> L9
    L16:
        return nf;
    }

    private void nih() {
        if (this.no.getAndSet(0) > 0) goto L5;
        return;
    L5:
        if ((System.currentTimeMillis() - this.qgq.get()) <= 600000) goto L9;
        no();
        return;
    }

    static /* synthetic */ AtomicBoolean qam(jdl r3) {
        return r3.lej;
    }

    public static File qgq() {
        if (qam != null) goto L14;
        File r3 = sh.qam();     // Catch: Throwable -> L11
        Context r4 = com.bytedance.sdk.component.adexpress.qam.qam.qam.qam().lej().nf();     // Catch: Throwable -> L11
        if (r4 == null) goto L8;
        File r5 = com.bytedance.sdk.component.utils.no.qam(r4, "tt_tmpl_pkg");     // Catch: Throwable -> L11
    L9:
        File r6 = new File(r5, "template");     // Catch: Throwable -> L11
        r6.mkdirs();     // Catch: Throwable -> L11
        qam = r6;     // Catch: Throwable -> L11
        goto L14
    L8:
        r5 = new File(r3, "tt_tmpl_pkg");     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJsyYdD2VjCEqErU+s=", "b+sghQ+9fcKtS9lcixSy", "XOs5oQaxecuBXtJ5hQM=", 274);
    L14:
        return qam;
    }

    private void xi() {
        final String r3 = "init";
        com.bytedance.sdk.component.adexpress.sh.sh.nf(new AnonymousClass1(this, r3), 10);
    }

    public boolean jdl() {
        return this.jdl;
    }

    public void lej() {
        xi();
    }

    public void no() {
        qam(false);
    }

    public void sh() {
        com.bytedance.sdk.component.adexpress.qam.lej.qam r3 = qgq.nf();
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.qgq() == false) goto L13;
        boolean r4 = qam(r3);
        if (r4 == true) goto L10;
        qgq.sh();
    L10:
        this.jdl = r4;
        return;
    }

    public com.bytedance.sdk.component.adexpress.qam.lej.qam wc() {
        return qgq.nf();
    }

    public boolean qam(com.bytedance.sdk.component.adexpress.qam.lej.qam r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if (qam(r3.qam()) == false) goto L8;
        return true;
    L8:
        if (qam(r3.jdl()) == false) goto L10;
        return true;
    L10:
        if (qam(r3.wc()) == true) goto L16;
        return false;
    L16:
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.qam.nf.lej
    public File qam() {
        return qgq();
    }

    public void qam(boolean r7) {
        if (this.lej.get() == true) goto L61;
    L10:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJsyYdD2VjCEqErU+s=", "b+sghQ+9fcKtS9lcixSy", "V+EskTe5ZNeMS8NY", 239);
        return;
    L6:
        if (this.sh.get() == false) goto L13;
        if (r7 == false) goto L12;
        this.no.getAndIncrement();     // Catch: Throwable -> L10
        return;
    L12:
        return;
    L13:
        boolean r3 = true;
        this.sh.set(true);     // Catch: Throwable -> L10
        com.bytedance.sdk.component.adexpress.qam.lej.qam r8 = com.bytedance.sdk.component.adexpress.qam.qam.qam.qam().lej().jdl();     // Catch: Throwable -> L10
        com.bytedance.sdk.component.adexpress.qam.lej.qam r4 = qgq.nf();     // Catch: Throwable -> L10
        if (r8 != null) goto L16;
    L56:
        this.sh.set(false);     // Catch: Throwable -> L10
        qam(109);     // Catch: Throwable -> L10
        return;
    L16:
        if (r8.qgq() == false) goto L56;
        if (qgq.nf(r8) == true) goto L23;
        this.sh.set(false);     // Catch: Throwable -> L10
        this.qgq.set(System.currentTimeMillis());     // Catch: Throwable -> L10
        return;
    L23:
        if (com.bytedance.sdk.component.adexpress.qam.qam.qam.qam().lej() == null) goto L25;
        com.bytedance.sdk.component.adexpress.qam.qam.qam.qam().lej().lej().post(new AnonymousClass2(this));     // Catch: Throwable -> L10
    L25:
        qgq.qam(r8);     // Catch: Throwable -> L10
        if (r8.jdl() != null) goto L28;
    L30:
        boolean r5 = false;
    L32:
        if (r8.qam().size() == 0) goto L37;
        List<com.bytedance.sdk.component.adexpress.qam.lej.qam.C0055qam> r6 = qam(r8, r4);     // Catch: Throwable -> L10
        if (r6 == null) goto L36;
        boolean r9 = true;
    L38:
        if (r5 == true) goto L50;
        List<com.bytedance.sdk.component.adexpress.qam.lej.qam.C0055qam> r10 = nf(r8, r4);     // Catch: Throwable -> L10
        if (r6 == null) goto L43;
        if (r10 == null) goto L43;
        r6.addAll(r10);     // Catch: Throwable -> L10
    L44:
        if (r10 != null) goto L47;
        r3 = false;
    L47:
        if (r10 != null) goto L49;
        this.sh.set(false);     // Catch: Throwable -> L10
    L49:
        r9 = r3;
    L43:
        r6 = r10;
    L50:
        if (r9 == true) goto L52;
    L54:
        sh();     // Catch: Throwable -> L10
        this.sh.set(false);     // Catch: Throwable -> L10
        this.qgq.set(System.currentTimeMillis());     // Catch: Throwable -> L10
        nih();     // Catch: Throwable -> L10
        return;
    L52:
        if (qam(r8) == false) goto L54;
        qgq.qam(r8);     // Catch: Throwable -> L10
        qgq.lej();     // Catch: Throwable -> L10
        nf(r6);     // Catch: Throwable -> L10
        goto L54
    L36:
        r9 = false;
        goto L38
    L37:
        r6 = null;
        r9 = r5;
        goto L38
    L28:
        if (TextUtils.isEmpty(r8.jdl().qam()) == true) goto L30;
        r5 = qam(r8.jdl().qam());     // Catch: Throwable -> L10
        goto L32
    }
}
