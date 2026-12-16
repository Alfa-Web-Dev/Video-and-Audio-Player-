package com.facebook.ads.redexgen.X;

import androidx.media3.common.C;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@MetaExoPlayerCustomization
public final class C1490bD {
    public final int A00;
    public final int A01;
    public final long A02;
    public final C1487bA A03;
    public final int[] A04;
    public final int[] A05;
    public final long[] A06;
    public final long[] A07;

    public C1490bD(C1487bA r5, long[] r6, int[] r7, int r8, long[] r9, int[] r10, long r11) {
        boolean r3 = false;
        if (r7.length != r9.length) goto L16;
        boolean r4 = true;
    L5:
        AbstractC1062Ln.A07(r4);
        if (r6.length != r9.length) goto L15;
        boolean r12 = true;
    L8:
        AbstractC1062Ln.A07(r12);
        if (r10.length != r9.length) goto L11;
        r3 = true;
    L11:
        AbstractC1062Ln.A07(r3);
        this.A03 = r5;
        this.A06 = r6;
        this.A05 = r7;
        this.A00 = r8;
        this.A07 = r9;
        this.A04 = r10;
        this.A02 = r11;
        this.A01 = r6.length;
        if (r10.length <= 0) goto L17;
        int r13 = r10.length - 1;
        r10[r13] = r10[r13] | C.BUFFER_FLAG_LAST_SAMPLE;
        return;
    L17:
        return;
    L15:
        r12 = false;
        goto L8
    L16:
        r4 = false;
        goto L5
    }

    public final int A00(long r4) {
        int i3 = N1.A0L(this.A07, r4, true, false);
    L3:
        if (i3 < 0) goto L8;
        int startIndex = this.A04[i3];
        if ((startIndex & 1) != 0) goto L6;
        i3 = i3 - 1;
        goto L3
    L6:
        return i3;
    L8:
        return -1;
    }

    public final int A01(long r4) {
        int i3 = N1.A0K(this.A07, r4, true, false);
    L3:
        int startIndex = this.A07.length;
        if (i3 >= startIndex) goto L9;
        int startIndex2 = this.A04[i3];
        if ((startIndex2 & 1) != 0) goto L7;
        i3 = i3 + 1;
        goto L3
    L7:
        return i3;
    L9:
        return -1;
    }
}
