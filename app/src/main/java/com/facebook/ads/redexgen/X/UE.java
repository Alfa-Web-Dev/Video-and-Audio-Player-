package com.facebook.ads.redexgen.X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class UE extends BroadcastReceiver {
    public static String[] A01;
    public final /* synthetic */ UJ A00;

    static {
        A01 = new String[]{"J0abSZclFz6cHgmygiIhCEQBMg", "7hY699yVyYSIYUVIvTwcvhzStxyi", "VLJJiP4PJdBWUr5iFXTFCudjAo", "JHfwSc91GCPwr", "Fl3ADiyLD", "iYmUGDZ6LpVMDT1W8t2hrKHTh2bK", "TK7nMFYmMdZbpjoM9HV0E5SrGUPk5XMq", "SptLInk335HJsxKTO2POm"};
    }

    public UE(UJ r3) {
        this.A00 = r3;
    }

    public /* synthetic */ UE(UJ r3, UD r4) {
        this(r3);
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context r5, Intent r6) {
        if (isInitialStickyBroadcast() == true) goto L10;
        UJ r3 = this.A00;
        String[] r4 = A01;
        String r7 = r4[2];
        String r8 = r4[0];
        if (r7.length() != r8.length()) goto L7;
        String[] r9 = A01;
        r9[3] = "byP5iaFuA33N0";
        r9[4] = "q3lugRIfy";
        UJ.A07(r3);
        return;
    L7:
        throw new RuntimeException();
    }
}
