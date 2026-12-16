package androidx.swiperefreshlayout.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.core.util.Preconditions;
import androidx.core.view.ViewCompat;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes2.dex */
public class CircularProgressDrawable extends Drawable implements Animatable {
    private static final int ANIMATION_DURATION = 1332;
    private static final int ARROW_HEIGHT = 5;
    private static final int ARROW_HEIGHT_LARGE = 6;
    private static final int ARROW_WIDTH = 10;
    private static final int ARROW_WIDTH_LARGE = 12;
    private static final float CENTER_RADIUS = 7.5f;
    private static final float CENTER_RADIUS_LARGE = 11.0f;
    private static final int[] COLORS = null;
    private static final float COLOR_CHANGE_OFFSET = 0.75f;
    public static final int DEFAULT = 1;
    private static final float GROUP_FULL_ROTATION = 216.0f;
    public static final int LARGE = 0;
    private static final Interpolator LINEAR_INTERPOLATOR = null;
    private static final Interpolator MATERIAL_INTERPOLATOR = null;
    private static final float MAX_PROGRESS_ARC = 0.8f;
    private static final float MIN_PROGRESS_ARC = 0.01f;
    private static final float RING_ROTATION = 0.20999998f;
    private static final float SHRINK_OFFSET = 0.5f;
    private static final float STROKE_WIDTH = 2.5f;
    private static final float STROKE_WIDTH_LARGE = 3.0f;
    private Animator mAnimator;
    boolean mFinishing;
    private Resources mResources;
    private final Ring mRing;
    private float mRotation;
    float mRotationCount;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public @interface ProgressDrawableSize {
    }

    private static class Ring {
        int mAlpha;
        Path mArrow;
        int mArrowHeight;
        final Paint mArrowPaint;
        float mArrowScale;
        int mArrowWidth;
        final Paint mCirclePaint;
        int mColorIndex;
        int[] mColors;
        int mCurrentColor;
        float mEndTrim;
        final Paint mPaint;
        float mRingCenterRadius;
        float mRotation;
        boolean mShowArrow;
        float mStartTrim;
        float mStartingEndTrim;
        float mStartingRotation;
        float mStartingStartTrim;
        float mStrokeWidth;
        final RectF mTempBounds;

        Ring() {
            this.mTempBounds = new RectF();
            Paint r3 = new Paint();
            this.mPaint = r3;
            Paint r4 = new Paint();
            this.mArrowPaint = r4;
            Paint r5 = new Paint();
            this.mCirclePaint = r5;
            this.mStartTrim = 0.0f;
            this.mEndTrim = 0.0f;
            this.mRotation = 0.0f;
            this.mStrokeWidth = 5.0f;
            this.mArrowScale = 1.0f;
            this.mAlpha = 255;
            r3.setStrokeCap(Paint.Cap.SQUARE);
            r3.setAntiAlias(true);
            r3.setStyle(Paint.Style.STROKE);
            r4.setStyle(Paint.Style.FILL);
            r4.setAntiAlias(true);
            r5.setColor(0);
        }

        void draw(Canvas r8, Rect r9) {
            RectF r3 = this.mTempBounds;
            float r4 = this.mRingCenterRadius;
            float r5 = (this.mStrokeWidth / 2.0f) + r4;
            if (r4 > 0.0f) goto L5;
            r5 = (Math.min(r9.width(), r9.height()) / 2.0f) - Math.max((this.mArrowWidth * this.mArrowScale) / 2.0f, this.mStrokeWidth / 2.0f);
        L5:
            r3.set(r9.centerX() - r5, r9.centerY() - r5, r9.centerX() + r5, r9.centerY() + r5);
            float r10 = this.mStartTrim;
            float r6 = this.mRotation;
            float r11 = (r10 + r6) * 360.0f;
            float r7 = ((this.mEndTrim + r6) * 360.0f) - r11;
            this.mPaint.setColor(this.mCurrentColor);
            this.mPaint.setAlpha(this.mAlpha);
            float r12 = this.mStrokeWidth / 2.0f;
            r3.inset(r12, r12);
            r8.drawCircle(r3.centerX(), r3.centerY(), r3.width() / 2.0f, this.mCirclePaint);
            float r13 = -r12;
            r3.inset(r13, r13);
            r8.drawArc(r3, r11, r7, false, this.mPaint);
            drawTriangle(r8, r11, r7, r3);
        }

