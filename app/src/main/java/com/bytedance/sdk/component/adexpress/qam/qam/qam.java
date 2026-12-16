package com.bytedance.sdk.component.adexpress.qam.qam;

import com.bytedance.sdk.component.wc.qi;

/* JADX INFO: loaded from: classes2.dex */
public class qam {
    private static qam jdl;
    private volatile lej lej;
    private volatile sh nf;
    private volatile nf qam;
    private volatile qi sh;
    private volatile jdl wc;

    static {
        jdl = new qam();
    }

    private qam() {
    }

    public static qam qam() {
        return jdl;
    }

    public qi jdl() {
        return this.sh;
    }

    public lej lej() {
        return this.lej;
    }

    public nf nf() {
        return this.qam;
    }

    public sh sh() {
        return this.nf;
    }

    public jdl wc() {
        return this.wc;
    }

    public void qam(nf r3) {
        this.qam = r3;
    }

    public void qam(lej r3) {
        this.lej = r3;
    }

    public void qam(sh r3) {
        this.nf = r3;
    }

    public void qam(qi r3) {
        this.sh = r3;
    }
}
