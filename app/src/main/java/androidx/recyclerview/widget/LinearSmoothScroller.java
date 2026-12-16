package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* JADX INFO: loaded from: classes2.dex */
public class LinearSmoothScroller extends RecyclerView.SmoothScroller {
    private static final boolean DEBUG = false;
    private static final float MILLISECONDS_PER_INCH = 25.0f;
    public static final int SNAP_TO_ANY = 0;
    public static final int SNAP_TO_END = 1;
    public static final int SNAP_TO_START = -1;
    private static final float TARGET_SEEK_EXTRA_SCROLL_RATIO = 1.2f;
    private static final int TARGET_SEEK_SCROLL_DISTANCE_PX = 10000;
    protected final DecelerateInterpolator mDecelerateInterpolator;
    private final DisplayMetrics mDisplayMetrics;
    private boolean mHasCalculatedMillisPerPixel;
    protected int mInterimTargetDx;
    protected int mInterimTargetDy;
    protected final LinearInterpolator mLinearInterpolator;
    private float mMillisPerPixel;
    protected PointF mTargetVector;

    public LinearSmoothScroller(Context r3) {
        this.mLinearInterpolator = new LinearInterpolator();
        this.mDecelerateInterpolator = new DecelerateInterpolator();
        this.mHasCalculatedMillisPerPixel = false;
        this.mInterimTargetDx = 0;
        this.mInterimTargetDy = 0;
        this.mDisplayMetrics = r3.getResources().getDisplayMetrics();
    }

    private int clampApplyScroll(int r3, int r4) {
        int r5 = r3 - r4;
        if ((r3 * r5) > 0) goto L6;
        return 0;
    L6:
        return r5;
    }

    private float getSpeedPerPixel() {
        if (this.mHasCalculatedMillisPerPixel == true) goto L6;
        this.mMillisPerPixel = calculateSpeedPerPixel(this.mDisplayMetrics);
        this.mHasCalculatedMillisPerPixel = true;
    L6:
        return this.mMillisPerPixel;
    }

    public int calculateDtToFit(int r3, int r4, int r5, int r6, int r7) {
        if (r7 == (-1)) goto L20;
        if (r7 != 0) goto L6;
        int r8 = r5 - r3;
        if (r8 <= 0) goto L14;
        return r8;
    L14:
        int r9 = r6 - r4;
        if (r9 >= 0) goto L17;
        return r9;
    L17:
        return 0;
    L6:
        if (r7 != 1) goto L10;
        return r6 - r4;
    L10:
        throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
    L20:
        return r5 - r3;
    }

    public int calculateDxToMakeVisible(View r11, int r12) {
        RecyclerView.LayoutManager r3 = getLayoutManager();
        if (r3 != null) goto L5;
        return 0;
    L5:
        if (r3.canScrollHorizontally() == false) goto L11;
        RecyclerView.LayoutParams r4 = (RecyclerView.LayoutParams) r11.getLayoutParams();
        return calculateDtToFit(r3.getDecoratedLeft(r11) - ((ViewGroup.MarginLayoutParams) r4).leftMargin, r3.getDecoratedRight(r11) + ((ViewGroup.MarginLayoutParams) r4).rightMargin, r3.getPaddingLeft(), r3.getWidth() - r3.getPaddingRight(), r12);
    L11:
        return 0;
    }

    public int calculateDyToMakeVisible(View r11, int r12) {
        RecyclerView.LayoutManager r3 = getLayoutManager();
        if (r3 != null) goto L5;
        return 0;
    L5:
        if (r3.canScrollVertically() == false) goto L11;
        RecyclerView.LayoutParams r4 = (RecyclerView.LayoutParams) r11.getLayoutParams();
        return calculateDtToFit(r3.getDecoratedTop(r11) - ((ViewGroup.MarginLayoutParams) r4).topMargin, r3.getDecoratedBottom(r11) + ((ViewGroup.MarginLayoutParams) r4).bottomMargin, r3.getPaddingTop(), r3.getHeight() - r3.getPaddingBottom(), r12);
    L11:
        return 0;
    }

    protected float calculateSpeedPerPixel(DisplayMetrics r3) {
        return MILLISECONDS_PER_INCH / r3.densityDpi;
    }

    protected int calculateTimeForDeceleration(int r5) {
        return (int) Math.ceil(((double) calculateTimeForScrolling(r5)) / 0.3356d);
    }

    protected int calculateTimeForScrolling(int r3) {
        return (int) Math.ceil(Math.abs(r3) * getSpeedPerPixel());
    }

    protected int getHorizontalSnapPreference() {
        PointF r3 = this.mTargetVector;
        if (r3 == null) goto L13;
        float r4 = r3.x;
        if (r4 != 0.0f) goto L8;
        return 0;
    L8:
        if (r4 <= 0.0f) goto L11;
        return 1;
    L11:
        return -1;
    L13:
        return 0;
    }

    protected int getVerticalSnapPreference() {
        PointF r3 = this.mTargetVector;
        if (r3 == null) goto L13;
        float r4 = r3.y;
        if (r4 != 0.0f) goto L8;
        return 0;
    L8:
        if (r4 <= 0.0f) goto L11;
        return 1;
    L11:
        return -1;
    L13:
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
    protected void onSeekTargetStep(int r3, int r4, RecyclerView.State r5, RecyclerView.SmoothScroller.Action r6) {
        if (getChildCount() != 0) goto L6;
        stop();
        return;
    L6:
        this.mInterimTargetDx = clampApplyScroll(this.mInterimTargetDx, r3);
        int r7 = clampApplyScroll(this.mInterimTargetDy, r4);
        this.mInterimTargetDy = r7;
        if (this.mInterimTargetDx != 0) goto L11;
        if (r7 != 0) goto L12;
        updateActionForInterimTarget(r6);
        return;
    L12:
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
    protected void onStart() {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
    protected void onStop() {
        this.mInterimTargetDy = 0;
        this.mInterimTargetDx = 0;
        this.mTargetVector = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
    protected void onTargetFound(View r3, RecyclerView.State r4, RecyclerView.SmoothScroller.Action r5) {
        int r6 = calculateDxToMakeVisible(r3, getHorizontalSnapPreference());
        int r7 = calculateDyToMakeVisible(r3, getVerticalSnapPreference());
        int r8 = calculateTimeForDeceleration((int) Math.sqrt((r6 * r6) + (r7 * r7)));
        if (r8 <= 0) goto L6;
        r5.update(-r6, -r7, r8, this.mDecelerateInterpolator);
        return;
    }

    protected void updateActionForInterimTarget(RecyclerView.SmoothScroller.Action r5) {
        PointF r3 = computeScrollVectorForPosition(getTargetPosition());
        if (r3 != null) goto L5;
    L11:
        r5.jumpTo(getTargetPosition());
        stop();
        return;
    L5:
        if (r3.x == 0.0f) goto L7;
    L9:
        normalize(r3);
        this.mTargetVector = r3;
        this.mInterimTargetDx = (int) (r3.x * 10000.0f);
        this.mInterimTargetDy = (int) (r3.y * 10000.0f);
        r5.update((int) (this.mInterimTargetDx * TARGET_SEEK_EXTRA_SCROLL_RATIO), (int) (this.mInterimTargetDy * TARGET_SEEK_EXTRA_SCROLL_RATIO), (int) (calculateTimeForScrolling(10000) * TARGET_SEEK_EXTRA_SCROLL_RATIO), this.mLinearInterpolator);
        return;
    L7:
        if (r3.y != 0.0f) goto L9;
        goto L9
    }
}
