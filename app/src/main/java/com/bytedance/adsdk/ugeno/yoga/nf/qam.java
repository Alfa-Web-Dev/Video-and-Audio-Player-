package com.bytedance.adsdk.ugeno.yoga.nf;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.adsdk.ugeno.qgq.qgq;
import com.bytedance.adsdk.ugeno.yoga.cd;
import com.bytedance.adsdk.ugeno.yoga.jdl;
import com.bytedance.adsdk.ugeno.yoga.mug;
import com.bytedance.adsdk.ugeno.yoga.nih;
import com.bytedance.adsdk.ugeno.yoga.sh;
import com.bytedance.adsdk.ugeno.yoga.wc;
import com.facebook.appevents.internal.ViewHierarchyConstants;

/* JADX INFO: loaded from: classes2.dex */
public class qam extends com.bytedance.adsdk.ugeno.nf.qam<lej> {
    private com.bytedance.adsdk.ugeno.yoga.qam alu;
    private wc cwp;
    private cd fs;
    private com.bytedance.adsdk.ugeno.yoga.qam oud;
    private nih qw;
    private jdl zr;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.yoga.nf.qam$qam, reason: collision with other inner class name */
    public static class C0050qam extends com.bytedance.adsdk.ugeno.nf.qam.C0041qam {
        private boolean bko;
        public int fa;
        public int fj;
        public int fko;
        private boolean gml;
        public float hvj;
        public float il;
        public int kk;
        private boolean ny;
        public int ouv;
        private boolean sn;
        public float ssv;
        public int szh;
        private boolean wr;
        public float xb;
        public int xg;
        private boolean yfq;

        public C0050qam(com.bytedance.adsdk.ugeno.nf.qam r3) {
            super(r3);
            this.szh = 1;
            this.xb = 0.0f;
            this.hvj = 1.0f;
            this.xg = com.bytedance.adsdk.ugeno.yoga.qam.qam.qam();
            this.ssv = -1.0f;
            this.fko = mug.nf.qam();
        }

        private void sh() {
            com.bytedance.adsdk.ugeno.nf.qam r3 = this.gow;
            if ((r3 instanceof qam) == true) goto L5;
            return;
        L5:
            if (((qam) r3).hg() != jdl.lej) goto L14;
            if (this.gow.fa() != (-2)) goto L14;
            if (this.qam != (-1.0f)) goto L14;
            if (this.gow.jyv() == true) goto L14;
            this.qam = -2.0f;
            this.hvj = 1.0f;
            this.xb = 1.0f;
            this.sn = true;
            this.ssv = -1.0f;
        L14:
            if (((qam) this.gow).hg() == jdl.qam) goto L16;
            return;
        L16:
            if (this.gow.il() == (-2)) goto L18;
            return;
        L18:
            if (this.nf == (-1.0f)) goto L20;
            return;
        L20:
            if (this.gow.jyv() == true) goto L27;
            this.nf = -2.0f;
            this.hvj = 1.0f;
            this.xb = 1.0f;
            this.sn = true;
            this.ssv = -1.0f;
            return;
        }

        public boolean lej() {
            float r3 = this.qam;
            if (r3 != (-1.0f)) goto L8;
            if (this.nf != (-1.0f)) goto L8;
            return false;
        L8:
            if (r3 != (-2.0f)) goto L10;
            return true;
        L10:
            if (this.nf == (-2.0f)) goto L15;
            return false;
        L15:
            return true;
        }

        public lej.qam nf() {
            sh();
            lej.qam r3 = new lej.qam((int) this.qam, (int) this.nf);
            if (this.vpf == false) goto L6;
            float r4 = this.wc;
        L7:
            r3.oe((int) r4);
            if (this.jgs == false) goto L11;
            float r5 = this.no;
        L12:
            r3.cd((int) r5);
            if (this.ev == false) goto L16;
            float r6 = this.qgq;
        L17:
            r3.dvi((int) r6);
            if (this.as == false) goto L21;
            float r7 = this.xi;
        L22:
            r3.mug((int) r7);
            r3.qam(this.szh);
            r3.jdl(this.xg);
            r3.nf(this.xb);
            r3.lej(this.hvj);
            r3.rmk(this.lej);
            r3.xp(this.sh);
            if (this.sn == false) goto L25;
            r3.sh(this.ssv);
        L25:
            r3.wc(this.fko);
            if (this.wr == false) goto L29;
            r3.no(this.kk);
        L29:
            if (this.gml == false) goto L32;
            r3.xi(this.fj);
        L32:
            if (this.yfq == false) goto L35;
            r3.qgq(this.ouv);
        L35:
            if (this.bko == false) goto L38;
            r3.nih(this.fa);
        L38:
            if (this.ny == true) goto L40;
        L44:
            return r3;
        L40:
            if (lej() == false) goto L44;
            float r8 = this.il;
            if (r8 <= 0.0f) goto L44;
            r3.qi(r8);
            r3.lej(0.0f);
            r3.nf(0.0f);
            goto L44
        L21:
            r7 = this.jdl;
            goto L22
        L16:
            r6 = this.jdl;
            goto L17
        L11:
            r5 = this.jdl;
            goto L12
        L6:
            r4 = this.jdl;
            goto L7
        }

