package androidx.vectordrawable.graphics.drawable;

import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.graphics.drawable.TintAwareDrawable;

/* JADX INFO: loaded from: classes2.dex */
abstract class VectorDrawableCommon extends Drawable implements TintAwareDrawable {
    Drawable mDelegateDrawable;

    VectorDrawableCommon() {
    }

    @Override // android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme r3) {
        Drawable r4 = this.mDelegateDrawable;
        if (r4 == null) goto L6;
        DrawableCompat.applyTheme(r4, r3);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public void clearColorFilter() {
        Drawable r3 = this.mDelegateDrawable;
        if (r3 == null) goto L6;
        r3.clearColorFilter();
        return;
    L6:
        super.clearColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable getCurrent() {
        Drawable r3 = this.mDelegateDrawable;
        if (r3 == null) goto L7;
        return r3.getCurrent();
    L7:
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        Drawable r3 = this.mDelegateDrawable;
        if (r3 == null) goto L7;
        return r3.getMinimumHeight();
    L7:
        return super.getMinimumHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        Drawable r3 = this.mDelegateDrawable;
        if (r3 == null) goto L7;
        return r3.getMinimumWidth();
    L7:
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect r3) {
        Drawable r4 = this.mDelegateDrawable;
        if (r4 == null) goto L7;
        return r4.getPadding(r3);
    L7:
        return super.getPadding(r3);
    }

    @Override // android.graphics.drawable.Drawable
    public int[] getState() {
        Drawable r3 = this.mDelegateDrawable;
        if (r3 == null) goto L7;
        return r3.getState();
    L7:
        return super.getState();
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        Drawable r3 = this.mDelegateDrawable;
        if (r3 == null) goto L7;
        return r3.getTransparentRegion();
    L7:
        return super.getTransparentRegion();
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        Drawable r3 = this.mDelegateDrawable;
        if (r3 == null) goto L6;
        DrawableCompat.jumpToCurrentState(r3);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect r3) {
        Drawable r4 = this.mDelegateDrawable;
        if (r4 == null) goto L6;
        r4.setBounds(r3);
        return;
    L6:
        super.onBoundsChange(r3);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int r3) {
        Drawable r4 = this.mDelegateDrawable;
        if (r4 == null) goto L7;
        return r4.setLevel(r3);
    L7:
        return super.onLevelChange(r3);
    }

    @Override // android.graphics.drawable.Drawable
    public void setChangingConfigurations(int r3) {
        Drawable r4 = this.mDelegateDrawable;
        if (r4 == null) goto L6;
        r4.setChangingConfigurations(r3);
        return;
    L6:
        super.setChangingConfigurations(r3);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(int r3, PorterDuff.Mode r4) {
        Drawable r5 = this.mDelegateDrawable;
        if (r5 == null) goto L6;
        r5.setColorFilter(r3, r4);
        return;
    L6:
        super.setColorFilter(r3, r4);
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean r3) {
        Drawable r4 = this.mDelegateDrawable;
        if (r4 == null) goto L6;
        r4.setFilterBitmap(r3);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float r3, float r4) {
        Drawable r5 = this.mDelegateDrawable;
        if (r5 == null) goto L6;
        DrawableCompat.setHotspot(r5, r3, r4);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspotBounds(int r3, int r4, int r5, int r6) {
        Drawable r7 = this.mDelegateDrawable;
        if (r7 == null) goto L6;
        DrawableCompat.setHotspotBounds(r7, r3, r4, r5, r6);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setState(int[] r3) {
        Drawable r4 = this.mDelegateDrawable;
        if (r4 == null) goto L7;
        return r4.setState(r3);
    L7:
        return super.setState(r3);
    }
}
