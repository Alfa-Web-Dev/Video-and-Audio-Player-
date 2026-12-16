package com.facebook.ads.redexgen.X;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class JP implements InterfaceC1825gf {
    public final SharedPreferences.Editor A00;

    public JP(SharedPreferences.Editor r3) {
        this.A00 = r3;
    }

    public /* synthetic */ JP(SharedPreferences.Editor r3, C1827gh r4) {
        this(r3);
    }

    public final JP A00(String r3, long r4) {
        this.A00.putLong(r3, r4);
        return this;
    }

    public final JP A01(String r3, String r4) {
        this.A00.putString(r3, r4);
        return this;
    }

    public final void A02() {
        this.A00.apply();
    }
}
