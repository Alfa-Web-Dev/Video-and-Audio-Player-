package com.facebook.ads.redexgen.X;

import android.content.Context;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Deprecated
public final class T7 implements NN {
    public final Context A00;
    public final NN A01;
    public final InterfaceC1108Ni A02;

    public T7(Context r3, InterfaceC1108Ni r4, NN r5) {
        this.A00 = r3.getApplicationContext();
        this.A02 = r4;
        this.A01 = r5;
    }

    public T7(Context r3, String r4, InterfaceC1108Ni r5) {
        this(r3, r5, new C9G().A01(r4));
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.facebook.ads.redexgen.X.9H] */
    private final C9H A00() {
        final Context r3 = this.A00;
        final T8 r4 = this.A01.A5r();
        ?? r5 = new C9H(r3, r4);
        if (this.A02 == null) goto L5;
        r5.A4T(this.A02);
    L5:
        return r5;
    }

    @Override // com.facebook.ads.redexgen.X.NN
    public final /* bridge */ /* synthetic */ T8 A5r() {
        return A00();
    }
}
