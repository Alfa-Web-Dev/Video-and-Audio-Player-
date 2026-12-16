package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.u0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class ViewOnClickListenerC2638u0 implements View.OnClickListener {
    public static String[] A01;
    public final /* synthetic */ C0882Ej A00;

    static {
        A01 = new String[]{"itOWPxSAafQZkTcpSE", "P8wVkr4WQB2iTQj27U1zAKNwbIgp5ttm", "3fifleoLwZA9ZUHROlHUKOtdLR5u4T8w", "3T74ydaV22", "9uWerCzeZ8xawRpMyxj77IpYV", "ULhUZegm5nSDnYs3Ds4NwOgfcNiZFAvv", "CnafhHPdNyHtxs0BoCQt5IwpL7l3OIL1", "MX4uPfGpQbRpYZ87lJTfxvNpA"};
    }

    public ViewOnClickListenerC2638u0(C0882Ej r3) {
        this.A00 = r3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r6) {
        if (AbstractC2313oi.A02(this) == false) goto L15;
        return;
    L15:
        C0882Ej.A03(this.A00);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        String[] r3 = A01;
        String r4 = r3[7];
        String r5 = r3[4];
        if (r4.length() != r5.length()) goto L12;
        String[] r7 = A01;
        r7[7] = "eKgsbHFhDVYlHC4UrNgZgZ37z";
        r7[4] = "vADQv3Fh0d5p8ZODn5ENkbcNb";
        AbstractC2313oi.A00(th, this);
        return;
    L12:
        throw new RuntimeException();
    }
}
