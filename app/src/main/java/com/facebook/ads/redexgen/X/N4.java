package com.facebook.ads.redexgen.X;

import java.io.ByteArrayInputStream;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class N4 implements InterfaceC1634dX {
    public ByteArrayInputStream A00;
    public final byte[] A01;

    public N4(byte[] r3) {
        this.A01 = r3;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1634dX
    public final void AHx(int r4) throws N2 {
        this.A00 = new ByteArrayInputStream(this.A01);
        this.A00.skip(r4);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1634dX
    public final void close() throws N2 {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1634dX
    public final int length() throws N2 {
        return this.A01.length;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1634dX
    public final int read(byte[] r4) throws N2 {
        return this.A00.read(r4, 0, r4.length);
    }
}
