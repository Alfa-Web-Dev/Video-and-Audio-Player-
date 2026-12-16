package com.facebook.ads.redexgen.X;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.facebook.ads.internal.adapters.datamodels.AdInfo;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.cast.MediaError;
import com.inmobi.media.core.config.models.AdConfig;
import com.vungle.ads.internal.protos.Sdk;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ks, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1043Ks extends AbstractC1736fD implements Serializable {
    public static JSONObject A0W = null;
    public static byte[] A0X = null;
    public static String[] A0Y = null;
    public static final LinkedHashMap<String, String> A0Z = null;
    public static final long serialVersionUID = -5352540727250859603L;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public C1733fA A07;
    public C1752fT A08;
    public C1755fW A09;
    public C1758fZ A0A;
    public C1767fi A0B;
    public String A0C;
    public String A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;
    public boolean A0S;
    public boolean A0T;
    public final List<C1737fE> A0U;
    public final Map<String, String> A0V;

    public static String A04(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0X, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 60);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A08() {
        String[] r3 = A0Y;
        String r4 = r3[2];
        String r5 = r3[1];
        if (r4.charAt(14) == r5.charAt(14)) goto L7;
        A0Y[5] = "bfB1pGz3pHLReaUGKuLSmGsyYLYBAtW";
        A0X = new byte[]{40, 45, 22, 42, 33, 38, 32, 42, 44, 58, 22, 37, 32, 39, 34, 22, 60, 59, 37, 118, 121, 72, 123, 120, 112, 120, 72, 99, 110, 103, 114, 81, 94, 89, 93, 81, 68, 85, 111, 83, 66, 85, 84, 89, 68, 111, 92, 89, 94, 85, 111, 81, 69, 68, 95, 111, 83, 92, 95, 67, 85, 111, 93, 89, 92, 92, 89, 89, 77, 76, 87, 91, 84, 81, 91, 83, 103, 91, 87, 77, 86, 76, 92, 87, 79, 86, 103, 76, 81, 85, 93, 37, 49, 48, 43, 39, 40, 45, 39, 47, 27, 39, 48, 37, 27, 48, 45, 41, 33, 2, 22, 23, 12, 0, 15, 10, 0, 8, 60, 5, 15, 2, 21, 12, 17, 34, 32, 34, 41, 36, 30, 32, 50, 50, 36, 53, 50, 9, 11, 24, 5, 31, 25, 15, 6, 102, 109, 100, 108, 107, 90, 100, 97, 118, 90, 99, 119, 96, 116, 112, 96, 107, 102, 124, 81, 93, 95, 28, 84, 83, 81, 87, 80, 93, 93, 89, 28, 83, 86, 65, 28, 91, 92, 70, 87, 64, 65, 70, 91, 70, 91, 83, 94, 28, 84, 91, 92, 91, 65, 90, 109, 83, 81, 70, 91, 68, 91, 70, 75, 36, 53, 34, 35, 46, 51, 24, 43, 46, 41, 34, 24, 46, 41, 33, 40, 24, 51, 34, 63, 51, 87, 64, 7, 16, 15, 60, 2, 19, 19, 60, 1, 12, 22, 13, 7, 60, 22, 17, 15, 16, 34, 38, 112, 37, 27, 35, 52, 27, 43, 50, 33, 54, 40, 37, 61, 27, 55, 33, 39, 49, 54, 33, 27, 48, 43, 47, 33, 42, 84, 93, 64, 81, 87, 86, 109, 92, 70, 86, 109, 68, 0, 109, 87, 92, 83, 80, 94, 87, 86, 75, 65, 77, 76, 76, 75, 86, 81, 68, 73, 73, 122, 87, 64, 67, 64, 87, 87, 64, 87, 117, 114, 104, 121, 110, 111, 104, 117, 104, 117, 125, 112, 43, 37, 37, 48, 31, 46, 37, 56, 52, 31, 52, 47, 31, 36, 37, 51, 52, 41, 46, 33, 52, 41, 47, 46, 31, 47, 46, 35, 44, 41, 35, 43, 36, 41, 38, 44, 59, 43, 41, 56, 45, 104, 101, 125, 107, 113, 112, 2, 24, 8, 51, 14, 13, 15, 7, 51, 28, 30, 9, 31, 31, 51, 31, 25, 28, 28, 30, 9, 31, 31, 5, 3, 2, 51, 9, 2, 13, 14, 0, 9, 8, 8, 18, 2, 57, 5, 10, 15, 5, 13, 57, 0, 15, 10, 18, 3, 20, 15, 8, 1, 57, 3, 8, 7, 4, 10, 3, 2, 116, 110, 126, 69, 114, 115, 126, 127, 69, 117, 116, 69, 123, 116, 99, 69, 121, 118, 115, 121, 113, 69, 127, 116, 123, 120, 118, 127, 126, 39, 50, 37, 36, 62, 36, 35, 50, 57, 35, 8, 49, 56, 37, 52, 50, 51, 8, 57, 35, 51, 8, 39, 59, 54, 46, 36, 54, 41, 52, 50, 52, 39, 47, 50, 3, 20, 2, 20, 5, 46, 18, 3, 20, 16, 5, 24, 7, 20, 46, 18, 5, 16, 46, 29, 24, 2, 5, 20, 31, 20, 3, 46, 30, 31, 46, 18, 29, 24, 18, 26, 46, 20, 31, 16, 19, 29, 20, 21, 9, 30, 12, 26, 9, 31, 30, 31, 36, 13, 18, 31, 30, 20, 54, 45, 42, 48, 41, 33, 26, 41, 42, 34, 26, 36, 43, 60, 26, 44, 36, 39, 26, 38, 41, 44, 38, 46, 26, 42, 43, 38, 32, 19, 8, 15, 23, 63, 1, 4, 63, 3, 8, 15, 9, 3, 5, 63, 22, 82, 89, 66, 69, 93, 117, 73, 88, 79, 78, 67, 94, 117, 70, 67, 68, 79, 125, 102, 97, 121, 81, 109, 124, 107, 106, 103, 122, 81, 98, 103, 96, 107, 81, 97, 96, 81, 124, 109, 81, 125, 123, 109, 109, 107, 125, 125, 81, 125, 109, 124, 107, 107, 96, 31, 4, 3, 27, 51, 15, 30, 9, 8, 5, 24, 51, 0, 5, 2, 9, 51, 26, 94, 51, 13, 2, 5, 1, 13, 24, 5, 3, 2, 77, 86, 81, 73, 97, 93, 76, 91, 90, 87, 74, 97, 82, 87, 80, 91, 97, 72, 12, 97, 77, 74, 95, 74, 87, 93, 119, 108, 107, 115, 91, 104, 107, 101, 96, 97, 118, 91, 106, 112, 96, 106, 113, 118, 110, 70, 119, 124, 97, 109, 70, 122, 109, 120, 70, 118, 119, 70, 124, 119, 125, 122, 120, 107, 125, 107, 118, 107, 115, 122, 43, 48, 48, 51, 61, 62, 45, 0, 62, 60, 43, 0, 62, 44, 0, 60, 43, 62, 60, 59, 37};
        return;
    L7:
        throw new RuntimeException();
    }

    static {
        A0Y = new String[]{"1gqRR9im7tmNjhPy8NnQpjCX4rd8Ielc", "ZkOx7RNEMabKvQ7fgN15WIbWDw11JZFu", "ifeh8sROmLFDdOYqa0sy0eFfj5RHH1gU", "fnDzwAhU6GMUs0cCq2fTQuWEzv5lBJki", "OVtNfYqIZ80xqW4zrHdkYxbTKYgYXHc", "chIpxbYwiAOd1RIHlv8aEwW7ihQHRwI", "GnSiEcQE", "uApEYGhuY9oy1RN675k2bDQ9FUD4oA7y"};
        A08();
        A0Z = new LinkedHashMap(10, 0.75f, false);
    }

    public AbstractC1043Ks(List<C1737fE> r3) {
        this.A0E = false;
        this.A0H = false;
        this.A0Q = false;
        this.A0P = false;
        this.A0M = false;
        this.A0N = false;
        this.A0O = false;
        this.A0V = new HashMap();
        this.A0F = false;
        this.A06 = 1;
        this.A0J = false;
        this.A0I = false;
        this.A0K = true;
        this.A0L = false;
        this.A05 = 5000;
        this.A0T = false;
        this.A0S = false;
        this.A0R = false;
        this.A0U = r3;
    }

    public static String A05(String r3) {
        return A0Z.get(r3);
    }

    private HashMap<String, String> A06(JSONObject r6) {
        JSONObject r4 = r6.optJSONObject(A04(232, 18, 95));
        HashMap<String, String> r3 = new HashMap();
        if (r4 != null) goto L5;
        return r3;
    L5:
        Iterator<String> nameItr = r4.keys();
    L7:
        if (nameItr.hasNext() == false) goto L9;
        String r5 = nameItr.next();     // Catch: JSONException -> L10
        r3.put(r5, r4.getString(r5));     // Catch: JSONException -> L10
        goto L7
    L9:
        return r3;
    }

    public static List<C1737fE> A07(JSONObject r3, C0952Hc r4, InterfaceC1750fR r5) {
        JSONArray r6 = r3.optJSONArray(A04(Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE, 8, 86));
        if (r6 != null) goto L5;
    L8:
        List<AdInfo> adInfoList = new ArrayList();
        C1737fE r7 = C1737fE.A00(r3);
        r5.A4O(r7, r3);
        adInfoList.add(r7);
        return adInfoList;
    L5:
        if (r6.length() <= 0) goto L8;
        return AbstractC1745fM.A01(r6, r3, r4, r5);
    }

    private void A09(int r3) {
        this.A00 = r3;
    }

    private final void A0A(int r3) {
        this.A04 = r3;
    }

    private void A0B(C1733fA r3) {
        this.A07 = r3;
    }

    private final void A0C(C1752fT r3) {
        this.A08 = r3;
    }

    private void A0D(C1755fW r3) {
        this.A09 = r3;
    }

    private final void A0E(C1758fZ r3) {
        this.A0A = r3;
    }

    private void A0F(C1767fi r3) {
        this.A0B = r3;
    }

    private void A0G(String r3) {
        this.A0C = r3;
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

    public final int A2y() {
        return this.A04;
    }

    public final int A2z() {
        return this.A05;
    }

    public final int A30() {
        return this.A06;
    }

    public final C1733fA A31() {
        return this.A07;
    }

    public final C1737fE A32() {
        return this.A0U.get(0);
    }

    public final C1752fT A33() {
        return this.A08;
    }

    public final C1755fW A34() {
        return this.A09;
    }

    public final C1758fZ A35() {
        return this.A0A;
    }

    public final C1767fi A36() {
        return this.A0B;
    }

    public final String A37() {
        return this.A0C;
    }

    public final String A38(String r3) {
        return this.A0V.get(r3);
    }

    public final List<C1737fE> A39() {
        return Collections.unmodifiableList(this.A0U);
    }

    public final void A3A(InterfaceC2461r9 r8) {
        String r5 = A1c();
        switch(r5.hashCode()) {
            case -1364000502: goto L12;
            case 604727084: goto L10;
            default: goto L4;
        };
    L4:
        byte r3 = -1;
    L5:
        switch(r3) {
            case 0: goto L7;
            case 1: goto L8;
            default: goto L6;
        };
    L6:
        return;
    L7:
        r8.A5C(A04(164, 45, 14));
    L8:
        r8.A5C(EnumC1651dp.A08.A03());
        return;
    L12:
        String[] r4 = A0Y;
        String r6 = r4[2];
        String r7 = r4[1];
        if (r6.charAt(14) == r7.charAt(14)) goto L18;
        String[] r9 = A0Y;
        r9[3] = "ynfghRupyY8lJ5WDqUPqAC0JO3E4ojqs";
        r9[0] = "OEwRxUcpVPGJQFz3LRrAkRkf0LWdVsmf";
        if (r5.equals(A04(547, 14, 71)) == false) goto L4;
        r3 = 1;
        goto L5
    L18:
        throw new RuntimeException();
    L10:
        if (r5.equals(A04(Sdk.SDKError.Reason.SILENT_MODE_MONITOR_ERROR_VALUE, 12, 32)) == false) goto L4;
        r3 = 0;
        goto L5
    }

    public final void A3B(JSONObject r7) {
        A0C(C1752fT.A00(r7.optJSONObject(A04(303, 16, 25))));
        A0W = r7.optJSONObject(A04(Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE, 12, Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE));
        C1757fY r4 = new C1757fY().A06(r7.optString(A04(754, 5, 35)));
        String r3 = A04(299, 4, 30);
        if (r7.optJSONObject(r3) == null) goto L11;
        String r5 = r7.optJSONObject(r3).optString(A04(777, 3, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE));
    L5:
        A0E(r4.A05(r5).A04(r7.optString(A04(0, 19, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE))).A07(AbstractC1759fa.A03(r7)).A08());
        JSONObject r6 = r7.optJSONObject(A04(372, 6, 56));
        JSONObject r8 = null;
        if (r6 == null) goto L12;
        String r9 = A04(495, 8, 122);
        if (A0Y[5].length() != 31) goto L10;
        String[] r10 = A0Y;
        r10[2] = "L9OC0yGJthGch16tOTqUcqcE9MnsMaz6";
        r10[1] = "n6CgIEssquLp46jPM2UWfBhL1rINMjIc";
        JSONObject layoutObject = r6.optJSONObject(r9);
    L14:
        C1746fN r11 = C1746fN.A01(layoutObject);
        if (r6 == null) goto L17;
        r8 = r6.optJSONObject(A04(363, 9, 116));
    L17:
        A0B(new C1733fA(r11, C1746fN.A01(r8)));
        A0F(AbstractC1759fa.A01(r7));
        A0D(AbstractC1759fa.A00(r7));
        A09(r7.optInt(A04(19, 12, 43), 0));
        A0A(r7.optInt(A04(145, 19, 57), -1));
        this.A0V.putAll(A06(r7));
        this.A03 = r7.optInt(A04(91, 18, AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL), 0);
        this.A01 = r7.optInt(A04(109, 16, 95), 1);
        this.A0Q = r7.optBoolean(A04(759, 18, 99), false);
        this.A0P = r7.optBoolean(A04(715, 15, 56), false);
        this.A0M = r7.optBoolean(A04(730, 24, 37), false);
        this.A0N = r7.optBoolean(A04(TypedValues.MotionType.TYPE_PATHMOTION_ARC, 16, 22), false);
        this.A05 = r7.optInt(A04(31, 36, 12), 5000);
        this.A0D = r7.optString(A04(Sdk.SDKError.Reason.INVALID_JSON_BID_PAYLOAD_VALUE, 21, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE));
        this.A0O = r7.optBoolean(A04(623, 37, 50), false);
        this.A0H = r7.optBoolean(A04(561, 29, Sdk.SDKError.Reason.TPAT_ERROR_VALUE), false);
        this.A0G = r7.optBoolean(A04(MediaError.DetailedErrorCode.SMOOTH_NETWORK, 32, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE), false);
        this.A0F = r7.optBoolean(A04(278, 21, 14), false);
        this.A06 = Math.max(1, r7.optInt(A04(AdSize.FULL_BANNER_WIDTH, 27, 107), 1));
        this.A0J = r7.optBoolean(A04(412, 27, 90), false);
        this.A0I = r7.optBoolean(A04(378, 34, 80), false);
        this.A0K = r7.optBoolean(A04(439, 29, 38), true);
        this.A0L = r7.optBoolean(A04(503, 44, 77), false);
        this.A02 = r7.optInt(A04(67, 24, 4), this.A03);
        String r12 = r7.optString(A04(230, 2, 8));
        A0G(r12);
        A0Z.put(r12, r7.optString(A04(250, 28, AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL)));
        this.A0T = r7.optBoolean(A04(689, 26, 2), false);
        this.A0S = r7.optBoolean(A04(660, 29, 80), false);
        this.A0R = r7.optBoolean(A04(590, 17, 92), false);
        AbstractC1764ff.A04(r7, this.A0A);
        A25(r7);
        return;
    L10:
        throw new RuntimeException();
    L12:
        layoutObject = null;
        goto L14
    L11:
        r5 = A04(0, 0, 70);
        goto L5
    }

    public final void A3C(boolean r3) {
        this.A0E = r3;
    }

    public final void A3D(boolean r3) {
        this.A0M = r3;
    }

    public final boolean A3E() {
        return this.A0E;
    }

    public final boolean A3F() {
        if (A3O() == false) goto L5;
    L6:
        return true;
    L5:
        if (A3S() == true) goto L6;
        return false;
    }

    public final boolean A3G() {
        return this.A0F;
    }

    public final boolean A3H() {
        return this.A0G;
    }

    public final boolean A3I() {
        return this.A0H;
    }

    public final boolean A3J() {
        return this.A0I;
    }

    public final boolean A3K() {
        return this.A0J;
    }

    public final boolean A3L() {
        return this.A0K;
    }

    public final boolean A3M() {
        return this.A0L;
    }

    public final boolean A3N() {
        return this.A0M;
    }

    public final boolean A3O() {
        return this.A0N;
    }

    public final boolean A3P() {
        return this.A0O;
    }

    public final boolean A3Q() {
        return this.A0P;
    }

    public final boolean A3R() {
        return this.A0Q;
    }

    public final boolean A3S() {
        return this.A0R;
    }

    public final boolean A3T() {
        return this.A0S;
    }

    public final boolean A3U() {
        return this.A0T;
    }
}
