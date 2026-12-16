package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import com.inmobi.media.core.config.models.AdConfig;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.c4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1543c4 {
    public static byte[] A03;
    public static String[] A04;
    public static final AbstractC07529j<String> A05 = null;
    public static final AbstractC07529j<String> A06 = null;
    public static final AbstractC07529j<String> A07 = null;
    public static final AbstractC07529j<String> A08 = null;
    public static final Pattern A09 = null;
    public final int A00;
    public final int A01;
    public final int A02;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 13 out of bounds for length 12
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static C1543c4 A00(AbstractC07529j<String> r11) {
        C9S r3 = VO.A02(A07, r11);
        String r4 = A02(41, 7, 10);
        String r7 = (String) AbstractC1300Vh.A00(r3, r4);
        byte r10 = 2;
        byte r9 = 1;
        switch(r7.hashCode()) {
            case -1392885889: goto L31;
            case -1106037339: goto L29;
            case 92734940: goto L26;
            default: goto L4;
        };
    L4:
        byte r5 = -1;
    L5:
        switch(r5) {
            case 0: goto L24;
            case 1: goto L23;
            default: goto L6;
        };
    L6:
        int r6 = 1;
    L7:
        C9S r8 = VO.A02(A08, r11);
        if (r8.isEmpty() == true) goto L37;
        String r12 = (String) r8.iterator().next();
        switch(r12.hashCode()) {
            case 3005871: goto L21;
            case 3387192: goto L18;
            default: goto L11;
        };
    L11:
        r9 = -1;
    L12:
        switch(r9) {
            case 0: goto L16;
            default: goto L13;
        };
    L13:
        int r13 = -1;
    L15:
        return new C1543c4(r13, 0, r6);
    L16:
        r13 = 0;
        goto L15
    L18:
        if (r12.equals(A02(33, 4, 5)) == false) goto L11;
        r9 = 0;
        goto L12
    L21:
        if (r12.equals(A02(8, 4, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE)) == false) goto L11;
    L37:
        C9S r14 = VO.A02(A05, r11);
        C9S r15 = VO.A02(A06, r11);
        if (r14.isEmpty() == true) goto L40;
    L50:
        String r16 = A02(27, 6, 97);
        String r17 = (String) AbstractC1300Vh.A00(r14, r16);
        switch(r17.hashCode()) {
            case -1274499742: goto L80;
            case 3417674: goto L77;
            default: goto L52;
        };
    L52:
        byte r18 = -1;
    L53:
        switch(r18) {
            case 0: goto L75;
            default: goto L54;
        };
    L54:
        int r19 = 1;
    L55:
        String r20 = A02(18, 6, 23);
        String r21 = (String) AbstractC1300Vh.A00(r15, r20);
        switch(r21.hashCode()) {
            case -1360216880: goto L67;
            case -905816648: goto L65;
            case 99657: goto L43;
            default: goto L57;
        };
    L43:
        boolean r22 = r21.equals(A02(24, 3, 31));
        String[] r23 = A04;
        String r24 = r23[4];
        String r25 = r23[5];
        if (r24.length() != r25.length()) goto L46;
        A04[7] = "VLiZAShxH4447oVRIDUJnKoJOEqIIq3v";
        if (r22 == false) goto L57;
        r10 = 0;
    L58:
        switch(r10) {
            case 0: goto L63;
            case 1: goto L62;
            default: goto L59;
        };
    L59:
        int r26 = 1;
    L61:
        return new C1543c4(r26, r19, r6);
    L62:
        r26 = 3;
        goto L61
    L63:
        r26 = 2;
    L46:
        throw new RuntimeException();
    L57:
        r10 = -1;
        goto L58
    L67:
        boolean r27 = r21.equals(r20);
        String[] r28 = A04;
        String r29 = r28[2];
        String r30 = r28[6];
        if (r29.length() == r30.length()) goto L72;
        String[] r31 = A04;
        r31[4] = "1NI";
        r31[5] = "6Dd";
        if (r27 == false) goto L57;
    L72:
        String[] r32 = A04;
        r32[4] = "orq";
        r32[5] = "bmT";
        if (r27 == false) goto L57;
    L65:
        if (r21.equals(A02(48, 6, 75)) == false) goto L57;
        r10 = 1;
        goto L58
    L75:
        r19 = 2;
        goto L55
    L77:
        if (r17.equals(A02(37, 4, 12)) == false) goto L52;
        r18 = 0;
        goto L53
    L80:
        if (r17.equals(r16) == false) goto L52;
        r18 = 1;
        goto L53
    L40:
        if (r15.isEmpty() == false) goto L50;
        return new C1543c4(-1, 0, r6);
    L23:
        r6 = -2;
        goto L7
    L24:
        r6 = 2;
        goto L7
    L31:
        String[] r33 = A04;
        String r34 = r33[1];
        String r35 = r33[0];
        if (r34.charAt(5) != r35.charAt(5)) goto L46;
        String[] r36 = A04;
        r36[1] = "OcLcysBJRH9QYT2g4vWW3XYU9Bd1ujT5";
        r36[0] = "GwI6UsK64lqgkqAzZJIipeflOH4aD1Pc";
        if (r7.equals(A02(12, 6, 96)) == false) goto L4;
        r5 = 2;
        goto L5
    L26:
        if (r7.equals(A02(3, 5, AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL)) == false) goto L4;
        r5 = 0;
        goto L5
    L29:
        if (r7.equals(r4) == false) goto L4;
        r5 = 1;
        goto L5
    }

    public static String A02(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A03, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 58);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A03() {
        A03 = new byte[]{110, 65, 25, 35, 36, 54, 39, 48, 45, 57, 56, 35, 56, 63, 60, 53, 40, 63, 78, 68, 95, 78, 65, 72, 65, 74, 81, 61, 50, 55, 55, 62, 63, 81, 80, 81, 90, 89, 70, 83, 88, 95, 69, 68, 67, 89, 84, 85, 2, 20, 2, 16, 28, 20};
    }

    static {
        A04 = new String[]{"z07RPsSBQpgO4nPA3kfdcobPyI7MDW94", "CvFjhsqL7D8D4TD1nrgOH6GcmqHJswgj", "oaXI9WK9", "DouG6F9yBn5zVMX5iF88GXTfaPyEPfLR", "E3z", "wrF", "TPH2H6eM", "WGrr6AeMtrEAjikbklbyiOkaYEeRIVLM"};
        A03();
        A09 = Pattern.compile(A02(0, 3, 8));
        A08 = AbstractC07529j.A05(A02(8, 4, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE), A02(33, 4, 5));
        A06 = AbstractC07529j.A06(A02(24, 3, 31), A02(48, 6, 75), A02(18, 6, 23));
        A05 = AbstractC07529j.A05(A02(27, 6, 97), A02(37, 4, 12));
        A07 = AbstractC07529j.A06(A02(3, 5, AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL), A02(12, 6, 96), A02(41, 7, 10));
    }

    public C1543c4(int r3, int r4, int r5) {
        this.A01 = r3;
        this.A00 = r4;
        this.A02 = r5;
    }

    public static C1543c4 A01(String r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        String parsingValue = AbstractC1335Wu.A01(r3.trim());
        if (parsingValue.isEmpty() == false) goto L9;
        return null;
    L9:
        return A00(AbstractC07529j.A08(TextUtils.split(parsingValue, A09)));
    }
}
