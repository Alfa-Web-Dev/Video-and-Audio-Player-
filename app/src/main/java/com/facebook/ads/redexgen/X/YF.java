package com.facebook.ads.redexgen.X;

import com.facebook.debug.log.BLogLevelCallback;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class YF {
    public static boolean A00;
    public static final List<BLogLevelCallback> A01 = null;
    public static volatile YJ A02;
    public static volatile boolean A03;

    static {
        A02 = C06424m.A00();
        A03 = false;
        A00 = false;
        A01 = new ArrayList();
        A02.AKr(5);
        YK.A02(A02);
    }

    public static void A00(@Nullable String r3, String r4) {
        if (A02.ABG(4) == false) goto L6;
        A02.AAX(r3, r4);
        return;
    }

    public static void A01(@Nullable String r3, String r4, Object r5) {
        if (A02.ABG(4) == false) goto L6;
        A00(r3, YH.A0J(r4, r5));
        return;
    }

    public static void A02(@Nullable String r3, String r4, Throwable r5) {
        if (A02.ABG(4) == false) goto L6;
        A02.AAY(r3, r4, r5);
        return;
    }
}
