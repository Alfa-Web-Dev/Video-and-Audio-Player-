package com.bytedance.sdk.component.adexpress.dynamic.jdl;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.nf.mug;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class nf {
    private double jdl;
    public Map<String, lej> lej;
    public Map<String, lej> nf;
    private double no;
    public Map<String, lej> qam;
    private String qgq;
    private double sh;
    private int wc;
    private mug xi;

    static class lej {
        float nf;
        float qam;

        public lej() {
        }

        public String toString() {
            return "UnitSize{width=" + this.qam + ", height=" + this.nf + '}';
        }

        public lej(float r3, float r4) {
            this.qam = r3;
            this.nf = r4;
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.jdl.nf$nf, reason: collision with other inner class name */
    static class C0053nf {
        float jdl;
        int lej;
        int nf;
        float qam;
        double sh;

        C0053nf() {
        }

        static JSONObject qam(C0053nf r5) {
            JSONObject r3 = new JSONObject();
            r3.put("fontSize", r5.qam);     // Catch: JSONException -> L5
            r3.put("letterSpacing", r5.nf);     // Catch: JSONException -> L5
            r3.put("lineHeight", r5.sh);     // Catch: JSONException -> L5
            r3.put("maxWidth", r5.jdl);     // Catch: JSONException -> L5
            r3.put("fontWeight", r5.lej);     // Catch: JSONException -> L5
            return r3;
        L5:
            e = move-exception;
            com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX7ApSf0ohw==", "eOEghRaobPWVRtJPyDevJk/ZJJEXtFrTmUbS", "T+EHhgyy", 793);
            return r3;
        }
    }

    static class qam implements Cloneable {
        float lej;
        boolean nf;
        float qam;

        qam() {
        }

        public Object clone() {
            return (qam) super.clone();
        L4:
            e = move-exception;
            com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX7ApSf0ohw==", "eOEghRaobPWVRtJPyDesLUPHI5MM", "WOIimwY=", 810);
            return null;
        }
    }

    public nf(double r3, int r5, double r6, String r8, mug r9) {
        this.qam = new HashMap();
        this.nf = new HashMap();
        this.lej = new HashMap();
        this.sh = Math.random();
        this.jdl = r3;
        this.wc = r5;
        this.no = r6;
        this.qgq = r8;
        this.xi = r9;
    }

    private lej jdl(com.bytedance.sdk.component.adexpress.dynamic.sh.qgq r3, float r4, float r5) {
        String r6 = r3.lej() + "_" + r4 + "_" + r5;
        if (this.lej.containsKey(r6) == true) goto L5;
        lej r7 = wc(r3, r4, r5);
        this.lej.put(r6, r7);
        return r7;
    L5:
        return this.lej.get(r6);
    }

    private lej wc(com.bytedance.sdk.component.adexpress.dynamic.sh.qgq r13, float r14, float r15) {
        new lej();
        com.bytedance.sdk.component.adexpress.dynamic.sh.wc r16 = r13.nih().jdl();
        r13.nih().lej();
        r16.cnh();
        float r3 = r16.qz();
        int r4 = r16.vkm();
        double r5 = r16.sum();
        int r6 = r16.aqc();
        boolean r8 = r16.bko();
        boolean r9 = r16.hg();
        int r10 = r16.ny();
        C0053nf r7 = new C0053nf();
        r7.qam = r3;
        r7.nf = r4;
        r7.lej = r6;
        r7.sh = r5;
        r7.jdl = r14;
        return qam(r13.nih().lej(), r7, r8, r9, r10, r13);
    }

    public lej lej(com.bytedance.sdk.component.adexpress.dynamic.sh.qgq r4, float r5, float r6) {
        if (r4 != null) goto L5;
        return null;
    L5:
        lej r3 = qam(r4);
        if (r3 != null) goto L8;
    L13:
        lej r7 = sh(r4, r5, r6);
        qam(r4, r7);
        return r7;
    L8:
        if (r3.qam == 0.0f) goto L10;
    L12:
        return r3;
    L10:
        if (r3.nf != 0.0f) goto L12;
        goto L12
    }

    public lej nf(com.bytedance.sdk.component.adexpress.dynamic.sh.qgq r3, float r4, float r5) {
        lej r6 = new lej();
        if (r3.nih().jdl() != null) goto L5;
        return r6;
    L5:
        lej r7 = jdl(r3, r4, r5);
        float r8 = r7.qam;
        float r9 = r7.nf;
        r6.qam = Math.min(r8, r4);
        r6.nf = Math.min(r9, r5);
        return r6;
    }

    public lej qam(com.bytedance.sdk.component.adexpress.dynamic.sh.qgq r13, float r14, float r15) {
        if (TextUtils.isEmpty(r13.nih().lej()) == false) goto L9;
        if (r13.nih().jdl().eet() != null) goto L9;
        return new lej(0.0f, 0.0f);
    L9:
        if (TextUtils.equals(r13.nih().nf(), "creative-playable-bait") == true) goto L11;
        float r3 = r13.qgq();
        float r4 = r13.xi();
        com.bytedance.sdk.component.adexpress.dynamic.sh.wc r5 = r13.nih().jdl();
        String r6 = r5.hvj();
        String r7 = r5.xb();
        float r8 = r13.mug();
        float r9 = r13.cd();
        float r10 = r13.qi();
        float r11 = r13.rmk();
        if (TextUtils.equals(r6, "fixed") == false) goto L19;
        r14 = Math.min(r3, r14);
        if (TextUtils.equals(r7, "auto") == false) goto L30;
        float r16 = nf(r13, r14 - r10, r15 - r11).nf;
    L17:
        r4 = r16 + r11;
    L30:
        if (TextUtils.equals(r7, "scale") == false) goto L36;
        float r17 = Math.round((r14 - r8) / r4) + r9;
        if (r17 <= r15) goto L34;
        r14 = Math.round((r15 - r9) * r4) + r8;
    L42:
        lej r18 = new lej();
        r18.qam = r14;
        r18.nf = r15;
        return r18;
    L34:
        r15 = r17;
        goto L42
    L36:
        if (TextUtils.equals(r7, "fixed") == false) goto L39;
        r15 = Math.min(r4 + r9, r15);
        goto L42
    L39:
        if (TextUtils.equals(r7, "flex") == true) goto L42;
        r15 = r4;
        goto L42
    L19:
        if (TextUtils.equals(r6, "auto") == false) goto L24;
        lej r19 = nf(r13, r14 - r10, r15 - r11);
        r14 = r19.qam + r10;
        if (TextUtils.equals(r7, "auto") == false) goto L30;
        r16 = r19.nf;
        goto L17
    L24:
        if (TextUtils.equals(r6, "flex") == true) goto L26;
        r14 = r3;
        goto L30
    L26:
        if (TextUtils.equals(r7, "auto") == false) goto L30;
        r16 = nf(r13, r14 - r10, r15 - r11).nf;
        goto L17
    L11:
        return new lej(0.0f, 0.0f);
    }

    public lej sh(com.bytedance.sdk.component.adexpress.dynamic.sh.qgq r22, float r23, float r24) {
        lej r3 = new lej();
        float r4 = 0.0f;
        if (r24 > 0.0f) goto L5;
    L68:
        r3.qam = 0.0f;
        r3.nf = 0.0f;
        return r3;
    L5:
        if (r23 <= 0.0f) goto L68;
        if (r22.qz() == true) goto L10;
        float r5 = r22.qgq();
        float r6 = r22.xi();
        float r7 = r22.qi();
        float r8 = r22.rmk();
        com.bytedance.sdk.component.adexpress.dynamic.sh.wc r9 = r22.nih().jdl();
        String r10 = r9.hvj();
        String r11 = r9.xb();
        if (TextUtils.equals(r10, "flex") == false) goto L14;
    L17:
        float r12 = r23;
    L18:
        float r13 = r12 - r7;
        if (TextUtils.equals(r11, "scale") == false) goto L24;
        float r14 = Math.round(r13 / r6) + r8;
        if (r14 <= r24) goto L30;
        r13 = Math.round((r24 - r8) * r6);
    L29:
        r14 = r24;
    L30:
        float r15 = r14 - r8;
        List<List<com.bytedance.sdk.component.adexpress.dynamic.sh.qgq>> r16 = r22.xp();
        Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.sh.qgq>> r17 = r16.iterator();
        float r18 = 0.0f;
        float r19 = 0.0f;
    L32:
        if (r17.hasNext() == false) goto L42;
        float r110 = r4;
        List<com.bytedance.sdk.component.adexpress.dynamic.sh.qgq> r20 = r17.next();
        float r111 = r7;
        lej r21 = nf(r20, r13, r15);
        if (nf(r20) == false) goto L36;
        float r25 = r110 + 1.0f;
    L37:
        float r112 = r25;
        float r26 = r13;
        if (r22.nih().nf().equals("carousel") == false) goto L41;
        r19 = Math.max(r22.xi(), r21.nf);
    L40:
        r7 = r111;
        r4 = r112;
        r13 = r26;
        goto L32
    L41:
        r19 = r19 + r21.nf;
        goto L40
    L36:
        r18 = Math.max(r18, r21.qam);
        r25 = r110;
        goto L37
    L42:
        float r113 = r4;
        float r27 = r13;
        float r114 = r7;
        if (TextUtils.equals(r10, "auto") == true) goto L45;
        float r28 = r27;
    L54:
        if (TextUtils.equals(r11, "auto") == false) goto L60;
        if (r19 > r24) goto L58;
        r15 = r19;
    L66:
        r3.qam = Math.min(r28 + r114, r23);
        r3.nf = Math.min(r15 + r8, r24);
        return r3;
    L58:
        qam(r16, r28, r15);
        goto L66
    L60:
        if (TextUtils.equals(r11, "fixed") == true) goto L64;
        if (TextUtils.equals(r11, "flex") == false) goto L66;
    L64:
        if (r15 >= r19) goto L66;
        qam(r16, r28, r15);
        goto L66
    L45:
        if (r113 != r16.size()) goto L47;
        r28 = r23;
        goto L54
    L47:
        Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.sh.qgq>> r29 = r16.iterator();
    L49:
        if (r29.hasNext() == false) goto L51;
        List<com.bytedance.sdk.component.adexpress.dynamic.sh.qgq> r30 = r29.next();
        lej(r30);
        nf(r30, r18, r15);
        goto L49
    L51:
        r28 = r18;
        goto L54
    L24:
        if (TextUtils.equals(r11, "auto") == true) goto L29;
        if (TextUtils.equals(r11, "flex") == true) goto L29;
        r14 = Math.min(r6, r24);
        goto L30
    L14:
        if (TextUtils.equals(r10, "auto") == true) goto L17;
        r12 = Math.min(r5, r23);
        goto L18
    L10:
        return qam(r22, r23, r24);
    }

    private lej lej(List<com.bytedance.sdk.component.adexpress.dynamic.sh.qgq> r13, float r14, float r15) {
        sh(r13);
        lej r3 = new lej();
        ArrayList r4 = new ArrayList();
        ArrayList r5 = new ArrayList();
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.sh.qgq> r16 = r13.iterator();
    L4:
        if (r16.hasNext() == false) goto L15;
        com.bytedance.sdk.component.adexpress.dynamic.sh.qgq r6 = r16.next();
        com.bytedance.sdk.component.adexpress.dynamic.sh.wc r7 = r6.nih().jdl();
        if (r7.rr() != 1) goto L8;
    L9:
        r4.add(r6);
    L11:
        if (r7.rr() == 1) goto L4;
        if (r7.rr() == 2) goto L4;
        r5.add(r6);
        goto L4
    L8:
        if (r7.rr() != 2) goto L11;
    L15:
        Iterator r17 = r4.iterator();
    L17:
        if (r17.hasNext() == false) goto L20;
        lej((com.bytedance.sdk.component.adexpress.dynamic.sh.qgq) r17.next(), r14, r15);
        goto L17
    L20:
        if (r5.size() > 0) goto L22;
        return r3;
    L22:
        ArrayList r18 = new ArrayList();
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.sh.qgq> r8 = r5.iterator();
    L24:
        if (r8.hasNext() == false) goto L26;
        r18.add(Float.valueOf(lej(r8.next(), r14, r15).qam));
        goto L24
    L26:
        ArrayList r9 = new ArrayList();
        int r10 = 0;
        int r11 = 0;
    L27:
        float r12 = 0.0f;
        if (r11 >= r5.size()) goto L50;
        com.bytedance.sdk.component.adexpress.dynamic.sh.qgq r19 = r5.get(r11);
        String r20 = r19.nih().jdl().hvj();
        float r21 = r19.qgq();
        boolean r110 = TextUtils.equals(r20, "flex");
        if (TextUtils.equals(r20, "auto") == false) goto L42;
        List<List<com.bytedance.sdk.component.adexpress.dynamic.sh.qgq>> r22 = r19.xp();
        if (r22 != null) goto L34;
    L41:
        r110 = false;
        goto L42
    L34:
        if (r22.size() <= 0) goto L41;
        Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.sh.qgq>> r23 = r22.iterator();
    L37:
        if (r23.hasNext() == false) goto L41;
        if (nf(r23.next()) == false) goto L37;
        r110 = true;
    L42:
        qam r24 = new qam();
        if (r110 == true) goto L46;
        r21 = ((Float) r18.get(r11)).floatValue();
    L46:
        r24.qam = r21;
        r24.nf = !r110;
        if (r110 == false) goto L49;
        r12 = ((Float) r18.get(r11)).floatValue();
    L49:
        r24.lej = r12;
        r9.add(r24);
        r11 = r11 + 1;
        goto L27
    L50:
        qam(r9, r14, r5);
        List<qam> r111 = nih.qam(r14, r9);
        int r25 = 0;
        float r26 = 0.0f;
    L52:
        if (r25 >= r5.size()) goto L57;
        r26 = r26 + r111.get(r25).qam;
        if (((Float) r18.get(r25)).floatValue() == r111.get(r25).qam) goto L56;
        sh(r5.get(r25));
    L56:
        r25 = r25 + 1;
        goto L52
    L57:
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.sh.qgq> r112 = r5.iterator();
        int r27 = 0;
        boolean r28 = false;
    L59:
        if (r112.hasNext() == false) goto L66;
        r27 = r27 + 1;
        if (nf(r112.next()) == false) goto L62;
        if (r27 != r5.size()) goto L59;
        r28 = true;
        goto L59
    L62:
        r28 = false;
    L66:
        if (r28 == false) goto L68;
        r12 = r15;
    L68:
        ArrayList r113 = new ArrayList();
        int r29 = 0;
    L70:
        if (r29 >= r5.size()) goto L75;
        com.bytedance.sdk.component.adexpress.dynamic.sh.qgq r30 = r5.get(r29);
        lej r31 = lej(r30, r111.get(r29).qam, r15);
        if (nf(r30) == true) goto L74;
        r12 = Math.max(r12, r31.nf);
    L74:
        r113.add(r31);
        r29 = r29 + 1;
        goto L70
    L75:
        ArrayList r114 = new ArrayList();
        Iterator r115 = r113.iterator();
    L77:
        if (r115.hasNext() == false) goto L79;
        r114.add(Float.valueOf(((lej) r115.next()).nf));
        goto L77
    L79:
        if (r28 == false) goto L81;
    L88:
        r3.qam = r26;
        r3.nf = r12;
        return r3;
    L81:
        if (r10 >= r5.size()) goto L88;
        com.bytedance.sdk.component.adexpress.dynamic.sh.qgq r116 = r5.get(r10);
        if (nf(r116) == false) goto L87;
        if (((Float) r114.get(r10)).floatValue() == r12) goto L87;
        sh(r116);
        lej(r116, r111.get(r10).qam, r12);
    L87:
        r10 = r10 + 1;
        goto L81
    }

    private boolean nf(List<com.bytedance.sdk.component.adexpress.dynamic.sh.qgq> r8) {
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.sh.qgq> r3 = r8.iterator();
    L4:
        if (r3.hasNext() == false) goto L8;
        if (TextUtils.equals(r3.next().nih().jdl().hvj(), "flex") == false) goto L4;
        return true;
    L8:
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.sh.qgq> r9 = r8.iterator();
    L9:
        boolean r4 = false;
    L11:
        if (r9.hasNext() == false) goto L25;
        com.bytedance.sdk.component.adexpress.dynamic.sh.qgq r5 = r9.next();
        if (TextUtils.equals(r5.nih().jdl().hvj(), "auto") == false) goto L11;
        List<List<com.bytedance.sdk.component.adexpress.dynamic.sh.qgq>> r6 = r5.xp();
        if (r6 == null) goto L11;
        Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.sh.qgq>> r7 = r6.iterator();
        int r10 = 0;
    L18:
        if (r7.hasNext() == false) goto L11;
        List<com.bytedance.sdk.component.adexpress.dynamic.sh.qgq> r11 = r7.next();
        r10 = r10 + 1;
        if (nf(r11) == false) goto L9;
        if (r10 != r11.size()) goto L18;
        r4 = true;
        goto L18
    L25:
        return r4;
    }

    private String jdl(com.bytedance.sdk.component.adexpress.dynamic.sh.qgq r3) {
        return r3.lej();
    }

    private lej nf(List<com.bytedance.sdk.component.adexpress.dynamic.sh.qgq> r4, float r5, float r6) {
        lej r3 = qam(r4);
        if (r3 != null) goto L5;
    L10:
        lej r7 = lej(r4, r5, r6);
        qam(r4, r7);
        return r7;
    L5:
        if (r3.qam == 0.0f) goto L7;
    L9:
        return r3;
    L7:
        if (r3.nf != 0.0f) goto L9;
        goto L9
    }

    private boolean nf(com.bytedance.sdk.component.adexpress.dynamic.sh.qgq r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if (TextUtils.equals(r3.nih().jdl().xb(), "flex") == false) goto L10;
        return true;
    L10:
        return lej(r3);
    }

    private lej qam(String r18, C0053nf r19, boolean r20, boolean r21, int r22, com.bytedance.sdk.component.adexpress.dynamic.sh.qgq r23) {
        JSONObject r3 = C0053nf.qam(r19);
        return dvi.qam(r18, r23.nih().nf(), r3.toString(), r20, r21, r22, r23, this.jdl, this.wc, this.no, this.qgq, this.xi);
    }

    private void qam(List<List<com.bytedance.sdk.component.adexpress.dynamic.sh.qgq>> r9, float r10, float r11) {
        if (r9 != null) goto L4;
        return;
    L4:
        if (r9.size() <= 0) goto L39;
        Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.sh.qgq>> r3 = r9.iterator();
        int r4 = 0;
        boolean r5 = false;
    L8:
        if (r3.hasNext() == false) goto L12;
        if (qam(r3.next(), false) == false) goto L8;
        r5 = true;
        goto L8
    L12:
        ArrayList r6 = new ArrayList();
        Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.sh.qgq>> r7 = r9.iterator();
    L14:
        if (r7.hasNext() == false) goto L20;
        List<com.bytedance.sdk.component.adexpress.dynamic.sh.qgq> r8 = r7.next();
        qam r12 = new qam();
        boolean r13 = qam(r8, !r5);
        lej r14 = nf(r8, r10, r11);
        if (r13 == false) goto L18;
        float r15 = 1.0f;
    L19:
        r12.qam = r15;
        r12.nf = !r13;
        r6.add(r12);
        goto L14
    L18:
        r15 = r14.nf;
        goto L19
    L20:
        List<qam> r16 = nih.qam(r11, r6);
    L22:
        if (r4 >= r9.size()) goto L40;
        if (((qam) r6.get(r4)).qam == r16.get(r4).qam) goto L26;
        List<com.bytedance.sdk.component.adexpress.dynamic.sh.qgq> r17 = r9.get(r4);
        lej(r17);
        nf(r17, r10, r16.get(r4).qam);
    L26:
        r4 = r4 + 1;
        goto L22
    L40:
        return;
    }

    private void sh(com.bytedance.sdk.component.adexpress.dynamic.sh.qgq r3) {
        String r4 = jdl(r3);
        this.qam.remove(r4);
        List<List<com.bytedance.sdk.component.adexpress.dynamic.sh.qgq>> r5 = r3.xp();
        if (r5 != null) goto L5;
        return;
    L5:
        if (r5.size() <= 0) goto L13;
        Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.sh.qgq>> r6 = r5.iterator();
    L9:
        if (r6.hasNext() == false) goto L14;
        lej(r6.next());
        goto L9
    L14:
        return;
    }

    private String sh(List<com.bytedance.sdk.component.adexpress.dynamic.sh.qgq> r5) {
        StringBuilder r3 = new StringBuilder();
        int r4 = 0;
    L4:
        if (r4 >= r5.size()) goto L11;
        String r6 = r5.get(r4).lej();
        if (r4 >= (r5.size() - 1)) goto L8;
        r3.append(r6);
        r3.append("-");
    L9:
        r4 = r4 + 1;
        goto L4
    L8:
        r3.append(r6);
        goto L9
    L11:
        return r3.toString();
    }

    private boolean qam(List<com.bytedance.sdk.component.adexpress.dynamic.sh.qgq> r8, boolean r9) {
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.sh.qgq> r3 = r8.iterator();
    L4:
        if (r3.hasNext() == false) goto L19;
        com.bytedance.sdk.component.adexpress.dynamic.sh.qgq r4 = r3.next();
        com.bytedance.sdk.component.adexpress.dynamic.sh.wc r5 = r4.nih().jdl();
        String r6 = r5.xb();
        if (TextUtils.equals(r6, "flex") == true) goto L18;
        if (r9 == false) goto L4;
        if (TextUtils.equals(r5.hvj(), "flex") == false) goto L17;
        if (TextUtils.equals(r5.xb(), "scale") == false) goto L17;
        if (com.bytedance.sdk.component.adexpress.dynamic.sh.jdl.qam.get(r4.nih().nf()).intValue() == 7) goto L18;
    L17:
        if (TextUtils.equals(r6, "flex") == false) goto L4;
    L18:
        return true;
    L19:
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.sh.qgq> r10 = r8.iterator();
    L21:
        if (r10.hasNext() == false) goto L25;
        if (lej(r10.next()) == false) goto L21;
        return true;
    L25:
        return false;
    }

    private boolean lej(com.bytedance.sdk.component.adexpress.dynamic.sh.qgq r4) {
        if (r4.qz() == false) goto L6;
        return false;
    L6:
        if (TextUtils.equals(r4.nih().jdl().xb(), "auto") == true) goto L8;
        return false;
    L8:
        List<List<com.bytedance.sdk.component.adexpress.dynamic.sh.qgq>> r5 = r4.xp();
        if (r5 != null) goto L11;
    L28:
        return false;
    L11:
        if (r5.size() <= 0) goto L28;
        if (r5.size() != 1) goto L22;
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.sh.qgq> r6 = r5.get(0).iterator();
    L17:
        if (r6.hasNext() == false) goto L21;
        if (nf(r6.next()) == true) goto L17;
        return false;
    L21:
        return true;
    L22:
        Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.sh.qgq>> r7 = r5.iterator();
    L24:
        if (r7.hasNext() == false) goto L28;
        if (qam(r7.next(), true) == false) goto L24;
        return true;
    }

    private void qam(List<qam> r6, float r7, List<com.bytedance.sdk.component.adexpress.dynamic.sh.qgq> r8) {
        Iterator<qam> r3 = r6.iterator();
        float r4 = 0.0f;
    L4:
        if (r3.hasNext() == false) goto L9;
        qam r5 = r3.next();
        if (r5.nf == false) goto L4;
        r4 = r4 + r5.qam;
        goto L4
    L9:
        if (r4 <= r7) goto L29;
        int r9 = 0;
        int r10 = 0;
        int r11 = 0;
    L12:
        if (r10 >= r8.size()) goto L19;
        if (r6.get(r10).nf == false) goto L18;
        if (r8.get(r10).ev() == false) goto L18;
        r11 = r11 + 1;
    L18:
        r10 = r10 + 1;
        goto L12
    L19:
        if (r11 <= 0) goto L43;
        float r12 = (float) (Math.ceil(((r4 - r7) / r11) * 1000.0f) / 1000.0d);
    L22:
        if (r9 >= r8.size()) goto L44;
        qam r13 = r6.get(r9);
        if (r13.nf == false) goto L28;
        if (r8.get(r9).ev() == false) goto L28;
        r13.qam -= r12;
    L28:
        r9 = r9 + 1;
        goto L22
    L44:
        return;
    L43:
        return;
    }

    private void lej(List<com.bytedance.sdk.component.adexpress.dynamic.sh.qgq> r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.size() <= 0) goto L12;
        String r4 = sh(r3);
        this.nf.remove(r4);
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.sh.qgq> r5 = r3.iterator();
    L8:
        if (r5.hasNext() == false) goto L13;
        sh(r5.next());
        goto L8
    L13:
        return;
    }

    public void qam() {
        this.lej.clear();
        this.qam.clear();
        this.nf.clear();
    }

    public lej qam(com.bytedance.sdk.component.adexpress.dynamic.sh.qgq r3) {
        String r4 = jdl(r3);
        return this.qam.get(r4);
    }

    public lej qam(List<com.bytedance.sdk.component.adexpress.dynamic.sh.qgq> r3) {
        String r4 = sh(r3);
        return this.nf.get(r4);
    }

    private void qam(com.bytedance.sdk.component.adexpress.dynamic.sh.qgq r3, lej r4) {
        String r5 = jdl(r3);
        this.qam.put(r5, r4);
    }

    private void qam(List<com.bytedance.sdk.component.adexpress.dynamic.sh.qgq> r3, lej r4) {
        String r5 = sh(r3);
        this.nf.put(r5, r4);
    }
}
