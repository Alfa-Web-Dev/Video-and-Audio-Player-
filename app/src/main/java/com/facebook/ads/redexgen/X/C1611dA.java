package com.facebook.ads.redexgen.X;

import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.dA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1611dA {
    public final int A00;
    public final long A01;

    public C1611dA(int r3, long r4) {
        this.A00 = r3;
        this.A01 = r4;
    }

    public static C1611dA A00(Q3 r3, C1084Mk r4) throws IOException {
        r3.AI7(r4.A0l(), 0, 8);
        r4.A0f(0);
        int r5 = r4.A0C();
        long size = r4.A0O();
        return new C1611dA(r5, size);
    }
}
