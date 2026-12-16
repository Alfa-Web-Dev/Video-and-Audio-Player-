package com.yalantis.ucrop.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import com.yalantis.ucrop.util.RotationGestureDetector;

/* JADX INFO: loaded from: classes6.dex */
public class GestureCropImageView extends CropImageView {
    private static final int DOUBLE_TAP_ZOOM_DURATION = 200;
    private int mDoubleTapScaleSteps;
    private GestureDetector mGestureDetector;
    private boolean mIsRotateEnabled;
    private boolean mIsScaleEnabled;
    private float mMidPntX;
    private float mMidPntY;
    private RotationGestureDetector mRotateDetector;
    private ScaleGestureDetector mScaleDetector;

    /* JADX INFO: renamed from: com.yalantis.ucrop.view.GestureCropImageView$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private class GestureListener extends GestureDetector.SimpleOnGestureListener {
        final /* synthetic */ GestureCropImageView this$0;

        private GestureListener(GestureCropImageView r3) {
            this.this$0 = r3;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent r7) {
            GestureCropImageView r3 = this.this$0;
            r3.zoomImageToPosition(r3.getDoubleTapTargetScale(), r7.getX(), r7.getY(), 200);
            return super.onDoubleTap(r7);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent r3, MotionEvent r4, float r5, float r6) {
            this.this$0.postTranslate(-r5, -r6);
            return true;
        }

        /* synthetic */ GestureListener(GestureCropImageView r3, AnonymousClass1 r4) {
            this(r3);
        }
    }

    private class RotateListener extends RotationGestureDetector.SimpleOnRotationGestureListener {
        final /* synthetic */ GestureCropImageView this$0;

        private RotateListener(GestureCropImageView r3) {
            this.this$0 = r3;
        }

        @Override // com.yalantis.ucrop.util.RotationGestureDetector.SimpleOnRotationGestureListener, com.yalantis.ucrop.util.RotationGestureDetector.OnRotationGestureListener
        public boolean onRotation(RotationGestureDetector r4) {
            this.this$0.postRotate(r4.getAngle(), GestureCropImageView.access$300(this.this$0), GestureCropImageView.access$400(this.this$0));
            return true;
        }

        /* synthetic */ RotateListener(GestureCropImageView r3, AnonymousClass1 r4) {
            this(r3);
        }
    }

    private class ScaleListener extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        final /* synthetic */ GestureCropImageView this$0;

        private ScaleListener(GestureCropImageView r3) {
            this.this$0 = r3;
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector r4) {
            this.this$0.postScale(r4.getScaleFactor(), GestureCropImageView.access$300(this.this$0), GestureCropImageView.access$400(this.this$0));
            return true;
        }

        /* synthetic */ ScaleListener(GestureCropImageView r3, AnonymousClass1 r4) {
            this(r3);
        }
    }

    public GestureCropImageView(Context r3) {
        super(r3);
        this.mIsRotateEnabled = true;
        this.mIsScaleEnabled = true;
        this.mDoubleTapScaleSteps = 5;
    }

    static /* synthetic */ float access$300(GestureCropImageView r3) {
        return r3.mMidPntX;
    }

    static /* synthetic */ float access$400(GestureCropImageView r3) {
        return r3.mMidPntY;
    }

    private void setupGestureListeners() {
        AnonymousClass1 r3 = null;
        this.mGestureDetector = new GestureDetector(getContext(), new GestureListener(this, r3), null, true);
        this.mScaleDetector = new ScaleGestureDetector(getContext(), new ScaleListener(this, r3));
        this.mRotateDetector = new RotationGestureDetector(new RotateListener(this, r3));
    }

    public int getDoubleTapScaleSteps() {
        return this.mDoubleTapScaleSteps;
    }

    protected float getDoubleTapTargetScale() {
        return getCurrentScale() * ((float) Math.pow(getMaxScale() / getMinScale(), 1.0f / this.mDoubleTapScaleSteps));
    }

    @Override // com.yalantis.ucrop.view.TransformImageView
    protected void init() {
        super.init();
        setupGestureListeners();
    }

    public boolean isRotateEnabled() {
        return this.mIsRotateEnabled;
    }

    public boolean isScaleEnabled() {
        return this.mIsScaleEnabled;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent r5) {
        if ((r5.getAction() & 255) != 0) goto L6;
        cancelAllAnimations();
    L6:
        if (r5.getPointerCount() <= 1) goto L8;
        this.mMidPntX = (r5.getX(0) + r5.getX(1)) / 2.0f;
        this.mMidPntY = (r5.getY(0) + r5.getY(1)) / 2.0f;
    L8:
        this.mGestureDetector.onTouchEvent(r5);
        if (this.mIsScaleEnabled == false) goto L12;
        this.mScaleDetector.onTouchEvent(r5);
    L12:
        if (this.mIsRotateEnabled == false) goto L15;
        this.mRotateDetector.onTouchEvent(r5);
    L15:
        if ((r5.getAction() & 255) != 1) goto L17;
        setImageToWrapCropBounds();
    L17:
        return true;
    }

    public void setDoubleTapScaleSteps(int r3) {
        this.mDoubleTapScaleSteps = r3;
    }

    public void setRotateEnabled(boolean r3) {
        this.mIsRotateEnabled = r3;
    }

    public void setScaleEnabled(boolean r3) {
        this.mIsScaleEnabled = r3;
    }

    public GestureCropImageView(Context r3, AttributeSet r4) {
        this(r3, r4, 0);
    }

    public GestureCropImageView(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.mIsRotateEnabled = true;
        this.mIsScaleEnabled = true;
        this.mDoubleTapScaleSteps = 5;
    }
}
