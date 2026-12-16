package com.bytedance.adsdk.ugeno.lej;

/* JADX INFO: loaded from: classes2.dex */
public class lej {
    private int lej;
    private String nf;
    private String qam;
    private int sh;

    public lej(String r3, String r4, int r5, int r6) {
        this.qam = r3;
        this.nf = r4;
        this.lej = r5;
        this.sh = r6;
    }

    public int lej() {
        return this.lej;
    }

    public String nf() {
        return this.nf;
    }

    public String qam() {
        return this.qam;
    }

    public int sh() {
        return this.sh;
    }

    public String toString() {
        return "FormattedPart{type='" + this.qam + "', value='" + this.nf + "', start=" + this.lej + ", end=" + this.sh + '}';
    }

    public void nf(String r3) {
        this.nf = r3;
    }

    public void qam(String r3) {
        this.qam = r3;
    }

    public void qam(int r3) {
        this.sh = r3;
    }
}
