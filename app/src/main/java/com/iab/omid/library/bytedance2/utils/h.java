package com.iab.omid.library.bytedance2.utils;

import android.view.View;

/* JADX INFO: loaded from: classes5.dex */
public final class h {
    public static String a(View r3) {
        if (r3.isAttachedToWindow() == true) goto L6;
        return "notAttached";
    L6:
        int r4 = r3.getVisibility();
        if (r4 != 8) goto L11;
        return "viewGone";
    L11:
        if (r4 != 4) goto L14;
        return "viewInvisible";
    L14:
        if (r4 == 0) goto L18;
        return "viewNotVisible";
    L18:
        if (r3.getAlpha() != 0.0f) goto L21;
        return "viewAlphaZero";
    L21:
        return null;
    }

    public static View b(View r3) {
        Object r4 = r3.getParent();
        if ((r4 instanceof View) == true) goto L5;
        return null;
    L5:
        return (View) r4;
    }

    public static float c(View r3) {
        return r3.getZ();
    }

    public static boolean d(View r3) {
        if (a(r3) != null) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean e(View r3) {
        if (r3.isAttachedToWindow() == true) goto L6;
        return false;
    L6:
        if (r3.isShown() == true) goto L8;
        return false;
    L8:
        if (r3 == null) goto L13;
        if (r3.getAlpha() == 0.0f) goto L11;
        r3 = b(r3);
        goto L8
    L11:
        return false;
    L13:
        return true;
    }
}
