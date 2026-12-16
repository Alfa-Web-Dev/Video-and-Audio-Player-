package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class VZ<K0> {
    public static byte[] A00;
    public static String[] A01;

    public static String A01(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        byte r3 = r7[r8];
        if (A01[6].length() == 27) goto L9;
        A01[3] = "8bYxTqf7QMllR5OEDQwe";
        r7[r8] = (byte) ((r3 ^ r6) ^ 35);
        r8 = r8 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A02() {
        A00 = new byte[]{33, 60, 52, 33, 39, 48, 33, 32, 18, 37, 40, 49, 33, 55, 20, 33, 54, 15, 33, 61};
    }

    public abstract <K extends K0, V> Map<K, Collection<V>> A04();

    static {
        A01 = new String[]{"NCmgtE7mLsHswiI1KU1fD79FtmEU6NCc", "PIzQSysLlo", "9ION7uxlTtvGYi5oQtUEUuvU4tAfjNPf", "dp340J4R6jKwPELw4vlLmhe0ZwjXG0", "HGvj", "yTuerXynFCQ22hCobp3RuVrDx5j1B6Al", "tDGkFewwJ18L", "79dL"};
        A02();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.VZ != com.google.common.collect.MultimapBuilder$MultimapBuilderWithKeys<K0> */
    public VZ() {
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.VZ != com.google.common.collect.MultimapBuilder$MultimapBuilderWithKeys<K0> */
    private final C9Y<K0, Object> A00(final int expectedValuesPerKey) {
        AbstractC1316Vz.A00(expectedValuesPerKey, A01(0, 20, 103));
        return new C4Y(this, expectedValuesPerKey);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.VZ != com.google.common.collect.MultimapBuilder$MultimapBuilderWithKeys<K0> */
    public final C9Y<K0, Object> A03() {
        return A00(2);
    }
}