        void drawTriangle(Canvas r8, float r9, float r10, RectF r11) {
            if (this.mShowArrow == false) goto L10;
            Path r3 = this.mArrow;
            if (r3 != null) goto L7;
            Path r4 = new Path();
            this.mArrow = r4;
            r4.setFillType(Path.FillType.EVEN_ODD);
        L8:
            float r5 = Math.min(r11.width(), r11.height()) / 2.0f;
            float r6 = (this.mArrowWidth * this.mArrowScale) / 2.0f;
            this.mArrow.moveTo(0.0f, 0.0f);
            this.mArrow.lineTo(this.mArrowWidth * this.mArrowScale, 0.0f);
            Path r7 = this.mArrow;
            float r12 = this.mArrowWidth;
            float r13 = this.mArrowScale;
            r7.lineTo((r12 * r13) / 2.0f, this.mArrowHeight * r13);
            this.mArrow.offset((r5 + r11.centerX()) - r6, r11.centerY() + (this.mStrokeWidth / 2.0f));
            this.mArrow.close();
            this.mArrowPaint.setColor(this.mCurrentColor);
            this.mArrowPaint.setAlpha(this.mAlpha);
            r8.save();
            r8.rotate(r9 + r10, r11.centerX(), r11.centerY());
            r8.drawPath(this.mArrow, this.mArrowPaint);
            r8.restore();
            return;
        L7:
            r3.reset();
            goto L8
        }

        int getAlpha() {
            return this.mAlpha;
        }

        float getArrowHeight() {
            return this.mArrowHeight;
        }

        float getArrowScale() {
            return this.mArrowScale;
        }

        float getArrowWidth() {
            return this.mArrowWidth;
        }

        int getBackgroundColor() {
            return this.mCirclePaint.getColor();
        }

        float getCenterRadius() {
            return this.mRingCenterRadius;
        }

        int[] getColors() {
            return this.mColors;
        }

        float getEndTrim() {
            return this.mEndTrim;
        }

        int getNextColor() {
            return this.mColors[getNextColorIndex()];
        }

        int getNextColorIndex() {
            return (this.mColorIndex + 1) % this.mColors.length;
        }

        float getRotation() {
            return this.mRotation;
        }

        boolean getShowArrow() {
            return this.mShowArrow;
        }

        float getStartTrim() {
            return this.mStartTrim;
        }

        int getStartingColor() {
            return this.mColors[this.mColorIndex];
        }

        float getStartingEndTrim() {
            return this.mStartingEndTrim;
        }

        float getStartingRotation() {
            return this.mStartingRotation;
        }

        float getStartingStartTrim() {
            return this.mStartingStartTrim;
        }

        Paint.Cap getStrokeCap() {
            return this.mPaint.getStrokeCap();
        }

        float getStrokeWidth() {
            return this.mStrokeWidth;
        }

        void goToNextColor() {
            setColorIndex(getNextColorIndex());
        }

        void resetOriginals() {
            this.mStartingStartTrim = 0.0f;
            this.mStartingEndTrim = 0.0f;
            this.mStartingRotation = 0.0f;
            setStartTrim(0.0f);
            setEndTrim(0.0f);
            setRotation(0.0f);
        }

        void setAlpha(int r3) {
            this.mAlpha = r3;
        }

        void setArrowDimensions(float r3, float r4) {
            this.mArrowWidth = (int) r3;
            this.mArrowHeight = (int) r4;
        }

        void setArrowScale(float r3) {
            if (r3 == this.mArrowScale) goto L6;
            this.mArrowScale = r3;
            return;
        }

        void setBackgroundColor(int r3) {
            this.mCirclePaint.setColor(r3);
        }

        void setCenterRadius(float r3) {
            this.mRingCenterRadius = r3;
        }

        void setColor(int r3) {
            this.mCurrentColor = r3;
        }

        void setColorFilter(ColorFilter r3) {
            this.mPaint.setColorFilter(r3);
        }

        void setColorIndex(int r3) {
            this.mColorIndex = r3;
            this.mCurrentColor = this.mColors[r3];
        }

        void setColors(@NonNull int[] r3) {
            this.mColors = r3;
            setColorIndex(0);
        }

        void setEndTrim(float r3) {
            this.mEndTrim = r3;
        }

        void setRotation(float r3) {
            this.mRotation = r3;
        }

        void setShowArrow(boolean r3) {
            if (this.mShowArrow == r3) goto L6;
            this.mShowArrow = r3;
            return;
        }

