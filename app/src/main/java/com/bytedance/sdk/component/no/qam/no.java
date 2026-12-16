package com.bytedance.sdk.component.no.qam;

import android.content.Context;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class no {
    private static no oe;
    private static volatile com.bytedance.sdk.component.no.qam.jdl.qam xi;
    private long cd;
    private volatile Map<Integer, com.bytedance.sdk.component.no.qam.nf.lej> dvi;
    private volatile com.bytedance.sdk.component.no.qam.sh.nf.qam jdl;
    private volatile com.bytedance.sdk.component.no.qam.sh.nf.qam lej;
    private final AtomicBoolean mug;
    private volatile com.bytedance.sdk.component.no.qam.sh.nf.qam nf;
    private volatile com.bytedance.sdk.component.no.qam.nf.lej nih;
    private volatile com.bytedance.sdk.component.no.qam.qam.jdl no;
    private volatile Context qam;
    private volatile jdl qgq;
    private volatile com.bytedance.sdk.component.no.qam.sh.nf.qam sh;
    private volatile com.bytedance.sdk.component.no.qam.sh.nf.qam wc;

    private no() {
        this.mug = new AtomicBoolean(false);
    }

    public static com.bytedance.sdk.component.no.qam.jdl.qam sh() {
        if (xi != null) goto L16;
        monitor-enter(no.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (xi != null) goto L11;
        xi = new com.bytedance.sdk.component.no.qam.jdl.nf();     // Catch: Throwable -> L9
    L11:
        monitor-exit(no.class);     // Catch: Throwable -> L9
    L16:
        return xi;
    }

    public static synchronized no wc() {
        monitor-enter(no.class);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (oe != null) goto L9;
        oe = new no();     // Catch: Throwable -> L7
    L9:
        no r3 = oe;     // Catch: Throwable -> L7
        monitor-exit(no.class);
        return r3;
    }

    public com.bytedance.sdk.component.no.qam.sh.nf.qam cd() {
        return this.jdl;
    }

    public com.bytedance.sdk.component.no.qam.sh.nf.qam dvi() {
        return this.nf;
    }

    public Context jdl() {
        return this.qam;
    }

    public com.bytedance.sdk.component.no.qam.qam.jdl lej() {
        return this.no;
    }

    public com.bytedance.sdk.component.no.qam.sh.nf.qam mug() {
        return this.sh;
    }

    public Map<Integer, com.bytedance.sdk.component.no.qam.nf.lej> nf() {
        return this.dvi;
    }

    public void nih() {
        com.bytedance.sdk.component.no.qam.nf.sh.qam.lej();
    }

    public com.bytedance.sdk.component.no.qam.nf.lej no() {
        return this.nih;
    }

    public com.bytedance.sdk.component.no.qam.sh.nf.qam oe() {
        return this.lej;
    }

    public boolean qam() {
        return this.mug.get();
    }

    public void qgq() {
        com.bytedance.sdk.component.no.qam.nf.sh.qam.nf();
    }

    public jdl qi() {
        return this.qgq;
    }

    public long rmk() {
        return this.cd * 86400000;
    }

    public com.bytedance.sdk.component.no.qam.sh.nf.qam xi() {
        return this.wc;
    }

    public void jdl(com.bytedance.sdk.component.no.qam.sh.nf.qam r3) {
        this.jdl = r3;
    }

    public void lej(com.bytedance.sdk.component.no.qam.sh.nf.qam r3) {
        this.lej = r3;
    }

    public void nf(com.bytedance.sdk.component.no.qam.sh.nf.qam r3) {
        this.nf = r3;
    }

    public void qam(boolean r3) {
        this.mug.set(r3);
    }

    public void qam(com.bytedance.sdk.component.no.qam.qam.jdl r3) {
        this.no = r3;
    }

    public void qam(Context r3) {
        this.qam = r3;
    }

    public void qam(com.bytedance.sdk.component.no.qam.nf.lej r3) {
        this.nih = r3;
    }

    public void qam(com.bytedance.sdk.component.no.qam.sh.nf.qam r3) {
        this.wc = r3;
    }

    public void qam(com.bytedance.sdk.component.no.qam.sh.qam r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        r3.qam(System.currentTimeMillis());
        com.bytedance.sdk.component.no.qam.nf.sh.qam.qam(r3, r3.sh());
    }

    public void sh(com.bytedance.sdk.component.no.qam.sh.nf.qam r3) {
        this.sh = r3;
    }

    public void qam(String r3, boolean r4) {
        com.bytedance.sdk.component.no.qam.wc.qam.qam().qam(r3, r4);
    }

    public void qam(String r8, List<String> r9, boolean r10, Map<String, String> r11, int r12, String r13) {
        com.bytedance.sdk.component.no.qam.wc.qam.qam().qam(r8, r9, r10, r11, r12, r13);
    }

    public void qam(jdl r3) {
        this.qgq = r3;
    }

    public void qam(long r3) {
        this.cd = r3;
    }
}
