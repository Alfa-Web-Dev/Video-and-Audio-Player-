package com.facebook.ads.redexgen.X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Hy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C0974Hy implements InterfaceC2036k8 {
    public final /* synthetic */ ImageView A00;
    public final /* synthetic */ C2038kA A01;
    public final /* synthetic */ GN A02;

    public C0974Hy(C2038kA r3, ImageView r4, GN r5) {
        this.A01 = r3;
        this.A00 = r4;
        this.A02 = r5;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2036k8
    public final void AFB(Drawable r3) {
        GN.A0f(r3, this.A00);
        this.A02.A1P(r3);
    }
}
