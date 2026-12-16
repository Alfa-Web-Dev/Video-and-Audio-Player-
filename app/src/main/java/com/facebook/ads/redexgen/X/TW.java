package com.facebook.ads.redexgen.X;

import com.facebook.ads.androidx.media3.exoplayer.offline.DownloadRequest;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class TW {
    public final C1262Ts A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final long A04;
    public final long A05;
    public final long A06;
    public final DownloadRequest A07;

    public TW(DownloadRequest r13, int r14, long r15, long r17, long r19, int r21, int r22) {
        this(r13, r14, r15, r17, r19, r21, r22, new C1262Ts());
    }

    public TW(DownloadRequest r4, int r5, long r6, long r8, long r10, int r12, int r13, C1262Ts r14) {
        AbstractC1062Ln.A01(r14);
        boolean r3 = true;
        if (r13 != 0) goto L21;
        boolean r7 = true;
    L6:
        if (r5 == 4) goto L20;
        boolean r9 = true;
    L8:
        if (r7 != r9) goto L19;
        boolean r11 = true;
    L10:
        AbstractC1062Ln.A07(r11);
        if (r12 != 0) goto L13;
    L16:
        this.A07 = r4;
        this.A02 = r5;
        this.A05 = r6;
        this.A06 = r8;
        this.A04 = r10;
        this.A03 = r12;
        this.A01 = r13;
        this.A00 = r14;
        return;
    L13:
        if (r5 == 2) goto L18;
        if (r5 == 0) goto L18;
    L15:
        AbstractC1062Ln.A07(r3);
    L18:
        r3 = false;
        goto L15
    L19:
        r11 = false;
        goto L10
    L20:
        r9 = false;
        goto L8
    L21:
        r7 = false;
        goto L6
    }

    public final float A00() {
        return this.A00.A00;
    }

    public final long A01() {
        return this.A00.A01;
    }

    public final boolean A02() {
        if (this.A02 != 3) goto L5;
    L6:
        return true;
    L5:
        if (this.A02 == 4) goto L6;
        return false;
    }
}
