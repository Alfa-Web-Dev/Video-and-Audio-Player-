package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.kx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C2086kx {
    public static byte[] A09;
    public static String[] A0A;
    public float A00;
    public l5 A01;
    public String A02;
    public boolean A03;
    public final int A04;
    public final int A05;
    public final String A06;
    public final String A07;
    public final String A08;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A09, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 34);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        String[] r3 = A0A;
        String r4 = r3[1];
        String r5 = r3[2];
        if (r4.charAt(7) == r5.charAt(7)) goto L7;
        String[] r6 = A0A;
        r6[0] = "MYUg0L4zDuLwpF69sKnSAkLFZGAyisTY";
        r6[3] = "z6mwSfGh97";
        A09 = new byte[]{11, 8, 6, 3};
        return;
    L7:
        throw new RuntimeException();
    }

    static {
        A0A = new String[]{"XfFEJYzZGPN2q5HAGj6MgKNVfzLwmSZX", "IEOpES1QDH9OfLZ6kJp7GuGkL18XBoIG", "WALKiAt1LYWQmYrQVF547JQW7ZyvBxoS", "camCesiVcQ", "gegEJgEL8kfxybdRvZS3nVx2Pjrjbaxz", "VPdzUQ79XvyfUeAOXKMfgbC8CxalnODj", "j10tNg164Uuijv40qzFG2IFbsKPXtge5", "FPgW5aqA35oZNLthCad5U5lgXJ4OAu7U"};
        A01();
    }

    public C2086kx(String r4, int r5, int r6, String r7, String r8) {
        this.A00 = -1.0f;
        this.A02 = A00(0, 4, 69);
        this.A08 = r4;
        this.A04 = r5;
        this.A05 = r6;
        this.A07 = r7;
        this.A06 = r8;
        this.A03 = false;
    }
}
