package com.google.android.material.transition;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.NonNull;
import androidx.transition.PathMotion;

/* JADX INFO: loaded from: classes4.dex */
public final class MaterialArcMotion extends PathMotion {
    public MaterialArcMotion() {
    }

    private static PointF getControlPoint(float r3, float r4, float r5, float r6) {
        if (r4 <= r6) goto L7;
        return new PointF(r5, r4);
    L7:
        return new PointF(r3, r6);
    }

    @Override // androidx.transition.PathMotion
    @NonNull
    public Path getPath(float r3, float r4, float r5, float r6) {
        Path r7 = new Path();
        r7.moveTo(r3, r4);
        PointF r8 = getControlPoint(r3, r4, r5, r6);
        r7.quadTo(r8.x, r8.y, r5, r6);
        return r7;
    }
}
