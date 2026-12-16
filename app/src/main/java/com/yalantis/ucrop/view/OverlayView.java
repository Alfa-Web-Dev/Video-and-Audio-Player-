package com.yalantis.ucrop.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import com.yalantis.ucrop.R;
import com.yalantis.ucrop.callback.OverlayViewChangeListener;
import com.yalantis.ucrop.util.RectUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes6.dex */
public class OverlayView extends View {
    public static final boolean DEFAULT_CIRCLE_DIMMED_LAYER = false;
    public static final int DEFAULT_CROP_GRID_COLUMN_COUNT = 2;
    public static final int DEFAULT_CROP_GRID_ROW_COUNT = 2;
    public static final int DEFAULT_FREESTYLE_CROP_MODE = 0;
    public static final boolean DEFAULT_SHOW_CROP_FRAME = true;
    public static final boolean DEFAULT_SHOW_CROP_GRID = true;
    public static final int FREESTYLE_CROP_MODE_DISABLE = 0;
    public static final int FREESTYLE_CROP_MODE_ENABLE = 1;
    public static final int FREESTYLE_CROP_MODE_ENABLE_WITH_PASS_THROUGH = 2;
    private OverlayViewChangeListener mCallback;
    private boolean mCircleDimmedLayer;
    private Path mCircularPath;
    private Paint mCropFrameCornersPaint;
    private Paint mCropFramePaint;
    protected float[] mCropGridCenter;
    private int mCropGridColumnCount;
    protected float[] mCropGridCorners;
    private Paint mCropGridPaint;
    private int mCropGridRowCount;
    private int mCropRectCornerTouchAreaLineLength;
    private int mCropRectMinSize;
    private final RectF mCropViewRect;
    private int mCurrentTouchCornerIndex;
    private int mDimmedColor;
    private Paint mDimmedStrokePaint;
    private int mFreestyleCropMode;
    private float[] mGridPoints;
    private float mPreviousTouchX;
    private float mPreviousTouchY;
    private boolean mShouldSetupCropBounds;
    private boolean mShowCropFrame;
    private boolean mShowCropGrid;
    private float mTargetAspectRatio;
    private final RectF mTempRect;
    protected int mThisHeight;
    protected int mThisWidth;
    private int mTouchPointThreshold;

    @Retention(RetentionPolicy.SOURCE)
    public @interface FreestyleMode {
    }

    public OverlayView(Context r3) {
        this(r3, null);
    }

    private int getCurrentTouchIndex(float r11, float r12) {
        double r3 = this.mTouchPointThreshold;
        int r4 = -1;
        int r5 = 0;
    L4:
        if (r5 >= 8) goto L10;
        double r6 = Math.sqrt(Math.pow(r11 - this.mCropGridCorners[r5], 2.0d) + Math.pow(r12 - this.mCropGridCorners[r5 + 1], 2.0d));
        if (r6 >= r3) goto L8;
        r4 = r5 / 2;
        r3 = r6;
    L8:
        r5 = r5 + 2;
        goto L4
    L10:
        if (this.mFreestyleCropMode != 1) goto L16;
        if (r4 >= 0) goto L16;
        if (this.mCropViewRect.contains(r11, r12) == false) goto L16;
        return 4;
    L16:
        return r4;
    }

    private void initCropFrameStyle(@NonNull TypedArray r5) {
        int r3 = r5.getDimensionPixelSize(R.styleable.ucrop_UCropView_ucrop_frame_stroke_size, getResources().getDimensionPixelSize(R.dimen.ucrop_default_crop_frame_stoke_width));
        int r6 = r5.getColor(R.styleable.ucrop_UCropView_ucrop_frame_color, getResources().getColor(R.color.ucrop_color_default_crop_frame));
        this.mCropFramePaint.setStrokeWidth(r3);
        this.mCropFramePaint.setColor(r6);
        Paint r4 = this.mCropFramePaint;
        Paint.Style r7 = Paint.Style.STROKE;
        r4.setStyle(r7);
        this.mCropFrameCornersPaint.setStrokeWidth(r3 * 3);
        this.mCropFrameCornersPaint.setColor(r6);
        this.mCropFrameCornersPaint.setStyle(r7);
    }

