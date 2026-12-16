package com.google.android.material.bottomappbar;

import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import com.google.android.material.shape.EdgeTreatment;
import com.google.android.material.shape.ShapePath;

/* JADX INFO: loaded from: classes4.dex */
public class BottomAppBarTopEdgeTreatment extends EdgeTreatment implements Cloneable {
    private static final int ANGLE_LEFT = 180;
    private static final int ANGLE_UP = 270;
    private static final int ARC_HALF = 180;
    private static final int ARC_QUARTER = 90;
    private static final float ROUNDED_CORNER_FAB_OFFSET = 1.75f;
    private float cradleVerticalOffset;
    private float fabCornerSize;
    private float fabDiameter;
    private float fabMargin;
    private float horizontalOffset;
    private float roundedCornerRadius;

    public BottomAppBarTopEdgeTreatment(float r3, float r4, float r5) {
        this.fabCornerSize = -1.0f;
        this.fabMargin = r3;
        this.roundedCornerRadius = r4;
        setCradleVerticalOffset(r5);
        this.horizontalOffset = 0.0f;
    }

    float getCradleVerticalOffset() {
        return this.cradleVerticalOffset;
    }

    @Override // com.google.android.material.shape.EdgeTreatment
    public void getEdgePath(float r23, float r24, float r25, @NonNull ShapePath r26) {
        float r3 = this.fabDiameter;
        if (r3 != 0.0f) goto L6;
        r26.lineTo(r23, 0.0f);
        return;
    L6:
        float r11 = ((this.fabMargin * 2.0f) + r3) / 2.0f;
        float r12 = r25 * this.roundedCornerRadius;
        float r13 = r24 + this.horizontalOffset;
        float r4 = (this.cradleVerticalOffset * r25) + ((1.0f - r25) * r11);
        if ((r4 / r11) < 1.0f) goto L10;
        r26.lineTo(r23, 0.0f);
        return;
    L10:
        float r5 = this.fabCornerSize;
        float r14 = r5 * r25;
        if (r5 != (-1.0f)) goto L13;
    L17:
        boolean r6 = true;
    L16:
        boolean r15 = r6;
        if (r15 == true) goto L20;
        float r7 = ROUNDED_CORNER_FAB_OFFSET;
        float r16 = 0.0f;
    L21:
        float r8 = r11 + r12;
        float r9 = r16 + r12;
        float r10 = (float) Math.sqrt((r8 * r8) - (r9 * r9));
        float r17 = r13 - r10;
        float r18 = r13 + r10;
        float r19 = (float) Math.toDegrees(Math.atan(r10 / r9));
        float r110 = (90.0f - r19) + r7;
        r26.lineTo(r17, 0.0f);
        float r20 = r17 - r12;
        float r21 = r17 + r12;
        float r22 = r12 * 2.0f;
        r26.addArc(r20, 0.0f, r21, r22, 270.0f, r19);
        if (r15 == false) goto L24;
        r26.addArc(r13 - r11, (-r11) - r16, r13 + r11, r11 - r16, 180.0f - r110, (r110 * 2.0f) - 180.0f);
    L25:
        r26.addArc(r18 - r12, 0.0f, r18 + r12, r22, 270.0f - r19, r19);
        r26.lineTo(r23, 0.0f);
        return;
    L24:
        float r27 = this.fabMargin;
        float r111 = r14 * 2.0f;
        float r28 = r27 + r111;
        float r29 = r13 - r11;
        r26.addArc(r29, -(r14 + r27), r28 + r29, r27 + r14, 180.0f - r110, ((r110 * 2.0f) - 180.0f) / 2.0f);
        float r30 = r13 + r11;
        float r31 = this.fabMargin;
        r26.lineTo(r30 - ((r31 / 2.0f) + r14), r31 + r14);
        float r32 = this.fabMargin;
        r26.addArc(r30 - (r111 + r32), -(r14 + r32), r30, r32 + r14, 90.0f, r110 - 90.0f);
        goto L25
    L20:
        r16 = r4;
        r7 = 0.0f;
        goto L21
    L13:
        if (Math.abs((r5 * 2.0f) - r3) < 0.1f) goto L17;
        r6 = false;
        goto L16
    }

    public float getFabCornerRadius() {
        return this.fabCornerSize;
    }

    float getFabCradleMargin() {
        return this.fabMargin;
    }

    float getFabCradleRoundedCornerRadius() {
        return this.roundedCornerRadius;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public float getFabDiameter() {
        return this.fabDiameter;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public float getHorizontalOffset() {
        return this.horizontalOffset;
    }

    void setCradleVerticalOffset(@FloatRange(from = 0.0d) float r3) {
        if (r3 < 0.0f) goto L7;
        this.cradleVerticalOffset = r3;
        return;
    L7:
        throw new IllegalArgumentException("cradleVerticalOffset must be positive.");
    }

    public void setFabCornerSize(float r3) {
        this.fabCornerSize = r3;
    }

    void setFabCradleMargin(float r3) {
        this.fabMargin = r3;
    }

    void setFabCradleRoundedCornerRadius(float r3) {
        this.roundedCornerRadius = r3;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setFabDiameter(float r3) {
        this.fabDiameter = r3;
    }

    void setHorizontalOffset(float r3) {
        this.horizontalOffset = r3;
    }
}
