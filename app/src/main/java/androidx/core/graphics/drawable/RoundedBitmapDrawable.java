package androidx.core.graphics.drawable;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: classes.dex */
public abstract class RoundedBitmapDrawable extends Drawable {
    private static final int DEFAULT_PAINT_FLAGS = 3;
    private boolean mApplyGravity;
    final Bitmap mBitmap;
    private int mBitmapHeight;
    private final BitmapShader mBitmapShader;
    private int mBitmapWidth;
    private float mCornerRadius;
    final Rect mDstRect;
    private final RectF mDstRectF;
    private int mGravity;
    private boolean mIsCircular;
    private final Paint mPaint;
    private final Matrix mShaderMatrix;
    private int mTargetDensity;

    RoundedBitmapDrawable(Resources r3, Bitmap r4) {
        this.mTargetDensity = 160;
        this.mGravity = Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE;
        this.mPaint = new Paint(3);
        this.mShaderMatrix = new Matrix();
        this.mDstRect = new Rect();
        this.mDstRectF = new RectF();
        this.mApplyGravity = true;
        if (r3 == null) goto L5;
        this.mTargetDensity = r3.getDisplayMetrics().densityDpi;
    L5:
        this.mBitmap = r4;
        if (r4 == null) goto L9;
        computeBitmapSize();
        Shader.TileMode r5 = Shader.TileMode.CLAMP;
        this.mBitmapShader = new BitmapShader(r4, r5, r5);
        return;
    L9:
        this.mBitmapHeight = -1;
        this.mBitmapWidth = -1;
        this.mBitmapShader = null;
    }

    private void computeBitmapSize() {
        this.mBitmapWidth = this.mBitmap.getScaledWidth(this.mTargetDensity);
        this.mBitmapHeight = this.mBitmap.getScaledHeight(this.mTargetDensity);
    }

    private static boolean isGreaterThanZero(float r3) {
        if (r3 <= 0.05f) goto L6;
        return true;
    L6:
        return false;
    }

    private void updateCircularCornerRadius() {
        this.mCornerRadius = Math.min(this.mBitmapHeight, this.mBitmapWidth) / 2;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas r5) {
        Bitmap r3 = this.mBitmap;
        if (r3 != null) goto L5;
        return;
    L5:
        updateDstRect();
        if (this.mPaint.getShader() != null) goto L9;
        r5.drawBitmap(r3, null, this.mDstRect, this.mPaint);
        return;
    L9:
        RectF r4 = this.mDstRectF;
        float r6 = this.mCornerRadius;
        r5.drawRoundRect(r4, r6, r6, this.mPaint);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.mPaint.getAlpha();
    }

    @Nullable
    public final Bitmap getBitmap() {
        return this.mBitmap;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.mPaint.getColorFilter();
    }

    public float getCornerRadius() {
        return this.mCornerRadius;
    }

    public int getGravity() {
        return this.mGravity;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.mBitmapHeight;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.mBitmapWidth;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        if (this.mGravity == 119) goto L5;
    L18:
        return -3;
    L5:
        if (this.mIsCircular == true) goto L18;
        Bitmap r3 = this.mBitmap;
        if (r3 == null) goto L18;
        if (r3.hasAlpha() == true) goto L18;
        if (this.mPaint.getAlpha() < 255) goto L18;
        if (isGreaterThanZero(this.mCornerRadius) == true) goto L18;
        return -1;
    }

    @NonNull
    public final Paint getPaint() {
        return this.mPaint;
    }

    void gravityCompatApply(int r3, int r4, int r5, Rect r6, Rect r7) {
        throw new UnsupportedOperationException();
    }

    public boolean hasAntiAlias() {
        return this.mPaint.isAntiAlias();
    }

    public boolean hasMipMap() {
        throw new UnsupportedOperationException();
    }

