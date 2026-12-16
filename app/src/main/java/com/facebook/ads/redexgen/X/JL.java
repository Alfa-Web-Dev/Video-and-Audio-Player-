package com.facebook.ads.redexgen.X;

import java.util.Map;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class JL<K, V> extends AbstractC1852h6<K, V> {
    public final /* synthetic */ JK A00;

    public JL(JK r3) {
        this.A00 = r3;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1852h6
    public final int A04() {
        return this.A00.A00;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1852h6
    public final int A05(Object r3) {
        return this.A00.A09(r3);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1852h6
    public final int A06(Object r3) {
        return this.A00.A08(r3);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1852h6
    public final Map<K, V> A07() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1852h6
    public final Object A0B(int r3, int r4) {
        return this.A00.A02[(r3 << 1) + r4];
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1852h6
    public final V A0C(int r3, V value) {
        return this.A00.A0D(r3, value);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1852h6
    public final void A0D() {
        this.A00.clear();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1852h6
    public final void A0E(int r3) {
        this.A00.A0B(r3);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1852h6
    public final void A0F(K key, V value) {
        this.A00.put(key, value);
    }
}
