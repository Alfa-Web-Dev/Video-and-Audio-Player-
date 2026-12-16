package com.bytedance.sdk.openadsdk.core.model;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class qgq {
    private List<String> jdl;
    private List<Integer> lej;
    private int nf;
    private int no;
    private int qam;
    private int sh;
    private int wc;

    public qgq() {
    }

    public List<Integer> jdl() {
        return this.lej;
    }

    public int lej() {
        return this.qam;
    }

    public void nf(int r3) {
        this.no = r3;
    }

    public void qam(int r3) {
        this.wc = r3;
    }

    public int sh() {
        return this.nf;
    }

    public int wc() {
        return this.sh;
    }

    public void jdl(int r3) {
        this.sh = r3;
    }

    public void lej(int r3) {
        this.qam = r3;
    }

    public List<String> nf() {
        return this.jdl;
    }

    public int qam() {
        int r3 = this.no;
        if (r3 < 2) goto L5;
        return r3;
    L5:
        return 0;
    }

    public void sh(int r3) {
        this.nf = r3;
    }

    public void nf(List<Integer> r3) {
        this.lej = r3;
    }

    public void qam(List<String> r3) {
        this.jdl = r3;
    }
}
