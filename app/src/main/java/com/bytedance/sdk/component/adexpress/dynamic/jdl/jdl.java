package com.bytedance.sdk.component.adexpress.dynamic.jdl;

import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import com.bytedance.sdk.component.adexpress.nf.mug;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class jdl {
    private com.bytedance.sdk.component.adexpress.dynamic.sh.qgq lej;
    protected nf nf;
    public com.bytedance.sdk.component.adexpress.dynamic.sh.nf qam;
    private qam sh;

    static class qam {
        float lej;
        float nf;
        float qam;

        qam() {
        }
    }

    public jdl(double r9, int r11, double r12, String r14, mug r15) {
        this.nf = new nf(r9, r11, r12, r14, r15);
    }

    public void qam(qam r3) {
        this.sh = r3;
    }

    public void qam() {
        this.nf.qam();
    }

    public void qam(com.bytedance.sdk.component.adexpress.dynamic.sh.qgq r5, float r6, float r7) {
        if (r5 == null) goto L4;
        this.lej = r5;
    L4:
        com.bytedance.sdk.component.adexpress.dynamic.sh.qgq r8 = this.lej;
        float r3 = r8.qgq();
        float r4 = r8.xi();
        if (TextUtils.equals(r8.nih().jdl().xb(), "fixed") == false) goto L7;
        float r9 = r4;
    L8:
        this.nf.qam();
        this.nf.lej(r8, r3, r9);
        nf.lej r10 = this.nf.qam(r8);
        com.bytedance.sdk.component.adexpress.dynamic.sh.nf r11 = new com.bytedance.sdk.component.adexpress.dynamic.sh.nf();
        r11.qam = r6;
        r11.nf = r7;
        if (r10 == null) goto L12;
        r3 = r10.qam;
    L12:
        r11.lej = r3;
        if (r10 == null) goto L16;
        r4 = r10.nf;
    L16:
        r11.sh = r4;
        r11.jdl = "root";
        r11.xi = 1280.0f;
        r11.wc = r8;
        r8.lej(r6);
        r11.wc.sh(r11.nf);
        r11.wc.jdl(r11.lej);
        r11.wc.wc(r11.sh);
        com.bytedance.sdk.component.adexpress.dynamic.sh.nf r12 = qam(r11, 0.0f);
        this.qam = r12;
        qam(r12);
        return;
    L7:
        r9 = 65536.0f;
        goto L8
    }

    public void qam(com.bytedance.sdk.component.adexpress.dynamic.sh.nf r3) {
        if (r3 == null) goto L28;
        r3.wc.nih().nf();
        List<List<com.bytedance.sdk.component.adexpress.dynamic.sh.nf>> r4 = r3.no;
        if (r4 != null) goto L7;
        return;
    L7:
        if (r4.size() <= 0) goto L29;
        Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.sh.nf>> r5 = r4.iterator();
    L11:
        if (r5.hasNext() == false) goto L30;
        List<com.bytedance.sdk.component.adexpress.dynamic.sh.nf> r6 = r5.next();
        if (r6 == null) goto L11;
        if (r6.size() <= 0) goto L11;
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.sh.nf> r7 = r6.iterator();
    L18:
        if (r7.hasNext() == false) goto L11;
        qam(r7.next());
        goto L18
    L30:
        return;
    L29:
        return;
    }

    public com.bytedance.sdk.component.adexpress.dynamic.sh.nf qam(com.bytedance.sdk.component.adexpress.dynamic.sh.nf r37, float r38) {
        com.bytedance.sdk.component.adexpress.dynamic.sh.qgq r3 = r37.wc;
        if (r3 == null) goto L153;
        r3.jgs();
        List<List<com.bytedance.sdk.component.adexpress.dynamic.sh.qgq>> r4 = r3.xp();
        if (r4 == null) goto L153;
        if (r4.size() <= 0) goto L153;
        com.bytedance.sdk.component.adexpress.dynamic.sh.wc r5 = r3.nih().jdl();
        float r6 = r5.xp();
        float r7 = r5.rmk();
        float r8 = r5.cd();
        float r9 = r5.qi();
        float r10 = r5.oe();
        String r11 = r5.gml();
        String r12 = r5.yfq();
        float r13 = r37.qam + r9;
        float r14 = r37.nf + r6;
        float r15 = (r37.lej - r9) - r7;
        float r16 = 2.0f;
        float r17 = r10 * 2.0f;
        float r18 = r15 - r17;
        float r19 = ((r37.sh - r6) - r8) - r17;
        com.bytedance.sdk.component.adexpress.dynamic.sh.xi r20 = new com.bytedance.sdk.component.adexpress.dynamic.sh.xi(r13, r14);
        if (r37.no != null) goto L13;
        r37.no = new ArrayList();
    L13:
        Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.sh.qgq>> r21 = r4.iterator();
        float r110 = 0.0f;
    L15:
        if (r21.hasNext() == false) goto L20;
        float r111 = r16;
        nf.lej r22 = this.nf.qam(r21.next());
        if (r22 == null) goto L19;
        r110 = r110 + r22.nf;
    L19:
        r16 = r111;
        goto L15
    L20:
        float r112 = r16;
        String r23 = "space-between";
        String r113 = "space-around";
        int r24 = 1;
        if (r110 < r19) goto L23;
    L38:
        float r25 = 0.0f;
    L37:
        float r26 = 0.0f;
    L39:
        r20.nf += r26;
        float r114 = r38;
        int r115 = 0;
    L41:
        if (r115 >= r4.size()) goto L153;
        List<com.bytedance.sdk.component.adexpress.dynamic.sh.qgq> r27 = r4.get(r115);
        r115 = r115 + 1;
        int r28 = r24;
        if (r115 < r37.no.size()) goto L48;
        int r29 = (r115 - r37.no.size()) + 1;
        int r30 = 0;
    L45:
        if (r30 >= r29) goto L48;
        r37.no.add(new ArrayList());
        r30 = r30 + 1;
        r29 = r29;
    L48:
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.sh.qgq> r31 = r27.iterator();
        float r32 = 0.0f;
    L49:
        r31 = r31;
        if (r31.hasNext() == false) goto L64;
        com.bytedance.sdk.component.adexpress.dynamic.sh.qgq r33 = r31.next();
        com.bytedance.sdk.component.adexpress.dynamic.sh.wc r210 = r33.nih().jdl();
        float r211 = r32;
        String r34 = r210.hvj();
        float r212 = r25;
        int r35 = r210.rr();
        r114 = r114;
        if (TextUtils.equals(r34, "flex") == false) goto L54;
    L63:
        r32 = r211;
    L62:
        r25 = r212;
        r28 = 1;
        goto L49
    L54:
        if (r35 == r28) goto L63;
        if (r35 == 2) goto L63;
        nf.lej r36 = this.nf.qam(r33);
        if (r36 == null) goto L60;
        r32 = r211 + r36.qam;
        goto L62
    L60:
        r32 = r211;
        goto L62
    L64:
        float r213 = r25;
        float r214 = r114;
        float r39 = Math.max(r18 - r32, 0.0f);
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.sh.qgq> r40 = r27.iterator();
        float r116 = 0.0f;
    L66:
        if (r40.hasNext() == false) goto L78;
        com.bytedance.sdk.component.adexpress.dynamic.sh.qgq r41 = r40.next();
        com.bytedance.sdk.component.adexpress.dynamic.sh.wc r117 = r41.nih().jdl();
        r40 = r40;
        float r215 = r116;
        if (r117.rr() != 1) goto L70;
    L77:
        r116 = r215;
        goto L66
    L70:
        if (r117.rr() == 2) goto L77;
        nf.lej r42 = this.nf.qam(r41);
        if (r42 == null) goto L74;
        r116 = r215 + r42.qam;
        goto L66
    L74:
        r116 = r215;
        goto L66
    L78:
        float r216 = r116;
        if (r216 < r18) goto L81;
    L95:
        float r43 = 0.0f;
    L83:
        float r44 = 0.0f;
    L96:
        r20.qam += r43;
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.sh.qgq> r45 = r27.iterator();
        float r118 = 0.0f;
    L98:
        if (r45.hasNext() == false) goto L111;
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.sh.qgq> r310 = r45;
        com.bytedance.sdk.component.adexpress.dynamic.sh.qgq r46 = r45.next();
        float r119 = r44;
        if (this.nf.qam(r46) == null) goto L102;
        float r47 = this.nf.qam(r46).nf;
    L103:
        com.bytedance.sdk.component.adexpress.dynamic.sh.wc r48 = r46.nih().jdl();
        float r217 = r47;
        if (r48.rr() != 1) goto L106;
    L109:
        float r49 = 0.0f;
    L110:
        r118 = Math.max(r118, r49);
        r45 = r310;
        r44 = r119;
        goto L98
    L106:
        if (r48.rr() == 2) goto L109;
        r49 = r217;
        goto L110
    L102:
        r47 = 0.0f;
        goto L103
    L111:
        float r120 = r44;
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.sh.qgq> r50 = r27.iterator();
    L113:
        if (r50.hasNext() == false) goto L152;
        com.bytedance.sdk.component.adexpress.dynamic.sh.qgq r51 = r50.next();
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.sh.qgq> r311 = r50;
        nf.lej r52 = this.nf.qam(r51);
        String r218 = r23;
        com.bytedance.sdk.component.adexpress.dynamic.sh.wc r53 = r51.nih().jdl();
        String r219 = r11;
        float r121 = r53.jyv();
        float r122 = r53.ge();
        float r123 = r53.fx();
        float r124 = r53.mru();
        if (r52 != null) goto L117;
        float r125 = 0.0f;
    L118:
        if (r52 != null) goto L120;
        float r312 = 0.0f;
    L121:
        float r313 = r125;
        if (TextUtils.equals(r3.lej(), "root") == false) goto L124;
        float r54 = r115;
    L125:
        float r314 = r118;
        if (r53.rr() != 1) goto L128;
        com.bytedance.sdk.component.adexpress.dynamic.sh.xi r126 = qam(r37, r53, (r313 - r122) - r124, (r312 - r121) - r123);
    L129:
        com.bytedance.sdk.component.adexpress.dynamic.sh.xi r220 = r126;
        if (r53.rr() != 2) goto L132;
        com.bytedance.sdk.component.adexpress.dynamic.sh.xi r127 = qam(r53, this.nf.qam(this.lej), new nf.lej((r313 - r122) - r124, (r312 - r121) - r123));
    L133:
        String r128 = r5.ots();
        if (r314 > r312) goto L136;
    L144:
        float r129 = 0.0f;
    L145:
        com.bytedance.sdk.component.adexpress.dynamic.sh.nf r130 = new com.bytedance.sdk.component.adexpress.dynamic.sh.nf();
        r130.qam = r127.qam + r124;
        r130.nf = (r127.nf + r121) + r129;
        r130.lej = (r313 - r122) - r124;
        r130.sh = (r312 - r121) - r123;
        r130.jdl = r37.jdl + "." + r51.lej();
        r130.qgq = r37;
        r130.wc = r51;
        r130.xi = r39;
        r130.nih = r27;
        r51.lej(r130.qam);
        r130.wc.sh(r130.nf);
        r130.wc.jdl(r130.lej);
        r130.wc.wc(r130.sh);
        r37.no.get(r115).add(qam(r130, r54));
        if (r53.rr() == 1) goto L151;
        if (r53.rr() == 2) goto L151;
        r20.qam += r313 + r120;
    L151:
        r214 = r54;
        r11 = r219;
        r23 = r218;
        r118 = r314;
        r18 = r18;
        r113 = r113;
        r50 = r311;
        goto L113
    L136:
        if (TextUtils.equals(r128, "flex-start") == true) goto L144;
        r128.getClass();
        if (r128.equals("center") == false) goto L140;
        r129 = (r314 - r312) / r112;
        goto L145
    L140:
        if (r128.equals("flex-end") == false) goto L144;
        r129 = r314 - r312;
        goto L145
    L132:
        r127 = r220;
        goto L133
    L128:
        r126 = r20;
        goto L129
    L124:
        r54 = r214;
        goto L125
    L120:
        r312 = r52.nf;
        goto L121
    L117:
        r125 = r52.qam;
        goto L118
    L152:
        r20.qam = r13;
        r20.nf += r118 + r213;
        r24 = 1;
        r4 = r4;
        r114 = r214;
        r25 = r213;
        goto L41
    L81:
        if (TextUtils.equals(r11, "center") == false) goto L85;
        r43 = (r18 - r216) / r112;
        goto L83
    L85:
        if (TextUtils.equals(r11, "flex-end") == false) goto L88;
        r43 = r18 - r216;
        goto L83
    L88:
        if (TextUtils.equals(r11, r113) == false) goto L91;
        r43 = nih.qam((r18 - r216) / (r27.size() + 1));
        r44 = r43;
        goto L96
    L91:
        if (TextUtils.equals(r11, r23) == false) goto L95;
        if (r27.size() <= 1) goto L95;
        r44 = nih.qam((r18 - r216) / (r27.size() - 1.0f));
        r43 = 0.0f;
        goto L96
    L23:
        if (TextUtils.equals(r12, "center") == false) goto L27;
        r26 = (r19 - r110) / r112;
    L25:
        r25 = 0.0f;
        goto L39
    L27:
        if (TextUtils.equals(r12, "flex-end") == false) goto L30;
        r26 = r19 - r110;
        goto L25
    L30:
        if (TextUtils.equals(r12, "space-around") == false) goto L33;
        r26 = nih.qam((r19 - r110) / (r4.size() + 1));
        r25 = r26;
        goto L39
    L33:
        if (TextUtils.equals(r12, "space-between") == false) goto L38;
        if (r4.size() <= 1) goto L38;
        r25 = nih.qam((r19 - r110) / (r4.size() - 1));
    L153:
        return r37;
    }

    private com.bytedance.sdk.component.adexpress.dynamic.sh.xi qam(com.bytedance.sdk.component.adexpress.dynamic.sh.wc r9, nf.lej r10, nf.lej r11) {
        float r3 = r9.gvh();
        float r4 = r9.bak();
        float r5 = r9.ri();
        float r6 = r9.hb();
        boolean r7 = r9.ln();
        boolean r8 = r9.rmr();
        boolean r12 = r9.js();
        boolean r13 = r9.ssg();
        if (r7 == true) goto L12;
        if (r8 == false) goto L11;
        float r14 = this.sh.qam;
        if (r14 == 0.0f) goto L9;
        float r15 = Math.min(r14, r10.qam);
    L10:
        r3 = (r15 - r5) - r11.qam;
        goto L12
    L9:
        r15 = r10.qam;
        goto L10
    L11:
        r3 = 0.0f;
    L12:
        if (r12 == true) goto L22;
        if (r13 == false) goto L20;
        float r16 = this.sh.nf;
        if (r16 != 0.0f) goto L19;
        r16 = r10.nf;
    L19:
        r4 = (r16 - r6) - r11.nf;
        goto L22
    L20:
        r4 = 0.0f;
    L22:
        return new com.bytedance.sdk.component.adexpress.dynamic.sh.xi(r3, r4);
    }

    private com.bytedance.sdk.component.adexpress.dynamic.sh.xi qam(com.bytedance.sdk.component.adexpress.dynamic.sh.nf r17, com.bytedance.sdk.component.adexpress.dynamic.sh.wc r18, float r19, float r20) {
        float r3 = r17.qam;
        float r4 = r17.nf;
        float r5 = r18.gvh();
        float r6 = r18.bak();
        float r7 = r18.ri();
        float r8 = r18.hb();
        boolean r9 = r18.ln();
        boolean r10 = r18.rmr();
        boolean r11 = r18.js();
        boolean r12 = r18.ssg();
        String r13 = r18.pg();
        float r14 = r17.lej;
        float r15 = r17.sh;
        if (TextUtils.equals(r13, "0") == false) goto L15;
        if (r9 == false) goto L6;
        r3 = r17.qam + r5;
    L8:
        if (r11 == false) goto L11;
        float r16 = r17.nf;
    L10:
        r4 = r16 + r6;
    L32:
        return new com.bytedance.sdk.component.adexpress.dynamic.sh.xi(r3, r4);
    L11:
        if (r12 == false) goto L32;
        float r21 = r17.nf;
    L13:
        r4 = ((r21 + r15) - r8) - r20;
        goto L32
    L6:
        if (r10 == false) goto L8;
        r3 = ((r17.qam + r14) - r7) - r19;
        goto L8
    L15:
        if (TextUtils.equals(r13, "1") == false) goto L22;
        r3 = r17.qam + ((r14 - r19) / 2.0f);
        if (r11 == false) goto L19;
        r16 = r17.nf;
        goto L10
    L19:
        if (r12 == false) goto L32;
        r21 = r17.nf;
        goto L13
    L22:
        if (TextUtils.equals(r13, "2") == false) goto L29;
        r4 = r17.nf + ((r15 - r20) / 2.0f);
        if (r9 == false) goto L26;
        r3 = r17.qam + r5;
        goto L32
    L26:
        if (r10 == false) goto L32;
        r3 = ((r17.qam + r14) - r7) - r19;
        goto L32
    L29:
        if (TextUtils.equals(r13, ExifInterface.GPS_MEASUREMENT_3D) == false) goto L32;
        r3 = r17.qam + ((r14 - r19) / 2.0f);
        r4 = r17.nf + ((r15 - r20) / 2.0f);
        goto L32
    }
}
