package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final enum TonePolarity extends Enum<TonePolarity> {
    private static final /* synthetic */ TonePolarity[] $VALUES = null;
    public static final TonePolarity DARKER = null;
    public static final TonePolarity FARTHER = null;
    public static final TonePolarity LIGHTER = null;
    public static final TonePolarity NEARER = null;

    static {
        TonePolarity r3 = new TonePolarity("DARKER", 0);
        DARKER = r3;
        TonePolarity r4 = new TonePolarity("LIGHTER", 1);
        LIGHTER = r4;
        TonePolarity r5 = new TonePolarity("NEARER", 2);
        NEARER = r5;
        TonePolarity r6 = new TonePolarity("FARTHER", 3);
        FARTHER = r6;
        $VALUES = new TonePolarity[]{r3, r4, r5, r6};
    }

    private TonePolarity(String r3, int r4) {
        super(r3, r4);
    }

    public static TonePolarity valueOf(String r3) {
        return (TonePolarity) Enum.valueOf(TonePolarity.class, r3);
    }

    public static TonePolarity[] values() {
        return (TonePolarity[]) $VALUES.clone();
    }
}
