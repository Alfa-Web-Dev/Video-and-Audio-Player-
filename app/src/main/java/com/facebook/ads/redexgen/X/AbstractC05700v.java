package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0v, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public abstract class AbstractC05700v extends AbstractC05831r {
    public static byte[] A00;
    public static String[] A01;

    public static String A08(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 95);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A0B() {
        A00 = new byte[]{40, 15, 5, 4, 25, 65, 14, 23, 4, 19, 7, 13, 14, 22, 65, 9, 0, 18, 65, 9, 0, 17, 17, 4, 15, 4, 5, 79, 4, 13, 4, 12, 4, 15, 21, 18};
    }

    static {
        A01 = new String[]{"nlw", "aAnj26nH2hjQGae9mvSI0", "J9vc", "wEHjWviIagA0RiZtsIcLVMEmrzBUulD9", "XMmicjZIesCyTiRThgSUJWEQzgXugrDN", "JyVC3ytnutRkm33", "2H2TswSbVhllomBezSDO7vtM0swUoJ9q", "irMlxMArUeq5dat6fat2aEp5W"};
        A0B();
    }

    public static final <T> List<T> A09() {
        C05680t r3 = C05680t.A02;
        String[] r4 = A01;
        String r5 = r4[2];
        String r6 = r4[5];
        if (r5.length() == r6.length()) goto L7;
        String[] r7 = A01;
        r7[7] = "T8jIe6Y7i5zGRCzfWEsmpCsqB";
        r7[1] = "YTX5P8jNZqeshwgqZ2btT";
        return r3;
    L7:
        throw new RuntimeException();
    }

    public static final <T> List<T> A0A(T... r3) {
        C1g.A09(r3, A08(28, 8, 62));
        if (r3.length <= 0) goto L7;
        return C0Z.A05(r3);
    L7:
        return A09();
    }

    public static final void A0C() {
        throw new ArithmeticException(A08(0, 28, 62));
    }
}
