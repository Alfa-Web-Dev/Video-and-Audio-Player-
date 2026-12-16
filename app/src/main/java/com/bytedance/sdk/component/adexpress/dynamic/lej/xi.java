package com.bytedance.sdk.component.adexpress.dynamic.lej;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.wc.gow;
import com.mbridge.msdk.foundation.entity.CampaignEx;

/* JADX INFO: loaded from: classes2.dex */
public class xi extends FrameLayout implements qgq {
    private com.bytedance.sdk.component.adexpress.dynamic.sh.nih dvi;
    private no jdl;
    private com.bytedance.sdk.component.adexpress.dynamic.sh.no lej;
    private com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jdl nf;
    private boolean nih;
    private com.bytedance.sdk.component.adexpress.wc.xp no;
    private com.bytedance.sdk.component.adexpress.nf.mug oe;
    private Context qam;
    private View.OnTouchListener qgq;
    private View sh;
    private String wc;
    private int xi;

    public xi(Context r3, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jdl r4, com.bytedance.sdk.component.adexpress.dynamic.sh.no r5) {
        super(r3);
        this.qam = r3;
        this.nf = r4;
        this.lej = r5;
        no();
    }

    static /* synthetic */ void nf(xi r3) {
        r3.xi();
    }

    private void no() {
        setBackgroundColor(0);
        setClipChildren(false);
        setClipToPadding(false);
        this.wc = this.lej.yfq();
        this.xi = this.lej.jyv();
        this.nih = this.lej.hg();
        no r3 = nih.qam(this.qam, this.nf, this.lej, this.dvi, this.oe);
        this.jdl = r3;
        if (r3 == null) goto L33;
        this.sh = r3.lej();
        if (this.lej.bko() == false) goto L8;
        setBackgroundColor(Color.parseColor("#50000000"));
    L8:
        if (TextUtils.equals(this.wc, "6") == false) goto L17;
        if (this.lej.rr() == true) goto L12;
    L14:
        this.no = new com.bytedance.sdk.component.adexpress.wc.xp(this.qam, Color.parseColor("#99000000"));
    L15:
        FrameLayout r4 = new FrameLayout(this.qam);
        r4.addView(this.no, new FrameLayout.LayoutParams(-1, -1));
        r4.setClipChildren(true);
        addView(r4, new FrameLayout.LayoutParams(-1, -1));
        post(new AnonymousClass1(this));
        goto L17
    L12:
        if (TextUtils.isEmpty(this.lej.pg()) == true) goto L14;
        this.no = new com.bytedance.sdk.component.adexpress.wc.xp(this.qam, com.bytedance.sdk.component.adexpress.dynamic.sh.no.qam(this.lej.pg()));
    L17:
        if (qam(this.wc) == true) goto L19;
    L29:
        addView(this.jdl.lej());
        qam(this.jdl.lej());
        setVisibility(0);
        return;
    L19:
        if (com.bytedance.sdk.component.adexpress.sh.nf() == false) goto L29;
        int r5 = Color.parseColor("#99000000");
        if (this.lej.rr() == true) goto L23;
    L28:
        View r6 = new View(this.qam);
        r6.setBackgroundColor(r5);
        addView(r6, new FrameLayout.LayoutParams(-1, -1));
        goto L29
    L23:
        if (TextUtils.isEmpty(this.lej.pg()) == true) goto L28;
        r5 = com.bytedance.sdk.component.adexpress.dynamic.sh.no.qam(this.lej.pg());     // Catch: Exception -> L26
    L26:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX6kmT+s/lACo", "cuA5kBG9atO2Q9JKrx6uPFrnI5AR", "UuAkgTW1bNA=", 110);
        goto L28
    }

    static /* synthetic */ com.bytedance.sdk.component.adexpress.wc.xp qam(xi r3) {
        return r3.no;
    }

    private boolean qgq() {
        if (this.lej.hg() == false) goto L6;
        return false;
    L6:
        if (TextUtils.equals("9", this.wc) == false) goto L9;
        return false;
    L9:
        if (TextUtils.equals("16", this.wc) == false) goto L12;
        return false;
    L12:
        if (TextUtils.equals("17", this.wc) == false) goto L15;
        return false;
    L15:
        if (TextUtils.equals("18", this.wc) == false) goto L18;
        return false;
    L18:
        if (TextUtils.equals("20", this.wc) == false) goto L21;
        return false;
    L21:
        if (TextUtils.equals("29", this.wc) == false) goto L24;
        return false;
    L24:
        if (TextUtils.equals("10", this.wc) == false) goto L26;
        return false;
    L26:
        return true;
    }

