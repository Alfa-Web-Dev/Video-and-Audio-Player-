package com.google.android.material.shape;

import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
class ShapeableDelegateV14 extends ShapeableDelegate {
    ShapeableDelegateV14() {
    }

    @Override // com.google.android.material.shape.ShapeableDelegate
    void invalidateClippingMethod(@NonNull View r3) {
        if (this.shapeAppearanceModel != null) goto L5;
        return;
    L5:
        if (this.maskBounds.isEmpty() == false) goto L8;
        return;
    L8:
        if (shouldUseCompatClipping() == false) goto L12;
        r3.invalidate();
        return;
    }

    @Override // com.google.android.material.shape.ShapeableDelegate
    boolean shouldUseCompatClipping() {
        return true;
    }
}
