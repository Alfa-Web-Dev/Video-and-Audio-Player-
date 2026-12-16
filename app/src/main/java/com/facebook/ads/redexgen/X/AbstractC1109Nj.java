package com.facebook.ads.redexgen.X;

import androidx.media3.common.C;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Nj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1109Nj {
    public int A00;

    public AbstractC1109Nj() {
    }

    public final void A00(int r3) {
        this.A00 |= r3;
    }

    public final void A01(int r3) {
        this.A00 &= ~r3;
    }

    public final void A02(int r3) {
        this.A00 = r3;
    }

    public final boolean A03() {
        return A09(268435456);
    }

    public final boolean A04() {
        return A09(Integer.MIN_VALUE);
    }

    public final boolean A05() {
        return A09(4);
    }

    public final boolean A06() {
        return A09(C.BUFFER_FLAG_FIRST_SAMPLE);
    }

    public final boolean A07() {
        return A09(1);
    }

    @MetaExoPlayerCustomization
    public final boolean A08() {
        return A09(C.BUFFER_FLAG_LAST_SAMPLE);
    }

    public final boolean A09(int r3) {
        if ((this.A00 & r3) != r3) goto L6;
        return true;
    L6:
        return false;
    }

    public void A0A() {
        this.A00 = 0;
    }
}