        @Override // com.bytedance.adsdk.ugeno.nf.qam.C0041qam
        public /* synthetic */ ViewGroup.LayoutParams qam() {
            return nf();
        }

        @Override // com.bytedance.adsdk.ugeno.nf.qam.C0041qam
        public String toString() {
            return "LayoutParams{mOrder=" + this.szh + ", mFlexGrow=" + this.xb + ", mFlexShrink=" + this.hvj + ", mAlignSelf=" + this.xg + ", mFlexBasis=" + this.ssv + ", mPosition=" + this.fko + ", mTop=" + this.kk + ", mBottom=" + this.fj + ", mLeft=" + this.ouv + ", mRight=" + this.fa + '}';
        }

        @Override // com.bytedance.adsdk.ugeno.nf.qam.C0041qam
        public void qam(Context r5, String r6, String r7) {
            if (TextUtils.isEmpty(r6) == true) goto L77;
            super.qam(r5, r6, r7);
            r6.getClass();
            byte r3 = -1;
            switch(r6.hashCode()) {
                case -1783760955: goto L49;
                case -1383228885: goto L45;
                case 115029: goto L41;
                case 3317767: goto L37;
                case 106006350: goto L33;
                case 108285963: goto L29;
                case 108511772: goto L25;
                case 747804969: goto L21;
                case 1031115618: goto L17;
                case 1743739820: goto L13;
                case 1767100401: goto L9;
                default: goto L53;
            };
        L9:
            if (r6.equals("alignSelf") == false) goto L53;
            r3 = 10;
            goto L53
        L13:
            if (r6.equals("flexGrow") == false) goto L53;
            r3 = 9;
            goto L53
        L17:
            if (r6.equals("flexShrink") == false) goto L53;
            r3 = 8;
            goto L53
        L21:
            if (r6.equals("position") == false) goto L53;
            r3 = 7;
            goto L53
        L25:
            if (r6.equals("right") == false) goto L53;
            r3 = 6;
            goto L53
        L29:
            if (r6.equals("ratio") == false) goto L53;
            r3 = 5;
            goto L53
        L33:
            if (r6.equals("order") == false) goto L53;
            r3 = 4;
            goto L53
        L37:
            if (r6.equals("left") == false) goto L53;
            r3 = 3;
            goto L53
        L41:
            if (r6.equals(ViewHierarchyConstants.DIMENSION_TOP_KEY) == false) goto L53;
            r3 = 2;
            goto L53
        L45:
            if (r6.equals("bottom") == false) goto L53;
            r3 = 1;
            goto L53
        L49:
            if (r6.equals("flexBasis") == false) goto L53;
            r3 = 0;
        L53:
            switch(r3) {
                case 0: goto L75;
                case 1: goto L73;
                case 2: goto L71;
                case 3: goto L69;
                case 4: goto L67;
                case 5: goto L65;
                case 6: goto L63;
                case 7: goto L61;
                case 8: goto L59;
                case 9: goto L57;
                case 10: goto L55;
                default: goto L54;
            };
        L54:
            return;
        L55:
            this.xg = com.bytedance.adsdk.ugeno.yoga.qam.qam(r7).qam();
            return;
        L57:
            this.xb = com.bytedance.adsdk.ugeno.qgq.lej.qam(r7, 0.0f);
            return;
        L59:
            this.hvj = com.bytedance.adsdk.ugeno.qgq.lej.qam(r7, 1.0f);
            return;
        L61:
            this.fko = mug.qam(r7).qam();
            return;
        L63:
            this.bko = true;
            this.fa = (int) qgq.qam(r5, com.bytedance.adsdk.ugeno.qgq.lej.qam(r7, 0));
            return;
        L65:
            this.ny = true;
            this.il = com.bytedance.adsdk.ugeno.qgq.lej.qam(r7, 0.0f);
            return;
        L67:
            this.szh = com.bytedance.adsdk.ugeno.qgq.lej.qam(r7, 1);
            return;
        L69:
            this.yfq = true;
            this.ouv = (int) qgq.qam(r5, com.bytedance.adsdk.ugeno.qgq.lej.qam(r7, 0));
            return;
        L71:
            this.wr = true;
            this.kk = (int) qgq.qam(r5, com.bytedance.adsdk.ugeno.qgq.lej.qam(r7, 0));
            return;
        L73:
            this.gml = true;
            this.fj = (int) qgq.qam(r5, com.bytedance.adsdk.ugeno.qgq.lej.qam(r7, 0));
            return;
        L75:
            this.sn = true;
            float r8 = com.bytedance.adsdk.ugeno.qgq.lej.qam(r7, -1.0f);
            this.ssv = r8;
            this.ssv = qgq.qam(r5, r8);
            return;
        }
    }

