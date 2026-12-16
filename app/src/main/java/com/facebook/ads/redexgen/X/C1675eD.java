package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.eD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1675eD {
    public static String[] A03;
    public boolean A00;
    public boolean A01;
    public boolean A02;

    static {
        A03 = new String[]{"bHomE7q1G0eBeaKIoJPrIksfHa7FAQPj", "aAoyC3N31casDe5Opfg6VTV6wQ0WPjIK", "dZdNkt2a956p4RNcAbY1y682bgovLdfu", "Z9SfkrMJ0ZBu9NTjJ7QMdiSaKHXlH6Q6", "rGuf9Q9wuyXaHdoXGGI23bzmXJjVLmgI", "72X851VHbPh4NsFn7zwrUJmeAvYbcPEI", "NMJFOJwEJm2y", "oAQkjH9bX9ZIDfFAbjsoAa3C0Mzu0mS"};
    }

    public C1675eD() {
    }

    public final void A00() {
        this.A00 = false;
        this.A01 = false;
        this.A02 = false;
    }

    public final void A01(int r6, int r7, InterfaceC1642df r8) {
        if (r7 > 0) goto L4;
        return;
    L4:
        float r3 = r6 / r7;
        if (this.A00 == true) goto L10;
        if (r3 < 0.25f) goto L10;
        this.A00 = true;
        r8.A47();
    L10:
        if (this.A01 == true) goto L15;
        if (r3 < 0.5f) goto L15;
        this.A01 = true;
        r8.A48();
    L15:
        if (this.A02 == false) goto L17;
        return;
    L17:
        if (A03[3].charAt(15) != 'j') goto L19;
        String[] r4 = A03;
        r4[1] = "QHruWkyz2Fwt86QiAAtjzryupp6JKyIh";
        r4[4] = "Gs1jpWwBz4pfUfVc6Bnm6vC34UFDRGuU";
        if (r3 < 0.75f) goto L25;
        this.A02 = true;
        r8.A49();
        return;
    L25:
        return;
    L19:
        throw new RuntimeException();
    }
}
