package com.bytedance.adsdk.nf.wc;

import android.graphics.Path;
import android.graphics.PointF;
import com.bytedance.adsdk.nf.lej.nf.cd;

/* JADX INFO: loaded from: classes2.dex */
public class jdl {
    private static final PointF qam = null;

    static {
        qam = new PointF();
    }

    public static boolean lej(float r3, float r4, float r5) {
        if (r3 >= r4) goto L5;
        return false;
    L5:
        if (r3 > r5) goto L10;
        return true;
    L10:
        return false;
    }

    private static int nf(int r3, int r4) {
        int r5 = r3 / r4;
        if ((r3 ^ r4) < 0) goto L5;
        boolean r6 = true;
    L6:
        int r7 = r3 % r4;
        if (r6 == true) goto L11;
        if (r7 != 0) goto L10;
        return r5;
    L10:
        return r5 - 1;
    L11:
        return r5;
    L5:
        r6 = false;
        goto L6
    }

    public static float qam(float r3, float r4, float r5) {
        return r3 + (r5 * (r4 - r3));
    }

    public static int qam(int r3, int r4, float r5) {
        return (int) (r3 + (r5 * (r4 - r3)));
    }

    public static float nf(float r3, float r4, float r5) {
        return Math.max(r4, Math.min(r5, r3));
    }

    public static PointF qam(PointF r3, PointF r4) {
        return new PointF(r3.x + r4.x, r3.y + r4.y);
    }

    public static void qam(cd r12, Path r13) {
        r13.reset();
        PointF r3 = r12.qam();
        r13.moveTo(r3.x, r3.y);
        qam.set(r3.x, r3.y);
        int r4 = 0;
    L4:
        if (r4 >= r12.lej().size()) goto L12;
        com.bytedance.adsdk.nf.lej.qam r5 = r12.lej().get(r4);
        PointF r6 = r5.qam();
        PointF r7 = r5.nf();
        PointF r8 = r5.lej();
        PointF r9 = qam;
        if (r6.equals(r9) == true) goto L8;
    L10:
        Path r10 = r13;
        r10.cubicTo(r6.x, r6.y, r7.x, r7.y, r8.x, r8.y);
    L11:
        r9.set(r8.x, r8.y);
        r4 = r4 + 1;
        r13 = r10;
        goto L4
    L8:
        if (r7.equals(r8) == false) goto L10;
        r13.lineTo(r8.x, r8.y);
        r10 = r13;
        goto L11
    L12:
        Path r11 = r13;
        if (r12.nf() == false) goto L19;
        r11.close();
        return;
    }

    static int qam(float r3, float r4) {
        return qam((int) r3, (int) r4);
    }

    private static int qam(int r3, int r4) {
        return r3 - (r4 * nf(r3, r4));
    }

    public static int qam(int r3, int r4, int r5) {
        return Math.max(r4, Math.min(r5, r3));
    }
}
