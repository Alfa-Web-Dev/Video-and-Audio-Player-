package com.facebook.ads.redexgen.X;

import android.app.Activity;
import android.content.Context;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.jn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2015jn {
    public C2015jn() {
    }

    public static InterfaceC1642df A00(Context r3, InterfaceC2099lC r4) {
        return A01(r3, r4, null);
    }

    public static InterfaceC1642df A01(Context r3, InterfaceC2099lC r4, String r5) {
        C0951Hb sdkContext = A09(r3);
        InterfaceC1646dj r6 = r4.A8n(sdkContext);
        if (r6 == null) goto L9;
        if (r5 == null) goto L10;
        return r6.ADD(r5);
    L10:
        return r6.ADC();
    L9:
        return new C1082Mi();
    }

    public static C0952Hc A02(Activity r3) {
        return new C0952Hc(r3, A0A(), A00(r3, A0A()));
    }

    public static C0952Hc A03(Context r3) {
        return new C0952Hc(r3, A0A(), new C1082Mi());
    }

    public static C0952Hc A04(Context r3) {
        if (C2205mv.A0v(r3) == false) goto L7;
        return new C0952Hc(r3, A0A(), A00(r3, A0A()));
    L7:
        return A03(r3);
    }

    public static C0952Hc A05(Context r3, String r4) {
        InterfaceC1642df r5 = A01(r3, A0A(), r4);
        r5.AKm(1000);
        return new C0952Hc(r3, A0A(), r5);
    }

    public static C0952Hc A06(Context r3, String r4) {
        return new C0952Hc(r3, A0A(), A01(r3, A0A(), r4));
    }

    public static C0952Hc A07(Context r3, String r4) {
        return new C0952Hc(r3, A0A(), A01(r3, A0A(), r4));
    }

    public static C7C A08(Context r3) {
        return new C7C(r3, A0A(), A0A().A8n(A09(r3)));
    }

    public static C0951Hb A09(Context r3) {
        return new C0951Hb(r3, A0A());
    }

    public static synchronized HA A0A() {
        monitor-enter(C2015jn.class);
        HA r3 = HA.A02();     // Catch: Throwable -> L7
        monitor-exit(C2015jn.class);
        return r3;
    L7:
        th = move-exception;
        throw th;
    }
}
