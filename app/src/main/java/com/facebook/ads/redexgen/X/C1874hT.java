package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.hT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class C1874hT {
    public static byte[] A03;
    public static String[] A04;
    public final long A00;
    public final String A01;
    public final String A02;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A03, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 104);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        byte[] r3 = {111, 99, 38, 49, 49, 44, 49, 7, 44, 46, 34, 42, 45, 126, 10, 6, 67, 84, 84, 73, 84, 107, 67, 85, 85, 71, 65, 67, 27, 35, 20, 20, 9, 20, 34, 7, 18, 7, 78, 3, 20, 20, 9, 20, 37, 9, 2, 3, 91, 125, 106, 106, 119, 106, 92, 119, 117, 121, 113, 118};
        if (A04[4].charAt(8) != '8') goto L5;
        A04[4] = "w68Je9lL8rd3QMplmT86bHMhMkli6MyM";
        A03 = r3;
        return;
    L5:
        throw new RuntimeException();
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L5;
        return true;
    L5:
        boolean r3 = r8 instanceof C1874hT;
        if (A04[0].charAt(1) != 'I') goto L8;
        A04[2] = "fDW3lnGYNYGrglToSW";
        if (r3 == true) goto L12;
        return false;
    L12:
        C1874hT r9 = (C1874hT) r8;
        if (this.A00 == r9.A00) goto L15;
        return false;
    L15:
        String r4 = this.A01;
        String r5 = r9.A01;
        if (A04[6].length() == 30) goto L8;
        A04[3] = "eQM4jqa9Wj869C7YQtuVWmHEyooIpi7F";
        if (C1g.A0C(r4, r5) == true) goto L21;
        return false;
    L21:
        if (C1g.A0C(this.A02, r9.A02) == true) goto L23;
        return false;
    L23:
        return true;
    L8:
        throw new RuntimeException();
    }

    public final int hashCode() {
        int r3 = ((C1x.A00(this.A00) * 31) + this.A01.hashCode()) * 31;
        if (this.A02 != null) goto L7;
        int r4 = 0;
    L6:
        return r3 + r4;
    L7:
        r4 = this.A02.hashCode();
        goto L6
    }

    public final String toString() {
        return A00(29, 20, 14) + this.A00 + A00(0, 14, 43) + this.A01 + A00(14, 15, 78) + this.A02 + ')';
    }

    static {
        A04 = new String[]{"cI8YZmQj72RYqWsUAvIEEjhxVICLAuw9", "e9nWxkqivpQViLhqbKAsvkaTTgCYzCdB", "aSR5fA70m7RQa74LrU", "LXYZzSzwiDdZicj1BWbev89Ac3Fngy4U", "orKh83XQ8XRV3b79a451TffZpZWnBNJ4", "l8fBO", "SxDYPjoNnF", "tAV0Nh0X6"};
        A01();
    }

    public C1874hT(long r4, String r6, String r7) {
        C1g.A09(r6, A00(49, 11, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE));
        this.A00 = r4;
        this.A01 = r6;
        this.A02 = r7;
    }

    public final long A02() {
        return this.A00;
    }

    public final String A03() {
        return this.A01;
    }

    public final String A04() {
        return this.A02;
    }
}
