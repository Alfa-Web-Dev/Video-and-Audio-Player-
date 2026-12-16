package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.protocol.AdPlacementType;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.nx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC2267nx extends Enum<EnumC2267nx> {
    public static byte[] A01;
    public static final /* synthetic */ EnumC2267nx[] A02 = null;

    @Deprecated
    public static final EnumC2267nx A03 = null;
    public static final EnumC2267nx A04 = null;
    public static final EnumC2267nx A05 = null;
    public static final EnumC2267nx A06 = null;
    public static final EnumC2267nx A07 = null;
    public static final EnumC2267nx A08 = null;
    public static final EnumC2267nx A09 = null;
    public static final EnumC2267nx A0A = null;
    public static final EnumC2267nx A0B = null;
    public static final EnumC2267nx A0C = null;
    public static final EnumC2267nx A0D = null;
    public static final EnumC2267nx A0E = null;
    public static final EnumC2267nx A0F = null;
    public static final EnumC2267nx A0G = null;
    public static final EnumC2267nx A0H = null;
    public static final EnumC2267nx A0I = null;
    public static final EnumC2267nx A0J = null;
    public final int A00;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 60);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A01 = new byte[]{-104, -117, -98, -109, -96, -113, -87, 124, 127, 122, -55, -68, -49, -60, -47, -64, -38, -67, -68, -55, -55, -64, -51, -92, -105, -86, -97, -84, -101, -75, -85, -92, -95, -92, -91, -83, -92, -45, -58, -40, -62, -45, -59, -58, -59, -32, -41, -54, -59, -58, -48, -52, -59, -62, -59, -58, -50, -59, -61, -65, -52, -69, -82, -63, -74, -61, -78, -52, -71, -82, -69, -79, -64, -80, -82, -67, -78, -52, -98, -93, -52, -90, -54, -58, -45, -62, -75, -56, -67, -54, -71, -45, -60, -61, -58, -56, -58, -75, -67, -56, -45, -83, -45, -91, -86, -25, -29, -16, -33, -46, -27, -38, -25, -42, -16, -28, -30, -26, -46, -29, -42, -16, -62, -16, -62, -51, -55, -42, -55, -68, -50, -72, -55, -69, -68, -69, -42, -51, -64, -69, -68, -58, -19, -37, -40, -20, -33, -37, -19, -11, -40, -41, -28, -28, -37, -24, -11, -56, -53, -58, -85, -103, -106, -86, -99, -103, -85, -77, -106, -107, -94, -94, -103, -90, -77, -119, -124, -69, -87, -90, -70, -83, -87, -69, -61, -90, -91, -78, -78, -87, -74, -61, -99, -108, -80, -98, -101, -81, -94, -98, -80, -72, -101, -102, -89, -89, -98, -85, -72, -91, -98, -96, -102, -100, -78, -109, -127, 126, -110, -123, -127, -109, -101, -123, -118, -112, -127, -114, -113, -112, -123, -112, -123, 125, -120, -101, -124, -117, -114, -123, -106, -117, -118, -112, 125, -120, -28, -46, -49, -29, -42, -46, -28, -20, -42, -37, -31, -46, -33, -32, -31, -42, -31, -42, -50, -39, -20, -31, -50, -49, -39, -46, -31, -96, -114, -117, -97, -110, -114, -96, -88, -110, -105, -99, -114, -101, -100, -99, -110, -99, -110, -118, -107, -88, -98, -105, -108, -105, -104, -96, -105, -59, -77, -80, -60, -73, -77, -59, -51, -73, -68, -62, -77, -64, -63, -62, -73, -62, -73, -81, -70, -51, -60, -77, -64, -62, -73, -79, -81, -70};
    }

    static {
        A02();
        A07 = new EnumC2267nx(A01(51, 7, 59), 0, 0);
        A0F = new EnumC2267nx(A01(194, 21, 29), 1, 4);
        A0D = new EnumC2267nx(A01(160, 17, 24), 2, 5);
        A0E = new EnumC2267nx(A01(177, 17, 40), 3, 6);
        A0C = new EnumC2267nx(A01(142, 18, 90), 4, 7);
        A0I = new EnumC2267nx(A01(273, 28, 13), 5, 100);
        A0G = new EnumC2267nx(A01(215, 31, 0), 6, 101);
        A0J = new EnumC2267nx(A01(301, 29, 50), 7, 102);
        A0H = new EnumC2267nx(A01(246, 27, 81), 8, 103);
        A05 = new EnumC2267nx(A01(23, 14, 26), 9, 200);
        A04 = new EnumC2267nx(A01(10, 13, 63), 10, 500);
        A09 = new EnumC2267nx(A01(82, 23, 56), 11, 800);
        A08 = new EnumC2267nx(A01(58, 24, 49), 12, IMediaPlayer.MEDIA_INFO_NOT_SEEKABLE);
        A0A = new EnumC2267nx(A01(105, 20, 85), 13, IMediaPlayer.MEDIA_INFO_METADATA_UPDATE);
        A0B = new EnumC2267nx(A01(Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE, 17, 59), 14, 803);
        A03 = new EnumC2267nx(A01(0, 10, 14), 15, 201);
        A06 = new EnumC2267nx(A01(37, 14, 69), 16, 400);
        A02 = A03();
    }

    public EnumC2267nx(String r3, int r4, int r5) {
        super(r3, r4);
        this.A00 = r5;
    }

    public static EnumC2267nx A00(int r5) {
        EnumC2267nx[] r4 = values();
        int r3 = r4.length;
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L8;
        EnumC2267nx r7 = r4[r6];
        if (r7.A00 == r5) goto L6;
        r6 = r6 + 1;
        goto L3
    L6:
        return r7;
    L8:
        return null;
    }

    public static /* synthetic */ EnumC2267nx[] A03() {
        return new EnumC2267nx[]{A07, A0F, A0D, A0E, A0C, A0I, A0G, A0J, A0H, A05, A04, A09, A08, A0A, A0B, A03, A06};
    }

    public final int A04() {
        return this.A00;
    }

    public final AdPlacementType A05(C2097lA r3) {
        switch(ordinal()) {
            case 1: goto L19;
            case 2: goto L19;
            case 3: goto L19;
            case 4: goto L13;
            case 5: goto L11;
            case 6: goto L11;
            case 7: goto L11;
            case 8: goto L11;
            case 9: goto L9;
            case 10: goto L5;
            case 11: goto L9;
            case 12: goto L9;
            case 13: goto L9;
            case 14: goto L7;
            case 15: goto L5;
            case 16: goto L7;
            default: goto L5;
        };
    L5:
        return AdPlacementType.UNKNOWN;
    L7:
        return AdPlacementType.REWARDED_VIDEO;
    L9:
        return AdPlacementType.NATIVE;
    L11:
        return AdPlacementType.INTERSTITIAL;
    L13:
        if (C2205mv.A19(r3) == false) goto L17;
        return AdPlacementType.MEDIUM_RECTANGLE;
    L17:
        return AdPlacementType.BANNER;
    L19:
        return AdPlacementType.BANNER;
    }

    public static EnumC2267nx valueOf(String r3) {
        return (EnumC2267nx) Enum.valueOf(EnumC2267nx.class, r3);
    }

    public static EnumC2267nx[] values() {
        return (EnumC2267nx[]) A02.clone();
    }
}
