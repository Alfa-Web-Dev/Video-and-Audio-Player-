package com.google.android.material.shape;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class TriangleEdgeTreatment extends EdgeTreatment {
    private final boolean inside;
    private final float size;

    public TriangleEdgeTreatment(float r3, boolean r4) {
        this.size = r3;
        this.inside = r4;
    }

    @Override // com.google.android.material.shape.EdgeTreatment
    public void getEdgePath(float r4, float r5, float r6, @NonNull ShapePath r7) {
        if (this.inside == false) goto L6;
        r7.lineTo(r5 - (this.size * r6), 0.0f);
        float r3 = this.size;
        r7.lineTo(r5, r3 * r6, (r3 * r6) + r5, 0.0f);
        r7.lineTo(r4, 0.0f);
        return;
    L6:
        float r8 = this.size;
        r7.lineTo(r5 - (r8 * r6), 0.0f, r5, (-r8) * r6);
        r7.lineTo(r5 + (this.size * r6), 0.0f, r4, 0.0f);
    }
}
