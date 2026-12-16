package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
class WrappedDrawableApi14 extends Drawable implements Drawable.Callback, WrappedDrawable, TintAwareDrawable {
    static final PorterDuff.Mode DEFAULT_TINT_MODE = null;
    private boolean mColorFilterSet;
    private int mCurrentColor;
    private PorterDuff.Mode mCurrentMode;
    Drawable mDrawable;
    private boolean mMutated;
    WrappedDrawableState mState;

    static {
        DEFAULT_TINT_MODE = PorterDuff.Mode.SRC_IN;
    }

    WrappedDrawableApi14(@NonNull WrappedDrawableState r3, @Nullable Resources r4) {
        this.mState = r3;
        updateLocalState(r4);
    }

    @NonNull
    private WrappedDrawableState mutateConstantState() {
        return new WrappedDrawableState(this.mState);
    }

    private void updateLocalState(@Nullable Resources r3) {
        WrappedDrawableState r4 = this.mState;
        if (r4 == null) goto L8;
        Drawable.ConstantState r5 = r4.mDrawableState;
        if (r5 == null) goto L9;
        setWrappedDrawable(r5.newDrawable(r3));
        return;
    L9:
        return;
    }

    private boolean updateTint(int[] r5) {
        if (isCompatTintEnabled() == true) goto L5;
        return false;
    L5:
        WrappedDrawableState r3 = this.mState;
        ColorStateList r4 = r3.mTint;
        PorterDuff.Mode r6 = r3.mTintMode;
        if (r4 == null) goto L16;
        if (r6 == null) goto L16;
        int r7 = r4.getColorForState(r5, r4.getDefaultColor());
        if (this.mColorFilterSet == true) goto L11;
    L14:
        setColorFilter(r7, r6);
        this.mCurrentColor = r7;
        this.mCurrentMode = r6;
        this.mColorFilterSet = true;
        return true;
    L11:
        if (r7 != this.mCurrentColor) goto L14;
        if (r6 != this.mCurrentMode) goto L14;
    L17:
        return false;
    L16:
        this.mColorFilterSet = false;
        clearColorFilter();
        goto L17
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas r3) {
        this.mDrawable.draw(r3);
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        int r3 = super.getChangingConfigurations();
        WrappedDrawableState r4 = this.mState;
        if (r4 == null) goto L5;
        int r5 = r4.getChangingConfigurations();
    L7:
        return (r3 | r5) | this.mDrawable.getChangingConfigurations();
    L5:
        r5 = 0;
        goto L7
    }

