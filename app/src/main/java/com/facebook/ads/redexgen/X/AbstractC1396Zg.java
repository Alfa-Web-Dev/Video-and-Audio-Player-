package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1396Zg {
    public final ZP A00;

    public abstract boolean A0B(C1084Mk r3) throws L9;

    public abstract boolean A0C(C1084Mk r3, long r4) throws L9;

    public AbstractC1396Zg(ZP r3) {
        this.A00 = r3;
    }

    public final boolean A00(C1084Mk r3, long r4) throws L9 {
        if (A0B(r3) == true) goto L5;
    L8:
        return false;
    L5:
        if (A0C(r3, r4) == false) goto L8;
        return true;
    }
}