    private void initCropGridStyle(@NonNull TypedArray r5) {
        int r3 = r5.getDimensionPixelSize(R.styleable.ucrop_UCropView_ucrop_grid_stroke_size, getResources().getDimensionPixelSize(R.dimen.ucrop_default_crop_grid_stoke_width));
        int r4 = r5.getColor(R.styleable.ucrop_UCropView_ucrop_grid_color, getResources().getColor(R.color.ucrop_color_default_crop_grid));
        this.mCropGridPaint.setStrokeWidth(r3);
        this.mCropGridPaint.setColor(r4);
        this.mCropGridRowCount = r5.getInt(R.styleable.ucrop_UCropView_ucrop_grid_row_count, 2);
        this.mCropGridColumnCount = r5.getInt(R.styleable.ucrop_UCropView_ucrop_grid_column_count, 2);
    }

    private void updateCropViewRect(float r6, float r7) {
        this.mTempRect.set(this.mCropViewRect);
        int r3 = this.mCurrentTouchCornerIndex;
        boolean r4 = true;
        if (r3 == 0) goto L25;
        if (r3 != 1) goto L6;
        RectF r5 = this.mTempRect;
        RectF r8 = this.mCropViewRect;
        r5.set(r8.left, r7, r6, r8.bottom);
    L27:
        if (this.mTempRect.height() < this.mCropRectMinSize) goto L29;
        boolean r9 = true;
    L31:
        if (this.mTempRect.width() >= this.mCropRectMinSize) goto L34;
        r4 = false;
    L34:
        RectF r10 = this.mCropViewRect;
        if (r4 == false) goto L37;
        float r11 = this.mTempRect.left;
    L38:
        if (r9 == false) goto L40;
        float r12 = this.mTempRect.top;
    L41:
        if (r4 == false) goto L43;
        float r13 = this.mTempRect.right;
    L44:
        if (r9 == false) goto L46;
        float r14 = this.mTempRect.bottom;
    L47:
        r10.set(r11, r12, r13, r14);
        if (r9 == true) goto L52;
        if (r4 == true) goto L52;
        return;
    L52:
        updateGridPoints();
        postInvalidate();
        return;
    L46:
        r14 = r10.bottom;
        goto L47
    L43:
        r13 = r10.right;
        goto L44
    L40:
        r12 = r10.top;
        goto L41
    L37:
        r11 = r10.left;
        goto L38
    L29:
        r9 = false;
        goto L31
    L6:
        if (r3 != 2) goto L8;
        RectF r15 = this.mTempRect;
        RectF r16 = this.mCropViewRect;
        r15.set(r16.left, r16.top, r6, r7);
        goto L27
    L8:
        if (r3 != 3) goto L10;
        RectF r17 = this.mTempRect;
        RectF r18 = this.mCropViewRect;
        r17.set(r6, r18.top, r18.right, r7);
        goto L27
    L10:
        if (r3 != 4) goto L27;
        this.mTempRect.offset(r6 - this.mPreviousTouchX, r7 - this.mPreviousTouchY);
        if (this.mTempRect.left > getLeft()) goto L15;
        return;
    L15:
        if (this.mTempRect.top > getTop()) goto L17;
        return;
    L17:
        if (this.mTempRect.right < getRight()) goto L19;
        return;
    L19:
        if (this.mTempRect.bottom >= getBottom()) goto L56;
        this.mCropViewRect.set(this.mTempRect);
        updateGridPoints();
        postInvalidate();
        return;
    L56:
        return;
    L25:
        RectF r19 = this.mTempRect;
        RectF r20 = this.mCropViewRect;
        r19.set(r6, r7, r20.right, r20.bottom);
        goto L27
    }

    private void updateGridPoints() {
        this.mCropGridCorners = RectUtils.getCornersFromRect(this.mCropViewRect);
        this.mCropGridCenter = RectUtils.getCenterFromRect(this.mCropViewRect);
        this.mGridPoints = null;
        this.mCircularPath.reset();
        this.mCircularPath.addCircle(this.mCropViewRect.centerX(), this.mCropViewRect.centerY(), Math.min(this.mCropViewRect.width(), this.mCropViewRect.height()) / 2.0f, Path.Direction.CW);
    }

