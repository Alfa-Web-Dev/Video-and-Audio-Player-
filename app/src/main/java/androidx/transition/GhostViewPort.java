package androidx.transition;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ViewConstructor"})
class GhostViewPort extends ViewGroup implements GhostView {

    @Nullable
    private Matrix mMatrix;
    private final ViewTreeObserver.OnPreDrawListener mOnPreDrawListener;
    int mReferences;
    ViewGroup mStartParent;
    View mStartView;
    final View mView;

    GhostViewPort(View r3) {
        super(r3.getContext());
        this.mOnPreDrawListener = new AnonymousClass1(this);
        this.mView = r3;
        setWillNotDraw(false);
        setClipChildren(false);
        setLayerType(2, null);
    }

    static GhostViewPort addGhost(View r4, ViewGroup r5, Matrix r6) {
        if ((r4.getParent() instanceof ViewGroup) == false) goto L23;
        GhostViewHolder r3 = GhostViewHolder.getHolder(r5);
        GhostViewPort r7 = getGhostView(r4);
        if (r7 == null) goto L9;
        GhostViewHolder r8 = (GhostViewHolder) r7.getParent();
        if (r8 == r3) goto L9;
        int r9 = r7.mReferences;
        r8.removeView(r7);
        r7 = null;
    L10:
        if (r7 != null) goto L18;
        if (r6 != null) goto L13;
        r6 = new Matrix();
        calculateMatrix(r4, r5, r6);
    L13:
        r7 = new GhostViewPort(r4);
        r7.setMatrix(r6);
        if (r3 != null) goto L16;
        r3 = new GhostViewHolder(r5);
    L17:
        copySize(r5, r3);
        copySize(r5, r7);
        r3.addGhostView(r7);
        r7.mReferences = r9;
    L20:
        r7.mReferences++;
        return r7;
    L16:
        r3.popToOverlayTop();
        goto L17
    L18:
        if (r6 == null) goto L20;
        r7.setMatrix(r6);
    L9:
        r9 = 0;
        goto L10
    L23:
        throw new IllegalArgumentException("Ghosted views must be parented by a ViewGroup");
    }

    static void calculateMatrix(View r3, ViewGroup r4, Matrix r5) {
        ViewGroup r6 = (ViewGroup) r3.getParent();
        r5.reset();
        ViewUtils.transformMatrixToGlobal(r6, r5);
        r5.preTranslate(-r6.getScrollX(), -r6.getScrollY());
        ViewUtils.transformMatrixToLocal(r4, r5);
    }

    static void copySize(View r4, View r5) {
        ViewUtils.setLeftTopRightBottom(r5, r5.getLeft(), r5.getTop(), r5.getLeft() + r4.getWidth(), r5.getTop() + r4.getHeight());
    }

    static GhostViewPort getGhostView(View r3) {
        return (GhostViewPort) r3.getTag(R.id.ghost_view);
    }

    static void removeGhost(View r3) {
        GhostViewPort r4 = getGhostView(r3);
        if (r4 == null) goto L8;
        int r5 = r4.mReferences - 1;
        r4.mReferences = r5;
        if (r5 > 0) goto L9;
        ((GhostViewHolder) r4.getParent()).removeView(r4);
        return;
    L9:
        return;
    }

    static void setGhostView(@NonNull View r3, @Nullable GhostViewPort r4) {
        r3.setTag(R.id.ghost_view, r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        setGhostView(this.mView, this);
        this.mView.getViewTreeObserver().addOnPreDrawListener(this.mOnPreDrawListener);
        ViewUtils.setTransitionVisibility(this.mView, 4);
        if (this.mView.getParent() == null) goto L6;
        ((View) this.mView.getParent()).invalidate();
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.mView.getViewTreeObserver().removeOnPreDrawListener(this.mOnPreDrawListener);
        ViewUtils.setTransitionVisibility(this.mView, 0);
        setGhostView(this.mView, null);
        if (this.mView.getParent() == null) goto L5;
        ((View) this.mView.getParent()).invalidate();
    L5:
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(@NonNull Canvas r5) {
        CanvasUtils.enableZ(r5, true);
        r5.setMatrix(this.mMatrix);
        ViewUtils.setTransitionVisibility(this.mView, 0);
        this.mView.invalidate();
        ViewUtils.setTransitionVisibility(this.mView, 4);
        drawChild(r5, this.mView, getDrawingTime());
        CanvasUtils.enableZ(r5, false);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r3, int r4, int r5, int r6, int r7) {
    }

    @Override // androidx.transition.GhostView
    public void reserveEndViewTransition(ViewGroup r3, View r4) {
        this.mStartParent = r3;
        this.mStartView = r4;
    }

    void setMatrix(@NonNull Matrix r3) {
        this.mMatrix = r3;
    }

    @Override // android.view.View, androidx.transition.GhostView
    public void setVisibility(int r3) {
        super.setVisibility(r3);
        if (getGhostView(this.mView) != this) goto L9;
        if (r3 != 0) goto L6;
        int r4 = 4;
    L7:
        ViewUtils.setTransitionVisibility(this.mView, r4);
        return;
    L6:
        r4 = 0;
        goto L7
    }
}