        void setStartTrim(float r3) {
            this.mStartTrim = r3;
        }

        void setStrokeCap(Paint.Cap r3) {
            this.mPaint.setStrokeCap(r3);
        }

        void setStrokeWidth(float r3) {
            this.mStrokeWidth = r3;
            this.mPaint.setStrokeWidth(r3);
        }

        void storeOriginals() {
            this.mStartingStartTrim = this.mStartTrim;
            this.mStartingEndTrim = this.mEndTrim;
            this.mStartingRotation = this.mRotation;
        }
    }

    static {
        LINEAR_INTERPOLATOR = new LinearInterpolator();
        MATERIAL_INTERPOLATOR = new FastOutSlowInInterpolator();
        COLORS = new int[]{ViewCompat.MEASURED_STATE_MASK};
    }

    public CircularProgressDrawable(@NonNull Context r3) {
        this.mResources = ((Context) Preconditions.checkNotNull(r3)).getResources();
        Ring r4 = new Ring();
        this.mRing = r4;
        r4.setColors(COLORS);
        setStrokeWidth(STROKE_WIDTH);
        setupAnimators();
    }

    private void applyFinishTranslation(float r5, Ring r6) {
        updateRingColor(r5, r6);
        float r3 = (float) (Math.floor(r6.getStartingRotation() / MAX_PROGRESS_ARC) + 1.0d);
        r6.setStartTrim(r6.getStartingStartTrim() + (((r6.getStartingEndTrim() - MIN_PROGRESS_ARC) - r6.getStartingStartTrim()) * r5));
        r6.setEndTrim(r6.getStartingEndTrim());
        r6.setRotation(r6.getStartingRotation() + ((r3 - r6.getStartingRotation()) * r5));
    }

    private int evaluateColorChange(float r7, int r8, int r9) {
        int r3 = (r8 >> 24) & 255;
        int r4 = (r8 >> 16) & 255;
        int r5 = (r8 >> 8) & 255;
        int r10 = r8 & 255;
        return ((((r3 + ((int) ((((r9 >> 24) & 255) - r3) * r7))) << 24) | ((r4 + ((int) ((((r9 >> 16) & 255) - r4) * r7))) << 16)) | ((r5 + ((int) ((((r9 >> 8) & 255) - r5) * r7))) << 8)) | (r10 + ((int) (r7 * ((r9 & 255) - r10))));
    }

    private float getRotation() {
        return this.mRotation;
    }

    private void setRotation(float r3) {
        this.mRotation = r3;
    }

    private void setSizeParameters(float r3, float r4, float r5, float r6) {
        Ring r7 = this.mRing;
        float r8 = this.mResources.getDisplayMetrics().density;
        r7.setStrokeWidth(r4 * r8);
        r7.setCenterRadius(r3 * r8);
        r7.setColorIndex(0);
        r7.setArrowDimensions(r5 * r8, r6 * r8);
    }

    private void setupAnimators() {
        final Ring r3 = this.mRing;
        ValueAnimator r4 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        r4.addUpdateListener(new AnonymousClass1(this, r3));
        r4.setRepeatCount(-1);
        r4.setRepeatMode(1);
        r4.setInterpolator(LINEAR_INTERPOLATOR);
        r4.addListener(new AnonymousClass2(this, r3));
        this.mAnimator = r4;
    }

    void applyTransformation(float r8, Ring r9, boolean r10) {
        if (this.mFinishing == false) goto L7;
        applyFinishTranslation(r8, r9);
        return;
    L7:
        if (r8 != 1.0f) goto L11;
        if (r10 == true) goto L11;
        return;
    L11:
        float r11 = r9.getStartingRotation();
        if (r8 >= 0.5f) goto L14;
        float r3 = r9.getStartingStartTrim();
        Interpolator r4 = MATERIAL_INTERPOLATOR;
        float r5 = ((r4.getInterpolation(r8 / 0.5f) * 0.79f) + MIN_PROGRESS_ARC) + r3;
    L15:
        float r12 = r11 + (RING_ROTATION * r8);
        float r13 = (r8 + this.mRotationCount) * GROUP_FULL_ROTATION;
        r9.setStartTrim(r3);
        r9.setEndTrim(r5);
        r9.setRotation(r12);
        setRotation(r13);
        return;
    L14:
        float r6 = r9.getStartingStartTrim() + 0.79f;
        Interpolator r7 = MATERIAL_INTERPOLATOR;
        r3 = r6 - (((1.0f - r7.getInterpolation((r8 - 0.5f) / 0.5f)) * 0.79f) + MIN_PROGRESS_ARC);
        r5 = r6;
        goto L15
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas r5) {
        Rect r3 = getBounds();
        r5.save();
        r5.rotate(this.mRotation, r3.exactCenterX(), r3.exactCenterY());
        this.mRing.draw(r5, r3);
        r5.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.mRing.getAlpha();
    }

