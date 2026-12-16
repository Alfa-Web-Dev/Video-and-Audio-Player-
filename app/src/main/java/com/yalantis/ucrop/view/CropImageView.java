package com.yalantis.ucrop.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.util.AttributeSet;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yalantis.ucrop.R;
import com.yalantis.ucrop.callback.BitmapCropCallback;
import com.yalantis.ucrop.callback.CropBoundsChangeListener;
import com.yalantis.ucrop.model.CropParameters;
import com.yalantis.ucrop.model.ImageState;
import com.yalantis.ucrop.task.BitmapCropTask;
import com.yalantis.ucrop.util.CubicEasing;
import com.yalantis.ucrop.util.RectUtils;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public class CropImageView extends TransformImageView {
    public static final float DEFAULT_ASPECT_RATIO = 0.0f;
    public static final int DEFAULT_IMAGE_TO_CROP_BOUNDS_ANIM_DURATION = 500;
    public static final int DEFAULT_MAX_BITMAP_SIZE = 0;
    public static final float DEFAULT_MAX_SCALE_MULTIPLIER = 10.0f;
    public static final float SOURCE_IMAGE_ASPECT_RATIO = 0.0f;
    private CropBoundsChangeListener mCropBoundsChangeListener;
    private final RectF mCropRect;
    private long mImageToWrapCropBoundsAnimDuration;
    private int mMaxResultImageSizeX;
    private int mMaxResultImageSizeY;
    private float mMaxScale;
    private float mMaxScaleMultiplier;
    private float mMinScale;
    private float mTargetAspectRatio;
    private final Matrix mTempMatrix;
    private Runnable mWrapCropBoundsRunnable;
    private Runnable mZoomImageToPositionRunnable;

    private static class WrapCropBoundsRunnable implements Runnable {
        private final float mCenterDiffX;
        private final float mCenterDiffY;
        private final WeakReference<CropImageView> mCropImageView;
        private final float mDeltaScale;
        private final long mDurationMs;
        private final float mOldScale;
        private final float mOldX;
        private final float mOldY;
        private final long mStartTime;
        private final boolean mWillBeImageInBoundsAfterTranslate;

        public WrapCropBoundsRunnable(CropImageView r3, long r4, float r5, float r6, float r7, float r8, float r9, float r10, boolean r11) {
            this.mCropImageView = new WeakReference(r3);
            this.mDurationMs = r4;
            this.mStartTime = System.currentTimeMillis();
            this.mOldX = r5;
            this.mOldY = r6;
            this.mCenterDiffX = r7;
            this.mCenterDiffY = r8;
            this.mOldScale = r9;
            this.mDeltaScale = r10;
            this.mWillBeImageInBoundsAfterTranslate = r11;
        }

        @Override // java.lang.Runnable
        public void run() {
            CropImageView r3 = this.mCropImageView.get();
            if (r3 == null) goto L16;
            float r4 = Math.min(this.mDurationMs, System.currentTimeMillis() - this.mStartTime);
            float r5 = CubicEasing.easeOut(r4, 0.0f, this.mCenterDiffX, this.mDurationMs);
            float r6 = CubicEasing.easeOut(r4, 0.0f, this.mCenterDiffY, this.mDurationMs);
            float r7 = CubicEasing.easeInOut(r4, 0.0f, this.mDeltaScale, this.mDurationMs);
            if (r4 >= this.mDurationMs) goto L14;
            float[] r8 = r3.mCurrentImageCenter;
            r3.postTranslate(r5 - (r8[0] - this.mOldX), r6 - (r8[1] - this.mOldY));
            if (this.mWillBeImageInBoundsAfterTranslate == true) goto L11;
            r3.zoomInImage(this.mOldScale + r7, CropImageView.access$000(r3).centerX(), CropImageView.access$000(r3).centerY());
        L11:
            if (r3.isImageWrapCropBounds() == true) goto L15;
            r3.post(this);
            return;
        L15:
            return;
        L14:
            return;
        }
    }

    private static class ZoomImageToPosition implements Runnable {
        private final WeakReference<CropImageView> mCropImageView;
        private final float mDeltaScale;
        private final float mDestX;
        private final float mDestY;
        private final long mDurationMs;
        private final float mOldScale;
        private final long mStartTime;

        public ZoomImageToPosition(CropImageView r3, long r4, float r6, float r7, float r8, float r9) {
            this.mCropImageView = new WeakReference(r3);
            this.mStartTime = System.currentTimeMillis();
            this.mDurationMs = r4;
            this.mOldScale = r6;
            this.mDeltaScale = r7;
            this.mDestX = r8;
            this.mDestY = r9;
        }

        @Override // java.lang.Runnable
        public void run() {
            CropImageView r3 = this.mCropImageView.get();
            if (r3 != null) goto L5;
            return;
        L5:
            float r4 = Math.min(this.mDurationMs, System.currentTimeMillis() - this.mStartTime);
            float r5 = CubicEasing.easeInOut(r4, 0.0f, this.mDeltaScale, this.mDurationMs);
            if (r4 >= this.mDurationMs) goto L9;
            r3.zoomInImage(this.mOldScale + r5, this.mDestX, this.mDestY);
            r3.post(this);
            return;
        L9:
            r3.setImageToWrapCropBounds();
        }
    }

    public CropImageView(Context r3) {
        this(r3, null);
    }

    static /* synthetic */ RectF access$000(CropImageView r3) {
        return r3.mCropRect;
    }

    private float[] calculateImageIndents() {
        this.mTempMatrix.reset();
        this.mTempMatrix.setRotate(-getCurrentAngle());
        float[] r3 = this.mCurrentImageCorners;
        float[] r4 = Arrays.copyOf(r3, r3.length);
        float[] r5 = RectUtils.getCornersFromRect(this.mCropRect);
        this.mTempMatrix.mapPoints(r4);
        this.mTempMatrix.mapPoints(r5);
        RectF r6 = RectUtils.trapToRect(r4);
        RectF r7 = RectUtils.trapToRect(r5);
        float r8 = r6.left - r7.left;
        float r9 = r6.top - r7.top;
        float r10 = r6.right - r7.right;
        float r11 = r6.bottom - r7.bottom;
        if (r8 > 0.0f) goto L7;
        r8 = 0.0f;
    L7:
        if (r9 > 0.0f) goto L11;
        r9 = 0.0f;
    L11:
        if (r10 < 0.0f) goto L15;
        r10 = 0.0f;
    L15:
        if (r11 < 0.0f) goto L18;
        r11 = 0.0f;
    L18:
        float[] r12 = {r8, r9, r10, r11};
        this.mTempMatrix.reset();
        this.mTempMatrix.setRotate(getCurrentAngle());
        this.mTempMatrix.mapPoints(r12);
        return r12;
    }

    private void calculateImageScaleBounds() {
        Drawable r3 = getDrawable();
        if (r3 != null) goto L5;
        return;
    L5:
        calculateImageScaleBounds(r3.getIntrinsicWidth(), r3.getIntrinsicHeight());
    }

    private void setupInitialImagePosition(float r6, float r7) {
        float r3 = this.mCropRect.width();
        float r4 = this.mCropRect.height();
        float r5 = Math.max(this.mCropRect.width() / r6, this.mCropRect.height() / r7);
        RectF r8 = this.mCropRect;
        float r9 = ((r3 - (r6 * r5)) / 2.0f) + r8.left;
        float r10 = ((r4 - (r7 * r5)) / 2.0f) + r8.top;
        this.mCurrentImageMatrix.reset();
        this.mCurrentImageMatrix.postScale(r5, r5);
        this.mCurrentImageMatrix.postTranslate(r9, r10);
        setImageMatrix(this.mCurrentImageMatrix);
    }

    public void cancelAllAnimations() {
        removeCallbacks(this.mWrapCropBoundsRunnable);
        removeCallbacks(this.mZoomImageToPositionRunnable);
    }

    public void cropAndSaveImage(@NonNull Bitmap.CompressFormat r15, int r16, @Nullable BitmapCropCallback r17) {
        cancelAllAnimations();
        setImageToWrapCropBounds(false);
        ImageState r4 = new ImageState(this.mCropRect, RectUtils.trapToRect(this.mCurrentImageCorners), getCurrentScale(), getCurrentAngle());
        CropParameters r5 = new CropParameters(this.mMaxResultImageSizeX, this.mMaxResultImageSizeY, r15, r16, getImageInputPath(), getImageOutputPath(), getExifInfo());
        new BitmapCropTask(getContext(), getViewBitmap(), r4, r5, r17).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    @Nullable
    public CropBoundsChangeListener getCropBoundsChangeListener() {
        return this.mCropBoundsChangeListener;
    }

    public float getMaxScale() {
        return this.mMaxScale;
    }

    public float getMinScale() {
        return this.mMinScale;
    }

    public float getTargetAspectRatio() {
        return this.mTargetAspectRatio;
    }

    protected boolean isImageWrapCropBounds() {
        return isImageWrapCropBounds(this.mCurrentImageCorners);
    }

    @Override // com.yalantis.ucrop.view.TransformImageView
    protected void onImageLaidOut() {
        super.onImageLaidOut();
        Drawable r3 = getDrawable();
        if (r3 == null) goto L20;
        float r4 = r3.getIntrinsicWidth();
        float r5 = r3.getIntrinsicHeight();
        if (this.mTargetAspectRatio != 0.0f) goto L8;
        this.mTargetAspectRatio = r4 / r5;
    L8:
        int r6 = this.mThisWidth;
        float r7 = this.mTargetAspectRatio;
        int r8 = (int) (r6 / r7);
        int r9 = this.mThisHeight;
        if (r8 <= r9) goto L11;
        int r10 = (int) (r9 * r7);
        int r11 = (r6 - r10) / 2;
        this.mCropRect.set(r11, 0.0f, r10 + r11, r9);
    L12:
        calculateImageScaleBounds(r4, r5);
        setupInitialImagePosition(r4, r5);
        CropBoundsChangeListener r12 = this.mCropBoundsChangeListener;
        if (r12 == null) goto L15;
        r12.onCropAspectRatioChanged(this.mTargetAspectRatio);
    L15:
        TransformImageView.TransformImageListener r13 = this.mTransformImageListener;
        if (r13 == null) goto L19;
        r13.onScale(getCurrentScale());
        this.mTransformImageListener.onRotate(getCurrentAngle());
        return;
    L19:
        return;
    L11:
        int r14 = (r9 - r8) / 2;
        this.mCropRect.set(0.0f, r14, r6, r8 + r14);
        goto L12
    }

    public void postRotate(float r3) {
        postRotate(r3, this.mCropRect.centerX(), this.mCropRect.centerY());
    }

    @Override // com.yalantis.ucrop.view.TransformImageView
    public void postScale(float r4, float r5, float r6) {
        if (r4 <= 1.0f) goto L9;
        if ((getCurrentScale() * r4) > getMaxScale()) goto L9;
        super.postScale(r4, r5, r6);
        return;
    L9:
        if (r4 < 1.0f) goto L11;
        return;
    L11:
        if ((getCurrentScale() * r4) < getMinScale()) goto L15;
        super.postScale(r4, r5, r6);
        return;
    }

    protected void processStyledAttributes(@NonNull TypedArray r4) {
        float r3 = Math.abs(r4.getFloat(R.styleable.ucrop_UCropView_ucrop_aspect_ratio_x, 0.0f));
        float r5 = Math.abs(r4.getFloat(R.styleable.ucrop_UCropView_ucrop_aspect_ratio_y, 0.0f));
        if (r3 != 0.0f) goto L5;
    L9:
        this.mTargetAspectRatio = 0.0f;
        return;
    L5:
        if (r5 == 0.0f) goto L9;
        this.mTargetAspectRatio = r3 / r5;
    }

    public void setCropBoundsChangeListener(@Nullable CropBoundsChangeListener r3) {
        this.mCropBoundsChangeListener = r3;
    }

    public void setCropRect(RectF r6) {
        this.mTargetAspectRatio = r6.width() / r6.height();
        this.mCropRect.set(r6.left - getPaddingLeft(), r6.top - getPaddingTop(), r6.right - getPaddingRight(), r6.bottom - getPaddingBottom());
        calculateImageScaleBounds();
        setImageToWrapCropBounds();
    }

    public void setImageToWrapCropBounds() {
        setImageToWrapCropBounds(true);
    }

    public void setImageToWrapCropBoundsAnimDuration(@IntRange(from = 100) long r3) {
        if (r3 <= 0) goto L7;
        this.mImageToWrapCropBoundsAnimDuration = r3;
        return;
    L7:
        throw new IllegalArgumentException("Animation duration cannot be negative value.");
    }

    public void setMaxResultImageSizeX(@IntRange(from = 10) int r3) {
        this.mMaxResultImageSizeX = r3;
    }

    public void setMaxResultImageSizeY(@IntRange(from = 10) int r3) {
        this.mMaxResultImageSizeY = r3;
    }

    public void setMaxScaleMultiplier(float r3) {
        this.mMaxScaleMultiplier = r3;
    }

    public void setTargetAspectRatio(float r3) {
        Drawable r4 = getDrawable();
        if (r4 != null) goto L7;
        this.mTargetAspectRatio = r3;
        return;
    L7:
        if (r3 != 0.0f) goto L9;
        this.mTargetAspectRatio = r4.getIntrinsicWidth() / r4.getIntrinsicHeight();
    L10:
        CropBoundsChangeListener r5 = this.mCropBoundsChangeListener;
        if (r5 == null) goto L14;
        r5.onCropAspectRatioChanged(this.mTargetAspectRatio);
        return;
    L14:
        return;
    L9:
        this.mTargetAspectRatio = r3;
        goto L10
    }

    protected void zoomImageToPosition(float r9, float r10, float r11, long r12) {
        if (r9 <= getMaxScale()) goto L5;
        r9 = getMaxScale();
    L5:
        float r4 = getCurrentScale();
        ZoomImageToPosition r3 = new ZoomImageToPosition(this, r12, r4, r9 - r4, r10, r11);
        this.mZoomImageToPositionRunnable = r3;
        post(r3);
    }

    public void zoomInImage(float r3) {
        zoomInImage(r3, this.mCropRect.centerX(), this.mCropRect.centerY());
    }

    public void zoomOutImage(float r3) {
        zoomOutImage(r3, this.mCropRect.centerX(), this.mCropRect.centerY());
    }

    public CropImageView(Context r3, AttributeSet r4) {
        this(r3, r4, 0);
    }

    protected boolean isImageWrapCropBounds(float[] r3) {
        this.mTempMatrix.reset();
        this.mTempMatrix.setRotate(-getCurrentAngle());
        float[] r4 = Arrays.copyOf(r3, r3.length);
        this.mTempMatrix.mapPoints(r4);
        float[] r5 = RectUtils.getCornersFromRect(this.mCropRect);
        this.mTempMatrix.mapPoints(r5);
        return RectUtils.trapToRect(r4).contains(RectUtils.trapToRect(r5));
    }

    public void setImageToWrapCropBounds(boolean r14) {
        if (this.mBitmapLaidOut == false) goto L19;
        if (isImageWrapCropBounds() == true) goto L19;
        float[] r3 = this.mCurrentImageCenter;
        float r6 = r3[0];
        float r7 = r3[1];
        float r10 = getCurrentScale();
        float r4 = this.mCropRect.centerX() - r6;
        float r5 = this.mCropRect.centerY() - r7;
        this.mTempMatrix.reset();
        this.mTempMatrix.setTranslate(r4, r5);
        float[] r8 = this.mCurrentImageCorners;
        float[] r9 = Arrays.copyOf(r8, r8.length);
        this.mTempMatrix.mapPoints(r9);
        boolean r12 = isImageWrapCropBounds(r9);
        if (r12 == false) goto L10;
        float[] r11 = calculateImageIndents();
        float r13 = -(r11[0] + r11[2]);
        r5 = -(r11[1] + r11[3]);
        float r15 = 0.0f;
        float r16 = r13;
    L9:
        float r17 = r5;
        if (r14 == false) goto L14;
        WrapCropBoundsRunnable r18 = new WrapCropBoundsRunnable(this, this.mImageToWrapCropBoundsAnimDuration, r6, r7, r16, r17, r10, r15, r12);
        this.mWrapCropBoundsRunnable = r18;
        post(r18);
        return;
    L14:
        postTranslate(r16, r17);
        if (r12 == true) goto L20;
        zoomInImage(r10 + r15, this.mCropRect.centerX(), this.mCropRect.centerY());
        return;
    L20:
        return;
    L10:
        RectF r19 = new RectF(this.mCropRect);
        this.mTempMatrix.reset();
        this.mTempMatrix.setRotate(getCurrentAngle());
        this.mTempMatrix.mapRect(r19);
        float[] r20 = RectUtils.getRectSidesFromCorners(this.mCurrentImageCorners);
        r16 = r4;
        r15 = (Math.max(r19.width() / r20[0], r19.height() / r20[1]) * r10) - r10;
    }

    public void zoomInImage(float r3, float r4, float r5) {
        if (r3 > getMaxScale()) goto L6;
        postScale(r3 / getCurrentScale(), r4, r5);
        return;
    }

    public void zoomOutImage(float r3, float r4, float r5) {
        if (r3 < getMinScale()) goto L6;
        postScale(r3 / getCurrentScale(), r4, r5);
        return;
    }

    public CropImageView(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.mCropRect = new RectF();
        this.mTempMatrix = new Matrix();
        this.mMaxScaleMultiplier = 10.0f;
        this.mZoomImageToPositionRunnable = null;
        this.mMaxResultImageSizeX = 0;
        this.mMaxResultImageSizeY = 0;
        this.mImageToWrapCropBoundsAnimDuration = 500;
    }

    private void calculateImageScaleBounds(float r3, float r4) {
        float r5 = Math.min(Math.min(this.mCropRect.width() / r3, this.mCropRect.width() / r4), Math.min(this.mCropRect.height() / r4, this.mCropRect.height() / r3));
        this.mMinScale = r5;
        this.mMaxScale = r5 * this.mMaxScaleMultiplier;
    }
}
