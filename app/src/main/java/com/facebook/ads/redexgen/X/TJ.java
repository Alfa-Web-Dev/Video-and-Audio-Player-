package com.facebook.ads.redexgen.X;

import android.text.TextUtils;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class TJ {
    public static String[] A03;
    public final String A00;
    public final boolean A01;
    public final boolean A02;

    static {
        A03 = new String[]{"cU9wbmFWm9eInW87iG", "TPEi", "RmHvfzw3Q1j2LrsgoQRv", "ofho", "CzttNzHlyD", "EMXD8ZHxvhY9w38qAPHvlYvOUiWn", "gC6ipoHRIGvDVccm2", "lvksxcd4ov"};
    }

    public TJ(String r3, boolean r4, boolean r5) {
        this.A00 = r3;
        this.A01 = r4;
        this.A02 = r5;
    }

    public final boolean equals(Object r6) {
        if (this != r6) goto L6;
        return true;
    L6:
        if (r6 != null) goto L8;
    L9:
        return false;
    L8:
        if (r6.getClass() != TJ.class) goto L9;
        TJ r7 = (TJ) r6;
        if (TextUtils.equals(this.A00, r7.A00) == true) goto L13;
    L18:
        return false;
    L13:
        if (this.A01 != r7.A01) goto L18;
        boolean r3 = this.A02;
        String[] r4 = A03;
        String r5 = r4[4];
        String r8 = r4[7];
        if (r5.length() != r8.length()) goto L17;
        String[] r9 = A03;
        r9[1] = "T30M";
        r9[3] = "mKvN";
        if (r3 != r7.A02) goto L18;
        return true;
    L17:
        throw new RuntimeException();
    }

    public final int hashCode() {
        int result = 1 * 31;
        int prime = this.A00.hashCode();
        int result2 = (result + prime) * 31;
        int result3 = 1231;
        if (this.A01 == false) goto L10;
        int prime2 = 1231;
    L5:
        int result4 = (result2 + prime2) * 31;
        if (this.A02 == true) goto L8;
        result3 = 1237;
    L8:
        return result4 + result3;
    L10:
        prime2 = 1237;
        goto L5
    }
}
