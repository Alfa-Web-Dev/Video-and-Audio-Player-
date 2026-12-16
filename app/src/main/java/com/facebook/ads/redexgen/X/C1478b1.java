package com.facebook.ads.redexgen.X;

import androidx.media3.exoplayer.ExoPlayer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.b1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1478b1 {
    public static byte[] A07;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public InterfaceC1505bS A05;
    public Map<String, String> A06;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A07, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 68);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A07 = new byte[]{49, 29, 4, 21, 17, 9, 17, 92, 14, 25, 8, 14, 21, 25, 15, 92, 17, 9, 15, 8, 92, 30, 25, 92, 30, 25, 8, 11, 25, 25, 18, 92, 77, 92, 29, 18, 24, 92, 77, 68};
    }

    public C1478b1() {
        this.A04 = ExoPlayer.DEFAULT_STUCK_PLAYING_NOT_ENDING_TIMEOUT_MS;
        this.A03 = 100;
        this.A00 = 10000;
        this.A02 = 8000;
        this.A01 = 3;
        this.A06 = new HashMap();
    }

    public final C1478b1 A02(int r3) {
        this.A00 = r3;
        return this;
    }

    public final C1478b1 A03(int r4) {
        if (r4 < 1) goto L9;
        if (r4 > 18) goto L9;
        this.A01 = r4;
        return this;
    L9:
        throw new IllegalArgumentException(A00(0, 40, 56));
    }

    public final C1478b1 A04(int r3) {
        this.A02 = r3;
        return this;
    }

    public final C1478b1 A05(int r3) {
        this.A03 = r3;
        return this;
    }

    public final C1478b1 A06(int r3) {
        this.A04 = r3;
        return this;
    }

    public final C1478b1 A07(InterfaceC1505bS r3) {
        this.A05 = r3;
        return this;
    }

    public final C1478b1 A08(Map<String, String> requestHeaders) {
        this.A06 = requestHeaders;
        return this;
    }

    public final C1476az A09() {
        return new C1476az(this.A04, this.A00, this.A02, this.A03, this.A01, this.A06, this.A05, null);
    }
}
