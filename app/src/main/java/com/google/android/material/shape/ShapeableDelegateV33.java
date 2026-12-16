package com.google.android.material.shape;

import android.view.View;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes4.dex */
@RequiresApi(33)
class ShapeableDelegateV33 extends ShapeableDelegate {
    ShapeableDelegateV33(@NonNull View r3) {
        initMaskOutlineProvider(r3);
    }

    @DoNotInline
    private void initMaskOutlineProvider(View r3) {
        r3.setOutlineProvider(new AnonymousClass1(this));
    }

    @Override // com.google.android.material.shape.ShapeableDelegate
    void invalidateClippingMethod(@NonNull View r3) {
        r3.setClipToOutline(!shouldUseCompatClipping());
        if (shouldUseCompatClipping() == false) goto L6;
        r3.invalidate();
        return;
    L6:
        r3.invalidateOutline();
    }

    @Override // com.google.android.material.shape.ShapeableDelegate
    boolean shouldUseCompatClipping() {
        return this.forceCompatClippingEnabled;
    }
}
