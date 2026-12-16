package me.zhanghai.android.materialprogressbar;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes7.dex */
abstract class BaseDrawable extends Drawable implements TintableDrawable {
    protected int mAlpha;
    protected ColorFilter mColorFilter;
    private DummyConstantState mConstantState;
    protected PorterDuffColorFilter mTintFilter;
    protected ColorStateList mTintList;
    protected PorterDuff.Mode mTintMode;

    /* JADX INFO: renamed from: me.zhanghai.android.materialprogressbar.BaseDrawable$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private class DummyConstantState extends Drawable.ConstantState {
        final /* synthetic */ BaseDrawable this$0;

        private DummyConstantState(BaseDrawable r3) {
            this.this$0 = r3;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable() {
            return this.this$0;
        }

        /* synthetic */ DummyConstantState(BaseDrawable r3, AnonymousClass1 r4) {
            this(r3);
        }
    }

    BaseDrawable() {
        this.mAlpha = 255;
        this.mTintMode = PorterDuff.Mode.SRC_IN;
        this.mConstantState = new DummyConstantState(this, null);
    }

    private boolean updateTintFilter() {
        ColorStateList r3 = this.mTintList;
        boolean r4 = true;
        if (r3 == null) goto L10;
        if (this.mTintMode == null) goto L10;
        this.mTintFilter = new PorterDuffColorFilter(r3.getColorForState(getState(), 0), this.mTintMode);
        return true;
    L10:
        if (this.mTintFilter != null) goto L13;
        r4 = false;
    L13:
        this.mTintFilter = null;
        return r4;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas r5) {
        Rect r3 = getBounds();
        if (r3.width() != 0) goto L5;
        return;
    L5:
        if (r3.height() == 0) goto L10;
        int r4 = r5.save();
        r5.translate(r3.left, r3.top);
        onDraw(r5, r3.width(), r3.height());
        r5.restoreToCount(r4);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.mAlpha;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.mColorFilter;
    }

    protected ColorFilter getColorFilterForDrawing() {
        ColorFilter r3 = this.mColorFilter;
        if (r3 == null) goto L6;
        return r3;
    L6:
        return this.mTintFilter;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.mConstantState;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList r3 = this.mTintList;
        if (r3 != null) goto L5;
        return false;
    L5:
        if (r3.isStateful() == false) goto L10;
        return true;
    L10:
        return false;
    }

    protected abstract void onDraw(Canvas r3, int r4, int r5);

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] r3) {
        return updateTintFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int r3) {
        if (this.mAlpha == r3) goto L6;
        this.mAlpha = r3;
        invalidateSelf();
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter r3) {
        this.mColorFilter = r3;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable, me.zhanghai.android.materialprogressbar.TintableDrawable
    public void setTint(@ColorInt int r3) {
        setTintList(ColorStateList.valueOf(r3));
    }

    @Override // android.graphics.drawable.Drawable, me.zhanghai.android.materialprogressbar.TintableDrawable
    public void setTintList(@Nullable ColorStateList r3) {
        this.mTintList = r3;
        if (updateTintFilter() == false) goto L6;
        invalidateSelf();
        return;
    }

    @Override // android.graphics.drawable.Drawable, me.zhanghai.android.materialprogressbar.TintableDrawable
    public void setTintMode(@NonNull PorterDuff.Mode r3) {
        this.mTintMode = r3;
        if (updateTintFilter() == false) goto L6;
        invalidateSelf();
        return;
    }
}
