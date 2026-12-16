package com.google.android.material.sidesheet;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: loaded from: classes4.dex */
abstract class SheetDelegate {
    SheetDelegate() {
    }

    abstract int calculateInnerMargin(@NonNull ViewGroup.MarginLayoutParams r3);

    abstract float calculateSlideOffset(int r3);

    abstract int getCoplanarSiblingAdjacentMargin(@NonNull ViewGroup.MarginLayoutParams r3);

    abstract int getExpandedOffset();

    abstract int getHiddenOffset();

    abstract int getMaxViewPositionHorizontal();

    abstract int getMinViewPositionHorizontal();

    abstract <V extends View> int getOuterEdge(@NonNull V r3);

    abstract int getParentInnerEdge(@NonNull CoordinatorLayout r3);

    abstract int getSheetEdge();

    abstract boolean isExpandingOutwards(float r3);

    abstract boolean isReleasedCloseToInnerEdge(@NonNull View r3);

    abstract boolean isSwipeSignificant(float r3, float r4);

    abstract boolean shouldHide(@NonNull View r3, float r4);

    abstract void updateCoplanarSiblingAdjacentMargin(@NonNull ViewGroup.MarginLayoutParams r3, int r4);

    abstract void updateCoplanarSiblingLayoutParams(@NonNull ViewGroup.MarginLayoutParams r3, int r4, int r5);
}
