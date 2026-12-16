package com.yalantis.ucrop.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.ImageView;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import com.yalantis.ucrop.model.ExifInfo;
import com.yalantis.ucrop.util.BitmapLoadUtils;
import com.yalantis.ucrop.util.FastBitmapDrawable;
import com.yalantis.ucrop.util.RectUtils;

/* JADX INFO: loaded from: classes6.dex */
public class TransformImageView extends AppCompatImageView {
    private static final int MATRIX_VALUES_COUNT = 9;
    private static final int RECT_CENTER_POINT_COORDS = 2;
    private static final int RECT_CORNER_POINTS_COORDS = 8;
    private static final String TAG = "TransformImageView";
    protected boolean mBitmapDecoded;
    protected boolean mBitmapLaidOut;
    protected final float[] mCurrentImageCenter;
    protected final float[] mCurrentImageCorners;
    protected Matrix mCurrentImageMatrix;
    private ExifInfo mExifInfo;
    private String mImageInputPath;
    private String mImageOutputPath;
    private float[] mInitialImageCenter;
    private float[] mInitialImageCorners;
    private final float[] mMatrixValues;
    private int mMaxBitmapSize;
    protected int mThisHeight;
    protected int mThisWidth;
    protected TransformImageListener mTransformImageListener;

    public interface TransformImageListener {
        void onLoadComplete();

        void onLoadFailure(@NonNull Exception r3);

        void onRotate(float r3);

        void onScale(float r3);
    }

    public TransformImageView(Context r3) {
        this(r3, null);
    }

    static /* synthetic */ String access$002(TransformImageView r3, String r4) {
        r3.mImageInputPath = r4;
        return r4;
    }

    static /* synthetic */ String access$102(TransformImageView r3, String r4) {
        r3.mImageOutputPath = r4;
        return r4;
    }

    static /* synthetic */ ExifInfo access$202(TransformImageView r3, ExifInfo r4) {
        r3.mExifInfo = r4;
        return r4;
    }

    private void updateCurrentImagePoints() {
        this.mCurrentImageMatrix.mapPoints(this.mCurrentImageCorners, this.mInitialImageCorners);
        this.mCurrentImageMatrix.mapPoints(this.mCurrentImageCenter, this.mInitialImageCenter);
    }

    public float getCurrentAngle() {
        return getMatrixAngle(this.mCurrentImageMatrix);
    }

    public float getCurrentScale() {
        return getMatrixScale(this.mCurrentImageMatrix);
    }

    public ExifInfo getExifInfo() {
        return this.mExifInfo;
    }

    public String getImageInputPath() {
        return this.mImageInputPath;
    }

    public String getImageOutputPath() {
        return this.mImageOutputPath;
    }

    public float getMatrixAngle(@NonNull Matrix r5) {
        return (float) (-(Math.atan2(getMatrixValue(r5, 1), getMatrixValue(r5, 0)) * 57.29577951308232d));
    }

    public float getMatrixScale(@NonNull Matrix r7) {
        return (float) Math.sqrt(Math.pow(getMatrixValue(r7, 0), 2.0d) + Math.pow(getMatrixValue(r7, 3), 2.0d));
    }

    protected float getMatrixValue(@NonNull Matrix r3, @IntRange(from = 0, to = 9) int r4) {
        r3.getValues(this.mMatrixValues);
        return this.mMatrixValues[r4];
    }

    public int getMaxBitmapSize() {
        if (this.mMaxBitmapSize > 0) goto L6;
        this.mMaxBitmapSize = BitmapLoadUtils.calculateMaxBitmapSize(getContext());
    L6:
        return this.mMaxBitmapSize;
    }

    @Nullable
    public Bitmap getViewBitmap() {
        if (getDrawable() != null) goto L5;
        return null;
    L5:
        if ((getDrawable() instanceof FastBitmapDrawable) == true) goto L8;
        return null;
    L8:
        return ((FastBitmapDrawable) getDrawable()).getBitmap();
    }

