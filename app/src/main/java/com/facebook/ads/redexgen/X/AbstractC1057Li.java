package com.facebook.ads.redexgen.X;

import android.text.Spannable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Li, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1057Li {
    public static String[] A00;

    static {
        A00 = new String[]{"9v5PgwX8x7Qx9bE4vELp3dd2e", "eDqIawLngFv", "jCm7OqsBCbeRG2KPHukv0AF4xgSZdXJY", "SJPEjl0yPs4", "ESLtlVS0s1MdJITZmQLKZzO3arnCnvs1", "9Mca8Yt6V", "5ZSLXscyc54IGIy5kBtw0sTkEH2UzAvY", "aSPS7VfGodPcehEijXGKAFMgQHvTYY4K"};
    }

    public static void A00(Spannable r5, Object r6, int r7, int r8, int r9) {
        Object[] r4 = r5.getSpans(r7, r8, r6.getClass());
        int r3 = r4.length;
        int r10 = 0;
    L3:
        if (r10 >= r3) goto L12;
        Object r11 = r4[r10];
        if (r5.getSpanStart(r11) != r7) goto L11;
        if (r5.getSpanEnd(r11) != r8) goto L11;
        if (r5.getSpanFlags(r11) != r9) goto L11;
        r5.removeSpan(r11);
    L11:
        r10 = r10 + 1;
        goto L3
    L12:
        r5.setSpan(r6, r7, r8, r9);
        if (A00[4].charAt(1) == 'N') goto L17;
        String[] r12 = A00;
        r12[6] = "eE6uXPxArHxNGnmvvCudDILKvdYSJKtq";
        r12[2] = "EDslWpdB1EO4GiKoaaN3CLWhJiVsosVy";
        return;
    L17:
        throw new RuntimeException();
    }
}
