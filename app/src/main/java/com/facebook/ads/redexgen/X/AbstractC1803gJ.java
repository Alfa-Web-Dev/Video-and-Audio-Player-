package com.facebook.ads.redexgen.X;

import java.util.concurrent.atomic.AtomicBoolean;
import javax.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.gJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1803gJ {

    @Nullable
    public static HandlerC1802gI A00;
    public static final AtomicBoolean A01 = null;

    static {
        A01 = new AtomicBoolean();
    }

    public static HandlerC1802gI A00(C0951Hb r3) {
        if (A00 != null) goto L6;
        A00 = new HandlerC1802gI(r3);
    L6:
        return A00;
    }

    public static void A01(C0951Hb r3) {
        if (AbstractC2208my.A0M(r3) == false) goto L6;
        A03(r3);
        return;
    }

    public static void A02(C0951Hb r3) {
        if (AbstractC2208my.A0L(r3) == false) goto L6;
        A03(r3);
        return;
    }

    public static void A03(C0951Hb r3) {
        if (A01.compareAndSet(false, true) == false) goto L6;
        ExecutorC2421qV.A01.execute(new JY(r3));
        return;
    }
}
