package com.mbridge.msdk.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioGroup;

/* JADX INFO: loaded from: classes5.dex */
public class FeedbackRadioGroup extends RadioGroup {
    public FeedbackRadioGroup(Context r3) {
        super(r3);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r9, int r10, int r11, int r12, int r13) {
        int r14 = getChildCount();
        int r15 = getPaddingLeft();
        int r16 = getPaddingTop();
        int r3 = 0;
        int r4 = 0;
    L3:
        if (r3 >= r14) goto L9;
        View r5 = getChildAt(r3);
        ViewGroup.MarginLayoutParams r6 = (ViewGroup.MarginLayoutParams) r5.getLayoutParams();
        if (((((r6.leftMargin + r15) + r5.getMeasuredWidth()) + r6.rightMargin) + getPaddingRight()) <= (r12 - r10)) goto L7;
        r15 = getPaddingLeft();
        r16 = r16 + r4;
        r4 = (getChildAt(r3).getMeasuredHeight() + r6.topMargin) + r6.bottomMargin;
    L8:
        int r7 = r6.leftMargin + r15;
        int r8 = r6.topMargin + r16;
        r5.layout(r7, r8, r5.getMeasuredWidth() + r7, r5.getMeasuredHeight() + r8);
        r15 = r15 + ((r6.leftMargin + r5.getMeasuredWidth()) + r6.rightMargin);
        r3 = r3 + 1;
        goto L3
    L7:
        r4 = Math.max(r4, (r5.getMeasuredHeight() + r6.topMargin) + r6.bottomMargin);
        goto L8
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int r18, int r19) {
        int r3 = View.MeasureSpec.getSize(r18);
        int r4 = View.MeasureSpec.getMode(r18);
        int r5 = View.MeasureSpec.getSize(r19);
        int r6 = View.MeasureSpec.getMode(r19);
        measureChildren(r18, r19);
        int r7 = getChildCount();
        int r8 = 0;
        int r9 = 0;
        int r10 = 0;
        int r11 = 0;
        int r12 = 0;
    L3:
        if (r8 >= r7) goto L13;
        View r13 = getChildAt(r8);
        ViewGroup.MarginLayoutParams r14 = (ViewGroup.MarginLayoutParams) r13.getLayoutParams();
        int r15 = (r13.getMeasuredWidth() + r14.leftMargin) + r14.rightMargin;
        int r16 = r11 + r15;
        if (((getPaddingLeft() + r16) + getPaddingRight()) <= r3) goto L7;
        int r17 = Math.max(r11, r10);
        r9 = r9 + r12;
        r12 = (r13.getMeasuredHeight() + r14.topMargin) + r14.bottomMargin;
        Log.v("FeedbackRadioGroup", "maxHeight:" + r9 + "---maxWidth:" + r17);
    L9:
        if (r8 != (r7 - 1)) goto L11;
        r9 = r9 + r12;
        r10 = Math.max(r15, r10);
    L12:
        r8 = r8 + 1;
        r11 = r15;
        goto L3
    L11:
        r10 = r17;
        goto L12
    L7:
        r12 = Math.max(r12, (r13.getMeasuredHeight() + r14.topMargin) + r14.bottomMargin);
        r15 = r16;
        r17 = r10;
        goto L9
    L13:
        int r20 = r10 + (getPaddingLeft() + getPaddingRight());
        int r21 = r9 + (getPaddingTop() + getPaddingBottom());
        if (r4 == 1073741824) goto L17;
        r3 = r20;
    L17:
        if (r6 == 1073741824) goto L20;
        r5 = r21;
    L20:
        setMeasuredDimension(r3, r5);
    }

    public FeedbackRadioGroup(Context r3, AttributeSet r4) {
        super(r3, r4);
    }
}
