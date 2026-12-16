package androidx.cardview.widget;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import androidx.annotation.Nullable;
import androidx.cardview.R;

/* JADX INFO: loaded from: classes.dex */
class RoundRectDrawableWithShadow extends Drawable {
    private static final double COS_45 = 0.0d;
    private static final float SHADOW_MULTIPLIER = 1.5f;
    static RoundRectHelper sRoundRectHelper;
    private boolean mAddPaddingForCorners;
    private ColorStateList mBackground;
    private final RectF mCardBounds;
    private float mCornerRadius;
    private Paint mCornerShadowPaint;
    private Path mCornerShadowPath;
    private boolean mDirty;
    private Paint mEdgeShadowPaint;
    private final int mInsetShadow;
    private Paint mPaint;
    private boolean mPrintedShadowClipWarning;
    private float mRawMaxShadowSize;
    private float mRawShadowSize;
    private final int mShadowEndColor;
    private float mShadowSize;
    private final int mShadowStartColor;

    interface RoundRectHelper {
        void drawRoundRect(Canvas r3, RectF r4, float r5, Paint r6);
    }

    static {
        COS_45 = Math.cos(Math.toRadians(45.0d));
    }

    RoundRectDrawableWithShadow(Resources r3, ColorStateList r4, float r5, float r6, float r7) {
        this.mDirty = true;
        this.mAddPaddingForCorners = true;
        this.mPrintedShadowClipWarning = false;
        this.mShadowStartColor = r3.getColor(R.color.cardview_shadow_start_color);
        this.mShadowEndColor = r3.getColor(R.color.cardview_shadow_end_color);
        this.mInsetShadow = r3.getDimensionPixelSize(R.dimen.cardview_compat_inset_shadow);
        this.mPaint = new Paint(5);
        setBackground(r4);
        Paint r8 = new Paint(5);
        this.mCornerShadowPaint = r8;
        r8.setStyle(Paint.Style.FILL);
        this.mCornerRadius = (int) (r5 + 0.5f);
        this.mCardBounds = new RectF();
        Paint r9 = new Paint(this.mCornerShadowPaint);
        this.mEdgeShadowPaint = r9;
        r9.setAntiAlias(false);
        setShadowSize(r6, r7);
    }

    private void buildComponents(Rect r7) {
        float r3 = this.mRawMaxShadowSize;
        float r4 = SHADOW_MULTIPLIER * r3;
        this.mCardBounds.set(r7.left + r3, r7.top + r4, r7.right - r3, r7.bottom - r4);
        buildShadowCorners();
    }

    private void buildShadowCorners() {
        float r3 = this.mCornerRadius;
        RectF r4 = new RectF(-r3, -r3, r3, r3);
        RectF r5 = new RectF(r4);
        float r6 = this.mShadowSize;
        r5.inset(-r6, -r6);
        Path r7 = this.mCornerShadowPath;
        if (r7 != null) goto L5;
        this.mCornerShadowPath = new Path();
    L6:
        this.mCornerShadowPath.setFillType(Path.FillType.EVEN_ODD);
        this.mCornerShadowPath.moveTo(-this.mCornerRadius, 0.0f);
        this.mCornerShadowPath.rLineTo(-this.mShadowSize, 0.0f);
        this.mCornerShadowPath.arcTo(r5, 180.0f, 90.0f, false);
        this.mCornerShadowPath.arcTo(r4, 270.0f, -90.0f, false);
        this.mCornerShadowPath.close();
        float r8 = this.mCornerRadius;
        float r9 = r8 / (this.mShadowSize + r8);
        Paint r10 = this.mCornerShadowPaint;
        float r11 = this.mCornerRadius + this.mShadowSize;
        int r12 = this.mShadowStartColor;
        Shader.TileMode r21 = Shader.TileMode.CLAMP;
        r10.setShader(new RadialGradient(0.0f, 0.0f, r11, new int[]{r12, r12, this.mShadowEndColor}, new float[]{0.0f, r9, 1.0f}, r21));
        Paint r13 = this.mEdgeShadowPaint;
        float r14 = this.mCornerRadius;
        float r15 = this.mShadowSize;
        float r16 = (-r14) + r15;
        float r18 = (-r14) - r15;
        int r17 = this.mShadowStartColor;
        r13.setShader(new LinearGradient(0.0f, r16, 0.0f, r18, new int[]{r17, r17, this.mShadowEndColor}, new float[]{0.0f, 0.5f, 1.0f}, r21));
        this.mEdgeShadowPaint.setAntiAlias(false);
        return;
    L5:
        r7.reset();
        goto L6
    }

