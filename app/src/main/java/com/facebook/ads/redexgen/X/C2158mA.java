package com.facebook.ads.redexgen.X;

import java.util.UUID;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.mA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2158mA {
    public final double A00;
    public final double A01;
    public final String A02;

    public C2158mA() {
        this.A01 = System.currentTimeMillis() / 1000.0d;
        this.A02 = UUID.randomUUID().toString();
        this.A00 = Math.random();
    }

    public final double A00() {
        return this.A00;
    }

    public final double A01() {
        return this.A01;
    }

    public final String A02() {
        return this.A02;
    }
}
