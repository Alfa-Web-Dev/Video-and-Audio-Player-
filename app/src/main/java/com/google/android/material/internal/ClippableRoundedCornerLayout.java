package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class ClippableRoundedCornerLayout extends FrameLayout {
    private float cornerRadius;

    @Nullable
    private Path path;

    public ClippableRoundedCornerLayout(@NonNull Context r3) {
        super(r3);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas r3) {
        if (this.path != null) goto L6;
        super.dispatchDraw(r3);
        return;
    L6:
        int r4 = r3.save();
        r3.clipPath(this.path);
        super.dispatchDraw(r3);
        r3.restoreToCount(r4);
    }

    public float getCornerRadius() {
        return this.cornerRadius;
    }

    public void resetClipBoundsAndCornerRadius() {
        this.path = null;
        this.cornerRadius = 0.0f;
        invalidate();
    }

    public void updateClipBoundsAndCornerRadius(@NonNull Rect r8, float r9) {
        updateClipBoundsAndCornerRadius(r8.left, r8.top, r8.right, r8.bottom, r9);
    }

    public void updateCornerRadius(float r8) {
        updateClipBoundsAndCornerRadius(getLeft(), getTop(), getRight(), getBottom(), r8);
    }

    public ClippableRoundedCornerLayout(@NonNull Context r3, @Nullable AttributeSet r4) {
        super(r3, r4);
    }

    public void updateClipBoundsAndCornerRadius(float r3, float r4, float r5, float r6, float r7) {
        updateClipBoundsAndCornerRadius(new RectF(r3, r4, r5, r6), r7);
    }

    public ClippableRoundedCornerLayout(@NonNull Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
    }

    public void updateClipBoundsAndCornerRadius(@NonNull RectF r3, float r4) {
        if (this.path != null) goto L5;
        this.path = new Path();
    L5:
        this.cornerRadius = r4;
        this.path.reset();
        this.path.addRoundRect(r3, r4, r4, Path.Direction.CW);
        this.path.close();
        invalidate();
    }
}
