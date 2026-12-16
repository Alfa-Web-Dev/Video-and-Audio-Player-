package com.yalantis.ucrop.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.yalantis.ucrop.R;

/* JADX INFO: loaded from: classes6.dex */
public class UCropView extends FrameLayout {
    private GestureCropImageView mGestureCropImageView;
    private final OverlayView mViewOverlay;

    public UCropView(Context r3, AttributeSet r4) {
        this(r3, r4, 0);
    }

    static /* synthetic */ OverlayView access$000(UCropView r3) {
        return r3.mViewOverlay;
    }

    static /* synthetic */ GestureCropImageView access$100(UCropView r3) {
        return r3.mGestureCropImageView;
    }

    private void setListenersToViews() {
        this.mGestureCropImageView.setCropBoundsChangeListener(new AnonymousClass1(this));
        this.mViewOverlay.setOverlayViewChangeListener(new AnonymousClass2(this));
    }

    @NonNull
    public GestureCropImageView getCropImageView() {
        return this.mGestureCropImageView;
    }

    @NonNull
    public OverlayView getOverlayView() {
        return this.mViewOverlay;
    }

    public void resetCropImageView() {
        removeView(this.mGestureCropImageView);
        this.mGestureCropImageView = new GestureCropImageView(getContext());
        setListenersToViews();
        this.mGestureCropImageView.setCropRect(getOverlayView().getCropViewRect());
        addView(this.mGestureCropImageView, 0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public UCropView(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
        LayoutInflater.from(r3).inflate(R.layout.ucrop_view, this, true);
        this.mGestureCropImageView = (GestureCropImageView) findViewById(R.id.image_view_crop);
        OverlayView r6 = (OverlayView) findViewById(R.id.view_overlay);
        this.mViewOverlay = r6;
        TypedArray r7 = r3.obtainStyledAttributes(r4, R.styleable.ucrop_UCropView);
        r6.processStyledAttributes(r7);
        this.mGestureCropImageView.processStyledAttributes(r7);
        r7.recycle();
        setListenersToViews();
    }
}
