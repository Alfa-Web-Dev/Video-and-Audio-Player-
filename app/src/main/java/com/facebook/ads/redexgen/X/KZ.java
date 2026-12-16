package com.facebook.ads.redexgen.X;

import android.net.Uri;
import androidx.media3.muxer.WebmConstants;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.inmobi.media.core.config.models.AdConfig;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class KZ {
    public static byte[] A00;
    public static String[] A01;

    public static String A03(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 105);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A04() {
        A00 = new byte[]{76, 3, 3, 1, 68, 11, 9, 89, 69, 10, 8, 95, 88, 23, 18, 2, 5, 90, 21, 25, 6, 71, 8, 31, 0, 71, 10, 4, 15, 0, 75, 77, 29, 47, 103, 109, 96, 98, 100, 44, 38, 60, 116, 48, 42, 63, 61, 111, 43, 49, 38, 59, 120, 39, 101, 108, 47, 118, 101, 38, 34, 47, 101, 38, 34, 47, 34, 66, 1, 7, 84, 23, 10, 73, 105, 42, 55, 115, 112, 51, 46, 59, 57, 62, 125, 96, 119, 84, 21, 29, 120, 57, 38, 35, 37, 20, 74, 73, 112, 45, 51, 56, 56, 98, 101, 47, 119, 117, 117, 51, 106, 124, 107, 27, 66, 84, 67, 80, 103, 62, 44, 43, 36, 51, 106, 120, 127, 107, 105, 105, 122, 86, 87, 77, 92, 87, 77, 20, 109, 64, 73, 92, 65, 80, 80, 76, 73, 67, 65, 84, 73, 79, 78, 15, 77, 80, 20, 121, 104, 104, 116, 113, 123, 121, 108, 113, 119, 118, 55, 111, 125, 122, 117, 24, 12, 29, 16, 22, 86, 74, 30, 9, 9, 79, 91, 74, 71, 65, 1, 79, 77, 29, 2, 22, 7, 10, 12, 76, 2, 0, 87, 37, 49, 32, 45, 43, 107, 37, 41, 54, 1, 21, 4, 9, 15, 79, 1, 13, 18, 77, 23, 2, 117, 97, 112, 125, 123, 59, 113, 117, 119, 39, 82, 70, 87, 90, 92, 28, 86, 82, 80, 0, 30, 89, 92, 80, 94, 74, 91, 86, 80, 16, 89, 83, 94, 92, 53, 33, 48, 61, 59, 123, 57, 61, 48, 61, 73, 93, 76, 65, 71, 7, 69, 88, 28, 63, 43, 58, 55, 49, 113, 51, 46, 59, 57, 78, 90, 75, 70, 64, 0, 64, 72, 72, 82, 70, 87, 90, 92, 28, 68, 82, 69, 45, 57, 40, 37, 35, 99, 59, 41, 46, 33, 99, 119, 102, 107, 109, 45, 122, 47, 111, 99, 118, 112, 109, 113, 105, 99, 98, 102, 106, 108, 110, 36, 97, 123, 110, 108, 52, 37, 56, 52, 111, 54, 52, 52, 18, 13, 0, 1, 11, 75, 9, 20, 86, 20, 3, 28, 17, 16, 26, 90, 24, 5, 71, 1, 95, 64, 77, 76, 70, 6, 68, 89, 29, 24, 7, 10, 11, 1, 65, 25, 11, 12, 3, 16, 15, 2, 3, 9, 73, 30, 75, 0, 10, 16, 103, 120, 117, 116, 126, 62, 105, 60, 124, 112, 101, 99, 126, 98, 122, 112, 23, 8, 5, 4, 14, 78, 25, 76, 12, 18, 23, 8, 5, 4, 14};
    }

    static {
        A01 = new String[]{"s6eTro15lWrN1uwL9pj87lgTuT3iC4YK", "XX9eU2AJVRzM", "gr", "", "IUBUZJHVJQeexMrIgEQcCiuR", "uiFudZs8Y5L4yhfTVQYhHqlK6DH37w4j", "bekYEYJJqeC1t0voGZZnbm21vK", "FDTR9M8InciSn5tgRX8Gvy5gWEysByuu"};
        A04();
    }

    public static int A00(Uri r8) {
        String r3 = r8.getLastPathSegment();
        if (r3 != null) goto L5;
        return -1;
    L5:
        String filename = A03(4, 4, 3);
        if (r3.endsWith(filename) == true) goto L9;
        String filename2 = A03(29, 4, 71);
        if (r3.endsWith(filename2) == true) goto L139;
        String filename3 = A03(8, 4, 2);
        if (r3.endsWith(filename3) == false) goto L14;
        return 1;
    L14:
        String filename4 = A03(12, 5, 31);
        if (r3.endsWith(filename4) == true) goto L18;
        String filename5 = A03(0, 4, 11);
        if (r3.endsWith(filename5) == true) goto L140;
        String r4 = A03(17, 4, 29);
        String filename6 = A01[3];
        if (filename6.length() != 0) goto L23;
        String[] r5 = A01;
        r5[7] = "xI5M9bpTsbTWSJ0rPCkq0lr7ysVqUfEG";
        r5[6] = "CXZe1aFOYq1w5Z4SuR1WBMhmxR";
        if (r3.endsWith(r4) == false) goto L28;
        return 3;
    L28:
        String filename7 = A03(33, 5, 104);
        if (r3.endsWith(filename7) == false) goto L32;
        return 4;
    L32:
        String filename8 = A03(38, 4, 35);
        if (r3.endsWith(filename8) == false) goto L36;
        return 5;
    L36:
        String filename9 = A03(58, 4, 34);
        if (r3.endsWith(filename9) == true) goto L42;
        String filename10 = A03(62, 5, 34);
        if (r3.endsWith(filename10) == true) goto L141;
        String filename11 = A03(98, 4, 55);
        if (r3.endsWith(filename11) == true) goto L142;
        int r6 = r3.length();
        String r7 = A03(67, 3, 5);
        if (r3.startsWith(r7, r6 - (r7.length() + 1)) == true) goto L50;
        String filename12 = A01[3];
        if (filename12.length() == 0) goto L52;
        A01[3] = "";
        String filename13 = A03(Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE, 5, 14);
        if (r3.endsWith(filename13) == true) goto L143;
    L55:
        String filename14 = A03(70, 4, 19);
        if (r3.endsWith(filename14) == false) goto L59;
        return 7;
    L59:
        String r9 = A03(74, 4, 46);
        if (r3.endsWith(r9) == true) goto L67;
        int r10 = r3.length();
        String r11 = A03(55, 3, 43);
        if (r3.startsWith(r11, r10 - (r11.length() + 1)) == false) goto L64;
        return 8;
    L64:
        if (r3.startsWith(r9, r3.length() - (r9.length() + 1)) == true) goto L146;
        int r12 = r3.length();
        String r13 = A03(25, 4, 0);
        if (r3.startsWith(r13, r12 - (r13.length() + 1)) == true) goto L147;
        int r14 = r3.length();
        String r15 = A03(87, 3, 19);
        if (r3.startsWith(r15, r14 - (r15.length() + 1)) == true) goto L73;
        String filename15 = A03(90, 5, 63);
        if (r3.endsWith(filename15) == false) goto L76;
        return 9;
    L76:
        if (A01[5].charAt(26) != 'H') goto L78;
        A01[1] = "PzUdmZZGb15Y";
        String filename16 = A03(95, 3, 83);
        if (r3.endsWith(filename16) == true) goto L89;
        String filename17 = A03(78, 5, 55);
        if (r3.endsWith(filename17) == true) goto L149;
        String filename18 = A03(83, 4, Sdk.SDKError.Reason.TPAT_ERROR_VALUE);
        if (r3.endsWith(filename18) == true) goto L150;
        String filename19 = A03(51, 4, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE);
        boolean r16 = r3.endsWith(filename19);
        String filename20 = A01[2];
        if (filename20.length() == 8) goto L91;
        A01[5] = "Pn5CkeEF9ijsKljVOcEdwwjxENHLDids";
        if (r16 == true) goto L151;
    L94:
        String r17 = A03(102, 3, 127);
        if (r3.endsWith(r17) == false) goto L97;
        return 11;
    L97:
        if (r3.startsWith(r17, r3.length() - (r17.length() + 1)) == true) goto L153;
        String filename21 = A03(109, 4, 116);
        if (r3.endsWith(filename21) == true) goto L104;
        String filename22 = A03(Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE, 5, 92);
        if (r3.endsWith(filename22) == true) goto L154;
        String filename23 = A01[3];
        if (filename23.length() != 0) goto L109;
        A01[5] = "jy7bwX1UjSqn9k51GQSiFKNJBVH4HXO0";
        String filename24 = A03(105, 4, 104);
        if (r3.endsWith(filename24) == true) goto L114;
        String filename25 = A03(Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE, 7, 116);
        if (r3.endsWith(filename25) == true) goto L155;
        String filename26 = A03(47, 4, 40);
        if (r3.endsWith(filename26) == true) goto L120;
        String filename27 = A03(42, 5, 51);
        if (r3.endsWith(filename27) == true) goto L120;
        if (A01[0].charAt(4) == 'U') goto L133;
        A01[3] = "";
        String filename28 = A03(21, 4, 0);
        if (r3.endsWith(filename28) == false) goto L138;
    L130:
        String filename29 = A01[1];
        if (filename29.length() == 12) goto L136;
        return 16;
    L136:
        A01[0] = "E7RMZLn66ke6VSQIEg1xZdRPIAAfyJIg";
        return 16;
    L138:
        return -1;
    L133:
        A01[1] = "JZ4c4hnzbE8m";
        String filename30 = A03(21, 4, 0);
        if (r3.endsWith(filename30) == false) goto L138;
    L120:
        String filename31 = A01[4];
        if (filename31.length() == 32) goto L124;
        A01[5] = "AZMuIKJEqriYvKSIMUTua21yPmHzHQyu";
        return 14;
    L124:
        A01[5] = "UWSAozgPeSeqzfGGNaDrRbjsGUH9UPV3";
        return 14;
    L155:
        return 13;
    L114:
        return 13;
    L109:
        throw new RuntimeException();
    L154:
        return 12;
    L104:
        return 12;
    L153:
        return 11;
    L151:
        return 10;
    L91:
        A01[4] = "GbsEyRR";
        if (r16 == false) goto L94;
        return 10;
    L150:
        return 10;
    L149:
        return 10;
    L89:
        return 10;
    L78:
        throw new RuntimeException();
    L73:
        return 9;
    L147:
        return 8;
    L146:
        return 8;
    L67:
        return 8;
    L143:
        return 6;
    L52:
        A01[0] = "IpBtrOXgORKrtS1Q9noud7f6FPn65BvT";
        String filename32 = A03(Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE, 5, 32);
        if (r3.endsWith(filename32) == false) goto L55;
        return 6;
    L50:
        return 6;
    L142:
        return 15;
    L141:
        return 15;
    L42:
        return 15;
    L23:
        throw new RuntimeException();
    L140:
        return 2;
    L18:
        return 2;
    L139:
        return 0;
    L9:
        return 0;
    }

    public static int A01(String r24) {
        if (r24 != null) goto L5;
        return -1;
    L5:
        String r3 = L8.A08(r24);
        switch(r3.hashCode()) {
            case -2123537834: goto L93;
            case -1662384011: goto L90;
            case -1662384007: goto L87;
            case -1662095187: goto L84;
            case -1606874997: goto L81;
            case -1487394660: goto L78;
            case -1248337486: goto L75;
            case -1079884372: goto L72;
            case -1004728940: goto L69;
            case -387023398: goto L66;
            case -43467528: goto L63;
            case 13915911: goto L60;
            case 187078296: goto L57;
            case 187078297: goto L54;
            case 187078669: goto L51;
            case 187090232: goto L48;
            case 187091926: goto L45;
            case 187099443: goto L38;
            case 1331848029: goto L35;
            case 1503095341: goto L32;
            case 1504578661: goto L29;
            case 1504619009: goto L26;
            case 1504824762: goto L23;
            case 1504831518: goto L20;
            case 1505118770: goto L13;
            case 2039520277: goto L11;
            default: goto L7;
        };
    L7:
        byte r4 = -1;
    L8:
        switch(r4) {
            case 0: goto L110;
            case 1: goto L110;
            case 2: goto L110;
            case 3: goto L109;
            case 4: goto L108;
            case 5: goto L108;
            case 6: goto L108;
            case 7: goto L107;
            case 8: goto L106;
            case 9: goto L105;
            case 10: goto L104;
            case 11: goto L104;
            case 12: goto L104;
            case 13: goto L104;
            case 14: goto L104;
            case 15: goto L103;
            case 16: goto L102;
            case 17: goto L102;
            case 18: goto L102;
            case 19: goto L101;
            case 20: goto L100;
            case 21: goto L99;
            case 22: goto L98;
            case 23: goto L97;
            case 24: goto L96;
            case 25: goto L95;
            default: goto L9;
        };
    L9:
        return -1;
    L95:
        return 16;
    L96:
        return 14;
    L97:
        return 13;
    L98:
        return 12;
    L99:
        return 11;
    L100:
        return 10;
    L101:
        return 9;
    L102:
        return 8;
    L103:
        return 7;
    L104:
        return 6;
    L105:
        return 15;
    L106:
        return 5;
    L107:
        return 4;
    L108:
        return 3;
    L109:
        return 1;
    L110:
        return 0;
    L13:
        String mimeType = A01[5];
        if (mimeType.charAt(26) != 'H') goto L40;
        String[] r5 = A01;
        r5[7] = "18Z7OWu1Tdjk8pk5DTLNBtgQX4y5SFuj";
        r5[6] = "Qik5fixk7vrf2ukv3Oc14NkLxv";
        if (r3.equals(A03(303, 10, 37)) == false) goto L7;
        r4 = 13;
    L40:
        throw new RuntimeException();
    L11:
        if (r3.equals(A03(397, 16, AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL)) == false) goto L7;
        r4 = 10;
        goto L8
    L20:
        if (r3.equals(A03(275, 10, 55)) == false) goto L7;
        r4 = 15;
        goto L8
    L23:
        if (r3.equals(A03(256, 10, 61)) == false) goto L7;
        r4 = 9;
        goto L8
    L26:
        if (r3.equals(A03(246, 10, 86)) == false) goto L7;
        r4 = 7;
        goto L8
    L29:
        if (r3.equals(A03(Sdk.SDKError.Reason.INVALID_WATERFALL_PLACEMENT_ID_VALUE, 10, Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE)) == false) goto L7;
        r4 = 1;
        goto L8
    L32:
        if (r3.equals(A03(TTAdConstant.IMAGE_MODE_VERTICAL_IMG_173, 10, 16)) == false) goto L7;
        r4 = 5;
        goto L8
    L35:
        if (r3.equals(A03(367, 9, 64)) == false) goto L7;
        r4 = 16;
        goto L8
    L38:
        if (A01[1].length() != 12) goto L40;
        A01[4] = "zNl9ZFpVGGRdWsfZpbNDAWtJWS";
        if (r3.equals(A03(294, 9, 90)) == false) goto L7;
        r4 = 22;
        goto L8
    L45:
        if (r3.equals(A03(285, 9, 70)) == false) goto L7;
        r4 = 19;
        goto L8
    L48:
        if (r3.equals(A03(266, 9, 65)) == false) goto L7;
        r4 = 17;
        goto L8
    L51:
        if (r3.equals(A03(201, 9, 45)) == false) goto L7;
        r4 = 4;
        goto L8
    L54:
        if (r3.equals(A03(192, 9, 10)) == false) goto L7;
        r4 = 3;
        goto L8
    L57:
        if (r3.equals(A03(WebmConstants.MkvEbmlElement.CUE_TRACK_POSITIONS, 9, 71)) == false) goto L7;
        r4 = 0;
        goto L8
    L60:
        if (r3.equals(A03(386, 11, 15)) == false) goto L7;
        r4 = 8;
        goto L8
    L63:
        if (r3.equals(A03(157, 16, Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE)) == false) goto L7;
        r4 = 14;
        goto L8
    L66:
        if (r3.equals(A03(313, 16, 107)) == false) goto L7;
        r4 = 11;
        goto L8
    L69:
        if (r3.equals(A03(339, 8, 41)) == false) goto L7;
        r4 = 23;
        goto L8
    L72:
        if (r3.equals(A03(413, 15, 8)) == false) goto L7;
        r4 = 25;
        goto L8
    L75:
        if (r3.equals(A03(142, 15, 73)) == false) goto L7;
        r4 = 18;
        goto L8
    L78:
        if (r3.equals(A03(329, 10, 98)) == false) goto L7;
        r4 = 24;
        goto L8
    L81:
        if (r3.equals(A03(Sdk.SDKError.Reason.AD_NOT_LOADED_VALUE, 12, 9)) == false) goto L7;
        r4 = 6;
        goto L8
    L84:
        if (r3.equals(A03(376, 10, 7)) == false) goto L7;
        r4 = 12;
        goto L8
    L87:
        if (r3.equals(A03(357, 10, 28)) == false) goto L7;
        r4 = 21;
        goto L8
    L90:
        if (r3.equals(A03(347, 10, 13)) == false) goto L7;
        r4 = 20;
        goto L8
    L93:
        if (r3.equals(A03(232, 14, 90)) == false) goto L7;
        r4 = 2;
        goto L8
    }

    public static int A02(Map<String, List<String>> r4) {
        List<String> r5 = r4.get(A03(130, 12, 80));
        if (r5 == null) goto L8;
        boolean r3 = r5.isEmpty();
        if (A01[4].length() == 32) goto L13;
        String[] r6 = A01;
        r6[7] = "aBewb2LwdntVE2AO0KZR5d9pKl1zOJ9e";
        r6[6] = "SS0Pz8KqxdU2SurOTojBbcidCl";
        if (r3 == true) goto L8;
        String r7 = r5.get(0);
    L10:
        return A01(r7);
    L13:
        throw new RuntimeException();
    L8:
        r7 = null;
        goto L10
    }
}
