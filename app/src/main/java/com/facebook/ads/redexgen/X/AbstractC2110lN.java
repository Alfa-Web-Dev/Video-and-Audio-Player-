package com.facebook.ads.redexgen.X;

import android.database.sqlite.SQLiteDatabase;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.lN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2110lN {
    public static byte[] A01;
    public static String[] A02;
    public final C2106lJ A00;

    public static String A03(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 59);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A06() {
        A01 = new byte[]{121, -127, 123, -104, 123, -102, -86, -48, -36, -39, -41, -86, -44, 11, -4, -7, 6, -7, -44, -108, -118, 126, -126, -111, -124, -128, -109, -124, 95, -109, -128, -127, -117, -124, 95, -95, -81, -84, -83, 125, -79, -98, -97, -87, -94, 125, -90, -93, 125, -94, -75, -90, -80, -79, -80, 125, -8, -22, -15, -22, -24, -7, -59};
    }

    public abstract String A08();

    public abstract C2104lH[] A0C();

    static {
        A02 = new String[]{"HVKZvR5UTjStDLOL9o4rPessbKuh0O7V", "lcBs6IulTDBXs0xMNwr7074HBb5CT680", "pp9", "08Pk9qbigTz1ItVQ0hAeiWjKqsV0Kke0", "IZPR1WSW", "qkmVdqnPN26Te8aFuQlNVKOt05q5LyYY", "adXBxD3OrJvPB32QQ8w", "pvdflY6bA4nr3ZgRZtp7kAtC3Qj6GBkc"};
        A06();
    }

    public AbstractC2110lN(C2106lJ r3) {
        this.A00 = r3;
    }

    private String A02() {
        C2104lH[] r5 = A0C();
        if (r5.length < 1) goto L5;
        String result = A03(0, 0, 31);
        int r6 = 0;
    L12:
        if (r6 >= (r5.length - 1)) goto L15;
        result = result + r5[r6].A02() + A03(20, 2, 35);
        r6 = r6 + 1;
        goto L12
    L15:
        return result + r5[r5.length - 1].A02();
    L5:
        if (A02[4].length() != 8) goto L7;
        String[] r3 = A02;
        r3[0] = "NTtbWHu0RetWI6yxki67w6X3knWPKgwD";
        r3[1] = "wg0AU135P1OwlpIQrYrtBV6UQnwqkPhP";
        return null;
    L7:
        throw new RuntimeException();
    }

    public static String A04(String r5, C2104lH[] r6) {
        StringBuilder r3 = new StringBuilder(A03(56, 7, 106));
        int r4 = 0;
    L4:
        if (r4 >= (r6.length - 1)) goto L10;
        r3.append(r6[r4].A01);
        int i3 = A02[2].length();
        if (i3 != 3) goto L8;
        A02[4] = "CXWyM2Ol";
        r3.append(A03(20, 2, 35));
        r4 = r4 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L10:
        r3.append(r6[r6.length - 1].A01);
        r3.append(A03(6, 6, 79));
        r3.append(r5);
        return r3.toString();
    }

    public static String A05(String r3, C2104lH[] r4, C2104lH r5) {
        return A04(r3, r4) + A03(12, 7, Sdk.SDKError.Reason.TPAT_ERROR_VALUE) + r5.A01 + A03(2, 4, 32);
    }

    public final SQLiteDatabase A07() {
        return this.A00.A0E();
    }

    public final void A09(SQLiteDatabase r5) {
        r5.execSQL(A03(22, 13, 4) + A08() + A03(0, 2, 30) + A02() + A03(19, 1, 48));
    }

    public final void A0A(SQLiteDatabase r5) {
        r5.execSQL(A03(35, 21, 34) + A08());
    }

    public final boolean A0B() {
        if (A07().delete(A08(), null, null) <= 0) goto L6;
        return true;
    L6:
        return false;
    }
}
