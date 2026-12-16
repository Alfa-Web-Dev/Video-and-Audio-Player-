package com.facebook.shimmer;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class ShimmerFrameLayout extends FrameLayout {
    private final Paint mContentPaint;
    private final ShimmerDrawable mShimmerDrawable;
    private boolean mShowShimmer;

    public ShimmerFrameLayout(Context r3) {
        super(r3);
        this.mContentPaint = new Paint();
        this.mShimmerDrawable = new ShimmerDrawable();
        this.mShowShimmer = true;
        init(r3, null);
    }

    private void init(Context r3, @Nullable AttributeSet r4) {
        setWillNotDraw(false);
        this.mShimmerDrawable.setCallback(this);
        if (r4 != null) goto L6;
        setShimmer(new Shimmer.AlphaHighlightBuilder().build());
        return;
    L6:
        TypedArray r5 = r3.obtainStyledAttributes(r4, R.styleable.ShimmerFrameLayout, 0, 0);
    L12:
        th = move-exception;
        r5.recycle();
        throw th;
    L8:
        if (r5.hasValue(R.styleable.ShimmerFrameLayout_shimmer_colored) == true) goto L10;
    L14:
        Shimmer.Builder r6 = new Shimmer.AlphaHighlightBuilder();     // Catch: Throwable -> L12
    L15:
        setShimmer(r6.consumeAttributes(r5).build());     // Catch: Throwable -> L12
        r5.recycle();
        return;
    L10:
        if (r5.getBoolean(R.styleable.ShimmerFrameLayout_shimmer_colored, false) == false) goto L14;
        r6 = new Shimmer.ColorHighlightBuilder();     // Catch: Throwable -> L12
        goto L15
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas r3) {
        super.dispatchDraw(r3);
        if (this.mShowShimmer == false) goto L6;
        this.mShimmerDrawable.draw(r3);
        return;
    }

    public void hideShimmer() {
        if (this.mShowShimmer == true) goto L5;
        return;
    L5:
        stopShimmer();
        this.mShowShimmer = false;
        invalidate();
    }

    public boolean isShimmerStarted() {
        return this.mShimmerDrawable.isShimmerStarted();
    }

    public boolean isShimmerVisible() {
        return this.mShowShimmer;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mShimmerDrawable.maybeStartShimmer();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        stopShimmer();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean r3, int r4, int r5, int r6, int r7) {
        super.onLayout(r3, r4, r5, r6, r7);
        int r8 = getWidth();
        int r9 = getHeight();
        this.mShimmerDrawable.setBounds(0, 0, r8, r9);
    }

    public ShimmerFrameLayout setShimmer(@Nullable Shimmer r3) {
        this.mShimmerDrawable.setShimmer(r3);
        if (r3 != null) goto L5;
    L8:
        setLayerType(0, null);
        return this;
    L5:
        if (r3.clipToChildren == false) goto L8;
        setLayerType(2, this.mContentPaint);
        return this;
    }

    public void showShimmer(boolean r3) {
        if (this.mShowShimmer == true) goto L10;
        this.mShowShimmer = true;
        if (r3 == false) goto L9;
        startShimmer();
        return;
    L9:
        return;
    }

    public void startShimmer() {
        this.mShimmerDrawable.startShimmer();
    }

    public void stopShimmer() {
        this.mShimmerDrawable.stopShimmer();
    }

    @Override // android.view.View
    protected boolean verifyDrawable(@NonNull Drawable r3) {
        if (super.verifyDrawable(r3) == false) goto L5;
        return true;
    L5:
        if (r3 == this.mShimmerDrawable) goto L11;
        return false;
    L11:
        return true;
    }

    public ShimmerFrameLayout(Context r3, AttributeSet r4) {
        super(r3, r4);
        this.mContentPaint = new Paint();
        this.mShimmerDrawable = new ShimmerDrawable();
        this.mShowShimmer = true;
        init(r3, r4);
    }

    public ShimmerFrameLayout(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.mContentPaint = new Paint();
        this.mShimmerDrawable = new ShimmerDrawable();
        this.mShowShimmer = true;
        init(r3, r4);
    }

    @TargetApi(21)
    public ShimmerFrameLayout(Context r3, AttributeSet r4, int r5, int r6) {
        super(r3, r4, r5, r6);
        this.mContentPaint = new Paint();
        this.mShimmerDrawable = new ShimmerDrawable();
        this.mShowShimmer = true;
        init(r3, r4);
    }
}