    private void xi() {
        if (this.qgq == null) goto L8;
        setOnClickListener((View.OnClickListener) this.nf.getDynamicClickListener());
        performClick();
        if (this.lej.ri() == true) goto L9;
        setVisibility(8);
        return;
    L9:
        return;
    }

    public void jdl() {
        if (this.sh != null) goto L6;
        return;
    L6:
        if (TextUtils.equals(this.wc, "2") == false) goto L11;
        View r3 = this.sh;
        if ((r3 instanceof com.bytedance.sdk.component.adexpress.wc.lej) == false) goto L12;
        ((com.bytedance.sdk.component.adexpress.wc.lej) r3).lej();
        return;
    L12:
        return;
    }

    public void lej() {
        no r3 = this.jdl;
        if (r3 == null) goto L6;
        r3.qam();
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        no r3 = this.jdl;     // Catch: Exception -> L7
        if (r3 == null) goto L9;
        r3.nf();     // Catch: Exception -> L7
        return;
    L9:
        return;
    L7:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX6kmT+s/lACo", "cuA5kBG9atO2Q9JKrx6uPFrnI5AR", "VOAJkBe9as+FTvFPgxyXIVXqIoI=", 302);
        e.getMessage();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent r3) {
        if ((this.qgq instanceof com.bytedance.sdk.component.adexpress.dynamic.lej.qam.lej) == false) goto L7;
        return true;
    L7:
        return super.onInterceptTouchEvent(r3);
    }

    public void sh() {
        no r3 = this.jdl;
        if (r3 == null) goto L6;
        r3.nf();
        return;
    }

    public void wc() {
        if (this.sh != null) goto L6;
        return;
    L6:
        if (TextUtils.equals(this.wc, "2") == false) goto L11;
        View r3 = this.sh;
        if ((r3 instanceof com.bytedance.sdk.component.adexpress.wc.lej) == false) goto L12;
        ((com.bytedance.sdk.component.adexpress.wc.lej) r3).sh();
        return;
    L12:
        return;
    }

