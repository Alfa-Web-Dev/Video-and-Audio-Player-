package com.bytedance.sdk.component.wc.nf.lej;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.bytedance.sdk.component.wc.jgs;
import com.bytedance.sdk.component.wc.mug;
import com.bytedance.sdk.component.wc.qz;
import com.bytedance.sdk.component.wc.vpf;
import com.bytedance.sdk.component.wc.xp;
import java.io.File;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes2.dex */
public class wc {
    private Map<String, com.bytedance.sdk.component.wc.lej> jdl;
    private volatile xp lej;
    private final mug nf;
    private ExecutorService no;
    private Map<String, List<lej>> qam;
    private ExecutorService qgq;
    private volatile qz sh;
    private com.bytedance.sdk.component.wc.sh wc;
    private Context xi;

    public wc(Context r3, mug r4) {
        this.qam = new ConcurrentHashMap();
        this.jdl = new ConcurrentHashMap();
        this.nf = (mug) no.qam(r4);
        this.xi = r3;
        com.bytedance.sdk.component.wc.nf.lej.qam.nf.qam(r3, r4.jdl());
    }

    private ExecutorService dvi() {
        ExecutorService r3 = this.nf.qam();
        if (r3 == null) goto L6;
        return r3;
    L6:
        return com.bytedance.sdk.component.wc.nf.qam.nf.qam();
    }

    private com.bytedance.sdk.component.wc.sh nih() {
        com.bytedance.sdk.component.wc.sh r3 = this.nf.lej();
        if (r3 == null) goto L5;
        return r3;
    L5:
        return new com.bytedance.sdk.component.wc.qam.qam();
    }

    public com.bytedance.sdk.component.wc.sh jdl() {
        if (this.wc != null) goto L6;
        this.wc = nih();
    L6:
        return this.wc;
    }

    public qz lej() {
        return this.sh;
    }

    public boolean nf() {
        return this.nf.no();
    }

    public jgs no() {
        mug r3 = this.nf;
        if (r3 != null) goto L5;
        return null;
    L5:
        return r3.wc();
    }

    public Context qam() {
        return this.xi;
    }

    public ExecutorService qgq() {
        vpf r3 = this.nf.nf();
        if (r3 == null) goto L8;
        ExecutorService r4 = r3.nf();
        if (r4 == null) goto L8;
        return r4;
    L8:
        if (this.qgq != null) goto L11;
        this.qgq = com.bytedance.sdk.component.wc.nf.qam.nf.qam();
    L11:
        return this.qgq;
    }

    public Collection<com.bytedance.sdk.component.wc.lej> sh() {
        return this.jdl.values();
    }

    public ExecutorService wc() {
        vpf r3 = this.nf.nf();
        if (r3 == null) goto L8;
        ExecutorService r4 = r3.qam();
        if (r4 == null) goto L8;
        return r4;
    L8:
        if (this.no != null) goto L11;
        this.no = dvi();
    L11:
        return this.no;
    }

    public Map<String, List<lej>> xi() {
        return this.qam;
    }

    private com.bytedance.sdk.component.wc.lej sh(com.bytedance.sdk.component.wc.nf r5) {
        com.bytedance.sdk.component.wc.lej r3 = this.nf.sh();
        if (r3 == null) goto L6;
        return r3;
    L6:
        return new com.bytedance.sdk.component.wc.nf.lej.qam.qam.nf(r5.qgq(), r5.qam());
    }

    public com.bytedance.sdk.component.wc.lej lej(com.bytedance.sdk.component.wc.nf r3) {
        if (r3 != null) goto L4;
        r3 = com.bytedance.sdk.component.wc.nf.lej.qam.nf.xi();
    L4:
        String r4 = r3.qgq().toString();
        com.bytedance.sdk.component.wc.lej r5 = this.jdl.get(r4);
        if (r5 != null) goto L8;
        com.bytedance.sdk.component.wc.lej r6 = sh(r3);
        this.jdl.put(r4, r6);
        return r6;
    L8:
        return r5;
    }

    public qz nf(com.bytedance.sdk.component.wc.nf r4) {
        if (r4 != null) goto L5;
        r4 = com.bytedance.sdk.component.wc.nf.lej.qam.nf.xi();
    L5:
        if (this.sh != null) goto L18;
        monitor-enter(com.bytedance.sdk.component.wc.nf.lej.qam.nf.nf.class);
    L11:
        th = move-exception;
        throw th;
    L9:
        if (this.sh != null) goto L13;
        this.sh = new com.bytedance.sdk.component.wc.nf.lej.qam.nf.nf(r4.nf(), r4.sh());     // Catch: Throwable -> L11
    L13:
        monitor-exit(com.bytedance.sdk.component.wc.nf.lej.qam.nf.nf.class);     // Catch: Throwable -> L11
    L18:
        return this.sh;
    }

    public xp qam(com.bytedance.sdk.component.wc.nf r5) {
        if (r5 != null) goto L5;
        r5 = com.bytedance.sdk.component.wc.nf.lej.qam.nf.xi();
    L5:
        if (this.lej != null) goto L18;
        monitor-enter(com.bytedance.sdk.component.wc.nf.lej.qam.nf.lej.class);
    L11:
        th = move-exception;
        throw th;
    L9:
        if (this.lej != null) goto L13;
        this.lej = new com.bytedance.sdk.component.wc.nf.lej.qam.nf.lej(new com.bytedance.sdk.component.wc.nf.lej.qam.nf.qam(r5.nf(), r5.lej()));     // Catch: Throwable -> L11
    L13:
        monitor-exit(com.bytedance.sdk.component.wc.nf.lej.qam.nf.lej.class);     // Catch: Throwable -> L11
    L18:
        return this.lej;
    }

    public com.bytedance.sdk.component.wc.lej qam(String r3) {
        return lej(com.bytedance.sdk.component.wc.nf.lej.qam.nf.qam(new File(r3)));
    }

    public com.bytedance.sdk.component.wc.nf.lej.nf.nf qam(lej r9) {
        ImageView.ScaleType r3 = r9.xi();
        if (r3 != null) goto L5;
        r3 = com.bytedance.sdk.component.wc.nf.lej.nf.nf.qam;
    L5:
        ImageView.ScaleType r4 = r3;
        Bitmap.Config r5 = r9.nih();
        if (r5 != null) goto L8;
        r5 = com.bytedance.sdk.component.wc.nf.lej.nf.nf.nf;
    L8:
        int r6 = r9.nf();
        int r7 = r9.lej();
        return new com.bytedance.sdk.component.wc.nf.lej.nf.nf(r6, r7, r4, r5, r9.sh(), r9.jdl());
    }
}
