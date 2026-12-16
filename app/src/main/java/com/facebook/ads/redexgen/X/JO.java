package com.facebook.ads.redexgen.X;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class JO implements InterfaceC1826gg {
    public final SharedPreferences A00;

    public JO(SharedPreferences r3) {
        this.A00 = r3;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1826gg
    public final JP A6r() {
        return new JP(this.A00.edit(), null);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1826gg
    public final long A92(String r3, long r4) {
        return this.A00.getLong(r3, r4);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1826gg
    public final String A9r(String r3, String r4) {
        return this.A00.getString(r3, r4);
    }
}
