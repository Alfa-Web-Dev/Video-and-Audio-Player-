package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.os.SystemClock;
import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.hI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class C1863hI {
    public static byte[] A09;
    public static String[] A0A;
    public static final C1865hK A0B = null;
    public Long A00;
    public Long A01;
    public Long A02;
    public final long A03;
    public final Uri A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A09, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        if (A0A[7].length() != 28) goto L6;
        String[] r9 = A0A;
        r9[2] = "TQXDtly80rUsA02hcUwpDDdSkdKbTPoK";
        r9[0] = "bR9SSk2kBmzxFcVGXaHFi2ecRdbgPTHM";
        if (r7 >= r8) goto L11;
        r3[r7] = (byte) ((r3[r7] ^ r6) ^ 93);
        r7 = r7 + 1;
        goto L3
    L11:
        return new String(r3);
    L6:
        throw new RuntimeException();
    }

    public static void A01() {
        A09 = new byte[]{50, 37, 45, 47, 52, 37, 21, 50, 41, 96, 118, 96, 96, 122, 124, 125, 90, 119, 59, 61, 46, 44, 36, 38, 33, 40, 27, 32, 36, 42, 33};
    }

    static {
        A0A = new String[]{"MQiSzC6Vc7q5U8xVfAVqa0KE3PXkq1Wh", "llmWIRVeduP0Uk42S4dYP8WzOBxmVwFr", "wAThdUC71T4mS7MhZngpRLTCFSeH7cGe", "RuJVlhT3aXaWnsDtcE8vQj9gewAnNZmJ", "", "HCieBvZgHxLY0nOtfpdDewO3ogemX8ju", "x6utWgpyAiMlnuatLNj3m6zLwlweJpzD", "hst6eBYcAOneZgwaYJPPjmJvBTk4"};
        A01();
        A0B = new C1865hK(null);
    }

    public C1863hI(String r4, String r5, Uri r6, long r7) {
        C1g.A09(r4, A00(9, 9, 78));
        C1g.A09(r5, A00(18, 13, 18));
        C1g.A09(r6, A00(0, 9, 29));
        this.A07 = r4;
        this.A08 = r5;
        this.A04 = r6;
        this.A03 = r7;
        this.A06 = C1865hK.A04(A0B, this.A04);
        this.A05 = C1865hK.A03(A0B, this.A04);
    }

    public final long A02() {
        return this.A03;
    }

    public final Uri A03() {
        return this.A04;
    }

    public final Long A04() {
        Long r3 = this.A00;
        if (r3 == null) goto L6;
        long r4 = r3.longValue();
        long start = SystemClock.elapsedRealtime();
        return Long.valueOf(start - r4);
    L6:
        return null;
    }

    public final Long A05() {
        Long end = this.A02;
        Long start = this.A01;
        if (end == null) goto L7;
        if (start == null) goto L7;
        return Long.valueOf(start.longValue() - end.longValue());
    L7:
        return null;
    }

    public final String A06() {
        return this.A05;
    }

    public final String A07() {
        return this.A06;
    }

    public final String A08() {
        return this.A07;
    }

    public final String A09() {
        return this.A08;
    }

    public final void A0A() {
        this.A00 = Long.valueOf(SystemClock.elapsedRealtime());
    }

    public final void A0B() {
        this.A01 = Long.valueOf(SystemClock.elapsedRealtime());
    }

    public final void A0C() {
        this.A02 = Long.valueOf(SystemClock.elapsedRealtime());
    }
}
