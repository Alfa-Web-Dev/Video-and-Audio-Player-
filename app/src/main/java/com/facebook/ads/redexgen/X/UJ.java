package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.os.Handler;
import com.facebook.ads.androidx.media3.exoplayer.scheduler.Requirements;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class UJ {
    public static byte[] A07;
    public static String[] A08;
    public int A00;
    public UE A01;
    public UI A02;
    public final Context A03;
    public final Handler A04;
    public final Requirements A05;
    public final UF A06;

    public static String A02(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A07, r4, r4 + r5);
        int r7 = 0;
    L4:
        if (r7 >= r3.length) goto L11;
        byte r8 = r3[r7];
        String[] r9 = A08;
        String r10 = r9[2];
        String r11 = r9[5];
        if (r10.charAt(17) != r11.charAt(17)) goto L8;
        A08[4] = "eKo9tx8SVU8zDpoYsQfJKvvllyV45r";
        r3[r7] = (byte) ((r8 ^ r6) ^ 75);
        r7 = r7 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L11:
        return new String(r3);
    }

    public static void A06() {
        A07 = new byte[]{74, 69, 79, 89, 68, 66, 79, 5, 66, 69, 95, 78, 69, 95, 5, 74, 72, 95, 66, 68, 69, 5, 106, 104, 127, 98, 100, 101, 116, 123, 100, 124, 110, 121, 116, 104, 100, 101, 101, 110, 104, 127, 110, 111, 44, 35, 41, 63, 34, 36, 41, 99, 36, 35, 57, 40, 35, 57, 99, 44, 46, 57, 36, 34, 35, 99, 12, 14, 25, 4, 2, 3, 18, 29, 2, 26, 8, 31, 18, 9, 4, 30, 14, 2, 3, 3, 8, 14, 25, 8, 9, 73, 70, 76, 90, 71, 65, 76, 6, 65, 70, 92, 77, 70, 92, 6, 73, 75, 92, 65, 71, 70, 6, 108, 109, 126, 97, 107, 109, 119, 123, 124, 103, 122, 105, 111, 109, 119, 100, 103, 127, 56, 55, 61, 43, 54, 48, 61, 119, 48, 55, 45, 60, 55, 45, 119, 56, 58, 45, 48, 54, 55, 119, 29, 28, 15, 16, 26, 28, 6, 10, 13, 22, 11, 24, 30, 28, 6, 22, 18, 21, 26, 16, 6, 27, 29, 16, 90, 29, 26, 0, 17, 26, 0, 90, 21, 23, 0, 29, 27, 26, 90, 39, 55, 38, 49, 49, 58, 43, 59, 50, 50, 63, 48, 58, 44, 49, 55, 58, 112, 55, 48, 42, 59, 48, 42, 112, 63, 61, 42, 55, 49, 48, 112, 13, 29, 12, 27, 27, 16, 1, 17, 16, 127, 112, 122, 108, 113, 119, 122, 48, 112, 123, 106, 48, 125, 113, 112, 112, 48, 93, 81, 80, 80, 91, 93, 74, 87, 72, 87, 74, 71, 65, 93, 86, 95, 80, 89, 91, 11, 4, 14, 24, 5, 3, 14, 68, 5, 25, 68, 11, 9, 30, 3, 5, 4, 68, 46, 47, 60, 35, 41, 47, 53, 35, 46, 38, 47, 53, 39, 37, 46, 47, 53, 41, 34, 43, 36, 45, 47, 46, 117, 121, 120, 120, 115, 117, 98, 127, 96, 127, 98, 111};
    }

    static {
        A08 = new String[]{"H25WLHBrrvP7l88I9x10Qp4nHRvRA6nw", "lqsvNd", "Zn3q39Cc4F7qtIfbUACQjkSAS1vYQsjk", "bsTqqOin3D0IAsjvKEBwwy2G", "3cBrjZurdiMpwDV31", "do8IuHsOsvhcOw91jAoqijjrWk6yEpTZ", "tIMcVhCDoOTcDgd22TvbQaRVyir", "rHQworN4IdV2Rjc4FWQK4f9KpEk8ttEK"};
        A06();
    }

    public UJ(Context r3, UF r4, Requirements r5) {
        this.A03 = r3.getApplicationContext();
        this.A06 = r4;
        this.A05 = r5;
        this.A04 = N1.A0Z();
    }

    public static /* synthetic */ Handler A00(UJ r3) {
        return r3.A04;
    }

    public static /* synthetic */ UI A01(UJ r3) {
        return r3.A02;
    }

    private void A03() {
        int r3 = this.A05.A07(this.A03);
        int notMetRequirements = this.A00;
        if (notMetRequirements == r3) goto L6;
        this.A00 = r3;
        this.A06.AGp(this, r3);
        return;
    }

    private void A04() {
        if ((this.A00 & 3) != 0) goto L5;
        return;
    L5:
        A03();
    }

    private void A05() {
        ConnectivityManager r3 = (ConnectivityManager) AbstractC1062Ln.A01((ConnectivityManager) this.A03.getSystemService(A02(311, 12, 93)));
        this.A02 = new UI(this, null);
        r3.registerDefaultNetworkCallback(this.A02);
    }

    public static /* synthetic */ void A07(UJ r3) {
        r3.A03();
    }

    public static /* synthetic */ void A08(UJ r3) {
        r3.A04();
    }

    public final int A09() {
        this.A00 = this.A05.A07(this.A03);
        IntentFilter r3 = new IntentFilter();
        if (this.A05.A0A() == false) goto L8;
        if (N1.A02 < 24) goto L23;
        A05();
        goto L8
    L23:
        r3.addAction(A02(233, 36, 85));
    L8:
        if (this.A05.A08() == false) goto L13;
        r3.addAction(A02(0, 44, 96));
        String[] r4 = A08;
        String r5 = r4[0];
        String r6 = r4[7];
        if (r5.charAt(13) == r6.charAt(13)) goto L25;
        String[] r7 = A08;
        r7[0] = "G2AOV2V462hihMOpNOfAgzrhCZwz3WTj";
        r7[7] = "NBWDAaa8uGGe7TpQa5hdDMPXVqbtMJQn";
        r3.addAction(A02(44, 47, 6));
        goto L13
    L25:
        throw new RuntimeException();
    L13:
        if (this.A05.A09() == false) goto L18;
        if (N1.A02 < 23) goto L22;
        r3.addAction(A02(269, 42, 33));
        goto L18
    L22:
        r3.addAction(A02(202, 31, 21));
        r3.addAction(A02(170, 32, 63));
    L18:
        if (this.A05.A0B() == false) goto L20;
        r3.addAction(A02(91, 40, 99));
        r3.addAction(A02(131, 39, 18));
    L20:
        this.A01 = new UE(this, null);
        this.A03.registerReceiver(this.A01, r3, null, this.A04);
        return this.A00;
    }

    public final Requirements A0A() {
        return this.A05;
    }
}
