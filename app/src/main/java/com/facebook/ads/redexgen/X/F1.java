package com.facebook.ads.redexgen.X;

import android.widget.ImageView;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class F1 implements InterfaceC2602tQ {
    public final /* synthetic */ F0 A00;

    public F1(F0 r3) {
        this.A00 = r3;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2602tQ
    public final void AE7(boolean r3) {
        F0.A0B(this.A00, r3);
        if (F0.A0E(this.A00) == true) goto L5;
        return;
    L5:
        if (F0.A02(this.A00) == null) goto L13;
        F0.A02(this.A00).setEnabled(r3);
        ImageView r4 = F0.A02(this.A00);
        if (r3 == false) goto L11;
        float r5 = 1.0f;
    L9:
        r4.setAlpha(r5);
        return;
    L11:
        r5 = 0.3f;
        goto L9
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2602tQ
    public final void AF0(boolean r3) {
        F0.A0B(this.A00, r3);
        if (F0.A0E(this.A00) == true) goto L5;
        return;
    L5:
        if (F0.A03(this.A00) == null) goto L13;
        F0.A03(this.A00).setEnabled(r3);
        ImageView r4 = F0.A03(this.A00);
        if (r3 == false) goto L11;
        float r5 = 1.0f;
    L9:
        r4.setAlpha(r5);
        return;
    L11:
        r5 = 0.3f;
        goto L9
    }
}