    static float calculateHorizontalPadding(float r6, float r7, boolean r8) {
        if (r8 == true) goto L4;
        return r6;
    L4:
        return (float) (((double) r6) + ((1.0d - COS_45) * ((double) r7)));
    }

    static float calculateVerticalPadding(float r6, float r7, boolean r8) {
        if (r8 == false) goto L7;
        return (float) (((double) (r6 * SHADOW_MULTIPLIER)) + ((1.0d - COS_45) * ((double) r7)));
    L7:
        return r6 * SHADOW_MULTIPLIER;
    }

    private void drawShadow(Canvas r12) {
        float r3 = this.mCornerRadius;
        float r5 = (-r3) - this.mShadowSize;
        float r4 = (r3 + this.mInsetShadow) + (this.mRawShadowSize / 2.0f);
        float r6 = 2.0f * r4;
        if ((this.mCardBounds.width() - r6) <= 0.0f) goto L5;
        boolean r7 = true;
    L7:
        if ((this.mCardBounds.height() - r6) <= 0.0f) goto L9;
        boolean r9 = true;
    L10:
        int r10 = r12.save();
        RectF r8 = this.mCardBounds;
        r12.translate(r8.left + r4, r8.top + r4);
        r12.drawPath(this.mCornerShadowPath, this.mCornerShadowPaint);
        if (r7 == false) goto L13;
        Canvas r11 = r12;
        r11.drawRect(0.0f, r5, this.mCardBounds.width() - r6, -this.mCornerRadius, this.mEdgeShadowPaint);
    L14:
        r11.restoreToCount(r10);
        int r13 = r11.save();
        RectF r14 = this.mCardBounds;
        r11.translate(r14.right - r4, r14.bottom - r4);
        r11.rotate(180.0f);
        r11.drawPath(this.mCornerShadowPath, this.mCornerShadowPaint);
        if (r7 == false) goto L17;
        r11.drawRect(0.0f, r5, this.mCardBounds.width() - r6, (-this.mCornerRadius) + this.mShadowSize, this.mEdgeShadowPaint);
    L17:
        r11.restoreToCount(r13);
        int r15 = r11.save();
        RectF r16 = this.mCardBounds;
        r11.translate(r16.left + r4, r16.bottom - r4);
        r11.rotate(270.0f);
        r11.drawPath(this.mCornerShadowPath, this.mCornerShadowPaint);
        if (r9 == false) goto L20;
        r11.drawRect(0.0f, r5, this.mCardBounds.height() - r6, -this.mCornerRadius, this.mEdgeShadowPaint);
    L20:
        r11.restoreToCount(r15);
        int r17 = r11.save();
        RectF r18 = this.mCardBounds;
        r11.translate(r18.right - r4, r18.top + r4);
        r11.rotate(90.0f);
        r11.drawPath(this.mCornerShadowPath, this.mCornerShadowPaint);
        if (r9 == false) goto L23;
        r11.drawRect(0.0f, r5, this.mCardBounds.height() - r6, -this.mCornerRadius, this.mEdgeShadowPaint);
    L23:
        r11.restoreToCount(r17);
        return;
    L13:
        r11 = r12;
        goto L14
    L9:
        r9 = false;
        goto L10
    L5:
        r7 = false;
        goto L7
    }

    private void setBackground(ColorStateList r4) {
        if (r4 != null) goto L4;
        r4 = ColorStateList.valueOf(0);
    L4:
        this.mBackground = r4;
        this.mPaint.setColor(r4.getColorForState(getState(), this.mBackground.getDefaultColor()));
    }

    private void setShadowSize(float r4, float r5) {
        if (r4 < 0.0f) goto L22;
        if (r5 < 0.0f) goto L20;
        float r6 = toEven(r4);
        float r7 = toEven(r5);
        if (r6 <= r7) goto L13;
        if (this.mPrintedShadowClipWarning == true) goto L11;
        this.mPrintedShadowClipWarning = true;
    L11:
        r6 = r7;
    L13:
        if (this.mRawShadowSize == r6) goto L15;
    L17:
        this.mRawShadowSize = r6;
        this.mRawMaxShadowSize = r7;
        this.mShadowSize = (int) (((r6 * SHADOW_MULTIPLIER) + this.mInsetShadow) + 0.5f);
        this.mDirty = true;
        invalidateSelf();
        return;
    L15:
        if (this.mRawMaxShadowSize != r7) goto L17;
        return;
    L20:
        throw new IllegalArgumentException("Invalid max shadow size " + r5 + ". Must be >= 0");
    L22:
        throw new IllegalArgumentException("Invalid shadow size " + r4 + ". Must be >= 0");
    }