    public boolean getArrowEnabled() {
        return this.mRing.getShowArrow();
    }

    public float getArrowHeight() {
        return this.mRing.getArrowHeight();
    }

    public float getArrowScale() {
        return this.mRing.getArrowScale();
    }

    public float getArrowWidth() {
        return this.mRing.getArrowWidth();
    }

    public int getBackgroundColor() {
        return this.mRing.getBackgroundColor();
    }

    public float getCenterRadius() {
        return this.mRing.getCenterRadius();
    }

    @NonNull
    public int[] getColorSchemeColors() {
        return this.mRing.getColors();
    }

    public float getEndTrim() {
        return this.mRing.getEndTrim();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public float getProgressRotation() {
        return this.mRing.getRotation();
    }

    public float getStartTrim() {
        return this.mRing.getStartTrim();
    }

    @NonNull
    public Paint.Cap getStrokeCap() {
        return this.mRing.getStrokeCap();
    }

    public float getStrokeWidth() {
        return this.mRing.getStrokeWidth();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.mAnimator.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int r3) {
        this.mRing.setAlpha(r3);
        invalidateSelf();
    }

    public void setArrowDimensions(float r3, float r4) {
        this.mRing.setArrowDimensions(r3, r4);
        invalidateSelf();
    }

    public void setArrowEnabled(boolean r3) {
        this.mRing.setShowArrow(r3);
        invalidateSelf();
    }

    public void setArrowScale(float r3) {
        this.mRing.setArrowScale(r3);
        invalidateSelf();
    }

    public void setBackgroundColor(int r3) {
        this.mRing.setBackgroundColor(r3);
        invalidateSelf();
    }

    public void setCenterRadius(float r3) {
        this.mRing.setCenterRadius(r3);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter r3) {
        this.mRing.setColorFilter(r3);
        invalidateSelf();
    }

    public void setColorSchemeColors(@NonNull int... r3) {
        this.mRing.setColors(r3);
        this.mRing.setColorIndex(0);
        invalidateSelf();
    }

    public void setProgressRotation(float r3) {
        this.mRing.setRotation(r3);
        invalidateSelf();
    }

    public void setStartEndTrim(float r3, float r4) {
        this.mRing.setStartTrim(r3);
        this.mRing.setEndTrim(r4);
        invalidateSelf();
    }

    public void setStrokeCap(@NonNull Paint.Cap r3) {
        this.mRing.setStrokeCap(r3);
        invalidateSelf();
    }

    public void setStrokeWidth(float r3) {
        this.mRing.setStrokeWidth(r3);
        invalidateSelf();
    }

    public void setStyle(int r4) {
        if (r4 != 0) goto L4;
        setSizeParameters(CENTER_RADIUS_LARGE, STROKE_WIDTH_LARGE, 12.0f, 6.0f);
    L5:
        invalidateSelf();
        return;
    L4:
        setSizeParameters(CENTER_RADIUS, STROKE_WIDTH, 10.0f, 5.0f);
        goto L5
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.mAnimator.cancel();
        this.mRing.storeOriginals();
        if (this.mRing.getEndTrim() == this.mRing.getStartTrim()) goto L6;
        this.mFinishing = true;
        this.mAnimator.setDuration(666);
        this.mAnimator.start();
        return;
    L6:
        this.mRing.setColorIndex(0);
        this.mRing.resetOriginals();
        this.mAnimator.setDuration(1332);
        this.mAnimator.start();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.mAnimator.cancel();
        setRotation(0.0f);
        this.mRing.setShowArrow(false);
        this.mRing.setColorIndex(0);
        this.mRing.resetOriginals();
        invalidateSelf();
    }

    void updateRingColor(float r3, Ring r4) {
        if (r3 <= 0.75f) goto L6;
        r4.setColor(evaluateColorChange((r3 - 0.75f) / 0.25f, r4.getStartingColor(), r4.getNextColor()));
        return;
    L6:
        r4.setColor(r4.getStartingColor());
    }
}
