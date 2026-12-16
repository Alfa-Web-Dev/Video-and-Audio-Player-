package com.facebook.ads.redexgen.X;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9Z, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C9Z<V> implements W8<List<V>>, Serializable {
    public static byte[] A01;
    public static String[] A02;
    public final int A00;

    public static String A00(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A01, r4, r4 + r5);
        int r8 = 0;
    L3:
        int r3 = r7.length;
        if (A02[7].length() != 12) goto L6;
        A02[7] = "3eQarWo70slw";
        if (r8 >= r3) goto L11;
        r7[r8] = (byte) ((r7[r8] - r6) - 19);
        r8 = r8 + 1;
        goto L3
    L11:
        return new String(r7);
    L6:
        throw new RuntimeException();
    }

    public static void A02() {
        A01 = new byte[]{-85, -66, -74, -85, -87, -70, -85, -86, -100, -89, -78, -69, -85, -71, -106, -85, -72, -111, -85, -65};
    }

    static {
        A02 = new String[]{"iDYYeQ31KU40zvbeJpWTE", "2Vc", "CBNerzMpePj9he9aCflIZ", "WB7bGmKP", "tKWgeM1UCXsJnqBB7iooCi1sjneNsJxw", "BZpcRruJKyqI4tCWv4Jm4koMLnC", "T2RpLGx0zCmkhPaRs29Ow", "cadmNVCsk1fE"};
        A02();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9Z != com.google.common.collect.MultimapBuilder$ArrayListSupplier<V> */
    public C9Z(int expectedValuesPerKey) {
        this.A00 = AbstractC1316Vz.A00(expectedValuesPerKey, A00(0, 20, 51));
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9Z != com.google.common.collect.MultimapBuilder$ArrayListSupplier<V> */
    private final List<V> A01() {
        return new ArrayList(this.A00);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9Z != com.google.common.collect.MultimapBuilder$ArrayListSupplier<V> */
    @Override // com.facebook.ads.redexgen.X.W8
    public final /* bridge */ /* synthetic */ Object get() {
        return A01();
    }
}
