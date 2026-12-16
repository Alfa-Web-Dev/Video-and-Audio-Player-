package androidx.appcompat.graphics.drawable;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.appcompat.R;
import androidx.core.graphics.drawable.DrawableCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public class DrawerArrowDrawable extends Drawable {
    public static final int ARROW_DIRECTION_END = 3;
    public static final int ARROW_DIRECTION_LEFT = 0;
    public static final int ARROW_DIRECTION_RIGHT = 1;
    public static final int ARROW_DIRECTION_START = 2;
    private static final float ARROW_HEAD_ANGLE = 0.0f;
    private float mArrowHeadLength;
    private float mArrowShaftLength;
    private float mBarGap;
    private float mBarLength;
    private int mDirection;
    private float mMaxCutForBarSize;
    private final Paint mPaint;
    private final Path mPath;
    private float mProgress;
    private final int mSize;
    private boolean mSpin;
    private boolean mVerticalMirror;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public @interface ArrowDirection {
    }

    static {
        ARROW_HEAD_ANGLE = (float) Math.toRadians(45.0d);
    }

    public DrawerArrowDrawable(Context r7) {
        Paint r3 = new Paint();
        this.mPaint = r3;
        this.mPath = new Path();
        this.mVerticalMirror = false;
        this.mDirection = 2;
        r3.setStyle(Paint.Style.STROKE);
        r3.setStrokeJoin(Paint.Join.MITER);
        r3.setStrokeCap(Paint.Cap.BUTT);
        r3.setAntiAlias(true);
        TypedArray r8 = r7.getTheme().obtainStyledAttributes(null, R.styleable.DrawerArrowToggle, R.attr.drawerArrowStyle, R.style.Base_Widget_AppCompat_DrawerArrowToggle);
        setColor(r8.getColor(R.styleable.DrawerArrowToggle_color, 0));
        setBarThickness(r8.getDimension(R.styleable.DrawerArrowToggle_thickness, 0.0f));
        setSpinEnabled(r8.getBoolean(R.styleable.DrawerArrowToggle_spinBars, true));
        setGapSize(Math.round(r8.getDimension(R.styleable.DrawerArrowToggle_gapBetweenBars, 0.0f)));
        this.mSize = r8.getDimensionPixelSize(R.styleable.DrawerArrowToggle_drawableSize, 0);
        this.mBarLength = Math.round(r8.getDimension(R.styleable.DrawerArrowToggle_barLength, 0.0f));
        this.mArrowHeadLength = Math.round(r8.getDimension(R.styleable.DrawerArrowToggle_arrowHeadLength, 0.0f));
        this.mArrowShaftLength = r8.getDimension(R.styleable.DrawerArrowToggle_arrowShaftLength, 0.0f);
        r8.recycle();
    }

    private static float lerp(float r3, float r4, float r5) {
        return r3 + ((r4 - r3) * r5);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas r19) {
        Rect r3 = getBounds();
        int r4 = this.mDirection;
        boolean r5 = false;
        if (r4 == 0) goto L13;
        if (r4 != 1) goto L6;
    L12:
        r5 = true;
        goto L13
    L6:
        if (r4 == 3) goto L11;
        if (DrawableCompat.getLayoutDirection(this) != 1) goto L13;
    L11:
        if (DrawableCompat.getLayoutDirection(this) == 0) goto L12;
    L13:
        float r6 = this.mArrowHeadLength;
        float r7 = lerp(this.mBarLength, (float) Math.sqrt((r6 * r6) * 2.0f), this.mProgress);
        float r8 = lerp(this.mBarLength, this.mArrowShaftLength, this.mProgress);
        float r9 = Math.round(lerp(0.0f, this.mMaxCutForBarSize, this.mProgress));
        float r10 = lerp(0.0f, ARROW_HEAD_ANGLE, this.mProgress);
        if (r5 == false) goto L16;
        float r11 = 0.0f;
    L18:
        if (r5 == false) goto L20;
        float r13 = 180.0f;
    L21:
        float r12 = lerp(r11, r13, this.mProgress);
        double r14 = r7;
        double r15 = r10;
        boolean r16 = r5;
        float r17 = Math.round(Math.cos(r15) * r14);
        float r18 = Math.round(r14 * Math.sin(r15));
        this.mPath.rewind();
        float r20 = lerp(this.mBarGap + this.mPaint.getStrokeWidth(), -this.mMaxCutForBarSize, this.mProgress);
        float r21 = (-r8) / 2.0f;
        this.mPath.moveTo(r21 + r9, 0.0f);
        this.mPath.rLineTo(r8 - (r9 * 2.0f), 0.0f);
        this.mPath.moveTo(r21, r20);
        this.mPath.rLineTo(r17, r18);
        this.mPath.moveTo(r21, -r20);
        this.mPath.rLineTo(r17, -r18);
        this.mPath.close();
        r19.save();
        float r22 = this.mPaint.getStrokeWidth();
        float r23 = r3.height() - (3.0f * r22);
        float r24 = this.mBarGap;
        r19.translate(r3.centerX(), ((((int) (r23 - (r24 * 2.0f))) / 4) * 2) + ((r22 * 1.5f) + r24));
        if (this.mSpin == true) goto L24;
        if (r16 == false) goto L30;
        r19.rotate(180.0f);
    L30:
        r19.drawPath(this.mPath, this.mPaint);
        r19.restore();
        return;
    L24:
        if ((this.mVerticalMirror ^ r16) == false) goto L26;
        int r25 = -1;
    L27:
        r19.rotate(r12 * r25);
        goto L30
    L26:
        r25 = 1;
        goto L27
    L20:
        r13 = 0.0f;
        goto L21
    L16:
        r11 = -180.0f;
        goto L18
    }

    public float getArrowHeadLength() {
        return this.mArrowHeadLength;
    }

    public float getArrowShaftLength() {
        return this.mArrowShaftLength;
    }

    public float getBarLength() {
        return this.mBarLength;
    }

    public float getBarThickness() {
        return this.mPaint.getStrokeWidth();
    }

    @ColorInt
    public int getColor() {
        return this.mPaint.getColor();
    }

    public int getDirection() {
        return this.mDirection;
    }

    public float getGapSize() {
        return this.mBarGap;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.mSize;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.mSize;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public final Paint getPaint() {
        return this.mPaint;
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    public float getProgress() {
        return this.mProgress;
    }

    public boolean isSpinEnabled() {
        return this.mSpin;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int r3) {
        if (r3 == this.mPaint.getAlpha()) goto L6;
        this.mPaint.setAlpha(r3);
        invalidateSelf();
        return;
    }

    public void setArrowHeadLength(float r3) {
        if (this.mArrowHeadLength == r3) goto L6;
        this.mArrowHeadLength = r3;
        invalidateSelf();
        return;
    }

    public void setArrowShaftLength(float r3) {
        if (this.mArrowShaftLength == r3) goto L6;
        this.mArrowShaftLength = r3;
        invalidateSelf();
        return;
    }

    public void setBarLength(float r3) {
        if (this.mBarLength == r3) goto L6;
        this.mBarLength = r3;
        invalidateSelf();
        return;
    }

    public void setBarThickness(float r5) {
        if (this.mPaint.getStrokeWidth() == r5) goto L6;
        this.mPaint.setStrokeWidth(r5);
        this.mMaxCutForBarSize = (float) (((double) (r5 / 2.0f)) * Math.cos(ARROW_HEAD_ANGLE));
        invalidateSelf();
        return;
    }

    public void setColor(@ColorInt int r3) {
        if (r3 == this.mPaint.getColor()) goto L6;
        this.mPaint.setColor(r3);
        invalidateSelf();
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter r3) {
        this.mPaint.setColorFilter(r3);
        invalidateSelf();
    }

    public void setDirection(int r3) {
        if (r3 == this.mDirection) goto L6;
        this.mDirection = r3;
        invalidateSelf();
        return;
    }

    public void setGapSize(float r3) {
        if (r3 == this.mBarGap) goto L6;
        this.mBarGap = r3;
        invalidateSelf();
        return;
    }

    public void setProgress(@FloatRange(from = 0.0d, to = 1.0d) float r3) {
        if (this.mProgress == r3) goto L6;
        this.mProgress = r3;
        invalidateSelf();
        return;
    }

    public void setSpinEnabled(boolean r3) {
        if (this.mSpin == r3) goto L6;
        this.mSpin = r3;
        invalidateSelf();
        return;
    }

    public void setVerticalMirror(boolean r3) {
        if (this.mVerticalMirror == r3) goto L6;
        this.mVerticalMirror = r3;
        invalidateSelf();
        return;
    }
}
