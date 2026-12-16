package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class G3 implements InterfaceC2408qI {
    public int A00;
    public final InterfaceC2408qI A01;
    public final InterfaceC2408qI A02;

    public G3(InterfaceC2408qI r3, int r4, InterfaceC2408qI r5) {
        this.A01 = r3;
        this.A00 = r4;
        this.A02 = r5;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2408qI
    public final void AIM(String r3) {
        if (this.A00 <= 0) goto L6;
        this.A01.AIM(r3);
        this.A01.flush();
        this.A00--;
        return;
    L6:
        this.A02.AIM(r3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2408qI
    public final void flush() {
        this.A02.flush();
    }
}