    protected void drawCropGrid(@NonNull Canvas r11) {
        if (this.mShowCropGrid == false) goto L19;
        if (this.mGridPoints == null) goto L7;
    L15:
        float[] r3 = this.mGridPoints;
        if (r3 == null) goto L19;
        r11.drawLines(r3, this.mCropGridPaint);
        goto L19
    L7:
        if (this.mCropViewRect.isEmpty() == true) goto L15;
        this.mGridPoints = new float[(this.mCropGridRowCount * 4) + (this.mCropGridColumnCount * 4)];
        int r4 = 0;
        int r5 = 0;
        int r6 = 0;
    L10:
        if (r5 >= this.mCropGridRowCount) goto L13;
        float[] r7 = this.mGridPoints;
        RectF r8 = this.mCropViewRect;
        r7[r6] = r8.left;
        float r9 = r5 + 1.0f;
        float r10 = r8.height() * (r9 / (this.mCropGridRowCount + 1));
        RectF r12 = this.mCropViewRect;
        r7[r6 + 1] = r10 + r12.top;
        float[] r13 = this.mGridPoints;
        int r14 = r6 + 3;
        r13[r6 + 2] = r12.right;
        r6 = r6 + 4;
        r13[r14] = (r12.height() * (r9 / (this.mCropGridRowCount + 1))) + this.mCropViewRect.top;
        r5 = r5 + 1;
    L13:
        if (r4 >= this.mCropGridColumnCount) goto L15;
        float[] r15 = this.mGridPoints;
        float r16 = r4 + 1.0f;
        float r17 = this.mCropViewRect.width() * (r16 / (this.mCropGridColumnCount + 1));
        RectF r18 = this.mCropViewRect;
        r15[r6] = r17 + r18.left;
        float[] r19 = this.mGridPoints;
        r19[r6 + 1] = r18.top;
        int r20 = r6 + 3;
        float r21 = r18.width() * (r16 / (this.mCropGridColumnCount + 1));
        RectF r22 = this.mCropViewRect;
        r19[r6 + 2] = r21 + r22.left;
        r6 = r6 + 4;
        this.mGridPoints[r20] = r22.bottom;
        r4 = r4 + 1;
    L19:
        if (this.mShowCropFrame == false) goto L22;
        r11.drawRect(this.mCropViewRect, this.mCropFramePaint);
    L22:
        if (this.mFreestyleCropMode == 0) goto L27;
        r11.save();
        this.mTempRect.set(this.mCropViewRect);
        RectF r23 = this.mTempRect;
        int r24 = this.mCropRectCornerTouchAreaLineLength;
        r23.inset(r24, -r24);
        RectF r25 = this.mTempRect;
        Region.Op r26 = Region.Op.DIFFERENCE;
        r11.clipRect(r25, r26);
        this.mTempRect.set(this.mCropViewRect);
        RectF r27 = this.mTempRect;
        int r28 = this.mCropRectCornerTouchAreaLineLength;
        r27.inset(-r28, r28);
        r11.clipRect(this.mTempRect, r26);
        r11.drawRect(this.mCropViewRect, this.mCropFrameCornersPaint);
        r11.restore();
        return;
    }

    protected void drawDimmedLayer(@NonNull Canvas r5) {
        r5.save();
        if (this.mCircleDimmedLayer == false) goto L5;
        r5.clipPath(this.mCircularPath, Region.Op.DIFFERENCE);
    L6:
        r5.drawColor(this.mDimmedColor);
        r5.restore();
        if (this.mCircleDimmedLayer == false) goto L10;
        r5.drawCircle(this.mCropViewRect.centerX(), this.mCropViewRect.centerY(), Math.min(this.mCropViewRect.width(), this.mCropViewRect.height()) / 2.0f, this.mDimmedStrokePaint);
        return;
    L10:
        return;
    L5:
        r5.clipRect(this.mCropViewRect, Region.Op.DIFFERENCE);
        goto L6
    }

