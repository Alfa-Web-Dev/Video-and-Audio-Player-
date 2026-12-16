package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class AV extends AbstractC1454ad {
    public static byte[] A00;
    public static String[] A01;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        String[] r9 = A01;
        String r10 = r9[5];
        String r11 = r9[4];
        if (r10.length() == r11.length()) goto L11;
        A01[3] = "ElNIZYilZdjip";
        if (r7 >= r8) goto L9;
        r3[r7] = (byte) ((r3[r7] ^ r6) ^ 68);
        r7 = r7 + 1;
        goto L3
    L9:
        return new String(r3);
    L11:
        throw new RuntimeException();
    }

    public static void A01() {
        A00 = new byte[]{93, 74, 94, 90, 74, 92, 91, 108, 64, 65, 73, 70, 72, 90, 93, 78, 91, 70, 64, 65};
    }

    static {
        A01 = new String[]{"x1upgZXDLUGlAyhy7DGGwHp2l8UXrMJ", "w4M8bIm9HpfoZCMUjb0ePrDqnQtDNqOe", "mEFtUYvTdrtqJkfNbQ3wWQOT4SGkCLD2", "EtX", "rtvu6ekil8Z3VXYvPqhT23y1", "6KzUNTPri9jzm843zU8Zqe2", "qRdKDSfccG8GpccBiRfNcqPjIPY", "bqOt9bcOhX2wBXwn8IPm6Zsnj1RjvZrX"};
        A01();
    }

    public AV(String r4, C1446aV r5, C1476az r6) {
        C1g.A09(r6, A00(0, 20, 107));
        super(r4, r5, r6);
        this.A01 = EnumC1455ae.A05;
    }
}
