package com.bytedance.sdk.component.wc.nf.lej.qam;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class nf implements com.bytedance.sdk.component.wc.nf, Cloneable {
    private static volatile com.bytedance.sdk.component.wc.nf xi;
    private boolean jdl;
    private int lej;
    private int nf;
    private boolean no;
    private long qam;
    private File qgq;
    private int sh;
    private boolean wc;

    public nf(int r12, int r13, int r14, long r15, File r17) {
        if (r13 == 0) goto L5;
        boolean r8 = true;
    L7:
        if (r15 == 0) goto L10;
        boolean r9 = true;
    L11:
        this(r12, r13, r14, r15, r8, r9, r17);
        return;
    L10:
        r9 = false;
        goto L11
    L5:
        r8 = false;
        goto L7
    }

    public static com.bytedance.sdk.component.wc.nf xi() {
        return xi;
    }

    @Override // com.bytedance.sdk.component.wc.nf
    public boolean jdl() {
        return this.jdl;
    }

    @Override // com.bytedance.sdk.component.wc.nf
    public int lej() {
        return this.lej;
    }

    @Override // com.bytedance.sdk.component.wc.nf
    public int nf() {
        return this.nf;
    }

    @Override // com.bytedance.sdk.component.wc.nf
    public boolean no() {
        return this.wc;
    }

    @Override // com.bytedance.sdk.component.wc.nf
    public long qam() {
        return this.qam;
    }

    @Override // com.bytedance.sdk.component.wc.nf
    public File qgq() {
        return this.qgq;
    }

    @Override // com.bytedance.sdk.component.wc.nf
    public int sh() {
        return this.sh;
    }

    @Override // com.bytedance.sdk.component.wc.nf
    public boolean wc() {
        return this.no;
    }

    public nf(int r3, int r4, int r5, long r6, boolean r7, boolean r8, File r9) {
        this.qam = r6;
        this.nf = r3;
        this.lej = r4;
        this.sh = r5;
        this.jdl = r7;
        this.wc = r8;
        this.qgq = r9;
        if (r5 == 0) goto L5;
        boolean r10 = true;
    L6:
        this.no = r10;
        return;
    L5:
        r10 = false;
        goto L6
    }

    public static void qam(Context r3, com.bytedance.sdk.component.wc.nf r4) {
        if (r4 == null) goto L5;
        xi = r4;
        return;
    L5:
        xi = qam(new File(r3.getCacheDir(), "image"));
    }

    public static com.bytedance.sdk.component.wc.nf qam(File r11) {
        r11.mkdirs();
        if (xi != null) goto L6;
        int r3 = 10;
        int r4 = 14;
        long r5 = 20;
    L8:
        return new nf(0, r3, r4, r5, r11);
    L6:
        r5 = xi.qam();
        r3 = xi.lej();
        r4 = xi.sh();
        goto L8
    }
}
