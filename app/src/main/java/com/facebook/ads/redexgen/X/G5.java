package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class G5 extends AbstractRunnableC2321oq {
    public static byte[] A01;
    public static String[] A02;
    public final /* synthetic */ Context A00;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 11);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A01 = new byte[]{86, -123, -123, 98, 126, -125, 104, 121, -128, 107, 122, -121, -120, 126, -124, -125};
    }

    static {
        A02 = new String[]{"562InPUOhACtlwCEtN", "R5lwX4z8RDFVh5E8umVQyGbxSoVGO", "CYUCoKvLVtAS439EMb", "ChKnavF9Nqo0oetaNymcfBGaHAWTYXo2", "g5ZzVDftJQYE4wszTnHA7JY3RdMW3", "1hyLjyvULyVtl4OO", "Eld6CqAd7cnvJnvbiWS", "Re88eRXq7VTIVsZrXxwUq3yVYBRsOkYZ"};
        A01();
    }

    public G5(Context r3) {
        this.A00 = r3;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC2321oq
    public final void A07() {
        if (AbstractC2363pY.A04 != EnumC2362pX.A02) goto L5;
        return;
    L5:
        SharedPreferences r5 = AbstractC2299oU.A00(this.A00);
        String r4 = A00(0, 16, 10);
        int r3 = r5.getInt(r4, -1);
        if (r3 == (-1)) goto L10;
        AbstractC2363pY.A00(r3);
        AbstractC2363pY.A04 = EnumC2362pX.A02;
        return;
    L10:
        if (Build.VERSION.SDK_INT < 24) goto L16;
        int returnMinSdkVersion = AbstractC2363pY.A04(this.A00);
    L12:
        AbstractC2363pY.A00(returnMinSdkVersion);
        if (A02[7].charAt(31) == 'G') goto L18;
        A02[3] = "Y4NBnL2AiN9ppE2ANDhRNdYoO8WQhPKC";
        r5.edit().putInt(r4, returnMinSdkVersion).commit();
        AbstractC2363pY.A04 = EnumC2362pX.A02;
        return;
    L18:
        throw new RuntimeException();
    L16:
        returnMinSdkVersion = AbstractC2363pY.A02(this.A00);
        goto L12
    }
}
