package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9M, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C9M extends UL {
    public static byte[] A02;
    public static String[] A03;
    public static final InterfaceC1017Js<C9M> A04 = null;
    public static final String A05 = null;
    public static final String A06 = null;
    public final float A00;
    public final int A01;

    public static /* synthetic */ C9M A01(Bundle r3) {
        return A00(r3);
    }

    public static String A02(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A02, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        byte r3 = r7[r8];
        if (A03[7].length() != 27) goto L8;
        String[] r9 = A03;
        r9[4] = "HvTpXaVCeOpkxVivmorKybPv9O";
        r9[1] = "1Ci1ztWXqdT6yBbU81jdtk0p8D";
        r7[r8] = (byte) ((r3 - r6) - 107);
        r8 = r8 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A03() {
        A02 = new byte[]{-2, -14, 9, -28, 5, -14, 3, 4, -79, -2, 6, 4, 5, -79, -13, -10, -79, -14, -79, 1, 0, 4, -6, 5, -6, 7, -10, -79, -6, -1, 5, -10, -8, -10, 3, 89, 90, 71, 88, 56, 71, 90, 79, 84, 77, 6, 79, 89, 6, 85, 91, 90, 6, 85, 76, 6, 88, 71, 84, 77, 75, 6, 65, 22, 18, 6, 83, 71, 94, 57, 90, 71, 88, 89, 67};
    }

    static {
        A03 = new String[]{"Rr7ykqNDseoFl0QKFIYmu5FWSHxb0TPe", "6yon72QmumHNfNDnpaoNtduWnI", "71A8tu0Vv2BJ9EBjrdHejd6B6ro6sW8e", "tB7DU3dRRHjMCbf3WmYuzcLEa5u1GuBO", "E0YEUfdxTwQknjab8TFSdWOi8n", "fCtZlalrh5d6IAl0gu3tsUMc4j1", "9t7PRmGzWyxDR1dSPGlg7OCWv", "blLLw8AAcWJQUAla3V6cKTXquNL"};
        A03();
        A05 = N1.A0h(1);
        A06 = N1.A0h(2);
        A04 = new UK();
    }

    public C9M(int r5) {
        if (r5 <= 0) goto L7;
        boolean r3 = true;
    L5:
        AbstractC1062Ln.A09(r3, A02(0, 35, 38));
        this.A01 = r5;
        this.A00 = -1.0f;
        return;
    L7:
        r3 = false;
        goto L5
    }

    public C9M(int r6, float r7) {
        boolean r3 = true;
        if (r6 <= 0) goto L12;
        boolean r4 = true;
    L5:
        AbstractC1062Ln.A09(r4, A02(0, 35, 38));
        if (r7 >= 0.0f) goto L8;
    L11:
        r3 = false;
    L9:
        AbstractC1062Ln.A09(r3, A02(35, 40, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE));
        this.A01 = r6;
        this.A00 = r7;
        return;
    L8:
        if (r7 > r6) goto L11;
    L12:
        r4 = false;
        goto L5
    }

    public static C9M A00(Bundle r3) {
        if (r3.getInt(UL.A02, -1) != 2) goto L10;
        boolean r4 = true;
    L5:
        AbstractC1062Ln.A07(r4);
        int r5 = r3.getInt(A05, 5);
        float starRating = r3.getFloat(A06, -1.0f);
        if (starRating != (-1.0f)) goto L11;
        return new C9M(r5);
    L11:
        return new C9M(r5, starRating);
    L10:
        r4 = false;
        goto L5
    }

    public final boolean equals(Object r4) {
        if ((r4 instanceof C9M) == true) goto L5;
        return false;
    L5:
        C9M r5 = (C9M) r4;
        if (this.A01 == r5.A01) goto L8;
        return false;
    L8:
        if (this.A00 != r5.A00) goto L12;
        return true;
    L12:
        return false;
    }

    public final int hashCode() {
        return A5.A00(new Object[]{Integer.valueOf(this.A01), Float.valueOf(this.A00)});
    }
}
