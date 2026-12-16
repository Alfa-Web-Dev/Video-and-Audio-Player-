package com.google.android.material.shape;

import android.graphics.RectF;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class ClampedCornerSize implements CornerSize {
    private final float target;

    public ClampedCornerSize(float r3) {
        this.target = r3;
    }

    @NonNull
    public static ClampedCornerSize createFromCornerSize(@NonNull AbsoluteCornerSize r3) {
        return new ClampedCornerSize(r3.getCornerSize());
    }

    private static float getMaxCornerSize(@NonNull RectF r3) {
        return Math.min(r3.width() / 2.0f, r3.height() / 2.0f);
    }

    public boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof ClampedCornerSize) == true) goto L9;
        return false;
    L9:
        if (this.target != ((ClampedCornerSize) r4).target) goto L11;
        return true;
    L11:
        return false;
    }

    @Override // com.google.android.material.shape.CornerSize
    public float getCornerSize(@NonNull RectF r3) {
        return Math.min(this.target, getMaxCornerSize(r3));
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.target)});
    }
}
