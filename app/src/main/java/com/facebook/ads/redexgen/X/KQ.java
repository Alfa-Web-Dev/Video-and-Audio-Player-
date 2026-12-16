package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class KQ implements InterfaceC2052kO {
    public static String[] A05;
    public final /* synthetic */ AbstractC1043Ks A00;
    public final /* synthetic */ InterfaceC1769fk A01;
    public final /* synthetic */ C1770fl A02;
    public final /* synthetic */ C0952Hc A03;
    public final /* synthetic */ boolean A04;

    static {
        A05 = new String[]{"SGxBKOT0PnlxeQ2jGccieZy3bFeI", "1PQaT", "uVEahNbfwTxCxKVGO7p", "rVPhbhRBlKfAg8fviAhE", "2ov", "KrP87Bn8e271VzBAE5Wi", "4No2VIB7eIWgh7ub8hExBeYUcY", "mEjh"};
    }

    public KQ(C1770fl r3, C0952Hc r4, boolean r5, AbstractC1043Ks r6, InterfaceC1769fk r7) {
        this.A02 = r3;
        this.A03 = r4;
        this.A04 = r5;
        this.A00 = r6;
        this.A01 = r7;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2052kO
    public final void ADt() {
        if (C2205mv.A1q(this.A03) == true) goto L5;
    L8:
        InterfaceC1769fk r3 = this.A01;
        if (A05[2].length() != 19) goto L11;
        String[] r4 = A05;
        r4[5] = "X6BBoGIR5wPjpoFUlFYz";
        r4[3] = "SlUPa0nBeexeGnx3tyWk";
        r3.ADl();
        return;
    L11:
        throw new RuntimeException();
    L5:
        if (this.A04 == false) goto L8;
        C1770fl.A05(this.A02).add(C2D.A01(this.A03, this.A00, 1, new KS(this)));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2052kO
    public final void ADu() {
        this.A01.ADk(AdError.CACHE_ERROR);
    }
}
