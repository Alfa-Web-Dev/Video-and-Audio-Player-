package com.airbnb.lottie.model.content;

import com.airbnb.lottie.utils.GammaEvaluator;
import com.airbnb.lottie.utils.MiscUtils;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class GradientColor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f22862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f22863b;

    public GradientColor(float[] r3, int[] r4) {
        this.f22862a = r3;
        this.f22863b = r4;
    }

    private void a(GradientColor r5) {
        int r3 = 0;
    L3:
        int[] r4 = r5.f22863b;
        if (r3 >= r4.length) goto L6;
        this.f22862a[r3] = r5.f22862a[r3];
        this.f22863b[r3] = r4[r3];
        r3 = r3 + 1;
        goto L3
    }

    private int c(float r6) {
        int r3 = Arrays.binarySearch(this.f22862a, r6);
        if (r3 >= 0) goto L5;
        int r4 = -(r3 + 1);
        if (r4 == 0) goto L9;
        int[] r5 = this.f22863b;
        if (r4 == (r5.length - 1)) goto L13;
        float[] r7 = this.f22862a;
        int r8 = r4 - 1;
        float r9 = r7[r8];
        return GammaEvaluator.c((r6 - r9) / (r7[r4] - r9), r5[r8], r5[r4]);
    L13:
        return r5[r5.length - 1];
    L9:
        return this.f22863b[0];
    L5:
        return this.f22863b[r3];
    }

    public GradientColor b(float[] r4) {
        int[] r3 = new int[r4.length];
        int r5 = 0;
    L4:
        if (r5 >= r4.length) goto L7;
        r3[r5] = c(r4[r5]);
        r5 = r5 + 1;
        goto L4
    L7:
        return new GradientColor(r4, r3);
    }

    public int[] d() {
        return this.f22863b;
    }

    public float[] e() {
        return this.f22862a;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L15:
        return false;
    L8:
        if (getClass() != r5.getClass()) goto L15;
        GradientColor r6 = (GradientColor) r5;
        if (Arrays.equals(this.f22862a, r6.f22862a) == false) goto L15;
        if (Arrays.equals(this.f22863b, r6.f22863b) == false) goto L15;
        return true;
    }

    public int f() {
        return this.f22863b.length;
    }

    public void g(GradientColor r5, GradientColor r6, float r7) {
        if (r5.equals(r6) == false) goto L7;
        a(r5);
        return;
    L7:
        if (r7 > 0.0f) goto L11;
        a(r5);
        return;
    L11:
        if (r7 < 1.0f) goto L15;
        a(r6);
        return;
    L15:
        if (r5.f22863b.length != r6.f22863b.length) goto L26;
        int r3 = 0;
    L17:
        int[] r4 = r5.f22863b;
        if (r3 >= r4.length) goto L20;
        this.f22862a[r3] = MiscUtils.i(r5.f22862a[r3], r6.f22862a[r3], r7);
        this.f22863b[r3] = GammaEvaluator.c(r7, r5.f22863b[r3], r6.f22863b[r3]);
        r3 = r3 + 1;
        goto L17
    L20:
        int r8 = r4.length;
    L21:
        float[] r9 = this.f22862a;
        if (r8 >= r9.length) goto L24;
        int[] r10 = r5.f22863b;
        r9[r8] = r9[r10.length - 1];
        int[] r11 = this.f22863b;
        r11[r8] = r11[r10.length - 1];
        r8 = r8 + 1;
        goto L21
    L24:
        return;
    L26:
        throw new IllegalArgumentException("Cannot interpolate between gradients. Lengths vary (" + r5.f22863b.length + " vs " + r6.f22863b.length + ")");
    }

    public int hashCode() {
        return (Arrays.hashCode(this.f22862a) * 31) + Arrays.hashCode(this.f22863b);
    }
}
