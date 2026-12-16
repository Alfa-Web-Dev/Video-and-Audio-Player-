package com.facebook.ads.redexgen.X;

import androidx.media3.datasource.cache.CacheDataSink;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Mg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1080Mg implements NK {
    public int A00;
    public long A01;
    public InterfaceC1673eB A02;

    public C1080Mg() {
        this.A01 = CacheDataSink.DEFAULT_FRAGMENT_SIZE;
        this.A00 = 20480;
    }

    public final C1080Mg A00(InterfaceC1673eB r3) {
        this.A02 = r3;
        return this;
    }

    @Override // com.facebook.ads.redexgen.X.NK
    public final C1079Mf A5q() {
        return new C1079Mf((InterfaceC1673eB) AbstractC1062Ln.A01(this.A02), this.A01, this.A00);
    }
}
