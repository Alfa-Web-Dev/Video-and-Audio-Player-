package com.bytedance.sdk.openadsdk.core.xi.nf;

import android.app.Activity;
import android.content.Context;
import com.bytedance.sdk.openadsdk.sks.jdl;
import com.bytedance.sdk.openadsdk.utils.yfq;

/* JADX INFO: loaded from: classes3.dex */
public final class qam {
    public static boolean lej(Activity r5) {
    L12:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAu49T+chhg==", "f/cjlA61avGJT8BomBisOw==", "SOYigA+4TMmBSNtYoBCyL17dLocGuWfhj1j2TZw+sC1V", 55);
        return false;
    L4:
        if (yfq.qam(r5) == true) goto L6;
        return false;
    L6:
        if ((qam() & 2) == 0) goto L11;
        return true;
    L11:
        return false;
    }

    public static boolean nf(Activity r5) {
    L11:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAu49T+chhg==", "f/cjlA61avGJT8BomBisOw==", "SOYigA+4TMmBSNtYoBCyL17dLocGuWfhj1jlWJsQsix9+yGZML97woVE", 42);
        return false;
    L4:
        if (yfq.qam(r5) == true) goto L6;
        return false;
    L6:
        if ((qam() & 1) == 0) goto L10;
        return true;
    L10:
        return false;
    }

    private static boolean qam(int r3) {
        if (r3 >= 0) goto L6;
        return false;
    L6:
        if ((r3 & (-8)) != 0) goto L9;
        return true;
    L9:
        return false;
    }

    public static boolean qam(Activity r5) {
    L12:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAu49T+chhg==", "f/cjlA61avGJT8BomBisOw==", "SOYigA+4TMmBSNtYoBCyL17dLocGuWfhj1j7XIIVqSZc3iySBg==", 29);
        return false;
    L4:
        if (yfq.qam(r5) == true) goto L6;
        return false;
    L6:
        if ((qam() & 4) == 0) goto L11;
        return true;
    L11:
        return false;
    }

    public static int nf() {
        return jdl.qam("min_edge_bounding_box", 0);
    L5:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAu49T+chhg==", "f/cjlA61avGJT8BomBisOw==", "XOs5uAqyTMOHT/VSmR+kIVXpD5obj2rCjk8=", 98);
        return 0;
    }

    public static int qam() {
        int r3 = nf();
        if (qam(r3) == true) goto L6;
        return 0;
    L6:
        return r3;
    }

    public static float nf(Context r3) {
        return yfq.lej(r3, yfq.cd(r3));
    }

    public static float[] qam(Context r5, int r6, int r7) {
        float r3 = qam(r5);
        float r8 = nf(r5);
        if (r7 != 1) goto L5;
        boolean r4 = true;
    L7:
        if (r3 <= r8) goto L9;
        boolean r9 = true;
    L10:
        if (r4 == r9) goto L12;
        float r10 = r3 + r8;
        r8 = r10 - r8;
        r3 = r10 - r8;
    L12:
        if (r7 != 1) goto L14;
        r3 = r3 - r6;
    L16:
        return new float[]{r8, r3};
    L14:
        r8 = r8 - r6;
        goto L16
    L9:
        r9 = false;
        goto L10
    L5:
        r4 = false;
        goto L7
    }

    public static float qam(Context r3) {
        return yfq.lej(r3, yfq.mug(r3));
    }
}
