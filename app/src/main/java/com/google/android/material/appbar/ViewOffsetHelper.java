package com.google.android.material.appbar;

import android.view.View;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes4.dex */
class ViewOffsetHelper {
    private boolean horizontalOffsetEnabled;
    private int layoutLeft;
    private int layoutTop;
    private int offsetLeft;
    private int offsetTop;
    private boolean verticalOffsetEnabled;
    private final View view;

    public ViewOffsetHelper(View r3) {
        this.verticalOffsetEnabled = true;
        this.horizontalOffsetEnabled = true;
        this.view = r3;
    }

    void applyOffsets() {
        View r3 = this.view;
        ViewCompat.offsetTopAndBottom(r3, this.offsetTop - (r3.getTop() - this.layoutTop));
        View r4 = this.view;
        ViewCompat.offsetLeftAndRight(r4, this.offsetLeft - (r4.getLeft() - this.layoutLeft));
    }

    public int getLayoutLeft() {
        return this.layoutLeft;
    }

    public int getLayoutTop() {
        return this.layoutTop;
    }

    public int getLeftAndRightOffset() {
        return this.offsetLeft;
    }

    public int getTopAndBottomOffset() {
        return this.offsetTop;
    }

    public boolean isHorizontalOffsetEnabled() {
        return this.horizontalOffsetEnabled;
    }

    public boolean isVerticalOffsetEnabled() {
        return this.verticalOffsetEnabled;
    }

    void onViewLayout() {
        this.layoutTop = this.view.getTop();
        this.layoutLeft = this.view.getLeft();
    }

    public void setHorizontalOffsetEnabled(boolean r3) {
        this.horizontalOffsetEnabled = r3;
    }

    public boolean setLeftAndRightOffset(int r3) {
        if (this.horizontalOffsetEnabled == true) goto L5;
        return false;
    L5:
        if (this.offsetLeft == r3) goto L10;
        this.offsetLeft = r3;
        applyOffsets();
        return true;
    L10:
        return false;
    }

    public boolean setTopAndBottomOffset(int r3) {
        if (this.verticalOffsetEnabled == true) goto L5;
        return false;
    L5:
        if (this.offsetTop == r3) goto L10;
        this.offsetTop = r3;
        applyOffsets();
        return true;
    L10:
        return false;
    }

    public void setVerticalOffsetEnabled(boolean r3) {
        this.verticalOffsetEnabled = r3;
    }
}