    @NonNull
    public RectF getCropViewRect() {
        return this.mCropViewRect;
    }

    public int getFreestyleCropMode() {
        return this.mFreestyleCropMode;
    }

    public OverlayViewChangeListener getOverlayViewChangeListener() {
        return this.mCallback;
    }

    protected void init() {
    }

    @Deprecated
    public boolean isFreestyleCropEnabled() {
        if (this.mFreestyleCropMode != 1) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // android.view.View
    protected void onDraw(Canvas r3) {
        super.onDraw(r3);
        drawDimmedLayer(r3);
        drawCropGrid(r3);
    }

    @Override // android.view.View
    protected void onLayout(boolean r3, int r4, int r5, int r6, int r7) {
        super.onLayout(r3, r4, r5, r6, r7);
        if (r3 == false) goto L8;
        int r8 = getPaddingLeft();
        int r9 = getPaddingTop();
        int r10 = getWidth() - getPaddingRight();
        int r11 = getHeight() - getPaddingBottom();
        this.mThisWidth = r10 - r8;
        this.mThisHeight = r11 - r9;
        if (this.mShouldSetupCropBounds == false) goto L9;
        this.mShouldSetupCropBounds = false;
        setTargetAspectRatio(this.mTargetAspectRatio);
        return;
    L9:
        return;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent r9) {
        boolean r3 = false;
        if (this.mCropViewRect.isEmpty() == false) goto L5;
    L32:
        return false;
    L5:
        if (this.mFreestyleCropMode == 0) goto L32;
        float r4 = r9.getX();
        float r5 = r9.getY();
        if ((r9.getAction() & 255) != 0) goto L20;
        int r10 = getCurrentTouchIndex(r4, r5);
        this.mCurrentTouchCornerIndex = r10;
        if (r10 == (-1)) goto L12;
        r3 = true;
    L12:
        if (r3 == true) goto L16;
        this.mPreviousTouchX = -1.0f;
        this.mPreviousTouchY = -1.0f;
        return r3;
    L16:
        if (this.mPreviousTouchX >= 0.0f) goto L18;
        this.mPreviousTouchX = r4;
        this.mPreviousTouchY = r5;
    L18:
        return r3;
    L20:
        if ((r9.getAction() & 255) != 2) goto L28;
        if (r9.getPointerCount() != 1) goto L28;
        if (this.mCurrentTouchCornerIndex == (-1)) goto L28;
        float r11 = Math.min(Math.max(r4, getPaddingLeft()), getWidth() - getPaddingRight());
        float r6 = Math.min(Math.max(r5, getPaddingTop()), getHeight() - getPaddingBottom());
        updateCropViewRect(r11, r6);
        this.mPreviousTouchX = r11;
        this.mPreviousTouchY = r6;
        return true;
    L28:
        if ((r9.getAction() & 255) != 1) goto L32;
        this.mPreviousTouchX = -1.0f;
        this.mPreviousTouchY = -1.0f;
        this.mCurrentTouchCornerIndex = -1;
        OverlayViewChangeListener r12 = this.mCallback;
        if (r12 == null) goto L32;
        r12.onCropRectUpdated(this.mCropViewRect);
        goto L32
    }

    protected void processStyledAttributes(@NonNull TypedArray r4) {
        this.mCircleDimmedLayer = r4.getBoolean(R.styleable.ucrop_UCropView_ucrop_circle_dimmed_layer, false);
        int r3 = r4.getColor(R.styleable.ucrop_UCropView_ucrop_dimmed_color, getResources().getColor(R.color.ucrop_color_default_dimmed));
        this.mDimmedColor = r3;
        this.mDimmedStrokePaint.setColor(r3);
        this.mDimmedStrokePaint.setStyle(Paint.Style.STROKE);
        this.mDimmedStrokePaint.setStrokeWidth(1.0f);
        initCropFrameStyle(r4);
        this.mShowCropFrame = r4.getBoolean(R.styleable.ucrop_UCropView_ucrop_show_frame, true);
        initCropGridStyle(r4);
        this.mShowCropGrid = r4.getBoolean(R.styleable.ucrop_UCropView_ucrop_show_grid, true);
    }

    public void setCircleDimmedLayer(boolean r3) {
        this.mCircleDimmedLayer = r3;
    }

    public void setCropFrameColor(@ColorInt int r3) {
        this.mCropFramePaint.setColor(r3);
    }

    public void setCropFrameStrokeWidth(@IntRange(from = 0) int r3) {
        this.mCropFramePaint.setStrokeWidth(r3);
    }

    public void setCropGridColor(@ColorInt int r3) {
        this.mCropGridPaint.setColor(r3);
    }

    public void setCropGridColumnCount(@IntRange(from = 0) int r3) {
        this.mCropGridColumnCount = r3;
        this.mGridPoints = null;
    }

    public void setCropGridRowCount(@IntRange(from = 0) int r3) {
        this.mCropGridRowCount = r3;
        this.mGridPoints = null;
    }

    public void setCropGridStrokeWidth(@IntRange(from = 0) int r3) {
        this.mCropGridPaint.setStrokeWidth(r3);
    }

    public void setDimmedColor(@ColorInt int r3) {
        this.mDimmedColor = r3;
    }

    @Deprecated
    public void setFreestyleCropEnabled(boolean r3) {
        this.mFreestyleCropMode = r3 ? 1 : 0;
    }

    public void setFreestyleCropMode(int r3) {
        this.mFreestyleCropMode = r3;
        postInvalidate();
    }

    public void setOverlayViewChangeListener(OverlayViewChangeListener r3) {
        this.mCallback = r3;
    }

    public void setShowCropFrame(boolean r3) {
        this.mShowCropFrame = r3;
    }

    public void setShowCropGrid(boolean r3) {
        this.mShowCropGrid = r3;
    }

    public void setTargetAspectRatio(float r3) {
        this.mTargetAspectRatio = r3;
        if (this.mThisWidth <= 0) goto L6;
        setupCropBounds();
        postInvalidate();
        return;
    L6:
        this.mShouldSetupCropBounds = true;
    }

    public void setupCropBounds() {
        int r3 = this.mThisWidth;
        float r4 = this.mTargetAspectRatio;
        int r5 = (int) (r3 / r4);
        int r6 = this.mThisHeight;
        if (r5 <= r6) goto L5;
        int r7 = (int) (r6 * r4);
        int r8 = (r3 - r7) / 2;
        this.mCropViewRect.set(getPaddingLeft() + r8, getPaddingTop(), (getPaddingLeft() + r7) + r8, getPaddingTop() + this.mThisHeight);
    L6:
        OverlayViewChangeListener r9 = this.mCallback;
        if (r9 == null) goto L9;
        r9.onCropRectUpdated(this.mCropViewRect);
    L9:
        updateGridPoints();
        return;
    L5:
        int r10 = (r6 - r5) / 2;
        this.mCropViewRect.set(getPaddingLeft(), getPaddingTop() + r10, getPaddingLeft() + this.mThisWidth, (getPaddingTop() + r5) + r10);
        goto L6
    }

    public OverlayView(Context r3, AttributeSet r4) {
        this(r3, r4, 0);
    }

    public OverlayView(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.mCropViewRect = new RectF();
        this.mTempRect = new RectF();
        this.mGridPoints = null;
        this.mCircularPath = new Path();
        this.mDimmedStrokePaint = new Paint(1);
        this.mCropGridPaint = new Paint(1);
        this.mCropFramePaint = new Paint(1);
        this.mCropFrameCornersPaint = new Paint(1);
        this.mFreestyleCropMode = 0;
        this.mPreviousTouchX = -1.0f;
        this.mPreviousTouchY = -1.0f;
        this.mCurrentTouchCornerIndex = -1;
        this.mTouchPointThreshold = getResources().getDimensionPixelSize(R.dimen.ucrop_default_crop_rect_corner_touch_threshold);
        this.mCropRectMinSize = getResources().getDimensionPixelSize(R.dimen.ucrop_default_crop_rect_min_size);
        this.mCropRectCornerTouchAreaLineLength = getResources().getDimensionPixelSize(R.dimen.ucrop_default_crop_rect_corner_touch_area_line_length);
        init();
    }
}
