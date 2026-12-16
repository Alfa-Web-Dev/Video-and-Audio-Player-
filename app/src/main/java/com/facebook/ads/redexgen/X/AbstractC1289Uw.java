package com.facebook.ads.redexgen.X;

import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Uw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1289Uw implements LQ {
    public final U4 A00;

    @MetaExoPlayerCustomization
    public abstract void A0H(int r3, long r4);

    public AbstractC1289Uw() {
        this.A00 = new U4();
    }

    public final int A00() {
        long r7 = A7h();
        long r5 = A8T();
        if (r7 != (-9223372036854775807L)) goto L5;
        return 0;
    L5:
        if (r5 != (-9223372036854775807L)) goto L8;
        return 0;
    L8:
        if (r5 != 0) goto L13;
        return 100;
    L13:
        return N1.A07((int) ((100 * r7) / r5), 0, 100);
    }

    public void A01() {
        ALa(false);
    }

    public final void A02() {
        A03(A8I());
    }

    public final void A03(int r3) {
        A0H(r3, -9223372036854775807L);
    }

    public final void A04(long r3) {
        A0H(A8I(), r3);
    }
}
