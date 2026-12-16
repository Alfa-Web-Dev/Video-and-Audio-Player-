package com.facebook.ads.redexgen.X;

import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.gr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1837gr extends Drawable {
    public static String[] A00;
    public static final double A01 = 0.0d;

    static {
        A00 = new String[]{"YEFrjfwCEWu", "", "GYovhjhdb5Je", "S1Fz", "LeiEw92n2EsObareFd", "xgqXw3gEiUgyln4SIM", "kGClknFKKNldAaaK4EgXWOsNKvCYjz7L", "I70UDyBH67pytg1dUxrP2KgAWNh3bG3K"};
        A01 = Math.cos(Math.toRadians(45.0d));
    }

    public static float A00(float r5, float r6, boolean r7) {
        if (r7 == false) goto L9;
        double r4 = r5;
        if (A00[2].length() == 3) goto L8;
        String[] r3 = A00;
        r3[5] = "P9aPeBSvznAhF57KLP";
        r3[4] = "W3RUpaMuYeMV1XeTAU";
        return (float) (r4 + ((1.0d - A01) * ((double) r6)));
    L8:
        throw new RuntimeException();
    L9:
        return r5;
    }

    public static float A01(float r5, float r6, boolean r7) {
        if (r7 == false) goto L7;
        return (float) (((double) (1.5f * r5)) + ((1.0d - A01) * ((double) r6)));
    L7:
        return 1.5f * r5;
    }
}
