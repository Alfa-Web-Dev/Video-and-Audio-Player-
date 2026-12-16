package com.facebook.ads.redexgen.X;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Pair;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.mediarouter.media.MediaRouter;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.cast.MediaError;
import com.inmobi.media.core.config.models.AdConfig;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Sq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1234Sq {
    public static byte[] A0B;
    public static String[] A0C;
    public final MediaCodecInfo.CodecCapabilities A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final boolean A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;

    public static String A03(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0B, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 42);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A04() {
        A0B = new byte[]{-72, 12, 7, -72, 107, 95, -53, -65, -6, -27, -60, -10, -10, -8, -16, -24, -25, -48, -28, -5, -58, -21, -28, -15, -15, -24, -17, -60, -25, -19, -8, -10, -9, -16, -24, -15, -9, -67, -93, -97, -47, -47, -45, -53, -61, -62, -79, -45, -50, -50, -51, -48, -46, 126, -71, -101, -76, -67, -66, -59, -66, 111, -93, -111, 124, -89, -123, 127, -124, -39, -14, -5, -4, 3, -4, -83, -31, -49, -70, -27, -61, -67, -61, -120, -95, -86, -85, -78, -85, 92, -112, 126, 105, -108, 114, 109, 114, -128, -104, -105, -100, -108, 118, -94, -105, -104, -106, 124, -95, -103, -94, -57, -34, -15, -18, -20, -103, -86, -87, -107, -74, -102, -68, -73, -73, -74, -71, -69, 103, -94, -39, -50, -36, -39, -45, -50, -73, -30, -33, -67, -113, -115, -104, 110, -123, -72, -71, -82, -81, -77, 110, -127, -106, -125, 110, -124, -91, -93, -81, -92, -91, -78, -116, -118, -107, 107, -126, -75, -74, -85, -84, -80, 107, 126, -109, -128, 107, -127, -94, -96, -84, -95, -94, -81, 107, -80, -94, -96, -78, -81, -94, -35, -37, -26, -68, -37, -49, -32, -28, -45, -38, -38, -68, -28, -41, -46, -45, -35, -68, -42, -27, -68, -47, -35, -46, -49, -59, -61, -62, -64, -46, -45, -47, -35, -46, -45, -32, -101, -103, -92, 122, -103, -96, -105, 122, -94, -107, -112, -111, -101, 122, -112, -111, -113, -101, -112, -111, -98, 122, -108, -111, -94, -113, -79, -85, -117, -78, -112, -111, -114, -116, -54, -115, -56, -19, -16, -19, -4, 0, -11, 2, -15, -71, -4, -8, -19, 5, -18, -19, -17, -9, -36, -16, -33, -28, -22, -86, -82, -30, -21, -21, -35, -15, -32, -27, -21, -85, -35, -33, -81, -53, -33, -50, -45, -39, -103, -53, -41, -36, -105, -31, -52, -82, -62, -79, -74, -68, 124, -78, -82, -80, -128, -50, -30, -47, -42, -36, -100, -45, -39, -50, -48, -117, -97, -114, -109, -103, 89, -111, 97, 91, 91, 87, -117, -106, -117, -95, -87, -67, -84, -79, -73, 119, -81, 127, 121, 121, 117, -75, -76, -87, -65, -45, -25, -42, -37, -31, -95, -39, -27, -33, -17, 3, -14, -9, -3, -67, -5, -2, -62, -17, -69, -6, -17, 2, -5, 3, 23, 6, 11, 17, -47, 15, 18, 7, 9, -66, -46, -63, -58, -52, -116, -52, -51, -46, -48, -29, -9, -26, -21, -15, -79, -12, -29, -7, 2, 22, 5, 10, 16, -48, 23, 16, 19, 3, 10, 20, -75, -62, -59, -72, -76, -65, -59, -54, -61, -48, -48, -57, -50, -91, -47, -41, -48, -42, -112, -61, -91, -61, -46, -43, -87, -82, -89, -76, -76, -85, -78, -119, -75, -69, -76, -70, 116, -87, -89, -74, -71, -12, -7, -14, -1, -1, -10, -3, -44, 0, 6, -1, 5, -65, 4, 6, 1, 1, 0, 3, 5, -67, -79, -65, -53, -64, -63, -65, -118, -55, -59, -55, -63, 124, -51, -39, -50, -49, -51, -104, -38, -36, -39, -48, -45, -42, -49, -74, -49, -32, -49, -42, -106, -118, -15, -27, -10, -16, -19, -14, -72, -82, -63, -128, -84, 28, 10, 11, 27, 18, 23, 10, -24, -42, -34, -31, -37, -34, -24, -35, 9, -9, 3, 6, 2, -5, -24, -9, 10, -5, -60, -9, -39, -9, 6, 9, -91, -109, -97, -94, -98, -105, -124, -109, -90, -105, 96, -107, -109, -94, -91, -80, -98, -86, -83, -87, -94, -113, -98, -79, -94, 107, -80, -78, -83, -83, -84, -81, -79, 105, 93, -61, -75, -77, -59, -62, -75, 125, -64, -68, -79, -55, -78, -79, -77, -69, -39, -49, -32, -53, -89, -44, -54, -72, -57, -38, -53, -108, -55, -57, -42, -39, -33, -43, -26, -47, -83, -38, -48, -66, -51, -32, -47, -102, -49, -37, -30, -47, -34, -104, -116, -92, -102, -85, -106, 114, -97, -107, -125, -110, -91, -106, 95, -93, -96, -91, -110, -91, -106, -107, 93, 81, -13, -23, -6, -27, -63, -18, -28, -46, -31, -12, -27, -82, -13, -11, -16, -16, -17, -14, -12, -84, -96, -92, -102, -85, -106, 114, -97, -107, -125, -110, -91, -106, 95, -89, 116, -110, -95, -92, -81, -80, -87, -87, -96, -89, -96, -97, 104, -85, -89, -100, -76, -99, -100, -98, -90, -38, -51, -56, -55, -45, -109, -59, -38, -57, -91, -104, -109, -108, -98, 94, -109, -98, -101, -111, -88, 92, -91, -104, -94, -104, -98, -99, -87, -100, -105, -104, -94, 98, -101, -104, -87, -106, 25, 12, 7, 8, 18, -46, 27, -48, 25, 17, 7, -47, 18, 17, -43, -47, 25, 19, -36, -66};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 13 out of bounds for length 13
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final OA A0O(C1278Uk r11, C1278Uk r12) {
        int r9 = 0;
        if (N1.A1E(r11.A0W, r12.A0W) == true) goto L6;
        r9 = 0 | 8;
    L6:
        if (this.A0A == false) goto L45;
        int r5 = r11.A0F;
        int r4 = r12.A0F;
        String[] r3 = A0C;
        String r6 = r3[2];
        String r7 = r3[6];
        if (r6.charAt(13) != r7.charAt(13)) goto L10;
        A0C[0] = "RiyRAThMtf6WTf6qI3XmfNV3T";
        if (r5 == r4) goto L15;
        r9 = r9 | 1024;
    L15:
        if (this.A04 == true) goto L22;
        if (r11.A0L == r12.A0L) goto L19;
    L20:
        r9 = r9 | 512;
        goto L22
    L19:
        if (r11.A0A != r12.A0A) goto L20;
    L22:
        if (N1.A1E(r11.A0N, r12.A0N) == true) goto L25;
        r9 = r9 | 2048;
    L25:
        if (A0I(this.A03) == false) goto L33;
        boolean r8 = r11.A0A(r12);
        if (A0C[0].length() != 25) goto L29;
        A0C[4] = "cJ3aY5Vt0IDDVCHCJnrkQ";
        if (r8 == true) goto L33;
        r9 = r9 | 2;
        goto L33
    L29:
        throw new RuntimeException();
    L33:
        if (r9 != 0) goto L78;
        String r10 = this.A03;
        if (r11.A0A(r12) == false) goto L41;
        int r13 = 3;
    L37:
        String[] r14 = A0C;
        String r15 = r14[2];
        String r16 = r14[6];
        if (r15.charAt(13) != r16.charAt(13)) goto L40;
        String[] r17 = A0C;
        r17[7] = "hpHgVXjj432P0fqRUMDnTTjc";
        r17[3] = "FAUP5GhMj9bMp0Amp50EgaxI";
        return new OA(r10, r11, r12, r13, 0);
    L40:
        throw new RuntimeException();
    L41:
        r13 = 2;
    L78:
        return new OA(this.A03, r11, r12, 0, r9);
    L10:
        throw new RuntimeException();
    L45:
        if (r11.A06 == r12.A06) goto L48;
        r9 = r9 | 4096;
    L48:
        if (r11.A0G == r12.A0G) goto L51;
        r9 = r9 | 8192;
    L51:
        if (r11.A0C == r12.A0C) goto L53;
        r9 = r9 | 16384;
    L53:
        if (r9 != 0) goto L69;
        if (A03(371, 15, 100).equals(this.A02) == false) goto L69;
        Pair<Integer, Integer> r18 = TN.A0B(r11);
        String[] r19 = A0C;
        String r20 = r19[1];
        String r21 = r19[5];
        if (r20.length() != r21.length()) goto L59;
        String[] r22 = A0C;
        r22[2] = "dYZcDg4g3BcpvIWh7wqzqCtfCmY8cWRc";
        r22[6] = "Uq8kAmNirFT79ILf1ZuKCG3rW4EmeQ2v";
        Pair<Integer, Integer> r23 = TN.A0B(r12);
        if (r18 == null) goto L69;
        if (r23 == null) goto L69;
        int r24 = ((Integer) r18.first).intValue();
        int r25 = ((Integer) r23.first).intValue();
        if (r24 != 42) goto L69;
        if (r25 != 42) goto L69;
        return new OA(this.A03, r11, r12, 3, 0);
    L59:
        throw new RuntimeException();
    L69:
        if (r11.A0A(r12) == true) goto L72;
        r9 = r9 | 32;
    L72:
        if (A0H(this.A02) == false) goto L74;
        r9 = r9 | 2;
    L74:
        if (r9 != 0) goto L78;
        return new OA(this.A03, r11, r12, 1, 0);
    }

    static {
        A0C = new String[]{"oLlXQoa7CKi98rZAqgeKDyRaD", "y9", "WldeVHW0EZmwOIvKRDoOVhGzaq49ITW3", "gAMDsS7pGCpXLjWGTGXe8MDS", "RPSpIK979J9ElwnIJgJbq7", "JM", "g38S24wDL9kOrI1XTFszneZC3lVjC9nV", "aNH2Ls5e2mWjYSKINmzr3WHa"};
        A04();
    }

    public C1234Sq(String r3, String r4, String r5, MediaCodecInfo.CodecCapabilities r6, boolean r7, boolean r8, boolean r9, boolean r10, boolean r11, boolean r12) {
        this.A03 = (String) AbstractC1062Ln.A01(r3);
        this.A02 = r4;
        this.A01 = r5;
        this.A00 = r6;
        this.A05 = r7;
        this.A07 = r8;
        this.A09 = r9;
        this.A04 = r10;
        this.A08 = r11;
        this.A06 = r12;
        this.A0A = L8.A0F(r4);
    }

    public static int A00(String r6, String r7, int r8) {
        if (r8 <= 1) goto L5;
    L7:
        return r8;
    L5:
        if (N1.A02 < 26) goto L9;
        if (r8 > 0) goto L7;
    L9:
        if (A03(386, 10, AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL).equals(r7) == false) goto L11;
    L37:
        return r8;
    L11:
        if (A03(281, 10, 81).equals(r7) == true) goto L37;
        if (A0C[0].length() != 25) goto L15;
        A0C[4] = "v9y8rv6hX5zHspBGzxHsCsJD2WyGa";
        if (A03(300, 12, 64).equals(r7) == true) goto L37;
        if (A03(371, 15, 100).equals(r7) == true) goto L37;
        if (A03(415, 12, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE).equals(r7) == true) goto L37;
        if (A03(396, 10, 51).equals(r7) == true) goto L37;
        if (A03(406, 9, 88).equals(r7) == true) goto L37;
        if (A03(322, 10, 67).equals(r7) == true) goto L37;
        String[] r3 = A0C;
        if (r3[2].charAt(13) != r3[6].charAt(13)) goto L15;
        String[] r4 = A0C;
        r4[1] = "tU";
        r4[5] = "0P";
        if (A03(MediaError.DetailedErrorCode.SMOOTH_NO_MEDIA_DATA, 15, 0).equals(r7) == true) goto L37;
        if (A03(347, 15, 30).equals(r7) == true) goto L37;
        if (A03(362, 9, 72).equals(r7) == true) goto L37;
        if (A03(291, 9, 82).equals(r7) == false) goto L44;
        int r5 = 6;
    L41:
        MV.A07(A03(97, 14, 9), A03(10, 29, 89) + r6 + A03(6, 3, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE) + r8 + A03(0, 4, 110) + r5 + A03(MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_VOLUME_CHANGED, 1, 5));
        return r5;
    L44:
        if (A03(312, 10, 35).equals(r7) == false) goto L46;
        r5 = 16;
        goto L41
    L46:
        r5 = 30;
    L15:
        throw new RuntimeException();
    }

    public static Point A01(MediaCodecInfo.VideoCapabilities r3, int r4, int r5) {
        int heightAlignment = r3.getWidthAlignment();
        int widthAlignment = r3.getHeightAlignment();
        return new Point(N1.A05(r4, heightAlignment) * heightAlignment, N1.A05(r5, widthAlignment) * widthAlignment);
    }

    public static C1234Sq A02(String r14, String r15, String r16, MediaCodecInfo.CodecCapabilities r17, boolean r18, boolean r19, boolean r20, boolean r21, boolean r22) {
        if (r21 == true) goto L21;
        if (r17 == null) goto L21;
        if (A09(r17) == false) goto L21;
        if (A0J(r14) == true) goto L21;
        boolean r12 = true;
    L10:
        if (r17 != null) goto L12;
    L20:
        boolean r13 = false;
    L14:
        if (r22 == true) goto L24;
        if (r17 == null) goto L27;
        boolean r3 = A0B(r17);
        String[] r4 = A0C;
        String r5 = r4[2];
        String r6 = r4[6];
        if (r5.charAt(13) != r6.charAt(13)) goto L19;
        String[] r7 = A0C;
        r7[7] = "aXXT7kiDz9BwRpDVbDFYUgBC";
        r7[3] = "DuwV3KSslz32TPCjrEqhsbPE";
        if (r3 == false) goto L27;
    L19:
        throw new RuntimeException();
    L27:
        boolean r110 = false;
    L26:
        return new C1234Sq(r14, r15, r16, r17, r18, r19, r20, r12, r13, r110);
    L24:
        r110 = true;
        goto L26
    L12:
        if (A0D(r17) == false) goto L20;
        r13 = true;
    L21:
        r12 = false;
        goto L10
    }

    private void A05(String r6) {
        StringBuilder r3 = new StringBuilder().append(A03(39, 16, 52)).append(r6);
        String r4 = A03(MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_PRESENTATION_DISPLAY_CHANGED, 3, 67);
        String r5 = r3.append(r4).append(this.A03).append(A03(4, 2, 21)).append(this.A02).append(r4).append(N1.A04).append(A03(MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_VOLUME_CHANGED, 1, 5)).toString();
        MV.A04(A03(97, 14, 9), r5);
    }

    private void A06(String r6) {
        StringBuilder r3 = new StringBuilder().append(A03(Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE, 11, 29)).append(r6);
        String r4 = A03(MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_PRESENTATION_DISPLAY_CHANGED, 3, 67);
        String r5 = r3.append(r4).append(this.A03).append(A03(4, 2, 21)).append(this.A02).append(r4).append(N1.A04).append(A03(MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_VOLUME_CHANGED, 1, 5)).toString();
        MV.A04(A03(97, 14, 9), r5);
    }

    public static boolean A07() {
        String r6 = N1.A03;
        String[] r3 = A0C;
        String r4 = r3[2];
        String r5 = r3[6];
        if (r4.charAt(13) != r5.charAt(13)) goto L5;
        A0C[0] = "LKEfchgav5NyhDOuNU7CGcFAh";
        if (r6.equals(A03(532, 7, 127)) == false) goto L9;
    L16:
        return true;
    L9:
        if (N1.A03.equals(A03(427, 6, 41)) == true) goto L16;
        if (N1.A06.startsWith(A03(55, 14, 37)) == true) goto L16;
        if (N1.A06.startsWith(A03(69, 14, 99)) == true) goto L16;
        if (N1.A06.startsWith(A03(83, 14, 18)) == true) goto L16;
        return false;
    L5:
        throw new RuntimeException();
    }

    public static /* synthetic */ boolean A08() {
        return A07();
    }

    public static boolean A09(MediaCodecInfo.CodecCapabilities r3) {
        if (N1.A02 < 19) goto L8;
        boolean r4 = A0A(r3);
        if (A0C[0].length() != 25) goto L7;
        String[] r5 = A0C;
        r5[7] = "Vmu2s80uPCzr5FuU7WC5bUFk";
        r5[3] = "1Foy1IVOUtqBUGA1eQyxsNb1";
        if (r4 == false) goto L8;
        return true;
    L7:
        throw new RuntimeException();
    L8:
        return false;
    }

    public static boolean A0A(MediaCodecInfo.CodecCapabilities r3) {
        return r3.isFeatureSupported(A03(MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_ANOTHER_SELECTED, 17, 98));
    }

    public static boolean A0B(MediaCodecInfo.CodecCapabilities r3) {
        if (N1.A02 >= 21) goto L5;
    L8:
        return false;
    L5:
        if (A0C(r3) == false) goto L8;
        return true;
    }

    public static boolean A0C(MediaCodecInfo.CodecCapabilities r3) {
        return r3.isFeatureSupported(A03(598, 15, 38));
    }

    public static boolean A0D(MediaCodecInfo.CodecCapabilities r3) {
        if (N1.A02 >= 21) goto L5;
    L8:
        return false;
    L5:
        if (A0E(r3) == false) goto L8;
        return true;
    }

    public static boolean A0E(MediaCodecInfo.CodecCapabilities r3) {
        return r3.isFeatureSupported(A03(TypedValues.TransitionType.TYPE_TRANSITION_FLAGS, 17, 17));
    }

    public static boolean A0F(MediaCodecInfo.VideoCapabilities r5, int r6, int r7, double r8) {
        Point alignedSize = A01(r5, r6, r7);
        int r4 = alignedSize.x;
        int r3 = alignedSize.y;
        if (r8 == (-1.0d)) goto L7;
        if (r8 < 1.0d) goto L7;
        return r5.areSizeAndRateSupported(r4, r3, Math.floor(r8));
    L7:
        return r5.isSizeSupported(r4, r3);
    }

    @MetaExoPlayerCustomization
    private boolean A0G(C1278Uk r10, boolean r11) {
        Pair<Integer, Integer> r3 = TN.A0B(r10);
        if (r3 != null) goto L5;
        return true;
    L5:
        int r4 = ((Integer) r3.first).intValue();
        int level = ((Integer) r3.second).intValue();
        if (A03(733, 18, 5).equals(r10.A0W) == false) goto L15;
        boolean r5 = A03(724, 9, 58).equals(this.A02);
        if (A0C[0].length() != 25) goto L10;
        A0C[4] = "AI6styYSgKhrDy2zcVgnFC";
        if (r5 == false) goto L24;
        r4 = 8;
        level = 0;
        goto L15
    L24:
        String r6 = A03(751, 10, 9);
        String r7 = this.A02;
        String[] r8 = A0C;
        if (r8[1].length() != r8[5].length()) goto L27;
        A0C[4] = "xEjeYwLRkZ96";
        if (r6.equals(r7) == false) goto L15;
        r4 = 2;
        level = 0;
        goto L15
    L27:
        throw new RuntimeException();
    L10:
        throw new RuntimeException();
    L15:
        if (this.A0A == true) goto L31;
        String[] r9 = A0C;
        if (r9[7].length() == r9[3].length()) goto L21;
        A0C[0] = "HMpBjmUjie0KIOOJq5IriNHXb";
        if (r4 == 42) goto L31;
    L20:
        return true;
    L21:
        A0C[4] = "Xe";
        if (r4 != 42) goto L20;
    L31:
        int r12 = A0V().length;
        String[] r13 = A0C;
        if (r13[1].length() == r13[5].length()) goto L36;
        String[] r14 = A0C;
        r14[1] = "fL";
        r14[5] = "CR";
        if (r12 > 0) goto L39;
    L35:
        return true;
    L39:
        MediaCodecInfo.CodecProfileLevel[] r15 = A0V();
        if (N1.A02 >= 21) goto L42;
    L48:
        int r16 = r15.length;
        int profile = 0;
    L49:
        if (profile >= r16) goto L59;
        MediaCodecInfo.CodecProfileLevel r17 = r15[profile];
        if (r17.profile != r4) goto L58;
        if (r17.level >= level) goto L56;
        if (r11 == true) goto L58;
    L56:
        if (A0L(this.A02, r4) == true) goto L58;
        return true;
    L58:
        profile = profile + 1;
        goto L49
    L59:
        A06(A03(501, 20, 64) + r10.A0R + A03(4, 2, 21) + this.A01);
        return false;
    L42:
        if (N1.A02 > 23) goto L48;
        if (A03(761, 19, Sdk.SDKError.Reason.TPAT_ERROR_VALUE).equals(this.A02) == false) goto L48;
        if (r15.length != 0) goto L48;
        r15 = A0M(this.A00);
        goto L48
    L36:
        String[] r18 = A0C;
        r18[7] = "1gLRoNwOBw1EybC6to0qoAY5";
        r18[3] = "I1jDwIK0TQV0GmStBi55FZQI";
        if (r12 > 0) goto L39;
        goto L39
    }

    public static boolean A0H(String r3) {
        return A03(396, 10, 51).equals(r3);
    }

    public static boolean A0I(String r4) {
        if (N1.A06.startsWith(A03(253, 7, 52)) == true) goto L5;
    L8:
        return false;
    L5:
        if (A03(191, 36, 100).equals(r4) == false) goto L8;
        return true;
    }

    public static boolean A0J(String r4) {
        if (N1.A02 > 22) goto L14;
        String r3 = N1.A06;
        if (A03(130, 10, 96).equals(r3) == true) goto L9;
        if (A03(111, 8, 79).equals(N1.A06) == false) goto L14;
    L9:
        if (A03(140, 22, 22).equals(r4) == false) goto L11;
    L12:
        return true;
    L11:
        if (A03(162, 29, 19).equals(r4) == true) goto L12;
    L14:
        return false;
    }

    public static boolean A0K(String r3) {
        if (A03(Sdk.SDKError.Reason.INVALID_CSB_DATA_VALUE, 26, 34).equals(r3) == true) goto L5;
        return true;
    L5:
        if (A03(527, 5, 33).equals(N1.A03) == false) goto L10;
        return false;
    L10:
        return true;
    }

    public static boolean A0L(String r3, int r4) {
        if (A03(751, 10, 9).equals(r3) == true) goto L5;
    L12:
        return false;
    L5:
        if (2 != r4) goto L12;
        String r5 = N1.A03;
        if (A03(539, 8, 75).equals(r5) == false) goto L9;
    L10:
        return true;
    L9:
        if (A03(521, 6, 90).equals(N1.A03) == false) goto L12;
        goto L10
    }

    public static MediaCodecInfo.CodecProfileLevel[] A0M(MediaCodecInfo.CodecCapabilities r4) {
        int r3 = 0;
        if (r4 == null) goto L8;
        MediaCodecInfo.VideoCapabilities r5 = r4.getVideoCapabilities();
        if (r5 == null) goto L8;
        r3 = ((Integer) r5.getBitrateRange().getUpper()).intValue();
    L8:
        if (r3 < 180000000) goto L13;
        int level = 1024;
    L10:
        MediaCodecInfo.CodecProfileLevel profileLevel = new MediaCodecInfo.CodecProfileLevel();
        profileLevel.profile = 1;
        profileLevel.level = level;
        return new MediaCodecInfo.CodecProfileLevel[]{profileLevel};
    L13:
        if (r3 < 120000000) goto L15;
        level = 512;
        goto L10
    L15:
        String[] r6 = A0C;
        String r7 = r6[7];
        String r8 = r6[3];
        int r9 = r7.length();
        int maxBitrate = r8.length();
        if (r9 != maxBitrate) goto L18;
        A0C[0] = "mXm5MjkJLrmQMB6XvbEKtdrk0";
        if (r3 < 60000000) goto L23;
        level = 256;
        goto L10
    L23:
        if (r3 < 30000000) goto L26;
        level = 128;
        goto L10
    L26:
        if (r3 < 18000000) goto L29;
        level = 64;
        goto L10
    L29:
        if (r3 < 12000000) goto L32;
        level = 32;
        goto L10
    L32:
        if (r3 < 7200000) goto L35;
        level = 16;
        goto L10
    L35:
        if (r3 < 3600000) goto L38;
        level = 8;
        goto L10
    L38:
        if (r3 < 1800000) goto L41;
        level = 4;
        goto L10
    L41:
        if (r3 < 800000) goto L43;
        level = 2;
        goto L10
    L43:
        level = 1;
        goto L10
    L18:
        throw new RuntimeException();
    }

    public final Point A0N(int r3, int r4) {
        if (this.A00 != null) goto L5;
        return null;
    L5:
        MediaCodecInfo.VideoCapabilities videoCapabilities = this.A00.getVideoCapabilities();
        if (videoCapabilities != null) goto L9;
        return null;
    L9:
        return A01(videoCapabilities, r3, r4);
    }

    public final boolean A0P(int r6) {
        if (this.A00 != null) goto L6;
        A06(A03(451, 17, 28));
        return false;
    L6:
        MediaCodecInfo.AudioCapabilities audioCapabilities = this.A00.getAudioCapabilities();
        if (audioCapabilities != null) goto L11;
        A06(A03(433, 18, 56));
        return false;
    L11:
        if (A00(this.A03, this.A02, audioCapabilities.getMaxInputChannelCount()) >= r6) goto L14;
        A06(A03(AdSize.FULL_BANNER_WIDTH, 22, 103) + r6);
        return false;
    L14:
        return true;
    }

    public final boolean A0Q(int r7) {
        if (this.A00 != null) goto L6;
        A06(A03(563, 15, 8));
        return false;
    L6:
        MediaCodecInfo.AudioCapabilities audioCapabilities = this.A00.getAudioCapabilities();
        if (audioCapabilities != null) goto L15;
        String[] r3 = A0C;
        if (r3[7].length() != r3[3].length()) goto L11;
        A0C[4] = "kloQf9v12qmVqUQ";
        A06(A03(547, 16, 108));
        return false;
    L11:
        throw new RuntimeException();
    L15:
        if (audioCapabilities.isSampleRateSupported(r7) == true) goto L18;
        A06(A03(IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED_BASELINE, 20, 19) + r7);
        return false;
    L18:
        return true;
    }

    public final boolean A0R(int r10, int r11, double r12) {
        if (this.A00 != null) goto L6;
        A06(A03(613, 16, 60));
        return false;
    L6:
        MediaCodecInfo.VideoCapabilities r3 = this.A00.getVideoCapabilities();
        if (r3 != null) goto L10;
        A06(A03(690, 17, 7));
        return false;
    L10:
        int r7 = N1.A02;
        String r5 = A03(9, 1, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE);
        String r6 = A03(780, 1, 28);
        if (r7 < 29) goto L19;
        int r4 = C1232So.A00(r3, r10, r11, r12);
        if (r4 != 2) goto L15;
        return true;
    L15:
        if (r4 != 1) goto L19;
        A06(A03(629, 19, 66) + r10 + r6 + r11 + r5 + r12);
        return false;
    L19:
        if (A0F(r3, r10, r11, r12) == true) goto L28;
        if (r10 < r11) goto L22;
    L25:
        A06(A03(669, 21, 86) + r10 + r6 + r11 + r5 + r12);
        return false;
    L22:
        if (A0K(this.A03) == false) goto L25;
        if (A0F(r3, r11, r10, r12) == false) goto L25;
        A05(A03(648, 21, 7) + r10 + r6 + r11 + r5 + r12);
    L28:
        return true;
    }

    @MetaExoPlayerCustomization
    public final boolean A0S(C1278Uk r6) {
        if (r6.A0R != null) goto L5;
    L6:
        return true;
    L5:
        if (this.A02 == null) goto L6;
        String r4 = L8.A07(r6.A0R);
        if (r4 != null) goto L10;
        return true;
    L10:
        String codecMimeType = this.A02;
        if (codecMimeType.equals(r4) == true) goto L15;
        StringBuilder r3 = new StringBuilder();
        String codecMimeType2 = A03(490, 11, 50);
        StringBuilder r5 = r3.append(codecMimeType2);
        String codecMimeType3 = r6.A0R;
        StringBuilder r7 = r5.append(codecMimeType3);
        String codecMimeType4 = A03(4, 2, 21);
        String codecMimeType5 = r7.append(codecMimeType4).append(r4).toString();
        A06(codecMimeType5);
        return false;
    L15:
        return A0G(r6, true);
    }

    public final boolean A0T(C1278Uk r3) {
        if (this.A0A == true) goto L5;
        Pair<Integer, Integer> profileLevel = TN.A0B(r3);
        if (profileLevel != null) goto L9;
    L12:
        return false;
    L9:
        if (((Integer) profileLevel.first).intValue() != 42) goto L12;
        return true;
    L5:
        return this.A04;
    }

    @Deprecated
    public final boolean A0U(C1278Uk r3, C1278Uk r4, boolean r5) {
        if (r5 == false) goto L4;
    L8:
        int r6 = A0O(r3, r4).A01;
        if (r6 != 2) goto L11;
    L12:
        return true;
    L11:
        if (r6 == 3) goto L12;
        return false;
    L4:
        if (r3.A0N == null) goto L8;
        if (r4.A0N != null) goto L8;
        r4 = r4.A07().A0t(r3.A0N).A14();
        goto L8
    }

    public final MediaCodecInfo.CodecProfileLevel[] A0V() {
        if (this.A00 == null) goto L7;
        if (this.A00.profileLevels == null) goto L7;
        return this.A00.profileLevels;
    L7:
        return new MediaCodecInfo.CodecProfileLevel[0];
    }

    public final String toString() {
        return this.A03;
    }
}
