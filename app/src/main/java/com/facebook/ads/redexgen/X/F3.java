package com.facebook.ads.redexgen.X;

import android.widget.ImageView;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class F3 implements InterfaceC2602tQ {
    public final /* synthetic */ F2 A00;

    public F3(F2 r3) {
        this.A00 = r3;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2602tQ
    public final void AE7(boolean r3) {
        F2.A0B(this.A00, r3);
        if (F2.A0E(this.A00) == true) goto L5;
        return;
    L5:
        if (F2.A02(this.A00) == null) goto L13;
        F2.A02(this.A00).setEnabled(r3);
        ImageView r4 = F2.A02(this.A00);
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
        F2.A0B(this.A00, r3);
        if (F2.A0E(this.A00) == true) goto L5;
        return;
    L5:
        if (F2.A03(this.A00) == null) goto L13;
        F2.A03(this.A00).setEnabled(r3);
        ImageView r4 = F2.A03(this.A00);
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
