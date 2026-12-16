package com.inmobi.media;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ProgressBar;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.vn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC3321vn {
    public static final void a(ProgressBar r3, int r4) {
        Intrinsics.h(r3, "<this>");
        r3.setProgress(r4, true);
    }

    public static final boolean b(View r3, ViewGroup r4) {
        Intrinsics.h(r3, "view");
        Intrinsics.h(r4, "parentView");
        if (r3.isAttachedToWindow() == true) goto L5;
        return false;
    L5:
        return a(r3, r4);
    }

    public static final boolean a(View r3, ViewGroup r4) {
        Intrinsics.h(r3, "view");
        Intrinsics.h(r4, "parentView");
        ViewParent r5 = r3.getParent();
    L4:
        if ((r5 instanceof View) == false) goto L13;
        if (Intrinsics.c(r5, r4) == true) goto L7;
        if ((r5 instanceof ViewGroup) == true) goto L11;
        r5 = null;
        goto L4
    L11:
        r5 = ((ViewGroup) r5).getParent();
        goto L4
    L7:
        return true;
    L13:
        return false;
    }

    public static final void a(View r3) {
        if (r3 == null) goto L12;
        ViewParent r4 = r3.getParent();
        if ((r4 instanceof ViewGroup) == false) goto L7;
        ViewGroup r5 = (ViewGroup) r4;
    L8:
        if (r5 == null) goto L11;
        r5.removeView(r3);
        return;
    L11:
        return;
    L7:
        r5 = null;
        goto L8
    }
}