    private int toEven(float r3) {
        int r4 = (int) (r3 + 0.5f);
        if ((r4 % 2) == 1) goto L5;
        return r4;
    L5:
        return r4 - 1;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas r5) {
        if (this.mDirty == false) goto L5;
        buildComponents(getBounds());
        this.mDirty = false;
    L5:
        r5.translate(0.0f, this.mRawShadowSize / 2.0f);
        drawShadow(r5);
        r5.translate(0.0f, (-this.mRawShadowSize) / 2.0f);
        sRoundRectHelper.drawRoundRect(r5, this.mCardBounds, this.mCornerRadius, this.mPaint);
    }

    ColorStateList getColor() {
        return this.mBackground;
    }

    float getCornerRadius() {
        return this.mCornerRadius;
    }

    void getMaxShadowAndCornerPadding(Rect r3) {
        getPadding(r3);
    }

    float getMaxShadowSize() {
        return this.mRawMaxShadowSize;
    }

    float getMinHeight() {
        float r3 = this.mRawMaxShadowSize;
        return (Math.max(r3, (this.mCornerRadius + this.mInsetShadow) + ((r3 * SHADOW_MULTIPLIER) / 2.0f)) * 2.0f) + (((this.mRawMaxShadowSize * SHADOW_MULTIPLIER) + this.mInsetShadow) * 2.0f);
    }

    float getMinWidth() {
        float r3 = this.mRawMaxShadowSize;
        return (Math.max(r3, (this.mCornerRadius + this.mInsetShadow) + (r3 / 2.0f)) * 2.0f) + ((this.mRawMaxShadowSize + this.mInsetShadow) * 2.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect r5) {
        int r3 = (int) Math.ceil(calculateVerticalPadding(this.mRawMaxShadowSize, this.mCornerRadius, this.mAddPaddingForCorners));
        int r4 = (int) Math.ceil(calculateHorizontalPadding(this.mRawMaxShadowSize, this.mCornerRadius, this.mAddPaddingForCorners));
        r5.set(r4, r3, r4, r3);
        return true;
    }

    float getShadowSize() {
        return this.mRawShadowSize;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList r3 = this.mBackground;
        if (r3 == null) goto L7;
        if (r3.isStateful() == false) goto L7;
        return true;
    L7:
        if (super.isStateful() == true) goto L12;
        return false;
    L12:
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect r3) {
        super.onBoundsChange(r3);
        this.mDirty = true;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] r3) {
        ColorStateList r4 = this.mBackground;
        int r5 = r4.getColorForState(r3, r4.getDefaultColor());
        if (this.mPaint.getColor() != r5) goto L6;
        return false;
    L6:
        this.mPaint.setColor(r5);
        this.mDirty = true;
        invalidateSelf();
        return true;
    }

    void setAddPaddingForCorners(boolean r3) {
        this.mAddPaddingForCorners = r3;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int r3) {
        this.mPaint.setAlpha(r3);
        this.mCornerShadowPaint.setAlpha(r3);
        this.mEdgeShadowPaint.setAlpha(r3);
    }

    void setColor(@Nullable ColorStateList r3) {
        setBackground(r3);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter r3) {
        this.mPaint.setColorFilter(r3);
    }

    void setCornerRadius(float r4) {
        if (r4 < 0.0f) goto L10;
        float r5 = (int) (r4 + 0.5f);
        if (this.mCornerRadius != r5) goto L7;
        return;
    L7:
        this.mCornerRadius = r5;
        this.mDirty = true;
        invalidateSelf();
        return;
    L10:
        throw new IllegalArgumentException("Invalid radius " + r4 + ". Must be >= 0");
    }

    void setMaxShadowSize(float r3) {
        setShadowSize(this.mRawShadowSize, r3);
    }

    void setShadowSize(float r3) {
        setShadowSize(r3, this.mRawMaxShadowSize);
    }
}
