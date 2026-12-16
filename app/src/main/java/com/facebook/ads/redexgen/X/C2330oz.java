package com.facebook.ads.redexgen.X;

import android.util.Pair;
import androidx.media3.muxer.WebmConstants;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.oz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2330oz {
    public static C2330oz A03;
    public static byte[] A04;
    public static String[] A05;
    public final C2097lA A00;
    public final C2329oy A01;
    public final Map<String, Set<String>> A02;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A04, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 51);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A04() {
        A04 = new byte[]{0, 5, 27, 30, 37, 18, 31, 19, 29, 18, 14, 35, 38, 49, 92, 75, 0, 5, 16, 5, 38, 39, 36, 43, 44, 43, 54, 43, 45, 44, 80, 88, 73, 92, 89, 92, 73, 92, 33, 61, 48, 50, 52, 60, 52, 63, 37, 34, 40, 47, 52, 41, 62, 63, 25, 58, 53, 53, 62, 41, 24, 52, 46, 53, 47, 97, 102, 125, 96, 119, 118, 91, 124, 102, 119, 96, 97, 102, 123, 102, 123, 115, 126, 81, 125, 103, 124, 102, 31, 24, 3, 30, 9, 8, 33, 9, 8, 5, 25, 1, 62, 9, 15, 24, 13, 2, 11, 0, 9, 47, 3, 25, 2, 24, 22, 17, 10, 23, 0, 1, 43, 4, 17, 12, 19, 0, 39, 4, 11, 11, 0, 23, 38, 10, 16, 11, 17, 9, 14, 21, 8, 31, 30, 52, 27, 14, 19, 12, 31, 57, 21, 15, 20, 14, 87, 80, 75, 86, 65, 64, 118, 114, 103, 75, 81, 74, 80, 33, 60, 56, 48, 10, 38, 33, 52, 56, 37, 118, 123, 114, 103, 45, 43};
    }

    static {
        A05 = new String[]{"NTbRRXzyO1pHj9h9SB1l6scZPb0Q7Nog", "bmOnvW2Dftn9PXphT1BSb1gLyD784HEs", "xXlun2aBYv5AwTNxDDBZ1ozaVoLHmKwC", "fgEap69kh5IQNkCVg2HH2z0FKRiyYkaW", "bjKXkeYdnqU1b06FMW9zlYBuvr", "tlX5oNQdXvFNtUI3yzsY3k1Z5P3Khlzk", "fsVn4bpRmJatZLWZJrcTevSj2nASpmzL", "gGN3n"};
        A04();
    }

    public C2330oz(C2097lA r3) {
        this.A00 = r3;
        this.A02 = new HashMap();
        this.A01 = new C2329oy();
    }

    public static C2330oz A00(C2097lA r3) {
        if (A03 != null) goto L6;
        A03 = new C2330oz(r3);
    L6:
        return A03;
    }

    private final String A02(String r6) {
        return this.A01.A04(this.A00, r6, A01(WebmConstants.MkvEbmlElement.SAMPLING_FREQUENCY, 2, 101));
    }

    private String A03(JSONObject r5) {
        JSONObject r3 = r5.optJSONObject(A01(30, 8, 14));
        if (r3 != null) goto L7;
        return AdPlacementType.BANNER.toString();
    L7:
        if (r3.optString(A01(2, 9, 73)).equals(A01(0, 2, 6)) == false) goto L11;
        return AdPlacementType.BANNER.toString();
    L11:
        return AdPlacementType.MEDIUM_RECTANGLE.toString();
    }

    private void A05(String r6) {
        A06(r6, 0);
        this.A01.A06(this.A00, r6, A01(WebmConstants.MkvEbmlElement.SAMPLING_FREQUENCY, 2, 101));
    }

    private void A06(String r6, int r7) {
        if (r6.equals(AdPlacementType.REWARDED_VIDEO.toString()) == false) goto L6;
        this.A01.A05(this.A00, A01(WebmConstants.MkvEbmlElement.FLAG_INTERLACED, 13, 23), r7);
        return;
    L6:
        String r3 = AdPlacementType.INTERSTITIAL.toString();
        if (A05[3].charAt(23) != 'F') goto L9;
        A05[3] = "RDLtdD6SrjB0fykZQgyL0TKFAa418ZWI";
        if (r6.equals(r3) == false) goto L14;
        this.A01.A05(this.A00, A01(65, 23, 33), r7);
        return;
    L14:
        if (r6.equals(AdPlacementType.BANNER.toString()) == false) goto L17;
        this.A01.A05(this.A00, A01(48, 17, 104), r7);
        return;
    L17:
        if (r6.equals(AdPlacementType.MEDIUM_RECTANGLE.toString()) == false) goto L20;
        this.A01.A05(this.A00, A01(88, 26, 95), r7);
        return;
    L20:
        if (r6.equals(AdPlacementType.NATIVE.toString()) == false) goto L23;
        this.A01.A05(this.A00, A01(Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE, 17, 73), r7);
        return;
    L23:
        if (r6.equals(AdPlacementType.NATIVE_BANNER.toString()) == false) goto L29;
        this.A01.A05(this.A00, A01(Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE, 23, 86), r7);
        return;
    L29:
        return;
    L9:
        throw new RuntimeException();
    }

    private final void A07(String r5, String r6) {
        if (this.A02.get(r5) != null) goto L5;
        this.A02.put(r5, new HashSet());
    L5:
        Set<String> r3 = this.A02.get(r5);
        String[] r4 = A05;
        String r7 = r4[1];
        String r8 = r4[2];
        if (r7.charAt(18) != r8.charAt(18)) goto L8;
        A05[0] = "bAvocrMCUlgMfTD7gFcUWEV0GbSc72em";
        r3.add(r6);
        return;
    L8:
        throw new RuntimeException();
    }

    private boolean A08(String r3, String r4) {
        int r5 = C2205mv.A0H(this.A00);
        if (r3.equals(AdPlacementType.INTERSTITIAL.toString()) == false) goto L5;
    L6:
        r5 = r5 * 2;
    L8:
        if (this.A02.get(r3) == null) goto L15;
        int maxLoadedAdsAllowed = A09(r3);
        if (maxLoadedAdsAllowed > r5) goto L15;
        if (this.A02.get(r3).contains(r4) == false) goto L15;
        return true;
    L15:
        return false;
    L5:
        if (r3.equals(AdPlacementType.REWARDED_VIDEO.toString()) == false) goto L8;
        goto L6
    }

    public final int A09(String r3) {
        if (this.A02.get(r3) != null) goto L7;
        return 0;
    L7:
        return this.A02.get(r3).size();
    }

    public final int A0A(String r7) {
        if (r7.equals(AdPlacementType.REWARDED_VIDEO.toString()) == false) goto L7;
        return this.A01.A03(this.A00, A01(WebmConstants.MkvEbmlElement.FLAG_INTERLACED, 13, 23), 0);
    L7:
        if (r7.equals(AdPlacementType.INTERSTITIAL.toString()) == false) goto L10;
        return this.A01.A03(this.A00, A01(65, 23, 33), 0);
    L10:
        if (r7.equals(AdPlacementType.BANNER.toString()) == false) goto L13;
        return this.A01.A03(this.A00, A01(48, 17, 104), 0);
    L13:
        if (r7.equals(AdPlacementType.MEDIUM_RECTANGLE.toString()) == false) goto L16;
        return this.A01.A03(this.A00, A01(88, 26, 95), 0);
    L16:
        if (r7.equals(AdPlacementType.NATIVE.toString()) == false) goto L19;
        return this.A01.A03(this.A00, A01(Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE, 17, 73), 0);
    L19:
        if (r7.equals(AdPlacementType.NATIVE_BANNER.toString()) == true) goto L26;
        return 0;
    L26:
        return this.A01.A03(this.A00, A01(Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE, 23, 86), 0);
    }

    public final Pair<String, String> A0B(String r12) {
        String r8 = A01(167, 10, 102);
        String r3 = A02(r12);
        if (r3 != null) goto L25;
        return null;
    L25:
        JSONObject storedAdResponse = new JSONObject(r3);     // Catch: JSONException -> L21
        Iterator<String> r9 = storedAdResponse.keys();
    L23:
    L19:
        A05(r12);
        return null;
    L8:
        if (r9.hasNext() == false) goto L36;
        String clientToken = r9.next();     // Catch: JSONException -> L19
        if (A08(r12, clientToken) == true) goto L23;
        JSONObject r4 = new JSONObject((String) storedAdResponse.get(clientToken));     // Catch: JSONException -> L19
        if (r4.has(r8) == false) goto L23;
        if ((System.currentTimeMillis() - r4.getLong(r8)) < C2205mv.A00(this.A00)) goto L16;
        A0E(r12, clientToken);     // Catch: JSONException -> L19
        goto L23
    L16:
        String storedResponsesString = (String) storedAdResponse.get(clientToken);     // Catch: JSONException -> L19
        Pair<String, String> r5 = new Pair(clientToken, storedResponsesString);     // Catch: JSONException -> L19
        A07(r12, clientToken);     // Catch: JSONException -> L19
        return r5;
    L36:
        return null;
    L21:
        A05(r12);
        return null;
    }

    public final void A0C(String r8) {
        JSONObject adData = new JSONObject(r8);     // Catch: JSONException -> L16
        JSONArray r6 = adData.getJSONArray(A01(38, 10, 98));     // Catch: JSONException -> L16
        JSONArray placementJSON = r6.getJSONObject(0).getJSONArray(A01(11, 3, Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE));     // Catch: JSONException -> L16
        if (placementJSON.length() != 0) goto L5;
        return;
    L5:
        JSONObject r3 = placementJSON.getJSONObject(0).getJSONObject(A01(16, 4, 87));     // Catch: JSONException -> L16
        String r4 = r3.getString(A01(14, 2, 12));     // Catch: JSONException -> L16
        String clientToken = r6.getJSONObject(0).getJSONObject(A01(20, 10, Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE)).getString(A01(177, 4, 49));     // Catch: JSONException -> L16
        if (A00(this.A00).A0F(clientToken) == false) goto L9;
        return;
    L9:
        if (clientToken.equals(AdPlacementType.BANNER.toString()) == false) goto L11;
        clientToken = A03(r3);     // Catch: JSONException -> L16
    L11:
        String r5 = A02(clientToken);     // Catch: JSONException -> L16
        if (r5 != null) goto L14;
        return;
    L14:
        JSONObject r7 = new JSONObject(r5);     // Catch: JSONException -> L16
        adData.put(A01(167, 10, 102), System.currentTimeMillis());     // Catch: JSONException -> L16
        r7.put(r4, adData.toString());     // Catch: JSONException -> L16
        this.A01.A06(this.A00, clientToken, r7.toString());     // Catch: JSONException -> L16
        A06(clientToken, A0A(clientToken) + 1);     // Catch: JSONException -> L16
        A07(clientToken, r4);     // Catch: JSONException -> L16
        return;
    }

    public final void A0D(String r3, String r4) {
        if (r3 == null) goto L4;
        if (r4 != null) goto L6;
        return;
    L6:
        if (this.A02.get(r3) != null) goto L8;
        return;
    L8:
        this.A02.get(r3).remove(r4);
        return;
    }

    public final void A0E(String r4, String r5) {
        if (C2205mv.A00(this.A00) > 0) goto L5;
        return;
    L5:
        int newStoredCount = A0A(r4) - 1;
        if (newStoredCount >= 0) goto L8;
        newStoredCount = 0;
    L8:
        A06(r4, newStoredCount);
        String storedResponses = A02(r4);
        if (storedResponses != null) goto L15;
        return;
    L15:
        JSONObject r3 = new JSONObject(storedResponses);     // Catch: JSONException -> L14
        r3.remove(r5);
        this.A01.A06(this.A00, r4, r3.toString());
        A0D(r4, r5);
        return;
    }

    public final boolean A0F(String r3) {
        if (C2205mv.A19(this.A00) == false) goto L5;
    L10:
        return false;
    L5:
        if (r3.equals(AdPlacementType.BANNER.toString()) == false) goto L7;
    L8:
        return true;
    L7:
        if (r3.equals(AdPlacementType.MEDIUM_RECTANGLE.toString()) == false) goto L10;
        goto L8
    }
}
