package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: loaded from: classes4.dex */
class ViewOffsetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {
    private int tempLeftRightOffset;
    private int tempTopBottomOffset;
    private ViewOffsetHelper viewOffsetHelper;

    public ViewOffsetBehavior() {
        this.tempTopBottomOffset = 0;
        this.tempLeftRightOffset = 0;
    }

    public int getLeftAndRightOffset() {
        ViewOffsetHelper r3 = this.viewOffsetHelper;
        if (r3 != null) goto L5;
        return 0;
    L5:
        return r3.getLeftAndRightOffset();
    }

    public int getTopAndBottomOffset() {
        ViewOffsetHelper r3 = this.viewOffsetHelper;
        if (r3 != null) goto L5;
        return 0;
    L5:
        return r3.getTopAndBottomOffset();
    }

    public boolean isHorizontalOffsetEnabled() {
        ViewOffsetHelper r3 = this.viewOffsetHelper;
        if (r3 != null) goto L5;
        return false;
    L5:
        if (r3.isHorizontalOffsetEnabled() == false) goto L10;
        return true;
    L10:
        return false;
    }

    public boolean isVerticalOffsetEnabled() {
        ViewOffsetHelper r3 = this.viewOffsetHelper;
        if (r3 != null) goto L5;
        return false;
    L5:
        if (r3.isVerticalOffsetEnabled() == false) goto L10;
        return true;
    L10:
        return false;
    }

    protected void layoutChild(@NonNull CoordinatorLayout r3, @NonNull V r4, int r5) {
        r3.onLayoutChild(r4, r5);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onLayoutChild(@NonNull CoordinatorLayout r3, @NonNull V r4, int r5) {
        layoutChild(r3, r4, r5);
        if (this.viewOffsetHelper != null) goto L5;
        this.viewOffsetHelper = new ViewOffsetHelper(r4);
    L5:
        this.viewOffsetHelper.onViewLayout();
        this.viewOffsetHelper.applyOffsets();
        int r6 = this.tempTopBottomOffset;
        if (r6 == 0) goto L8;
        this.viewOffsetHelper.setTopAndBottomOffset(r6);
        this.tempTopBottomOffset = 0;
    L8:
        int r7 = this.tempLeftRightOffset;
        if (r7 == 0) goto L13;
        this.viewOffsetHelper.setLeftAndRightOffset(r7);
        this.tempLeftRightOffset = 0;
        return true;
    L13:
        return true;
    }

    public void setHorizontalOffsetEnabled(boolean r3) {
        ViewOffsetHelper r4 = this.viewOffsetHelper;
        if (r4 == null) goto L6;
        r4.setHorizontalOffsetEnabled(r3);
        return;
    }

    public boolean setLeftAndRightOffset(int r3) {
        ViewOffsetHelper r4 = this.viewOffsetHelper;
        if (r4 != null) goto L5;
        this.tempLeftRightOffset = r3;
        return false;
    L5:
        return r4.setLeftAndRightOffset(r3);
    }

    public boolean setTopAndBottomOffset(int r3) {
        ViewOffsetHelper r4 = this.viewOffsetHelper;
        if (r4 != null) goto L5;
        this.tempTopBottomOffset = r3;
        return false;
    L5:
        return r4.setTopAndBottomOffset(r3);
    }

    public void setVerticalOffsetEnabled(boolean r3) {
        ViewOffsetHelper r4 = this.viewOffsetHelper;
        if (r4 == null) goto L6;
        r4.setVerticalOffsetEnabled(r3);
        return;
    }

    public ViewOffsetBehavior(Context r3, AttributeSet r4) {
        super(r3, r4);
        this.tempTopBottomOffset = 0;
        this.tempLeftRightOffset = 0;
    }
}
