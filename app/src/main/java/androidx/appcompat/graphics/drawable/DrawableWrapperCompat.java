package androidx.appcompat.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.drawable.DrawableCompat;

/* JADX INFO: loaded from: classes.dex */
public class DrawableWrapperCompat extends Drawable implements Drawable.Callback {
    private Drawable mDrawable;

    public DrawableWrapperCompat(Drawable r3) {
        setDrawable(r3);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas r3) {
        this.mDrawable.draw(r3);
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        return this.mDrawable.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable getCurrent() {
        return this.mDrawable.getCurrent();
    }

    @Nullable
    public Drawable getDrawable() {
        return this.mDrawable;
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
    public boolean getPadding(Rect r3) {
        return this.mDrawable.getPadding(r3);
    }

    @Override // android.graphics.drawable.Drawable
    public int[] getState() {
        return this.mDrawable.getState();
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        return this.mDrawable.getTransparentRegion();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable r3) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return DrawableCompat.isAutoMirrored(this.mDrawable);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.mDrawable.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        this.mDrawable.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect r3) {
        this.mDrawable.setBounds(r3);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int r3) {
        return this.mDrawable.setLevel(r3);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable r3, Runnable r4, long r5) {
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

    public void setDrawable(@Nullable Drawable r3) {
        Drawable r4 = this.mDrawable;
        if (r4 == null) goto L5;
        r4.setCallback(null);
    L5:
        this.mDrawable = r3;
        if (r3 == null) goto L9;
        r3.setCallback(this);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean r3) {
        this.mDrawable.setFilterBitmap(r3);
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float r3, float r4) {
        DrawableCompat.setHotspot(this.mDrawable, r3, r4);
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspotBounds(int r3, int r4, int r5, int r6) {
        DrawableCompat.setHotspotBounds(this.mDrawable, r3, r4, r5, r6);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setState(int[] r3) {
        return this.mDrawable.setState(r3);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int r3) {
        DrawableCompat.setTint(this.mDrawable, r3);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList r3) {
        DrawableCompat.setTintList(this.mDrawable, r3);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode r3) {
        DrawableCompat.setTintMode(this.mDrawable, r3);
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

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable r3, Runnable r4) {
        unscheduleSelf(r4);
    }
}
