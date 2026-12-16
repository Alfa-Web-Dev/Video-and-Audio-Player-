package com.bytedance.sdk.openadsdk.lej;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.utils.yfq;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class qgq extends ViewGroup implements nih.lej {
    private final nih qam;

    public qgq(Context r3, nih r4) {
        super(r3);
        this.qam = r4;
        r4.qam(this);
    }

    private View nf(FilterWord r5) {
        TextView r3 = new TextView(getContext());
        r3.setTag(r5);
        ViewGroup.MarginLayoutParams r4 = new ViewGroup.MarginLayoutParams(-2, -2);
        int r6 = yfq.nf(getContext(), 8.0f);
        r4.leftMargin = r6;
        r4.bottomMargin = r6;
        r3.setTextColor(qam());
        r3.setText(r5.getName());
        r3.setPadding(r6, r6, r6, r6);
        r3.setBackground(nf());
        r3.setSelected(false);
        r3.setOnClickListener(new AnonymousClass1(this));
        r3.setSelected(false);
        r3.setLayoutParams(r4);
        return r3;
    }

    static /* synthetic */ nih qam(qgq r3) {
        return r3.qam;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet r3) {
        return new ViewGroup.MarginLayoutParams(getContext(), r3);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r8, int r9, int r10, int r11, int r12) {
        int r13 = getChildCount();
        int r14 = r11 - r9;
        int r15 = 0;
        int r16 = 0;
        int r3 = 0;
    L3:
        if (r15 >= r13) goto L13;
        View r4 = getChildAt(r15);
        ViewGroup.MarginLayoutParams r5 = (ViewGroup.MarginLayoutParams) r4.getLayoutParams();
        int r6 = r4.getMeasuredWidth();
        int r7 = r4.getMeasuredHeight();
        if (r15 == 0) goto L7;
        int r17 = r5.leftMargin;
    L9:
        if (((r6 + r17) + r16) >= r14) goto L11;
        int r18 = r16 + r17;
    L12:
        r4.layout(r18, r5.topMargin + r3, r18 + r6, r7 + r3);
        r16 = r18 + (r6 + r5.rightMargin);
        r15 = r15 + 1;
        goto L3
    L11:
        r3 = r3 + (r5.bottomMargin + r7);
        r18 = 0;
        goto L12
    L7:
        r17 = 0;
        goto L9
    }

    @Override // android.view.View
    protected void onMeasure(int r11, int r12) {
        View.MeasureSpec.getMode(r11);
        View.MeasureSpec.getMode(r12);
        int r3 = View.MeasureSpec.getSize(r11);
        View.MeasureSpec.getSize(r12);
        int r4 = 0;
        int r5 = 0;
        int r6 = 0;
    L4:
        if (r4 >= getChildCount()) goto L16;
        View r7 = getChildAt(r4);
        ViewGroup.MarginLayoutParams r8 = (ViewGroup.MarginLayoutParams) r7.getLayoutParams();
        measureChild(r7, r11, r12);
        int r9 = r7.getMeasuredWidth();
        int r10 = r7.getMeasuredHeight();
        if (r4 == 0) goto L8;
        int r13 = r8.leftMargin;
    L10:
        if (((r9 + r13) + r6) >= r3) goto L12;
        int r14 = r6 + r13;
    L13:
        if (r14 != 0) goto L15;
        r5 = r5 + ((r10 + r8.topMargin) + r8.bottomMargin);
    L15:
        r6 = r14 + (r9 + r8.rightMargin);
        r4 = r4 + 1;
        goto L4
    L12:
        r14 = 0;
        goto L13
    L8:
        r13 = 0;
        goto L10
    L16:
        setMeasuredDimension(r3, r5);
    }

    public void qam(List<FilterWord> r3) {
        if (r3 == null) goto L11;
        int r4 = 0;
    L6:
        if (r4 >= r3.size()) goto L15;
        FilterWord r5 = r3.get(r4);
        if (r5 == null) goto L10;
        addView(nf(r5));
    L10:
        r4 = r4 + 1;
        goto L6
    L15:
        return;
    }

    private ColorStateList qam() {
        return new ColorStateList(new int[][]{new int[]{R.attr.state_selected}, new int[0]}, new int[]{Color.rgb(255, 44, 85), ViewCompat.MEASURED_STATE_MASK});
    }

    @Override // com.bytedance.sdk.openadsdk.lej.nih.lej
    public void qam(FilterWord r5) {
        if (r5 == null) goto L14;
        int r3 = 0;
    L6:
        if (r3 >= getChildCount()) goto L19;
        View r4 = getChildAt(r3);
        if (r4 == null) goto L13;
        if (nih.qam.equals(r5) == false) goto L12;
        r4.setSelected(false);
        goto L13
    L12:
        r4.setSelected(r5.equals(r4.getTag()));
    L13:
        r3 = r3 + 1;
        goto L6
    L19:
        return;
    }

    private Drawable nf() {
        GradientDrawable r3 = new GradientDrawable();
        float r4 = yfq.nf(getContext(), 5.0f);
        r3.setCornerRadius(r4);
        r3.setColor(Color.parseColor("#0D000000"));
        GradientDrawable r5 = new GradientDrawable();
        r5.setStroke(yfq.nf(getContext(), 1.0f), Color.parseColor("#FE2C55"));
        r5.setCornerRadius(r4);
        r5.setColor(Color.parseColor("#12FE2C55"));
        StateListDrawable r6 = new StateListDrawable();
        r6.addState(new int[]{R.attr.state_selected}, r5);
        r6.addState(new int[0], r3);
        return r6;
    }
}
