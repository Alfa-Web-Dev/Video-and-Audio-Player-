package com.bytedance.adsdk.ugeno.wc;

import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class lej {
    List<Integer> cd;
    float dvi;
    int jdl;
    int lej;
    int mug;
    int nf;
    float nih;
    int no;
    int oe;
    int qam;
    int qgq;
    int qi;
    boolean qz;
    int rmk;
    int sh;
    int wc;
    int xi;
    boolean xp;

    lej() {
        this.qam = Integer.MAX_VALUE;
        this.nf = Integer.MAX_VALUE;
        this.lej = Integer.MIN_VALUE;
        this.sh = Integer.MIN_VALUE;
        this.cd = new ArrayList();
    }

    public int nf() {
        return this.qgq - this.xi;
    }

    public int qam() {
        return this.no;
    }

    void qam(View r5, int r6, int r7, int r8, int r9) {
        nf r3 = (nf) r5.getLayoutParams();
        this.qam = Math.min(this.qam, (r5.getLeft() - r3.mug()) - r6);
        this.nf = Math.min(this.nf, (r5.getTop() - r3.cd()) - r7);
        this.lej = Math.max(this.lej, (r5.getRight() + r3.qi()) + r8);
        this.sh = Math.max(this.sh, (r5.getBottom() + r3.rmk()) + r9);
    }
}
