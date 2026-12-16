package com.bytedance.adsdk.nf.qam.qam;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class sh implements com.bytedance.adsdk.nf.qam.nf.qam.InterfaceC0035qam, jdl, mug {
    private com.bytedance.adsdk.nf.qam.nf.rmk dvi;
    private final RectF jdl;
    private final Matrix lej;
    private final RectF nf;
    private List<mug> nih;
    private final boolean no;
    private final Paint qam;
    private final List<lej> qgq;
    private final Path sh;
    private final String wc;
    private final com.bytedance.adsdk.nf.xi xi;

    public sh(com.bytedance.adsdk.nf.xi r8, com.bytedance.adsdk.nf.lej.lej.qam r9, com.bytedance.adsdk.nf.lej.nf.rmk r10, com.bytedance.adsdk.nf.no r11) {
        this(r8, r9, r10.qam(), r10.lej(), qam(r8, r11, r9, r10.nf()), qam(r10.nf()));
    }

    private boolean jdl() {
        int r3 = 0;
        int r4 = 0;
    L4:
        if (r3 >= this.qgq.size()) goto L12;
        if ((this.qgq.get(r3) instanceof jdl) == false) goto L11;
        r4 = r4 + 1;
        if (r4 < 2) goto L11;
        return true;
    L11:
        r3 = r3 + 1;
        goto L4
    L12:
        return false;
    }

    private static List<lej> qam(com.bytedance.adsdk.nf.xi r3, com.bytedance.adsdk.nf.no r4, com.bytedance.adsdk.nf.lej.lej.qam r5, List<com.bytedance.adsdk.nf.lej.nf.lej> r6) {
        ArrayList r7 = new ArrayList(r6.size());
        int r8 = 0;
    L4:
        if (r8 >= r6.size()) goto L9;
        lej r9 = r6.get(r8).qam(r3, r4, r5);
        if (r9 == null) goto L8;
        r7.add(r9);
    L8:
        r8 = r8 + 1;
        goto L4
    L9:
        return r7;
    }

    Matrix lej() {
        com.bytedance.adsdk.nf.qam.nf.rmk r3 = this.dvi;
        if (r3 != null) goto L5;
        this.lej.reset();
        return this.lej;
    L5:
        return r3.sh();
    }

    List<mug> nf() {
        if (this.nih != null) goto L12;
        this.nih = new ArrayList();
        int r3 = 0;
    L6:
        if (r3 >= this.qgq.size()) goto L12;
        lej r4 = this.qgq.get(r3);
        if ((r4 instanceof mug) == false) goto L10;
        this.nih.add((mug) r4);
    L10:
        r3 = r3 + 1;
    L12:
        return this.nih;
    }

    @Override // com.bytedance.adsdk.nf.qam.qam.mug
    public Path sh() {
        this.lej.reset();
        com.bytedance.adsdk.nf.qam.nf.rmk r3 = this.dvi;
        if (r3 == null) goto L5;
        this.lej.set(r3.sh());
    L5:
        this.sh.reset();
        if (this.no == true) goto L8;
        int r4 = this.qgq.size() - 1;
    L10:
        if (r4 < 0) goto L16;
        lej r5 = this.qgq.get(r4);
        if ((r5 instanceof mug) == false) goto L14;
        this.sh.addPath(((mug) r5).sh(), this.lej);
    L14:
        r4 = r4 - 1;
        goto L10
    L16:
        return this.sh;
    L8:
        return this.sh;
    }

    sh(com.bytedance.adsdk.nf.xi r3, com.bytedance.adsdk.nf.lej.lej.qam r4, String r5, boolean r6, List<lej> r7, com.bytedance.adsdk.nf.lej.qam.oe r8) {
        this.qam = new com.bytedance.adsdk.nf.qam.qam();
        this.nf = new RectF();
        this.lej = new Matrix();
        this.sh = new Path();
        this.jdl = new RectF();
        this.wc = r5;
        this.xi = r3;
        this.no = r6;
        this.qgq = r7;
        if (r8 == null) goto L5;
        com.bytedance.adsdk.nf.qam.nf.rmk r9 = r8.nih();
        this.dvi = r9;
        r9.qam(r4);
        this.dvi.qam(this);
    L5:
        ArrayList r10 = new ArrayList();
        int r11 = r7.size() - 1;
    L6:
        if (r11 < 0) goto L11;
        lej r12 = r7.get(r11);
        if ((r12 instanceof nih) == false) goto L10;
        r10.add((nih) r12);
    L10:
        r11 = r11 - 1;
        goto L6
    L11:
        int r13 = r10.size() - 1;
    L12:
        if (r13 < 0) goto L14;
        ((nih) r10.get(r13)).qam(r7.listIterator(r7.size()));
        r13 = r13 - 1;
        goto L12
    }

    static com.bytedance.adsdk.nf.lej.qam.oe qam(List<com.bytedance.adsdk.nf.lej.nf.lej> r3) {
        int r4 = 0;
    L4:
        if (r4 >= r3.size()) goto L10;
        com.bytedance.adsdk.nf.lej.nf.lej r5 = r3.get(r4);
        if ((r5 instanceof com.bytedance.adsdk.nf.lej.qam.oe) == true) goto L8;
        r4 = r4 + 1;
        goto L4
    L8:
        return (com.bytedance.adsdk.nf.lej.qam.oe) r5;
    L10:
        return null;
    }

    @Override // com.bytedance.adsdk.nf.qam.nf.qam.InterfaceC0035qam
    public void qam() {
        this.xi.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.nf.qam.qam.lej
    public void qam(List<lej> r4, List<lej> r5) {
        ArrayList r6 = new ArrayList(r4.size() + this.qgq.size());
        r6.addAll(r4);
        int r7 = this.qgq.size() - 1;
    L3:
        if (r7 < 0) goto L5;
        lej r3 = this.qgq.get(r7);
        r3.qam(r6, this.qgq.subList(0, r7));
        r6.add(r3);
        r7 = r7 - 1;
        goto L3
    }

    @Override // com.bytedance.adsdk.nf.qam.qam.jdl
    public void qam(Canvas r5, Matrix r6, int r7) {
        if (this.no == true) goto L36;
        this.lej.set(r6);
        com.bytedance.adsdk.nf.qam.nf.rmk r8 = this.dvi;
        if (r8 == null) goto L13;
        this.lej.preConcat(r8.sh());
        if (this.dvi.qam() != null) goto L10;
        int r9 = 100;
    L11:
        r7 = (int) ((((r9 / 100.0f) * r7) / 255.0f) * 255.0f);
        goto L13
    L10:
        r9 = this.dvi.qam().no().intValue();
    L13:
        if (this.xi.xi() == true) goto L15;
    L18:
        boolean r10 = false;
    L19:
        if (r10 == false) goto L21;
        this.nf.set(0.0f, 0.0f, 0.0f, 0.0f);
        qam(this.nf, this.lej, true);
        this.qam.setAlpha(r7);
        com.bytedance.adsdk.nf.wc.wc.qam(r5, this.nf, this.qam);
    L21:
        if (r10 == false) goto L23;
        r7 = 255;
    L23:
        int r3 = this.qgq.size() - 1;
    L24:
        if (r3 < 0) goto L29;
        lej r4 = this.qgq.get(r3);
        if ((r4 instanceof jdl) == false) goto L28;
        ((jdl) r4).qam(r5, this.lej, r7);
    L28:
        r3 = r3 - 1;
        goto L24
    L29:
        if (r10 == false) goto L35;
        r5.restore();
        return;
    L35:
        return;
    L15:
        if (jdl() == false) goto L18;
        if (r7 == 255) goto L18;
        r10 = true;
        goto L19
    }

    @Override // com.bytedance.adsdk.nf.qam.qam.jdl
    public void qam(RectF r4, Matrix r5, boolean r6) {
        this.lej.set(r5);
        com.bytedance.adsdk.nf.qam.nf.rmk r7 = this.dvi;
        if (r7 == null) goto L5;
        this.lej.preConcat(r7.sh());
    L5:
        this.jdl.set(0.0f, 0.0f, 0.0f, 0.0f);
        int r8 = this.qgq.size() - 1;
    L6:
        if (r8 < 0) goto L11;
        lej r3 = this.qgq.get(r8);
        if ((r3 instanceof jdl) == false) goto L10;
        ((jdl) r3).qam(this.jdl, this.lej, r6);
        r4.union(this.jdl);
    L10:
        r8 = r8 - 1;
        goto L6
    }
}
