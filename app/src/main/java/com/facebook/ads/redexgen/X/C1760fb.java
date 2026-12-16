package com.facebook.ads.redexgen.X;

import android.net.Uri;
import androidx.media3.extractor.ts.TsExtractor;
import androidx.media3.muxer.WebmConstants;
import com.google.android.gms.ads.AdSize;
import com.vungle.ads.internal.protos.Sdk;
import java.io.Serializable;
import java.util.Arrays;
import java.util.UUID;
import org.jaudiotagger.audio.ogg.util.OggPageHeader;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.fb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1760fb implements Serializable {
    public static byte[] A0T = null;
    public static String[] A0U = null;
    public static final EnumC1761fc A0V = null;
    public static final EnumC1768fj A0W = null;
    public static final EnumC2624tm A0X = null;
    public static final long serialVersionUID = -5352540123250859603L;
    public int A00;
    public int A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public final int A0A;
    public final int A0B;
    public final int A0C;
    public final int A0D;
    public final EnumC1761fc A0E;
    public final EnumC1768fj A0F;
    public final EnumC2624tm A0G;
    public final String A0H;
    public final String A0I;
    public final String A0J;
    public final String A0K;
    public final String A0L;
    public final String A0M;
    public final boolean A0N;
    public final boolean A0O;
    public final boolean A0P;
    public final boolean A0Q;
    public final boolean A0R;
    public final boolean A0S;

    public static String A04(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A0T, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        int r3 = r7[r8] ^ r6;
        if (A0U[6].charAt(18) == 'U') goto L9;
        A0U[2] = "FjEz07QReKngvCKAACpwo";
        r7[r8] = (byte) (r3 ^ Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE);
        r8 = r8 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A09() {
        A0T = new byte[]{101, 66, 95, 88, 77, 64, 64, 95, 124, 114, 119, 122, 125, 116, 51, 67, 127, 114, 106, 114, 113, 127, 118, 99, 95, 82, 74, 19, 96, 71, 92, 65, 86, 19, 68, 90, 95, 95, 19, 82, 70, 71, 92, 94, 82, 71, 90, 80, 82, 95, 95, 74, 19, 92, 67, 86, 93, 19, 90, 93, 19, 104, 64, 86, 80, 64, 110, 64, 97, 93, 80, 72, 80, 83, 93, 84, 17, 80, 85, 89, 110, 124, 106, 121, 111, 110, 111, 43, 91, 103, 106, 114, 48, 63, 58, 54, 61, 39, 12, 39, 60, 56, 54, 61, 66, 85, 23, 22, 31, 18, 10, 44, 16, 31, 26, 16, 24, 44, 7, 22, 11, 7, 124, 119, 120, 123, 117, 124, 70, 124, 119, 125, 70, 122, 120, 107, 125, 46, 37, 42, 41, 39, 46, 20, 34, 37, 63, 57, 36, 20, 40, 42, 57, 47, 127, 118, 107, 122, 124, 125, 70, 119, 109, 125, 70, 118, 119, 70, 105, 117, 120, 96, 120, 123, 117, 124, 91, 89, 82, 89, 78, 85, 95, 99, 72, 89, 68, 72, 33, 38, 59, 60, 41, 38, 43, 45, 23, 33, 44, 45, 42, 48, 54, 43, 27, 39, 37, 54, 32, 27, 45, 39, 43, 42, 27, 49, 54, 40, 25, 3, 47, 0, 28, 17, 9, 17, 18, 28, 21, 47, 2, 21, 29, 31, 4, 21, 47, 22, 31, 2, 29, 17, 4, 77, 87, 123, 84, 72, 69, 93, 69, 70, 72, 65, 123, 82, 22, 123, 70, 69, 74, 74, 65, 86, 123, 75, 82, 65, 86, 72, 69, 93, 123, 71, 72, 77, 71, 79, 69, 70, 72, 65, 121, 99, 79, 96, 124, 113, 105, 113, 114, 124, 117, 79, 102, 34, 79, 114, 113, 126, 126, 117, 98, 79, 127, 102, 117, 98, 124, 113, 105, 79, 117, 126, 113, 114, 124, 117, 116, 81, 76, 87, 91, 80, 74, 95, 74, 87, 81, 80, 6, 26, 23, 15, 88, 17, 25, 25, 17, 26, 19, 88, 21, 25, 27, 34, 62, 51, 43, 51, 48, 62, 55, 13, 49, 38, 51, 13, 38, 55, 42, 38, 56, 36, 41, 49, 41, 42, 36, 45, 23, 44, 41, 60, 41, 75, 87, 90, 66, 90, 89, 87, 94, 100, 94, 85, 95, 100, 88, 90, 73, 95, 100, 95, 94, 72, 88, 73, 85, 88, 64, 88, 91, 85, 92, 102, 80, 87, 77, 75, 86, 102, 90, 88, 75, 93, 102, 93, 92, 74, 90, 102, 122, 119, 111, 119, 116, 122, 115, 73, 120, 98, 114, 73, 120, 121, 73, 119, 99, 98, 121, 73, 114, 127, 101, 123, 127, 101, 101, 111, 115, 126, 102, 126, 125, 115, 122, 64, 113, 107, 123, 64, 107, 118, 114, 122, 105, 117, 120, 96, 120, 123, 117, 124, 70, 107, 124, 125, 124, 106, 112, 126, 119, 70, 124, 119, 120, 123, 117, 124, 125, 55, 43, 38, 62, 38, 37, 43, 34, 24, 52, 44, 46, 55, 55, 38, 37, 43, 34, 24, 52, 34, 36, 40, 41, 35, 52, 122, 102, 107, 115, 107, 104, 102, 111, 85, 124, 56, 85, 104, 107, 100, 100, 111, 120, 85, 101, 124, 111, 120, 102, 107, 115, 85, 110, 111, 102, 107, 115, 75, 73, 94, 88, 90, 88, 83, 82, 85, 92, 100, 86, 94, 79, 83, 84, 95, 124, 126, 105, 96, 99, 109, 104, 101, 98, 107, 83, 124, 96, 109, 117, 109, 110, 96, 105, 83, 111, 99, 98, 120, 105, 98, 120, 83, 105, 98, 109, 110, 96, 105, 104, 27, 12, 30, 8, 27, 13, 12, 13, 54, 25, 5, 8, 16, 54, 29, 12, 17, 29, 124, 100, 102, 127, 127, 110, 109, 99, 106, 80, 124, 106, 108, 96, 97, 107, 124, 60, 63, 35, 46, 60, 39, 16, 60, 44, 61, 42, 42, 33, 16, 43, 58, 61, 46, 59, 38, 32, 33, 10, 9, 21, 24, 10, 17, 38, 10, 26, 11, 28, 28, 23, 38, 13, 28, 1, 13, 121, 98, 127, 103, 101, 124, 124, 109, 110, 96, 105, 83, 127, 105, 111, 99, 98, 104, 127, 74, 77, 86, 16, 15, 2, 3, 9, 57, 10, 3, 7, 2, 15, 8, 1, 57, 22, 10, 7, 31, 7, 4, 10, 3, 57, 3, 8, 7, 4, 10, 3, 2, 33, 62, 51, 50, 56, 8, 59, 50, 54, 51, 62, 57, 48, 8, 39, 59, 54, 46, 54, 53, 59, 50, 8, 34, 57, 36, 60, 62, 39, 39, 54, 53, 59, 50, 8, 35, 62, 58, 50, 107, 116, 121, 120, 114, 66, 105, 114, 66, 109, 113, 124, 100, 124, 127, 113, 120, 66, 105, 111, 124, 115, 110, 116, 105, 116, 114, 115, 91, 73, 78, 115, 90, 69, 73, 91, 115, 88, 69, 65, 73, 67, 89, 88, 115, 69, 66, 115, 65, 69, 64, 64, 69, 95, 73, 79, 67, 66, 72, 95};
    }

    static {
        A0U = new String[]{"U8UpqfD5GcCjHjfawFZje9GDKAZv", "HUavThSyJs21QkbQiVkA2MVijDNZ2nZM", "IARTRQxD0JaHLqaDLyMBN", "Hsg2CAAgFk1Vd6W6cseJD0UtB0g0pB8N", "UbckorOyb4FxR7xZ8GphAvSWlQBuZ4z3", "t3UgO82iTBj4Je3asj0XN1i1cbfA", "fleIFkN77EtPYIR4IZjCzdODP1NyIKiN", "OPDxW3mvsrdjNTdOIjiPk89aFloqol7I"};
        A09();
        A0X = EnumC2624tm.A05;
        A0V = EnumC1761fc.A03;
        A0W = EnumC1768fj.A04;
    }

    public C1760fb(String r8, String r9, int r10, String r11, String r12, EnumC2624tm r13, int r14, boolean r15, boolean r16, EnumC1761fc r17, boolean r18, String r19, boolean r20, boolean r21, int r22, String r23, String r24, int r25, String r26, boolean r27, boolean r28, int r29, boolean r30, int r31, String r32, boolean r33, boolean r34, EnumC1768fj r35) {
        if (r18 == false) goto L7;
        this.A0K = UUID.randomUUID().toString();
        Uri.Builder r6 = AbstractC2354pP.A00(r8).buildUpon();
        String r5 = this.A0K;
        this.A0J = r6.appendQueryParameter(A04(TsExtractor.TS_PACKET_SIZE, 11, 62), r5).appendQueryParameter(A04(92, 12, 37), r19).build().toString();
    L5:
        this.A0I = r9;
        this.A0B = r10;
        this.A0L = r11;
        this.A0H = r12;
        this.A0G = r13;
        this.A0D = r14;
        this.A0O = r15;
        this.A06 = r16;
        this.A0E = r17;
        this.A0P = r18;
        this.A09 = r20;
        this.A07 = r21;
        this.A01 = r22;
        this.A05 = r23;
        this.A04 = r24;
        this.A0C = r25;
        this.A0M = r26;
        this.A0S = r27;
        this.A0R = r28;
        this.A0A = r29;
        this.A08 = r30;
        this.A00 = r31;
        this.A03 = r32;
        this.A0Q = r33;
        this.A0N = r34;
        this.A0F = r35;
        return;
    L7:
        this.A0J = r8;
        this.A0K = null;
        goto L5
    }

    public static int A00(JSONObject r4) {
        JSONObject r3 = r4.optJSONObject(A04(362, 13, 62));
        if (r3 == null) goto L8;
        String r5 = A04(491, 26, 49);
        if (r3.has(r5) == false) goto L8;
        return r3.optInt(r5);
    L8:
        String r6 = A04(619, 17, Sdk.SDKError.Reason.TPAT_ERROR_VALUE);
        if (r4.has(r6) == false) goto L13;
        return r4.optInt(r6);
    L13:
        return r4.optInt(A04(676, 19, 122), 0);
    }

    public static int A01(JSONObject r3, JSONObject r4) {
        int playableSkippableTimeInSecs = r4.optInt(A04(449, 17, 105));
        int playableNTDTime = A00(r3);
        if (playableSkippableTimeInSecs <= 0) goto L7;
        if (playableSkippableTimeInSecs >= playableNTDTime) goto L7;
        return playableNTDTime - playableSkippableTimeInSecs;
    L7:
        return 0;
    }

    public static C1760fb A02(JSONObject r35) {
        JSONObject r3 = r35.optJSONObject(A04(362, 13, 62));
        if (r3 != null) goto L6;
        return null;
    L6:
        String r4 = A0V.name();
        EnumC1761fc r17 = EnumC1761fc.A00(r3.optString(A04(549, 17, 77), r4));
        String precachingMethodStr = A04(698, 30, 16);
        boolean r20 = r3.optBoolean(precachingMethodStr, false);
        String precachingMethodStr2 = A04(695, 3, 73);
        String r8 = r3.optString(precachingMethodStr2);
        String precachingMethodStr3 = A04(199, 19, 50);
        String r9 = r3.optString(precachingMethodStr3);
        int r10 = A00(r35);
        String r11 = A07(r3);
        String r12 = A05(r3);
        EnumC2624tm r13 = A03(r3);
        int r14 = r3.optInt(A04(795, 32, 90), 5000);
        if (r20 == true) goto L13;
        String precachingMethodStr4 = A04(Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE, 17, 61);
        if (r3.optBoolean(precachingMethodStr4, true) == false) goto L13;
        boolean r15 = true;
    L11:
        String precachingMethodStr5 = A04(122, 15, 111);
        boolean r16 = r3.optBoolean(precachingMethodStr5);
        String precachingMethodStr6 = A04(Sdk.SDKError.Reason.MRAID_JS_DOES_NOT_EXIST_VALUE, 25, 6);
        boolean r18 = r3.optBoolean(precachingMethodStr6);
        String precachingMethodStr7 = A04(104, 2, 87);
        String r19 = r35.optString(precachingMethodStr7);
        String precachingMethodStr8 = A04(466, 25, 111);
        boolean r21 = r3.optBoolean(precachingMethodStr8, false);
        String precachingMethodStr9 = A04(AdSize.LEADERBOARD_WIDTH, 39, 33);
        int r22 = r3.optInt(precachingMethodStr9, 5);
        String r23 = r35.optString(A04(397, 24, 79), A04(68, 11, 71));
        String r24 = r35.optString(A04(375, 22, 77), A04(330, 15, 0));
        String precachingMethodStr10 = A04(636, 22, 57);
        int r25 = r3.optInt(precachingMethodStr10, 2000);
        String r26 = A08(r3);
        String precachingMethodStr11 = A04(OggPageHeader.MAXIMUM_PAGE_HEADER_SIZE, 37, 102);
        boolean r27 = r3.optBoolean(precachingMethodStr11, true);
        String precachingMethodStr12 = A04(243, 39, 82);
        boolean r28 = r3.optBoolean(precachingMethodStr12, true);
        String precachingMethodStr13 = A04(517, 32, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE);
        int r29 = r3.optInt(precachingMethodStr13, 3000);
        String precachingMethodStr14 = A04(566, 35, 122);
        boolean r30 = r3.optBoolean(precachingMethodStr14, true);
        int r31 = A01(r35, r3);
        String r32 = A06(r3);
        String precachingMethodStr15 = A04(421, 28, 96);
        boolean isVideoLeadingPlayableEnabled = r3.optBoolean(precachingMethodStr15, false);
        String precachingMethodStr16 = A04(WebmConstants.MkvEbmlElement.FLAG_INTERLACED, 22, 111);
        boolean r34 = r3.optBoolean(precachingMethodStr16, false);
        String r5 = A0W.name();
        return new C1760fb(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, isVideoLeadingPlayableEnabled, r34, EnumC1768fj.A00(r3.optString(A04(767, 28, 107), r5)));
    L13:
        r15 = false;
        goto L11
    }

    public static EnumC2624tm A03(JSONObject r4) {
        int r3 = A0X.A04();
        int orientation = r4.optInt(A04(Sdk.SDKError.Reason.SILENT_MODE_MONITOR_ERROR_VALUE, 11, 72), r3);
        return EnumC2624tm.A00(orientation);
    }

    public static String A05(JSONObject r4) {
        JSONObject r5 = r4.optJSONObject(A04(WebmConstants.MkvEbmlElement.PIXEL_WIDTH, 12, 74));
        String r3 = A04(23, 45, 69);
        if (r5 != null) goto L6;
        return r3;
    L6:
        return r5.optString(A04(106, 16, 5), r3);
    }

    public static String A06(JSONObject r3) {
        String r4 = r3.optString(A04(345, 17, 36));
        if (r4 == null) goto L8;
        if (r4.isEmpty() == true) goto L8;
        return r4;
    L8:
        return A04(0, 7, 90);
    }

    public static String A07(JSONObject r4) {
        JSONObject r5 = r4.optJSONObject(A04(WebmConstants.MkvEbmlElement.PIXEL_WIDTH, 12, 74));
        String r3 = A04(79, 13, Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE);
        if (r5 != null) goto L6;
        return r3;
    L6:
        return r5.optString(A04(601, 18, 31), r3);
    }

    public static String A08(JSONObject r3) {
        String r4 = r3.optString(A04(658, 18, 15));
        if (r4 == null) goto L8;
        if (r4.isEmpty() == true) goto L8;
        return r4;
    L8:
        return A04(7, 16, 101);
    }

    public final int A0A() {
        return this.A00;
    }

    public final int A0B() {
        return this.A0A;
    }

    public final int A0C() {
        return this.A0B;
    }

    public final int A0D() {
        return this.A0C;
    }

    public final int A0E() {
        return this.A01;
    }

    public final int A0F() {
        return this.A0D;
    }

    public final EnumC1761fc A0G() {
        return this.A0E;
    }

    public final EnumC1768fj A0H() {
        return this.A0F;
    }

    public final EnumC2624tm A0I() {
        return this.A0G;
    }

    public final String A0J() {
        return this.A02;
    }

    public final String A0K() {
        return this.A0H;
    }

    public final String A0L() {
        return this.A0I;
    }

    public final String A0M() {
        return this.A0J;
    }

    public final String A0N() {
        return this.A03;
    }

    public final String A0O() {
        return this.A04;
    }

    public final String A0P() {
        return this.A05;
    }

    public final String A0Q() {
        return this.A0K;
    }

    public final String A0R() {
        return this.A0L;
    }

    public final String A0S() {
        return this.A0M;
    }

    public final void A0T(int r3) {
        this.A00 = r3;
    }

    public final void A0U(String r3) {
        this.A02 = r3;
    }

    public final void A0V(boolean r3) {
        this.A06 = r3;
    }

    public final void A0W(boolean r3) {
        this.A08 = r3;
    }

    public final boolean A0X() {
        return this.A06;
    }

    public final boolean A0Y() {
        return this.A0N;
    }

    public final boolean A0Z() {
        return this.A0O;
    }

    public final boolean A0a() {
        if (A0A() <= 0) goto L5;
    L8:
        return true;
    L5:
        if (A0b() == true) goto L8;
        if (A0Y() == true) goto L8;
        return false;
    }

    public final boolean A0b() {
        return this.A0Q;
    }

    public final boolean A0c() {
        return this.A07;
    }

    public final boolean A0d() {
        return this.A0P;
    }

    public final boolean A0e() {
        return this.A0R;
    }

    public final boolean A0f() {
        return this.A0S;
    }

    public final boolean A0g() {
        return this.A08;
    }

    public final boolean A0h() {
        return this.A09;
    }
}
