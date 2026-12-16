package com.facebook.ads.redexgen.X;

import android.content.Intent;
import androidx.media3.muxer.WebmConstants;
import com.facebook.ads.AudienceNetworkActivity;
import com.facebook.ads.internal.api.AudienceNetworkActivityApi;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ji, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2010ji {
    public static byte[] A07;
    public static String[] A08;
    public boolean A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public final AudienceNetworkActivity A04;
    public final AudienceNetworkActivityApi A05;
    public final C0952Hc A06;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A07, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 14);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A07 = new byte[]{47, 3, 15, 13, 78, 6, 1, 3, 5, 2, 15, 15, 11, 78, 1, 4, 19, 78, 1, 4, 18, 5, 16, 15, 18, 20, 9, 14, 7, 78, 38, 41, 46, 41, 51, 40, 63, 33, 36, 63, 50, 37, 48, 47, 50, 52, 41, 46, 39, 63, 38, 44, 47, 55, 117, 121, 123, 56, 112, 119, 117, 115, 116, 121, 121, 125, 56, 119, 114, 101, 56, 127, 120, 98, 115, 100, 101, 98, 127, 98, 127, 119, 122, 56, 119, 117, 98, 127, 96, 127, 98, 111, 73, 114, 115, 101, 98, 100, 121, 111, 115, 114, 83, 95, 93, 30, 86, 81, 83, 85, 82, 95, 95, 91, 30, 81, 84, 67, 30, 89, 94, 68, 85, 66, 67, 68, 89, 68, 89, 81, 92, 30, 84, 89, 67, 93, 89, 67, 67, 85, 84, 84, 88, 90, 25, 81, 86, 84, 82, 85, 88, 88, 92, 25, 86, 83, 68, 25, 94, 89, 67, 82, 69, 68, 67, 94, 67, 94, 86, 91, 25, 82, 69, 69, 88, 69, 90, 86, 84, 23, 95, 88, 90, 92, 91, 86, 86, 82, 23, 88, 93, 74, 23, 80, 87, 77, 92, 75, 74, 77, 80, 77, 80, 88, 85, 23, 95, 80, 87, 80, 74, 81, 102, 88, 90, 77, 80, 79, 80, 77, 64, 114, 126, 124, 63, 119, 112, 114, 116, 115, 126, 126, 122, 63, 112, 117, 98, 63, 120, 127, 101, 116, 99, 98, 101, 120, 101, 120, 112, 125, 63, 120, 124, 97, 99, 116, 98, 98, 120, 126, 127, 63, 125, 126, 118, 118, 116, 117, 111, 124, 111, 100, 126};
    }

    static {
        A08 = new String[]{"XH1nM", "M0ankU3RYMrdrj1Us3p7qULr3mpg4pO5", "Dw7K55t6soSKzqOeZ743B9f8IBqvV1DS", "s7G", "N", "Mxlo3HwT2z9Ee0UJhHgw07ZR", "58Sw0E1W92Rv7nBY91W7Ry4mCTu6w2My", "1a89emvHyGNg9bMuKpFFJrallY17ElFt"};
        A01();
    }

    public C2010ji(AudienceNetworkActivityApi r3, C0952Hc r4, AudienceNetworkActivity r5) {
        this.A05 = r3;
        this.A06 = r4;
        this.A04 = r5;
    }

    private final void A02(boolean r3) {
        this.A03 = r3;
    }

    private final boolean A03(EnumC2297oR r5) {
        if (r5 != EnumC2297oR.A0K) goto L5;
    L16:
        return true;
    L5:
        if (r5 == EnumC2297oR.A0J) goto L16;
        if (r5 == EnumC2297oR.A09) goto L16;
        if (r5 == EnumC2297oR.A06) goto L16;
        if (r5 == EnumC2297oR.A0H) goto L16;
        EnumC2297oR r3 = EnumC2297oR.A0L;
        String[] r4 = A08;
        String r6 = r4[0];
        String r7 = r4[4];
        if (r6.length() == r7.length()) goto L20;
        String[] r8 = A08;
        r8[6] = "FGUNQ6qcLs6RDIqlgO5xyG1y2uU5IpD5";
        r8[2] = "KgNUwxDdB1c1lHJonivIfFXKpYBX3VEU";
        if (r5 == r3) goto L16;
        return false;
    L20:
        throw new RuntimeException();
    }

    public final void A04(EnumC2297oR r5, String r6) {
        if (this.A03 == true) goto L5;
    L6:
        boolean r3 = true;
    L7:
        boolean shouldCallOnDestroy = this.A02;
        if (shouldCallOnDestroy == true) goto L17;
        if (r3 == false) goto L18;
        boolean shouldCallOnDestroy2 = A03(r5);
        if (shouldCallOnDestroy2 == false) goto L15;
        A09(EnumC1651dp.A03.A03(), r6);
    L13:
        this.A02 = true;
        return;
    L15:
        A09(A00(54, 48, 24), r6);
        goto L13
    L18:
        return;
    L17:
        return;
    L5:
        if (C2205mv.A23(this.A06) == true) goto L6;
        r3 = false;
        goto L7
    }

    public final void A05(EnumC2297oR r4, String r5) {
        if (A03(r4) == false) goto L6;
        A09(EnumC1651dp.A09.A03(), r5);
        return;
    L6:
        A09(A00(141, 35, 57), r5);
    }

    public final void A06(EnumC2297oR r4, String r5) {
        if (A03(r4) == false) goto L7;
        A09(EnumC1651dp.A05.A03(), r5);
    L5:
        A02(true);
        A04(r4, r5);
        return;
    L7:
        A09(A00(102, 39, 62), r5);
        goto L5
    }

    public final void A07(EnumC2297oR r4, String r5) {
        if (C2205mv.A1x(this.A06) == true) goto L5;
        return;
    L5:
        if (this.A01 == false) goto L7;
        return;
    L7:
        if (this.A00 == true) goto L16;
        this.A06.A0F().ADU();
        String[] r3 = A08;
        String r6 = r3[6];
        String r7 = r3[2];
        if (r6.charAt(21) == r7.charAt(21)) goto L13;
        String[] r8 = A08;
        r8[1] = "b4x3McMksK7HY4HIHPc61kASUX9xDx5l";
        r8[7] = "6od6j09MwT35SfgpLDazU7DHAYlIaL8o";
        A05(r4, r5);
        return;
    L13:
        throw new RuntimeException();
    }

    public final void A08(String r5, C2172mO r6, String r7) {
        Intent r3 = new Intent(r5 + A00(0, 1, 27) + r7);
        if (r6 == null) goto L5;
        r3.putExtra(A00(268, 5, 4), r6);
    L5:
        C1842gw.A00(this.A04).A07(r3);
    }

    public final void A09(String r6, String r7) {
        if (A00(Sdk.SDKError.Reason.AD_LOAD_FAIL_RETRY_AFTER_VALUE, 47, 31).equals(r6) == false) goto L5;
    L6:
        this.A01 = true;
    L7:
        boolean r4 = A00(141, 35, 57).equals(r6);
        String[] r3 = A08;
        String r5 = r3[1];
        String r8 = r3[7];
        if (r5.charAt(21) == r8.charAt(21)) goto L27;
        A08[3] = "lCLWoBssT1DE3iatQdqVM";
        if (r4 == false) goto L12;
    L13:
        this.A00 = true;
    L14:
        String[] r9 = A08;
        String r10 = r9[0];
        String r11 = r9[4];
        if (r10.length() == r11.length()) goto L27;
        A08[5] = "yptSXZ0a2h3otP7nUfRtW4me";
        if (A00(1, 53, 110).equals(r6) == false) goto L21;
        this.A05.finish(9);
        return;
    L21:
        if (A00(WebmConstants.MkvEbmlElement.PIXEL_WIDTH, 45, 55).equals(r6) == false) goto L24;
        this.A05.finish(10);
        return;
    L24:
        A08(r6, null, r7);
        return;
    L12:
        if (EnumC1651dp.A09.A03().equals(r6) == false) goto L14;
    L27:
        throw new RuntimeException();
    L5:
        if (EnumC1651dp.A0A.A03().equals(r6) == false) goto L7;
        goto L6
    }
}
