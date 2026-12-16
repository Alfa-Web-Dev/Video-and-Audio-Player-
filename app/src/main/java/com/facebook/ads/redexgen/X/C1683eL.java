package com.facebook.ads.redexgen.X;

import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.io.File;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.eL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1683eL implements Comparable<C1683eL> {
    public static byte[] A06;
    public static String[] A07;

    @MetaExoPlayerCustomization
    public static final String A08 = null;
    public final long A00;
    public final long A01;
    public final long A02;
    public final File A03;
    public final String A04;
    public final boolean A05;

    public static String A08(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A06, r4, r4 + r5);
        int r8 = 0;
    L3:
        int r3 = r7.length;
        if (A07[0].length() != 17) goto L6;
        A07[5] = "aXAau";
        if (r8 >= r3) goto L11;
        r7[r8] = (byte) ((r7[r8] ^ r6) ^ 69);
        r8 = r8 + 1;
        goto L3
    L11:
        return new String(r7);
    L6:
        throw new RuntimeException();
    }

    public static void A09() {
        A06 = new byte[]{53, 121, 116, 97, 47, 69, 21, 10, 22, 95, 69, 78, 29, 7, 20, 11, 84, 78, 15, 45, 47, 36, 41, 31, 60, 45, 34, 55};
    }

    static {
        A07 = new String[]{"vAp8qu6hUJHkmxeq2", "CjFksMF3RrvU1Fj", "8Ag3fWeHtKmV3KTQV", "Szvp3QKxFyx2isRkoWgDgVpRYYN", "VbZdgYPyFWGijN2YkRmsfVIgm", "XQT1ZA9mRB6Q7qzJs0iljIPic", "2ASyfpABfjGjkC5DoDqKLeafK1z", "umE5OeXC1QerodiF8"};
        A09();
        A08 = C1683eL.class.getSimpleName();
    }

    public C1683eL(String r3, long r4, long r5, long r7, File r9) {
        this.A04 = r3;
        this.A02 = r4;
        this.A01 = r5;
        if (r9 == null) goto L7;
        boolean r6 = true;
    L5:
        this.A05 = r6;
        this.A03 = r9;
        this.A00 = r7;
        return;
    L7:
        r6 = false;
        goto L5
    }

    public final int A0A(C1683eL r6) {
        if (this.A04.equals(r6.A04) == true) goto L10;
        String r4 = this.A04;
        String r3 = r6.A04;
        if (A07[5].length() == 28) goto L9;
        String[] r5 = A07;
        r5[2] = "efXniPdmq3AxXfVh1";
        r5[7] = "Jgr9jaigT7qyWCes6";
        return r4.compareTo(r3);
    L9:
        throw new RuntimeException();
    L10:
        long r7 = this.A02 - r6.A02;
        if (r7 != 0) goto L15;
        return 0;
    L15:
        if (r7 >= 0) goto L17;
        return -1;
    L17:
        return 1;
    }

    public final boolean A0B() {
        return !this.A05;
    }

    public final boolean A0C() {
        if (this.A01 != (-1)) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(C1683eL r3) {
        return A0A(r3);
    }

    @MetaExoPlayerCustomization
    public final String toString() {
        return A08(18, 10, 9) + this.A04 + A08(0, 5, 80) + this.A00 + A08(5, 6, 32) + this.A02 + A08(11, 7, 43) + this.A01 + '}';
    }
}
