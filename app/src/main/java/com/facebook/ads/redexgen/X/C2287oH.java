package com.facebook.ads.redexgen.X;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.facebook.internal.FacebookRequestErrorClassification;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.oH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2287oH {
    public static byte[] A0C;
    public static String[] A0D;
    public int A00;
    public C2097lA A01;
    public EnumC2267nx A02;
    public C2404qE A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public boolean A08;
    public final InterfaceC2153m5 A09;
    public final AdPlacementType A0A;
    public final C2271o1 A0B;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0C, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 87);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A0C = new byte[]{-69, -68, -91, -88, -61, -87, -68, -76, -87, -74, -83, -87, -78, -89, -87, -61, -72, -67, -76, -87, 18, 21, 48, 35, 22, 33, 32, 35, 37, 26, 31, 24, 48, 20, 32, 31, 23, 26, 24, 48, 29, 18, 36, 37, 48, 38, 33, 21, 18, 37, 22, 48, 37, 26, 30, 22, 10, 17, 12, 39, 17, 12, -32, -25, -30, -3, -14, -25, -21, -29, -3, -14, -19, -23, -29, -20, -29, -20, -23, -27, -18, -12, -1, -14, -27, -15, -11, -27, -13, -12, -1, -23, -28, -73, -61, -60, -60, -75, -50, -49, -41, -39, -23, -53, -50, -23, -45, -50, 11, 30, 26, 24, 7, 37, 14, 15, 20, 26, 25, -16, -19, -15, -17, -16, -4, -5, -10, -8, -13, -65, -70, -68, -73, -43, -68, -62, -73, -67, -4, 6, 18, 0, 8, -1, 7, -4, 18, -12, -9, 18, -8, 11, 3, -8, 5, -4, -8, 1, -10, -8, -14, -18, 6, -7, -20, -6, -5, -7, -16, -22, -5, -20, -21, -43, -54, -36, -35, -24, -36, -54, -33, -50, -51, -24, -43, -40, -52, -54, -43, -50, 22, 29, 21, 39, 9, 12, 27, 39, 26, 13, 25, 29, 13, 27, 28, 13, 12, -86, -90, -101, -99, -97, -89, -97, -88, -82, -71, -93, -98, -59, -63, -74, -72, -70, -62, -70, -61, -55, -44, -55, -50, -59, -70, 39, 26, 38, 42, 26, 40, 41, 52, 41, 30, 34, 26, 28, 29, 10, 12, 20, 40, 29, 27, 10, 12, 14, -49, -64, -56, -53, -57, -68, -49, -64, -38, -60, -65, 14, -1, 13, 14, 25, 7, 9, -2, -1, -30, -44, -49, -33, -45};
    }

    static {
        A0D = new String[]{"D9utVieqpHmzq", "1reJ20tywIkt8c03XFg68iFkPgUpcQh9", "1hiVgm3FzyAWthqubctijKn7iSl8t7OZ", "2MGbhVYWK6vnLzanQZMPK5FLJbU6N2Mg", "tHlP6Jv5sj70nCQXOaNATx3kiWqPf1Tp", "kSrICwDX6P2QTtBsWrInLj9wi3Ca9feR", "Z5GcmA6HHHf7tKUPWv2sbOMAsuTj15Gl", "CZogAanemwBaq"};
        A02();
    }

    public C2287oH(C2097lA r3, String r4, C2404qE r5, EnumC2267nx r6, int r7, C2271o1 r8, String r9, String r10, String r11, InterfaceC2153m5 r12) {
        this.A01 = r3;
        this.A06 = r4;
        this.A03 = r5;
        this.A02 = r6;
        this.A00 = r7;
        this.A0B = r8;
        this.A0A = r6.A05(this.A01);
        this.A07 = r9;
        this.A05 = r10;
        this.A04 = r11;
        this.A09 = r12;
    }

    private long A00() {
        SharedPreferences r5 = AbstractC2299oU.A00(this.A01);
        String r4 = A01(0, 0, 83);
        String r3 = A01(TTAdConstant.IMAGE_MODE_VERTICAL_IMG_173, 17, 50);
        String r6 = r5.getString(r3, r4);
        if (r6 != null) goto L5;
        return 0;
    L5:
        String r7 = Locale.getDefault().toString();
        if (A0D[5].length() != 32) goto L8;
        String[] r8 = A0D;
        r8[7] = "UbRIo10SAcnK0";
        r8[0] = "rMKDtS17rDD7f";
        if (r6.equals(r7) == true) goto L12;
        r5.edit().putString(r3, Locale.getDefault().toString()).apply();
        return 0;
    L12:
        return AbstractC1821gb.A00(this.A01.A02()).A09();
    L8:
        throw new RuntimeException();
    }

    private void A03(Map<String, String> params, String r3, String r4) {
        params.put(r3, r4);
    }

    public final int A04() {
        return this.A00;
    }

    public final InterfaceC2153m5 A05() {
        return this.A09;
    }

    public final AdPlacementType A06() {
        return this.A0A;
    }

    public final EnumC2267nx A07() {
        return this.A02;
    }

    public final C2404qE A08() {
        return this.A03;
    }

    public final String A09() {
        return this.A06;
    }

    public final Map<String, String> A0A(Map<String, String> r8) {
        HashMap r3 = new HashMap(r8);
        String r4 = AbstractC2065kb.A00().A03();
        A03(r3, A01(Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE, 4, 91), r4);
        if (AbstractC2065kb.A00().A04() == false) goto L52;
        String r5 = A01(0, 1, 52);
    L5:
        A03(r3, A01(129, 9, 31), r5);
        String r6 = String.valueOf(this.A09.ABI());
        A03(r3, A01(93, 5, 29), r6);
        String idfaFlag = A01(207, 12, 3);
        A03(r3, idfaFlag, this.A06);
        if (this.A0A == AdPlacementType.UNKNOWN) goto L9;
        String r7 = this.A0A.toString().toLowerCase();
        A03(r3, A01(Sdk.SDKError.Reason.MRAID_JS_COPY_FAILED_VALUE, 14, 30), r7);
    L9:
        if (this.A03 == null) goto L12;
        String r9 = String.valueOf(this.A03.A01());
        A03(r3, A01(276, 5, 52), r9);
        String r10 = String.valueOf(this.A03.A00());
        A03(r3, A01(Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE, 6, 81), r10);
    L12:
        if (this.A02 == null) goto L14;
        String r11 = String.valueOf(this.A02.A04());
        A03(r3, A01(256, 11, 36), r11);
    L14:
        InterfaceC2153m5 r12 = this.A09;
        C2097lA r13 = this.A01;
        String[] r14 = A0D;
        String idfaFlag2 = r14[1];
        String r15 = r14[3];
        if (idfaFlag2.charAt(22) != r15.charAt(22)) goto L17;
        String[] r16 = A0D;
        r16[1] = "IzDezfH0vo2hFBj3g0HaogFvU1PF9PgW";
        r16[3] = "07eFZyxYDfzIdCogAj5SagFmNdTPnXPY";
        if (r12.isTestMode(r13) == false) goto L25;
        String r17 = A01(267, 9, 99);
        String r18 = A01(1, 1, 52);
        String[] r19 = A0D;
        String idfaFlag3 = r19[7];
        String r20 = r19[0];
        if (idfaFlag3.length() != r20.length()) goto L17;
        A0D[5] = "fhkQkDUQCs0vTSuMh05aUEfBswduYuq5";
        A03(r3, r17, r18);
    L25:
        if (this.A09.A9t() == null) goto L28;
        String r21 = this.A09.A9t();
        A03(r3, A01(98, 10, 51), r21);
    L28:
        if (this.A00 == 0) goto L31;
        String r22 = String.valueOf(this.A00);
        A03(r3, A01(FacebookRequestErrorClassification.EC_INVALID_TOKEN, 17, Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE), r22);
    L31:
        if (this.A08 == false) goto L33;
        String r23 = String.valueOf(this.A08);
        A03(r3, A01(138, 22, 92), r23);
    L33:
        String r24 = String.valueOf(C2429qd.A02(this.A01));
        A03(r3, A01(160, 13, 80), r24);
        String r25 = C2418qS.A06(System.currentTimeMillis());
        A03(r3, A01(233, 12, Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE), r25);
        if (this.A0B.A06() == true) goto L36;
    L38:
        String r26 = this.A0B.A05();
        if (TextUtils.isEmpty(r26) == true) goto L42;
        A03(r3, A01(62, 14, 71), r26);
    L42:
        if (this.A07 == null) goto L44;
        String idfaFlag4 = A01(245, 11, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE);
        A03(r3, idfaFlag4, this.A07);
    L44:
        String r27 = UUID.randomUUID().toString();
        A03(r3, A01(76, 17, 73), r27);
        String r28 = C2418qS.A07(A00());
        A03(r3, A01(20, 36, 122), r28);
        if (this.A05 == null) goto L48;
        String idfaFlag5 = A01(108, 11, 111);
        A03(r3, idfaFlag5, this.A05);
    L48:
        if (this.A04 != null) goto L50;
    L54:
        return r3;
    L50:
        if (A0D[5].length() != 32) goto L17;
        String[] r29 = A0D;
        r29[1] = "oug9irQjulGDcN1zjjec1oFwPujMP8yb";
        r29[3] = "P1fPvVUp9X55Q5Xl2H8DBdFxzWSw3WjN";
        A03(r3, A01(2, 18, 13), this.A04);
        goto L54
    L36:
        if (this.A0B.A04() == null) goto L38;
        String r30 = this.A0B.A04();
        A03(r3, A01(56, 6, Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE), r30);
    L17:
        throw new RuntimeException();
    L52:
        r5 = A01(1, 1, 52);
        goto L5
    }
}
