package com.facebook.ads.redexgen.X;

import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@MetaExoPlayerCustomization
public final class C1591cq {
    public static String[] A05;
    public int A00;
    public byte[] A01;
    public boolean A02;
    public boolean A03;
    public final int A04;

    static {
        A05 = new String[]{"Vb0rnhhXZ", "S1HOuo1xwfbiDwDLGiRTFh2wuBfdXzxW", "7QQbs0Ke0W6tPDtsGwKxYBqUcookiAn7", "vPq2yIXtj8uDfcqO7kVYfGPK4H", "mFWZ0wXNeJl", "RQ1OsPsuWIm0OlFx8VQ9Yla42yQLBgEQ", "j8omZtV14adW09ZVIj2PYLr", "jNGsijCBD"};
    }

    public C1591cq(int r4, int r5) {
        this.A04 = r4;
        this.A01 = new byte[r5 + 3];
        this.A01[2] = 1;
    }

    public final void A00() {
        this.A03 = false;
        this.A02 = false;
    }

    public final void A01(int r4) {
        boolean r3 = true;
        AbstractC1062Ln.A08(!this.A03);
        if (r4 != this.A04) goto L8;
    L4:
        this.A03 = r3;
        if (this.A03 == false) goto L9;
        this.A00 = 3;
        this.A02 = false;
        return;
    L9:
        return;
    L8:
        r3 = false;
        goto L4
    }

    public final void A02(byte[] r5, int r6, int r7) {
        if (this.A03 == true) goto L5;
        return;
    L5:
        int r8 = r7 - r6;
        byte[] r3 = this.A01;
        if (A05[1].charAt(2) != 'H') goto L8;
        A05[3] = "ULBSWvxwfUboKOvCxyPO6XWiUU";
        int r4 = r3.length;
        int readLength = this.A00;
        if (r4 >= (readLength + r8)) goto L12;
        byte[] r9 = this.A01;
        int readLength2 = this.A00;
        this.A01 = Arrays.copyOf(r9, (readLength2 + r8) * 2);
    L12:
        byte[] r10 = this.A01;
        int readLength3 = this.A00;
        System.arraycopy(r5, r6, r10, readLength3, r8);
        int readLength4 = this.A00;
        this.A00 = readLength4 + r8;
        return;
    L8:
        throw new RuntimeException();
    }

    public final boolean A03() {
        return this.A02;
    }

    public final boolean A04(int r3) {
        if (this.A03 == true) goto L5;
        return false;
    L5:
        this.A00 -= r3;
        this.A03 = false;
        this.A02 = true;
        return true;
    }
}
