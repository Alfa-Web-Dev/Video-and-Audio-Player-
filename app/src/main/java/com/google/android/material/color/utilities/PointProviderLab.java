package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class PointProviderLab implements PointProvider {
    public PointProviderLab() {
    }

    @Override // com.google.android.material.color.utilities.PointProvider
    public double distance(double[] r8, double[] r9) {
        double r3 = r8[0] - r9[0];
        double r4 = r8[1] - r9[1];
        double r5 = r8[2] - r9[2];
        return ((r3 * r3) + (r4 * r4)) + (r5 * r5);
    }

    @Override // com.google.android.material.color.utilities.PointProvider
    public double[] fromInt(int r10) {
        double[] r11 = ColorUtils.labFromArgb(r10);
        return new double[]{r11[0], r11[1], r11[2]};
    }

    @Override // com.google.android.material.color.utilities.PointProvider
    public int toInt(double[] r8) {
        return ColorUtils.argbFromLab(r8[0], r8[1], r8[2]);
    }
}
