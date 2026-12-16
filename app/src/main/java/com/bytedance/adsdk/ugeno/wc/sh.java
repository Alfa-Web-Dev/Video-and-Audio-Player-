package com.bytedance.adsdk.ugeno.wc;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.media3.muxer.MuxerUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class sh {
    static final /* synthetic */ boolean lej = true;
    private boolean[] jdl;
    long[] nf;
    int[] qam;
    private final com.bytedance.adsdk.ugeno.wc.qam sh;
    private long[] wc;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.wc.sh$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static class nf implements Comparable<nf> {
        int nf;
        int qam;

        private nf() {
        }

        @Override // java.lang.Comparable
        public /* synthetic */ int compareTo(nf r3) {
            return qam(r3);
        }

        public int qam(nf r3) {
            int r4 = this.nf;
            int r5 = r3.nf;
            if (r4 == r5) goto L7;
            return r4 - r5;
        L7:
            return this.qam - r3.qam;
        }

        public String toString() {
            return "Order{order=" + this.nf + ", index=" + this.qam + '}';
        }

        /* synthetic */ nf(AnonymousClass1 r3) {
            this();
        }
    }

    static class qam {
        int nf;
        List<lej> qam;

        qam() {
        }

        void qam() {
            this.qam = null;
            this.nf = 0;
        }
    }

    static {
    }

    sh(com.bytedance.adsdk.ugeno.wc.qam r3) {
        this.sh = r3;
    }

    private int jdl(com.bytedance.adsdk.ugeno.wc.nf r3, boolean r4) {
        if (r4 == false) goto L6;
        return r3.cd();
    L6:
        return r3.mug();
    }

    private int lej(boolean r3) {
        if (r3 == false) goto L6;
        return this.sh.getPaddingTop();
    L6:
        return this.sh.getPaddingStart();
    }

    private int sh(boolean r3) {
        if (r3 == false) goto L6;
        return this.sh.getPaddingBottom();
    L6:
        return this.sh.getPaddingEnd();
    }

    private int wc(com.bytedance.adsdk.ugeno.wc.nf r3, boolean r4) {
        if (r4 == false) goto L6;
        return r3.rmk();
    L6:
        return r3.qi();
    }

    int nf(long r3) {
        return (int) (r3 >> 32);
    }

    int qam(long r3) {
        return (int) r3;
    }

    long nf(int r5, int r6) {
        long r7 = ((long) r5) & MuxerUtil.UNSIGNED_INT_MAX_VALUE;
        return r7 | (((long) r6) << 32);
    }

    /* JADX WARN: Multi-variable type inference failed */
    int[] qam(View r5, int r6, ViewGroup.LayoutParams r7, SparseIntArray r8) {
        int r3 = this.sh.getFlexItemCount();
        List<nf> r4 = nf(r3);
        nf r9 = new nf(null);
        if (r5 != null) goto L5;
    L7:
        r9.nf = 1;
    L9:
        if (r6 == (-1)) goto L18;
        if (r6 == r3) goto L18;
        if (r6 >= this.sh.getFlexItemCount()) goto L17;
        r9.qam = r6;
    L15:
        if (r6 >= r3) goto L19;
        r4.get(r6).qam++;
        r6 = r6 + 1;
    L19:
        r4.add(r9);
        return qam(r3 + 1, r4, r8);
    L17:
        r9.qam = r3;
    L18:
        r9.qam = r3;
        goto L19
    L5:
        if ((r7 instanceof com.bytedance.adsdk.ugeno.wc.nf) == false) goto L7;
        r9.nf = ((com.bytedance.adsdk.ugeno.wc.nf) r7).lej();
        goto L9
    }

    private int lej(com.bytedance.adsdk.ugeno.wc.nf r3, boolean r4) {
        if (r4 == false) goto L6;
        return r3.mug();
    L6:
        return r3.cd();
    }

    private List<nf> nf(int r6) {
        ArrayList r3 = new ArrayList(r6);
        int r4 = 0;
    L3:
        if (r4 >= r6) goto L5;
        com.bytedance.adsdk.ugeno.wc.nf r5 = (com.bytedance.adsdk.ugeno.wc.nf) this.sh.qam(r4).getLayoutParams();
        nf r7 = new nf(null);
        r7.nf = r5.lej();
        r7.qam = r4;
        r3.add(r7);
        r4 = r4 + 1;
        goto L3
    L5:
        return r3;
    }

    private int sh(com.bytedance.adsdk.ugeno.wc.nf r3, boolean r4) {
        if (r4 == false) goto L6;
        return r3.qi();
    L6:
        return r3.rmk();
    }

    private void lej(int r3) {
        boolean[] r4 = this.jdl;
        if (r4 != null) goto L7;
        this.jdl = new boolean[Math.max(r3, 10)];
        return;
    L7:
        if (r4.length >= r3) goto L10;
        this.jdl = new boolean[Math.max(r4.length * 2, r3)];
        return;
    L10:
        Arrays.fill(r4, false);
    }

    boolean nf(SparseIntArray r7) {
        int r3 = this.sh.getFlexItemCount();
        if (r7.size() == r3) goto L5;
        return true;
    L5:
        int r4 = 0;
    L6:
        if (r4 >= r3) goto L13;
        View r5 = this.sh.qam(r4);
        if (r5 == null) goto L12;
        if (((com.bytedance.adsdk.ugeno.wc.nf) r5.getLayoutParams()).lej() == r7.get(r4)) goto L12;
        return true;
    L12:
        r4 = r4 + 1;
        goto L6
    L13:
        return false;
    }

    void nf(qam r9, int r10, int r11) {
        qam(r9, r11, r10, Integer.MAX_VALUE, 0, -1, null);
    }

    private int nf(boolean r3) {
        if (r3 == false) goto L6;
        return this.sh.getPaddingEnd();
    L6:
        return this.sh.getPaddingBottom();
    }

    int[] qam(SparseIntArray r3) {
        int r4 = this.sh.getFlexItemCount();
        return qam(r4, nf(r4), r3);
    }

    private int nf(View r3, boolean r4) {
        if (r4 == false) goto L6;
        return r3.getMeasuredHeight();
    L6:
        return r3.getMeasuredWidth();
    }

    private int[] qam(int r4, List<nf> r5, SparseIntArray r6) {
        Collections.sort(r5);
        r6.clear();
        int[] r7 = new int[r4];
        Iterator<nf> r8 = r5.iterator();
        int r3 = 0;
    L4:
        if (r8.hasNext() == false) goto L6;
        nf r9 = r8.next();
        int r10 = r9.qam;
        r7[r3] = r10;
        r6.append(r10, r9.nf);
        r3 = r3 + 1;
        goto L4
    L6:
        return r7;
    }

    private int nf(com.bytedance.adsdk.ugeno.wc.nf r3, boolean r4) {
        if (r4 == false) goto L6;
        return r3.nf();
    L6:
        return r3.qam();
    }

    private void nf(int r24, int r25, lej r26, int r27, int r28, boolean r29) {
        int r3 = r26.jdl;
        float r4 = r26.dvi;
        float r5 = 0.0f;
        if (r4 <= 0.0f) goto L83;
        if (r27 > r3) goto L86;
        float r6 = (r3 - r27) / r4;
        r26.jdl = r28 + r26.wc;
        if (r29 == true) goto L9;
        r26.no = Integer.MIN_VALUE;
    L9:
        int r7 = 0;
        boolean r8 = false;
        int r9 = 0;
        float r10 = 0.0f;
    L11:
        if (r7 >= r26.qgq) goto L75;
        int r11 = r26.qi + r7;
        View r12 = this.sh.nf(r11);
        if (r12 != null) goto L15;
    L72:
        float r20 = r5;
        float r15 = r6;
    L73:
        r7 = r7 + 1;
        r6 = r15;
        r5 = r20;
        goto L11
    L15:
        if (r12.getVisibility() == 8) goto L72;
        com.bytedance.adsdk.ugeno.wc.nf r13 = (com.bytedance.adsdk.ugeno.wc.nf) r12.getLayoutParams();
        int r14 = this.sh.getFlexDirection();
        r20 = r5;
        if (r14 == 0) goto L45;
        if (r14 == 1) goto L45;
        int r16 = r12.getMeasuredHeight();
        long[] r17 = this.wc;
        if (r17 == null) goto L23;
        r16 = nf(r17[r11]);
    L23:
        int r18 = r12.getMeasuredWidth();
        long[] r19 = this.wc;
        if (r19 == null) goto L27;
        r18 = qam(r19[r11]);
    L27:
        if (this.jdl[r11] == true) goto L44;
        if (r13.jdl() <= r20) goto L44;
        float r21 = r16 - (r13.jdl() * r6);
        if (r7 != (r26.qgq - 1)) goto L33;
        r21 = r21 + r10;
        r10 = r20;
    L33:
        int r22 = Math.round(r21);
        if (r22 >= r13.qgq()) goto L36;
        r22 = r13.qgq();
        this.jdl[r11] = true;
        r26.dvi -= r13.jdl();
        r8 = true;
    L42:
        int r23 = qam(r24, r13, r26.mug);
        int r30 = View.MeasureSpec.makeMeasureSpec(r22, 1073741824);
        r12.measure(r23, r30);
        int r110 = r12.getMeasuredWidth();
        int r111 = r12.getMeasuredHeight();
        qam(r11, r23, r30, r12);
        r18 = r110;
        r16 = r111;
        goto L44
    L36:
        r10 = r10 + (r21 - r22);
        double r112 = r10;
        if (r112 <= 1.0d) goto L40;
        r22 = r22 + 1;
        r10 = r10 - 1.0f;
        goto L42
    L40:
        if (r112 >= (-1.0d)) goto L42;
        r22 = r22 - 1;
        r10 = r10 + 1.0f;
    L44:
        int r31 = Math.max(r9, ((r18 + r13.mug()) + r13.qi()) + this.sh.qam(r12));
        r26.jdl += (r16 + r13.cd()) + r13.rmk();
        r15 = r6;
    L71:
        r26.no = Math.max(r26.no, r31);
        r9 = r31;
    L45:
        int r32 = r12.getMeasuredWidth();
        long[] r33 = this.wc;
        if (r33 == null) goto L48;
        r32 = qam(r33[r11]);
    L48:
        int r34 = r12.getMeasuredHeight();
        long[] r113 = this.wc;
        r15 = r6;
        if (r113 == null) goto L52;
        r34 = nf(r113[r11]);
    L52:
        if (this.jdl[r11] == true) goto L70;
        if (r13.jdl() <= r20) goto L70;
        float r35 = r32 - (r15 * r13.jdl());
        if (r7 != (r26.qgq - 1)) goto L58;
        r35 = r35 + r10;
        r10 = r20;
    L58:
        int r36 = Math.round(r35);
        if (r36 >= r13.no()) goto L61;
        int r37 = r13.no();
        this.jdl[r11] = true;
        r26.dvi -= r13.jdl();
        r8 = true;
    L68:
        int r38 = nf(r25, r13, r26.mug);
        int r39 = View.MeasureSpec.makeMeasureSpec(r37, 1073741824);
        r12.measure(r39, r38);
        int r114 = r12.getMeasuredWidth();
        int r115 = r12.getMeasuredHeight();
        qam(r11, r39, r38, r12);
        r32 = r114;
        r34 = r115;
        goto L70
    L61:
        r10 = r10 + (r35 - r36);
        double r40 = r10;
        if (r40 <= 1.0d) goto L65;
        r37 = r36 + 1;
        r10 = r10 - 1.0f;
        goto L68
    L65:
        if (r40 >= (-1.0d)) goto L67;
        r37 = r36 - 1;
        r10 = r10 + 1.0f;
        goto L68
    L67:
        r37 = r36;
    L70:
        int r41 = Math.max(r9, ((r34 + r13.cd()) + r13.rmk()) + this.sh.qam(r12));
        r26.jdl += (r32 + r13.mug()) + r13.qi();
        r31 = r41;
        goto L71
    L75:
        if (r8 == true) goto L77;
        return;
    L77:
        if (r3 == r26.jdl) goto L85;
        nf(r24, r25, r26, r27, r28, true);
        return;
    L85:
        return;
    L86:
        return;
    }

    void qam(qam r9, int r10, int r11) {
        qam(r9, r10, r11, Integer.MAX_VALUE, 0, -1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    void qam(qam r30, int r31, int r32, int r33, int r34, int r35, List<lej> r36) {
        int r11 = r31;
        boolean r14 = this.sh.qam();
        int r3 = View.MeasureSpec.getMode(r11);
        int r4 = View.MeasureSpec.getSize(r11);
        if (r36 != null) goto L5;
        List<lej> r15 = new ArrayList();
    L6:
        r30.qam = r15;
        if (r35 != (-1)) goto L9;
        boolean r6 = true;
    L10:
        int r7 = qam(r14);
        int r8 = nf(r14);
        int r16 = lej(r14);
        int r17 = sh(r14);
        lej r9 = new lej();
        int r5 = r34;
        r9.qi = r5;
        int r10 = r7 + r8;
        r9.jdl = r10;
        int r12 = this.sh.getFlexItemCount();
        boolean r19 = r6;
        lej r13 = r9;
        int r22 = Integer.MIN_VALUE;
        int r18 = 0;
        int r20 = 0;
        int r21 = 0;
    L11:
        if (r5 >= r12) goto L96;
        View r23 = this.sh.nf(r5);
        if (r23 == null) goto L15;
        int r25 = r10;
        if (r23.getVisibility() != 8) goto L25;
        r13.xi++;
        r13.qgq++;
        if (qam(r5, r12, r13) == false) goto L23;
        qam(r15, r13, r5, r18);
    L23:
        int r24 = r5;
        r3 = r3;
        int r26 = r12;
        int r110 = r18;
        boolean r27 = r14;
        int r111 = r25;
        lej r28 = r13;
    L95:
        int r29 = r24 + 1;
        r14 = r27;
        r13 = r28;
        r10 = r111;
        r18 = r110;
        r11 = r31;
        r12 = r26;
        r5 = r29;
        r3 = r3;
        goto L11
    L25:
        if ((r23 instanceof CompoundButton) == false) goto L27;
        qam((CompoundButton) r23);
    L27:
        com.bytedance.adsdk.ugeno.wc.nf r37 = (com.bytedance.adsdk.ugeno.wc.nf) r23.getLayoutParams();
        int r210 = r12;
        if (r37.wc() != 4) goto L30;
        r13.cd.add(Integer.valueOf(r5));
    L30:
        int r38 = qam(r37, r14);
        if (r37.oe() != (-1.0f)) goto L33;
    L35:
        if (r14 == false) goto L37;
        int r39 = this.sh.qam(r11, (r25 + lej(r37, true)) + sh(r37, true), r38);
        int r211 = r18;
        int r40 = this.sh.nf(r32, (((r16 + r17) + jdl(r37, true)) + wc(r37, true)) + r18, nf(r37, true));
        r23.measure(r39, r40);
        qam(r5, r39, r40, r23);
        int r41 = 0;
    L38:
        qam(r23, r5);
        r20 = View.combineMeasuredStates(r20, r23.getMeasuredState());
        int r212 = r41;
        r24 = r5;
        int r112 = r39;
        lej r310 = r13;
        int r42 = r21;
        r111 = r25;
        r110 = r211;
        boolean r213 = r14;
        r4 = r4;
        if (qam(r23, r3, r4, r13.jdl, (qam(r23, r14) + lej(r37, r14)) + sh(r37, r14), r37, r24, r42, r15.size()) == true) goto L41;
        r28 = r310;
        r28.qgq++;
        int r43 = r42 + 1;
        int r44 = r22;
    L57:
        boolean r45 = r28.xp;
        if (r37.sh() == 0.0f) goto L60;
        int r46 = 1;
    L61:
        r28.xp = (r45 ? 1 : 0) | r46;
        boolean r47 = r28.qz;
        if (r37.jdl() == 0.0f) goto L64;
        int r48 = 1;
    L65:
        r28.qz = (r47 ? 1 : 0) | r48;
        int[] r49 = this.qam;
        if (r49 == null) goto L68;
        r49[r24] = r15.size();
    L68:
        r27 = r213;
        r28.jdl += (qam(r23, r27) + lej(r37, r27)) + sh(r37, r27);
        r28.nih += r37.sh();
        r28.dvi += r37.jdl();
        this.sh.qam(r23, r24, r43, r28);
        int r50 = Math.max(r44, ((nf(r23, r27) + jdl(r37, r27)) + wc(r37, r27)) + this.sh.qam(r23));
        r28.no = Math.max(r28.no, r50);
        if (r27 == true) goto L71;
    L73:
        r26 = r210;
        if (qam(r24, r26, r28) == false) goto L79;
        qam(r15, r28, r24, r110);
        r110 = r110 + r28.no;
    L79:
        if (r35 == (-1)) goto L89;
        if (r15.size() <= 0) goto L89;
        if (r15.get(r15.size() - 1).rmk < r35) goto L89;
        if (r24 < r35) goto L89;
        if (r19 == true) goto L89;
        r110 = -r28.qam();
        boolean r51 = true;
    L90:
        if (r110 <= r33) goto L94;
        if (r51 == false) goto L94;
        int r52 = r20;
    L97:
        r30.nf = r52;
        return;
    L94:
        r22 = r50;
        r19 = r51;
        r21 = r43;
    L89:
        r51 = r19;
        goto L90
    L71:
        if (this.sh.getFlexWrap() == 2) goto L74;
        r28.oe = Math.max(r28.oe, r23.getBaseline() + r37.cd());
        goto L73
    L74:
        r28.oe = Math.max(r28.oe, (r23.getMeasuredHeight() - r23.getBaseline()) + r37.rmk());
        goto L73
    L64:
        r48 = r212;
        goto L65
    L60:
        r46 = r212;
        goto L61
    L41:
        if (r310.nf() <= 0) goto L47;
        if (r24 <= 0) goto L45;
        int r53 = r24 - 1;
    L46:
        qam(r15, r310, r53, r110);
        int r54 = r110 + r310.no;
    L48:
        if (r213 == false) goto L53;
        if (r37.nf() != (-1)) goto L55;
        com.bytedance.adsdk.ugeno.wc.qam r55 = this.sh;
        r23.measure(r112, r55.nf(r32, (((r55.getPaddingTop() + this.sh.getPaddingBottom()) + r37.cd()) + r37.rmk()) + r54, r37.nf()));
        qam(r23, r24);
    L55:
        lej r56 = new lej();
        r56.qgq = 1;
        r56.jdl = r111;
        r56.qi = r24;
        r110 = r54;
        r43 = r212;
        r28 = r56;
        r44 = Integer.MIN_VALUE;
        goto L57
    L53:
        if (r37.qam() != (-1)) goto L55;
        com.bytedance.adsdk.ugeno.wc.qam r57 = this.sh;
        r23.measure(r57.qam(r32, (((r57.getPaddingLeft() + this.sh.getPaddingRight()) + r37.mug()) + r37.qi()) + r54, r37.qam()), r112);
        qam(r23, r24);
        goto L55
    L45:
        r53 = r212;
        goto L46
    L47:
        r54 = r110;
        goto L48
    L37:
        r211 = r18;
        r41 = 0;
        int r58 = this.sh.qam(r32, (((r16 + r17) + jdl(r37, false)) + wc(r37, false)) + r211, nf(r37, false));
        int r59 = this.sh.nf(r11, (r25 + lej(r37, false)) + sh(r37, false), r38);
        r23.measure(r58, r59);
        qam(r5, r58, r59, r23);
        r39 = r59;
        goto L38
    L33:
        if (r3 != 1073741824) goto L35;
        r38 = Math.round(r4 * r37.oe());
        goto L35
    L15:
        if (qam(r5, r12, r13) == false) goto L17;
        qam(r15, r13, r5, r18);
    L17:
        r25 = r10;
        goto L23
    L96:
        r52 = r20;
        goto L97
    L9:
        r6 = false;
        goto L10
    L5:
        r15 = r36;
        goto L6
    }

    private int nf(int r4, com.bytedance.adsdk.ugeno.wc.nf r5, int r6) {
        com.bytedance.adsdk.ugeno.wc.qam r3 = this.sh;
        int r7 = r3.nf(r4, (((r3.getPaddingTop() + this.sh.getPaddingBottom()) + r5.cd()) + r5.rmk()) + r6, r5.nf());
        int r8 = View.MeasureSpec.getSize(r7);
        if (r8 <= r5.nih()) goto L7;
        return View.MeasureSpec.makeMeasureSpec(r5.nih(), View.MeasureSpec.getMode(r7));
    L7:
        if (r8 < r5.qgq()) goto L9;
        return r7;
    L9:
        return View.MeasureSpec.makeMeasureSpec(r5.qgq(), View.MeasureSpec.getMode(r7));
    }

    void nf(int r13, int r14, int r15) {
        int r3 = this.sh.getFlexDirection();
        if (r3 == 0) goto L11;
        if (r3 == 1) goto L11;
        if (r3 == 2) goto L10;
        if (r3 == 3) goto L10;
        throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(r3)));
    L10:
        int r16 = View.MeasureSpec.getMode(r13);
        int r17 = View.MeasureSpec.getSize(r13);
    L12:
        List<lej> r4 = this.sh.getFlexLinesInternal();
        if (r16 != 1073741824) goto L83;
        int r18 = this.sh.getSumOfCrossSize() + r15;
        int r5 = 0;
        if (r4.size() != 1) goto L19;
        r4.get(0).no = r17 - r15;
        return;
    L19:
        if (r4.size() < 2) goto L84;
        int r19 = this.sh.getAlignContent();
        if (r19 == 1) goto L73;
        if (r19 != 2) goto L24;
        this.sh.setFlexLines(qam(r4, r17, r18));
        return;
    L24:
        if (r19 != 3) goto L26;
        if (r18 >= r17) goto L86;
        float r110 = (r17 - r18) / (r4.size() - 1);
        ArrayList r111 = new ArrayList();
        int r112 = r4.size();
        float r6 = 0.0f;
    L54:
        if (r5 >= r112) goto L69;
        r111.add(r4.get(r5));
        if (r5 == (r4.size() - 1)) goto L68;
        lej r8 = new lej();
        if (r5 != (r4.size() - 2)) goto L60;
        r8.no = Math.round(r6 + r110);
        r6 = 0.0f;
    L61:
        int r9 = r8.no;
        r6 = r6 + (r110 - r9);
        if (r6 <= 1.0f) goto L65;
        r8.no = r9 + 1;
        r6 = r6 - 1.0f;
    L67:
        r111.add(r8);
        goto L68
    L65:
        if (r6 >= (-1.0f)) goto L67;
        r8.no = r9 - 1;
        r6 = r6 + 1.0f;
        goto L67
    L60:
        r8.no = Math.round(r110);
    L68:
        r5 = r5 + 1;
        goto L54
    L69:
        this.sh.setFlexLines(r111);
        return;
    L86:
        return;
    L26:
        if (r19 != 4) goto L28;
        if (r18 < r17) goto L46;
        this.sh.setFlexLines(qam(r4, r17, r18));
        return;
    L46:
        int r113 = (r17 - r18) / (r4.size() * 2);
        ArrayList r114 = new ArrayList();
        lej r115 = new lej();
        r115.no = r113;
        Iterator<lej> r116 = r4.iterator();
    L48:
        if (r116.hasNext() == false) goto L50;
        lej r7 = r116.next();
        r114.add(r115);
        r114.add(r7);
        r114.add(r115);
        goto L48
    L50:
        this.sh.setFlexLines(r114);
        return;
    L28:
        if (r19 != 5) goto L87;
        if (r18 >= r17) goto L85;
        float r117 = (r17 - r18) / r4.size();
        int r118 = r4.size();
        float r119 = 0.0f;
    L32:
        if (r5 >= r118) goto L88;
        lej r10 = r4.get(r5);
        float r11 = r10.no + r117;
        if (r5 != (r4.size() - 1)) goto L36;
        r11 = r11 + r119;
        r119 = 0.0f;
    L36:
        int r12 = Math.round(r11);
        r119 = r119 + (r11 - r12);
        if (r119 <= 1.0f) goto L40;
        r12 = r12 + 1;
        r119 = r119 - 1.0f;
    L42:
        r10.no = r12;
        r5 = r5 + 1;
        goto L32
    L40:
        if (r119 >= (-1.0f)) goto L42;
        r12 = r12 - 1;
        r119 = r119 + 1.0f;
        goto L42
    L88:
        return;
    L85:
        return;
    L87:
        return;
    L73:
        int r120 = r17 - r18;
        lej r121 = new lej();
        r121.no = r120;
        r4.add(0, r121);
        return;
    L84:
        return;
    L83:
        return;
    L11:
        int r122 = View.MeasureSpec.getMode(r14);
        int r123 = View.MeasureSpec.getSize(r14);
        r16 = r122;
        r17 = r123;
        goto L12
    }

    private void qam(CompoundButton r6) {
        com.bytedance.adsdk.ugeno.wc.nf r3 = (com.bytedance.adsdk.ugeno.wc.nf) r6.getLayoutParams();
        int r4 = r3.no();
        int r5 = r3.qgq();
        Drawable r7 = com.bytedance.adsdk.ugeno.qgq.jdl.qam(r6);
        int r8 = 0;
        if (r7 != null) goto L5;
        int r9 = 0;
    L6:
        if (r7 == null) goto L10;
        r8 = r7.getMinimumHeight();
    L10:
        if (r4 != (-1)) goto L12;
        r4 = r9;
    L12:
        r3.qam(r4);
        if (r5 != (-1)) goto L15;
        r5 = r8;
    L15:
        r3.nf(r5);
        return;
    L5:
        r9 = r7.getMinimumWidth();
        goto L6
    }

    private int qam(boolean r3) {
        if (r3 == false) goto L6;
        return this.sh.getPaddingStart();
    L6:
        return this.sh.getPaddingTop();
    }

    private int qam(View r3, boolean r4) {
        if (r4 == false) goto L6;
        return r3.getMeasuredWidth();
    L6:
        return r3.getMeasuredHeight();
    }

    private void nf(View r4, int r5, int r6) {
        com.bytedance.adsdk.ugeno.wc.nf r3 = (com.bytedance.adsdk.ugeno.wc.nf) r4.getLayoutParams();
        int r7 = Math.min(Math.max(((r5 - r3.mug()) - r3.qi()) - this.sh.qam(r4), r3.no()), r3.xi());
        long[] r8 = this.wc;
        if (r8 == null) goto L5;
        int r9 = nf(r8[r6]);
    L6:
        int r10 = View.MeasureSpec.makeMeasureSpec(r9, 1073741824);
        int r11 = View.MeasureSpec.makeMeasureSpec(r7, 1073741824);
        r4.measure(r11, r10);
        qam(r6, r11, r10, r4);
        return;
    L5:
        r9 = r4.getMeasuredHeight();
        goto L6
    }

    private int qam(com.bytedance.adsdk.ugeno.wc.nf r3, boolean r4) {
        if (r4 == false) goto L6;
        return r3.qam();
    L6:
        return r3.nf();
    }

    private boolean qam(View r3, int r4, int r5, int r6, int r7, com.bytedance.adsdk.ugeno.wc.nf r8, int r9, int r10, int r11) {
        if (this.sh.getFlexWrap() != 0) goto L6;
        return false;
    L6:
        if (r8.dvi() == false) goto L8;
        return true;
    L8:
        if (r4 != 0) goto L10;
        return false;
    L10:
        int r12 = this.sh.getMaxLine();
        if (r12 != (-1)) goto L13;
    L15:
        int r13 = this.sh.qam(r3, r9, r10);
        if (r13 <= 0) goto L19;
        r7 = r7 + r13;
    L19:
        if (r5 >= (r6 + r7)) goto L21;
        return true;
    L21:
        return false;
    L13:
        if (r12 > (r11 + 1)) goto L15;
        return false;
    }

    private boolean qam(int r3, int r4, lej r5) {
        if (r3 == (r4 - 1)) goto L5;
        return false;
    L5:
        if (r5.nf() == 0) goto L9;
        return true;
    L9:
        return false;
    }

    private void qam(List<lej> r3, lej r4, int r5, int r6) {
        r4.mug = r6;
        this.sh.qam(r4);
        r4.rmk = r5;
        r3.add(r4);
    }

    private void qam(View r7, int r8) {
        com.bytedance.adsdk.ugeno.wc.nf r3 = (com.bytedance.adsdk.ugeno.wc.nf) r7.getLayoutParams();
        int r4 = r7.getMeasuredWidth();
        int r5 = r7.getMeasuredHeight();
        boolean r6 = true;
        if (r4 >= r3.no()) goto L7;
        r4 = r3.no();
    L5:
        boolean r9 = true;
    L11:
        if (r5 >= r3.qgq()) goto L14;
        r5 = r3.qgq();
    L17:
        if (r6 == false) goto L20;
        int r10 = View.MeasureSpec.makeMeasureSpec(r4, 1073741824);
        int r11 = View.MeasureSpec.makeMeasureSpec(r5, 1073741824);
        r7.measure(r10, r11);
        qam(r8, r10, r11, r7);
        return;
    L20:
        return;
    L14:
        if (r5 <= r3.nih()) goto L16;
        r5 = r3.nih();
        goto L17
    L16:
        r6 = r9;
        goto L17
    L7:
        if (r4 <= r3.xi()) goto L9;
        r4 = r3.xi();
        goto L5
    L9:
        r9 = false;
        goto L11
    }

    void qam(int r3, int r4) {
        qam(r3, r4, 0);
    }

    void qam(int r10, int r11, int r12) {
        lej(this.sh.getFlexItemCount());
        if (r12 >= this.sh.getFlexItemCount()) goto L44;
        int r3 = this.sh.getFlexDirection();
        int r4 = this.sh.getFlexDirection();
        if (r4 != 0) goto L8;
    L22:
        int r5 = View.MeasureSpec.getMode(r10);
        int r6 = View.MeasureSpec.getSize(r10);
        int r7 = this.sh.getLargestMainSize();
        if (r5 == 1073741824) goto L26;
        r6 = Math.min(r7, r6);
    L26:
        int r8 = this.sh.getPaddingLeft();
        int r9 = this.sh.getPaddingRight();
    L21:
        int r13 = r8 + r9;
        int r14 = r6;
        int[] r15 = this.qam;
        if (r15 == null) goto L30;
        int r16 = r15[r12];
    L31:
        List<lej> r17 = this.sh.getFlexLinesInternal();
        int r18 = r17.size();
    L32:
        if (r16 >= r18) goto L50;
        lej r19 = r17.get(r16);
        int r20 = r19.jdl;
        if (r20 < r14) goto L36;
    L38:
        int r21 = r10;
        int r22 = r11;
        if (r20 <= r14) goto L43;
        if (r19.qz == false) goto L43;
        nf(r21, r22, r19, r14, r13, false);
    L43:
        r16 = r16 + 1;
        r10 = r21;
        r11 = r22;
        goto L32
    L36:
        if (r19.xp == false) goto L38;
        r21 = r10;
        r22 = r11;
        qam(r21, r22, r19, r14, r13, false);
        goto L43
    L50:
        return;
    L30:
        r16 = 0;
        goto L31
    L8:
        if (r4 == 1) goto L22;
        if (r4 != 2) goto L12;
    L16:
        int r23 = View.MeasureSpec.getMode(r11);
        r6 = View.MeasureSpec.getSize(r11);
        if (r23 == 1073741824) goto L20;
        r6 = this.sh.getLargestMainSize();
    L20:
        r8 = this.sh.getPaddingTop();
        r9 = this.sh.getPaddingBottom();
        goto L21
    L12:
        if (r4 == 3) goto L16;
        throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(r3)));
    }

    private void qam(int r23, int r24, lej r25, int r26, int r27, boolean r28) {
        float r3 = r25.nih;
        float r4 = 0.0f;
        if (r3 <= 0.0f) goto L87;
        int r5 = r25.jdl;
        if (r26 < r5) goto L90;
        float r6 = (r26 - r5) / r3;
        r25.jdl = r27 + r25.wc;
        if (r28 == true) goto L10;
        r25.no = Integer.MIN_VALUE;
    L10:
        int r7 = 0;
        boolean r8 = false;
        int r9 = 0;
        float r10 = 0.0f;
    L12:
        if (r7 >= r25.qgq) goto L79;
        int r11 = r25.qi + r7;
        View r12 = this.sh.nf(r11);
        if (r12 != null) goto L16;
    L76:
        float r19 = r4;
        float r15 = r6;
        r8 = r8;
    L77:
        r7 = r7 + 1;
        r6 = r15;
        r4 = r19;
        goto L12
    L16:
        if (r12.getVisibility() == 8) goto L76;
        com.bytedance.adsdk.ugeno.wc.nf r13 = (com.bytedance.adsdk.ugeno.wc.nf) r12.getLayoutParams();
        int r14 = this.sh.getFlexDirection();
        r19 = r4;
        if (r14 == 0) goto L20;
        if (r14 == 1) goto L20;
        int r16 = r12.getMeasuredHeight();
        long[] r17 = this.wc;
        if (r17 == null) goto L24;
        r16 = nf(r17[r11]);
    L24:
        int r18 = r12.getMeasuredWidth();
        long[] r110 = this.wc;
        r15 = r6;
        boolean r111 = r8;
        if (r110 == null) goto L28;
        r18 = qam(r110[r11]);
    L28:
        if (this.jdl[r11] == false) goto L30;
    L46:
        r8 = r111;
    L47:
        int r20 = Math.max(r9, ((r18 + r13.mug()) + r13.qi()) + this.sh.qam(r12));
        r25.jdl += (r16 + r13.cd()) + r13.rmk();
    L75:
        r25.no = Math.max(r25.no, r20);
        r9 = r20;
        goto L77
    L30:
        if (r13.sh() <= r19) goto L46;
        float r21 = r16 + (r13.sh() * r15);
        if (r7 != (r25.qgq - 1)) goto L34;
        r21 = r21 + r10;
        r10 = r19;
    L34:
        int r22 = Math.round(r21);
        if (r22 <= r13.nih()) goto L37;
        r22 = r13.nih();
        this.jdl[r11] = true;
        r25.nih -= r13.sh();
        r8 = true;
    L45:
        int r29 = qam(r23, r13, r25.mug);
        int r30 = View.MeasureSpec.makeMeasureSpec(r22, 1073741824);
        r12.measure(r29, r30);
        int r112 = r12.getMeasuredWidth();
        int r113 = r12.getMeasuredHeight();
        qam(r11, r29, r30, r12);
        r18 = r112;
        r16 = r113;
        goto L47
    L37:
        r10 = r10 + (r21 - r22);
        double r114 = r10;
        if (r114 <= 1.0d) goto L43;
        r22 = r22 + 1;
        double r115 = r114 - 1.0d;
    L40:
        r10 = (float) r115;
    L41:
        r8 = r111;
        goto L45
    L43:
        if (r114 >= (-1.0d)) goto L41;
        r22 = r22 - 1;
        r115 = r114 + 1.0d;
    L20:
        r15 = r6;
        boolean r116 = r8;
        int r31 = r12.getMeasuredWidth();
        long[] r32 = this.wc;
        if (r32 == null) goto L51;
        r31 = qam(r32[r11]);
    L51:
        int r33 = r12.getMeasuredHeight();
        long[] r34 = this.wc;
        if (r34 == null) goto L55;
        r33 = nf(r34[r11]);
    L55:
        if (this.jdl[r11] == false) goto L57;
    L73:
        r8 = r116;
    L74:
        int r35 = Math.max(r9, ((r33 + r13.cd()) + r13.rmk()) + this.sh.qam(r12));
        r25.jdl += (r31 + r13.mug()) + r13.qi();
        r20 = r35;
        goto L75
    L57:
        if (r13.sh() <= r19) goto L73;
        float r36 = r31 + (r13.sh() * r15);
        if (r7 != (r25.qgq - 1)) goto L61;
        r36 = r36 + r10;
        r10 = r19;
    L61:
        int r37 = Math.round(r36);
        if (r37 <= r13.xi()) goto L64;
        r37 = r13.xi();
        this.jdl[r11] = true;
        r25.nih -= r13.sh();
        r8 = true;
    L72:
        int r38 = nf(r24, r13, r25.mug);
        int r39 = View.MeasureSpec.makeMeasureSpec(r37, 1073741824);
        r12.measure(r39, r38);
        int r117 = r12.getMeasuredWidth();
        int r118 = r12.getMeasuredHeight();
        qam(r11, r39, r38, r12);
        r31 = r117;
        r33 = r118;
        goto L74
    L64:
        r10 = r10 + (r36 - r37);
        double r119 = r10;
        if (r119 <= 1.0d) goto L70;
        r37 = r37 + 1;
        double r120 = r119 - 1.0d;
    L67:
        r10 = (float) r120;
    L68:
        r8 = r116;
        goto L72
    L70:
        if (r119 >= (-1.0d)) goto L68;
        r37 = r37 - 1;
        r120 = r119 + 1.0d;
        goto L67
    L79:
        if (r8 == true) goto L81;
        return;
    L81:
        if (r5 == r25.jdl) goto L89;
        qam(r23, r24, r25, r26, r27, true);
        return;
    L89:
        return;
    L90:
        return;
    }

    private int qam(int r4, com.bytedance.adsdk.ugeno.wc.nf r5, int r6) {
        com.bytedance.adsdk.ugeno.wc.qam r3 = this.sh;
        int r7 = r3.qam(r4, (((r3.getPaddingLeft() + this.sh.getPaddingRight()) + r5.mug()) + r5.qi()) + r6, r5.qam());
        int r8 = View.MeasureSpec.getSize(r7);
        if (r8 <= r5.xi()) goto L7;
        return View.MeasureSpec.makeMeasureSpec(r5.xi(), View.MeasureSpec.getMode(r7));
    L7:
        if (r8 < r5.no()) goto L9;
        return r7;
    L9:
        return View.MeasureSpec.makeMeasureSpec(r5.no(), View.MeasureSpec.getMode(r7));
    }

    private List<lej> qam(List<lej> r4, int r5, int r6) {
        int r7 = (r5 - r6) / 2;
        ArrayList r8 = new ArrayList();
        lej r3 = new lej();
        r3.no = r7;
        int r9 = r4.size();
        int r10 = 0;
    L3:
        if (r10 >= r9) goto L10;
        if (r10 != 0) goto L6;
        r8.add(r3);
    L6:
        r8.add(r4.get(r10));
        if (r10 != (r4.size() - 1)) goto L9;
        r8.add(r3);
    L9:
        r10 = r10 + 1;
        goto L3
    L10:
        return r8;
    }

    void qam() {
        qam(0);
    }

    void qam(int r17) {
        if (r17 >= this.sh.getFlexItemCount()) goto L55;
        int r3 = this.sh.getFlexDirection();
        if (this.sh.getAlignItems() != 4) goto L38;
        int[] r4 = this.qam;
        if (r4 == null) goto L10;
        int r5 = r4[r17];
    L11:
        List<lej> r6 = this.sh.getFlexLinesInternal();
        int r10 = r6.size();
    L12:
        if (r5 >= r10) goto L74;
        lej r11 = r6.get(r5);
        int r12 = r11.qgq;
        int r13 = 0;
    L14:
        if (r13 >= r12) goto L37;
        int r14 = r11.qi + r13;
        if (r13 >= this.sh.getFlexItemCount()) goto L36;
        View r15 = this.sh.nf(r14);
        if (r15 == null) goto L36;
        if (r15.getVisibility() == 8) goto L36;
        com.bytedance.adsdk.ugeno.wc.nf r7 = (com.bytedance.adsdk.ugeno.wc.nf) r15.getLayoutParams();
        if (r7.wc() != (-1)) goto L24;
    L25:
        if (r3 == 0) goto L35;
        if (r3 == 1) goto L35;
        if (r3 != 2) goto L30;
    L34:
        nf(r15, r11.no, r14);
        goto L36
    L30:
        if (r3 == 3) goto L34;
        throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(r3)));
    L35:
        qam(r15, r11.no, r14);
        goto L36
    L24:
        if (r7.wc() == 4) goto L25;
    L36:
        r13 = r13 + 1;
        goto L14
    L37:
        r5 = r5 + 1;
        goto L12
    L74:
        return;
    L10:
        r5 = 0;
        goto L11
    L38:
        Iterator<lej> r8 = this.sh.getFlexLinesInternal().iterator();
    L40:
        if (r8.hasNext() == false) goto L75;
        lej r9 = r8.next();
        Iterator<Integer> r16 = r9.cd.iterator();
    L43:
        if (r16.hasNext() == false) goto L40;
        Integer r18 = r16.next();
        View r19 = this.sh.nf(r18.intValue());
        if (r3 == 0) goto L54;
        if (r3 == 1) goto L54;
        if (r3 == 2) goto L53;
        if (r3 == 3) goto L53;
        throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(r3)));
    L53:
        nf(r19, r9.no, r18.intValue());
    L54:
        qam(r19, r9.no, r18.intValue());
        goto L43
    L75:
        return;
    }

    private void qam(View r4, int r5, int r6) {
        com.bytedance.adsdk.ugeno.wc.nf r3 = (com.bytedance.adsdk.ugeno.wc.nf) r4.getLayoutParams();
        int r7 = Math.min(Math.max(((r5 - r3.cd()) - r3.rmk()) - this.sh.qam(r4), r3.qgq()), r3.nih());
        long[] r8 = this.wc;
        if (r8 == null) goto L5;
        int r9 = qam(r8[r6]);
    L6:
        int r10 = View.MeasureSpec.makeMeasureSpec(r9, 1073741824);
        int r11 = View.MeasureSpec.makeMeasureSpec(r7, 1073741824);
        r4.measure(r10, r11);
        qam(r6, r10, r11, r4);
        return;
    L5:
        r9 = r4.getMeasuredWidth();
        goto L6
    }

    void qam(View r6, lej r7, int r8, int r9, int r10, int r11) {
        com.bytedance.adsdk.ugeno.wc.nf r3 = (com.bytedance.adsdk.ugeno.wc.nf) r6.getLayoutParams();
        int r4 = this.sh.getAlignItems();
        if (r3.wc() == (-1)) goto L5;
        r4 = r3.wc();
    L5:
        int r5 = r7.no;
        if (r4 == 0) goto L34;
        if (r4 == 1) goto L28;
        if (r4 != 2) goto L11;
        int r12 = (((r5 - r6.getMeasuredHeight()) + r3.cd()) - r3.rmk()) / 2;
        if (this.sh.getFlexWrap() == 2) goto L25;
        int r13 = r9 + r12;
        r6.layout(r8, r13, r10, r6.getMeasuredHeight() + r13);
        return;
    L25:
        int r14 = r9 - r12;
        r6.layout(r8, r14, r10, r6.getMeasuredHeight() + r14);
        return;
    L11:
        if (r4 == 3) goto L16;
        if (r4 == 4) goto L34;
        return;
    L16:
        if (this.sh.getFlexWrap() == 2) goto L19;
        int r15 = Math.max(r7.oe - r6.getBaseline(), r3.cd());
        r6.layout(r8, r9 + r15, r10, r11 + r15);
        return;
    L19:
        int r16 = Math.max((r7.oe - r6.getMeasuredHeight()) + r6.getBaseline(), r3.rmk());
        r6.layout(r8, r9 - r16, r10, r11 - r16);
        return;
    L28:
        if (this.sh.getFlexWrap() == 2) goto L31;
        int r17 = r9 + r5;
        r6.layout(r8, (r17 - r6.getMeasuredHeight()) - r3.rmk(), r10, r17 - r3.rmk());
        return;
    L31:
        r6.layout(r8, ((r9 - r5) + r6.getMeasuredHeight()) + r3.cd(), r10, ((r11 - r5) + r6.getMeasuredHeight()) + r3.cd());
        return;
    L34:
        if (this.sh.getFlexWrap() == 2) goto L37;
        r6.layout(r8, r9 + r3.cd(), r10, r11 + r3.cd());
        return;
    L37:
        r6.layout(r8, r9 - r3.rmk(), r10, r11 - r3.rmk());
    }

    void qam(View r5, lej r6, boolean r7, int r8, int r9, int r10, int r11) {
        com.bytedance.adsdk.ugeno.wc.nf r3 = (com.bytedance.adsdk.ugeno.wc.nf) r5.getLayoutParams();
        int r4 = this.sh.getAlignItems();
        if (r3.wc() == (-1)) goto L5;
        r4 = r3.wc();
    L5:
        int r12 = r6.no;
        if (r4 != 0) goto L8;
    L27:
        if (r7 == true) goto L30;
        r5.layout(r8 + r3.mug(), r9, r10 + r3.mug(), r11);
        return;
    L30:
        r5.layout(r8 - r3.qi(), r9, r10 - r3.qi(), r11);
        return;
    L8:
        if (r4 != 1) goto L10;
        if (r7 == true) goto L25;
        r5.layout(((r8 + r12) - r5.getMeasuredWidth()) - r3.qi(), r9, ((r10 + r12) - r5.getMeasuredWidth()) - r3.qi(), r11);
        return;
    L25:
        r5.layout(((r8 - r12) + r5.getMeasuredWidth()) + r3.mug(), r9, ((r10 - r12) + r5.getMeasuredWidth()) + r3.mug(), r11);
        return;
    L10:
        if (r4 != 2) goto L12;
        ViewGroup.MarginLayoutParams r13 = (ViewGroup.MarginLayoutParams) r5.getLayoutParams();
        int r14 = (((r12 - r5.getMeasuredWidth()) + com.bytedance.adsdk.ugeno.qgq.wc.qam(r13)) - com.bytedance.adsdk.ugeno.qgq.wc.nf(r13)) / 2;
        if (r7 == true) goto L20;
        r5.layout(r8 + r14, r9, r10 + r14, r11);
        return;
    L20:
        r5.layout(r8 - r14, r9, r10 - r14, r11);
        return;
    L12:
        if (r4 == 3) goto L27;
        if (r4 == 4) goto L27;
    }

    private void qam(int r3, int r4, int r5, View r6) {
        long[] r7 = this.nf;
        if (r7 == null) goto L5;
        r7[r3] = nf(r4, r5);
    L5:
        long[] r8 = this.wc;
        if (r8 == null) goto L9;
        r8[r3] = nf(r6.getMeasuredWidth(), r6.getMeasuredHeight());
        return;
    }
}
