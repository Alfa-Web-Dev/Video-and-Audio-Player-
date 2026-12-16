package com.google.android.material.shape;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.google.android.material.canvas.CanvasCompat;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public abstract class ShapeableDelegate {
    boolean forceCompatClippingEnabled;
    RectF maskBounds;
    boolean offsetZeroCornerEdgeBoundsEnabled;

    @Nullable
    ShapeAppearanceModel shapeAppearanceModel;
    final Path shapePath;

    public ShapeableDelegate() {
        this.forceCompatClippingEnabled = false;
        this.offsetZeroCornerEdgeBoundsEnabled = false;
        this.maskBounds = new RectF();
        this.shapePath = new Path();
    }

    @NonNull
    public static ShapeableDelegate create(@NonNull View r3) {
        if (Build.VERSION.SDK_INT < 33) goto L7;
        return new ShapeableDelegateV33(r3);
    L7:
        return new ShapeableDelegateV22(r3);
    }

    private boolean isMaskBoundsValid() {
        RectF r3 = this.maskBounds;
        if (r3.left <= r3.right) goto L5;
        return false;
    L5:
        if (r3.top > r3.bottom) goto L10;
        return true;
    L10:
        return false;
    }

    private void updateShapePath() {
        if (isMaskBoundsValid() == true) goto L5;
        return;
    L5:
        if (this.shapeAppearanceModel == null) goto L9;
        ShapeAppearancePathProvider.getInstance().calculatePath(this.shapeAppearanceModel, 1.0f, this.maskBounds, this.shapePath);
        return;
    }

    abstract void invalidateClippingMethod(@NonNull View r3);

    public boolean isForceCompatClippingEnabled() {
        return this.forceCompatClippingEnabled;
    }

    public void maybeClip(@NonNull Canvas r3, @NonNull CanvasCompat.CanvasOperation r4) {
        if (shouldUseCompatClipping() == true) goto L5;
    L8:
        r4.run(r3);
        return;
    L5:
        if (this.shapePath.isEmpty() == true) goto L8;
        r3.save();
        r3.clipPath(this.shapePath);
        r4.run(r3);
        r3.restore();
    }

    public void onMaskChanged(@NonNull View r3, @NonNull RectF r4) {
        this.maskBounds = r4;
        updateShapePath();
        invalidateClippingMethod(r3);
    }

    public void onShapeAppearanceChanged(@NonNull View r3, @NonNull ShapeAppearanceModel r4) {
        this.shapeAppearanceModel = r4;
        updateShapePath();
        invalidateClippingMethod(r3);
    }

    public void setForceCompatClippingEnabled(@NonNull View r3, boolean r4) {
        if (r4 == this.forceCompatClippingEnabled) goto L6;
        this.forceCompatClippingEnabled = r4;
        invalidateClippingMethod(r3);
        return;
    }

    public void setOffsetZeroCornerEdgeBoundsEnabled(@NonNull View r3, boolean r4) {
        this.offsetZeroCornerEdgeBoundsEnabled = r4;
        invalidateClippingMethod(r3);
    }

    abstract boolean shouldUseCompatClipping();
}
