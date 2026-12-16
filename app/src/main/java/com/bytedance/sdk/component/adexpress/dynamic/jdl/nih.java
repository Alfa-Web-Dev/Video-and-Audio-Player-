package com.bytedance.sdk.component.adexpress.dynamic.jdl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class nih {
    public static float qam(float r3) {
        return (float) Math.ceil((r3 * 16.0f) / 16.0f);
    }

    public static List<nf.qam> qam(float r13, List<nf.qam> r14) {
        ArrayList r3 = new ArrayList();
        Iterator<nf.qam> r15 = r14.iterator();
    L4:
        if (r15.hasNext() == false) goto L6;
        r3.add((nf.qam) r15.next().clone());
        goto L4
    L6:
        Iterator r16 = r3.iterator();
        int r4 = 0;
        boolean r5 = true;
        int r6 = 0;
        int r7 = 0;
    L8:
        if (r16.hasNext() == false) goto L13;
        nf.qam r8 = (nf.qam) r16.next();
        if (r8.nf == true) goto L11;
        r7 = (int) (r7 + r8.qam);
        r5 = false;
        goto L8
    L11:
        r6 = (int) (r6 + r8.qam);
        goto L8
    L13:
        if (r5 == true) goto L15;
    L17:
        float r17 = r6;
        if (r13 >= r17) goto L20;
        float r9 = r13 / r17;
    L22:
        if (r13 <= r17) goto L24;
        float r18 = (r13 - r17) / r7;
    L26:
        if (r18 <= 1.0f) goto L41;
        ArrayList r10 = new ArrayList();
        Iterator r11 = r3.iterator();
        boolean r12 = false;
    L29:
        if (r11.hasNext() == false) goto L38;
        nf.qam r19 = (nf.qam) r11.next();
        if (r19.nf == true) goto L37;
        float r110 = r19.lej;
        if (r110 == 0.0f) goto L37;
        if ((r19.qam * r18) <= r110) goto L37;
        r19.qam = r110;
        r19.nf = true;
        r12 = true;
    L37:
        r10.add(r19);
        goto L29
    L38:
        if (r12 == false) goto L41;
        return qam(r13, r10);
    L41:
        Iterator r20 = r3.iterator();
        int r21 = 0;
    L43:
        if (r20.hasNext() == false) goto L49;
        nf.qam r22 = (nf.qam) r20.next();
        if (r22.nf == false) goto L47;
        r22.qam = qam(r22.qam * r9);
    L48:
        r21 = (int) (r21 + r22.qam);
        goto L43
    L47:
        r22.qam = qam(r22.qam * r18);
        goto L48
    L49:
        float r111 = r21;
        if (r111 >= r13) goto L65;
        float r112 = r13 - r111;
    L53:
        if (r4 >= r3.size()) goto L65;
        if (r112 <= 0.0f) goto L65;
        nf.qam r113 = (nf.qam) r3.get(r4);
        if (r13 < r17) goto L59;
    L60:
        if (r13 <= r17) goto L64;
        if (r113.nf == true) goto L64;
    L63:
        r113.qam += 0.0625f;
        r112 = r112 - 0.0625f;
    L64:
        r4 = (r4 + 1) % r3.size();
        goto L53
    L59:
        if (r113.nf == true) goto L63;
    L65:
        return r3;
    L24:
        r18 = 0.0f;
        goto L26
    L20:
        r9 = 1.0f;
        goto L22
    L15:
        if (r13 <= r6) goto L17;
        goto L17
    }
}
