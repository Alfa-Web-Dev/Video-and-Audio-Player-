package com.google.android.material.shape;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class RoundedCornerTreatment extends CornerTreatment {
    float radius;

    public RoundedCornerTreatment() {
        this.radius = -1.0f;
    }

    @Override // com.google.android.material.shape.CornerTreatment
    public void getCornerPath(@NonNull ShapePath r8, float r9, float r10, float r11) {
        r8.reset(0.0f, r11 * r10, 180.0f, 180.0f - r9);
        float r3 = (r11 * 2.0f) * r10;
        r8.addArc(0.0f, 0.0f, r3, r3, 180.0f, r9);
    }

    @Deprecated
    public RoundedCornerTreatment(float r3) {
        this.radius = r3;
    }
}
