package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class H8 implements InterfaceC2164mG {
    public final /* synthetic */ String[] A00;

    public H8(String[] r3) {
        this.A00 = r3;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2164mG
    public final boolean A3W(String r6) {
        String[] r4 = this.A00;
        int r3 = r4.length;
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L8;
        if (r4[r5].equals(r6) == true) goto L6;
        r5 = r5 + 1;
        goto L3
    L6:
        return false;
    L8:
        return true;
    }
}
