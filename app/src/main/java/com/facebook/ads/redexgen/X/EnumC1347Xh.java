package com.facebook.ads.redexgen.X;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.inmobi.media.core.config.models.AdConfig;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC1347Xh extends Enum<EnumC1347Xh> {
    public static byte[] A01;
    public static String[] A02;
    public static final /* synthetic */ EnumC1347Xh[] A03 = null;
    public static final EnumC1347Xh A04 = null;
    public static final EnumC1347Xh A05 = null;
    public static final EnumC1347Xh A06 = null;
    public static final EnumC1347Xh A07 = null;
    public static final EnumC1347Xh A08 = null;
    public static final EnumC1347Xh A09 = null;
    public static final EnumC1347Xh A0A = null;
    public final String A00;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 15);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A01 = new byte[]{12, 27, 8, 8, 11, 28, 17, 12, 11, 2, 1, 25, 17, 26, 6, 28, 11, 29, 6, 1, 2, 10, 115, 122, 103, 118, 112, 106, 112, 123, 113, 56, 57, 41, 57, 35, 34, 38, 35, 34, 41, 52, 35, 48, 48, 51, 36, 31, 4, 29, 29, 14, 23, 30, 3, 28, 16, 5, 63, 57, 62, 42, 45, 47, 41, 51, 34, 35, 56, 51, 62, 41, 45, 40, 53, 110, 117, 112, 117, 116, 108, 117, 112, 102, 110, 115, 110, 105, 96, 120, 97, 104, 117, 120, 108, 98, 126, 116, 59, 44, 63, 63, 60, 43, 6, 59, 60, 53, 54, 46, 6, 45, 49, 43, 60, 42, 49, 54, 53, 61, 118, 127, 98, 115, 117, 79, 117, 126, 116, 108, 109, 93, 109, 119, 118, 114, 119, 118, 93, 96, 119, 100, 100, 103, 112, 104, 115, 106, 106, 89, 96, 105, 116, 107, 103, 114, 122, 124, 123, 111, 104, 106, 108, 86, 103, 102, 125, 86, 123, 108, 104, 109, 112, 64, 91, 94, 91, 90, 66, 91, 79, 89, 81, 76, 81, 86, 95, 103, 94, 87, 74, 103, 83, 93, 65, 75};
    }

    static {
        A02 = new String[]{"AE", "GdqVhwG", "E2pty4F6L2pY8xgEi08F0ThEIxbvQYM7", "bGcXHf51b7qKY2cVQuFG4hvr8nfoBqtw", "0zqu30E6twhPOlj0YvlQme6TDnHd2Dwf", "XtqT", "MPjdZYbpYME1R1FRzCZ9y0KNHKbPXSOu", "BFSocIsH3UKFU9n"};
        A01();
        A09 = new EnumC1347Xh(A00(75, 7, 52), 0, A00(TTAdConstant.IMAGE_MODE_VERTICAL_IMG_173, 7, 58));
        A07 = new EnumC1347Xh(A00(47, 11, 94), 1, A00(145, 11, 9));
        A0A = new EnumC1347Xh(A00(82, 16, 40), 2, A00(180, 16, 55));
        A06 = new EnumC1347Xh(A00(31, 16, Sdk.SDKError.Reason.TPAT_ERROR_VALUE), 3, A00(129, 16, 13));
        A08 = new EnumC1347Xh(A00(58, 17, 99), 4, A00(156, 17, 6));
        A05 = new EnumC1347Xh(A00(22, 9, 58), 5, A00(AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL, 9, 31));
        A04 = new EnumC1347Xh(A00(0, 22, 65), 6, A00(98, 22, 86));
        A03 = A02();
    }

    public EnumC1347Xh(String r3, int r4, String r5) {
        super(r3, r4);
        this.A00 = r5;
    }

    public static /* synthetic */ EnumC1347Xh[] A02() {
        EnumC1347Xh[] r4 = new EnumC1347Xh[7];
        r4[0] = A09;
        r4[1] = A07;
        r4[2] = A0A;
        r4[3] = A06;
        r4[4] = A08;
        EnumC1347Xh r3 = A05;
        String[] r5 = A02;
        String r6 = r5[3];
        String r7 = r5[6];
        if (r6.charAt(13) == r7.charAt(13)) goto L7;
        A02[4] = "Eo798DzpF8Ehy03P2RHnCXH07z0EfKCh";
        r4[5] = r3;
        r4[6] = A04;
        return r4;
    L7:
        throw new RuntimeException();
    }

    public static EnumC1347Xh valueOf(String r3) {
        return (EnumC1347Xh) Enum.valueOf(EnumC1347Xh.class, r3);
    }

    public static EnumC1347Xh[] values() {
        return (EnumC1347Xh[]) A03.clone();
    }
}
