package com.facebook.ads.redexgen.X;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.gv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1841gv {
    public static byte[] A04;
    public static String[] A05;
    public boolean A00;
    public boolean A01;
    public final BroadcastReceiver A02;
    public final IntentFilter A03;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A04, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 19);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A04 = new byte[]{109, 9, 8, 12, 9, 97, 39, 40, 45, 53, 36, 51, 124, 127, 72, 78, 72, 68, 91, 72, 95, 86, 66};
    }

    static {
        A05 = new String[]{"XC94AwcgSvjgVkKSrw6USa9yjPBs64Er", "sEOY3yVdzVjZYc5fCydQIWNRtoI3Ep8p", "tsp8L53mE941fUp", "tfJ", "WI5YCVlpnY9sS2vUV4hGrlGwgmIaf2Io", "oZjWXXS8g7ghKD4scwMqufEnh", "pMetx8l337qhdnOFVjsjKuwa37", "eWa41C8ZyjQQf2L"};
        A01();
    }

    public C1841gv(IntentFilter r3, BroadcastReceiver r4) {
        this.A03 = r3;
        this.A02 = r4;
    }

    public final String toString() {
        StringBuilder r4 = new StringBuilder(128);
        r4.append(A00(13, 9, 62));
        r4.append(this.A02);
        r4.append(A00(5, 8, 82));
        r4.append(this.A03);
        if (this.A01 == false) goto L5;
        r4.append(A00(0, 5, 94));
    L5:
        String r3 = A00(22, 1, 44);
        String[] r5 = A05;
        String r6 = r5[7];
        String r7 = r5[2];
        if (r6.length() != r7.length()) goto L8;
        A05[5] = "FUdb7WkfGlB";
        r4.append(r3);
        return r4.toString();
    L8:
        throw new RuntimeException();
    }
}