    public qam(Context r3) {
        super(r3);
        this.zr = jdl.lej;
        this.fs = cd.qam;
        this.cwp = wc.qam;
        com.bytedance.adsdk.ugeno.yoga.qam r4 = com.bytedance.adsdk.ugeno.yoga.qam.jdl;
        this.oud = r4;
        this.alu = r4;
    }

    static /* synthetic */ float bb(qam r3) {
        return r3.ny;
    }

    static /* synthetic */ com.bytedance.adsdk.ugeno.core.wc cd(qam r3) {
        return r3.ay;
    }

    static /* synthetic */ com.bytedance.adsdk.ugeno.core.wc dvi(qam r3) {
        return r3.ay;
    }

    static /* synthetic */ String jdl(qam r3) {
        return r3.sn;
    }

    static /* synthetic */ View jgs(qam r3) {
        return r3.jdl;
    }

    static /* synthetic */ com.bytedance.adsdk.ugeno.core.wc lej(qam r3) {
        return r3.ay;
    }

    static /* synthetic */ String mug(qam r3) {
        return r3.sn;
    }

    static /* synthetic */ String nf(qam r3) {
        return r3.sn;
    }

    static /* synthetic */ Context no(qam r3) {
        return r3.nf;
    }

    static /* synthetic */ com.bytedance.adsdk.ugeno.core.wc oe(qam r3) {
        return r3.ay;
    }

    static /* synthetic */ float qgq(qam r3) {
        return r3.gml;
    }

    static /* synthetic */ View qi(qam r3) {
        return r3.jdl;
    }

    static /* synthetic */ View qz(qam r3) {
        return r3.jdl;
    }

    static /* synthetic */ View rmk(qam r3) {
        return r3.jdl;
    }

    static /* synthetic */ com.bytedance.adsdk.ugeno.core.wc sh(qam r3) {
        return r3.ay;
    }

    static /* synthetic */ View vpf(qam r3) {
        return r3.jdl;
    }

    static /* synthetic */ com.bytedance.adsdk.ugeno.core.wc wc(qam r3) {
        return r3.ay;
    }

    static /* synthetic */ com.bytedance.adsdk.ugeno.core.wc xi(qam r3) {
        return r3.ay;
    }

    static /* synthetic */ View xp(qam r3) {
        return r3.jdl;
    }

    public jdl hg() {
        return this.zr;
    }

    @Override // com.bytedance.adsdk.ugeno.nf.lej
    protected void hvj() {
        if (this.yfq == false) goto L6;
        com.bytedance.adsdk.ugeno.wc.qam().nf().qam(this.xi, this.sn, new AnonymousClass1(this));
        return;
    L6:
        com.bytedance.adsdk.ugeno.nih.sh.qam r7 = new com.bytedance.adsdk.ugeno.nih.sh.qam(this.nf);
        com.bytedance.adsdk.ugeno.wc.qam().nf().qam(this.xi, this.sn, r7, this.jdl.getWidth(), this.jdl.getHeight(), new AnonymousClass2(this));
        if (this.bko == false) goto L12;
        ImageView.ScaleType r3 = this.wr;
        if (r3 == ImageView.ScaleType.FIT_XY) goto L12;
        r7.setScaleType(r3);
    L13:
        r7.setCornerRadius(this.ny);
        lej.qam r4 = new lej.qam(-1, -1);
        r4.wc(mug.lej.qam());
        r4.no(0.0f);
        r4.qgq(0.0f);
        T r5 = this.jdl;
        if ((r5 instanceof lej) == false) goto L17;
        ((lej) r5).addView(r7, 0, r4);
        qam(r7);
        return;
    L17:
        return;
    L12:
        r7.setScaleType(ImageView.ScaleType.FIT_XY);
        goto L13
    }

    @Override // com.bytedance.adsdk.ugeno.nf.qam
    public /* synthetic */ com.bytedance.adsdk.ugeno.nf.qam.C0041qam nih() {
        return sh();
    }

    @Override // com.bytedance.adsdk.ugeno.nf.lej
    public /* synthetic */ View qam() {
        return lej();
    }

    static /* synthetic */ String nih(qam r3) {
        return r3.sn;
    }

    static /* synthetic */ com.bytedance.adsdk.ugeno.core.wc qam(qam r3) {
        return r3.ay;
    }

