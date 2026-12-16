package com.bytedance.sdk.openadsdk.core.oe.qam;

/* JADX INFO: loaded from: classes3.dex */
public class qam {
    private String jdl;
    private String lej;
    private String nf;
    private String qam;
    private Long sh;
    private String wc;

    public qam() {
    }

    public String jdl() {
        return this.jdl;
    }

    public String lej() {
        return this.lej;
    }

    public String nf() {
        return this.nf;
    }

    public String qam() {
        return this.qam;
    }

    public Long sh() {
        return this.sh;
    }

    public String wc() {
        return this.wc;
    }

    public qam jdl(String r3) {
        this.wc = r3;
        return this;
    }

    public qam lej(String r3) {
        this.lej = r3;
        return this;
    }

    public qam nf(String r3) {
        this.nf = r3;
        return this;
    }

    public qam qam(String r3) {
        this.qam = r3;
        return this;
    }

    public qam sh(String r3) {
        this.jdl = r3;
        return this;
    }

    public qam qam(Long r3) {
        this.sh = r3;
        return this;
    }
}
