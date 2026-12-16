package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.Collection;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0Y, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public abstract class C0Y extends AbstractC05700v {
    public static byte[] A00;
    public static String[] A01;

    public static String A06(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 57);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A07() {
        A00 = new byte[]{-63, -7, -19, -18, -8, -61};
    }

    static {
        A01 = new String[]{"p4G6IChFiN1YlRVXcRHvnoDfdcYXdk4m", "qDKLbm18WUnAbHtOnOqFa8EC8wELOwkL", "HbrrZmoqSsWuBeL2DNY6", "t6OCMUcw4Dky2jOH0SrHrslGw3iwCJ7I", "tYR7Cnk37CgkrvB3pV64", "YfKmN3dH3V2P9WZ4G", "stoUQgnFXCo7NoSp5hffM9rf08oYokie", "74r5lOIBShcOIJyc9zEN"};
        A07();
    }

    public static final <T> int A05(Iterable<? extends T> r3, int r4) {
        C1g.A09(r3, A06(0, 6, 76));
        if ((r3 instanceof Collection) == false) goto L10;
        Collection r5 = (Collection) r3;
        if (A01[3].charAt(28) == '6') goto L9;
        String[] r6 = A01;
        r6[6] = "bp3Xqw7E010zGfgkdZMEgYifLHH7bWdi";
        r6[0] = "r5xcnKC361516P8KXhB2q6WfvbJWaIVh";
        return r5.size();
    L9:
        throw new RuntimeException();
    L10:
        return r4;
    }
}
