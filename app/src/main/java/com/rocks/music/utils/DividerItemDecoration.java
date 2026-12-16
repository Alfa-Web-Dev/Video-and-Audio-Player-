package com.rocks.music.utils;

import android.R;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes6.dex */
public class DividerItemDecoration extends RecyclerView.ItemDecoration {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f69172b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Drawable f69173a;

    static {
        f69172b = new int[]{R.attr.listDivider};
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDraw(Canvas r7, RecyclerView r8, RecyclerView.State r9) {
        int r10 = r8.getPaddingLeft();
        int r3 = r8.getWidth() - r8.getPaddingRight();
        int r4 = r8.getChildCount();
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L5;
        View r6 = r8.getChildAt(r5);
        RecyclerView.LayoutParams r11 = (RecyclerView.LayoutParams) r6.getLayoutParams();
        int r12 = r6.getBottom() + ((ViewGroup.MarginLayoutParams) r11).bottomMargin;
        int r13 = this.f69173a.getIntrinsicHeight() + r12;
        this.f69173a.setBounds(r10, r12, r3, r13);
        this.f69173a.draw(r7);
        r5 = r5 + 1;
        goto L3
    }
}
