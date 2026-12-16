package com.google.android.material.shape;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class CutCornerTreatment extends CornerTreatment {
    float size;

    public CutCornerTreatment() {
        this.size = -1.0f;
    }

    @Override // com.google.android.material.shape.CornerTreatment
    public void getCornerPath(@NonNull ShapePath r7, float r8, float r9, float r10) {
        r7.reset(0.0f, r10 * r9, 180.0f, 180.0f - r8);
        double r3 = r10;
        double r11 = r9;
        r7.lineTo((float) ((Math.sin(Math.toRadians(r8)) * r3) * r11), (float) ((Math.sin(Math.toRadians(90.0f - r8)) * r3) * r11));
    }

    @Deprecated
    public CutCornerTreatment(float r3) {
        this.size = r3;
    }
}
