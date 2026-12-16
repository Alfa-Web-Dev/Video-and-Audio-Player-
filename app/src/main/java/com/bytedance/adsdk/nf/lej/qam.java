package com.bytedance.adsdk.nf.lej;

import android.annotation.SuppressLint;
import android.graphics.PointF;

/* JADX INFO: loaded from: classes2.dex */
public class qam {
    private final PointF lej;
    private final PointF nf;
    private final PointF qam;

    public qam() {
        this.qam = new PointF();
        this.nf = new PointF();
        this.lej = new PointF();
    }

    public void lej(float r3, float r4) {
        this.lej.set(r3, r4);
    }

    public void nf(float r3, float r4) {
        this.nf.set(r3, r4);
    }

    public void qam(float r3, float r4) {
        this.qam.set(r3, r4);
    }

    @SuppressLint({"DefaultLocale"})
    public String toString() {
        return String.format("v=%.2f,%.2f cp1=%.2f,%.2f cp2=%.2f,%.2f", new Object[]{Float.valueOf(this.lej.x), Float.valueOf(this.lej.y), Float.valueOf(this.qam.x), Float.valueOf(this.qam.y), Float.valueOf(this.nf.x), Float.valueOf(this.nf.y)});
    }

    public PointF lej() {
        return this.lej;
    }

    public PointF nf() {
        return this.nf;
    }

    public PointF qam() {
        return this.qam;
    }

    public qam(PointF r3, PointF r4, PointF r5) {
        this.qam = r3;
        this.nf = r4;
        this.lej = r5;
    }
}
