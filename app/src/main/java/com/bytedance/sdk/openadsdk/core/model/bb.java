package com.bytedance.sdk.openadsdk.core.model;

/* JADX INFO: loaded from: classes3.dex */
public class bb {
    public static int nf = 2;
    public static int qam = 1;
    private int jdl;
    private int lej;
    private int nih;
    private int no;
    private int qgq;
    private int sh;
    private int wc;
    private int xi;

    static {
    }

    public bb() {
        this.lej = 5;
        this.sh = 30;
        this.jdl = 70;
        this.wc = 1;
        this.no = qam;
        this.qgq = 0;
        this.xi = 0;
        this.nih = 3;
    }

    public int jdl() {
        return this.sh;
    }

    public int lej() {
        return this.qgq;
    }

    public int nf() {
        return this.xi;
    }

    public int no() {
        return this.wc;
    }

    public int qam() {
        return this.nih;
    }

    public int qgq() {
        return this.no;
    }

    public int sh() {
        return this.lej;
    }

    public int wc() {
        return this.jdl;
    }

    public void jdl(int r3) {
        this.sh = r3;
    }

    public void lej(int r3) {
        this.qgq = r3;
    }

    public void nf(int r3) {
        this.xi = r3;
    }

    public void no(int r3) {
        this.wc = r3;
    }

    public void qam(int r3) {
        this.nih = r3;
    }

    public void qgq(int r3) {
        this.no = r3;
    }

    public void sh(int r3) {
        this.lej = r3;
    }

    public void wc(int r3) {
        this.jdl = r3;
    }

    public boolean qam(boolean r4) {
        if (r4 == false) goto L10;
        int r5 = this.qgq;
        if (r5 == 1) goto L9;
        if (r5 == 3) goto L9;
        return false;
    L9:
        return true;
    L10:
        int r6 = this.qgq;
        if (r6 != 3) goto L13;
    L16:
        return true;
    L13:
        if (r6 == 2) goto L16;
        return false;
    }
}
