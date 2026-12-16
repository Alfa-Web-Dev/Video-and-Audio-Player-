package com.facebook.ads.redexgen.X;

import android.content.SharedPreferences;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.m9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2157m9 {
    public static byte[] A00;

    static {
        A03();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 9);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A03() {
        A00 = new byte[]{98, 96, 119, 116, 109, 97, 118, 121, 109, 113, 115, 113, 122, 119, 90, 88, 79, 76, 85, 89, 78, 65, 85, 71, 75, 68, 75, 77, 79, 78, 85, 73, 75, 73, 66, 79, 27, 25, 27, 16, 29, 53, 48, 37, 52, 14, 34, 52, 37, 126, 99, 107, 114, 105, 126, 104, 68, 114, 117, 59, 44, 33, 56, 40};
    }

    public static String A01(C0951Hb r3) {
        return AbstractC2299oU.A00(r3).getString(A00(0, 14, 59), null);
    }

    public static Map<String, String> A02(C0951Hb r12) {
        String sdkCache = AbstractC2299oU.A00(r12).getString(A00(14, 22, 3), null);
        if (sdkCache != null) goto L23;
        return null;
    L23:
        JSONObject r4 = new JSONObject(sdkCache);     // Catch: JSONException -> L20
        HashSet r5 = new HashSet();     // Catch: JSONException -> L20
        HashMap r3 = new HashMap();     // Catch: JSONException -> L20
        Iterator<String> r11 = r4.keys();     // Catch: JSONException -> L20
    L7:
        if (r11.hasNext() == false) goto L13;
        String r7 = r11.next();     // Catch: JSONException -> L20
        JSONObject r8 = r4.getJSONObject(r7);     // Catch: JSONException -> L20
        if ((r8.getLong(A00(41, 8, 88)) + ((long) (r8.getInt(A00(49, 10, 18)) * 1000))) < System.currentTimeMillis()) goto L10;
        r3.put(r7, r8.getString(A00(59, 5, 68)));     // Catch: JSONException -> L20
        goto L7
    L10:
        r5.add(r7);     // Catch: JSONException -> L20
        goto L7
    L13:
        if (r5.isEmpty() == true) goto L19;
        Iterator r6 = r5.iterator();     // Catch: JSONException -> L20
    L16:
        if (r6.hasNext() == false) goto L18;
        r4.remove((String) r6.next());     // Catch: JSONException -> L20
        goto L16
    L18:
        A06(r12, r4);     // Catch: JSONException -> L20
    L19:
        return r3;
    L20:
        e = move-exception;
        InterfaceC2127le r9 = r12.A08();
        int r10 = AbstractC2128lf.A2U;
        C2129lg r13 = new C2129lg(e);
        r9.ABz(A00(36, 5, Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE), r10, r13);
        return null;
    }

    public static void A04(C0951Hb r3, String r4) {
        AbstractC2299oU.A00(r3).edit().putString(A00(0, 14, 59), r4).apply();
    }

    public static void A05(C0951Hb r8, String r9) {
        if (r9 != null) goto L4;
        return;
    L4:
        String sdkCache = AbstractC2299oU.A00(r8).getString(A00(14, 22, 3), null);
        if (sdkCache != null) goto L7;
        JSONObject r7 = new JSONObject();     // Catch: JSONException -> L13
    L8:
        JSONObject r6 = new JSONObject(r9);     // Catch: JSONException -> L13
        Iterator<String> r5 = r6.keys();     // Catch: JSONException -> L13
    L10:
        if (r5.hasNext() == false) goto L12;
        String key = r5.next();     // Catch: JSONException -> L13
        JSONObject r3 = r6.getJSONObject(key);     // Catch: JSONException -> L13
        r3.put(A00(41, 8, 88), System.currentTimeMillis());     // Catch: JSONException -> L13
        r7.put(key, r3);     // Catch: JSONException -> L13
        goto L10
    L12:
        A06(r8, r7);     // Catch: JSONException -> L13
        return;
    L7:
        r7 = new JSONObject(sdkCache);     // Catch: JSONException -> L13
    L13:
        e = move-exception;
        InterfaceC2127le r10 = r8.A08();
        int r4 = AbstractC2128lf.A2V;
        C2129lg r11 = new C2129lg(e);
        r10.ABz(A00(36, 5, Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE), r4, r11);
    }

    public static void A06(C0951Hb r4, JSONObject r5) {
        SharedPreferences.Editor r6 = AbstractC2299oU.A00(r4).edit();
        String r3 = r5.toString();
        r6.putString(A00(14, 22, 3), r3).apply();
    }
}
