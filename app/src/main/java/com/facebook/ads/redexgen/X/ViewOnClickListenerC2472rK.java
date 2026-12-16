package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.rK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class ViewOnClickListenerC2472rK implements View.OnClickListener {
    public static String[] A01;
    public final /* synthetic */ C0904Ff A00;

    static {
        A01 = new String[]{"JZBkVFkHUEtSZPNKDPtCLLqtcQhKrmC", "tRqIlZ2C6oLQW3vy5bXrIO6XvJ3pOMEg", "YSkDmt1KcAHWXd2B1UwrCNyqBzUQhjyR", "pxqLr6aTeDKsRpaZkZMtXcwYkq3Imtmi", "CKX7eo7cCcbsM5CMILhZeMxMGlpQx58l", "rcRiXGgqKb3w51K15NoHN6x4ilWia2Jb", "6iOiNX20pYdMSIdhgfMI7lhX6YzSHIlu", "pJ2FUXJdbR2XuwYDTACTCLg4eRJhcRun"};
    }

    public ViewOnClickListenerC2472rK(C0904Ff r3) {
        this.A00 = r3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r6) {
        if (AbstractC2313oi.A02(this) == false) goto L19;
        return;
    L19:
    L12:
        th = move-exception;
        String[] r3 = A01;
        String r4 = r3[6];
        String r5 = r3[7];
        if (r4.charAt(7) == r5.charAt(7)) goto L18;
        String[] r7 = A01;
        r7[4] = "WfLaP7ogTzmsfyl3JRn4qgvYTkdqbACU";
        r7[3] = "Fq3MVOA1b8osN1hZ5DMufKXXLKHQsih6";
        AbstractC2313oi.A00(th, this);
        return;
    L18:
        throw new RuntimeException();
    L7:
        if (C0904Ff.A00(this.A00) != null) goto L9;
        return;
    L9:
        if (C0904Ff.A01(this.A00).A0D() == false) goto L22;
        C0904Ff.A00(this.A00).ADh(this.A00);     // Catch: Throwable -> L12
        return;
    }
}
