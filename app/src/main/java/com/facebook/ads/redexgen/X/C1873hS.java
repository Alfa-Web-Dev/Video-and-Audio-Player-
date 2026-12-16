package com.facebook.ads.redexgen.X;

import android.net.Uri;
import androidx.media3.muxer.WebmConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.hS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class C1873hS {
    public static byte[] A03;
    public static String[] A04;
    public static final C1875hU A05 = null;
    public final InterfaceC2226nG A00;
    public final C1863hI A01;
    public final String A02;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A03, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 103);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        if (A04[4].charAt(10) == 'P') goto L7;
        A04[1] = "hrwg9pJtvjpdrcC873Yu2v";
        A03 = new byte[]{43, 13, 8, 41, 26, 9, 2, 24, 33, 13, 2, 13, 11, 9, 30, 107, 124, 125, 125, 102, 103, 93, 112, 121, 108, 61, 42, 43, 43, 48, 49, 0, 43, 38, 47, 58, 100, 107, 110, 98, 105, 115, 83, 104, 108, 98, 105, 44, 32, 33, 59, 42, 33, 59, 16, 42, 33, 44, 32, 43, 38, 33, 40, 54, 33, 33, 60, 33, 12, 48, 60, 55, 54, 48, 39, 39, 58, 39, 10, 49, 58, 56, 52, 60, 59, 112, 103, 103, 122, 103, 74, 120, 112, 102, 102, 116, 114, 112, 21, 6, 21, 30, 4, 47, 30, 17, 29, 21, 42, 44, 32, 40, 18, 40, 33, 44, 61, 62, 40, 41, 18, 57, 36, 32, 40, 18, 32, 62, 17, 13, 0, 24, 0, 3, 13, 4, 62, 23, 4, 19, 18, 8, 14, 15, 85, 66, 74, 72, 83, 66, 114, 85, 78, 118, 97, 105, 107, 112, 97, 91, 113, 118, 109, 47, 56, 46, 50, 40, 47, 62, 56, 2, 41, 36, 45, 56, 76, 90, 76, 76, 86, 80, 81, 118, 91, 104, 126, 104, 104, 114, 116, 117, 68, 114, 127, 118, 109, 119, 97, 106, 93, 122, 93, 108, 109, 112, 111, 99, 110, 107, 120, 103, 102, 35, 56, 34, 52, 63, 8, 46, 8, 57, 56, 37, 58, 54, 59, 62, 45, 50, 51, 76, 74, 89, 91, 83, 81, 86, 95, 103, 76, 87, 83, 93, 86, 29, 15, 8, 28, 3, 15, 29, 53, 6, 5, 11, 14, 53, 30, 3, 7, 15, 53, 7, 25};
        return;
    L7:
        throw new RuntimeException();
    }

    static {
        A04 = new String[]{"qrfVbd1szZXpaDF37YBKa4KhlCSXMUG1", "LkToUZmjnXYZ8zAlX3Xd5XpVpJ", "dtos9hlSZw1wcSUNcIngEfvfSBjQ8801", "XhFG69f7NGNAgvflFzGrLtN8mvEZnyz9", "LNKnnczfI0BTymblElxatI2JefMXQZ8f", "RNTbsFCRARL3UTDGiYOwBDK6a7E4R9Rl", "924ahyjdKPQTYV2ptSpaB83FGt4ck9U2", "GlkbZBsmC7Tu4fyGBblC"};
        A02();
        A05 = new C1875hU(null);
    }

    public C1873hS(String r9, InterfaceC2226nG r10, String r11, Uri r12, long r13) {
        C1g.A09(r9, A00(36, 11, 96));
        C1g.A09(r10, A00(1, 14, 11));
        C1g.A09(r11, A00(WebmConstants.MkvEbmlElement.PIXEL_WIDTH, 9, 88));
        C1g.A09(r12, A00(IjkMediaMeta.FF_PROFILE_H264_HIGH_444, 9, 64));
        this.A02 = r9;
        this.A00 = r10;
        this.A01 = new C1863hI(r11, this.A02, r12, r13);
    }

    private final Map<String, String> A01() {
        LinkedHashMap r5 = new LinkedHashMap();
        String r3 = this.A01.A08();
        r5.put(A00(WebmConstants.MkvEbmlElement.FLAG_ENABLED, 10, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE), r3);
        String r4 = this.A01.A09();
        r5.put(A00(WebmConstants.MkvEbmlElement.TIMESTAMP, 14, 95), r4);
        String r6 = this.A01.A03().toString();
        r5.put(A00(153, 10, 99), r6);
        String r7 = String.valueOf(this.A01.A02());
        r5.put(A00(128, 16, 6), r7);
        String r8 = this.A01.A07();
        if (r8 == null) goto L5;
        r5.put(A00(WebmConstants.MkvEbmlElement.SIMPLE_BLOCK, 13, 58), r8);
    L5:
        String r9 = this.A01.A06();
        if (r9 == null) goto L10;
        String it = A04[6];
        if (it.charAt(5) == 'K') goto L12;
        A04[2] = "1kiLS9m4B5YIiG73t75Tmj0nSl7nxM5C";
        r5.put(A00(47, 16, 40), r9);
        goto L10
    L12:
        throw new RuntimeException();
    L10:
        return r5;
    }

    private final void A03(EnumC2233nN r4, Map<String, String> r5) {
        r5.put(A00(98, 10, 23), r4.A03());
        this.A00.ACf(this.A02, r5);
    }

    public final void A04() {
        Map<String, String> r5 = A01();
        Long r3 = this.A01.A04();
        if (r3 == null) goto L5;
        long r4 = r3.longValue();
        r5.put(A00(108, 20, 42), String.valueOf(r4));
    L5:
        A03(EnumC2233nN.A0g, r5);
    }

    public final void A05() {
        this.A01.A0A();
        Map<String, String> r4 = A01();
        r4.put(A00(108, 20, 42), A00(0, 1, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE));
        A03(EnumC2233nN.A0h, r4);
    }

    public final void A06() {
        this.A01.A0C();
        A03(EnumC2233nN.A0j, A01());
    }

    public final void A07() {
        this.A01.A0C();
        A03(EnumC2233nN.A0l, A01());
    }

    public final void A08() {
        Map<String, String> r5 = A01();
        Long r3 = this.A01.A04();
        if (r3 == null) goto L5;
        long r4 = r3.longValue();
        r5.put(A00(108, 20, 42), String.valueOf(r4));
    L5:
        A03(EnumC2233nN.A0f, r5);
    }

    public final void A09() {
        A03(EnumC2233nN.A0m, A01());
    }

    public final void A0A(float r7, float r8, int r9, int r10) {
        if (A05.A00(r7, r8, r9, r10) == true) goto L5;
        return;
    L5:
        float xNormalized = r10;
        Map<String, String> r5 = A01();
        r5.put(A00(195, 18, 101), String.valueOf(r7 / r9));
        r5.put(A00(Sdk.SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE, 18, 48), String.valueOf(r8 / xNormalized));
        Long r3 = this.A01.A04();
        if (r3 == null) goto L8;
        long it = r3.longValue();
        r5.put(A00(108, 20, 42), String.valueOf(it));
    L8:
        A03(EnumC2233nN.A0n, r5);
    }

    public final void A0B(C1874hT r8) {
        this.A01.A0B();
        Map<String, String> r4 = A01();
        Long r3 = this.A01.A05();
        if (r3 == null) goto L5;
        long r5 = r3.longValue();
        r4.put(A00(245, 20, 13), String.valueOf(r5));
    L5:
        if (r8 == null) goto L9;
        String r6 = String.valueOf(r8.A02());
        r4.put(A00(63, 10, 52), r6);
        r4.put(A00(73, 12, 50), r8.A03());
        String msg = r8.A04();
        if (msg == null) goto L9;
        r4.put(A00(85, 13, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE), msg);
    L9:
        A03(EnumC2233nN.A0i, r4);
    }

    public final void A0C(C1874hT r8) {
        this.A01.A0B();
        Map<String, String> r4 = A01();
        Long r3 = this.A01.A05();
        if (r3 == null) goto L5;
        long r5 = r3.longValue();
        r4.put(A00(245, 20, 13), String.valueOf(r5));
    L5:
        if (r8 == null) goto L9;
        String r6 = String.valueOf(r8.A02());
        r4.put(A00(63, 10, 52), r6);
        r4.put(A00(73, 12, 50), r8.A03());
        String msg = r8.A04();
        if (msg == null) goto L9;
        r4.put(A00(85, 13, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE), msg);
    L9:
        A03(EnumC2233nN.A0k, r4);
    }

    public final void A0D(String r5) {
        C1g.A09(r5, A00(15, 10, 110));
        Map<String, String> r3 = A01();
        r3.put(A00(25, 11, 56), r5);
        A03(EnumC2233nN.A0d, r3);
    }
}
