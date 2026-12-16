package com.google.android.material.shape;

import android.graphics.RectF;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class CornerTreatment {
    public CornerTreatment() {
    }

    @Deprecated
    public void getCornerPath(float r3, float r4, @NonNull ShapePath r5) {
    }

    public void getCornerPath(@NonNull ShapePath r3, float r4, float r5, float r6) {
        getCornerPath(r4, r5, r3);
    }

    public void getCornerPath(@NonNull ShapePath r3, float r4, float r5, @NonNull RectF r6, @NonNull CornerSize r7) {
        getCornerPath(r3, r4, r5, r7.getCornerSize(r6));
    }
}
