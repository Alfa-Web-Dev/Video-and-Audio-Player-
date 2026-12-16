package com.bytedance.adsdk.nf.lej;

import android.graphics.Typeface;

/* JADX INFO: loaded from: classes2.dex */
public class lej {
    private Typeface jdl;
    private final String lej;
    private final String nf;
    private final String qam;
    private final float sh;

    public lej(String r3, String r4, String r5, float r6) {
        this.qam = r3;
        this.nf = r4;
        this.lej = r5;
        this.sh = r6;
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

    public Typeface sh() {
        return this.jdl;
    }

    public void qam(Typeface r3) {
        this.jdl = r3;
    }
}
