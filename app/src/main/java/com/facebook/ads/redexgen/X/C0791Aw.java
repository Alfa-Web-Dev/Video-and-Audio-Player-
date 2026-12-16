package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Aw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C0791Aw extends AbstractRunnableC2321oq {
    public static String[] A02;
    public final /* synthetic */ int A00;
    public final /* synthetic */ Cdo A01;

    static {
        A02 = new String[]{"NpaKE5UdtAyMHqvaLPx4AGtZ31wY3C1j", "hZ", "QvlAFGERqyhtEWGueXr2oEhguGRVkueU", "1PB7Q2A0OVus1FFgj1K4N07XZBnviAmq", "QCLV5siYIKSB8enqXDrdMSWnSISBhPag", "u71qdrqstjoPYAgdzxDuhzTAB45rQyDC", "tsgBYsPi1Izoi1wW5rl36QAscdyZX4HE", "imzaDMEG6ltP9AayN9N6Pvq8SnbIyMdS"};
    }

    public C0791Aw(Cdo r3, int r4) {
        this.A01 = r3;
        this.A00 = r4;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC2321oq
    public final void A07() {
        if (C5L.A00(this.A01.A00.A00) == null) goto L12;
        int r3 = this.A00;
        if (A02[1].length() == 23) goto L11;
        A02[5] = "iSSYmESuchF7uAVhXaEYpov3466pRlYS";
        if (r3 > 0) goto L13;
        C5L.A01(this.A01.A00.A00).A0j(false, 9);
        return;
    L13:
        return;
    L11:
        throw new RuntimeException();
    }
}
