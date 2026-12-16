package com.facebook.ads.redexgen.X;

import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Qi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1174Qi extends Exception {
    public static byte[] A03;
    public static String[] A04;
    public final int A00;
    public final C1278Uk A01;
    public final boolean A02;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A03, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 72);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        String[] r3 = A04;
        String r4 = r3[3];
        String r5 = r3[5];
        if (r4.length() != r5.length()) goto L5;
        String[] r6 = A04;
        r6[3] = "3UEaw10qnAN9Bb8Jv8f6U7418FGY";
        r6[5] = "ELjH8boEPtaACOqG42UrIzDs5Hyo";
        A03 = new byte[]{1, 68, 76, 22, 1, 7, 11, 18, 1, 22, 5, 6, 8, 1, 77, 66, 71, 75, 5, 30, 6, 36, 13, 42, 30, 15, 2, 4, 63, 25, 10, 8, 0, 42, 7, 7, 4, 8, 10, 31, 14, 15, 86, 34, 46, 7, 51, 34, 47, 41, 18, 52, 39, 37, 45, 102, 47, 40, 47, 50, 102, 32, 39, 47, 42, 35, 34, 102, 80, 124, 125, 117, 122, 116, 59};
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A04 = new String[]{"vRe6fiZS0RxUfa", "Y9NyCcaPiLfSx202ix56", "5dgi3FY0pKi5WUVAp8toYu7LChGwTIVw", "tFDx84bJTnph9pp1FpFKHXG1ZsUu", "WBJpB195bhVerm", "6VtKlL6FVQrBQ7og9ReYilr1LHRL", "tJVQdfGQc04A9hPPtjK4zuv1vKfhvDKu", "orkzauAEDb4FhdM36SjggODARdIqIiTX"};
        A01();
    }

    @MetaExoPlayerCustomization
    public C1174Qi(int r6, int r7, int r8, int r9, C1278Uk r10, boolean r11, Exception r12, int r13) {
        StringBuilder r4 = new StringBuilder().append(A00(45, 23, 14)).append(r6);
        String r3 = A00(0, 1, 105);
        StringBuilder r5 = r4.append(r3).append(A00(68, 7, 91)).append(r7);
        String r14 = A00(43, 2, 70);
        StringBuilder r15 = r5.append(r14).append(r8).append(r14).append(r9).append(A00(15, 28, 35)).append(r13).append(r3).append(r10);
        if (r11 == false) goto L7;
        String r16 = A00(1, 14, 44);
    L5:
        super(r15.append(r16).toString(), r12);
        this.A00 = r6;
        this.A02 = r11;
        this.A01 = r10;
        return;
    L7:
        r16 = A00(0, 0, 60);
        goto L5
    }
}
