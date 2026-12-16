package com.facebook.ads.redexgen.X;

import com.facebook.ads.androidx.media3.common.Metadata;
import com.facebook.ads.androidx.media3.extractor.metadata.flac.PictureFrame;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class Z5 {
    public static byte[] A0C;
    public static String[] A0D;
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final int A08;
    public final long A09;
    public final Z4 A0A;
    public final Metadata A0B;

    public static String A03(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A0C, r4, r4 + r5);
        int r7 = 0;
    L4:
        if (r7 >= r3.length) goto L11;
        byte r8 = r3[r7];
        String[] r9 = A0D;
        String r10 = r9[1];
        String r11 = r9[6];
        if (r10.charAt(20) == r11.charAt(20)) goto L9;
        String[] r12 = A0D;
        r12[1] = "uONHpfKwzoEVKSqDMMiXU8s3KSQETgs7";
        r12[6] = "gMGp9aisw42FPtkv1Vd8htjOfa6YfSyk";
        r3[r7] = (byte) ((r8 ^ r6) ^ 85);
        r7 = r7 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r3);
    }

    public static void A04() {
        A0C = new byte[]{107, 127, 110, 99, 101, 37, 108, 102, 107, 105};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 15 out of bounds for length 14
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final Z5 A0A(List<PictureFrame> r13) {
        Metadata r11 = A02(new Metadata(r13));
        return new Z5(this.A05, this.A03, this.A06, this.A04, this.A07, this.A02, this.A00, this.A09, this.A0A, r11);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 15 out of bounds for length 14
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final Z5 A0B(List<String> r13) {
        Metadata r11 = A02(ZW.A02(r13));
        return new Z5(this.A05, this.A03, this.A06, this.A04, this.A07, this.A02, this.A00, this.A09, this.A0A, r11);
    }

    static {
        A0D = new String[]{"l3F1jvmu1E6Abjs95vKWdPOgrIVyCHZF", "Aw0MydQON9WCkwJIXXnZk9FehzIatNTv", "XgcSYQFAy", "XL", "RY9tE", "li6blo2Iheg0MJgrpi05cufhQ6lbjqj0", "YVDaNSs8qtMqpo5g8uTPZ6UBLpvwqNrn", "cRv9K0xuAPjHO7NpNcUHWucgK9HWaRfF"};
        A04();
    }

    public Z5(int r3, int r4, int r5, int r6, int r7, int r8, int r9, long r10, Z4 r11, Metadata r12) {
        this.A05 = r3;
        this.A03 = r4;
        this.A06 = r5;
        this.A04 = r6;
        this.A07 = r7;
        this.A08 = A01(r7);
        this.A02 = r8;
        this.A00 = r9;
        this.A01 = A00(r9);
        this.A09 = r10;
        this.A0A = r11;
        this.A0B = r12;
    }

    public Z5(byte[] r4, int r5) {
        C1083Mj r3 = new C1083Mj(r4);
        r3.A08(r5 * 8);
        this.A05 = r3.A04(16);
        this.A03 = r3.A04(16);
        this.A06 = r3.A04(24);
        this.A04 = r3.A04(24);
        this.A07 = r3.A04(20);
        this.A08 = A01(this.A07);
        this.A02 = r3.A04(3) + 1;
        this.A00 = r3.A04(5) + 1;
        this.A01 = A00(this.A00);
        this.A09 = r3.A05(36);
        this.A0A = null;
        this.A0B = null;
    }

    public static int A00(int r3) {
        switch(r3) {
            case 8: goto L17;
            case 12: goto L15;
            case 16: goto L13;
            case 20: goto L11;
            case 24: goto L5;
            default: goto L3;
        };
    L3:
        return -1;
    L5:
        String[] r4 = A0D;
        String r5 = r4[4];
        String r6 = r4[3];
        if (r5.length() == r6.length()) goto L10;
        String[] r7 = A0D;
        r7[5] = "lcMhzVzuxDvQuAiHCiZQrWi81xojeGQ4";
        r7[0] = "lfzEs8BRcEtB5Ahq6hd9sjoS4iEOv5vj";
        return 6;
    L10:
        throw new RuntimeException();
    L11:
        return 5;
    L13:
        return 4;
    L15:
        return 2;
    L17:
        return 1;
    }

    public static int A01(int r3) {
        switch(r3) {
            case 8000: goto L32;
            case 16000: goto L27;
            case 22050: goto L25;
            case 24000: goto L23;
            case 32000: goto L21;
            case 44100: goto L19;
            case 48000: goto L17;
            case 88200: goto L15;
            case 96000: goto L13;
            case 176400: goto L11;
            case 192000: goto L9;
            default: goto L3;
        };
    L3:
        String[] r4 = A0D;
        String r5 = r4[1];
        String r6 = r4[6];
        if (r5.charAt(20) == r6.charAt(20)) goto L8;
        A0D[7] = "cDo9x4cjHBr8vkdx8pgHLaUNfvWvN6AY";
        return -1;
    L8:
        throw new RuntimeException();
    L9:
        return 3;
    L11:
        return 2;
    L13:
        return 11;
    L15:
        return 1;
    L17:
        return 10;
    L19:
        return 9;
    L21:
        return 8;
    L23:
        return 7;
    L25:
        return 6;
    L27:
        String[] r7 = A0D;
        String r8 = r7[1];
        String r9 = r7[6];
        if (r8.charAt(20) == r9.charAt(20)) goto L31;
        String[] r10 = A0D;
        r10[5] = "lSHFm8H8FIgV2vFKz0xxy9hp8Q14wqzN";
        r10[0] = "lWa5SzZxSs0AFKJ9FtOk0x1pkkEzbvHr";
        return 5;
    L31:
        return 5;
    L32:
        return 4;
    }

    private final Metadata A02(Metadata r3) {
        if (this.A0B != null) goto L6;
        return r3;
    L6:
        return this.A0B.A04(r3);
    }

    public final long A05() {
        if (this.A04 <= 0) goto L7;
        return ((((long) this.A04) + ((long) this.A06)) / 2) + 1;
    L7:
        if (this.A05 != this.A03) goto L12;
        int r3 = this.A05;
        String[] r4 = A0D;
        if (r4[5].charAt(0) != r4[0].charAt(0)) goto L11;
        String[] r5 = A0D;
        r5[5] = "lOKJ5eUqfL8WF3zIaknb90FklYPJY6L4";
        r5[0] = "lq5Jr09jayShp2rldgx5drpyiT5BTS93";
        if (r3 <= 0) goto L12;
        long r6 = this.A05;
    L16:
        long r7 = ((long) this.A02) * r6;
        long blockSizeSamples = this.A00;
        return ((r7 * blockSizeSamples) / 8) + 64;
    L11:
        throw new RuntimeException();
    L12:
        r6 = 4096;
        goto L16
    }

    public final long A06() {
        if (this.A09 != 0) goto L7;
        return -9223372036854775807L;
    L7:
        return (this.A09 * 1000000) / ((long) this.A07);
    }

    public final long A07(long r9) {
        long sampleNumber = N1.A0T((((long) this.A07) * r9) / 1000000, 0, this.A09 - 1);
        return sampleNumber;
    }

    public final C1278Uk A08(byte[] r7, Metadata r8) {
        r7[4] = -128;
        if (this.A04 <= 0) goto L7;
        int r5 = this.A04;
    L5:
        Metadata r4 = A02(r8);
        C1029Ke r3 = new C1029Ke().A11(A03(0, 10, 95)).A0h(r5);
        int maxInputSize = this.A02;
        C1029Ke r6 = r3.A0b(maxInputSize);
        int maxInputSize2 = this.A07;
        return r6.A0m(maxInputSize2).A12(Collections.singletonList(r7)).A0v(r4).A14();
    L7:
        r5 = -1;
        goto L5
    }

    public final Z5 A09(Z4 r13) {
        return new Z5(this.A05, this.A03, this.A06, this.A04, this.A07, this.A02, this.A00, this.A09, r13, this.A0B);
    }
}
