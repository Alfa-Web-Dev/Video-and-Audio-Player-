package com.facebook.ads.redexgen.X;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class SE implements LZ {
    public LX A00;
    public LX A01;
    public ByteBuffer A02;
    public ByteBuffer A03;
    public boolean A04;
    public LX A05;
    public LX A06;

    public abstract LX A09(LX r3) throws LY;

    public SE() {
        this.A02 = LZ.A00;
        this.A03 = LZ.A00;
        this.A00 = LX.A06;
        this.A01 = LX.A06;
        this.A05 = LX.A06;
        this.A06 = LX.A06;
    }

    public final ByteBuffer A00(int r3) {
        if (this.A02.capacity() >= r3) goto L7;
        this.A02 = ByteBuffer.allocateDirect(r3).order(ByteOrder.nativeOrder());
    L5:
        this.A03 = this.A02;
        return this.A02;
    L7:
        this.A02.clear();
        goto L5
    }

    public final boolean A01() {
        return this.A03.hasRemaining();
    }

    public void A0A() {
    }

    public void A0B() {
    }

    @Override // com.facebook.ads.redexgen.X.LZ
    public final LX A5g(LX r3) throws LY {
        this.A00 = r3;
        this.A01 = A09(r3);
        if (AB3() == false) goto L7;
        return this.A01;
    L7:
        return LX.A06;
    }

    @Override // com.facebook.ads.redexgen.X.LZ
    public ByteBuffer A9G() {
        ByteBuffer r3 = this.A03;
        ByteBuffer outputBuffer = LZ.A00;
        this.A03 = outputBuffer;
        return r3;
    }

    @Override // com.facebook.ads.redexgen.X.LZ
    public boolean AB3() {
        if (this.A01 == LX.A06) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.LZ
    public boolean AB7() {
        if (this.A04 == true) goto L5;
    L8:
        return false;
    L5:
        if (this.A03 != LZ.A00) goto L8;
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.LZ
    public final void AIU() {
        this.A04 = true;
        A0B();
    }

    @Override // com.facebook.ads.redexgen.X.LZ
    public final void flush() {
        this.A03 = LZ.A00;
        this.A04 = false;
        this.A05 = this.A00;
        this.A06 = this.A01;
        A0A();
    }
}
