package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.ViewGroup;
import javax.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.s2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2516s2 extends View {

    @Nullable
    public InterfaceC2515s1 A00;

    public C2516s2(C0952Hc r3, InterfaceC2515s1 r4) {
        super(r3);
        this.A00 = r4;
        setLayoutParams(new ViewGroup.LayoutParams(0, 0));
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int r3) {
        InterfaceC2515s1 r4 = this.A00;
    }
}
