package com.google.android.material.internal;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes4.dex */
public class BaselineLayout extends ViewGroup {
    private int baseline;

    public BaselineLayout(Context r3) {
        super(r3, null, 0);
        this.baseline = -1;
    }

    @Override // android.view.View
    public int getBaseline() {
        return this.baseline;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r7, int r8, int r9, int r10, int r11) {
        int r12 = getChildCount();
        int r13 = getPaddingLeft();
        int r14 = ((r10 - r8) - getPaddingRight()) - r13;
        int r15 = getPaddingTop();
        int r16 = 0;
    L3:
        if (r16 >= r12) goto L15;
        View r3 = getChildAt(r16);
        if (r3.getVisibility() == 8) goto L14;
        int r4 = r3.getMeasuredWidth();
        int r5 = r3.getMeasuredHeight();
        int r6 = ((r14 - r4) / 2) + r13;
        if (this.baseline != (-1)) goto L10;
    L12:
        int r17 = r15;
    L13:
        r3.layout(r6, r17, r4 + r6, r5 + r17);
        goto L14
    L10:
        if (r3.getBaseline() == (-1)) goto L12;
        r17 = (this.baseline + r15) - r3.getBaseline();
    L14:
        r16 = r16 + 1;
        goto L3
    }

    @Override // android.view.View
    protected void onMeasure(int r12, int r13) {
        int r3 = getChildCount();
        int r4 = 0;
        int r5 = 0;
        int r6 = 0;
        int r7 = 0;
        int r8 = -1;
        int r9 = -1;
    L3:
        if (r4 >= r3) goto L12;
        View r10 = getChildAt(r4);
        if (r10.getVisibility() == 8) goto L11;
        measureChild(r10, r12, r13);
        int r11 = r10.getBaseline();
        if (r11 == (-1)) goto L10;
        r8 = Math.max(r8, r11);
        r9 = Math.max(r9, r10.getMeasuredHeight() - r11);
    L10:
        r6 = Math.max(r6, r10.getMeasuredWidth());
        r5 = Math.max(r5, r10.getMeasuredHeight());
        r7 = View.combineMeasuredStates(r7, r10.getMeasuredState());
    L11:
        r4 = r4 + 1;
        goto L3
    L12:
        if (r8 == (-1)) goto L14;
        r5 = Math.max(r5, Math.max(r9, getPaddingBottom()) + r8);
        this.baseline = r8;
    L14:
        setMeasuredDimension(View.resolveSizeAndState(Math.max(r6, getSuggestedMinimumWidth()), r12, r7), View.resolveSizeAndState(Math.max(r5, getSuggestedMinimumHeight()), r13, r7 << 16));
    }

    public BaselineLayout(Context r3, AttributeSet r4) {
        super(r3, r4, 0);
        this.baseline = -1;
    }

    public BaselineLayout(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.baseline = -1;
    }
}
