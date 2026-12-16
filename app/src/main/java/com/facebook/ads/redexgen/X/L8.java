package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.muxer.WebmConstants;
import com.facebook.internal.FacebookRequestErrorClassification;
import com.google.android.material.internal.ViewUtils;
import com.inmobi.media.core.config.models.AdConfig;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import tv.danmaku.ijk.media.player.IMediaPlayer;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class L8 {
    public static byte[] A00;
    public static String[] A01;
    public static final ArrayList<L6> A02 = null;
    public static final Pattern A03 = null;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 5
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static L7 A04(String r4) {
        Matcher r3 = A03.matcher(r4);
        if (r3.matches() == true) goto L5;
        return null;
    L5:
        String r5 = (String) AbstractC1062Ln.A01(r3.group(1));
        String r6 = r3.group(2);
        int r7 = 0;
        int r8 = Integer.parseInt(r5, 16);     // Catch: NumberFormatException -> L11
        if (r6 == null) goto L10;
        r7 = Integer.parseInt(r6);     // Catch: NumberFormatException -> L11
    L10:
        return new L7(r8, r7);
    L11:
        return null;
    }

    public static String A06(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 23);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A0B() {
        A00 = new byte[]{84, 103, 122, 62, 107, 86, 36, 34, 81, 107, 39, 112, 75, 39, 80, 58, 39, 51, 87, 113, 56, 119, 35, 34, 53, 48, 86, 36, 34, 81, 58, 39, 51, 87, 113, 59, 38, 56, 119, 35, 35, 53, 46, 102, 100, 42, 52, 120, 122, 52, 45, 40, 57, 57, 37, 32, 42, 40, 61, 32, 38, 39, 102, 42, 44, 40, 100, 127, 121, 113, 68, 85, 85, 73, 76, 70, 68, 81, 76, 74, 75, 10, 70, 64, 68, 8, 18, 21, 29, 28, 13, 13, 17, 20, 30, 28, 9, 20, 18, 19, 82, 25, 11, 31, 14, 8, 31, 14, 1, 16, 16, 12, 9, 3, 1, 20, 9, 15, 14, 79, 9, 4, 83, 43, 58, 58, 38, 35, 41, 43, 62, 35, 37, 36, 101, 58, 45, 57, 77, 92, 92, 64, 69, 79, 77, 88, 69, 67, 66, 3, 88, 88, 65, 64, 7, 84, 65, 64, 1, 16, 16, 12, 9, 3, 1, 20, 9, 15, 14, 79, 22, 15, 2, 19, 21, 2, 30, 15, 15, 19, 22, 28, 30, 11, 22, 16, 17, 80, 7, 82, 28, 30, 18, 26, 13, 30, 82, 18, 16, 11, 22, 16, 17, 103, 118, 118, 106, 111, 101, 103, 114, 111, 105, 104, 41, 126, 43, 99, 107, 117, 97, 87, 70, 70, 90, 95, 85, 87, 66, 95, 89, 88, 25, 78, 27, 95, 91, 87, 81, 83, 27, 67, 68, 95, 41, 56, 56, 36, 33, 43, 41, 60, 33, 39, 38, 103, 48, 101, 37, 56, 124, 101, 43, 45, 41, 101, 126, 120, 112, 47, 62, 62, 34, 39, 45, 47, 58, 39, 33, 32, 97, 54, 99, 35, 62, 122, 99, 56, 58, 58, 109, 124, 124, 96, 101, 111, 109, 120, 101, 99, 98, 35, 116, 33, 125, 121, 101, 111, 103, 120, 101, 97, 105, 33, 120, 116, 63, 107, 36, 53, 53, 41, 44, 38, 36, 49, 44, 42, 43, 106, 61, 104, 55, 36, 50, 38, 38, 71, 86, 86, 74, 79, 69, 71, 82, 79, 73, 72, 9, 94, 11, 85, 69, 82, 67, 21, 19, 57, 40, 40, 52, 49, 59, 57, 44, 49, 55, 54, 119, 32, 117, 43, 45, 58, 42, 49, 40, 127, 107, 122, 119, 113, 2, 22, 7, 10, 12, 76, 2, 0, 80, 20, 0, 17, 28, 26, 90, 20, 22, 65, 5, 17, 0, 13, 11, 75, 1, 5, 7, 87, 72, 92, 77, 64, 70, 6, 76, 72, 74, 26, 4, 67, 70, 74, 6, 18, 3, 14, 8, 72, 1, 11, 6, 4, 27, 15, 30, 19, 21, 85, 29, 77, 75, 75, 87, 27, 22, 27, 13, 125, 105, 120, 117, 115, 51, 123, 43, 45, 45, 49, 113, 112, 125, 107, 31, 11, 26, 23, 17, 81, 19, 22, 31, 79, 71, 83, 66, 79, 73, 9, 75, 78, 75, 23, 45, 57, 40, 37, 35, 99, 33, 60, 127, 6, 18, 3, 14, 8, 72, 10, 23, 83, 6, 74, 11, 6, 19, 10, 54, 34, 51, 62, 56, 120, 58, 39, 50, 48, 25, 13, 28, 17, 23, 87, 21, 8, 29, 31, 85, 52, 73, 101, 113, 96, 109, 107, 43, 105, 116, 97, 99, 41, 72, 54, 35, 55, 38, 43, 45, 109, 45, 50, 55, 49, 81, 69, 84, 89, 95, 31, 66, 81, 71, 14, 26, 11, 6, 0, 64, 27, 29, 26, 10, 66, 7, 11, 91, 79, 94, 83, 85, 21, 76, 84, 94, 20, 94, 78, 73, 20, 0, 17, 28, 26, 90, 3, 27, 17, 91, 17, 1, 6, 91, 29, 17, 82, 70, 87, 90, 92, 28, 69, 93, 87, 29, 87, 71, 64, 29, 91, 87, 8, 67, 65, 92, 85, 90, 95, 86, 14, 95, 81, 65, 40, 60, 45, 32, 38, 102, 63, 39, 45, 103, 45, 61, 58, 103, 60, 33, 45, 114, 57, 59, 38, 47, 32, 37, 44, 116, 57, 123, 80, 68, 85, 88, 94, 30, 71, 94, 67, 83, 88, 66, 115, 103, 118, 123, 125, 61, 101, 115, 100, 34, 54, 39, 42, 44, 108, 59, 110, 37, 47, 34, 32, 49, 37, 52, 57, 63, 127, 40, 125, 39, 49, 38, 15, 24, 94, 95, 49, 38, 51, 97, 49, 38, 51, 99, 37, 35, 39, 112, 118, 126, 83, 85, 81, 7, 0, 8, 24, 20, 31, 30, 24, 43, 9, 30, 29, 18, 3, 101, 96, 98, 50, 76, 73, 75, 28, 14, 15, 9, 89, 81, 65, 70, 86, 70, 86, 81, 71, 10, 26, 29, 6, 17, 1, 6, 25, 106, 122, 125, 118, 17, 3, 20, 68, 28, 14, 25, 14, 2, 16, 14, 87, 107, 121, 103, 106, 27, 29, 85, 77, 104, 110, 32, 62, 96, 108, 100, 51, 53, 61, 1, 11, 6, 4, 53, 56, 43, 108, 117, 107, 126, 44, 48, 52, 56, 62, 60, 10, 14, 2, 4, 6, 76, 9, 19, 6, 4, 54, 51, 58, 106, 109, 104, 109, 49, 19, 23, 19, 27, 42, 7, 14, 27, 117, 104, 44, 121, 117, 104, 44, 121, 54, 112, 111, 106, 108, 89, 94, 90, 90, 112, 97, 124, 112, 80, 65, 92, 80, 11, 82, 80, 80, 109, 114, 127, 126, 116, 112, 111, 98, 99, 105, 41, 103, 112, 54, 55, 118, 105, 100, 101, 111, 47, 97, 118, 99, 93, 66, 79, 78, 68, 4, 79, 68, 71, 73, 82, 6, 93, 66, 88, 66, 68, 69, 25, 6, 11, 10, 0, 64, 7, 10, 25, 12, 75, 84, 89, 88, 82, 18, 80, 77, 9, 75, 16, 88, 78, 112, 111, 98, 99, 105, 41, 107, 118, 99, 97, 87, 72, 69, 68, 78, 14, 76, 81, 68, 70, 19, 8, 23, 26, 27, 17, 81, 9, 8, 29, 79, 46, 49, 60, 61, 55, 119, 32, 117, 46, 54, 60, 118, 55, 54, 106, 118, 46, 40, 96, 45, 50, 63, 62, 52, 116, 35, 118, 45, 53, 63, 
        117, 52, 53, 105, 117, 45, 43, 98, 119, 110, 115, 99, 104, 114, 102, 96, 32, 40, 37, 35, 99, 106, 108, 106, 34, 70, 64, 9, 89, 88, 90, 90};
    }

    static {
        A01 = new String[]{"mtj5AQZYnC8ZYCgNjgiGa", "9O58BTwK8QpcbA3X6JRwP5oJLMZW7S", "iPIls1WSFCVGfJIo7lr2cSH8ysr", "REttTrJRchZ3AtecVlPOO", "ltUsr5pNisVr9fJwLlHjI2fYwYY", "SNC", "c8upypToN0Fp2Q0KPNP0YDydruE1Whq3", "dJqAUyGQwlClrsBpC8sa4cubBo774T"};
        A0B();
        A02 = new ArrayList();
        A03 = Pattern.compile(A06(0, 43, 29));
    }

    public static int A00(String r7) {
        switch(r7.hashCode()) {
            case -2123537834: goto L28;
            case -1095064472: goto L25;
            case 187078296: goto L22;
            case 187078297: goto L19;
            case 1504578661: goto L16;
            case 1505942594: goto L10;
            case 1556697186: goto L8;
            default: goto L4;
        };
    L4:
        byte r3 = -1;
    L5:
        switch(r3) {
            case 0: goto L41;
            case 1: goto L40;
            case 2: goto L38;
            case 3: goto L36;
            case 4: goto L34;
            case 5: goto L32;
            case 6: goto L30;
            default: goto L6;
        };
    L6:
        return 0;
    L30:
        return 14;
    L32:
        return 8;
    L34:
        return 7;
    L36:
        return 17;
    L38:
        return 18;
    L40:
        return 6;
    L41:
        return 5;
    L10:
        String r4 = A06(589, 16, 98);
        String[] r5 = A01;
        String r6 = r5[4];
        String r8 = r5[7];
        if (r6.length() == r8.length()) goto L43;
        String[] r9 = A01;
        r9[3] = "Sf1cPlfJE5c2Q1J3x93mu";
        r9[0] = "2jpk7ugrLSfGS8LACHw9p";
        if (r7.equals(r4) == false) goto L4;
        r3 = 5;
        goto L5
    L43:
        throw new RuntimeException();
    L8:
        if (r7.equals(A06(563, 13, AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL)) == false) goto L4;
        r3 = 6;
        goto L5
    L16:
        if (r7.equals(A06(400, 10, Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE)) == false) goto L4;
        r3 = 1;
        goto L5
    L19:
        if (r7.equals(A06(391, 9, 98)) == false) goto L4;
        r3 = 3;
        goto L5
    L22:
        if (r7.equals(A06(382, 9, 116)) == false) goto L4;
        r3 = 0;
        goto L5
    L25:
        if (r7.equals(A06(576, 13, 45)) == false) goto L4;
        r3 = 4;
        goto L5
    L28:
        if (r7.equals(A06(410, 14, 62)) == false) goto L4;
        r3 = 2;
        goto L5
    }

    public static int A01(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L7;
        return -1;
    L7:
        if (A0C(r3) == false) goto L11;
        return 1;
    L11:
        if (A0F(r3) == false) goto L15;
        return 2;
    L15:
        if (A0E(r3) == false) goto L19;
        return 3;
    L19:
        if (A0D(r3) == false) goto L23;
        return 4;
    L23:
        if (A06(108, 15, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE).equals(r3) == false) goto L25;
        return 5;
    L25:
        if (A06(203, 18, 17).equals(r3) == false) goto L27;
        return 5;
    L27:
        if (A06(337, 20, 49).equals(r3) == false) goto L31;
        return 5;
    L31:
        if (A06(WebmConstants.MkvEbmlElement.PIXEL_WIDTH, 27, 104).equals(r3) == false) goto L35;
        return 6;
    L35:
        return A02(r3);
    }

    public static int A02(String r3) {
        int customMimeTypeCount = A02.size();
        if (0 >= customMimeTypeCount) goto L6;
        A02.get(0);
        throw new NullPointerException(A06(837, 8, 105));
    L6:
        return -1;
    }

    public static int A03(String r10, String r11) {
        switch(r10.hashCode()) {
            case -2123537834: goto L34;
            case -1095064472: goto L28;
            case -53558318: goto L26;
            case 187078296: goto L23;
            case 187078297: goto L20;
            case 1504578661: goto L17;
            case 1504831518: goto L14;
            case 1505942594: goto L11;
            case 1556697186: goto L8;
            default: goto L4;
        };
    L4:
        byte r3 = -1;
    L5:
        switch(r3) {
            case 0: goto L53;
            case 1: goto L46;
            case 2: goto L45;
            case 3: goto L44;
            case 4: goto L42;
            case 5: goto L40;
            case 6: goto L39;
            case 7: goto L38;
            case 8: goto L36;
            default: goto L6;
        };
    L6:
        return 0;
    L36:
        return 14;
    L38:
        return 8;
    L39:
        return 7;
    L40:
        return 17;
    L42:
        return 18;
    L44:
        return 6;
    L45:
        return 5;
    L46:
        if (r11 != null) goto L48;
        return 0;
    L48:
        L7 objectType = A04(r11);
        if (objectType != null) goto L52;
        return 0;
    L52:
        return objectType.A00();
    L53:
        String[] r4 = A01;
        String r5 = r4[4];
        String r6 = r4[7];
        if (r5.length() == r6.length()) goto L57;
        String[] r7 = A01;
        r7[4] = "eY3eBmxup9dOoHVo6QFsFhi4Q5X";
        r7[7] = "hwZO4wrHydQX87I5KpB0i0PunCMWc7";
        return 9;
    L57:
        return 9;
    L28:
        String[] r8 = A01;
        String r9 = r8[1];
        String r12 = r8[2];
        if (r9.length() == r12.length()) goto L59;
        A01[5] = "XfeyPSYT22wI";
        if (r10.equals(A06(576, 13, 45)) == false) goto L4;
        r3 = 6;
        goto L5
    L59:
        throw new RuntimeException();
    L8:
        if (r10.equals(A06(563, 13, AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL)) == false) goto L4;
        r3 = 8;
        goto L5
    L11:
        if (r10.equals(A06(589, 16, 98)) == false) goto L4;
        r3 = 7;
        goto L5
    L14:
        if (r10.equals(A06(TypedValues.PositionType.TYPE_CURVE_FIT, 10, 64)) == false) goto L4;
        r3 = 0;
        goto L5
    L17:
        if (r10.equals(A06(400, 10, Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE)) == false) goto L4;
        r3 = 3;
        goto L5
    L20:
        if (r10.equals(A06(391, 9, 98)) == false) goto L4;
        r3 = 5;
        goto L5
    L23:
        if (r10.equals(A06(382, 9, 116)) == false) goto L4;
        r3 = 2;
        goto L5
    L26:
        if (r10.equals(A06(FacebookRequestErrorClassification.ESC_APP_INACTIVE, 15, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE)) == false) goto L4;
        r3 = 1;
        goto L5
    L34:
        if (r10.equals(A06(410, 14, 62)) == false) goto L4;
        r3 = 4;
        goto L5
    }

    public static String A05(int r4) {
        switch(r4) {
            case 32: goto L48;
            case 33: goto L46;
            case 35: goto L44;
            case 64: goto L42;
            case 96: goto L35;
            case 97: goto L35;
            case 98: goto L35;
            case 99: goto L35;
            case 100: goto L35;
            case 101: goto L35;
            case 102: goto L42;
            case 103: goto L42;
            case 104: goto L42;
            case 105: goto L29;
            case 106: goto L28;
            case 107: goto L29;
            case 108: goto L26;
            case 163: goto L24;
            case 165: goto L22;
            case 166: goto L20;
            case 169: goto L18;
            case 170: goto L16;
            case 171: goto L16;
            case 172: goto L18;
            case 173: goto L14;
            case 174: goto L12;
            case 177: goto L5;
            default: goto L3;
        };
    L3:
        return null;
    L5:
        String[] r3 = A01;
        String r5 = r3[3];
        String r6 = r3[0];
        if (r5.length() != r6.length()) goto L8;
        A01[5] = "5Qc";
        return A06(989, 19, 76);
    L8:
        throw new RuntimeException();
    L29:
        String[] r7 = A01;
        String r8 = r7[3];
        String r9 = r7[0];
        if (r8.length() != r9.length()) goto L32;
        String[] r10 = A01;
        r10[3] = "B0QBz88rqLzYWNygzkLMX";
        r10[0] = "9VWXOakvbi7XiKmY7mlUt";
        return A06(TypedValues.PositionType.TYPE_CURVE_FIT, 10, 64);
    L32:
        throw new RuntimeException();
    L35:
        String[] r11 = A01;
        String r12 = r11[4];
        String r13 = r11[7];
        if (r12.length() == r13.length()) goto L39;
        String[] r14 = A01;
        r14[3] = "LCbKix87SzKcoSBSZWqCz";
        r14[0] = "3ttbU07808CCVPTdtk2R4";
        return A06(949, 11, 54);
    L39:
        String[] r15 = A01;
        r15[3] = "M3sQ8KyfmqZQHEmxjPGDN";
        r15[0] = "0hEddkjVzZCjW4rfvbBtt";
        return A06(949, 11, 12);
    L12:
        return A06(391, 9, 98);
    L14:
        return A06(544, 10, 85);
    L16:
        return A06(589, 16, 98);
    L18:
        return A06(576, 13, 45);
    L20:
        return A06(400, 10, Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE);
    L22:
        return A06(382, 9, 116);
    L24:
        return A06(960, 10, 105);
    L26:
        return A06(819, 10, 116);
    L28:
        return A06(939, 10, 17);
    L42:
        return A06(FacebookRequestErrorClassification.ESC_APP_INACTIVE, 15, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE);
    L44:
        return A06(916, 10, AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL);
    L46:
        return A06(889, 9, 23);
    L48:
        return A06(926, 13, 42);
    }

    public static String A07(String r5) {
        if (r5 != null) goto L5;
        return null;
    L5:
        String r3 = AbstractC1335Wu.A01(r5.trim());
        if (r3.startsWith(A06(709, 4, 71)) == true) goto L10;
        if (r3.startsWith(A06(713, 4, 71)) == true) goto L10;
        if (r3.startsWith(A06(806, 4, 74)) == true) goto L16;
        if (r3.startsWith(A06(810, 4, 10)) == true) goto L16;
        if (r3.startsWith(A06(776, 4, 111)) == false) goto L20;
    L25:
        String r4 = A06(898, 18, 60);
        String[] r6 = A01;
        String r7 = r6[4];
        String r8 = r6[7];
        if (r7.length() == r8.length()) goto L167;
        A01[6] = "rduAa0bZmue7xqDnaI7CBLL9U2es2RHi";
        return r4;
    L167:
        throw new RuntimeException();
    L20:
        if (r3.startsWith(A06(772, 4, 98)) == true) goto L25;
        if (r3.startsWith(A06(784, 4, 24)) == true) goto L25;
        if (r3.startsWith(A06(780, 4, Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE)) == true) goto L25;
        if (r3.startsWith(A06(TypedValues.TransitionType.TYPE_INTERPOLATOR, 4, Sdk.SDKError.Reason.TPAT_ERROR_VALUE)) == false) goto L38;
        String[] r9 = A01;
        String r10 = r9[4];
        String r11 = r9[7];
        if (r10.length() == r11.length()) goto L36;
        A01[6] = "iJuSvnq5Q8fFbPpbjgmzF0ggsmKDlumj";
        return A06(879, 10, 17);
    L36:
        return A06(879, 10, 17);
    L38:
        if (r3.startsWith(A06(1025, 3, 39)) == true) goto L42;
        if (r3.startsWith(A06(1018, 4, 68)) == true) goto L42;
        if (r3.startsWith(A06(AnalyticsListener.EVENT_DRM_SESSION_ACQUIRED, 3, 13)) == true) goto L48;
        if (r3.startsWith(A06(1014, 4, 7)) == true) goto L48;
        boolean r12 = r3.startsWith(A06(845, 4, 15));
        if (A01[5].length() == 24) goto L64;
        String[] r13 = A01;
        r13[3] = "jgJyL6ueamly0URrrAo0y";
        r13[0] = "VAqeIpotsqVQ3TK7XV68g";
        if (r12 == false) goto L66;
    L53:
        String r14 = null;
        String mimeType = A06(849, 5, 15);
        if (r3.startsWith(mimeType) == false) goto L58;
        L7 r15 = A04(r3);
        if (r15 == null) goto L58;
        r14 = A05(r15.A01);
    L58:
        if (r14 != null) goto L168;
        String[] r16 = A01;
        String r17 = r16[4];
        String mimeType2 = r16[7];
        if (r17.length() == mimeType2.length()) goto L169;
        String[] r18 = A01;
        r18[3] = "l7tGEfnzmmllIHSGPPfQu";
        r18[0] = "WIV4TqNKdAQoUFWvKNwIa";
        return A06(FacebookRequestErrorClassification.ESC_APP_INACTIVE, 15, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE);
    L169:
        return A06(FacebookRequestErrorClassification.ESC_APP_INACTIVE, 15, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE);
    L168:
        return r14;
    L66:
        String r19 = A06(829, 4, 76);
        String[] r20 = A01;
        String r21 = r20[1];
        String r22 = r20[2];
        if (r21.length() == r22.length()) goto L167;
        String[] r23 = A01;
        r23[3] = "Og3Gw9hequS8vGBl4S8yb";
        r23[0] = "xskopta6QO33EgTkdSwZM";
        if (r3.startsWith(r19) == false) goto L77;
        if (A01[5].length() == 24) goto L75;
        A01[6] = "pVuuV34hmQL6nK5O10oIs4bY93WikDB2";
        return A06(464, 10, 105);
    L75:
        return A06(464, 10, 105);
    L77:
        if (r3.startsWith(A06(833, 4, 23)) == false) goto L85;
        String[] r24 = A01;
        String r25 = r24[1];
        String r26 = r24[2];
        if (r25.length() == r26.length()) goto L83;
        A01[5] = "W06z2xHNvcJuo8mpHHEEpqY21YYtV2";
        return A06(474, 10, 49);
    L83:
        throw new RuntimeException();
    L85:
        if (r3.startsWith(A06(43, 4, 16)) == true) goto L89;
        if (r3.startsWith(A06(740, 4, 22)) == true) goto L89;
        if (r3.startsWith(A06(792, 4, 26)) == true) goto L95;
        if (r3.startsWith(A06(748, 4, Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE)) == true) goto L95;
        if (r3.startsWith(A06(788, 4, 105)) == false) goto L101;
        return A06(410, 14, 62);
    L101:
        if (r3.startsWith(A06(47, 4, 14)) == true) goto L105;
        if (r3.startsWith(A06(744, 4, 63)) == true) goto L105;
        if (r3.startsWith(A06(752, 4, 34)) == false) goto L111;
        return A06(576, 13, 45);
    L111:
        if (r3.startsWith(A06(756, 4, 53)) == false) goto L115;
        return A06(TypedValues.MotionType.TYPE_ANIMATE_RELATIVE_TO, 28, 36);
    L115:
        if (r3.startsWith(A06(760, 4, Sdk.SDKError.Reason.TPAT_ERROR_VALUE)) == true) goto L120;
        String r27 = A06(764, 4, 98);
        if (A01[5].length() == 24) goto L167;
        A01[5] = "ZzQ5FlcoVEujuGTwVJIJwXLiZ7T";
        if (r3.startsWith(r27) == true) goto L120;
        if (r3.startsWith(A06(ViewUtils.EDGE_TO_EDGE_FLAGS, 4, 25)) == false) goto L131;
        return A06(633, 28, 94);
    L131:
        if (r3.startsWith(A06(854, 4, 8)) == false) goto L135;
        return A06(544, 10, 85);
    L135:
        if (r3.startsWith(A06(1008, 6, 22)) == false) goto L139;
        return A06(661, 12, 38);
    L139:
        if (r3.startsWith(A06(IMediaPlayer.MEDIA_INFO_METADATA_UPDATE, 4, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE)) == false) goto L143;
        return A06(424, 10, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE);
    L143:
        if (r3.startsWith(A06(858, 4, 61)) == false) goto L147;
        return A06(138, 20, 59);
    L147:
        if (r3.startsWith(A06(AnalyticsListener.EVENT_PLAYER_RELEASED, 4, 57)) == false) goto L155;
        if (A01[6].charAt(2) == 'u') goto L152;
        A01[5] = "mPB1XR6AUS767usBTRbHStbC5kPY";
        return A06(866, 3, 19);
    L152:
        String[] r28 = A01;
        r28[4] = "5mZwtWm4YShUr67lcQDSFt4704s";
        r28[7] = "VeyvGObawMeK3aS0g0WKjsEE6tCgX8";
        return A06(866, 8, 51);
    L155:
        if (r3.contains(A06(723, 6, 39)) == false) goto L159;
        return A06(70, 19, 50);
    L159:
        if (r3.contains(A06(796, 6, 18)) == true) goto L163;
        if (r3.contains(A06(717, 6, 81)) == true) goto L163;
        return A09(r3);
    L163:
        return A06(51, 19, 94);
    L120:
        String[] r29 = A01;
        String r30 = r29[4];
        String r31 = r29[7];
        if (r30.length() == r31.length()) goto L125;
        A01[5] = "BKYZ1k7dxzd7aGCBjwQbt";
        return A06(589, 16, 98);
    L125:
        throw new RuntimeException();
    L105:
        return A06(391, 9, 98);
    L95:
        return A06(400, 10, Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE);
    L89:
        return A06(382, 9, 116);
    L64:
        if (r12 == false) goto L66;
    L48:
        return A06(970, 19, 79);
    L42:
        return A06(989, 19, 76);
    L16:
        return A06(916, 10, AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL);
    L10:
        return A06(889, 9, 23);
    }

    public static String A08(String r3) {
        switch(r3.hashCode()) {
            case -1007807498: goto L14;
            case -586683234: goto L11;
            case 187090231: goto L8;
            default: goto L4;
        };
    L4:
        byte r4 = -1;
    L5:
        switch(r4) {
            case 0: goto L25;
            case 1: goto L18;
            case 2: goto L17;
            default: goto L6;
        };
    L6:
        return r3;
    L18:
        String r5 = A06(TypedValues.PositionType.TYPE_CURVE_FIT, 10, 64);
        String[] r6 = A01;
        String r7 = r6[3];
        String r8 = r6[0];
        if (r7.length() != r8.length()) goto L21;
        String[] r9 = A01;
        r9[4] = "gk4oipsXED0NFT32IYp6gjMWT0s";
        r9[7] = "2XGwQ2qtdRBiFQDuMOl422X5BWjZVf";
        return r5;
    L21:
        throw new RuntimeException();
    L17:
        return A06(673, 9, 5);
    L25:
        return A06(424, 10, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE);
    L8:
        if (r3.equals(A06(484, 9, 91)) == false) goto L4;
        r4 = 1;
        goto L5
    L11:
        if (r3.equals(A06(694, 11, 71)) == false) goto L4;
        r4 = 2;
        goto L5
    L14:
        if (r3.equals(A06(682, 12, 84)) == false) goto L4;
        r4 = 0;
        goto L5
    }

    public static String A09(String r3) {
        int customMimeTypeCount = A02.size();
        if (0 >= customMimeTypeCount) goto L6;
        A02.get(0);
        throw new NullPointerException(A06(729, 11, 108));
    L6:
        return null;
    }

    public static String A0A(String r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        int indexOfSlash = r3.indexOf(47);
        if (indexOfSlash != (-1)) goto L9;
        return null;
    L9:
        return r3.substring(0, indexOfSlash);
    }

    public static boolean A0C(String r3) {
        return A06(377, 5, 9).equals(A0A(r3));
    }

    public static boolean A0D(String r3) {
        if (A06(814, 5, 78).equals(A0A(r3)) == false) goto L5;
    L6:
        return true;
    L5:
        if (A06(Sdk.SDKError.Reason.AD_LOAD_FAIL_RETRY_AFTER_VALUE, 23, 33).equals(r3) == true) goto L6;
        return false;
    }

    public static boolean A0E(String r3) {
        if (A06(862, 4, 19).equals(A0A(r3)) == false) goto L5;
    L26:
        return true;
    L5:
        if (A06(51, 19, 94).equals(r3) == true) goto L26;
        if (A06(70, 19, 50).equals(r3) == true) goto L26;
        if (A06(IjkMediaMeta.FF_PROFILE_H264_HIGH_444_PREDICTIVE, 25, 95).equals(r3) == true) goto L26;
        if (A06(357, 20, 79).equals(r3) == true) goto L26;
        if (A06(138, 20, 59).equals(r3) == true) goto L26;
        if (A06(290, 28, 27).equals(r3) == true) goto L26;
        if (A06(269, 21, 89).equals(r3) == true) goto L26;
        if (A06(318, 19, 82).equals(r3) == true) goto L26;
        if (A06(158, 18, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE).equals(r3) == true) goto L26;
        if (A06(Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE, 15, 93).equals(r3) == true) goto L26;
        if (A06(89, 19, 106).equals(r3) == true) goto L26;
        return false;
    }

    public static boolean A0F(String r3) {
        return A06(874, 5, 12).equals(A0A(r3));
    }

    public static boolean A0G(String r8, String r9) {
        if (r8 != null) goto L6;
        return false;
    L6:
        switch(r8.hashCode()) {
            case -2123537834: goto L43;
            case -432837260: goto L40;
            case -432837259: goto L37;
            case -53558318: goto L34;
            case 187078296: goto L31;
            case 187094639: goto L28;
            case 1504578661: goto L25;
            case 1504619009: goto L22;
            case 1504831518: goto L16;
            case 1903231877: goto L14;
            case 1903589369: goto L11;
            default: goto L7;
        };
    L7:
        byte r3 = -1;
    L8:
        switch(r3) {
            case 0: goto L61;
            case 1: goto L61;
            case 2: goto L61;
            case 3: goto L61;
            case 4: goto L61;
            case 5: goto L61;
            case 6: goto L61;
            case 7: goto L61;
            case 8: goto L61;
            case 9: goto L61;
            case 10: goto L45;
            default: goto L9;
        };
    L9:
        return false;
    L45:
        if (r9 != null) goto L47;
        return false;
    L47:
        L7 r4 = A04(r9);
        String[] r5 = A01;
        String r6 = r5[1];
        String r7 = r5[2];
        if (r6.length() == r7.length()) goto L52;
        String[] r10 = A01;
        r10[3] = "l88CwbmjDr1ABfYrfLQTO";
        r10[0] = "A5IuhjaHamDHKZWuKtxPl";
        if (r4 != null) goto L55;
    L51:
        return false;
    L55:
        int r11 = r4.A00();
        if (r11 != 0) goto L58;
        return false;
    L58:
        if (r11 == 16) goto L65;
        return true;
    L65:
        return false;
    L52:
        A01[5] = "";
        if (r4 != null) goto L55;
    L61:
        return true;
    L16:
        String[] r12 = A01;
        String r13 = r12[1];
        String r14 = r12[2];
        if (r13.length() == r14.length()) goto L63;
        A01[5] = "K2nJl";
        if (r8.equals(A06(TypedValues.PositionType.TYPE_CURVE_FIT, 10, 64)) == false) goto L7;
        r3 = 0;
        goto L8
    L63:
        throw new RuntimeException();
    L11:
        if (r8.equals(A06(449, 15, 11)) == false) goto L7;
        r3 = 5;
        goto L8
    L14:
        if (r8.equals(A06(434, 15, 109)) == false) goto L7;
        r3 = 4;
        goto L8
    L22:
        if (r8.equals(A06(424, 10, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE)) == false) goto L7;
        r3 = 6;
        goto L8
    L25:
        if (r8.equals(A06(400, 10, Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE)) == false) goto L7;
        r3 = 8;
        goto L8
    L28:
        if (r8.equals(A06(554, 9, 39)) == false) goto L7;
        r3 = 3;
        goto L8
    L31:
        if (r8.equals(A06(382, 9, 116)) == false) goto L7;
        r3 = 7;
        goto L8
    L34:
        if (r8.equals(A06(FacebookRequestErrorClassification.ESC_APP_INACTIVE, 15, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE)) == false) goto L7;
        r3 = 10;
        goto L8
    L37:
        if (r8.equals(A06(531, 13, 19)) == false) goto L7;
        r3 = 2;
        goto L8
    L40:
        if (r8.equals(A06(518, 13, 111)) == false) goto L7;
        r3 = 1;
        goto L8
    L43:
        if (r8.equals(A06(410, 14, 62)) == false) goto L7;
        r3 = 9;
        goto L8
    }
}
