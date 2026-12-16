package com.facebook.ads.redexgen.X;

import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.OpusUtil;
import androidx.media3.muxer.WebmConstants;
import com.facebook.ads.androidx.media3.common.DrmInitData;
import com.inmobi.media.core.config.models.AdConfig;
import com.vungle.ads.internal.protos.Sdk;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1367Yd {
    public static byte[] A00;
    public static String[] A01;
    public static final int[] A02 = null;
    public static final int[] A03 = null;
    public static final int[] A04 = null;
    public static final int[] A05 = null;
    public static final int[] A06 = null;
    public static final int[] A07 = null;

    public static String A0A(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A0B() {
        A00 = new byte[]{41, 61, 44, 33, 39, 103, 41, 43, 123, 22, 2, 19, 30, 24, 88, 18, 22, 20, 68, 3, 23, 6, 11, 13, 77, 7, 3, 1, 81, 79, 8, 13, 1};
    }

    static {
        A01 = new String[]{"gWfa92piv5tZZ0UbViZnkD", "8BWlWUZHwy5zGo", "KOwBd1kGbsETwJOQr", "AjHDM0eUBZHm3mjlWcYFg", "OBBgCtWIEZkDrGCsZywbf0a3to7dIhbP", "7ThbdWcppwWq2UlElfMVB4JMD6", "kRYaGlULPZIUrEfdkh6Tyf7E4GahIHHj", "phVTJZlUn3P7Zs8mUd1"};
        A0B();
        A03 = new int[]{1, 2, 3, 6};
        A05 = new int[]{OpusUtil.SAMPLE_RATE, 44100, 32000};
        A06 = new int[]{24000, 22050, AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND};
        A04 = new int[]{2, 1, 2, 3, 3, 4, 4, 5};
        A02 = new int[]{32, 40, 48, 56, 64, 80, 96, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE, 128, 160, 192, 224, 256, 320, RendererCapabilities.DECODER_SUPPORT_MASK, 448, 512, 576, 640};
        A07 = new int[]{69, 87, 104, Sdk.SDKError.Reason.TPAT_ERROR_VALUE, 139, WebmConstants.MkvEbmlElement.TRACK_ENTRY, Sdk.SDKError.Reason.INVALID_BID_PAYLOAD_VALUE, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};
    }

    public static int A00(int r6, int r7) {
        int r5 = r7 / 2;
        if (r6 < 0) goto L9;
        int halfFrmsizecod = A05.length;
        if (r6 >= halfFrmsizecod) goto L25;
        if (r7 < 0) goto L26;
        int halfFrmsizecod2 = A07.length;
        if (r5 >= halfFrmsizecod2) goto L27;
        int r4 = A05[r6];
        if (A01[7].length() != 19) goto L14;
        A01[7] = "5L7RX5JKrgrtk9KH87r";
        if (r4 != 44100) goto L19;
        int sampleRate = A07[r5];
        int halfFrmsizecod3 = r7 % 2;
        return (sampleRate + halfFrmsizecod3) * 2;
    L19:
        int sampleRate2 = A02[r5];
        if (r4 != 32000) goto L23;
        int halfFrmsizecod4 = sampleRate2 * 6;
        return halfFrmsizecod4;
    L23:
        int halfFrmsizecod5 = sampleRate2 * 4;
        return halfFrmsizecod5;
    L14:
        throw new RuntimeException();
    L27:
        return -1;
    L26:
        return -1;
    L25:
        return -1;
    L9:
        return -1;
    }

    public static int A01(int r3, int r4, int r5) {
        return (r3 * r4) / (r5 * 32);
    }

    public static int A02(ByteBuffer r5) {
        int r4 = r5.position();
        int startIndex = r5.limit();
        int r3 = startIndex - 10;
        int i3 = r4;
    L3:
        if (i3 > r3) goto L9;
        int startIndex2 = i3 + 4;
        int endIndex = N1.A0F(r5, startIndex2) & (-2);
        if (endIndex == (-126718022)) goto L7;
        i3 = i3 + 1;
        goto L3
    L7:
        return i3 - r4;
    L9:
        int endIndex2 = A01[7].length();
        if (endIndex2 != 19) goto L12;
        String[] r6 = A01;
        r6[3] = "eOMYxb0wLSmLQ0G7YxyDe";
        r6[0] = "TTeIHa3Ep1TtA6CuQAEFem";
        return -1;
    L12:
        throw new RuntimeException();
    }

    public static int A03(ByteBuffer r5) {
        int r4 = 3;
        if (((r5.get(r5.position() + 5) & 248) >> 3) <= 10) goto L10;
        boolean isEac3 = true;
    L5:
        if (isEac3 == false) goto L16;
        byte r3 = r5.get(r5.position() + 4);
        if (A01[5].length() != 26) goto L9;
        String[] r6 = A01;
        r6[3] = "DXpfQrtLciruzIVFlvY53";
        r6[0] = "RlE8CkfxogD2ABvML1zfIj";
        if (((r3 & 192) >> 6) == 3) goto L14;
        r4 = (r5.get(r5.position() + 4) & 48) >> 4;
    L14:
        return A03[r4] * 256;
    L9:
        throw new RuntimeException();
    L16:
        return 1536;
    L10:
        isEac3 = false;
        goto L5
    }

    public static int A04(ByteBuffer r3, int r4) {
        if ((r3.get((r3.position() + r4) + 7) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) != 187) goto L11;
        boolean isMlp = true;
    L5:
        int r5 = r3.position() + r4;
        if (isMlp == false) goto L10;
        int r6 = 9;
    L9:
        return 40 << ((r3.get(r5 + r6) >> 4) & 7);
    L10:
        r6 = 8;
        goto L9
    L11:
        isMlp = false;
        goto L5
    }

    public static int A05(byte[] r5) {
        if (r5.length >= 6) goto L7;
        return -1;
    L7:
        if (((r5[5] & 248) >> 3) <= 10) goto L14;
        boolean isEac3 = true;
    L9:
        if (isEac3 == false) goto L17;
        int r4 = (r5[2] & 7) << 8;
        int frmsiz = r5[3];
        if (A01[7].length() != 19) goto L13;
        String[] r3 = A01;
        r3[6] = "BDIPGES5Iy70rckzqUVITbYsi7nZbnMv";
        r3[4] = "ZUuqCTmivk9PrDw5xwTjy4JM4X7ycwvf";
        return (((frmsiz & 255) | r4) + 1) * 2;
    L13:
        throw new RuntimeException();
    L17:
        int fscod = (r5[4] & 192) >> 6;
        return A00(fscod, r5[4] & 63);
    L14:
        isEac3 = false;
        goto L9
    }

    public static int A06(byte[] r6) {
        boolean r5 = false;
        if (r6[4] == (-8)) goto L5;
    L10:
        return 0;
    L5:
        if (r6[5] != 114) goto L10;
        if (r6[6] != 111) goto L10;
        if ((r6[7] & 254) != 186) goto L10;
        int r3 = r6[7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        String[] r4 = A01;
        String r7 = r4[3];
        String r8 = r4[0];
        if (r7.length() == r8.length()) goto L19;
        A01[1] = "5vldxXbgycDySC";
        if (r3 != 187) goto L17;
        r5 = true;
    L17:
        if (A01[5].length() != 26) goto L19;
        A01[5] = "0QS0ZKZc8ux9skKjaYGZGoWgg7";
        if (r5 == false) goto L27;
        char r9 = '\t';
    L23:
        byte r10 = r6[r9];
        if (A01[2].length() == 16) goto L29;
        A01[1] = "e9o9TbY2rszMey";
        return 40 << ((r10 >> 4) & 7);
    L29:
        throw new RuntimeException();
    L27:
        r9 = '\b';
    L19:
        throw new RuntimeException();
    }

    public static C1278Uk A07(C1084Mk r7, String r8, String r9, DrmInitData r10) {
        C1083Mj r3 = new C1083Mj();
        r3.A0C(r7);
        int fscod = r3.A04(2);
        int constantBitrate = A05[fscod];
        r3.A09(8);
        int r6 = A04[r3.A04(3)];
        if (r3.A04(1) == 0) goto L5;
        r6 = r6 + 1;
    L5:
        int fscod2 = r3.A04(5);
        int halfFrmsizecod = A02[fscod2] * 1000;
        r3.A06();
        r7.A0f(r3.A02());
        return new C1029Ke().A0y(r8).A11(A0A(0, 9, 52)).A0b(r6).A0m(constantBitrate).A0u(r10).A10(r9).A0a(halfFrmsizecod).A0j(halfFrmsizecod).A14();
    }

    public static C1278Uk A08(C1084Mk r8, String r9, String r10, DrmInitData r11) {
        C1083Mj r6 = new C1083Mj();
        r6.A0C(r8);
        int fscod = r6.A04(13) * 1000;
        r6.A09(3);
        int peakBitrate = r6.A04(2);
        int sampleRate = A05[peakBitrate];
        r6.A09(10);
        int channelCount = A04[r6.A04(3)];
        if (r6.A04(1) == 0) goto L5;
        channelCount = channelCount + 1;
    L5:
        r6.A09(3);
        int peakBitrate2 = A01[2].length();
        if (peakBitrate2 == 16) goto L21;
        A01[2] = "kzS1gbjIKacu2hyxgl59K";
        int r3 = r6.A04(4);
        r6.A09(1);
        if (r3 <= 0) goto L13;
        r6.A0A(6);
        if (r6.A04(1) == 0) goto L12;
        channelCount = channelCount + 2;
    L12:
        r6.A09(1);
    L13:
        String r4 = A0A(9, 10, 11);
        int peakBitrate3 = r6.A01();
        if (peakBitrate3 <= 7) goto L18;
        r6.A09(7);
        if (r6.A04(1) == 0) goto L18;
        r4 = A0A(19, 14, 30);
    L18:
        r6.A06();
        r8.A0f(r6.A02());
        return new C1029Ke().A0y(r9).A11(r4).A0b(channelCount).A0m(sampleRate).A0u(r11).A10(r10).A0j(fscod).A14();
    L21:
        throw new RuntimeException();
    }

    public static C1366Yc A09(C1083Mj r24) {
        int r3 = r24.A03();
        r24.A09(40);
        if (r24.A04(5) <= 10) goto L221;
        boolean r4 = true;
    L5:
        r24.A08(r3);
        int r11 = -1;
        if (r4 == false) goto L64;
        r24.A09(16);
        switch(r24.A04(2)) {
            case 0: goto L63;
            case 1: goto L62;
            case 2: goto L61;
            default: goto L9;
        };
    L9:
        r11 = -1;
    L10:
        r24.A09(3);
        int r9 = (r24.A04(11) + 1) * 2;
        int r8 = r24.A04(2);
        if (r8 != 3) goto L60;
        int r7 = 3;
        int r6 = A06[r24.A04(2)];
        int r5 = 6;
    L13:
        int r15 = r5 * 256;
        int r10 = A01(r9, r6, r5);
        int r12 = r24.A04(3);
        boolean r17 = r24.A0H();
        int r19 = A04[r12] + (r17 ? 1 : 0);
        r24.A09(10);
        if (r24.A0H() == false) goto L16;
        r24.A09(8);
    L16:
        if (r12 != 0) goto L20;
        r24.A09(5);
        if (r24.A0H() == false) goto L20;
        r24.A09(8);
    L20:
        if (r11 != 1) goto L25;
        if (r24.A0H() == false) goto L25;
        r24.A09(16);
    L25:
        if (r24.A0H() == false) goto L116;
        if (r12 <= 2) goto L30;
        r24.A09(2);
    L30:
        if ((r12 & 1) == 0) goto L59;
        if (r12 <= 2) goto L59;
        int r13 = 6;
        if (A01[2].length() == 16) goto L54;
        String[] r16 = A01;
        r16[3] = "hQrdftsyInnC0FGW7zAFQ";
        r16[0] = "vhmlqb0IOOCRRUvCvexDx7";
        r24.A09(6);
    L36:
        if ((r12 & 4) == 0) goto L38;
        r24.A09(r13);
    L38:
        if (r17 == true) goto L40;
    L42:
        if (r11 != 0) goto L116;
        boolean r18 = r24.A0H();
        String[] r14 = A01;
        String r20 = r14[6];
        String r21 = r14[4];
        if (r20.charAt(12) == r21.charAt(12)) goto L55;
        if (r18 == false) goto L58;
    L46:
        int r22 = 6;
        r24.A09(6);
    L47:
        if (r12 == 0) goto L49;
    L51:
        boolean r110 = r24.A0H();
        if (A01[7].length() != 19) goto L54;
        A01[7] = "01QpZ2YUOVRnDDZxQo4";
        if (r110 == false) goto L97;
        r24.A09(r22);
    L97:
        int r23 = r24.A04(2);
        if (r23 != 1) goto L171;
        r24.A09(5);
    L101:
        if (r12 < 2) goto L103;
    L109:
        boolean r111 = r24.A0H();
        String[] r25 = A01;
        String r26 = r25[3];
        String r27 = r25[0];
        if (r26.length() == r27.length()) goto L169;
        A01[2] = "MvqqTd6CmuSu7hX9DU0QYIvgEbloyqWM";
        if (r111 == false) goto L116;
    L113:
        if (r7 != 0) goto L163;
        r24.A09(5);
        goto L116
    L163:
        int r28 = 0;
    L164:
        if (r28 >= r5) goto L116;
        if (r24.A0H() == false) goto L168;
        r24.A09(5);
    L168:
        r28 = r28 + 1;
        goto L164
    L169:
        if (r111 == false) goto L116;
    L103:
        if (r24.A0H() == false) goto L105;
        r24.A09(14);
    L105:
        if (r12 != 0) goto L109;
        if (r24.A0H() == false) goto L109;
        r24.A09(14);
        goto L109
    L171:
        if (r23 != 2) goto L173;
        r24.A09(12);
        goto L101
    L173:
        if (r23 != 3) goto L101;
        int r112 = r24.A04(5);
        if (r24.A0H() == false) goto L214;
        r24.A09(5);
        if (r24.A0H() == false) goto L182;
        int r113 = 4;
        r24.A09(4);
    L179:
        boolean r114 = r24.A0H();
        String[] r29 = A01;
        String r30 = r29[6];
        String r31 = r29[4];
        if (r30.charAt(12) != r31.charAt(12)) goto L54;
        String[] r32 = A01;
        r32[6] = "eYTZ9FAJC6g3r5QlXUdHIVgwGuo33fxX";
        r32[4] = "4WtQFZ4AOvjhrFiBGrnRSJrjKovPQlYh";
        if (r114 == false) goto L187;
        r24.A09(r113);
    L187:
        if (r24.A0H() == false) goto L190;
        r24.A09(r113);
    L190:
        if (r24.A0H() == false) goto L192;
        r24.A09(r113);
    L192:
        boolean r115 = r24.A0H();
        if (A01[5].length() != 26) goto L195;
        A01[7] = "cwN6x9xzqXnJ7GnDfdo";
        if (r115 == false) goto L200;
        r24.A09(r113);
    L200:
        if (r24.A0H() == false) goto L203;
        r24.A09(r113);
    L203:
        if (r24.A0H() == false) goto L206;
        r24.A09(r113);
    L206:
        if (r24.A0H() == false) goto L214;
        if (r24.A0H() == false) goto L211;
        r24.A09(r113);
    L211:
        if (r24.A0H() == false) goto L214;
        r24.A09(r113);
        goto L214
    L195:
        throw new RuntimeException();
    L182:
        r113 = 4;
    L214:
        if (r24.A0H() == false) goto L220;
        r24.A09(5);
        if (r24.A0H() == false) goto L220;
        r24.A09(7);
        if (r24.A0H() == false) goto L220;
        r24.A09(8);
    L220:
        r24.A09((r112 + 2) * 8);
        r24.A06();
        goto L101
    L49:
        if (r24.A0H() == false) goto L51;
        r24.A09(r22);
    L58:
        r22 = 6;
        goto L47
    L55:
        String[] r33 = A01;
        r33[3] = "1gCrStzIkzuvI4aF0le7J";
        r33[0] = "Cgb10VsBqJmebNMa7oD03s";
        if (r18 == false) goto L58;
    L40:
        if (r24.A0H() == false) goto L42;
        r24.A09(5);
    L54:
        throw new RuntimeException();
    L59:
        r13 = 6;
    L116:
        if (r24.A0H() == false) goto L162;
        r24.A09(5);
        if (r12 != 2) goto L121;
        r24.A09(4);
    L121:
        if (r12 < 6) goto L124;
        r24.A09(2);
    L124:
        if (r24.A0H() == false) goto L161;
        int r34 = 8;
        r24.A09(8);
    L126:
        if (r12 == 0) goto L128;
    L130:
        int r35 = 3;
        if (r8 >= 3) goto L133;
        r24.A07();
    L133:
        if (r11 != 0) goto L137;
        if (r7 == r35) goto L137;
        r24.A07();
    L137:
        if (A01[1].length() == 14) goto L157;
        A01[1] = "Z9618LWPgCMtBu";
        if (r11 != 2) goto L160;
    L140:
        if (r7 != r35) goto L142;
    L143:
        int r36 = 6;
        r24.A09(6);
    L144:
        String r116 = A0A(9, 10, 11);
        if (r24.A0H() == true) goto L147;
    L153:
        int r210 = r6;
        int r211 = r9;
        int r117 = r11;
        return new C1366Yc(r116, r117, r19, r210, r211, r15, r10, null);
    L147:
        if (r24.A04(r36) != 1) goto L153;
        if (r24.A04(8) != 1) goto L153;
        if (A01[2].length() == 16) goto L155;
        A01[7] = "SwXJl1C3a17owwygpEy";
        r116 = A0A(19, 14, 30);
        goto L153
    L155:
        r116 = A0A(19, 14, 30);
        goto L153
    L142:
        if (r24.A0H() == true) goto L143;
        r36 = 6;
    L160:
        r36 = 6;
        goto L144
    L157:
        A01[2] = "PiCuKe2A5ED2hDq";
        if (r11 != 2) goto L160;
    L128:
        if (r24.A0H() == false) goto L130;
        r24.A09(r34);
        goto L130
    L161:
        r34 = 8;
        goto L126
    L162:
        r35 = 3;
        goto L133
    L60:
        r7 = r24.A04(2);
        r5 = A03[r7];
        r6 = A05[r8];
        goto L13
    L61:
        r11 = 2;
        goto L10
    L62:
        r11 = 1;
        goto L10
    L63:
        r11 = 0;
        goto L10
    L64:
        r116 = A0A(0, 9, 52);
        r24.A09(32);
        int r37 = r24.A04(2);
        if (A01[1].length() == 14) goto L72;
        String[] r38 = A01;
        r38[6] = "TJf1TqBSk5yCr5Bsr6bjmSUuZ0GrTmB0";
        r38[4] = "CpaKJiVdHIrXrwpBXDl9ZQbkkWKOHOxl";
        if (r37 != 3) goto L69;
    L68:
        r116 = null;
    L69:
        int r39 = r24.A04(6);
        r10 = A02[r39 / 2] * 1000;
        r9 = A00(r37, r39);
        if (A01[5].length() != 26) goto L54;
        A01[2] = "";
        r24.A09(8);
        int r40 = r24.A04(3);
        if ((r40 & 1) != 0) goto L78;
    L83:
        int r41 = 2;
    L80:
        int r42 = r40 & 4;
        if (A01[7].length() != 19) goto L54;
        A01[2] = "kU8P9";
        if (r42 == 0) goto L87;
        r24.A09(r41);
    L87:
        if (r40 != r41) goto L90;
        r24.A09(r41);
    L90:
        if (r37 >= A05.length) goto L93;
        r6 = A05[r37];
    L92:
        r15 = 1536;
        boolean r43 = r24.A0H();
        r19 = A04[r40] + (r43 ? 1 : 0);
        goto L153
    L93:
        r6 = -1;
        goto L92
    L78:
        if (r40 == 1) goto L83;
        r41 = 2;
        r24.A09(2);
        goto L80
    L72:
        String[] r44 = A01;
        r44[3] = "KewUe4EeMrj1h5Hh1BX7K";
        r44[0] = "5UtVxNksJXP3adt6hUPeix";
        if (r37 != 3) goto L69;
    L221:
        r4 = false;
        goto L5
    }
}
