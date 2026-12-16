package com.facebook.ads.redexgen.X;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.jl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2013jl {
    public static final ConcurrentHashMap<String, AbstractC1043Ks> A00 = null;

    static {
        A00 = new ConcurrentHashMap();
    }

    public static AbstractC1043Ks A00(String r3) {
        return A00.remove(r3);
    }

    public static void A01(String r3) {
        A00.remove(r3);
    }

    public static void A02(String r3, AbstractC1043Ks r4) {
        A00.put(r3, r4);
    }
}
