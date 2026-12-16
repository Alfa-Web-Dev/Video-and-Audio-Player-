package com.facebook.ads.redexgen.X;

import android.telephony.TelephonyCallback;
import android.telephony.TelephonyDisplayInfo;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ma, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1074Ma extends TelephonyCallback implements TelephonyCallback.DisplayInfoListener {
    public static String[] A01;
    public final C1078Me A00;

    static {
        A01 = new String[]{"qJ49io2EbpxURWUKkMAdMHlA9JYN5Nx4", "mfwonON7wXzSPnH255f9j8pE1fefvDwu", "FvYkXdUo0reKOi4up0muwTRn3FqaqpLa", "c6GPrSjIoHZjgGAXu1GV7xSWA7eqy98w", "JEE49BVEpsHR3WAFPo4mVlXWEy9GYai5", "WI1VXowVkYo8LKiTqFwx9ewX2jx", "4YwPPYvSx3JtrtRsePNFwywRSMcRfEvC", "iRVdC"};
    }

    public C1074Ma(C1078Me r3) {
        this.A00 = r3;
    }

    public final void onDisplayInfoChanged(TelephonyDisplayInfo r7) {
        int r5 = r7.getOverrideNetworkType();
        int r3 = 5;
        if (r5 == 3) goto L11;
        String[] r4 = A01;
        String r6 = r4[3];
        String r8 = r4[1];
        int r9 = r6.charAt(26);
        int overrideNetworkType = r8.charAt(26);
        if (r9 != overrideNetworkType) goto L7;
        String[] r10 = A01;
        r10[3] = "Aye3dtDH7Uo1HR1wrzzbgtOGJKeq1ANF";
        r10[1] = "zcbTySA6e1TwkaXxCT9LVPuVYYe2fXuv";
        if (r5 == 4) goto L11;
        if (r5 == 5) goto L11;
        boolean is5gNsa = false;
    L12:
        C1078Me r11 = this.A00;
        if (is5gNsa == false) goto L15;
        r3 = 10;
    L15:
        C1078Me.A08(r11, r3);
        return;
    L7:
        throw new RuntimeException();
    L11:
        is5gNsa = true;
        goto L12
    }
}
