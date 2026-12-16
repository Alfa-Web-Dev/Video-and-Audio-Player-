package com.bytedance.adsdk.nf.lej;

import android.graphics.PointF;

/* JADX INFO: loaded from: classes2.dex */
public class nf {
    public boolean dvi;
    public int jdl;
    public float lej;
    public PointF mug;
    public String nf;
    public float nih;
    public float no;
    public PointF oe;
    public String qam;
    public int qgq;
    public qam sh;
    public float wc;
    public int xi;

    public static final enum qam extends Enum<qam> {
        public static final qam lej = null;
        public static final qam nf = null;
        public static final qam qam = null;
        private static final /* synthetic */ qam[] sh = null;

        static {
            qam r3 = new qam("LEFT_ALIGN", 0);
            qam = r3;
            qam r4 = new qam("RIGHT_ALIGN", 1);
            nf = r4;
            qam r5 = new qam("CENTER", 2);
            lej = r5;
            sh = new qam[]{r3, r4, r5};
        }

        private qam(String r3, int r4) {
            super(r3, r4);
        }

        public static qam valueOf(String r3) {
            return (qam) Enum.valueOf(qam.class, r3);
        }

        public static qam[] values() {
            return (qam[]) sh.clone();
        }
    }

    public nf(String r3, String r4, float r5, qam r6, int r7, float r8, float r9, int r10, int r11, float r12, boolean r13, PointF r14, PointF r15) {
        qam(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15);
    }

    public int hashCode() {
        int r3 = (((((int) ((((this.qam.hashCode() * 31) + this.nf.hashCode()) * 31) + this.lej)) * 31) + this.sh.ordinal()) * 31) + this.jdl;
        long r4 = Float.floatToRawIntBits(this.wc);
        return (((r3 * 31) + ((int) (r4 ^ (r4 >>> 32)))) * 31) + this.qgq;
    }

    public void qam(String r3, String r4, float r5, qam r6, int r7, float r8, float r9, int r10, int r11, float r12, boolean r13, PointF r14, PointF r15) {
        this.qam = r3;
        this.nf = r4;
        this.lej = r5;
        this.sh = r6;
        this.jdl = r7;
        this.wc = r8;
        this.no = r9;
        this.qgq = r10;
        this.xi = r11;
        this.nih = r12;
        this.dvi = r13;
        this.oe = r14;
        this.mug = r15;
    }

    public nf() {
    }
}