    private boolean qam(String r3) {
        if (TextUtils.equals(r3, "24") == false) goto L5;
        return true;
    L5:
        if (TextUtils.equals(r3, "23") == false) goto L7;
        return true;
    L7:
        if (TextUtils.equals(r3, "25") == false) goto L9;
        return true;
    L9:
        if (TextUtils.equals(r3, "22") == false) goto L11;
        return true;
    L11:
        if (TextUtils.equals(r3, "1") == true) goto L20;
        return false;
    L20:
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.lej.qgq
    public void nf() {
        if (qgq() == false) goto L8;
        setOnClickListener((View.OnClickListener) this.nf.getDynamicClickListener());
        performClick();
        if (this.lej.ri() == true) goto L9;
        setVisibility(8);
        return;
    L9:
        return;
    }

    public xi(Context r3, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jdl r4, com.bytedance.sdk.component.adexpress.dynamic.sh.no r5, com.bytedance.sdk.component.adexpress.dynamic.sh.nih r6, com.bytedance.sdk.component.adexpress.nf.mug r7) {
        super(r3);
        this.qam = r3;
        this.nf = r4;
        this.lej = r5;
        this.dvi = r6;
        this.oe = r7;
        no();
    }

    private void qam(ViewGroup r8) {
        byte r3 = 2;
        if (this.sh == null) goto L192;
        String r4 = this.wc;
        r4.getClass();
        switch(r4.hashCode()) {
            case 48: goto L92;
            case 49: goto L88;
            case 50: goto L85;
            case 53: goto L81;
            case 54: goto L77;
            case 55: goto L73;
            case 56: goto L69;
            case 57: goto L65;
            case 1567: goto L61;
            case 1568: goto L57;
            case 1569: goto L53;
            case 1570: goto L49;
            case 1571: goto L45;
            case 1573: goto L41;
            case 1574: goto L37;
            case 1575: goto L33;
            case 1598: goto L29;
            case 1600: goto L25;
            case 1601: goto L21;
            case 1602: goto L17;
            case 1603: goto L13;
            case 1607: goto L9;
            default: goto L7;
        };
    L7:
        r3 = -1;
    L96:
        switch(r3) {
            case 0: goto L161;
            case 1: goto L156;
            case 2: goto L154;
            case 3: goto L148;
            case 4: goto L156;
            case 5: goto L154;
            case 6: goto L143;
            case 7: goto L142;
            case 8: goto L141;
            case 9: goto L143;
            case 10: goto L140;
            case 11: goto L135;
            case 12: goto L133;
            case 13: goto L125;
            case 14: goto L142;
            case 15: goto L117;
            case 16: goto L116;
            case 17: goto L113;
            case 18: goto L110;
            case 19: goto L135;
            case 20: goto L107;
            case 21: goto L98;
            default: goto L162;
        };
    L98:
        View r9 = this.sh;
        if (r9 != null) goto L101;
    L105:
        this.qgq = new com.bytedance.sdk.component.adexpress.dynamic.lej.qam.jdl(this, this.xi);
        goto L162
    L101:
        if ((r9 instanceof com.bytedance.sdk.component.adexpress.wc.wc) == false) goto L105;
        if (((com.bytedance.sdk.component.adexpress.wc.wc) r9).getShakeView() == null) goto L105;
        ((com.bytedance.sdk.component.adexpress.wc.wc) this.sh).getShakeView().setTag(2);
        goto L105
    L116:
        this.qgq = new com.bytedance.sdk.component.adexpress.dynamic.lej.qam.qam(this, this.xi, r8);
        goto L162
    L117:
        View r10 = this.sh;
        if (r10 != null) goto L120;
    L124:
        this.sh.setTag(2);
        goto L162
    L120:
        if ((r10 instanceof gow) == false) goto L124;
        if (((gow) r10).getWriggleLayout() == null) goto L124;
        ((gow) this.sh).getWriggleLayout().setTag(2);
        goto L124
    L125:
        View r11 = this.sh;
        if (r11 != null) goto L128;
    L132:
        this.sh.setTag(2);
        goto L162
    L128:
        if ((r11 instanceof com.bytedance.sdk.component.adexpress.wc.qz) == false) goto L132;
        if (((com.bytedance.sdk.component.adexpress.wc.qz) r11).getShakeLayout() == null) goto L132;
        ((com.bytedance.sdk.component.adexpress.wc.qz) this.sh).getShakeLayout().setTag(2);
        goto L132
    L133:
        this.qgq = new com.bytedance.sdk.component.adexpress.dynamic.lej.qam.nf(this, this);
        goto L162
    L140:
        this.qgq = new com.bytedance.sdk.component.adexpress.dynamic.lej.qam.lej(this);
        this.sh.setTag(2);
        goto L162
    L141:
        this.qgq = new com.bytedance.sdk.component.adexpress.dynamic.lej.qam.sh(this, this.xi, this.nih);
        goto L162
    L142:
        this.sh.setTag(2);
        goto L162
    L143:
        this.nf.setClipChildren(false);
        this.nf.setClipChildren(false);
        ViewGroup r12 = (ViewGroup) this.nf.getParent();
        if (r12 == null) goto L146;
        r12.setClipChildren(false);
        r12.setClipToPadding(false);
    L146:
        this.qgq = new com.bytedance.sdk.component.adexpress.dynamic.lej.qam.wc(this);
        goto L162
    L154:
        setBackgroundColor(Color.parseColor("#80000000"));
        this.qgq = new com.bytedance.sdk.component.adexpress.dynamic.lej.qam.nf(this, this);
        goto L162
    L161:
        this.qgq = new com.bytedance.sdk.component.adexpress.dynamic.lej.qam.jdl(this, this.xi);
        setBackgroundColor(Color.parseColor("#80000000"));
    L162:
        View.OnTouchListener r13 = this.qgq;
        if (r13 == null) goto L166;
        setOnTouchListener(r13);
    L166:
        if (qgq() == false) goto L191;
        this.sh.setTag(2);
        setOnClickListener((View.OnClickListener) this.nf.getDynamicClickListener());
        return;
    L191:
        return;
    L107:
        if (com.bytedance.sdk.component.adexpress.sh.nf() == false) goto L162;
        this.qgq = new com.bytedance.sdk.component.adexpress.dynamic.lej.qam.qgq(this, this.nih);
        goto L162
    L110:
        if (com.bytedance.sdk.component.adexpress.sh.nf() == false) goto L162;
        this.qgq = new com.bytedance.sdk.component.adexpress.dynamic.lej.qam.wc(this);
        goto L162
    L113:
        if (com.bytedance.sdk.component.adexpress.sh.nf() == false) goto L115;
        this.qgq = new com.bytedance.sdk.component.adexpress.dynamic.lej.qam.qgq(this, this.nih);
        goto L162
    L115:
        this.qgq = new com.bytedance.sdk.component.adexpress.dynamic.lej.qam.no(this, this.xi, r8);
        goto L162
    L135:
        if (this.wc.equals("24") == true) goto L137;
    L139:
        this.qgq = new com.bytedance.sdk.component.adexpress.dynamic.lej.qam.jdl(this, this.xi);
        goto L162
    L137:
        if (com.bytedance.sdk.component.adexpress.sh.nf() == false) goto L139;
        this.nf.setClipChildren(false);
        this.qgq = new com.bytedance.sdk.component.adexpress.dynamic.lej.qam.wc(this);
        goto L162
    L148:
        if (this.lej.rr() == true) goto L150;
    L152:
        setBackgroundColor(Color.parseColor("#80000000"));
    L153:
        this.qgq = new com.bytedance.sdk.component.adexpress.dynamic.lej.qam.lej(this);
        this.sh.setTag(2);
        goto L162
    L150:
        if (TextUtils.isEmpty(this.lej.pg()) == true) goto L152;
        setBackgroundColor(com.bytedance.sdk.component.adexpress.dynamic.sh.no.qam(this.lej.pg()));
        goto L153
    L156:
        if (this.lej.rr() == true) goto L158;
    L159:
        setBackgroundColor(Color.parseColor("#80000000"));
    L160:
        this.qgq = new com.bytedance.sdk.component.adexpress.dynamic.lej.qam.wc(this);
        goto L162
    L158:
        if (TextUtils.isEmpty(this.lej.pg()) == false) goto L160;
    L9:
        if (r4.equals("29") == false) goto L169;
        r3 = 21;
        goto L96
    L169:
        r3 = -1;
        goto L96
    L13:
        if (r4.equals("25") == false) goto L170;
        r3 = 20;
        goto L96
    L170:
        r3 = -1;
        goto L96
    L17:
        if (r4.equals("24") == false) goto L171;
        r3 = 19;
        goto L96
    L171:
        r3 = -1;
        goto L96
    L21:
        if (r4.equals("23") == false) goto L172;
        r3 = 18;
        goto L96
    L172:
        r3 = -1;
        goto L96
    L25:
        if (r4.equals("22") == false) goto L173;
        r3 = 17;
        goto L96
    L173:
        r3 = -1;
        goto L96
    L29:
        if (r4.equals("20") == false) goto L174;
        r3 = 16;
        goto L96
    L174:
        r3 = -1;
        goto L96
    L33:
        if (r4.equals("18") == false) goto L175;
        r3 = 15;
        goto L96
    L175:
        r3 = -1;
        goto L96
    L37:
        if (r4.equals("17") == false) goto L176;
        r3 = 14;
        goto L96
    L176:
        r3 = -1;
        goto L96
    L41:
        if (r4.equals("16") == false) goto L177;
        r3 = 13;
        goto L96
    L177:
        r3 = -1;
        goto L96
    L45:
        if (r4.equals("14") == false) goto L178;
        r3 = 12;
        goto L96
    L178:
        r3 = -1;
        goto L96
    L49:
        if (r4.equals("13") == false) goto L179;
        r3 = 11;
        goto L96
    L179:
        r3 = -1;
        goto L96
    L53:
        if (r4.equals("12") == false) goto L180;
        r3 = 10;
        goto L96
    L180:
        r3 = -1;
        goto L96
    L57:
        if (r4.equals("11") == false) goto L181;
        r3 = 9;
        goto L96
    L181:
        r3 = -1;
        goto L96
    L61:
        if (r4.equals("10") == false) goto L182;
        r3 = 8;
        goto L96
    L182:
        r3 = -1;
        goto L96
    L65:
        if (r4.equals("9") == false) goto L183;
        r3 = 7;
        goto L96
    L183:
        r3 = -1;
        goto L96
    L69:
        if (r4.equals("8") == false) goto L184;
        r3 = 6;
        goto L96
    L184:
        r3 = -1;
        goto L96
    L73:
        if (r4.equals("7") == false) goto L185;
        r3 = 5;
        goto L96
    L185:
        r3 = -1;
        goto L96
    L77:
        if (r4.equals("6") == false) goto L186;
        r3 = 4;
        goto L96
    L186:
        r3 = -1;
        goto L96
    L81:
        if (r4.equals(CampaignEx.CLICKMODE_ON) == false) goto L187;
        r3 = 3;
        goto L96
    L187:
        r3 = -1;
        goto L96
    L85:
        if (r4.equals("2") == true) goto L96;
        r3 = -1;
        goto L96
    L88:
        if (r4.equals("1") == false) goto L189;
        r3 = 1;
        goto L96
    L189:
        r3 = -1;
        goto L96
    L92:
        if (r4.equals("0") == false) goto L190;
        r3 = 0;
        goto L96
    L190:
        r3 = -1;
        goto L96
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.lej.qgq
    public void qam() {
        if (TextUtils.equals(this.wc, "6") == false) goto L9;
        com.bytedance.sdk.component.adexpress.wc.xp r3 = this.no;
        if (r3 == null) goto L14;
        r3.lej();
        postDelayed(new AnonymousClass2(this), 300);
        return;
    L14:
        return;
    L9:
        if (TextUtils.equals(this.wc, "20") == false) goto L12;
        postDelayed(new AnonymousClass3(this), 400);
        return;
    L12:
        xi();
    }
}
