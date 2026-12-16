package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.sa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2550sa extends ViewGroup {
    public static final int A01 = 0;
    public int A00;

    static {
        A01 = (int) (AbstractC2388px.A02 * 8.0f);
    }

    public C2550sa(C0952Hc r3) {
        super(r3);
        setMotionEventSplittingEnabled(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r9, int r10, int r11, int r12, int r13) {
        int r14 = r12 - r10;
        int r7 = getPaddingLeft();
        int childHeight = getPaddingTop();
        int childWidth = 0;
    L3:
        int width = getChildCount();
        if (childWidth >= width) goto L9;
        View child = getChildAt(childWidth);
        int i3 = child.getMeasuredWidth();
        int yPos = child.getMeasuredHeight();
        int width2 = r7 + i3;
        if (width2 <= r14) goto L8;
        r7 = getPaddingLeft();
        int width3 = this.A00;
        childHeight = childHeight + width3;
    L8:
        int xPos = r7 + i3;
        int width4 = childHeight + yPos;
        child.layout(r7, childHeight, xPos, width4);
        int width5 = A01;
        r7 = r7 + (width5 + i3);
        childWidth = childWidth + 1;
        goto L3
    }

    @Override // android.view.View
    public final void onMeasure(int r11, int r12) {
        int lines = (View.MeasureSpec.getSize(r11) - getPaddingLeft()) - getPaddingRight();
        int r3 = View.MeasureSpec.getSize(r12);
        int width = getPaddingTop();
        int r4 = r3 - width;
        int width2 = getPaddingBottom();
        int height = r4 - width2;
        int childWidth = getPaddingLeft();
        int r8 = 0;
        int childHeightMeasureSpec = View.MeasureSpec.makeMeasureSpec(height, Integer.MIN_VALUE);
        int width3 = getChildCount();
        if (width3 <= 0) goto L12;
        int r5 = 1;
    L5:
        int lineHeight = 0;
    L6:
        int width4 = getChildCount();
        if (lineHeight >= width4) goto L13;
        View r6 = getChildAt(lineHeight);
        int width5 = View.MeasureSpec.makeMeasureSpec(lines, Integer.MIN_VALUE);
        r6.measure(width5, childHeightMeasureSpec);
        int xPos = r6.getMeasuredWidth();
        int height2 = r6.getMeasuredHeight();
        int width6 = A01;
        r8 = Math.max(r8, height2 + width6);
        int width7 = childWidth + xPos;
        if (width7 <= lines) goto L11;
        r5 = r5 + 1;
        childWidth = getPaddingLeft();
    L11:
        int width8 = A01;
        childWidth = childWidth + (width8 + xPos);
        lineHeight = lineHeight + 1;
        goto L6
    L13:
        this.A00 = r8;
        int height3 = this.A00;
        int width9 = A01;
        setMeasuredDimension(lines, (height3 * r5) + width9);
        return;
    L12:
        r5 = 0;
        goto L5
    }
}
