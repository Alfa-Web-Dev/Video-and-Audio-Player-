package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Tz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1268Tz implements InterfaceC1018Jt {
    public static byte[] A05;
    public static String[] A06;
    public static final InterfaceC1017Js<C1268Tz> A07 = null;
    public static final String A08 = null;
    public static final String A09 = null;
    public int A00;
    public final int A01;
    public final int A02;
    public final String A03;
    public final C1278Uk[] A04;

    public static String A02(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A05, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 39);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A05() {
        A05 = new byte[]{76, 15, 3, 1, 14, 5, 2, 9, 8, 76, 5, 2, 76, 3, 2, 9, 76, 56, 30, 13, 15, 7, 43, 30, 3, 25, 28, 86, 76, 75, 79, 72, 64, 28, 26, 9, 11, 3, 72, 123, 124, 116, 40, 46, 61, 63, 55, 124, 108, 117, 124, 61, 50, 56, 124, 123, 54, 53, 24, 23, 23, 20, 3, 20, 31, 5, 81, 37, 3, 16, 18, 26, 54, 3, 30, 4, 1, 90, 87, 88, 81, 67, 87, 81, 83, 69, 44, 49, 50, 59, 126, 56, 50, 63, 57, 45, 114, 105, 99};
    }

    static {
        A06 = new String[]{"EQvdruYLxTDiWyNOhenvQ2afYrxJTL5D", "1CELPUEYQmweIKZYqHblcQN", "Qyt0hZyK6WAxXiYqPw90O1wELTqz9PzO", "wssYaw1PYjXDFvrNQBbao08KssjvD7ow", "5hwC4o8BhLjr3fFgxvSf1R", "rgl6ZuQUBOYIfxF6Chm90e8tVud3RCYy", "mHLEuJfGv4I7TWa81XzCpAmHz29imtfA", "jqNmgRKprS0bfipYRJ9soaMo1"};
        A05();
        A08 = N1.A0h(0);
        A09 = N1.A0h(1);
        A07 = new U0();
    }

    public C1268Tz(String r4, C1278Uk... r5) {
        if (r5.length <= 0) goto L10;
        boolean r3 = true;
    L5:
        AbstractC1062Ln.A07(r3);
        this.A03 = r4;
        this.A04 = r5;
        this.A01 = r5.length;
        int r6 = L8.A01(r5[0].A0W);
        if (r6 != (-1)) goto L8;
        r6 = L8.A01(r5[0].A0S);
    L8:
        this.A02 = r6;
        A04();
        return;
    L10:
        r3 = false;
        goto L5
    }

    public C1268Tz(C1278Uk... r4) {
        this(A02(0, 0, 19), r4);
    }

    public static int A00(int r3) {
        return r3 | 16384;
    }

    public static /* synthetic */ C1268Tz A01(Bundle r5) {
        ArrayList r4 = r5.getParcelableArrayList(A08);
        if (r4 != null) goto L7;
        List r6 = XC.A01();
    L5:
        String id = r5.getString(A09, A02(0, 0, 19));
        return new C1268Tz(id, (C1278Uk[]) r6.toArray(new C1278Uk[0]));
    L7:
        InterfaceC1017Js<C1278Uk> r3 = C1278Uk.A0b;
        if (A06[3].charAt(3) == 'n') goto L11;
        String[] r7 = A06;
        r7[4] = "kxVstqoe40upD9pEm8C8QW";
        r7[1] = "CnVQAruXPcMxLneosLS85Et";
        r6 = C1068Lt.A01(r3, r4);
        goto L5
    L11:
        throw new RuntimeException();
    }

    public static String A03(String r3) {
        if (r3 == null) goto L6;
        if (r3.equals(A02(96, 3, 32)) == true) goto L6;
        return r3;
    L6:
        return A02(0, 0, 19);
    }

    private void A04() {
        String r3 = A03(this.A04[0].A0V);
        int r4 = A00(this.A04[0].A0E);
        int r5 = 1;
    L4:
        if (r5 >= this.A04.length) goto L14;
        String language = this.A04[r5].A0V;
        if (r3.equals(A03(language)) == false) goto L7;
        if (r4 != A00(this.A04[r5].A0E)) goto L11;
        r5 = r5 + 1;
        goto L4
    L11:
        String r6 = Integer.toBinaryString(this.A04[0].A0E);
        String r7 = Integer.toBinaryString(this.A04[r5].A0E);
        String language2 = A02(86, 10, Sdk.SDKError.Reason.TPAT_ERROR_VALUE);
        A06(language2, r6, r7, r5);
        return;
    L7:
        String r8 = this.A04[0].A0V;
        String r9 = this.A04[r5].A0V;
        String language3 = A02(77, 9, 17);
        A06(language3, r8, r9, r5);
        return;
    }

    public static void A06(String r4, String r5, String r6, int r7) {
        MV.A08(A02(67, 10, 86), A02(0, 0, 19), new IllegalStateException(A02(57, 10, 86) + r4 + A02(0, 30, 75) + r5 + A02(39, 17, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) + r6 + A02(30, 9, 79) + r7 + A02(56, 1, 56)));
    }

    public final int A07(C1278Uk r3) {
        int r4 = 0;
    L3:
        int i3 = this.A04.length;
        if (r4 >= i3) goto L9;
        if (r3 == this.A04[r4]) goto L7;
        r4 = r4 + 1;
        goto L3
    L7:
        return r4;
    L9:
        return -1;
    }

    public final C1278Uk A08(int r3) {
        return this.A04[r3];
    }

    public final boolean equals(Object r6) {
        if (this != r6) goto L5;
        return true;
    L5:
        String[] r3 = A06;
        String r4 = r3[4];
        String r5 = r3[1];
        if (r4.length() == r5.length()) goto L19;
        A06[7] = "LY2ZyCGtHfQquYaBGbQVgLAG2";
        if (r6 != null) goto L10;
    L11:
        return false;
    L10:
        if (getClass() != r6.getClass()) goto L11;
        C1268Tz r7 = (C1268Tz) r6;
        if (this.A03.equals(r7.A03) == true) goto L15;
    L17:
        return false;
    L15:
        if (Arrays.equals(this.A04, r7.A04) == false) goto L17;
        return true;
    L19:
        throw new RuntimeException();
    }

    public final int hashCode() {
        if (this.A00 != 0) goto L5;
        int result = this.A03.hashCode();
        this.A00 = (((17 * 31) + result) * 31) + Arrays.hashCode(this.A04);
    L5:
        int result2 = this.A00;
        return result2;
    }
}
