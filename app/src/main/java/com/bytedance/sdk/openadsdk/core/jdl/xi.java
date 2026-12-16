package com.bytedance.sdk.openadsdk.core.jdl;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: classes3.dex */
public class xi {
    private static ViewGroup.LayoutParams nf(View r3, ViewGroup.LayoutParams r4) {
        if (r3 != null) goto L5;
        return null;
    L5:
        if (r4 != null) goto L7;
        return null;
    L7:
        ViewParent r5 = r3.getParent();
        if (r5 != null) goto L11;
        return null;
    L11:
        if ((r5 instanceof LinearLayout) == true) goto L13;
        ViewGroup.LayoutParams r6 = null;
    L18:
        if ((r5 instanceof RelativeLayout) == false) goto L24;
        if ((r4 instanceof RelativeLayout.LayoutParams) == false) goto L22;
        return null;
    L22:
        r6 = new RelativeLayout.LayoutParams(r4);
    L24:
        if ((r5 instanceof FrameLayout) == true) goto L26;
        return r6;
    L26:
        if ((r4 instanceof FrameLayout.LayoutParams) == false) goto L29;
        return null;
    L29:
        return new FrameLayout.LayoutParams(r4);
    L13:
        if ((r4 instanceof LinearLayout.LayoutParams) == false) goto L15;
        return null;
    L15:
        r6 = new LinearLayout.LayoutParams(r4);
        goto L18
    }

    public static int qam(int r3) {
        int r4 = r3 & 5;
        if ((r3 & 3) == 3) goto L9;
        if (r4 == 5) goto L9;
        return r3;
    L9:
        return r3 | 8388608;
    }

    private static void qam(ViewGroup.LayoutParams r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if ((r3 instanceof ViewGroup.MarginLayoutParams) == false) goto L8;
        ViewGroup.MarginLayoutParams r4 = (ViewGroup.MarginLayoutParams) r3;
        r4.setMarginStart(r4.leftMargin);
        r4.setMarginEnd(r4.rightMargin);
    L8:
        if ((r3 instanceof FrameLayout.LayoutParams) == false) goto L11;
        FrameLayout.LayoutParams r5 = (FrameLayout.LayoutParams) r3;
        r5.gravity = qam(r5.gravity);
    L11:
        if ((r3 instanceof LinearLayout.LayoutParams) == false) goto L14;
        LinearLayout.LayoutParams r6 = (LinearLayout.LayoutParams) r3;
        r6.gravity = qam(r6.gravity);
    L14:
        if ((r3 instanceof RelativeLayout.LayoutParams) == false) goto L34;
        RelativeLayout.LayoutParams r7 = (RelativeLayout.LayoutParams) r3;
        int[] r8 = r7.getRules();
        if (r8[9] == 0) goto L19;
        r7.addRule(20);
    L19:
        if (r8[11] == 0) goto L21;
        r7.addRule(21);
    L21:
        int r9 = r8[0];
        if (r9 == 0) goto L24;
        r7.addRule(16, r9);
    L24:
        int r10 = r8[1];
        if (r10 == 0) goto L27;
        r7.addRule(17, r10);
    L27:
        int r11 = r8[5];
        if (r11 == 0) goto L30;
        r7.addRule(18, r11);
    L30:
        int r12 = r8[7];
        if (r12 == 0) goto L35;
        r7.addRule(19, r12);
        return;
    L35:
        return;
    }

    public static ViewGroup.LayoutParams qam(View r3, ViewGroup.LayoutParams r4) {
        ViewGroup.LayoutParams r5 = nf(r3, r4);
        if (r5 == null) goto L6;
        r4 = r5;
    L6:
        qam(r4);
        return r4;
    }
}
