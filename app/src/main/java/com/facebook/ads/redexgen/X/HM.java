package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.view.View;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class HM implements InterfaceC2311og {
    public HM() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2311og
    public final void AJs(Throwable r3, Object r4) {
        if ((r4 instanceof InterfaceC2093l6) == false) goto L9;
        C0952Hc adContext = ((InterfaceC2093l6) r4).A7M();
        if (adContext == null) goto L13;
        adContext.A0Q(r3);
        return;
    L13:
        return;
    L9:
        if ((r4 instanceof View) == false) goto L14;
        Context r5 = ((View) r4).getContext();
        if ((r5 instanceof C0952Hc) == false) goto L15;
        ((C0952Hc) r5).A0Q(r3);
        return;
    L15:
        return;
    }
}
