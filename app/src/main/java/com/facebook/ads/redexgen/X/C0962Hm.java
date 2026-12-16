package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import org.chromium.net.NetError;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Hm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C0962Hm implements InterfaceC2060kW {
    public static byte[] A02;
    public static String[] A03;
    public final EnumC2061kX A00;
    public final String A01;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A02, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) + NetError.ERR_WINSOCK_UNEXPECTED_WRITTEN_BYTES);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A02 = new byte[]{5, 10, 1, -10, 78, 75, 69};
    }

    static {
        A03 = new String[]{"TFthAsyh9DXeOXmOSrI", "6fWFj2GuIp8edYChPrJEmZ0EGdAH52zr", "1W8BLXCecsGswLg5J6ItB4TJ0IeP92", "LJOYl73w1qtKK7uJcnV", "z6IkqPokH6efARGWKazebLzdy8d5mCY", "2wZEZTk79zqBVt75gMVieTbdYLiT7Zir", "bDoQVkMDKn3JHFmlXSVDRiBYbpx4sGCA", "L28Z4g4sdLlGf5SKMowSfgQKz11TtxJ4"};
        A02();
    }

    public C0962Hm(EnumC2061kX r3, String r4) {
        this.A00 = r3;
        this.A01 = r4;
    }

    public static C0962Hm A00(JSONObject r4) {
        EnumC2061kX r3 = EnumC2061kX.A00(r4.optString(A01(0, 4, 21)));
        String url = r4.optString(A01(4, 3, 93));
        if (r3 == null) goto L5;
        if (url == null) goto L5;
        return new C0962Hm(r3, url);
    L5:
        String[] r5 = A03;
        String url2 = r5[7];
        String r6 = r5[5];
        if (url2.charAt(27) != r6.charAt(27)) goto L8;
        A03[2] = "YX1kth4";
        return null;
    L8:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2060kW
    public final EnumC2061kX AA1() {
        return this.A00;
    }

    public final boolean equals(Object r7) {
        if (this == r7) goto L4;
        String[] r3 = A03;
        String r4 = r3[7];
        String r5 = r3[5];
        if (r4.charAt(27) != r5.charAt(27)) goto L12;
        String[] r6 = A03;
        r6[0] = "CUYUmjEQroJXgi3huLe";
        r6[3] = "AnYHMDp1ebtK81SsggF";
        if (r7 == null) goto L19;
        Class<?> r8 = getClass();
        Class<?> r9 = r7.getClass();
        if (A03[2].length() == 31) goto L20;
        A03[4] = "McBoxOwAJvKvGI9HKqBnGpNAZAcduNL";
        if (r8 != r9) goto L19;
    L22:
        C0962Hm r10 = (C0962Hm) r7;
        if (this.A00 == r10.A00) goto L26;
        return false;
    L26:
        return this.A01.equals(r10.A01);
    L20:
        if (r8 == r9) goto L22;
    L19:
        return false;
    L12:
        throw new RuntimeException();
    L4:
        if (A03[4].length() != 31) goto L6;
        String[] r11 = A03;
        r11[0] = "7vOCIJjJCX9CoY0eg8O";
        r11[3] = "3BsZIpiI9Segj8T9GPE";
        return true;
    L6:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2060kW
    public final String getUrl() {
        return this.A01;
    }

    public final int hashCode() {
        int result = this.A00.hashCode();
        int r3 = result * 31;
        int result2 = this.A01.hashCode();
        return r3 + result2;
    }
}
