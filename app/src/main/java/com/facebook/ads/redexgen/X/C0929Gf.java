package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Gf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C0929Gf implements InterfaceC1662e0 {
    public static String[] A01;
    public final /* synthetic */ GZ A00;

    static {
        A01 = new String[]{"T9VzL8fHxpfySiwwlXedeY7mX", "guyVlBlOMcVDAIfN1wPFopCO0r0Zk0gq", "ttKJ4peW2WPtu1OROjgTykJGR", "A5J8ePX4fIk14ZpUSfaCkLGHXqqMAYt6", "kQp8myZeu", "7L0NbJj9RoUIRUZ", "UhNplE17b8XX", "zMftdbZDucx4tcPG97oOAYZ8vQU5TBbw"};
    }

    public C0929Gf(GZ r3) {
        this.A00 = r3;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1662e0
    public final void AHe() {
        GZ.A0A(this.A00).set(true);
        if (GZ.A06(this.A00) == null) goto L10;
        InterfaceC2247nb r4 = GZ.A06(this.A00);
        boolean r3 = GZ.A0B(this.A00).get();
        if (A01[1].charAt(3) == 'h') goto L9;
        A01[3] = "0cRb1Hjpfivo5OpVdykyl3dtou8RqpBl";
        r4.AGH(r3);
        return;
    L9:
        throw new RuntimeException();
    }
}
