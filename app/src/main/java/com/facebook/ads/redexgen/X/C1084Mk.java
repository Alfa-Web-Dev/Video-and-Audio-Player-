package com.facebook.ads.redexgen.X;

import com.inmobi.media.core.config.models.AdConfig;
import cz.msebera.android.httpclient.message.TokenParser;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Set;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Mk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1084Mk {
    public static byte[] A03;
    public static String[] A04;
    public static final Set<Charset> A05 = null;
    public static final char[] A06 = null;
    public static final char[] A07 = null;
    public byte[] A00;
    public int A01;
    public int A02;

    public static String A03(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A03, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 14);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A04() {
        A03 = new byte[]{-102, -65, -57, -78, -67, -70, -75, 113, -90, -91, -105, 126, -119, 113, -60, -74, -62, -58, -74, -65, -76, -74, 113, -76, -64, -65, -59, -70, -65, -58, -78, -59, -70, -64, -65, 113, -77, -54, -59, -74, -117, 113, -103, -66, -58, -79, -68, -71, -76, 112, -91, -92, -106, 125, -120, 112, -61, -75, -63, -59, -75, -66, -77, -75, 112, -74, -71, -62, -61, -60, 112, -78, -55, -60, -75, -118, 112, -78, -51, -50, 126, -64, -57, -46, 126, -52, -51, -46, 126, -40, -61, -48, -51, -104, 126, 114, -117, -112, -110, -115, -115, -116, -113, -111, -126, -127, 61, -128, -123, 126, -113, -112, -126, -111, 87, 61};
    }

    static {
        A04 = new String[]{"w79GyGrR0KXUdyFlczXBOTQInBnsQT1J", "2vAWxnWp80wcwxFT2Voy", "m6eGOomlOcNAqPaawDA549Nz30e9XDec", "VRJoFU", "A4uXGTqATj5dLaCvvqORM87O5fPLlpk", "nCDPpg", "eNTE3gMtXrndnAE4XZKbfreU0xB4XrZ", "2Y5RseltTvKkT1bBSOX1"};
        A04();
        A06 = new char[]{TokenParser.CR, '\n'};
        A07 = new char[]{'\n'};
        A05 = XC.A05(new Charset[]{AbstractC1334Wt.A01, AbstractC1334Wt.A05, AbstractC1334Wt.A02, AbstractC1334Wt.A03, AbstractC1334Wt.A04});
    }

    public C1084Mk() {
        this.A00 = N1.A07;
    }

    public C1084Mk(int r3) {
        this.A00 = new byte[r3];
        this.A01 = r3;
    }

    public C1084Mk(byte[] r3) {
        this.A00 = r3;
        this.A01 = r3.length;
    }

    public C1084Mk(byte[] r3, int r4) {
        this.A00 = r3;
        this.A01 = r4;
    }

    private char A00(Charset r6, char[] r7) {
        if (r6.equals(AbstractC1334Wt.A05) == true) goto L7;
        if (r6.equals(AbstractC1334Wt.A01) == true) goto L7;
    L14:
        if (r6.equals(AbstractC1334Wt.A02) == true) goto L18;
        if (r6.equals(AbstractC1334Wt.A03) == true) goto L18;
    L21:
        if (r6.equals(AbstractC1334Wt.A04) == true) goto L23;
    L26:
        return 0;
    L23:
        if (A07() < 2) goto L26;
        char r3 = C3B.A00(this.A00[this.A02 + 1], this.A00[this.A02]);
        int r4 = 2;
    L10:
        if (C3B.A04(r7, r3) == false) goto L25;
        this.A02 += r4;
        char character = C3B.A01(r3);
        return character;
    L25:
        return 0;
    L18:
        if (A07() < 2) goto L21;
        r3 = C3B.A00(this.A00[this.A02], this.A00[this.A02 + 1]);
        r4 = 2;
    L7:
        if (A07() < 1) goto L14;
        r3 = C3B.A01(AnonymousClass35.A00(this.A00[this.A02]));
        r4 = 1;
        goto L10
    }

    private int A01(Charset r7) {
        if (r7.equals(AbstractC1334Wt.A05) == false) goto L5;
    L6:
        int r5 = 1;
    L7:
        int r3 = this.A02;
    L8:
        int i3 = this.A01;
        if (r3 >= (i3 - (r5 - 1))) goto L45;
        if (r7.equals(AbstractC1334Wt.A05) == true) goto L15;
        if (r7.equals(AbstractC1334Wt.A01) == true) goto L15;
    L18:
        if (r7.equals(AbstractC1334Wt.A02) == true) goto L22;
        if (r7.equals(AbstractC1334Wt.A03) == true) goto L22;
    L31:
        if (r7.equals(AbstractC1334Wt.A04) == false) goto L37;
        if (this.A00[r3 + 1] != 0) goto L37;
        if (N1.A16(this.A00[r3]) == false) goto L37;
        return r3;
    L37:
        r3 = r3 + r5;
    L22:
        if (this.A00[r3] != 0) goto L31;
        byte r4 = this.A00[r3 + 1];
        String[] r6 = A04;
        String r8 = r6[6];
        String r9 = r6[4];
        int i4 = r8.length();
        if (i4 != r9.length()) goto L26;
        String[] r10 = A04;
        r10[3] = "dDv4NF";
        r10[5] = "aUmEKi";
        if (N1.A16(r4) == false) goto L31;
        return r3;
    L26:
        throw new RuntimeException();
    L15:
        if (N1.A16(this.A00[r3]) == false) goto L18;
        return r3;
    L45:
        int stride = this.A01;
        return stride;
    L5:
        if (r7.equals(AbstractC1334Wt.A01) == true) goto L6;
        if (r7.equals(AbstractC1334Wt.A02) == false) goto L41;
    L44:
        r5 = 2;
        goto L7
    L41:
        if (r7.equals(AbstractC1334Wt.A04) == true) goto L44;
        if (r7.equals(AbstractC1334Wt.A03) == true) goto L44;
        throw new IllegalArgumentException(A03(95, 21, 15) + r7);
    }

    private final String A02(char r5) {
        if (A07() != 0) goto L6;
        return null;
    L6:
        int r3 = this.A02;
    L7:
        int stringLimit = this.A01;
        if (r3 >= stringLimit) goto L12;
        int stringLimit2 = this.A00[r3];
        if (stringLimit2 == r5) goto L12;
        r3 = r3 + 1;
    L12:
        byte[] r4 = this.A00;
        int r6 = this.A02;
        int stringLimit3 = this.A02;
        String r7 = N1.A0r(r4, r6, r3 - stringLimit3);
        this.A02 = r3;
        int r8 = this.A02;
        int stringLimit4 = this.A01;
        if (r8 >= stringLimit4) goto L15;
        int stringLimit5 = this.A02;
        this.A02 = stringLimit5 + 1;
    L15:
        return r7;
    }

    private void A05(Charset r3) {
        if (A00(r3, A06) != '\r') goto L6;
        A00(r3, A07);
        return;
    }

    public final double A06() {
        return Double.longBitsToDouble(A0P());
    }

    public final int A07() {
        return this.A01 - this.A02;
    }

    public final int A08() {
        return this.A00.length;
    }

    public final int A09() {
        return this.A02;
    }

    public final int A0A() {
        return this.A01;
    }

    public final int A0B() {
        return this.A00[this.A02] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    public final int A0C() {
        byte[] r3 = this.A00;
        int r4 = this.A02;
        this.A02 = r4 + 1;
        int r5 = (r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24;
        byte[] r6 = this.A00;
        int r7 = this.A02;
        this.A02 = r7 + 1;
        int r8 = r5 | ((r6[r7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
        byte[] r9 = this.A00;
        int r10 = this.A02;
        this.A02 = r10 + 1;
        int r11 = r8 | ((r9[r10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
        byte[] r12 = this.A00;
        int r13 = this.A02;
        this.A02 = r13 + 1;
        return r11 | (r12[r13] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
    }

    public final int A0D() {
        byte[] r3 = this.A00;
        int r4 = this.A02;
        this.A02 = r4 + 1;
        int r5 = ((r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) >> 8;
        byte[] r6 = this.A00;
        int r7 = this.A02;
        this.A02 = r7 + 1;
        int r8 = r5 | ((r6[r7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
        byte[] r9 = this.A00;
        int r10 = this.A02;
        this.A02 = r10 + 1;
        return r8 | (r9[r10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
    }

    public final int A0E() {
        byte[] r3 = this.A00;
        int r4 = this.A02;
        this.A02 = r4 + 1;
        int r5 = r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        byte[] r6 = this.A00;
        int r7 = this.A02;
        this.A02 = r7 + 1;
        int r8 = r5 | ((r6[r7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
        byte[] r9 = this.A00;
        int r10 = this.A02;
        this.A02 = r10 + 1;
        int r11 = r8 | ((r9[r10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
        byte[] r12 = this.A00;
        int r13 = this.A02;
        this.A02 = r13 + 1;
        return r11 | ((r12[r13] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24);
    }

    public final int A0F() {
        int r4 = A0E();
        if (r4 < 0) goto L6;
        return r4;
    L6:
        throw new IllegalStateException(A03(77, 18, 80) + r4);
    }

    public final int A0G() {
        byte[] r3 = this.A00;
        int r4 = this.A02;
        this.A02 = r4 + 1;
        int r5 = r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        byte[] r6 = this.A00;
        int r7 = this.A02;
        this.A02 = r7 + 1;
        return r5 | ((r6[r7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
    }

    public final int A0H() {
        int b3 = A0I();
        int b4 = A0I();
        int b5 = A0I();
        int b6 = A0I();
        int b7 = (b3 << 21) | (b4 << 14);
        int b8 = b5 << 7;
        return (b7 | b8) | b6;
    }

    public final int A0I() {
        byte[] r3 = this.A00;
        int r4 = this.A02;
        this.A02 = r4 + 1;
        return r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    public final int A0J() {
        byte[] r3 = this.A00;
        int r4 = this.A02;
        this.A02 = r4 + 1;
        int r5 = (r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8;
        byte[] r6 = this.A00;
        int r7 = this.A02;
        this.A02 = r7 + 1;
        int r8 = r5 | (r6[r7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        int result = this.A02;
        this.A02 = result + 2;
        return r8;
    }

    public final int A0K() {
        byte[] r3 = this.A00;
        int r4 = this.A02;
        this.A02 = r4 + 1;
        int r5 = (r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16;
        byte[] r6 = this.A00;
        int r7 = this.A02;
        this.A02 = r7 + 1;
        int r8 = r5 | ((r6[r7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
        byte[] r9 = this.A00;
        int r10 = this.A02;
        this.A02 = r10 + 1;
        return r8 | (r9[r10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
    }

    public final int A0L() {
        int r4 = A0C();
        if (r4 < 0) goto L6;
        return r4;
    L6:
        throw new IllegalStateException(A03(77, 18, 80) + r4);
    }

    public final int A0M() {
        byte[] r3 = this.A00;
        int r4 = this.A02;
        this.A02 = r4 + 1;
        int r5 = (r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8;
        byte[] r6 = this.A00;
        int r7 = this.A02;
        this.A02 = r7 + 1;
        return r5 | (r6[r7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
    }

    public final long A0N() {
        byte[] r3 = this.A00;
        int r4 = this.A02;
        this.A02 = r4 + 1;
        long r5 = ((long) r3[r4]) & 255;
        byte[] r6 = this.A00;
        int r7 = this.A02;
        this.A02 = r7 + 1;
        long r8 = r5 | ((((long) r6[r7]) & 255) << 8);
        byte[] r9 = this.A00;
        int r10 = this.A02;
        this.A02 = r10 + 1;
        long r11 = r8 | ((((long) r9[r10]) & 255) << 16);
        byte[] r12 = this.A00;
        int r13 = this.A02;
        this.A02 = r13 + 1;
        long r14 = r11 | ((((long) r12[r13]) & 255) << 24);
        byte[] r15 = this.A00;
        int r16 = this.A02;
        this.A02 = r16 + 1;
        long r17 = r14 | ((((long) r15[r16]) & 255) << 32);
        byte[] r18 = this.A00;
        int r19 = this.A02;
        this.A02 = r19 + 1;
        long r20 = r17 | ((((long) r18[r19]) & 255) << 40);
        byte[] r21 = this.A00;
        int r22 = this.A02;
        this.A02 = r22 + 1;
        long r23 = r20 | ((((long) r21[r22]) & 255) << 48);
        byte[] r24 = this.A00;
        int r25 = this.A02;
        this.A02 = r25 + 1;
        return r23 | ((255 & ((long) r24[r25])) << 56);
    }

    public final long A0O() {
        byte[] r3 = this.A00;
        int r4 = this.A02;
        this.A02 = r4 + 1;
        long r5 = ((long) r3[r4]) & 255;
        byte[] r6 = this.A00;
        int r7 = this.A02;
        this.A02 = r7 + 1;
        long r8 = r5 | ((((long) r6[r7]) & 255) << 8);
        byte[] r9 = this.A00;
        int r10 = this.A02;
        this.A02 = r10 + 1;
        long r11 = r8 | ((((long) r9[r10]) & 255) << 16);
        byte[] r12 = this.A00;
        int r13 = this.A02;
        this.A02 = r13 + 1;
        return r11 | ((255 & ((long) r12[r13])) << 24);
    }

    public final long A0P() {
        byte[] r3 = this.A00;
        int r4 = this.A02;
        this.A02 = r4 + 1;
        long r5 = (((long) r3[r4]) & 255) << 56;
        byte[] r6 = this.A00;
        int r7 = this.A02;
        this.A02 = r7 + 1;
        long r8 = r5 | ((((long) r6[r7]) & 255) << 48);
        byte[] r9 = this.A00;
        int r10 = this.A02;
        this.A02 = r10 + 1;
        long r11 = r8 | ((((long) r9[r10]) & 255) << 40);
        byte[] r12 = this.A00;
        int r13 = this.A02;
        this.A02 = r13 + 1;
        long r14 = r11 | ((((long) r12[r13]) & 255) << 32);
        byte[] r15 = this.A00;
        int r16 = this.A02;
        this.A02 = r16 + 1;
        long r17 = r14 | ((((long) r15[r16]) & 255) << 24);
        byte[] r18 = this.A00;
        int r19 = this.A02;
        this.A02 = r19 + 1;
        long r20 = r17 | ((((long) r18[r19]) & 255) << 16);
        byte[] r21 = this.A00;
        int r22 = this.A02;
        this.A02 = r22 + 1;
        long r23 = r20 | ((((long) r21[r22]) & 255) << 8);
        byte[] r24 = this.A00;
        int r25 = this.A02;
        this.A02 = r25 + 1;
        return r23 | (255 & ((long) r24[r25]));
    }

    public final long A0Q() {
        byte[] r3 = this.A00;
        int r4 = this.A02;
        this.A02 = r4 + 1;
        long r5 = (((long) r3[r4]) & 255) << 24;
        byte[] r6 = this.A00;
        int r7 = this.A02;
        this.A02 = r7 + 1;
        long r8 = r5 | ((((long) r6[r7]) & 255) << 16);
        byte[] r9 = this.A00;
        int r10 = this.A02;
        this.A02 = r10 + 1;
        long r11 = r8 | ((((long) r9[r10]) & 255) << 8);
        byte[] r12 = this.A00;
        int r13 = this.A02;
        this.A02 = r13 + 1;
        return r11 | (255 & ((long) r12[r13]));
    }

    public final long A0R() {
        long r3 = A0P();
        if (r3 < 0) goto L6;
        return r3;
    L6:
        throw new IllegalStateException(A03(77, 18, 80) + r3);
    }

    public final long A0S() {
        int r7 = 0;
        byte[] r3 = this.A00;
        int length = this.A02;
        long value = r3[length];
        int r5 = 7;
    L4:
        if (r5 < 0) goto L9;
        int length2 = 1 << r5;
        if ((((long) length2) & value) == 0) goto L7;
        r5 = r5 - 1;
        goto L4
    L7:
        if (r5 >= 6) goto L16;
        int length3 = 1 << r5;
        value = value & ((long) (length3 - 1));
        r7 = 7 - r5;
        goto L9
    L16:
        if (r5 != 7) goto L9;
        r7 = 1;
    L9:
        if (r7 == 0) goto L24;
        int x2 = 1;
    L11:
        if (x2 >= r7) goto L21;
        byte[] r4 = this.A00;
        int length4 = this.A02;
        int r6 = r4[length4 + x2];
        int i3 = r6 & 192;
        if (i3 != 128) goto L20;
        int length5 = r6 & 63;
        value = (value << 6) | ((long) length5);
        x2 = x2 + 1;
        goto L11
    L20:
        throw new NumberFormatException(A03(0, 42, 67) + value);
    L21:
        int length6 = this.A02;
        this.A02 = length6 + r7;
        return value;
    L24:
        throw new NumberFormatException(A03(42, 35, 66) + value);
    }

    public final String A0T() {
        return A0Y(AbstractC1334Wt.A05);
    }

    public final String A0U() {
        return A02(0);
    }

    public final String A0V(int r4) {
        if (r4 == 0) goto L4;
        int r3 = r4;
        int stringLength = this.A02;
        int lastIndex = (stringLength + r4) - 1;
        int stringLength2 = this.A01;
        if (lastIndex >= stringLength2) goto L10;
        int stringLength3 = this.A00[lastIndex];
        if (stringLength3 != 0) goto L10;
        r3 = r3 - 1;
    L10:
        byte[] r5 = this.A00;
        int stringLength4 = this.A02;
        String r6 = N1.A0r(r5, stringLength4, r3);
        int stringLength5 = this.A02;
        this.A02 = stringLength5 + r4;
        return r6;
    L4:
        return A03(0, 0, 38);
    }

    public final String A0W(int r3) {
        return A0X(r3, AbstractC1334Wt.A05);
    }

    public final String A0X(int r4, Charset r5) {
        String r3 = new String(this.A00, this.A02, r4, r5);
        this.A02 += r4;
        return r3;
    }

    public final String A0Y(Charset r6) {
        AbstractC1062Ln.A09(A05.contains(r6), A03(95, 21, 15) + r6);
        if (A07() != 0) goto L7;
        return null;
    L7:
        if (r6.equals(AbstractC1334Wt.A01) == true) goto L9;
        A0Z();
    L9:
        int r3 = A01(r6);
        int lineLimit = this.A02;
        String r4 = A0X(r3 - lineLimit, r6);
        int r5 = this.A02;
        int lineLimit2 = this.A01;
        if (r5 != lineLimit2) goto L12;
        return r4;
    L12:
        A05(r6);
        return r4;
    }

    public final Charset A0Z() {
        if (A07() < 3) goto L13;
        if (this.A00[this.A02] != (-17)) goto L13;
        if (this.A00[this.A02 + 1] != (-69)) goto L13;
        if (this.A00[this.A02 + 2] != (-65)) goto L13;
        this.A02 += 3;
        return AbstractC1334Wt.A05;
    L13:
        if (A07() >= 2) goto L15;
        return null;
    L15:
        if (this.A00[this.A02] != (-2)) goto L21;
        if (this.A00[this.A02 + 1] != (-1)) goto L21;
        this.A02 += 2;
        return AbstractC1334Wt.A03;
    L21:
        if (this.A00[this.A02] == (-1)) goto L23;
        return null;
    L23:
        if (this.A00[this.A02 + 1] != (-2)) goto L29;
        this.A02 += 2;
        return AbstractC1334Wt.A04;
    L29:
        return null;
    }

    public final short A0a() {
        byte[] r3 = this.A00;
        int r4 = this.A02;
        this.A02 = r4 + 1;
        int r5 = r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        byte[] r6 = this.A00;
        int r7 = this.A02;
        this.A02 = r7 + 1;
        return (short) (r5 | ((r6[r7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8));
    }

    public final short A0b() {
        byte[] r3 = this.A00;
        int r4 = this.A02;
        this.A02 = r4 + 1;
        int r5 = (r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8;
        byte[] r6 = this.A00;
        int r7 = this.A02;
        this.A02 = r7 + 1;
        return (short) (r5 | (r6[r7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
    }

    public final void A0c(int r3) {
        if (r3 <= A08()) goto L6;
        this.A00 = Arrays.copyOf(this.A00, r3);
        return;
    }

    public final void A0d(int r3) {
        if (A08() >= r3) goto L7;
        byte[] r4 = new byte[r3];
    L5:
        A0j(r4, r3);
        return;
    L7:
        r4 = this.A00;
        goto L5
    }

    public final void A0e(int r5) {
        if (r5 < 0) goto L7;
        byte[] r3 = this.A00;
        String[] r4 = A04;
        String r6 = r4[7];
        String r7 = r4[1];
        if (r6.length() != r7.length()) goto L6;
        String[] r8 = A04;
        r8[0] = "vXPGM4oYuMhP8cn0sKMu98erHclfQUXK";
        r8[2] = "0htGrTtOmHJaUq6aJPI9T2s360ZxgZpc";
        if (r5 > r3.length) goto L7;
        boolean r9 = true;
    L11:
        AbstractC1062Ln.A07(r9);
        this.A01 = r5;
        return;
    L6:
        throw new RuntimeException();
    L7:
        r9 = false;
        goto L11
    }

    public final void A0f(int r4) {
        if (r4 >= 0) goto L4;
    L10:
        boolean r3 = false;
    L6:
        AbstractC1062Ln.A07(r3);
        String[] r5 = A04;
        String r6 = r5[0];
        String r7 = r5[2];
        if (r6.charAt(3) != r7.charAt(3)) goto L9;
        String[] r8 = A04;
        r8[0] = "XgOG9slgQTcdepqBCUxoFpnj4sip3HLE";
        r8[2] = "W3LGnL2r3Pk4TC9VMdmiPxsj9G2St223";
        this.A02 = r4;
        return;
    L9:
        throw new RuntimeException();
    L4:
        if (r4 > this.A01) goto L10;
        r3 = true;
        goto L6
    }

    public final void A0g(int r3) {
        A0f(this.A02 + r3);
    }

    public final void A0h(C1083Mj r3, int r4) {
        A0k(r3.A00, 0, r4);
        r3.A08(0);
    }

    public final void A0i(byte[] r3) {
        A0j(r3, r3.length);
    }

    public final void A0j(byte[] r3, int r4) {
        this.A00 = r3;
        this.A01 = r4;
        this.A02 = 0;
    }

    public final void A0k(byte[] r3, int r4, int r5) {
        System.arraycopy(this.A00, this.A02, r3, r4, r5);
        this.A02 += r5;
    }

    public final byte[] A0l() {
        return this.A00;
    }
}
