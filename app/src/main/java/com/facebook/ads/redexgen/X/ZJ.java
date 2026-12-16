package com.facebook.ads.redexgen.X;

import androidx.exifinterface.media.ExifInterface;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class ZJ {
    public static byte[] A02;
    public static String[] A03;
    public final ZL A00;
    public final ZL A01;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A02, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 122);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A02 = new byte[]{37, 41, 95, 103};
    }

    static {
        A03 = new String[]{"RkyzMIX7dnWayp1aUiY64MAifapwPtFS", "fl7VGE8u07stMfeDiLZA7R0BMTMoHXF", "Qnxxlxr93lHkfrXBSlZByuOxsknIBb4", "GeXZgCrKduoDdAVrUgNSWFxpEmjIuEhu", "VUXA3c5X1C8VWu6XdnQ0d5iUroJRyIhh", "ZfRKTxAtrHC1kn5q6btIUiImK1U6qqdS", ExifInterface.LATITUDE_SOUTH, "Y2coqyWxqontkjM9vg7"};
        A01();
    }

    public ZJ(ZL r3) {
        this(r3, r3);
    }

    public ZJ(ZL r3, ZL r4) {
        this.A00 = (ZL) AbstractC1062Ln.A01(r3);
        this.A01 = (ZL) AbstractC1062Ln.A01(r4);
    }

    public final boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L9:
        return false;
    L8:
        if (getClass() != r7.getClass()) goto L9;
        ZJ r8 = (ZJ) r7;
        if (this.A00.equals(r8.A00) == false) goto L16;
        ZL r3 = this.A01;
        ZL r4 = r8.A01;
        String[] r5 = A03;
        String r6 = r5[3];
        String r9 = r5[4];
        if (r6.charAt(30) != r9.charAt(30)) goto L15;
        String[] r10 = A03;
        r10[5] = "AiPoSTC10DQnVaP09bL0aHPjxqzLUIoE";
        r10[0] = "cdXwAuXcDVGfJgfiGTnMOeBgOTaeQ70H";
        if (r3.equals(r4) == false) goto L16;
        return true;
    L15:
        throw new RuntimeException();
    L16:
        return false;
    }

    public final int hashCode() {
        return (this.A00.hashCode() * 31) + this.A01.hashCode();
    }

    public final String toString() {
        StringBuilder r4 = new StringBuilder().append(A00(2, 1, Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE)).append(this.A00);
        if (this.A00.equals(this.A01) == false) goto L7;
        String r3 = A00(0, 0, 38);
    L6:
        return r4.append(r3).append(A00(3, 1, 64)).toString();
    L7:
        r3 = A00(0, 2, Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE) + this.A01;
        goto L6
    }
}
