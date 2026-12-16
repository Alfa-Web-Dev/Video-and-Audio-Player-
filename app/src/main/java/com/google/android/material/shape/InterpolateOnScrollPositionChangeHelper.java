package com.google.android.material.shape;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ScrollView;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class InterpolateOnScrollPositionChangeHelper {
    private final int[] containerLocation;
    private ScrollView containingScrollView;
    private MaterialShapeDrawable materialShapeDrawable;
    private final ViewTreeObserver.OnScrollChangedListener scrollChangedListener;
    private final int[] scrollLocation;
    private View shapedView;

    public InterpolateOnScrollPositionChangeHelper(View r3, MaterialShapeDrawable r4, ScrollView r5) {
        this.scrollLocation = new int[2];
        this.containerLocation = new int[2];
        this.scrollChangedListener = new AnonymousClass1(this);
        this.shapedView = r3;
        this.materialShapeDrawable = r4;
        this.containingScrollView = r5;
    }

    public void setContainingScrollView(ScrollView r3) {
        this.containingScrollView = r3;
    }

    public void setMaterialShapeDrawable(MaterialShapeDrawable r3) {
        this.materialShapeDrawable = r3;
    }

    public void startListeningForScrollChanges(@NonNull ViewTreeObserver r3) {
        r3.addOnScrollChangedListener(this.scrollChangedListener);
    }

    public void stopListeningForScrollChanges(@NonNull ViewTreeObserver r3) {
        r3.removeOnScrollChangedListener(this.scrollChangedListener);
    }

    public void updateInterpolationForScreenPosition() {
        ScrollView r3 = this.containingScrollView;
        if (r3 != null) goto L6;
        return;
    L6:
        if (r3.getChildCount() == 0) goto L20;
        this.containingScrollView.getLocationInWindow(this.scrollLocation);
        this.containingScrollView.getChildAt(0).getLocationInWindow(this.containerLocation);
        int r4 = (this.shapedView.getTop() - this.scrollLocation[1]) + this.containerLocation[1];
        int r5 = this.shapedView.getHeight();
        int r6 = this.containingScrollView.getHeight();
        if (r4 >= 0) goto L11;
        this.materialShapeDrawable.setInterpolation(Math.max(0.0f, Math.min(1.0f, (r4 / r5) + 1.0f)));
        this.shapedView.invalidate();
        return;
    L11:
        int r7 = r4 + r5;
        if (r7 <= r6) goto L16;
        this.materialShapeDrawable.setInterpolation(Math.max(0.0f, Math.min(1.0f, 1.0f - ((r7 - r6) / r5))));
        this.shapedView.invalidate();
        return;
    L16:
        if (this.materialShapeDrawable.getInterpolation() == 1.0f) goto L21;
        this.materialShapeDrawable.setInterpolation(1.0f);
        this.shapedView.invalidate();
        return;
    L21:
        return;
    L20:
        throw new IllegalStateException("Scroll bar must contain a child to calculate interpolation.");
    }
}
