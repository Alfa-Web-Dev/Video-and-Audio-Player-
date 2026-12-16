package com.bytedance.sdk.openadsdk.rmk.qam;

import java.math.BigDecimal;
import java.math.RoundingMode;

/* JADX INFO: loaded from: classes3.dex */
public class qam {
    String bb;
    int cd;
    float dvi;
    float jdl;
    float lej;
    float mug;
    int nf;
    int nih;
    float no;
    float oe;
    String qam;
    float qgq;
    String qi;
    int qz;
    float rmk;
    float sh;
    int wc;
    float xi;
    int xp;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.rmk.qam.qam$qam, reason: collision with other inner class name */
    public static class C0133qam {
        qam qam;

        public C0133qam() {
            this.qam = new qam();
        }

        public C0133qam jdl(float r3) {
            this.qam.jdl(r3);
            return this;
        }

        public C0133qam lej(float r3) {
            this.qam.lej(r3);
            return this;
        }

        public C0133qam nf(float r3) {
            this.qam.nf(r3);
            return this;
        }

        public C0133qam nih(float r3) {
            this.qam.nih(r3);
            return this;
        }

        public C0133qam no(float r3) {
            this.qam.no(r3);
            return this;
        }

        public C0133qam qam(String r3) {
            this.qam.nf(r3);
            return this;
        }

        public C0133qam qgq(float r3) {
            this.qam.qgq(r3);
            return this;
        }

        public C0133qam sh(float r3) {
            this.qam.sh(r3);
            return this;
        }

        public C0133qam wc(float r3) {
            this.qam.wc(r3);
            return this;
        }

        public C0133qam xi(float r3) {
            this.qam.xi(r3);
            return this;
        }

        public C0133qam lej(int r3) {
            this.qam.wc(r3);
            return this;
        }

        public C0133qam nf(int r3) {
            this.qam.jdl(r3);
            return this;
        }

        public C0133qam qam(int r3) {
            this.qam.nf(r3);
            return this;
        }

        public C0133qam nf(String r3) {
            this.qam.lej(r3);
            return this;
        }

        public C0133qam qam(float r3) {
            this.qam.qam(r3);
            return this;
        }

        public qam qam() {
            return this.qam;
        }
    }

    public qam() {
        this.qz = -1;
        this.bb = "";
    }

    public int bb() {
        return this.xp;
    }

    public float cd() {
        return this.oe;
    }

    public float dvi() {
        return this.xi;
    }

    public float jdl() {
        return this.lej;
    }

    public String lej() {
        return this.qam;
    }

    public float mug() {
        return this.dvi;
    }

    public String nf() {
        return this.bb;
    }

    public float nih() {
        return this.qgq;
    }

    public float no() {
        return this.jdl;
    }

    public int oe() {
        return this.nih;
    }

    public int qam() {
        return this.qz;
    }

    public int qgq() {
        return this.wc;
    }

    public BigDecimal qi() {
        return new BigDecimal(this.mug).setScale(3, RoundingMode.HALF_UP);
    }

    public float qz() {
        return this.rmk;
    }

    public int rmk() {
        return this.cd;
    }

    public int sh() {
        return this.nf;
    }

    public float wc() {
        return this.sh;
    }

    public float xi() {
        return this.no;
    }

    public String xp() {
        return this.qi;
    }

    public void jdl(float r3) {
        this.qgq = r3;
    }

    public void lej(float r3) {
        this.jdl = r3;
    }

    public void nf(String r3) {
        this.qam = r3;
    }

    public void nih(float r3) {
        this.rmk = r3;
    }

    public void no(float r3) {
        this.dvi = r3;
    }

    public void qam(int r3) {
        this.qz = r3;
    }

    public void qgq(float r3) {
        this.oe = r3;
    }

    public void sh(float r3) {
        this.no = r3;
    }

    public void wc(float r3) {
        this.xi = r3;
    }

    public void xi(float r3) {
        this.mug = r3;
    }

    public void jdl(int r3) {
        this.cd = r3;
    }

    public void lej(int r3) {
        this.wc = r3;
    }

    public void nf(int r3) {
        this.nf = r3;
    }

    public void qam(String r3) {
        this.bb = r3;
    }

    public void sh(int r3) {
        this.nih = r3;
    }

    public void wc(int r3) {
        this.xp = r3;
    }

    public void lej(String r3) {
        this.qi = r3;
    }

    public void nf(float r3) {
        this.sh = r3;
    }

    public void qam(float r3) {
        this.lej = r3;
    }
}
