package com.facebook.ads.redexgen.X;

import com.facebook.ads.androidx.media3.common.ColorInfo;
import java.nio.ByteBuffer;
import java.util.Arrays;
import org.chromium.net.NetError;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class ZE {
    public static byte[] A00;
    public static int[] A01;
    public static String[] A02;
    public static final byte[] A03 = null;
    public static final float[] A04 = null;
    public static final Object A05 = null;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 26 out of bounds for length 26
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static ZB A06(byte[] r23, int r24, int r25) {
        ZG r4 = new ZG(r23, r24, r25);
        int r26 = -1;
        int r27 = -1;
        int r28 = -1;
        r4.A07(4);
        int r5 = r4.A05(3);
        r4.A06();
        int r13 = r4.A05(2);
        boolean r14 = r4.A0A();
        int r15 = r4.A05(5);
        int r16 = 0;
        int r3 = 0;
    L4:
        if (r3 >= 32) goto L9;
        if (r4.A0A() == false) goto L8;
        r16 = r16 | (1 << r3);
    L8:
        r3 = r3 + 1;
        goto L4
    L9:
        int[] r11 = new int[6];
        int r6 = 0;
    L11:
        if (r6 >= r11.length) goto L13;
        r11[r6] = r4.A05(8);
        r6 = r6 + 1;
        goto L11
    L13:
        int r18 = r4.A05(8);
        int r7 = 0;
        int r8 = 0;
    L14:
        if (r8 >= r5) goto L26;
        if (r4.A0A() == false) goto L18;
        r7 = r7 + 89;
    L18:
        boolean r12 = r4.A0A();
        String[] r10 = A02;
        if (r10[5].charAt(5) != r10[7].charAt(5)) goto L21;
        String[] r17 = A02;
        r17[4] = "5JVpfXv";
        r17[6] = "hckvZ";
        if (r12 == false) goto L25;
        r7 = r7 + 8;
    L25:
        r8 = r8 + 1;
    L21:
        throw new RuntimeException();
    L26:
        r4.A07(r7);
        if (r5 <= 0) goto L29;
        r4.A07((8 - r5) * 2);
    L29:
        int r19 = r4.A04();
        int r9 = r4.A04();
        if (r9 != 3) goto L32;
        r4.A06();
    L32:
        int r20 = r4.A04();
        int r21 = r4.A04();
        if (r4.A0A() == false) goto L41;
        int r110 = r4.A04();
        int r22 = r4.A04();
        int r29 = r4.A04();
        int r30 = r4.A04();
        if (r9 == 1) goto L37;
        if (r9 == 2) goto L37;
        int r31 = 1;
    L38:
        if (r9 != 1) goto L51;
        int r32 = 2;
    L40:
        r20 = r20 - ((r110 + r22) * r31);
        r21 = r21 - ((r29 + r30) * r32);
        goto L41
    L51:
        r32 = 1;
    L37:
        r31 = 2;
    L41:
        r4.A04();
        r4.A04();
        int r33 = r4.A04();
        boolean r34 = r4.A0A();
        String[] r35 = A02;
        if (r35[3].charAt(26) == r35[2].charAt(26)) goto L47;
        if (r34 == false) goto L50;
    L44:
        int r36 = 0;
    L45:
        if (r36 > r5) goto L53;
        r4.A04();
        r4.A04();
        r4.A04();
        r36 = r36 + 1;
        goto L45
    L53:
        r4.A04();
        r4.A04();
        r4.A04();
        r4.A04();
        r4.A04();
        r4.A04();
        if (r4.A0A() == true) goto L56;
    L58:
        r4.A07(2);
        if (r4.A0A() == false) goto L61;
        r4.A07(8);
        r4.A04();
        r4.A04();
        r4.A06();
    L61:
        A0E(r4);
        String[] r37 = A02;
        if (r37[5].charAt(5) != r37[7].charAt(5)) goto L64;
        A02[0] = "6RSulhNqqi";
        if (r4.A0A() == false) goto L75;
        int r38 = 0;
    L69:
        if (r38 >= r4.A04()) goto L75;
        int r39 = r33 + 4;
        String[] r40 = A02;
        if (r40[3].charAt(26) != r40[2].charAt(26)) goto L73;
        A02[0] = "6jPiEz9lcz";
        r4.A07(r39 + 1);
        r38 = r38 + 1;
        goto L69
    L73:
        throw new RuntimeException();
    L75:
        r4.A07(2);
        float r41 = 1.0f;
        if (r4.A0A() == false) goto L125;
        if (r4.A0A() == false) goto L86;
        int r42 = r4.A05(8);
        if (r42 != 255) goto L100;
        int r43 = r4.A05(16);
        int r44 = r4.A05(16);
        if (r43 == 0) goto L86;
        if (r44 == 0) goto L86;
        r41 = r43 / r44;
        goto L86
    L100:
        int r45 = A04.length;
        if (A02[0].length() != 10) goto L21;
        String[] r46 = A02;
        r46[5] = "VrwrQkrovn3BIPrSPLRSvXKFCoafmcqP";
        r46[7] = "cB7fmk1rWsnIXScFDOOUM5ZOk0ZefbMu";
        if (r42 >= r45) goto L106;
        r41 = A04[r42];
        goto L86
    L106:
        MV.A07(A0B(0, 11, 73), A0B(11, 35, 93) + r42);
    L86:
        if (r4.A0A() == false) goto L88;
        r4.A06();
    L88:
        boolean r47 = r4.A0A();
        if (A02[0].length() == 10) goto L97;
        String[] r48 = A02;
        r48[4] = "rtPi202";
        r48[6] = "lcI28";
        if (r47 == false) goto L115;
    L92:
        r4.A07(3);
        boolean r49 = r4.A0A();
        if (r4.A0A() == false) goto L115;
        if (A02[1].length() != 31) goto L21;
        String[] r50 = A02;
        r50[5] = "LnB6fkwUjXI7dPDlxvmHpOvZHsebsT9Y";
        r50[7] = "TusPJkxWxFRd0kWpiJOnbb3yvRlkAegK";
        int r51 = r4.A05(8);
        int r52 = r4.A05(8);
        r4.A07(8);
        r26 = ColorInfo.A00(r51);
        if (r49 == false) goto L113;
        r27 = 1;
    L110:
        String[] r53 = A02;
        if (r53[5].charAt(5) != r53[7].charAt(5)) goto L21;
        A02[1] = "5ILJHWeYyXiRjEYn5cUcn2IWPPgFoha";
        r28 = ColorInfo.A01(r52);
        goto L115
    L113:
        r27 = 2;
    L115:
        boolean r54 = r4.A0A();
        if (A02[0].length() != 10) goto L21;
        String[] r55 = A02;
        r55[3] = "JXsPp6XS0UzCq7ZXS1BDH5PGerry4Xks";
        r55[2] = "thUZOpFHa9unt3eLipFfeogqpmruewZm";
        if (r54 == false) goto L121;
        r4.A04();
        r4.A04();
    L121:
        r4.A06();
        if (r4.A0A() == false) goto L125;
        r21 = r21 * 2;
        goto L125
    L97:
        String[] r56 = A02;
        r56[5] = "XoGa7kkg8ZL7fIaofTp2HmuKTLCO5GZR";
        r56[7] = "9DXXgkmqB7gqLr9xUdq4la9PmAkqMPjB";
        if (r47 == false) goto L115;
    L125:
        return new ZB(r13, r14, r15, r16, r11, r18, r19, r20, r21, r41, r26, r27, r28);
    L64:
        throw new RuntimeException();
    L56:
        if (r4.A0A() == false) goto L58;
        A0D(r4);
    L50:
        r36 = r5;
        goto L45
    L47:
        A02[1] = "l0TNaHeoK1H9lZ2OGZAPyTQGjZxLtSd";
        if (r34 == false) goto L50;
        goto L50
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 26 out of bounds for length 26
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static ZD A0A(byte[] r23, int r24, int r25) {
        ZG r3 = new ZG(r23, r24, r25);
        int r12 = r3.A05(8);
        int r13 = r3.A05(8);
        int r14 = r3.A05(8);
        int r15 = r3.A04();
        int r4 = 1;
        boolean r20 = false;
        if (r12 != 100) goto L5;
    L28:
        r4 = r3.A04();
        if (A02[1].length() == 31) goto L47;
        if (r4 != 3) goto L32;
    L31:
        r20 = r3.A0A();
    L32:
        r3.A04();
        r3.A04();
        r3.A06();
        if (r3.A0A() == false) goto L53;
        if (r4 == 3) goto L46;
        int r5 = 8;
    L36:
        int r6 = 0;
    L37:
        if (r6 >= r5) goto L53;
        if (r3.A0A() == false) goto L44;
        if (r6 >= 6) goto L45;
        int r7 = 16;
    L43:
        A0F(r3, r7);
        goto L44
    L45:
        r7 = 64;
    L44:
        r6 = r6 + 1;
        goto L37
    L46:
        r5 = 12;
    L53:
        int r22 = r3.A04() + 4;
        int r10 = r3.A04();
        int r26 = 0;
        boolean r27 = false;
        int r8 = 1;
        if (r10 != 0) goto L95;
        r26 = r3.A04() + 4;
    L56:
        int r16 = r3.A04();
        r3.A06();
        int r9 = r3.A04() + 1;
        int r11 = r3.A04() + 1;
        boolean r21 = r3.A0A();
        int r17 = (2 - (r21 ? 1 : 0)) * r11;
        if (r21 == true) goto L59;
        r3.A06();
    L59:
        r3.A06();
        int r18 = r9 * 16;
        int r19 = r17 * 16;
        if (r3.A0A() == false) goto L65;
        int r110 = r3.A04();
        int r28 = r3.A04();
        int r29 = r3.A04();
        int r30 = r3.A04();
        if (r4 != 0) goto L87;
        int r31 = 1;
        int r32 = 2 - (r21 ? 1 : 0);
    L64:
        r18 = r18 - ((r110 + r28) * r31);
        r19 = r19 - ((r29 + r30) * r32);
        goto L65
    L87:
        if (r4 != 3) goto L94;
        r31 = 1;
    L89:
        if (r4 != 1) goto L91;
        r8 = 2;
    L91:
        r32 = (2 - (r21 ? 1 : 0)) * r8;
        String[] r33 = A02;
        if (r33[4].length() == r33[6].length()) goto L64;
        A02[1] = "7muiXN3iasoTgQlsvP8HAhyoOOk6yOK";
        goto L64
    L94:
        r31 = 2;
    L65:
        float r34 = 1.0f;
        if (r3.A0A() == false) goto L78;
        if (r3.A0A() == false) goto L78;
        int r35 = r3.A05(8);
        if (r35 != 255) goto L81;
        int r36 = r3.A05(16);
        int r37 = r3.A05(16);
        if (r36 == 0) goto L78;
        if (r37 == 0) goto L78;
        float r38 = r36;
        String[] r39 = A02;
        if (r39[5].charAt(5) == r39[7].charAt(5)) goto L79;
        r34 = r38 / r37;
        goto L78
    L79:
        A02[0] = "9omZ4lZjXN";
        r34 = r38 / r37;
        goto L78
    L81:
        if (r35 >= A04.length) goto L86;
        r34 = A04[r35];
        String[] r40 = A02;
        if (r40[3].charAt(26) == r40[2].charAt(26)) goto L85;
        A02[0] = "zZe1IV3qEb";
        goto L78
    L85:
        String[] r41 = A02;
        r41[3] = "tTjOIpMEgSsIaFewdnBsuMFb8erIieJV";
        r41[2] = "IiSoNyHEMRWko333z3d4JS2eN2rYMxak";
        goto L78
    L86:
        MV.A07(A0B(0, 11, 73), A0B(11, 35, 93) + r35);
    L78:
        return new ZD(r12, r13, r14, r15, r16, r18, r19, r34, r20, r21, r22, r10, r26, r27);
    L95:
        if (r10 != 1) goto L56;
        r27 = r3.A0A();
        r3.A03();
        r3.A03();
        long r42 = r3.A04();
        int r43 = 0;
    L98:
        if (r43 >= r42) goto L56;
        r3.A04();
        r43 = r43 + 1;
        goto L98
    L47:
        A02[0] = "hDziK3eEhR";
        if (r4 != 3) goto L32;
    L5:
        if (r12 == 110) goto L28;
        if (r12 == 122) goto L28;
        if (r12 == 244) goto L28;
        String[] r44 = A02;
        if (r44[5].charAt(5) != r44[7].charAt(5)) goto L13;
        A02[0] = "LXvopYEvbG";
        if (r12 == 44) goto L28;
        if (r12 == 83) goto L28;
        if (r12 == 86) goto L28;
        if (r12 == 118) goto L28;
        if (A02[0].length() == 10) goto L50;
        String[] r45 = A02;
        r45[4] = "PYzCvpa";
        r45[6] = "rBZkB";
        if (r12 == 128) goto L28;
    L27:
        if (r12 != 138) goto L53;
    L50:
        A02[1] = "KN0rusCOJ2J1ycrW6NAmGQu5n8nZjx6";
        if (r12 == 128) goto L28;
    L13:
        throw new RuntimeException();
    }

    public static String A0B(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) + NetError.ERR_SOCKS_CONNECTION_FAILED);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A0C() {
        A00 = new byte[]{15, 34, 45, 22, 47, 42, 53, 22, 53, 42, 45, 42, 67, 58, 77, 69, 58, 56, 73, 58, 57, -11, 54, 72, 69, 58, 56, 73, 52, 71, 54, 73, 62, 68, 52, 62, 57, 56, -11, 75, 54, 65, 74, 58, 15, -11, 98, 85, 80, 81, 91, 27, 77, 98, 79, 73, 60, 55, 56, 66, 2, 59, 56, 73, 54};
    }

    static {
        A02 = new String[]{"E8CajfwDhD", "EQtKN9SX4zpM2kSbONlt8LZVXteEKYQ", "2D5HKT57LN5Jolf1nNoffXshNRrbTf3F", "8leadM37EGflGTQHiOrXjBiISWrIioXY", "sxuJca5", "105kek2pY665JPRFla96Oyfq98SlzLnA", "k9Lj5", "T4fgDkmzG9EN0F0E9nL3rlTkDD8hN4iz"};
        A0C();
        A03 = new byte[]{0, 0, 0, 1};
        A04 = new float[]{1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};
        A05 = new Object();
        A01 = new int[10];
    }

    public static int A00(byte[] r3, int r4) {
        return (r3[r4 + 3] & 126) >> 1;
    }

    public static int A01(byte[] r3, int r4) {
        return r3[r4 + 3] & 31;
    }

    public static int A02(byte[] r8, int r9) {
        Object r7 = A05;
        monitor-enter(r7);
        int scratchEscapeCount = 0;
        int i3 = 0;
    L5:
        if (scratchEscapeCount >= r9) goto L12;
        scratchEscapeCount = A03(r8, scratchEscapeCount, r9);     // Catch: Throwable -> L18
        if (scratchEscapeCount >= r9) goto L5;
        if (A01.length > i3) goto L11;
        A01 = Arrays.copyOf(A01, A01.length * 2);     // Catch: Throwable -> L18
    L11:
        A01[i3] = scratchEscapeCount;     // Catch: Throwable -> L18
        scratchEscapeCount = scratchEscapeCount + 3;     // Catch: Throwable -> L18
        i3 = i3 + 1;     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    L12:
        int r10 = r9 - i3;     // Catch: Throwable -> L18
        int unescapedPosition = 0;
        int escapedPosition = 0;
        int unescapedLength = 0;
    L13:
        if (unescapedLength >= i3) goto L15;
        int scratchEscapeCount2 = A01[unescapedLength];     // Catch: Throwable -> L18
        int scratchEscapeCount3 = scratchEscapeCount2 - unescapedPosition;     // Catch: Throwable -> L18
        System.arraycopy(r8, unescapedPosition, r8, escapedPosition, scratchEscapeCount3);     // Catch: Throwable -> L18
        int escapedPosition2 = escapedPosition + scratchEscapeCount3;     // Catch: Throwable -> L18
        int position = escapedPosition2 + 1;     // Catch: Throwable -> L18
        r8[escapedPosition2] = 0;     // Catch: Throwable -> L18
        escapedPosition = position + 1;     // Catch: Throwable -> L18
        r8[position] = 0;     // Catch: Throwable -> L18
        unescapedPosition = unescapedPosition + (scratchEscapeCount3 + 3);     // Catch: Throwable -> L18
        unescapedLength = unescapedLength + 1;     // Catch: Throwable -> L18
        goto L13
    L15:
        System.arraycopy(r8, unescapedPosition, r8, escapedPosition, r10 - escapedPosition);     // Catch: Throwable -> L18
        monitor-exit(r7);     // Catch: Throwable -> L18
        return r10;
    }

    public static int A03(byte[] r3, int r4, int r5) {
    L2:
        int i3 = r5 - 2;
        if (r4 >= i3) goto L12;
        int i4 = r3[r4];
        if (i4 != 0) goto L11;
        int i5 = r4 + 1;
        if (r3[i5] != 0) goto L11;
        int i6 = r4 + 2;
        if (r3[i6] != 3) goto L11;
        return r4;
    L11:
        r4 = r4 + 1;
        goto L2
    L12:
        return r5;
    }

    public static int A04(byte[] r8, int r9, int r10, boolean[] r11) {
        int i3 = r10 - r9;
        boolean r7 = false;
        if (i3 < 0) goto L8;
        boolean r3 = true;
    L5:
        AbstractC1062Ln.A08(r3);
        if (i3 != 0) goto L10;
        return r10;
    L10:
        if (r11[0] == false) goto L13;
        A0H(r11);
        int length = r9 - 3;
        return length;
    L13:
        if (i3 > 1) goto L15;
    L20:
        String[] r4 = A02;
        String r5 = r4[5];
        String r6 = r4[7];
        int r12 = r5.charAt(5);
        int length2 = r6.charAt(5);
        if (r12 != length2) goto L23;
        String[] r13 = A02;
        r13[4] = "0sBcyUm";
        r13[6] = "ZIuDi";
        if (i3 > 2) goto L27;
    L34:
        int r14 = r10 - 1;
        int r15 = r9 + 2;
    L35:
        if (r15 >= r14) goto L48;
        int length3 = r8[r15];
        if ((length3 & 254) != 0) goto L38;
        int length4 = r15 - 2;
        if (r8[length4] != 0) goto L47;
        int length5 = r15 - 1;
        if (r8[length5] != 0) goto L47;
        int length6 = r8[r15];
        if (length6 != 1) goto L47;
        A0H(r11);
        int length7 = r15 - 2;
        return length7;
    L47:
        r15 = r15 - 2;
    L38:
        r15 = r15 + 3;
        goto L35
    L48:
        if (i3 <= 2) goto L85;
        int length8 = r10 - 3;
        if (r8[length8] != 0) goto L84;
        int r16 = r10 - 2;
        String[] r17 = A02;
        String r18 = r17[3];
        String r19 = r17[2];
        int r20 = r18.charAt(26);
        int length9 = r19.charAt(26);
        if (r20 == length9) goto L81;
        String[] r21 = A02;
        r21[3] = "glzWPxrnhUsXbDc0zUvrLDLb5wrz7IVT";
        r21[2] = "KPjma6K8lVOKnTyM4CCTudac85rc61m9";
        int length10 = r8[r16];
        if (length10 != 0) goto L84;
    L55:
        int length11 = r10 - 1;
        if (r8[length11] != 1) goto L84;
        boolean r22 = true;
    L58:
        r11[0] = r22;
        if (i3 <= 1) goto L72;
        int length12 = r10 - 2;
        if (r8[length12] != 0) goto L70;
        int length13 = r10 - 1;
        if (r8[length13] != 0) goto L70;
        boolean r23 = true;
    L65:
        r11[1] = r23;
        int length14 = r10 - 1;
        if (r8[length14] != 0) goto L68;
        r7 = true;
    L68:
        r11[2] = r7;
        return r10;
    L70:
        r23 = false;
        goto L65
    L72:
        if (r11[2] == false) goto L80;
        int length15 = r10 - 1;
        byte r24 = r8[length15];
        String[] r25 = A02;
        String r26 = r25[3];
        String r27 = r25[2];
        int r28 = r26.charAt(26);
        int length16 = r27.charAt(26);
        if (r28 != length16) goto L76;
        A02[1] = "sRXjx2TU9B82AuEZJa2zMEyETsqTWrp";
        if (r24 != 0) goto L80;
        r23 = true;
        goto L65
    L76:
        throw new RuntimeException();
    L80:
        r23 = false;
        goto L65
    L81:
        String[] r29 = A02;
        r29[4] = "8I4k0TA";
        r29[6] = "uzm09";
        int length17 = r8[r16];
        if (length17 == 0) goto L55;
    L84:
        r22 = false;
        goto L58
    L85:
        if (i3 != 2) goto L99;
        if (r11[2] == false) goto L97;
        int length18 = r10 - 2;
        byte r30 = r8[length18];
        String[] r31 = A02;
        String r32 = r31[4];
        String r33 = r31[6];
        int r34 = r32.length();
        int length19 = r33.length();
        if (r34 == length19) goto L95;
        A02[1] = "Kl6G5l6xPzefqTAV5gF7rPwtvyIYLCa";
        if (r30 != 0) goto L97;
    L92:
        int length20 = r10 - 1;
        if (r8[length20] != 1) goto L97;
        r22 = true;
        goto L58
    L95:
        if (r30 == 0) goto L92;
    L97:
        r22 = false;
        goto L58
    L99:
        if (r11[1] == false) goto L103;
        int length21 = r10 - 1;
        if (r8[length21] != 1) goto L103;
        r22 = true;
    L103:
        r22 = false;
        goto L58
    L27:
        if (r11[2] == false) goto L34;
        int length22 = r8[r9];
        if (length22 != 0) goto L34;
        int length23 = r9 + 1;
        if (r8[length23] != 1) goto L34;
        A0H(r11);
        int length24 = r9 - 1;
        return length24;
    L23:
        throw new RuntimeException();
    L15:
        if (r11[1] == false) goto L20;
        int length25 = r8[r9];
        if (length25 != 1) goto L20;
        A0H(r11);
        int length26 = r9 - 2;
        return length26;
    L8:
        r3 = false;
        goto L5
    }

    public static ZB A05(byte[] r3, int r4, int r5) {
        return A06(r3, r4 + 2, r5);
    }

    public static ZC A07(byte[] r3, int r4, int r5) {
        return A08(r3, r4 + 1, r5);
    }

    public static ZC A08(byte[] r3, int r4, int r5) {
        ZG data = new ZG(r3, r4, r5);
        int r6 = data.A04();
        int seqParameterSetId = data.A04();
        data.A06();
        return new ZC(r6, seqParameterSetId, data.A0A());
    }

    public static ZD A09(byte[] r3, int r4, int r5) {
        return A0A(r3, r4 + 1, r5);
    }

    public static void A0D(ZG r6) {
        int i3 = 0;
    L4:
        if (i3 >= 4) goto L22;
        int r3 = 0;
    L7:
        if (r3 >= 6) goto L21;
        int matrixId = 1;
        if (r6.A0A() == true) goto L15;
        r6.A04();
    L12:
        if (i3 != 3) goto L14;
        matrixId = 3;
    L14:
        r3 = r3 + matrixId;
        goto L7
    L15:
        int sizeId = i3 << 1;
        int r4 = Math.min(64, 1 << (sizeId + 4));
        if (i3 <= 1) goto L18;
        r6.A03();
    L18:
        int sizeId2 = 0;
    L19:
        if (sizeId2 >= r4) goto L12;
        r6.A03();
        sizeId2 = sizeId2 + 1;
        goto L19
    L21:
        i3 = i3 + 1;
        goto L4
    }

    public static void A0E(ZG r19) {
        int r12 = r19.A04();
        int r11 = -1;
        int r10 = -1;
        int[] r14 = new int[0];
        int[] r3 = new int[0];
        int r9 = 0;
    L3:
        if (r9 >= r12) goto L81;
        if (r9 != 0) goto L7;
    L78:
        int r4 = 0;
    L9:
        if (r4 == 0) goto L70;
        int r13 = r11 + r10;
        boolean r5 = r19.A0A();
        int r18 = (1 - ((r5 ? 1 : 0) * 2)) * (r19.A04() + 1);
        boolean[] r8 = new boolean[r13 + 1];
        int r6 = 0;
    L11:
        if (r6 > r13) goto L17;
        if (r19.A0A() == true) goto L16;
        r8[r6] = r19.A0A();
    L15:
        r6 = r6 + 1;
        goto L11
    L16:
        r8[r6] = true;
        goto L15
    L17:
        int r7 = 0;
        int[] r15 = new int[r13 + 1];
        int[] r16 = new int[r13 + 1];
        int r17 = r10 - 1;
    L18:
        if (r17 < 0) goto L27;
        int r20 = r3[r17];
        String[] r21 = A02;
        if (r21[4].length() == r21[6].length()) goto L58;
        String[] r22 = A02;
        r22[5] = "DutyhkR4O49q5QQKI7mBYY0SB3lPmNK5";
        r22[7] = "HFloFkMovTigp6SdvG9vRfUNWjHaIAAY";
        int r23 = r20 + r18;
        if (r23 >= 0) goto L26;
        if (r8[r11 + r17] == false) goto L26;
        r15[r7] = r23;
        r7 = r7 + 1;
    L26:
        r17 = r17 - 1;
    L58:
        throw new RuntimeException();
    L27:
        if (r18 < 0) goto L29;
    L31:
        int r24 = 0;
    L32:
        if (r24 >= r11) goto L39;
        int r25 = r14[r24] + r18;
        if (r25 >= 0) goto L38;
        if (r8[r24] == false) goto L38;
        r15[r7] = r25;
        r7 = r7 + 1;
    L38:
        r24 = r24 + 1;
        goto L32
    L39:
        int[] r26 = Arrays.copyOf(r15, r7);
        int r27 = 0;
        int r110 = r11 - 1;
    L40:
        if (r110 < 0) goto L52;
        int r111 = r14[r110] + r18;
        if (r111 <= 0) goto L48;
        boolean r112 = r8[r110];
        if (A02[1].length() == 31) goto L49;
        A02[0] = "1la1AZZVOB";
        if (r112 == false) goto L48;
    L47:
        r16[r27] = r111;
        r27 = r27 + 1;
        goto L48
    L49:
        String[] r28 = A02;
        r28[5] = "fCXtQkeRcHXWf8bPQ5fapKiqByyBFM1B";
        r28[7] = "ERs88kiUDkdD78xUtdeItbYfYIX4CSk3";
        if (r112 == true) goto L47;
    L48:
        r110 = r110 - 1;
        goto L40
    L52:
        if (r18 > 0) goto L54;
    L60:
        int r29 = 0;
    L61:
        if (r29 >= r10) goto L76;
        int r113 = r3[r29] + r18;
        if (r113 <= 0) goto L69;
        int r114 = r11 + r29;
        String[] r115 = A02;
        if (r115[4].length() == r115[6].length()) goto L80;
        String[] r116 = A02;
        r116[3] = "IKx9TOOB5vawzH28TLLZxdzgswrLs8dN";
        r116[2] = "pP27QjKD2K6wRUFegclyGqhjBRroYUAm";
        if (r8[r114] == false) goto L69;
        r16[r27] = r113;
        r27 = r27 + 1;
        goto L69
    L80:
        throw new RuntimeException();
    L69:
        r29 = r29 + 1;
        goto L61
    L76:
        r3 = Arrays.copyOf(r16, r27);
    L77:
        r11 = r7;
        r10 = r27;
        r14 = r26;
        r9 = r9 + 1;
        goto L3
    L54:
        if (r8[r13] == false) goto L60;
        int r117 = r27 + 1;
        r16[r27] = r18;
        if (A02[0].length() != 10) goto L58;
        A02[1] = "Empl1upPmwkgC7WYGxlnViFc70gKTMJ";
        r27 = r117;
        goto L60
    L29:
        if (r8[r13] == false) goto L31;
        r15[r7] = r18;
        r7 = r7 + 1;
        goto L31
    L70:
        r7 = r19.A04();
        r27 = r19.A04();
        r26 = new int[r7];
        int r30 = 0;
    L71:
        if (r30 >= r7) goto L73;
        r26[r30] = r19.A04() + 1;
        r19.A06();
        r30 = r30 + 1;
        goto L71
    L73:
        r3 = new int[r27];
        int r31 = 0;
    L74:
        if (r31 >= r27) goto L77;
        r3[r31] = r19.A04() + 1;
        r19.A06();
        r31 = r31 + 1;
        goto L74
    L7:
        if (r19.A0A() == false) goto L78;
        r4 = 1;
        goto L9
    }

    public static void A0F(ZG r6, int r7) {
        int r5 = 8;
        int deltaScale = 8;
        int r4 = 0;
    L3:
        if (r4 >= r7) goto L13;
        if (deltaScale == 0) goto L6;
        int lastScale = r6.A03();
        deltaScale = ((lastScale + r5) + 256) % 256;
    L6:
        if (deltaScale != 0) goto L12;
    L7:
        String[] r3 = A02;
        String r8 = r3[3];
        String r9 = r3[2];
        int nextScale = r8.charAt(26);
        int lastScale2 = r9.charAt(26);
        if (nextScale != lastScale2) goto L10;
        A02[0] = "oaBrsIgtIH";
        r4 = r4 + 1;
        goto L3
    L10:
        throw new RuntimeException();
    L12:
        r5 = deltaScale;
        goto L7
    }

    public static void A0G(ByteBuffer r6) {
        int r5 = r6.position();
        int r4 = 0;
        int value = 0;
    L3:
        int length = value + 1;
        if (length >= r5) goto L18;
        int length2 = r6.get(value);
        int offset = length2 & 255;
        if (r4 == 3) goto L8;
        if (offset != 0) goto L15;
        r4 = r4 + 1;
    L15:
        if (offset == 0) goto L17;
        r4 = 0;
    L17:
        value = value + 1;
        goto L3
    L8:
        if (offset != 1) goto L15;
        int length3 = value + 1;
        int consecutiveZeros = r6.get(length3) & 31;
        if (consecutiveZeros != 7) goto L15;
        ByteBuffer r3 = r6.duplicate();
        int length4 = value - 3;
        r3.position(length4);
        r3.limit(r5);
        r6.position(0);
        r6.put(r3);
        return;
    L18:
        r6.clear();
    }

    public static void A0H(boolean[] r3) {
        r3[0] = false;
        r3[1] = false;
        r3[2] = false;
    }

    public static boolean A0I(String r4, byte r5) {
        if (A0B(46, 9, 116).equals(r4) == false) goto L7;
        if ((r5 & 31) != 6) goto L7;
        return true;
    L7:
        if (A0B(55, 10, 91).equals(r4) == true) goto L9;
    L11:
        return false;
    L9:
        if (((r5 & 126) >> 1) != 39) goto L11;
        return true;
    }
}
