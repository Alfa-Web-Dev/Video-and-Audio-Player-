package com.google.android.material.shape;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class EdgeTreatment {
    public EdgeTreatment() {
    }

    boolean forceIntersection() {
        return false;
    }

    @Deprecated
    public void getEdgePath(float r3, float r4, @NonNull ShapePath r5) {
        getEdgePath(r3, r3 / 2.0f, r4, r5);
    }

    public void getEdgePath(float r3, float r4, float r5, @NonNull ShapePath r6) {
        r6.lineTo(r3, 0.0f);
    }
}
