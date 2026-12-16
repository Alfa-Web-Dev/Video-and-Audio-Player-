package com.facebook.ads.redexgen.X;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ox, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2328ox {
    public static String[] A00;
    public static final AtomicReference<InterfaceC2327ow> A01 = null;

    static {
        A00 = new String[]{"XnOcKNlJJ8CDQQR", "VGhv6FkZrITxQRu9gbMUemqcetkh7B5f", "vVz2BTpV32jHfI", "d8hV", "Sy49NQqrKXgvTEWwSBtXX6HecYQBIBGU", "Db46iG0BOxvexN4G9aNEWNZ9mU0XJx13", "mKukGrwwCcIhJco4KmzrvmgYUSCtT5hL", "T8hiTRn5Amgadg81lccjSSIUWb1StHzV"};
        A01 = new AtomicReference(null);
    }

    public static InterfaceC2327ow A00() {
        InterfaceC2327ow r3 = A01.get();
        if (A00[5].charAt(26) != '0') goto L5;
        String[] r4 = A00;
        r4[7] = "JAkiPTeS8Sgp4wJmZ2cE1Xuhf0WoAHfE";
        r4[4] = "TWyum6rZOmg61QmMcVNeRxvFtffIUfDC";
        if (r3 != null) goto L10;
        InterfaceC2327ow errorLogger = new G8();
        return errorLogger;
    L10:
        return r3;
    L5:
        throw new RuntimeException();
    }

    public static void A01(InterfaceC2327ow r3) {
        A01.set(r3);
    }
}
