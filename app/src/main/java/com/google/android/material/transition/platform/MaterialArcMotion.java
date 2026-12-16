package com.google.android.material.transition.platform;

import android.graphics.Path;
import android.graphics.PointF;
import android.transition.PathMotion;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes4.dex */
@RequiresApi(21)
public final class MaterialArcMotion extends PathMotion {
    public MaterialArcMotion() {
    }

    private static PointF getControlPoint(float r3, float r4, float r5, float r6) {
        if (r4 <= r6) goto L7;
        return new PointF(r5, r4);
    L7:
        return new PointF(r3, r6);
    }

    @Override // android.transition.PathMotion
    @NonNull
    public Path getPath(float r3, float r4, float r5, float r6) {
        Path r7 = new Path();
        r7.moveTo(r3, r4);
        PointF r8 = getControlPoint(r3, r4, r5, r6);
        r7.quadTo(r8.x, r8.y, r5, r6);
        return r7;
    }
}
