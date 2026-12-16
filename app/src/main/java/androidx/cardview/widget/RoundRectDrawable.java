package androidx.cardview.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(21)
class RoundRectDrawable extends Drawable {
    private ColorStateList mBackground;
    private final RectF mBoundsF;
    private final Rect mBoundsI;
    private boolean mInsetForPadding;
    private boolean mInsetForRadius;
    private float mPadding;
    private final Paint mPaint;
    private float mRadius;
    private ColorStateList mTint;
    private PorterDuffColorFilter mTintFilter;
    private PorterDuff.Mode mTintMode;

    RoundRectDrawable(ColorStateList r3, float r4) {
        this.mInsetForPadding = false;
        this.mInsetForRadius = true;
        this.mTintMode = PorterDuff.Mode.SRC_IN;
        this.mRadius = r4;
        this.mPaint = new Paint(5);
        setBackground(r3);
        this.mBoundsF = new RectF();
        this.mBoundsI = new Rect();
    }

    private PorterDuffColorFilter createTintFilter(ColorStateList r3, PorterDuff.Mode r4) {
        if (r3 == null) goto L7;
        if (r4 != null) goto L6;
        return null;
    L6:
        return new PorterDuffColorFilter(r3.getColorForState(getState(), 0), r4);
    L7:
        return null;
    }

    private void setBackground(ColorStateList r4) {
        if (r4 != null) goto L4;
        r4 = ColorStateList.valueOf(0);
    L4:
        this.mBackground = r4;
        this.mPaint.setColor(r4.getColorForState(getState(), this.mBackground.getDefaultColor()));
    }

    private void updateBounds(Rect r6) {
        if (r6 != null) goto L4;
        r6 = getBounds();
    L4:
        this.mBoundsF.set(r6.left, r6.top, r6.right, r6.bottom);
        this.mBoundsI.set(r6);
        if (this.mInsetForPadding == false) goto L8;
        float r7 = RoundRectDrawableWithShadow.calculateVerticalPadding(this.mPadding, this.mRadius, this.mInsetForRadius);
        this.mBoundsI.inset((int) Math.ceil(RoundRectDrawableWithShadow.calculateHorizontalPadding(this.mPadding, this.mRadius, this.mInsetForRadius)), (int) Math.ceil(r7));
        this.mBoundsF.set(this.mBoundsI);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas r5) {
        Paint r3 = this.mPaint;
        if (this.mTintFilter != null) goto L5;
    L7:
        boolean r4 = false;
    L8:
        RectF r6 = this.mBoundsF;
        float r7 = this.mRadius;
        r5.drawRoundRect(r6, r7, r7, r3);
        if (r4 == false) goto L12;
        r3.setColorFilter(null);
        return;
    L12:
        return;
    L5:
        if (r3.getColorFilter() != null) goto L7;
        r3.setColorFilter(this.mTintFilter);
        r4 = true;
        goto L8
    }

    public ColorStateList getColor() {
        return this.mBackground;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline r3) {
        r3.setRoundRect(this.mBoundsI, this.mRadius);
    }

    float getPadding() {
        return this.mPadding;
    }

    public float getRadius() {
        return this.mRadius;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList r3 = this.mTint;
        if (r3 != null) goto L5;
    L6:
        ColorStateList r4 = this.mBackground;
        if (r4 == null) goto L11;
        if (r4.isStateful() == false) goto L11;
        return true;
    L11:
        if (super.isStateful() == true) goto L17;
        return false;
    L17:
        return true;
    L5:
        if (r3.isStateful() == false) goto L6;
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect r3) {
        super.onBoundsChange(r3);
        updateBounds(r3);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] r4) {
        ColorStateList r3 = this.mBackground;
        int r5 = r3.getColorForState(r4, r3.getDefaultColor());
        if (r5 == this.mPaint.getColor()) goto L5;
        boolean r6 = true;
    L6:
        if (r6 == false) goto L8;
        this.mPaint.setColor(r5);
    L8:
        ColorStateList r7 = this.mTint;
        if (r7 == null) goto L14;
        PorterDuff.Mode r8 = this.mTintMode;
        if (r8 == null) goto L14;
        this.mTintFilter = createTintFilter(r7, r8);
        return true;
    L14:
        return r6;
    L5:
        r6 = false;
        goto L6
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int r3) {
        this.mPaint.setAlpha(r3);
    }

    public void setColor(@Nullable ColorStateList r3) {
        setBackground(r3);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter r3) {
        this.mPaint.setColorFilter(r3);
    }

    void setPadding(float r3, boolean r4, boolean r5) {
        if (r3 == this.mPadding) goto L5;
    L9:
        this.mPadding = r3;
        this.mInsetForPadding = r4;
        this.mInsetForRadius = r5;
        updateBounds(null);
        invalidateSelf();
        return;
    L5:
        if (this.mInsetForPadding != r4) goto L9;
        if (this.mInsetForRadius != r5) goto L9;
    }

    void setRadius(float r3) {
        if (r3 != this.mRadius) goto L5;
        return;
    L5:
        this.mRadius = r3;
        updateBounds(null);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList r3) {
        this.mTint = r3;
        this.mTintFilter = createTintFilter(r3, this.mTintMode);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode r3) {
        this.mTintMode = r3;
        this.mTintFilter = createTintFilter(this.mTint, r3);
        invalidateSelf();
    }
}
