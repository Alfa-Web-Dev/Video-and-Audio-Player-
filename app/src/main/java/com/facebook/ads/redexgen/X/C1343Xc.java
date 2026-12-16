package com.facebook.ads.redexgen.X;

import androidx.media3.muxer.WebmConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class C1343Xc {
    public static byte[] A00;
    public static final C1343Xc A01 = null;

    static {
        A02();
        A01 = new C1343Xc();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 77);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A00 = new byte[]{-39, -61, -64, -45, -64, -78, -60, -58, -52, -60, -51, -45, -46, -26, -29, -10, -29, -42, -12, -29, -27, -19, 4, 13, 3, -13, 8, 12, 4, -27, -23, -30, -59, -22, -24, -27, -22, -31, -49, -20, -31, -33, 25, 12, 19, 8, 27, 16, 29, 12, -17, 12, 16, 14, 15, 27, -32, -45, -38, -49, -30, -41, -28, -45, -59, -41, -46, -30, -42, 2, -11, -4, -15, 4, -7, 6, -11, -24, -26, -39, -32, -43, -24, -35, -22, -39, -51, 51, 48, 53, 34, 53, 42, 48, 47, 5, 38, 40, 51, 38, 38, 52, -7, -21, -19, -13, -21, -12, -6, -54, -25, -6, -25, -48, -7, -11, -12, -18, -17, -36, -19, -17, -49, -28, -24, -32, 47, 48, 37, 31, 39, 33, 46, -3, 47, 47, 33, 48, 5, 32, 54, 55, 44, 38, 46, 40, 53, 23, 60, 51, 40, -63, -74, -70, -78, -97, -82, -69, -76, -78, 52, 41, 45, 37, 22, 33, 44, 53, 37, -10, -12, -29, -27, -19, -59, -15, -17, -14, -15, -11, -21, -10, -21, -15, -16, -11, -15, -17, -34, -32, -24, -63, -34, -15, -34, -57, -16, -20, -21, 4, 2, -15, -13, -5, -34, -15, -3, -11};
    }

    public C1343Xc() {
    }

    @JvmStatic
    public static final List<Xd> A01(String r31) throws JSONException {
        C1g.A09(r31, A00(29, 13, 47));
        ArrayList r3 = new ArrayList();
        JSONArray r13 = new JSONObject(r31).getJSONObject(A00(169, 17, 53)).getJSONArray(A00(0, 1, 88));
        int r4 = 0;
        int r11 = r13.length();
    L3:
        if (r4 >= r11) goto L8;
        JSONObject imfTrack = r13.getJSONObject(r4).getJSONObject(A00(13, 9, 53));
        String r25 = imfTrack.getString(A00(199, 9, 67));
        JSONObject r7 = new JSONObject(imfTrack.getString(A00(WebmConstants.MkvEbmlElement.PIXEL_HEIGHT, 13, 48)));
        String r6 = r7.getString(A00(140, 11, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE));
        String r5 = r7.getString(A00(Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE, 14, 111));
        C1g.A06(r6);
        C1g.A06(r5);
        C1344Xe r10 = new C1344Xe(r6, r5);
        JSONArray r9 = imfTrack.getJSONArray(A00(1, 12, 18));
        int r8 = 0;
        int r12 = r9.length();
    L5:
        if (r8 >= r12) goto L7;
        JSONObject dataTrack = r9.getJSONObject(r8);
        String r14 = A00(151, 9, 0);
        JSONObject r15 = dataTrack.getJSONObject(r14).getJSONObject(A00(Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE, 9, 46));
        String r16 = A00(160, 9, Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE);
        long r26 = r15.getLong(r16);
        long r28 = dataTrack.getJSONObject(r14).getJSONObject(A00(22, 7, 82)).getLong(r16);
        JSONObject r17 = new JSONObject(dataTrack.getString(A00(102, 15, 57)));
        C1g.A06(r25);
        r3.add(new Xd(r25, r26, r28, r10, new C1345Xf(r17.getDouble(A00(69, 9, 67)), r17.getDouble(A00(78, 9, 39)), r17.getDouble(A00(56, 13, 33)), r17.getDouble(A00(42, 14, 90)), r17.getDouble(A00(87, 15, 116)))));
        r8 = r8 + 1;
        goto L5
    L7:
        r4 = r4 + 1;
        goto L3
    L8:
        return r3;
    }
}
