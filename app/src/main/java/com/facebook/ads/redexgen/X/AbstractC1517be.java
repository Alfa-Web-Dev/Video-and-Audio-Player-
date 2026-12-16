package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.be, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1517be {
    public static byte[] A00;
    public static String[] A01;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 26);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A00 = new byte[]{83, 117, 113, 69, 100, 121, 124, 2, 58, 56, 33, 33, 56, 63, 54, 113, 35, 52, 60, 48, 56, 63, 53, 52, 35, 113, 62, 55, 113, 60, 48, 61, 55, 62, 35, 60, 52, 53, 113, 2, 20, 24, 113, 31, 16, 29, 113, 36, 63, 56, 37, 127};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 14 out of bounds for length 14
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static void A04(long r10, C1084Mk r12, ZP[] r13) {
        int r3 = r12.A0I();
        int r4 = 0;
        if ((r3 & 64) == 0) goto L7;
        boolean r5 = true;
    L5:
        if (r5 == true) goto L8;
        return;
    L8:
        r12.A0g(1);
        int r7 = (r3 & 31) * 3;
        int r6 = r12.A09();
        int r8 = r13.length;
    L9:
        if (r4 >= r8) goto L11;
        ZP r9 = r13[r4];
        r12.A0f(r6);
        r9.AKA(r12, r7);
        r9.AKD(r10, 1, r7, 0, null);
        r4 = r4 + 1;
        goto L9
    L11:
        return;
    L7:
        r5 = false;
        goto L5
    }

    static {
        A01 = new String[]{"48XKwvEfJwcBdJlmydZ9q3zfkin", "6Eo7i0CZW1196XN", "aXowqGz1hBflQs7Fuf7fRoRGcNLFrTNx", "gAAFCtpqIzP3FTGJKsRiwumwgWIAbR0S", "PLtPm1eHapmuYi4h4OX7mFr2OXf", "6zIbnojHGkgqELK", "waa5U278dWyFSUddW0JUuxhgYdzAs96v", "yzz8W9jxPw0m7asRAapG6VLaofjK"};
        A02();
    }

    public static int A00(C1084Mk r3) {
        int r4 = 0;
    L3:
        int value = r3.A07();
        if (value == 0) goto L5;
        int b3 = r3.A0I();
        r4 = r4 + b3;
        if (b3 == 255) goto L3;
        return r4;
    L5:
        return -1;
    }

    public static void A03(long r9, C1084Mk r11, ZP[] r12) {
    L2:
        int providerCode = 1;
        if (r11.A07() <= 1) goto L39;
        int r6 = A00(r11);
        int nextPayloadPosition = A00(r11);
        int r4 = r11.A09() + nextPayloadPosition;
        if (nextPayloadPosition == (-1)) goto L12;
        int r7 = r11.A07();
        if (A01[6].charAt(29) != '9') goto L9;
        A01[7] = "BK517ofCJita5znccar4agPI4WAj";
        if (nextPayloadPosition > r7) goto L12;
        if (r6 != 4) goto L13;
        if (nextPayloadPosition < 8) goto L13;
        int userDataTypeCode = r11.A0I();
        int r8 = r11.A0M();
        int userIdentifier = 0;
        if (r8 != 49) goto L21;
        userIdentifier = r11.A0C();
    L21:
        int r3 = r11.A0I();
        if (r8 != 47) goto L25;
        r11.A0g(1);
    L25:
        if (userDataTypeCode != 181) goto L38;
        if (r8 == 49) goto L29;
        if (r8 != 47) goto L38;
    L29:
        if (r3 != 3) goto L38;
        int r5 = 1;
    L31:
        if (r8 == 49) goto L33;
    L35:
        if (r5 == 0) goto L13;
        A04(r9, r11, r12);
        goto L13
    L33:
        if (userIdentifier != 1195456820) goto L37;
    L34:
        r5 = r5 & providerCode;
        goto L35
    L37:
        providerCode = 0;
    L38:
        r5 = 0;
    L13:
        r11.A0f(r4);
        goto L2
    L9:
        throw new RuntimeException();
    L12:
        MV.A07(A01(0, 7, 10), A01(7, 45, 75));
        r4 = r11.A0A();
        goto L13
    }
}
