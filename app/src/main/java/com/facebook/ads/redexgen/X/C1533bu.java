package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1533bu {
    public static byte[] A0B;
    public static String[] A0C;
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final int A08;
    public final int A09;
    public final int A0A;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0B, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 86);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A0B = new byte[]{4, 54, 31, 2, 29, 17, 4, 74, 67, 78, 75, 69, 76, 79, 71, 76, 86, 86, 91, 88, 80, 31, 18, 15, 25, 24, 15, 14, 9, 4, 17, 24, 56, 49, 48, 42, 45, 55, 36, 59, 44, 49, 36, 41, 44, 38, 95, 80, 92, 84, 123, 97, 96, 120, 125, 122, 113, 119, 123, 120, 123, 97, 102, 92, 94, 69, 65, 77, 94, 85, 79, 67, 64, 67, 89, 94, 52, 51, 53, 46, 44, 34, 40, 50, 51, 26, 1, 11, 10, 29, 3, 6, 1, 10};
    }

    static {
        A0C = new String[]{"bI1FkpMS8ttx5Qc2z7PNdYbYq1lskw3h", "emEZoHxrdf91xYO63rMPobMcQBLiEU8Z", "uwo9FflM3qvjW75MAdaO8QgjgIRMQo81", "hISMqAD33mCcON02hUOctCPVUh6WSNoh", "0Ehzq8AJjNf7V22kE1xcmNZ1dJe4b4WB", "zA", "6cqGC", "t7LNPWxkIbfOmswmdmFJSLFnQfGgICKG"};
        A02();
    }

    public C1533bu(int r3, int r4, int r5, int r6, int r7, int r8, int r9, int r10, int r11, int r12, int r13) {
        this.A06 = r3;
        this.A00 = r4;
        this.A08 = r5;
        this.A07 = r6;
        this.A03 = r7;
        this.A01 = r8;
        this.A04 = r9;
        this.A0A = r10;
        this.A09 = r11;
        this.A02 = r12;
        this.A05 = r13;
    }

    public static C1533bu A00(String r19) {
        int borderStyleIndex = -1;
        int r10 = -1;
        int r11 = -1;
        int i3 = -1;
        int r13 = -1;
        int r14 = -1;
        int r15 = -1;
        int r16 = -1;
        int r17 = -1;
        int r18 = -1;
        int nameIndex = A01(1, 7, 38).length();
        String[] r7 = TextUtils.split(r19.substring(nameIndex), A01(0, 1, Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE));
        int boldIndex = 0;
    L3:
        int nameIndex2 = r7.length;
        int fontSizeIndex = -1;
        if (boldIndex >= nameIndex2) goto L63;
        String r3 = AbstractC1335Wu.A01(r7[boldIndex].trim());
        int nameIndex3 = r3.hashCode();
        switch(nameIndex3) {
            case -1178781136: goto L61;
            case -1026963764: goto L52;
            case -192095652: goto L50;
            case -70925746: goto L47;
            case 3029637: goto L44;
            case 3373707: goto L41;
            case 366554320: goto L32;
            case 767321349: goto L30;
            case 1767875043: goto L27;
            case 1988365454: goto L19;
            default: goto L7;
        };
    L7:
        switch(fontSizeIndex) {
            case 0: goto L18;
            case 1: goto L17;
            case 2: goto L16;
            case 3: goto L15;
            case 4: goto L14;
            case 5: goto L13;
            case 6: goto L12;
            case 7: goto L11;
            case 8: goto L10;
            case 9: goto L9;
            default: goto L8;
        };
    L9:
        r18 = boldIndex;
        goto L8
    L10:
        r17 = boldIndex;
        goto L8
    L11:
        r16 = boldIndex;
        goto L8
    L12:
        r15 = boldIndex;
        goto L8
    L13:
        r14 = boldIndex;
        goto L8
    L14:
        r13 = boldIndex;
        goto L8
    L15:
        i3 = boldIndex;
        goto L8
    L16:
        r11 = boldIndex;
        goto L8
    L17:
        r10 = boldIndex;
        goto L8
    L18:
        borderStyleIndex = boldIndex;
    L8:
        boldIndex = boldIndex + 1;
        goto L3
    L19:
        int alignmentIndex = A0C[3].charAt(31);
        if (alignmentIndex != 104) goto L22;
        String[] r6 = A0C;
        r6[5] = "tC";
        r6[6] = "1bcTU";
        if (r3.equals(A01(50, 13, 66)) == false) goto L7;
        fontSizeIndex = 3;
        goto L7
    L22:
        throw new RuntimeException();
    L32:
        int italicIndex = A0C[3].charAt(31);
        if (italicIndex != 104) goto L35;
        A0C[3] = "EkGhkMjmSFkS4j3jZOxNQupkHX6n5Rwh";
        if (r3.equals(A01(32, 8, 8)) == false) goto L7;
    L36:
        fontSizeIndex = 4;
        goto L7
    L35:
        if (r3.equals(A01(32, 8, 8)) == false) goto L7;
    L52:
        String[] r8 = A0C;
        String r4 = r8[2];
        String r9 = r8[1];
        int nameIndex4 = r4.charAt(30);
        int alignmentIndex2 = r9.charAt(30);
        if (nameIndex4 == alignmentIndex2) goto L57;
        String[] r12 = A0C;
        r12[2] = "UGPaJMsfBG53J9268KtcwGECzwZjxg8w";
        r12[1] = "1lPDy8zKIP9GomZz9qYepHnSBHgBAw8d";
        if (r3.equals(A01(85, 4, 4)) == false) goto L7;
    L56:
        fontSizeIndex = 7;
        goto L7
    L57:
        A0C[3] = "l3P4qW1zUFY2e3aicCUSeDb316n9ukkh";
        if (r3.equals(A01(85, 9, 57)) == false) goto L7;
    L27:
        if (r3.equals(A01(8, 9, 116)) == false) goto L7;
        fontSizeIndex = 1;
        goto L7
    L30:
        if (r3.equals(A01(21, 11, 43)) == false) goto L7;
        fontSizeIndex = 9;
        goto L7
    L41:
        if (r3.equals(A01(46, 4, 103)) == false) goto L7;
        fontSizeIndex = 0;
        goto L7
    L44:
        if (r3.equals(A01(17, 4, 98)) == false) goto L7;
        fontSizeIndex = 5;
        goto L7
    L47:
        if (r3.equals(A01(63, 13, 122)) == false) goto L7;
        fontSizeIndex = 2;
        goto L7
    L50:
        if (r3.equals(A01(76, 9, 17)) == false) goto L7;
        fontSizeIndex = 8;
        goto L7
    L61:
        if (r3.equals(A01(40, 6, 19)) == false) goto L7;
        fontSizeIndex = 6;
        goto L7
    L63:
        if (borderStyleIndex == (-1)) goto L66;
        int nameIndex5 = r7.length;
        return new C1533bu(borderStyleIndex, r10, r11, i3, r13, r14, r15, r16, r17, r18, nameIndex5);
    L66:
        return null;
    }
}