    @Override // android.graphics.drawable.Drawable
    @Nullable
    public Drawable.ConstantState getConstantState() {
        WrappedDrawableState r3 = this.mState;
        if (r3 != null) goto L5;
        return null;
    L5:
        if (r3.canConstantState() == false) goto L10;
        WrappedDrawableState r4 = this.mState;
        r4.mChangingConfigurations = getChangingConfigurations();
        return this.mState;
    L10:
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    @NonNull
    public Drawable getCurrent() {
        return this.mDrawable.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.mDrawable.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.mDrawable.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    @RequiresApi(23)
    public int getLayoutDirection() {
        return DrawableCompat.getLayoutDirection(this.mDrawable);
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return this.mDrawable.getMinimumHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return this.mDrawable.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.mDrawable.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(@NonNull Rect r3) {
        return this.mDrawable.getPadding(r3);
    }

    @Override // android.graphics.drawable.Drawable
    @NonNull
    public int[] getState() {
        return this.mDrawable.getState();
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        return this.mDrawable.getTransparentRegion();
    }

    @Override // androidx.core.graphics.drawable.WrappedDrawable
    public final Drawable getWrappedDrawable() {
        return this.mDrawable;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@NonNull Drawable r3) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return DrawableCompat.isAutoMirrored(this.mDrawable);
    }

    protected boolean isCompatTintEnabled() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (isCompatTintEnabled() == false) goto L7;
        WrappedDrawableState r3 = this.mState;
        if (r3 == null) goto L7;
        ColorStateList r4 = r3.mTint;
    L8:
        if (r4 == null) goto L12;
        if (r4.isStateful() == false) goto L12;
        return true;
    L12:
        if (this.mDrawable.isStateful() == true) goto L17;
        return false;
    L17:
        return true;
    L7:
        r4 = null;
        goto L8
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        this.mDrawable.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    @NonNull
    public Drawable mutate() {
        if (this.mMutated == false) goto L5;
    L17:
        return this;
    L5:
        if (super.mutate() != this) goto L17;
        this.mState = mutateConstantState();
        Drawable r3 = this.mDrawable;
        if (r3 == null) goto L9;
        r3.mutate();
    L9:
        WrappedDrawableState r4 = this.mState;
        if (r4 == null) goto L16;
        Drawable r5 = this.mDrawable;
        if (r5 == null) goto L14;
        Drawable.ConstantState r6 = r5.getConstantState();
    L15:
        r4.mDrawableState = r6;
        goto L16
    L14:
        r6 = null;
    L16:
        this.mMutated = true;
        goto L17
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect r3) {
        Drawable r4 = this.mDrawable;
        if (r4 == null) goto L6;
        r4.setBounds(r3);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    @RequiresApi(23)
    public boolean onLayoutDirectionChanged(int r3) {
        return DrawableCompat.setLayoutDirection(this.mDrawable, r3);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int r3) {
        return this.mDrawable.setLevel(r3);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(@NonNull Drawable r3, @NonNull Runnable r4, long r5) {
        scheduleSelf(r4, r5);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int r3) {
        this.mDrawable.setAlpha(r3);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean r3) {
        DrawableCompat.setAutoMirrored(this.mDrawable, r3);
    }

    @Override // android.graphics.drawable.Drawable
    public void setChangingConfigurations(int r3) {
        this.mDrawable.setChangingConfigurations(r3);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter r3) {
        this.mDrawable.setColorFilter(r3);
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean r3) {
        this.mDrawable.setDither(r3);
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean r3) {
        this.mDrawable.setFilterBitmap(r3);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setState(@NonNull int[] r3) {
        boolean r4 = this.mDrawable.setState(r3);
        if (updateTint(r3) == true) goto L8;
        if (r4 == true) goto L10;
        return false;
    L10:
        return true;
    L8:
        return true;
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTint(int r3) {
        setTintList(ColorStateList.valueOf(r3));
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintList(ColorStateList r3) {
        this.mState.mTint = r3;
        updateTint(getState());
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintMode(@NonNull PorterDuff.Mode r3) {
        this.mState.mTintMode = r3;
        updateTint(getState());
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean r3, boolean r4) {
        if (super.setVisible(r3, r4) == false) goto L5;
        return true;
    L5:
        if (this.mDrawable.setVisible(r3, r4) == true) goto L11;
        return false;
    L11:
        return true;
    }

    @Override // androidx.core.graphics.drawable.WrappedDrawable
    public final void setWrappedDrawable(Drawable r3) {
        Drawable r4 = this.mDrawable;
        if (r4 == null) goto L5;
        r4.setCallback(null);
    L5:
        this.mDrawable = r3;
        if (r3 == null) goto L10;
        r3.setCallback(this);
        setVisible(r3.isVisible(), true);
        setState(r3.getState());
        setLevel(r3.getLevel());
        setBounds(r3.getBounds());
        WrappedDrawableState r5 = this.mState;
        if (r5 == null) goto L10;
        r5.mDrawableState = r3.getConstantState();
    L10:
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(@NonNull Drawable r3, @NonNull Runnable r4) {
        unscheduleSelf(r4);
    }

    WrappedDrawableApi14(@Nullable Drawable r3) {
        this.mState = mutateConstantState();
        setWrappedDrawable(r3);
    }
}
