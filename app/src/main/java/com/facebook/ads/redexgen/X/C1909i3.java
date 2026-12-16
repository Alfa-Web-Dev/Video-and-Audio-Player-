package com.facebook.ads.redexgen.X;

import java.io.Serializable;
import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.i3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class C1909i3 implements Serializable {
    public static byte[] A04 = null;
    public static String[] A05 = null;
    public static final C1910i4 A06 = null;
    public static final long serialVersionUID = 2;
    public final long A00;
    public final String A01;
    public final String A02;
    public final String A03;

    public C1909i3(String r11, String r12, long r13) {
        C1g.A09(r11, A00(73, 8, 74));
        C1g.A09(r12, A00(81, 12, 45));
        String r7 = null;
        this(r11, r12, r13, r7, 8, null);
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A04, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 26);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A04 = new byte[]{106, 102, 54, 52, 41, 34, 51, 37, 50, 19, 52, 42, 123, 20, 24, 76, 87, 87, 84, 76, 81, 72, 108, 81, 85, 93, 74, 117, 75, 5, 47, 35, 119, 108, 108, 111, 119, 106, 115, 87, 106, 119, 111, 102, 62, 30, 57, 35, 50, 37, 54, 52, 35, 62, 33, 50, 7, 37, 56, 51, 34, 52, 35, 127, 62, 58, 54, 48, 50, 2, 37, 59, 106, 57, 61, 49, 55, 53, 5, 34, 60, 67, 88, 88, 91, 67, 94, 71, 99, 94, 67, 91, 82};
        String[] r3 = A05;
        String r4 = r3[7];
        String r5 = r3[5];
        if (r4.charAt(18) != r5.charAt(18)) goto L5;
        String[] r6 = A05;
        r6[2] = "K0m5MxnTKTUAwiFAlFUZuK";
        r6[0] = "HYH0I5i5aXEaKWUXD66YkxENfN0";
        return;
    L5:
        throw new RuntimeException();
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof C1909i3) == true) goto L8;
        return false;
    L8:
        C1909i3 r9 = (C1909i3) r8;
        if (C1g.A0C(this.A01, r9.A01) == true) goto L12;
        return false;
    L12:
        if (C1g.A0C(this.A03, r9.A03) == true) goto L15;
        return false;
    L15:
        if (this.A00 == r9.A00) goto L18;
        return false;
    L18:
        if (C1g.A0C(this.A02, r9.A02) == true) goto L20;
        return false;
    L20:
        return true;
    }

    public final int hashCode() {
        int r4 = ((((this.A01.hashCode() * 31) + this.A03.hashCode()) * 31) + C1x.A00(this.A00)) * 31;
        if (this.A02 != null) goto L7;
        int r3 = 0;
    L6:
        return r4 + r3;
    L7:
        String r5 = this.A02;
        if (A05[6].length() != 14) goto L10;
        A05[6] = "8SCmF2gjQzuVhL";
        r3 = r5.hashCode();
        goto L6
    L10:
        throw new RuntimeException();
    }

    public final String toString() {
        return A00(45, 28, 77) + this.A01 + A00(30, 15, 25) + this.A03 + A00(13, 17, 34) + this.A00 + A00(0, 13, 92) + this.A02 + ')';
    }

    static {
        A05 = new String[]{"MJqtdTpKXmbBhfeJ2tSpW9JlxFa", "Wxqun3AysgFRZnVRmgpx36UQGTRPwkGV", "QFXwLnXC9z9970ZDwGeMtu", "G6YZu3NsdJT2epbUi", "2LakwguvAwQRXrYbDz9Nif5DlxotLeVQ", "IMFo7D3Jtu6PmM7lzrKpfZhRVne3gRNH", "tS33mvydWdjoae", "2qnwEj6AHY71YO10VwKpqDe2W5UI0KMH"};
        A01();
        A06 = new C1910i4(null);
    }

    public C1909i3(String r4, String r5, long r6, String r8) {
        C1g.A09(r4, A00(73, 8, 74));
        C1g.A09(r5, A00(81, 12, 45));
        this.A01 = r4;
        this.A03 = r5;
        this.A00 = r6;
        this.A02 = r8;
    }

    public /* synthetic */ C1909i3(String r7, String r8, long r9, String r11, int r12, AbstractC05801h r13) {
        String r5 = r11;
        if ((r12 & 8) == 0) goto L5;
        r5 = null;
    L5:
        this(r7, r8, r9, r5);
    }

    public final String A02() {
        return this.A01;
    }

    public final String A03() {
        return this.A02;
    }
}
