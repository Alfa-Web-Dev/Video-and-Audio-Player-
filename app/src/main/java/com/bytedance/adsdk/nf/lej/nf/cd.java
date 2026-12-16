package com.bytedance.adsdk.nf.lej.nf;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class cd {
    private boolean lej;
    private PointF nf;
    private final List<com.bytedance.adsdk.nf.lej.qam> qam;

    public cd(PointF r3, boolean r4, List<com.bytedance.adsdk.nf.lej.qam> r5) {
        this.nf = r3;
        this.lej = r4;
        this.qam = new ArrayList(r5);
    }

    public List<com.bytedance.adsdk.nf.lej.qam> lej() {
        return this.qam;
    }

    public boolean nf() {
        return this.lej;
    }

    public void qam(float r3, float r4) {
        if (this.nf != null) goto L5;
        this.nf = new PointF();
    L5:
        this.nf.set(r3, r4);
    }

    public String toString() {
        return "ShapeData{numCurves=" + this.qam.size() + "closed=" + this.lej + '}';
    }

    public PointF qam() {
        return this.nf;
    }

    public cd() {
        this.qam = new ArrayList();
    }

    public void qam(boolean r3) {
        this.lej = r3;
    }

    public void qam(cd r11, cd r12, float r13) {
        if (this.nf != null) goto L6;
        this.nf = new PointF();
    L6:
        if (r11.nf() == false) goto L8;
    L11:
        boolean r3 = true;
    L12:
        this.lej = r3;
        if (r11.lej().size() == r12.lej().size()) goto L15;
        r11.lej().size();
        r12.lej().size();
    L15:
        int r4 = Math.min(r11.lej().size(), r12.lej().size());
        if (this.qam.size() >= r4) goto L21;
        int r5 = this.qam.size();
    L18:
        if (r5 >= r4) goto L25;
        this.qam.add(new com.bytedance.adsdk.nf.lej.qam());
        r5 = r5 + 1;
    L25:
        PointF r6 = r11.qam();
        PointF r7 = r12.qam();
        qam(com.bytedance.adsdk.nf.wc.jdl.qam(r6.x, r7.x, r13), com.bytedance.adsdk.nf.wc.jdl.qam(r6.y, r7.y, r13));
        int r8 = this.qam.size() - 1;
    L26:
        if (r8 < 0) goto L28;
        com.bytedance.adsdk.nf.lej.qam r9 = r11.lej().get(r8);
        com.bytedance.adsdk.nf.lej.qam r10 = r12.lej().get(r8);
        PointF r14 = r9.qam();
        PointF r15 = r9.nf();
        PointF r16 = r9.lej();
        PointF r17 = r10.qam();
        PointF r18 = r10.nf();
        PointF r19 = r10.lej();
        this.qam.get(r8).qam(com.bytedance.adsdk.nf.wc.jdl.qam(r14.x, r17.x, r13), com.bytedance.adsdk.nf.wc.jdl.qam(r14.y, r17.y, r13));
        this.qam.get(r8).nf(com.bytedance.adsdk.nf.wc.jdl.qam(r15.x, r18.x, r13), com.bytedance.adsdk.nf.wc.jdl.qam(r15.y, r18.y, r13));
        this.qam.get(r8).lej(com.bytedance.adsdk.nf.wc.jdl.qam(r16.x, r19.x, r13), com.bytedance.adsdk.nf.wc.jdl.qam(r16.y, r19.y, r13));
        r8 = r8 - 1;
        goto L26
    L28:
        return;
    L21:
        if (this.qam.size() <= r4) goto L25;
        int r20 = this.qam.size() - 1;
    L23:
        if (r20 < r4) goto L25;
        List<com.bytedance.adsdk.nf.lej.qam> r21 = this.qam;
        r21.remove(r21.size() - 1);
        r20 = r20 - 1;
        goto L23
    L8:
        if (r12.nf() == true) goto L11;
        r3 = false;
        goto L12
    }
}
