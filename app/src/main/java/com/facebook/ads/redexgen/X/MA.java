package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class MA extends AbstractC1703ef {
    public static byte[] A02;
    public static String[] A03;
    public final Uri A00;
    public final Map<String, String> A01;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A02, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 96);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        byte[] r3 = {42, 40, 51, 53, 40, 51, 46, 35, 75, 70, 79, 90};
        String[] r4 = A03;
        String r5 = r4[4];
        String r6 = r4[1];
        if (r5.length() == r6.length()) goto L7;
        A03[5] = "wR51MZdRiuTx9tajcMEJR1ABXy";
        A02 = r3;
        return;
    L7:
        throw new RuntimeException();
    }

    static {
        A03 = new String[]{"jy5CHS8ciK95qvgyZPKNzTZ", "EsJYGwS5VmRo2OpDKfhEPxAAyWa", "TXamSNcIJ7UnME9", "aAqXHcETEDrJIQ0", "iKc7fPJ", "AeuUMR7bsIhvkygvb", "MOi5LCZvXht1yXQHfTxaoFALkw", "2sehTzR2RD89PLQKMZ0CUhyomJdrMDfZ"};
        A01();
    }

    public MA(C0952Hc r3, InterfaceC2226nG r4, String r5, Uri r6, Map<String, String> mExtraData) {
        super(r3, r4, r5);
        this.A00 = r6;
        this.A01 = mExtraData;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1703ef
    public final EnumC1700ec A0G(String r9) {
        EnumC2228nI r7 = EnumC2228nI.A05;
        String r3 = this.A00.getQueryParameter(A00(0, 8, 58));
        if (TextUtils.isEmpty(r3) == false) goto L8;
    L5:
        this.A02.ACe(this.A03, this.A01, this.A00.getQueryParameter(A00(8, 4, 95)), r7);
        return EnumC1700ec.A08;
    L8:
        r7 = EnumC2228nI.values()[Integer.valueOf(r3).intValue()];     // Catch: Exception -> L7
        goto L5
    }
}