    protected void init() {
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    protected void onImageLaidOut() {
        Drawable r3 = getDrawable();
        if (r3 == null) goto L10;
        float r4 = r3.getIntrinsicWidth();
        float r5 = r3.getIntrinsicHeight();
        Log.d(TAG, String.format("Image size: [%d:%d]", new Object[]{Integer.valueOf((int) r4), Integer.valueOf((int) r5)}));
        RectF r6 = new RectF(0.0f, 0.0f, r4, r5);
        this.mInitialImageCorners = RectUtils.getCornersFromRect(r6);
        this.mInitialImageCenter = RectUtils.getCenterFromRect(r6);
        this.mBitmapLaidOut = true;
        TransformImageListener r7 = this.mTransformImageListener;
        if (r7 == null) goto L9;
        r7.onLoadComplete();
        return;
    L9:
        return;
    }

    @Override // android.view.View
    protected void onLayout(boolean r3, int r4, int r5, int r6, int r7) {
        super.onLayout(r3, r4, r5, r6, r7);
        if (r3 == false) goto L5;
    L10:
        int r8 = getPaddingLeft();
        int r9 = getPaddingTop();
        int r10 = getWidth() - getPaddingRight();
        int r11 = getHeight() - getPaddingBottom();
        this.mThisWidth = r10 - r8;
        this.mThisHeight = r11 - r9;
        onImageLaidOut();
        return;
    L5:
        if (this.mBitmapDecoded == true) goto L7;
        return;
    L7:
        if (this.mBitmapLaidOut == false) goto L10;
    }

    public void postRotate(float r3, float r4, float r5) {
        if (r3 == 0.0f) goto L8;
        this.mCurrentImageMatrix.postRotate(r3, r4, r5);
        setImageMatrix(this.mCurrentImageMatrix);
        TransformImageListener r6 = this.mTransformImageListener;
        if (r6 == null) goto L9;
        r6.onRotate(getMatrixAngle(this.mCurrentImageMatrix));
        return;
    L9:
        return;
    }

    public void postScale(float r3, float r4, float r5) {
        if (r3 == 0.0f) goto L8;
        this.mCurrentImageMatrix.postScale(r3, r3, r4, r5);
        setImageMatrix(this.mCurrentImageMatrix);
        TransformImageListener r6 = this.mTransformImageListener;
        if (r6 == null) goto L9;
        r6.onScale(getMatrixScale(this.mCurrentImageMatrix));
        return;
    L9:
        return;
    }

    public void postTranslate(float r3, float r4) {
        if (r3 == 0.0f) goto L5;
    L8:
        this.mCurrentImageMatrix.postTranslate(r3, r4);
        setImageMatrix(this.mCurrentImageMatrix);
        return;
    L5:
        if (r4 != 0.0f) goto L8;
    }

    protected void printMatrix(@NonNull String r5, @NonNull Matrix r6) {
        Log.d(TAG, r5 + ": matrix: { x: " + getMatrixValue(r6, 2) + ", y: " + getMatrixValue(r6, 5) + ", scale: " + getMatrixScale(r6) + ", angle: " + getMatrixAngle(r6) + " }");
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap r3) {
        setImageDrawable(new FastBitmapDrawable(r3));
    }

    @Override // android.widget.ImageView
    public void setImageMatrix(Matrix r3) {
        super.setImageMatrix(r3);
        this.mCurrentImageMatrix.set(r3);
        updateCurrentImagePoints();
    }

    public void setImageUri(@NonNull Uri r7, @Nullable Uri r8) throws Exception {
        int r3 = getMaxBitmapSize();
        BitmapLoadUtils.decodeBitmapInBackground(getContext(), r7, r8, r3, r3, new AnonymousClass1(this));
    }

    public void setMaxBitmapSize(int r3) {
        this.mMaxBitmapSize = r3;
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType r3) {
        if (r3 != ImageView.ScaleType.MATRIX) goto L6;
        super.setScaleType(r3);
        return;
    L6:
        Log.w(TAG, "Invalid ScaleType. Only ScaleType.MATRIX can be used");
    }

    public void setTransformImageListener(TransformImageListener r3) {
        this.mTransformImageListener = r3;
    }

    public TransformImageView(Context r3, AttributeSet r4) {
        this(r3, r4, 0);
    }

    public TransformImageView(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.mCurrentImageCorners = new float[8];
        this.mCurrentImageCenter = new float[2];
        this.mMatrixValues = new float[9];
        this.mCurrentImageMatrix = new Matrix();
        this.mBitmapDecoded = false;
        this.mBitmapLaidOut = false;
        this.mMaxBitmapSize = 0;
        init();
    }
}
