package com.iab.omid.library.mmadbridge.utils;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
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

    public static Activity b(View r3) {
        Context r4 = r3.getContext();
    L4:
        if ((r4 instanceof ContextWrapper) == false) goto L10;
        if ((r4 instanceof Activity) == true) goto L8;
        r4 = ((ContextWrapper) r4).getBaseContext();
        goto L4
    L8:
        return (Activity) r4;
    L10:
        return null;
    }

    public static View c(View r3) {
        Object r4 = r3.getParent();
        if ((r4 instanceof View) == true) goto L5;
        return null;
    L5:
        return (View) r4;
    }

    public static float d(View r3) {
        return r3.getZ();
    }

    public static boolean e(View r3) {
        Activity r4 = b(r3);
        if (r4 != null) goto L5;
        return false;
    L5:
        return r4.isInPictureInPictureMode();
    }

    public static boolean f(View r3) {
        if (a(r3) != null) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean g(View r3) {
        if (r3.isAttachedToWindow() == true) goto L6;
        return false;
    L6:
        if (r3.isShown() == true) goto L8;
        return false;
    L8:
        if (r3 == null) goto L13;
        if (r3.getAlpha() == 0.0f) goto L11;
        r3 = c(r3);
        goto L8
    L11:
        return false;
    L13:
        return true;
    }
}
