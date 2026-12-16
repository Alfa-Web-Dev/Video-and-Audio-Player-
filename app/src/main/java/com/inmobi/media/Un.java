package com.inmobi.media;

import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Un {
    public static final boolean a(View r3, C3403z5 r4) {
        Intrinsics.h(r3, "adView");
        Intrinsics.h(r4, "minDimension");
        if (r3.getVisibility() == 0) goto L5;
    L18:
        return false;
    L5:
        if (r3.getParent() == null) goto L18;
        if (r3.isShown() == false) goto L18;
        if (r3.getWidth() < r4.f49732a) goto L18;
        if (r3.getHeight() < r4.f49733b) goto L18;
        int r5 = r3.getWidth();
        if ((r3.getHeight() * r5) <= 0) goto L18;
        return true;
    }

    public static final boolean a(View r5, Rect r6, int r7, C3403z5 r8) {
        Intrinsics.h(r5, "adView");
        Intrinsics.h(r6, "adViewRect");
        Intrinsics.h(r8, "minDimension");
        if (a(r5, r8) == true) goto L6;
        return false;
    L6:
        if ((((long) 100) * (((long) r6.height()) * ((long) r6.width()))) < (r7 * (r5.getHeight() * r5.getWidth()))) goto L9;
        return true;
    L9:
        return false;
    }

    public static final boolean a(View r9, Rect r10, int r11, List r12) {
        Intrinsics.h(r9, "adView");
        Intrinsics.h(r10, "adViewRect");
        Intrinsics.h(r12, "friendlyViews");
        float r13 = r11 / 100.0f;
        float r14 = r13 * (r9.getHeight() * r9.getWidth());
        View r15 = r9;
    L4:
        if ((r15.getParent() instanceof ViewGroup) == false) goto L53;
        ViewParent r3 = r15.getParent();
        Intrinsics.f(r3, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup r4 = (ViewGroup) r3;
        Iterable r16 = RangesKt.u(r4.indexOfChild(r15) + 1, r4.getChildCount());
        if ((r16 instanceof Collection) == true) goto L8;
    L10:
        Iterator r17 = r16.iterator();
    L12:
        if (r17.hasNext() == false) goto L52;
        View r5 = r4.getChildAt(((IntIterator) r17).nextInt());
        if (r5.getVisibility() != 0) goto L12;
        Intrinsics.e(r5);
        if (r12.contains(r5) == true) goto L12;
        Rect r6 = new Rect();
        r5.getGlobalVisibleRect(r6);
        Rect r7 = new Rect();
        boolean r8 = r7.setIntersect(r10, r6);
        Intrinsics.h(r10, "<this>");
        int r18 = (r10.bottom - r10.top) * (r10.right - r10.left);
        Intrinsics.h(r7, "<this>");
        int r19 = r18 - ((r7.bottom - r7.top) * (r7.right - r7.left));
        if (r8 == false) goto L12;
        if (r19 >= r14) goto L12;
        Intrinsics.h(r5, "<this>");
        if (r5.getAlpha() <= 0.3f) goto L12;
        if ((r5 instanceof ImageView) == false) goto L31;
        if (((ImageView) r5).getDrawable() == null) goto L31;
    L51:
        return false;
    L31:
        if ((r5.getBackground() instanceof ColorDrawable) == false) goto L36;
        Drawable r20 = r5.getBackground();
        Intrinsics.f(r20, "null cannot be cast to non-null type android.graphics.drawable.ColorDrawable");
        if (((ColorDrawable) r20).getColor() == 0) goto L37;
    L38:
        boolean r21 = false;
    L40:
        if ((r5.getForeground() instanceof ColorDrawable) == false) goto L45;
        Drawable r22 = r5.getForeground();
        Intrinsics.f(r22, "null cannot be cast to non-null type android.graphics.drawable.ColorDrawable");
        if (((ColorDrawable) r22).getColor() == 0) goto L46;
    L47:
        boolean r23 = false;
    L48:
        if (r21 == false) goto L51;
        if (r23 == false) goto L51;
    L46:
        r23 = true;
        goto L48
    L45:
        if (r5.getForeground() != null) goto L47;
    L37:
        r21 = true;
        goto L40
    L36:
        if (r5.getBackground() != null) goto L38;
    L52:
        r15 = r4;
        goto L4
    L8:
        if (((Collection) r16).isEmpty() == false) goto L10;
    L53:
        return true;
    }
}