    public boolean isCircular() {
        return this.mIsCircular;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(@NonNull Rect r3) {
        super.onBoundsChange(r3);
        if (this.mIsCircular == false) goto L5;
        updateCircularCornerRadius();
    L5:
        this.mApplyGravity = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int r3) {
        if (r3 == this.mPaint.getAlpha()) goto L6;
        this.mPaint.setAlpha(r3);
        invalidateSelf();
        return;
    }

    public void setAntiAlias(boolean r3) {
        this.mPaint.setAntiAlias(r3);
        invalidateSelf();
    }

    public void setCircular(boolean r3) {
        this.mIsCircular = r3;
        this.mApplyGravity = true;
        if (r3 == false) goto L6;
        updateCircularCornerRadius();
        this.mPaint.setShader(this.mBitmapShader);
        invalidateSelf();
        return;
    L6:
        setCornerRadius(0.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter r3) {
        this.mPaint.setColorFilter(r3);
        invalidateSelf();
    }

    public void setCornerRadius(float r3) {
        if (this.mCornerRadius != r3) goto L5;
        return;
    L5:
        this.mIsCircular = false;
        if (isGreaterThanZero(r3) == false) goto L8;
        this.mPaint.setShader(this.mBitmapShader);
    L9:
        this.mCornerRadius = r3;
        invalidateSelf();
        return;
    L8:
        this.mPaint.setShader(null);
        goto L9
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean r3) {
        this.mPaint.setDither(r3);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean r3) {
        this.mPaint.setFilterBitmap(r3);
        invalidateSelf();
    }

    public void setGravity(int r3) {
        if (this.mGravity == r3) goto L6;
        this.mGravity = r3;
        this.mApplyGravity = true;
        invalidateSelf();
        return;
    }

    public void setMipMap(boolean r3) {
        throw new UnsupportedOperationException();
    }

    public void setTargetDensity(@NonNull Canvas r3) {
        setTargetDensity(r3.getDensity());
    }

    void updateDstRect() {
        if (this.mApplyGravity == false) goto L14;
        if (this.mIsCircular == false) goto L7;
        int r5 = Math.min(this.mBitmapWidth, this.mBitmapHeight);
        RoundedBitmapDrawable r3 = this;
        r3.gravityCompatApply(this.mGravity, r5, r5, getBounds(), this.mDstRect);
        int r4 = Math.min(r3.mDstRect.width(), r3.mDstRect.height());
        r3.mDstRect.inset(Math.max(0, (r3.mDstRect.width() - r4) / 2), Math.max(0, (r3.mDstRect.height() - r4) / 2));
        r3.mCornerRadius = r4 * 0.5f;
    L8:
        r3.mDstRectF.set(r3.mDstRect);
        if (r3.mBitmapShader == null) goto L11;
        Matrix r6 = r3.mShaderMatrix;
        RectF r7 = r3.mDstRectF;
        r6.setTranslate(r7.left, r7.top);
        r3.mShaderMatrix.preScale(r3.mDstRectF.width() / r3.mBitmap.getWidth(), r3.mDstRectF.height() / r3.mBitmap.getHeight());
        r3.mBitmapShader.setLocalMatrix(r3.mShaderMatrix);
        r3.mPaint.setShader(r3.mBitmapShader);
    L11:
        r3.mApplyGravity = false;
        return;
    L7:
        r3 = this;
        r3.gravityCompatApply(r3.mGravity, r3.mBitmapWidth, r3.mBitmapHeight, getBounds(), r3.mDstRect);
        goto L8
    }

    public void setTargetDensity(@NonNull DisplayMetrics r3) {
        setTargetDensity(r3.densityDpi);
    }

    public void setTargetDensity(int r3) {
        if (this.mTargetDensity == r3) goto L11;
        if (r3 != 0) goto L6;
        r3 = 160;
    L6:
        this.mTargetDensity = r3;
        if (this.mBitmap == null) goto L9;
        computeBitmapSize();
    L9:
        invalidateSelf();
        return;
    }
}
