package com.facebook.ads.redexgen.X;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.inmobi.media.core.config.models.AdConfig;
import com.vungle.ads.internal.protos.Sdk;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ko, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1039Ko extends AbstractC1736fD implements Serializable {
    public static byte[] A0F = null;
    public static String[] A0G = null;
    public static final long serialVersionUID = 3751287062553772011L;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public String A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public final String A0C;
    public final ArrayList<Integer> A0D;
    public final List<AbstractC1043Ks> A0E;

    public static String A02(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A0F, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        String[] r9 = A0G;
        if (r9[1].length() != r9[7].length()) goto L6;
        String[] r10 = A0G;
        r10[0] = "ksKrUe0otL7CQDvNz8iG7T5OcxZuVq1Y";
        r10[4] = "xaZ8PqWmutKQFInRkVw3BesrM2XhV7TN";
        if (r7 >= r8) goto L11;
        r3[r7] = (byte) ((r3[r7] - r6) - 107);
        r7 = r7 + 1;
        goto L3
    L11:
        return new String(r3);
    L6:
        throw new RuntimeException();
    }

    public static void A03() {
        A0F = new byte[]{-17, -14, 1, -7, -2, -9, -1, 4, -11, 6, -9, 8, -9, 3, 9, 70, 75, 68, 76, 81, 72, 71, 66, 68, 71, 86, 66, 70, 82, 88, 81, 87, 76, 81, 74, 82, 87, 78, 77, 72, 74, 77, 92, 72, 86, 74, 97, 72, 77, 94, 91, 74, 93, 82, 88, 87, 74, 79, 72, 80, 85, 76, 75, 70, 72, 75, 90, 70, 93, 72, 89, 80, 76, 85, 91, -40, -35, -42, -34, -29, -34, -29, -36, -44, -37, -28, -25, -40, -38, -44, -21, -34, -38, -20, -44, -23, -34, -30, -38, -24, 61, 70, 60, 55, 59, 57, 74, 60, 55, 57, 77, 76, 71, 55, 59, 68, 71, 75, 61, 55, 76, 65, 69, 61, -36, -43, -30, -40, -32, -39, -45, -22, -35, -40, -39, -29, -45, -28, -32, -43, -19, -42, -43, -41, -33, -45, -39, -26, -26, -29, -26, -36, -31, -41, -40, -21, -46, -25, -30, -46, -27, -40, -29, -30, -27, -25, -46, -33, -30, -44, -41, -40, -41, 10, -3, 8, 7, 10, 12, -9, -2, 1, 10, 11, 12, -9, -3, -5, 8, 5, -9, 7, 6, 4, 17, 50, 37, 48, 47, 50, 52, 31, 38, 41, 50, 51, 52, 31, 41, 45, 48, 50, 37, 51, 51, 41, 47, 46, 31, 47, 46, 44, 57, 88, 77, 84, 92, 68, 88, 74, 72, 84, 83, 73, 68, 70, 73, 68, 84, 83, 68, 70, 73, 68, 87, 74, 85, 84, 87, 89, 78, 83, 76, 41, 30, 37, 45, 21, 41, 27, 25, 37, 36, 26, 21, 23, 26, 21, 37, 36, 21, 44, 31, 26, 27, 37, 21, 38, 34, 23, 47, 24, 23, 25, 33, 21, 27, 40, 40, 37, 40, 39, 36, 32, 29, 40, 19, 26, 35, 38, 23, 25, 19, 42, 29, 25, 43, 73, 75};
    }

    static {
        A0G = new String[]{"Y1a5U13ty71QFnyeZB3YxisAAvg7l3fM", "vP", "roZ2Db2w31DgWTY1oGehTdyGNewX8eXS", "I2NTYMYLYsNyCs0logd6ULXXnbjyHCad", "3brQnbpmNBxYuH5lF741sBi9dGi0pOZr", "3fAMLw4w5Yud0wL2utfDbR4mKZlWQuB2", "wSrWvvXZ9ekOd4qM7VWdouqMZx6NVgDc", "r9"};
        A03();
    }

    public C1039Ko(List<AbstractC1043Ks> r4) {
        this.A0D = new ArrayList();
        this.A0B = false;
        this.A08 = false;
        this.A07 = false;
        this.A05 = A02(307, 2, 99);
        this.A0E = r4;
        this.A0C = UUID.randomUUID().toString();
    }

    public static C1039Ko A00(JSONObject r3, C0952Hc r4) throws JSONException {
        return A01(r3, r4, false);
    }

    public static C1039Ko A01(JSONObject r6, C0952Hc r7, boolean r8) throws JSONException {
        JSONArray r3 = r6.getJSONArray(A02(0, 3, 35));
        ArrayList r5 = new ArrayList(r3.length());
        int r4 = 0;
    L4:
        if (r4 >= r3.length()) goto L9;
        if (r8 == false) goto L8;
        r5.add(C07157h.A00(r3.getJSONObject(r4), r7));
    L7:
        r4 = r4 + 1;
        goto L4
    L8:
        r5.add(C07137f.A00(r3.getJSONObject(r4), r7));
        goto L7
    L9:
        C1039Ko r9 = new C1039Ko(r5);
        JSONObject chainingParams = r6.getJSONObject(A02(3, 12, 43));
        r9.A05 = chainingParams.toString();
        int r10 = r5.size();
        r9.A01 = chainingParams.optInt(A02(15, 17, AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL), r10);
        r9.A04 = chainingParams.optInt(A02(32, 24, Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE), 0);
        r9.A02 = chainingParams.optInt(A02(100, 24, 109), 0);
        r9.A03 = chainingParams.optInt(A02(151, 22, 8), 0);
        r9.A0A = chainingParams.optBoolean(A02(253, 38, 75), true);
        r9.A09 = chainingParams.optBoolean(A02(Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE, 30, 122), true);
        r9.A06 = chainingParams.optBoolean(A02(Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE, 27, 9), true);
        r9.A00 = chainingParams.optInt(A02(56, 19, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE), 2);
        r9.A25(chainingParams);
        r9.A0B = chainingParams.optBoolean(A02(291, 16, 73), false);
        r9.A08 = chainingParams.optBoolean(A02(195, 28, 85), false);
        r9.A07 = chainingParams.optBoolean(A02(TTAdConstant.IMAGE_MODE_VERTICAL_IMG_173, 22, 45), false);
        JSONArray r11 = chainingParams.optJSONArray(A02(75, 25, 10));
        if (r11 == null) goto L15;
        int r12 = 0;
    L13:
        if (r12 >= r11.length()) goto L15;
        r9.A0D.add(Integer.valueOf(r11.optInt(r12, 0)));
        r12 = r12 + 1;
    L15:
        return r9;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1736fD
    public final int A1L() {
        return 2;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1736fD
    public final int A1M() {
        return this.A04 + this.A02;
    }

    public final int A2u() {
        return this.A00;
    }

    public final int A2v() {
        return this.A01;
    }

    public final int A2w() {
        return this.A02;
    }

    public final int A2x() {
        return this.A03;
    }

    public final AbstractC1043Ks A2y() {
        if (this.A0E.isEmpty() == true) goto L10;
        AbstractC1043Ks r3 = this.A0E.get(0);
        if (A0G[3].charAt(30) != 'a') goto L7;
        String[] r4 = A0G;
        r4[0] = "kalcuJUd13OWB3p352R0B2fkOk5TQQvY";
        r4[4] = "xCP6b54EQCdUXuQWfLaOcoZzurPDdDGU";
        return r3;
    L7:
        throw new RuntimeException();
    L10:
        return null;
    }

    public final AbstractC1043Ks A2z(int r3) {
        return this.A0E.get(r3);
    }

    public final String A30() {
        return this.A0C;
    }

    public final String A31() {
        return this.A05;
    }

    public final String A32() {
        AbstractC1043Ks firstAdDataBundle = A2y();
        if (firstAdDataBundle != null) goto L5;
        return null;
    L5:
        return firstAdDataBundle.A37();
    }

    public final ArrayList<Integer> A33() {
        return this.A0D;
    }

    public final void A34(int r3) {
        this.A0E.remove(r3);
        this.A01--;
    }

    public final boolean A35() {
        if (this.A00 != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean A36() {
        return this.A06;
    }

    public final boolean A37() {
        return this.A07;
    }

    public final boolean A38() {
        return this.A08;
    }

    public final boolean A39() {
        return this.A09;
    }

    public final boolean A3A() {
        return this.A0A;
    }

    public final boolean A3B() {
        return this.A0B;
    }

    public final boolean A3C(int r3) {
        if (r3 >= 0) goto L4;
    L7:
        return false;
    L4:
        if (r3 >= this.A0E.size()) goto L7;
        return true;
    }
}
