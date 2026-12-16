package com.facebook.ads.redexgen.X;

import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.Display;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.hb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1882hb {
    public static final C1881ha A00 = null;

    static {
        if (Build.VERSION.SDK_INT < 26) goto L7;
        A00 = new C3G();
        return;
    L7:
        if (Build.VERSION.SDK_INT < 24) goto L10;
        A00 = new C3I();
        return;
    L10:
        if (Build.VERSION.SDK_INT < 23) goto L12;
        A00 = new C3K();
        return;
    L12:
        A00 = new C3M();
    }

    public static int A00(View r3) {
        return A00.A02(r3);
    }

    public static int A01(View r3) {
        return A00.A03(r3);
    }

    public static int A02(View r3) {
        return A00.A04(r3);
    }

    public static int A03(View r3) {
        return A00.A05(r3);
    }

    public static Display A04(View r3) {
        return A00.A06(r3);
    }

    public static C1898hs A05(View r3, C1898hs r4) {
        return A00.A07(r3, r4);
    }

    public static C1898hs A06(View r3, C1898hs r4) {
        return A00.A08(r3, r4);
    }

    public static void A07(View r3) {
        A00.A09(r3);
    }

    public static void A08(View r3) {
        A00.A0A(r3);
    }

    public static void A09(View r3, int r4) {
        A00.A0B(r3, r4);
    }

    public static void A0A(View r3, Drawable r4) {
        A00.A0C(r3, r4);
    }

    public static void A0B(View r3, AbstractC1860hF r4) {
        A00.A0D(r3, r4);
    }

    public static void A0C(View r3, InterfaceC1866hL r4) {
        A00.A0E(r3, r4);
    }

    public static void A0D(View r3, Runnable r4) {
        A00.A0F(r3, r4);
    }

    public static void A0E(View r3, Runnable r4, long r5) {
        A00.A0G(r3, r4, r5);
    }

    public static boolean A0F(View r3) {
        return A00.A0H(r3);
    }

    public static boolean A0G(View r3) {
        return A00.A0I(r3);
    }

    public static boolean A0H(View r3) {
        return A00.A0J(r3);
    }
}
