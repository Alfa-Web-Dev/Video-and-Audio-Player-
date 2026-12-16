package com.facebook.ads.redexgen.X;

import android.graphics.drawable.Drawable;
import android.view.Display;
import android.view.View;
import java.lang.reflect.Field;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ha, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1881ha {
    public static Field A00;
    public static boolean A01;
    public static byte[] A02;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A02, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 72);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A02 = new byte[]{26, 54, 20, 20, 18, 4, 4, 30, 21, 30, 27, 30, 3, 14, 51, 18, 27, 18, 16, 22, 3, 18};
    }

    public abstract int A02(View r3);

    public abstract int A03(View r3);

    public abstract int A04(View r3);

    public abstract int A05(View r3);

    public abstract Display A06(View r3);

    public abstract C1898hs A07(View r3, C1898hs r4);

    public abstract C1898hs A08(View r3, C1898hs r4);

    public abstract void A09(View r3);

    public abstract void A0A(View r3);

    public abstract void A0B(View r3, int r4);

    public abstract void A0C(View r3, Drawable r4);

    public abstract void A0E(View r3, InterfaceC1866hL r4);

    public abstract void A0F(View r3, Runnable r4);

    public abstract void A0G(View r3, Runnable r4, long r5);

    public abstract boolean A0I(View r3);

    public abstract boolean A0J(View r3);

    static {
        A01();
        A01 = false;
    }

    public C1881ha() {
    }

    public final void A0D(View r3, AbstractC1860hF r4) {
        if (r4 != null) goto L6;
        View.AccessibilityDelegate r5 = null;
    L4:
        r3.setAccessibilityDelegate(r5);
        return;
    L6:
        r5 = r4.A00();
        goto L4
    }

    public final boolean A0H(View r7) {
        if (A01 == false) goto L6;
        return false;
    L6:
        if (A00 != null) goto L18;
        A00 = View.class.getDeclaredField(A00(0, 22, 63));     // Catch: Throwable -> L8
        A00.setAccessible(true);     // Catch: Throwable -> L8
    L8:
        A01 = true;
        return false;
    L18:
        if (A00.get(r7) == null) goto L20;
        return true;
    L20:
        return false;
    L14:
        A01 = true;
        return false;
    }
}
