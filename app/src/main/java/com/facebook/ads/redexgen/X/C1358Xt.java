package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.view.Display;
import android.view.Surface;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1358Xt {
    public static byte[] A0H;
    public static String[] A0I;
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public int A04;
    public long A05;
    public long A06;
    public long A07;
    public long A08;
    public long A09;
    public long A0A;
    public long A0B;
    public Surface A0C;
    public boolean A0D;
    public final XX A0E;
    public final InterfaceC1356Xr A0F;
    public final ChoreographerFrameCallbackC1357Xs A0G;

    public static String A02(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A0H, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        int r3 = (r7[r8] ^ r6) ^ 41;
        if (A0I[1].length() == 30) goto L9;
        A0I[1] = "UKxZjkR03Jhkaya7oCbDQ8QeVY7uj";
        r7[r8] = (byte) r3;
        r8 = r8 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A06() {
        byte[] r3 = {35, 24, 23, 20, 26, 19, 86, 2, 25, 86, 7, 3, 19, 4, 15, 86, 18, 31, 5, 6, 26, 23, 15, 86, 4, 19, 16, 4, 19, 5, 30, 86, 4, 23, 2, 19, 33, 30, 19, 18, 24, 49, 5, 22, 26, 18, 37, 18, 27, 18, 22, 4, 18, 63, 18, 27, 7, 18, 5};
        String[] r4 = A0I;
        String r5 = r4[0];
        String r6 = r4[6];
        if (r5.length() != r6.length()) goto L5;
        String[] r7 = A0I;
        r7[7] = "FoorzRSe6KZh8Hr";
        r7[2] = "jbAKEo2D1cc5L0i";
        A0H = r3;
        return;
    L5:
        throw new RuntimeException();
    }

    public static /* synthetic */ void A08(C1358Xt r3, Display r4) {
        r3.A07(r4);
    }

    static {
        A0I = new String[]{"BzLKQQ", "guNn4XOOW", "b9w3CcJrwRYV3Oz", "wd8Hk9qLNJn0OjQYML8X63zOsnNqMpnw", "umQHBaYWHJZxZCc03wqCrfWuD9SSkSxi", "H3jhFFtl3PzCs87aHmgD041Jj37jQndb", "mikd7C", "WcCovW5StnGUjNK"};
        A06();
    }

    public C1358Xt(Context r3) {
        this.A0E = new XX();
        this.A0F = A01(r3);
        if (this.A0F == null) goto L7;
        ChoreographerFrameCallbackC1357Xs r4 = ChoreographerFrameCallbackC1357Xs.A00();
    L5:
        this.A0G = r4;
        this.A0A = -9223372036854775807L;
        this.A0B = -9223372036854775807L;
        this.A00 = -1.0f;
        this.A01 = 1.0f;
        this.A04 = 0;
        return;
    L7:
        r4 = null;
        goto L5
    }

    public static long A00(long r5, long r7, long r9) {
        long vsyncCount = r9 * ((r5 - r7) / r9);
        long r8 = r7 + vsyncCount;
        if (r5 > r8) goto L9;
        long r3 = r8 - r9;
    L6:
        if ((r8 - r5) >= (r5 - r3)) goto L10;
        return r8;
    L10:
        return r3;
    L9:
        r3 = r8;
        r8 = r8 + r9;
        goto L6
    }

    public static InterfaceC1356Xr A01(Context r4) {
        QE r3 = null;
        if (r4 == null) goto L10;
        Context r5 = r4.getApplicationContext();
        if (N1.A02 < 17) goto L7;
        r3 = QE.A01(r5);
    L7:
        if (r3 == null) goto L9;
        return r3;
    L9:
        return QH.A00(r5);
    L10:
        return null;
    }

    private void A03() {
        if (N1.A02 >= 30) goto L5;
        return;
    L5:
        if (this.A0C != null) goto L7;
        return;
    L7:
        if (this.A04 != Integer.MIN_VALUE) goto L9;
        return;
    L9:
        if (this.A03 == 0.0f) goto L15;
        this.A03 = 0.0f;
        C1354Xp.A02(this.A0C, 0.0f);
        return;
    }

    private void A04() {
        this.A05 = 0;
        this.A06 = -1;
        this.A08 = -1;
    }

    private void A05() {
        if (N1.A02 >= 30) goto L5;
        return;
    L5:
        if (this.A0C != null) goto L8;
        return;
    L8:
        if (this.A0E.A06() == false) goto L13;
        float r4 = this.A0E.A00();
    L10:
        float candidateFrameRate = this.A02;
        if (r4 != candidateFrameRate) goto L14;
        return;
    L14:
        boolean r8 = true;
        if (r4 == (-1.0f)) goto L36;
        float r6 = this.A02;
        if (A0I[5].charAt(23) == 'O') goto L43;
        String[] r3 = A0I;
        r3[7] = "eyz1CaOdqZIe0D4";
        r3[2] = "8Zi8iCi2C1YNOse";
        if (r6 == (-1.0f)) goto L36;
        if (this.A0E.A06() == true) goto L23;
    L34:
        boolean r5 = false;
    L25:
        if (r5 == false) goto L33;
        float r7 = 0.02f;
    L27:
        float candidateFrameRate2 = this.A02;
        if (Math.abs(r4 - candidateFrameRate2) < r7) goto L32;
    L29:
        if (r8 == false) goto L45;
        this.A02 = r4;
        A09(false);
        return;
    L45:
        return;
    L32:
        r8 = false;
        goto L29
    L33:
        r7 = 1.0f;
        goto L27
    L23:
        if (this.A0E.A03() < 5000000000L) goto L34;
        r5 = true;
        goto L25
    L43:
        throw new RuntimeException();
    L36:
        if (r4 == (-1.0f)) goto L39;
        r8 = true;
        goto L29
    L39:
        if (this.A0E.A01() >= 30) goto L29;
        r8 = false;
        goto L29
    L13:
        r4 = this.A00;
        goto L10
    }

    private void A07(Display r5) {
        if (r5 == null) goto L5;
        double defaultDisplayRefreshRate = r5.getRefreshRate();
        this.A0A = (long) (1.0E9d / defaultDisplayRefreshRate);
        this.A0B = (this.A0A * 80) / 100;
        return;
    L5:
        MV.A07(A02(36, 23, 94), A02(0, 36, 95));
        this.A0A = -9223372036854775807L;
        this.A0B = -9223372036854775807L;
    }

    private void A09(boolean r4) {
        if (N1.A02 >= 30) goto L5;
        return;
    L5:
        if (this.A0C != null) goto L7;
        return;
    L7:
        if (this.A04 == Integer.MIN_VALUE) goto L21;
        float r3 = 0.0f;
        if (this.A0D == true) goto L12;
    L14:
        if (r4 == true) goto L18;
        float surfacePlaybackFrameRate = this.A03;
        if (surfacePlaybackFrameRate != r3) goto L18;
        return;
    L18:
        this.A03 = r3;
        C1354Xp.A02(this.A0C, r3);
        return;
    L12:
        if (this.A02 == (-1.0f)) goto L14;
        float r5 = this.A02;
        float surfacePlaybackFrameRate2 = this.A01;
        r3 = r5 * surfacePlaybackFrameRate2;
        goto L14
    }

    public static boolean A0A(long r3, long r4) {
        if (Math.abs(r3 - r4) > 20000000) goto L6;
        return true;
    L6:
        return false;
    }

    public final long A0B(long r15) {
        long r8 = r15;
        if (this.A06 != (-1)) goto L5;
    L9:
        long adjustedReleaseTimeNs = this.A05;
        this.A08 = adjustedReleaseTimeNs;
        this.A09 = r8;
        if (this.A0G != null) goto L12;
    L13:
        return r8;
    L12:
        if (this.A0A == (-9223372036854775807L)) goto L13;
        long r10 = this.A0G.A04;
        if (r10 != (-9223372036854775807L)) goto L18;
        return r8;
    L18:
        long sampledVsyncTimeNs = A00(r8, r10, this.A0A);
        long adjustedReleaseTimeNs2 = this.A0B;
        return sampledVsyncTimeNs - adjustedReleaseTimeNs2;
    L5:
        if (this.A0E.A06() == false) goto L9;
        long r6 = this.A0E.A02();
        long frameDurationNs = this.A07;
        long r4 = this.A05;
        long adjustedReleaseTimeNs3 = this.A06;
        long frameDurationNs2 = frameDurationNs + ((long) (((r4 - adjustedReleaseTimeNs3) * r6) / this.A01));
        if (A0A(r8, frameDurationNs2) == false) goto L14;
        r8 = frameDurationNs2;
        goto L9
    L14:
        A04();
        goto L9
    }

    public final void A0C() {
        A04();
    }

    public final void A0D() {
        this.A0D = true;
        A04();
        if (this.A0F == null) goto L5;
        ((ChoreographerFrameCallbackC1357Xs) AbstractC1062Ln.A01(this.A0G)).A06();
        this.A0F.AIm(new QI(this));
    L5:
        A09(false);
        String[] r3 = A0I;
        String r4 = r3[4];
        String r5 = r3[3];
        if (r4.charAt(3) != r5.charAt(3)) goto L8;
        String[] r6 = A0I;
        r6[0] = "wtXM97";
        r6[6] = "MWrhmJ";
        return;
    L8:
        throw new RuntimeException();
    }

    public final void A0E() {
        this.A0D = false;
        if (this.A0F == null) goto L7;
        this.A0F.ALr();
        ChoreographerFrameCallbackC1357Xs r3 = this.A0G;
        if (A0I[5].charAt(23) == 'O') goto L10;
        A0I[1] = "5eJpeM";
        ((ChoreographerFrameCallbackC1357Xs) AbstractC1062Ln.A01(r3)).A07();
        goto L7
    L10:
        throw new RuntimeException();
    L7:
        A03();
    }

    public final void A0F(float r3) {
        this.A00 = r3;
        this.A0E.A04();
        A05();
    }

    public final void A0G(long r6) {
        if (this.A08 == (-1)) goto L5;
        this.A06 = this.A08;
        this.A07 = this.A09;
    L5:
        this.A05++;
        this.A0E.A05(1000 * r6);
        A05();
    }
}
