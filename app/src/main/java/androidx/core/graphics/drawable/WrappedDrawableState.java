package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
final class WrappedDrawableState extends Drawable.ConstantState {
    int mChangingConfigurations;
    Drawable.ConstantState mDrawableState;
    ColorStateList mTint;
    PorterDuff.Mode mTintMode;

    WrappedDrawableState(@Nullable WrappedDrawableState r3) {
        this.mTint = null;
        this.mTintMode = WrappedDrawableApi14.DEFAULT_TINT_MODE;
        if (r3 == null) goto L6;
        this.mChangingConfigurations = r3.mChangingConfigurations;
        this.mDrawableState = r3.mDrawableState;
        this.mTint = r3.mTint;
        this.mTintMode = r3.mTintMode;
        return;
    }

    boolean canConstantState() {
        if (this.mDrawableState == null) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        int r3 = this.mChangingConfigurations;
        Drawable.ConstantState r4 = this.mDrawableState;
        if (r4 == null) goto L5;
        int r5 = r4.getChangingConfigurations();
    L7:
        return r3 | r5;
    L5:
        r5 = 0;
        goto L7
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    @NonNull
    public Drawable newDrawable() {
        return newDrawable(null);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    @NonNull
    public Drawable newDrawable(@Nullable Resources r3) {
        return new WrappedDrawableApi21(this, r3);
    }
}
