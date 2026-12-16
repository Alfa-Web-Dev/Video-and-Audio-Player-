package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ej, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1707ej {
    public static byte[] A00;
    public static String[] A01;

    public static String A02(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 56);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A05() {
        A00 = new byte[]{101, 64, 4, 77, 87, 4, 77, 74, 82, 69, 72, 77, 64, 69, 80, 65, 64, 4, 83, 77, 80, 76, 75, 81, 80, 4, 80, 75, 79, 65, 74, 10, 10, 27, 2, 39, 38, 55, 38, 32, 55, 42, 44, 45, 28, 48, 55, 49, 42, 45, 36, 48, 35, 36, 60, 43, 38, 35, 46, 43, 62, 35, 37, 36, 21, 40, 47, 34, 43, 60, 35, 37, 56, 98, 115, 96, 97, 123, 124, 117};
    }

    static {
        A01 = new String[]{"4Fi3cRKjKwjo", "pfwDmZC0EgnSHGG3akphHDiSxRpjxWfc", "OwKyFlCBYoW0NHpoiuFf2exuC", "FTixXnraWBf7yQ9sseM6khJqknPB2", "87lno6sBf8EnLpq9v2WrftgOrdI4V", "hcLSbPhFObKmfxN2jEGb0Jf71EM4", "MV7VLhl", "AE1L1nhQpeYYJvXkfFkincgpQRIdvuit"};
        A05();
    }

    public static EnumC1705eh A00(JSONObject r3) {
        return EnumC1705eh.A00(r3.optString(A02(52, 21, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE)));
    }

    public static MD A01(C0952Hc r3, JSONObject r4, String r5) {
        return new MD(r4, r3, r5);
    }

    public static Collection<String> A03(C0952Hc r7, JSONObject r8) {
        JSONArray r6 = null;
        String detectionStringJSON = r8.optString(A02(35, 17, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE));     // Catch: JSONException -> L6
        if (TextUtils.isEmpty(detectionStringJSON) == true) goto L9;
        JSONArray detectionStringsArray = new JSONArray(detectionStringJSON);     // Catch: JSONException -> L6
        r6 = detectionStringsArray;
    L9:
        return A04(r6);
    L6:
        e = move-exception;
        InterfaceC2127le r5 = r7.A08();
        int r4 = AbstractC2128lf.A2C;
        C2129lg r3 = new C2129lg(e);
        r5.ABz(A02(73, 7, 42), r4, r3);
        goto L9
    }

    public static Collection<String> A04(JSONArray r3) {
        if (r3 != null) goto L4;
        return null;
    L4:
        if (r3.length() == 0) goto L13;
        HashSet r4 = new HashSet();
        int i3 = 0;
    L9:
        if (i3 >= r3.length()) goto L11;
        r4.add(r3.optString(i3));
        i3 = i3 + 1;
        goto L9
    L11:
        return r4;
    L13:
        return null;
    }

    public static boolean A06(C0952Hc r7, InterfaceC1706ei r8, InterfaceC2226nG r9) {
        EnumC1705eh r4 = r8.A8w();
        if (r4 == null) goto L6;
        EnumC1705eh invalidationBehavior = EnumC1705eh.A03;
        if (r4 == invalidationBehavior) goto L6;
        boolean packageInstalled = false;
        Collection<String> r3 = r8.A8Q();
        if (r3 != null) goto L10;
    L11:
        return false;
    L10:
        if (r3.isEmpty() == true) goto L11;
        Iterator<String> r5 = r3.iterator();
    L14:
        if (r5.hasNext() == false) goto L18;
        if (AbstractC2399q9.A04(r7, r5.next()) == false) goto L14;
        packageInstalled = true;
    L18:
        EnumC1705eh invalidationBehavior2 = EnumC1705eh.A02;
        if (r4 != invalidationBehavior2) goto L26;
        boolean r6 = true;
    L21:
        if (packageInstalled != r6) goto L33;
        String r10 = r8.A7z();
        boolean r11 = TextUtils.isEmpty(r10);
        String[] r12 = A01;
        String clientToken = r12[7];
        String r13 = r12[1];
        if (clientToken.charAt(25) != r13.charAt(25)) goto L25;
        A01[2] = "Y0XUyINdugWnNFuKX72emGLWk";
        if (r11 == true) goto L31;
        r9.AC8(r10, null);
        return true;
    L31:
        InterfaceC2127le r14 = r7.A08();
        int r15 = AbstractC2128lf.A0Z;
        C2129lg r16 = new C2129lg(A02(0, 32, 28));
        r14.ABz(A02(32, 3, 83), r15, r16);
        return true;
    L25:
        throw new RuntimeException();
    L33:
        return false;
    L26:
        r6 = false;
    L6:
        return false;
    }
}
