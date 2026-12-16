package com.facebook.ads.redexgen.X;

import android.util.DisplayMetrics;
import android.view.View;
import android.widget.RelativeLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.nz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2269nz {
    public static EnumC2267nx A00(DisplayMetrics r3) {
        int r4 = (int) (r3.widthPixels / r3.density);
        int screenWidth = r3.heightPixels;
        int screenHeight = (int) (screenWidth / r3.density);
        if (C2389py.A04(r4, screenHeight) == true) goto L5;
        if (screenHeight <= r4) goto L10;
        return EnumC2267nx.A0J;
    L10:
        return EnumC2267nx.A0G;
    L5:
        return EnumC2267nx.A0H;
    }

    public static void A01(DisplayMetrics r4, View r5, EnumC2266nw r6) {
        int r3 = (int) (r4.widthPixels / r4.density);
        int screenWidth = r6.A04();
        if (r3 < screenWidth) goto L7;
        int r7 = r4.widthPixels;
    L5:
        int screenWidth2 = r6.A03();
        RelativeLayout.LayoutParams r8 = new RelativeLayout.LayoutParams(r7, (int) Math.ceil(screenWidth2 * r4.density));
        r8.addRule(14, -1);
        r5.setLayoutParams(r8);
        return;
    L7:
        int screenWidth3 = r6.A04();
        r7 = (int) Math.ceil(screenWidth3 * r4.density);
        goto L5
    }
}
