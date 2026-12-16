package com.facebook.ads.redexgen.X;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8z, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C8z extends SE {
    public int[] A00;
    public int[] A01;

    public C8z() {
    }

    @Override // com.facebook.ads.redexgen.X.SE
    public final LX A09(LX r7) throws LY {
        int[] r5 = this.A01;
        if (r5 != null) goto L7;
        return LX.A06;
    L7:
        if (r7.A02 != 2) goto L28;
        if (r7.A01 == r5.length) goto L20;
        int i3 = 1;
    L11:
        int r3 = 0;
    L13:
        if (r3 >= r5.length) goto L23;
        int r4 = r5[r3];
        if (r4 >= r7.A01) goto L22;
        if (r4 == r3) goto L19;
        int r6 = 1;
    L18:
        i3 = i3 | r6;
        r3 = r3 + 1;
        goto L13
    L19:
        r6 = 0;
        goto L18
    L22:
        throw new LY(r7);
    L23:
        if (i3 == 0) goto L33;
        return new LX(r7.A03, r5.length, 2);
    L33:
        return LX.A06;
    L20:
        i3 = 0;
        goto L11
    L28:
        throw new LY(r7);
    }

    @Override // com.facebook.ads.redexgen.X.SE
    public final void A0A() {
        this.A00 = this.A01;
    }

    public final void A0C(int[] r3) {
        this.A01 = r3;
    }

    @Override // com.facebook.ads.redexgen.X.LZ
    public final void AIV(ByteBuffer r8) {
        int[] r6 = (int[]) AbstractC1062Ln.A01(this.A00);
        int r5 = r8.position();
        int outputSize = r8.limit();
        int position = outputSize - r5;
        int position2 = position / this.A05.A00;
        ByteBuffer r3 = A00(this.A06.A00 * position2);
    L3:
        if (r5 >= outputSize) goto L8;
        int limit = r6.length;
        int position3 = 0;
    L5:
        if (position3 >= limit) goto L7;
        r3.putShort(r8.getShort((r6[position3] * 2) + r5));
        position3 = position3 + 1;
        goto L5
    L7:
        r5 = r5 + this.A05.A00;
        goto L3
    L8:
        r8.position(outputSize);
        r3.flip();
    }
}
