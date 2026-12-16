package com.facebook.ads.redexgen.X;

import java.io.Serializable;
import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ny, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class C2268ny implements Serializable {
    public static byte[] A03 = null;
    public static final C2272o2 A04 = null;
    public static final long serialVersionUID = 7284619530127845624L;
    public final String A00;
    public final String A01;
    public final String A02;

    static {
        A01();
        A04 = new C2272o2(null);
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A03, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 101);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A03 = new byte[]{91, 87, 7, 5, 24, 19, 2, 20, 3, 34, 5, 27, 74, 98, 110, 58, 39, 58, 34, 43, 115, 69, 113, 96, 68, 111, 101, 66, 96, 115, 101, 81, 115, 110, 101, 116, 98, 117, 41, 104, 108, 96, 102, 100, 84, 115, 109, 60, 100, 96, 108, 106, 104, 88, 127, 97, 68, 89, 68, 92, 85};
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof C2268ny) == true) goto L8;
        return false;
    L8:
        C2268ny r6 = (C2268ny) r5;
        if (C1g.A0C(this.A00, r6.A00) == true) goto L12;
        return false;
    L12:
        if (C1g.A0C(this.A02, r6.A02) == true) goto L15;
        return false;
    L15:
        if (C1g.A0C(this.A01, r6.A01) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public final int hashCode() {
        int r3 = ((this.A00.hashCode() * 31) + this.A02.hashCode()) * 31;
        if (this.A01 != null) goto L7;
        int r4 = 0;
    L6:
        return r3 + r4;
    L7:
        r4 = this.A01.hashCode();
        goto L6
    }

    public final String toString() {
        return A00(21, 27, 100) + this.A00 + A00(13, 8, 43) + this.A02 + A00(0, 13, 18) + this.A01 + ')';
    }

    public C2268ny(String r4, String r5, String r6) {
        C1g.A09(r4, A00(48, 8, 104));
        C1g.A09(r5, A00(56, 5, 85));
        this.A00 = r4;
        this.A02 = r5;
        this.A01 = r6;
    }

    public final String A02() {
        return this.A00;
    }

    public final String A03() {
        return this.A01;
    }

    public final String A04() {
        return this.A02;
    }
}
