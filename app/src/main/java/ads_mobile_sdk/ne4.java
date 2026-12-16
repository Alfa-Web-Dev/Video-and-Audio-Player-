package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public abstract class ne4 {
    public static cf4 a(final long r3) {
        return cf4.a(new me4(r3));
    }

    public static void b(long r25, bf4 r27, boolean r28) {
        long[] r3 = {1820432110, 151129261, 1791351105, 1192924604, 1591531856, 3003098259L, 80869451, 1708403454, 615419962};
        long r4 = r3[0];
        long r6 = r3[1];
        long r8 = r3[2];
        long r10 = r3[3];
        long r12 = r3[4];
        long r14 = r3[5];
        long r5 = ((((((~r4) & r6) | r8) + ((r4 & r10) | r12)) - r14) + r3[6]) ^ (r3[7] % r3[8]);
        int r7 = g50.a(((~1934657902) & 1208950806) | 576233576, (1934657902 & 1208418838) | 82334464, -1625799499, 846667123) ^ (1080502308 % 172669440);
        if (r28 == false) goto L5;
        long r9 = (r25 + r25) ^ (r25 >> 63);
    L6:
        int r11 = 1;
    L7:
        long r13 = r9 & r5;
        r9 = r9 >>> 7;
        if (r9 != 0) goto L12;
        if (r11 < 0) goto L12;
        boolean r15 = false;
    L13:
        int r16 = (int) r13;
        if (r15 == false) goto L16;
        r16 = ((r16 | 128) << r7) >> r7;
    L16:
        int r17 = r27.f1132b;
        r27.f1131a.write((byte) r16);
        if (r15 == false) goto L18;
        r11 = r11 + 1;
        goto L7
    L18:
        return;
    L12:
        r15 = true;
        goto L13
    L5:
        r9 = r25;
        goto L6
    }
}
