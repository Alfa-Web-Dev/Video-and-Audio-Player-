package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(21)
class WrappedDrawableApi21 extends WrappedDrawableApi14 {
    private static final String TAG = "WrappedDrawableApi21";
    private static Method sIsProjectedDrawableMethod;

    WrappedDrawableApi21(Drawable r3) {
        super(r3);
        findAndCacheIsProjectedDrawableMethod();
    }

    private void findAndCacheIsProjectedDrawableMethod() {
        if (sIsProjectedDrawableMethod != null) goto L11;
        sIsProjectedDrawableMethod = Drawable.class.getDeclaredMethod("isProjected", null);     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        Log.w(TAG, "Failed to retrieve Drawable#isProjected() method", e);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    @NonNull
    public Rect getDirtyBounds() {
        return this.mDrawable.getDirtyBounds();
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(@NonNull Outline r3) {
        this.mDrawable.getOutline(r3);
    }

    @Override // androidx.core.graphics.drawable.WrappedDrawableApi14
    protected boolean isCompatTintEnabled() {
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isProjected() {
        Drawable r3 = this.mDrawable;
        if (r3 == null) goto L15;
        Method r4 = sIsProjectedDrawableMethod;
        if (r4 != null) goto L13;
        return false;
    L13:
        return ((Boolean) r4.invoke(r3, null)).booleanValue();
    L9:
        e = move-exception;
        Log.w(TAG, "Error calling Drawable#isProjected() method", e);
        return false;
    L15:
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float r3, float r4) {
        this.mDrawable.setHotspot(r3, r4);
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspotBounds(int r3, int r4, int r5, int r6) {
        this.mDrawable.setHotspotBounds(r3, r4, r5, r6);
    }

    @Override // androidx.core.graphics.drawable.WrappedDrawableApi14, android.graphics.drawable.Drawable
    public boolean setState(@NonNull int[] r3) {
        if (super.setState(r3) == false) goto L6;
        invalidateSelf();
        return true;
    L6:
        return false;
    }

    @Override // androidx.core.graphics.drawable.WrappedDrawableApi14, android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTint(int r3) {
        if (isCompatTintEnabled() == false) goto L6;
        super.setTint(r3);
        return;
    L6:
        this.mDrawable.setTint(r3);
    }

    @Override // androidx.core.graphics.drawable.WrappedDrawableApi14, android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintList(ColorStateList r3) {
        if (isCompatTintEnabled() == false) goto L6;
        super.setTintList(r3);
        return;
    L6:
        this.mDrawable.setTintList(r3);
    }

    @Override // androidx.core.graphics.drawable.WrappedDrawableApi14, android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintMode(@NonNull PorterDuff.Mode r3) {
        if (isCompatTintEnabled() == false) goto L6;
        super.setTintMode(r3);
        return;
    L6:
        this.mDrawable.setTintMode(r3);
    }

    WrappedDrawableApi21(WrappedDrawableState r3, Resources r4) {
        super(r3, r4);
        findAndCacheIsProjectedDrawableMethod();
    }
}
