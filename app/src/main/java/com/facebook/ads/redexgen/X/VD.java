package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class VD implements InterfaceC1018Jt {
    public static byte[] A06;
    public static String[] A07;
    public static final VD A08 = null;
    public static final InterfaceC1017Js<VD> A09 = null;
    public static final VE A0A = null;
    public static final String A0B = null;
    public static final String A0C = null;
    public static final String A0D = null;
    public static final String A0E = null;
    public final int A00;
    public final int A01;
    public final long A02;
    public final long A03;
    public final Object A04;

    @MetaExoPlayerCustomization
    public final VE[] A05;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static VD A00(Bundle r9) {
        ArrayList r3 = r9.getParcelableArrayList(A0B);
        if (r3 == null) goto L5;
        VE[] r4 = new VE[r3.size()];
        int r5 = 0;
    L11:
        if (r5 >= r3.size()) goto L8;
        r4[r5] = (VE) VE.A09.A7F((Bundle) r3.get(r5));
        r5 = r5 + 1;
    L8:
        return new VD(null, r4, r9.getLong(A0C, A08.A02), r9.getLong(A0D, A08.A03), r9.getInt(A0E, A08.A01));
    L5:
        if (A07[0].charAt(0) == 'f') goto L14;
        String[] r6 = A07;
        r6[6] = "1OzmeSlP6BqOkNqF8cfe";
        r6[2] = "edtIEcPh1e7OQKIZA6OS";
        r4 = new VE[0];
        goto L8
    L14:
        throw new RuntimeException();
    }

    public static /* synthetic */ VD A01(Bundle r3) {
        return A00(r3);
    }

    public static String A02(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A06, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 35);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A03() {
        byte[] r3 = {91, 87, 7, 11, 74, 79, 108, 89, 68, 94, 91, 88, 22, 112, 63, 51, 114, 119, 65, 118, 96, 102, 126, 118, 67, 124, 96, 122, 103, 122, 124, 125, 70, 96, 46, 47, 35, 98, 103, 112, 62, 88, 120, 116, 48, 33, 38, 53, 32, 61, 59, 58, 1, 39, 105, 99, 70, 114, 78, 67, 91, 64, 67, 65, 73, 113, 86, 67, 86, 71, 10, 67, 70, 81, 107, 70, 31, 42, 94, 77, 72, 4, 95, 88, 77, 88, 73, 17, 18, 23, 52, 1, 28, 6, 3, 91, 7, 26, 30, 22, 38, 0, 78};
        if (A07[3].length() == 28) goto L7;
        String[] r4 = A07;
        r4[7] = "WCBe9DfYXOta7i06m5sKGmKz5";
        r4[1] = "ANYHTlCnMY0MapU53hK6SabWz";
        A06 = r3;
        return;
    L7:
        throw new RuntimeException();
    }

    static {
        A07 = new String[]{"6Ud1VuyzUnjgDdiNV7i6lpGzx3BEjOWp", "9hJFXEEQtTOfipsJ994OHCP7z", "glfC1YVCZ7K2fBqzxmFZ", "HKpJycCh0O", "LmOFDF6M27xntRY1pVLjHhH9wx9Ekd3P", "V9CvvJCCEs2YATcCNoOkLbJs3kgtnBNP", "XqUE6WbMXHwTBtqkJ5k6", "UXb8icBX0OcH5TTwlIgiGJDfk"};
        A03();
        A08 = new VD(null, new VE[0], 0, -9223372036854775807L, 0);
        A0A = new VE(0).A06(0);
        A0B = N1.A0h(1);
        A0C = N1.A0h(2);
        A0D = N1.A0h(3);
        A0E = N1.A0h(4);
        A09 = new VK();
    }

    public VD(Object r3, VE[] r4, long r5, long r6, int r8) {
        this.A04 = r3;
        this.A02 = r5;
        this.A03 = r6;
        this.A00 = r4.length + r8;
        this.A05 = r4;
        this.A01 = r8;
    }

    private boolean A04(long r7, long r9, int r11) {
        if (r7 != Long.MIN_VALUE) goto L5;
        return false;
    L5:
        long r3 = A07(r11).A03;
        if (r3 != Long.MIN_VALUE) goto L14;
        if (r9 != (-9223372036854775807L)) goto L10;
    L11:
        return true;
    L10:
        if (r7 < r9) goto L11;
        return false;
    L14:
        if (r7 >= r3) goto L18;
        return true;
    L18:
        return false;
    }

    public final int A05(long r9, long r11) {
        if (r9 != Long.MIN_VALUE) goto L5;
    L10:
        return -1;
    L5:
        if (r11 != (-9223372036854775807L)) goto L7;
    L11:
        int index = this.A01;
    L13:
        if (index >= this.A00) goto L26;
        long r3 = A07(index).A03;
        String[] r4 = A07;
        String r5 = r4[6];
        String r6 = r4[2];
        if (r5.length() != r6.length()) goto L17;
        A07[0] = "kEqwYtHlSYqRlscCd7R4BHJGo1Em482f";
        if (r3 == Long.MIN_VALUE) goto L23;
        if (A07(index).A03 > r9) goto L23;
    L24:
        index = index + 1;
    L23:
        if (A07(index).A08() == true) goto L26;
    L17:
        throw new RuntimeException();
    L26:
        if (index < this.A00) goto L28;
        return -1;
    L28:
        return index;
    L7:
        if (A07[0].charAt(0) == 'f') goto L17;
        String[] r7 = A07;
        r7[7] = "HtnVVv8VMIxxrGWLqYfc3dQ1J";
        r7[1] = "tcXY8v7p9roLt8QU5LCd06C9X";
        if (r9 < r11) goto L11;
        goto L10
    }

    public final int A06(long r7, long r9) {
        int r5 = this.A00 - 1;
    L3:
        if (r5 < 0) goto L7;
        if (A04(r7, r9, r5) == false) goto L7;
        r5 = r5 - 1;
    L7:
        if (r5 >= 0) goto L9;
    L11:
        return -1;
    L9:
        if (A07(r5).A07() == false) goto L11;
        return r5;
    }

    public final VE A07(int r3) {
        if (r3 >= this.A01) goto L7;
        return A0A;
    L7:
        return this.A05[r3 - this.A01];
    }

    public final boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L9:
        return false;
    L8:
        if (getClass() != r7.getClass()) goto L9;
        VD r8 = (VD) r7;
        if (N1.A1E(this.A04, r8.A04) == true) goto L13;
    L22:
        return false;
    L13:
        if (this.A00 != r8.A00) goto L22;
        if (this.A02 != r8.A02) goto L22;
        if (this.A03 != r8.A03) goto L22;
        int r4 = this.A01;
        int r3 = r8.A01;
        String[] r5 = A07;
        String r6 = r5[7];
        String r9 = r5[1];
        if (r6.length() != r9.length()) goto L21;
        A07[5] = "nYyqWKHuIAowbR1YJwK2ED5yiUrrVBRP";
        if (r4 != r3) goto L22;
        if (Arrays.equals(this.A05, r8.A05) == false) goto L22;
        return true;
    L21:
        throw new RuntimeException();
    }

    public final int hashCode() {
        int result = this.A00;
        int r3 = result * 31;
        if (this.A04 != null) goto L7;
        int result2 = 0;
    L5:
        int r4 = (((r3 + result2) * 31) + ((int) this.A02)) * 31;
        int result3 = (int) this.A03;
        int result4 = (r4 + result3) * 31;
        int result5 = (result4 + this.A01) * 31;
        int result6 = Arrays.hashCode(this.A05);
        return result5 + result6;
    L7:
        result2 = this.A04.hashCode();
        goto L5
    }

    public final String toString() {
        StringBuilder r7 = new StringBuilder();
        r7.append(A02(55, 22, 1));
        r7.append(this.A04);
        r7.append(A02(14, 21, 48));
        r7.append(this.A02);
        r7.append(A02(2, 12, 8));
        int r6 = 0;
    L3:
        int r3 = this.A05.length;
        String r5 = A02(77, 2, 84);
        if (r6 >= r3) goto L37;
        r7.append(A02(88, 15, 80));
        r7.append(this.A05[r6].A03);
        r7.append(A02(35, 7, 32));
        int r4 = 0;
    L6:
        int r8 = this.A05[r6].A05.length;
        String r9 = A02(0, 2, 84);
        if (r4 >= r8) goto L31;
        r7.append(A02(79, 9, 15));
        switch(this.A05[r6].A05[r4]) {
            case 0: goto L30;
            case 1: goto L29;
            case 2: goto L24;
            case 3: goto L23;
            case 4: goto L22;
            default: goto L10;
        };
    L10:
        int i3 = A07[0].charAt(0);
        if (i3 == 102) goto L36;
        A07[4] = "Y60i2Vy8K7SZfBTw4ATSmFSVCSjjRtWc";
        r7.append('?');
    L13:
        r7.append(A02(42, 13, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE));
        r7.append(this.A05[r6].A06[r4]);
        r7.append(')');
        int[] r10 = this.A05[r6].A05;
        int i4 = A07[5].charAt(31);
        if (i4 == 80) goto L19;
        String[] r11 = A07;
        r11[7] = "lifc4DaghXKe7Lua9ljN4XlBA";
        r11[1] = "gE7Tqck1G9H1PGKjAp4K8vzzD";
        if (r4 >= (r10.length - 1)) goto L18;
    L17:
        r7.append(r9);
    L18:
        r4 = r4 + 1;
        goto L6
    L19:
        A07[4] = "cXtXRGjzS771Vsg1Zlp0qth2OmNX404L";
        if (r4 >= (r10.length - 1)) goto L18;
    L36:
        throw new RuntimeException();
    L22:
        r7.append('!');
        goto L13
    L23:
        r7.append('P');
        goto L13
    L24:
        String[] r12 = A07;
        String r13 = r12[6];
        String r14 = r12[2];
        int i5 = r13.length();
        if (i5 != r14.length()) goto L27;
        String[] r15 = A07;
        r15[6] = "YkoHsINGsaYatpci0fRU";
        r15[2] = "D6p1JTaVQqgJABrIcfWQ";
        r7.append('S');
        goto L13
    L27:
        throw new RuntimeException();
    L29:
        r7.append('R');
        goto L13
    L30:
        r7.append('_');
        goto L13
    L31:
        r7.append(r5);
        if (r6 >= (this.A05.length - 1)) goto L34;
        r7.append(r9);
    L34:
        r6 = r6 + 1;
        goto L3
    L37:
        r7.append(r5);
        return r7.toString();
    }
}
