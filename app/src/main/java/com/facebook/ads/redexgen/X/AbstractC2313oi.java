package com.facebook.ads.redexgen.X;

import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.oi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2313oi {
    public static final Set<Object> A00 = null;
    public static final AtomicBoolean A01 = null;
    public static final AtomicReference<InterfaceC2311og> A02 = null;

    static {
        A00 = Collections.newSetFromMap(new WeakHashMap());
        A01 = new AtomicBoolean(true);
        A02 = new AtomicReference();
    }

    public static void A00(Throwable r3, Object r4) throws Throwable {
        if (A01.get() == false) goto L8;
        A00.add(r4);
        AbstractC2328ox.A00().ABf(3306, r3);
        InterfaceC2311og contextRepairHelper = A02.get();
        if (contextRepairHelper == null) goto L9;
        contextRepairHelper.AJs(r3, r4);
        return;
    L9:
        return;
    L8:
        throw r3;
    }

    public static void A01(boolean r3, InterfaceC2311og r4) {
        A01.set(r3);
        A02.set(r4);
    }

    public static boolean A02(Object r3) {
        return A00.contains(r3);
    }
}
