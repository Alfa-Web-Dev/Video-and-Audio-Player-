package com.facebook.ads.redexgen.X;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.jm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2014jm {
    public static final ConcurrentHashMap<String, C1039Ko> A00 = null;

    static {
        A00 = new ConcurrentHashMap();
    }

    public static C1039Ko A00(String r3) {
        return A00.remove(r3);
    }

    public static void A01(String r3) {
        A00.remove(r3);
    }

    public static void A02(String r3, C1039Ko r4) {
        A00.put(r3, r4);
    }
}
