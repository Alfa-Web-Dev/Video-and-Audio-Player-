package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Pw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1164Pw implements ZK {
    public final long A00;
    public final ZJ A01;

    public C1164Pw(long r3) {
        this(r3, 0);
    }

    public C1164Pw(long r4, long r6) {
        this.A00 = r4;
        if (r6 != 0) goto L7;
        ZL r3 = ZL.A03;
    L5:
        this.A01 = new ZJ(r3);
        return;
    L7:
        r3 = new ZL(0, r6);
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.ZK
    public final long A8U() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.ZK
    public final ZJ A9e(long r3) {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.ZK
    public final boolean ABR() {
        return false;
    }
}
