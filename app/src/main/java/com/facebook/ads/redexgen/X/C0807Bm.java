package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Bm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C0807Bm implements InterfaceC1406Zq {
    public static String[] A01;
    public final /* synthetic */ C1771fm A00;

    static {
        A01 = new String[]{"uB1RC", "E7rLPB8klTW5J9FjuULp7NzB4AWE19Zm", "BGfRoGqubHgomR1aknLAm7BQoVqY9Rjo", "2aqRDajB7mkFiu8JUeuEjEkcXKsGj4gd", "YPIu8FWl8tmTV", "O2dNNTCX3dr0fdBVB7HhwqWACslxe6aK", "WKmspm9NaQlidgYEldSczPSkp8W1cJlS", "CDbKVWoo3Luj5aOlcVCk0HC1kDrFWNgV"};
    }

    public C0807Bm(C1771fm r3) {
        this.A00 = r3;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1406Zq
    public final void AIO() {
        if (C1771fm.A01(this.A00) == null) goto L10;
        C1771fm r3 = this.A00;
        if (A01[3].charAt(8) == 'm') goto L9;
        A01[3] = "G62o5XZ8JRlbj2NUyH9KkdSeUCUXeXTA";
        C1771fm.A01(r3).A5C(C1771fm.A02(this.A00).A9h());
        return;
    L9:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1406Zq
    public final void AIQ(C1400Zk r5) {
        if (C1771fm.A01(this.A00) != null) goto L5;
        return;
    L5:
        if (r5 != null) goto L7;
    L12:
        C1771fm.A00(this.A00).A0F().ACk();
        C1771fm.A01(this.A00).A5C(C1771fm.A02(this.A00).A9h());
        return;
    L7:
        if (r5.A00() == false) goto L12;
        C1771fm.A00(this.A00).A0F().ACl();
        C1771fm r3 = this.A00;
        if (A01[5].length() == 14) goto L14;
        A01[1] = "MYgqySdSEunU6EGhIZ8lv2VKjJmAUpiH";
        C1771fm.A01(r3).A5C(C1771fm.A02(this.A00).A9i());
        return;
    L14:
        throw new RuntimeException();
    }
}
