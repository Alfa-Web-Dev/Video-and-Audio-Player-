package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class KL implements InterfaceC2080kr {
    public static String[] A05;
    public final /* synthetic */ AbstractC1043Ks A00;
    public final /* synthetic */ InterfaceC1769fk A01;
    public final /* synthetic */ C1770fl A02;
    public final /* synthetic */ C0952Hc A03;
    public final /* synthetic */ boolean A04;

    static {
        A05 = new String[]{"udExhBBZigXHD765", "VCbgsgLtwNII3DWSf3Df", "sJ3cSki5Ts1gkpIy0", "hudoenMQ7OfQJqKUwYviTAHkC5956B", "3GiDDKpH2PPu7", "VAV0OzmNbR17K1ZAu", "eIBPlY8UdwZIA15YBWaPzTw3Re1i6Niv", "w6ShnqqW6c5InpRu2fdQvGfdyx0XiT7r"};
    }

    public KL(C1770fl r3, C0952Hc r4, boolean r5, AbstractC1043Ks r6, InterfaceC1769fk r7) {
        this.A02 = r3;
        this.A03 = r4;
        this.A04 = r5;
        this.A00 = r6;
        this.A01 = r7;
    }

    private void A00(boolean r6) {
        if (r6 == false) goto L7;
        C0952Hc r3 = this.A03;
        String[] r4 = A05;
        String r5 = r4[7];
        String r7 = r4[6];
        if (r5.length() != r7.length()) goto L6;
        String[] r8 = A05;
        r8[5] = "ua1Hqbcww3qJrVJ6O";
        r8[2] = "2U70GzBDbPON7gkn8";
        if (C2205mv.A1q(r3) == true) goto L11;
    L14:
        this.A01.ADl();
        return;
    L11:
        if (this.A04 == false) goto L14;
        C1770fl.A05(this.A02).add(C2D.A01(this.A03, this.A00, 1, new KM(this)));
        return;
    L6:
        throw new RuntimeException();
    L7:
        this.A01.ADk(AdError.CACHE_ERROR);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2080kr
    public final void AEJ() {
        A00(false);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2080kr
    public final void AEU() {
        A00(true);
    }
}
