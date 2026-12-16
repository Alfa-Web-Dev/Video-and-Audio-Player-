package com.bytedance.sdk.openadsdk.cd.qam;

import com.bytedance.sdk.openadsdk.BuildConfig;

/* JADX INFO: loaded from: classes3.dex */
public class qam {
    private String jdl;
    private String lej;
    private String nf;
    private int no;
    private String qam;
    private String sh;
    private int wc;

    public qam() {
    }

    public String jdl() {
        return this.nf;
    }

    public String lej() {
        return this.jdl;
    }

    public int nf() {
        return this.no;
    }

    public String no() {
        return this.sh;
    }

    public String qam() {
        return BuildConfig.VERSION_NAME;
    }

    public String sh() {
        return this.qam;
    }

    public String wc() {
        return this.lej;
    }

    public void jdl(String r3) {
        this.nf = r3;
    }

    public void lej(String r3) {
        this.lej = r3;
    }

    public void nf(int r3) {
        this.no = r3;
    }

    public void qam(int r3) {
        this.wc = r3;
    }

    public void sh(String r3) {
        this.qam = r3;
    }

    public void nf(String r3) {
        this.sh = r3;
    }

    public void qam(String r3) {
        this.jdl = r3;
    }
}
