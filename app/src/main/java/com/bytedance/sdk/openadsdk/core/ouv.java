package com.bytedance.sdk.openadsdk.core;

import android.graphics.Rect;
import android.view.View;
import com.bytedance.sdk.openadsdk.utils.yfq;

/* JADX INFO: loaded from: classes3.dex */
public class ouv {
    private static int lej(View r3, int r4) {
        if (r4 == 3) goto L5;
        return 20;
    L5:
        return yfq.wc(r3.getContext().getApplicationContext()) / 2;
    }

    private static boolean nf(View r3) {
        if (r3 != null) goto L4;
        return false;
    L4:
        if (r3.isShown() == false) goto L9;
        return true;
    L9:
        return false;
    }

    private static boolean qam(View r3, int r4) {
        float r5 = qam(r3);
        if (r5 > 0.0f) goto L5;
        return false;
    L5:
        if (r5 < (r4 / 100.0f)) goto L10;
        return true;
    L10:
        return false;
    }

    private static int nf(View r3, int r4) {
        if (r4 == 3) goto L5;
        return 20;
    L5:
        return (int) (((double) yfq.sh(r3.getContext().getApplicationContext())) * 0.7d);
    }

    public static float qam(View r8) {
        if (r8 != null) goto L21;
    L20:
        return -1.0f;
    L21:
    L18:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "bec+nAG1Zc6UU/RViRKrLUk=", "XOs5owqvYMWMT/ZPiRA=", 64);
        goto L20
    L5:
        if (r8.getVisibility() != 0) goto L20;
        if (r8.getParent() == null) goto L20;
        Rect r3 = new Rect();     // Catch: Throwable -> L18
        if (r8.getGlobalVisibleRect(r3) == true) goto L12;
        return -1.0f;
    L12:
        long r4 = ((long) r3.height()) * ((long) r3.width());     // Catch: Throwable -> L18
        long r5 = r8.getHeight() * ((long) r8.getWidth());
        if (r5 > 0) goto L17;
        return -1.0f;
    L17:
        return r4 / r5;
    }

    private static int nf(View r3, int r4, int r5, boolean r6) throws Throwable {
        if (r3.getWindowVisibility() == 0) goto L7;
        return 4;
    L7:
        if (nf(r3) == true) goto L11;
        return 1;
    L11:
        if (qam(r3, r5, r6) == true) goto L15;
        return 6;
    L15:
        if (qam(r3, r4) == true) goto L18;
        return 3;
    L18:
        return 0;
    }

    private static boolean qam(View r4, int r5, boolean r6) {
        int r3 = nf(r4, r5);
        int r7 = lej(r4, r5);
        if (r5 != 1) goto L12;
        if (r6 == false) goto L12;
        if (r4.getWidth() > 0) goto L8;
    L10:
        return false;
    L8:
        if (r4.getHeight() <= 0) goto L10;
        return true;
    L12:
        if (r4.getWidth() >= r3) goto L14;
    L16:
        return false;
    L14:
        if (r4.getHeight() < r7) goto L16;
        return true;
    }

    public static boolean qam(View r3, int r4, int r5, boolean r6) {
        if (r5 != 1) goto L17;
    L4:
        if (r3 == null) goto L15;
    L13:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "bec+nAG1Zc6UU/RViRKrLUk=", "Uv0enQyr", 147);
        return false;
    L6:
        if (r3.getVisibility() != 0) goto L7;
        if ((r3 instanceof com.bytedance.sdk.openadsdk.core.xi.qz) == true) goto L15;
        if ((r3 instanceof com.bytedance.sdk.openadsdk.core.lej.sh) == true) goto L15;
        r3 = (View) r3.getParent();     // Catch: Throwable -> L13
        goto L4
    L7:
        return false;
    L15:
        if (r6 == false) goto L17;
        r4 = 0;
    L17:
        if (nf(r3, r4, r5, r6) != 0) goto L20;
        return true;
    L20:
        return false;
    }
}
