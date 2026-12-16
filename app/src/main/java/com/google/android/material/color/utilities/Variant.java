package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final enum Variant extends Enum<Variant> {
    private static final /* synthetic */ Variant[] $VALUES = null;
    public static final Variant CONTENT = null;
    public static final Variant EXPRESSIVE = null;
    public static final Variant FIDELITY = null;
    public static final Variant FRUIT_SALAD = null;
    public static final Variant MONOCHROME = null;
    public static final Variant NEUTRAL = null;
    public static final Variant RAINBOW = null;
    public static final Variant TONAL_SPOT = null;
    public static final Variant VIBRANT = null;

    static {
        Variant r3 = new Variant("MONOCHROME", 0);
        MONOCHROME = r3;
        Variant r4 = new Variant("NEUTRAL", 1);
        NEUTRAL = r4;
        Variant r5 = new Variant("TONAL_SPOT", 2);
        TONAL_SPOT = r5;
        Variant r6 = new Variant("VIBRANT", 3);
        VIBRANT = r6;
        Variant r7 = new Variant("EXPRESSIVE", 4);
        EXPRESSIVE = r7;
        Variant r8 = new Variant("FIDELITY", 5);
        FIDELITY = r8;
        Variant r9 = new Variant("CONTENT", 6);
        CONTENT = r9;
        Variant r10 = new Variant("RAINBOW", 7);
        RAINBOW = r10;
        Variant r11 = new Variant("FRUIT_SALAD", 8);
        FRUIT_SALAD = r11;
        $VALUES = new Variant[]{r3, r4, r5, r6, r7, r8, r9, r10, r11};
    }

    private Variant(String r3, int r4) {
        super(r3, r4);
    }

    public static Variant valueOf(String r3) {
        return (Variant) Enum.valueOf(Variant.class, r3);
    }

    public static Variant[] values() {
        return (Variant[]) $VALUES.clone();
    }
}