    @Override // com.bytedance.adsdk.ugeno.nf.lej
    protected void cd() {
        if (this.fko == false) goto L6;
        this.qw.nf(sh.xi, this.szh);
    L6:
        if (this.kk == false) goto L9;
        this.qw.nf(sh.qam, this.xb);
    L9:
        if (this.fj == false) goto L12;
        this.qw.nf(sh.lej, this.hvj);
    L12:
        if (this.ouv == false) goto L15;
        this.qw.nf(sh.nf, this.xg);
    L15:
        if (this.fa == false) goto L18;
        this.qw.nf(sh.sh, this.ssv);
        return;
    }

    public lej lej() {
        lej r3 = new lej(this.nf);
        r3.qam(this);
        this.qw = r3.getYogaNode();
        return r3;
    }

    @Override // com.bytedance.adsdk.ugeno.nf.qam, com.bytedance.adsdk.ugeno.nf.lej
    public void nf() {
        super.nf();
        this.qw.qam(this.zr);
        this.qw.qam(this.fs);
        this.qw.qam(this.cwp);
        this.qw.qam(this.oud);
        this.qw.lej(this.alu);
        this.qw.qam(true);
    }

    public C0050qam sh() {
        return new C0050qam(this);
    }

    @Override // com.bytedance.adsdk.ugeno.nf.lej
    protected void qam(Drawable r4) {
        com.bytedance.adsdk.ugeno.nih.sh.qam r3 = new com.bytedance.adsdk.ugeno.nih.sh.qam(this.nf);
        r3.setImageDrawable(r4);
        if (this.bko == false) goto L8;
        ImageView.ScaleType r5 = this.wr;
        if (r5 == ImageView.ScaleType.FIT_XY) goto L8;
        r3.setScaleType(r5);
    L9:
        r3.setCornerRadius(this.ny);
        lej.qam r6 = new lej.qam(-1, -1);
        r6.wc(mug.lej.qam());
        r6.no(0.0f);
        r6.qgq(0.0f);
        T r7 = this.jdl;
        if ((r7 instanceof lej) == false) goto L13;
        ((lej) r7).addView(r3, 0, r6);
        qam(r3);
        return;
    L13:
        return;
    L8:
        r3.setScaleType(ImageView.ScaleType.FIT_XY);
        goto L9
    }

    private void qam(final com.bytedance.adsdk.ugeno.nih.sh.qam r3) {
        this.jdl.getViewTreeObserver().addOnGlobalLayoutListener(new AnonymousClass3(this, r3));
    }

    @Override // com.bytedance.adsdk.ugeno.nf.qam
    public void qam(com.bytedance.adsdk.ugeno.nf.lej r3) {
        super.qam(r3);
    }

    @Override // com.bytedance.adsdk.ugeno.nf.qam
    public void qam(com.bytedance.adsdk.ugeno.nf.lej r3, ViewGroup.LayoutParams r4) {
        if (r3 == null) goto L9;
        this.qam.add(r3);
        View r5 = r3.dvi();
        if (r5 == null) goto L8;
        ((lej) this.jdl).addView(r5, r4);
        return;
    L8:
        return;
    }

    @Override // com.bytedance.adsdk.ugeno.nf.lej
    public void qam(String r3, String r4) {
        super.qam(r3, r4);
        r3.getClass();
        byte r5 = -1;
        switch(r3.hashCode()) {
            case -1063257157: goto L22;
            case -975171706: goto L18;
            case -752601676: goto L14;
            case 1744216035: goto L10;
            case 1860657097: goto L6;
            default: goto L25;
        };
    L25:
        switch(r5) {
            case 0: goto L35;
            case 1: goto L33;
            case 2: goto L31;
            case 3: goto L29;
            case 4: goto L27;
            default: goto L26;
        };
    L26:
        return;
    L27:
        this.cwp = wc.qam(r4);
        return;
    L29:
        this.fs = cd.qam(r4);
        return;
    L31:
        this.alu = com.bytedance.adsdk.ugeno.yoga.qam.qam(r4);
        return;
    L33:
        this.zr = jdl.qam(r4);
        return;
    L35:
        this.oud = com.bytedance.adsdk.ugeno.yoga.qam.qam(r4);
        return;
    L6:
        if (r3.equals("justifyContent") == false) goto L25;
        r5 = 4;
        goto L25
    L10:
        if (r3.equals("flexWrap") == false) goto L25;
        r5 = 3;
        goto L25
    L14:
        if (r3.equals("alignContent") == false) goto L25;
        r5 = 2;
        goto L25
    L18:
        if (r3.equals("flexDirection") == false) goto L25;
        r5 = 1;
        goto L25
    L22:
        if (r3.equals("alignItems") == false) goto L25;
        r5 = 0;
        goto L25
    }
}
