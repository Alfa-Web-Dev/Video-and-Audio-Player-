package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class G0 implements InterfaceC2408qI {
    public int A00;
    public final InterfaceC2408qI A01;

    public G0(InterfaceC2408qI r3, int r4) {
        this.A01 = r3;
        this.A00 = r4;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2408qI
    public final void AIM(String r3) {
        if (this.A00 <= 0) goto L6;
        this.A01.AIM(r3);
        this.A00--;
        return;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2408qI
    public final void flush() {
        this.A01.flush();
    }
}
