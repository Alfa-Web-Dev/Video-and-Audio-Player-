package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import org.chromium.net.NetError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Mo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1088Mo {
    public static byte[] A02;
    public static String[] A03;
    public static final C1088Mo A04 = null;
    public static final C1088Mo A05 = null;
    public final int A00;
    public final int A01;

    public static String A00(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A02, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        byte r3 = (byte) ((r7[r8] - r6) + NetError.ERR_HOST_RESOLVER_QUEUE_TOO_LARGE);
        String[] r9 = A03;
        String r10 = r9[3];
        String r11 = r9[1];
        if (r10.length() != r11.length()) goto L8;
        String[] r12 = A03;
        r12[0] = "oSPz2SV9";
        r12[4] = "gJyS5YCv";
        r7[r8] = r3;
        r8 = r8 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A01() {
        A02 = new byte[]{68};
    }

    static {
        A03 = new String[]{"vCHHF0VL", "3jhs7ZLAQaLiOcR1w0QDar83", "CFqGzNx98Uzl52VNq0gNyh5DtRfYAist", "PtncAqgLSvtq7typvCVbKSCp", "yQCgbFJV", "Aja6BrCLjMvqZZjZ", "3yHK", "eWIZfSfIhRE6guNZuM"};
        A01();
        A04 = new C1088Mo(-1, -1);
        A05 = new C1088Mo(0, 0);
    }

    public C1088Mo(int r3, int r4) {
        if (r3 == (-1)) goto L5;
        if (r3 >= 0) goto L5;
    L10:
        boolean r5 = false;
    L8:
        AbstractC1062Ln.A07(r5);
        this.A01 = r3;
        this.A00 = r4;
        return;
    L5:
        if (r4 == (-1)) goto L7;
        if (r4 < 0) goto L10;
    L7:
        r5 = true;
        goto L8
    }

    public final int A02() {
        return this.A00;
    }

    public final int A03() {
        return this.A01;
    }

    public final boolean equals(Object r4) {
        if (r4 != null) goto L6;
        return false;
    L6:
        if (this != r4) goto L9;
        return true;
    L9:
        if ((r4 instanceof C1088Mo) == false) goto L16;
        C1088Mo r5 = (C1088Mo) r4;
        if (this.A01 == r5.A01) goto L13;
        return false;
    L13:
        if (this.A00 != r5.A00) goto L18;
        return true;
    L18:
        return false;
    L16:
        return false;
    }

    public final int hashCode() {
        return this.A00 ^ ((this.A01 << 16) | (this.A01 >>> 16));
    }

    public final String toString() {
        return this.A01 + A00(0, 1, 85) + this.A00;
    }
}
