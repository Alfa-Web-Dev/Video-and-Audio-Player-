package com.facebook.ads.redexgen.X;

import com.facebook.ads.androidx.media3.extractor.mkv.MatroskaExtractor;
import java.io.IOException;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class PF implements InterfaceC1447aW {
    public final /* synthetic */ MatroskaExtractor A00;

    public PF(MatroskaExtractor r3) {
        this.A00 = r3;
    }

    public /* synthetic */ PF(MatroskaExtractor r3, C1449aY r4) {
        this(r3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1447aW
    public final void A5B(int r3, int r4, Q3 r5) throws IOException {
        this.A00.A0U(r3, r4, r5);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1447aW
    public final void A6w(int r3) throws L9 {
        this.A00.A0S(r3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1447aW
    public final void A7A(int r3, double r4) throws L9 {
        this.A00.A0T(r3, r4);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1447aW
    public final int A8V(int r3) {
        return this.A00.A0R(r3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1447aW
    public final void AAv(int r3, long r4) throws L9 {
        this.A00.A0V(r3, r4);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1447aW
    public final boolean ABE(int r3) {
        return this.A00.A0Y(r3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1447aW
    public final void ALT(int r7, long r8, long r10) throws L9 {
        this.A00.A0W(r7, r8, r10);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1447aW
    public final void ALe(int r3, String r4) throws L9 {
        this.A00.A0X(r3, r4);
    }
}
