package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class CorePalette {

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public TonalPalette f34040a1;

    /* JADX INFO: renamed from: a2, reason: collision with root package name */
    public TonalPalette f34041a2;
    public TonalPalette a3;
    public TonalPalette error;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    public TonalPalette f34042n1;

    /* JADX INFO: renamed from: n2, reason: collision with root package name */
    public TonalPalette f34043n2;

    private CorePalette(int r11, boolean r12) {
        Hct r13 = Hct.fromInt(r11);
        double r3 = r13.getHue();
        double r4 = r13.getChroma();
        if (r12 == false) goto L5;
        this.f34040a1 = TonalPalette.fromHueAndChroma(r3, r4);
        this.f34041a2 = TonalPalette.fromHueAndChroma(r3, r4 / 3.0d);
        this.a3 = TonalPalette.fromHueAndChroma(60.0d + r3, r4 / 2.0d);
        this.f34042n1 = TonalPalette.fromHueAndChroma(r3, Math.min(r4 / 12.0d, 4.0d));
        this.f34043n2 = TonalPalette.fromHueAndChroma(r3, Math.min(r4 / 6.0d, 8.0d));
    L6:
        this.error = TonalPalette.fromHueAndChroma(25.0d, 84.0d);
        return;
    L5:
        this.f34040a1 = TonalPalette.fromHueAndChroma(r3, Math.max(48.0d, r4));
        this.f34041a2 = TonalPalette.fromHueAndChroma(r3, 16.0d);
        this.a3 = TonalPalette.fromHueAndChroma(60.0d + r3, 24.0d);
        this.f34042n1 = TonalPalette.fromHueAndChroma(r3, 4.0d);
        this.f34043n2 = TonalPalette.fromHueAndChroma(r3, 8.0d);
        goto L6
    }

    public static CorePalette contentOf(int r3) {
        return new CorePalette(r3, true);
    }

    public static CorePalette of(int r3) {
        return new CorePalette(r3, false);
    }
}
