package com.facebook.ads.redexgen.X;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8u, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C07428u extends SE {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public long A04;
    public boolean A05;
    public byte[] A06;

    public C07428u() {
        this.A06 = N1.A07;
    }

    @Override // com.facebook.ads.redexgen.X.SE
    public final LX A09(LX r3) throws LY {
        if (r3.A02 != 2) goto L11;
        this.A05 = true;
        if (this.A03 == 0) goto L7;
        return r3;
    L7:
        if (this.A02 == 0) goto L13;
        return r3;
    L13:
        return LX.A06;
    L11:
        throw new LY(r3);
    }

    @Override // com.facebook.ads.redexgen.X.SE
    public final void A0A() {
        if (this.A05 == false) goto L5;
        this.A05 = false;
        this.A06 = new byte[this.A02 * this.A05.A00];
        this.A01 = this.A03 * this.A05.A00;
    L5:
        this.A00 = 0;
    }

    @Override // com.facebook.ads.redexgen.X.SE
    public final void A0B() {
        if (this.A05 == true) goto L5;
        return;
    L5:
        if (this.A00 <= 0) goto L7;
        this.A04 += (long) (this.A00 / this.A05.A00);
    L7:
        this.A00 = 0;
    }

    public final long A0C() {
        return this.A04;
    }

    public final void A0D() {
        this.A04 = 0;
    }

    public final void A0E(int r3, int r4) {
        this.A03 = r3;
        this.A02 = r4;
    }

    @Override // com.facebook.ads.redexgen.X.SE, com.facebook.ads.redexgen.X.LZ
    public final ByteBuffer A9G() {
        if (super.AB7() == false) goto L8;
        if (this.A00 <= 0) goto L8;
        A00(this.A00).put(this.A06, 0, this.A00).flip();
        this.A00 = 0;
    L8:
        return super.A9G();
    }

    @Override // com.facebook.ads.redexgen.X.SE, com.facebook.ads.redexgen.X.LZ
    public final boolean AB7() {
        if (super.AB7() == true) goto L5;
    L8:
        return false;
    L5:
        if (this.A00 != 0) goto L8;
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.LZ
    public final void AIV(ByteBuffer r9) {
        int r7 = r9.position();
        int remaining = r9.limit();
        int r6 = remaining - r7;
        if (r6 != 0) goto L5;
        return;
    L5:
        int position = this.A01;
        int r5 = Math.min(r6, position);
        long r3 = this.A04;
        int position2 = this.A05.A00;
        this.A04 = r3 + ((long) (r5 / position2));
        int position3 = this.A01;
        this.A01 = position3 - r5;
        r9.position(r7 + r5);
        int position4 = this.A01;
        if (position4 <= 0) goto L8;
        return;
    L8:
        int endBufferBytesToOutput = r6 - r5;
        int limit = this.A00;
        int position5 = this.A06.length;
        int limit2 = (limit + endBufferBytesToOutput) - position5;
        ByteBuffer buffer = A00(limit2);
        int position6 = this.A00;
        int trimBytes = N1.A07(limit2, 0, position6);
        buffer.put(this.A06, 0, trimBytes);
        int limit3 = N1.A07(limit2 - trimBytes, 0, endBufferBytesToOutput);
        int position7 = r9.position();
        r9.limit(position7 + limit3);
        buffer.put(r9);
        r9.limit(remaining);
        int endBufferBytesToOutput2 = endBufferBytesToOutput - limit3;
        int position8 = this.A00;
        this.A00 = position8 - trimBytes;
        byte[] r4 = this.A06;
        byte[] r8 = this.A06;
        int position9 = this.A00;
        System.arraycopy(r4, trimBytes, r8, 0, position9);
        byte[] r10 = this.A06;
        int position10 = this.A00;
        r9.get(r10, position10, endBufferBytesToOutput2);
        int position11 = this.A00;
        this.A00 = position11 + endBufferBytesToOutput2;
        buffer.flip();
    }
}
