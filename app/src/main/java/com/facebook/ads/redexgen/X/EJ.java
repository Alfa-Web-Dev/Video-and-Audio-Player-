package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class EJ extends IX {
    public static byte[] A01;
    public final /* synthetic */ C2736vb A00;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 68);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A01 = new byte[]{-14, 5, 1, -1, -18, 0, 50, 47, 41};
    }

    public EJ(C2736vb r3) {
        this.A00 = r3;
    }

    @Override // com.facebook.ads.redexgen.X.IX
    public final void A09(int r4, int r5, int r6, int r7, int r8, Bundle r9) {
        C1g.A09(r9, A00(0, 6, 73));
        switch(r8) {
            case 1: goto L8;
            case 2: goto L5;
            case 3: goto L4;
            case 4: goto L4;
            case 5: goto L5;
            default: goto L4;
        };
    L4:
        return;
    L5:
        C2736vb.A01(this.A00).AEL();
        if (C2736vb.A08(this.A00) == true) goto L11;
        C2736vb.A07(this.A00, true);
        C2736vb.A00(this.A00).A0F().A5P();
        return;
    L11:
        return;
    L8:
        C2736vb.A01(this.A00).AEM();
        if (C2736vb.A08(this.A00) == false) goto L13;
        C2736vb.A07(this.A00, false);
        C2736vb.A00(this.A00).A0F().A5Q();
        return;
    }

    @Override // com.facebook.ads.redexgen.X.IX
    public final void A0A(int r4, Bundle r5) {
        switch(r4) {
            case 1: goto L5;
            case 2: goto L4;
            case 3: goto L3;
            case 4: goto L3;
            case 5: goto L3;
            case 6: goto L3;
            default: goto L3;
        };
    L3:
        return;
    L4:
        C2736vb.A01(this.A00).AG6();
        return;
    L5:
        if (r5 == null) goto L8;
        String r3 = r5.getString(A00(6, 3, Sdk.SDKError.Reason.TPAT_ERROR_VALUE));
        if (r3 == null) goto L8;
    L9:
        C2736vb.A01(this.A00).AGF(r3);
        return;
    L8:
        r3 = A00(0, 0, 85);
        goto L9
    }
}
